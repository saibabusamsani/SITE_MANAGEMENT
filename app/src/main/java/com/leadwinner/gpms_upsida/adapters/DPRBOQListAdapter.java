package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BOQListEntity;
import com.leadwinner.gpms_upsida.fragments.FragmentBOQMeasurementDialog;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by Srinivasv on 8/29/2017.
 */
public class DPRBOQListAdapter extends BaseAdapter implements View.OnClickListener {

    private ViewHolder holder;
    private LayoutInflater inflater;
    private Context context;
    public boolean[] checkBoxStates;
    private boolean isApprovedBOQ;
    private List<BOQListEntity> boqList, allBOQList;
    private TextView msg_tv;
    private String searchText = "";
    private static  final String SEARCH = "search";
    private static  final String FILTER = "filter";
    private String prevOperation = "";
    private LinkedHashMap<String, ArrayList<String>> filter;

    public DPRBOQListAdapter(Context context, List<BOQListEntity> boqList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.boqList = boqList;
        allBOQList = new ArrayList<>(boqList);
        this.msg_tv = msg_tv;
        this.context = context;
        checkBoxStates = new boolean[boqList.size()];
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
        BOQListEntity boqEntity = (BOQListEntity) getItem(position);
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.dpr_boq_list_item, null);
            holder = new ViewHolder();
            holder.boqAlias_ctv = (CheckedTextView) convertView.findViewById(R.id.boq_alias_ctv);
            holder.itemDescription_tv = (TextView) convertView.findViewById(R.id.item_description_tv);
            holder.boqItemNumber_tv = (TextView) convertView.findViewById(R.id.boq_item_number_tv);
            holder.newBOQ_iv = (ImageView) convertView.findViewById(R.id.new_boq_iv);
            holder.info_tv = (TextView) convertView.findViewById(R.id.info_tv);
            holder.units_tv = (TextView) convertView.findViewById(R.id.units_tv);
            holder.quantity_tv = (TextView) convertView.findViewById(R.id.quantity_tv);
            holder.rate_tv = (TextView) convertView.findViewById(R.id.rate_tv);
            holder.approvedAmount_tv = (TextView) convertView.findViewById(R.id.approved_amount_tv);
            holder.executedQuantity_tv=(TextView)convertView.findViewById(R.id.executed_quantity_tv);
            holder.executedAmount_tv=(TextView)convertView.findViewById(R.id.executed_amount_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.boqAlias_ctv.setText(boqEntity.getAliasName());
        holder.itemDescription_tv.setText(boqEntity.getItemDescription());
        holder.boqItemNumber_tv.setText(boqEntity.getBoqItemNumber());
        holder.units_tv.setText(boqEntity.getUnits() + " " + boqEntity.getUomName());
        holder.quantity_tv.setText(Utils.getQuantity(boqEntity.getApprovedQuantity()));
        holder.rate_tv.setText(Utils.getAmount( boqEntity.getApprovedRate()));

        holder.boqAlias_ctv.setChecked(checkBoxStates[position]);
        holder.boqAlias_ctv.setEnabled(false);
        double approvedAmount = (boqEntity.getApprovedRate() / boqEntity.getUnits()) * boqEntity.getApprovedQuantity();
        holder.approvedAmount_tv.setText(Utils.getAmount( Math.round(approvedAmount)));
        holder.executedQuantity_tv.setText(Utils.getQuantity(boqEntity.getExecutedQuantity()));
        holder.executedAmount_tv.setText(Utils.getAmount( Math.round(boqEntity.getExecutedAmount())));
        if (boqEntity.isNewBOQ()) {
            holder.newBOQ_iv.setVisibility(View.VISIBLE);
            holder.info_tv.setVisibility(View.GONE);
        } else {
            holder.newBOQ_iv.setVisibility(View.INVISIBLE);
            holder.info_tv.setVisibility(View.VISIBLE);
        }

        holder.itemDescription_tv.setTag(position);
        holder.info_tv.setTag(position);

        holder.itemDescription_tv.setOnClickListener(this);
        holder.info_tv.setOnClickListener(this);
        return convertView;
    }

    @Override
    public void onClick(View v) {
        int position = Integer.parseInt(v.getTag().toString());
        BOQListEntity entity = boqList.get(position);
        int viewId = v.getId();

        if (viewId == R.id.item_description_tv) {
            Utils.showContentDialog(context, entity.getItemDescription());
        } else if (viewId == R.id.info_tv) {
            DialogFragment fragment = new FragmentBOQMeasurementDialog();
            Bundle bundle = new Bundle();
            bundle.putString("boq_id", entity.getBoqItemNumber());
            bundle.putString("boq_alias_name", entity.getAliasName());

            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);

            fragment.setArguments(bundle);
            fragment.show(manager, "Dialog");
        }

    }


    static class ViewHolder {
        private TextView itemDescription_tv, boqItemNumber_tv, units_tv, quantity_tv, rate_tv,
                approvedAmount_tv, info_tv,executedQuantity_tv,executedAmount_tv;
        private CheckedTextView boqAlias_ctv;
        private ImageView newBOQ_iv;
    }


    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        if (prevOperation.equals(SEARCH)) {
            boqList.clear();
            boqList.addAll(allBOQList);

        }
        prevOperation = SEARCH;
        searchText = search.toLowerCase();
        // This will apply search on the works list data.
        if (searchText.length() != 0) {
            List<BOQListEntity> tempBOQList = new ArrayList<>();
            for (BOQListEntity entity : boqList) {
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
