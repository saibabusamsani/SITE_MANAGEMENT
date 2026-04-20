package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeWiseProcurementAnalyticsEntity;

import java.util.List;

/**
 * Created by Lopamudra on 21/01/2017.
 */
public class EmployeeWiseProcurementAnalyticsListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<EmployeeWiseProcurementAnalyticsEntity> procurementList;

    public EmployeeWiseProcurementAnalyticsListAdapter(Context context, List<EmployeeWiseProcurementAnalyticsEntity> procurementList) {
        inflater = LayoutInflater.from(context);
        this.procurementList = procurementList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return procurementList.size();
    }

    @Override
    public Object getItem(int position) {
        return procurementList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        EmployeeWiseProcurementAnalyticsEntity procurementEntity = (EmployeeWiseProcurementAnalyticsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.employee_wise_procurement_analytics_list_item, null);
            holder = new ViewHolder();
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
         //   holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.ecv_tv = (TextView) convertView.findViewById(R.id.ecv_tv);
            holder.adminSanctionNo_tv = (TextView) convertView.findViewById(R.id.admin_sanction_no_tv);
            holder.technicalSanctionNo_tv = (TextView) convertView.findViewById(R.id.technical_sanction_no_tv);
            holder.contractor_tv = (TextView) convertView.findViewById(R.id.contractor_tv);
            holder.transferredFrom_tv = (TextView) convertView.findViewById(R.id.transferred_from_tv);
            holder.workOrderStatus_tv = (TextView) convertView.findViewById(R.id.work_order_status_tv);
            holder.transferredFrom_ll = (LinearLayout) convertView.findViewById(R.id.tranferred_from_ll);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.wincode_tv.setText(procurementEntity.getWinCode());
        holder.workName_tv.setText(procurementEntity.getWorkName());
      //  holder.ward_tv.setText(procurementEntity.getWard());
       /* String district_name = "",mandal_name,village_name="";
        if(procurementEntity.getDistrictId() != null && procurementEntity.getVillageId() !=null && procurementEntity.getMandalId() != null) {
            district_name = DistrictDAO.getDistrictName(procurementEntity.getDistrictId(), context);
            mandal_name = MandalDAO.getMandalName(procurementEntity.getMandalId(), context);
            village_name = VillageDAO.getVillageName(procurementEntity.getVillageId(), context);

            holder.ward_tv.setText(district_name+" (D) - "+mandal_name+" (M) - "+village_name+" (V) ");
        }*/
     /*   if(procurementEntity.getWorkLocationType() == 1){
            holder.ward_tv.setText(procurementEntity.getDistrictName()+" (D) - "+procurementEntity.getMandalName()+" (M) - "+procurementEntity.getVillageName()+" (V) ");

        }else {
            holder.ward_tv.setText(procurementEntity.getCapitalCityRegion()+"");
        }*/

        holder.ecv_tv.setText(context.getString(R.string.rupee) + " " + procurementEntity.getEstimatedContractValue());
        holder.adminSanctionNo_tv.setText(procurementEntity.getAdminSanctionNumber());
        holder.technicalSanctionNo_tv.setText(procurementEntity.getTechnicalSanctionNumber());
        holder.contractor_tv.setText(procurementEntity.getContractorName());

        if (procurementEntity.getPreviousEmployeeFirstName() != null) {
            holder.transferredFrom_tv.setText(procurementEntity.getPreviousEmployeeFirstName()
                    + " " + procurementEntity.getPreviousEmployeeLastName()
                    + "\n(" + procurementEntity.getPreviousEmployeeDesignation() + ")");
            holder.transferredFrom_ll.setVisibility(View.VISIBLE);
        }

        if (procurementEntity.isWorkOrderGenerated()) {
            holder.workOrderStatus_tv.setText(context.getString(R.string.generated));
        } else {
            holder.workOrderStatus_tv.setText(context.getString(R.string.not_generated));
        }

        return convertView;
    }

    static class ViewHolder {
        private TextView wincode_tv;
        private TextView workName_tv;
        private TextView ecv_tv;
        private TextView adminSanctionNo_tv;
        private TextView technicalSanctionNo_tv;
        private TextView contractor_tv;
        private TextView transferredFrom_tv;
        private TextView workOrderStatus_tv;
        private LinearLayout transferredFrom_ll;
    }
}
