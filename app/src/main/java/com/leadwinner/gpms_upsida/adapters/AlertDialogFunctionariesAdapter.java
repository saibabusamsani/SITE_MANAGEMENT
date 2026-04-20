package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;

import java.text.MessageFormat;
import java.util.List;

public class AlertDialogFunctionariesAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<FunctionariesEntity> functionariesEntities;

    AlertDialogFunctionariesAdapter(Context context, List<FunctionariesEntity> functionariesEntities) {
        this.inflater = LayoutInflater.from(context);
        this.functionariesEntities = functionariesEntities;
    }

    @Override
    public int getCount() {
        return functionariesEntities.size();
    }

    @Override
    public Object getItem(int position) {
        return functionariesEntities.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        FunctionariesEntity functionaries = (FunctionariesEntity)getItem(position);
        ViewHolder viewHolder;
        if(convertView==null){
            convertView = inflater.inflate(R.layout.alert_dialog_for_functionaries_view,null);
            viewHolder = new ViewHolder();
            viewHolder.slno = convertView.findViewById(R.id.slno);
            viewHolder.designation_tv = convertView.findViewById(R.id.designation_tv);
            viewHolder.employee_tv = convertView.findViewById(R.id.employee_tv);
            viewHolder.mobile_number = convertView.findViewById(R.id.mobile_number);
            convertView.setTag(viewHolder);
        }else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.slno.setText(MessageFormat.format("{0}", position + 1));
        viewHolder.designation_tv.setText(functionaries.getDesignation());
        viewHolder.employee_tv.setText(functionaries.getName());
        viewHolder.mobile_number.setText(functionaries.getPhoneNumber());

        return convertView;
    }
    static class ViewHolder{
        private TextView slno, designation_tv, employee_tv,mobile_number;
    }
}
