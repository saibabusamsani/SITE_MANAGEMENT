package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.EmployeeDetailsUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

public class BillListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ULBObservationTrackerEntity> workList;
    private final String stage;

    public BillListAdapter(Context context, List<ULBObservationTrackerEntity> workList, String stage) {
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
            holder.tb_wincode = convertView.findViewById(R.id.tb_wincode);
            holder.tb_created = convertView.findViewById(R.id.tb_created);
            holder.tb_submitted = convertView.findViewById(R.id.tb_submitted);
            holder.bill_created_tv = convertView.findViewById(R.id.bill_created_tv);
            holder.tv_lable_bill_created = convertView.findViewById(R.id.tv_lable_bill_created);
            holder.tv_lable_submitted = convertView.findViewById(R.id.tv_lable_submitted);
            holder.submitted_tv = convertView.findViewById(R.id.submitted_tv);
            holder.receivedTv = convertView.findViewById(R.id.bill_received_view);


            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tb_wincode.setVisibility(View.GONE);
        holder.tb_created.setVisibility(View.VISIBLE);
        holder.tb_submitted.setVisibility(View.VISIBLE);
        holder.title_tv.setText(entity.getWorkName());
        holder.title_tv.setTag(position);
        holder.wincode_tv.setText(entity.getWinCode());
        holder.bill_num_tv.setText(entity.getBillNumber());

        if (stage.equals("BILLS")) {
            holder.bill_amount_tv.setText(Utils.getAmount(Math.round(entity.getFinalAmount())));
            holder.cleared_amount_tv.setText(Utils.getAmount(Math.round(entity.getPaidAmount())));
            holder.outstanding_tv.setText(Utils.getAmount(Math.round(entity.getOutstandingAmount())));
            holder.tb_bill_amount.setVisibility(View.VISIBLE);
            holder.tb_cleared_amount.setVisibility(View.VISIBLE);
            holder.tb_outstanding_amount.setVisibility(View.VISIBLE);
            if (entity.getStatus() != null) {
                holder.status_tv.setText(entity.getStatus());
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
            holder.bill_created_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getCreatedAt())));
            holder.tv_lable_bill_created.setText(context.getResources().getString(R.string.bill_created_at));
            holder.tv_lable_submitted.setText(context.getResources().getString(R.string.submitted_by));
            holder.submitted_tv.setText(EmployeeDetailsUtils.getEmployeeNameDesignation(entity.getSubmittedByEmployee(), entity.getSubmittedByDesignation()));
            holder.receivedTv.setText(EmployeeDetailsUtils.getEmployeeNameDesignation(entity.getNextApproverEmployee(), entity.getNextApproverDesignation()));

        }
        holder.title_tv.setOnClickListener(v -> Utils.showContentDialog(context, workList.get(Integer.parseInt(v.getTag().toString())).getWorkName()));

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
        private TableRow tb_wincode;
        private TextView work_slip_ref_tv;
        private TableRow tb_modified;
        private TableRow tb_workSlip_num;
        private TextView modifiedBy_tv;
        private TextView modifiedAt_tv;
        private TableRow tb_created;
        private TextView tv_lable_bill_created;
        private TextView bill_created_tv;
        private TableRow tb_submitted;
        private TextView tv_lable_submitted;
        private TextView submitted_tv;
        private TextView receivedTv;


    }
}