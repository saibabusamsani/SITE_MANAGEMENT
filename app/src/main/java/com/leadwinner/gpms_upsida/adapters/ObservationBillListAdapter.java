package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

public class ObservationBillListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ULBObservationTrackerEntity> workList;
    private final String stage;

    public ObservationBillListAdapter(Context context, List<ULBObservationTrackerEntity> workList, String stage) {
        inflater = LayoutInflater.from(context);
        this.workList = workList;
        this.context = context;
        this.stage = stage;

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

    @SuppressLint("SetTextI18n")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ULBObservationTrackerEntity entity = (ULBObservationTrackerEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.observation_bill_list_item, parent, false);
            holder = new ViewHolder();
            holder.title_tv = convertView.findViewById(R.id.title_tv);
            holder.wincode_tv = convertView.findViewById(R.id.wincode_tv);
            holder.bill_num_tv = convertView.findViewById(R.id.bill_num_tv);
            holder.bill_amount_tv = convertView.findViewById(R.id.bill_amount_tv);
            holder.cleared_amount_tv = convertView.findViewById(R.id.cleared_amount_tv);
            holder.outstanding_tv = convertView.findViewById(R.id.outstanding_tv);
            holder.status_tv = convertView.findViewById(R.id.status_tv);
            holder.tb_bill_amount = convertView.findViewById(R.id.tb_bill_amount);
            holder.tb_cleared_amount = convertView.findViewById(R.id.tb_cleared_amount);
            holder.tb_outstanding_amount = convertView.findViewById(R.id.tb_outstanding_amount);
            holder.work_slip_ref_tv = convertView.findViewById(R.id.work_slip_ref_tv);
            holder.tb_modified = convertView.findViewById(R.id.tb_modified);
            holder.tb_workSlip_num = convertView.findViewById(R.id.tb_workSlip_num);
            holder.modifiedBy_tv = convertView.findViewById(R.id.modified_by_tv);
            holder.modifiedAt_tv = convertView.findViewById(R.id.modified_at);
            holder.submitted_tv = convertView.findViewById(R.id.submitted_tv);
            holder.bill_received_view = convertView.findViewById(R.id.bill_received_view);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.title_tv.setText(entity.getWorkName());
        holder.title_tv.setTag(position);
        holder.wincode_tv.setText(entity.getWinCode());
        holder.bill_num_tv.setText(entity.getBillNumber());

        if (stage.equals("BILLS")) {
            holder.bill_amount_tv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, Utils.getAmount(Math.round(entity.getFinalAmount()))));
            holder.cleared_amount_tv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, Utils.getAmount(Math.round(entity.getPaidAmount()))));
            holder.outstanding_tv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, Utils.getAmount(Math.round(entity.getOutstandingAmount()))));
            holder.tb_bill_amount.setVisibility(View.VISIBLE);
            holder.tb_cleared_amount.setVisibility(View.VISIBLE);
            holder.tb_outstanding_amount.setVisibility(View.VISIBLE);
            if (entity.getSubmittedByEmployee() != null) {
                holder.submitted_tv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, entity.getSubmittedByEmployee(), entity.getSubmittedByDesignation()));
            } else {
                holder.submitted_tv.setText("-");
            }

            if (entity.getNextApproverEmployee() != null) {
                holder.bill_received_view.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, entity.getNextApproverEmployee(), entity.getNextApproverDesignation()));
            } else {
                holder.bill_received_view.setText("-");
            }
            if (entity.getStatus() != null) {
                holder.status_tv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, entity.getStatus()));
                switch (entity.getStatus()) {
                    case "SUBMITTED":
                        holder.status_tv.setTextColor(context.getResources().getColor(R.color.yellow_button));
                        break;
                    case "REJECTED":
                        holder.status_tv.setTextColor(context.getResources().getColor(R.color.red));
                        break;
                    case "CHECKED":
                        holder.status_tv.setTextColor(context.getResources().getColor(R.color.blue_button));
                        break;
                    case "REVERTED":
                        holder.status_tv.setTextColor(context.getResources().getColor(R.color.orange_button));
                        break;
                    default:
                        holder.status_tv.setTextColor(context.getResources().getColor(R.color.green_dark));
                        break;
                }
            } else {
                holder.status_tv.setText("-");
            }
        }
        holder.title_tv.setOnClickListener(v -> Utils.showContentDialog(context, workList.get(Integer.parseInt(v.getTag().toString())).getWorkName()));
        Utils.checkModuleVisibility(context, (ViewGroup) convertView);

        return convertView;
    }

    static class ViewHolder {
        private TextView title_tv;
        private TextView wincode_tv;
        private TextView bill_num_tv;
        private TextView bill_amount_tv;
        private TextView cleared_amount_tv;
        private TextView outstanding_tv;
        private TextView status_tv;
        private TableRow tb_bill_amount;
        private TableRow tb_cleared_amount;
        private TableRow tb_outstanding_amount;
        private TextView work_slip_ref_tv;
        private TableRow tb_modified;
        private TableRow tb_workSlip_num;
        private TextView modifiedBy_tv;
        private TextView modifiedAt_tv;
        private TextView submitted_tv;
        private TextView bill_received_view;

    }
}