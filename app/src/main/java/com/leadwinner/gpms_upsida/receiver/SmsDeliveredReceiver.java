package com.leadwinner.gpms_upsida.receiver;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.dao.SMS;
import com.leadwinner.gpms_upsida.dao.SMSDAO;
import com.leadwinner.gpms_upsida.dao.entity.SMSEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

/**
 * Created by Srinivasv on 8/25/2016.
 */
public class SmsDeliveredReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent arg1) {
        SMSEntity entity = new SMSEntity();
        entity.setDeliveredAt(Calendar.getInstance().getTimeInMillis());

        switch (getResultCode()) {
            case Activity.RESULT_OK:
                entity.setDeliveryStatus(1);
                Toast.makeText(context, "SMS delivered", Toast.LENGTH_SHORT).show();
                break;
            case Activity.RESULT_CANCELED:
                entity.setDeliveryStatus(-1);
                Toast.makeText(context, "SMS not delivered", Toast.LENGTH_SHORT).show();
                break;
        }

        String messageReferenceNumber = arg1.getExtras().getString("messageReferenceNumber");
        String intentList = arg1.getExtras().getString("empConId");
        intentList = intentList.replace("[", "")  //remove the right bracket
                .replace("]", "")  //remove the left bracket
                .trim();
        List<String> empIdList = new ArrayList<String>(Arrays.asList(intentList.split(", ")));
        for (String empId : empIdList) {
            SMSDAO.updateSMS(context, messageReferenceNumber, empId, entity);
           // Log.w("SMSDAO", "SMS Deliverd..." + empId);
        }
        Cursor cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_SMS, null, SMS.MESSAGE_REFERENCE_NUMBER + "=?", new String[]{messageReferenceNumber}, null);
        List<SMSEntity> smsEntities = SMSDAO.loadSMS(context);

        if (smsEntities != null && smsEntities.size() > 0) {
            long createdAt = smsEntities.get(0).getCreatedDate();
            long currentTime = Calendar.getInstance().getTimeInMillis();

            long interval = Utils.ALARM_INTERVAL_SMS;
            if (createdAt + interval < currentTime && NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                ((GPMSApplication) context.getApplicationContext()).requestForcedSync();
            } else {
                context.getApplicationContext().registerReceiver(
                        new NetworkConnectivityReceiver("sms"),
                        new IntentFilter(
                                ConnectivityManager.CONNECTIVITY_ACTION));
            }
        }
    }
}