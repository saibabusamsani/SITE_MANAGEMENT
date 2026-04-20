package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneStatusHistoryEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.Date;
import java.util.List;

/**
 * Created by office999 on 6/04/2016.
 */
public class StatusListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<MilestoneStatusHistoryEntity> statusList;

    public StatusListAdapter(Context context, List<MilestoneStatusHistoryEntity> statusList) {
        inflater = LayoutInflater.from(context);
        this.statusList = statusList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return statusList.size();
    }

    @Override
    public Object getItem(int position) {
        return statusList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        MilestoneStatusHistoryEntity statusEntity = (MilestoneStatusHistoryEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.status_list_item, null);
            holder = new ViewHolder();
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
            holder.percentage_tv = (TextView) convertView.findViewById(R.id.percentage_tv);
            holder.message_tv = (TextView) convertView.findViewById(R.id.message_tv);
            holder.image_iv = (ImageView) convertView.findViewById(R.id.image_iv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(statusEntity.getInspectionTime())));
        if(statusEntity.getItemsDescription()!=null) {
            holder.message_tv.setText(context.getString(R.string.comments) + " : " + statusEntity.getItemsDescription());
        }else{
            holder.message_tv.setText(context.getString(R.string.comments) + " :   -   ");
        }
        if (statusEntity.getProgressImages() != null && !statusEntity.getProgressImages().isEmpty()) {
            Picasso.get().load(HttpHelper.IMAGE_URL + statusEntity.getProgressImages().get(0))
                    .placeholder(R.drawable.ic_loading)
                    .into(holder.image_iv);
        } else {
            holder.image_iv.setImageResource(R.drawable.ic_no_image);
        }

        if (statusEntity.getMilestoneType() == Utils.MILESTONE_INITIATION) {
            if (statusEntity.getStatus() != null ) {
                holder.percentage_tv.setText(context.getString(R.string.status_lbl)+" "+statusEntity.getStatus());
            }
        } else {
            holder.percentage_tv.setVisibility(View.GONE);
        }

        return convertView;
    }

    static class ViewHolder {
        private TextView date_tv, message_tv, percentage_tv;
        private ImageView image_iv;
    }
}
