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
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SASchemesEntity;
import com.leadwinner.gpms_upsida.fragments.SASchemeswiseWorksFragment;
import com.leadwinner.gpms_upsida.utils.Utils;


import java.util.List;

public class SchemesAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<SASchemesEntity> schemesEntityList;

    public SchemesAdapter(Context context, List<SASchemesEntity> schemesEntityList) {
        inflater = LayoutInflater.from(context);
        this.schemesEntityList = schemesEntityList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return schemesEntityList.size();
    }

    @Override
    public Object getItem(int position) {
        return schemesEntityList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final SASchemesEntity schemesEntity = (SASchemesEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.sa_schemes_item_view, null);
            holder = new ViewHolder();
            holder.ll_row = (LinearLayout) convertView.findViewById(R.id.ll_row);
            holder.tv_scheme_name = (TextView) convertView.findViewById(R.id.tv_scheme_name);
            holder.tv_scheme_code = (TextView) convertView.findViewById(R.id.tv_scheme_code);
            holder.tv_no_of_work = (TextView) convertView.findViewById(R.id.tv_no_of_work);
            holder.tv_estimate_amount = (TextView) convertView.findViewById(R.id.tv_estimate_amount);
            holder.tv_expenditure_amount = (TextView) convertView.findViewById(R.id.tv_expenditure_amount);
            holder.tv_percentage = (TextView) convertView.findViewById(R.id.tv_percentage);
            holder.tv_s_no = (TextView) convertView.findViewById(R.id.s_no_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        if (schemesEntity.getScheme() != null) {
            holder.tv_scheme_name.setText("" + schemesEntity.getScheme());
        }
        holder.tv_no_of_work.setText("" + schemesEntity.getTotalWorks());
        holder.tv_estimate_amount.setText("" + Utils.getAmount(schemesEntity.getTotalEstimatedCost()));
        if (schemesEntity.getSchemeCode() != null) {
           holder.tv_scheme_code.setText("" + schemesEntity.getSchemeCode());
        }
        holder.tv_expenditure_amount.setText("" + Utils.getAmount(schemesEntity.getTotalExpenditureCost()));
        holder.tv_percentage.setText("" + String.format("%.2f",Float.parseFloat(String.valueOf(schemesEntity.getExpenditurePercentage()))) + " %");

        int count = position + 1;
        holder.tv_s_no.setText("" + count);

        holder.ll_row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment = null;
                Bundle bundle = new Bundle();
                bundle.putString("schemeCode", schemesEntity.getSchemeCode());
                bundle.putString("schemeName", schemesEntity.getScheme());

                fragment = new SASchemeswiseWorksFragment();

                if (fragment != null) {
                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    String backStackName = fragment.getClass().getName();
                    transaction.addToBackStack(backStackName);
                    fragment.setArguments(bundle);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();
                }
            }
        });

        return convertView;
    }

    static class ViewHolder {
        TextView tv_scheme_name,tv_scheme_code,tv_no_of_work,tv_estimate_amount,tv_expenditure_amount,tv_percentage,tv_s_no;
        LinearLayout ll_row;
    }

    /*@Override
    public void onClick(View v) {
        SASchemesEntity entity = schemesEntityList.get((Integer) v.getTag());
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("schemeCode", entity.getSchemeCode());
        fragment = new WorksListAdminFragment();

        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }*/


}
