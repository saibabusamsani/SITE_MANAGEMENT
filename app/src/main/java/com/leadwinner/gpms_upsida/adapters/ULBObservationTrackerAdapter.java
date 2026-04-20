package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Lopamudra on 5/06/2018.
 */

public class ULBObservationTrackerAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<ULBObservationTrackerEntity> dataList;
    private final List<ULBObservationTrackerEntity> allWorkList;
    private final Animation scaleUp;
    private final String prevOperation = "";
    Context context;
    TextView msg_tv;

    public ULBObservationTrackerAdapter(Context context, List<ULBObservationTrackerEntity> dataList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.dataList = dataList;
        this.context = context;
        allWorkList = new ArrayList<>(dataList.size());
        allWorkList.addAll(dataList);
        this.msg_tv = msg_tv;
        scaleUp = AnimationUtils.loadAnimation(context, R.anim.scale_up_fast);
    }

    @Override
    public int getCount() {
        return dataList.size();
    }

    @Override
    public Object getItem(int position) {
        return dataList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        final ULBObservationTrackerEntity entity = (ULBObservationTrackerEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.ulb_observation_list_item_view, null);
            holder = new ViewHolder();
            holder.nameTv = convertView.findViewById(R.id.name_tv);
            holder.countTv = convertView.findViewById(R.id.count_tv);
            holder.cardView = convertView.findViewById(R.id.card_view);
            holder.iconIv = convertView.findViewById(R.id.icon_iv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.cardView.startAnimation(scaleUp);
        holder.nameTv.setTypeface(Typeface.DEFAULT);
        holder.nameTv.setText(MessageFormat.format("{0}", entity.getTypeName()));
        holder.countTv.setTypeface(Typeface.DEFAULT);
        holder.countTv.setText(MessageFormat.format("{0}", entity.getNoOfWorks()));
        switch (entity.getStage()) {
            case INCEPTIONS:
            case REQUISITIONS:
            case IN_PRINCIPLE_WORK_APPROVAL:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_visualization));
                break;
            case ESTIMATIONS:
            case DETAILED_ESTIMATIONS:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_estimation));
                break;
            case ADMIN_SANCTIONS:
            case TECHNICAL_SANCTIONS:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_asn));
                break;
            case PROCUREMENTS:
            case WORK_ORDERS:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_workorder));
                break;
            case QC_INSPECTIONS:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_qc));
                break;
            case MBRECORDINGS:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_mbook));
                break;
            case HINDRANCES:
            case EOATS:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_eoat));
                break;
            case DPRS:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_dpr));
                break;
            case BILLS:
            case WORK_SLIPS:
                holder.iconIv.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_noti_bill));
                break;
        }
        return convertView;
    }

    static class ViewHolder {
        private TextView nameTv;
        private TextView countTv;
        private CardView cardView;
        private ImageView iconIv;
    }
   /* public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            dataList.clear();
            dataList.addAll(allWorkList);
        }

        prevOperation = SEARCH;

        String searchText = search.toLowerCase();*/


    // This will apply search on the works list data.
       /* if (searchText.length() != 0) {
            List<ULBObservationTrackerEntity> tempWorkList = new ArrayList<>();
            for (ULBObservationTrackerEntity entity : dataList) {
                if (entity.getTypeName() !=null && entity.getTypeName().toLowerCase(Locale.getDefault()).contains(searchText))
                {
                    tempWorkList.add(entity);
                }
            }

            dataList.clear();
            dataList.addAll(tempWorkList);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }*/

   /* private void modifyVisibility() {
        if (dataList == null || dataList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }*/
}
