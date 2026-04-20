package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ToBeCheckedHistoryListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

/**
 * Created by Srinivasv on 9/20/2017.
 */
public class ApprovalHistoryListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final List<ToBeCheckedHistoryListEntity> toBeCheckedHistoryListEntity;

    public ApprovalHistoryListAdapter(Context context, List<ToBeCheckedHistoryListEntity> toBeCheckedHistoryListEntities) {
        inflater = LayoutInflater.from(context);
        this.toBeCheckedHistoryListEntity = toBeCheckedHistoryListEntities;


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

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ToBeCheckedHistoryListEntity historyListEntity = (ToBeCheckedHistoryListEntity) getItem(position);

        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.sanction_approval_history_item, null);
            holder = new ViewHolder();
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
            holder.time_tv = (TextView) convertView.findViewById(R.id.time_tv);
            holder.name_tv = (TextView) convertView.findViewById(R.id.name_tv);
            holder.status_iv = (ImageView) convertView.findViewById(R.id.status_iv);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.comment_tv=(TextView)convertView.findViewById(R.id.comment_tv);
            holder.recommended_mode_tv=(TextView)convertView.findViewById(R.id.recommended_mode_tv);
            holder.delayReasonName=(TextView)convertView.findViewById(R.id.delayReasonName);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(historyListEntity.getDate())));
        holder.time_tv.setText(DateAndTimeUtils.getFormattedTime(historyListEntity.getDate()));
        holder.name_tv.setText(historyListEntity.getEmployeeName() + "\n(" +
                historyListEntity.getEmployeeDesignationName() + ")");
        holder.status_tv.setText(historyListEntity.getStatus());
        if(historyListEntity.getComments()!=null) {
            holder.comment_tv.setText("Physical status : " + historyListEntity.getComments());
        }else{
            holder.comment_tv.setText("Physical status : - ");
        }

        if(historyListEntity.getModeOfAllotment()!=null){
            holder.recommended_mode_tv.setVisibility(View.VISIBLE);
            holder.recommended_mode_tv.setText(Html.fromHtml("<b>"+"Recommended Mode of Execution: "+"</b>"+historyListEntity.getModeOfAllotment()));
        }else {
            holder.recommended_mode_tv.setVisibility(View.GONE);
        }
        if (historyListEntity.getDelayReasonsName()!=null&&!historyListEntity.getDelayReasonsName().isEmpty())
        {
            holder.delayReasonName.setVisibility(View.VISIBLE);
            holder.delayReasonName.setText("Delay Reasons : "+historyListEntity.getDelayReasonsName());
        }else {
            holder.delayReasonName.setVisibility(View.GONE);

        }

        if (historyListEntity.getStatus().equals("APPROVED")
                || historyListEntity.getStatus().equals("ADMIN_SANCTIONED")
                || historyListEntity.getStatus().equals("TECHNICAL_SANCTIONED")
                || historyListEntity.getStatus().equals("AUTHORITIES_RECORD_VERIFY")
                ) {
            holder.status_iv.setImageResource(R.drawable.green);
        } else if (historyListEntity.getStatus().equals("SUBMITTED")
                || historyListEntity.getStatus().equals("CHECKED")
                || historyListEntity.getStatus().equals("PRE_MOM_RESOLUTION")) {
            holder.status_iv.setImageResource(R.drawable.ic_light_green);
        } else if (historyListEntity.getStatus().equals("SCRUTINIZED")
                || historyListEntity.getStatus().equals("MODIFIED")
                || historyListEntity.getStatus().equals("FORWARD")
                || historyListEntity.getStatus().equals("RE_SUBMIT_PRE_MOM_RESOLUTION")) {
            holder.status_iv.setImageResource(R.drawable.yellow);
        } else if (historyListEntity.getStatus().equals("REJECTED")) {
            holder.status_iv.setImageResource(R.drawable.red);
        } else if (historyListEntity.getStatus().equals("NOT_RELEVANT")
                || historyListEntity.getStatus().equals("REVERTED")) {
            holder.status_iv.setImageResource(R.drawable.ic_orange_circle);
        }

        return convertView;
    }


    static class ViewHolder {
        private TextView date_tv, time_tv, name_tv, status_tv,comment_tv,delayReasonName,recommended_mode_tv;
        private ImageView status_iv;
    }

}
