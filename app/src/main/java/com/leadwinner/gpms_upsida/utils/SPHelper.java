package com.leadwinner.gpms_upsida.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.leadwinner.gpms_upsida.GPMSApplication;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;

import java.util.Objects;


public class SPHelper {
    private static final String MY_PREFS_NAME = "GMPS_STD_shared";

    public static void setSP(Context context, String key, String value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(key, value);

        editor.apply();
    }

    public static void setActiveUserSP(Context context, String key, boolean value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(key, value);

        editor.apply();
    }

    public static boolean getActiveUserSP(Context context, String key) {
        SharedPreferences prefs = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        boolean value = prefs.getBoolean(key, false);
        return value;
    }

    public static String getSP(Context context, String key) {
        SharedPreferences prefs = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        String value = prefs.getString(key, null);
        if (value != null) {
            return value;
        }
        return "-1";
    }

    public static void setSyncTime(Context context, String key, long value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putLong(key, value);

        editor.apply();
    }


    public static long getSyncTime(Context context, String key) {
        SharedPreferences prefs = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        long value = prefs.getLong(key, 0);
        if (value != 0) {
            return value;
        }
        return 0;
    }

    public static void setBooleanSP(Context context, String key, boolean value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(key, value);

        editor.apply();
    }

    public static boolean getBooleanSP(Context context, String key) {
        SharedPreferences prefs = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        boolean value = prefs.getBoolean(key, false);
        return value;
    }

    public static void clearSP(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.clear();
        editor.commit();
    }
  public static String clearSPsd() {
      SharedPreferences prefs = GPMSApplication.getAct().getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
      String value = prefs.getString("Token", "ddsfsdf");
      return value;
    }
    public static String getAuthToken() {
        String value;
        if (Utils.getLoginDetails(GPMSApplication.getAct())!=null)
     {
          value =   Utils.getLoginDetails(GPMSApplication.getAct()).getToken();
     }else
     {
         value =   "";

     }
      //  Log.e("Auth_token",value);
        return value;
    }
    public static int getMbookPrecision() {
        int value;
        try {
            SharedPreferences prefs = GPMSApplication.getAct().getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
            value = Integer.parseInt(Objects.requireNonNull(prefs.getString(Utils.MBOOK_PRECISION, "4")));
        }catch (Exception e){
            value =4;
            e.printStackTrace();

        }
//        Log.e("Auth_token",value+"");
        return value;
    }

    public static String getApprovalType(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(MY_PREFS_NAME, Context.MODE_PRIVATE);
        String value = prefs.getString("approvalType", "");
        return value;
    }



}

