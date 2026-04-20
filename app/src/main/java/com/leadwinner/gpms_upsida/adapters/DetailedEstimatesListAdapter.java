package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by Chandana Dara on 9/8/2016.
 */
public class DetailedEstimatesListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<DetailedEstimationsListEntity> detailEstimatesList;
    private final List<DetailedEstimationsListEntity> allDetailedEstimatesList;
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private final TextView msg_tv;
    private String prevOperation = "";

    public DetailedEstimatesListAdapter(Context context, List<DetailedEstimationsListEntity> detailEstimatesList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.detailEstimatesList = detailEstimatesList;
        allDetailedEstimatesList = new ArrayList<>(detailEstimatesList.size());
        allDetailedEstimatesList.addAll(detailEstimatesList);
        this.context = context;
        this.msg_tv = msg_tv;
    }

    @Override
    public int getCount() {
        return detailEstimatesList.size();
    }

    @Override
    public Object getItem(int position) {
        return detailEstimatesList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        DetailedEstimationsListEntity detailedEstimateEntity = (DetailedEstimationsListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.detailed_estimates_list_item, null);
            holder = new ViewHolder();
            holder.title_tv = (TextView) convertView.findViewById(R.id.title_tv);
            holder.detailedEstimateNumber_tv = (TextView) convertView.findViewById(R.id.detailed_estimation_number_tv);
            holder.mainCategory_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
            holder.ulb_tv = (TextView) convertView.findViewById(R.id.ulb_tv);
            holder.ulb_tv.setVisibility(View.GONE);
            holder.final_status_tv = (TextView) convertView.findViewById(R.id.final_status_tv);
            holder.ecvValue_tv = (TextView) convertView.findViewById(R.id.ecv_value_tv);
            holder.estimate_tv = (TextView) convertView.findViewById(R.id.estimate_value_tv);
            holder.modifiedBy_tv = (TextView) convertView.findViewById(R.id.modified_by_tv);
            holder.modifiedAt_tv = (TextView) convertView.findViewById(R.id.modified_at);
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.modifiedBy_tv.setText(detailedEstimateEntity.getModifiedByDesignation()
                + " (" + detailedEstimateEntity.getModifiedByEmployeeName()+")");
        holder.modifiedAt_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(detailedEstimateEntity.getModifiedAt())));
        holder.title_tv.setText(detailedEstimateEntity.getWorkName());
        holder.title_tv.setTag(position);
        holder.detailedEstimateNumber_tv.setText(detailedEstimateEntity.getDetailedEstimationNumber());
        holder.mainCategory_tv.setText(detailedEstimateEntity.getMainCategory());
       // holder.ulb_tv.setText(detailedEstimateEntity.getUlbName());
        holder.ecvValue_tv.setText(Utils.getAmount(Math.round(detailedEstimateEntity.getEstimatedContractValue())));
        holder.estimate_tv.setText(Utils.getAmount(Math.round(detailedEstimateEntity.getEstimatedAmount())));

        String wardLable,localityLable;
        wardLable = SPHelper.getSP(context,"wardLableName");
        localityLable = SPHelper.getSP(context,"localityLableName");

        if (detailedEstimateEntity.getLocality() != null) {
            holder.ward_tv.setText(detailedEstimateEntity.getWard() +" ( "+ wardLable+" ) - " +
                    detailedEstimateEntity.getLocality() + " ( "+localityLable+" )");
        } else {
            holder.ward_tv.setText(detailedEstimateEntity.getWard() +" ( "+ wardLable+" ) ");
        }

        holder.winCode_tv.setText(detailedEstimateEntity.getWinCode());

        if (detailedEstimateEntity.isAdminSanctionedWork()){
            holder.final_status_tv.setText("Parked at " + SPHelper.getSP(context, "udAsnLabel"));
            holder.final_status_tv.setTextColor(context.getResources().getColor(R.color.blue_button));
        }
        if (!detailedEstimateEntity.isAdminSanctioned()) {
            holder.final_status_tv.setText("Waiting for " + SPHelper.getSP(context,"adminSanctionLabel"));
            holder.final_status_tv.setTextColor(context.getResources().getColor(R.color.blue_button));
        } else if(!detailedEstimateEntity.isTechnicalSanctioned()) {
            holder.final_status_tv.setText("Waiting for " + SPHelper.getSP(context,"technicalSanctionLabel"));
            holder.final_status_tv.setTextColor(context.getResources().getColor(R.color.land_registration));
        }else if(detailedEstimateEntity.isTechnicalSanctioned()){
            holder.final_status_tv.setText(SPHelper.getSP(context,"technicalSanctionLabel")+" Approved");
            holder.final_status_tv.setTextColor(context.getResources().getColor(R.color.green_button));
        }

        holder.title_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = Integer.parseInt(v.getTag().toString());
                Utils.showContentDialog(context, detailEstimatesList.get(position).getWorkName());
            }
        });
        convertView.setBackgroundResource(R.color.background);

       /* if (detailedEstimateEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }*/
        Utils.changeLableName(context,(ViewGroup)convertView);

        return convertView;
    }

    static class ViewHolder {
        private TextView title_tv;
        private TextView detailedEstimateNumber_tv;
        private TextView mainCategory_tv;
        private TextView ulb_tv,ward_tv;
        private TextView final_status_tv;
        private TextView ecvValue_tv;
        private TextView modifiedBy_tv;
        private TextView modifiedAt_tv;
        private TextView estimate_tv;
        private TextView winCode_tv;
    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            detailEstimatesList.clear();
            detailEstimatesList.addAll(allDetailedEstimatesList);
            if (filter != null && filter.size() != 0) {
                applyFilter(filter);
            }
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            detailEstimatesList.clear();
            detailEstimatesList.addAll(allDetailedEstimatesList);
        }

        if (searchText.length() != 0) {
            List<DetailedEstimationsListEntity> tempDetailEstimations = new ArrayList<>();

            for (DetailedEstimationsListEntity entity : detailEstimatesList) {
                if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getModifiedByEmployeeName() !=null && entity.getModifiedByEmployeeName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getModifiedByDesignation() !=null && entity.getModifiedByDesignation().toLowerCase(Locale.getDefault()).contains(searchText)
                        ||entity.getWard()!=null && entity.getWard().toLowerCase(Locale.getDefault()).contains(searchText)
                        ||entity.getMainCategory()!=null && entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempDetailEstimations.add(entity);
                }
            }

            detailEstimatesList.clear();
            detailEstimatesList.addAll(tempDetailEstimations);
        } else if (filter != null && filter.size() != 0) {
            applyFilter(filter);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {
        // We have to do this because we will do filter on search data not doing filter on filter data again
        String FILTER = "filter";
        if (prevOperation.equals(FILTER)) {
            detailEstimatesList.clear();
            detailEstimatesList.addAll(allDetailedEstimatesList);
            if (searchText.length() != 0) {
                search(searchText);
            }
        }

        prevOperation = FILTER;

        this.filter = filter;
        // If there is no searchText we need to apply filter on all works
        if (searchText == null || searchText.length() == 0) {
            detailEstimatesList.clear();
            detailEstimatesList.addAll(allDetailedEstimatesList);
        }

        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {
            ArrayList<String> workType = null;
            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }

            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            List<DetailedEstimationsListEntity> detailLineEstimationsList = new ArrayList<>();
            for (DetailedEstimationsListEntity entity : detailEstimatesList) {
                if(!loginDetails.isSuperAdmin()) {
                    if ((workType.size() == 0 || workType.contains(entity.getMainCategory()))) {
                        detailLineEstimationsList.add(entity);
                    }
                }else{
                    if ((workType.size() == 0 || workType.contains(entity.getMainCategory()))) {
                        detailLineEstimationsList.add(entity);
                    }
                }
            }

            detailEstimatesList.clear();
            detailEstimatesList.addAll(detailLineEstimationsList);
        }
        // This will apply when there is no filter
        else if (searchText.length() != 0) {
            search(searchText);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (detailEstimatesList == null || detailEstimatesList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }

    public void clearFilter() {
        detailEstimatesList.clear();
        detailEstimatesList.addAll(allDetailedEstimatesList);
        notifyDataSetChanged();
        modifyVisibility();
    }
}
