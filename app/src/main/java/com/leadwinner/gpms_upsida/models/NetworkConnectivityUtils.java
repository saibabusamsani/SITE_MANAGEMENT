package com.leadwinner.gpms_upsida.models;

import android.content.Context;
import android.net.ConnectivityManager;

public class NetworkConnectivityUtils
{
    /**
     * Checks for internet connectivity.
     *
     * @param context Context
     * @return True if there is internet connectivity, false otherwise.
     */
    public static boolean checkForNetworkConnectivity(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context
                .getSystemService(Context.CONNECTIVITY_SERVICE);
        return cm.getActiveNetworkInfo() != null
                && cm.getActiveNetworkInfo().isAvailable()
                && cm.getActiveNetworkInfo().isConnected();
    }
}
