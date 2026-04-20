package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkFinancialDetails;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;

/**
 * Created by Chandana Dara on 1/21/2017.
 */
public class WorkTypewiseFinancialDetailsAdapter extends BaseAdapter {

    private final List<WorkFinancialDetails> workFinancialDetails;
    private final LayoutInflater inflater;
    private final NumberFormat formatter;
    private final Context context;

    public WorkTypewiseFinancialDetailsAdapter(Context context, List<WorkFinancialDetails> workFinancialDetails) {
        this.inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.workFinancialDetails = workFinancialDetails;
        this.context = context;
        formatter = new DecimalFormat("#,###.00");
    }

    @Override
    public int getCount() {
        return workFinancialDetails.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.work_financial_details_item, null);
        TextView workName = (TextView) convertView.findViewById(R.id.work_name_tv);
        TextView winCode = (TextView) convertView.findViewById(R.id.win_code_tv);
        TextView estimationAmount = (TextView) convertView.findViewById(R.id.estimated_amt_tv);
        TextView paidAmount = (TextView) convertView.findViewById(R.id.paid_amt_tv);
        TextView balanceAmount = (TextView) convertView.findViewById(R.id.balance_tv);
        TextView ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);

        WorkFinancialDetails detail = workFinancialDetails.get(position);
        String wardLable = SPHelper.getSP(context,"wardLableName");
        ward_tv.setText(""+detail.getWard()+" ( "+wardLable+" )");

        /*String district_name = "",mandal_name,village_name="";
        if(detail.getDistrictId() != null && detail.getVillageId() !=null && detail.getMandalId() != null) {
            district_name = DistrictDAO.getDistrictName(detail.getDistrictId(), context);
            mandal_name = MandalDAO.getMandalName(detail.getMandalId(), context);
            village_name = VillageDAO.getVillageName(detail.getVillageId(), context);

            ward_tv.setText(district_name+" (D) - "+mandal_name+" (M) - "+village_name+" (V) ");
        }*/
      /*  if(detail.getWorkLocationType() == 1){
            ward_tv.setText(detail.getDistrictName()+" (D) - "+detail.getMandalName()+" (M) - "+detail.getVillageName()+" (V) ");

        }else {
            ward_tv.setText(detail.getCapitalCityRegion()+"");
        }*/

        winCode.setText(detail.getWinCode());
        workName.setText(detail.getWorkName());
        estimationAmount.setText(Utils.getAmount(detail.getEstimatedAmount()));
        paidAmount.setText(Utils.getAmount(detail.getPaidAmount()));
        balanceAmount.setText(Utils.getAmount(detail.getBalanceAmount()));
        return convertView;
    }
}
