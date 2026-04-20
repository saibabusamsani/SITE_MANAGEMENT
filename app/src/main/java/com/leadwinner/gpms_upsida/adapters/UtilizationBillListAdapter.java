package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.UtilizationBillListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class UtilizationBillListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<UtilizationBillListEntity> utilizationBillListEntities;

    public UtilizationBillListAdapter(Context context, List<UtilizationBillListEntity> utilizationBillListEntities) {
        this.inflater = LayoutInflater.from(context);
        this.context = context;
        this.utilizationBillListEntities = utilizationBillListEntities;
    }

    @Override
    public int getCount() {
        return utilizationBillListEntities.size();
    }

    @Override
    public Object getItem(int position) {
        return utilizationBillListEntities.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        UtilizationBillListEntity utilizationBillListEntity = (UtilizationBillListEntity) getItem(position);
        ViewHolder viewHolder;
        if(convertView==null){
            convertView = inflater.inflate(R.layout.utilization_bills_list_view,parent,false);
            viewHolder = new ViewHolder();
            viewHolder.bill_number_tv = convertView.findViewById(R.id.bill_number_tv);
            viewHolder.paid_amount_tv = convertView.findViewById(R.id.paid_amount_tv);
            viewHolder.bill_amount_tv = convertView.findViewById(R.id.bill_amount_tv);
            viewHolder.outstanding_amount_tv = convertView.findViewById(R.id.outstanding_amount_tv);
            viewHolder.created_at_tv = convertView.findViewById(R.id.created_at_tv);
            viewHolder.status_tv = convertView.findViewById(R.id.status_tv);

            convertView.setTag(viewHolder);
        }else{
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.bill_number_tv.setText(utilizationBillListEntity.getBillNumber());
        viewHolder.bill_amount_tv.setText(Utils.getAmount(utilizationBillListEntity.getFinalAmount()));
        viewHolder.paid_amount_tv.setText(Utils.getAmount(utilizationBillListEntity.getPaidAmount()));
        viewHolder.outstanding_amount_tv.setText(Utils.getAmount(utilizationBillListEntity.getOutstandingAmount()));
        viewHolder.created_at_tv.setText(DateAndTimeUtils.getTotalDateFormatted(utilizationBillListEntity.getCreatedAt()));
        viewHolder.status_tv.setText(utilizationBillListEntity.getStatus());

        return convertView;
    }

    static class ViewHolder {
        private TextView bill_number_tv;
        private TextView paid_amount_tv;
        private TextView bill_amount_tv;
        private TextView outstanding_amount_tv;
        private TextView created_at_tv;
        private TextView status_tv;
    }
}
