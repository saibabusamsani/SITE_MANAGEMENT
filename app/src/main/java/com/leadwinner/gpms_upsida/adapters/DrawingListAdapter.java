package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


public class DrawingListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<LineEstimationListEntity> lineEstimatesList;
    private final List<LineEstimationListEntity> allLineEstimatesList;
    private String searchText = "";
    private final TextView msg_tv;
    private String prevOperation = "";

    public  DrawingListAdapter(Context context, List<LineEstimationListEntity> lineEstimatesList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.lineEstimatesList = lineEstimatesList;
        allLineEstimatesList = new ArrayList<>(lineEstimatesList.size());
        allLineEstimatesList.addAll(lineEstimatesList);
        this.context = context;
        this.msg_tv = msg_tv;
    }

    @Override
    public int getCount() {
        return lineEstimatesList.size();
    }

    @Override
    public Object getItem(int position) {
        return lineEstimatesList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LineEstimationListEntity lineEstimateEntity = (LineEstimationListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.drawing_list_item, null);
            holder = new ViewHolder();
            holder.workname_tv = (TextView) convertView.findViewById(R.id.workname_tv);
            holder.mainCategory_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.workname_tv.setTag(position);
        holder.workname_tv.setText(lineEstimateEntity.getWorkName());
        holder.mainCategory_tv.setText(lineEstimateEntity.getMainCategory());
        holder.winCode_tv.setText(lineEstimateEntity.getWinCode());
        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTimeForQcInspection(lineEstimateEntity.getDrawingCreatedAt()));

        holder.workname_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = Integer.parseInt(v.getTag().toString());
                Utils.showContentDialog(context, lineEstimatesList.get(position).getWorkName());
            }
        });
        Utils.changeLableName(context,(ViewGroup)convertView);
        return convertView;
    }

    static class ViewHolder {
        private TextView workname_tv;
        private TextView date_tv;
        private TextView mainCategory_tv;
        private TextView winCode_tv;
    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            lineEstimatesList.clear();
            lineEstimatesList.addAll(allLineEstimatesList);
        }
        prevOperation = SEARCH;
        searchText = search.toLowerCase();

        if (searchText.length() != 0) {
            List<LineEstimationListEntity> tempLineEstimations = new ArrayList<>();
            for (LineEstimationListEntity entity : lineEstimatesList) {
                if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getMainCategory() != null && entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempLineEstimations.add(entity);
                }
            }

            lineEstimatesList.clear();
            lineEstimatesList.addAll(tempLineEstimations);
        }
        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (lineEstimatesList == null || lineEstimatesList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }
}
