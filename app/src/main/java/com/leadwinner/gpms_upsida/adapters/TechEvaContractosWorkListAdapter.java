package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class TechEvaContractosWorkListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ProcurementListEntity> procurementsList;
    private final List<ProcurementListEntity> allProcutrmentList;

    public TechEvaContractosWorkListAdapter(Context context, List<ProcurementListEntity> procurementList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.procurementsList = procurementList;
        allProcutrmentList = new ArrayList<>(procurementList.size());
        allProcutrmentList.addAll(procurementList);
        this.context = context;

    }

    @Override
    public int getCount() {
        return procurementsList.size();
    }

    @Override
    public Object getItem(int position) {
        return procurementsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final ProcurementListEntity ContractorListEntity = (ProcurementListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.tech_eve_contractor_list_item, null);
            holder = new ViewHolder();
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.mainCategory_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.estimate_amount_tv = (TextView) convertView.findViewById(R.id.estimate_amount_tv);
            holder.ecv_value_tv = (TextView) convertView.findViewById(R.id.ecv_value_tv);
            holder.tender_percentage_tv = (TextView) convertView.findViewById(R.id.tender_percentage_tv);
            holder.status_tv=(TextView)convertView.findViewById(R.id.status_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.workName_tv.setTag(position);
        holder.workName_tv.setText(ContractorListEntity.getWorkName());
        holder.mainCategory_tv.setText(ContractorListEntity.getMainCategory());
        holder.winCode_tv.setText(ContractorListEntity.getWinCode());
        holder.estimate_amount_tv.setText("");
        holder.ecv_value_tv.setText("");
        holder.tender_percentage_tv.setText("");
        holder.status_tv.setText("");

        try {
            holder.winCode_tv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = Integer.parseInt(v.getTag().toString());
                    Utils.showContentDialog(context, procurementsList.get(position).getWorkName());
                }
            });
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

        return convertView;
    }

    static class ViewHolder {
        private TextView mainCategory_tv;
        private TextView winCode_tv;
        private TextView workName_tv;
        private TextView estimate_amount_tv;
        private TextView ecv_value_tv, tender_percentage_tv;
        private TextView status_tv;
    }

}
