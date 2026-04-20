package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.VisualAuditListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Created by Srinivasv on 12/28/2017.
 */
public class VisualAuditListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<VisualAuditListEntity> visualAuditList;
    private final List<VisualAuditListEntity> allVisualAuditList;
    private final TextView msg_tv;
    private String prevOperation = "";

    public VisualAuditListAdapter(Context context, List<VisualAuditListEntity> visualAuditList, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.visualAuditList = visualAuditList;
        allVisualAuditList = new ArrayList<>(visualAuditList.size());
        allVisualAuditList.addAll(visualAuditList);

        this.msg_tv = msg_tv;
    }

    @Override
    public int getCount() {
        return visualAuditList.size();
    }

    @Override
    public Object getItem(int position) {
        return visualAuditList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        VisualAuditListEntity visualAuditEntity = (VisualAuditListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.visual_audit_list_item_view, null);
            holder = new ViewHolder();
            holder.residentName_tv=(TextView)convertView.findViewById(R.id.resident_name_tv);
            holder.submittedBy_tv=(TextView)convertView.findViewById(R.id.submitted_by_tv);
            holder.createdDate_tv=(TextView)convertView.findViewById(R.id.created_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (visualAuditEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            holder.residentName_tv.setTypeface(null, Typeface.BOLD_ITALIC);
            holder.submittedBy_tv.setTypeface(null, Typeface.BOLD_ITALIC);
            holder.createdDate_tv.setTypeface(null, Typeface.BOLD_ITALIC);
            convertView.setBackgroundResource(R.color.grey_background);

        }else{
            holder.residentName_tv.setTypeface(null, Typeface.NORMAL);
            holder.submittedBy_tv.setTypeface(null, Typeface.NORMAL);
            holder.createdDate_tv.setTypeface(null, Typeface.NORMAL);
            convertView.setBackgroundResource(R.color.background);


        }
        holder.residentName_tv.setText(""+visualAuditEntity.getResidentName());
        holder.submittedBy_tv.setText(""+visualAuditEntity.getEmployeeName()+"\n"
                +visualAuditEntity.getDesignationName());
        holder.createdDate_tv.setText(""+ DateAndTimeUtils.getFormattedDateTimeForQcInspection(visualAuditEntity.getCreatedAt()));

        modifyVisibility();
        return convertView;
    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            visualAuditList.clear();
            visualAuditList.addAll(allVisualAuditList);

        }

        prevOperation = SEARCH;
        String searchText = search.toLowerCase();
        if (searchText.length() != 0) {
            List<VisualAuditListEntity> tempVisualAuditList = new ArrayList<>();
            for (VisualAuditListEntity entity : visualAuditList) {
                if ((entity.getResidentName() != null && entity.getResidentName().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getDesignationName() != null && entity.getDesignationName().toLowerCase(Locale.getDefault()).contains(searchText))) {
                    tempVisualAuditList.add(entity);
                }
            }
            visualAuditList.clear();
            visualAuditList.addAll(tempVisualAuditList);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }


    static class ViewHolder {
        private TextView residentName_tv,submittedBy_tv,createdDate_tv;
        }

    private void modifyVisibility() {
        if (visualAuditList == null || visualAuditList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }
}
