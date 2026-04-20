package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ToBeCheckedHistoryListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;

import java.text.MessageFormat;
import java.util.Date;
import java.util.List;

/**
 * Created by Srinivasv on 9/20/2017.
 */
public class SanctionApprovalHistoryListItemAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final List<ToBeCheckedHistoryListEntity> toBeCheckedHistoryListEntity;
    private final Context context;

    public SanctionApprovalHistoryListItemAdapter(Context context, List<ToBeCheckedHistoryListEntity> toBeCheckedHistoryListEntities) {
        inflater = LayoutInflater.from(context);
        this.toBeCheckedHistoryListEntity = toBeCheckedHistoryListEntities;
        this.context = context;

    }


    @Override
    public int getCount() {
        return toBeCheckedHistoryListEntity.size();
    }

    @Override
    public Object getItem(int position) {
        return toBeCheckedHistoryListEntity.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint({"SetTextI18n", "InflateParams"})
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ToBeCheckedHistoryListEntity historyListEntity = (ToBeCheckedHistoryListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.sanction_approval_history_item, null);
            holder = new ViewHolder();
            holder.dateTV = convertView.findViewById(R.id.date_tv);
            holder.timeTV = convertView.findViewById(R.id.time_tv);
            holder.nameTV = convertView.findViewById(R.id.name_tv);
            holder.designationTVSender = convertView.findViewById(R.id.designation_tv_sender);
            holder.receiverNameTV = convertView.findViewById(R.id.name_tv_receiver);
            holder.receiverDesignationTV = convertView.findViewById(R.id.designation_tv_reciver);
            holder.statusIV = convertView.findViewById(R.id.status_iv);
            holder.statusTV = convertView.findViewById(R.id.status_tv);
            holder.commentTV = convertView.findViewById(R.id.comment_tv);
            holder.recommendTV = convertView.findViewById(R.id.recommended_mode_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.dateTV.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(historyListEntity.getDate())));
        holder.timeTV.setText(DateAndTimeUtils.getFormattedTime(historyListEntity.getDate()));
        holder.nameTV.setText(historyListEntity.getEmployeeName());
        holder.designationTVSender.setText(historyListEntity.getEmployeeDesignationName());
        holder.receiverNameTV.setText(historyListEntity.getApproverEmployeeName());
        Log.d("approveName", "" + historyListEntity.getApproverEmployeeName());
        holder.receiverDesignationTV.setText(historyListEntity.getApproverDesignationName());
        Log.d("designation", "app" +historyListEntity.getApproverDesignationName());
        Log.d("designation", "send" +historyListEntity.getEmployeeDesignationName());
        holder.statusTV.setText(historyListEntity.getStatus());

        if (historyListEntity.getComments() != null) {
            holder.commentTV.setText(MessageFormat.format("Comment : {0}", historyListEntity.getComments()));
        } else holder.commentTV.setText("Comment : - ");
        if (null != historyListEntity.getModeOfAllotment()) {

            holder.recommendTV.setVisibility(View.VISIBLE);
            holder.recommendTV.setText(Html.fromHtml("<b>" + "Recommended Mode of Execution: " + "</b>" + historyListEntity.getModeOfAllotment()));
        } else {
            holder.recommendTV.setVisibility(View.GONE);
        }

        if (historyListEntity.getStatus() != null) {
            switch (historyListEntity.getStatus()) {
                case "APPROVED":
                case "ADMIN_SANCTIONED":
                case "TECHNICAL_SANCTIONED":
                case "AUTHORITIES_RECORD_VERIFY":
                    holder.statusIV.setImageResource(R.drawable.green);
                    break;
                case "SUBMITTED":
                case "CHECKED":
                case "PRE_MOM_RESOLUTION":
                    holder.statusIV.setImageResource(R.drawable.ic_light_green);
                    break;
                case "SCRUTINIZED":
                case "MODIFIED":
                case "FORWARD":
                case "RE_SUBMIT_PRE_MOM_RESOLUTION":
                    holder.statusIV.setImageResource(R.drawable.yellow);
                    break;
                case "REJECTED":
                    holder.statusIV.setImageResource(R.drawable.red);
                    break;
                case "NOT_RELEVANT":
                case "REVERTED":
                    holder.statusIV.setImageResource(R.drawable.ic_orange_circle);
                    break;
                default:
                    break;
            }
        }
        if (historyListEntity.getStatus() != null) {
            switch (historyListEntity.getStatus()) {
                case "APPROVED":
                case "ADMIN_SANCTIONED":
                case "TECHNICAL_SANCTIONED":
                case "AUTHORITIES_RECORD_VERIFY":
                    holder.statusTV.setTypeface(null, Typeface.BOLD);
                    holder.statusTV.setTextColor(context.getResources().getColor(R.color.green_dark));
                    break;
                case "SCRUTINIZED":
                case "MODIFIED":
                case "FORWARD":
                case "RE_SUBMIT_PRE_MOM_RESOLUTION":
                    holder.statusTV.setTypeface(null, Typeface.BOLD);
                    holder.statusTV.setTextColor(context.getResources().getColor(R.color.yellow));
                    break;
                case "SUBMITTED":
                case "CHECKED":
                case "PRE_MOM_RESOLUTION":
                    holder.statusTV.setTypeface(null, Typeface.BOLD);
                    holder.statusTV.setTextColor(context.getResources().getColor(R.color.blue));
                    break;
                default:
                    break;
            }
        }
        return convertView;
    }
    static class ViewHolder {
        private TextView dateTV;
        private TextView timeTV;
        private TextView nameTV;
        private TextView designationTVSender;
        private TextView statusTV;
        private TextView commentTV;
        private TextView recommendTV;
        private TextView receiverNameTV;
        private TextView receiverDesignationTV;
        private ImageView statusIV;
    }

}
