package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.WorkStageDAO;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;


public class MilestonesListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<MilestoneEntity> milestonesList;
    private final List<String> milestoneUnReadIds;
    String stageName;

    public MilestonesListAdapter(Context context, List<MilestoneEntity> milestonesList, List<String> milestoneUnReadIds) {
        inflater = LayoutInflater.from(context);
        this.milestonesList = milestonesList;
        this.context = context;
        this.milestoneUnReadIds = milestoneUnReadIds;
    }

    @Override
    public int getCount() {
        return milestonesList.size();
    }

    @Override
    public Object getItem(int position) {
        return milestonesList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint({"SetTextI18n", "InflateParams"})
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        MilestoneEntity milestoneEntity = (MilestoneEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.milestones_list_item, null);
            holder = new ViewHolder();
            holder.progressBar = (ProgressBar) convertView.findViewById(R.id.progress_bar);
            holder.milestoneName_tv = (TextView) convertView.findViewById(R.id.milestone_name_tv);
            holder.stageName_tv = (TextView) convertView.findViewById(R.id.stageName_tv);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.duration_tv = (TextView) convertView.findViewById(R.id.duration_tv);
            holder.progressPercentage_tv = (TextView) convertView.findViewById(R.id.progress_percentage_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.progressBar.setProgress(Math.round(milestoneEntity.getProgressPercentage()));
        holder.progressPercentage_tv.setText(Math.round(milestoneEntity.getProgressPercentage()) + "%");
        holder.milestoneName_tv.setText(milestoneEntity.getMilestoneName());

        holder.status_tv.setText(milestoneEntity.getMilestoneNumber());
        holder.duration_tv.setText(context.getString(R.string.from) + " "
                + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(milestoneEntity.getStartDate())) + " "
                + context.getString(R.string.to) + " " + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(milestoneEntity.getEndDate())));
        if (milestoneEntity.getMilestoneType() == Utils.MILESTONE_INITIATION) {
            holder.duration_tv.setVisibility(View.INVISIBLE);
        } else {
            holder.duration_tv.setVisibility(View.VISIBLE);
        }
        stageName = WorkStageDAO.stageName(context, milestoneEntity.getStageId());
        if (stageName != null && !stageName.isEmpty()) {
            holder.stageName_tv.setText("Work Stage : " + WorkStageDAO.stageName(context, milestoneEntity.getStageId()));
        } else {
            holder.stageName_tv.setText("Work Stage : -");

        }
        if (milestoneUnReadIds.contains(milestoneEntity.getMilestoneNumber())) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }
        return convertView;
    }

    static class ViewHolder {
        private TextView milestoneName_tv;
        private TextView stageName_tv;
        private TextView status_tv;
        private TextView duration_tv;
        private TextView progressPercentage_tv;
        private ProgressBar progressBar;
    }
}
