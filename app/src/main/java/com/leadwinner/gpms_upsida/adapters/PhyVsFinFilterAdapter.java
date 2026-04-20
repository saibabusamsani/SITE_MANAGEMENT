package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;

import java.util.List;

/**
 * Created by Lopamudra on 18/04/2018.
 */

public class PhyVsFinFilterAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ULBEntity> worksList;

    public PhyVsFinFilterAdapter(Context context, List<ULBEntity> worksList) {
        inflater = LayoutInflater.from(context);
        this.worksList = worksList;
        this.context = context;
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
        final ULBEntity workEntity = (ULBEntity) getItem(position);
        final ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.phy_vs_finance_filter_items, null);
            holder = new ViewHolder();
            holder.ll_row = (LinearLayout) convertView.findViewById(R.id.ll_row);
            holder.tv_sr_no = (TextView) convertView.findViewById(R.id.tv_sr_no1);
            holder.tv_workname=(TextView) convertView.findViewById(R.id.tv_work_name_fil);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tv_workname.setText(workEntity.getUlbName());




       /* holder.tv_winCode.setTextColor(context.getResources().getColor(R.color.blue_button));
        holder.tv_winCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utils.showContentDialog(context, workEntity.getWorkName());

            }
        });*/
//        if ( ( position % 2 ) == 0 ) {
//            holder.ll_row.setBackgroundColor(context.getResources().getColor(R.color.red_light));
//        }

//        holder.ll_row.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Fragment fragment = new PredictedWorkAnalytics();
//                Bundle bundle1 = new Bundle();
//                bundle1.putString("work_name", workEntity.getWorkName());
//                bundle1.putString("win_code", workEntity.getWinCode());
//                fragment.setArguments(bundle1);
//                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
//                FragmentTransaction transaction = manager.beginTransaction();
//                transaction.addToBackStack(fragment.getClass().getName());
//                fragment.setArguments(bundle1);
//                transaction.replace(R.id.container, fragment);
//                transaction.commit();
//            }
//        });


        return convertView;
    }

    static class ViewHolder {
        private TextView tv_workname,tv_sr_no;

        private LinearLayout ll_row;
    }

}