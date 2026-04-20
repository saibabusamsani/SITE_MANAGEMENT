package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;

import okhttp3.internal.Util;

public class FBBoqItemAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<BOQEntity> workList;



    public FBBoqItemAdapter(Context context, List<BOQEntity> workList) {
        inflater = LayoutInflater.from(context);
        this.workList = workList;
        this.context = context;

    }

    @Override
    public int getCount() {
        return workList.size();
    }

    @Override
    public Object getItem(int position) {
        return workList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final BOQEntity entity = (BOQEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.fb_boq_list_item, null);
            holder = new ViewHolder();
            holder.tv_boq_item_number = (TextView) convertView.findViewById(R.id.tv_boq_item_number);
            holder.tv_unit = (TextView) convertView.findViewById(R.id.tv_unit);
            holder.tv_quotedRate = (TextView) convertView.findViewById(R.id.tv_quotedRate);
            holder.tv_approvedQuantity = (TextView) convertView.findViewById(R.id.tv_approvedQuantity);
            holder.tv_approvedRate = (TextView) convertView.findViewById(R.id.tv_approvedRate);
            holder.tv_approvedAmount = (TextView) convertView.findViewById(R.id.tv_approvedAmount);
            holder.tv_qoutedAmount = (TextView) convertView.findViewById(R.id.tv_qoutedAmount);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.tv_boq_item_number.setText(entity.getBoqItemNumber());
        holder.tv_unit.setText(""+entity.getUnits()+" "+entity.getUomName());
        holder.tv_quotedRate.setText("Quoted Rate : "+entity.getQuotedRate());
        holder.tv_approvedQuantity.setText("Quantity As Per Estimate : "+entity.getApprovedQuantity());
        holder.tv_approvedRate.setText("Rate As Per Estimate : "+entity.getApprovedRate());
        holder.tv_approvedAmount.setText("Amount As Per Estimate : "+Utils.getAmount(entity.getApprovedAmount()));
        holder.tv_qoutedAmount.setText("Quoted Amount : "+Utils.getAmount(entity.getQoutedAmount()));

        holder.tv_boq_item_number.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utils.showContentDialog(context, entity.getItemDescription());
            }
        });

        return convertView;
    }

    static class ViewHolder {
        private TextView tv_boq_item_number;
        private TextView tv_unit;
        private TextView tv_quotedRate;
        private TextView tv_approvedQuantity;
        private TextView tv_approvedRate;
        private TextView tv_approvedAmount;
        private TextView tv_qoutedAmount;

    }
}