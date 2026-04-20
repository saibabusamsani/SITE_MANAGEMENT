package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.FundRecievedListItem;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class UtilizationFundsViewAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<FundRecievedListItem> fundRecievedList;

    public UtilizationFundsViewAdapter(Context context, List<FundRecievedListItem> fundRecievedList) {
        this.inflater = LayoutInflater.from(context);
        this.context = context;
        this.fundRecievedList = fundRecievedList;
    }

    @Override
    public int getCount() {
        return fundRecievedList.size();
    }

    @Override
    public Object getItem(int position) {
        return fundRecievedList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        FundRecievedListItem fundRecievedListItem = (FundRecievedListItem) getItem(position);
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.utilization_funds_view_list, parent, false);
            viewHolder = new ViewHolder();
            viewHolder.fund = convertView.findViewById(R.id.fund);
            viewHolder.fund_number_tv = convertView.findViewById(R.id.fund_number_tv);
            viewHolder.fund_created_date = convertView.findViewById(R.id.fund_created_date);
            viewHolder.recieved_surrended = convertView.findViewById(R.id.recieved_surrended);
            viewHolder.fund_date_tv = convertView.findViewById(R.id.fund_date_tv);
            viewHolder.created_by_tv = convertView.findViewById(R.id.created_by_tv);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.fund_number_tv.setText(fundRecievedListItem.getFundNumber());
        viewHolder.fund_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(fundRecievedListItem.getFundDate()));
        viewHolder.fund.setText(Utils.getAmount(fundRecievedListItem.getAllocatedAmount()));
        viewHolder.fund_created_date.setText(DateAndTimeUtils.getTotalDateFormatted(fundRecievedListItem.getCreatedAt()));
        viewHolder.created_by_tv.setText(fundRecievedListItem.getEmployeeName());
        if (fundRecievedListItem.isIsSurrended()) {
            viewHolder.recieved_surrended.setText(context.getResources().getString(R.string.surrended));
            viewHolder.recieved_surrended.setTextColor(context.getResources().getColor(R.color.red));
        } else {
            viewHolder.recieved_surrended.setText(context.getResources().getString(R.string.recieved));
            viewHolder.recieved_surrended.setTextColor(context.getResources().getColor(R.color.green_light_background));
        }



        return convertView;
    }

    static class ViewHolder {
        private TextView fund_number_tv;
        private TextView fund_date_tv;
        private TextView fund;
        private TextView fund_created_date;
        private TextView created_by_tv;
        private TextView recieved_surrended;
    }
}
