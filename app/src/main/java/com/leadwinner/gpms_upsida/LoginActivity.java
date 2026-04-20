package com.leadwinner.gpms_upsida;

import static com.leadwinner.gpms_upsida.GPMSApplication.secureScreen;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.entity.LoginRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.fragments.ChangeIpDialog;
import com.leadwinner.gpms_upsida.models.AppVersionName;
import com.leadwinner.gpms_upsida.models.DeviceIdUtils;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends Activity implements View.OnClickListener {

    private static final int LOCATION_ENABLED = 200;
    private static final String TAG = "LoginActivity";
    private final static int PLAY_SERVICES_RESOLUTION_REQUEST = 9000;
    APIService apiService;
    LoginResponseEntity responseEntity;
    boolean syncData = false;
    LocationListener locationListener;
    private EditText userName_et, password_et;
    private Button login_btn;
    private ProgressDialog dialog;
    private String regdId;
    private Context context;
    private CoordinatorLayout coordinatorLayout;
    private LocationManager locationManager;
    private LoginRequestEntity requestEntity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        secureScreen(LoginActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_screen);
        userName_et = (EditText) findViewById(R.id.username_et);
        password_et = (EditText) findViewById(R.id.password_et);
        login_btn = (Button) findViewById(R.id.login_button);
        Button login_forgot = (Button) findViewById(R.id.login_forgot);
        Button login_ip = (Button) findViewById(R.id.login_ip);
        requestEntity = new LoginRequestEntity();

        coordinatorLayout = (CoordinatorLayout) findViewById(R.id.coordinatorLayout);

        context = LoginActivity.this;
        login_btn.setOnClickListener(this);
        login_forgot.setOnClickListener(this);
        login_ip.setOnClickListener(this);
        apiService = ApiUtils.getAPIService();

        password_et.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if ((event != null && (event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) || (actionId == EditorInfo.IME_ACTION_DONE)) {
                    loginClick();
                }
                return false;
            }
        });

        if (ContextCompat.checkSelfPermission(getApplicationContext(), android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getApplicationContext(), android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION, android.Manifest.permission.ACCESS_COARSE_LOCATION}, 101);

        }


        locationListener = new LocationListener() {
            public void onLocationChanged(Location location) {
                // Called when a new location is found by the network location provider. n location.getLatitude() + "," + location.getLongitude()
                // Log.d("Latitude","location"+location.getLatitude() +" "+location.getLongitude());
                requestEntity.setMobileLastLocation(location.getLatitude() + "," + location.getLongitude());
            }

            public void onStatusChanged(String provider, int status, Bundle extras) {
                Log.w("onStatusChanged", "Changed " + status + " " + provider);
            }

            public void onProviderEnabled(String provider) {


            }

            public void onProviderDisabled(String provider) {

            }
        };
        // Register the listener with the Location Manager to receive location updates
        if (LocationAlertUtils.isLocationEnabled(context)) {
            locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 0, 0, locationListener);
        } else {
            showGPSAlert();
        }

        /*if (RootUtil.isDeviceRooted())
        {
            Toast.makeText(LoginActivity.this, "Your device is rooted , you can't use this app ", Toast.LENGTH_SHORT).show();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                finishAffinity();
            }
        }*/

        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(task -> {
            if (!task.isSuccessful()) {
                Log.w("FirebaseInstanceId", "getInstanceId failed", task.getException());
                return;
            }
            regdId = task.getResult();
            SPHelper.setSP(context, "FCMToken", regdId);

            Log.d("FirebaseInstanceId", regdId);
        });
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.login_button:
                if (userName_et.getText().toString().isEmpty()) {
                    errorInSnackbar("Please enter username");
                } else if (password_et.getText().toString().isEmpty()) {
                    errorInSnackbar("Please enter password");
                } else {
                    loginClick();
                }
                break;
            case R.id.login_forgot:
                //we are passing employeeID as username in shared pref
                SPHelper.setSP(LoginActivity.this, "user_name_cp", userName_et.getText().toString());
                HideKeyBordUtils.hideSoftKeyBoard(LoginActivity.this);
                forgotPassword();

                break;
            case R.id.login_ip:
                ChangeIpDialog dialog = new ChangeIpDialog(this);
                dialog.show();

                break;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == LOCATION_ENABLED) {
            //Log.w("location","Enabled");
             locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);
            if (ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                // TODO: Consider calling
                //    ActivityCompat#requestPermissions
                // here to request the missing permissions, and then overriding
                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                //                                          int[] grantResults)
                // to handle the case where the user grants the permission. See the documentation
                // for ActivityCompat#requestPermissions for more details.
                return;
            }
            locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 0, 0, locationListener);
        } else {
            showGPSAlert();
        }
    }

    private void errorInSnackbar(String error) {
        Snackbar snackbar = Snackbar
                .make(coordinatorLayout, error, Snackbar.LENGTH_LONG);
        snackbar.show();
        View sbView = snackbar.getView();
        TextView textView = (TextView) sbView.findViewById(com.google.android.material.R.id.snackbar_text);
        sbView.setBackgroundColor(Color.RED);
        textView.setTextColor(Color.WHITE);
        textView.setTypeface(null, Typeface.BOLD);
        snackbar.show();
    }

    private void forgotPassword() {

        if (userName_et.getText().toString().isEmpty()) {
            errorInSnackbar("Please enter username");
        } else {

            Intent i = new Intent(LoginActivity.this, OTPRequestActivity.class);
            startActivity(i);
           /* Bundle b = new Bundle();
            b.putString("user_id",userName_et.getText().toString());
            Intent i = new Intent(this, NewPasswordActivity.class);
            i.putExtras(b);
            startActivity(i);*/
        }
    }

    private void loginClick() {
        login_btn.setEnabled(false);
        dialog = ProgressDialog.show(context, "", getString(R.string.progress_authentiation));

        HideKeyBordUtils.hideSoftKeyBoard(LoginActivity.this);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(task -> {
                if (!task.isSuccessful()) {
                    // Log and handle the failure case
                    Log.w("FirebaseInstanceId", "Fetching FCM token failed", task.getException());
                    return; // Exit if the task failed
                }

                // Safely retrieve the token
                String regdId = task.getResult();
                if (regdId != null) {
                    // Save the token in SharedPreferences or handle it as needed
                    SPHelper.setSP(context, "FCMToken", regdId);
                    sendData();

                    Log.d("FirebaseInstanceId", "FCM Token: " + regdId);
                } else {
                    Log.w("FirebaseInstanceId", "Token is null");
                }
            });

        } else {
            login_btn.setEnabled(true);
            errorInSnackbar(getString(R.string.toast_no_internet));
            dialog.dismiss();
        }
    }

    private void sendData() {


        String userName = userName_et.getText().toString().trim();
        String password = password_et.getText().toString().trim();

        if (Validation.isValidText(userName) && Validation.isValidText(password)) {
            requestEntity.setRegId(regdId);
            requestEntity.setDeviceModel(Build.MODEL);
            requestEntity.setDeviceId(DeviceIdUtils.getDeviceId(context));
            requestEntity.setVersionName(AppVersionName.getAppVersionName(context));
            SPHelper.setSP(LoginActivity.this, "user_name_cp", userName_et.getText().toString());
            requestEntity.setEmployeeId(userName);
            requestEntity.setPassword(password);
            requestEntity.setMobileIpAddress(Utils.getLocalIpAddress());

        } else {
            dialog.dismiss();
            errorInSnackbar(getString(R.string.auth_unauthorised));
            return;
        }
        Log.w("Http", requestEntity.toString());
        apiService.login(requestEntity).enqueue(new Callback<LoginResponseEntity>() {
            @Override
            public void onResponse(Call<LoginResponseEntity> call, Response<LoginResponseEntity> response) {
                dialog.dismiss();
                login_btn.setEnabled(true);
                //  Log.w("Http", response.toString());
                if (response.code() == Utils.OK) {
                    responseEntity = response.body();
                    /*JsonObject object = response.body().getAsJsonObject();
                    responseEntity = new Gson().fromJson(object, new TypeToken<LoginResponseEntity>() {
                    }.getType());*/
                      Log.w("Http",""+ responseEntity.isSuperAdmin());

                    switch (responseEntity.getStatus()) {
                        case Utils.AUTH_SUCCESS:
                            if (responseEntity.isHasAgreedTerms()) {
                                Log.w("saveLoginDetails1",""+ responseEntity.isSuperAdmin());
                                saveLoginDetails(responseEntity);
                                SPHelper.setSP(context,"timerValueForAutoSave","5");
                                SPHelper.setSP(context, "AreaHierarchy", new Gson().toJson(responseEntity.getAreaHierarchy()));
                                syncData = new DBUtils(context).syncMasterData(1);

                            } else {
                                Intent intent = new Intent();
                                intent.setClass(LoginActivity.this, TermsAndConditions.class);
                                intent.putExtra("employeeId", responseEntity.getEmployeeId());
                                intent.putExtra("responseEntity", responseEntity);
                                if (intent != null) {
                                    startActivity(intent);
                                    finish();
                                }
                            }
                            Utils.setAlarm(LoginActivity.this, Utils.ALARM_INTERVAL);
                            SPHelper.setSP(context, LabelUtils.ADMIN_SANCTION_LABEL, responseEntity.getAdminSanctionLabel());
                            SPHelper.setSP(context, LabelUtils.WARD_LABEL_NAME, responseEntity.getWardLabel());
                            SPHelper.setSP(context, LabelUtils.LOCALITY_LABEL_NAME, responseEntity.getLocalityLabel());
                            SPHelper.setSP(context, LabelUtils.CLASS_ROOM_CODE, responseEntity.getClassRoomCode());
                            SPHelper.setSP(context, LabelUtils.WORK_NAME_LABEL, responseEntity.getWorkNameLabel());
                            SPHelper.setSP(context, LabelUtils.ULB_LABEL_NAME, responseEntity.getUlbLabel());
                            SPHelper.setSP(context, LabelUtils.TECHNICAL_SANCTION_LABEL, responseEntity.getTechnicalSanctionLabel());
                            SPHelper.setSP(context, LabelUtils.TECHNICAL_SANCTION_ABBREVATION, responseEntity.getTechnicalSanctionAbbrevation());
                            SPHelper.setSP(context, LabelUtils.ADMIN_SANCTION_ABBREVATION, responseEntity.getAdminSanctionAbbrevation());
                            SPHelper.setSP(context, LabelUtils.WIN_CODE_LABEL, responseEntity.getWinCodeLabel());
                            SPHelper.setSP(context, LabelUtils.WIN_CODE_ABBREVATION, responseEntity.getWinCodeAbbrevation());
                            SPHelper.setSP(context, LabelUtils.NEW_BOQ_LABEL, responseEntity.getNewBoqLabel());
                            SPHelper.setSP(context, LabelUtils.NEW_BOQ_ABBREVATION, responseEntity.getNewBoqAbbrevation());
                            SPHelper.setSP(context, LabelUtils.CLIENT_LABEL, responseEntity.getClientLabel());
                            SPHelper.setSP(context, LabelUtils.UD_ASN_LABEL, responseEntity.getUdAsnLabel());
                            SPHelper.setSP(context, LabelUtils.DPR_LABEL, responseEntity.getDprLabel());
                            SPHelper.setSP(context, LabelUtils.ESTIMATION_LABEL, responseEntity.getEstimationLabel());
                            SPHelper.setSP(context, LabelUtils.WORKS_LABEL, responseEntity.getWorksLabel());
                            SPHelper.setSP(context, LabelUtils.MILESTONES_LABEL, responseEntity.getMilestonesLabel());
                            SPHelper.setSP(context, LabelUtils.MILESTONE_ABBREVATION_LABEL, responseEntity.getMilestoneAbbrevationLabel());
                            SPHelper.setSP(context, LabelUtils.FIELD_REPORT_ABBREVATION, responseEntity.getFieldReportAbbrevation());
                            SPHelper.setSP(context, LabelUtils.DEPARTMENT_LABEL, responseEntity.getDepartmentLabel());
                            SPHelper.setSP(context, LabelUtils.IN_PRINCIPAL_WORK_APPROVAL_LABEL, responseEntity.getInPrincipalWorkApprovalLabel());
                            SPHelper.setSP(context, LabelUtils.IN_PRINCIPAL_WORK_APPROVAL_ABBREVATION, responseEntity.getInPrincipalWorkApprovalAbbrevation());
                            SPHelper.setSP(context, LabelUtils.DPR_ABBREVATION, responseEntity.getDprAbbrevation());
                            SPHelper.setSP(context, LabelUtils.EOAT_LABEL, responseEntity.getEoatLabel());
                            SPHelper.setSP(context, LabelUtils.EOAT_ABBREVATION_LABEL, responseEntity.getEoatAbbrevationLabel());
                            SPHelper.setSP(context, LabelUtils.PART_BILL_LABEL, responseEntity.getPartBillLabel());
                            SPHelper.setSP(context, LabelUtils.MB_RECORDING_EXCESS_PERCENTAGE, String.valueOf(responseEntity.getMbRecordingExcessPercentage()));
                            SPHelper.setSP(context, LabelUtils.PRELIMINARY_ESTIMATE_LABEL, String.valueOf(responseEntity.getPreliminaryEstimateLabel()));
                            SPHelper.setSP(context, LabelUtils.WORK_COMPLETION_DAYS_ALERT, String.valueOf(responseEntity.getAlertDays()));
                            SPHelper.setSP(context, LabelUtils.DETAILED_ESTIMATE_LABEL_NAME,responseEntity.getDetailedEstimationLabel());
                            SPHelper.setSP(context, LabelUtils.SUPPLEMENTARY_LABEL_NAME,responseEntity.getSupplementaryLabel());
                            SPHelper.setSP(context, LabelUtils.INCEPTION_LABEL,responseEntity.getInceptionLabel());

                            SPHelper.setSP(context, Utils.MBOOK_PRECISION, String.valueOf(4));

                            break;

                        case Utils.AUTH_FAILURE:
                            errorInSnackbar(getString(R.string.toast_login_failure));
                            break;

                        case Utils.AUTH_UNAUTHORISED:
                            errorInSnackbar(getString(R.string.auth_unauthorised));
                            userName_et.setError(getString(R.string.auth_unauthorised));
                            break;

                        case Utils.AUTH_SESSION_OPEN:
                            errorInSnackbar(getString(R.string.auth_open_session));
                            userName_et.setError(getString(R.string.auth_open_session));
                            break;

                        case Utils.AUTH_NO_WORKS:
                            errorInSnackbar(getString(R.string.auth_no_works));
                            userName_et.setError(getString(R.string.auth_no_works));
                            break;
                        case Utils.AUTH_ACCOUNT_LOCKED:
                            errorInSnackbar(getString(R.string.auth_account_locked));
                            userName_et.setError(getString(R.string.auth_account_locked));
                            break;
                        case Utils.AUTH_USER_DELETED:
                            errorInSnackbar(getString(R.string.auth_user_deleted));
                            userName_et.setError(getString(R.string.auth_user_deleted));
                            break;
                        case Utils.AUTH_USER_TRANSFERRED:
                            errorInSnackbar(getString(R.string.auth_user_transferred));
                            userName_et.setError(getString(R.string.auth_user_transferred));
                            break;
                        case Utils.AUTH_USER_ACCESS_DENIED:
                            errorInSnackbar(getString(R.string.auth_user_licence));
                            userName_et.setError(getString(R.string.auth_user_licence));
                            break;
                        case Utils.AUTH_USER_NO_ROLES:
                            errorInSnackbar(getString(R.string.no_roles));
                            userName_et.setError(getString(R.string.no_roles));
                            break;
                    }
                }
            }

            @Override
            public void onFailure(Call<LoginResponseEntity> call, Throwable t) {
                t.printStackTrace();
                errorInSnackbar(getString(R.string.toast_login_failure));
                login_btn.setEnabled(true);
                dialog.dismiss();
            }
        });

    }

    private void saveLoginDetails(LoginResponseEntity responseEntity) {

        SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(responseEntity));

        if (responseEntity.getUlbList() != null
                && !responseEntity.getUlbList().isEmpty()) {
            ULBDAO.saveOrUpdateULB(context, responseEntity.getUlbList());
        }
        if (responseEntity.getTotalWorks() != null
                && !responseEntity.getTotalWorks().isEmpty()) {
            ULBDAO.saveOrUpdateNoOfWorks(context, responseEntity.getTotalWorks());
        }
        Log.w("saveLoginDetails123",""+ responseEntity.isSuperAdmin());

    }

    private boolean checkPlayServices() {
        try {
            int resultCode = GooglePlayServicesUtil
                    .isGooglePlayServicesAvailable(this);
            if (resultCode != ConnectionResult.SUCCESS) {
                if (GooglePlayServicesUtil.isUserRecoverableError(resultCode)) {
                    GooglePlayServicesUtil.getErrorDialog(resultCode, this,
                            PLAY_SERVICES_RESOLUTION_REQUEST).show();
                } else {
                    Log.i(TAG, "This device is not supported.");
                    finish();
                }
                return false;
            }
            return true;
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return true;
    }

    public void showGPSAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.location_not_enabled); // GPS not found
        builder.setMessage(R.string.location_access_enable); // Want to enable?
        builder.setPositiveButton(R.string.ok,
                (dialogInterface, i) -> {
                    Intent viewIntent = new Intent(
                            Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                    startActivityForResult(viewIntent, LOCATION_ENABLED);
                });
        builder.create().show();
    }
}