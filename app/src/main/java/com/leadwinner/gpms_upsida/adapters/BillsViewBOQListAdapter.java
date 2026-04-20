package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BillDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class BillsViewBOQListAdapter extends BaseAdapter{
    private final LayoutInflater inflater;
    private final Context context;
    public final boolean[] checkBoxStates;
    private boolean isApprovedBOQ;
    private boolean showCheckbox = true;
    private final List<BillDetailsEntity> boqList;
    private final List<BillDetailsEntity> billGeneratedList;
    private final List<BillDetailsEntity> allBOQList;
    private final boolean hasPermission;
    private String searchText = "";
    private String prevOperation = "";
    private LinkedHashMap<String, ArrayList<String>> filter;

    public BillsViewBOQListAdapter(Context context, List<BillDetailsEntity> boqList, boolean isApprovedBOQ, List<BillDetailsEntity> billGeneratedList) {
        inflater = LayoutInflater.from(context);
        this.boqList = boqList;
        this.billGeneratedList=billGeneratedList;
        allBOQList = new ArrayList<>(boqList);
        this.context = context;
        this.isApprovedBOQ = isApprovedBOQ;
        checkBoxStates = new boolean[boqList.size()];
        hasPermission = hasPermission();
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
        BillDetailsEntity boqEntity = (BillDetailsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.bill_boq_list_item2, null);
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
            holder.billGeneratedQty_tv = (TextView) convertView.findViewById(R.id.bill_generated_qty_tv);
            holder.billGeneratedAmt_tv = (TextView) convertView.findViewById(R.id.bill_generated_amt_tv);
            holder.uptoDate_quantity_tv = (TextView) convertView.findViewById(R.id.uptoDate_quantity_tv);
            holder.uptoDate_amount_tv = (TextView) convertView.findViewById(R.id.uptoDate_amount_tv);
            holder.upto_previous_quantity_tv = (TextView) convertView.findViewById(R.id.upto_previous_quantity_tv);
            holder.upto_previous_amount_tv = (TextView) convertView.findViewById(R.id.upto_previous_amount_tv);
            holder.current_values_uantity_tv = (TextView) convertView.findViewById(R.id.current_values_uantity_tv);
            holder.current_values_amount_tv = (TextView) convertView.findViewById(R.id.current_values_amount_tv);
            holder.part_rate_tv = (TextView) convertView.findViewById(R.id.part_rate_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.boqAlias_ctv.setText(boqEntity.getAliasName());
        holder.itemDescription_tv.setText(boqEntity.getItemDescription());
        holder.boqItemNumber_tv.setText(boqEntity.getBoqItemNumber());
        holder.units_tv.setText( " " + boqEntity.getUomName());
        holder.quantity_tv.setText(Utils.getQuantity(boqEntity.getApprovedQuantity()));
        holder.rate_tv.setText(Utils.getAmount(boqEntity.getApprovedRate()));
        holder.part_rate_tv.setText(Utils.getAmount(boqEntity.getPartRate()));
        if(billGeneratedList!=null && billGeneratedList.size()>0) {
            for (int i = 0; i < billGeneratedList.size(); i++) {
                if (boqEntity.getBoqItemNumber().equals(billGeneratedList.get(i).getBoqItemNumber())) {
                   // holder.billGeneratedAmt_tv.setText("" + Utils.getAmount(billGeneratedList.get(i).getAmountForGeneratedBill()));
                  //  holder.billGeneratedQty_tv.setText("" + Utils.getQuantity(billGeneratedList.get(i).getQtyForGeneratedBill()));
                    break;
                }
            }
        }
        holder.boqAlias_ctv.setChecked(checkBoxStates[position]);
        holder.boqAlias_ctv.setEnabled(false);
        double approvedAmount = (boqEntity.getApprovedRate() / boqEntity.getUnits()) * boqEntity.getApprovedQuantity();
        holder.approvedAmount_tv.setText(Utils.getAmount(boqEntity.getApprovedAmount()));
         holder.uptoDate_quantity_tv.setText(""+boqEntity.getUptoDateBillQty());
         holder.uptoDate_amount_tv.setText(Utils.getAmount(boqEntity.getUptoDateBillAmount()));
         holder.upto_previous_quantity_tv.setText(""+boqEntity.getUptoPreviousBillQty());
         holder.upto_previous_amount_tv.setText(Utils.getAmount(boqEntity.getUptoPreviousBillAmount()));
         holder.current_values_uantity_tv.setText(""+boqEntity.getCurrentBillQty());
         holder.current_values_amount_tv.setText(Utils.getAmount(boqEntity.getCurrentBillAmount()));
       /* if (boqEntity.isNewBOQ()) {
            holder.newBOQ_iv.setVisibility(View.VISIBLE);
            holder.info_tv.setVisibility(View.GONE);
        } else {
            holder.newBOQ_iv.setVisibility(View.INVISIBLE);
            holder.info_tv.setVisibility(View.VISIBLE);
        }*/

        /*if (!isApprovedBOQ) {
            holder.info_tv.setVisibility(View.GONE);
            holder.boqAlias_ctv.setVisibility(View.GONE);
        }*/

       /* holder.itemDescription_tv.setTag(position);
        holder.info_tv.setTag(position);

        if (!hasPermission) {
            holder.boqAlias_ctv.setCheckMarkDrawable(null);
        }

        if (!showCheckbox) {
            holder.boqAlias_ctv.setCheckMarkDrawable(null);
        }*/
        return convertView;
    }

    static class ViewHolder {
        private TextView itemDescription_tv, boqItemNumber_tv, units_tv, quantity_tv, rate_tv,
                approvedAmount_tv,part_rate_tv, info_tv,billGeneratedQty_tv,billGeneratedAmt_tv;
        private TextView uptoDate_quantity_tv;
        private TextView uptoDate_amount_tv;
        private TextView upto_previous_quantity_tv;
        private TextView upto_previous_amount_tv;
        private TextView current_values_uantity_tv;
        private TextView current_values_amount_tv;
        private CheckedTextView boqAlias_ctv;
        private ImageView newBOQ_iv;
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
            switch (permissionEntities.get(i).getPermission()) {
                case Utils.PERMISSION_MB_RECORDS_CREATE_NEW:
                    return true;
            }
        }
        return true;
    }

}
