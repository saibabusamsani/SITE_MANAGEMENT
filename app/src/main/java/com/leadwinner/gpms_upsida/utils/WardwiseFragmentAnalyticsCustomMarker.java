package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.widget.TextView;

import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WardwiseFinancialDetailsEntity;

import java.util.List;

/**
 * Created by Chandana Dara on 1/30/2017.
 */
public class WardwiseFragmentAnalyticsCustomMarker extends MarkerView {
    private TextView title_tv;
    private List<WardwiseFinancialDetailsEntity> workFinancialDetailsList;
    private float maxX;
    private String type;

    /**
     * Constructor. Sets up the MarkerView with a custom layout resource.
     *
     * @param context
     * @param layoutResource the layout resource to use for the MarkerView
     */
    public WardwiseFragmentAnalyticsCustomMarker(Context context, int layoutResource, List<WardwiseFinancialDetailsEntity> workFinancialDetailsList, String type) {
        super(context, layoutResource);
        title_tv = (TextView) findViewById(R.id.title_tv);
        this.workFinancialDetailsList = workFinancialDetailsList;
        this.type = type;

        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.HONEYCOMB_MR1) {
            Point point = new Point();
            ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
            maxX = point.x;

        } else {
            maxX = ((Activity) context).getWindowManager().getDefaultDisplay().getWidth();
        }
    }

    @Override
    public void refreshContent(Entry e, Highlight highlight) {
        WardwiseFinancialDetailsEntity entity = workFinancialDetailsList.get(e.getXIndex());
        if (type.equals("estimated_amount")) {
            title_tv.setText(entity.getWardName() + " - " + entity.getEstimatedAmount() + "\n" + "Total No: of works - " + entity.getNumberOfWorks());
        } else if (type.equals("paid_amount")) {
            title_tv.setText(entity.getWardName() + " - " + entity.getPaidAmount() + "\n" + "Total No: of works - " + entity.getNumberOfWorks());
        } else {
            title_tv.setText(entity.getWardName() + " - " + entity.getUnPaidAmount() + "\n" + "Total No: of works - " + entity.getNumberOfWorks());
        }
    }

    @Override
    public int getXOffset(float xpos) {
        // this will center the marker-view horizontally
        //return -(getWidth()/2);
        float pos = maxX - xpos;
        if (pos < getWidth() && xpos < getWidth()) {
            return -getWidth() / 2;
        } else if (pos < getWidth()) {
            return -getWidth();
        }
        return 0;
    }

    @Override
    public int getYOffset(float ypos) {
        // this will cause the marker-view to be above the selected value
        return -getHeight();
    }
}
