package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DelayReasonListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationParentEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.RevertDesignationEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DPRAllBoqViewFragment extends Fragment implements
        View.OnClickListener, Toolbar.OnMenuItemClickListener, FragmentAlertDialog.ConfirmSubmissionListener, DatePickerDialog.OnDateSetListener {

    String tempStatus = "";
    List<String> delayReasonList = new ArrayList<>();
    private View rootView;
    private TextView dprDate_tv, address_tv, workName_tv, dpr_ref_num, win_code_tv, imageHeader_tv;
    private LinearLayout mbRecords_ll, images_ll;
    private TableRow address_tr;
    private ImageView contractorSignature_iv;
    private Context context;
    private String dprRecordNum;
    private DPRFormEntity dprFormEntity;
    private HttpHelper netHelper;
    private ProgressBar progressBar;
    private View imageDivider;
    private TextView physical_status_tv, delay_reason_tv;
    private String employeeId = "-1";
    private EditText comments_et, enggName_et, contractor_name_et;
    private RelativeLayout scrutiny_rl, approval_rl, revert_rl;
    private View divider;
    private LinearLayout comment_ll;
    private Button submit_btn;
    private ImageView scrutiny_tick_mark_iv, approve_circle_iv, engineering_signature_iv, enggSignature_iv, contractor_signatur_iv;
    private ImageView approve_tick_mark_iv, resubmit_tick_mark_iv, reject_tick_mark_iv, non_relavent_tick_mark_iv;
    private String winCode, workName, status, toEmpdesignationName, toEmpName;
    private boolean hasApprove;
    private boolean hasForward;
    private boolean hasRevert;
    private ProgressDialog progressDialog;
    private Date date;
    private TextView date_tv;
    private Spinner designation_spn, employee_spn, revert_employee_spn, delay_reason_sp;
    private List<EmployeNamesListEntity> employeeNamesList = null;
    private DesignationParentEntity designationParentEntity;
    private List<RevertDesignationEntity> revertDesignationEntity;
    private String selectedDesignationId = null;
    private boolean signatureCaptured = false;
    private LinearLayout approval_flow_ll;
    private LinearLayout selection_LL;
    private LinearLayout dealy_ll;
    private List<DelayReasonListEntity> dprReasonList;
    private List<DPRFormEntity> dprFormList;
    private TextView reciever_tv, contractor_tv;
    private TextView sender_tv, enggDesignation_tv;
    private LinearLayout details_ll;
    private double estimationAmt;
    private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity;
    private LinearLayout Maincontainer;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.dpr_view_for_all_boqs, container, false);
            context = getActivity();
            dprFormEntity = new DPRFormEntity();
            dprDate_tv = (TextView) rootView.findViewById(R.id.dpr_date_tv);
            workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
            win_code_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
            dpr_ref_num = (TextView) rootView.findViewById(R.id.dpr_ref_num);
            mbRecords_ll = (LinearLayout) rootView.findViewById(R.id.mb_records_ll);
            address_tr = (TableRow) rootView.findViewById(R.id.address_tr);
            dprDate_tv = (TextView) rootView.findViewById(R.id.dpr_date_tv);
            address_tv = (TextView) rootView.findViewById(R.id.dpr_address_tv);
            reciever_tv = (TextView) rootView.findViewById(R.id.reciever_tv);
            sender_tv = (TextView) rootView.findViewById(R.id.sender_tv);
            //contractorSignature_iv = (ImageView) rootView.findViewById(R.id.contractor_signature_iv);
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            imageHeader_tv = (TextView) rootView.findViewById(R.id.image_header_tv);
            imageDivider = rootView.findViewById(R.id.image_divider);
            images_ll = (LinearLayout) rootView.findViewById(R.id.images_ll);
            physical_status_tv = (TextView) rootView.findViewById(R.id.physical_status_tv);
            delay_reason_tv = (TextView) rootView.findViewById(R.id.delay_reason_tv);
            approval_flow_ll = (LinearLayout) rootView.findViewById(R.id.approval_flow_ll);
            selection_LL = (LinearLayout) rootView.findViewById(R.id.selection_LL);
            dealy_ll = (LinearLayout) rootView.findViewById(R.id.dealy_ll);
            details_ll = (LinearLayout) rootView.findViewById(R.id.details_ll);
            Maincontainer = (LinearLayout) rootView.findViewById(R.id.container);


            context = getActivity();
            comment_ll = (LinearLayout) rootView.findViewById(R.id.comment_ll);
            scrutiny_rl = (RelativeLayout) rootView.findViewById(R.id.scrutiny_rl);
            divider = rootView.findViewById(R.id.divider);
            approval_rl = (RelativeLayout) rootView.findViewById(R.id.approve_rl);
            revert_rl = (RelativeLayout) rootView.findViewById(R.id.revert_rl);

            date_tv = (TextView) rootView.findViewById(R.id.date_tv);

            comments_et = (EditText) rootView.findViewById(R.id.comments_et);
            submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
            delay_reason_sp = (Spinner) rootView.findViewById(R.id.delay_reason_sp);

            status = getArguments().getString("status");
            dprRecordNum = getArguments().getString("dprReferenceNumber");

            designation_spn = (Spinner) rootView.findViewById(R.id.designation_spinner);
            employee_spn = (Spinner) rootView.findViewById(R.id.employee_spinner);
            revert_employee_spn = (Spinner) rootView.findViewById(R.id.revert_employee_spinner);
            designation_spn.getBackground().setColorFilter(context.getResources()
                    .getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);
            employee_spn.getBackground().setColorFilter(context.getResources()
                    .getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);
            revert_employee_spn.getBackground().setColorFilter(context.getResources()
                    .getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

            scrutiny_tick_mark_iv = (ImageView) rootView.findViewById(R.id.scrutiny_tick_mark_iv);
            approve_tick_mark_iv = (ImageView) rootView.findViewById(R.id.approve_tick_mark_iv);
            resubmit_tick_mark_iv = (ImageView) rootView.findViewById(R.id.resubmit_tick_mark_iv);
            reject_tick_mark_iv = (ImageView) rootView.findViewById(R.id.reject_tick_mark_iv);
            non_relavent_tick_mark_iv = (ImageView) rootView.findViewById(R.id.non_relevent_tick_mark_iv);

            enggDesignation_tv = (TextView) rootView.findViewById(R.id.engg_designation_tv);
            enggName_et = (EditText) rootView.findViewById(R.id.engg_name_et);
            contractor_name_et = (EditText) rootView.findViewById(R.id.contractor_name_et);
            enggSignature_iv = (ImageView) rootView.findViewById(R.id.engg_signatur_iv);
            contractor_signatur_iv = (ImageView) rootView.findViewById(R.id.contractor_signatur_iv);
            contractor_tv = (TextView) rootView.findViewById(R.id.contractor_tv);

            approve_circle_iv = (ImageView) rootView.findViewById(R.id.approve_iv);
            ImageView scrutiny_circle_iv = (ImageView) rootView.findViewById(R.id.scrutiny_iv);
            ImageView resubmit_circle_iv = (ImageView) rootView.findViewById(R.id.resubmit_iv);
            ImageView reject_circle_iv = (ImageView) rootView.findViewById(R.id.reject_iv);
            ImageView non_relevent_iv = (ImageView) rootView.findViewById(R.id.non_relevent_iv);
            engineering_signature_iv = (ImageView) rootView.findViewById(R.id.engg_signature_iv);

            engineering_signature_iv.setOnClickListener(this);
            submit_btn.setOnClickListener(this);
            scrutiny_circle_iv.setOnClickListener(this);
            scrutiny_circle_iv.setOnClickListener(this);
            approve_circle_iv.setOnClickListener(this);
            resubmit_circle_iv.setOnClickListener(this);
            reject_circle_iv.setOnClickListener(this);
            non_relevent_iv.setOnClickListener(this);
            date_tv.setOnClickListener(this);
            getDprRecords();
            getDelayReasonsList();
            Utils.changeLableName(context, (ViewGroup) rootView);
        }
        return rootView;
    }


    private void getDprRecords() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            /*GetDPRFormTask getDPRFormTask = new GetDPRFormTask();
            getDPRFormTask.execute();*/
            getDprView();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getDprView() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, dprRecordNum);
        mobileRequestEntity.setForApproval(false);
        apiService.getDPRViewData(mobileRequestEntity).enqueue(new Callback<DPRFormEntity>() {
            @Override
            public void onResponse(Call<DPRFormEntity> call, Response<DPRFormEntity> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    dprFormEntity = response.body();
                    if (dprFormEntity != null) {
                        populateData();

                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<DPRFormEntity> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }


    private void populateData() {
        //Log.w("MBViewFrag", dprFormEntity.toString());


        workName_tv.setText(dprFormEntity.getWorkName());
        win_code_tv.setText(dprFormEntity.getWinCode());
        winCode=dprFormEntity.getWinCode();
        estimationAmt = dprFormEntity.getEstimatedAmount();
        dprDate_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(dprFormEntity.getCreatedAt())));
        status = dprFormEntity.getStatus();
        if (dprFormEntity.getDprReferenceNumber() != null) {
            dpr_ref_num.setText(dprFormEntity.getDprReferenceNumber());
            ((MainActivity) context).setReferenceNumber(dprFormEntity.getDprReferenceNumber());

        } else {
            dpr_ref_num.setText(" - ");
        }
        if (dprFormEntity.getDelayReasons() != null) {
            physical_status_tv.setText(dprFormEntity.getDelayReasons());
        } else {
            physical_status_tv.setText(" - ");
        }
        if (dprFormEntity.getDelayReasonsName() != null) {
            delay_reason_tv.setText(dprFormEntity.getDelayReasonsName());
        } else {
            delay_reason_tv.setText(" - ");
        }
        if (dprFormEntity.getGpsAddress() != null) {
            address_tv.setText(dprFormEntity.getGpsAddress());
        } else {
            address_tr.setVisibility(View.GONE);
        }
        if (dprFormEntity.getCreatedByEmployeeName() != null) {
            sender_tv.setText(dprFormEntity.getCreatedByEmployeeName() + "(" + (dprFormEntity.getCreatedByEmployeeDesignation()) + ")");
            enggDesignation_tv.setText(dprFormEntity.getCreatedByEmployeeDesignation());
            enggName_et.setText("" + dprFormEntity.getCreatedByEmployeeName());
        } else {
            sender_tv.setText(" - ");
        }
        if (dprFormEntity.getContractorName() != null) {
            contractor_name_et.setText(dprFormEntity.getContractorName());
        } else {
            contractor_name_et.setText(" - ");
        }
        if (dprFormEntity.getNextApproverEmployeeName() != null) {
            reciever_tv.setText(dprFormEntity.getNextApproverEmployeeName() + "(" + (dprFormEntity.getNextApproverDesignation()) + ")");
        } else {
            reciever_tv.setText(" - ");
        }

        Picasso.get().load(HttpHelper.IMAGE_URL + dprFormEntity.getEngineerSignature())
                .placeholder(R.drawable.ic_loading).into(enggSignature_iv);

        if (dprFormEntity.getDprStatus().equals("SUBMITTED")) {
            Picasso.get().load(HttpHelper.IMAGE_URL + dprFormEntity.getContractorSignature())
                    .placeholder(R.drawable.ic_loading).into(contractor_signatur_iv);
        } else {
            contractor_signatur_iv.setVisibility(View.GONE);
            contractor_name_et.setVisibility(View.GONE);
            contractor_tv.setVisibility(View.GONE);
        }

        comments_et.setText(dprFormEntity.getDelayReasons());


        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

            if (getArguments().containsKey("isFromEdit")
                    &&!dprFormEntity.getStatus().equals("APPROVED")
                    &&loginDetails.getEmployeeDesignationId().equals(dprFormEntity.getNextApproverEmployeeId())) {
//                setScrutinyAndApproveView();
//                approval_flow_ll.setVisibility(View.VISIBLE);
                submit_btn.setVisibility(View.VISIBLE);

            } else if (!dprFormEntity.getStatus().equals("APPROVED")&&loginDetails.getEmployeeDesignationId().equals(dprFormEntity.getNextApproverEmployeeId())){
                submit_btn.setVisibility(View.GONE);
                  ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.DPR.name(), winCode, estimationAmt, (ViewGroup) Maincontainer, 1, "SUBMIT");
//                approval_flow_ll.setVisibility(View.GONE);
            }
        setDelayReason();


        showImages();
    }

    @Override
    public void onResume() {
       /* ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.approval_log);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);*/
/*
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.dpr_log_menu);
        ((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
      */
        super.onResume();

    }

    @Override
    public void onStart() {
        super.onStart();
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.dpr_log_menu);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }

    @Override
    public void onClick(View v) {
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.engg_signature_iv, () -> {
            Intent intent = new Intent(context, SignatureActivity.class);
            startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
        });

        actionsMap.put(R.id.submit_btn, () -> {
            submit_btn.setEnabled(false);
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                if (getValidateData()) {
                    showConfirmationDialog();
                }
            } else {
                Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
                submit_btn.setEnabled(true);
            }
        });

        actionsMap.put(R.id.date_tv, () -> {
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            getDatePicker(date, transaction);
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }


    private boolean getValidateData() {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

        if (!dprFormEntity.getDprStatus().equals("")) {



            if ((dprFormEntity.getDprStatus().equals("REVERTED")
                    || dprFormEntity.getDprStatus().equals("SUBMITTED")
                    || dprFormEntity.getDprStatus().equals("FORWARD")
                    || dprFormEntity.getDprStatus().equals("APPROVED"))
                    && comments_et.getText().toString().isEmpty()) {
                Toast.makeText(getActivity(), getString(R.string.please_physical_status), Toast.LENGTH_SHORT)
                        .show();
                submit_btn.setEnabled(true);
                return false;
            }


            if (!signatureCaptured) {
                submit_btn.setEnabled(true);
                Toast.makeText(getActivity(), getResources().getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
                return false;
            }
            dprFormEntity.setDelayReasons(delay_reason_sp.getSelectedItem().toString());
            // technicalSanctionEntity.setUlbId(ulbId);
            // technicalSanctionEntity.setUlbGradeId(ulbGradeId);
            // technicalSanctionEntity.setSpecialType(specialType);

            //Log.w("technical",": "+technicalSanctionEntity);

        } else {
            submit_btn.setEnabled(true);
            Toast.makeText(getActivity(), getString(R.string.select_status), Toast.LENGTH_SHORT).show();
            return false;
        }


        new validEntries().execute();

        return true;

    }

    private void getDelayReasonsList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getDelayReasonSpinnerList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getDelayReasonSpinnerList() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();

        //  progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        // mobileRequestEntity.setClientCode(authorityStatusWithWorkFlowEntity.getClientCode());

        apiService.getDelayReasonList(mobileRequestEntity).enqueue(new Callback<List<DelayReasonListEntity>>() {
            @Override
            public void onResponse(Call<List<DelayReasonListEntity>> call, Response<List<DelayReasonListEntity>> response) {
                //Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    dprReasonList = response.body();
                    if (dprReasonList != null) {
                        getDelayReasonList();
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<DelayReasonListEntity>> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    private void getDelayReasonList() {

        //delayReasonList.add("Select Reason");

        delayReasonList.add("Select Reason");


        for (DelayReasonListEntity entity : dprReasonList) {

            delayReasonList.add(entity.getDelayReasonsName());

        }

        CustomSpinnerForEoatDesiAdapter asnListAdapter = new CustomSpinnerForEoatDesiAdapter(context, delayReasonList);
        delay_reason_sp.setAdapter(asnListAdapter);

        delay_reason_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // your code here
                //  selectedItem = parentView.getItemAtPosition(position).toString();
                if (delay_reason_sp.getSelectedItemPosition() == 0) {
                    dprFormEntity.setDelayReasonsId(null);
                    dprFormEntity.setDelayReasonsName(null);

                } else {
                    dprFormEntity.setDelayReasonsId(dprReasonList.get(delay_reason_sp.getSelectedItemPosition() - 1).getDelayReasonsId());
                    dprFormEntity.setDelayReasonsName(dprReasonList.get(delay_reason_sp.getSelectedItemPosition() - 1).getDelayReasonsName());

                }
                //commissionerSanctionEntity.setAdminSanctionBy(selectedItem);

            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });

        if (dprFormEntity.getDelayReasonsName() != null) {
            delay_reason_sp.setSelection(delayReasonList.indexOf(dprFormEntity.getDelayReasonsName()));

        } else {
            delay_reason_sp.setSelection(0);
        }

    }

    private void location() {
        Location location = ((MainActivity) context).getLastLocation();
        if (location != null) {
            if (dprFormEntity.getGpsLocation() == null) {
                dprFormEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            }
        }
    }

    private void showConfirmationDialog() {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        // dprFormEntity.setEmployeeId(loginDetails.getEmployeeId());
        // dprFormEntity.setNextApproverId(loginDetails.getN);

        FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();
        submit_btn.setEnabled(false);

        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                DPRAllBoqViewFragment.this);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            // new DPRFormTask().execute();
            sendData();
            submit_btn.setEnabled(true);
        } else {
            submit_btn.setEnabled(true);
        }
    }

    public void sendData() {
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(dprFormEntity));
        mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context,"dprLabel"));

        APIService apiService = ApiUtils.getAPIService();
        apiService.sendDPRdata(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                //Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.CREATED) {

                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                 /*  if (!Utils.getLoginDetails(context).isAdmin() && !Utils.getLoginDetails(context).isSuperAdmin()) {
                       UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context.getContentResolver(), loginDetails.getEmployeeDesignationId());
                       int count = unreadCountEntity.getUnreadIPWACount();
                       UnreadCountDAO.updateUnreadCount(context.getContentResolver(), Utils.ReadStatusType.IPWA_SANCTION, loginDetails.getEmployeeDesignationId(), --count);
                       Utils.requestForCounts(context, context.getContentResolver());
                   }*/
                    submit_btn.setEnabled(true);
                    Toast.makeText(context, "Success", Toast.LENGTH_SHORT).show();
                    ((MainActivity) getActivity()).onBack();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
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

    private void getDatePicker(Date date, FragmentTransaction transaction) {
        DatePickerFragment picker;
        if (date != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            int day = c.get(Calendar.DATE);
            int month = c.get(Calendar.MONTH);
            int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack(this);
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        } else {
            picker = new DatePickerFragment();
            picker.setCallBack(this);
        }
        picker.show(transaction, "dialog");
    }

    @Override
    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
       /* Calendar c = Calendar.getInstance();
        c.set(year, monthOfYear, dayOfMonth);
        date = c.getTime();
        String date_str = Utils.getStatusHistoryFormattedDate(date);
        date_tv.setText(date_str);*/


        Calendar c = Calendar.getInstance();
        c.set(year, monthOfYear, dayOfMonth);
        date = c.getTime();
        Date date2 = Calendar.getInstance().getTime();
        //Log.w("selectdate",""+date.getTime()+"currentDate"+date2.getTime());
        if (date.after(date2)) {
            Toast.makeText(context, R.string.select_proper_date, Toast.LENGTH_SHORT).show();
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            getDatePicker(date, transaction);
        } else {
            String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
            date_tv.setText(date_str);
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //Log.w("FragMBookDetails", "inside onActivityResult");
        if ((requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK)) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);

            Drawable sign = Drawable.createFromPath(path);
            String encodedImage = Utils.convertToBase64Sign(path);
            dprFormEntity.setEngineerSignature(encodedImage);
           // dprFormEntity.setDprImages(encodedImage);
          //  dprFormEntity.setDprImages();
            engineering_signature_iv.setImageDrawable(sign);
            signatureCaptured = true;
        }

        super.onActivityResult(requestCode, resultCode, data);
    }

    private void showImages() {
        if (dprFormEntity.getDprImages() != null && !dprFormEntity.getDprImages().isEmpty()) {
            imageHeader_tv.setVisibility(View.VISIBLE);
            imageDivider.setVisibility(View.VISIBLE);
            images_ll.setVisibility(View.VISIBLE);
            for (int i = 0; i < dprFormEntity.getDprImages().size(); i++) {
                ImageView imageView = new ImageView(context);
                imageView.setTag(i);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(100, ViewGroup.LayoutParams.MATCH_PARENT));
                Picasso.get().load(HttpHelper.IMAGE_URL + dprFormEntity.getDprImages().get(i))
                        .placeholder(R.drawable.ic_loading).into(imageView);
                images_ll.addView(imageView, i);
                imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showFullImage((Integer) v.getTag());
                    }
                });
                List<String> dprImageList = new ArrayList<>();
                dprImageList.add(dprFormEntity.getDprImages().get(i));
            }
        } else {
            imageHeader_tv.setVisibility(View.GONE);
            imageDivider.setVisibility(View.GONE);
            images_ll.setVisibility(View.GONE);
        }
    }

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position) {
        List<String> imageNamesList = new ArrayList<>(dprFormEntity.getDprImages());
        for (int i = 0; i < dprFormEntity.getDprImages().size(); i++) {
            imageNamesList.add(dprFormEntity.getDprImages().get(i));
        }
        DialogFragment fragment = DialogFragmentImageFullView.newInstance();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageNamesList);
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

        switch (item.getItemId()) {
            /*case R.id.info:
                Fragment fragment = new DocumentsForCommissioner();
                bundle.putInt("page_no", 1);
                bundle.putString("win_code", winCode);
                bundle.putString("id", estimationId);
                bundle.putString("workName", work_name);
                bundle.putString("ulbId", ulbId);
                bundle.putString("ulbGradeId", ulbGradeId);
                bundle.putString("specialType", specialType);
                Log.w("bundle",bundle.toString());
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
                break;*/
            case R.id.log:
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                bundle.putString("detailEstimatedId", "");
                bundle.putString("winCode", winCode);
                bundle.putString("workFlowType", Utils.MODULES.DPR.name());
                bundle.putString("referenceNumber", ((MainActivity) context).getReferenceNumber());
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");
                break;
        }
        return false;
    }

    public void setDelayReason() {
        try {
            if (dprFormEntity.getDelayReasonsName() != null && delayReasonList != null && !delayReasonList.isEmpty()) {
                delay_reason_sp.setSelection(delayReasonList.indexOf(dprFormEntity.getDelayReasonsName()));

            } else {
                delay_reason_sp.setSelection(0);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }

    private class validEntries extends AsyncTask<String, String, String> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_Wait));
            progressDialog.show();
        }

        @Override
        protected String doInBackground(String... strings) {
            location();
            return null;
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            progressDialog.dismiss();
        }
    }
}

