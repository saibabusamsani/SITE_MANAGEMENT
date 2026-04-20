package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import androidx.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.NavigationItem;

import java.util.List;


public class NavigationAdapter extends ArrayAdapter<NavigationItem> {
    private final LayoutInflater inflater;

    public NavigationAdapter(Context context, List<NavigationItem> dataItems) {
        super(context, R.layout.navigation_list_item, dataItems);
        inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        NavigationItem item = getItem(position);
        // Inflate the views from XML
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.navigation_list_item, null);
            holder = new ViewHolder();
            holder.title = (TextView) convertView
                    .findViewById(R.id.title);
            holder.subTitle_tv = (TextView) convertView.findViewById(R.id.sub_title_tv);
            holder.icon = (ImageView) convertView
                    .findViewById(R.id.icon);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.title.setText(item.getTitle());
        if (item.getSubTitle() != null && item.getSubTitle().length() != 0) {
            holder.subTitle_tv.setText(item.getSubTitle());
            holder.subTitle_tv.setVisibility(View.VISIBLE);
        } else {
            holder.subTitle_tv.setVisibility(View.GONE);
        }
        holder.icon.setImageDrawable(item.getResId());
        return convertView;
    }

    static class ViewHolder {

        public TextView title, subTitle_tv;
        private ImageView icon;

    }
}
