package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.EoatSpinnerEntity;

import java.util.ArrayList;

public class EoatMultiSpinnerAdapter extends ArrayAdapter<EoatSpinnerEntity> {


    private Context mContext;
    private ArrayList<EoatSpinnerEntity> listState;
    private EoatMultiSpinnerAdapter myAdapter;
    private boolean isFromView = false;
    private EditText reason_et;

    public EoatMultiSpinnerAdapter(Context context, int i, ArrayList<EoatSpinnerEntity> spinnerEntityArrayList, EditText reason_et) {
        super(context, i, spinnerEntityArrayList);
        this.mContext = context;
        this.listState = (ArrayList<EoatSpinnerEntity>) spinnerEntityArrayList;
        this.myAdapter = this;
        this.reason_et=reason_et;
    }


    @Override
    public View getDropDownView(int position, View convertView,
                                ViewGroup parent) {
        return getCustomView(position, convertView, parent);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final ViewHolder holder;
        if (convertView == null) {
            LayoutInflater layoutInflator = LayoutInflater.from(mContext);
            convertView = layoutInflator.inflate(R.layout.spinner_item_for_eoat, null);
            holder = new ViewHolder();
            holder.mTextView = (TextView) convertView
                    .findViewById(R.id.text);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.mTextView.setText("Select reason");
        holder.mTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
        return holder.mTextView;
    }

    public View getCustomView(final int position, View convertView,
                              ViewGroup parent) {

        final ViewHolder holder;
        if (convertView == null) {
            LayoutInflater layoutInflator = LayoutInflater.from(mContext);
            convertView = layoutInflator.inflate(R.layout.spinner_item_for_eoat, null);
            holder = new ViewHolder();
            holder.mTextView = (TextView) convertView
                    .findViewById(R.id.text);
            holder.mCheckBox = (CheckBox) convertView
                    .findViewById(R.id.checkbox);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.mTextView.setText(listState.get(position).getTitle());

        // To check weather checked event fire from getview() or user input
        isFromView = true;
        holder.mCheckBox.setChecked(listState.get(position).isSelected());
        isFromView = false;

        holder.mCheckBox.setTag(position);
        holder.mCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                int getPosition = (Integer) buttonView.getTag();

                if (!isFromView) {
                    listState.get(position).setSelected(isChecked);
                }
                ArrayList<String> selectedHindrenceList=new ArrayList<>();
                for(int i=0;i<listState.size();i++){
                    if(listState.get(i).isSelected()){
                        if(i==0) {
                            selectedHindrenceList.add(listState.get(i).getTitle());
                        }else{
                            selectedHindrenceList.add("\n" + listState.get(i).getTitle());
                        }
                        if(selectedHindrenceList.size()>0) {
                            reason_et.setEnabled(false);
                            reason_et.setText(selectedHindrenceList.toString().replaceAll("\\[", "").replaceAll("\\]", ""));
                            reason_et.setVisibility(View.VISIBLE);
                        }
                    }
                }
                if(selectedHindrenceList.size()==0){
                    reason_et.setText("");
                    reason_et.setVisibility(View.GONE);
                }
            }
        });
        return convertView;
    }

    private class ViewHolder {
        private TextView mTextView;
        private CheckBox mCheckBox;
    }
}

