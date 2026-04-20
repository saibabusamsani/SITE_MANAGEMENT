package com.leadwinner.gpms_upsida;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileInfoEntity;
import com.leadwinner.gpms_upsida.dao.entity.OtpStatusEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.models.GCMPreferencesUtils;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.GPMSApplication.secureScreen;

public class TermsAndConditions extends AppCompatActivity implements View.OnClickListener {
    private TextView send_otp_tv, name_tv, emp_id, email_tv, phone_tv, address_tv, pancard_tv, adhar_tv,
            ulb_tv, phone_number_tv, resent_otp_tv, timer_tv, otp_verified;
    private LinearLayout otp_ll;
    private String employeeId, otp;
    private EditText otp_et;
    private Button submit_btn;
    private Context context;
    private LoginResponseEntity loginResponseEntity;
    private CheckBox checkbox;
    private ProgressDialog progressDialog;
    private APIService apiService;
    boolean syncData = false;


    /*
    * This page will come only once for a user first time login. User should accept
    * Terms and condition submit using OTP.
    * */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        secureScreen(TermsAndConditions.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terms_and_conditions);
        TextView terms_tv = (TextView) findViewById(R.id.terms_tv);
        send_otp_tv = (TextView) findViewById(R.id.send_otp_tv);
        otp_ll = (LinearLayout) findViewById(R.id.otp_ll);
        context = TermsAndConditions.this;

        name_tv = (TextView) findViewById(R.id.my_profile_name);
        ulb_tv = (TextView) findViewById(R.id.ulb);
        email_tv = (TextView) findViewById(R.id.my_profile_email);
        phone_tv = (TextView) findViewById(R.id.my_profile_phone);
        address_tv = (TextView) findViewById(R.id.my_profile_address);
        pancard_tv = (TextView) findViewById(R.id.my_profile_pancard);
        adhar_tv = (TextView) findViewById(R.id.my_profile_adhar);
        emp_id = (TextView) findViewById(R.id.emp_id);
        otp_verified = (TextView) findViewById(R.id.otp_verified);
        resent_otp_tv = (TextView) findViewById(R.id.resent_otp_tv);
        timer_tv = (TextView) findViewById(R.id.timer_tv);
        phone_number_tv = (TextView) findViewById(R.id.phone_number_tv);

        otp_et = (EditText) findViewById(R.id.input_otp_et);
        submit_btn = (Button) findViewById(R.id.submit_btn);
        Button btn_verify_otp = (Button) findViewById(R.id.btn_verify_otp);
        checkbox = (CheckBox) findViewById(R.id.checkbox);
        submit_btn.setOnClickListener(this);
        btn_verify_otp.setOnClickListener(this);

        send_otp_tv.setOnClickListener(this);
        terms_tv.setOnClickListener(this);
        resent_otp_tv.setOnClickListener(this);

        apiService = ApiUtils.getAPIService();
        Intent intent = getIntent();
        employeeId = intent.getStringExtra("employeeId");
        Log.w("userName", employeeId);
        loginResponseEntity = (LoginResponseEntity) intent.getSerializableExtra("responseEntity");
        MobileInfoEntity mobileInfoEntity = (MobileInfoEntity) intent.getSerializableExtra("mobileInfoEntity");
        Log.w("loginResponseEntity", loginResponseEntity.toString());
        //  Log.w("mobileInfoEntity", mobileInfoEntity.toString());
        setProfileDataToView();
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.send_otp_tv:

                if (NetworkConnectivityUtils.checkForNetworkConnectivity(TermsAndConditions.this)) {
                    requestOtp();
                } else {
                    Toast.makeText(TermsAndConditions.this, getString(R.string.toast_no_internet),
                            Toast.LENGTH_LONG).show();
                }
                break;
            case R.id.terms_tv:

                AlertDialog.Builder alertDialog = new AlertDialog.Builder(TermsAndConditions.this);
                LayoutInflater inflater = getLayoutInflater();
                @SuppressLint("InflateParams") View customView = inflater.inflate(R.layout.terms_and_conditions_view, null);
                TextView messageView = (TextView) customView.findViewById(R.id.tv_msg);
                loadDataFromAsset(messageView);
                alertDialog.setTitle("Terms and conditions");
                alertDialog.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                alertDialog.setMessage(messageView.getText().toString());
                alertDialog.show();

                break;
            case R.id.btn_verify_otp:
                if (!otp_et.getText().toString().isEmpty()) {
                    otp = otp_et.getText().toString().trim();
                    HideKeyBordUtils.hideSoftKeyBoard(TermsAndConditions.this);
                    if (NetworkConnectivityUtils.checkForNetworkConnectivity(TermsAndConditions.this)) {
                        verifyOtp();
                    } else {
                        Toast.makeText(TermsAndConditions.this, TermsAndConditions.this.getString(R.string.toast_no_internet),
                                Toast.LENGTH_LONG).show();
                    }
                }
                break;
            case R.id.resent_otp_tv:

                otp_et.setText("");
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(TermsAndConditions.this)) {
                    requestOtp();
                } else {
                    Toast.makeText(TermsAndConditions.this, getString(R.string.toast_no_internet),
                            Toast.LENGTH_LONG).show();
                }
                break;

            case R.id.submit_btn:
                submit_btn.setEnabled(false);
                if (checkbox.isChecked()) {
                    if (NetworkConnectivityUtils.checkForNetworkConnectivity(TermsAndConditions.this)) {
                        acceptingTermsAndCondition();
                    } else {
                        Toast.makeText(TermsAndConditions.this, getString(R.string.toast_no_internet),
                                Toast.LENGTH_LONG).show();
                        submit_btn.setEnabled(true);

                    }
                } else {
                    submit_btn.setEnabled(true);
                    Toast.makeText(TermsAndConditions.this, getString(R.string.accept_terms_and_conditions),
                            Toast.LENGTH_SHORT).show();
                }

                break;
        }
    }

    public void requestOtp() {
        progressDialog = ProgressDialog.show(TermsAndConditions.this, "", getString(R.string.please_wait_dialog));
        apiService.termsAndConditionRequestOtp(employeeId, SPHelper.getSP(context,"FCMToken")).enqueue(new Callback<OtpStatusEntity>() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onResponse(@NonNull Call<OtpStatusEntity> call, @NonNull Response<OtpStatusEntity> response) {
                progressDialog.dismiss();
                otp_ll.setVisibility(View.VISIBLE);
                send_otp_tv.setVisibility(View.GONE);
                resent_otp_tv.setAlpha(0.50f);

                if (response.isSuccessful()) {
                    OtpStatusEntity otpStatusEntity = new OtpStatusEntity();
                    otpStatusEntity = response.body();
                    if (otpStatusEntity != null) {
                        if (otpStatusEntity.getStatus()) {
                            timer_tv.setVisibility(View.VISIBLE);
                            timer();
                            String mobile = otpStatusEntity.getNumber();
                            String phoneNumberLastFourDigits = mobile.substring(mobile.length() - 4, mobile.length());
                            phone_number_tv.setText("One Time Password (OTP) has been sent to your mobile ******" + phoneNumberLastFourDigits + "," +
                                    " please enter same here");
                        } else if (!otpStatusEntity.getStatus() && otpStatusEntity.getMessage() != null) {
                            Toast.makeText(TermsAndConditions.this, "" + otpStatusEntity.getMessage(), Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(TermsAndConditions.this,
                                    getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                    .show();
                        }
                    } else {
                        Toast.makeText(TermsAndConditions.this,
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }

            }

            @Override
            public void onFailure(@NonNull Call<OtpStatusEntity> call, @NonNull Throwable t) {
                Toast.makeText(TermsAndConditions.this,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
                Log.w("Http", "" + t.toString());
                progressDialog.dismiss();

            }
        });

    }


    public void verifyOtp() {
        progressDialog = ProgressDialog.show(TermsAndConditions.this, "", getString(R.string.please_wait_dialog));
        apiService.termsAndConditionVerifyOtp(employeeId, otp).enqueue(new Callback<OtpStatusEntity>() {
            @Override
            public void onResponse(@NonNull Call<OtpStatusEntity> call, @NonNull Response<OtpStatusEntity> response) {
                progressDialog.dismiss();
                if (response.isSuccessful()) {
                    OtpStatusEntity otpStatusEntity = new OtpStatusEntity();
                    otpStatusEntity = response.body();
                    if (otpStatusEntity != null) {
                        if (otpStatusEntity.getStatus()) {
                            Toast.makeText(TermsAndConditions.this, "OTP verification successful", Toast.LENGTH_SHORT).show();
                            otp_ll.setVisibility(View.GONE);
                            otp_verified.setVisibility(View.VISIBLE);
                            submit_btn.setEnabled(true);
                            submit_btn.setVisibility(View.VISIBLE);

                            submit_btn.setAlpha(1f);
                        } else {
                            Toast.makeText(TermsAndConditions.this, "" + otpStatusEntity.getMessage(), Toast.LENGTH_SHORT).show();

                        }
                    } else {
                        Toast.makeText(TermsAndConditions.this,
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }

                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }
            }

            @Override
            public void onFailure(@NonNull Call<OtpStatusEntity> call, @NonNull Throwable t) {
                Toast.makeText(TermsAndConditions.this,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
                Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });

    }

    private void acceptingTermsAndCondition() {
        progressDialog = ProgressDialog.show(TermsAndConditions.this, "", getString(R.string.please_wait_dialog));
        apiService.termsAndConditionAccepting(employeeId).enqueue(new Callback<Void>() {
            @SuppressLint("ApplySharedPref")
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                progressDialog.dismiss();
                if (response.isSuccessful()) {
                    if (response.code() == Utils.OK) {
                        saveLoginDetails();

                        if(loginResponseEntity.isAdmin() || loginResponseEntity.isSuperAdmin()){
                            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                            if(!loginResponseEntity.isSuperAdmin()) {
                                loginDetails.setEmployeeDesignationId(loginResponseEntity.getUlbList().get(0).getEmployeeDesignationId());
                                loginDetails.setUlbCode(loginResponseEntity.getUlbList().get(0).getUlbCode());
                                loginDetails.setUlbGradeId(loginResponseEntity.getUlbList().get(0).getUlbGradeId());
                                loginDetails.setDesignation(loginResponseEntity.getUlbList().get(0).getDesignationName());
                                loginDetails.setDesignationId(loginResponseEntity.getUlbList().get(0).getDesignationId());

                                // loginDetails.setEmployeeDesignationId(responseEntity.getUlbList().get(0).getEmployeeDesignationId());
                                SPHelper.setSP(context, "empDesgId", loginResponseEntity.getUlbList().get(0).getEmployeeDesignationId());
                                SPHelper.setSP(context, "ulbCodeLogo", loginResponseEntity.getUlbList().get(0).getUlbCode());
                            }else{
                                loginDetails.setEmployeeId(loginResponseEntity.getEmployeeId());
                                loginDetails.setDesignation(loginResponseEntity.getDesignation());
                                loginDetails.setDesignationId(loginResponseEntity.getDesignationId());
                                SPHelper.setSP(context, "empDesgId", String.valueOf(loginResponseEntity.getDesignationId()));
                                SPHelper.setSP(context, "ulbCodeLogo", "GPMS");
                            }

                            SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(loginDetails));
                            SharedPreferences preferences1 = GCMPreferencesUtils.getGCMPreferences(context);
                            SharedPreferences.Editor editor1 = preferences1.edit();
                            editor1.putString(context.getString(R.string.pref_login_details), new Gson().toJson(loginDetails));
                            editor1.commit();
                            Intent intent = new Intent();
                            intent.setClass(TermsAndConditions.this, MainActivity.class);
                            if (intent != null) {
                                startActivity(intent);
                                finish();
                            }
                        }else {
                            syncData = new DBUtils(context).syncMasterData(2);
                        }

                        Toast.makeText(TermsAndConditions.this, " success", Toast.LENGTH_SHORT).show();
                    } else {
                        submit_btn.setEnabled(true);
                        submit_btn.setVisibility(View.VISIBLE);
                        Toast.makeText(TermsAndConditions.this, "failed", Toast.LENGTH_SHORT).show();

                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Toast.makeText(TermsAndConditions.this,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
                Log.w("Http", "" + t.toString());
                submit_btn.setEnabled(true);
                submit_btn.setVisibility(View.VISIBLE);
                progressDialog.dismiss();

            }
        });
    }


    private void loadDataFromAsset(TextView messageView) {

        try {
            // get input stream for text
            InputStream is = getAssets().open("nda.txt");
            // check size
            int size = is.available();
            // create buffer for IO
            byte[] buffer = new byte[size];
            // get data to buffer
            is.read(buffer);
            // close stream
            is.close();
            // set result to TextView
            messageView.setText(new String(buffer));
        } catch (IOException ex) {
            Log.w("Exception: ", "" + ex);
        }

    }

    /**
     * setting the 60 seconds timer for otp
     */

    private void timer() {
        new CountDownTimer(120000, 1000) {
            @SuppressLint({"SetTextI18n", "DefaultLocale"})
            public void onTick(long millisUntilFinished) {
                int seconds = (int) (millisUntilFinished / 1000);
                int minutes = seconds / 60;
                seconds = seconds % 60;
                timer_tv.setText("( " + String.format("%02d", minutes)
                        + ":" + String.format("%02d", seconds) + " )");
                //   timer_tv.setText("( " + "0 : " + millisUntilFinished / 1000 + " )");
                resent_otp_tv.setEnabled(false);
                resent_otp_tv.setAlpha(0.50f);
            }

            public void onFinish() {
                timer_tv.setVisibility(View.GONE);
                resent_otp_tv.setEnabled(true);
                resent_otp_tv.setAlpha(1f);
            }

        }.start();
    }

    @SuppressLint("SetTextI18n")
    private void setProfileDataToView() {

        Log.w("FragProfile", loginResponseEntity.toString());

        name_tv.setText("" + loginResponseEntity.getEmployeeName());

        List<ULBEntity> ulbEntities = loginResponseEntity.getUlbList();
        StringBuilder ulbList = new StringBuilder();
        for (int i = 0; i < ulbEntities.size(); i++) {
            ulbList.append(ulbEntities.get(i).getUlbName()).append("\n");
        }
        ulb_tv.setText(ulbList.toString());

        // department_tv.setText(entity.getDepartment());
        email_tv.setText(loginResponseEntity.getEmail());
        phone_tv.setText(loginResponseEntity.getMobileNumber());
        address_tv.setText(loginResponseEntity.getAddress());
       // pancard_tv.setText(loginResponseEntity.getPanNumber());
       // adhar_tv.setText(loginResponseEntity.getAadharNumber());
        emp_id.setText(loginResponseEntity.getEmployeeId());


    }


    @Override
    public void onPause() {
        super.onPause();
        LocalBroadcastManager.getInstance(this).unregisterReceiver(
                otpReceiver);
    }

    @Override
    public void onResume() {
        super.onResume();
        LocalBroadcastManager.getInstance(this).registerReceiver(
                otpReceiver, new IntentFilter("otp_intent"));
    }

    private final BroadcastReceiver otpReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String otpMsg = intent.getStringExtra("otp");
            //    Toast.makeText(getActivity(),"otpMsg : "+otpMsg,Toast.LENGTH_SHORT).show();
            Pattern pattern = Pattern.compile("(|^)\\d{6}");
            Matcher matcher = pattern.matcher(otpMsg);
            String autoFillOTP;
            if (matcher.find()) {
                autoFillOTP = matcher.group();
                otp_et.setText(autoFillOTP);
            }
        }
    };

    private void saveLoginDetails() {
        Log.w("LoginActivity", loginResponseEntity.toString());
        /*SharedPreferences preferences = Utils.getGCMPreferences(context);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(getString(R.string.pref_login_details), new Gson().toJson(loginResponseEntity));
        editor.apply();*/
        SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(loginResponseEntity));


        if (loginResponseEntity.getUlbList() != null
                && !loginResponseEntity.getUlbList().isEmpty()) {
            ULBDAO.saveOrUpdateULB(context, loginResponseEntity.getUlbList());
        }
        if (loginResponseEntity.getTotalWorks() != null
                && !loginResponseEntity.getTotalWorks().isEmpty()) {
            ULBDAO.saveOrUpdateNoOfWorks(context, loginResponseEntity.getTotalWorks());
        }
    }


    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
                .setMessage("Are you sure you want to exit?")
                .setCancelable(false)
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        TermsAndConditions.this.finish();
                    }
                })
                .setNegativeButton("No", null)
                .show();

    }

}


//===================================================================================================================

