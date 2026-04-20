package com.leadwinner.gpms_upsida.adapters;


import android.content.Context;
import androidx.cardview.widget.CardView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.NotificationListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Created by Srinivasv on 1/10/2018.
 */

public class NotificationAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<NotificationListEntity> notificationList;
    private final List<NotificationListEntity> allNotificationList;
    private final TextView msg_tv;
    private String prevOperation = "";


    public NotificationAdapter(Context context, List<NotificationListEntity> notificationLists, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.notificationList = notificationLists;
        allNotificationList = new ArrayList<>(notificationLists.size());
        allNotificationList.addAll(notificationLists);
        this.msg_tv = msg_tv;
    }

    @Override
    public int getCount() {
        return notificationList.size();
    }

    @Override
    public Object getItem(int position) {
        return notificationList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        NotificationListEntity entity = (NotificationListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.notification_adapter_item_view, null);
            holder = new NotificationAdapter.ViewHolder();
            holder.message_tv = (TextView) convertView.findViewById(R.id.message_tv);
            holder.created_tv = (TextView) convertView.findViewById(R.id.created_tv);
            holder.cardView = (CardView) convertView.findViewById(R.id.card_view);
            holder.icon_iv = (ImageView) convertView.findViewById(R.id.icon_iv);
            convertView.setTag(holder);
        } else {
            holder = (NotificationAdapter.ViewHolder) convertView.getTag();
        }

        holder.created_tv.setText("" + DateAndTimeUtils.getFormattedDateTimeWithoutSeconds(new Date(entity.getCreatedDate())));
        if(entity.getMessage()!=null) {
            holder.message_tv.setText("" + entity.getMessage());
        }else {
            holder.message_tv.setText("-");
        }
        Log.w("Index",""+position);
        try {

            populateImages(entity.getType(),holder.icon_iv);

        }catch (Exception e)
        {
            Log.e(Utils.EXCEPTION,e.toString());
        }


        if (entity.getReadStatus() == 0) {
            holder.cardView.setBackgroundResource(R.color.grey_background);
        } else {
            holder.cardView.setBackgroundResource(R.color.background);
        }
        return convertView;
    }

    private void populateImages(Utils.ReadStatusType type, ImageView icon_iv) {
        switch (type){
            case GCM_MBRECORDINGS:
            case GCM_CONTRACTOR:
            case GCM_CONTRACTOR_MBRECORDINGS:
                icon_iv.setImageResource(R.drawable.ic_measurement_book);
                break;
            case GCM_ESTIMATE_CREATED:
            case GCM_DETAILED_ESTIMATE_CREATED:
                icon_iv.setImageResource(R.drawable.ic_noti_estimation);
                break;
            case GCM_PROCUREMENT_CREATED:
            case GCM_WORKORDER_CREATED:
                icon_iv.setImageResource(R.drawable.ic_noti_workorder);
                break;
            case GCM_LOA_ISSUED:
            case GCM_AGREEMENT_DETAILS_CREATED:
                icon_iv.setImageResource(R.drawable.ic_noti_mbook);
                break;
            case GCM_ADMIN_SANCTION:
            case GCM_TECHNICAL_SANCTION:
                icon_iv.setImageResource(R.drawable.ic_noti_workorder);
                break;
            case GCM_DOCUMENT_UPLOADED:
                icon_iv.setImageResource(R.drawable.ic_measurement_book);
                break;
            case GCM_MILESTONE_CREATED:
                icon_iv.setImageResource(R.drawable.ic_noti_milestone);
                break;
            case GCM_VISUAL_AUDIT:
                icon_iv.setImageResource(R.drawable.ic_noti_dpr);
                break;
            case GCM_QC_INSPECTION:
                icon_iv.setImageResource(R.drawable.ic_noti_qc);
                break;
            case GCM_CONTRACTOR_DPR_CREATED:
                icon_iv.setImageResource(R.drawable.ic_noti_dpr);
                break;

        }
    }


    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            notificationList.clear();
            notificationList.addAll(allNotificationList);

        }

        prevOperation = SEARCH;

        String searchText = search.toLowerCase();



        if (searchText.length() != 0) {
            List<NotificationListEntity> tempNotifications = new ArrayList<>();
            for (NotificationListEntity entity : notificationList) {
               if (entity.getMessage()!=null)
               {
                 try {
                     if (entity.getMessage().contains(searchText)) {
                         tempNotifications.add(entity);
                     }
                 }catch (Exception e){
                     Log.e(Utils.EXCEPTION,e.toString());
                 }
               }
            }

            notificationList.clear();
            notificationList.addAll(tempNotifications);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (notificationList == null || notificationList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }

    static class ViewHolder {
        private TextView message_tv, created_tv;
        private CardView cardView;
        private ImageView icon_iv;
    }
}