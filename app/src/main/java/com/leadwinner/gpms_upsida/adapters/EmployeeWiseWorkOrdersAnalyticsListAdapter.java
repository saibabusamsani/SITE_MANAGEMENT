package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeWiseWorkOrderAnalyticsEntity;

import java.util.List;

/**
 * Created by Lopamudra on 21/01/2017.
 */
public class EmployeeWiseWorkOrdersAnalyticsListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<EmployeeWiseWorkOrderAnalyticsEntity> workOrdersList;

    public EmployeeWiseWorkOrdersAnalyticsListAdapter(Context context, List<EmployeeWiseWorkOrderAnalyticsEntity> workOrdersList) {
        inflater = LayoutInflater.from(context);
        this.workOrdersList = workOrdersList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return workOrdersList.size();
    }

    @Override
    public Object getItem(int position) {
        return workOrdersList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        EmployeeWiseWorkOrderAnalyticsEntity workOrderEntity = (EmployeeWiseWorkOrderAnalyticsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.employee_wise_work_order_analytics_list_item, null);
            holder = new ViewHolder();
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
           // holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.ecv_tv = (TextView) convertView.findViewById(R.id.ecv_tv);
            holder.estimatedAmount_tv = (TextView) convertView.findViewById(R.id.estimated_amount_tv);
            holder.currentStatus_tv = (TextView) convertView.findViewById(R.id.current_status_tv);
            holder.transferredFrom_tv = (TextView) convertView.findViewById(R.id.transferred_from_tv);
            holder.transferredFrom_ll = (LinearLayout) convertView.findViewById(R.id.tranferred_from_ll);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.wincode_tv.setText(workOrderEntity.getWinCode());
        holder.workName_tv.setText(workOrderEntity.getWorkName());

        /*String district_name = "",mandal_name,village_name="";
        if(workOrderEntity.getDistrictId() != null && workOrderEntity.getVillageId() !=null && workOrderEntity.getMandalId() != null) {
            district_name = DistrictDAO.getDistrictName(workOrderEntity.getDistrictId(), context);
            mandal_name = MandalDAO.getMandalName(workOrderEntity.getMandalId(), context);
            village_name = VillageDAO.getVillageName(workOrderEntity.getVillageId(), context);

            holder.ward_tv.setText(district_name+" (D) - "+mandal_name+" (M) - "+village_name+" (V) ");
        }*/
     /*   if(workOrderEntity.getWorkLocationType() == 1){
            holder.ward_tv.setText(workOrderEntity.getDistrictName()+" (D) - "+workOrderEntity.getMandalName()+" (M) - "+workOrderEntity.getVillageName()+" (V) ");

        }else {
            holder.ward_tv.setText(workOrderEntity.getCapitalCityRegion()+"");
        }*/
        
        // holder.ward_tv.setText(workOrderEntity.getWard());
        holder.ecv_tv.setText(context.getString(R.string.rupee) + " " + workOrderEntity.getEstimatedContractValue());
        holder.estimatedAmount_tv.setText(context.getString(R.string.rupee) + " " + workOrderEntity.getEstimatedAmount());
        holder.currentStatus_tv.setText(workOrderEntity.getWorkOrderStatus());

        if (workOrderEntity.getPreviousEmployeeFirstName() != null) {
            holder.transferredFrom_tv.setText(workOrderEntity.getPreviousEmployeeFirstName()
                    + " " + workOrderEntity.getPreviousEmployeeLastName()
                    + "\n(" + workOrderEntity.getPreviousEmployeeDesignation() + ")");
            holder.transferredFrom_ll.setVisibility(View.VISIBLE);
        }

        return convertView;
    }

    static class ViewHolder {
        private TextView wincode_tv;
        private TextView workName_tv;
        private TextView ecv_tv;
        private TextView estimatedAmount_tv;
        private TextView currentStatus_tv;
        private TextView transferredFrom_tv;
        private LinearLayout transferredFrom_ll;
    }
}
