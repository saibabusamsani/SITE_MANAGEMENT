package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.NewBOQApprovalHistoryEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

/**
 * Created by office999 on 6/04/2016.
 */
public class BOQApprovalHistoryListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final List<NewBOQApprovalHistoryEntity> boqApprovalHistoryList;

    public BOQApprovalHistoryListAdapter(Context context, List<NewBOQApprovalHistoryEntity> boqApprovalHistoryList) {
        inflater = LayoutInflater.from(context);
        this.boqApprovalHistoryList = boqApprovalHistoryList;
    }

    @Override
    public int getCount() {
        return boqApprovalHistoryList.size();
    }

    @Override
    public Object getItem(int position) {
        return boqApprovalHistoryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        NewBOQApprovalHistoryEntity boqApprovalHistoryEntity = (NewBOQApprovalHistoryEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.boq_approval_history_list_item, null);
            holder = new ViewHolder();
            holder.name_tv = (TextView) convertView.findViewById(R.id.name_tv);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
            holder.modifiedFrom_tv = (TextView) convertView.findViewById(R.id.modified_from_tv);
            holder.comments_tv = (TextView) convertView.findViewById(R.id.comments_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.name_tv.setText(boqApprovalHistoryEntity.getEmployeeName() + " "
                + "\n(" + boqApprovalHistoryEntity.getDesignation() + ")");
        holder.status_tv.setText(boqApprovalHistoryEntity.getStatus());
        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTimeWithoutSeconds(new Date(boqApprovalHistoryEntity.getCreatedAt())));
        holder.modifiedFrom_tv.setText(boqApprovalHistoryEntity.getModifiedFrom());
        if(boqApprovalHistoryEntity.getComments()!= null) {
            holder.comments_tv.setText(boqApprovalHistoryEntity.getComments());
        }else {
            holder.comments_tv.setText(" - ");
        }
        return convertView;
    }

    static class ViewHolder {
        private TextView name_tv, status_tv, date_tv, modifiedFrom_tv, comments_tv;
    }
}
