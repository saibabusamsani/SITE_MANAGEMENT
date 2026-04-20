package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.fragments.TechEvaContractosWorkListFragment;

import java.util.List;

import static com.leadwinner.gpms_upsida.fragments.TechnicalEvaluationFragment.removableList;

public class TechnicalEvaluationContractorAdapter extends RecyclerView.Adapter<TechnicalEvaluationContractorAdapter.MyViewHolder> {

    private final List<ProcurementEntity> list;
    private Context context;

    public TechnicalEvaluationContractorAdapter(List<ProcurementEntity> list, Context context) {
        this.context = context;
        this.list = list;
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        public final TextView contractor_name_tv;
        public final CheckBox remove_cb;

        public MyViewHolder(View view) {
            super(view);

            context = view.getContext();
            contractor_name_tv = (TextView) view.findViewById(R.id.contractor_name_tv);
            remove_cb = (CheckBox) view.findViewById(R.id.remove_cb);

        }
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tech_eva_contractor_list_item, parent, false);

        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        final ProcurementEntity entity = list.get(position);
        holder.contractor_name_tv.setText(entity.getContractorName());
        // holder.info_tv.setText(ulbDesignationEntity.getUlbName());


        holder.remove_cb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b) {
                    removableList.add(entity.getContractorCode());
                } else {
                    if (removableList.contains(entity.getContractorCode())) {
                        removableList.remove(entity.getContractorCode());
                    }
                }
            }
        });
        holder.contractor_name_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putString("contractor_code", "");
                Fragment fragment = new TechEvaContractosWorkListFragment();
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
