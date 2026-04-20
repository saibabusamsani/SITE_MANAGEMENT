package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkStatusListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

public class WorkStatusListAdapter extends BaseAdapter {
    private final LayoutInflater layoutInflater;
    private final List<WorkStatusListEntity> workStatusListEntities;
    Context context;

    public WorkStatusListAdapter(Context context, List<WorkStatusListEntity> workStatusListEntities) {
        this.layoutInflater = LayoutInflater.from(context);
        this.context = context;
        this.workStatusListEntities = workStatusListEntities;
    }

    @Override
    public int getCount() {
        return workStatusListEntities.size();
    }

    @Override
    public Object getItem(int position) {
        return workStatusListEntities.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        WorkStatusListEntity workStatusListEntity = (WorkStatusListEntity) getItem(position);
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.work_status_list_items, parent, false);
            viewHolder = new ViewHolder();
            viewHolder.serial_no_tv = (TextView) convertView.findViewById(R.id.serial_no_tv);
            viewHolder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            viewHolder.workname_tv = (TextView) convertView.findViewById(R.id.workname_tv);
            viewHolder.tv_date_time = (TextView) convertView.findViewById(R.id.tv_date_time);
            viewHolder.ecv_tv = (TextView) convertView.findViewById(R.id.ecv_tv);
            viewHolder.est_amt_tv = (TextView) convertView.findViewById(R.id.est_amt_tv);
            viewHolder.agreement_amount_tv = (TextView) convertView.findViewById(R.id.agreement_amount_tv);
            viewHolder.tender_percentage_tv = (TextView) convertView.findViewById(R.id.tender_percentage_tv);
            viewHolder.admin_sanction_date_tv = (TextView) convertView.findViewById(R.id.admin_sanction_date_tv);
            viewHolder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            viewHolder.contractor_name_tv = (TextView) convertView.findViewById(R.id.contractor_name_tv);
            viewHolder.contractor_mobile_no_tv = (TextView) convertView.findViewById(R.id.contractor_mobile_no_tv);
            viewHolder.employee_tv = (TextView) convertView.findViewById(R.id.employee_tv);
            viewHolder.fileNumber_tv = (TextView) convertView.findViewById(R.id.fileNumber_tv);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.serial_no_tv.setText(String.valueOf(position + 1));
        viewHolder.wincode_tv.setText(workStatusListEntity.getWinCode());
        viewHolder.workname_tv.setText(workStatusListEntity.getWorkName());
        if (workStatusListEntity.getWorkOrderCreatedAt() != 0) {
            viewHolder.tv_date_time.setText(DateAndTimeUtils.getFormattedDateTimeForQcInspection(workStatusListEntity.getWorkOrderCreatedAt()));
        } else
        {
            viewHolder.tv_date_time.setText("-");
        }
        viewHolder.ecv_tv.setText(Utils.getAmount(workStatusListEntity.getEstimatedContractValue()));
        viewHolder.est_amt_tv.setText(Utils.getAmount(workStatusListEntity.getEstimatedAmount()));
        viewHolder.agreement_amount_tv.setText(Utils.getAmount(workStatusListEntity.getAgreementAmount()));
        if(workStatusListEntity.getTenderPercentage()<0){
            viewHolder.tender_percentage_tv.setText(MessageFormat.format("{0} % Less", workStatusListEntity.getTenderPercentage()));

        }else {
            viewHolder.tender_percentage_tv.setText(MessageFormat.format("{0} % Exces", workStatusListEntity.getTenderPercentage()));

        }
        viewHolder.admin_sanction_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(workStatusListEntity.getAdminSanctionDate()));
        viewHolder.status_tv.setText(workStatusListEntity.getStatus());
        viewHolder.contractor_name_tv.setText(workStatusListEntity.getContractorName());
        viewHolder.contractor_mobile_no_tv.setText(workStatusListEntity.getContractorMobileNumber());
        viewHolder.employee_tv.setText(MessageFormat.format("{0} ({1})", workStatusListEntity.getName(), workStatusListEntity.getDesignation()));

        if (Utils.isEnabled(context, Utils.MODULES.FN)) {
            if (workStatusListEntity.getFileNumber()!=null){
                viewHolder.fileNumber_tv.setText(workStatusListEntity.getFileNumber());
            }else{
                viewHolder.fileNumber_tv.setText(" - ");

            }
            viewHolder.fileNumber_tv.setVisibility(View.VISIBLE);

        }else {
            viewHolder.fileNumber_tv.setVisibility(View.GONE);

        }
//        Utils.addFileNumberUI(context, workStatusListEntity.getWinCode(), workStatusListEntity.getFileNumber(), (ViewGroup) convertView, 13, true, false, 2, null, R.color.background);

        return convertView;
    }

    static class ViewHolder {
        private TextView serial_no_tv;
        private TextView wincode_tv;
        private TextView workname_tv;
        private TextView tv_date_time;
        private TextView ecv_tv;
        private TextView est_amt_tv;
        private TextView agreement_amount_tv;
        private TextView tender_percentage_tv;
        private TextView admin_sanction_date_tv;
        private TextView status_tv;
        private TextView contractor_name_tv;
        private TextView contractor_mobile_no_tv;
        private TextView employee_tv;
        private TextView fileNumber_tv;

    }
}
