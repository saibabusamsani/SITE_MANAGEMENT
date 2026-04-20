package com.leadwinner.gpms_upsida;

import android.app.ProgressDialog;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.dao.entity.OtpStatusEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.PasswordStrength;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.GPMSApplication.secureScreen;

public class NewPasswordActivity extends AppCompatActivity implements View.OnClickListener {


    private EditText et_enter_pw, et_confirm_pw;
    private Button btn_send_pw;
    private String userName;
    private String password;
    private CheckBox showPassword_cb;
    private OtpStatusEntity otpStatusEntity = null;
    View password1;
    View password2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        secureScreen(NewPasswordActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_password);

        //toolbar = (Toolbar) findViewById(R.id.toolbar);
        getSupportActionBar().hide();
        showPassword_cb = (CheckBox) findViewById(R.id.show_password_cb);

        et_enter_pw = (EditText) findViewById(R.id.et_pw);
        et_confirm_pw = (EditText) findViewById(R.id.et_cnf_pw);
        btn_send_pw = (Button) findViewById(R.id.btn_send_pw);
        password1 = (View) findViewById(R.id.password1);
        password2 = (View) findViewById(R.id.password2);
        et_enter_pw.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {

            }

            @Override
            public void afterTextChanged(Editable s)
            {
              if (s.toString().length()!=0)
              {
                  PasswordStrength.calculateStrength(s.toString(),password1). getValue();
              }

               /* if(PasswordStrength.calculateStrength(s.toString()). getValue() < PasswordStrength.STRONG.getValue())
                {

                }*/
            }
        });

        /*
        * we are getting userName from SharedPref. It was saved to Sharedpref at time of login.
        * */
        userName = SPHelper.getSP(NewPasswordActivity.this, "user_name_cp");
        otpStatusEntity = new OtpStatusEntity();

        btn_send_pw.setOnClickListener(this);
        showPassword_cb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (showPassword_cb.isChecked()) {
                    et_enter_pw.setTransformationMethod(null);
                    et_confirm_pw.setTransformationMethod(null);
                } else {
                    et_enter_pw.setTransformationMethod(new PasswordTransformationMethod());
                    et_confirm_pw.setTransformationMethod(new PasswordTransformationMethod());
                }
            }
        });

    }

    public void onClick(View v) {
        if (v == btn_send_pw) {

            validate();

        }
    }

    private void validate() {

        if (et_enter_pw.getText().toString().isEmpty()) {
            Toast.makeText(NewPasswordActivity.this, "Please enter password", Toast.LENGTH_SHORT).show();
        } else if (et_confirm_pw.getText().toString().isEmpty()) {
            Toast.makeText(NewPasswordActivity.this, "Please Confirm password", Toast.LENGTH_SHORT).show();
        }
        else if (PasswordStrength.calculateStrength(et_enter_pw.getText().toString(),password1). getValue() < PasswordStrength.MEDIUM.getValue())
        {
            Toast.makeText(NewPasswordActivity.this, R.string.password_text, Toast.LENGTH_LONG).show();

        }
       else {
            HideKeyBordUtils.hideSoftKeyBoard(NewPasswordActivity.this);
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(NewPasswordActivity.this)) {

                  if (!isSamepass()) {
                    Toast.makeText(NewPasswordActivity.this, "Password mismatching ", Toast.LENGTH_SHORT).show();
                }else {
                      password = et_enter_pw.getText().toString();
                        sendNewPassword();
                  }
            } else {
                Toast.makeText(NewPasswordActivity.this, getString(R.string.toast_no_internet),
                        Toast.LENGTH_LONG).show();
            }

        }
    }

    private void sendNewPassword() {
        final ProgressDialog progressDialog = ProgressDialog.show(NewPasswordActivity.this, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        apiService.changePassword(userName, password,SPHelper.getSP(NewPasswordActivity.this,"pwdChangeToken")).enqueue(new Callback<OtpStatusEntity>() {
            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
            @Override
            public void onResponse(Call<OtpStatusEntity> call, Response<OtpStatusEntity> response) {
                progressDialog.dismiss();

                if (response.code() == Utils.OK) {
                    otpStatusEntity = response.body();
                    if (otpStatusEntity != null) {
                        if (otpStatusEntity.getStatus()) {
                    /*
                    * If password changed  successfully  then we are logging out the user.
                    * */
                            DBUtils.logout(NewPasswordActivity.this);
                          /*  Intent i = new Intent(NewPasswordActivity.this, LoginActivity.class);
                            startActivity(i);
                            finishAffinity();
*/
                        } else {
                            Toast.makeText(NewPasswordActivity.this,
                                    "" + otpStatusEntity.getMessage(), Toast.LENGTH_SHORT)
                                    .show();
                        }
                    } else {
                        Toast.makeText(NewPasswordActivity.this,
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                }else{
                    Toast.makeText(NewPasswordActivity.this,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call<OtpStatusEntity> call, Throwable t) {
                Toast.makeText(NewPasswordActivity.this,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });


    }

    private boolean isSamepass() {
        return et_enter_pw.getText().toString().equals(et_confirm_pw.getText().toString());
    }

}
