package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordsListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MBookRecordsObservationListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<MBookRecordsListEntity> mbookRecordingList;
    private final List<MBookRecordsListEntity> allMBookRecordingList;
    private final TextView msgtv;
    private final String workId;
    private String prevOperation = "";

    public MBookRecordsObservationListAdapter(Context context, List<MBookRecordsListEntity> mbookRecordingList,
                                              TextView msgtv, String workId) {
        inflater = LayoutInflater.from(context);
        this.context = context;
        this.msgtv = msgtv;
        this.mbookRecordingList = mbookRecordingList;
        allMBookRecordingList = new ArrayList<>(mbookRecordingList.size());
        allMBookRecordingList.addAll(mbookRecordingList);
        this.workId = workId;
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
        final MBookRecordsListEntity mbookRecordingEntity = (MBookRecordsListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.mbook_records_list_item, parent, false);
            holder = new ViewHolder();
            holder.winCodeTv = convertView.findViewById(R.id.win_code_tv);
            holder.mbookRefNoTv = convertView.findViewById(R.id.mbook_ref_no_tv);
            holder.workNameTv = convertView.findViewById(R.id.work_name_tv);
            holder.dateTv = convertView.findViewById(R.id.date_tv);
            holder.submittedByTv = convertView.findViewById(R.id.submitted_by_tv);
            holder.currentStatusTv = convertView.findViewById(R.id.current_status_tv);
            holder.boqsFl = convertView.findViewById(R.id.boqs_fl);
            holder.winCodeTr = convertView.findViewById(R.id.wincode_tr);
            holder.mbPageNoTv = convertView.findViewById(R.id.mb_page_no_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        Utils.addFileNumberUI(context, mbookRecordingEntity.getWinCode(), mbookRecordingEntity.getFileNumber(), (ViewGroup) convertView, 1, true, false, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);
        holder.winCodeTv.setText(mbookRecordingEntity.getWinCode());
        holder.mbookRefNoTv.setText(mbookRecordingEntity.getMbReferenceNumber());
        holder.mbPageNoTv.setText(String.valueOf(mbookRecordingEntity.getPageNumber()));
        holder.workNameTv.setText(mbookRecordingEntity.getWorkName());
        holder.dateTv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(mbookRecordingEntity.getCreatedAt())));
        holder.submittedByTv.setText(MessageFormat.format("{0}\n{1} ", mbookRecordingEntity.getSubmittedByDesignation(), mbookRecordingEntity.getSubmittedByName()));
        holder.currentStatusTv.setText(mbookRecordingEntity.getCurrentStatus());

        if (workId != null) {
            holder.workNameTv.setVisibility(View.GONE);
            holder.winCodeTr.setVisibility(View.GONE);
        }

        holder.workNameTv.setTag(position);

        holder.workNameTv.setOnClickListener(v -> Utils.showContentDialog(context, mbookRecordingList.get(Integer.parseInt(v.getTag().toString())).getWorkName()));

        if (mbookRecordingEntity.getBoqs() != null && !mbookRecordingEntity.getBoqs().isEmpty()) {
            holder.boqsFl.setVisibility(View.VISIBLE);
        } else {
            holder.boqsFl.setVisibility(View.GONE);
        }
        holder.boqsFl.setOnClickListener(view -> Utils.getAlertDialogForBoqList(context, mbookRecordingEntity.getBoqs()));

        Utils.checkModuleVisibility(context, (ViewGroup) convertView);

        return convertView;
    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        final String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            mbookRecordingList.clear();
            mbookRecordingList.addAll(allMBookRecordingList);
        }

        prevOperation = SEARCH;

        String searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works


        if (searchText.length() != 0) {
            List<MBookRecordsListEntity> tempMBookRecords = new ArrayList<>();

            for (MBookRecordsListEntity entity : mbookRecordingList) {
                if (entity.getMbReferenceNumber().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        (entity.getEmployeeName() + " ").
                                toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getDesignation().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getCurrentStatus().toLowerCase(Locale.getDefault()).contains(searchText)) {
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
            msgtv.setVisibility(View.VISIBLE);
        } else {
            msgtv.setVisibility(View.GONE);
        }
    }


    static class ViewHolder {
        private TextView winCodeTv;
        private TextView mbookRefNoTv;
        private TextView workNameTv;
        private TextView dateTv;
        private TextView submittedByTv;
        private TextView currentStatusTv;
        private TextView boqsFl;
        private TextView mbPageNoTv;
        private TableRow winCodeTr;
    }
}
