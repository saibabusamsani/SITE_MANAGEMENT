package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

public class ProcureApprovalAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<ProcurementEntity> list;
    Context context;

    public ProcureApprovalAdapter(Context context, List<ProcurementEntity> list) {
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
        ProcurementEntity entity = (ProcurementEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.eoat_approval_history_list_item, null);
            holder = new ViewHolder();
            holder.tv_submitted_by = (TextView) convertView.findViewById(R.id.tv_submitted_by);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.tv_next_approver = (TextView) convertView.findViewById(R.id.tv_next_approver);
            holder.tv_comments = (TextView) convertView.findViewById(R.id.tv_comments);
            holder.tv_submitted_at = (TextView) convertView.findViewById(R.id.tv_submitted_at);
            holder.submitted_time = (TableRow) convertView.findViewById(R.id.submitted_time);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.tv_submitted_by.setText("" + entity.getCurrentApproverName() + " ( " + entity.getCurrentApproverDesignation() + " )");

        holder.status_tv.setText("" + entity.getStatus());
        if (entity.getNextApproverName() != null) {
            holder.tv_next_approver.setText("" + entity.getNextApproverName() + " ( "+ entity.getNextApproverDesignation() + " )");
        }
        if (entity.getNoteFile() != null) {
            holder.tv_comments.setText(Html.fromHtml( ""+entity.getNoteFile()));
        }
        holder.submitted_time.setVisibility(View.VISIBLE);
        holder.tv_submitted_at.setText(""+ DateAndTimeUtils.getFormattedDateTime(new Date(entity.getCreatedAt())));
        return convertView;
    }

    static class ViewHolder {
        private TextView tv_submitted_by, status_tv, tv_next_approver, tv_comments, tv_submitted_at;
        private TableRow submitted_time;

    }
}

