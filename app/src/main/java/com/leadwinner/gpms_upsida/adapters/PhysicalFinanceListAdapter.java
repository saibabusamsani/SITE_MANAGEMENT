package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SAPredictiveEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

/**
 * Created by Lopamudra on 18/04/2018.
 */

public class PhysicalFinanceListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<SAPredictiveEntity> worksList;
    private final Animation scaleUp;


    public PhysicalFinanceListAdapter(Context context, List<SAPredictiveEntity> worksList) {
        inflater = LayoutInflater.from(context);
        this.worksList = worksList;
        this.context = context;
        scaleUp = AnimationUtils.loadAnimation(context, R.anim.scale_up_fast);

    }

    @Override
    public int getCount() {
        Log.d("size", "getCount: "+worksList.size());
        return worksList.size();

    }

    @Override
    public Object getItem(int position) {
        return worksList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("DefaultLocale")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final SAPredictiveEntity workEntity = (SAPredictiveEntity) getItem(position);
        final ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.physical_finance_list_items, null);
            holder = new ViewHolder();
            holder.ll_row = (LinearLayout) convertView.findViewById(R.id.ll_row);
            holder.tv_sr_no = (TextView) convertView.findViewById(R.id.tv_sr_no1);
            holder.tv_winCode = (TextView) convertView.findViewById(R.id.tv_winCode);
            holder.tv_workname=(TextView) convertView.findViewById(R.id.tv_work_name);
            holder.tv_ulb=(TextView) convertView.findViewById(R.id.tv_ulb);
            holder.tv_executedamount=(TextView) convertView.findViewById(R.id.tv_executedamount);
            holder.tv_financial_amount=(TextView) convertView.findViewById(R.id.tv_financial_amount);
            holder.tv_physical_progress=(TextView) convertView.findViewById(R.id.tv_physical_progress);
            holder.tv_financial_progress=(TextView) convertView.findViewById(R.id.tv_financial_progress);
            holder.tv_ecv = (TextView) convertView.findViewById(R.id.tv_ecv);
            holder.fileNumber_tv = (TextView) convertView.findViewById(R.id.fileNumber_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tv_sr_no.setText(String.format("%d", position + 1));
        holder.tv_winCode.setText(MessageFormat.format("{0}", workEntity.getWinCode()));
        holder.tv_ecv.setText(MessageFormat.format("{0}", Utils.getAmount(workEntity.getEstimatedContractValue())));
        holder.tv_executedamount.setText(MessageFormat.format("{0}", Utils.getAmount(workEntity.getExcecutedAmount())));
        holder.tv_workname.setText(workEntity.getWorkName());
        holder.tv_ulb.setText(workEntity.getUlbName());
        if(Utils.getLoginDetails(context).isSuperAdmin()){
            holder.tv_ulb.setVisibility(View.VISIBLE);
        }else {
            holder.tv_ulb.setVisibility(View.GONE);
        }
        holder.tv_financial_amount.setText(MessageFormat.format("{0}", Utils.getAmount(workEntity.getFinancialAmount())));
        holder.tv_physical_progress.setText(MessageFormat.format("{0}%", workEntity.getPhysicalPercentage()));
        holder.tv_financial_progress.setText(MessageFormat.format("{0}%", workEntity.getFinancialPercentage()));

        if (Utils.isEnabled(context, Utils.MODULES.FN)) {
            if (workEntity.getFileNumber()!=null){
                holder.fileNumber_tv.setText(workEntity.getFileNumber());
            }else{
                holder.fileNumber_tv.setText(" - ");

            }
            holder.fileNumber_tv.setVisibility(View.VISIBLE);

        }else {
            holder.fileNumber_tv.setVisibility(View.GONE);

        }
        holder.ll_row.startAnimation(scaleUp);


        return convertView;
    }

    static class ViewHolder {
        private TextView tv_sr_no;
        private TextView fileNumber_tv;
        private TextView tv_winCode;
        private TextView tv_workname;
        private TextView tv_ulb;
        private TextView tv_executedamount;
        private TextView tv_ecv;
        private TextView tv_financial_amount;
        private TextView tv_physical_progress;
        private TextView tv_financial_progress;
        private TextView tv_contract_period;
        private TextView tv_remaining_days;
        private TextView tv_delayed_by_days;
        private TextView tv_work_productivity;
        private TextView tv_current_productivity;
        private TextView tv_req_productivity;
        private TextView tv_expected_date;
        private TextView tv_predictive_date;
        private TextView tv_executed;
        private LinearLayout ll_row;
    }

}
