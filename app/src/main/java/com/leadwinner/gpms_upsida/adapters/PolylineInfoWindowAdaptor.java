package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.VisualizationEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

import java.text.MessageFormat;
import java.util.List;

public class PolylineInfoWindowAdaptor implements GoogleMap.InfoWindowAdapter {

    private final View view;
    private final List<VisualizationEntity> worksListEntities;
    private final Context context;


    public PolylineInfoWindowAdaptor(Context context, List<VisualizationEntity> worksListEntities) {
        LayoutInflater inflater = LayoutInflater.from(context);
        view = inflater.inflate(R.layout.polyline_info_window, null);
        this.worksListEntities = worksListEntities;
        this.context = context;

    }


    @Override
    public View getInfoWindow(Marker marker) {
        return null;
    }

    @Override
    public View getInfoContents(Marker marker) {


        TextView tv_work_type = ((TextView) view.findViewById(R.id.tv_work_type));
        TextView tv_location = ((TextView) view.findViewById(R.id.tv_location));
        TextView tv_wincode = ((TextView) view.findViewById(R.id.tv_win_code));
        TextView tv_workname = ((TextView) view.findViewById(R.id.tv_workname));
        TextView tv_work_status = ((TextView) view.findViewById(R.id.tv_work_status));
        TextView workname_tv = ((TextView) view.findViewById(R.id.workname_tv));
        TextView win_code_tv = ((TextView) view.findViewById(R.id.win_code_tv));
        TextView tv_mainCategory = ((TextView) view.findViewById(R.id.tv_mainCategory));


        LinearLayout images_ll = ((LinearLayout) view.findViewById(R.id.images_ll));
        ImageView thumb1_iv = ((ImageView) view.findViewById(R.id.thumb1_iv));
        ImageView thumb2_iv = ((ImageView) view.findViewById(R.id.thumb2_iv));
        ImageView thumb3_iv = ((ImageView) view.findViewById(R.id.thumb3_iv));
        thumb1_iv.setTag(marker.getPosition());
        thumb2_iv.setTag(marker.getPosition());
        thumb3_iv.setTag(marker.getPosition());
        images_ll.setTag(marker.getPosition());


        VisualizationEntity worksListEntity = worksListEntities.get(Integer.parseInt(marker.getSnippet()));

        tv_wincode.setText(worksListEntity.getWinCode());
        tv_work_status.setText(worksListEntity.getWorkStatus());
        tv_workname.setText(worksListEntity.getWorkName());
        tv_location.setText(worksListEntity.getGpsLocation());
        if (worksListEntity.getGpsAddress() != null) {
            tv_work_type.setText(worksListEntity.getGpsAddress());
        } else {
            tv_work_type.setText("-");
        }
        if (worksListEntity.getMainCategory() != null) {
            tv_mainCategory.setText(worksListEntity.getMainCategory());
        } else {
            tv_mainCategory.setText("-");
        }
        win_code_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, LabelUtils.WIN_CODE_LABEL)));
        workname_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, LabelUtils.WORK_NAME_LABEL)));

        /**
         * Getting loc id from title
         * */
        String locId = marker.getTitle();

        /**
         * Getting Location Id from title and filtering with it to show exact location image on window of marker..
         * When location have only one image then we are hiding remaining 2 imageviews.
         * */
/*
        for (int i = 0; i < worksListEntity.getLocations().size(); i++) {

            if (worksListEntity.getLocations().get(i).getImageFileNames() != null) {

                switch (worksListEntity.getLocations().get(i).getImageFileNames().size()) {
                    case 1:

                        String imageName1;
                        if (locId.equals(worksListEntity.getLocations().get(i).getWinCode())) {
                            try {
                                imageName1 = worksListEntity.getLocations().get(i).getImageFileNames().get(0);
                                Picasso.with(context).load(HttpHelper.IMAGE_URL + imageName1)
                                        .placeholder(R.drawable.ic_loading).into(thumb1_iv,
                                        new MarkerCallback(marker, HttpHelper.IMAGE_URL + imageName1, thumb1_iv));
                                images_ll.setVisibility(View.VISIBLE);
                                thumb1_iv.setVisibility(View.VISIBLE);
                                thumb2_iv.setVisibility(View.GONE);
                                thumb3_iv.setVisibility(View.GONE);
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION,e.toString());
                            }
                        }
                        break;
                    case 2:
                        String imageName2;
                        if (locId.equals(worksListEntity.getLocations().get(i).getWinCode())) {
                            try {
                                imageName1 = worksListEntity.getLocations().get(i).getImageFileNames().get(0);
                                Picasso.with(context).load(HttpHelper.IMAGE_URL + imageName1).placeholder(R.drawable.ic_loading).into(thumb1_iv, new MarkerCallback(marker, HttpHelper.IMAGE_URL + imageName1, thumb1_iv));
                                imageName2 = worksListEntity.getLocations().get(i).getImageFileNames().get(1);
                                Picasso.with(context).load(HttpHelper.IMAGE_URL + imageName2).placeholder(R.drawable.ic_loading).into(thumb2_iv, new MarkerCallback(marker, HttpHelper.IMAGE_URL + imageName2, thumb2_iv));
                                images_ll.setVisibility(View.VISIBLE);
                                thumb1_iv.setVisibility(View.VISIBLE);
                                thumb2_iv.setVisibility(View.VISIBLE);
                                thumb3_iv.setVisibility(View.GONE);
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION,e.toString());
                            }
                        }
                        break;
                    case 3:
                        if (locId.equals(worksListEntity.getLocations().get(i).getWinCode())) {
                            try {
                                imageName1 = worksListEntity.getLocations().get(i).getImageFileNames().get(0);
                                Picasso.with(context).load(HttpHelper.IMAGE_URL + imageName1).placeholder(R.drawable.ic_loading).into(thumb1_iv, new MarkerCallback(marker, HttpHelper.IMAGE_URL + imageName1, thumb1_iv));
                                imageName2 = worksListEntity.getLocations().get(i).getImageFileNames().get(1);
                                Picasso.with(context).load(HttpHelper.IMAGE_URL + imageName2).placeholder(R.drawable.ic_loading).into(thumb2_iv, new MarkerCallback(marker, HttpHelper.IMAGE_URL + imageName2, thumb2_iv));
                                String imageName3 = worksListEntity.getLocations().get(i).getImageFileNames().get(2);
                                Picasso.with(context).load(HttpHelper.IMAGE_URL + imageName3).placeholder(R.drawable.ic_loading).into(thumb3_iv, new MarkerCallback(marker, HttpHelper.IMAGE_URL + imageName3, thumb3_iv));
                                images_ll.setVisibility(View.VISIBLE);
                                thumb1_iv.setVisibility(View.VISIBLE);
                                thumb2_iv.setVisibility(View.VISIBLE);
                                thumb3_iv.setVisibility(View.VISIBLE);
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION,e.toString());
                            }
                        }
                        break;
                }

            } else {
                images_ll.setVisibility(View.GONE);
            }
        }
*/

        return view;
    }

    /**
     * This class is used to solve the issue of loading image on marker window.
     */
    public class MarkerCallback implements Callback {
        Marker marker = null;
        final String URL;
        final ImageView userPhoto;


        MarkerCallback(Marker marker, String URL, ImageView userPhoto) {
            this.marker = marker;
            this.URL = URL;
            this.userPhoto = userPhoto;
        }
        @Override
        public void onSuccess() {
            if (marker != null && marker.isInfoWindowShown()) {
                marker.hideInfoWindow();

                Picasso.get().load(URL).into(userPhoto);

                marker.showInfoWindow();
            }
        }

        @Override
        public void onError(Exception e) {

        }
    }
}
