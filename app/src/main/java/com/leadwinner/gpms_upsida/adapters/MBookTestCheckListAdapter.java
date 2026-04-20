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
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Created by office999 on 6/04/2016.
 */
public class MBookTestCheckListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<MBookRecordingEntity> mbookRecordingList;
    private final List<MBookRecordingEntity> allMBookRecordingList;
    private String prevOperation = "";
    private final TextView msg_tv;
    public final boolean[] checkBoxStates;

    public MBookTestCheckListAdapter(Context context, List<MBookRecordingEntity> mbookRecordingList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.context = context;
        this.msg_tv = msg_tv;
        this.mbookRecordingList = mbookRecordingList;
        allMBookRecordingList = new ArrayList<>(mbookRecordingList.size());
        allMBookRecordingList.addAll(mbookRecordingList);
        checkBoxStates = new boolean[mbookRecordingList.size()];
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

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        MBookRecordingEntity mbookRecordingEntity = (MBookRecordingEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.mbook_test_check_list_item, null);
            holder = new ViewHolder();
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
            holder.mbookRefNo_ctv = (CheckedTextView) convertView.findViewById(R.id.mbook_ref_no_ctv);
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
            holder.submittedBy_tv = (TextView) convertView.findViewById(R.id.submitted_by_tv);
            holder.boqs_fl = (FlowLayout) convertView.findViewById(R.id.boqs_fl);
            holder.isRecordFrom_iv=(ImageView)convertView.findViewById(R.id.is_record_from_iv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.winCode_tv.setText(mbookRecordingEntity.getWinCode());
        holder.mbookRefNo_ctv.setText(mbookRecordingEntity.getMbReferenceNumber());
        holder.workName_tv.setText(mbookRecordingEntity.getWorkName());
        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(mbookRecordingEntity.getCreatedAt())));
        holder.submittedBy_tv.setText(mbookRecordingEntity.getSenderDesignation() + "\n" +
                mbookRecordingEntity.getSenderFirstName());

        holder.mbookRefNo_ctv.setChecked(checkBoxStates[position]);
        holder.workName_tv.setTag(position);

        holder.workName_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = Integer.parseInt(v.getTag().toString());
                Utils.showContentDialog(context, mbookRecordingList.get(position).getWorkName());
            }
        });

        if (mbookRecordingEntity.getBoqMeasurementsList() != null
                && !mbookRecordingEntity.getBoqMeasurementsList().isEmpty()) {
            while (holder.boqs_fl.getChildCount() != 0) {
                holder.boqs_fl.removeViewAt(holder.boqs_fl.getChildCount() - 1);
            }

            for (final BOQMeasurementEntity boqEntity : mbookRecordingEntity.getBoqMeasurementsList()) {
                final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                boq.setText(boqEntity.getBoqItemNumber() + "  ");
                boq.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Utils.showContentDialog(context, boqEntity.getBoqItemDescription());
                    }
                });

                holder.boqs_fl.addView(boq);
            }
        }
        if(mbookRecordingEntity.isRecordedFromCloud()){
            holder.isRecordFrom_iv.setImageResource(R.drawable.ic_cloud);
        }else{
            holder.isRecordFrom_iv.setImageResource(R.drawable.ic_mobile);
        }

		Utils.addFileNumberUI(context, mbookRecordingEntity.getWinCode(), mbookRecordingEntity.getFileNumber(), (ViewGroup) convertView, 2, true, false, 2, null, R.color.background);

        return convertView;
    }

    static class ViewHolder {
        private CheckedTextView mbookRefNo_ctv;
        private TextView winCode_tv;
        private TextView workName_tv;
        private TextView date_tv;
        private TextView submittedBy_tv;
        private FlowLayout boqs_fl;
        private ImageView isRecordFrom_iv;
    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            mbookRecordingList.clear();
            mbookRecordingList.addAll(allMBookRecordingList);
            /*if (filter != null && filter.size() != 0) {
                applyFilter(filter);
            }*/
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
                    //     || entity.getCurrentStatus().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempMBookRecords.add(entity);
                }
            }

            mbookRecordingList.clear();
            mbookRecordingList.addAll(tempMBookRecords);
        }/* else if (filter != null && filter.size() != 0) {
            applyFilter(filter);
        }*/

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
