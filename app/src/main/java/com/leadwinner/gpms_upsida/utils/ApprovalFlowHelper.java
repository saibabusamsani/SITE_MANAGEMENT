package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.CommissionerSanctionEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.FinancialBidContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.IWATSNEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.fragments.AlertDailogForFRNameAddFragment;
import com.leadwinner.gpms_upsida.fragments.DatePickerFragment;
import com.leadwinner.gpms_upsida.fragments.InternalWorkAprrovalViewFragment;
import com.leadwinner.gpms_upsida.fragments.LOAApproveView_Updated;
import com.leadwinner.gpms_upsida.fragments.LOAIssuedViewFragment;
import com.leadwinner.gpms_upsida.fragments.OTPFragment;
import com.leadwinner.gpms_upsida.fragments.SanctionApprovalHistoryListFragment;
import com.leadwinner.gpms_upsida.fragments.WorkOrderView;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ApprovalFlowHelper {
    public static String path = "";
    public static String fileName = "";
    public static String extension = "";
    public static String base64 = "";
    public static CheckBox approve_iv;
    public static CheckBox checked_iv;
    public static CheckBox resubmit_tick_mark_iv;
    public static CheckBox reject_tick_mark_iv;
    public static CheckBox recall_tick_mark_iv;
    public static String wincodeMain;
    static Context contextMain;
    private static String toEmpName = "-1";
    private static String toEmpdesignationName = "-1";
    private static String employeeId = "-1";
    private static String csor = "-1";
    private static boolean signatureCaptured = false;
    private static String status = "";
    private static String modeOfExecution = "-1";
    private static CommissionerSanctionEntity commissionerSanctionEntity = null;
    private static AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity = null;
    private static View view, view2;
    private static ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = null;
    private static boolean isFromFarwordApproved;
    private Date selectedDate;

    ApprovalFlowHelper(final Context context) {
        contextMain = context;

    }

    public static View loadApprovalView(final Context context, final String module, final String winCode,
                                        final double estimateAmount, ViewGroup viewGroup, final int approvalType,
                                        final String buttonText) {
        LayoutInflater inflater = LayoutInflater.from(context);
        view = inflater.inflate(R.layout.approval_flow_common_page, null);
        String tag = UUID.randomUUID().toString();
        SPHelper.setSP(context, "approvalType", "" + approvalType);
        isFromFarwordApproved = ((MainActivity) context).isFromFarwordApproved();
        ((MainActivity) context).setFromFarwordApproved(false);
        contextMain = context;
        employeeId = "-1";
        signatureCaptured = false;
        toEmpdesignationName = "-1";
        status = "";
        wincodeMain = winCode;


        approve_iv = view.findViewById(R.id.approve_iv);
        checked_iv = view.findViewById(R.id.checked_iv);
        resubmit_tick_mark_iv = view.findViewById(R.id.resubmit_tick_mark_iv);
        reject_tick_mark_iv = view.findViewById(R.id.reject_tick_mark_iv);
        recall_tick_mark_iv = view.findViewById(R.id.recall_tick_mark_iv);
        final LinearLayout reject_ll = view.findViewById(R.id.reject_ll);
        final LinearLayout recall_ll = view.findViewById(R.id.recall_ll);

        final EditText comments_et = view.findViewById(R.id.comments_et);
        final TextView comments_tv = view.findViewById(R.id.comments_tv);
        final TextView emp_selection_title_tv = view.findViewById(R.id.emp_selection_title_tv);
        final Spinner designation_spinner = view.findViewById(R.id.designation_spinner);
        final Spinner employee_spinner = view.findViewById(R.id.employee_spinner);
        final ImageView sign = view.findViewById(R.id.engg_signature_iv);
        final Button submit_btn = view.findViewById(R.id.submit_btn);
        final LinearLayout approve_ll = view.findViewById(R.id.approve_ll);
        final LinearLayout checked_ll = view.findViewById(R.id.checked_ll);
        final LinearLayout revert_ll = view.findViewById(R.id.revert_ll);
        final ImageView approvalLogs_iv = view.findViewById(R.id.approvalLogs_iv);
        final LinearLayout approval_btns = view.findViewById(R.id.approval_btns);
        final CardView ec_main_LL = view.findViewById(R.id.ec_main_LL);
        final LinearLayout others = view.findViewById(R.id.others);
        final LinearLayout selection_LL = view.findViewById(R.id.selection_LL);
        final LinearLayout comment_ll = view.findViewById(R.id.comment_ll);
        final LinearLayout sign_ll = view.findViewById(R.id.sign_ll);
        final LinearLayout plinth_csor_ll = view.findViewById(R.id.plinth_csor_ll);
        final LinearLayout plinth_ll = view.findViewById(R.id.plinth_ll);
        final EditText plinth_area_et = view.findViewById(R.id.plinth_area_et);
        final Spinner csor_sp = view.findViewById(R.id.csor_sp);

        final LinearLayout approve_asn_data_ll = view.findViewById(R.id.approve_asn_data_ll);
        EditText asnAmount = view.findViewById(R.id.admin_sanction_amount_et);
        final Spinner mode_of_selection_spinner = view.findViewById(R.id.mode_of_selection_spinner);
        submit_btn.setText(buttonText);
        final TextView asn_tsn_no_tv = view.findViewById(R.id.asn_no_tv);
        final TextView asn_tsn_amt_tv = view.findViewById(R.id.asn_amt_tv);
        if (module.equals(Utils.MODULES.ASN.name())) {
            asn_tsn_no_tv.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Number");
            asn_tsn_amt_tv.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Amount");
            asnAmount.setText("" + String.format("%.0f", ((MainActivity) context).getEstimatedAmount()));
            try {
                EditText asnNumber = view.findViewById(R.id.admin_sanction_number_et);
                ((MainActivity) context).setRequired(true);
                ((MainActivity) context).setModuleName(Utils.MODULES.ASN.name());
                Utils.getCommonHeaders(context, winCode, asnNumber);
            } catch (Exception e) {
                e.printStackTrace();
            }


        } else if (module.equals(Utils.MODULES.TSN.name())) {
            asn_tsn_no_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Number");
            asn_tsn_amt_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Amount");
            asnAmount.setText("" + String.format("%.0f", ((MainActivity) context).getEstimatedAmount()));
            try {
                EditText tsnNumber = view.findViewById(R.id.admin_sanction_number_et);
                ((MainActivity) context).setRequired(true);
                ((MainActivity) context).setModuleName(Utils.MODULES.TSN.name());
                Utils.getCommonHeaders(context, winCode, tsnNumber);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (module.equals(Utils.MODULES.DPR.name())) {
            recall_ll.setVisibility(View.GONE);

        }


        if (approvalType == 1) {
            approval_btns.setVisibility(View.VISIBLE);
        } else {
            approval_btns.setVisibility(View.GONE);

        }


        approvalLogs_iv.setOnClickListener(view -> {
            Bundle bundle = new Bundle();
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            bundle.putString("detailEstimatedId", "");
            bundle.putString("winCode", winCode);
            if (module.equals(Utils.MODULES.ASN.name()) || module.equals(Utils.MODULES.TSN.name())) {
                bundle.putString("workFlowType", "DETAILED_ESTIMATION");
            } else {
                bundle.putString("workFlowType", module);

            }
            bundle.putString("referenceNumber", ((MainActivity) context).getReferenceNumber());
            DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
            historyListFragment.setArguments(bundle);
            historyListFragment.setCancelable(false);
            historyListFragment.show(fragmentTransaction, "Dialog");

        });
        approvalFlowSubmissionEntity = new ApprovalFlowSubmissionEntity();
        approve_iv.setOnCheckedChangeListener((compoundButton, b) -> {
            if (b) {
                checked_iv.setChecked(false);
                resubmit_tick_mark_iv.setChecked(false);
                recall_tick_mark_iv.setChecked(false);
                reject_tick_mark_iv.setChecked(false);

                status = "APPROVED";
                selection_LL.setVisibility(View.VISIBLE);

                if (module.equals("ESTIMATION")) {
                    emp_selection_title_tv.setText(MessageFormat.format("Select Employee To Generate {0}", SPHelper.getSP(context, "detailedEstimateLabelName")));
                } else if (module.equals(Utils.MODULES.IPWA.name())) {
                    emp_selection_title_tv.setText(MessageFormat.format("Select Employee To Generate Inception / {0} : ", SPHelper.getSP(context, "estimationLabel")));
                } else if (module.equals(Utils.MODULES.INCP.name())) {
                    emp_selection_title_tv.setText(MessageFormat.format("Select Employee To Generate {0}", SPHelper.getSP(context, "estimationLabel")));
                } else if (module.equals(Utils.MODULES.ASN.name())) {
                    emp_selection_title_tv.setText(MessageFormat.format("Select Employee To Generate {0}", SPHelper.getSP(context, "technicalSanctionLabel")));
                } else if (module.equals(Utils.MODULES.TSN.name())) {
                    emp_selection_title_tv.setText("Select Employee To Generate Procurement : ");
                } else if (module.equals(Utils.MODULES.NOM.name())) {
                    emp_selection_title_tv.setText("Select Employee To Generate LOA : ");
                }
                if (module.equals(Utils.MODULES.UDASN.name())) {
                    ec_main_LL.setVisibility(View.GONE);
                    others.removeAllViews();
                    others.requestFocus();
                    ApprovalFlowHelper approvalFlowHelper = new ApprovalFlowHelper(context);
                    approvalFlowHelper.show(context, winCode, others, module);
                }
                if (module.equals(Utils.MODULES.ASN.name())) {
                    approve_asn_data_ll.setVisibility(View.VISIBLE);
                }

                if (module.equals(Utils.MODULES.TSN.name())) {
                    approve_asn_data_ll.setVisibility(View.VISIBLE);
                    plinth_csor_ll.setVisibility(View.VISIBLE);
                    if (Utils.isEnabled(context, Utils.MODULES.PA)) {
                        plinth_ll.setVisibility(View.VISIBLE);
                    } else {
                        plinth_ll.setVisibility(View.GONE);

                    }
//                        getCsorlist(context,csor_sp);
                    try {
                        TSNUtils csorUtils = new TSNUtils();
                        csorUtils.getCsors(context, csor_sp);
                        csorUtils.csorListData.observe((MainActivity) context, new Observer<List<String>>() {
                            @Override
                            public void onChanged(List<String> strings) {

                                Log.e("dataOnChanged", csorUtils.csorListData.getValue().toString());
                                ArrayAdapter<String> asnListAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, csorUtils.csorListData.getValue());
                                //	CustomSpinnerForEoatDesiAdapter asnListAdapter = new CustomSpinnerForEoatDesiAdapter(context, csorUtils.csorListData.getValue());
                                csor_sp.setAdapter(asnListAdapter);

                                csor_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                    @Override
                                    public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                                        // your code here
                                        csor = csorUtils.csorListData.getValue().get(csor_sp.getSelectedItemPosition());
                                    }

                                    @Override
                                    public void onNothingSelected(AdapterView<?> parentView) {
                                        // your code here
                                    }

                                });
                                csor = context.getString(R.string.select_csor);
                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                }
                if (module.equals(Utils.MODULES.NEW_BOQ.name()) ||
                        module.equals(Utils.MODULES.QC_INSPECTION.name()) ||
                        module.equals(Utils.MODULES.EOAT.name()) ||
                        module.equals(Utils.MODULES.DPR.name())) {
                    selection_LL.setVisibility(View.GONE);
                }
//                    getOTP(context,winCode,status);
                getDesignationsToDropDown(context, status, winCode, module, estimateAmount, designation_spinner, employee_spinner, selection_LL);


            } else {
                status = "";
                ec_main_LL.setVisibility(View.VISIBLE);
                if (module.equals(Utils.MODULES.ASN.name())
                        || module.equals(Utils.MODULES.TSN.name())) {
                    approve_asn_data_ll.setVisibility(View.GONE);

                }
                emp_selection_title_tv.setText("Select Next Approver : ");


            }

        });

        checked_iv.setOnCheckedChangeListener((compoundButton, b) -> {
            if (b) {

                approve_iv.setChecked(false);
                resubmit_tick_mark_iv.setChecked(false);
                recall_tick_mark_iv.setChecked(false);
                reject_tick_mark_iv.setChecked(false);
                if (isFromFarwordApproved) {
                    status = "APPROVED";
                } else {
                    status = "FORWARD";
                }

                selection_LL.setVisibility(View.VISIBLE);

                getDesignationsToDropDown(context, status, winCode, module, estimateAmount, designation_spinner, employee_spinner, selection_LL);

            } else {
                status = "";

            }

        });

        resubmit_tick_mark_iv.setOnCheckedChangeListener((compoundButton, b) -> {
            if (b) {
                approve_iv.setChecked(false);
                checked_iv.setChecked(false);
                recall_tick_mark_iv.setChecked(false);
                reject_tick_mark_iv.setChecked(false);

                status = "REVERTED";
                selection_LL.setVisibility(View.VISIBLE);

                getDesignationsToDropDown(context, status, winCode, module, estimateAmount, designation_spinner, employee_spinner, selection_LL);

                comments_tv.setText(context.getString(R.string.comments) + " *");


            } else {
                status = "";
                comments_tv.setText(context.getString(R.string.comments));

            }

        });
        reject_tick_mark_iv.setOnCheckedChangeListener((compoundButton, b) -> {
            if (b) {
                approve_iv.setChecked(false);
                checked_iv.setChecked(false);
                recall_tick_mark_iv.setChecked(false);
                resubmit_tick_mark_iv.setChecked(false);

                status = "REJECTED";

                selection_LL.setVisibility(View.GONE);


            } else {
                status = "";
                selection_LL.setVisibility(View.VISIBLE);
                comments_tv.setText(context.getString(R.string.comments));

            }

        });
        recall_tick_mark_iv.setOnCheckedChangeListener((compoundButton, b) -> {
            if (b) {
                approve_iv.setChecked(false);
                checked_iv.setChecked(false);
                reject_tick_mark_iv.setChecked(false);
                resubmit_tick_mark_iv.setChecked(false);

                status = "RECALL_FOR_TENDER";
                selection_LL.setVisibility(View.GONE);

                if (authorityStatusWithWorkFlowEntity.isHasApprove()) {
                    selection_LL.setVisibility(View.VISIBLE);
                    getDesignationsToDropDown(context, status, winCode, module, estimateAmount, designation_spinner, employee_spinner, selection_LL);
                }
                comments_tv.setText(context.getString(R.string.comments) + " *");


            } else {
                status = "";
                comments_tv.setText(context.getString(R.string.comments));
                selection_LL.setVisibility(View.GONE);

            }

        });
        submit_btn.setOnClickListener(btn -> getValidateData(winCode, module, status, context, comments_et, (LinearLayout) view));


        sign.setOnClickListener(view -> {
            Intent intent = new Intent(context, SignatureActivity.class);
            ((Activity) context).startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);

        });

        viewGroup.addView(view);

        if (isFromFarwordApproved) {
            checked_ll.setVisibility(View.GONE);
            approve_ll.setVisibility(View.GONE);
            recall_ll.setVisibility(View.GONE);
            reject_ll.setVisibility(View.GONE);
            revert_ll.setVisibility(View.GONE);
        } else {
            sendRequestForAuthorityStatus(context, winCode, module, estimateAmount, selection_LL, approve_ll, checked_ll, revert_ll, recall_ll, reject_ll);
        }

        //        getFlowListData(context,winCode,estimateAmount,mode_of_selection_spinner);
       /* Activity actv = new MainActivity();
        actv.startActivityForResult(intent,Utils.CAPTURE_ENGG_SIGNATURE);
   */
        return view;
    }

    private static void getCsorlist(Context context, final Spinner csor_sp) {

        final List<String> csorList = new ArrayList<>(Arrays.asList("Select CSoR", "2000-2001", "2001-2002", "2002-2003", "2003-2004", "2004-2005", "2005-2006", "2006-2007",
                "2007-2008", "2008-2009", "2009-2010", "2010-2011", "2011-2012", "2012-2013", "2013-2014", "2014-2015", "2015-2016", "2016-2017", "2017-2018", "2018-2019", "2019-2020", "2020-2021"));

        ArrayAdapter<String> asnListAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, csorList);

        //	CustomSpinnerForEoatDesiAdapter asnListAdapter = new CustomSpinnerForEoatDesiAdapter(context, csorList);
        csor_sp.setAdapter(asnListAdapter);

        csor_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // your code here
                csor = csorList.get(csor_sp.getSelectedItemPosition());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });


    }

    private static void getFlowListData(final Context context, String winCode, double estimationAmt, final Spinner mode_of_selection_spinner) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setForAdminSanctionViewPage(true);
        mobileRequestEntity.setEsimatedAmount(estimationAmt);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getFlowOfWork(mobileRequestEntity).enqueue(new Callback<AuthorityStatusWithWorkFlowEntity>() {
            @Override
            public void onResponse(Call<AuthorityStatusWithWorkFlowEntity> call, Response<AuthorityStatusWithWorkFlowEntity> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    authorityStatusWithWorkFlowEntity = response.body();
                    if (authorityStatusWithWorkFlowEntity != null) {

                        if (authorityStatusWithWorkFlowEntity.getModeOfAllotmentDetails() != null) {
                            modeOfExecution = authorityStatusWithWorkFlowEntity.getModeOfAllotmentDetails().getModeOfAllotment();
                        }

                        addModeofExecutionList(context, authorityStatusWithWorkFlowEntity, mode_of_selection_spinner);
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthorityStatusWithWorkFlowEntity> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    private static void addModeofExecutionList(Context context, AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity, final Spinner mode_of_selection_spinner) {

        final List<String> modeList = new ArrayList<>();
        modeList.add("Select");


        final List<String> modeOfAllotmentIdList = new ArrayList<>();
        modeOfAllotmentIdList.add("-1");

        final List<Integer> modeOfAllotmentTypeList = new ArrayList<>();
        modeOfAllotmentTypeList.add(-1);

        for (DesignationEntity entity : authorityStatusWithWorkFlowEntity.getModeOfAllotements()) {
            modeList.add(entity.getName());
            modeOfAllotmentIdList.add(entity.getId());
            modeOfAllotmentTypeList.add(entity.getType());
        }
        //	CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, modeList);
        ArrayAdapter<String> asnListAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, modeList);

        mode_of_selection_spinner.setAdapter(asnListAdapter);
        mode_of_selection_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                if (position != 0) {
                    modeOfExecution = mode_of_selection_spinner.getSelectedItem().toString();
                } else {
                    modeOfExecution = "-1";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });

        try {
            mode_of_selection_spinner.setSelection(modeList.indexOf(modeOfExecution));
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

    }

    public static void getDesignationsToDropDown(final Context context, final String status, final String winCode, final String module, final double estimatedAmount, final Spinner spinner, final Spinner employee_spinner, final LinearLayout selection_lll) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setWinCode(winCode);
        mobileRequestEntity.setStatus(status);
        mobileRequestEntity.setRequiredOtherDetails(false);
        mobileRequestEntity.setEsimatedAmount(estimatedAmount);
        if (module.equals("ESTIMATION")) {
            mobileRequestEntity.setSanctionType("10");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "estimationLabel"));
        } else if (module.equals(Utils.ApprovalStages.LOA.name())) {
            mobileRequestEntity.setSanctionType("11");

        } else if (module.equals(Utils.ApprovalStages.IPWA.name())) {
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "inPrincipalWorkApprovalLabel"));
            mobileRequestEntity.setSanctionType("12");

        } else if (module.equals(Utils.ApprovalStages.UDASN.name())) {
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "udAsnLabel"));
            mobileRequestEntity.setSanctionType("13");

        } else if (module.equals(Utils.ApprovalStages.NEW_BOQ.name())) {
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "newBoqLabel"));
            mobileRequestEntity.setSanctionType("14");

        } else if (module.equals(Utils.ApprovalStages.QC_INSPECTION.name())) {
            mobileRequestEntity.setSanctionType("15");

        } else if (module.equals(Utils.ApprovalStages.INCP.name())) {
            mobileRequestEntity.setSanctionType("0");

        } else if (module.equals(Utils.ApprovalStages.ASN.name())) {
            mobileRequestEntity.setSanctionType("1");

        } else if (module.equals(Utils.ApprovalStages.TSN.name())) {
            mobileRequestEntity.setSanctionType("2");

        } else if (module.equals(Utils.ApprovalStages.EOAT.name())) {
            mobileRequestEntity.setSanctionType("17");

        } else if (module.equals(Utils.ApprovalStages.NOM.name())) {
            mobileRequestEntity.setSanctionType("5");

        } else if (module.equals(Utils.ApprovalStages.DPR.name())) {
            mobileRequestEntity.setSanctionType("8");

        } else if (module.equals(Utils.ApprovalStages.TES.name())) {
            mobileRequestEntity.setSanctionType("3");

        } else if (module.equals(Utils.ApprovalStages.FB.name())) {
            mobileRequestEntity.setSanctionType("4");

        } else if (module.equals(Utils.ApprovalStages.WO.name())) {
            mobileRequestEntity.setSanctionType("18");

        }

        apiService.getDesignationsForApprovals(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    Log.w("JsonElementRs", module + "  " + response.body().toString());
                    JsonObject jsonObject = response.body().getAsJsonObject().get("response").getAsJsonObject();
                    final List<String> designationsList = new ArrayList<>();
                    List<DesignationEntity> designationlistEntity = null;
                    final List<String> idList = new ArrayList<>();
                    if (jsonObject.has("designations")) {
                        designationlistEntity = new Gson().fromJson(jsonObject.get("designations").getAsJsonArray(), new TypeToken<List<DesignationEntity>>() {
                        }.getType());
                        if (designationlistEntity != null) {
                            designationsList.add("Select Designation");
                            idList.add("-1");
                            for (DesignationEntity entity : designationlistEntity) {
                                designationsList.add(entity.getName());
                                idList.add(entity.getId());
                            }
                        }
                    }


                    if (jsonObject.has("isRigidApprovalFlow") && jsonObject.get("isRigidApprovalFlow").getAsBoolean()) {

                        if (!jsonObject.get("hasNoPermission").getAsBoolean()) {
                            if (!jsonObject.get("isLastDesignation").getAsBoolean()) {

                                if (jsonObject.has("hasOTP") && jsonObject.get("hasOTP").getAsBoolean()) {
                                    getOTP(context, winCode, status, module);
                                }
                                populateDesignationListToSpinner(spinner, employee_spinner, designationsList,
                                        idList, winCode, context, true);
                            } else {
                                selection_lll.setVisibility(View.GONE);

                                Toast.makeText(context, R.string.add_next_emp, Toast.LENGTH_LONG).show();
                            }
                        } else {
                            selection_lll.setVisibility(View.GONE);
                            Toast.makeText(context, "Employee does not have appropriate permissions", Toast.LENGTH_LONG).show();
                        }
                    } else {
                        if (jsonObject.has("hasOTP") && jsonObject.get("hasOTP").getAsBoolean()) {
                            getOTP(context, winCode, status, module);
                        }
                        populateDesignationListToSpinner(spinner, employee_spinner, designationsList,
                                idList, winCode, context, false);
                    }

                    if (jsonObject.has("badgeType") && jsonObject.get("badgeType").getAsInt() == 5) {
                        Toast.makeText(context, "" + authorityStatusWithWorkFlowEntity.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());

            }
        });
    }

    private static void populateDesignationListToSpinner(final Spinner designation_spn, final Spinner employee_spinner, final List<String> designationsList,
                                                         final List<String> idList, final String winCode, final Context context, final boolean isRigidApprovalFlow) {
        //CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, designationsList);

        ArrayAdapter<String> asnListAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, designationsList);
        designation_spn.setAdapter(asnListAdapter);
        designation_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                String selectedDesignationId = idList.get(designation_spn.getSelectedItemPosition());
                if (designation_spn.getSelectedItemPosition() != 0) {

                    toEmpdesignationName = designationsList.get(designation_spn.getSelectedItemPosition());

                    if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                        getEmployessToDropDown(context, employee_spinner, winCode, selectedDesignationId);
                    } else {
                        Toast.makeText(context,
                                context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                                .show();
                    }

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
        if (isRigidApprovalFlow) {
            designation_spn.setSelection(1);
            designation_spn.setEnabled(false);
        } else {
            designation_spn.setEnabled(true);

        }

    }

    public static void getEmployessToDropDown(final Context context, final Spinner spinner, String winCode, String selectedDesignationId) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, selectedDesignationId);
        mobileRequestEntity.setWinCode(winCode);
        apiService.getEmployeesForAsn(mobileRequestEntity).enqueue(new Callback<List<EmployeNamesListEntity>>() {
            @Override
            public void onResponse(Call<List<EmployeNamesListEntity>> call, Response<List<EmployeNamesListEntity>> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    try {
                        Log.w("getEmployessToDrop", response.body().size() + "  " + response.toString());
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    List<EmployeNamesListEntity> employeeNamesList = response.body();
                    if (employeeNamesList != null) {
                        final List<String> namesList = new ArrayList<>();
                        namesList.add("Select Employee");
                        final List<String> employeeIdList = new ArrayList<>();
                        employeeIdList.add("-1");
                        final List<String> empDesignationList = new ArrayList<>();
                        empDesignationList.add("Select designation");

                        for (EmployeNamesListEntity entity : employeeNamesList) {
                            namesList.add(entity.getEmployeeName());
                            employeeIdList.add(entity.getEmployeeDesignationId());
                            empDesignationList.add(entity.getDesignation());
                        }
                        populateEmployeeNamesList(context, spinner, namesList, empDesignationList,
                                employeeIdList);
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<EmployeNamesListEntity>> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });

    }


    /*
     *   passing Emp names,id,designation to ArrayList. From arrayList we fetching info on Selected position assiging to variables
     *  toEmpName,toEmpdesignationName,employeeId
     * **/
    private static void populateEmployeeNamesList(final Context context, final Spinner employee_spn,
                                                  final List<String> namesList, final List<String> empDesignationList,
                                                  final List<String> employeeIdList) {

        //CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, namesList);

        ArrayAdapter<String> asnListAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, namesList);
        employee_spn.setAdapter(asnListAdapter);


        employee_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                toEmpName = employee_spn.getSelectedItem().toString();
                employeeId = employeeIdList.get(employee_spn.getSelectedItemPosition());
                String toEmpName = namesList.get(employee_spn.getSelectedItemPosition());
                String toEmpdesignationName = empDesignationList.get(employee_spn.getSelectedItemPosition());
                String employeeId = employeeIdList.get(employee_spn.getSelectedItemPosition());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
    }


    public static ApprovalFlowSubmissionEntity getValidateData(String winCode, String module, String status, Context context, EditText comments_et, LinearLayout view) {
        IWATSNEntity iwatsnEntity = null;

        if (!status.equals("")) {

            if (status.equals("REJECTED")) {
                approvalFlowSubmissionEntity.setWinCode(winCode);
                approvalFlowSubmissionEntity.setComments(comments_et.getText().toString());
                Log.d("QCComments", "Comments sent: " + approvalFlowSubmissionEntity.getComments());

                if (module.equals(Utils.MODULES.ASN.name()) || module.equals(Utils.MODULES.TSN.name())) {
                    approvalFlowSubmissionEntity.setType("DETAILED_ESTIMATION");
                    approvalFlowSubmissionEntity.setSanctionType(2);
                } else {
                    approvalFlowSubmissionEntity.setType(module);
                    approvalFlowSubmissionEntity.setSanctionType(2);
                }
                if (module.equals(Utils.MODULES.EOAT.name())) {
                    approvalFlowSubmissionEntity.setReferenceNumber(((MainActivity) context).getReferenceNumber());
                }
                if (module.equals(Utils.MODULES.DPR.name())) {
                    approvalFlowSubmissionEntity.setReferenceNumber(((MainActivity) context).getReferenceNumber());
                }

                approvalFlowSubmissionEntity.setStatus(status);
                approvalFlowSubmissionEntity.setCurrentStatus(status);

            } else if (status.equals("RECALL_FOR_TENDER") && !authorityStatusWithWorkFlowEntity.isHasApprove()) {

               /* if (comments_et.getText().toString().isEmpty()) {
                    Toast.makeText(context, context.getString(R.string.please_comments), Toast.LENGTH_SHORT)
                            .show();
                    return null;
                }*/
                approvalFlowSubmissionEntity.setWinCode(winCode);
                approvalFlowSubmissionEntity.setComments(comments_et.getText().toString());
                Log.d("QCComments", "Comments sent: " + approvalFlowSubmissionEntity.getComments());

            } else {

                if (module.equals(Utils.MODULES.TES.name())) {
                    if (isFromFarwordApproved) {
                        List<FinancialBidContractorEntity> contractorList =
                                ((MainActivity) context).getContractorSelectionProcessEntities();
                        approvalFlowSubmissionEntity.setData(contractorList);

                    } else {
                        List<FinancialBidContractorEntity> contractorReqList = new ArrayList();
                        try {
                            String s = SPHelper.getSP(context, "contractorDataUpdate");
                            contractorReqList = new Gson().fromJson(s, new TypeToken<List<FinancialBidContractorEntity>>() {
                            }.getType());

                            Log.w("********", contractorReqList.toString());

                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                        if (((MainActivity) context).getTypeOfCover() == 1 && status.equals("APPROVED")) {
                            String contractr = "";
                            if (!contractorReqList.isEmpty()) {
                                for (int i = 0; i < contractorReqList.size(); i++) {
                                    if (contractorReqList.get(i).isSelected()) {
                                        contractr = contractorReqList.get(i).getContractorName();
                                    }
                                }

                                if (contractr.isEmpty()) {
                                    Toast.makeText(context, context.getString(R.string.please_select_contractor), Toast.LENGTH_SHORT).show();

                                    return null;

                                }

                                approvalFlowSubmissionEntity.setData(contractorReqList);
                                approvalFlowSubmissionEntity.setForEdit(true);
                            } else {
                                Toast.makeText(context, context.getString(R.string.please_select_contractor), Toast.LENGTH_SHORT).show();
                                return null;

                            }


                        } else if (((MainActivity) context).getTypeOfCover() == 2
                                && status.equals("APPROVED")) {
                            approvalFlowSubmissionEntity.setData(contractorReqList);
                            approvalFlowSubmissionEntity.setForEdit(true);
                        }
                    }


                }

                if (module.equals(Utils.MODULES.FB.name())) {
                    try {
                        if (isFromFarwordApproved) {
                            List<FinancialBidContractorEntity> contractorList =
                                    ((MainActivity) context).getContractorSelectionProcessEntities();
                            approvalFlowSubmissionEntity.setData(contractorList);


                        } else {
                            List<FinancialBidContractorEntity> contractorList = ((MainActivity) context).getContractorSelectionProcessEntities();
                            if (status != null && status.equals("APPROVED") && !((MainActivity) context).isRecalledForTender()) {
                                for (int i = 0; i < contractorList.size(); i++) {
                                    contractorList.get(i).setRecommendedBy(null);
                                }
                                int noOfContractor = 0;
                                for (int i = 0; i < contractorList.size(); i++) {
                                    if (contractorList.get(i).isSelected()) {
                                        contractorList.get(i).setRecommendedBy(null);
                                        noOfContractor++;
                                    }
                                }
                                if (noOfContractor > 1) {
                                    Toast.makeText(context, "Please select only one contractor", Toast.LENGTH_SHORT).show();
                                    return null;
                                } else if (noOfContractor < 1) {
                                    Toast.makeText(context, "Please select at least one contractor", Toast.LENGTH_SHORT).show();
                                    return null;
                                }
                            }
                            approvalFlowSubmissionEntity.setData(contractorList);

                        }
                        approvalFlowSubmissionEntity.setForEdit(true);

                    } catch (Exception e) {

                    }
                }

                if (module.equals(Utils.MODULES.ASN.name())) {
                    iwatsnEntity = new IWATSNEntity();
                    if (status.equals("APPROVED")) {
                        EditText asnNumber = view.findViewById(R.id.admin_sanction_number_et);
                        EditText asnAmount = view.findViewById(R.id.admin_sanction_amount_et);
                        if (asnNumber.getText().toString().equals("")) {
                            Toast.makeText(context, "Please enter " + SPHelper.getSP(context, "adminSanctionLabel") + " Number", Toast.LENGTH_SHORT)
                                    .show();
                            return null;
                        }
                        if (asnAmount.getText().toString().equals("")) {
                            Toast.makeText(context, "Please enter " + SPHelper.getSP(context, "adminSanctionLabel") + " Amount", Toast.LENGTH_SHORT)
                                    .show();
                            return null;
                        }
                        iwatsnEntity.setAdminSanctionNumber(asnNumber.getText().toString());
                        iwatsnEntity.setAdminSanctionAmount(Double.parseDouble(asnAmount.getText().toString()));
//                        iwatsnEntity.setAdminSanctionDate(new Date().getTime());
                        approvalFlowSubmissionEntity.setiWATSNDTO(iwatsnEntity);


                    }

                    approvalFlowSubmissionEntity.setSanctionType(1);


                }

                if (module.equals(Utils.MODULES.TSN.name())) {
                    iwatsnEntity = new IWATSNEntity();
                    if (!isFromFarwordApproved && status.equals("APPROVED")) {
                        EditText tsnNumber = view.findViewById(R.id.admin_sanction_number_et);
                        EditText tsnAmount = view.findViewById(R.id.admin_sanction_amount_et);
                        EditText plithArea = view.findViewById(R.id.plinth_area_et);
                        if (tsnNumber.getText().toString().equals("")) {
                            Toast.makeText(context, "Please enter " + SPHelper.getSP(context, "technicalSanctionLabel") + " Number", Toast.LENGTH_SHORT)
                                    .show();
                            return null;
                        }
                        if (tsnAmount.getText().toString().equals("")) {
                            Toast.makeText(context, "Please enter " + SPHelper.getSP(context, "technicalSanctionLabel") + " Amount", Toast.LENGTH_SHORT)
                                    .show();
                            return null;
                        }

//                        if (csor.equals("Select CSoR")){
//                            Toast.makeText(context,  "Please Select "+context.getString(R.string.csor), Toast.LENGTH_SHORT)
//                                    .show();
//                            return null;
//                        }

                        iwatsnEntity.setTechnicalSanctionNumber(tsnNumber.getText().toString());
                        iwatsnEntity.setTechnicalSanctionAmount(Double.parseDouble(tsnAmount.getText().toString()));
                        if (!csor.equals(context.getString(R.string.select_csor))) {
                            iwatsnEntity.setCssr(csor);
                        } else {
                            iwatsnEntity.setCssr("");

                        }
                        if (Utils.isEnabled(context, Utils.MODULES.PA)) {
                            if (plithArea.getText().toString().isEmpty()) {
                                Toast.makeText(context, "Enter Plinth Area", Toast.LENGTH_SHORT).show();
                                return null;
                            }
                            try {
                                if (Double.parseDouble(plithArea.getText().toString()) > 15000) {
//                                    plithArea.setError("Please enter the maximum number of 15000");
                                    Toast.makeText(context, "Plinth Area Should be less than  15000", Toast.LENGTH_SHORT).show();
                                    return null;
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            try {
                                iwatsnEntity.setPlinthArea(Double.parseDouble(plithArea.getText().toString()));
                            } catch (Exception e) {

                            }
                        }

//                        iwatsnEntity.setAdminSanctionDate(new Date().getTime());

                        approvalFlowSubmissionEntity.setiWATSNDTO(iwatsnEntity);

                    }
                    try {
                        if (isFromFarwordApproved) {
                            approvalFlowSubmissionEntity.setiWATSNDTO(((MainActivity) context).getiWATSNDTO());

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    approvalFlowSubmissionEntity.setSanctionType(2);

                }

                if ((module.equals(Utils.MODULES.NEW_BOQ.name()) ||
                        module.equals(Utils.MODULES.QC_INSPECTION.name()) ||
                        module.equals(Utils.MODULES.EOAT.name()) ||
                        module.equals(Utils.MODULES.DPR.name()))
                        && status.equals("APPROVED")) {

                    approvalFlowSubmissionEntity.setReferenceNumber(((MainActivity) context).getReferenceNumber());
                    approvalFlowSubmissionEntity.setNextApproverEmployeeDesignantion(Utils.getLoginDetails(context).getDesignation());
                    approvalFlowSubmissionEntity.setNextApproverEmployeeName(Utils.getLoginDetails(context).getEmployeeName());
                    approvalFlowSubmissionEntity.setNextApproverEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());

                } else {
                    if (!employeeId.equals("-1")) {
                        approvalFlowSubmissionEntity.setNextApproverEmployeeDesignantion(toEmpdesignationName);
                        approvalFlowSubmissionEntity.setNextApproverEmployeeName(toEmpName);
                        approvalFlowSubmissionEntity.setNextApproverEmployeeId(employeeId);
                    } else {
                        Toast.makeText(context, context.getString(R.string.select_next_approver), Toast.LENGTH_SHORT)
                                .show();


                        return null;
                    }


                /*if ((status.equals("REVERTED"))
                        && comments_et.getText().toString().isEmpty()) {
                    Toast.makeText(context, context.getString(R.string.please_comments), Toast.LENGTH_SHORT)
                            .show();
                    return null;
                }*/

                    approvalFlowSubmissionEntity.setReferenceNumber(((MainActivity) context).getReferenceNumber());
                    approvalFlowSubmissionEntity.setWinCode(winCode);
                    if (module.equals(Utils.ApprovalStages.LOA.name()) && !isFromFarwordApproved)
                        approvalFlowSubmissionEntity.setLoaTemplateId(LOAIssuedViewFragment.loaTemplateId);
                    if (module.equals(Utils.ApprovalStages.LOA.name()) && isFromFarwordApproved) {
                        approvalFlowSubmissionEntity.setLoaTemplateId(LOAApproveView_Updated.loaTemplateId);
                    }
                    if (module.equals(Utils.ApprovalStages.WO.name())) {
                        approvalFlowSubmissionEntity.setWoTemplateId(WorkOrderView.getWoTemplateId());
                        approvalFlowSubmissionEntity.setWorkOrderDate(WorkOrderView.getWorkOrderDate());
                        approvalFlowSubmissionEntity.setWorkOrderDescription(WorkOrderView.getWorkOrderDescrption());
                        approvalFlowSubmissionEntity.setWorkOrderNumber(WorkOrderView.getWorkOrderNumber());
                    }

                }

                if (!signatureCaptured) {
                    Toast.makeText(context, context.getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
                    //  submit_btn.setEnabled(true);
                    return null;
                }


                approvalFlowSubmissionEntity.setWinCode(winCode);
                if (module.equals(Utils.MODULES.ASN.name()) || module.equals(Utils.MODULES.TSN.name())) {
                    approvalFlowSubmissionEntity.setType("DETAILED_ESTIMATION");
                    approvalFlowSubmissionEntity.setSanctionType(2);
                } else {
                    approvalFlowSubmissionEntity.setType(module);
                }
                approvalFlowSubmissionEntity.setStatus(status);
                approvalFlowSubmissionEntity.setCurrentStatus(status);
                approvalFlowSubmissionEntity.setComments(comments_et.getText().toString());
                Log.d("QCComments", "Comments sent: " + approvalFlowSubmissionEntity.getComments());


            }
            //After validating total information we are showing Conformation dialog
            ApprovalFlowHelper approvalFlowHelper = new ApprovalFlowHelper(context);
            approvalFlowHelper.showConfirmationDialog(context, status, module);


        } else {
            //  submit_btn.setEnabled(true);
            Toast.makeText(context, context.getString(R.string.select_status), Toast.LENGTH_SHORT).show();
            return null;
        }
        return approvalFlowSubmissionEntity;
    }

    public static void activityResult(int requestCode, int resultCode, Intent data) {

        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);

            String encodedImage = Utils.convertToBase64Sign(path);
            Drawable sign = Drawable.createFromPath(path);
            ImageView engg_signature_iv = view.findViewById(R.id.engg_signature_iv);
            approvalFlowSubmissionEntity.setSignature(encodedImage);

            engg_signature_iv.setImageDrawable(sign);
            signatureCaptured = true;
        } else if (requestCode == Utils.UPLOAD_FILE) {
            try {

                Uri uri = data.getData();

                path = DocumentPickerHelper.getPath(contextMain, uri);

                if (uri != null) {

                    File file = new File(path);

                    base64 = DocumentPickerHelper.getStringFile(file);
                    Log.w("base64", ": " + base64);

                    fileName = path.substring(path.lastIndexOf("/") + 1);
                    extension = Utils.getExtensionOfFile(file);
                    Log.w("QCFrag", extension + "File Path: " + path + "\n" + fileName);


                    TextView filename_tv = view2.findViewById(R.id.filename_tv);
                    filename_tv.setText(fileName + " ;  ");


                } else {
                    Toast.makeText(contextMain, contextMain.getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

        }


    }

    public static void sendRequestForAuthorityStatus(final Context context, final String winCode, final String module, final double estAmount,
                                                     final LinearLayout selectionLL, final LinearLayout approve_iv, final LinearLayout checked_iv,
                                                     final LinearLayout resubmit_tick_mark_iv, final LinearLayout recall_ll,
                                                     final LinearLayout reject_ll) {
        final ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setEsimatedAmount(estAmount);
        mobileRequestEntity.setWinCode(winCode);
        if (module.equals("ESTIMATION")) {
            mobileRequestEntity.setType(10);
        } else if (module.equals(Utils.ApprovalStages.LOA.name())) {
            mobileRequestEntity.setType(11);

        } else if (module.equals(Utils.ApprovalStages.IPWA.name())) {
            mobileRequestEntity.setType(12);

        } else if (module.equals(Utils.ApprovalStages.UDASN.name())) {
            mobileRequestEntity.setType(13);

        } else if (module.equals(Utils.ApprovalStages.NEW_BOQ.name())) {
            mobileRequestEntity.setType(14);

        } else if (module.equals(Utils.ApprovalStages.QC_INSPECTION.name())) {
            mobileRequestEntity.setType(15);

        } else if (module.equals(Utils.ApprovalStages.INCP.name())) {
            mobileRequestEntity.setType(0);

        } else if (module.equals(Utils.ApprovalStages.ASN.name())) {
            mobileRequestEntity.setType(1);

        } else if (module.equals(Utils.ApprovalStages.TSN.name())) {
            mobileRequestEntity.setType(2);

        } else if (module.equals(Utils.ApprovalStages.EOAT.name())) {
            mobileRequestEntity.setType(17);

        } else if (module.equals(Utils.ApprovalStages.NOM.name())) {
            mobileRequestEntity.setType(5);

        } else if (module.equals(Utils.ApprovalStages.TES.name())) {
            mobileRequestEntity.setType(3);

        } else if (module.equals(Utils.ApprovalStages.FB.name())) {
            mobileRequestEntity.setType(4);

        } else if (module.equals(Utils.ApprovalStages.DPR.name())) {
            mobileRequestEntity.setType(8);

        } else if (module.equals(Utils.ApprovalStages.WO.name())) {
            mobileRequestEntity.setType(18);

        }

        APIService apiService = ApiUtils.getAPIService();
        apiService.getAuthorityStatus(mobileRequestEntity).enqueue(new Callback<AuthorityStatusWithWorkFlowEntity>() {
            @Override
            public void onResponse(Call<AuthorityStatusWithWorkFlowEntity> call, Response<AuthorityStatusWithWorkFlowEntity> response) {
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    authorityStatusWithWorkFlowEntity = response.body();
                    if (authorityStatusWithWorkFlowEntity != null) {

                        if (authorityStatusWithWorkFlowEntity.isHasApprove()) {

                            if (module.equals(Utils.ApprovalStages.TSN.name())) {
                                if (((MainActivity) context).isDetailedEstimateUploaded()) {
                                    approve_iv.setVisibility(View.GONE);
                                    Utils.showContentDialog(context, "Please Upload " + SPHelper.getSP(context, "detailedEstimateLabelName") + " in Cloud!");
                                } else {
                                    approve_iv.setVisibility(View.VISIBLE);

                                }
                            } else {
                                approve_iv.setVisibility(View.VISIBLE);

                            }

                        } else {
                            approve_iv.setVisibility(View.GONE);
                        }

                        if (authorityStatusWithWorkFlowEntity.isHasForward()) {
                            checked_iv.setVisibility(View.VISIBLE);
                        } else {
                            checked_iv.setVisibility(View.GONE);
                        }

                        if (authorityStatusWithWorkFlowEntity.isHasRevert()) {
                            resubmit_tick_mark_iv.setVisibility(View.VISIBLE);

                        } else {
                            resubmit_tick_mark_iv.setVisibility(View.GONE);
                        }

                        if (authorityStatusWithWorkFlowEntity.isHasReject()) {
                            reject_ll.setVisibility(View.VISIBLE);

                        } else {
                            reject_ll.setVisibility(View.GONE);
                        }

                        if (authorityStatusWithWorkFlowEntity.isHasRecall()) {
                            if (module.equals(Utils.MODULES.DPR.name())) {
                                recall_ll.setVisibility(View.GONE);
                            } else {
                                recall_ll.setVisibility(View.VISIBLE);
                            }
                        } else {
                            recall_ll.setVisibility(View.GONE);
                        }

                        if (authorityStatusWithWorkFlowEntity.getBadgeType() == 5) {
                            Toast.makeText(context, "" + authorityStatusWithWorkFlowEntity.getMessage(), Toast.LENGTH_SHORT).show();
                        }

                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthorityStatusWithWorkFlowEntity> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    public static String getData(String json1, String json2) {
        try {
            JSONObject JSON1 = new JSONObject(json1);
            JSONObject JSON2 = new JSONObject(json2);
            while (JSON2.keys().hasNext()) {
                String key = JSON2.keys().next();
                JSON2.put(key, JSON1.get(key));

            }

            return JSON2.toString();
        } catch (JSONException e) {
            throw new RuntimeException("JSON Exception" + e);
        }
    }

    private static void getOTP(final Context context, final String winCode, final String status, final String module) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        // mobileRequestEntity.setForAdminSanction(false);
        mobileRequestEntity.setType(1);
        if (module.equals("ESTIMATION")) {
            mobileRequestEntity.setSanctionType("10");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "estimationLabel"));
        } else if (module.equals(Utils.ApprovalStages.LOA.name())) {
            mobileRequestEntity.setSanctionType("11");
        } else if (module.equals(Utils.ApprovalStages.IPWA.name())) {
            mobileRequestEntity.setSanctionType("12");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "inPrincipalWorkApprovalLabel"));

        } else if (module.equals(Utils.ApprovalStages.UDASN.name())) {
            mobileRequestEntity.setSanctionType("13");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "udAsnLabel"));

        } else if (module.equals(Utils.ApprovalStages.NEW_BOQ.name())) {
            mobileRequestEntity.setSanctionType("14");

        } else if (module.equals(Utils.ApprovalStages.QC_INSPECTION.name())) {
            mobileRequestEntity.setSanctionType("15");

        } else if (module.equals(Utils.ApprovalStages.INCP.name())) {
            mobileRequestEntity.setSanctionType("0");

        } else if (module.equals(Utils.ApprovalStages.ASN.name())) {
            mobileRequestEntity.setSanctionType("1");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "adminSanctionLabel"));

        } else if (module.equals(Utils.ApprovalStages.TSN.name())) {
            mobileRequestEntity.setSanctionType("2");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "technicalSanctionLabel"));

        } else if (module.equals(Utils.ApprovalStages.EOAT.name())) {
            mobileRequestEntity.setSanctionType("17");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "eoatLabel"));

        } else if (module.equals(Utils.ApprovalStages.NOM.name())) {
            mobileRequestEntity.setSanctionType("5");

        } else if (module.equals(Utils.ApprovalStages.DPR.name())) {
            mobileRequestEntity.setSanctionType("8");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "dprLabel"));

        } else if (module.equals(Utils.ApprovalStages.TES.name())) {
            mobileRequestEntity.setSanctionType("3");

        } else if (module.equals(Utils.ApprovalStages.FB.name())) {
            mobileRequestEntity.setSanctionType("4");

        } else if (module.equals(Utils.ApprovalStages.WO.name())) {
            mobileRequestEntity.setSanctionType("18");

        }
        mobileRequestEntity.setStatus(status);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getOTPASN(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction fragmentTransaction = manager.beginTransaction();
                    Bundle bundle = new Bundle();
                    bundle.putString("detailEstimatedId", "");
                    bundle.putString("phoneNumber", Utils.getLoginDetails(context).getMobileNumber());
                    bundle.putString("winCode", winCode);
                    bundle.putString("status", status);
                    bundle.putString("sanctionType", mobileRequestEntity.getSanctionType());
                    bundle.putInt("type", 1);
                    DialogFragment otpFragment = OTPFragment.newInstance(null);
                    otpFragment.setArguments(bundle);

                    otpFragment.show(fragmentTransaction, "Dialog");
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());

            }
        });
    }

    public static void showFinancialDetailsDropdown(final Context context, String winCode, final Spinner fundTypeSpinner, final Spinner budgetHeadSpinner, final Spinner functionsSpinner, final Spinner schemeSpinner, final Spinner subSchemeSpinner) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setWinCode(winCode);
        apiService.getFinancialDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.e("response", response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    Log.e("response", response.body().toString());
//
                    ArrayList<DropdownDataEntity> funds = new Gson().fromJson(response.body().getAsJsonObject().get("funds").getAsJsonArray(), new TypeToken<List<DropdownDataEntity>>() {
                    }.getType());
                    CustomSpinnerForEoatDesiAdapter fundTypeSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, funds, context.getString(R.string.selectFund));
                    fundTypeSpinner.setAdapter(fundTypeSpinnerAdapter);

                    ArrayList<DropdownDataEntity> budgethead = new Gson().fromJson(response.body().getAsJsonObject().get("budgethead").getAsJsonArray(), new TypeToken<List<DropdownDataEntity>>() {
                    }.getType());
                    CustomSpinnerForEoatDesiAdapter budgetHeadSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, budgethead, context.getString(R.string.selectBudgetHead));
                    budgetHeadSpinner.setAdapter(budgetHeadSpinnerAdapter);

                    if (Utils.isEnabled(context, Utils.MODULES.FUNC)) {
                        ArrayList<DropdownDataEntity> function = new Gson().fromJson(response.body().getAsJsonObject().get("function").getAsJsonArray(), new TypeToken<List<DropdownDataEntity>>() {
                        }.getType());
                        CustomSpinnerForEoatDesiAdapter functionsSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, function, context.getString(R.string.selectFunctions));
                        functionsSpinner.setAdapter(functionsSpinnerAdapter);
                    }

                    ArrayList<DropdownDataEntity> scheme = new Gson().fromJson(response.body().getAsJsonObject().get("scheme").getAsJsonArray(), new TypeToken<List<DropdownDataEntity>>() {
                    }.getType());
                    CustomSpinnerForEoatDesiAdapter schemeSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, scheme, context.getString(R.string.selectScheme));
                    schemeSpinner.setAdapter(schemeSpinnerAdapter);

                    if (Utils.isEnabled(context, Utils.MODULES.SSCHM)) {
                        ArrayList<DropdownDataEntity> subSchemes = new Gson().fromJson(response.body().getAsJsonObject().get("subSchemes").getAsJsonArray(), new TypeToken<List<DropdownDataEntity>>() {
                        }.getType());
                        CustomSpinnerForEoatDesiAdapter subSchemeSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, subSchemes, context.getString(R.string.selectSubscheme));
                        subSchemeSpinner.setAdapter(subSchemeSpinnerAdapter);
                    }


                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    // Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.failed), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    public static void onConfirmation(boolean status) {
        try {
            if (status) {
                Spinner fundTypeSpinner = view2.findViewById(R.id.fundTypeSpinner);
                Spinner budgetHeadSpinner = view2.findViewById(R.id.budgetHeadSpinner);
                Spinner functionsSpinner = view2.findViewById(R.id.functionsSpinner);
                Spinner schemeSpinner = view2.findViewById(R.id.schemeSpinner);
                Spinner subSchemeSpinner = view2.findViewById(R.id.subSchemeSpinner);
                showFinancialDetailsDropdown(contextMain, wincodeMain, fundTypeSpinner, budgetHeadSpinner, functionsSpinner, schemeSpinner, subSchemeSpinner);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showConfirmationDialog(final Context context, final String status, final String module) {
        String statusLabel = "";
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
        alertDialog.setTitle("Confirmation..");
        if (status.equals("APPROVED")) {
            statusLabel = "Approve";
        } else if (status.equals("FORWARD")) {
            statusLabel = "Forward";

        } else if (status.equals("REVERTED")) {
            statusLabel = "Revert";

        } else if (status.equals("REJECTED")) {
            statusLabel = "Reject";

        } else if (status.equals("RECALL_FOR_TENDER")) {
            statusLabel = "Recall For Tender";

        }
        alertDialog.setMessage("Are you sure  want to " + statusLabel + " this?");
        alertDialog.setPositiveButton(context.getString(R.string.yes), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {

                if (status.equals("RECALL_FOR_TENDER")) {
                    sendDataForRecall(context, approvalFlowSubmissionEntity.getWinCode(), approvalFlowSubmissionEntity.getComments(), module);
                } else {
                    if (module.equals(Utils.MODULES.UDASN.name())) {
                        if (status.equals("APPROVED")) {
                            sendUdasnData(context, module);
                        } else {
                            sendData(context, module);

                        }
                    } else {
                        sendData(context, module);
                    }
                }
            }
        });
        alertDialog.setNegativeButton(context.getString(R.string.no), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        alertDialog.show();
    }

    private void sendData(final Context context, String module) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(approvalFlowSubmissionEntity));
        APIService apiService = ApiUtils.getAPIService();
        apiService.saveApprovals(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                Log.e("response", "" + response.code());
                if (response.code() == Utils.CREATED) {

                    Toast.makeText(context, context.getString(R.string.submitted), Toast.LENGTH_SHORT).show();
                    ((MainActivity) context).onBack();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {

                    Toast.makeText(context, context.getString(R.string.failed), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    private void sendUdasnData(final Context context, String module) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(commissionerSanctionEntity));
        mobileRequestEntity.setApprovalFlowObj(new Gson().toJson(approvalFlowSubmissionEntity));
        APIService apiService = ApiUtils.getAPIService();
        apiService.updateAsnorGo(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                Log.e("response", response.toString());
                if (response.code() == Utils.CREATED) {

                    Toast.makeText(context, context.getString(R.string.submitted), Toast.LENGTH_SHORT).show();
                    ((MainActivity) context).onBack();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {

                    Toast.makeText(context, context.getString(R.string.failed), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    public void show(final Context context, final String winCode, View view, final String module) {
        LayoutInflater inflater = LayoutInflater.from(context);
        commissionerSanctionEntity = new CommissionerSanctionEntity();

        view2 = inflater.inflate(R.layout.udasn_details, null);

        EditText admin_sanction_no_tv;
        final TextView admin_sanction_date_tv;
        Spinner yearOfSanction_lable_spinner;
        EditText admin_sanction_amount_ett;
        EditText asn_description_tv;
        LinearLayout document_ll;
        LinearLayout UDASNDetails;
        Button upload_btn;
        Button submit_btn;

        admin_sanction_no_tv = view2.findViewById(R.id.admin_sanction_no_tv);
        admin_sanction_date_tv = view2.findViewById(R.id.admin_sanction_date_tv);
        yearOfSanction_lable_spinner = view2.findViewById(R.id.yearOfSanction_lable_spinner);
        admin_sanction_amount_ett = view2.findViewById(R.id.admin_sanction_amount_ett);
        asn_description_tv = view2.findViewById(R.id.asn_description_tv);
        document_ll = view2.findViewById(R.id.document_ll);
        Spinner fundTypeSpinner = view2.findViewById(R.id.fundTypeSpinner);
        Spinner budgetHeadSpinner = view2.findViewById(R.id.budgetHeadSpinner);
        Spinner functionsSpinner = view2.findViewById(R.id.functionsSpinner);
        Spinner schemeSpinner = view2.findViewById(R.id.schemeSpinner);
        Spinner subSchemeSpinner = view2.findViewById(R.id.subSchemeSpinner);

        ImageView addFund = view2.findViewById(R.id.addFund);
        ImageView addBudget = view2.findViewById(R.id.addBudget);
        addFund.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showFRNameAddPopup(context, winCode, 4);
            }
        });
        addBudget.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showFRNameAddPopup(context, winCode, 1);
            }
        });


        LinearLayout functions_tr = view2.findViewById(R.id.functions_tr);
        LinearLayout sub_scheme_tr = view2.findViewById(R.id.sub_scheme_tr);

        Utils.isModuleEnabled(context, Utils.MODULES.FUNC, functions_tr);
        Utils.isModuleEnabled(context, Utils.MODULES.SSCHM, sub_scheme_tr);

        showFinancialDetailsDropdown(context, winCode, fundTypeSpinner, budgetHeadSpinner, functionsSpinner, schemeSpinner, subSchemeSpinner);


        upload_btn = view2.findViewById(R.id.upload_tv);
        submit_btn = view2.findViewById(R.id.submit_btn);
        submit_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getValidateData(context, winCode, view2, module);
            }
        });

        ArrayList<String> arrayList = Utils.getYearsDropdown();
        arrayList.add(0, "Select Year of Sanction");
        CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, arrayList);
        yearOfSanction_lable_spinner.setAdapter(adapter);


        admin_sanction_date_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction transaction = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
                getDatePicker(new Date(), transaction);

            }
        });


        upload_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showFileChooser();

            }
        });

        Utils.changeLableText(context, (ViewGroup) view2, null);

        UDASNDetails = ((LinearLayout) view);
        UDASNDetails.removeAllViews();
        UDASNDetails.addView(view2);


    }

    private void getDatePicker(final Date date, FragmentTransaction transaction) {
        DatePickerFragment picker;
        Date date1 = date;
        if (date != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            final int day = c.get(Calendar.DATE);
            final int month = c.get(Calendar.MONTH);
            final int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack(new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {
                    Calendar c = Calendar.getInstance();
                    c.set(i, i1, i2);
                    Date date2 = Calendar.getInstance().getTime();
                    if (c.getTime().after(date2)) {
                        Toast.makeText(contextMain, R.string.select_proper_date, Toast.LENGTH_SHORT).show();
                        FragmentTransaction transaction = ((FragmentActivity) contextMain).getSupportFragmentManager().beginTransaction();
                        getDatePicker(c.getTime(), transaction);
                    } else {
                        String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(c.getTime());

                        TextView admin_sanction_date_tv = view2.findViewById(R.id.admin_sanction_date_tv);
                        admin_sanction_date_tv.setText(date_str);
                    }
                    selectedDate = c.getTime();
                }

            });
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        } else {
            picker = new DatePickerFragment();
            picker.setCallBack(new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {
                    Calendar c = Calendar.getInstance();
                    c.set(i, i1, i2);
                    Date date2 = Calendar.getInstance().getTime();
                    if (c.getTime().after(date2)) {
                        Toast.makeText(contextMain, R.string.select_proper_date, Toast.LENGTH_SHORT).show();
                        FragmentTransaction transaction = ((FragmentActivity) contextMain).getSupportFragmentManager().beginTransaction();
                        getDatePicker(c.getTime(), transaction);
                    } else {
                        String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(c.getTime());

                        TextView admin_sanction_date_tv = view2.findViewById(R.id.admin_sanction_date_tv);
                        admin_sanction_date_tv.setText(date_str);

                    }
                    selectedDate = c.getTime();
                }

            });
        }
        picker.show(transaction, "dialog");
    }

    private boolean getValidateData(Context context, String winCode, View view2, String module) {

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);


        EditText admin_sanction_no_tv;
        final TextView admin_sanction_date_tv;
        Spinner yearOfSanction_lable_spinner;
        EditText admin_sanction_amount_ett;
        EditText asn_description_tv;
        LinearLayout document_ll;
        LinearLayout UDASNDetails;
        Button upload_btn;

        admin_sanction_no_tv = view2.findViewById(R.id.admin_sanction_no_tv);
        admin_sanction_date_tv = view2.findViewById(R.id.admin_sanction_date_tv);
        yearOfSanction_lable_spinner = view2.findViewById(R.id.yearOfSanction_lable_spinner);
        admin_sanction_amount_ett = view2.findViewById(R.id.admin_sanction_amount_ett);
        asn_description_tv = view2.findViewById(R.id.asn_description_tv);
        document_ll = view2.findViewById(R.id.document_ll);
        upload_btn = view2.findViewById(R.id.upload_tv);
        Spinner fundTypeSpinner = view2.findViewById(R.id.fundTypeSpinner);
        Spinner budgetHeadSpinner = view2.findViewById(R.id.budgetHeadSpinner);
        Spinner functionsSpinner = view2.findViewById(R.id.functionsSpinner);
        Spinner schemeSpinner = view2.findViewById(R.id.schemeSpinner);
        Spinner subSchemeSpinner = view2.findViewById(R.id.subSchemeSpinner);

        commissionerSanctionEntity.setAdminSanctionDate(new Date().getTime());
        commissionerSanctionEntity.setCurrentStatus("APPROVED");


        if (admin_sanction_no_tv.getText().toString().isEmpty()) {
            admin_sanction_no_tv.setError(Html.fromHtml("<font color='#ffffff'>Enter " + SPHelper.getSP(context, "udAsnLabel") + " Number</font>"));
            return false;
        }

        if (admin_sanction_amount_ett.getText().toString().isEmpty()) {
            admin_sanction_amount_ett.setError(Html.fromHtml("<font color='#ffffff'>Enter " + SPHelper.getSP(context, "udAsnLabel") + " Amount</font>"));
            return false;
        }
        if (asn_description_tv.getText().toString().isEmpty()) {
            asn_description_tv.setError(Html.fromHtml("<font color='#ffffff'>Enter " + SPHelper.getSP(context, "udAsnLabel") + " description</font>"));
            return false;
        }
        if (selectedDate == null) {
            Toast.makeText(context, context.getString(R.string.select_date), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (yearOfSanction_lable_spinner.getSelectedItemPosition() == 0) {
            Toast.makeText(context, context.getString(R.string.selectYOS), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (fundTypeSpinner.getSelectedItemPosition() == 0) {
            Toast.makeText(context, context.getString(R.string.selectFund), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (budgetHeadSpinner.getSelectedItemPosition() == 0) {
            Toast.makeText(context, context.getString(R.string.selectBudgetHead), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (schemeSpinner.getSelectedItemPosition() == 0) {
            Toast.makeText(context, context.getString(R.string.selectScheme), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (functionsSpinner.getSelectedItemPosition() != 0) {
            try {
                commissionerSanctionEntity.setFunctionCode(functionsSpinner.getSelectedItem().toString().split("-")[0]);
                commissionerSanctionEntity.setFunction(functionsSpinner.getSelectedItem().toString().split("-")[1]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (subSchemeSpinner.getSelectedItemPosition() != 0) {
            try {
                commissionerSanctionEntity.setSubSchemeCode(subSchemeSpinner.getSelectedItem().toString().split("-")[0]);
                commissionerSanctionEntity.setSubScheme(subSchemeSpinner.getSelectedItem().toString().split("-")[1]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


        commissionerSanctionEntity.setFundCode(fundTypeSpinner.getSelectedItem().toString().split("-")[0]);
        commissionerSanctionEntity.setFund(fundTypeSpinner.getSelectedItem().toString().split("-")[1]);
        commissionerSanctionEntity.setBudgetCode(budgetHeadSpinner.getSelectedItem().toString().split("-")[0]);
        commissionerSanctionEntity.setBudget(budgetHeadSpinner.getSelectedItem().toString().split("-")[1]);
        commissionerSanctionEntity.setSchemeCode(schemeSpinner.getSelectedItem().toString().split("-")[0]);
        commissionerSanctionEntity.setScheme(schemeSpinner.getSelectedItem().toString().split("-")[1]);

        commissionerSanctionEntity.setUdAsnNumber(admin_sanction_no_tv.getText().toString());
        commissionerSanctionEntity.setUdAsnAmount(Double.parseDouble(admin_sanction_amount_ett.getText().toString()));
        commissionerSanctionEntity.setAdminSanctioned(true);
        commissionerSanctionEntity.setAdminSanctionBy(loginDetails.getEmployeeName());
        commissionerSanctionEntity.setUdAsnyearOfSanction("" + yearOfSanction_lable_spinner.getSelectedItem());
        commissionerSanctionEntity.setYearOfSanction("" + yearOfSanction_lable_spinner.getSelectedItem());
        commissionerSanctionEntity.setUdAsndescription("" + asn_description_tv.getText().toString());
        commissionerSanctionEntity.setDescription("" + asn_description_tv.getText().toString());
        commissionerSanctionEntity.setUdAsnDate(selectedDate.getTime());
        commissionerSanctionEntity.setUdAsnFile(base64);
        commissionerSanctionEntity.setFileExtension(extension);

        commissionerSanctionEntity.setUlbId(InternalWorkAprrovalViewFragment.ulbId);
        commissionerSanctionEntity.setUlbGradeId(InternalWorkAprrovalViewFragment.ulbGradeId);
        commissionerSanctionEntity.setSpecialType(InternalWorkAprrovalViewFragment.specialType);
        commissionerSanctionEntity.setWinCode(winCode);

        approvalFlowSubmissionEntity.setWinCode(winCode);
        approvalFlowSubmissionEntity.setType(module);
        approvalFlowSubmissionEntity.setStatus(status);

        showConfirmationDialog(context, status, module);


        return true;
    }

    private void showFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        //    intent.addCategory(Intent.CATEGORY_OPENABLE);

        try {
            ((Activity) contextMain).startActivityForResult(intent, Utils.UPLOAD_FILE);
        } catch (android.content.ActivityNotFoundException ex) {
            // Potentially direct the user to the Market with a Dialog
            Toast.makeText(contextMain, "Please install a File Manager.",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void sendDataForRecall(final Context context, String winCode, final String comments, final String module) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        if (module.equals(Utils.MODULES.TES)) {
            mobileRequestEntity.setType(1);
        } else if (module.equals(Utils.MODULES.FB)) {
            mobileRequestEntity.setType(2);

        } else if (module.equals(Utils.MODULES.NOM)) {
            mobileRequestEntity.setType(3);

        }
        // mobileRequestEntity.setEngineerSignature(approvalEntity.getSignature());
        mobileRequestEntity.setComments(comments);
        Log.w("********Send data : ", "" + mobileRequestEntity.toString());
        apiService.sendTESRecallData(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                Log.w("********receive data : ", "" + response.toString());
                if (response.code() == Utils.OK) {
//                    Log.w("********receive data : ", "" + response.body().toString());
                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

                    Toast.makeText(context, context.getString(R.string.submitted), Toast.LENGTH_SHORT).show();
                    ((MainActivity) context).onBack();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    // Utils.sessionExpired(context,""+msg);
                } else {

                    Toast.makeText(context, context.getString(R.string.failed), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    private void showFRNameAddPopup(Context context, String winCode, int type) {
        FragmentTransaction transaction = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
        wincodeMain = winCode;

        AlertDailogForFRNameAddFragment dialog = AlertDailogForFRNameAddFragment.newInstance(
                context.getString(R.string.confirmation_message), winCode, true, type, context, null);
        Bundle bundle = new Bundle();
        bundle.putString("wincode", winCode);
        bundle.putBoolean("isFromASN", true);
        bundle.putInt("type", type);

        dialog.setArguments(bundle);
        dialog.show(transaction, "dialog");
    }
}
