package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ActiveCountsItem;
import com.leadwinner.gpms_upsida.dao.entity.ETLDataCount;

/**
 * Created by Lopamudra on 8/05/2018.
 */

public class ETLDataCountListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final ETLDataCount etlDataCountListEntities;

    public ETLDataCountListAdapter(Context context, ETLDataCount etlDataCountListEntities) {
        inflater = LayoutInflater.from(context);
        this.etlDataCountListEntities = etlDataCountListEntities;
        this.context = context;
    }

    @Override
    public int getCount() {
        return etlDataCountListEntities.getActiveCounts().size();
    }

    @Override
    public Object getItem(int position) {
        return etlDataCountListEntities.getActiveCounts().get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final ActiveCountsItem entity = (ActiveCountsItem) getItem(position);
        final ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.layouta, null);
            holder = new ViewHolder();
            holder.sno_tv = (TextView) convertView.findViewById(R.id.sno_tv);
            holder.zoneName = (TextView) convertView.findViewById(R.id.zoneName);
            holder.entered_tv = (TextView) convertView.findViewById(R.id.entered_tv);
            holder.migrated_tv = (TextView) convertView.findViewById(R.id.migrated_tv);
            holder.data_entered_in_active = (TextView) convertView.findViewById(R.id.data_entered_in_active);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (position == etlDataCountListEntities.getActiveCounts().size()-1) {
            holder.sno_tv.setVisibility(View.INVISIBLE);
            holder.zoneName.setText("Grand Totoal");
            holder.entered_tv.setText("" + etlDataCountListEntities.getToatalEtlEnteredCount());
            holder.migrated_tv.setText("" + etlDataCountListEntities.getToatalEtlMigratedCount());
            holder.data_entered_in_active.setText("" + etlDataCountListEntities.getToatalCount());
            holder.zoneName.setTypeface(Typeface.DEFAULT_BOLD);
            holder.entered_tv.setTypeface(Typeface.DEFAULT_BOLD);
            holder.migrated_tv.setTypeface(Typeface.DEFAULT_BOLD);
            holder.data_entered_in_active.setTypeface(Typeface.DEFAULT_BOLD);
            holder.zoneName.setTextColor(context.getResources().getColor(R.color.blue_button));
            holder.entered_tv.setTextColor(context.getResources().getColor(R.color.blue_button));
            holder.migrated_tv.setTextColor(context.getResources().getColor(R.color.blue_button));
            holder.data_entered_in_active.setTextColor(context.getResources().getColor(R.color.blue_button));
        } else {
            holder.sno_tv.setVisibility(View.VISIBLE);
            holder.sno_tv.setText("" + (position + 1));
            holder.zoneName.setText("" + entity.getUlbName());
            holder.entered_tv.setText("" + entity.getEtlEnteredCount());
            holder.migrated_tv.setText("" + entity.getEtlMigratedCount());
            holder.data_entered_in_active.setText("" + entity.getCount());
            holder.zoneName.setTypeface(null);
            holder.entered_tv.setTypeface(null);
            holder.migrated_tv.setTypeface(null);
            holder.data_entered_in_active.setTypeface(null);
            holder.zoneName.setTextColor(context.getResources().getColor(R.color.white));
            holder.entered_tv.setTextColor(context.getResources().getColor(R.color.white));
            holder.migrated_tv.setTextColor(context.getResources().getColor(R.color.white));
            holder.data_entered_in_active.setTextColor(context.getResources().getColor(R.color.white));
        }


        return convertView;
    }

    static class ViewHolder {
        private TextView sno_tv, zoneName, entered_tv, migrated_tv, data_entered_in_active;

    }
}