package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.google.android.material.tabs.TabLayout;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.models.EmployeeDetailsUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

public class WorkInceptionListAdapter extends BaseAdapter {
    private LayoutInflater inflater;
    private Context context;
    private ViewHolder holder;
    private List<WorkInceptionEntity> list;
    private List<WorkInceptionEntity> allWorksList;
    private TextView msg_tv;
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private String prevOperation = "";
    private int type;
    public WorkInceptionListAdapter(Context context, List<WorkInceptionEntity> list, TextView msg_tv,int type) {
        inflater = LayoutInflater.from(context);
        this.list = list;
        this.context = context;
        this.msg_tv=msg_tv;
        this.type=type;
        allWorksList = new ArrayList<>(list.size());
        allWorksList.addAll(list);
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
        WorkInceptionEntity entity = (WorkInceptionEntity) getItem(position);
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.work_inception_list_item, null);
            holder = new ViewHolder();

            holder.work_name_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
            holder.filenameTv = (TextView) convertView.findViewById(R.id.filename_tv);
            holder.category_tv = (TextView) convertView.findViewById(R.id.category_tv);
            holder.created_by = (TextView) convertView.findViewById(R.id.created_by_tv);
            holder.created_at = (TextView) convertView.findViewById(R.id.created_at);
            holder.ulbName_tv = (TextView) convertView.findViewById(R.id.ulbName_tv);
            holder.submit_title = (TextView) convertView.findViewById(R.id.submit_title);
            holder.ulb_ll = (TableRow) convertView.findViewById(R.id.ulb_ll);
            holder.statusTr = convertView.findViewById(R.id.statusTr);
            holder.statusTv = convertView.findViewById(R.id.statusTv);
            holder.receiverTr = convertView.findViewById(R.id.receiverTr);
            holder.receiverTv = convertView.findViewById(R.id.receiverTv);
            holder.modified_at = convertView.findViewById(R.id.modified_at);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.work_name_tv.setText(entity.getWorkName());
        if (entity.getWinCode()!=null&&!entity.getWinCode().isEmpty()){
            holder.wincode_tv.setText(entity.getWinCode());
        }else {
            holder.wincode_tv.setText("-");

        }
        holder.category_tv.setText(entity.getMainCategory());
          Fragment topFragment = ((MainActivity)context).getTopFragment();



        if (Utils.isSuperAdmin(context))
        {
            holder.ulb_ll.setVisibility(View.VISIBLE);
            holder.ulbName_tv.setText(entity.getUlbName());

        }else
        {
            holder.ulb_ll.setVisibility(View.GONE);

        }


        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name())&&entity.getCurrentStatus()!=null){
            holder.statusTr.setVisibility(View.VISIBLE);
            holder.statusTv.setVisibility(View.VISIBLE);
            holder.statusTv.setText(entity.getCurrentStatus());
        }else  holder.statusTr.setVisibility(View.GONE);

        // holder.price_tv.setText(" " + Utils.getAmount(adminSanctionListEntity.getEstimatedAmount()));

		if (entity.getCreatedAt()!=0){
			holder.created_at.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getCreatedAt())));
		}else {
			holder.created_at.setText("-");
		}
		if (entity.getWorkModifiedAt()!=0){
			holder.modified_at.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getWorkModifiedAt())));
		}else {
			holder.modified_at.setText("-");
		}
        try{
            TableRow tr=(TableRow) holder.modified_at.getParent();
            if (Utils.isApprovalFlowEnabled(context,Utils.ApprovalStages.INCP.name())){
                tr.setVisibility(View.VISIBLE);
            }else { tr.setVisibility(View.GONE);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name())){
            if (type==1) {
                holder.created_by.setVisibility(View.VISIBLE);
                if (EmployeeDetailsUtils.getEmployeeNameDesignation(entity.getCurrentApproverEmployeeName(),entity.getCurrentApproverDesignation()).equals("-")){
                    holder.created_by.setVisibility(View.GONE);
                    holder.submit_title.setText("Submitted At ");
                }
                holder.created_by.setText(EmployeeDetailsUtils.getEmployeeNameDesignation(entity.getCurrentApproverEmployeeName(),entity.getCurrentApproverDesignation()));
            }else {
                holder.created_by.setVisibility(View.GONE);
                holder.submit_title.setText("Submitted At ");
            }

            holder.receiverTv.setText(EmployeeDetailsUtils.getEmployeeNameDesignation(entity.getNextApproverEmployee(),entity.getNextApproverDesignation()));


        }else {
            holder.created_by.setVisibility(View.VISIBLE);
            holder.created_by.setText(EmployeeDetailsUtils.getEmployeeNameDesignation(entity.getName(),entity.getDesignation()));
            holder.submit_title.setText("Submitted At ");
            holder.receiverTr.setVisibility(View.GONE);
        }
        holder.filenameTv.setText(entity.getFileNumber());

        Utils.changeLableName(context,(ViewGroup)convertView);
        return convertView;
    }

    static class ViewHolder {
        private TextView work_name_tv, wincode_tv,category_tv,created_at,created_by;
        private TextView ulbName_tv;
        private TextView submit_title;
        private TableRow ulb_ll;
        private TableRow statusTr;
        private TextView statusTv;
        private TableRow receiverTr;
        private TextView receiverTv;
        private TextView modified_at;
        private TextView filenameTv;
    }
    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            list.clear();
            list.addAll(allWorksList);
            if (filter != null && filter.size() != 0) {
               // applyFilter(filter);
            }
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            list.clear();
            list.addAll(allWorksList);
        }

        // This will apply search on the works list data.
        if (searchText.length() != 0) {
            List<WorkInceptionEntity> tempWorkList = new ArrayList<>();
            for (WorkInceptionEntity entity : list) {
                if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getMainCategory() != null && entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getEmployeeName() != null && entity.getEmployeeName().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempWorkList.add(entity);
                }
            }

            list.clear();
            list.addAll(tempWorkList);
        }
        // This will apply filter if there is no search
        else if (filter != null && filter.size() != 0) {
           // applyFilter(filter);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (list == null || list.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }

    public void clearFilter() {
        list.clear();
        list.addAll(allWorksList);
        notifyDataSetChanged();
        modifyVisibility();
    }
}
