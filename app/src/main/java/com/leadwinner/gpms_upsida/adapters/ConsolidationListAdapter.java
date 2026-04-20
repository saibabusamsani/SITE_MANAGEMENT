package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ConsolidationContractorEntity;
import com.leadwinner.gpms_upsida.fragments.ConsolidationTabParent;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by Lopamudra on 30/03/2018.
 */

public class ConsolidationListAdapter extends BaseAdapter implements View.OnClickListener {
    private LayoutInflater inflater;
    private Context context;
    private List<ConsolidationContractorEntity> list;
    private String workName;


    public ConsolidationListAdapter(Context context, List<ConsolidationContractorEntity> list,String workName) {
        inflater = LayoutInflater.from(context);
        this.list = list;
        this.context = context;
        this.workName=workName;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ConsolidationContractorEntity entity = (ConsolidationContractorEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.fragment_consolidation_list_item, null);
            holder = new ViewHolder();

            holder.tv_contractor_name = (TextView) convertView.findViewById(R.id.contractor_name_tv);
            holder.mobile_number = (TextView) convertView.findViewById(R.id.mobile_number);
            holder.contractor_code_tv = (TextView) convertView.findViewById(R.id.contractor_code_tv);
            holder.ecv_tv = (TextView) convertView.findViewById(R.id.ecv_tv);
            holder.executed_tv = (TextView) convertView.findViewById(R.id.executed_tv);
            holder.progressPercentage_tv = (TextView) convertView.findViewById(R.id.progress_percentage_tv);
            holder.progressBar = (ProgressBar) convertView.findViewById(R.id.progress_bar);
            holder.bill_paid = (TextView) convertView.findViewById(R.id.bill_paid);
            holder.mbook_tv = (TextView) convertView.findViewById(R.id.mbook_tv);
            holder.dpr_tv = (TextView) convertView.findViewById(R.id.dpr_tv);
            holder.qc_inspections_tv = (TextView) convertView.findViewById(R.id.qc_inspections_tv);
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
            holder.parent_rl=(RelativeLayout)convertView.findViewById(R.id.parent_rl);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.wincode_tv.setText(""+entity.getWinCode());
        holder.contractor_code_tv.setText(context.getResources().getString(R.string.code)
                + " : " + entity.getContractorCode());
        holder.tv_contractor_name.setText(""+ entity.getContractorName());
        holder.mobile_number.setText(context.getResources().getString(R.string.mobile_no) + " : "
                + entity.getContractorMobileNumber());

        holder.ecv_tv.setText(context.getResources().getString(R.string.approved_amount) + " : "
                + Utils.getAmount(entity.getTotalApprovedAmount()));
        holder.executed_tv.setText(context.getResources().getString(R.string.executed_amount) + " : "
                + Utils.getAmount(entity.getTotalExecutedAmount()));

        if(entity.getPaidAmount()>0) {
            holder.bill_paid.setText(context.getResources().getString(R.string.bill_paid) + " : "
                    + Utils.getAmount(entity.getPaidAmount()));
        }else  {
            holder.bill_paid.setText(context.getResources().getString(R.string.bill_paid) + " : "
                    + " - ");
        }
        holder.mbook_tv.setText(""+entity.getMbRecordingsCount());
        holder.dpr_tv.setText(""+entity.getDprRecordingsCount());
        holder.qc_inspections_tv.setText(""+entity.getQcInspectionsRecordingsCount());
        //holder.milestones_tv.setText(""+entity.getQcInspectionsRecordingsCount());
        double res = (entity.getTotalExecutedAmount() /entity.getTotalApprovedAmount()) * 100;
        holder.progressBar.setProgress((int) Math.round(res));
        holder.progressPercentage_tv.setText((int) Math.round(res) + "%");
        holder.parent_rl.setTag(position);
        holder.parent_rl.setOnClickListener(this);
        return convertView;
    }

    @Override
    public void onClick(View v) {
        final ConsolidationContractorEntity entity = list.get((Integer) v.getTag());

        Fragment fragment = new ConsolidationTabParent();
        Bundle bundle1 = new Bundle();
        //   bundle1.putString("qcReferenceNumber", entity.getWinCode());
        bundle1.putString("work_name", workName);
        bundle1.putString("win_code", entity.getWinCode());
        fragment.setArguments(bundle1);
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.addToBackStack(fragment.getClass().getName());
        fragment.setArguments(bundle1);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }


    static class ViewHolder {
        private TextView contractor_code_tv, mobile_number, ecv_tv, executed_tv, tv_contractor_name;
        private TextView progressPercentage_tv, bill_paid, mbook_tv, dpr_tv, qc_inspections_tv, wincode_tv;
        private ProgressBar progressBar;
        private RelativeLayout parent_rl;
    }
}