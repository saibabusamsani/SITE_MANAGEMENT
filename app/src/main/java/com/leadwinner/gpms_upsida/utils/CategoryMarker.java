package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.widget.TextView;

import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BOQAnalyticsEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAMainCategoryEntity;

import java.util.List;

/**
 * Created by office999 on 12/07/2016.
 */
public class CategoryMarker extends MarkerView {
    private final TextView alias_tv;
    private final TextView approvedQuantity_tv;
    private final TextView executedQuantity_tv;
    private final TextView uomName_tv;
    private final List<SAMainCategoryEntity> boqsList;
    private final float maxX;

    /**
     * Constructor. Sets up the MarkerView with a custom layout resource.
     *  @param context
     *
     */
    public CategoryMarker(Context context, List<SAMainCategoryEntity> boqsList) {
        super(context, R.layout.boq_analytics_custom_marker);
        alias_tv = (TextView) findViewById(R.id.alias_tv);
        approvedQuantity_tv = (TextView) findViewById(R.id.approved_quantity_tv);
        executedQuantity_tv = (TextView) findViewById(R.id.executed_quantity_tv);
        uomName_tv = (TextView) findViewById(R.id.uom_name_tv);
        //    percentage_tv = (TextView) findViewById(R.id.percentage_tv);
        this.boqsList = boqsList;

        Point point = new Point();
        ((Activity) context).getWindowManager().getDefaultDisplay().getSize(point);
        maxX = point.x;

    }

    @Override
    public void refreshContent(Entry e, Highlight highlight) {
        SAMainCategoryEntity entity = boqsList.get(e.getXIndex());
        //    float percentage = entity.getExecutedQuantity() / entity.getApprovedQuantity() * 100;
        alias_tv.setText("Main category - "+ entity.getMainCategory());
        approvedQuantity_tv.setText("To be Started - " +entity.getNotStarted()+"\n"+"Initialized - "+ entity.getIntialized()
        +"\n In progress - "+entity.getInprogress());
        executedQuantity_tv.setText("On hold - " +entity.getOnhold() +"\n"+
        "Completed - "+entity.getCompleted());
        uomName_tv.setVisibility(GONE);
        //    percentage_tv.setText("Percentage Completed - " + Math.round(percentage) + " %");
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
