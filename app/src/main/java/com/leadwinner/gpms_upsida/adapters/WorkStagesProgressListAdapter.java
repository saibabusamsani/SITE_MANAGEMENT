package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.StageEntity;

import java.util.List;

public class WorkStagesProgressListAdapter extends ArrayAdapter<StageEntity> {

    private final LayoutInflater inflater;

    public WorkStagesProgressListAdapter(Context context, List<StageEntity> objects) {
        super(context, R.layout.simple_list_item_new, objects);
        inflater = LayoutInflater.from(context);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent){
        StageEntity entity = getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.work_stages_progress_list_item, null);
            holder = new ViewHolder();
            holder.serial_no_tv = (TextView) convertView.findViewById(R.id.serial_no_tv);
            holder.stageName = (TextView) convertView.findViewById(R.id.stageName);
            holder.progress_percentage_tv = (TextView) convertView.findViewById(R.id.progress_percentage_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        assert entity != null;
        holder.serial_no_tv.setText((position+1+""));
        holder.stageName.setText(entity.getStageName());
        holder.progress_percentage_tv.setText(entity.getProgressPercentage()+" %");

        return convertView;
    }

    static class ViewHolder {
        TextView serial_no_tv, stageName, progress_percentage_tv;
    }
}
