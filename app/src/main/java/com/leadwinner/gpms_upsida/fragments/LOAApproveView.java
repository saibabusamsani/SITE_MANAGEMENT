package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAO;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.LOATemplateEntity;
import com.leadwinner.gpms_upsida.dao.entity.LOAViewDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * The type Loa approve view.
 */
public class LOAApproveView extends Fragment implements View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener, OTPFragment.OTPDialogListener {

    private View rootView;
    private Context context;


    private EditText roc_et;
    private TextView date_tv;
    private EditText desc_et;

    private ImageView commissioner_signature_iv;
    private Button generate_loa_btn;
    private ProgressBar progressBar;
    private LOAViewDetailsEntity loaViewDetailsEntity;
    private Date date;
    private String winCode;
    private LOAViewDetailsEntity sendLoaViewDetailsEntity;
    private boolean loaSignatureCaptured = false;
    private Date date1;
    private ProgressDialog progressDialog;
    /**
     * The Api service.
     */
    APIService apiService;
    /**
     * The Login details.
     */
    LoginResponseEntity loginDetails;
    private TextView tv_additional_info;
    private String loaFormat;
    private String tempLoaFormat;
    private String loaDate="";
    private String loaNumber="";
    private String loaDescrption="";
    private double estimatedAmount=0;
    /**
     * The Maincontainer.
     */
    LinearLayout Maincontainer;
    private boolean isLOAApproved;
    private int loaTemplateId;
    private LinearLayout loa_view_ll;
    private Spinner loa_template_sp;
    private List<LOATemplateEntity> loaTemplateEntities;
    /**
     * The View.
     */
    View view;
    /**
     * The Loa view.
     */
    WebView loaView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.loa_approve_page, container, false);
            Maincontainer = (LinearLayout) rootView.findViewById(R.id.layout_root);

            context = getActivity();
            apiService = ApiUtils.getAPIService();
            loginDetails = Utils.getLoginDetails(context);
            loaView = (WebView) rootView.findViewById(R.id.loaView);


            roc_et = (EditText) rootView.findViewById(R.id.roc_et);
            date_tv = (TextView) rootView.findViewById(R.id.date_tv);

            tv_additional_info = (TextView) rootView.findViewById(R.id.tv_additional_info);
            desc_et = (EditText) rootView.findViewById(R.id.desc_et);
            loa_view_ll = rootView.findViewById(R.id.loa_view_ll);
            loa_template_sp = rootView.findViewById(R.id.loa_template_sp);
            if (getArguments()!=null&&getArguments().containsKey("estimatedAmount")){
                estimatedAmount=getArguments().getDouble("estimatedAmount");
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

                    if (tempLoaFormat!=null){
                        loaFormat = tempLoaFormat.replace("@Loa_Description", editable.toString())
                                .replace("@Loa_Date", loaDate)
                                .replace("@Loa_Number",loaNumber);

                        loaDescrption = String.valueOf(editable);
                        // showWebView(loaFormat);
                        // refreshWebview(loaFormat);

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


                    if (tempLoaFormat!=null){
                        loaFormat = tempLoaFormat.replace("@Loa_Number", editable.toString())
                                .replace("@Loa_Date", loaDate)
                                .replace("@Loa_Description", loaDescrption);

                        if(loaNumber==null){
                            loaNumber = String.valueOf(loaViewDetailsEntity.getLoaNumber());
                        }
                        //loaFormat = tempLoaFormat.replace(loaNumber, editable);
                        loaNumber = String.valueOf(editable);
                        // showWebView(loaFormat);
                        refreshWebview(loaFormat);

                    }

                    //showWebView(loaFormat);
                }
            });


            commissioner_signature_iv = (ImageView) rootView.findViewById(R.id.commissioner_signature_iv);

            generate_loa_btn = (Button) rootView.findViewById(R.id.generate_loa_btn);
            generate_loa_btn.setEnabled(false);
            generate_loa_btn.setBackgroundColor(getResources().getColor(R.color.grey));
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            winCode = getArguments().getString("win_code");
            isLOAApproved = getArguments().getBoolean("isLOAApproved");
            //sendRequestForLoaData();
            try {
                ((MainActivity)context).setRequired(true);
                ((MainActivity)context).setModuleName(Utils.MODULES.LOA.name());
                Utils.getCommonHeaders(context,winCode,roc_et);
            }catch (Exception e){
                e.printStackTrace();
            }
            getLoaData();
            date = new Date();
            sendLoaViewDetailsEntity = new LOAViewDetailsEntity();
            sendLoaViewDetailsEntity.setLoaDate(date.getTime());
            date_tv.setOnClickListener(this);

            generate_loa_btn.setOnClickListener(this);
            commissioner_signature_iv.setOnClickListener(this);
        }
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.loa));
        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())) {
            commissioner_signature_iv.setVisibility(View.GONE);
        }else{
            commissioner_signature_iv.setVisibility(View.VISIBLE);
        }
        addMenuItem();
        return rootView;

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) getActivity()).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        }catch (Exception e){
        }
    }

    private void getLoaData() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getAllTemplates();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getLoaDetails() {
        progressBar.setVisibility(View.VISIBLE);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setForView(false);
        mobileRequestEntity.setDesignationName(loginDetails.getDesignation());
        mobileRequestEntity.setLoaTemplateId(loaTemplateId);
        mobileRequestEntity.setEmployeeDesignationId(loginDetails.getEmployeeDesignationId());
        apiService.getLoaDetailsUpdated(mobileRequestEntity).enqueue(new Callback<JsonElement>() {

            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    String laoView = response.body().getAsString();

                    final String mimeType = "text/html";
                    final String encoding = "UTF-8";
                    loaFormat = laoView.replace("projectsimages/", HttpHelper.IMAGE_URL);
                    loaDate = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                    loaFormat = loaFormat.replace("@Loa_Date", loaDate);

                    tempLoaFormat=loaFormat;
                    loaFormat = loaFormat.replace("@Loa_Description", "");


                    if (loaViewDetailsEntity!=null&&loaViewDetailsEntity.getLoaNumber()!=null){
                        loaFormat = loaFormat.replace("@Loa_Number", loaViewDetailsEntity.getLoaNumber());
                        loaNumber=loaViewDetailsEntity.getLoaNumber();
                    }else {
                        loaFormat = loaFormat.replace("@Loa_Number", "");
                        loaNumber="";
                    }


                    showWebView(loaFormat);


                    //  loaView.loadUrl("javascript:document.body.style.marginBottom=document.body.style.marginBottom= '0px'");


                    String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                    date_tv.setText(Html.fromHtml("<b>" + date_str + "</b>"));

                    if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name()) && !isLOAApproved) {
                        //validateData();
                        Maincontainer.removeAllViews();
                        Maincontainer.removeAllViewsInLayout();
                        view = CreateApprovalFlowHelper.loadApprovalView(context, "LOA", winCode, estimatedAmount, (ViewGroup)
                                Maincontainer, 2, "LOA GENERATE");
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
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    private void sendRequestForLoaData() {
        progressBar.setVisibility(View.VISIBLE);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getLoaDetails(mobileRequestEntity).enqueue(new Callback<LOAViewDetailsEntity>() {
            @Override
            public void onResponse(Call<LOAViewDetailsEntity> call, Response<LOAViewDetailsEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    loaViewDetailsEntity = response.body();
                    if (loaViewDetailsEntity != null) {


                        populateDate();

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
            public void onFailure(Call<LOAViewDetailsEntity> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    private void populateDate() {
        try {
            ((MainActivity) context).setToolbarTitle("" + loaViewDetailsEntity.getWinCode());

            if (loaViewDetailsEntity!=null&&loaViewDetailsEntity.getLoaNumber() != null) {
                roc_et.setText("" + loaViewDetailsEntity.getLoaNumber());
            }

         /*   String date_str = Utils.getTotalDateFormatted(loaViewDetailsEntity.getLoaDate());
            date_tv.setText(Html.fromHtml("<b>" + date_str + "</b>"));*/

            if (loaViewDetailsEntity!=null&&loaViewDetailsEntity.getLoaSignature() != null) {
                Picasso.get().load(HttpHelper.IMAGE_URL + loaViewDetailsEntity.getLoaSignature())
                        .placeholder(R.drawable.ic_loading).into(commissioner_signature_iv);
            }
            if (loaViewDetailsEntity!=null&&loaViewDetailsEntity.getLoaDescription() != null) {
                tv_additional_info.setVisibility(View.VISIBLE);
                tv_additional_info.setText(Html.fromHtml("\t " + loaViewDetailsEntity.getLoaDescription()));
            }

//            getLoaData();

           /* loaFormat = tempLoaFormat.replace("@Loa_Number", loaViewDetailsEntity.getLoaNumber());
            if(loaNumber==null){
                loaNumber = String.valueOf(loaViewDetailsEntity.getLoaNumber());
            }
            loaFormat = loaFormat.replace(loaNumber, roc_et.getText().toString());

            showWebView(loaFormat);
*/


        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }


    }

    @Override
    public void onClick(View v) {
        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        switch (v.getId()) {
            case R.id.date_tv:
                getDatePickerForFromDate(date, transaction);
                break;
            case R.id.generate_loa_btn:
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    if (Utils.getPermission2(context,Utils.PERMISSION_MOB_LOA_CREATE)){

                        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name()) && !isLOAApproved) {
                            final EditText comments_et = (EditText) view.findViewById(R.id.comments_et);
                            ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData(winCode, "LOA", context, comments_et);
                            if (approvalFlowSubmissionEntity != null) {
                                sendLoaViewDetailsEntity.setNextApproverEmployeeId(approvalFlowSubmissionEntity.getNextApproverEmployeeId());
                                sendLoaViewDetailsEntity.setComments(approvalFlowSubmissionEntity.getComments());
                                validateData();
                            }
                        } else {
                            validateData();
                        }
                    }else {
                        Toast.makeText(getActivity(), getString(R.string.permission_denied), Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
                }
                break;
            case R.id.commissioner_signature_iv:
                Intent intent = new Intent(context, SignatureActivity.class);
                startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;
        }
    }

    private void validateData() {

        sendLoaViewDetailsEntity.setWinCode(winCode);
        if (!roc_et.getText().toString().isEmpty()) {
            sendLoaViewDetailsEntity.setLoaNumber(roc_et.getText().toString());
        } else {
            Toast.makeText(context, getString(R.string.enter_roc), Toast.LENGTH_SHORT).show();
            return;
        }
        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())) {

        }else{
            if (!loaSignatureCaptured) {
                Toast.makeText(context, getString(R.string.signature_req), Toast.LENGTH_SHORT).show();
                return;
            }
        }

        if (date1 != null && DateAndTimeUtils.getStatusHistoryFormattedDate(date).equals(DateAndTimeUtils.getStatusHistoryFormattedDate(date1))) {
            sendLoaViewDetailsEntity.setLoaDateComment("");
        }
        sendLoaViewDetailsEntity.setLoaDescription(desc_et.getText().toString());
        sendLoaViewDetailsEntity.setLoaTemplateId(loaTemplateId);

        showConfirmationDialog();
    }

    private void showConfirmationDialog() {
        FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                LOAApproveView.this);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            getOtp();
        }
    }

    private void getOtp() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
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
        mobileRequestEntity.setType(2);
        mobileRequestEntity.setSanctionType("11");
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
                    bundle.putString("sanctionType", "11");
                    bundle.putString("status", "SUBMITTED");
                    bundle.putInt("type", 5);
                    DialogFragment otpFragment = OTPFragment.newInstance(LOAApproveView.this);
                    otpFragment.setArguments(bundle);
                    otpFragment.show(fragmentTransaction, "Dialog");
                    // approve_circle_iv.setEnabled(true);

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

    @Override
    public void onFinishedOTPDialog(String otp, boolean status) {
        if (status) {

            sendLoaData();

        }
    }

    private void sendLoaData() {
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(sendLoaViewDetailsEntity));
        mobileRequestEntity.setMilestoneAbbrevationLabel(""+SPHelper.getSP(context,"milestoneAbbrevationLabel"));
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.sendGenerateLoa(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    Toast.makeText(context,
                            context.getString(R.string.loa_generate_successfully), Toast.LENGTH_SHORT)
                            .show();
                    //   UnreadCountDAO.getUpdateLoaCount(context, SPHelper.getSP(context, "empDesgId"));

                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context, loginDetails.getEmployeeDesignationId());
                    int count = unreadCountEntity.getToBeGeneratedLOACount();
                    UnreadCountDAO.updateUnreadCount(context, Utils.ReadStatusType.LOA_RECORD, loginDetails.getEmployeeDesignationId(), --count);
                    Utils.requestForCounts(context, context.getContentResolver());

                    getActivity().getSupportFragmentManager().popBackStackImmediate();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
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

            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())) {
                sendLoaViewDetailsEntity.setLoaSignature(null);
            }else{
                sendLoaViewDetailsEntity.setLoaSignature(encodedImageSign);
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
            picker.setCallBack(new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker datePicker, int year, int month,
                                      int dayOfMonth) {
                    Calendar c = Calendar.getInstance();
                    c.set(year, month, dayOfMonth);
                    date1 = c.getTime();
                    long dateLong = date.getTime();
                    if (date1.before(date)) {
                        reasonAlertDialog(date1, dateLong);
                    } else if (date1.after(new Date())) {
                        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                        getDatePickerForFromDate(date, transaction);
                    } else if (date1 != null && DateAndTimeUtils.getStatusHistoryFormattedDate(date).equals(DateAndTimeUtils.getStatusHistoryFormattedDate(date1))) {
                        String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                        date_tv.setText(Html.fromHtml("<b>" + date_str + "</b>"));
                        // loaFormat = loaFormat.replace(loaDate, date_str);
                        // tempLoaFormat = tempLoaFormat.replace(loaDate, date_str);
                        try {
                            loaFormat = tempLoaFormat .replace("@Loa_Date", date_str)
                                    .replace("@Loa_Number", loaNumber)
                                    .replace("@Loa_Description", loaDescrption);

                            refreshWebview(loaFormat);
                        }catch (Exception e)
                        {
                            e.printStackTrace();
                        }

                        loaDate=date_str;

                        sendLoaViewDetailsEntity.setLoaDate(date.getTime());
                    }
                }
            });
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        }
        picker.show(transaction, "dialog");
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
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                // get user input and set it to result
                                // edit text
                                if (!userInput.getText().toString().isEmpty()) {
                                    String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                                    sendLoaViewDetailsEntity.setLoaDate(date.getTime());
                                    sendLoaViewDetailsEntity.setLoaDateComment(userInput.getText().toString());
                                    sendLoaViewDetailsEntity.setLoaTemplateId(loaTemplateId);
                                    date_tv.setText(Html.fromHtml("<b>" + date_str + "</b>"));
                                    //  loaFormat = loaFormat.replace(loaDate, date_str);
                                    //  tempLoaFormat = tempLoaFormat.replace(loaDate, date_str);
                                    try {
                                        loaFormat = tempLoaFormat.replace("@Loa_Number", loaNumber)
                                                .replace("@Loa_Date", date_str)
                                                .replace("@Loa_Description", loaDescrption);
                                        refreshWebview(loaFormat);
                                    }catch (Exception e)
                                    {
                                        e.printStackTrace();
                                    }

                                    loaDate =date_str;
                                } else {
                                    Toast.makeText(context, "Please enter reason", Toast.LENGTH_SHORT)
                                            .show();
                                    reasonAlertDialog(date, dateLong);
                                    return;
                                }
                            }
                        })
                .setNegativeButton("Cancel",
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();
                            }
                        });

        // create alert dialog
        AlertDialog alertDialog = alertDialogBuilder.create();

        // show it
        alertDialog.show();

    }

    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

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
    public void refreshWebview(final String loaString){
        //  loaView.loadData(loaString, "text/html; charset=utf-8", "UTF-8");
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                loaView.loadDataWithBaseURL("", loaString, "text/html", "UTF-8", null);
            }
        }, 10) ;

    }

    /**
     * Gets all templates.
     */
    public void getAllTemplates() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setLoaTemplateId(loaTemplateId);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getLOATemplateList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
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
                    final List<String> loaTemplateList = new ArrayList<>();
                    loaTemplateList.add("Select LOA Template");

                    for (LOATemplateEntity entity : loaTemplateEntities) {

                        loaTemplateList.add(entity.getName());

                    }
                    CustomSpinnerForEoatDesiAdapter loaTemplateListAdapter = new CustomSpinnerForEoatDesiAdapter(context, loaTemplateList);
                    loa_template_sp.setAdapter(loaTemplateListAdapter);

                    loa_template_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                            LOATemplateEntity loaTemplateEntity = new LOATemplateEntity();
                            if (loa_template_sp.getSelectedItemPosition() == 0) {
                                loaTemplateEntity.setId(0);
                                loaTemplateEntity.setName(null);
                                generate_loa_btn.setEnabled(false);
                                generate_loa_btn.setBackgroundColor(getResources().getColor(R.color.grey));
                            } else {
                                loaTemplateEntity.setId(loaTemplateEntities.get(loa_template_sp.getSelectedItemPosition() - 1).getId());
                                loaTemplateEntity.setName(loaTemplateEntities.get(loa_template_sp.getSelectedItemPosition() - 1).getName());
                                loaTemplateId = loaTemplateEntity.getId();
                                loa_view_ll.setVisibility(View.VISIBLE);
                                generate_loa_btn.setEnabled(true);
                                generate_loa_btn.setBackgroundColor(getResources().getColor(R.color.blue));
                                sendRequestForLoaData();
                                getLoaDetails();

                            }
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });
                }else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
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

}

