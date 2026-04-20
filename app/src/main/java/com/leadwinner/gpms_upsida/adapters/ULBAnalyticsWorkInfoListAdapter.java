package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorksAndMBookInfoAnalyticsEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by Lopamudra on 21/01/2017.
 */
public class ULBAnalyticsWorkInfoListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<WorksAndMBookInfoAnalyticsEntity> workAndMBInfoList;
    private final List<WorksAndMBookInfoAnalyticsEntity> allWorkAndMBInfoList;
    private String prevOperation = "";
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private final TextView msg_tv;

    public ULBAnalyticsWorkInfoListAdapter(Context context, List<WorksAndMBookInfoAnalyticsEntity> workAndMBInfoList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.workAndMBInfoList = workAndMBInfoList;
        allWorkAndMBInfoList = new ArrayList<>(workAndMBInfoList.size());
        allWorkAndMBInfoList.addAll(workAndMBInfoList);
        this.context = context;
        this.msg_tv = msg_tv;
    }

    @Override
    public int getCount() {
        return workAndMBInfoList.size();
    }

    @Override
    public Object getItem(int position) {
        return workAndMBInfoList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        WorksAndMBookInfoAnalyticsEntity workAndMBInfoEntity = (WorksAndMBookInfoAnalyticsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.ulb_analytics_work_info_list_item, null);
            holder = new ViewHolder();
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.workType_tv = (TextView) convertView.findViewById(R.id.work_type_tv);
            holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.approvedQuantity_tv = (TextView) convertView.findViewById(R.id.approved_quantity_tv);
            holder.executedQuantity_tv = (TextView) convertView.findViewById(R.id.executed_quantity_tv);
            //    holder.progressPercentage_tv = (TextView) convertView.findViewById(R.id.progress_percentage_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.wincode_tv.setText(workAndMBInfoEntity.getWinCode());
        holder.workName_tv.setText(workAndMBInfoEntity.getWorkName());
        holder.workType_tv.setText(workAndMBInfoEntity.getTypeOfWork());

        String wardLable,localityLable;
        wardLable = SPHelper.getSP(context,"wardLableName");
        localityLable = SPHelper.getSP(context,"localityLableName");

        if (workAndMBInfoEntity.getLocality() != null) {
            holder.ward_tv.setText(workAndMBInfoEntity.getWard() +" ( "+ wardLable+" ) - " +
                    workAndMBInfoEntity.getLocality() + " ( "+localityLable+" )");
        } else {
            holder.ward_tv.setText(workAndMBInfoEntity.getWard() +" ( "+ wardLable+" ) ");
        }
        
        holder.approvedQuantity_tv.setText(Utils.getAmount(workAndMBInfoEntity.getEstimatedContractValue()));
        holder.executedQuantity_tv.setText(Utils.getAmount(workAndMBInfoEntity.getExecutedQuantity()));
        //    holder.progressPercentage_tv.setText(String.format("%.2f", (workAndMBInfoEntity.getExecutedQuantity() / workAndMBInfoEntity.getApprovedQuantity() * 100)) + "%");

        holder.workName_tv.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.showContentDialog(context, ((TextView) v).getText().toString());
            }
        });
        return convertView;
    }

    static class ViewHolder {
        private TextView wincode_tv;
        private TextView workName_tv;
        private TextView workType_tv,ward_tv;
        private TextView approvedQuantity_tv;
        private TextView executedQuantity_tv;
    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            workAndMBInfoList.clear();
            workAndMBInfoList.addAll(allWorkAndMBInfoList);
            if (filter != null && filter.size() != 0) {
                applyFilter(filter);
            }
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            workAndMBInfoList.clear();
            workAndMBInfoList.addAll(allWorkAndMBInfoList);
        }

        if (searchText.length() != 0) {
            List<WorksAndMBookInfoAnalyticsEntity> tempProcurementList = new ArrayList<>();
            for (WorksAndMBookInfoAnalyticsEntity entity : workAndMBInfoList) {
                if (entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getTypeOfWork().toLowerCase(Locale.getDefault()).contains(searchText) /*||
                        entity.getWard().toLowerCase(Locale.getDefault()).contains(searchText)*/) {
                    tempProcurementList.add(entity);
                }
            }

            workAndMBInfoList.clear();
            workAndMBInfoList.addAll(tempProcurementList);
        }

        // This will apply filter if there is no search
        else if (filter != null && filter.size() != 0) {
            applyFilter(filter);
        }
        notifyDataSetChanged();
        modifyVisibility();
    }

    public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {
        // We have to do this because we will do filter on search data not doing filter on filter data again
        String FILTER = "filter";
        if (prevOperation.equals(FILTER)) {
            workAndMBInfoList.clear();
            workAndMBInfoList.addAll(allWorkAndMBInfoList);
            if (searchText.length() != 0) {
                search(searchText);
            }
        }

        prevOperation = FILTER;

        this.filter = filter;
        // If there is no searchText we need to apply filter on all works
        if (searchText == null || searchText.length() == 0) {
            workAndMBInfoList.clear();
            workAndMBInfoList.addAll(allWorkAndMBInfoList);
        }

        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {
            ArrayList<String> workType = null;
            ArrayList<String> wards = null;

            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }

            if (filter.get(FilterFragment.WARD) != null) {
                wards = filter.get(FilterFragment.WARD);
            }

            List<WorksAndMBookInfoAnalyticsEntity> tempProcurementListEntities = new ArrayList<>();
            for (WorksAndMBookInfoAnalyticsEntity entity : workAndMBInfoList) {
                if ((workType.size() == 0 && wards.contains(entity.getWard()))
                        || (wards.size() == 0 && workType.contains(entity.getTypeOfWork()))
                        || (wards.contains(entity.getWard())) && workType.contains(entity.getTypeOfWork())) {
                    tempProcurementListEntities.add(entity);
                }
            }

            workAndMBInfoList.clear();
            workAndMBInfoList.addAll(tempProcurementListEntities);
        }
        // This will apply when there is no filter
        else if (searchText.length() != 0) {
            search(searchText);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (workAndMBInfoList == null || workAndMBInfoList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }

    public void clearFilter() {
        workAndMBInfoList.clear();
        workAndMBInfoList.addAll(allWorkAndMBInfoList);
        notifyDataSetChanged();
        modifyVisibility();
    }
}
