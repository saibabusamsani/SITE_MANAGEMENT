package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkStagesListEntity;
import com.leadwinner.gpms_upsida.fragments.AllTabsViewFragment;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.fragments.RecalledHistoryFragment;
import com.leadwinner.gpms_upsida.fragments.WorkStageActivityLogsFragment;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by Lopamudra on 21/12/2017.
 */
public class WorkStagesListAdapter extends BaseAdapter implements View.OnClickListener {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<WorkStagesListEntity> workStageList;
    private final List<WorkStagesListEntity> allWorkStageList;
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private final TextView msg_tv;
    private String prevOperation = "";
    private boolean isAdminSanctionedWork;

    public WorkStagesListAdapter(Context context, List<WorkStagesListEntity> worksList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.workStageList = worksList;
        allWorkStageList = new ArrayList<>(worksList.size());
        allWorkStageList.addAll(worksList);
        this.context = context;
        this.msg_tv = msg_tv;
    }

    @Override
    public int getCount() {
        return workStageList.size();
    }

    @Override
    public Object getItem(int position) {
        return workStageList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        WorkStagesListEntity workEntity = (WorkStagesListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.work_stages_adapter_items, null);
            holder = new ViewHolder();
            holder.work_name_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.current_status_tv = (TextView) convertView.findViewById(R.id.current_status_tv);
            holder.scheme_tv = (TextView) convertView.findViewById(R.id.scheme_tv);
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.main_category_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.next_approver_tv = (TextView) convertView.findViewById(R.id.next_approver_tv);
            holder.view_tv = (TextView) convertView.findViewById(R.id.view_tv);
            holder.activity_logs_tv = (TextView) convertView.findViewById(R.id.activity_logs_tv);
            holder.next_approval_ll=(LinearLayout)convertView.findViewById(R.id.next_approval_ll);
            holder.tv_recall_history = (TextView)convertView.findViewById(R.id.tv_recall_history);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if(workEntity.isHasRecallHistory()){
            holder.tv_recall_history.setVisibility(View.VISIBLE);
        }else {
            holder.tv_recall_history.setVisibility(View.INVISIBLE);
        }

        holder.work_name_tv.setText(workEntity.getWorkName());
        holder.wincode_tv.setText(workEntity.getWinCode());
        holder.main_category_tv.setText(workEntity.getMainCategory());
        if (workEntity.getStatus() != null) {
            holder.status_tv.setText(" " + workEntity.getStatus());
        } else {
            holder.status_tv.setText("NOT STARTED");
        }
        if (workEntity.getScheme() != null) {
            holder.scheme_tv.setText(workEntity.getScheme());
        } else {
            holder.scheme_tv.setText(" - ");
        }

        if (workEntity.getType() == 0&&Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.IPWA.name())&&!workEntity.isInPrincipleWorkApproved()) {
            holder.current_status_tv.setText("Pending at "+SPHelper.getSP(context,"inPrincipalWorkApprovalLabel"));
            holder.next_approval_ll.setVisibility(View.VISIBLE);
            holder.activity_logs_tv.setVisibility(View.VISIBLE);
            if (workEntity.getDeNextApproverName()!=null)
            {
                holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
            }else
            {
                holder.next_approver_tv.setText(" - ");
            }
        }else  if (workEntity.getType() == 0&&Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.IPWA.name())&&workEntity.isInPrincipleWorkApproved()) {
            holder.current_status_tv.setText("Waiting for Inception/"+SPHelper.getSP(context,"estimationLabel")+" Creation");
            holder.next_approver_tv.setText(" - ");
            holder.next_approval_ll.setVisibility(View.GONE);
            holder.activity_logs_tv.setVisibility(View.INVISIBLE);
        }
        else if (workEntity.getType() == 1 && !workEntity.isInceptionApproved()) {
            holder.current_status_tv.setText("Pending at Inception");
            holder.next_approver_tv.setText(" - ");
            holder.activity_logs_tv.setVisibility(View.INVISIBLE);
            holder.next_approval_ll.setVisibility(View.VISIBLE);
                if (workEntity.getDeNextApproverName()!=null)
                {
                    holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                }else
                {
                    holder.next_approver_tv.setText(" - ");
                }
            } else if (workEntity.getType() == 1 && workEntity.isInceptionApproved()) {
            holder.current_status_tv.setText("Waiting for "+SPHelper.getSP(context,"estimationLabel")+" Creation");
            holder.next_approver_tv.setText(" - ");
            holder.next_approval_ll.setVisibility(View.VISIBLE);
                if (workEntity.getDeNextApproverName()!=null)
                {
                    holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                }else
                {
                    holder.next_approver_tv.setText(" - ");
                }
                holder.activity_logs_tv.setVisibility(View.INVISIBLE);
        } else if (workEntity.getType() == 2) {
            holder.current_status_tv.setText("Waiting for  "+SPHelper.getSP(context, "detailedEstimateLabelName")+" Generate/Creation");
            holder.next_approval_ll.setVisibility(View.GONE);
            holder.next_approver_tv.setText(" - ");
            holder.activity_logs_tv.setVisibility(View.INVISIBLE);

            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.EST.name())&&!workEntity.isEstimationApproved())
            {
                holder.current_status_tv.setText("Pending at "+SPHelper.getSP(context,"estimationLabel"));
                holder.next_approval_ll.setVisibility(View.VISIBLE);
                holder.activity_logs_tv.setVisibility(View.VISIBLE);
                if (workEntity.getDeNextApproverName()!=null)
                {
                    holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                }else
                {
                    holder.next_approver_tv.setText(" - ");
                }
            }
        } else if (workEntity.getType() == 3) {
            if (!workEntity.isAdminSanctioned() && !workEntity.isAdminSanctionedWork()) {
                holder.current_status_tv.setText("Waiting for " + SPHelper.getSP(context,"adminSanctionLabel"));
                if(workEntity.getDeNextApproverName()!=null) {
                    holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                    holder.next_approval_ll.setVisibility(View.VISIBLE);
                }else{
                    holder.next_approver_tv.setText(" - ");
                    holder.next_approval_ll.setVisibility(View.GONE);
                }
            } else if (!workEntity.isAdminSanctioned() && workEntity.isAdminSanctionedWork()) {
                holder.current_status_tv.setText("Waiting for " + SPHelper.getSP(context,"udAsnLabel"));
                if(workEntity.getDeNextApproverName()!=null) {
                    holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                    holder.next_approval_ll.setVisibility(View.VISIBLE);
                }else{
                    holder.next_approver_tv.setText(" - ");
                    holder.next_approval_ll.setVisibility(View.GONE);
                }
            }else if (workEntity.isAdminSanctioned() && !workEntity.isTechnicalSanctioned() && !workEntity.isAdminSanctionedWork()) {
                holder.current_status_tv.setText("Waiting for " + SPHelper.getSP(context,"technicalSanctionLabel"));
                if(workEntity.getDeNextApproverName()!=null) {
                    holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                    holder.next_approval_ll.setVisibility(View.VISIBLE);
                }else{
                    holder.next_approver_tv.setText(" - ");
                    holder.next_approval_ll.setVisibility(View.GONE);
                }

            } else if (workEntity.isAdminSanctionedWork() && workEntity.isAdminSanctioned()) {
                holder.current_status_tv.setText("Received " + SPHelper.getSP(context, "udAsnLabel"));
                if(workEntity.getDeNextApproverName()!=null) {
                    holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                    holder.next_approval_ll.setVisibility(View.VISIBLE);
                }else{
                    holder.next_approver_tv.setText(" - ");
                    holder.next_approval_ll.setVisibility(View.GONE);
                }
            } else if (workEntity.isTechnicalSanctioned() && !workEntity.isSentForNominationApproval()) {
                holder.current_status_tv.setText( ""+ SPHelper.getSP(context,"technicalSanctionLabel")+" and waiting for Procurement");
                if(workEntity.getNextApproverToGenerateProcurementEmployeeName()!=null) {
                    holder.next_approval_ll.setVisibility(View.VISIBLE);
                    holder.next_approver_tv.setText(" " + workEntity.getNextApproverToGenerateProcurementEmployeeName() + "\n"
                            + workEntity.getNextApproverToGenerateProcurementDesignation());
                }else{
                    holder.next_approval_ll.setVisibility(View.GONE);
                    holder.next_approver_tv.setText(" - ");
                }
            }else if (workEntity.isTechnicalSanctioned() && workEntity.isSentForNominationApproval()) {
                holder.current_status_tv.setText(""+ SPHelper.getSP(context,"technicalSanctionLabel")+" and Pending at Nomination");
                if(workEntity.getProcurementNextApproverName()!=null) {
                    holder.next_approval_ll.setVisibility(View.VISIBLE);
                    holder.next_approver_tv.setText(" " + workEntity.getProcurementNextApproverName() + "\n"
                            + workEntity.getProcurementNextApproverDesignation());
                }else{
                    holder.next_approval_ll.setVisibility(View.GONE);
                    holder.next_approver_tv.setText(" - ");
                }
            }
            holder.activity_logs_tv.setVisibility(View.VISIBLE);
        } else if (workEntity.getType() == 4) {
            if (!workEntity.isProcurementCreated()) {
                if (!workEntity.isSentForTechnicalEvalutionApproval()) {
                    holder.current_status_tv.setText("Waiting for Technical Evalution");
                } else if (!workEntity.isTechnicalEvalutionStageCompleted()) {
                    holder.current_status_tv.setText("Pending At Technical Evalution");
                } else if (workEntity.isTechnicalEvalutionStageCompleted() && !workEntity.isSentForFinancialBidApproval()) {
                    holder.current_status_tv.setText("Waiting for Financial Bidding");
                } else if (workEntity.isSentForFinancialBidApproval() && !workEntity.isFinancialBidStageCompleted()) {
                    holder.current_status_tv.setText("Pending At Financial Bidding");
                } else if (workEntity.isFinancialBidStageCompleted()) {
                    holder.current_status_tv.setText("Financial Bid completed and waiting for Tender Details");
                }
                if(workEntity.getProcurementNextApproverName()!=null) {
                    holder.next_approval_ll.setVisibility(View.VISIBLE);
                    holder.next_approver_tv.setText("" + workEntity.getProcurementNextApproverName() + "\n" + workEntity.getProcurementNextApproverDesignation());
                }else{
                    holder.next_approval_ll.setVisibility(View.GONE);
                    holder.next_approver_tv.setText(" - ");
                }
            } else if (workEntity.isProcurementCreated()) {
                holder.current_status_tv.setText("Waiting for LOA");
                if(workEntity.getLoaCreatedByEmployeeName()!=null) {
                    holder.next_approval_ll.setVisibility(View.VISIBLE);
                    holder.next_approver_tv.setText(" " + workEntity.getLoaCreatedByEmployeeName() + "\n"
                            + workEntity.getLoaCreatedByDesignation());
                }else{
                    holder.next_approval_ll.setVisibility(View.GONE);
                    holder.next_approver_tv.setText(" - ");
                }
            }
            holder.activity_logs_tv.setVisibility(View.VISIBLE);
        }
        else if (workEntity.getType()==5)
        {
            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())&&!workEntity.isLOAApproved())
            {
                holder.current_status_tv.setText("Pending at LOA");
                holder.next_approval_ll.setVisibility(View.VISIBLE);
                holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                holder.activity_logs_tv.setVisibility(View.VISIBLE);

            } else if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())&&workEntity.isLOAApproved())
            {
                holder.current_status_tv.setText("Pending at "+context.getString(R.string.work_order)+" Create");
                holder.next_approval_ll.setVisibility(View.VISIBLE);
                holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                holder.activity_logs_tv.setVisibility(View.VISIBLE);

            }
        } else if (workEntity.getType()==6)
        {
            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())&&!workEntity.isWoApproved())
            {
                holder.current_status_tv.setText("Pending at "+context.getString(R.string.work_order));
                holder.activity_logs_tv.setVisibility(View.VISIBLE);

            }else if (workEntity.isWoApproved()){
                holder.current_status_tv.setText("Pending at "+context.getString(R.string.agreement_details));
                holder.activity_logs_tv.setVisibility(View.VISIBLE);

            }
            if(workEntity.getDeNextApproverName()!=null) {
                holder.next_approval_ll.setVisibility(View.VISIBLE);
                holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
            }else{
                holder.next_approval_ll.setVisibility(View.GONE);
                holder.next_approver_tv.setText(" - ");
            }
        }  else if (workEntity.getType()==9 && !workEntity.isNitCompleted())
        {

                holder.current_status_tv.setText("Pending at NIT Condition");
                 holder.activity_logs_tv.setVisibility(View.VISIBLE);
                if(workEntity.getDeNextApproverName()!=null) {
                holder.next_approval_ll.setVisibility(View.VISIBLE);
                holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
            }else{
                holder.next_approval_ll.setVisibility(View.GONE);
                holder.next_approver_tv.setText(" - ");
            }

        }else if (workEntity.getType()==9 && workEntity.isNitCompleted())
        {

                holder.current_status_tv.setText("Pending at TES");
                holder.next_approval_ll.setVisibility(View.VISIBLE);
                holder.next_approver_tv.setText("" + workEntity.getDeNextApproverName() + "\n" + workEntity.getDeNextApproverDesignation());
                holder.activity_logs_tv.setVisibility(View.VISIBLE);


        }else {
            if (workEntity.getStatus() != null) {
                holder.current_status_tv.setText(" "+ workEntity.getStatus());
            } else {
                holder.current_status_tv.setText(" - ");
            }
            holder.next_approval_ll.setVisibility(View.GONE);
            holder.next_approver_tv.setText(" - ");
            holder.activity_logs_tv.setVisibility(View.VISIBLE);
        }
        holder.view_tv.setTag(position);
        holder.view_tv.setOnClickListener(this);
        holder.work_name_tv.setTag(position);
        holder.work_name_tv.setOnClickListener(this);
        holder.activity_logs_tv.setTag(position);
        holder.activity_logs_tv.setOnClickListener(this);
        holder.tv_recall_history.setTag(position);
        holder.tv_recall_history.setOnClickListener(this);

        if (Utils.getPermission2(context,Utils.PERMISSION_MOB_WORK_SEARCH_VIEW))
        {
            holder.view_tv.setVisibility(View.VISIBLE);
        }else
        {
            holder.view_tv.setVisibility(View.GONE);


        }

        Utils.addFileNumberUI(context, workEntity.getWinCode(), workEntity.getFileNumber(), (ViewGroup) convertView, 1, true, true, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);



        return convertView;
    }

    static class ViewHolder {
        private TextView work_name_tv, current_status_tv, scheme_tv, wincode_tv, main_category_tv,
                status_tv, next_approver_tv, view_tv,activity_logs_tv,tv_recall_history;
        private LinearLayout next_approval_ll;
    }

    @Override
    public void onClick(final View v) {
        final WorkStagesListEntity entity = workStageList.get((Integer) v.getTag());
        Fragment fragment = null;
        ((MainActivity) context).setAllStagesWorkWincode(entity.getWinCode());
        ((MainActivity) context).setProcurementCreated(entity.isProcurementCreated());

        switch (v.getId()) {
            case R.id.view_tv:
                Bundle bundle = new Bundle();
                bundle.putBoolean("isAdminSanctionedWork", entity.isAdminSanctionedWork());
                bundle.putBoolean("isPreliminaryEstimate", entity.isPreliminaryEstimate());
                fragment = new AllTabsViewFragment();
                fragment.setArguments(bundle);

                    ((MainActivity) context).setType(entity.getType());
                    ((MainActivity) context).setHasRecallHistory(entity.isHasRecallHistory());
                    ((MainActivity) context).setTechnicalEvalutionStageCompleted(entity.isTechnicalEvalutionStageCompleted());
                    ((MainActivity) context).setFinancialBidStageCompleted(entity.isFinancialBidStageCompleted());

                    ((MainActivity) context).setSentForTechnicalEvalutionApproval(entity.isSentForTechnicalEvalutionApproval());
                    ((MainActivity) context).setSentForFinancialBidApproval(entity.isSentForFinancialBidApproval());
                    ((MainActivity) context).setSentForNominationApproval(entity.isSentForNominationApproval());



                break;
            case R.id.work_name_tv:
                Utils.showContentDialog(context, entity.getWorkName());
                break;
            case R.id.activity_logs_tv:
                fragment = new WorkStageActivityLogsFragment();
                break;
            case R.id.tv_recall_history:
                fragment = new RecalledHistoryFragment();
                break;
        }

        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            workStageList.clear();
            workStageList.addAll(allWorkStageList);
            if (filter != null && filter.size() != 0) {
                applyFilter(filter);
            }
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            workStageList.clear();
            workStageList.addAll(allWorkStageList);
        }

        // This will apply search on the works list data.
        if (searchText.length() != 0) {
            List<WorkStagesListEntity> tempWorkList = new ArrayList<>();
            for (WorkStagesListEntity entity : workStageList) {
                if (entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText)
                       /* || entity.getDistrict().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getVillage().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getMandal().toLowerCase(Locale.getDefault()).contains(searchText)*/) {
                    tempWorkList.add(entity);
                }
            }

            workStageList.clear();
            workStageList.addAll(tempWorkList);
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
            workStageList.clear();
            workStageList.addAll(allWorkStageList);
            if (searchText.length() != 0) {
                search(searchText);
            }
        }

        prevOperation = FILTER;

        this.filter = filter;

        // If there is no searchText we need to apply filter on all works
        if (searchText == null || searchText.length() == 0) {
            workStageList.clear();
            workStageList.addAll(allWorkStageList);
        }

        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {
            ArrayList<String> statusId = null;
            ArrayList<String> workType = null;


            if (filter.get(FilterFragment.STATUS) != null) {
                statusId = filter.get(FilterFragment.STATUS);
            }
            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }


            List<WorkStagesListEntity> tempWorkList = new ArrayList<>();
            for (WorkStagesListEntity entity : workStageList) {

                // TODO: 9/19/2018
                /*if ((workType.size() == 0 || workType.contains(entity.getMainCategory())) &&
                        (statusId.size() == 0 || statusId.contains(entity.getStatusId() + "")) *//* &&
                        (district.size() == 0 || district.contains(entity.getDistrict()))*//*) {
                    tempWorkList.add(entity);
                }*/
            }
            workStageList.clear();
            workStageList.addAll(tempWorkList);
        }
        // This will apply when there is no filter
        else if (searchText.length() != 0) {
            search(searchText);
        }


        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (workStageList == null || workStageList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }

}
