package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.fragments.AllTabsViewFragment;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.fragments.LOAApproveView_Updated;
import com.leadwinner.gpms_upsida.fragments.LOAIssuedViewFragment;
import com.leadwinner.gpms_upsida.fragments.WorkOrderView;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * The type Verify loa issued list adapter.
 */
public class VerifyLOAIssuedListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ProcurementListEntity> allProcutrmentList;
    private final TextView msg_tv;
    private List<ProcurementListEntity> procurementsList;
    private String prevOperation = "";
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;



    /**
     * Instantiates a new Verify loa issued list adapter.
     *
     * @param context         the context
     * @param procurementList the procurement list
     * @param msg_tv          the msg tv
     */
    public VerifyLOAIssuedListAdapter(Context context, List<ProcurementListEntity> procurementList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.procurementsList = procurementList;
        allProcutrmentList = new ArrayList<>(procurementList.size());
        allProcutrmentList.addAll(procurementList);
        this.context = context;
        this.msg_tv = msg_tv;
    }

    @Override
    public int getCount() {
        return procurementsList.size();
    }

    @Override
    public Object getItem(int position) {
        return procurementsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final ProcurementListEntity procurementListEntity = (ProcurementListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.procurements_list_item, null);
            holder = new ViewHolder();
            holder.workName_tv = convertView.findViewById(R.id.work_name_tv);
            holder.mainCategory_tv = convertView.findViewById(R.id.main_category_tv);
            holder.winCode_tv = convertView.findViewById(R.id.wincode_tv);
            holder.ward_tv = convertView.findViewById(R.id.ward_tv);
            holder.methodOfExecution_tv = convertView.findViewById(R.id.method_of_execution_tv);
            holder.contractor_name_tv = convertView.findViewById(R.id.contractor_name_tv);
            holder.generate_loa_btn = convertView.findViewById(R.id.generate_loa_btn);
            holder.procurement_tl = convertView.findViewById(R.id.procurement_tl);
            holder.snapshot_btn = convertView.findViewById(R.id.snapshot_btn);
            holder.all_views_btn = convertView.findViewById(R.id.all_views_btn);
            holder.senderTabler = convertView.findViewById(R.id.senderTr);
            holder.receiverTabler = convertView.findViewById(R.id.receiverTr);
            holder.current_status_tv = convertView.findViewById(R.id.current_status_tv);
            holder.modified_at = convertView.findViewById(R.id.modified_at);
            holder.rootLayout = convertView.findViewById(R.id.rootLayout);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.workName_tv.setTag(position);
        holder.generate_loa_btn.setTag(position);
        holder.procurement_tl.setTag(position);
        holder.snapshot_btn.setTag(position);
        holder.all_views_btn.setTag(position);

        holder.workName_tv.setText(procurementListEntity.getWorkName());
        holder.mainCategory_tv.setText(procurementListEntity.getMainCategory());
        holder.winCode_tv.setText(procurementListEntity.getWinCode());
        holder.contractor_name_tv.setText(procurementListEntity.getContractorName());
        holder.generate_loa_btn.setText(R.string.viewloa);
        holder.generate_loa_btn.setBackgroundColor(context.getResources().getColor(R.color.orange_button));
        holder.snapshot_btn.setVisibility(View.GONE);

        String wardLable, localityLable;
        wardLable = SPHelper.getSP(context, "wardLableName");
        localityLable = SPHelper.getSP(context, "localityLableName");
        if (procurementListEntity.getWorkModifiedAt() != 0) {
            holder.modified_at.setText(DateAndTimeUtils.getFormattedDateTime(new Date(procurementListEntity.getWorkModifiedAt())));
        } else {
            holder.modified_at.setText("-");
        }
        if (procurementListEntity.getLocality() != null) {
            holder.ward_tv.setText(MessageFormat.format("{0} ( {1} ) - {2} ( {3} )", procurementListEntity.getWard(), wardLable, procurementListEntity.getLocality(), localityLable));
        } else {
            holder.ward_tv.setText(MessageFormat.format("{0} ( {1} ) ", procurementListEntity.getWard(), wardLable));
        }

        holder.methodOfExecution_tv.setText(procurementListEntity.getModeOfAllotment());
        // holder.ulbname_tv.setText(procurementListEntity.getUlbName());
        try {
            holder.workName_tv.setOnClickListener(v -> {
                int position13 = Integer.parseInt(v.getTag().toString());
                Utils.showContentDialog(context, procurementsList.get(position13).getWorkName());
            });
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }


        if ((procurementsList.get(position).isLOAApproved() ||
                !Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name()))
                && Utils.isEnabled(context, Utils.MODULES.WO)
                && !Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
            holder.generate_loa_btn.setText(context.getString(R.string.create_workorder));
            holder.generate_loa_btn.setVisibility(View.VISIBLE);
        } else {
            if (procurementListEntity.getNextApproverEmployeeId() == null ||
                    !procurementListEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
                holder.generate_loa_btn.setVisibility(View.GONE);
            } else {
                if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name()) && !procurementsList.get(position).isLOAApproved()) {
                    holder.generate_loa_btn.setVisibility(View.VISIBLE);
                    holder.generate_loa_btn.setText(R.string.verifyloa);
                } else if (procurementsList.get(position).isLOAApproved()) {

                    if (Utils.isEnabled(context, Utils.MODULES.WO)) {
                        holder.generate_loa_btn.setVisibility(View.VISIBLE);
                        holder.generate_loa_btn.setText(context.getString(R.string.create_workorder));
                        if (!Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
                            holder.generate_loa_btn.setVisibility(View.VISIBLE);

                        }

                    } else {

                        holder.generate_loa_btn.setVisibility(View.GONE);

                    }


                } else {
                    holder.generate_loa_btn.setVisibility(View.GONE);

                }
            }


        }


        // holder.ulbname_tv.setText(procurementListEntity.getUlbName());
        try {
            holder.all_views_btn.setOnClickListener(v -> {
                Fragment fragment = new AllTabsViewFragment();
                Bundle bundle = new Bundle();
                bundle.putString("detailEstimatedId", "");
                int position12 = Integer.parseInt(v.getTag().toString());
                ((MainActivity) context).setAllStagesWorkWincode(procurementsList.get(position12).getWinCode());
                ((MainActivity) context).setProcurementCreated(true);
                ((MainActivity) context).setType(5);
                fragment.setArguments(bundle);
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            });
            holder.rootLayout.setOnClickListener(v -> {
                Fragment fragment = new LOAApproveView_Updated();
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                Bundle bundle = new Bundle();
                bundle.putDouble("estimatedAmount", procurementsList.get(position).getEstimatedAmount());
                bundle.putString("win_code", procurementsList.get(position).getWinCode());
                if (procurementsList.get(position).getLoaTemplateId() != 0)
                    bundle.putString("loaTemplateId", Integer.toString(procurementsList.get(position).getLoaTemplateId()));
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            });


            holder.generate_loa_btn.setOnClickListener(v -> {
                Fragment fragment;

                Bundle bundle = new Bundle();
                if (!procurementsList.get(position).isLOAApproved()) {
                    fragment = new LOAIssuedViewFragment();
                    bundle.putBoolean("isFromList", true);
                } else {
                    if (holder.generate_loa_btn.getText().toString().equals(context.getString(R.string.create_workorder))) {
                        if (!Utils.getPermission2(context, Utils.PERMISSION_MOB_WO_CREATE)) {
                            Toast.makeText(context, context.getString(R.string.permission_denied), Toast.LENGTH_SHORT).show();
                            return;
                        }
                    }
                    fragment = new WorkOrderView();
                    bundle.putBoolean("isFromList", false);
                    bundle.putBoolean("isForWOCreate", true);

                }

                int position1 = Integer.parseInt(v.getTag().toString());
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                bundle.putString("win_code", procurementsList.get(position1).getWinCode());
                bundle.putDouble("estimatedAmount", procurementsList.get(position1).getEstimatedAmount());
                bundle.putBoolean("isLOAApproved", procurementsList.get(position1).isLOAApproved());
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();

            });


        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        if (procurementsList.get(position).isLOAApproved()) {
            try {
                TableRow tr = (TableRow) holder.modified_at.getParent();
                if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.WO.name())) {
                    tr.setVisibility(View.VISIBLE);
                } else {
                    tr.setVisibility(View.GONE);
                }
            } catch (Exception e) {
                e.printStackTrace();

            }
            HideDataUtils.hideData(context, holder.current_status_tv, null, Utils.ApprovalStages.WO.name(), procurementListEntity.getCurrentApproverEmployeeName(), procurementListEntity.getCurrentApproverDesignation(), procurementListEntity.getCurrentStatus(), true);
            HideDataUtils.hideData(context, null, holder.senderTabler, Utils.ApprovalStages.WO.name(), procurementListEntity.getCurrentApproverEmployeeName(), procurementListEntity.getCurrentApproverDesignation(), procurementListEntity.getCurrentStatus(), false);
            HideDataUtils.hideData(context, null, holder.receiverTabler, Utils.ApprovalStages.WO.name(), procurementListEntity.getNextApproverEmployee(), procurementListEntity.getNextApproverDesignation(), procurementListEntity.getCurrentStatus(), false);
        } else {
            try {
                TableRow tr = (TableRow) holder.modified_at.getParent();
                if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())) {
                    tr.setVisibility(View.VISIBLE);
                } else {
                    tr.setVisibility(View.GONE);
                }
            } catch (Exception e) {
                e.printStackTrace();

            }
            HideDataUtils.hideData(context, holder.current_status_tv, null, Utils.ApprovalStages.LOA.name(), procurementListEntity.getCurrentApproverEmployeeName(), procurementListEntity.getCurrentApproverDesignation(), procurementListEntity.getCurrentStatus(), true);
            HideDataUtils.hideData(context, null, holder.senderTabler, Utils.ApprovalStages.LOA.name(), procurementListEntity.getCurrentApproverEmployeeName(), procurementListEntity.getCurrentApproverDesignation(), procurementListEntity.getCurrentStatus(), false);
            HideDataUtils.hideData(context, null, holder.receiverTabler, Utils.ApprovalStages.LOA.name(), procurementListEntity.getNextApproverEmployee(), procurementListEntity.getNextApproverDesignation(), procurementListEntity.getCurrentStatus(), false);

        }

        Utils.changeLableName(context, (ViewGroup) convertView);
        Utils.addFileNumberUI(context, procurementListEntity.getWinCode(), procurementListEntity.getFileNumber(), (ViewGroup) convertView, 1, true, true, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);

        return convertView;
    }

    /**
     * Search.
     *
     * @param search the search
     */
    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            procurementsList.clear();
            procurementsList.addAll(allProcutrmentList);
            if (filter != null && filter.size() != 0) {
                applyFilter(filter);
            }
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            procurementsList.clear();
            procurementsList.addAll(allProcutrmentList);
        }

        if (searchText.length() != 0) {
            List<ProcurementListEntity> tempProcurementList = new ArrayList<>();
            for (ProcurementListEntity entity : procurementsList) {
                if (entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getModeOfAllotment().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWard() != null && entity.getWard().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempProcurementList.add(entity);
                }
            }

            procurementsList.clear();
            procurementsList.addAll(tempProcurementList);
        }

        // This will apply filter if there is no search
        else if (filter != null && filter.size() != 0) {
            applyFilter(filter);
        }
        notifyDataSetChanged();
        modifyVisibility();
    }

    /**
     * Apply filter.
     *
     * @param filter the filter
     */
    public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {
        // We have to do this because we will do filter on search data not doing filter on filter data again
        String FILTER = "filter";
        if (prevOperation.equals(FILTER)) {
            procurementsList.clear();
            procurementsList.addAll(allProcutrmentList);
            if (searchText.length() != 0) {
                search(searchText);
            }
        }

        prevOperation = FILTER;

        this.filter = filter;
        // If there is no searchText we need to apply filter on all works
        if (searchText == null || searchText.length() == 0) {
            procurementsList.clear();
            procurementsList.addAll(allProcutrmentList);
        }

        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {
            ArrayList<String> workType = null;


            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }


            List<ProcurementListEntity> tempProcurementListEntities = new ArrayList<>();
            for (ProcurementListEntity entity : procurementsList) {

                if ((workType.size() == 0 || workType.contains(entity.getMainCategory()))) {
                    tempProcurementListEntities.add(entity);
                }
            }

            procurementsList.clear();
            procurementsList.addAll(tempProcurementListEntities);
        }
        // This will apply when there is no filter
        else if (searchText.length() != 0) {
            search(searchText);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (procurementsList == null || procurementsList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }

    /**
     * Clear filter.
     */
    public void clearFilter() {
        procurementsList.clear();
        procurementsList.addAll(allProcutrmentList);
        notifyDataSetChanged();
        modifyVisibility();
    }

    /**
     * Update.
     *
     * @param procurementListEntities the procurement list entities
     */
    public void update(List<ProcurementListEntity> procurementListEntities) {
        this.procurementsList = procurementListEntities;
        notifyDataSetChanged();
    }

    /**
     * The type View holder.
     */
    static class ViewHolder {
        private TextView mainCategory_tv;
        private TextView winCode_tv;
        private TextView workName_tv;
        private TextView methodOfExecution_tv;
        private TextView current_status_tv;
        private TextView modified_at;
        private TextView contractor_name_tv, ward_tv;
        private TextView generate_loa_btn, snapshot_btn, all_views_btn;
        private LinearLayout procurement_tl;
        private LinearLayout senderTabler;
        private LinearLayout receiverTabler;
        private LinearLayout rootLayout;

    }
}



