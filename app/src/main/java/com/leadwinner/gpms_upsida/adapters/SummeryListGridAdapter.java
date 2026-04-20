package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SummeryListEntity;

import java.util.List;

/**
 * Created by Administrator on 11/9/2017.
 */

public class SummeryListGridAdapter extends ArrayAdapter {
    private final Context context;

    public SummeryListGridAdapter(Context context, List<SummeryListEntity> summeryList) {
        super(context, R.layout.summery_list_grid_adapter, summeryList);
        this.context = context;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final SummeryListEntity summeryListEntity = (SummeryListEntity) getItem(position);

        ViewHolder mHolder;
        if (convertView == null) {
            LayoutInflater layoutInflate = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflate.inflate(R.layout.summery_list_grid_adapter, null);
            mHolder = new ViewHolder();
            mHolder.count_tv = (TextView) convertView.findViewById(R.id.count_tv);
            mHolder.type_name_tv = (TextView) convertView.findViewById(R.id.type_name_tv);
         //   mHolder.sub_name_tv = (TextView) convertView.findViewById(R.id.sub_name_tv);

            convertView.setTag(mHolder);
        } else {
            mHolder = (ViewHolder) convertView.getTag();

        }
        mHolder.count_tv.setText(summeryListEntity.getCount());
        mHolder.type_name_tv.setText(summeryListEntity.getName());
     //  mHolder.sub_name_tv.setText(summeryListEntity.getWorkName());
        return convertView;
    }

    static class ViewHolder {
        private TextView count_tv;
        private TextView type_name_tv;


    }
}