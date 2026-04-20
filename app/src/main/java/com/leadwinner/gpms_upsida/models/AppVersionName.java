package com.leadwinner.gpms_upsida.models;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;

import com.leadwinner.gpms_upsida.utils.Utils;

public class AppVersionName
{
    /**
     * Gets app version name.
     *
     * @param context the context
     * @return the app version name
     */
    public static String getAppVersionName(Context context) {
        String versionName = "";
        try {
            PackageInfo packageInfo = context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0);
            versionName = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return versionName;
    }
}
