package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.LOATemplateEntity;
import com.leadwinner.gpms_upsida.dao.entity.LOAViewDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * The type Work order view.
 *
 * @author Parvez
 * @version 1.0
 * @since 29 -06-2020 The type Work order view.
 */


public class WorkOrderView extends Fragment implements View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener,
        OTPFragment.OTPDialogListener {

    private static long dateInlong;
    private static String workOrderDate = "";
    private static String workOrderNumber = "";
    private static String workOrderDescrption = "";
    private static int woTemplateId;
    private final int selectedTemplatePosition = 0;
    /**
     * The Api service.
     */
    APIService apiService;
    /**
     * The Login details.
     */
    LoginResponseEntity loginDetails;
    /**
     * The Maincontainer.
     */
    LinearLayout Maincontainer;
    /**
     * The View.
     */
    View view;
    /**
     * The Loa view.
     */
    WebView loaView;
    private View rootView;
    private Context context;
    private EditText roc_et;
    private TextView date_tv;
    private EditText desc_et;
    private ImageView commissioner_signature_iv;
    private Button generate_WO_btn;
    private ProgressBar progressBar;
    private LOAViewDetailsEntity workOrderDetailsEntity;
    private Date date;
    private String winCode;
    private LOAViewDetailsEntity sendworkOrderDetailsEntity;
    private ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity;
    private boolean loaSignatureCaptured = false;
    private Date date1;
    private ProgressDialog progressDialog;
    private TextView tv_additional_info;
    private String workOrderFormat;
    private String tempworkOrderFormat;
    private double estimatedAmount = 0;
    private boolean isWOApproved;
    private boolean isFromList = false;
    private TextView edit_btn;
    private LinearLayout loa_view_ll;
    private Spinner loa_template_sp;
    private List<LOATemplateEntity> loaTemplateEntities;
    private boolean isFirstTime = true;

    /**
     * Gets work order date.
     *
     * @return the work order date
     */
    public static long getWorkOrderDate() {
        return dateInlong;
    }

    /**
     * Gets work order number.
     *
     * @return the work order number
     */
    public static String getWorkOrderNumber() {
        return workOrderNumber;
    }

    /**
     * Gets work order descrption.
     *
     * @return the work order descrption
     */
    public static String getWorkOrderDescrption() {
        return workOrderDescrption;
    }

    /**
     * Gets wo template id.
     *
     * @return the wo template id
     */
    public static int getWoTemplateId() {
        return woTemplateId;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.loa_approve_page, container, false);
            Maincontainer = rootView.findViewById(R.id.layout_root);


            context = getActivity();
            apiService = ApiUtils.getAPIService();
            loginDetails = Utils.getLoginDetails(context);
            loaView = rootView.findViewById(R.id.loaView);


            roc_et = rootView.findViewById(R.id.roc_et);
            date_tv = rootView.findViewById(R.id.date_tv);

            tv_additional_info = rootView.findViewById(R.id.tv_additional_info);
            TextView dateTitle = rootView.findViewById(R.id.date_title);
            TextView numberTv = rootView.findViewById(R.id.number_tv);
            numberTv.setText(context.getString(R.string.wo_no));
            dateTitle.setText(context.getString(R.string.wo_date));
            winCode = requireArguments().getString("win_code");

            edit_btn = rootView.findViewById(R.id.edit_btn);
            TextView loa_template_tv = rootView.findViewById(R.id.loa_template_tv);
            loa_template_tv.setText(R.string.select_wo);
            edit_btn.setVisibility(View.VISIBLE);

            desc_et = rootView.findViewById(R.id.desc_et);
            loa_view_ll = rootView.findViewById(R.id.loa_view_ll);
            loa_template_sp = rootView.findViewById(R.id.loa_template_sp);

            if (getArguments() != null && getArguments().containsKey("estimatedAmount")) {
                estimatedAmount = getArguments().getDouble("estimatedAmount");
            }

            if (getArguments() != null && getArguments().containsKey("isFromList")) {
                isFromList = getArguments().getBoolean("isFromList");
            }
            if (getArguments() != null && getArguments().containsKey("woTemplateId")) {
                woTemplateId = getArguments().getInt("woTemplateId");
            }
            if (getArguments() != null && getArguments().containsKey("isForWOCreate")) {
                edit_btn.setVisibility(View.GONE);
                woTemplateId = 0;
                try {
                    ((MainActivity) context).setRequired(true);
                    ((MainActivity) context).setModuleName(Utils.MODULES.WO.name());
                    Utils.getCommonHeaders(context, winCode, roc_et);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            desc_et.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void afterTextChanged(Editable editable) {
                    tv_additional_info.setText(editable.toString());

                    if (tempworkOrderFormat != null) {
                        workOrderFormat = tempworkOrderFormat.replace("@Work_Order_Number", editable.toString())
                                .replace("@Work_Order_Date", workOrderDate)
                                .replace("@Work_Order_Description", workOrderNumber);

                        workOrderDescrption = String.valueOf(editable);


                    }

                }
            });
            roc_et.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void afterTextChanged(Editable editable) {


                    if (tempworkOrderFormat != null) {
                        workOrderFormat = tempworkOrderFormat.replace("@Work_Order_Number", editable.toString())
                                .replace("@Work_Order_Date", workOrderDate)
                                .replace("@Work_Order_Description", workOrderDescrption);

                        if (workOrderNumber == null) {
                            workOrderNumber = String.valueOf(workOrderDetailsEntity.getWorkOrderNumber());
                        }
                        workOrderNumber = String.valueOf(editable);
                        refreshWebview(workOrderFormat);

                    }

                }
            });


            commissioner_signature_iv = (ImageView) rootView.findViewById(R.id.commissioner_signature_iv);

            generate_WO_btn = (Button) rootView.findViewById(R.id.generate_loa_btn);
            generate_WO_btn.setText(getString(R.string.create_workorder));
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
//			isWOApproved = getArguments().getBoolean("iswoApproved");
            sendRequestForWoData();
            date = new Date();

            sendworkOrderDetailsEntity = new LOAViewDetailsEntity();
            sendworkOrderDetailsEntity.setWorkOrderDate(date.getTime());
            date_tv.setOnClickListener(this);

            edit_btn.setOnClickListener(this);
            generate_WO_btn.setOnClickListener(this);
            commissioner_signature_iv.setOnClickListener(this);
        }
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.work_order));
        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
            commissioner_signature_iv.setVisibility(View.GONE);
        } else {
            commissioner_signature_iv.setVisibility(View.VISIBLE);
        }
        addMenuItem();
        return rootView;

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) requireActivity()).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*
     * In this method we are requesting for selected Work Order Format by -
     * sending winCode,woTemplateId,designationName.
     * */
    private void getWorkOrderFormat() {
        progressBar.setVisibility(View.VISIBLE);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setWinCode(winCode);
        mobileRequestEntity.setForView(false);
        mobileRequestEntity.setDesignationName(loginDetails.getDesignation());
        mobileRequestEntity.setWoTemplateId(woTemplateId);
        mobileRequestEntity.setEmployeeDesignationId(loginDetails.getEmployeeDesignationId());
        apiService.getWorkOrderFormat(mobileRequestEntity).enqueue(new Callback<JsonElement>() {

            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    String laoView = Objects.requireNonNull(response.body()).getAsString();
                    try {


                        workOrderFormat = laoView.replace("projectsimages/", HttpHelper.IMAGE_URL);
                        workOrderDate = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                        tempworkOrderFormat = workOrderFormat;
                        workOrderFormat = workOrderFormat.replace("@Work_Order_Date", workOrderDate);

                        workOrderFormat = workOrderFormat.replace("@Work_Order_Description", "");


                        if (workOrderDetailsEntity != null && workOrderDetailsEntity.getWorkOrderNumber() != null) {
                            workOrderFormat = workOrderFormat.replace("@Work_Order_Number", workOrderDetailsEntity.getWorkOrderNumber());
                            workOrderNumber = workOrderDetailsEntity.getWorkOrderNumber();
                        } else {
                            workOrderFormat = workOrderFormat.replace("@Work_Order_Number", "");
                            workOrderNumber = "";
                        }


                        showWebView(workOrderFormat);


                        //  loaView.loadUrl("javascript:document.body.style.marginBottom=document.body.style.marginBottom= '0px'");


                        String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                        if (workOrderDetailsEntity.getWorkOrderDate() != 0) {
                            date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(workOrderDetailsEntity.getWorkOrderDate()));
                        } else {
                            date_tv.setText(date_str);

                        }
                        Maincontainer.removeAllViews();
                        Maincontainer.removeAllViewsInLayout();

                        if (!workOrderDetailsEntity.isWOApproved() &&
                                workOrderDetailsEntity.getNextApproverEmployeeId() != null &&
                                workOrderDetailsEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
                            loa_template_sp.setEnabled(true);

                            if (getArguments() != null && getArguments().containsKey("isForWOCreate")) {

                                loa_template_sp.setEnabled(true);
                                if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
                                    //validateData();
                                    edit_btn.setVisibility(View.GONE);
                                    generate_WO_btn.setVisibility(View.VISIBLE);
                                    view = CreateApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.WO.name(), winCode, estimatedAmount, (ViewGroup)
                                            Maincontainer, 2, "CREATE WORKORDER");
                                }
                            } else if (getArguments() != null && getArguments().containsKey("isFromApprovedStage")) {

                                if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
                                    edit_btn.setVisibility(View.GONE);
                                    generate_WO_btn.setVisibility(View.GONE);
                                    ((MainActivity) context).setFromFarwordApproved(true);
                                    ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.WO.name(), winCode, estimatedAmount, (ViewGroup)
                                            Maincontainer, 1, "SUBMIT");
                                }


                            } else {
                                if (edit_btn.getVisibility() == View.VISIBLE) {
                                    Maincontainer.setVisibility(View.VISIBLE);

                                    if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
                                        edit_btn.setVisibility(View.VISIBLE);
                                        generate_WO_btn.setVisibility(View.GONE);
                                        ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.WO.name(), winCode, estimatedAmount, (ViewGroup)
                                                Maincontainer, 1, "SUBMIT");

                                    }
                                } else {
                                    generate_WO_btn.setVisibility(View.VISIBLE);
                                    edit_btn.setVisibility(View.GONE);
                                }

                            }

                        } else {
                            edit_btn.setVisibility(View.GONE);
                            generate_WO_btn.setVisibility(View.GONE);
                            Maincontainer.setVisibility(View.GONE);
                            loa_template_sp.setEnabled(false);
                            roc_et.setEnabled(false);
                            desc_et.setEnabled(false);
                            date_tv.setEnabled(false);
                            loa_template_sp.setEnabled(false);
                            commissioner_signature_iv.setEnabled(false);

                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = getString(R.string.session_expired);
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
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
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }


    private void populateDate() {
        try {
            ((MainActivity) context).setToolbarTitle("" + workOrderDetailsEntity.getWinCode());

            if (workOrderDetailsEntity.getWorkOrderNumber() != null) {
                roc_et.setText(workOrderDetailsEntity.getWorkOrderNumber());
            }
            if (workOrderDetailsEntity.getWorkOrderDescription() != null) {
                desc_et.setText(workOrderDetailsEntity.getWorkOrderDescription());
            }

            String dateStr = DateAndTimeUtils.getTotalDateFormatted(workOrderDetailsEntity.getWorkOrderDate());
            date1 = DateAndTimeUtils.getFormattedDateFromLongToDate(workOrderDetailsEntity.getWorkOrderDate());
            date_tv.setText(Html.fromHtml("<b>" + dateStr + "</b>"));

            if (workOrderDetailsEntity.getWoSignature() != null) {
                Picasso.get().load(HttpHelper.IMAGE_URL + workOrderDetailsEntity.getWoSignature())
                        .placeholder(R.drawable.ic_loading).into(commissioner_signature_iv);
            }
            if (workOrderDetailsEntity.getWorkOrderDescription() != null) {
                tv_additional_info.setVisibility(View.VISIBLE);
                tv_additional_info.setText(Html.fromHtml("\t " + workOrderDetailsEntity.getWorkOrderDescription()));
            }


        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }


    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
        int id = v.getId();
        if (id == R.id.date_tv) {
            getDatePickerForFromDate(date, transaction);
        } else if (id == R.id.generate_loa_btn) {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                if (generate_WO_btn.getText().toString().equals(getString(R.string.save))) {

                    validateData();

                } else {
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_WO_CREATE)) {
                        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name()) && !isWOApproved) {
                            final EditText comments_et = (EditText) view.findViewById(R.id.comments_et);
                            approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData(winCode, Utils.ApprovalStages.WO.name(), context, comments_et);
                            if (approvalFlowSubmissionEntity != null) {
                                sendworkOrderDetailsEntity.setNextApproverEmployeeId(approvalFlowSubmissionEntity.getNextApproverEmployeeId());
                                sendworkOrderDetailsEntity.setComments(approvalFlowSubmissionEntity.getComments());

                                validateData();
                            }
                        } else {
                            validateData();
                        }
                    } else {
                        Toast.makeText(getActivity(), getString(R.string.permission_denied), Toast.LENGTH_SHORT).show();

                    }
                }

            } else {
                Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            }
        } else if (id == R.id.commissioner_signature_iv) {
            Intent intent = new Intent(context, SignatureActivity.class);
            startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
        } else if (id == R.id.edit_btn) {
            generate_WO_btn.setVisibility(View.VISIBLE);
            generate_WO_btn.setText(getString(R.string.save));
            edit_btn.setVisibility(View.GONE);
            Maincontainer.setVisibility(View.GONE);
            roc_et.setEnabled(true);
            desc_et.setEnabled(true);
            date_tv.setEnabled(true);
            loa_template_sp.setEnabled(true);
        }
    }

    private void validateData() {

        sendworkOrderDetailsEntity.setWinCode(winCode);
        if (!roc_et.getText().toString().isEmpty()) {
            sendworkOrderDetailsEntity.setWorkOrderNumber(roc_et.getText().toString());
        } else {
            Toast.makeText(context, getString(R.string.enter_roc), Toast.LENGTH_SHORT).show();
            return;
        }
        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {

        } else {
            if (!loaSignatureCaptured) {
                Toast.makeText(context, getString(R.string.signature_req), Toast.LENGTH_SHORT).show();
                return;
            }
        }


        if (date1 != null) {
            sendworkOrderDetailsEntity.setWoDateComment("");
        } else {
            Toast.makeText(context, getString(R.string.select_date), Toast.LENGTH_SHORT).show();
            return;
        }
        String bdate = DateAndTimeUtils.getStatusHistoryFormattedDate(date1);
        String tdate = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
        Log.e("date ", bdate + "  " + tdate);
        if (!bdate.equals(tdate) && sendworkOrderDetailsEntity.getWoDateComment() != null && sendworkOrderDetailsEntity.getWoDateComment().isEmpty()) {
            Toast.makeText(context, getString(R.string.select_date), Toast.LENGTH_SHORT).show();
        }


        sendworkOrderDetailsEntity.setWorkOrderDescription(desc_et.getText().toString());
        sendworkOrderDetailsEntity.setWoTemplateId(woTemplateId);
        sendworkOrderDetailsEntity.setWorkOrderDate(date1.getTime());


        showConfirmationDialog();
    }

    private void showConfirmationDialog() {
        FragmentTransaction transaction = Objects.requireNonNull(getActivity())
                .getSupportFragmentManager().beginTransaction();
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                WorkOrderView.this);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            if (approvalFlowSubmissionEntity != null && approvalFlowSubmissionEntity.isHasOTP()) {
                getOtp();
            } else {
                if (generate_WO_btn.getText().toString().equals(getString(R.string.save))) {
                    updateWorkOrderFormat();

                } else {
                    sendWorkOrderData();
                }

            }
        }
    }

    private void getOtp() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getOTPData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
            //checked_iv.setEnabled(true);

        }
    }

    private void getOTPData() {
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setType(5);
        mobileRequestEntity.setSanctionType("18");
        mobileRequestEntity.setStatus("SUBMITTED");
        apiService.getOTPASN(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {

                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction fragmentTransaction = manager.beginTransaction();
                    Bundle bundle = new Bundle();
                    bundle.putString("detailEstimatedId", "");
                    bundle.putString("phoneNumber", loginDetails.getMobileNumber());
                    bundle.putString("winCode", winCode);
                    bundle.putString("sanctionType", "18");
                    bundle.putString("status", "SUBMITTED");
                    bundle.putInt("type", 5);
                    DialogFragment otpFragment = OTPFragment.newInstance(WorkOrderView.this);
                    otpFragment.setArguments(bundle);
                    otpFragment.show(fragmentTransaction, "Dialog");

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = getString(R.string.session_expired);
                    try {
                        if (response.errorBody() != null) msg = response.errorBody().string();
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

    @Override
    public void onFinishedOTPDialog(String otp, boolean status) {
        if (status) {

            sendWorkOrderData();

        }
    }

    private void sendWorkOrderData() {
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(sendworkOrderDetailsEntity));
        mobileRequestEntity.setMilestoneAbbrevationLabel("" + SPHelper.getSP(context, "milestoneAbbrevationLabel"));
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.createWorkOrder(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    Toast.makeText(context,
                            context.getString(R.string.WO_generate_successfully), Toast.LENGTH_SHORT)
                            .show();
                    //   UnreadCountDAO.getUpdateLoaCount(context, SPHelper.getSP(context, "empDesgId"));

                  /*  LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context.getContentResolver(), loginDetails.getEmployeeDesignationId());
                    int count = unreadCountEntity.getToBeGeneratedWOCount();
                    UnreadCountDAO.updateUnreadCount(context.getContentResolver(), Utils.ReadStatusType.WO_RECORD, loginDetails.getEmployeeDesignationId(), --count);
                    Utils.requestForCounts(context, context.getContentResolver());
*/
                    Objects.requireNonNull(getActivity()).getSupportFragmentManager().popBackStackImmediate();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            String encodedImageSign = Utils.convertToBase64Sign(path);

            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
                sendworkOrderDetailsEntity.setWorkOrderSignature(null);
            } else {
                sendworkOrderDetailsEntity.setWorkOrderSignature(encodedImageSign);
            }

            commissioner_signature_iv.setImageDrawable(sign);
            loaSignatureCaptured = true;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }


    private void getDatePickerForFromDate(final Date date, FragmentTransaction transaction) {
        DatePickerFragment picker = null;
        if (date != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            int day = c.get(Calendar.DATE);
            int month = c.get(Calendar.MONTH);
            int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack((datePicker, year1, month1, dayOfMonth) -> {
                Calendar c1 = Calendar.getInstance();
                c1.set(year1, month1, dayOfMonth);
                date1 = c1.getTime();
                long dateLong = date.getTime();
                if (date1.before(date)) {
                    reasonAlertDialog(date1, dateLong);
                } else if (date1.after(new Date())) {
                    FragmentTransaction transaction1 = Objects.requireNonNull(getActivity()).getSupportFragmentManager().beginTransaction();
                    getDatePickerForFromDate(date, transaction1);
                } else if (date1 != null && DateAndTimeUtils.getStatusHistoryFormattedDate(date).equals(DateAndTimeUtils.getStatusHistoryFormattedDate(date1))) {
                    String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                    date_tv.setText(Html.fromHtml("<b>" + date_str + "</b>"));
                    try {
                        workOrderFormat = tempworkOrderFormat.replace("@Work_Order_Number", date_str)
                                .replace("@Work_Order_Date", workOrderNumber)
                                .replace("@Work_Order_Description", workOrderDescrption);

                        refreshWebview(workOrderFormat);
                        workOrderDate = date_str;
                        dateInlong = date1.getTime();
                        sendworkOrderDetailsEntity.setWorkOrderDate(date1.getTime());
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                }
            });
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        }
        if (picker != null) picker.show(transaction, "dialog");
    }

    private void reasonAlertDialog(final Date date, final long dateLong) {
        LayoutInflater li = LayoutInflater.from(context);
        View promptsView = li.inflate(R.layout.loa_comment_dialog, null);

        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                context);

        // set prompts.xml to alertdialog builder
        alertDialogBuilder.setView(promptsView);

        final EditText userInput = (EditText) promptsView
                .findViewById(R.id.reason_et);

        // set dialog message
        alertDialogBuilder
                .setCancelable(false)
                .setPositiveButton("OK",
                        (dialog, id) -> {
                            // get user input and set it to result
                            // edit text
                            if (!userInput.getText().toString().isEmpty()) {
                                dateInlong = date.getTime();
                                String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                                sendworkOrderDetailsEntity.setWorkOrderDate(date.getTime());
                                sendworkOrderDetailsEntity.setWoDateComment(userInput.getText().toString());
                                sendworkOrderDetailsEntity.setWoTemplateId(woTemplateId);
                                date_tv.setText(Html.fromHtml("<b>" + date_str + "</b>"));
                                try {
                                    workOrderFormat = tempworkOrderFormat.replace("@Work_Order_Number", workOrderNumber)
                                            .replace("@Work_Order_Date", date_str)
                                            .replace("@Work_Order_Description", workOrderDescrption);
                                    refreshWebview(workOrderFormat);
                                    workOrderDate = date_str;
                                } catch (Exception e) {
                                    Log.e(Utils.EXCEPTION, e.toString());
                                }
                            } else {
                                Toast.makeText(context, "Please enter reason", Toast.LENGTH_SHORT)
                                        .show();
                                reasonAlertDialog(date, dateLong);
                            }
                        })
                .setNegativeButton("Cancel",
                        (dialog, id) -> dialog.cancel());

        // create alert dialog
        AlertDialog alertDialog = alertDialogBuilder.create();

        alertDialog.setOnDismissListener(dialogInterface -> {
//				date_tv.setText("");

        });
        // show it
        alertDialog.show();

    }


    @Override
    public void onStop() {
        if (((MainActivity) getActivity()) != null) {
            ((MainActivity) getActivity()).toolbar.getMenu().clear();
        }
        setHasOptionsMenu(false);
        super.onStop();
    }


    public void addMenuItem() {
        AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel
                (context, winCode, Utils.MODULES.INCP.name(), R.menu.alerts_messages);

    }

    /**
     * Show web view.
     *
     * @param loaString the loa string
     */
    public void showWebView(String loaString) {
        loaView.stopLoading();
        loaView.removeAllViewsInLayout();
        loaView.setWebViewClient(new WebViewClient() {
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }

            public void onPageFinished(WebView view, String url) {

            }

            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                Toast.makeText(context, "Page Load Error" + description, Toast.LENGTH_SHORT).show();

            }
        });
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP)
            loaView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
        loaView.getSettings().setJavaScriptEnabled(true);
        loaView.getSettings().setLoadsImagesAutomatically(true);
        loaView.getSettings().setDomStorageEnabled(true);
        loaView.loadDataWithBaseURL("", loaString, "text/html", "UTF-8", null);
    }

    /**
     * Refresh webview.
     *
     * @param loaString the loa string
     */
    public void refreshWebview(final String loaString) {
        //  loaView.loadData(loaString, "text/html; charset=utf-8", "UTF-8");
        Handler handler = new Handler();
        handler.postDelayed(() -> loaView.loadDataWithBaseURL("", loaString, "text/html", "UTF-8", null), 10);

    }

    /**
     * Gets all templates.
     */
    public void getAllTemplates() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setWoTemplateId(woTemplateId);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getWorkOrderTemplateList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    JsonObject jsonObject = null;
                    if (response.body() != null) {
                        jsonObject = response.body().getAsJsonObject();
                    }
                    if (jsonObject != null) {
                        loaTemplateEntities = new Gson().fromJson(jsonObject.get("results").getAsJsonArray(), new TypeToken<List<LOATemplateEntity>>() {
                        }.getType());
                    }
                    final List<String> woTemplateList = new ArrayList<>();
                    final List<Integer> woTemplateIdsList = new ArrayList<>();
                    woTemplateList.add("Select WO Template");
                    for (LOATemplateEntity entity : loaTemplateEntities) {

                        woTemplateList.add(entity.getName());
                        woTemplateIdsList.add(entity.getId());


                    }
                    CustomSpinnerForEoatDesiAdapter loaTemplateListAdapter = new CustomSpinnerForEoatDesiAdapter(context, woTemplateList);
                    loa_template_sp.setAdapter(loaTemplateListAdapter);

                    if (woTemplateIdsList.contains(woTemplateId)) {
                        loa_template_sp.setSelection(woTemplateIdsList.indexOf(woTemplateId) + 1);

                    }
                    loa_template_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                            LOATemplateEntity loaTemplateEntity = new LOATemplateEntity();
                            if (loa_template_sp.getSelectedItemPosition() == 0) {
                                loaTemplateEntity.setId(0);
                                loaTemplateEntity.setName(null);
                                generate_WO_btn.setEnabled(false);
                                generate_WO_btn.setBackgroundColor(getResources().getColor(R.color.grey));

                            } else {
                                loaTemplateEntity.setId(loaTemplateEntities.get(loa_template_sp.getSelectedItemPosition() - 1).getId());
                                loaTemplateEntity.setName(loaTemplateEntities.get(loa_template_sp.getSelectedItemPosition() - 1).getName());
                                woTemplateId = loaTemplateEntity.getId();
                                loa_view_ll.setVisibility(View.VISIBLE);
//								edit_btn.setVisibility(View.VISIBLE);
                                generate_WO_btn.setEnabled(true);
                                generate_WO_btn.setBackgroundColor(getResources().getColor(R.color.blue));
                                if (!isFromList) {
                                    roc_et.setEnabled(true);
                                    desc_et.setEnabled(true);
                                    date_tv.setEnabled(true);
//									edit_btn.setVisibility(View.GONE);
                                } else {
                                    roc_et.setEnabled(false);
                                    desc_et.setEnabled(false);
                                    date_tv.setEnabled(false);
                                    date_tv.setEnabled(false);
                                }
                                sendRequestForWoData();
                                getWorkOrderFormat();

                            }
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });
                    loa_template_sp.setEnabled(!isFromList);


                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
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
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    /*
     * In this method we are requesting for Workorder template id if Workorder is already created .
     * with that template id we are going to auto populate the selected template in the dropdown
     * */
    private void sendRequestForWoData() {
        progressBar.setVisibility(View.VISIBLE);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        apiService.getWorkOrderView(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    workOrderDetailsEntity = new Gson().fromJson(Objects.requireNonNull(response.body()).getAsJsonObject().get("response").getAsJsonObject(), new TypeToken<LOAViewDetailsEntity>() {
                    }.getType());

                    if (workOrderDetailsEntity != null) {
                        if (isFirstTime) {
                            if (workOrderDetailsEntity.getWoTemplateId() != null) {
                                woTemplateId = workOrderDetailsEntity.getWoTemplateId();
                                isWOApproved = workOrderDetailsEntity.isWOApproved();
                            }

                            getAllTemplates();
                            isFirstTime = false;
                        }

                        populateDate();

                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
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
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    /*
     * In this method we are updating the Work Order.
     * */
    private void updateWorkOrderFormat() {
        progressBar.setVisibility(View.VISIBLE);
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(sendworkOrderDetailsEntity));
        mobileRequestEntity.setMilestoneAbbrevationLabel("" + SPHelper.getSP(context, "milestoneAbbrevationLabel"));
        mobileRequestEntity.setWinCode(winCode);
        apiService.updateWorkOrderFormat(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("updateWorkOrderFormat", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.CREATED) {
                    edit_btn.setVisibility(View.VISIBLE);
                    generate_WO_btn.setVisibility(View.GONE);
                    Maincontainer.setVisibility(View.VISIBLE);
                    if (isFromList && true == Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
                        edit_btn.setVisibility(View.VISIBLE);
                        generate_WO_btn.setVisibility(View.GONE);
                        Maincontainer.removeAllViews();
                        Maincontainer.removeAllViewsInLayout();
                        ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.WO.name(), winCode, estimatedAmount, (ViewGroup)
                                Maincontainer, 1, "SUBMIT");

                    }
                    generate_WO_btn.setText(getString(R.string.create_workorder));
                    roc_et.setEnabled(false);
                    desc_et.setEnabled(false);
                    date_tv.setEnabled(false);
                    loa_template_sp.setEnabled(false);

                    Toast.makeText(context, getString(R.string.work_order) + " updated successfully !", Toast.LENGTH_SHORT).show();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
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
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }


}

