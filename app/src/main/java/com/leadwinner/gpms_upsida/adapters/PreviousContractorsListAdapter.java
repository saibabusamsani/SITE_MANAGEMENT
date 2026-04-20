package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;

import java.util.List;

/**
 * Created by Lopamudra on 28/03/2018.
 */

public class PreviousContractorsListAdapter extends BaseAdapter {
    private LayoutInflater inflater;
    private Context context;
    private ViewHolder holder;
    private List<String> eoatList;


    public PreviousContractorsListAdapter(Context context, List<String> eoatList) {
        inflater = LayoutInflater.from(context);
        this.eoatList = eoatList;
        this.context = context;

    }

    @Override
    public int getCount() {
        return eoatList.size();
    }

    @Override
    public Object getItem(int position) {
        return eoatList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        String eoatEntity = (String) getItem(position);
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.fragment_previous_contra_record_tab, null);
            holder = new ViewHolder();

            holder.tv_contractor_name = (TextView) convertView.findViewById(R.id.tv_contractor_name);
          /*  holder.tv_period_of_ext = (TextView) convertView.findViewById(R.id.tv_period_of_ext);
            holder.tv_status = (TextView) convertView.findViewById(R.id.tv_status);
            holder.tv_submitted_by = (TextView) convertView.findViewById(R.id.tv_submitted_by);
            holder.verify_tv=(TextView)convertView.findViewById(R.id.verify_tv);
            holder.history_tv=(TextView)convertView.findViewById(R.id.history_tv);*/

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tv_contractor_name.setText(""+eoatList.get(position));

       /* holder.tv_period_of_ext.setText(""+eoatEntity.getExtenstionPeriod()+"Days");
        holder.tv_status.setText(eoatEntity.getEoatStatus());
        holder.tv_submitted_by.setText(eoatEntity.getNextApproverEmployeeName());

        holder.history_tv.setTag(position);
        holder.verify_tv.setTag(position);*/



        return convertView;
    }


    static class ViewHolder {
        private TextView tv_contractor_name, tv_status, tv_submitted_by,verify_tv,history_tv;

    }
}
