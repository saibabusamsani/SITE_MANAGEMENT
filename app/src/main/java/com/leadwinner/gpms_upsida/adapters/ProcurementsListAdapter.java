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
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.fragments.ProcurementDetailedFragment;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by Chandana Dara on 2/6/2017.
 */
public class ProcurementsListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ProcurementListEntity> procurementsList;
    private final List<ProcurementListEntity> allProcutrmentList;
    private String prevOperation = "";
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private final TextView msg_tv;

    public ProcurementsListAdapter(Context context, List<ProcurementListEntity> procurementList, TextView msg_tv) {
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
    public View getView(final int position, View convertView, ViewGroup parent) {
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
            holder.generate_loa_btn=(TextView)convertView.findViewById(R.id.generate_loa_btn);
            holder.procurement_tl=(LinearLayout)convertView.findViewById(R.id.procurement_tl);
            holder.esti_mainLL=(TableRow) convertView.findViewById(R.id.esti_mainLL);
            holder.ec_main_LL=(TableRow) convertView.findViewById(R.id.ec_main_LL);
            holder.all_views_btn=(TextView)convertView.findViewById(R.id.all_views_btn);
            holder.estimate_amount_tv=(TextView)convertView.findViewById(R.id.estimate_amount_tv);
            holder.ecv_tv=(TextView)convertView.findViewById(R.id.ecv_tv);
            holder.senderTr=convertView.findViewById(R.id.senderTr);
            holder.receiverTr=convertView.findViewById(R.id.receiverTr);
            holder.modified_at=convertView.findViewById(R.id.modified_at);
            holder.workModifiedAtTr=convertView.findViewById(R.id.workModifiedAtTr);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.esti_mainLL.setVisibility(View.VISIBLE);
        holder.ec_main_LL.setVisibility(View.VISIBLE);
        holder.senderTr.setVisibility(View.GONE);
        holder.receiverTr.setVisibility(View.GONE);

        holder.workName_tv.setTag(position);
        holder.generate_loa_btn.setTag(position);
        holder.procurement_tl.setTag(position);
        holder.all_views_btn.setVisibility(View.GONE);

        holder.workName_tv.setText(procurementListEntity.getWorkName());
        holder.mainCategory_tv.setText(procurementListEntity.getMainCategory());
        holder.winCode_tv.setText(procurementListEntity.getWinCode());
        holder.estimate_amount_tv.setText(Utils.getAmount(procurementListEntity.getEstimatedAmount()));
        holder.ecv_tv.setText(Utils.getAmount(procurementListEntity.getEstimatedContractValue()));
        holder.contractor_name_tv.setText(procurementListEntity.getContractorName());
        //setting wards and localities in textview
        Utils.displayWardsLocality(context,procurementListEntity.getWard(),procurementListEntity.getLocality(),holder.ward_tv);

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
        holder.workModifiedAtTr.setVisibility(View.GONE);

        try {
            holder.procurement_tl.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    try {
                        boolean ii=Utils.getPermission2(context,Utils.PERMISSION_MOB_PROCUREMENT_VIEW);
                        Log.e("getPermission12",ii+"");
                        if (ii)
                        {
                          //  int position = Integer.parseInt(v.getTag().toString());
                            String winCode = procurementsList.get(position).getWinCode();

                   /* if (procurementsList.get(position).getReadStatus() == DBUtils.INBOX_UNREAD) {
                        Utils.changeReadStatusData(context,winCode,Utils.ReadStatusType.PROCUREMENT);
                    }*/
                            Fragment fragment = new ProcurementDetailedFragment();

                            if (fragment != null) {
                                Bundle bundle = new Bundle();
                                bundle.putString("procurement_id", winCode);
                                bundle.putString("win_code", winCode);
                                fragment.setArguments(bundle);
                                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                                fragmentTransaction.replace(R.id.container, fragment);
                                fragmentTransaction.addToBackStack(fragment.getClass().getName());
                                fragmentTransaction.commit();
                            }
                        } else {
                            Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
                        }
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                }
            });
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        convertView.setBackgroundResource(R.color.background);

     /*   if (procurementListEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }*/

        LoginResponseEntity loginResponseEntity=Utils.getLoginDetails(context);
      /*  if(loginResponseEntity.getDesignationId()== 14){
            holder.generate_loa_btn.setVisibility(View.VISIBLE);
        }*/
        Utils.addFileNumberUI(context, procurementListEntity.getWinCode(), procurementListEntity.getFileNumber(), (ViewGroup) convertView, 1, true, true, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);

        Utils.changeLableName(context,(ViewGroup)convertView);
        return convertView;
    }

    static class ViewHolder {
        private TextView mainCategory_tv;
        private TextView winCode_tv;
        private TextView workName_tv;
        private TextView estimate_amount_tv;
        private TextView ecv_tv;
        private TextView methodOfExecution_tv;
        private TextView modified_at;
        private TextView contractor_name_tv, ward_tv;
        private TextView generate_loa_btn,all_views_btn;
        private LinearLayout procurement_tl;
        private TableRow esti_mainLL;
        private TableRow ec_main_LL;
        private TableRow workModifiedAtTr;
        private LinearLayout senderTr;
        private LinearLayout receiverTr;
    }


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
           // ArrayList<String> wards = null;


            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }

          /*  if (filter.get(FilterFragment.WARD) != null) {
                wards = filter.get(FilterFragment.WARD);
            }
*/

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

    public void clearFilter() {
        procurementsList.clear();
        procurementsList.addAll(allProcutrmentList);
        notifyDataSetChanged();
        modifyVisibility();
    }
}
