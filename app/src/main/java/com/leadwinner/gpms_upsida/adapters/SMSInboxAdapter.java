package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SMSInboxEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

/**
 * Created by Srinivasv on 8/30/2016.
 */
public class SMSInboxAdapter extends BaseAdapter {
    private final List<SMSInboxEntity> smsEntityList;
    private final LayoutInflater inflater;

    public SMSInboxAdapter(Context context, List<SMSInboxEntity> smsInboxEntityList) {
        this.smsEntityList = smsInboxEntityList;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getCount() {
        return smsEntityList.size();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.sms_list_item, null);
            holder = new ViewHolder();
            holder.workId_tv = (TextView) convertView.findViewById(R.id.work_id_tv);
            holder.message_tv = (TextView) convertView.findViewById(R.id.message_tv);
            holder.functionaries_tv = (TextView) convertView.findViewById(R.id.functionaries_tv);
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
            holder.sender_tv = (TextView) convertView.findViewById(R.id.sender_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        SMSInboxEntity entity = smsEntityList.get(position);
        holder.workId_tv.setText(entity.getWinCode());
        holder.message_tv.setText(entity.getMessage());
        holder.sender_tv.setText(entity.getDesignationName() + "(" + entity.getEmployeeName() + ")");
        holder.sender_tv.setVisibility(View.VISIBLE);

        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getCreatedDate())));

        if (entity.getReadStatus() ==0) {

            holder.workId_tv.setTypeface(null, Typeface.BOLD_ITALIC);
            holder.message_tv.setTypeface(null, Typeface.BOLD_ITALIC);
            holder.sender_tv.setTypeface(null, Typeface.BOLD_ITALIC);
            holder.date_tv.setTypeface(null, Typeface.BOLD_ITALIC);
            holder.workId_tv.setTextSize(25);
            holder.message_tv.setTextSize(25);
            holder.sender_tv.setTextSize(25);
            holder.date_tv.setTextSize(25);

        } else {
            holder.workId_tv.setTypeface(null, Typeface.NORMAL);
            holder.message_tv.setTypeface(null, Typeface.NORMAL);
            holder.sender_tv.setTypeface(null, Typeface.NORMAL);
            holder.date_tv.setTypeface(null, Typeface.NORMAL);
            holder.workId_tv.setTextSize(20);
            holder.message_tv.setTextSize(20);
            holder.sender_tv.setTextSize(20);
            holder.date_tv.setTextSize(20);
        }

        holder.functionaries_tv.setVisibility(View.GONE);
        return convertView;
    }

    static class ViewHolder {
        TextView workId_tv, message_tv, functionaries_tv, date_tv, sender_tv;
    }

}
