package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.EoatEntity;
import com.leadwinner.gpms_upsida.fragments.EoatApprovalFragment;
import com.leadwinner.gpms_upsida.fragments.SanctionApprovalHistoryListFragment;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;


public class EOATListAdapter extends BaseAdapter implements View.OnClickListener {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<EoatEntity> eoatList;
    private final String workName;
    private final double estAmount;
    private final String curruentDesignationId;
    private final int flag;

    public EOATListAdapter(Context context, List<EoatEntity> eoatList,
                           double estAmount, String workName, String curruentDesignationId, int flag) {
        inflater = LayoutInflater.from(context);
        this.eoatList = eoatList;
        this.context = context;
        this.workName = workName;
        this.estAmount = estAmount;
        this.curruentDesignationId = curruentDesignationId;
        this.flag = flag;
    }

    @Override
    public int getCount() {
        return eoatList.size();
    }

    @Override
    public Object getItem(int position) {
        return eoatList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        EoatEntity eoatEntity = (EoatEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.eoat_list_item, null);
            holder = new ViewHolder();
            holder.tv_period_of_ext = convertView.findViewById(R.id.tv_period_of_ext);
            holder.tv_status = convertView.findViewById(R.id.tv_status);
            holder.tv_submitted_by = convertView.findViewById(R.id.tv_submitted_by);
            holder.verify_tv = convertView.findViewById(R.id.verify_tv);
            holder.history_tv = convertView.findViewById(R.id.history_tv);
            holder.tv_eoat_ref_num = convertView.findViewById(R.id.tv_eoat_ref_num);
            holder.tv_recommended_period_of_ext = convertView.findViewById(R.id.tv_recommended_period_of_ext);
            holder.tb_wincode = convertView.findViewById(R.id.tb_wincode);
            holder.wincode_tv = convertView.findViewById(R.id.wincode_tv);
            holder.tv_type_of = convertView.findViewById(R.id.tv_type_of);
            holder.edit_btn = convertView.findViewById(R.id.edit_btn);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (eoatEntity.getWinCode() != null) {
            holder.wincode_tv.setText(eoatEntity.getWinCode());
            holder.tb_wincode.setVisibility(View.VISIBLE);
        }

        holder.tv_period_of_ext.setText(MessageFormat.format("{0} Days", eoatEntity.getExtenstionPeriod()));
        holder.tv_status.setText(eoatEntity.getEoatStatus());
        holder.tv_eoat_ref_num.setText(eoatEntity.getReferenceNumber());

        holder.history_tv.setTag(position);
        holder.verify_tv.setTag(position);
        holder.edit_btn.setTag(position);

        holder.history_tv.setOnClickListener(this);
        holder.verify_tv.setOnClickListener(this);
        holder.edit_btn.setOnClickListener(this);

        if (eoatEntity.getNextApproverEmployeeId() != null && eoatEntity.getNextApproverEmployeeId().equals(curruentDesignationId)
                && !eoatEntity.getEoatStatus().equalsIgnoreCase("APPROVED")) {
            holder.edit_btn.setVisibility(View.VISIBLE);
        } else {
            holder.edit_btn.setVisibility(View.GONE);

        }
        if (flag == 0 && eoatEntity.getNextApproverEmployeeId() != null && eoatEntity.getNextApproverEmployeeId().equals(curruentDesignationId)
                && !eoatEntity.getEoatStatus().equalsIgnoreCase("APPROVED")
                && !eoatEntity.getEoatStatus().equalsIgnoreCase("REJECTED")) {
            holder.verify_tv.setVisibility(View.VISIBLE);
        } else {
            holder.verify_tv.setVisibility(View.GONE);

        }
        if (eoatEntity.isInitiatedByContractor()) {
            holder.tv_submitted_by.setText(MessageFormat.format("{0}(Contractor)", eoatEntity.getContractorName()));
        } else if (!eoatEntity.isInitiatedByContractor()) {
            holder.tv_submitted_by.setText(MessageFormat.format("{0}({1})", eoatEntity.getCreatedBy(), eoatEntity.getCreatedByDesignation()));
        }
        if (eoatEntity.getExtensionPeriodApproved() != 0) {
            holder.tv_recommended_period_of_ext.setText(MessageFormat.format("{0} Days", eoatEntity.getExtensionPeriodApproved()));
        } else {
            holder.tv_recommended_period_of_ext.setText(" - ");
        }
        if (eoatEntity.getTypeOfEoat() != 0) {
            if (eoatEntity.getTypeOfEoat() == 1) {
                holder.tv_type_of.setText(context.getString(R.string.provisional));
            } else {
                holder.tv_type_of.setText(context.getString(R.string.Final));
            }
        } else {
            holder.tv_type_of.setText("-");
        }

        Utils.checkModuleVisibility(context, (ViewGroup) convertView);

        return convertView;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {

        EoatEntity entity = eoatList.get((Integer) v.getTag());
        Fragment fragment;
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        Bundle bundle = new Bundle();

        int viewId = v.getId();

        if (viewId == R.id.history_tv) {
            showApprovalLogs(entity.getWinCode(), entity.getReferenceNumber());
        } else if (viewId == R.id.verify_tv) {
            fragment = new EoatApprovalFragment();
            bundle.putDouble("estimateAmount", estAmount);
            bundle.putString("win_code", entity.getWinCode());
            bundle.putString("work_name", workName);
            bundle.putString("refNum", entity.getReferenceNumber());
            bundle.putSerializable("eoatEntity", entity);

            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        } else if (viewId == R.id.edit_btn) {
            fragment = new EoatApprovalFragment();
            bundle.putDouble("estimateAmount", estAmount);
            bundle.putString("win_code", entity.getWinCode());
            bundle.putString("work_name", workName);
            bundle.putString("refNum", entity.getReferenceNumber());
            bundle.putBoolean("isFromEdit", true);
            bundle.putSerializable("eoatEntity", entity);

            String backStackName2 = fragment.getClass().getName();
            transaction.addToBackStack(backStackName2);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }

    }

    public void showApprovalLogs(String winCode, String refNumber) {
        Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        bundle.putString("detailEstimatedId", "");
        bundle.putString("winCode", winCode);
        bundle.putString("workFlowType", "EOAT");
        bundle.putString("referenceNumber", refNumber);
        DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
        historyListFragment.setArguments(bundle);
        historyListFragment.setCancelable(false);
        historyListFragment.show(fragmentTransaction, "Dialog");
    }

    static class ViewHolder {
        private TextView tv_period_of_ext, tv_status, tv_submitted_by, verify_tv, history_tv, tv_eoat_ref_num, tv_recommended_period_of_ext;
        private TableRow tb_wincode;
        private TextView tv_type_of;
        private TextView wincode_tv;
        private TextView edit_btn;
    }
}
