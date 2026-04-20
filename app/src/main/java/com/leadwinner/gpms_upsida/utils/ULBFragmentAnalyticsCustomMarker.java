package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.widget.TextView;

import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkTypewiseFinancialDetails;

import java.util.List;

/**
 * Created by office999 on 12/07/2016.
 */
public class ULBFragmentAnalyticsCustomMarker extends MarkerView {
    private final TextView title_tv;
    private final List<WorkTypewiseFinancialDetails> milestonesList;
    private final float maxX;
    private final String type;

    /**
     * Constructor. Sets up the MarkerView with a custom layout resource.
     *  @param context
     *
     */
    public ULBFragmentAnalyticsCustomMarker(Context context, List<WorkTypewiseFinancialDetails> milestonesList, String type) {
        super(context, R.layout.analytics_custom_marker);
        title_tv = (TextView) findViewById(R.id.title_tv);
        this.milestonesList = milestonesList;
        this.type = type;

        Point point = new Point();
        ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
        maxX = point.x;

    }

    @Override
    public void refreshContent(Entry e, Highlight highlight) {
        WorkTypewiseFinancialDetails entity = milestonesList.get(e.getXIndex());
        switch (type) {
            case "estimated_amount":
                title_tv.setText(entity.getWorkTypeName() + " - " + entity.getEstimatedAmount() + "\n" + "Total No: of works - " + entity.getNumberOfWorks());
                break;
            case "paid_amount":
                title_tv.setText(entity.getWorkTypeName() + " - " + entity.getPaidAmount() + "\n" + "Total No: of works - " + entity.getNumberOfWorks());
                break;
            default:
                title_tv.setText(entity.getWorkTypeName() + " - " + entity.getBalanceAmount() + "\n" + "Total No: of works - " + entity.getNumberOfWorks());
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
