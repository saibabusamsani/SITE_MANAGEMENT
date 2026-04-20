package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BOQMBookRecordsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordsListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;


public class MBookRecordsContactorListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<MBookRecordsListEntity> mbookRecordingList;
    private final List<MBookRecordsListEntity> allMBookRecordingList;
    private String prevOperation = "";
    private final TextView msg_tv;
    private final String workId;

    public MBookRecordsContactorListAdapter(Context context, List<MBookRecordsListEntity> mbookRecordingList,
                                            TextView msg_tv, String workId) {
        inflater = LayoutInflater.from(context);
        this.context = context;
        this.msg_tv = msg_tv;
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
        MBookRecordsListEntity mbookRecordingEntity = (MBookRecordsListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.mbook_records_list_item, null);
            holder = new ViewHolder();
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
            holder.mbookRefNo_tv = (TextView) convertView.findViewById(R.id.mbook_ref_no_tv);
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
            holder.submittedBy_tv = (TextView) convertView.findViewById(R.id.submitted_by_tv);
            holder.currentStatus_tv = (TextView) convertView.findViewById(R.id.current_status_tv);
            holder.boqs_fl = (FlowLayout) convertView.findViewById(R.id.boqs_fl);
            holder.winCode_tr = (TableRow) convertView.findViewById(R.id.wincode_tr);
            holder.tv_submitted_by = (TextView) convertView.findViewById(R.id.tv_submitted_by);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.tv_submitted_by.setText("Contractor");
        holder.winCode_tv.setText(mbookRecordingEntity.getWinCode());
        holder.mbookRefNo_tv.setText(mbookRecordingEntity.getMbReferenceNumber());
        holder.workName_tv.setText(mbookRecordingEntity.getWorkName());
        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(mbookRecordingEntity.getCreatedAt())));
        holder.submittedBy_tv.setText(mbookRecordingEntity.getContractorName() +  "\n"
                +mbookRecordingEntity.getMobileNumber()            );
        holder.currentStatus_tv.setText(mbookRecordingEntity.getCurrentStatus());

        if (mbookRecordingEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        }else {
            convertView.setBackgroundResource(R.color.background);
        }

        if (workId != null) {
            holder.workName_tv.setVisibility(View.GONE);
            holder.winCode_tr.setVisibility(View.GONE);
        }

        holder.workName_tv.setTag(position);

        holder.workName_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = Integer.parseInt(v.getTag().toString());
                Utils.showContentDialog(context, mbookRecordingList.get(position).getWorkName());
            }
        });

        if (mbookRecordingEntity.getBoqs() != null && !mbookRecordingEntity.getBoqs().isEmpty()) {
            while (holder.boqs_fl.getChildCount() != 0) {
                holder.boqs_fl.removeViewAt(holder.boqs_fl.getChildCount() - 1);
            }

            for (final BOQMBookRecordsListEntity boqEntity : mbookRecordingEntity.getBoqs()) {
                final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                boq.setText(boqEntity.getBoqItemNumber() + "  ");
                boq.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Utils.showContentDialog(context, boqEntity.getItemDescription());
                    }
                });

                holder.boqs_fl.addView(boq);
            }
        }
        return convertView;
    }

    static class ViewHolder {
        private TextView winCode_tv, mbookRefNo_tv, workName_tv, date_tv, submittedBy_tv, currentStatus_tv,tv_submitted_by;
        private FlowLayout boqs_fl;
        private TableRow winCode_tr;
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
            List<MBookRecordsListEntity> tempMBookRecords = new ArrayList<>();

            for (MBookRecordsListEntity entity : mbookRecordingList) {
                if (entity.getMbReferenceNumber()!=null && entity.getMbReferenceNumber().toLowerCase(Locale.getDefault()).contains(searchText)) {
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

    /*public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {
        // We have to do this because we will do filter on search data not doing filter on filter data again
        if (prevOperation.equals(FILTER)) {
            mbookRecordingList.clear();
            mbookRecordingList.addAll(allMBookRecordingList);
            if (searchText.length() != 0) {
                search(searchText);
            }
        }

        prevOperation = FILTER;

        this.filter = filter;
        // If there is no searchText we need to apply filter on all works
        if (searchText == null || searchText.length() == 0) {
            mbookRecordingList.clear();
            mbookRecordingList.addAll(allMBookRecordingList);
        }

        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {
            ArrayList<String> workType = null;
            ArrayList<String> wards = null;

            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }

            if (filter.get(FilterFragment.WARD) != null) {
                wards = filter.get(FilterFragment.WARD);
            }

            List<MBookRecordsListEntity> mbookRecordsList = new ArrayList<>();
            for (MBookRecordsListEntity entity : mbookRecordingList) {
                if ((workType.size() == 0 && wards.contains(entity.getWard()))
                        || (wards.size() == 0 && workType.contains(entity.getMainCategory()))
                        || (wards.contains(entity.getWard())) && workType.contains(entity.getMainCategory())) {
                    mbookRecordsList.add(entity);
                }
            }

            mbookRecordingList.clear();
            mbookRecordingList.addAll(mbookRecordsList);
        }
        // This will apply when there is no filter
        else if (searchText.length() != 0) {
            search(searchText);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }*/

    private void modifyVisibility() {
        if (mbookRecordingList == null || mbookRecordingList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }

    /*public void clearFilter() {
        mbookRecordingList.clear();
        mbookRecordingList.addAll(allMBookRecordingList);
        notifyDataSetChanged();
        modifyVisibility();
    }*/
}
