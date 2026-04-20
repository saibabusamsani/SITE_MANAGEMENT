package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.fragments.FragmentAnalyticsTabParent;
import com.leadwinner.gpms_upsida.fragments.SnapshotFragment;
import com.leadwinner.gpms_upsida.fragments.WorkDetailsGridFragment;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class WorksListSuperAdminAdapter extends BaseAdapter implements View.OnClickListener {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<WorkEntity> worksList;

    public WorksListSuperAdminAdapter(Context context, List<WorkEntity> worksList) {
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
        WorkEntity workEntity = (WorkEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.super_admin_works_list_item, null);
            holder = new ViewHolder();
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.win_tv = (TextView) convertView.findViewById(R.id.win_tv);
            holder.mainCategory_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
            holder.watchlist_iv = (ImageView) convertView.findViewById(R.id.watchlist_iv);
            holder.snapshot_tv = (TextView) convertView.findViewById(R.id.snapshot_tv);
            holder.works_tv = (TextView) convertView.findViewById(R.id.works_tv);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.progress_tv = (TextView) convertView.findViewById(R.id.progress_tv);
            holder.analytics_tv = (TextView) convertView.findViewById(R.id.analytics_tv);
            holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.retender_significance_icon_tv = (TextView) convertView.findViewById(R.id.retender_significance_icon_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

       try
       {
           holder.workName_tv.setText(workEntity.getSubject());
        holder.win_tv.setText(":  "+workEntity.getWinCode());
       if (workEntity.getWorkType()!=null)
       {
           holder.mainCategory_tv.setText(":  "+workEntity.getWorkType().toString().replace(" ", "").replace("[","").replace("]",""));
       }else
       {
           holder.mainCategory_tv.setText("-");
       }
        holder.status_tv.setText(":  "+workEntity.getModeOfAllotment());
        holder.watchlist_iv.setVisibility(View.GONE);
        holder.retender_significance_icon_tv.setVisibility(View.GONE);
        holder.ward_tv.setText(":  "+workEntity.getScheme());
        holder.progress_tv.setText(":  "+Utils.getAmount(workEntity.getEstimatedContractValue()));

        holder.workName_tv.setTag(position);
        holder.watchlist_iv.setTag(position);
        //    holder.mbookHistory_iv.setTag(position);
        holder.snapshot_tv.setTag(position);
        holder.works_tv.setTag(position);
        holder.analytics_tv.setTag(position);

        holder.workName_tv.setOnClickListener(this);
        holder.watchlist_iv.setOnClickListener(this);
        //    holder.mbookHistory_iv.setOnClickListener(this);
        holder.snapshot_tv.setOnClickListener(this);
        holder.works_tv.setOnClickListener(this);
        holder.analytics_tv.setOnClickListener(this);

       }catch (Exception e)
       {
           Log.e(Utils.EXCEPTION,e.toString());
       }

        Utils.changeLableName(context,(ViewGroup)convertView);

        return convertView;
    }

    static class ViewHolder {
        private TextView workName_tv, snapshot_tv, works_tv, win_tv, mainCategory_tv,
                status_tv, progress_tv, analytics_tv, ward_tv;
        private ImageView watchlist_iv;
        private TextView retender_significance_icon_tv;

    }

    @Override
    public void onClick(final View v) {
        final WorkEntity entity = worksList.get((Integer) v.getTag());
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("win_code", entity.getWinCode());
        bundle.putString("work_name", entity.getSubject());

        if (entity.isRetenderedWork()) {
            bundle.putBoolean("is_active_work", entity.isLatestRetenderedWork());
        } else {
            bundle.putBoolean("is_active_work", true);
        }
        switch (v.getId()) {
            case R.id.watchlist_iv:
                break;
            case R.id.snapshot_tv:
                fragment = new SnapshotFragment();
                break;

            case R.id.works_tv:
                fragment = new WorkDetailsGridFragment();
                break;

            case R.id.analytics_tv:
                fragment = new FragmentAnalyticsTabParent();
                break;

            case R.id.work_name_tv:
                Utils.showContentDialog(context, entity.getSubject());
                break;
        }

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


}
