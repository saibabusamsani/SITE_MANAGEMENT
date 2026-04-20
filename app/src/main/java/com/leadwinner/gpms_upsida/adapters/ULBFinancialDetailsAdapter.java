package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkTypewiseFinancialDetails;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.List;

/**
 * Created by Chandana Dara on 1/21/2017.
 */
public class ULBFinancialDetailsAdapter extends BaseAdapter {

    private final List<WorkTypewiseFinancialDetails> workTypeFinancialDetails;
    private final LayoutInflater inflater;
    private final NumberFormat formatter;
    private final Context context;

    public ULBFinancialDetailsAdapter(Context context, List<WorkTypewiseFinancialDetails> workTypeFinancialDetails) {
        this.inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.workTypeFinancialDetails = workTypeFinancialDetails;
        this.context = context;
        formatter = new DecimalFormat("#,###.00");
    }

    @Override
    public int getCount() {
        return workTypeFinancialDetails.size();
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

        convertView = inflater.inflate(R.layout.ulb_finanacial_details_item, null);
        TextView workType = (TextView) convertView.findViewById(R.id.work_type_name_tv);
        TextView estimationAmount = (TextView) convertView.findViewById(R.id.estimated_amt_tv);
        TextView paidAmount = (TextView) convertView.findViewById(R.id.paid_amt_tv);
        TextView balanceAmount = (TextView) convertView.findViewById(R.id.balance_tv);
        TextView numberOfWorks = (TextView) convertView.findViewById(R.id.no_of_works_tv);

        WorkTypewiseFinancialDetails detail = workTypeFinancialDetails.get(position);
        workType.setText(detail.getWorkTypeName());
        estimationAmount.setText(Utils.getAmount(detail.getEstimatedAmount()));
        paidAmount.setText(Utils.getAmount(detail.getPaidAmount()));
        balanceAmount.setText(Utils.getAmount(detail.getBalanceAmount()));
        numberOfWorks.setText(detail.getNumberOfWorks() + "");

        return convertView;
    }
}
