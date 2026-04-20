package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;


import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DPRBOQListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DPRBOQListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Created by Srinivasv on 8/31/2017.
 */
public class DPRListAdapter extends BaseAdapter{

    private LayoutInflater inflater;
    private Context context;
    private TextView msg_tv;
    private List<DPRStatusListEntity> dprStatusListEntity,allDprStatusListEntity;
    private ViewHolder holder;
    private String status;
    private String searchText = "";
    private static final String SEARCH = "search";
    private String prevOperation = "";

    public DPRListAdapter(Context context, List<DPRStatusListEntity> dprStatusListEntity, TextView msg_tv,String status) {
        inflater = LayoutInflater.from(context);
        this.msg_tv=msg_tv;
        this.dprStatusListEntity=dprStatusListEntity;
        allDprStatusListEntity = new ArrayList<>(dprStatusListEntity);
        this.status=status;
        this.context=context;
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
        DPRStatusListEntity dprStatusListEntity = (DPRStatusListEntity) getItem(position);
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.dpr_item_adapter, null);
            holder = new ViewHolder();
            holder.dprRefNo_tv=(TextView)convertView.findViewById(R.id.dpr_ref_no_tv);
            holder.boqs_fl=(FlowLayout)convertView.findViewById(R.id.boqs_fl);
            holder.date_tv=(TextView)convertView.findViewById(R.id.date_tv);
            holder.checkboxes_ll=(LinearLayout)convertView.findViewById(R.id.checkboxes_ll);
            holder.ae_cb=(CheckBox)convertView.findViewById(R.id.ae_cb);
            holder.de_cb=(CheckBox)convertView.findViewById(R.id.de_cb);
            holder.ee_cb=(CheckBox)convertView.findViewById(R.id.ee_cb);
            convertView.setTag(holder);
        }else{
            holder = (ViewHolder) convertView.getTag();
        }

        holder.dprRefNo_tv.setText(dprStatusListEntity.getDprReferenceNumber());
        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(dprStatusListEntity.getCreatedAt())));


        if (dprStatusListEntity.getContractorDPRBOQsEntities() != null && !dprStatusListEntity.getContractorDPRBOQsEntities().isEmpty()) {
            while (holder.boqs_fl.getChildCount() != 0) {
                holder.boqs_fl.removeViewAt(holder.boqs_fl.getChildCount() - 1);
            }

            for (final DPRBOQListEntity boqEntity : dprStatusListEntity.getContractorDPRBOQsEntities()) {
                final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                boq.setText(boqEntity.getBoqItemNumber() + "  ");
                if (boqEntity.isBoqStatus()) {
                    //getResources().getColor(android.R.color.holo_orange_dark)
                    boq.setTextColor(Color.parseColor("#31B75E"));
                } else {
                    boq.setTextColor(Color.parseColor("#FFD100"));
                }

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
        private TextView dprRefNo_tv, date_tv;
        private FlowLayout boqs_fl;
        private CheckBox ae_cb,de_cb,ee_cb;
        private LinearLayout checkboxes_ll;

    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        if (prevOperation.equals(SEARCH)) {
            dprStatusListEntity.clear();
            dprStatusListEntity.addAll(allDprStatusListEntity);

        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // This will apply search on the works list data.
        if (searchText.length() != 0) {
            List<DPRStatusListEntity> tempBOQList = new ArrayList<>();
            for (DPRStatusListEntity entity : dprStatusListEntity) {
                if ((entity.getDprReferenceNumber() != null && entity.getDprReferenceNumber().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getBoqId() != null && entity.getBoqId().toLowerCase(Locale.getDefault()).contains(searchText))) {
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
