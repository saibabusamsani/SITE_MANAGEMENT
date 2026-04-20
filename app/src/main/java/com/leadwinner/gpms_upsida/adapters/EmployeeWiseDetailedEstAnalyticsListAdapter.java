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
import com.leadwinner.gpms_upsida.dao.entity.EmployeeWiseDetailedEstAnalyticsEntity;

import java.util.List;

/**
 * Created by Lopamudra on 21/01/2017.
 */
public class EmployeeWiseDetailedEstAnalyticsListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<EmployeeWiseDetailedEstAnalyticsEntity> detailedEstList;

    public EmployeeWiseDetailedEstAnalyticsListAdapter(Context context, List<EmployeeWiseDetailedEstAnalyticsEntity> detailedEstList) {
        inflater = LayoutInflater.from(context);
        this.detailedEstList = detailedEstList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return detailedEstList.size();
    }

    @Override
    public Object getItem(int position) {
        return detailedEstList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        EmployeeWiseDetailedEstAnalyticsEntity detailedEstEntity = (EmployeeWiseDetailedEstAnalyticsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.employee_wise_detailed_est_analytics_list_item, null);
            holder = new ViewHolder();
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            //holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.ecv_tv = (TextView) convertView.findViewById(R.id.ecv_tv);
            holder.estimatedAmount_tv = (TextView) convertView.findViewById(R.id.estimated_amount_tv);
            holder.transferredFrom_tv = (TextView) convertView.findViewById(R.id.transferred_from_tv);
            holder.procurementStatus_iv = (ImageView) convertView.findViewById(R.id.procurement_status_iv);
            holder.workOrderStatus_iv = (ImageView) convertView.findViewById(R.id.work_order_status_iv);
            holder.transferredFrom_ll = (LinearLayout) convertView.findViewById(R.id.tranferred_from_ll);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.wincode_tv.setText(detailedEstEntity.getWinCode());
        holder.workName_tv.setText(detailedEstEntity.getWorkName());
      //  holder.ward_tv.setText(detailedEstEntity.getWard());
       /* String district_name = "",mandal_name,village_name="";
        if(detailedEstEntity.getDistrictId() != null && detailedEstEntity.getVillageId() !=null && detailedEstEntity.getMandalId() != null) {
            district_name = DistrictDAO.getDistrictName(detailedEstEntity.getDistrictId(), context);
            mandal_name = MandalDAO.getMandalName(detailedEstEntity.getMandalId(), context);
            village_name = VillageDAO.getVillageName(detailedEstEntity.getVillageId(), context);

            holder.ward_tv.setText(district_name+" (D) - "+mandal_name+" (M) - "+village_name+" (V) ");
        }*/
      /*  if(detailedEstEntity.getWorkLocationType() == 1){
            holder.ward_tv.setText(detailedEstEntity.getDistrictName()+" (D) - "+detailedEstEntity.getMandalName()+" (M) - "+detailedEstEntity.getVillageName()+" (V) ");

        }else {
            holder.ward_tv.setText(detailedEstEntity.getCapitalCityRegion()+"");
        }
*/
        holder.ecv_tv.setText(context.getString(R.string.rupee) + " " + detailedEstEntity.getEstimatedContractValue());
        holder.estimatedAmount_tv.setText(context.getString(R.string.rupee) + " " + detailedEstEntity.getEstimatedAmount());

        if (detailedEstEntity.getPreviousEmployeeFirstName() != null) {
            holder.transferredFrom_tv.setText(detailedEstEntity.getPreviousEmployeeFirstName()
                    + " " + detailedEstEntity.getPreviousEmployeeLastName()
                    + "\n(" + detailedEstEntity.getPreviousEmployeeDesignation() + ")");
            holder.transferredFrom_ll.setVisibility(View.VISIBLE);
        }

        if (detailedEstEntity.isProcurementCompleted()) {
            holder.procurementStatus_iv.setImageResource(R.drawable.ic_tick_mark);
        } else {
            holder.procurementStatus_iv.setImageResource(R.drawable.ic_cross_mark);
        }

        if (detailedEstEntity.isWorkOrderGenerated()) {
            holder.workOrderStatus_iv.setImageResource(R.drawable.ic_tick_mark);
        } else {
            holder.workOrderStatus_iv.setImageResource(R.drawable.ic_cross_mark);
        }

        return convertView;
    }

    static class ViewHolder {
        private TextView wincode_tv;
        private TextView workName_tv;
        private TextView ecv_tv;
        private TextView estimatedAmount_tv;
        private TextView transferredFrom_tv;
        private ImageView procurementStatus_iv, workOrderStatus_iv;
        private LinearLayout transferredFrom_ll;
    }
}
