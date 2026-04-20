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
public class SATypewiseWorksAdapter extends BaseAdapter {

    private final List<TypewiseWorkDetails> typewiseWorkDetailsList;
    private final LayoutInflater inflater;
    private final Context context;

    public SATypewiseWorksAdapter(Context context, List<TypewiseWorkDetails> typewiseWorkDetailsList) {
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
        convertView = inflater.inflate(R.layout.sa_type_wise_work_details_item, null);

        TextView winCode_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
        TextView workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
        TextView estimation_tv = (TextView) convertView.findViewById(R.id.estimated_amount_tv);
        TextView category_tv = (TextView) convertView.findViewById(R.id.category_tv);
        TextView percentage_tv = (TextView) convertView.findViewById(R.id.percentage_tv);

        TypewiseWorkDetails workItem = typewiseWorkDetailsList.get(position);

        winCode_tv.setText(workItem.getWinCode());
        workName_tv.setText(workItem.getWorkName());
        percentage_tv.setText(String.format("%.2f", workItem.getWorkProgressPercentage()));
        category_tv.setText(workItem.getMainCategory());

        estimation_tv.setText(""+ Utils.getAmount(workItem.getEstimatedAmount()) + "");

        workName_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.showContentDialog(context, ((TextView) v).getText().toString());
            }
        });
        return convertView;
    }
}
