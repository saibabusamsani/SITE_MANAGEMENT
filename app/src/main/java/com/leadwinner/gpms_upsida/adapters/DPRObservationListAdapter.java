package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DPRBOQListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.fragments.DPRHistoryViewNew;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DPRObservationListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final Context context;
    private final TextView msgTv;
    private final List<DPRStatusListEntity> dprStatusListEntity;
    private final List<DPRStatusListEntity> allDprStatusListEntity;
    private final String status, winCode, workName;
    private String prevOperation = "";

    public DPRObservationListAdapter(Context context, List<DPRStatusListEntity> dprStatusListEntity,
                                     TextView msgTv, String status, String winCode, String workName) {
        inflater = LayoutInflater.from(context);
        this.msgTv = msgTv;
        this.dprStatusListEntity = dprStatusListEntity;
        allDprStatusListEntity = new ArrayList<>(dprStatusListEntity);
        this.status = status;
        this.winCode = winCode;
        this.context = context;
        this.workName = workName;
    }

    @Override
    public int getCount() {
        return dprStatusListEntity.size();
    }

    @Override
    public Object getItem(int position) {
        return dprStatusListEntity.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        DPRStatusListEntity dprListEntity = (DPRStatusListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.dpr_all_list_item, parent, false);
            holder = new ViewHolder();
            holder.dprRefNo_tv = convertView.findViewById(R.id.dpr_ref_no_tv);
            holder.boqs_fl = convertView.findViewById(R.id.boqs_fl);
            holder.date_tv = convertView.findViewById(R.id.date_tv);
            holder.checkboxes_ll = convertView.findViewById(R.id.checkboxes_ll);
            holder.checkboxes_ll.setVisibility(View.GONE);
            holder.history_tv = convertView.findViewById(R.id.history_tv);
            holder.tb_wincode = convertView.findViewById(R.id.tb_wincode);
            holder.wincode_tv = convertView.findViewById(R.id.wincode_tv);
            holder.submitted_by_tv = convertView.findViewById(R.id.submitted_by_tv);
            holder.edit_btn = convertView.findViewById(R.id.edit_btn);
            holder.physicalStatusTv = convertView.findViewById(R.id.physical_status_tv);
            holder.delayReasonTv = convertView.findViewById(R.id.delay_reason_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        if (dprListEntity.getWinCode() != null) {
            holder.wincode_tv.setText(dprListEntity.getWinCode());
            holder.tb_wincode.setVisibility(View.VISIBLE);
        }
        holder.edit_btn.setVisibility(View.GONE);
        holder.dprRefNo_tv.setText(dprListEntity.getDprReferenceNumber());
        holder.submitted_by_tv.setText(dprListEntity.getSender());
        if (dprListEntity.getPhysicalStatus() != null && !dprListEntity.getPhysicalStatus().isEmpty()) {
            holder.physicalStatusTv.setText(dprListEntity.getPhysicalStatus());
        } else {
            holder.physicalStatusTv.setText("-");
        }
        if (dprListEntity.getDelayReasons() != null && !dprListEntity.getDelayReasons().isEmpty()) {
            holder.delayReasonTv.setText(dprListEntity.getDelayReasons());
        } else {
            holder.delayReasonTv.setText("-");
        }
        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(dprListEntity.getCreatedAt())));

        holder.history_tv.setOnClickListener(view -> {
            Bundle bundle = new Bundle();
            Fragment fragment = new DPRHistoryViewNew();
            ((MainActivity) context).setDprFormEntityList(null);
            bundle.putString("win_code", winCode);
            bundle.putString("work_name", workName);
            bundle.putString("dpr_record_id", dprListEntity.getDprReferenceNumber());
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = ((MainActivity) context).getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        });
        if (dprListEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }
        if (dprListEntity.getContractorDPRBOQsEntities() != null && !dprListEntity.getContractorDPRBOQsEntities().isEmpty()) {
            while (holder.boqs_fl.getChildCount() != 0) {
                holder.boqs_fl.removeViewAt(holder.boqs_fl.getChildCount() - 1);
            }

            for (final DPRBOQListEntity boqEntity : dprListEntity.getContractorDPRBOQsEntities()) {
                TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, parent,false);
                boq.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, boqEntity.getBoqItemNumber()));
                if (boqEntity.isBoqStatus()) {
                    boq.setTextColor(Color.parseColor("#31B75E"));
                    holder.history_tv.setVisibility(View.VISIBLE);
                } else {
                    boq.setTextColor(Color.parseColor("#FFD100"));
                }
                boq.setOnClickListener(v -> Utils.showContentDialog(context, boqEntity.getBoqItemDescription()));

                holder.boqs_fl.addView(boq);
            }
        }
        Utils.checkModuleVisibility(context, (ViewGroup) convertView);

        return convertView;
    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        final String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            dprStatusListEntity.clear();
            dprStatusListEntity.addAll(allDprStatusListEntity);

        }

        prevOperation = SEARCH;

        String searchText = search.toLowerCase();

        // This will apply search on the works list data.
        if (searchText.length() != 0) {
            List<DPRStatusListEntity> tempBOQList = new ArrayList<>();
            for (DPRStatusListEntity entity : dprStatusListEntity) {
                if ((entity.getDprReferenceNumber() != null && entity.getDprReferenceNumber().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getBoqItemNumber() != null && entity.getBoqItemNumber().toLowerCase(Locale.getDefault()).contains(searchText))) {
                    tempBOQList.add(entity);
                }
            }

            dprStatusListEntity.clear();
            dprStatusListEntity.addAll(tempBOQList);
        }


        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (dprStatusListEntity == null || dprStatusListEntity.size() == 0) {
            msgTv.setVisibility(View.VISIBLE);
        } else {
            msgTv.setVisibility(View.GONE);
        }
    }

    static class ViewHolder {
        private TextView dprRefNo_tv, date_tv, history_tv;
        private FlowLayout boqs_fl;
        private LinearLayout checkboxes_ll;
        private TableRow tb_wincode;
        private TextView wincode_tv;
        private TextView submitted_by_tv;
        private TextView edit_btn;
        private TextView physicalStatusTv;
        private TextView delayReasonTv;

    }
}
