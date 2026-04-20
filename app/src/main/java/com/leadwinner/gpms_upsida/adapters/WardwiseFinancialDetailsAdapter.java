package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WardwiseFinancialDetailsEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;

/**
 * Created by Chandana Dara on 1/30/2017.
 */
public class WardwiseFinancialDetailsAdapter extends BaseAdapter {
    private List<WardwiseFinancialDetailsEntity> wardwiseFinancialDetails;
    private LayoutInflater inflater;
    private NumberFormat formatter;
    private Context context;

    public WardwiseFinancialDetailsAdapter(Context context, List<WardwiseFinancialDetailsEntity> workTypeFinancialDetails) {
        this.inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.wardwiseFinancialDetails = workTypeFinancialDetails;
        this.context = context;
        formatter = new DecimalFormat("#0.00");
    }

    @Override
    public int getCount() {
        return wardwiseFinancialDetails.size();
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
        convertView = inflater.inflate(R.layout.wardwise_financial_details_item, null);
        TextView wardName = (TextView) convertView.findViewById(R.id.ward_name_tv);
        TextView noOfWorksInward = (TextView) convertView.findViewById(R.id.no_of_works_in_ward_tv);
        TextView estimationAmount = (TextView) convertView.findViewById(R.id.estimated_amt_tv);
        TextView paidAmount = (TextView) convertView.findViewById(R.id.paid_amt_tv);
        TextView balanceAmount = (TextView) convertView.findViewById(R.id.balance_tv);

        try {
            WardwiseFinancialDetailsEntity detail = wardwiseFinancialDetails.get(position);
            wardName.setText(detail.getWardName());
            noOfWorksInward.setText(detail.getNumberOfWorks() + "");
            Log.w("aaa", "est:" + Utils.getAmount(detail.getEstimatedAmount()) + " unpaid:" + Utils.getAmount(detail.getUnPaidAmount()));
            estimationAmount.setText(Utils.getAmount(detail.getEstimatedAmount()));
            paidAmount.setText(Utils.getAmount(detail.getPaidAmount()));
            balanceAmount.setText(Utils.getAmount(detail.getOutstandingAmount()));
        } catch (Exception e) {

        }
        return convertView;
    }
}
