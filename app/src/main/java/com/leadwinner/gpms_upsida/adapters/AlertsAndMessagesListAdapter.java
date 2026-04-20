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
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class AlertsAndMessagesListAdapter extends ArrayAdapter<AlertsEntity> {

    private final LayoutInflater inflater;
    String winCode;
    String moduleName;

    public AlertsAndMessagesListAdapter(Context context, List<AlertsEntity> objects,String winCode,String moduleName) {
        super(context, R.layout.simple_list_item_new, objects);
        inflater = LayoutInflater.from(context);
        this.winCode=winCode;
        this.moduleName=moduleName;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        AlertsEntity entity = getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.alerts_messages_list_item, null);
            holder = new ViewHolder();
            holder.senderTv =  convertView.findViewById(R.id.senderTv);
            holder.message = convertView.findViewById(R.id.message);
            holder.Funtionaries =  convertView.findViewById(R.id.Funtionaries);
            holder.date =  convertView.findViewById(R.id.date);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        assert entity != null;
        holder.message.setText(Html.fromHtml(entity.getMessage()));
        holder.date.setText(DateAndTimeUtils.getFormattedDateTime(entity.getCreatedAt()));


            holder.senderTv.setText(entity.getSenderFirstName());
          holder.Funtionaries.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel(getContext(),winCode,moduleName);
                alertsAndMessagesModel.getFunctionariesForAlerts(getContext(),winCode,entity.getRecordId());
            }
        });
        return convertView;
    }

    static class ViewHolder {
        TextView senderTv, message, Funtionaries, date;
    }
}
