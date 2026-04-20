package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeWorkStatusAnalyticsEntity;
import com.leadwinner.gpms_upsida.fragments.EmployeeAnalyticsTabParent;

import java.util.List;

/**
 * Created by Lopamudra on 21/01/2017.
 */
public class ULBAnalyticsEmployeeInfoListAdapter extends BaseAdapter implements View.OnClickListener {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<EmployeeWorkStatusAnalyticsEntity> employeeInfoList;

    private final String ulbId;

    public ULBAnalyticsEmployeeInfoListAdapter(Context context, List<EmployeeWorkStatusAnalyticsEntity> employeeInfoList, String ulbId) {
        inflater = LayoutInflater.from(context);
        this.employeeInfoList = employeeInfoList;
        this.context = context;
        this.ulbId = ulbId;
    }

    @Override
    public int getCount() {
        return employeeInfoList.size();
    }

    @Override
    public Object getItem(int position) {
        return employeeInfoList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        EmployeeWorkStatusAnalyticsEntity employeeInfoEntity = (EmployeeWorkStatusAnalyticsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.ulb_analytics_employee_info_list_item, null);
            holder = new ViewHolder();
            holder.employee_tv = (TextView) convertView.findViewById(R.id.employee_tv);
            holder.total_tv = (TextView) convertView.findViewById(R.id.total_tv);
            holder.estimations_tv = (TextView) convertView.findViewById(R.id.estimations_tv);
            holder.detailedEstimations_tv = (TextView) convertView.findViewById(R.id.detailed_estimations_tv);
            holder.procurements_tv = (TextView) convertView.findViewById(R.id.procurements_tv);
            holder.workOrders_tv = (TextView) convertView.findViewById(R.id.work_orders_tv);
            holder.toBeStarted_tv = (TextView) convertView.findViewById(R.id.to_be_started_tv);
            holder.initialized_tv = (TextView) convertView.findViewById(R.id.initialized_tv);
            holder.inProgress_tv = (TextView) convertView.findViewById(R.id.in_progress_tv);
            holder.completed_tv = (TextView) convertView.findViewById(R.id.completed_tv);
            holder.onHold_tv = (TextView) convertView.findViewById(R.id.on_hold_tv);
            holder.workStatus_hsv = (HorizontalScrollView) convertView.findViewById(R.id.work_status_hsv);
            holder.child_ll = (LinearLayout) convertView.findViewById(R.id.child_ll);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.employee_tv.setText(employeeInfoEntity.getDesignationName()
                + " (" + employeeInfoEntity.getEmployeeName() + ")");
        holder.total_tv.setText(employeeInfoEntity.getEstimationsCount()
                + employeeInfoEntity.getDetailedEstimationsCount()
                + employeeInfoEntity.getProcurementsCount()
                + employeeInfoEntity.getNotStarted()
                + employeeInfoEntity.getInitalized()
                + employeeInfoEntity.getInProgress()
                + employeeInfoEntity.getCompleted()
                + employeeInfoEntity.getOnHold()
                + "");
        holder.estimations_tv.setText("" + employeeInfoEntity.getEstimationsCount());
        holder.detailedEstimations_tv.setText("" + employeeInfoEntity.getDetailedEstimationsCount());
        holder.procurements_tv.setText("" + employeeInfoEntity.getProcurementsCount());
        holder.workOrders_tv.setText(employeeInfoEntity.getNotStarted() + employeeInfoEntity.getInitalized()
                + employeeInfoEntity.getInProgress() + employeeInfoEntity.getCompleted()
                + employeeInfoEntity.getOnHold() + "");
        holder.toBeStarted_tv.setText("" + employeeInfoEntity.getNotStarted());
        holder.initialized_tv.setText("" + employeeInfoEntity.getInitalized());
        holder.inProgress_tv.setText("" + employeeInfoEntity.getInProgress());
        holder.completed_tv.setText("" + employeeInfoEntity.getCompleted());
        holder.onHold_tv.setText("" + employeeInfoEntity.getOnHold());

        holder.workStatus_hsv.setTag(position);
        holder.employee_tv.setTag(position);
        holder.child_ll.setTag(position);

        holder.workStatus_hsv.setOnClickListener(this);
        holder.employee_tv.setOnClickListener(this);
        holder.child_ll.setOnClickListener(this);

        return convertView;
    }

    static class ViewHolder {
        private TextView employee_tv, total_tv, estimations_tv, detailedEstimations_tv,
                procurements_tv, workOrders_tv, toBeStarted_tv, initialized_tv, inProgress_tv,
                onHold_tv, completed_tv;
        private HorizontalScrollView workStatus_hsv;
        private LinearLayout child_ll;
    }

    @Override
    public void onClick(View v) {
        EmployeeWorkStatusAnalyticsEntity entity = employeeInfoList.get((int) v.getTag());
        Log.w("EmpInfoFrag", "" + entity);
        if (entity != null && entity.getEmployeeId() != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("employee_info", entity);
            bundle.putString("ulb_id", ulbId);
            Fragment fragment = new EmployeeAnalyticsTabParent();
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = (((FragmentActivity) context).getSupportFragmentManager()).beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        }
    }
}
