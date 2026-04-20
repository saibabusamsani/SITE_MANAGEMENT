package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.text.Html;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAO;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityDetailsViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.CommissionerSanctionEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeesAndAuthoritiesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;
import com.tooltip.Tooltip;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ResolutionCommissionerDetailsFragment extends Fragment implements OTPFragment.OTPDialogListener, View.OnClickListener, FragmentAlertDialog.ConfirmSubmissionListener, DatePickerDialog.OnDateSetListener, FragmentAlertDialogForAsnAndTsn.ConfirmSubmissionListener {

    private TextView filename_tv;
    private EditText resolution_comments_et, department_et, gist_of_resolution_et, amount_et, comments_et, status_et, admin_sanction_number_et, admin_sanction_amount_et;
    private String detailedEstimateId;
    private AuthorityDetailsViewEntity adminSanctionListEntities;
    private String work_name;
    private String winCode;
    private String employeeId;
    private String toEmpdesignationName;
    private String toEmpName;
    private String ulbId,ulbGradeId,specialType;
    private ImageView engineering_signature_iv;
    private boolean signatureCaptured;
    private LinearLayout approve_ll, comment_ll,selection_ll;
    private ImageView approve_tick_mark_iv;
    private ImageView revert_tick_mark_iv;
    private ImageView approve_circle_iv;
    private TextView date_tv;
    private Date date;
    private Context context;
    private Button submit_btn;
    private Spinner approval_employee_spn;
    private CommissionerSanctionEntity commissionerSanctionEntity = null;
    private double estimateAmount;
    private EmployeesAndAuthoritiesListEntity employeesAndAuthoritiesListEntity = null;
    private ImageView image_iv;
    private Spinner mode_of_selection_spinner;
    private String modeOfExecution="-1";
    private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity = null;
    private LinearLayout mode_of_selection_ll;
    private TextView tv_department;

    private Spinner approve_employee_designation_spinner;
    private String selectedDesignationId;
    private List<EmployeNamesListEntity> employeeNamesList = null;
    String tempStatus="";


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.resolution_fragment, container, false);
        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
        filename_tv = (TextView) rootView.findViewById(R.id.filename_tv);
        TextView upload_tv = (TextView) rootView.findViewById(R.id.upload_tv);
        image_iv = (ImageView) rootView.findViewById(R.id.image_iv);
        upload_tv.setText("Attachment");
        TextView upload_doc_tv = (TextView) rootView.findViewById(R.id.upload_doc_tv);
        upload_doc_tv.setVisibility(View.GONE);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        engineering_signature_iv = (ImageView) rootView.findViewById(R.id.engg_signature_iv);
        department_et = (EditText) rootView.findViewById(R.id.department_et);
        department_et.setEnabled(false);
        gist_of_resolution_et = (EditText) rootView.findViewById(R.id.gist_of_resolution_et);
        gist_of_resolution_et.setEnabled(false);
        amount_et = (EditText) rootView.findViewById(R.id.amount_et);
        amount_et.setEnabled(false);
        comments_et = (EditText) rootView.findViewById(R.id.comments_et);
        resolution_comments_et = (EditText) rootView.findViewById(R.id.resolution_comments_et);
        resolution_comments_et.setEnabled(false);
        status_et = (EditText) rootView.findViewById(R.id.status_et);
        status_et.setEnabled(false);
        admin_sanction_number_et = (EditText) rootView.findViewById(R.id.admin_sanction_number_et);
        admin_sanction_amount_et = (EditText) rootView.findViewById(R.id.admin_sanction_amount_et);
        approval_employee_spn = (Spinner) rootView.findViewById(R.id.approve_employee_spinner);
        mode_of_selection_spinner=(Spinner)rootView.findViewById(R.id.mode_of_selection_spinner);
        mode_of_selection_ll=(LinearLayout)rootView.findViewById(R.id.mode_of_selection_ll);
        tv_department = (TextView) rootView.findViewById(R.id.tv_department);

        approve_employee_designation_spinner = (Spinner)rootView.findViewById(R.id.approve_employee_designation_spinner);

        approve_ll = (LinearLayout) rootView.findViewById(R.id.approve_ll);
        comment_ll = (LinearLayout) rootView.findViewById(R.id.comment_ll);
        selection_ll=(LinearLayout) rootView.findViewById(R.id.selection_LL);
        ImageView approve_iv = (ImageView) rootView.findViewById(R.id.approve_iv);
        ImageView revert_iv = (ImageView) rootView.findViewById(R.id.revert_iv);

        date_tv = (TextView) rootView.findViewById(R.id.date_tv);
        date_tv.setOnClickListener(this);

        approve_tick_mark_iv = (ImageView) rootView.findViewById(R.id.approve_tick_mark_iv);
        revert_tick_mark_iv = (ImageView) rootView.findViewById(R.id.revert_tick_mark_iv);

        approve_circle_iv = (ImageView) rootView.findViewById(R.id.approve_iv);
        ImageView revert_circle_iv = (ImageView) rootView.findViewById(R.id.revert_iv);

        approve_circle_iv.setOnClickListener(this);
        revert_circle_iv.setOnClickListener(this);
        approve_iv.setOnClickListener(this);
        revert_iv.setOnClickListener(this);
        image_iv.setOnClickListener(this);
        date = new Date();
        date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(date));

        approve_ll.setVisibility(View.GONE);
        comment_ll.setVisibility(View.GONE);
        selection_ll.setVisibility(View.GONE);

        tv_department.setText("" + SPHelper.getSP(context,"departmentLabel"));

//====
       // detailedEstimateId = ((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getDetailedEstimateId();
        winCode = ((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getWinCode();

        //estimationId=getArguments().getString("id");
        //  phoneNumber=getArguments().getString("phoneNumber");
        // estimationAmt=getArguments().getDouble("estimationAmount");
        work_name = ((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getWork_name();
        workName_tv.setText(work_name);
       // Log.w("detailedEstimateId", detailedEstimateId);
        commissionerSanctionEntity = new CommissionerSanctionEntity();
        //commissionerSanctionEntity.setDetailedEstimateId(detailedEstimateId);
        commissionerSanctionEntity.setCurrentStatus("");
        commissionerSanctionEntity.setWinCode(winCode);
        context = getContext();
        upload_tv.setOnClickListener(this);
        submit_btn.setOnClickListener(this);
        filename_tv.setOnClickListener(this);
        image_iv.setOnClickListener(this);
        engineering_signature_iv.setOnClickListener(this);
        adminSanctionListEntities = ((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getAuthorityDetailsEntity();
        estimateAmount = ((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getEstimateAmount();
        ulbId=((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getUlbId();
        ulbGradeId=((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getUlbGradeId();
        specialType=((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getSpecialType();

        Log.w("adminSanctionList4", adminSanctionListEntities.toString());
        if (adminSanctionListEntities != null && adminSanctionListEntities.getResponse().getResolutionDepartment() != null) {
            Log.w("adminSanctionList4", adminSanctionListEntities.toString());
            populateData();
            //  pager.setCurrentItem(1);
        }
        getModeofExecutionList();
        return rootView;
    }

    private void populateData() {
        department_et.setText(adminSanctionListEntities.getResponse().getResolutionDepartment());
        gist_of_resolution_et.setText(adminSanctionListEntities.getResponse().getResolutionGist());
        //amount_et.setText(Double.toString(adminSanctionListEntities.getResponse().getResolutionAmount()));
        amount_et.setText(Utils.getAmount(adminSanctionListEntities.getResponse().getResolutionAmount()));
        resolution_comments_et.setText(adminSanctionListEntities.getResponse().getResolutionComments());
        status_et.setText(adminSanctionListEntities.getResponse().getResolutionStatus());

        if (adminSanctionListEntities.getResponse().getResolutionDocument() != null) {
            String path = adminSanctionListEntities.getResponse().getResolutionDocument();
            if (path.contains(".pdf")) {
                image_iv.setImageResource(R.drawable.pdf);
            } else if (path.contains(".doc") || path.contains(".docx")) {
                image_iv.setImageResource(R.drawable.doc);
            } else if (path.contains(".xls") || path.contains(".xlsx")) {
                image_iv.setImageResource(R.drawable.xls);
            } else if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
                Picasso.get().load(HttpHelper.DOCUMENT_URL + adminSanctionListEntities.getResponse().getResolutionDocument())
                        .placeholder(R.drawable.ic_loading).into(image_iv);
            }
            filename_tv.setText(adminSanctionListEntities.getResponse().getResolutionDocument());
        }else {
            image_iv.setVisibility(View.GONE);
        }
    }


    private void getModeofExecutionList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            // new GetFlowListTask().execute();
            getFlowListData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getFlowListData() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setForAdminSanctionViewPage(true);
        mobileRequestEntity.setEsimatedAmount(estimateAmount);
        apiService.getFlowOfWork(mobileRequestEntity).enqueue(new Callback<AuthorityStatusWithWorkFlowEntity>() {
            @Override
            public void onResponse(Call<AuthorityStatusWithWorkFlowEntity> call, Response<AuthorityStatusWithWorkFlowEntity> response) {
                progressDialog.dismiss();
                if (response.code()== Utils.OK) {
                    authorityStatusWithWorkFlowEntity = response.body();
                    if (authorityStatusWithWorkFlowEntity != null) {
                        addModeofExecutionList();
                    }
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthorityStatusWithWorkFlowEntity> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());
            }
        });
    }

    private void addModeofExecutionList() {

        final List<String> modeList = new ArrayList<>();
        modeList.add("Select");
        final List<String> idList = new ArrayList<>();
        idList.add("-1");
        for (DesignationEntity entity : authorityStatusWithWorkFlowEntity.getModeOfAllotements()) {
            modeList.add(entity.getName());
        }
        CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, modeList);

        // ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item_for_asn_tsn, designationsList);
        mode_of_selection_spinner.setAdapter(adapter);
        mode_of_selection_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                if (position != 0) {
                    modeOfExecution=mode_of_selection_spinner.getSelectedItem().toString();
                }else {
                    modeOfExecution="-1";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });

    }


    @Override
    public void onClick(View v) {
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

        switch (v.getId()) {
            case R.id.approve_iv:
                tempStatus="FORWARD";

               // commissionerSanctionEntity.setCurrentStatus("APPROVED");

                //employeeId="-1";
                getOtp();

                /*commissionerSanctionEntity.setCurrentStatus("ADMIN_SANCTIONED");
                approve_ll.setVisibility(View.VISIBLE);
                comment_ll.setVisibility(View.GONE);
                selection_ll.setVisibility(View.VISIBLE);


                approve_tick_mark_iv.setVisibility(View.VISIBLE);
                revert_tick_mark_iv.setVisibility(View.GONE);
                // getEmployeeDesignationList();
                getEmployeeForTechnicalSanctionList();*/

                break;
            case R.id.revert_iv:
             //   employeeId="-1";
               // commissionerSanctionEntity.setCurrentStatus("REVERTED");
                tempStatus="REVERTED";

                getOtp();

                break;

            case R.id.date_tv:
                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                getDatePicker(date, transaction);
                break;

            case R.id.engg_signature_iv:
                Intent intent = new Intent(context, SignatureActivity.class);
                startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;
            case R.id.submit_btn:

                submit_btn.setEnabled(false);
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                    if (getData()) {
                        showConfirmationDialog();
                    }
                } else {
                    Toast.makeText(getActivity(),
                            getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                            .show();
                    submit_btn.setEnabled(true);
                }
                break;
            case R.id.upload_tv:
                //   showFileChooser();
                break;
            case R.id.image_iv:
                viewFile();
                break;
        }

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


    private void viewFile() {
        try {
            String filename = adminSanctionListEntities.getResponse().getResolutionDocument();
            String encodedFilename = URLEncoder.encode(filename, "UTF-8").replace("+", "%20");
            openFile(HttpHelper.DOCUMENT_URL + encodedFilename);
        } catch (ActivityNotFoundException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            //for checking app is installed or not
            boolean isAppInstalled = appInstalledOrNot();
            if (isAppInstalled) {
                Intent LaunchIntent = context.getPackageManager().getLaunchIntentForPackage("com.meltingsource.DocsViewer");
                context.startActivity(LaunchIntent);
            } else {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle("Docs Viewer Required...");
                alertDialog.setMessage("Do you want install Docs Viewer ?");
                alertDialog.setPositiveButton(getString(R.string.yes), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        intent.setData(Uri.parse("market://details?id=" + "com.meltingsource.DocsViewer"));
                        startActivity(intent);

                    }
                });
                alertDialog.setNegativeButton(getString(R.string.no), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
                alertDialog.show();
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
            Toast.makeText(context, getString(R.string.open_file_fail_toast), Toast.LENGTH_SHORT).show();
        }
    }

    private boolean appInstalledOrNot() {
        PackageManager pm = getContext().getPackageManager();
        try {
            pm.getPackageInfo("com.meltingsource.DocsViewer", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
        }

        return false;
    }

    private void openFile(String url) {
        // Create URI
        Uri uri = Uri.parse(url);

        Intent intent = new Intent(Intent.ACTION_VIEW);
        // Check what kind of file you are trying to open, by comparing the url with extensions.
        // When the if condition is matched, plugin sets the correct intent (mime) type,
        // so Android knew what application to use to open the file
        if (url.contains(".doc") || url.contains(".docx")) {
            // Word document
            intent.setDataAndType(uri, "application/msword");
        } else if (url.contains(".pdf")) {
            // PDF file
            intent.setDataAndType(uri, "application/pdf");
        } else if (url.contains(".ppt") || url.contains(".pptx")) {
            // Powerpoint file
            intent.setDataAndType(uri, "application/vnd.ms-powerpoint");
        } else if (url.contains(".xls") || url.contains(".xlsx")) {
            // Excel file
            intent.setDataAndType(uri, "application/vnd.ms-excel");
        } else if (url.contains(".rtf")) {
            // RTF file
            intent.setDataAndType(uri, "application/rtf");
        } else if (url.contains(".wav") || url.contains(".mp3")) {
            // WAV audio file
            intent.setDataAndType(uri, "audio/x-wav");
        } else if (url.contains(".gif")) {
            // GIF file
            intent.setDataAndType(uri, "image/gif");
        } else if (url.contains(".jpg") || url.contains(".jpeg") || url.contains(".png")) {
            // JPG file
            intent.setDataAndType(uri, "image/jpeg");
        } else if (url.contains(".txt")) {
            // Text file
            intent.setDataAndType(uri, "text/plain");
        } else if (url.contains(".3gp") || url.contains(".mpg") || url.contains(".mpeg") || url.contains(".mpe") || url.contains(".mp4") || url.contains(".avi")) {
            // Video files
            intent.setDataAndType(uri, "video/*");
        } else {
            //if you want you can also define the intent type for any other file

            //additionally use else clause below, to manage other unknown extensions
            //in this case, Android will show all applications installed on the device
            //so you can choose which application to usez
            Log.w("DocListFrag", "any type..");
            intent.setDataAndType(uri, "*/*");
        }

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);

        if (url.contains(".zip") || url.contains(".rar")) {
            Intent intent2 = new Intent(Intent.ACTION_VIEW, uri);
            intent2.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            intent2.setPackage("com.android.chrome");
            try {
                startActivity(intent2);
            } catch (ActivityNotFoundException ex) {
                // Chrome browser presumably not installed so allow user to choose instead
                intent2.setPackage(null);
                context.startActivity(intent2);
            }
        }
    }

    /*
      * Setting employeeId=-1 while initializing so we can validate he was selected emp or not in drop downs.
      * */
    private boolean getData() {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (!commissionerSanctionEntity.getCurrentStatus().equals("")) {
            commissionerSanctionEntity.setAdminSanctionDate(new Date().getTime());
            if (commissionerSanctionEntity.getCurrentStatus().equals("APPROVED")) {

                if (admin_sanction_number_et.getText().toString().isEmpty()) {
                    admin_sanction_number_et.setError(Html.fromHtml("<font color='#ffffff'>Enter Admin Sanction Number</font>"));
                    submit_btn.setEnabled(true);
                    return false;
                }

                if (admin_sanction_amount_et.getText().toString().isEmpty()) {
                    admin_sanction_amount_et.setError(Html.fromHtml("<font color='#ffffff'>Enter Admin Sanction Amount</font>"));
                    submit_btn.setEnabled(true);
                    return false;
                }

                commissionerSanctionEntity.setAdminSanctionNumber(admin_sanction_number_et.getText().toString());
                commissionerSanctionEntity.setAdminSanctionAmount(admin_sanction_amount_et.getText().toString());
                commissionerSanctionEntity.setEstimatedAmount(estimateAmount);
                commissionerSanctionEntity.setAdminSanctioned(true);
                commissionerSanctionEntity.setAdminSanctionBy("" + adminSanctionListEntities.getResponse().getAuthorityName());


                if (!employeeId.equals("-1")) {
                    commissionerSanctionEntity.setNextApproverId(employeeId);
                } else {
                    Toast.makeText(getActivity(), getString(R.string.select_next_approver), Toast.LENGTH_SHORT)
                            .show();
                    submit_btn.setEnabled(true);
                    return false;
                }
            }


            if (commissionerSanctionEntity.getCurrentStatus().equals("REVERTED")) {
                commissionerSanctionEntity.setNextApproverId(((ComissionerSanctionAuthoritiesListViewFragment) getParentFragment()).getNext_approver_id());
               /* if (!employeeId.equals("-1")) {
                    commissionerSanctionEntity.setNextApproverId(employeeId);
                } else {
                    Toast.makeText(getActivity(), getString(R.string.select_next_approver), Toast.LENGTH_SHORT)
                            .show();
                    submit_btn.setEnabled(true);
                    return false;
                }*/
                commissionerSanctionEntity.setPreambleRecord(true);

                if(comments_et.getText().toString().isEmpty()){
                    Toast.makeText(getActivity(), getString(R.string.please_comments), Toast.LENGTH_SHORT)
                            .show();
                    submit_btn.setEnabled(true);
                    return false;
                }
               // commissionerSanctionEntity.setAdminSanctionBy("");


            }
            commissionerSanctionEntity.setComments(comments_et.getText().toString());
            if (!signatureCaptured) {
                Toast.makeText(getActivity(), getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
                submit_btn.setEnabled(true);
                return false;
            }

            if(commissionerSanctionEntity.getCurrentStatus().equals("APPROVED") && modeOfExecution=="-1"){
                Toast.makeText(getActivity(), getString(R.string.select_recommended_mode), Toast.LENGTH_SHORT).show();
                submit_btn.setEnabled(true);
                return false;
            }
            if(commissionerSanctionEntity.getCurrentStatus().equals("APPROVED")) {
                commissionerSanctionEntity.setModeOfAllotment(modeOfExecution);
            }else{
                commissionerSanctionEntity.setModeOfAllotment("");
            }
            commissionerSanctionEntity.setUlbId(ulbId);
            commissionerSanctionEntity.setUlbGradeId(ulbGradeId);
            commissionerSanctionEntity.setSpecialType(specialType);
            Log.w("comissioner",": "+commissionerSanctionEntity);

        } else {
            Toast.makeText(getActivity(), getString(R.string.select_status), Toast.LENGTH_SHORT).show();
            submit_btn.setEnabled(true);
            return false;
        }
        return true;
    }

    /**
     * In Confirmation Dialog we are passing info to  FragmentAlertDialogForAsnAndTsn.class fragment
     * to show information before submitting
     * */
    private void showConfirmationDialog() {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

        submit_btn.setEnabled(false);
      /*  FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();*/
        FragmentAlertDialogForAsnAndTsn dialog = FragmentAlertDialogForAsnAndTsn.newInstance(
                getString(R.string.confirmation_message),
                ResolutionCommissionerDetailsFragment.this);
        Bundle bundle = new Bundle();
        bundle.putBoolean("asn", true);
        bundle.putString("work_name", work_name);
        bundle.putString("wincode", winCode);
        bundle.putString("status", commissionerSanctionEntity.getCurrentStatus());
        bundle.putString("from_designation", loginDetails.getDesignation());
        bundle.putString("from_name", "" + loginDetails.getEmployeeName());
        if (commissionerSanctionEntity.getCurrentStatus().equals("APPROVED")) {
            bundle.putString("toEmpDesignationName", toEmpdesignationName);
            bundle.putString("toEmpName", toEmpName);
        }
        if (commissionerSanctionEntity.getCurrentStatus().equals("REVERTED")) {
            bundle.putString("toEmpDesignationName", toEmpdesignationName);
            bundle.putString("toEmpName", toEmpName);
        }
        dialog.setArguments(bundle);
        dialog.show(getFragmentManager(), "dialog");
    }




    @Override
    public void onConfirmation(boolean status) {
        if (status) {
          //  new SendingDataTask().execute();
            sendData();
            submit_btn.setEnabled(true);
        } else {
            submit_btn.setEnabled(true);
        }
    }

    private void sendData() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,new Gson().toJson(commissionerSanctionEntity));
        mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context,"adminSanctionLabel"));
        APIService apiService = ApiUtils.getAPIService();
        apiService.updatingAsn(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context, loginDetails.getEmployeeDesignationId());
                    int count=unreadCountEntity.getUnreadAuthorityCount();
                    UnreadCountDAO.updateUnreadCount(context, Utils.ReadStatusType.AUTHORIY_RECORD, loginDetails.getEmployeeDesignationId(), --count);
                    Utils.requestForCounts(context,context.getContentResolver());

                    Toast.makeText(context, getString(R.string.submitted), Toast.LENGTH_SHORT).show();
                    ((MainActivity) getActivity()).onBack();
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    submit_btn.setEnabled(true);
                    Toast.makeText(context, getString(R.string.failed), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    @Override
    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
        /*Calendar c = Calendar.getInstance();
        c.set(year, monthOfYear, dayOfMonth);
        date = c.getTime();
        String date_str = Utils.getStatusHistoryFormattedDate(date);
        date_tv.setText(date_str);*/

        Calendar c = Calendar.getInstance();
        c.set(year, monthOfYear, dayOfMonth);
        date = c.getTime();
        Date date2 = Calendar.getInstance().getTime();
        if(date.after(date2)) {
            Toast.makeText(context, R.string.select_proper_date, Toast.LENGTH_SHORT).show();
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            getDatePicker(date, transaction);
        }else{
            String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
            date_tv.setText(date_str);
        }

    }




    private void getOtp() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
           // new SendingRequestForOTPInfoTask().execute();
            getOTP();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
            approve_circle_iv.setEnabled(true);

        }
    }

    private void getOTP() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setType(0);
       // mobileRequestEntity.setForAdminSanction(true);
        mobileRequestEntity.setStatus("APPROVED");
        APIService apiService = ApiUtils.getAPIService();
        apiService.getOTPASN(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code()== Utils.OK) {
                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    FragmentManager manager =getFragmentManager();
                    FragmentTransaction fragmentTransaction = manager.beginTransaction();
                    Bundle bundle = new Bundle();
                    bundle.putString("phoneNumber", loginDetails.getMobileNumber());
                    bundle.putString("winCode", winCode);
                    bundle.putString("sanctionType", "APPROVED");
                    bundle.putInt("type",0);
                    DialogFragment otpFragment = OTPFragment.newInstance(ResolutionCommissionerDetailsFragment.this);
                    otpFragment.setArguments(bundle);
                    otpFragment.show(fragmentTransaction, "Dialog");
                    approve_circle_iv.setEnabled(true);

                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());

            }
        });
    }

    /*
    * It is interface method After Successfully submitting otp in OTP fragment we are calling this interface method..
    * */

    @Override
    public void onFinishedOTPDialog(String otp, boolean status) {
        if(tempStatus.equals("REVERTED")){
            commissionerSanctionEntity.setCurrentStatus("REVERTED");
            //  getRevertEmployeeList();
            approve_ll.setVisibility(View.GONE);
            comment_ll.setVisibility(View.VISIBLE);
            selection_ll.setVisibility(View.GONE);
            comments_et.setText("");
            mode_of_selection_ll.setVisibility(View.GONE);
            approve_tick_mark_iv.setVisibility(View.GONE);
            revert_tick_mark_iv.setVisibility(View.VISIBLE);

        }else{
            commissionerSanctionEntity.setCurrentStatus("APPROVED");

            approve_ll.setVisibility(View.VISIBLE);
            comment_ll.setVisibility(View.VISIBLE);
            selection_ll.setVisibility(View.VISIBLE);
            mode_of_selection_ll.setVisibility(View.VISIBLE);
            comments_et.setText("");

            approve_tick_mark_iv.setVisibility(View.VISIBLE);
            revert_tick_mark_iv.setVisibility(View.GONE);
            // getEmployeeDesignationList();
            admin_sanction_amount_et.setText(""+String.format("%.0f", estimateAmount));
     /*   Tooltip.Builder mTooltipBuilder = new Tooltip.Builder(admin_sanction_amount_et, R.style.tooltip_style)
                .setCancelable(true)
                .setDismissOnClick(true)
                .setGravity(Gravity.BOTTOM)
                .setPadding((float) 15)
                .setLineSpacing((float) 1, (float) 1.2);
        mTooltipBuilder.setText("You can edit this admin sanction amount").show();
*/
            admin_sanction_amount_et.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Tooltip.Builder mTooltipBuilder = new Tooltip.Builder(v, R.style.tooltip_style)
                            .setCancelable(true)
                            .setDismissOnClick(true)
                            .setGravity(Gravity.BOTTOM)
                            .setPadding((float) 15)
                            .setLineSpacing((float) 1, (float) 1.2);
                    mTooltipBuilder.setText("You can edit this admin sanction amount").show();

                }
            });
            getEmployeeForTechnicalSanctionList();
        }

    }


    /*
    * Getting Emp list to send work to Technical sanction after Admin sanction
    * */
    private void getEmployeeForTechnicalSanctionList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
         //   new GetEmployeeListAndAuthoritiesSpinnerListTask().execute();
            getEmployeeListAndAuthoritiesSpinnerList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getEmployeeListAndAuthoritiesSpinnerList() {

        //TODO documents change
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setEsimatedAmount(estimateAmount);
        apiService.getEmpAuthorityList(mobileRequestEntity).enqueue(new Callback<EmployeesAndAuthoritiesListEntity>() {
            @Override
            public void onResponse(Call<EmployeesAndAuthoritiesListEntity> call, Response<EmployeesAndAuthoritiesListEntity> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code()== Utils.OK) {
                    employeesAndAuthoritiesListEntity = response.body();
                    if (employeesAndAuthoritiesListEntity != null) {
                        getEmpListForApprove();
                    }
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<EmployeesAndAuthoritiesListEntity> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());
            }
        });
    }


    /*
     * Assigning Emp to spinner drop down
     * */
    private void getEmpListForApprove(){
        try {
            final List<String> designationList = new ArrayList<>();
            designationList.add("Select Designation");
            final List<String> desinationIdList = new ArrayList<>();
            desinationIdList.add("-1");
            final List<String> forwardEmpDesignationList = new ArrayList<>();
            forwardEmpDesignationList.add("Designation");
            for (DesignationEntity entity : employeesAndAuthoritiesListEntity.getDesignations()) {
                designationList.add(entity.getName());
                desinationIdList.add(entity.getId());
                forwardEmpDesignationList.add(entity.getName());
            }
            CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, designationList);
            approve_employee_designation_spinner.setAdapter(adapter);
            approve_employee_designation_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                    toEmpdesignationName = forwardEmpDesignationList.get(position);
                    selectedDesignationId = desinationIdList.get(position);
                    if (position != 0) {
                        getApprovalEmployeeNameList();
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parentView) {
                    // your code here
                }
            });
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }


    /**
     * Assigning Employee name  info to Spinner when he select designation in above spinner
     * *
     */
    private void getApprovalEmployeeNameList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getApprovalEmployessToDropDown();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }


    public void getApprovalEmployessToDropDown() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, selectedDesignationId);
        mobileRequestEntity.setWinCode(winCode);
        apiService.getEmployeesForAsn(mobileRequestEntity).enqueue(new Callback<List<EmployeNamesListEntity>>() {
            @Override
            public void onResponse(Call<List<EmployeNamesListEntity>> call, Response<List<EmployeNamesListEntity>> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    employeeNamesList = response.body();
                    if (employeeNamesList != null) {
                        populateEmployeeNamesList();
                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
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
    private void populateEmployeeNamesList() {
        try {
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
            CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, namesList);

            // ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item_for_asn_tsn, namesList);
            approval_employee_spn.setAdapter(adapter);


            approval_employee_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                    toEmpName = namesList.get(position);
                    employeeId = employeeIdList.get(position);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parentView) {
                    // your code here
                }

            });
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }




    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.w("FragMBookDetails", "inside onActivityResult");


        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            String encodedImage = Utils.convertToBase64Sign(path);
            Drawable sign = Drawable.createFromPath(path);
            commissionerSanctionEntity.setSignature(encodedImage);
            engineering_signature_iv.setImageDrawable(sign);
            signatureCaptured = true;
        }
        super.onActivityResult(requestCode, resultCode, data);
    }



}