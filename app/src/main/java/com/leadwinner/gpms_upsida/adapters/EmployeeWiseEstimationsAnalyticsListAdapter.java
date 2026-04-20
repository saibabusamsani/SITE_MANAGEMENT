package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeWiseEstimationsAnalyticsEntity;

import java.util.List;

/**
 * Created by Lopamudra on 21/01/2017.
 */
public class EmployeeWiseEstimationsAnalyticsListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<EmployeeWiseEstimationsAnalyticsEntity> estimationsList;

    public EmployeeWiseEstimationsAnalyticsListAdapter(Context context, List<EmployeeWiseEstimationsAnalyticsEntity> estimationsList) {
        inflater = LayoutInflater.from(context);
        this.estimationsList = estimationsList;
    }

    @Override
    public int getCount() {
        return estimationsList.size();
    }

    @Override
    public Object getItem(int position) {
        return estimationsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        EmployeeWiseEstimationsAnalyticsEntity estimationsEntity = (EmployeeWiseEstimationsAnalyticsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.employee_wise_estimations_analytics_list_item, null);
            holder = new ViewHolder();
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
          //  holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.transferredFrom_tv = (TextView) convertView.findViewById(R.id.transferred_from_tv);
            holder.detailedEstimationStatus_iv = (ImageView) convertView.findViewById(R.id.detailed_estimation_status_iv);
            holder.procurementStatus_iv = (ImageView) convertView.findViewById(R.id.procurement_status_iv);
            holder.workOrderStatus_iv = (ImageView) convertView.findViewById(R.id.work_order_status_iv);
            holder.transferredFrom_ll = (LinearLayout) convertView.findViewById(R.id.tranferred_from_ll);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.wincode_tv.setText(estimationsEntity.getWinCode());
        holder.workName_tv.setText(estimationsEntity.getWorkName());
       // holder.ward_tv.setText(estimationsEntity.getWard());
/*

        String district_name = "",mandal_name,village_name="";
        if(estimationsEntity.getDistrictId() != null && estimationsEntity.getVillageId() !=null && estimationsEntity.getMandalId() != null) {
            district_name = DistrictDAO.getDistrictName(estimationsEntity.getDistrictId(), context);
            mandal_name = MandalDAO.getMandalName(estimationsEntity.getMandalId(), context);
            village_name = VillageDAO.getVillageName(estimationsEntity.getVillageId(), context);

            holder.ward_tv.setText(district_name+" (D) - "+mandal_name+" (M) - "+village_name+" (V) ");
        }
*/
        /*if(estimationsEntity.getWorkLocationType() == 1){
            holder.ward_tv.setText(estimationsEntity.getDistrictName()+" (D) - "+estimationsEntity.getMandalName()+" (M) - "+estimationsEntity.getVillageName()+" (V) ");

        }else {
            holder.ward_tv.setText(estimationsEntity.getCapitalCityRegion()+"");
        }*/
        
        if (estimationsEntity.getPreviousEmployeeFirstName() != null) {
            holder.transferredFrom_tv.setText(estimationsEntity.getPreviousEmployeeFirstName()
                    + " " + estimationsEntity.getPreviousEmployeeLastName()
                    + "\n(" + estimationsEntity.getPreviousEmployeeDesignation() + ")");
            holder.transferredFrom_ll.setVisibility(View.VISIBLE);
        }

        if (estimationsEntity.isDetailedEstimateGenerated()) {
            holder.detailedEstimationStatus_iv.setImageResource(R.drawable.ic_tick_mark);
        } else {
            holder.detailedEstimationStatus_iv.setImageResource(R.drawable.ic_cross_mark);
        }

        if (estimationsEntity.isProcurementCompleted()) {
            holder.procurementStatus_iv.setImageResource(R.drawable.ic_tick_mark);
        } else {
            holder.procurementStatus_iv.setImageResource(R.drawable.ic_cross_mark);
        }

        if (estimationsEntity.isWorkOrderGenerated()) {
            holder.workOrderStatus_iv.setImageResource(R.drawable.ic_tick_mark);
        } else {
            holder.workOrderStatus_iv.setImageResource(R.drawable.ic_cross_mark);
        }

        return convertView;
    }

    static class ViewHolder {
        private TextView wincode_tv;
        private TextView workName_tv;
        private TextView transferredFrom_tv;
        private ImageView detailedEstimationStatus_iv, procurementStatus_iv, workOrderStatus_iv;
        private LinearLayout transferredFrom_ll;
    }
}
