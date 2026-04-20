package com.leadwinner.gpms_upsida.models;

import android.app.AlertDialog;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;

public class LocationAlertUtils {

    public static void showLocationAlert(final Context context) {
        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.location_alert_layout, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setView(alertLayout);
            alert.setCancelable(true);
            final TextView close_button = alertLayout.findViewById(R.id.close_button);
            final TextView title = alertLayout.findViewById(R.id.title);
            title.setText(context.getResources().getString(R.string.app_name) + " collects location data for:\n1.Geo-tagging on the images\n\n2.To show the work location");
            final AlertDialog dialog = alert.create();
            close_button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });

            dialog.show();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
            e.printStackTrace();
        }
    }

    public static void showLocationAccuracy(Context context, TextView accuracy_tv) {
        Location location = ((MainActivity) context).getLastLocation();
        if (location != null) {
            int accuracy = (int) location.getAccuracy();
            accuracy_tv.setText(MessageFormat.format("Location Accuracy : {0} meters", accuracy));
        }
        /*final Handler handler = new Handler();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                Location location = ((MainActivity) context).getLastLocation();
                Log.w("SnapshotFrag", "Location : " + location);
                if (location != null) {
                    int accuracy = (int) location.getAccuracy();
                //    Toast.makeText(context, "Location Accuracy : " + accuracy + " meters", Toast.LENGTH_SHORT).show();
                    accuracy_tv.setText("Location Accuracy : " + accuracy + " meters");
                }
                handler.postDelayed(this, 5000);
            }
        };

        handler.postDelayed(runnable, 100);*/
    }
    /**
     * Checks whether location service is enabled or not.
     *
     * @param context Context
     * @return True if location service is enabled, false otherwise.
     */
    public static boolean isLocationEnabled(Context context) {
        int locationMode = 0;
        String locationProviders;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            try {
                locationMode = Settings.Secure.getInt(
                        context.getContentResolver(),
                        Settings.Secure.LOCATION_MODE);

            } catch (Settings.SettingNotFoundException e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }

            return locationMode != Settings.Secure.LOCATION_MODE_OFF;
        } else {
            locationProviders = Settings.Secure.getString(
                    context.getContentResolver(),
                    Settings.Secure.LOCATION_PROVIDERS_ALLOWED);
            return !TextUtils.isEmpty(locationProviders);
        }
    }
}
