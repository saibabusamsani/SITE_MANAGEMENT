package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.AlertsEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class AlertsListAdapter extends ArrayAdapter<AlertsEntity> {

    private final LayoutInflater inflater;

    public AlertsListAdapter(Context context, List<AlertsEntity> objects) {
        super(context, R.layout.simple_list_item_new, objects);
        inflater = LayoutInflater.from(context);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        AlertsEntity entity = getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.simple_list_item_new, null);
            holder = new ViewHolder();
            holder.message_tv = (TextView) convertView.findViewById(R.id.message_tv);
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
            holder.postedBy_tv = (TextView) convertView.findViewById(R.id.posted_by_tv);
            holder.time_tv = (TextView) convertView.findViewById(R.id.time_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        assert entity != null;
        holder.message_tv.setText(Html.fromHtml(entity.getMessage()));
        holder.winCode_tv.setText(entity.getWinCode());
        holder.time_tv.setText(DateAndTimeUtils.getFormattedDateTime(entity.getCreatedAt()));

        int SYSTEM_GENERATED = 3;
        if (entity.getMessageType() == SYSTEM_GENERATED) {
            holder.postedBy_tv.setText("System Alert");
        } else {
            holder.postedBy_tv.setText(entity.getSenderDesignation() + " ( "
                    + entity.getSenderFirstName() + " " + entity.getSenderLastName() + " )");
        }
        return convertView;
    }

    static class ViewHolder {
        TextView message_tv, winCode_tv, postedBy_tv, time_tv;
    }
}
