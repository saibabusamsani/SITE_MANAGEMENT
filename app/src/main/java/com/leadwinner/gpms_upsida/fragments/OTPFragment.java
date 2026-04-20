package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.OtpStatusEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 9/22/2017.
 */
public class OTPFragment extends DialogFragment implements View.OnClickListener {

    private View rootView;
    private EditText otp_et;
    private Context context;
    private TextView valid_otp_tv;
    private TextView resent_otp_tv;
    private TextView timer_tv;
    private String winCode;
    private String otp;
    private String sanctionType;
    APIService apiService;
    private int type = 0;
    private String status = "";
    private boolean isOtpVerified=false;


    public interface OTPDialogListener {
        void onFinishedOTPDialog(String otp, boolean status);
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_FRAME, android.R.style.Theme_Holo_Light_Dialog);
    }

    public static OTPFragment newInstance(OTPDialogListener listener) {
        OTPFragment frag = new OTPFragment();
        frag.setTargetFragment((Fragment) listener, 1);
        Bundle args = new Bundle();
        args.putString("title", "OTP View");
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.otp_new, container, false);
            context = getActivity();
            Button verify_otp_btn = (Button) rootView.findViewById(R.id.btn_verify_otp);
            otp_et = (EditText) rootView.findViewById(R.id.input_otp_et);
            valid_otp_tv = (TextView) rootView.findViewById(R.id.valid_otp_tv);
            resent_otp_tv = (TextView) rootView.findViewById(R.id.resent_otp_tv);
            timer_tv = (TextView) rootView.findViewById(R.id.timer_tv);
            resent_otp_tv.setOnClickListener(this);
            verify_otp_btn.setOnClickListener(this);
            getDialog().requestWindowFeature(Window.FEATURE_NO_TITLE);
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.argb(0, 200, 200, 200)));
            apiService = ApiUtils.getAPIService();

            String phoneNumber = getArguments().getString("phoneNumber");
            winCode = getArguments().getString("winCode");
            status = getArguments().getString("status");
            sanctionType = getArguments().getString("sanctionType");
            type= getArguments().getInt("type");
            TextView phone_number_tv = (TextView) rootView.findViewById(R.id.phone_number_tv);
            String phoneNumberLastFourDigits = phoneNumber.substring(phoneNumber.length() - 4, phoneNumber.length());
            phone_number_tv.setText("One Time Password (OTP) has been sent to your mobile ******" + phoneNumberLastFourDigits + "," +
                    " please enter same here");
            resent_otp_tv.setAlpha(0.50f);
            timer();
        }
        return rootView;
    }

    /**
     * setting the 60 seconds timer for otp
     */

    private void timer() {
        new CountDownTimer(60000, 1000) {
            public void onTick(long millisUntilFinished) {
                timer_tv.setText("( " + "0 : " + millisUntilFinished / 1000 + " )");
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


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_verify_otp:
                if (!otp_et.getText().toString().isEmpty()) {
                    otp = otp_et.getText().toString();
                    sendOtp();
                }
                break;
            case R.id.resent_otp_tv:
                getOtp();
                otp_et.setText("");
                break;
        }

    }

    private void sendOtp() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            //new SendingOtpTask().execute();
            verifyOtp();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void verifyOtp() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setStatus(status);
        mobileRequestEntity.setSanctionType(sanctionType);
        mobileRequestEntity.setType(type);
        mobileRequestEntity.setOtp(otp);
        apiService.verifyOtpAsn(mobileRequestEntity).enqueue(new Callback<OtpStatusEntity>() {
            @Override
            public void onResponse(Call<OtpStatusEntity> call, Response<OtpStatusEntity> response) {
                progressDialog.dismiss();
                OtpStatusEntity otpStatusEntity =null;
                if(response.code()==Utils.OK){
                    otpStatusEntity =response.body();
                    if (otpStatusEntity != null) {
                        if (otpStatusEntity.getStatus() && otpStatusEntity.getMessage() != null) {
                            valid_otp_tv.setVisibility(View.VISIBLE);
                            valid_otp_tv.setText(" " + otpStatusEntity.getMessage());
                        } else {
                            Toast.makeText(context, getResources().getString(R.string.otp_verified), Toast.LENGTH_SHORT).show();
                            isOtpVerified=true;
                            try {

                                ((OTPDialogListener) getTargetFragment()).onFinishedOTPDialog(otp, otpStatusEntity.getStatus());
                            }catch (Exception e){
                                Log.e(Utils.EXCEPTION,e.toString());
                            }
                            getDialog().dismiss();
                        }
                    } else {
                        Toast.makeText(getActivity(),
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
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
            public void onFailure(Call<OtpStatusEntity> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());
            }
        });

    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
       try {
           if (!isOtpVerified){
               switch (status){
                   case "APPROVED":{
                       ApprovalFlowHelper.approve_iv.setChecked(false);

                       break;
                   }
                   case "CHECKED":{
                       ApprovalFlowHelper.checked_iv.setChecked(false);

                       break;
                   }
                   case "REVERTED":{
                       ApprovalFlowHelper.resubmit_tick_mark_iv.setChecked(false);

                       break;
                   }
                   case "REJECTED":{
                       ApprovalFlowHelper.reject_tick_mark_iv.setChecked(false);

                       break;
                   }
                   case "RECALL_FOR_TENDER":{
                       ApprovalFlowHelper.recall_tick_mark_iv.setChecked(false);

                       break;
                   }
               }

               ApprovalFlowHelper.approve_iv.setChecked(false);
           }
       }catch (Exception e){

       }
    }

    @Override
    public void onPause() {
        super.onPause();
        LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(
                otpReceiver);
    }

    @Override
    public void onResume() {
        super.onResume();
        LocalBroadcastManager.getInstance(getActivity()).registerReceiver(
                otpReceiver, new IntentFilter("otp_intent"));
    }


    private void getOtp() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
           // new SendingRequestForOTPInfoTask().execute();
            getOTP();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

        }
    }


    private void getOTP() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setStatus(status);
        mobileRequestEntity.setType(type);
        mobileRequestEntity.setSanctionType(sanctionType);
        apiService.getOTPASN(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code()== Utils.OK) {
                    timer();
                    timer_tv.setVisibility(View.VISIBLE);
                    Toast.makeText(context, "OTP Sent to your Mobile number", Toast.LENGTH_SHORT).show();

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
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());
            }
        });
    }



    /* private class SendingRequestForOTPInfoTask extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;
        boolean status;

        @Override
        protected void onPreExecute() {
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
            super.onPreExecute();
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                status = new HttpHelper(context).getOtp(winCode, sanctionType);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            if (status) {
                timer();
                timer_tv.setVisibility(View.VISIBLE);
                Toast.makeText(context, "OTP Sent to your Mobile number", Toast.LENGTH_SHORT).show();

            } else {
                Toast.makeText(context, "Failed", Toast.LENGTH_SHORT).show();
            }

        }
    }
*/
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


}
