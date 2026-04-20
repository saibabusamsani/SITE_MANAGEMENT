package com.leadwinner.gpms_upsida.models;

import android.content.Context;
import android.content.SharedPreferences;

import com.leadwinner.gpms_upsida.R;

public class GCMPreferencesUtils
{
    /**
     * Get SharedPreference object.
     *
     * @param context Context
     * @return SharedPrefernece object reference.
     */
    public static SharedPreferences getGCMPreferences(Context context) {
        // Log.w("Utils", "Context : "+context);
        return context.getSharedPreferences(
                context.getString(R.string.login_preferences),
                Context.MODE_PRIVATE);
    }

}
