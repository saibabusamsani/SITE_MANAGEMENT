package com.leadwinner.gpms_upsida.adapters;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;

import java.util.ArrayList;
import java.util.List;

public class AutoCompleteTextViewArrayAdapter extends ArrayAdapter<DropdownDataEntity> {
    private final Context mContext;
    private final List<DropdownDataEntity> mDropdownDataEntitys;
    private final List<DropdownDataEntity> mDropdownDataEntitysAll;
    private final int mLayoutResourceId;
    private final boolean isCodeToBeVisible;

    public AutoCompleteTextViewArrayAdapter(Context context, int resource, List<DropdownDataEntity> DropdownDataEntitys,String title,boolean isCodeToBeVisible) {
        super(context, resource, DropdownDataEntitys);
        this.mContext = context;
        this.mLayoutResourceId = resource;
        this.isCodeToBeVisible = isCodeToBeVisible;
        this.mDropdownDataEntitys = new ArrayList<>(DropdownDataEntitys);
        this.mDropdownDataEntitysAll = new ArrayList<>(DropdownDataEntitys);

    }

    public int getCount() {
        return mDropdownDataEntitys.size();
    }

    public DropdownDataEntity getItem(int position) {
        return mDropdownDataEntitys.get(position);
    }

    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        try {
            if (convertView == null) {                    
                LayoutInflater inflater = ((Activity) mContext).getLayoutInflater();
                convertView = inflater.inflate(mLayoutResourceId, parent, false);
            }
            DropdownDataEntity DropdownDataEntity = getItem(position);
            TextView name = (TextView) convertView.findViewById(android.R.id.text1);
            if (isCodeToBeVisible){
                if (DropdownDataEntity.getDesignationName()!=null&&!DropdownDataEntity.getDesignationName().isEmpty())
                {
                    name.setText(DropdownDataEntity.getName()+"("+DropdownDataEntity.getDesignationName()+")");
                }else {
                    name.setText(DropdownDataEntity.getName());

                }
            }else {
                name.setText(DropdownDataEntity.getName());

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return convertView;
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            public String convertResultToString(Object resultValue) {
                String result="";
                if (isCodeToBeVisible){
                    if (((DropdownDataEntity) resultValue).getDesignationName()!=null&&!((DropdownDataEntity) resultValue).getDesignationName().isEmpty())
                    {
                        result=((DropdownDataEntity) resultValue).getName()+"("+((DropdownDataEntity) resultValue).getDesignationName()+")";
                    }else {
                        result=((DropdownDataEntity) resultValue).getName();

                    }
                }else {
                    result=((DropdownDataEntity) resultValue).getName();

                }
                return result;
            }

            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                FilterResults filterResults = new FilterResults();
                List<DropdownDataEntity> DropdownDataEntitysSuggestion = new ArrayList<>();
                if (constraint != null) {
                    for (DropdownDataEntity DropdownDataEntity : mDropdownDataEntitysAll) {
                        if (DropdownDataEntity.getName().toLowerCase().contains(constraint.toString().toLowerCase())||
                                (DropdownDataEntity.getDesignationName()!=null&& DropdownDataEntity.getDesignationName().toLowerCase().contains(constraint.toString().toLowerCase()))) {
                            DropdownDataEntitysSuggestion.add(DropdownDataEntity);
                        }
                    }
                    filterResults.values = DropdownDataEntitysSuggestion;
                    filterResults.count = DropdownDataEntitysSuggestion.size();
                }
                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                mDropdownDataEntitys.clear();
                if (results != null && results.count > 0) {
                    // avoids unchecked cast warning when using mDropdownDataEntitys.addAll((ArrayList<DropdownDataEntity>) results.values);
                    for (Object object : (List<?>) results.values) {
                        if (object instanceof DropdownDataEntity) {
                            mDropdownDataEntitys.add((DropdownDataEntity) object);
                        }
                    }
                    notifyDataSetChanged();
                } else if (constraint == null) {
                    // no filter, add entire original list back in
                    mDropdownDataEntitys.addAll(mDropdownDataEntitysAll);
                    notifyDataSetInvalidated();
                }
            }
        };
    }
    public boolean isValidItemSelected(String selectedItem){

        Log.e("FundTextBool12", selectedItem);
        if (selectedItem != null && !selectedItem.isEmpty()) {

            // avoids unchecked cast warning when using mDropdownDataEntitys.addAll((ArrayList<DropdownDataEntity>) results.values);
            for (DropdownDataEntity object : mDropdownDataEntitysAll) {
                String s=object.getCode()+"-"+object.getName();
                if (s.trim().equals(selectedItem.trim())) {
                    Log.e("FundTextTrue", s+" -- "+selectedItem);
                    return true;
                }
            }
        }
        return false;
        }


}