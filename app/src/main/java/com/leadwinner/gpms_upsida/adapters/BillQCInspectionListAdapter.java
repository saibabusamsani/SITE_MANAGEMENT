package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BillQCInspectionListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<QCInspectionListEntity> qcInspectionList;
    private final List<QCInspectionListEntity> allQCInspectionList;
    private final TextView msg_tv;
    private String prevOperation = "";

    public BillQCInspectionListAdapter(Context context, List<QCInspectionListEntity> qcInspectionList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.qcInspectionList = qcInspectionList;
        allQCInspectionList = new ArrayList<>(qcInspectionList.size());
        allQCInspectionList.addAll(qcInspectionList);
        this.msg_tv = msg_tv;
    }

    @Override
    public int getCount() {
        return qcInspectionList.size();
    }

    @Override
    public Object getItem(int position) {
        return qcInspectionList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        QCInspectionListEntity qcInspectiontEntity = (QCInspectionListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.qc_inspection_list_item, null);
            holder = new ViewHolder();

            holder.inspectionNumber_tv = (TextView) convertView.findViewById(R.id.inspection_number_tv);
            holder.inspectionName_tv = (TextView) convertView.findViewById(R.id.inspection_name_tv);
            holder.testType_tv = (TextView) convertView.findViewById(R.id.test_type_tv);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.inspectedDateAndTime_tv = (TextView) convertView.findViewById(R.id.inspected_date_and_time_tv);
            // holder.qcInspection_tl = (TableLayout) convertView.findViewById(R.id.qc_inspection_tl);
            holder.tb_wincode = (TableRow) convertView.findViewById(R.id.tb_wincode);
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if(qcInspectiontEntity.getWinCode()!=null ){
            holder.wincode_tv.setText(qcInspectiontEntity.getWinCode());
            holder.tb_wincode.setVisibility(View.VISIBLE);
        }

        holder.inspectionNumber_tv.setText(qcInspectiontEntity.getReferenceNumber());
        holder.inspectionName_tv.setText(qcInspectiontEntity.getName());
        holder.testType_tv.setText(qcInspectiontEntity.getTestType());
        if (qcInspectiontEntity.getStatus() == 1) {
            holder.status_tv.setText("Pass");
        } else if(qcInspectiontEntity.getStatus() != 1) {
            holder.status_tv.setText("Fail");
        }
        holder.inspectedDateAndTime_tv.setText(DateAndTimeUtils.getFormattedDateTimeForQcInspection(qcInspectiontEntity.getCreatedAt()));
        modifyVisibility();
        return convertView;
    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            qcInspectionList.clear();
            qcInspectionList.addAll(allQCInspectionList);

        }

        prevOperation = SEARCH;
        String searchText = search.toLowerCase();
        if (searchText.length() != 0) {
            List<QCInspectionListEntity> tempQCInspectionList = new ArrayList<>();
            for (QCInspectionListEntity entity : qcInspectionList) {
                if ((entity.getReferenceNumber() != null && entity.getReferenceNumber().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getName() != null && entity.getName().toLowerCase(Locale.getDefault()).contains(searchText))) {
                    tempQCInspectionList.add(entity);
                }
            }
            qcInspectionList.clear();
            qcInspectionList.addAll(tempQCInspectionList);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }


    static class ViewHolder {
        private TextView inspectionNumber_tv;
        private TextView inspectionName_tv;
        private TextView testType_tv;
        private TextView status_tv;
        private TextView inspectedDateAndTime_tv;
        private TableRow tb_wincode;
        private TextView wincode_tv;
    }

    private void modifyVisibility() {
        if (qcInspectionList == null || qcInspectionList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }
}
