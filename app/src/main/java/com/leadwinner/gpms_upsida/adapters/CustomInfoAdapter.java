package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.Utils;

import org.json.JSONException;
import org.json.JSONObject;

public class CustomInfoAdapter implements GoogleMap.InfoWindowAdapter {
    private final View view;

    public CustomInfoAdapter(Context context
    ) {
        LayoutInflater inflater = LayoutInflater.from(context);
        view = inflater.inflate(R.layout.custom_infowindow, null);
    }

    @Override
    public View getInfoWindow(Marker marker) {
        return null;
    }

    @Override
    public View getInfoContents(Marker marker) {
        String title = marker.getTitle();
        String desc = getDesc(marker.getSnippet());
        TextView titleUi = ((TextView) view.findViewById(R.id.title));
        TextView descUi = ((TextView) view.findViewById(R.id.desc));
        if (title != null) {
            titleUi.setText(title);
        } else {
            titleUi.setText("");
        }

        if (desc != null) {
            descUi.setText(Html.fromHtml("Type : " + "<font color='#FF7700'>" + desc + "</font>"));
        } else {
            descUi.setText("");
        }
        return view;
    }

    private String getDesc(String snippet) {
        String desc = "";
        try {
            JSONObject json = new JSONObject(snippet);
            desc = json.getString("work_type");
        } catch (JSONException e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return desc;
    }
}
