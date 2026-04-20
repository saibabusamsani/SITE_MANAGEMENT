package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SMSDeliveryEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

/**
 * Created by Srinivasv on 8/30/2016.
 */
public class DeliveryListAdapter extends BaseAdapter {

    private final List<SMSDeliveryEntity> deliveryEntities;
    private final LayoutInflater inflater;

    public DeliveryListAdapter(Context context, List<SMSDeliveryEntity> smsDeliveryEntities) {
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.deliveryEntities = smsDeliveryEntities;
    }

    @Override
    public int getCount() {
        return deliveryEntities.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.functionaries_sms_list_item, null);
        TextView name_tv = (TextView) convertView.findViewById(R.id.name_tv);
        TextView status_tv = (TextView) convertView.findViewById(R.id.status_tv);
        //status_tv.setVisibility(View.GONE);

        SMSDeliveryEntity entity = deliveryEntities.get(position);
        name_tv.setText(entity.getDesignationName() + "(" + entity.getEmployeeName() + ")");

        if (entity.getDeliveryStatus() == -1) {
            status_tv.setText("Failed");
        } else if (entity.getDeliveryStatus() == 0) {
            status_tv.setText("Pending");
        } else {
            status_tv.setText("Delivered at " + DateAndTimeUtils.getFormattedDateTime(new Date(entity.getDeliveredAt())));
        }
        return convertView;
    }
}
