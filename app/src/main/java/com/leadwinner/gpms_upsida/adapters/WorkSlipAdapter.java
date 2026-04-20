package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkSlipBoqsItem;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

public class WorkSlipAdapter extends BaseAdapter {

    private final Context context;
    private final List<WorkSlipBoqsItem> workSlipList;
    private final LayoutInflater inflater;

    public WorkSlipAdapter(Context context, List<WorkSlipBoqsItem> workSlipList) {
        this.context = context;
        this.workSlipList = workSlipList;
        inflater = LayoutInflater.from(context);

    }

    @Override
    public int getCount() {
        return workSlipList.size();
    }

    @Override
    public Object getItem(int poistion) {
        return workSlipList.get(poistion);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup viewGroup) {
        WorkSlipBoqsItem workslipEntity = (WorkSlipBoqsItem) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.work_slip_list_record_view, null);
            holder = new ViewHolder();
            holder.workSlipRefNum_tv = convertView.findViewById(R.id.work_slip_ref_number_tv);
            holder.excessQty_tv = convertView.findViewById(R.id.excess_qty_tv);
            holder.approvedQty_tv = convertView.findViewById(R.id.approved_quantity_tv);
            holder.boqItemNum_tv = convertView.findViewById(R.id.boq_item_number_tv);
            holder.tot_boq_executed_tv = convertView.findViewById(R.id.tot_boq_executed_tv);
            holder.excess_percentage_tv = convertView.findViewById(R.id.excess_percentage_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.workSlipRefNum_tv.setText(MessageFormat.format(" {0}", workslipEntity.getWorkSlipReferenceNumber()));
        holder.boqItemNum_tv.setText(MessageFormat.format(" {0}", workslipEntity.getBoqItemNumber()));
        holder.excessQty_tv.setText(MessageFormat.format(" {0}", Utils.getQuantity(workslipEntity.getExcessQty())));
        holder.approvedQty_tv.setText(MessageFormat.format(" {0}", Utils.getQuantity(workslipEntity.getApprovedQuantity())));
        holder.tot_boq_executed_tv.setText(MessageFormat.format(" {0}", Utils.getQuantity(workslipEntity.getExecutedQuantity())));

        if (workslipEntity.getExcessPercentage() < 0) {
            holder.excess_percentage_tv.setText(MessageFormat.format("{0}% Less", Math.abs(Utils.roundTwoDecimalsBigDec(workslipEntity.getExcessPercentage()))));
        } else if (workslipEntity.getExcessPercentage() > 0) {
            holder.excess_percentage_tv.setText(MessageFormat.format("{0}% Excess", Utils.roundTwoDecimalsBigDec(workslipEntity.getExcessPercentage())));
        } else {
            holder.excess_percentage_tv.setText(MessageFormat.format("{0}", workslipEntity.getExcessPercentage()));
        }

        // double allocatedAmount=(workslipEntity.getApprovedRate()*workslipEntity.getAllocatedQty())/workslipEntity.getUnits();
        // holder.allocatedAmt_tv.setText(" "+Utils.getAmount(allocatedAmount));
        return convertView;
    }

    static class ViewHolder {
        private TextView workSlipRefNum_tv, excessQty_tv, approvedQty_tv,
                boqItemNum_tv, tot_boq_executed_tv, excess_percentage_tv;
    }
}
