package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.BitmapFactory;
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
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by Lopamudra on 25/04/2017.
 */
public class InceptionInfoWindowAdapter implements GoogleMap.InfoWindowAdapter {
    private final View view;
    private final List<InceptionLocationEntity> locationsList;
    private final Context context;

    public InceptionInfoWindowAdapter(Context context, List<InceptionLocationEntity> locationsList) {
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

        //    image_ll.setLayoutParams(new LinearLayout.LayoutParams(100, 100));

        InceptionLocationEntity locationEntity = locationsList.get(Integer.parseInt(marker.getSnippet()));
        Log.w("InfoWindow", locationEntity.toString());
        address_tv.setText(Utils.getAddress(locationEntity.getLatLng().latitude,
                locationEntity.getLatLng().longitude, context));
        LocationAlertUtils.showLocationAccuracy(context, accuracy_tv);

        switch (locationEntity.getImageFileNames().size()) {
            case 1:
                thumb1_iv.setImageBitmap(Utils.convertBase64ToBitmap(locationEntity.getImageFileNames().get(0)));
                thumb2_iv.setVisibility(View.GONE);
                thumb3_iv.setVisibility(View.GONE);
                break;

            case 2:
                thumb1_iv.setImageBitmap(Utils.convertBase64ToBitmap(locationEntity.getImageFileNames().get(0)));
                thumb2_iv.setImageBitmap(Utils.convertBase64ToBitmap(locationEntity.getImageFileNames().get(1)));
                thumb2_iv.setVisibility(View.VISIBLE);
                thumb3_iv.setVisibility(View.GONE);
                break;

            case 3:
                thumb1_iv.setImageBitmap(Utils.convertBase64ToBitmap(locationEntity.getImageFileNames().get(0)));
                thumb2_iv.setImageBitmap(Utils.convertBase64ToBitmap(locationEntity.getImageFileNames().get(1)));
                thumb3_iv.setImageBitmap(Utils.convertBase64ToBitmap(locationEntity.getImageFileNames().get(2)));
                thumb2_iv.setVisibility(View.VISIBLE);
                thumb3_iv.setVisibility(View.VISIBLE);
                break;
        }

        /*for (ImageEntity imageEntity : locationEntity.getFieldImages()){
            ImageView fieldImage_iv = new ImageView(context);
            fieldImage_iv.setImageBitmap(BitmapFactory.decodeFile(imageEntity.getImage()));
            Log.w("InfoWindow", "child count : "+image_ll.getChildCount());
            image_ll.addView(fieldImage_iv, image_ll.getChildCount());
        }*/
        return view;
    }
}
