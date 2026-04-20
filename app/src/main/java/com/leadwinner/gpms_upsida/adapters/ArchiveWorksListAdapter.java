package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.fragments.SnapshotFragment;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by office999 on 6/04/2016.
 */
public class ArchiveWorksListAdapter extends BaseAdapter implements OnClickListener {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<WorksListEntity> worksList;

    public ArchiveWorksListAdapter(Context context, List<WorksListEntity> worksList) {
        inflater = LayoutInflater.from(context);
        this.worksList = worksList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return worksList.size();
    }

    @Override
    public Object getItem(int position) {
        return worksList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        WorksListEntity workEntity = (WorksListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.works_list_item, null);
            holder = new ViewHolder();
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.win_tv = (TextView) convertView.findViewById(R.id.win_tv);
            holder.mainCategory_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
            //    holder.mbookHistory_iv = (ImageView) convertView.findViewById(R.id.mbook_history_iv);
            holder.watchlist_iv = (ImageView) convertView.findViewById(R.id.watchlist_iv);
            holder.snapshot_tv = (TextView) convertView.findViewById(R.id.snapshot_tv);
            holder.works_tv = (TextView) convertView.findViewById(R.id.works_tv);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.progress_tv = (TextView) convertView.findViewById(R.id.progress_tv);
            holder.analytics_tv = (TextView) convertView.findViewById(R.id.analytics_tv);
            holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.ward_lbl_tv = (TextView) convertView.findViewById(R.id.ward_lbl_tv);
            holder.workStageTr =  convertView.findViewById(R.id.workStageTr);
            holder.workStage =  convertView.findViewById(R.id.workStage);
            holder.agreement_no_tr =  convertView.findViewById(R.id.agreement_no_tr);
            holder.contractor_name_tr =  convertView.findViewById(R.id.contractor_name_tr);
            holder.bill_type_tr =  convertView.findViewById(R.id.bill_type_tr);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.workName_tv.setText(workEntity.getSubject());
        holder.win_tv.setText(workEntity.getWinCode());
        holder.mainCategory_tv.setText(workEntity.getMainCategory());
        holder.status_tv.setText(workEntity.getStatusName());
        holder.progress_tv.setText(String.format("%.2f", workEntity.getWorkProgressPercentage()) + "%");
       if (workEntity.getStatusName()!=null){
           holder.workStage.setText(workEntity.getArchiveConstants());
       }else {
           holder.workStage.setText("-");
       }

        //setting wards and localities in textview
        Utils.displayWardsLocality(context,workEntity.getWard(),workEntity.getLocality(),holder.ward_tv);


        holder.workName_tv.setTag(position);
        holder.snapshot_tv.setTag(position);
        //    holder.mbookHistory_iv.setVisibility(View.GONE);
        holder.ward_tv.setVisibility(View.GONE);
        holder.ward_lbl_tv.setVisibility(View.GONE);
        holder.watchlist_iv.setVisibility(View.GONE);
        holder.works_tv.setVisibility(View.GONE);
        holder.agreement_no_tr.setVisibility(View.GONE);
        holder.workStageTr.setVisibility(View.VISIBLE);
        holder.contractor_name_tr.setVisibility(View.GONE);
        holder.bill_type_tr.setVisibility(View.GONE);
        holder.analytics_tv.setVisibility(View.INVISIBLE);

        holder.workName_tv.setOnClickListener(this);
        holder.snapshot_tv.setOnClickListener(this);

        return convertView;
    }

    static class ViewHolder {
        private TextView workName_tv;
        private TextView snapshot_tv;
        private TextView works_tv;
        private TextView win_tv;
        private TextView status_tv;
        private TextView progress_tv;
        private TextView analytics_tv;
        private TextView mainCategory_tv;
        private ImageView watchlist_iv;
        private TextView ward_tv;
        private TextView ward_lbl_tv;
        private LinearLayout workStageTr;
        private TextView workStage;
        private LinearLayout agreement_no_tr;
        private LinearLayout contractor_name_tr;
        private LinearLayout bill_type_tr;
    }

    @Override
    public void onClick(final View v) {
        WorksListEntity entity = worksList.get((Integer) v.getTag());
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("win_code", entity.getWinCode());
        bundle.putBoolean("is_archive", true);
        if (v.getId() == R.id.work_name_tv) {
            Utils.showContentDialog(context, entity.getSubject());
        } else if (v.getId() == R.id.snapshot_tv) {
            fragment = new SnapshotFragment();
        }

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
}
