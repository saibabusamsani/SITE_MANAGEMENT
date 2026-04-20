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
import com.leadwinner.gpms_upsida.dao.entity.TopTenDelayedWorksEntity;
import com.leadwinner.gpms_upsida.fragments.FragmentAnalyticsTabParent;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;

import java.text.MessageFormat;
import java.util.Date;
import java.util.List;

/**
 * Created by Lopamudra on 18/04/2018.
 */

public class TopTenDelayedWorksListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<TopTenDelayedWorksEntity> worksList;

    public TopTenDelayedWorksListAdapter(Context context, List<TopTenDelayedWorksEntity> worksList) {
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
        final TopTenDelayedWorksEntity workEntity = (TopTenDelayedWorksEntity) getItem(position);
        final ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.top_ten_delayed_works_list_item, null);
            holder = new ViewHolder();
            holder.ll_row = (LinearLayout) convertView.findViewById(R.id.ll_row);
            holder.tv_sr_no = (TextView) convertView.findViewById(R.id.tv_sr_no1);
            holder.tv_winCode = (TextView) convertView.findViewById(R.id.tv_winCode);
            holder.tv_workname=(TextView) convertView.findViewById(R.id.tv_work_name);
            holder.tv_delayReason=(TextView) convertView.findViewById(R.id.tv_delayReason);
            holder.tv_physical_status=(TextView) convertView.findViewById(R.id.tv_physical_status);
            holder.tv_startDate=(TextView) convertView.findViewById(R.id.tv_startDate);
            holder.tv_endDate=(TextView) convertView.findViewById(R.id.tv_endDate);
            holder.tv_delayed_days=(TextView) convertView.findViewById(R.id.tv_delayed_days);
            holder.tv_status=(TextView) convertView.findViewById(R.id.tv_status);
            holder.tv_work_percentage=(TextView) convertView.findViewById(R.id.tv_work_percentage);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tv_sr_no.setText(new StringBuilder().append("").append(position + 1).toString());
        holder.tv_winCode.setText(MessageFormat.format("{0}", workEntity.getWinCode()));
        holder.tv_winCode.setTextColor(context.getResources().getColor(R.color.blue_button));
        holder.tv_workname.setText(workEntity.getWorkName());
        holder.tv_startDate.setText(MessageFormat.format("{0}", DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(workEntity.getStartDate()))));
        holder.tv_endDate.setText(MessageFormat.format("{0}", DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(workEntity.getEndDate()))));
        holder.tv_delayed_days.setText(MessageFormat.format("{0}", workEntity.getDaysDelay()));
        holder.tv_status.setText(MessageFormat.format("{0}", workEntity.getStatus()));
        holder.tv_work_percentage.setText(MessageFormat.format("{0} %", workEntity.getWorkPercentage()));
       if (workEntity.getPhysicalStatus() != null){
           holder.tv_physical_status.setText(MessageFormat.format("{0}", workEntity.getPhysicalStatus()));
       }else {
           holder.tv_physical_status.setText(" - ");
       }

      if (workEntity.getDprDelayReasons()!=null){
          holder.tv_delayReason.setText(MessageFormat.format("{0}", workEntity.getDprDelayReasons()));
      }else {
          holder.tv_delayReason.setText(" - ");
      }


       /* holder.tv_winCode.setTextColor(context.getResources().getColor(R.color.blue_button));
        holder.tv_winCode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utils.showContentDialog(context, workEntity.getWorkName());

            }
        });*/
        /*if ( ( position % 2 ) == 0 ) {
            holder.ll_row.setBackgroundColor(context.getResources().getColor(R.color.cardview_dark_background));
        } */

       /* holder.ll_row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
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
            }
        });
*/
       holder.tv_winCode.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Fragment fragment = new FragmentAnalyticsTabParent();
               Bundle bundle=new Bundle();
               bundle.putString("work_name",workEntity.getWorkName());
               bundle.putString("win_code",workEntity.getWinCode());
               fragment.setArguments(bundle);
               FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
               FragmentTransaction transaction = manager.beginTransaction();
               transaction.addToBackStack(fragment.getClass().getName());
               transaction.replace(R.id.container, fragment);
               transaction.commit();
           }
       });
        return convertView;
    }

    static class ViewHolder {
        private TextView tv_sr_no, tv_winCode,tv_workname,tv_startDate,
                tv_endDate,tv_delayReason,tv_physical_status, tv_delayed_days,tv_status,tv_work_percentage;

        private LinearLayout ll_row;
    }

}
