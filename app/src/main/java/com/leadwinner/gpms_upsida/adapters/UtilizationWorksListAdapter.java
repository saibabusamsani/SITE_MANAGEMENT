package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.UtilizationWorksListEntity;
import com.leadwinner.gpms_upsida.fragments.UtilizationBillListFragment;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

public class UtilizationWorksListAdapter extends BaseAdapter {

    private final LayoutInflater layoutInflater;
    private final Context context;
    private final List<UtilizationWorksListEntity> utilizationWorksListEntities;

    public UtilizationWorksListAdapter(Context context, List<UtilizationWorksListEntity> utilizationWorksListEntities) {
        this.layoutInflater = LayoutInflater.from(context);
        this.context = context;
        this.utilizationWorksListEntities = utilizationWorksListEntities;
    }

    @Override
    public int getCount() {
        return utilizationWorksListEntities.size();
    }

    @Override
    public Object getItem(int position) {
        return utilizationWorksListEntities.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        UtilizationWorksListEntity utilizationWorksListEntity = (UtilizationWorksListEntity) getItem(position);
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.utilization_works_list, parent, false);
            viewHolder = new ViewHolder();
            viewHolder.tv_sr_no = convertView.findViewById(R.id.tv_sr_no);
            viewHolder.wincode = convertView.findViewById(R.id.wincode);
            viewHolder.work_name = convertView.findViewById(R.id.work_name);
            viewHolder.estimated_conctract_value = convertView.findViewById(R.id.estimated_conctract_value);
            viewHolder.estimated_amount = convertView.findViewById(R.id.estimated_amount);
            viewHolder.total_bills_paid = convertView.findViewById(R.id.total_bills_paid);
            viewHolder.no_of_bills = convertView.findViewById(R.id.no_of_bills);
            viewHolder.division_ulb = convertView.findViewById(R.id.division_ulb);
            viewHolder.agreement_amount = convertView.findViewById(R.id.agreement_amount);
            viewHolder.bill_inclusive_tax_tv = convertView.findViewById(R.id.bill_inclusive_tax_tv);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
       if (position==utilizationWorksListEntities.size()-1) {

           viewHolder.tv_sr_no.setText("");
           viewHolder.wincode.setText("");
           viewHolder.work_name.setText(utilizationWorksListEntity.getWorkName());
           viewHolder.estimated_conctract_value.setText(Utils.getAmount(utilizationWorksListEntity.getTotEstimatedContractValue()));
           viewHolder.estimated_amount.setText(Utils.getAmount(utilizationWorksListEntity.getTotEstimatedAmount()));
           viewHolder.total_bills_paid.setText(Utils.getAmount(utilizationWorksListEntity.getTotPaidAmount()));
           viewHolder.no_of_bills.setText(MessageFormat.format("{0}", utilizationWorksListEntity.getTotNumberOfBills()));
           viewHolder.agreement_amount.setText(Utils.getAmount(utilizationWorksListEntity.getAgreementAmounttotal()));
           viewHolder.bill_inclusive_tax_tv.setText(Utils.getAmount(utilizationWorksListEntity.getBillInclusiveTaxTotal()));

           viewHolder.no_of_bills.setTextColor(context.getResources().getColor(R.color.yellow_button));
           viewHolder.no_of_bills.setTypeface(Typeface.DEFAULT_BOLD);
           viewHolder.work_name.setTextColor(context.getResources().getColor(R.color.yellow_button));
           viewHolder.work_name.setTypeface(Typeface.DEFAULT_BOLD);
           viewHolder.estimated_conctract_value.setTextColor(context.getResources().getColor(R.color.yellow_button));
           viewHolder.estimated_conctract_value.setTypeface(Typeface.DEFAULT_BOLD);
           viewHolder.estimated_amount.setTextColor(context.getResources().getColor(R.color.yellow_button));
           viewHolder.estimated_amount.setTypeface(Typeface.DEFAULT_BOLD);
           viewHolder.total_bills_paid.setTextColor(context.getResources().getColor(R.color.yellow_button));
           viewHolder.total_bills_paid.setTypeface(Typeface.DEFAULT_BOLD);
           viewHolder.agreement_amount.setTextColor(context.getResources().getColor(R.color.yellow_button));
           viewHolder.agreement_amount.setTypeface(Typeface.DEFAULT_BOLD);
          viewHolder.bill_inclusive_tax_tv.setTextColor(context.getResources().getColor(R.color.yellow_button));
           viewHolder.bill_inclusive_tax_tv.setTypeface(Typeface.DEFAULT_BOLD);
           viewHolder.division_ulb.setText("");


       }else {
           viewHolder.tv_sr_no.setText(MessageFormat.format("{0}", position + 1));
           viewHolder.wincode.setText(utilizationWorksListEntity.getWinCode());
           viewHolder.work_name.setText(utilizationWorksListEntity.getWorkName());
           viewHolder.estimated_conctract_value.setText(Utils.getAmount(utilizationWorksListEntity.getEstimatedContractValue()));
           viewHolder.estimated_amount.setText(Utils.getAmount(utilizationWorksListEntity.getEstimatedAmount()));
           viewHolder.total_bills_paid.setText(Utils.getAmount(utilizationWorksListEntity.getPaidAmount()));
           viewHolder.no_of_bills.setText(MessageFormat.format("{0}", utilizationWorksListEntity.getNumberOfBills()));
           viewHolder.agreement_amount.setText(Utils.getAmount(utilizationWorksListEntity.getAgreementAmount()));

           viewHolder.no_of_bills.setTextColor(context.getResources().getColor(R.color.blue_button));
           viewHolder.no_of_bills.setTypeface(null);
           viewHolder.work_name.setTextColor(context.getResources().getColor(R.color.white));
           viewHolder.work_name.setTypeface(null);
           viewHolder.estimated_conctract_value.setTextColor(context.getResources().getColor(R.color.white));
           viewHolder.estimated_conctract_value.setTypeface(null);
           viewHolder.estimated_amount.setTextColor(context.getResources().getColor(R.color.white));
           viewHolder.estimated_amount.setTypeface(null);
           viewHolder.total_bills_paid.setTextColor(context.getResources().getColor(R.color.white));
           viewHolder.bill_inclusive_tax_tv.setTextColor(context.getResources().getColor(R.color.white));
           viewHolder.total_bills_paid.setTypeface(null);
           viewHolder.bill_inclusive_tax_tv.setTypeface(null);
           viewHolder.agreement_amount.setTypeface(null);
           viewHolder.division_ulb.setText(utilizationWorksListEntity.getUlbName());
           viewHolder.bill_inclusive_tax_tv.setText(Utils.getAmount(utilizationWorksListEntity.getBillAmntIncTax()));
       }


        viewHolder.no_of_bills.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (position!=utilizationWorksListEntities.size()-1) {

                    Fragment fragment = new UtilizationBillListFragment();
                    Bundle bundle= new Bundle();
                    bundle.putString("winCode",utilizationWorksListEntities.get(position).getWinCode());
                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    String backStackName = fragment.getClass().getName();
                    fragment.setArguments(bundle);
                    transaction.addToBackStack(backStackName);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();
            }else {

                }
            }
        });
        return convertView;
    }



    static class ViewHolder {
        private TextView tv_sr_no;
        private TextView wincode;
        private TextView work_name;
        private TextView estimated_conctract_value;
        private TextView estimated_amount;
        private TextView total_bills_paid;
        private TextView no_of_bills;
        private TextView division_ulb;
        private TextView agreement_amount;


        private TextView bill_inclusive_tax_tv;

    }


}


