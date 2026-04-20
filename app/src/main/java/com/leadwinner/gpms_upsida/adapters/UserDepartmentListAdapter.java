package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.UserDepartmentListEntity;
import com.leadwinner.gpms_upsida.fragments.UserDepartmentsWiseWorksListFragment;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;


/**
 * Created by parvez on 10/01/2020.
 */
public class UserDepartmentListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<UserDepartmentListEntity> lineEstimatesList;
    private final int type;

    public UserDepartmentListAdapter(Context context, List<UserDepartmentListEntity> lineEstimatesList, int type) {
        inflater = LayoutInflater.from(context);
        this.lineEstimatesList = lineEstimatesList;
        this.context = context;
        this.type = type;
    }

    @Override
    public int getCount() {
        return lineEstimatesList.size();
    }

    @Override
    public Object getItem(int position) {
        return lineEstimatesList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final UserDepartmentListEntity userDepartmentListEntity = (UserDepartmentListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.user_departments_list_item, parent, false);
            holder = new ViewHolder();
            holder.serial_no_tv = convertView.findViewById(R.id.serial_no_tv);
            holder.client_lable_tv = convertView.findViewById(R.id.client_lable_tv);
            holder.total_works_tv = convertView.findViewById(R.id.total_works_tv);
            holder.estimate_amount_tv = convertView.findViewById(R.id.estimate_amount_tv);
            holder.tv_expenditure_amount = convertView.findViewById(R.id.tv_expenditure_amount);
            holder.expenditure_percentage_tv = convertView.findViewById(R.id.expenditure_percentage_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }


        holder.serial_no_tv.setText((position+1)+"");


        holder.client_lable_tv.setText(userDepartmentListEntity.getClientName());
        holder.total_works_tv.setText(userDepartmentListEntity.getTotalWorks()+"");
        holder.estimate_amount_tv.setText(Utils.getAmount(userDepartmentListEntity.getTotalEstimatedCost()));
        holder.tv_expenditure_amount.setText(Utils.getAmount(userDepartmentListEntity.getTotalExpenditureCost()));
        holder.expenditure_percentage_tv.setText(Utils.roundTwoDecimalsBigDec(userDepartmentListEntity.getExpenditurePercentage())+" %");


        Utils.changeLableName(context, (ViewGroup) convertView);

        holder.client_lable_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment = new UserDepartmentsWiseWorksListFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("clientCode",userDepartmentListEntity.getClientCode());
                bundle.putString("clientName",userDepartmentListEntity.getClientName());
                fragment.setArguments(bundle);

                FragmentTransaction transaction = ((MainActivity)context).getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.container, fragment);
                transaction.addToBackStack(fragment.getClass().getName());
                transaction.commit();
            }
        });


        return convertView;
    }

    static class ViewHolder {
        private TextView serial_no_tv;
        private TextView client_lable_tv;
        private TextView total_works_tv;
        private TextView estimate_amount_tv;
        private TextView tv_expenditure_amount;
        private TextView expenditure_percentage_tv;

    }


}
