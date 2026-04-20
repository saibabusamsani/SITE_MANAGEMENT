package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BillOrWorkSlipsAmountEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class BillOrWorkSlipsAmountListAdapter extends BaseAdapter {
    private final LayoutInflater layoutInflater;
    private final List<BillOrWorkSlipsAmountEntity> billOrWorkSlipsAmountEntityList;
    private final int type;

    public BillOrWorkSlipsAmountListAdapter(Context context, List<BillOrWorkSlipsAmountEntity> billOrWorkSlipsAmountEntityList, int type) {
        this.layoutInflater = LayoutInflater.from(context);
        this.billOrWorkSlipsAmountEntityList = billOrWorkSlipsAmountEntityList;
        this.type = type;
    }

    @Override
    public int getCount() {
        return billOrWorkSlipsAmountEntityList.size();
    }

    @Override
    public Object getItem(int position) {
        return billOrWorkSlipsAmountEntityList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        BillOrWorkSlipsAmountEntity billOrWorkSlipsAmountEntity = (BillOrWorkSlipsAmountEntity) getItem(position);
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.bill_workslips_amount_list, parent, false);
            viewHolder = new ViewHolder();
            viewHolder.bill_num_tr = convertView.findViewById(R.id.bill_num_tr);
            viewHolder.paid_amount_tr = convertView.findViewById(R.id.paid_amount_tr);
            viewHolder.work_slip_ref_no_tr = convertView.findViewById(R.id.work_slip_ref_no_tr);
            viewHolder.approved_amount_tr = convertView.findViewById(R.id.approved_amount_tr);
            viewHolder.bill_number_tv = convertView.findViewById(R.id.bill_number_tv);
            viewHolder.paid_amount_tv = convertView.findViewById(R.id.paid_amount_tv);
            viewHolder.work_slip_ref_number_tv = convertView.findViewById(R.id.work_slip_ref_number_tv);
            viewHolder.outstanding_amount_tv = convertView.findViewById(R.id.outstanding_amount_tv);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        if (type == 1) {
            viewHolder.work_slip_ref_no_tr.setVisibility(View.GONE);
            viewHolder.approved_amount_tr.setVisibility(View.GONE);
            viewHolder.bill_number_tv.setText(billOrWorkSlipsAmountEntity.getBillNumber());
            viewHolder.paid_amount_tv.setText(Utils.getAmount(billOrWorkSlipsAmountEntity.getPaidAmount()));
        } else {
            viewHolder.bill_num_tr.setVisibility(View.GONE);
            viewHolder.paid_amount_tr.setVisibility(View.GONE);
            viewHolder.work_slip_ref_number_tv.setText(billOrWorkSlipsAmountEntity.getWorkSlipReferenceNumber());
            viewHolder.outstanding_amount_tv.setText(Utils.getAmount(billOrWorkSlipsAmountEntity.getApprovedExcessAmount()));
        }
        return convertView;
    }

    static class ViewHolder {
        TableRow bill_num_tr;
        TableRow paid_amount_tr;
        TableRow work_slip_ref_no_tr;
        TableRow approved_amount_tr;
        TextView bill_number_tv;
        TextView paid_amount_tv;
        TextView work_slip_ref_number_tv;
        TextView outstanding_amount_tv;

    }
}
