package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SDEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

public class ObservationSdListAdapter extends BaseAdapter {
    private final List<SDEntity> sdEntities;
    private final LayoutInflater layoutInflater;

    public ObservationSdListAdapter(Context context, List<SDEntity> sdEntities) {
        this.sdEntities = sdEntities;
        this.layoutInflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return sdEntities.size();
    }

    @Override
    public Object getItem(int i) {
        return sdEntities.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        SDEntity entity = (SDEntity) getItem(i);
        ViewHolder holder;
        if (view == null) {
            view = layoutInflater.inflate(R.layout.observation_sd_list_item, null);
            holder = new ViewHolder();
            holder.reference_tv = view.findViewById(R.id.reference_tv);
            holder.wincode_tv = view.findViewById(R.id.wincode_tv);
            holder.work_name_tv = view.findViewById(R.id.work_name_tv);
            holder.fileNumber = view.findViewById(R.id.fileNumber);
            holder.releasedAmount = view.findViewById(R.id.releasedAmount);
            holder.sender = view.findViewById(R.id.sender);
            holder.receiver = view.findViewById(R.id.receiver);
            holder.currentStatus = view.findViewById(R.id.currentStatus);
            holder.modifiedAt = view.findViewById(R.id.modified_at);
            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }
        if (entity.getSdNo() != null) {
            holder.reference_tv.setText(entity.getSdNo());
        } else holder.reference_tv.setText("---");

        if (entity.getWinCode() != null)
            holder.wincode_tv.setText(entity.getWinCode());
        else holder.wincode_tv.setText("---");

        if (entity.getWorkName() != null)
            holder.work_name_tv.setText(entity.getWorkName());
        else holder.work_name_tv.setText("---");

        if (entity.getFileNumber() != null)
            holder.fileNumber.setText(entity.getFileNumber());
        else holder.fileNumber.setText("---");

        if (entity.getReleasedAmount() != 0)
            holder.releasedAmount.setText(Utils.getAmount(entity.getReleasedAmount()));
        else holder.releasedAmount.setText("---");

        if (entity.getCurrentApproverName() != null && entity.getSenderApproverDesignation() != null) {
            holder.sender.setText(MessageFormat.format("{0}({1})", entity.getCurrentApproverName(), entity.getSenderApproverDesignation()));
        } else {
            holder.sender.setText("---");
        }
        if (entity.getNextApproverName() != null && entity.getNextApproverDesignation() != null) {
            holder.receiver.setText(String.format("%s(%s)", entity.getNextApproverName(), entity.getNextApproverDesignation()));
        } else {
            holder.receiver.setText("---");
        }
        if (entity.getCurrentStatus() != null)
            holder.currentStatus.setText(entity.getCurrentStatus());
        else holder.currentStatus.setText("---");

        if (entity.getModifiedAt() != 0)
            holder.modifiedAt.setText(DateAndTimeUtils.getTotalDateFormatted(entity.getModifiedAt()));
        else holder.currentStatus.setText("---");

        return view;
    }

    static class ViewHolder {
        private TextView reference_tv;
        private TextView wincode_tv;
        private TextView work_name_tv;
        private TextView fileNumber;
        private TextView modifiedAt;
        private TextView releasedAmount;
        private TextView sender;
        private TextView receiver;
        private TextView currentStatus;
    }
}
