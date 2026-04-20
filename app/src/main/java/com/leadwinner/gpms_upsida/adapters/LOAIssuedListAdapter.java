package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.fragments.LOAApproveView_Updated;
import com.leadwinner.gpms_upsida.fragments.LOAIssuedViewFragment;
import com.leadwinner.gpms_upsida.fragments.LOASnapshot;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * The type Loa issued list adapter.
 */
public class LOAIssuedListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ProcurementListEntity> procurementsList;
    private final List<ProcurementListEntity> allProcutrmentList;
    private final TextView msg_tv;
    private String prevOperation = "";
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;

	/**
	 * Instantiates a new Loa issued list adapter.
	 *
	 * @param context         the context
	 * @param procurementList the procurement list
	 * @param msg_tv          the msg tv
	 */
	public LOAIssuedListAdapter(Context context, List<ProcurementListEntity> procurementList, TextView msg_tv) {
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

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final ProcurementListEntity procurementListEntity = (ProcurementListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.procurements_list_item, null);
            holder = new ViewHolder();
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.mainCategory_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.methodOfExecution_tv = (TextView) convertView.findViewById(R.id.method_of_execution_tv);
            holder.contractor_name_tv = (TextView) convertView.findViewById(R.id.contractor_name_tv);
            holder.generate_loa_btn = (TextView) convertView.findViewById(R.id.generate_loa_btn);
            holder.procurement_tl = (TableLayout) convertView.findViewById(R.id.procurement_tl);
            holder.snapshot_btn = (TextView) convertView.findViewById(R.id.snapshot_btn);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.workName_tv.setTag(position);
        holder.generate_loa_btn.setTag(position);
        holder.procurement_tl.setTag(position);
        holder.snapshot_btn.setTag(position);

        holder.workName_tv.setText(procurementListEntity.getWorkName());
        holder.mainCategory_tv.setText(procurementListEntity.getMainCategory());
        holder.winCode_tv.setText(procurementListEntity.getWinCode());
        holder.contractor_name_tv.setText(procurementListEntity.getContractorName());
        holder.generate_loa_btn.setText("View LOA");
        holder.generate_loa_btn.setBackgroundColor(context.getResources().getColor(R.color.blue_button));
        holder.snapshot_btn.setVisibility(View.INVISIBLE);

        String wardLable, localityLable;
        wardLable = SPHelper.getSP(context, "wardLableName");
        localityLable = SPHelper.getSP(context, "localityLableName");

        if (procurementListEntity.getLocality() != null) {
            holder.ward_tv.setText(procurementListEntity.getWard() + " ( " + wardLable + " ) - " +
                    procurementListEntity.getLocality() + " ( " + localityLable + " )");
        } else {
            holder.ward_tv.setText(procurementListEntity.getWard() + " ( " + wardLable + " ) ");
        }

        holder.methodOfExecution_tv.setText(procurementListEntity.getModeOfAllotment());
        // holder.ulbname_tv.setText(procurementListEntity.getUlbName());
        try {
            holder.workName_tv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = Integer.parseInt(v.getTag().toString());
                    Utils.showContentDialog(context, procurementsList.get(position).getWorkName());
                }
            });
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

        try {
            holder.procurement_tl.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                }
            });
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

        // holder.ulbname_tv.setText(procurementListEntity.getUlbName());
        try {
            holder.generate_loa_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Fragment fragment = new LOAIssuedViewFragment();
                    int position = Integer.parseInt(v.getTag().toString());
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
                }
            });

            holder.snapshot_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Fragment fragment = new LOASnapshot();
                    int position = Integer.parseInt(v.getTag().toString());
                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    String backStackName = fragment.getClass().getName();
                    transaction.addToBackStack(backStackName);
                    Bundle bundle = new Bundle();
                    bundle.putString("win_code", procurementsList.get(position).getWinCode());
                    fragment.setArguments(bundle);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();
                }
            });
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

      /*  if (procurementListEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }*/

        LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
        if (loginResponseEntity.getDesignationId() == 14) {
            holder.generate_loa_btn.setVisibility(View.VISIBLE);
        }

        Utils.changeLableName(context, (ViewGroup) convertView);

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
            ArrayList<String> wards = null;


            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }

            if (filter.get(FilterFragment.WARD) != null) {
                wards = filter.get(FilterFragment.WARD);
            }


            List<ProcurementListEntity> tempProcurementListEntities = new ArrayList<>();
            for (ProcurementListEntity entity : procurementsList) {

                if ((workType.size() == 0 || workType.contains(entity.getMainCategory())) &&
                        (wards.size() == 0 || wards.contains(entity.getWard() + ""))) {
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
	 * The type View holder.
	 */
	static class ViewHolder {
        private TextView mainCategory_tv;
        private TextView winCode_tv;
        private TextView workName_tv;
        private TextView methodOfExecution_tv;
        private TextView contractor_name_tv, ward_tv;
        private TextView generate_loa_btn, snapshot_btn;
        private TableLayout procurement_tl;
    }
}



