package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.fragments.FinancialAnalyticsTabParent;
import com.leadwinner.gpms_upsida.fragments.FragmentWorksTabParent;
import com.leadwinner.gpms_upsida.fragments.SuperAdminDashboardFragment;
import com.leadwinner.gpms_upsida.fragments.ULBAnalyticsTabParent;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by office999 on 6/04/2016.
 */
public class ULBsListAdapter extends BaseAdapter implements OnClickListener {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<ULBEntity> ulbsList;

    public ULBsListAdapter(Context context, List<ULBEntity> ulbsList) {
        inflater = LayoutInflater.from(context);
        this.ulbsList = ulbsList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return ulbsList.size();
    }

    @Override
    public Object getItem(int position) {
        return ulbsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ULBEntity ulbEntity = (ULBEntity) getItem(position);

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.ulbs_list_item, null);
            holder = new ViewHolder();
            holder.ulbName_tv = (TextView) convertView.findViewById(R.id.ulb_name_tv);
            holder.district_tv = (TextView) convertView.findViewById(R.id.district_tv);
            holder.noOfWorks_tv = (TextView) convertView.findViewById(R.id.no_of_works_tv);
            holder.analytics_tv = (TextView) convertView.findViewById(R.id.analytics_tv);
            holder.superadmin_analytics_tv = (TextView) convertView.findViewById(R.id.superadmin_analytics_tv);
            holder.works_tv = (TextView) convertView.findViewById(R.id.works_tv);
            holder.finance_tv = (TextView) convertView.findViewById(R.id.finance_tv);
            holder.cardView = (CardView) convertView.findViewById(R.id.card_view);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
       /* finance_tv
                analytics_tv*/
        if (Utils.isAdmin(context) || Utils.isSuperAdmin(context)) {
            holder.analytics_tv.setVisibility(View.VISIBLE);
            holder.finance_tv.setVisibility(View.VISIBLE);
        } else {
            holder.analytics_tv.setVisibility(View.INVISIBLE);
            holder.finance_tv.setVisibility(View.INVISIBLE);
            holder.works_tv.setTextColor(context.getResources().getColor(R.color.white));
            holder.cardView.setTag(position);
            holder.cardView.setOnClickListener(this);
        }
        holder.works_tv.setTextColor(context.getResources().getColor(R.color.white));

        holder.district_tv.setVisibility(View.GONE);

        holder.ulbName_tv.setText(ulbEntity.getUlbName() + "");
        //  holder.district_tv.setText(ulbEntity.getDistrictName());
        holder.noOfWorks_tv.setText("" + ulbEntity.getTotalWorks());

        holder.superadmin_analytics_tv.setTag(position);
        holder.works_tv.setTag(position);
        holder.analytics_tv.setTag(position);
        holder.finance_tv.setTag(position);

        holder.superadmin_analytics_tv.setOnClickListener(this);
        holder.works_tv.setOnClickListener(this);
        holder.analytics_tv.setOnClickListener(this);
        holder.finance_tv.setOnClickListener(this);

        return convertView;
    }

    static class ViewHolder {
        private TextView ulbName_tv, district_tv, noOfWorks_tv, analytics_tv, works_tv, finance_tv,superadmin_analytics_tv;
        private CardView cardView;
    }

    @Override
    public void onClick(View v) {
        ULBEntity entity = ulbsList.get((Integer) v.getTag());
        String ulbId = entity.getUlbCode();
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("ulb_id", ulbId);
        bundle.putString("circle_name", entity.getUlbName());
        switch (v.getId()) {
            case R.id.superadmin_analytics_tv:
                fragment = new SuperAdminDashboardFragment();
                break;
            case R.id.card_view:
                fragment = new FragmentWorksTabParent();
                break;

            case R.id.works_tv:
                fragment = new FragmentWorksTabParent();
                break;

            case R.id.analytics_tv:
                // fragment = new ULBAnalyticsFragment();
                fragment = new ULBAnalyticsTabParent();
                break;
            case R.id.finance_tv:
                fragment = new FinancialAnalyticsTabParent();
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
