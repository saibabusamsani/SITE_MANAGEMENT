package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import androidx.cardview.widget.CardView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;

import java.util.List;

/**
 * Created by Lopamudra on 5/06/2018.
 */

public class WorksStagesListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<ULBObservationTrackerEntity> dataList;
    Context context;
    Animation scaleUp;

    public WorksStagesListAdapter(Context context, List<ULBObservationTrackerEntity> dataList) {
        inflater = LayoutInflater.from(context);
        this.dataList = dataList;
        this.context = context;
        scaleUp = AnimationUtils.loadAnimation(context, R.anim.scale_up_fast);
    }

    @Override
    public int getCount() {
        return dataList.size();
    }

    @Override
    public Object getItem(int position) {
        return dataList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        final ULBObservationTrackerEntity entity = (ULBObservationTrackerEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.work_stages_list_item_view, null);
            holder = new ViewHolder();
            holder.name_tv = (TextView) convertView.findViewById(R.id.name_tv);
            holder.count_tv = (TextView) convertView.findViewById(R.id.count_tv);
            holder.cardView = (CardView) convertView.findViewById(R.id.card_view);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.cardView.startAnimation(scaleUp);
        holder.name_tv.setText("" + entity.getTypeName());

        holder.count_tv.setText("" + entity.getNoOfWorks());

        return convertView;
    }

    static class ViewHolder {
        private TextView name_tv, count_tv;
        private CardView cardView;
    }
}
