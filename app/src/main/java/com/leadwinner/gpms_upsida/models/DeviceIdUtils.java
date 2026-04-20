package com.leadwinner.gpms_upsida.models;

import android.content.Context;
import android.provider.Settings;

public class DeviceIdUtils
{
    /**
     * Gets device id.
     *
     * @param context the context
     * @return the device id
     */
    public static String getDeviceId(Context context) {
        return Settings.Secure.getString(context.getContentResolver(),
                Settings.Secure.ANDROID_ID);

    }
}
