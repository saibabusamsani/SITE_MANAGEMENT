package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.SpinnerAdapter;
import android.widget.TextView;


import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;


public class CustomSpinnerForEoatDesiAdapter extends BaseAdapter implements SpinnerAdapter {

    private final Context activity;
    public List<String> list;

    public CustomSpinnerForEoatDesiAdapter(Context context, List<String> list) {
        this.list=list;
        activity = context;
    }
    public CustomSpinnerForEoatDesiAdapter(Context context, ArrayList<DropdownDataEntity> list,String title) {
        this.list=new ArrayList<>();
        this.list.add("Select "+title);
        for (DropdownDataEntity dropdownDataEntity:list){
            this.list.add(dropdownDataEntity.getCode()+"-"+dropdownDataEntity.getName());
        }
        activity = context;
    }



    public int getCount()
    {
        return list.size();
    }

    public Object getItem(int i)
    {
        return list.get(i);
    }

    public long getItemId(int i)
    {
        return (long)i;
    }



    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        TextView txt = new TextView(activity);
        txt.setPadding(16, 5, 5, 5);
        txt.setTextSize(18);
        txt.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        txt.setText(list.get(position));
        txt.setBackgroundColor(Color.parseColor("#ffffff"));
        txt.setTextColor(Color.parseColor("#000000"));
        return  txt;
    }

    public View getView(int i, View view, ViewGroup viewgroup) {
        TextView txt = new TextView(activity);
        txt.setGravity(Gravity.CENTER | Gravity.START);
        txt.setPadding(16, 5, 5, 5);
        txt.setTextSize(16);
        txt.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
        txt.setText(list.get(i));
        txt.setTextColor(Color.parseColor("#000000"));
        return  txt;
    }

}
