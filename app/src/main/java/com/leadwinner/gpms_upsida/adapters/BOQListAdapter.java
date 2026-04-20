package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.fragments.FragmentBOQMeasurementDialog;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by office999 on 6/04/2016.
 */
public class BOQListAdapter extends BaseAdapter implements View.OnClickListener {
    private final LayoutInflater inflater;
    private final Context context;
    public boolean[] checkBoxStates;
    private final boolean isApprovedBOQ;
    private  List<BOQEntity> boqList;
    private final List<BOQEntity> allBOQList;
    private final boolean hasPermission;
    private final TextView msg_tv;
    private String searchText = "";
    private String prevOperation = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private boolean isFromMileStoneView;

    public BOQListAdapter(Context context, List<BOQEntity> boqList, TextView msg_tv, boolean isApprovedBOQ) {
        inflater = LayoutInflater.from(context);
        this.boqList = boqList;
        allBOQList = new ArrayList<>(boqList);
        this.msg_tv = msg_tv;
        this.context = context;
        this.isApprovedBOQ = isApprovedBOQ;
        checkBoxStates = new boolean[boqList.size()];
        hasPermission = hasPermission();
    }

    public BOQListAdapter(Context context, List<BOQEntity> boqList,boolean isFromMilestoneViewFromClass,TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.boqList = boqList;
        allBOQList = new ArrayList<>(boqList);
        this.msg_tv = msg_tv;
        this.context = context;
        checkBoxStates = new boolean[boqList.size()];
        hasPermission = hasPermission();
        this.isFromMileStoneView=isFromMilestoneViewFromClass;
        this.isApprovedBOQ = true;

    }

    @Override
    public int getCount() {
        return boqList.size();

    }

    @Override
    public Object getItem(int position) {
        return boqList.get(position);
    }

    @Override
    public int getViewTypeCount() { return getCount(); }

    @Override
    public int getItemViewType(int position) { return position; }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        BOQEntity boqEntity = (BOQEntity) getItem(position);
        ContentResolver resolver = context.getContentResolver();
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.boq_list_item, null);
            holder = new ViewHolder();
            holder.boqAlias_ctv =  convertView.findViewById(R.id.boq_alias_ctv);
            holder.itemDescription_tv = convertView.findViewById(R.id.item_description_tv);
            holder.boqItemNumber_tv = convertView.findViewById(R.id.boq_item_number_tv);
            holder.newBOQ_iv =  convertView.findViewById(R.id.new_boq_iv);
            holder.info_tv = convertView.findViewById(R.id.info_tv);
            holder.units_tv = convertView.findViewById(R.id.units_tv);
            holder.quantity_tv = convertView.findViewById(R.id.quantity_tv);
            holder.rate_tv = convertView.findViewById(R.id.rate_tv);
            holder.approvedAmount_tv = convertView.findViewById(R.id.approved_amount_tv);
            holder.allocated_qty_tv = convertView.findViewById(R.id.allocated_qty_tv);
            holder.etlExecuted_qty_tv = convertView.findViewById(R.id.etlExecuted_qty_tv);
            holder.executed_qty_tv = convertView.findViewById(R.id.executed_qty_tv);
            holder.allocated_qty_tr = convertView.findViewById(R.id.allocated_qty_tr);
            holder.approedAmount_tr = convertView.findViewById(R.id.approedAmount_tr);
            holder.etlExecutedQuantity_tr = convertView.findViewById(R.id.etlExecutedQuantity_tr);
            holder.executedQuantity_tr = convertView.findViewById(R.id.executedQuantity_tr);
            holder.parent_tl=convertView.findViewById(R.id.parent_tl);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.boqAlias_ctv.setText(boqEntity.getAliasName());
        holder.itemDescription_tv.setText(boqEntity.getItemDescription());
        holder.boqItemNumber_tv.setText(boqEntity.getBoqItemNumber());
        holder.units_tv.setText(MessageFormat.format("{0} {1}", boqEntity.getUnits(), boqEntity.getUomName()));
        holder.quantity_tv.setText(Utils.getQuantity(boqEntity.getApprovedQuantity()));
        holder.rate_tv.setText(Utils.getAmount(boqEntity.getApprovedRate()));

        holder.boqAlias_ctv.setChecked(checkBoxStates[position]);
        holder.boqAlias_ctv.setEnabled(false);
        double approvedAmount = (boqEntity.getApprovedRate() / boqEntity.getUnits()) * boqEntity.getApprovedQuantity();
        holder.approvedAmount_tv.setText(Utils.getAmount(Math.round(approvedAmount)));

        if (boqEntity.isNewBOQ()) {
            holder.newBOQ_iv.setVisibility(View.VISIBLE);
            holder.info_tv.setVisibility(View.GONE);
        } else {
            holder.newBOQ_iv.setVisibility(View.INVISIBLE);
            holder.info_tv.setVisibility(View.VISIBLE);
        }

        if (!isApprovedBOQ) {
            holder.info_tv.setVisibility(View.GONE);
        }

        if(isFromMileStoneView){
            holder.allocated_qty_tr.setVisibility(View.VISIBLE);
            holder.approedAmount_tr.setVisibility(View.GONE);
            holder.allocated_qty_tv.setText(Utils.getQuantity(boqEntity.getMilestoneBOQApprovedQuantity()));


            if (WorkDAO.isETLWork(context,boqEntity.getWinCode()))
            {

                Log.w("isEtlWork",""+ boqEntity.getExecutedAmount()+"  --  "+boqEntity.getEtlExecutedQty());
                holder.etlExecutedQuantity_tr.setVisibility(View.VISIBLE);
                holder.executedQuantity_tr.setVisibility(View.VISIBLE);
                holder.etlExecuted_qty_tv.setText(Utils.getQuantity(boqEntity.getEtlExecutedQty()));
                holder.executed_qty_tv.setText(Utils.getQuantity(boqEntity.getExecutedQuantity()));
            }else
            {
                holder.etlExecutedQuantity_tr.setVisibility(View.GONE);
                holder.executedQuantity_tr .setVisibility(View.GONE);
            }

        }else{
            holder.allocated_qty_tr.setVisibility(View.GONE);
            holder.approedAmount_tr.setVisibility(View.VISIBLE);
            
            holder.etlExecutedQuantity_tr.setVisibility(View.GONE);
            holder.executedQuantity_tr .setVisibility(View.GONE);
        }

        holder.itemDescription_tv.setTag(position);
        holder.info_tv.setTag(position);
        holder.allocated_qty_tr.setTag(position);
        holder.allocated_qty_tv.setTag(position);


        if (!hasPermission) {
            holder.boqAlias_ctv.setCheckMarkDrawable(null);
        }

        boolean showCheckbox = true;
        if (!showCheckbox) {
            holder.boqAlias_ctv.setCheckMarkDrawable(null);
        }

        holder.itemDescription_tv.setOnClickListener(this);
        holder.info_tv.setOnClickListener(this);
        if (checkBoxStates[position]){
        holder.parent_tl.setBackgroundColor(context.getResources().getColor(R.color.transparent_black_boq));

        }else {
        holder.parent_tl.setBackgroundColor(context.getResources().getColor(R.color.black));

        }


        return convertView;
    }

    static class ViewHolder {
        private TextView itemDescription_tv, boqItemNumber_tv, units_tv, quantity_tv, rate_tv,
                approvedAmount_tv, info_tv,allocated_qty_tv,etlExecuted_qty_tv,executed_qty_tv;
        private CheckedTextView boqAlias_ctv;
        private ImageView newBOQ_iv;
        private TableRow allocated_qty_tr,approedAmount_tr,etlExecutedQuantity_tr,executedQuantity_tr;
        private TableLayout parent_tl;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        int position = Integer.parseInt(v.getTag().toString());
        BOQEntity entity = boqList.get(position);
        int viewId = v.getId();

        if (viewId == R.id.item_description_tv) {
            Utils.showContentDialog(context, entity.getItemDescription());
        } else if (viewId == R.id.info_tv) {
            DialogFragment fragment = new FragmentBOQMeasurementDialog();
            Bundle bundle = new Bundle();
            bundle.putString("boq_id", entity.getId());
            bundle.putString("boq_alias_name", entity.getAliasName());

            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);

            fragment.setArguments(bundle);
            fragment.show(manager, "Dialog");
        }
    }

    private boolean hasPermission() {
        LoginResponseEntity entity = Utils.getLoginDetails(context);
        if ((entity.isAdmin() || entity.isSuperAdmin()) && entity.isHasWritePermission()) {
            return true;
        }
        List<PermissionEntityNew> permissionEntities = entity.getPermissions();
        if (permissionEntities == null) {
            return false;
        }

        for (int i = 0; i < permissionEntities.size(); i++) {
            if (Utils.PERMISSION_MB_RECORDS_CREATE_NEW.equals(permissionEntities.get(i).getPermission())) {
                return true;
            }
        }
        return true;
    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            boqList.clear();
            boqList.addAll(allBOQList);
            if (filter != null && filter.size() != 0) {
                applyFilter(filter);
            }
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            boqList.clear();
            boqList.addAll(allBOQList);
        }

        // This will apply search on the works list data.
        if (searchText.length() != 0) {
            List<BOQEntity> tempBOQList = new ArrayList<>();
            for (BOQEntity entity : boqList) {
                if ((entity.getAliasName() != null && entity.getAliasName().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getBoqItemNumber() != null && entity.getBoqItemNumber().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getItemDescription() != null && entity.getItemDescription().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getUomName() != null && entity.getUomName().toLowerCase(Locale.getDefault()).contains(searchText))) {
                    tempBOQList.add(entity);
                }
            }

            boqList.clear();
            boqList.addAll(tempBOQList);
        }
        // This will apply filter if there is no search
        else if (filter != null && filter.size() != 0) {
            applyFilter(filter);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {

        // We have to do this because we will do filter on search data not doing filter on filter data again
        String FILTER = "filter";
        if (prevOperation.equals(FILTER)) {
            boqList.clear();
            boqList.addAll(allBOQList);
            if (searchText.length() != 0) {
                search(searchText);
            }
        }

        prevOperation = FILTER;

        this.filter = filter;

        // If there is no searchText we need to apply filter on all works
        if (searchText == null || searchText.length() == 0) {
            boqList.clear();
            boqList.addAll(allBOQList);
        }

        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {


            List<BOQEntity> tempBOQList = new ArrayList<>();
            for (BOQEntity entity : boqList) {
                if ((entity.getAliasName() != null && entity.getAliasName().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getBoqItemNumber() != null && entity.getBoqItemNumber().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getItemDescription() != null && entity.getItemDescription().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getUomName() != null && entity.getUomName().toLowerCase(Locale.getDefault()).contains(searchText))) {
                    tempBOQList.add(entity);
                }
            }
            boqList.clear();
            boqList.addAll(tempBOQList);
        }
        // This will apply when there is no filter
        else if (searchText.length() != 0) {
            search(searchText);
        }


        notifyDataSetChanged();
        modifyVisibility();
    }


    private void modifyVisibility() {
        if (boqList != null) {
            boqList.size();
        }
    }
    public  void update(List<BOQEntity> allBOQList){
        this.boqList=allBOQList;
        checkBoxStates = new boolean[boqList.size()];
        notifyDataSetChanged();
    }

}
