package com.leadwinner.gpms_upsida.receiver;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

public class AlarmReceiver extends BroadcastReceiver {

    private Context context;

    @Override
    public void onReceive(Context context, Intent intent) {
        this.context = context;

        if (Utils.getLoginDetails(context) == null) {
            dismissAlarm();
        } else {

            String type = getType(intent);
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                if (type.equals("sms")) {
                    ((GPMSApplication) context.getApplicationContext()).requestForcedSync();
                    dismissAlarm();
                } else {
                    //new SyncMasterDataTask(context).execute();
                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    if (!loginDetails.isAdmin() && !loginDetails.isSuperAdmin()) {
                        new DBUtils(context).syncMasterData(4);
                    }
                }
            } else {
                context.getApplicationContext().registerReceiver(
                        new NetworkConnectivityReceiver(type),
                        new IntentFilter(
                                ConnectivityManager.CONNECTIVITY_ACTION));
            }
        }
    }

    private String getType(Intent intent) {
        if (intent.getExtras() != null && intent.getExtras().getString("sms") != null && intent.getExtras().getString("sms").equals("sms")) {
            return "sms";
        }
        return "sync";
    }

    private void dismissAlarm() {
        Intent intent1 = new Intent(context, AlarmReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(context, 0, intent1, 0);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        alarmManager.cancel(pendingIntent);
    }

}
