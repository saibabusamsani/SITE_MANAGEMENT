package com.leadwinner.gpms_upsida.utils;

import android.content.Context;
import android.util.Log;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.maps.android.clustering.ClusterManager;
import com.google.maps.android.clustering.view.DefaultClusterRenderer;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * Created by office999 on 9/05/2016.
 */
public class MapClusterRenderer extends DefaultClusterRenderer<MapClusterItem> {
    public MapClusterRenderer(Context context, GoogleMap map, ClusterManager<MapClusterItem> clusterManager) {
        super(context, map, clusterManager);
    }

    @Override
    protected void onBeforeClusterItemRendered(MapClusterItem item, MarkerOptions markerOptions) {
        super.onBeforeClusterItemRendered(item, markerOptions);
        markerOptions.icon(BitmapDescriptorFactory.fromResource(item.getIcon()));
        //   markerOptions.snippet(item.getWorkId());
        markerOptions.title(item.getWorkName());

        JSONObject snippetJson = new JSONObject();
        try {
            snippetJson.put("id", item.getWorkId());
            snippetJson.put("work_type", item.getMainCategory());
        } catch (JSONException e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        markerOptions.snippet(snippetJson.toString());
    }
}
