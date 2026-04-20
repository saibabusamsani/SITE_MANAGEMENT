package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;

import java.util.List;

/**
 * Created by Srinivasv on 8/20/2016.
 */
public class FunctionariesAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<FunctionariesEntity> functionaries;
    public final boolean[] checkedStatus;

    public FunctionariesAdapter(Context context, List<FunctionariesEntity> functionaries) {
        this.functionaries = functionaries;
        this.inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        checkedStatus = new boolean[functionaries.size()];
    }

    @Override
    public int getCount() {
        return functionaries.size();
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
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.send_sms_item, null);
        CheckedTextView checkedTextView = (CheckedTextView) convertView.findViewById(R.id.functionary_ctv);
        TextView name_tv = (TextView) convertView.findViewById(R.id.name);
        checkedTextView.setText(functionaries.get(position).getDesignation());
        name_tv.setText(functionaries.get(position).getEmployeeName() );
        checkedTextView.setChecked(checkedStatus[position]);
        return convertView;
    }
}
