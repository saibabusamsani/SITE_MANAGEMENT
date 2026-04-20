package com.leadwinner.gpms_upsida;

import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.os.Build.VERSION.SDK_INT;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.utils.PrefManager;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.File;
import java.util.ArrayList;

import static com.leadwinner.gpms_upsida.GPMSApplication.secureScreen;

public class ScreenSplash extends AppCompatActivity {

    private String[] permission;
    private boolean isSecondTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        secureScreen(ScreenSplash.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_screen);
        /*if(SPHelper.getSP(this,"ip") != null){
            BASE_URL = SPHelper.getSP(this,"ip");
        }*/
        if(getIntent()!=null && getIntent().getExtras()!=null) {
            Bundle bundle = getIntent().getExtras();
            bundle.putString("isFromFCM", "true");
            Utils.convertBundleToJson(this,bundle);

        }
        File root = new File(GPMSApplication.getAct().getExternalFilesDir(Environment.DIRECTORY_PICTURES), "docsign");
        if (!root.exists()) {
            root.mkdir();
        }
        Build.FINGERPRINT.contains("generic");

        Thread splashThread = new Thread() {
            @Override
            public void run() {
                try {
                    int waited = 0;
                    while (waited < 3000) {
                        sleep(100);
                        waited += 100;
                    }

                } catch (InterruptedException e) {
                    // do nothing
                } finally {
                    if (!checkPermissions()) {
                        requestPermission();
                    } else {
                        startActivity();
                    }
                }
            }

        };
        splashThread.start();
    }
    public static boolean isStoreVersion(Context context) {
        boolean result = false;

        try {
            String installer = context.getPackageManager()
                    .getInstallerPackageName(context.getPackageName());
            result = !TextUtils.isEmpty(installer);
        } catch (Exception e) {
        }

        return result;
    }

    public boolean checkPermissions() {
        ArrayList<String> list = new ArrayList<>();
        if (!checkPermission(Manifest.permission.CAMERA)) {
            list.add(Manifest.permission.CAMERA);
        }
        if(!checkPermission(Manifest.permission.READ_EXTERNAL_STORAGE))
        {
            list.add(Manifest.permission.CAMERA);
        }
        if(!checkPermission(Manifest.permission.RECORD_AUDIO))
        {
            list.add(Manifest.permission.RECORD_AUDIO);
        }
        if (!checkPermission(Manifest.permission.ACCESS_FINE_LOCATION)) {
            list.add(Manifest.permission.ACCESS_FINE_LOCATION);
        }
        if (!checkPermission(WRITE_EXTERNAL_STORAGE)) {
            list.add(WRITE_EXTERNAL_STORAGE);
        }
        /*if (!checkPermission(Manifest.permission.SEND_SMS)) {
            list.add(Manifest.permission.SEND_SMS);
        }*/
        if (!checkPermission(Manifest.permission.CALL_PHONE)) {
            list.add(Manifest.permission.CALL_PHONE);
        }

        if (!checkPermission(Manifest.permission.POST_NOTIFICATIONS)) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                list.add(Manifest.permission.POST_NOTIFICATIONS);
            }
        }

        if (list.size() == 0) {
            return true;
        } else {
            permission = new String[list.size()];
            for (int i = 0; i < list.size(); i++) {
                permission[i] = list.get(i);
            }
            return false;
        }
    }

    private void startActivity() {
        PrefManager prefManager = new PrefManager(getApplicationContext());
        /*
        * First it will check IsFirstLaunch or not
        * If it is first launch it will show welcom screen else navigate to login/ULB List screen
        * */
        if (prefManager.isFirstTimeLaunch()) {
            // make first time launch TRUE
            prefManager.setFirstTimeLaunch(true);
            startActivity(new Intent(ScreenSplash.this, WelcomeActivity.class));
        } else {
            Intent intent = new Intent();
            if (isLoggedIn()) {
                LoginResponseEntity loginDetails = Utils.getLoginDetails(this);
                if(Utils.isSuperAdmin(ScreenSplash.this) || loginDetails.getEmployeeDesignationIds().size()==1){
                    intent.setClass(ScreenSplash.this, MainActivity.class);
                }else{

                    intent.setClass(ScreenSplash.this, ULBAndDesignationListActivity.class);
                }
            } else {
                intent.setClass(ScreenSplash.this, LoginActivity.class);
            }
            startActivity(intent);
        }
        finish();
    }

    /**
     * Checks whether a user is already logged in or not.
     *
     * @return True if already logged in, otherwise false.
     */
    private boolean isLoggedIn() {
        String loginDetails = SPHelper.getSP(this,getString(R.string.pref_login_details));

        //SharedPreferences preferences = Utils.getGCMPreferences(ScreenSplash.this);
        //String loginDetails = preferences.getString(getString(R.string.pref_login_details), null);
        if(loginDetails.equals("-1") || loginDetails==null){
            return false;
        }else{
            return true;
        }
    }

    private boolean checkPermission(String permission1) {
        return ActivityCompat.checkSelfPermission(getApplicationContext(), permission1) == PackageManager.PERMISSION_GRANTED;
    }

    public void requestPermission() {

        if (SDK_INT >= 23) {
            requestPermissions(permission, 100);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (!checkPermissions() && !isSecondTime) {
            isSecondTime = true;
            LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View headerView = inflater.inflate(R.layout.dialog_header, null);
            TextView header_tv = (TextView) headerView.findViewById(R.id.header_tv);
            header_tv.setText(getResources().getString(R.string.app_name));

            AlertDialog.Builder builder = new AlertDialog.Builder(ScreenSplash.this);
            builder.setMessage(getString(R.string.permissions_req));
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    if (!checkPermissions()) {
                        requestPermission();
                    } else {
                        startActivity();
                    }
                }
            });
            builder.setCustomTitle(headerView);
            builder.show();
        } else {
            startActivity();
        }
    }
}
