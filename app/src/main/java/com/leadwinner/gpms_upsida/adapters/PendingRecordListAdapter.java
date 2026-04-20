package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.PendingRecordEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

/**
 * Created by office999 on 6/04/2016.
 */
public class PendingRecordListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<PendingRecordEntity> pendingRecordsList;
    private final String workId;

    public PendingRecordListAdapter(Context context, List<PendingRecordEntity> pendingRecordsList, String workId) {
        inflater = LayoutInflater.from(context);
        this.pendingRecordsList = pendingRecordsList;
        this.context = context;
        this.workId = workId;
    }

    @Override
    public int getCount() {
        return pendingRecordsList.size();
    }

    @Override
    public Object getItem(int position) {
        return pendingRecordsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        PendingRecordEntity pendingRecordEntity = (PendingRecordEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.pending_records_list_item, null);
            holder = new ViewHolder();
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.ulb_tv = (TextView) convertView.findViewById(R.id.ulb_tv);
            holder.winCode_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
            holder.mbookRefNo_tv = (TextView) convertView.findViewById(R.id.mbook_ref_no_tv);
            holder.employee_tv = (TextView) convertView.findViewById(R.id.employee_tv);
            holder.pendingTime_tv = (TextView) convertView.findViewById(R.id.pending_time_tv);
            holder.ulb_tr = (TableRow) convertView.findViewById(R.id.ulb_tr);
            holder.winCode_tr = (TableRow) convertView.findViewById(R.id.wincode_tr);
            holder.current_status_tv = (TextView) convertView.findViewById(R.id.current_status_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.workName_tv.setText(pendingRecordEntity.getWorkName());
        holder.winCode_tv.setText(pendingRecordEntity.getWinCode());
        holder.mbookRefNo_tv.setText(pendingRecordEntity.getMbReferenceNumber());
        holder.employee_tv.setText(pendingRecordEntity.getDesignationName() + "\n" + pendingRecordEntity.getEmployeeName());
        holder.pendingTime_tv.setText(pendingRecordEntity.getPendingTime());
        holder.current_status_tv.setText(pendingRecordEntity.getCurrentStatus());


        if (pendingRecordEntity.getReadStatus() == 0) {
            convertView.setBackgroundResource(R.color.grey_background);


        }else {
            convertView.setBackgroundResource(R.color.background);

        }

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (loginDetails.isAdmin() || loginDetails.isSuperAdmin()) {
            holder.ulb_tv.setText(loginDetails.getUlbList().get(0).getUlbName());
            holder.ulb_tr.setVisibility(View.GONE);
        }

        holder.workName_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.showContentDialog(context, ((TextView) v).getText().toString());
            }
        });

        if (workId != null) {
            holder.workName_tv.setVisibility(View.GONE);
            holder.winCode_tr.setVisibility(View.GONE);
        }

        return convertView;
    }

    static class ViewHolder {
        private TextView ulb_tv, winCode_tv, mbookRefNo_tv, employee_tv, pendingTime_tv, current_status_tv,workName_tv;
        private TableRow ulb_tr, winCode_tr;
    }
}
