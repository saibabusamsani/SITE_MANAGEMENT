package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SMSEntity;
import com.leadwinner.gpms_upsida.fragments.FragmementSMSFunctionary;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Created by Srinivasv on 8/26/2016.
 */
public class SMSAdapter extends BaseAdapter implements View.OnClickListener {
    private final List<SMSEntity> smsEntityList;
    private final LayoutInflater inflater;
    private final Context context;

    public SMSAdapter(Context context, List<SMSEntity> smsEntityList) {
        this.context = context;
        this.smsEntityList = smsEntityList;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getCount() {
        return smsEntityList.size();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.sms_list_item, null);
            holder = new ViewHolder();
            holder.workId_tv = convertView.findViewById(R.id.work_id_tv);
            holder.message_tv = convertView.findViewById(R.id.message_tv);
            holder.functionaries_tv = convertView.findViewById(R.id.functionaries_tv);
            holder.date_tv = convertView.findViewById(R.id.date_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        SMSEntity entity = smsEntityList.get(position);
        holder.workId_tv.setText(entity.getWinCode());
        holder.message_tv.setText(entity.getMessage());
        holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getCreatedDate())));
        holder.functionaries_tv.setOnClickListener(this);

        if (entity.getId() != null) {
            holder.functionaries_tv.setVisibility(View.VISIBLE);
        } else {
            holder.functionaries_tv.setVisibility(View.INVISIBLE);
        }

        holder.functionaries_tv.setTag(position);

        return convertView;
    }

    @Override
    public void onClick(View v) {
        SMSEntity entity = smsEntityList.get((Integer) v.getTag());
        Bundle bundle = new Bundle();
        AtomicReference<Fragment> fragment = new AtomicReference<>();

        // Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.functionaries_tv, () -> {
            bundle.putString("messageId", entity.getId());
            fragment.set(new FragmementSMSFunctionary());
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();

            if (fragment.get() != null) {
                // Handle the fragment transaction
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.get().setArguments(bundle);
                transaction.replace(R.id.container, fragment.get());
                transaction.commit();
            }
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(context, "No action defined for this view", Toast.LENGTH_SHORT).show();
        }
    }

    static class ViewHolder {
        TextView workId_tv, message_tv, functionaries_tv, date_tv;
    }

}
