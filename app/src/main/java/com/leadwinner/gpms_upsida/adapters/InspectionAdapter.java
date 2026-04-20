package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckedTextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ChecklistEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;


public class InspectionAdapter extends ArrayAdapter<ChecklistEntity> {

    private final LayoutInflater inflater;
    private final int checklistType;

    public InspectionAdapter(Context context,
                             List<ChecklistEntity> checklists, int checklistType) {
        super(context, R.layout.inspection_list_item, checklists);
        inflater = LayoutInflater.from(context);
        this.checklistType = checklistType;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ChecklistEntity checklistEntity = getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.inspection_list_item, null);
            holder = new ViewHolder();
            holder.checklist = (CheckedTextView) convertView.findViewById(R.id.checklist);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        assert checklistEntity != null;
        holder.checklist.setText(checklistEntity.getName());
        int CHECKLIST_DISABLED = 1;
        if (checklistType == CHECKLIST_DISABLED) {
            holder.checklist.setEnabled(false);
            if (checklistEntity.getStatus() == Utils.CHECKLIST_CHECKED) {
                holder.checklist.setChecked(true);
            } else {
                holder.checklist.setChecked(false);
            }
        }
        return convertView;
    }

    static class ViewHolder {
        CheckedTextView checklist;
    }

}

