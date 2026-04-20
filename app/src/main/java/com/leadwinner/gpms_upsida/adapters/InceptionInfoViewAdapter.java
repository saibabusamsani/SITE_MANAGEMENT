package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.List;

/**
 * Created by Administrator on 11/4/2017.
 */

public class InceptionInfoViewAdapter implements GoogleMap.InfoWindowAdapter {
    private final View view;
    private final List<InceptionLocationEntity> locationsList;
    private final Context context;

    public InceptionInfoViewAdapter(Context context, List<InceptionLocationEntity> locationsList) {
        LayoutInflater inflater = LayoutInflater.from(context);
        view = inflater.inflate(R.layout.inception_info_window, null);
        this.locationsList = locationsList;
        this.context = context;
    }

    @Override
    public View getInfoWindow(Marker marker) {
        return null;
    }

    @Override
    public View getInfoContents(Marker marker) {
        TextView address_tv = ((TextView) view.findViewById(R.id.address_tv));
        TextView accuracy_tv = ((TextView) view.findViewById(R.id.accuracy_tv));
        ImageView thumb1_iv = ((ImageView) view.findViewById(R.id.thumb1_iv));
        ImageView thumb2_iv = ((ImageView) view.findViewById(R.id.thumb2_iv));
        ImageView thumb3_iv = ((ImageView) view.findViewById(R.id.thumb3_iv));

        // image_ll.setLayoutParams(new LinearLayout.LayoutParams(100, 100));

        try{
        InceptionLocationEntity locationEntity = locationsList.get(Integer.parseInt(marker.getSnippet()));
        Log.w("InfoWindow", locationEntity.toString());
        String[] latlong = locationEntity.getGpsLocation().split(",");
        double latitude = Double.parseDouble(latlong[0]);
        double longitude = Double.parseDouble(latlong[1]);
        address_tv.setText(Utils.getAddress(latitude, longitude, context));
        accuracy_tv.setText(String.valueOf("Location Accuracy : " + locationEntity.getAccuracy() + " meters"));

       if (locationEntity.getImageFileNames()!=null){
           switch (locationEntity.getImageFileNames().size()) {
           case 1:
               Picasso.get().load(HttpHelper.IMAGE_URL + locationEntity.getImageFileNames().get(0)).placeholder(R.drawable.ic_loading).into(thumb1_iv);
               thumb2_iv.setVisibility(View.GONE);
               thumb3_iv.setVisibility(View.GONE);
               break;

           case 2:
               Picasso.get().load(HttpHelper.IMAGE_URL + locationEntity.getImageFileNames().get(0)).placeholder(R.drawable.ic_loading).into(thumb1_iv);
               Picasso.get().load(HttpHelper.IMAGE_URL + locationEntity.getImageFileNames().get(1)).placeholder(R.drawable.ic_loading).into(thumb2_iv);
               thumb2_iv.setVisibility(View.VISIBLE);
               thumb3_iv.setVisibility(View.GONE);
               break;

           case 3:
               Picasso.get().load(HttpHelper.IMAGE_URL + locationEntity.getImageFileNames().get(0)).placeholder(R.drawable.ic_loading).into(thumb1_iv);
               Picasso.get().load(HttpHelper.IMAGE_URL + locationEntity.getImageFileNames().get(1)).placeholder(R.drawable.ic_loading).into(thumb2_iv);
               Picasso.get().load(HttpHelper.IMAGE_URL + locationEntity.getImageFileNames().get(2)).placeholder(R.drawable.ic_loading).into(thumb3_iv);
               thumb2_iv.setVisibility(View.VISIBLE);
               thumb3_iv.setVisibility(View.VISIBLE);
               break;
           }
       }
       }catch (Exception e){

        }

        return view;
    }
}