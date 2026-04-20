package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

public class TESListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ProcurementListEntity> lineEstimatesList;
    private final List<ProcurementListEntity> allLineEstimatesList;
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private final TextView msg_tv;
    private String prevOperation = "";
    private String moduleName = "";

    public TESListAdapter(Context context, List<ProcurementListEntity> lineEstimatesList, TextView msg_tv,String moduleName) {
        inflater = LayoutInflater.from(context);
        this.lineEstimatesList = lineEstimatesList;
        allLineEstimatesList = new ArrayList<>(lineEstimatesList.size());
        allLineEstimatesList.addAll(lineEstimatesList);
        this.context = context;
        this.msg_tv = msg_tv;
        this.moduleName = moduleName;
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
        ProcurementListEntity procurementListEntity = (ProcurementListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.tes_list_item, null);
            holder = new ViewHolder();
            holder.title_tv = (TextView) convertView.findViewById(R.id.title_tv);
            holder.ecv_value_tv = (TextView) convertView.findViewById(R.id.ecv_value_tv);
            holder.estimated_amount_tv = (TextView) convertView.findViewById(R.id.estimated_amount_tv);
            holder.mode_of_execution_tv = (TextView) convertView.findViewById(R.id.mode_of_execution_tv);
            holder.current_status_tv = (TextView) convertView.findViewById(R.id.current_status_tv);
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.tr_status = (TableRow) convertView.findViewById(R.id.tr_status);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);

            holder.senderTabler = (LinearLayout) convertView.findViewById(R.id.senderTr);
            holder.receiverTabler =(LinearLayout)  convertView.findViewById(R.id.receiverTr);
            holder.recieiver_tv = (TextView) convertView.findViewById(R.id.receiverTv);
            holder.modified_at = (TextView) convertView.findViewById(R.id.modified_at);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.title_tv.setTag(position);
        holder.title_tv.setText(procurementListEntity.getWorkName());

        holder.winCode_tv.setText(procurementListEntity.getWinCode());
        holder.ecv_value_tv.setText(Utils.getAmount(procurementListEntity.getEstimatedContractValue()) + "");
        holder.estimated_amount_tv.setText(Utils.getAmount(procurementListEntity.getEstimatedAmount()) + "");
        holder.mode_of_execution_tv.setText(procurementListEntity.getModeOfAllotment());

        if (procurementListEntity.isTechnicalEvalutionStageCompleted()
                && procurementListEntity.isSentForTechnicalEvalutionApproval()
                && !procurementListEntity.isSentForFinancialBidApproval()
                && !procurementListEntity.isFinancialBidStageCompleted()) {
            holder.current_status_tv.setText("Pending at opening Financial Bidding");
            holder.tr_status.setVisibility(View.VISIBLE);
        }else if(procurementListEntity.isRecalledForTender()){
            holder.current_status_tv.setText("Pending for Recall");
            holder.tr_status.setVisibility(View.VISIBLE);
        } else if(procurementListEntity.isFinancialBidStageCompleted()
                && procurementListEntity.isTechnicalEvalutionStageCompleted()
                &&!procurementListEntity.isSentForFinancialBidApproval()){
            holder.current_status_tv.setText("Pending for enter Tender Details");
            holder.tr_status.setVisibility(View.VISIBLE);
        } else {
            holder.tr_status.setVisibility(View.VISIBLE);
            holder.current_status_tv.setText(procurementListEntity.getCurrentStatus());
        }
        if (procurementListEntity.getWorkModifiedAt()!=0){
            holder.modified_at.setText(DateAndTimeUtils.getFormattedDateTime(new Date(procurementListEntity.getWorkModifiedAt())));
        }else {
            holder.modified_at.setText("-");
        }

        holder.title_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = Integer.parseInt(v.getTag().toString());
                Utils.showContentDialog(context, lineEstimatesList.get(position).getWorkName());
                Log.w("Postion",""+lineEstimatesList.get(position).getWorkName());
            }
        });

        convertView.setBackgroundResource(R.color.black);
        try{
            TableRow tr=(TableRow) holder.modified_at.getParent();
            if (Utils.isApprovalFlowEnabled(context,moduleName)){
                tr.setVisibility(View.VISIBLE);
            }else { tr.setVisibility(View.GONE);
            }
        }catch (Exception e){
         e.printStackTrace();
        }
        HideDataUtils.hideData(context,holder.current_status_tv,null, moduleName ,procurementListEntity.getCurrentApproverEmployeeName(), procurementListEntity.getCurrentApproverDesignation(), procurementListEntity.getCurrentStatus(),true);
        HideDataUtils.hideData(context,null,holder.senderTabler,moduleName ,procurementListEntity.getCurrentApproverEmployeeName(), procurementListEntity.getCurrentApproverDesignation(), procurementListEntity.getCurrentStatus(),false);
        HideDataUtils.hideData(context,null,holder.receiverTabler,moduleName ,procurementListEntity.getNextApproverEmployee(), procurementListEntity.getNextApproverDesignation(), procurementListEntity.getCurrentStatus(),false);

        Utils.changeLableName(context,(ViewGroup) convertView);

		Utils.addFileNumberUI(context, procurementListEntity.getWinCode(), procurementListEntity.getFileNumber(), (ViewGroup) convertView, 2, true, false, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);


        return convertView;
    }

    static class ViewHolder {
        private TextView title_tv;
        private TextView ecv_value_tv;
        private TextView estimated_amount_tv;
        private TextView mode_of_execution_tv;
        private TextView current_status_tv;
        private TextView winCode_tv;
        private TableRow tr_status;
        private TextView status_tv;
        private TextView recieiver_tv;
        private TextView modified_at;
        private LinearLayout senderTabler;
        private LinearLayout receiverTabler;
    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            lineEstimatesList.clear();
            lineEstimatesList.addAll(allLineEstimatesList);
            if (filter != null && filter.size() != 0) {
                applyFilter(filter);
            }
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            lineEstimatesList.clear();
            lineEstimatesList.addAll(allLineEstimatesList);
        }

        if (searchText.length() != 0) {
            List<ProcurementListEntity> tempLineEstimations = new ArrayList<>();
            for (ProcurementListEntity entity : lineEstimatesList) {
                if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getMainCategory() != null && entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getCurrentApproverDesignation() != null && entity.getCurrentApproverDesignation().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getCurrentApproverEmployeeName() != null && entity.getCurrentApproverEmployeeName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getNextApproverDesignation() != null && entity.getNextApproverDesignation().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getNextApproverEmployee() != null && entity.getNextApproverEmployee().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getCurrentStatus() != null && entity.getCurrentStatus().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWard() != null && entity.getWard().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempLineEstimations.add(entity);
                }
            }

            lineEstimatesList.clear();
            lineEstimatesList.addAll(tempLineEstimations);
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
            lineEstimatesList.clear();
            lineEstimatesList.addAll(allLineEstimatesList);
            if (searchText.length() != 0) {
                search(searchText);
            }
        }

        prevOperation = FILTER;

        this.filter = filter;
        // If there is no searchText we need to apply filter on all works
        if (searchText == null || searchText.length() == 0) {
            lineEstimatesList.clear();
            lineEstimatesList.addAll(allLineEstimatesList);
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

            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            List<ProcurementListEntity> tempLineEstimationsList = new ArrayList<>();
            for (ProcurementListEntity entity : lineEstimatesList) {
                if (!loginDetails.isSuperAdmin()) {
                    if ((workType.size() == 0 || workType.contains(entity.getMainCategory())) &&
                            (wards.size() == 0 || wards.contains(entity.getWard() + ""))) {
                        tempLineEstimationsList.add(entity);
                    }
                } else {
                    if ((workType.size() == 0 || workType.contains(entity.getMainCategory()))) {
                        tempLineEstimationsList.add(entity);
                    }
                }
            }

            lineEstimatesList.clear();
            lineEstimatesList.addAll(tempLineEstimationsList);
        }
        // This will apply when there is no filter
        else if (searchText.length() != 0) {
            search(searchText);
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

    public void clearFilter() {
        lineEstimatesList.clear();
        lineEstimatesList.addAll(allLineEstimatesList);
        notifyDataSetChanged();
        modifyVisibility();
    }
}