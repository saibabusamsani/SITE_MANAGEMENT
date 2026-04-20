package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.HindranceRegisterEntity;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by Lopamudra on 22/03/2018.
 */

public class HindranceListAdapter extends BaseAdapter {
    private LayoutInflater inflater;
    private Context context;
    private ViewHolder holder;
    private List<HindranceRegisterEntity> list;

    public HindranceListAdapter(Context context, List<HindranceRegisterEntity> list, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.list = list;
        this.context = context;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        HindranceRegisterEntity entity = (HindranceRegisterEntity) getItem(position);
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.hindrance_list_item, null);
            holder = new ViewHolder();

            holder.tv_ref_num = (TextView) convertView.findViewById(R.id.tv_ref_num);
            holder.tv_nature_of_hinderance = (TextView) convertView.findViewById(R.id.tv_nature_of_hinderance);
            holder.tv_no_of_days = (TextView) convertView.findViewById(R.id.tv_no_of_days);
            holder.tb_wincode = (TableRow) convertView.findViewById(R.id.tb_wincode);
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (entity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            holder.tv_ref_num.setTypeface(null, Typeface.BOLD_ITALIC);
            holder.tv_nature_of_hinderance.setTypeface(null, Typeface.BOLD_ITALIC);
            holder.tv_no_of_days.setTypeface(null, Typeface.BOLD_ITALIC);
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            holder.tv_ref_num.setTypeface(null, Typeface.NORMAL);
            holder.tv_nature_of_hinderance.setTypeface(null, Typeface.NORMAL);
            holder.tv_no_of_days.setTypeface(null, Typeface.NORMAL);
            convertView.setBackgroundResource(R.color.background);
        }
        holder.tv_ref_num.setText(entity.getHindrenceReferenceNumber());
        holder.tv_nature_of_hinderance.setText(entity.getNatureOfHindrance());
        holder.tv_no_of_days.setText(entity.getNumberOfDaysEngineersRecommended() + "");
        if(entity.getWinCode()!=null ){
            holder.wincode_tv.setText(entity.getWinCode());
            holder.tb_wincode.setVisibility(View.VISIBLE);
        }
        Utils.checkModuleVisibility(context,(ViewGroup) convertView);

        return convertView;
    }

    static class ViewHolder {
        private TextView tv_ref_num, tv_nature_of_hinderance, tv_no_of_days;
        private TableRow tb_wincode;
        private TextView wincode_tv;
    }
}
