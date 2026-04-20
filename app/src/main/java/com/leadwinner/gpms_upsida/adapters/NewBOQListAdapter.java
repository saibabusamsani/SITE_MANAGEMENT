package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.fragments.BOQApprovalHistoryListFragment;
import com.leadwinner.gpms_upsida.fragments.BOQCreateFragment;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Created by office999 on 6/04/2016.
 */
public class NewBOQListAdapter extends BaseAdapter implements View.OnClickListener {
    private final LayoutInflater inflater;
    private final TextView msg_tv;
    private final String workId;
    private final Context context;
    private final List<BOQEntity> boqList;
    private final List<BOQEntity> allBoqList;
    private String prevOperation = "";
    private final boolean isActiveWork;

    public NewBOQListAdapter(Context context, List<BOQEntity> boqList, TextView msg_tv, String workId,boolean isActiveWork) {
        inflater = LayoutInflater.from(context);
        this.boqList = boqList;
        allBoqList = new ArrayList<>(boqList.size());
        allBoqList.addAll(boqList);
        this.context = context;
        this.msg_tv = msg_tv;
        this.workId = workId;
        this.isActiveWork=isActiveWork;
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
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        BOQEntity boqEntity = (BOQEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.new_boq_list_item, null);
            holder = new ViewHolder();
            holder.workName_tv = convertView.findViewById(R.id.work_name_tv);
            holder.winCode_tv = convertView.findViewById(R.id.wincode_tv);
            holder.boqAlias_tv = convertView.findViewById(R.id.boq_alias_tv);
//            holder.itemDescription_tv = convertView.findViewById(R.id.item_description_tv);
            holder.boqItemNumber_tv = convertView.findViewById(R.id.boq_item_number_tv);
            holder.units_tv = convertView.findViewById(R.id.units_tv);
            holder.quantity_tv = convertView.findViewById(R.id.quantity_tv);
            holder.rate_tv = convertView.findViewById(R.id.rate_tv);
            holder.approvedAmount_tv = convertView.findViewById(R.id.approved_amount_tv);
            holder.history_tv = convertView.findViewById(R.id.history_tv);
            holder.verify_tv = convertView.findViewById(R.id.verify_tv);
            holder.winCode_tr = convertView.findViewById(R.id.wincode_tr);
            holder.boq_status_tv = convertView.findViewById(R.id.boq_status_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.workName_tv.setText(boqEntity.getWorkName());
        holder.winCode_tv.setText(boqEntity.getWinCode());
        holder.boqAlias_tv.setText(boqEntity.getAliasName());
//        holder.itemDescription_tv.setText(boqEntity.getItemDescription());
        holder.boqItemNumber_tv.setText(boqEntity.getBoqItemNumber()+"\n ("+boqEntity.getItemDescription()+")");
        holder.units_tv.setText(boqEntity.getUnits() + " " + boqEntity.getUomName());
        holder.quantity_tv.setText(Utils.getQuantity(boqEntity.getApprovedQuantity()));
        holder.rate_tv.setText(Utils.getAmount(boqEntity.getApprovedRate()));
        double approvedAmount = (boqEntity.getApprovedRate() / boqEntity.getUnits()) * boqEntity.getApprovedQuantity();
        holder.approvedAmount_tv.setText(Utils.getAmount(Math.round(approvedAmount)));

        if (workId != null) {
            holder.workName_tv.setVisibility(View.GONE);
            holder.winCode_tr.setVisibility(View.GONE);
        }

       /* if (boqEntity.getNextApproverId() != null
                && boqEntity.getNextApproverId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())
                && isActiveWork ) {
            holder.verify_tv.setVisibility(View.VISIBLE);
        } else {
            holder.verify_tv.setVisibility(View.GONE);
        }*/
       if (boqEntity.getCurrentStatus()!=null&&!boqEntity.getCurrentStatus().equals("APPROVED") && boqEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId()))
       {
           holder.verify_tv.setVisibility(View.VISIBLE);
           holder.verify_tv.setText("EDIT");
       }else {
           holder.verify_tv.setVisibility(View.GONE);

       }

        if (boqEntity.getCurrentStatus()!=null){
            holder.boq_status_tv.setText(boqEntity.getCurrentStatus());
        }else{
            holder.boq_status_tv.setText("-");

        }

        holder.history_tv.setTag(position);
        holder.verify_tv.setTag(position);
//        holder.itemDescription_tvitemDescription_tv.setTag(position);

        holder.history_tv.setOnClickListener(this);
        holder.history_tv.setVisibility(View.GONE);
        holder.verify_tv.setOnClickListener(this);
//        holder.itemDescription_tv.setOnClickListener(this);

        return convertView;
    }

    static class ViewHolder {
        private TextView workName_tv, winCode_tv, boqAlias_tv, boqItemNumber_tv, units_tv, quantity_tv,
                rate_tv, approvedAmount_tv, history_tv, verify_tv,boq_status_tv;
        private TableRow winCode_tr;
    }

    @Override
    public void onClick(final View v) {
        BOQEntity entity = boqList.get((Integer) v.getTag());
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        int viewId = v.getId();

        if (viewId == R.id.history_tv) {
            fragment = new BOQApprovalHistoryListFragment();
            bundle.putSerializable("boq_approval_history", (ArrayList) entity.getNewBOQApprovalHistoryEntities());
        } else if (viewId == R.id.verify_tv) {
            fragment = new BOQCreateFragment();
            bundle = new Bundle();
            bundle.putString("win_code", workId);
            bundle.putString("boqItemNumber", entity.getBoqItemNumber());
            bundle.putBoolean("isFromEdit", true);
        }

// Uncomment this part if you need to include it
// else if (viewId == R.id.item_description_tv) {
//     Utils.showContentDialog(context, entity.getItemDescription());
// }


        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            boqList.clear();
            boqList.addAll(allBoqList);
        }

        prevOperation = SEARCH;

        String searchText = search.toLowerCase();

        if (searchText.length() != 0) {
            List<BOQEntity> tempBoqs = new ArrayList<>();
            for (BOQEntity entity : boqList) {
                if (/*entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||*/
                       /* entity.getAliasName().toLowerCase(Locale.getDefault()).contains(searchText) ||*/
                        entity.getItemDescription().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getBoqItemNumber().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempBoqs.add(entity);
                }
            }

            boqList.clear();
            boqList.addAll(tempBoqs);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (boqList == null || boqList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }
}
