package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.TypewiseWorkDetails;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by Chandana Dara on 1/24/2017.
 */
public class TypewiseWorksAdapter extends BaseAdapter {

    private final List<TypewiseWorkDetails> typewiseWorkDetailsList;
    private final LayoutInflater inflater;
    private final Context context;

    public TypewiseWorksAdapter(Context context, List<TypewiseWorkDetails> typewiseWorkDetailsList) {
        this.typewiseWorkDetailsList = typewiseWorkDetailsList;
        this.inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.context = context;
    }

    @Override
    public int getCount() {
        return typewiseWorkDetailsList.size();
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
        convertView = inflater.inflate(R.layout.type_wise_work_details_item, null);

        TextView winCode_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
        TextView workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
        TextView work_status_tv = (TextView) convertView.findViewById(R.id.work_status_tv);
        final TextView contractor_tv = (TextView) convertView.findViewById(R.id.contractor_tv);
        TextView methodOfExecution_tv = (TextView) convertView.findViewById(R.id.method_of_execution_tv);
        TextView estimation_tv = (TextView) convertView.findViewById(R.id.estimated_amount_tv);

        TypewiseWorkDetails workItem = typewiseWorkDetailsList.get(position);

        winCode_tv.setText(workItem.getWinCode());
        workName_tv.setText(workItem.getWorkName());
       // work_status_tv.setText(workItem.getStatus());
        if(workItem.getStatus()!=null) {
            if (workItem.getStatus().equals("TO_BE_STARTED")) {
                work_status_tv.setTextColor(context.getResources().getColor(R.color.orange_button));
                work_status_tv.setText("To be Started");
            } else if (workItem.getStatus().equals("INITIALIZED")) {
                work_status_tv.setTextColor(context.getResources().getColor(R.color.blue_button));
                work_status_tv.setText("Initialized");

            } else if (workItem.getStatus().equals("IN_PROGRESS")) {
                work_status_tv.setTextColor(context.getResources().getColor(R.color.yellow_button));
                work_status_tv.setText("In Progress");


            } else if (workItem.getStatus().equals("ON_HOLD")) {
                work_status_tv.setTextColor(context.getResources().getColor(R.color.red));
                work_status_tv.setText("On Hold");


            } else if (workItem.getStatus().equals("COMPLETED")) {
                work_status_tv.setTextColor(context.getResources().getColor(R.color.green_button));
                work_status_tv.setText("Completed");

            }
        }
        contractor_tv.setText(workItem.getContractorName());
        methodOfExecution_tv.setText(workItem.getModeOfAllotment());
        estimation_tv.setText(Utils.getAmount(workItem.getEstimatedAmount()) + "");

        workName_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.showContentDialog(context, ((TextView) v).getText().toString());
            }
        });
        return convertView;
    }
}
