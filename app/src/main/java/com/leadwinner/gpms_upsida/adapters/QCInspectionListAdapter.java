package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RelativeLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionListEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Created by Srinivasv on 8/16/2017.
 */
public class QCInspectionListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<QCInspectionListEntity> qcInspectionList;
    private final List<QCInspectionListEntity> allQCInspectionList;
    private final TextView msgTv;
    private final Context context;
    private String prevOperation = "";

    public QCInspectionListAdapter(Context context, List<QCInspectionListEntity> qcInspectionList, TextView msgTv) {
        inflater = LayoutInflater.from(context);
        this.context = context;

        this.qcInspectionList = qcInspectionList;
        allQCInspectionList = new ArrayList<>(qcInspectionList.size());
        allQCInspectionList.addAll(qcInspectionList);
        this.msgTv = msgTv;
    }

    @Override
    public int getCount() {
        return qcInspectionList.size();
    }

    @Override
    public Object getItem(int position) {
        return qcInspectionList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        QCInspectionListEntity qcInspectiontEntity = (QCInspectionListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.qc_inspection_list_item, parent, false);
            holder = new ViewHolder();

            holder.inspectionNumberTv = convertView.findViewById(R.id.inspection_number_tv);
            holder.inspectionNameTv = convertView.findViewById(R.id.inspection_name_tv);
            holder.testTypeTv = convertView.findViewById(R.id.test_type_tv);
            holder.statusTv = convertView.findViewById(R.id.status_tv);
            holder.inspectedDateAndTimeTv = convertView.findViewById(R.id.inspected_date_and_time_tv);
            holder.tbWincode = convertView.findViewById(R.id.tb_wincode);
            holder.wincodeTv = convertView.findViewById(R.id.wincode_tv);
            holder.relativeLayout = convertView.findViewById(R.id.relative_layout);
            holder.currentStatusTv = convertView.findViewById(R.id.current_status_tv);
            holder.senderTr = convertView.findViewById(R.id.sender_tr);
            holder.senderTv = convertView.findViewById(R.id.sender_tv);
            holder.receiverTr = convertView.findViewById(R.id.recieiver_tr);
            holder.receiverTv = convertView.findViewById(R.id.receiver_tv);
            holder.commentsTv = convertView.findViewById(R.id.comments_tv);
            holder.parentComments = convertView.findViewById(R.id.parentComments);
            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
                holder.parentComments.setVisibility(View.GONE);
            } else {
                holder.parentComments.setVisibility(View.VISIBLE);
            }
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        if (qcInspectiontEntity.getWinCode() != null) {
            holder.wincodeTv.setText(qcInspectiontEntity.getWinCode());
            holder.tbWincode.setVisibility(View.VISIBLE);
        }
        if (qcInspectiontEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);

        }
        holder.inspectionNumberTv.setText(qcInspectiontEntity.getReferenceNumber());
        holder.inspectionNameTv.setText(qcInspectiontEntity.getName());
        holder.testTypeTv.setText(qcInspectiontEntity.getTestType());
        if (qcInspectiontEntity.getRemarks() != null) {
            holder.commentsTv.setText(qcInspectiontEntity.getRemarks());
        } else {
            holder.commentsTv.setText("-");
        }

        if (qcInspectiontEntity.getStatus() == 1) {
            holder.statusTv.setText("Pass");
        } else {
            holder.statusTv.setText("Fail");
        }
        holder.inspectedDateAndTimeTv.setText(DateAndTimeUtils.getFormattedDateTimeForQcInspection(qcInspectiontEntity.getCreatedAt()));
        modifyVisibility();
        setApprovalFlowView(holder, qcInspectiontEntity);
        Utils.checkModuleVisibility(context, (ViewGroup) convertView);
//        Utils.addFileNumberUI(context, qcInspectiontEntity.getWinCode(), qcInspectiontEntity.getFileNumber(), (ViewGroup) convertView, 1, true, false, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);


        return convertView;
    }

    private void setApprovalFlowView(ViewHolder holder, QCInspectionListEntity qcInspectiontEntity) {

        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
            holder.relativeLayout.setVisibility(View.VISIBLE);
            holder.currentStatusTv.setVisibility(View.VISIBLE);
            if (qcInspectiontEntity.getCurrentStatus() != null && !qcInspectiontEntity.getCurrentStatus().isEmpty()) {
                holder.currentStatusTv.setVisibility(View.VISIBLE);
                holder.currentStatusTv.setText(qcInspectiontEntity.getCurrentStatus());
            } else {
                holder.currentStatusTv.setVisibility(View.GONE);

            }
            showSenderReceiver(holder, qcInspectiontEntity);
        } else {
            holder.senderTr.setVisibility(View.GONE);
            holder.receiverTr.setVisibility(View.GONE);
            holder.relativeLayout.setVisibility(View.GONE);
            holder.currentStatusTv.setVisibility(View.GONE);

        }
    }

    private void showSenderReceiver(ViewHolder holder, QCInspectionListEntity qcInspectionEntity) {
        if (qcInspectionEntity.getCurrentApproverEmployeeName() != null && !qcInspectionEntity.getCurrentApproverEmployeeName().isEmpty()) {
            holder.senderTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, qcInspectionEntity.getCurrentApproverEmployeeName(), qcInspectionEntity.getCurrentApproverDesignationName()));
        } else {
            holder.senderTv.setText("-");
        }
        if (qcInspectionEntity.getNextApproverEmployeeName() != null && !qcInspectionEntity.getNextApproverEmployeeName().isEmpty()) {
            holder.receiverTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, qcInspectionEntity.getNextApproverEmployeeName(), qcInspectionEntity.getNextApproverDesignationName()));
        } else {
            holder.receiverTv.setText("-");
        }
    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        final String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            qcInspectionList.clear();
            qcInspectionList.addAll(allQCInspectionList);

        }

        prevOperation = SEARCH;
        String searchText = search.toLowerCase();
        if (searchText.length() != 0) {
            List<QCInspectionListEntity> tempQCInspectionList = new ArrayList<>();
            for (QCInspectionListEntity entity : qcInspectionList) {
                if ((entity.getReferenceNumber() != null && entity.getReferenceNumber().toLowerCase(Locale.getDefault()).contains(searchText))
                        || (entity.getName() != null && entity.getName().toLowerCase(Locale.getDefault()).contains(searchText))) {
                    tempQCInspectionList.add(entity);
                }
            }
            qcInspectionList.clear();
            qcInspectionList.addAll(tempQCInspectionList);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (qcInspectionList == null || qcInspectionList.size() == 0) {
            msgTv.setVisibility(View.VISIBLE);
        } else {
            msgTv.setVisibility(View.GONE);
        }
    }

    static class ViewHolder {
        private TextView inspectionNumberTv;
        private TextView inspectionNameTv;
        private TextView testTypeTv;
        private TextView statusTv;
        private TextView inspectedDateAndTimeTv;
        private TableRow tbWincode;
        private TextView wincodeTv;
        private RelativeLayout relativeLayout;
        private TextView currentStatusTv;
        private TableRow senderTr;
        private TextView senderTv;
        private TableRow receiverTr;
        private TextView receiverTv;
        private TextView commentsTv;
        private TableRow parentComments;
    }
}
