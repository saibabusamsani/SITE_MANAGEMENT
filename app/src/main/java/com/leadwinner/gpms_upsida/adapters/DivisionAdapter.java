package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DivisionsEntity;
import com.leadwinner.gpms_upsida.fragments.SubDivisionFragment;
import com.leadwinner.gpms_upsida.utils.Utils;


import java.util.List;

public class DivisionAdapter extends BaseAdapter implements View.OnClickListener {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<DivisionsEntity> divisionsEntityList;

    public DivisionAdapter(Context context, List<DivisionsEntity> divisionsEntityList) {
        inflater = LayoutInflater.from(context);
        this.divisionsEntityList = divisionsEntityList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return divisionsEntityList.size();
    }

    @Override
    public Object getItem(int position) {
        return divisionsEntityList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        DivisionsEntity divisionsEntity = (DivisionsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.divisions_list_item, null);
            holder = new ViewHolder();
            holder.tv_division_name = (TextView) convertView.findViewById(R.id.division_name_tv);
            holder.tv_no_of_work = (TextView) convertView.findViewById(R.id.tv_no_of_work);
            holder.s_no_tv = (TextView) convertView.findViewById(R.id.s_no_tv);
            holder.tv_percentage = (TextView) convertView.findViewById(R.id.tv_percentage);
            holder.no_of_divisions = (TextView) convertView.findViewById(R.id.no_of_divisions);
            holder.remaining_amount_tv = (TextView) convertView.findViewById(R.id.remaining_amount_tv);
            holder.executed_amount_tv = (TextView) convertView.findViewById(R.id.executed_amount_tv);

            holder.view_more_btn=(Button) convertView.findViewById(R.id.view_more_btn);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.tv_division_name.setText(divisionsEntity.getWardName());
        holder.tv_no_of_work.setText(""+divisionsEntity.getTotalWorks());
        holder.tv_percentage.setText(""+String.format("%.2f", divisionsEntity.getPercentage())+"%");
        holder.no_of_divisions.setText(""+divisionsEntity.getLocalitiesCount());
        int pos=position+1;
        holder.s_no_tv.setText(""+pos);
        holder.remaining_amount_tv.setVisibility(View.GONE);
        holder.executed_amount_tv.setVisibility(View.GONE);
        holder.remaining_amount_tv.setText(""+ Utils.getAmount(divisionsEntity.getRemainingAmount()));
        holder.executed_amount_tv.setText(""+ Utils.getAmount(divisionsEntity.getExecutedAmount()));

        holder.view_more_btn.setTag(position);
        holder.view_more_btn.setOnClickListener(this);

        return convertView;
    }

    @Override
    public void onClick(View v) {
        DivisionsEntity entity = divisionsEntityList.get((Integer) v.getTag());
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("wardCode", entity.getWardCode());
        bundle.putString("wardName",entity.getWardName());
        fragment = new SubDivisionFragment();

        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    static class ViewHolder {
        private TextView tv_division_name,tv_no_of_work,s_no_tv,tv_percentage,no_of_divisions,remaining_amount_tv,executed_amount_tv;
        private LinearLayout division_ll;
        private Button view_more_btn;
    }
}
