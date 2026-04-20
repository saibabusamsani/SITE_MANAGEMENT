package com.leadwinner.gpms_upsida.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import android.telephony.SmsMessage;

/**
 * Created by Srinivasv on 9/26/2017.
 */
public class OTPReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {

        final Bundle bundle = intent.getExtras();
        try {
            if (bundle != null) {
                final Object[] pdusObj = (Object[]) bundle.get("pdus");
                for (Object aPdusObj : pdusObj) {
                    SmsMessage currentMessage = SmsMessage.createFromPdu((byte[]) aPdusObj);
                    String phoneNumber = currentMessage.getDisplayOriginatingAddress();
                    String senderNum = phoneNumber;
                    String message = currentMessage.getDisplayMessageBody();
                  //  Log.w("number", "message" + senderNum + "," + message);
                    try {
                        if (senderNum.contains("BP-gpmswm")) {
                            Intent otpIntent = new Intent("otp_intent");
                            otpIntent.putExtra("otp", message);
                            LocalBroadcastManager.getInstance(context).sendBroadcast(
                                    otpIntent);
                        }
                    } catch (Exception e) {
                    }

                }
            }

        } catch (Exception e) {

        }
    }
}

