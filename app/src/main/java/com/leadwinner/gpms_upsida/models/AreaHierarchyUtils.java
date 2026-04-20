package com.leadwinner.gpms_upsida.models;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TableLayout;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.dao.entity.SetupAreasEntity;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.UUID;

public class AreaHierarchyUtils {
    /**
     * Gets area hierarchy.
     *
     * @param context the context
     * @return the area hierarchy
     */
    public static List<SetupAreasEntity> getAreaHierarchy(Context context) {
        List<SetupAreasEntity> responseEntity = null;
        //  SharedPreferences preferences = getGCMPreferences(context);
        // String loginDetails = preferences.getString(context.getString(R.string.pref_login_details), null);
        String loginDetails = SPHelper.getSP(context, "AreaHierarchy");
        if (loginDetails != null) {
            try {
                responseEntity = new Gson().fromJson(loginDetails, new TypeToken<List<SetupAreasEntity>>() {
                }.getType());
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }

        }
        return responseEntity;
    }
    /**
     * Add area details view.
     *
     * @param measurement_tl the measurement tl
     * @param context        the context
     * @param layout         the layout
     * @return the view
     */
    public static View addAreaDetails(final TableLayout measurement_tl, final Context context,
                                      final int layout) {
        LayoutInflater inflater = LayoutInflater.from(context);
        final View measurement = inflater.inflate(layout, null);
        String tag = UUID.randomUUID().toString();
        measurement.setTag(tag);

        measurement_tl.addView(measurement);

        return measurement;
    }
}
