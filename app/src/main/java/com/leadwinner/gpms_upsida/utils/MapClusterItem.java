package com.leadwinner.gpms_upsida.utils;

import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.clustering.ClusterItem;
import com.leadwinner.gpms_upsida.R;

/**
 * Created by office999 on 9/05/2016.
 */
public class MapClusterItem implements ClusterItem {
    private final LatLng position;
    private final String workName;
    private final String workId;
    private final String mainCategory;
    private final int status;

    public MapClusterItem(double lat, double lang, String workName, String workId, int status, String mainCategory) {
        position = new LatLng(lat, lang);
        this.workName = workName;
        this.workId = workId;
        this.status = status;
        this.mainCategory = mainCategory;
    }

    @Override
    public LatLng getPosition() {
        return position;
    }

    public String getWorkName() {
        return workName;
    }

    public String getWorkId() {
        return workId;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public int getIcon() {
        int iconId;
        switch (status) {
            case 1:
                iconId = R.drawable.ic_green;
                break;

            case 2:
                iconId = R.drawable.ic_blue;
                break;

            case 3:
                iconId = R.drawable.ic_red;
                break;

            case 4:
                iconId = R.drawable.ic_violet;
                break;

            case 5:
                iconId = R.drawable.ic_orange;
                break;

            default:
                iconId = R.drawable.ic_blue;
                break;
        }
        return iconId;
    }
}
