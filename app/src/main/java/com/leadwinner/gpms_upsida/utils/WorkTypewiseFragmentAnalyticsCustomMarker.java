package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.widget.TextView;

import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkFinancialDetails;

import java.util.List;

/**
 * Created by Chandana Dara on 1/23/2017.
 */
public class WorkTypewiseFragmentAnalyticsCustomMarker extends MarkerView {
    private final TextView title_tv;
    private final List<WorkFinancialDetails> workFinancialDetailsList;
    private final float maxX;
    private final String type;

    /**
     * Constructor. Sets up the MarkerView with a custom layout resource.
     *  @param context
     *
     */
    public WorkTypewiseFragmentAnalyticsCustomMarker(Context context, List<WorkFinancialDetails> workFinancialDetailsList, String type) {
        super(context, R.layout.analytics_custom_marker);
        title_tv = (TextView) findViewById(R.id.title_tv);
        this.workFinancialDetailsList = workFinancialDetailsList;
        this.type = type;

        Point point = new Point();
        ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
        maxX = point.x;

    }

    @Override
    public void refreshContent(Entry e, Highlight highlight) {
        WorkFinancialDetails entity = workFinancialDetailsList.get(e.getXIndex());
        switch (type) {
            case "estimated_amount":
                title_tv.setText(entity.getWorkName() + " - " + entity.getEstimatedAmount());
                break;
            case "paid_amount":
                title_tv.setText(entity.getWorkName() + " - " + entity.getPaidAmount());
                break;
            default:
                title_tv.setText(entity.getWorkName() + " - " + entity.getBalanceAmount());
                break;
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
