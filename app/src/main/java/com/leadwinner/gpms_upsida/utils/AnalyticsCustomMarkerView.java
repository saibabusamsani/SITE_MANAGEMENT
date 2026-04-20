package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.widget.TextView;

import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ChartDataEntity;

import java.util.List;

/**
 * Created by office999 on 12/07/2016.
 */
public class AnalyticsCustomMarkerView extends MarkerView {
    private final TextView title_tv;
    private final List<ChartDataEntity> chartDataList;
    private final float maxX;

    /**
     * Constructor. Sets up the MarkerView with a custom layout resource.
     *  @param context
     *
     */
    public AnalyticsCustomMarkerView(Context context, List<ChartDataEntity> chartDataList) {
        super(context, R.layout.analytics_custom_marker);
        title_tv = (TextView) findViewById(R.id.title_tv);
        this.chartDataList = chartDataList;

        Point point = new Point();
        ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
        maxX = point.x;

    }

    @Override
    public void refreshContent(Entry e, Highlight highlight) {
        ChartDataEntity entity = chartDataList.get(e.getXIndex());
        title_tv.setText(entity.getTypeName() + " - " + entity.getNoOfWorks());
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
