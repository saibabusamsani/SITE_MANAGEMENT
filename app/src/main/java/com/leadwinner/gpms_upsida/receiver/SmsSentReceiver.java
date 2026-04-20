package com.leadwinner.gpms_upsida.receiver;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.SmsManager;
import android.util.Log;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.utils.Utils;

/**
 * Created by Srinivasv on 8/25/2016.
 */
public class SmsSentReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent arg1) {
        switch (getResultCode()) {
            case Activity.RESULT_OK:
               /* SMSDAO.updateSMS(context.getContentResolver(),
                        arg1.getExtras().getString("messageReferenceNumber"),
                        arg1.getExtras().getString("empConId"),
                        Calendar.getInstance().getTimeInMillis());*/
                Utils.setAlarm(context, Utils.ALARM_INTERVAL_SMS, "sms");
                Toast.makeText(context, "SMS Sent successful", Toast.LENGTH_SHORT).show();
                break;
            case SmsManager.RESULT_ERROR_GENERIC_FAILURE:
                Toast.makeText(context, "SMS generic failure", Toast.LENGTH_SHORT)
                        .show();
                break;
            case SmsManager.RESULT_ERROR_NO_SERVICE:
                Toast.makeText(context, "SMS no service", Toast.LENGTH_SHORT)
                        .show();

                break;
            case SmsManager.RESULT_ERROR_NULL_PDU:
                Toast.makeText(context, "SMS null PDU", Toast.LENGTH_SHORT).show();
                break;
            case SmsManager.RESULT_ERROR_RADIO_OFF:
                Toast.makeText(context, "SMS radio off", Toast.LENGTH_SHORT).show();
                break;

        }
     //   Log.w("SMSDAO", "SMS Sent...");
    }
}
