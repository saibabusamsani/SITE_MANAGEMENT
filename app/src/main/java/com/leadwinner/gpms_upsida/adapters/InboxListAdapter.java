package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Created by office999 on 6/04/2016.
 */
public class InboxListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<MBookRecordingEntity> mbookRecordingList;
    private final List<MBookRecordingEntity> allMBookRecordingList;
    private String prevOperation = "";
    private final TextView msg_tv;

    public InboxListAdapter(Context context, List<MBookRecordingEntity> mbookRecordingList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.mbookRecordingList = mbookRecordingList;
        allMBookRecordingList = new ArrayList<>(mbookRecordingList.size());
        allMBookRecordingList.addAll(mbookRecordingList);
        this.msg_tv = msg_tv;
        this.context = context;
    }

    @Override
    public int getCount() {
        return mbookRecordingList.size();
    }

    @Override
    public Object getItem(int position) {
        return mbookRecordingList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        MBookRecordingEntity mbookRecordingEntity = (MBookRecordingEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.inbox_list_item, null);
            holder = new ViewHolder();
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.win_code_tvv);
            holder.mbookRefNo_tv = (TextView) convertView.findViewById(R.id.mbook_ref_no_tv);
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
            holder.createdBy_tv = (TextView) convertView.findViewById(R.id.created_by_tv);
            holder.isRecordFrom_iv=(ImageView)convertView.findViewById(R.id.is_record_from_iv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.winCode_tv.setText(mbookRecordingEntity.getWinCode());
        holder.mbookRefNo_tv.setText(mbookRecordingEntity.getMbReferenceNumber());
        holder.workName_tv.setText(mbookRecordingEntity.getWorkName());
        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(mbookRecordingEntity.getCreatedAt())));
        holder.createdBy_tv.setText(MessageFormat.format("{0}\n{1}", mbookRecordingEntity.getSenderDesignation(), mbookRecordingEntity.getSenderFirstName()));
        if(mbookRecordingEntity.isRecordedFromCloud()){
            holder.isRecordFrom_iv.setImageResource(R.drawable.ic_cloud);
        }else{
            holder.isRecordFrom_iv.setImageResource(R.drawable.ic_mobile);
        }
        convertView.setBackgroundResource(R.color.background);
        holder.workName_tv.setTag(position);
        holder.workName_tv.setOnClickListener(v -> {
            int position1 = Integer.parseInt(v.getTag().toString());
            Utils.showContentDialog(context, mbookRecordingList.get(position1).getWorkName());
        });
        Utils.changeLableName(context,(ViewGroup) convertView);
		Utils.addFileNumberUI(context, mbookRecordingEntity.getWinCode(), mbookRecordingEntity.getFileNumber(), (ViewGroup) convertView, 2, true, false, 2, null, R.color.background);
        return convertView;
    }

    static class ViewHolder {
        private TextView winCode_tv;
        private TextView mbookRefNo_tv;
        private TextView workName_tv;
        private TextView date_tv;
        private TextView createdBy_tv;
        private ImageView isRecordFrom_iv;
    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            mbookRecordingList.clear();
            mbookRecordingList.addAll(allMBookRecordingList);
        }

        prevOperation = SEARCH;

        String searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works


        if (searchText.length() != 0) {
            List<MBookRecordingEntity> tempMBookRecords = new ArrayList<>();

            for (MBookRecordingEntity entity : mbookRecordingList) {
                if (entity.getMbReferenceNumber().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        (entity.getSenderFirstName()).
                                toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getSenderDesignation().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempMBookRecords.add(entity);
                }
            }
            mbookRecordingList.clear();
            mbookRecordingList.addAll(tempMBookRecords);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (mbookRecordingList == null || mbookRecordingList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }
}
