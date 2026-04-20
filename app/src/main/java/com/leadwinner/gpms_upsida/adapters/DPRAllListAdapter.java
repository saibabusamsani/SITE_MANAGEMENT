package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DPRBOQListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.fragments.DPRAllBoqViewFragment;
import com.leadwinner.gpms_upsida.fragments.DPRHistoryViewNew;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Created by Srinivasv on 8/31/2017.
 */
public class DPRAllListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final Context context;
    private final TextView msg_tv;
    private final List<DPRStatusListEntity> dprStatusListEntity;
    private final List<DPRStatusListEntity> allDprStatusListEntity;
    private final String status,winCode,workName;
    private String prevOperation = "";

    public DPRAllListAdapter(Context context, List<DPRStatusListEntity> dprStatusListEntity,
                             TextView msg_tv, String status,String winCode,String workName) {
        inflater = LayoutInflater.from(context);
        this.msg_tv = msg_tv;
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

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final DPRStatusListEntity dprStatusListEntity = (DPRStatusListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.dpr_all_list_item, null);
            holder = new ViewHolder();
            holder.dprRefNo_tv =  convertView.findViewById(R.id.dpr_ref_no_tv);
            holder.status_tv =  convertView.findViewById(R.id.status_tv);
            holder.submitted_by_tv =  convertView.findViewById(R.id.submitted_by_tv);
            holder.physical_status_tv =  convertView.findViewById(R.id.physical_status_tv);
            holder.boqs_fl =  convertView.findViewById(R.id.boqs_fl);
            holder.date_tv =  convertView.findViewById(R.id.date_tv);
            holder.checkboxes_ll =  convertView.findViewById(R.id.checkboxes_ll);
            holder.checkboxes_ll.setVisibility(View.GONE);
            holder.history_tv =  convertView.findViewById(R.id.history_tv);
            holder.edit_btn =  convertView.findViewById(R.id.edit_btn);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (dprStatusListEntity.getStatus()!=null) {
            holder.status_tv.setText(dprStatusListEntity.getStatus());
            holder.status_tv.setVisibility(View.VISIBLE);
        }

        if (dprStatusListEntity.getDprReferenceNumber() !=null){
            holder.dprRefNo_tv.setText(dprStatusListEntity.getDprReferenceNumber());
        }else {
            holder.dprRefNo_tv.setText(" - ");
        }

        if (dprStatusListEntity.getSender() !=null){
            holder.submitted_by_tv.setText(dprStatusListEntity.getSender());
            holder.submitted_by_tv.setVisibility(View.VISIBLE);
        }
       if (dprStatusListEntity.getStatus()!=null&&!dprStatusListEntity.getStatus().equals("SUBMITTED")){
           holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(dprStatusListEntity.getModifiedAt())));
       }else {
           holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(dprStatusListEntity.getCreatedAt())));

       }
        if (dprStatusListEntity.getDelayReasons()!=null&&!dprStatusListEntity.getDelayReasons().isEmpty()){
            holder.physical_status_tv.setText(dprStatusListEntity.getDelayReasons());
        }else {
            holder.physical_status_tv.setText("-");

        }
        holder.edit_btn.setVisibility(View.GONE);
       holder.edit_btn.setOnClickListener(view -> {
               boolean ii = Utils.getPermission2(context, Utils.PERMISSION_MOB_DPR_VIEW);
             try{
                 if (ii) {
                     Bundle bundle = new Bundle();
                     bundle.putBoolean("isFromEdit", true);
                     bundle.putString("status", dprStatusListEntity.getStatus());
                     bundle.putString("dprReferenceNumber",dprStatusListEntity.getDprReferenceNumber());
                     Fragment fragment = new DPRAllBoqViewFragment();
                     if (dprStatusListEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
                         Utils.changeReadStatusData(context, dprStatusListEntity.getDprReferenceNumber(), Utils.ReadStatusType.CONTRACTOR_DPR);
                     }
                     FragmentTransaction transaction = ((MainActivity) context).getSupportFragmentManager().beginTransaction();
                     String backStackName = fragment.getClass().getName();
                     transaction.addToBackStack(backStackName);
                     fragment.setArguments(bundle);
                     transaction.replace(R.id.container, fragment);
                     transaction.commit();
                 } else {
                     Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
                 }

           } catch (Exception e) {
               Log.e(Utils.EXCEPTION,e.toString());
           }
       });
        holder.history_tv.setOnClickListener(view -> {
            Bundle bundle = new Bundle();
            Fragment fragment = new DPRHistoryViewNew();
            ((MainActivity) context).setDprFormEntityList(null);
            bundle.putString("win_code",winCode);
            bundle.putString("work_name",workName);
            bundle.putString("dpr_record_id", dprStatusListEntity.getDprReferenceNumber());
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = ((MainActivity)context).getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        });
        if (dprStatusListEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }
        if (dprStatusListEntity.getContractorDPRBOQsEntities() != null && !dprStatusListEntity.getContractorDPRBOQsEntities().isEmpty()) {
            while (holder.boqs_fl.getChildCount() != 0) {
                holder.boqs_fl.removeViewAt(holder.boqs_fl.getChildCount() - 1);
            }

            for (final DPRBOQListEntity boqEntity : dprStatusListEntity.getContractorDPRBOQsEntities()) {
                TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                boq.setText(MessageFormat.format("{0}  ", boqEntity.getBoqItemNumber()));
                if (status.equals("dprAllBoqList")) {
                    if (boqEntity.isBoqStatus()) {
                        boq.setTextColor(Color.parseColor("#31B75E"));
                        holder.history_tv.setVisibility(View.VISIBLE);
                    } else {
                        boq.setTextColor(Color.parseColor("#FFD100"));
                    }
                }
                boq.setOnClickListener(v -> Utils.showContentDialog(context, boqEntity.getBoqItemDescription()));

                holder.boqs_fl.addView(boq);
            }
        }

        return convertView;
    }

    static class ViewHolder {
        private TextView dprRefNo_tv,status_tv, date_tv,history_tv,submitted_by_tv,physical_status_tv;
        private FlowLayout boqs_fl;
        private LinearLayout checkboxes_ll;
        private TextView edit_btn;

    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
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
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }
}
