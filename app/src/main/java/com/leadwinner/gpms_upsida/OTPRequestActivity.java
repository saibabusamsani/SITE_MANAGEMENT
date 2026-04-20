package com.leadwinner.gpms_upsida;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.dao.entity.OtpStatusEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.GPMSApplication.secureScreen;

public class OTPRequestActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tv_otp_msg, tv_user_name, timer_tv;
    private EditText et_enter_otp;
    private LinearLayout ll_otp;
    private Button btn_generate_otp, btn_send_otp, btn_resend_otp;
    private String employeeId;
    private String str_otp;
    private ProgressDialog progressDialog;
    private APIService apiService;
    OtpStatusEntity otpStatusEntity = null;


    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        secureScreen(OTPRequestActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otprequest);
        //toolbar = (Toolbar) findViewById(R.id.toolbar);
        getSupportActionBar().hide();
        init();
        btn_generate_otp.setVisibility(View.VISIBLE);
        employeeId = SPHelper.getSP(OTPRequestActivity.this, "user_name_cp");
        btn_generate_otp.setOnClickListener(this);
        btn_send_otp.setOnClickListener(this);
        btn_resend_otp.setOnClickListener(this);
        tv_user_name.setText("" + employeeId);

        apiService = ApiUtils.getAPIService();
        otpStatusEntity=new OtpStatusEntity();

    }

    private void init() {

        tv_otp_msg = (TextView) findViewById(R.id.tv_otp_msg);
        tv_user_name = (TextView) findViewById(R.id.tv_user_name);
        et_enter_otp = (EditText) findViewById(R.id.et_enter_otp);
        ll_otp = (LinearLayout) findViewById(R.id.ll_otp);
        btn_generate_otp = (Button) findViewById(R.id.btn_generate_otp);
        btn_send_otp = (Button) findViewById(R.id.btn_send_otp);
        btn_resend_otp = (Button) findViewById(R.id.btn_resend_otp);
        timer_tv = (TextView) findViewById(R.id.timer_tv);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_generate_otp:
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(OTPRequestActivity.this)) {
                    requestOtp();
                    timer();
                } else {
                    Toast.makeText(OTPRequestActivity.this, getString(R.string.toast_no_internet),
                            Toast.LENGTH_LONG).show();
                }
                break;
            case R.id.btn_send_otp:
                str_otp = et_enter_otp.getText().toString().trim();

                HideKeyBordUtils.hideSoftKeyBoard(OTPRequestActivity.this);
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(OTPRequestActivity.this)) {
                    verifyOtp();
                } else {
                    Toast.makeText(OTPRequestActivity.this, OTPRequestActivity.this.getString(R.string.toast_no_internet),
                            Toast.LENGTH_LONG).show();
                }
                break;
            case R.id.btn_resend_otp:
                et_enter_otp.setText("");
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(OTPRequestActivity.this)) {
                    requestOtp();
                    timer();
                } else {
                    Toast.makeText(OTPRequestActivity.this, getString(R.string.toast_no_internet),
                            Toast.LENGTH_LONG).show();
                }
                break;
        }

    }



    private void requestOtp() {
        progressDialog = ProgressDialog.show(OTPRequestActivity.this, "", getString(R.string.please_wait_dialog));
        apiService.getOtpForChangePassword(employeeId).enqueue(new Callback<OtpStatusEntity>() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onResponse(Call<OtpStatusEntity> call, Response<OtpStatusEntity> response) {
                progressDialog.dismiss();

                if (response.code() == Utils.CREATED) {
                    otpStatusEntity = response.body();
                    if (otpStatusEntity != null) {
                        if (otpStatusEntity.getStatus()) {

                   /* OTPDailog dialog = new OTPDailog(OTPRequestActivity.this);
                    dialog.show();*/
                            btn_generate_otp.setVisibility(View.GONE);
                            String mobile = otpStatusEntity.getNumber();
                            tv_otp_msg.setText("OTP has been sent on " + mobile);
                            // Toast.makeText(OTPRequestActivity.this, "OTP has been sent on " + otpStatusEntity.getNumber(), Toast.LENGTH_SHORT).show();
                            ll_otp.setVisibility(View.VISIBLE);

                        } else if (!otpStatusEntity.getStatus() && otpStatusEntity.getMessage() != null) {
                            Toast.makeText(OTPRequestActivity.this, "" + otpStatusEntity.getMessage(), Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(OTPRequestActivity.this,
                                    getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                    .show();
                        }
                    } else {
                        Toast.makeText(OTPRequestActivity.this,
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }

                }else {
                    Toast.makeText(OTPRequestActivity.this,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call<OtpStatusEntity> call, Throwable t) {
                progressDialog.dismiss();
                Toast.makeText(OTPRequestActivity.this,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void verifyOtp() {
        progressDialog = ProgressDialog.show(OTPRequestActivity.this, "", getString(R.string.please_wait_dialog));
        apiService.verifyOtpForChangePassword(employeeId, str_otp).enqueue(new Callback<OtpStatusEntity>() {
            @Override
            public void onResponse(Call<OtpStatusEntity> call, Response<OtpStatusEntity> response) {
                progressDialog.dismiss();

                if (response.code() == Utils.OK) {
                    otpStatusEntity = response.body();
                    if (otpStatusEntity != null) {
                        if (otpStatusEntity.getStatus()) {
                            SPHelper.setSP(OTPRequestActivity.this,"pwdChangeToken",otpStatusEntity.getToken());
                            Toast.makeText(OTPRequestActivity.this, "OTP verification successful", Toast.LENGTH_SHORT).show();
                            Intent i = new Intent(OTPRequestActivity.this, NewPasswordActivity.class);
                            startActivity(i);
                            finish();
                        } else {
                            Toast.makeText(getApplicationContext(), getString(R.string.valid_otp), Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(OTPRequestActivity.this,
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }

                }else {
                    Toast.makeText(OTPRequestActivity.this,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call<OtpStatusEntity> call, Throwable t) {
                progressDialog.dismiss();
                Toast.makeText(OTPRequestActivity.this,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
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

    private void timer() {


        new CountDownTimer(120000, 1000) {
            @SuppressLint({"SetTextI18n", "DefaultLocale"})
            public void onTick(long millisUntilFinished) {
                int seconds = (int) (millisUntilFinished / 1000);
                int minutes = seconds / 60;
                seconds = seconds % 60;
                timer_tv.setVisibility(View.VISIBLE);
                timer_tv.setText("( " + String.format("%02d", minutes)
                        + ":" + String.format("%02d", seconds) + " )");
                btn_resend_otp.setVisibility(View.GONE);

            }

            public void onFinish() {
                tv_otp_msg.setText(getResources().getString(R.string.send_otp_msg));
                timer_tv.setVisibility(View.GONE);
                btn_resend_otp.setVisibility(View.VISIBLE);
            }

        }.start();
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
                et_enter_otp.setText(autoFillOTP);
            }
        }
    };

}
