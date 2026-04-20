package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SupplementaryListEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

import okhttp3.internal.Util;

public class ObservationSupplementaryAdapter extends BaseAdapter {
    private final LayoutInflater layoutInflater;
    private final Context context;
    private  List<SupplementaryListEntity> supplementary;
    private  List<SupplementaryListEntity> allWorksList;
    private String stage;
    private LinkedHashMap<String, ArrayList<String>> filter;
    private String searchText = "";
    private String prevOperation = "";
    TextView msg_tv;

    public ObservationSupplementaryAdapter(Context context, List<SupplementaryListEntity> supplementary, String stage,TextView msg_tv) {
        layoutInflater = LayoutInflater.from(context);
        this.context = context;
        this.supplementary = supplementary;
        this.stage = stage;
        this.msg_tv=msg_tv;
        allWorksList=new ArrayList<>(supplementary.size());
        allWorksList.addAll(supplementary);
    }

    @Override
    public int getCount() {
        return supplementary.size();
    }

    @Override
    public Object getItem(int position) {
        return supplementary.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup viewGroup) {
        SupplementaryListEntity supplementaryListEntity = (SupplementaryListEntity) getItem(position);
        ViewHolder viewHolder;
        if (convertView == null) {
            convertView = layoutInflater.inflate(R.layout.observation_supplementary_item, null);
            viewHolder = new ViewHolder();
            viewHolder.wincode_tv=convertView.findViewById(R.id.wincode_tv);
            viewHolder.work_name_tv=convertView.findViewById(R.id.work_name_tv);
            viewHolder.modifiedDate=convertView.findViewById(R.id.modifiedDate);
            viewHolder.reference_tv=convertView.findViewById(R.id.reference_tv);
            viewHolder.sender=convertView.findViewById(R.id.sender);
            viewHolder.receiver=convertView.findViewById(R.id.receiver);
            viewHolder.currentStatus=convertView.findViewById(R.id.currentStatus);
            viewHolder.financialstatement=convertView.findViewById(R.id.financialstatement);

            convertView.setTag(viewHolder);
        }
        else
        {
            viewHolder= (ViewHolder) convertView.getTag();
        }
        viewHolder.wincode_tv.setText(supplementaryListEntity.getWinCode());
        viewHolder.reference_tv.setText(supplementaryListEntity.getSubstitutionReferenceNumber());
        viewHolder.work_name_tv.setText(supplementaryListEntity.getWorkName());
        if (supplementaryListEntity.getModifiedAt()!=0){
            viewHolder.modifiedDate.setText(DateAndTimeUtils.getFormattedDateTime(new Date(supplementaryListEntity.getModifiedAt())));
        }else {
            viewHolder.modifiedDate.setText("-");
        }
        viewHolder.sender.setText(MessageFormat.format("{0}({1})", supplementaryListEntity.getCurrentApproverEmployeeName(), supplementaryListEntity.getCurrentApproverDesignationName()));
        viewHolder.receiver.setText(MessageFormat.format("{0}({1})", supplementaryListEntity.getNextApproverEmployeeName(), supplementaryListEntity.getNextApproverEmployeeDesignationName()));
        String status=supplementaryListEntity.getCurrentStatus();
        viewHolder.currentStatus.setText(status);
        switch (status) {
        case "SUBMITTED":
            viewHolder.currentStatus.setTextColor(context.getResources().getColor(R.color.yellow_button));
            break;
        case "REJECTED":
            viewHolder.currentStatus.setTextColor(context.getResources().getColor(R.color.red));
            break;
        case "FORWARD":
            viewHolder.currentStatus.setTextColor(context.getResources().getColor(R.color.blue));
            break;
        default:
            viewHolder.currentStatus.setTextColor(context.getResources().getColor(R.color.green_dark));
            break;
        }
//        viewHolder.financialstatement;
        Utils.checkModuleVisibility(context, (ViewGroup) convertView);
        return convertView;
    }

    static class ViewHolder {
        private TextView modifiedDate;
        private TextView wincode_tv;
        private TextView work_name_tv;
        private TextView reference_tv;
        private TextView sender;
        private TextView receiver;
        private TextView currentStatus;
        private TextView financialstatement;

    }
    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            supplementary.clear();
            supplementary.addAll(allWorksList);
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            supplementary.clear();
            supplementary.addAll(allWorksList);
        }

        // This will apply search on the works list data.
        if (searchText.length() != 0) {
            List<SupplementaryListEntity> tempWorkList = new ArrayList<>();
            for (SupplementaryListEntity entity : supplementary) {
                if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getCurrentApproverDesignationName() != null && entity.getCurrentApproverDesignationName().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getCurrentApproverEmployeeName()!=null && entity.getCurrentApproverEmployeeName().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getNextApproverEmployeeName()!=null && entity.getNextApproverEmployeeName().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getNextApproverEmployeeDesignationName()!=null && entity.getNextApproverEmployeeDesignationName().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getWorkName()!=null && entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getCurrentStatus()!=null && entity.getCurrentStatus().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getSubstitutionReferenceNumber()!=null && entity.getSubstitutionReferenceNumber().toLowerCase(Locale.getDefault()).contains(searchText))
                {
                    tempWorkList.add(entity);
                }
            }

            supplementary.clear();
            supplementary.addAll(tempWorkList);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (supplementary == null || supplementary.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }
}
