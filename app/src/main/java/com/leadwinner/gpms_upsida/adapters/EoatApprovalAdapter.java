package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.EoatEntity;

import java.util.List;


/**
 * Created by Lopamudra on 23/03/2018.
 */

public class EoatApprovalAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<EoatEntity> list;
    Context context;

    public EoatApprovalAdapter(Context context, List<EoatEntity> list) {
        inflater = LayoutInflater.from(context);
        this.list = list;
        this.context = context;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        EoatEntity entity = (EoatEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.eoat_approval_history_list_item, null);
            holder = new ViewHolder();
            holder.tv_submitted_by = (TextView) convertView.findViewById(R.id.tv_submitted_by);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.tv_next_approver = (TextView) convertView.findViewById(R.id.tv_next_approver);
            holder.tv_comments = (TextView) convertView.findViewById(R.id.tv_comments);
            holder.nextapprover_tr=(TableRow)convertView.findViewById(R.id.nextapprover_tr);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (entity.isInitiatedByContractor()) {
            holder.tv_submitted_by.setText("" + entity.getContractorName() + (" ( Contractor )"));
        } else {
            holder.tv_submitted_by.setText("" + entity.getSubmittedByName() + " ( " + entity.getSubmittedByDesignation() + " )");
        }
        holder.status_tv.setText("" + entity.getEoatStatus());
        if(entity.getNextApproverEmployeeName()!=null) {
            holder.tv_next_approver.setText(""+entity.getNextApproverEmployeeName()+entity.getNextApproverDesignation());
        }else{
            holder.nextapprover_tr.setVisibility(View.GONE);
        }
        if(entity.getComments()!= null) {
            holder.tv_comments.setText("" + entity.getComments());
        }
        return convertView;
    }

    static class ViewHolder {
        private TextView tv_submitted_by, status_tv, tv_next_approver, tv_comments, tv_extension_period_date;
        private TableRow nextapprover_tr;
    }
}
