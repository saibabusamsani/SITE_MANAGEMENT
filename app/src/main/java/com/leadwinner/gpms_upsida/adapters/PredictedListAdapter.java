package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SAPredictiveEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

/**
 * Created by Lopamudra on 18/04/2018.
 */

public class PredictedListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<SAPredictiveEntity> worksList;
    private final Animation scaleUp;

    public PredictedListAdapter(Context context, List<SAPredictiveEntity> worksList) {
        inflater = LayoutInflater.from(context);
        this.worksList = worksList;
        this.context = context;
        scaleUp = AnimationUtils.loadAnimation(context, R.anim.scale_up_fast);
    }

    @Override
    public int getCount() {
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

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final SAPredictiveEntity workEntity = (SAPredictiveEntity) getItem(position);
        final ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.predicted_list_items, parent,false);
            holder = new ViewHolder();
            holder.ll_row = convertView.findViewById(R.id.ll_row);
            holder.tv_sr_no = convertView.findViewById(R.id.tv_sr_no);
            holder.tv_winCode = convertView.findViewById(R.id.tv_winCode);
            holder.tv_category = convertView.findViewById(R.id.tv_category);
            holder.tv_ecv = convertView.findViewById(R.id.tv_ecv);
            holder.tv_contract_period = convertView.findViewById(R.id.tv_contract_period);
            holder.tv_remaining_days = convertView.findViewById(R.id.tv_remaining_days);
            holder.tv_delayed_by_days = convertView.findViewById(R.id.tv_delayed_by_days);
            holder.tv_work_productivity = convertView.findViewById(R.id.tv_work_productivity);
            holder.tv_current_productivity = convertView.findViewById(R.id.tv_current_productivity);
            holder.tv_req_productivity = convertView.findViewById(R.id.tv_req_productivity);
            holder.tv_expected_date = convertView.findViewById(R.id.tv_expected_date);
            holder.tv_predictive_date = convertView.findViewById(R.id.tv_predictive_date);
            holder.tv_executed = convertView.findViewById(R.id.tv_executed);
            holder.fileNumber_tv = convertView.findViewById(R.id.fileNumber_tv);
            holder.zone_tv = convertView.findViewById(R.id.zone_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tv_sr_no.setText("" + (position + 1));
        holder.tv_winCode.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, workEntity.getWinCode()));
        holder.zone_tv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, workEntity.getUlbName()));
        holder.tv_category.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, workEntity.getMainCategory()));
        holder.tv_ecv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, Utils.getAmount(workEntity.getEstimatedContractValue())));
        holder.tv_executed.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, Utils.getAmount(workEntity.getTotalExecutedAmount())));
        holder.tv_contract_period.setText(MessageFormat.format("{0} Days", workEntity.getContractPeriod()));
        if (workEntity.getRemainingDays() < 0) {
            holder.tv_delayed_by_days.setTextColor(context.getResources().getColor(R.color.red));
            String days = String.valueOf(Math.abs(workEntity.getRemainingDays()));
            holder.tv_remaining_days.setText("-");
            holder.tv_delayed_by_days.setText(MessageFormat.format("{0} Days", days));
        } else {
            holder.tv_remaining_days.setTextColor(context.getResources().getColor(R.color.green_light_background));
            holder.tv_remaining_days.setText(MessageFormat.format("{0} Days", workEntity.getRemainingDays()));
            holder.tv_delayed_by_days.setText("-");
        }

        String progressPrecentage = String.format("%.2f", workEntity.getTotalProgressPercentage());
        String reqProductivePrecentage = "";
        if (workEntity.getRequiredProductivtyPercentagePerDay() < 0) {
            reqProductivePrecentage = String.format("%.2f", Math.abs(workEntity.getRequiredProductivtyPercentagePerDay()));
            holder.tv_req_productivity.setText(MessageFormat.format("{0} % Excess", reqProductivePrecentage));
        } else {
            reqProductivePrecentage = String.format("%.2f", workEntity.getRequiredProductivtyPercentagePerDay());
            holder.tv_req_productivity.setText(MessageFormat.format("{0} %", reqProductivePrecentage));
        }
        String currentProductivePrecentage = String.format("%.2f", workEntity.getCurrentProductivtyPercentagePerDay());
        holder.tv_work_productivity.setText(MessageFormat.format("{0} % ", progressPrecentage));
        holder.tv_current_productivity.setText(MessageFormat.format("{0} %", currentProductivePrecentage));
        holder.tv_expected_date.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, DateAndTimeUtils.getTotalDateFormatted(workEntity.getEndDate())));
        if (workEntity.getPredictedDate() == 0) {
            holder.tv_predictive_date.setText("-");
        } else {
            holder.tv_predictive_date.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, DateAndTimeUtils.getTotalDateFormatted(workEntity.getPredictedDate())));
        }

        holder.tv_winCode.setTextColor(context.getResources().getColor(R.color.blue_button));
        holder.tv_winCode.setOnClickListener(view -> Utils.showContentDialog(context, workEntity.getWorkName()));
        holder.ll_row.startAnimation(scaleUp);
        holder.ll_row.setOnClickListener(view -> {
            Fragment fragment = new PredictedWorkAnalytics();
            Bundle bundle1 = new Bundle();
            bundle1.putString("work_name", workEntity.getWorkName());
            bundle1.putString("win_code", workEntity.getWinCode());
            fragment.setArguments(bundle1);
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack(fragment.getClass().getName());
            fragment.setArguments(bundle1);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        });
        if (Utils.isEnabled(context, Utils.MODULES.FN)) {
            if (workEntity.getFileNumber() != null) {
                holder.fileNumber_tv.setText(workEntity.getFileNumber());
            } else {
                holder.fileNumber_tv.setText(" - ");

            }
            holder.fileNumber_tv.setVisibility(View.VISIBLE);

        } else {
            holder.fileNumber_tv.setVisibility(View.GONE);

        }

        return convertView;
    }

    static class ViewHolder {
        private TextView tv_sr_no, fileNumber_tv, tv_winCode, tv_category, tv_ecv, tv_contract_period,
                tv_remaining_days, tv_delayed_by_days, tv_work_productivity, tv_current_productivity,
                tv_req_productivity, tv_expected_date, tv_predictive_date, tv_executed,zone_tv;

        private LinearLayout ll_row;
    }

}
