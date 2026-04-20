package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SpillOverAnalysisListEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;


/**
 * Created by parvez on 10/01/2020.
 */
public class SpillOverAnalysisListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<SpillOverAnalysisListEntity> lineEstimatesList;
    private final int type;

    public SpillOverAnalysisListAdapter(Context context, List<SpillOverAnalysisListEntity> lineEstimatesList, int type) {
        inflater = LayoutInflater.from(context);
        this.lineEstimatesList = lineEstimatesList;
        this.context = context;
        this.type = type;
    }

    @Override
    public int getCount() {
        return lineEstimatesList.size();
    }

    @Override
    public Object getItem(int position) {
        return lineEstimatesList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        SpillOverAnalysisListEntity spillOverAnalysisEntity = (SpillOverAnalysisListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.spill_over_analysis_list_item, parent, false);
            holder = new ViewHolder();
            holder.name_value = convertView.findViewById(R.id.name_value);
            holder.Expenditure_booked_Previous_spill = convertView.findViewById(R.id.Expenditure_booked_Previous_spill);
            holder.spillover_for_the_current_financial_year = convertView.findViewById(R.id.spillover_for_the_current_financial_year);
            holder.Expenditure_booked_Current_spill = convertView.findViewById(R.id.Expenditure_booked_Current_spill);
            holder.estimate_amount_spill = convertView.findViewById(R.id.estimate_amount_spill);
            holder.serial_no_tv = convertView.findViewById(R.id.serial_no_tv);
            holder.AmountPendingAtPAO = convertView.findViewById(R.id.AmountPendingAtPAO);
            holder.totalExpenditure = convertView.findViewById(R.id.totalExpenditure);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }


        holder.serial_no_tv.setText((position+1)+"");

        if (type == 1) {
            holder.name_value.setText(spillOverAnalysisEntity.getName());

        } else {
            holder.name_value.setText(spillOverAnalysisEntity.getClientName());

        }
        holder.estimate_amount_spill.setText(Utils.getAmount(spillOverAnalysisEntity.getEstimatedContractValue()));
        holder.Expenditure_booked_Previous_spill.setText(Utils.getAmount(spillOverAnalysisEntity.getPreviousFinancialYearPaidAmount()));
        holder.spillover_for_the_current_financial_year.setText(Utils.getAmount((spillOverAnalysisEntity.getEstimatedContractValue()
        -spillOverAnalysisEntity.getPreviousFinancialYearPaidAmount())));
        holder.Expenditure_booked_Current_spill.setText(Utils.getAmount(spillOverAnalysisEntity.getCurrentFinancialYearPaidAmount()));
        holder.totalExpenditure.setText(Utils.getAmount(spillOverAnalysisEntity.getPreviousFinancialYearPaidAmount()+spillOverAnalysisEntity.getCurrentFinancialYearPaidAmount()));

        if (Utils.isEnabled(context, Utils.MODULES.BILL_TYPE)){
            holder.AmountPendingAtPAO.setVisibility(View.VISIBLE);
            holder.AmountPendingAtPAO.setText(Utils.getAmount(spillOverAnalysisEntity.getPaoPendingAmount()));
        }else {
            holder.AmountPendingAtPAO.setVisibility(View.GONE);
        }
        Utils.changeLableName(context, (ViewGroup) convertView);

        return convertView;
    }

    static class ViewHolder {
        private TextView name_value;
        private TextView estimate_amount_spill;
        private TextView Expenditure_booked_Previous_spill;
        private TextView spillover_for_the_current_financial_year;
        private TextView Expenditure_booked_Current_spill;
        private TextView serial_no_tv;
        private TextView AmountPendingAtPAO;
        private TextView totalExpenditure;

    }


}
