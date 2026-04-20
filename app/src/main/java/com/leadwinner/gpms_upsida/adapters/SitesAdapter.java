package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckedTextView;

import androidx.annotation.NonNull;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.models.GCMPreferencesUtils;

import java.util.List;

public class SitesAdapter extends ArrayAdapter<ULBEntity> {

    private final LayoutInflater inflater;
    private final String selectedProjectId;

    public SitesAdapter(Context context,
                        List<ULBEntity> objects) {
        super(context, android.R.layout.simple_list_item_2, objects);
        inflater = LayoutInflater.from(context);
        SharedPreferences preferences = GCMPreferencesUtils.getGCMPreferences(context);
        selectedProjectId = preferences.getString("ulbId", null);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        ULBEntity entity = getItem(position);
        if (convertView == null) {
            convertView = inflater.inflate(
                    R.layout.simple_list_item_single_choice, null);
        }
        CheckedTextView siteName = (CheckedTextView) convertView
                .findViewById(R.id.text1);
        siteName.setChecked(false);
        siteName.setText(entity.getUlbName());
        /*if (position == 0) {
            siteName.setChecked(true);
		}*/
        if (entity.getId() != 0 && (entity.getId() == Integer.parseInt(selectedProjectId))) {
            siteName.setChecked(true);
        } else {
            if (selectedProjectId == null && position == 0) {
                siteName.setChecked(true);
            }
        }
        return convertView;

    }

}
