package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;

import java.util.List;

public class ETLInfoFilterAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final List<ULBEntity> worksList;

    public ETLInfoFilterAdapter(Context context, List<ULBEntity> worksList) {
        inflater = LayoutInflater.from(context);
        this.worksList = worksList;
    }

    @Override
    public int getCount() {
        return worksList.size();
    }

    @Override
    public Object getItem(int position) {
        return worksList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final ULBEntity workEntity = (ULBEntity) getItem(position);
        final ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.phy_vs_finance_filter_items, null);
            holder = new ViewHolder();
            holder.tv_workname =  convertView.findViewById(R.id.tv_work_name_fil);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tv_workname.setText(workEntity.getName());

        return convertView;
    }

    static class ViewHolder {
        private TextView tv_workname;
    }
}
