package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.models.WorkStagesUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.Date;
import java.util.List;

/**
 * Created by Lopamudra on 6/06/2018.
 */

public class ObservationWorkListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ULBObservationTrackerEntity> workList;
    private final String stage;

    public ObservationWorkListAdapter(Context context, List<ULBObservationTrackerEntity> workList, String stage) {
        inflater = LayoutInflater.from(context);
        this.workList = workList;
        this.context = context;
        this.stage = stage;

    }

    @Override
    public int getCount() {
        return workList.size();
    }

    @Override
    public Object getItem(int position) {
        return workList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ULBObservationTrackerEntity entity = (ULBObservationTrackerEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.observation_work_list_item, parent, false);
            holder = new ViewHolder();
            convertView.setTag(setHolderIds(holder, convertView));
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        disableAllTableRows(holder);
        setValues(holder, entity, position);
        holder.titleTV.setOnClickListener(v -> {
            int position1 = Integer.parseInt(v.getTag().toString());
            Utils.showContentDialog(context, workList.get(position1).getWorkName());
        });

        Utils.checkModuleVisibility(context, (ViewGroup) convertView);

        Utils.addFileNumberUI(context, entity.getWinCode(), entity.getFileNumber(), (ViewGroup) convertView, 1, true, false, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);


        return convertView;
    }

    private void disableAllTableRows(ViewHolder holder) {
        holder.requisitionNoTr.setVisibility(View.GONE);
        holder.requisitionDateTr.setVisibility(View.GONE);
        holder.mainCategoryTr.setVisibility(View.GONE);
        holder.modeOfAllotmentTr.setVisibility(View.GONE);
        holder.iwaAmountTr.setVisibility(View.GONE);
        holder.iwaDateTr.setVisibility(View.GONE);
        holder.iwaNoTr.setVisibility(View.GONE);
        holder.tsnAmountTr.setVisibility(View.GONE);
        holder.tsnDateTr.setVisibility(View.GONE);
        holder.tsnNoTr.setVisibility(View.GONE);
        holder.ecvTr.setVisibility(View.GONE);
        holder.estimatedAmountTr.setVisibility(View.GONE);
        holder.agreementAmountTr.setVisibility(View.GONE);
        holder.tenderPercentageTr.setVisibility(View.GONE);
        holder.contractorNameMobTr.setVisibility(View.GONE);
        holder.dateAndTimeTr.setVisibility(View.GONE);
        holder.modifiedAtTr.setVisibility(View.GONE);
        holder.senderTr.setVisibility(View.GONE);
        holder.receiverTr.setVisibility(View.GONE);
        holder.statgeTr.setVisibility(View.GONE);
        holder.statusTr.setVisibility(View.GONE);
    }

    private void setValues(ViewHolder holder, ULBObservationTrackerEntity entity, int position) {
        holder.titleTV.setText(entity.getWorkName());
        holder.titleTV.setTag(position);
        holder.wincodeTv.setText(entity.getWinCode());
        holder.modifiedAtTr.setVisibility(View.VISIBLE);
        if (entity.getModifiedAt() != 0) {
            holder.modifiedAtTv.setText(DateAndTimeUtils.getTotalDateFormatted(entity.getModifiedAt()));
        } else {
            holder.modifiedAtTv.setText("-");
        }
        holder.winLblTv.setText(SPHelper.getSP(context, LabelUtils.WIN_CODE_LABEL));
        holder.statgeTr.setVisibility(View.VISIBLE);

        if (entity.getType() == 0) {
            if (SPHelper.getBooleanSP(context, context.getString(R.string.requisition))) {
                holder.stageTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, WorkStagesUtils.WorkStages.REQUISITION));
            } else {
                holder.stageTv.setText(SPHelper.getSP(context, LabelUtils.IN_PRINCIPAL_WORK_APPROVAL_ABBREVATION));
            }
        } else if (entity.getType() == 1) {
            holder.stageTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, WorkStagesUtils.WorkStages.INCEPTION));
        } else if (entity.getType() == 2) {
            holder.stageTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, WorkStagesUtils.WorkStages.ESTIMATION));
        } else if (entity.getType() == 3) {
            holder.stageTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, WorkStagesUtils.WorkStages.DETAILED_ESTIMATION));
        } else if (entity.getType() == 4) {
            holder.stageTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, WorkStagesUtils.WorkStages.PROCUREMENTS));
        } else if (entity.getType() == 5) {
            holder.stageTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, WorkStagesUtils.WorkStages.LOA));
        } else if (entity.getType() == 6) {
            holder.stageTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_SINGLE, WorkStagesUtils.WorkStages.WORK_ORDERS));
        }
        setValuesOfEachModules(holder, entity);
    }

    private void setValuesOfEachModules(ViewHolder holder, ULBObservationTrackerEntity entity) {
        switch (stage) {
            case "REQUISITIONS":
            case "IN_PRINCIPLE_WORK_APPROVAL":
                if (SPHelper.getBooleanSP(context, context.getString(R.string.requisition))) {
                    holder.requisitionNoTr.setVisibility(View.VISIBLE);
                    holder.requisitionDateTr.setVisibility(View.VISIBLE);
                    holder.requisitionDateTv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getRequisitionDate())));
                    holder.requisitionNoTv.setText(entity.getMemoNumber());
                }
                break;
            case "INCEPTIONS":
            case "ESTIMATIONS":
                showMainCategory(holder, entity.getMainCategory());
                if ((stage.equals("INCEPTIONS") && Utils.isApprovalFlowEnabled(context, Utils.MODULES.INCP.name())) ||
                        (stage.equals("ESTIMATIONS") && Utils.isApprovalFlowEnabled(context, Utils.MODULES.EST.name()))) {
                    showSenderReciever(holder, entity);
                }
                break;
            case "DETAILED_ESTIMATIONS":
                showMainCategory(holder, entity.getMainCategory());
                showSenderReciever(holder, entity);
                holder.estimatedAmountTr.setVisibility(View.VISIBLE);
                holder.estimatedAmountTv.setText(Utils.getAmount(entity.getEstimatedAmount()));
                holder.dateAndTimeTr.setVisibility(View.VISIBLE);
                holder.dateAndTimeTv.setText(DateAndTimeUtils.getTotalDateFormatted(entity.getDetailedEstimateCreatedAt()));
                break;
            case "ADMIN_SANCTIONS":
                setAdminSanctionDetails(holder, entity);
                break;
            case "TECHNICAL_SANCTIONS":
                setTechnicalSanctionDetails(holder, entity);
                break;

            case "PROCUREMENTS":
                setProcurementDetails(holder, entity);
                break;
            case "WORK_ORDERS":
                if (Utils.isApprovalFlowEnabled(context, Utils.MODULES.LOA.name()) || Utils.isApprovalFlowEnabled(context, Utils.MODULES.WO.name())) {
                    showSenderReciever(holder, entity);
                }
                showSenderReciever(holder, entity);
                holder.estimatedAmountTr.setVisibility(View.VISIBLE);
                holder.estimatedAmountTv.setText(Utils.getAmount(entity.getEstimatedAmount()));
                holder.ecvTr.setVisibility(View.VISIBLE);
                holder.ecvTv.setText(Utils.getAmount(entity.getEstimatedContractValue()));
                holder.contractorNameMobTr.setVisibility(View.VISIBLE);
                holder.contractorNameMobTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, entity.getContractorName(), entity.getContractorMobileNumber()));
                holder.agreementAmountTr.setVisibility(View.VISIBLE);
                holder.agreementAmountTv.setText(Utils.getAmount(entity.getAgreementAmount()));
                holder.tenderPercentageTr.setVisibility(View.VISIBLE);
                holder.tenderPercentageTv.setText(Utils.getAmount(entity.getTenderPercentage()));
                break;
            default:
                break;
        }
    }

    private void setAdminSanctionDetails(ViewHolder holder, ULBObservationTrackerEntity entity) {
        showMainCategory(holder, entity.getMainCategory());
        showSenderReciever(holder, entity);
        holder.iwaAmountTr.setVisibility(View.VISIBLE);
        holder.iwaDateTr.setVisibility(View.VISIBLE);
        holder.iwaNoTr.setVisibility(View.VISIBLE);
        holder.iwaAmountLabelTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, SPHelper.getSP(context, LabelUtils.ADMIN_SANCTION_ABBREVATION), "Amount"));
        holder.iwaDateLabelTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, SPHelper.getSP(context, LabelUtils.ADMIN_SANCTION_ABBREVATION), "Date"));
        holder.iwaNoLabelTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, SPHelper.getSP(context, LabelUtils.ADMIN_SANCTION_ABBREVATION), "No"));
        holder.iwaAmountTv.setText(Utils.getAmount(entity.getAdminSanctionAmount()));
        if (entity.getAdminSanctionNumber() != null) {
            holder.iwaNoTv.setText(entity.getAdminSanctionNumber());
        } else {
            holder.iwaNoTv.setText("-");
        }
        if (entity.getAdminSanctionDate() != 0) {
            holder.iwaDateTv.setText(DateAndTimeUtils.getTotalDateFormatted(entity.getAdminSanctionDate()));
        } else {
            holder.iwaDateTv.setText("-");
        }
    }

    private void setTechnicalSanctionDetails(ViewHolder holder, ULBObservationTrackerEntity entity) {
        showSenderReciever(holder, entity);
        holder.tsnAmountTr.setVisibility(View.VISIBLE);
        holder.tsnDateTr.setVisibility(View.VISIBLE);
        holder.tsnNoTr.setVisibility(View.VISIBLE);
        holder.tsnAmountLabelTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, SPHelper.getSP(context, LabelUtils.TECHNICAL_SANCTION_ABBREVATION), "Amount"));
        holder.tsnDateLabelTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, SPHelper.getSP(context, LabelUtils.TECHNICAL_SANCTION_ABBREVATION), "Date"));
        holder.tsnNoLabelTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, SPHelper.getSP(context, LabelUtils.TECHNICAL_SANCTION_ABBREVATION), "No"));
        holder.tsnAmountTv.setText(Utils.getAmount(entity.getTechnicalSanctionAmount()));
        if (entity.getTechnicalSanctionNumber() != null) {
            holder.tsnNoTv.setText(entity.getTechnicalSanctionNumber());
        } else {
            holder.tsnNoTv.setText("-");
        }
        if (entity.getTechnicalSanctionDate() != 0) {
            holder.tsnDateTv.setText(DateAndTimeUtils.getTotalDateFormatted(entity.getTechnicalSanctionDate()));
        } else {
            holder.tsnDateTv.setText("-");
        }
    }

    private void setProcurementDetails(ViewHolder holder, ULBObservationTrackerEntity entity) {
        showSenderReciever(holder, entity);
        holder.estimatedAmountTr.setVisibility(View.VISIBLE);
        holder.estimatedAmountTv.setText(Utils.getAmount(entity.getEstimatedAmount()));
        holder.ecvTr.setVisibility(View.VISIBLE);
        holder.ecvTv.setText(Utils.getAmount(entity.getEstimatedContractValue()));
        holder.iwaDateTr.setVisibility(View.VISIBLE);
        holder.iwaNoTr.setVisibility(View.VISIBLE);
        holder.iwaDateLabelTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, LabelUtils.ADMIN_SANCTION_ABBREVATION, "Date"));
        holder.iwaNoLabelTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, LabelUtils.ADMIN_SANCTION_ABBREVATION, "No"));
        holder.iwaAmountTv.setText(Utils.getAmount(entity.getAdminSanctionAmount()));
        if (entity.getAdminSanctionNumber() != null) {
            holder.iwaNoTv.setText(entity.getAdminSanctionNumber());
        } else {
            holder.iwaNoTv.setText("-");
        }
        if (entity.getAdminSanctionDate() != 0) {
            holder.iwaDateTv.setText(DateAndTimeUtils.getTotalDateFormatted(entity.getAdminSanctionDate()));
        } else {
            holder.iwaDateTv.setText("-");
        }
        holder.modeOfAllotmentTr.setVisibility(View.VISIBLE);
        holder.modeOfAllotmentTv.setText(entity.getModeOfAllotment());
        holder.contractorNameMobTr.setVisibility(View.VISIBLE);
        holder.contractorNameMobTv.setText(MessageFormat.format("{0} {1}", entity.getContractorName(), entity.getContractorMobileNumber()));
    }

    private void showSenderReciever(ViewHolder holder, ULBObservationTrackerEntity entity) {
        holder.senderTr.setVisibility(View.VISIBLE);
        holder.receiverTr.setVisibility(View.VISIBLE);

        if (entity.getCurrentApproverName() == null && entity.getSender() != null && !entity.getSender().isEmpty()) {
            holder.senderTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, entity.getSender(), entity.getSenderDesignation()));
        } else if (entity.getSender() == null && entity.getCurrentApproverName() != null && !entity.getCurrentApproverName().isEmpty()) {
            holder.senderTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, entity.getCurrentApproverName(), entity.getCurrentApproverDesignation()));
        } else {
            holder.senderTv.setText("-");
        }

        if (entity.getNextApproverEmployee() == null && entity.getReceiver() != null && !entity.getReceiver().isEmpty()) {
            holder.receiverTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, entity.getReceiver(), entity.getReceiverDesignation()));
        } else if (entity.getReceiver() == null && entity.getNextApproverEmployee() != null && !entity.getNextApproverEmployee().isEmpty()) {
            holder.receiverTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, entity.getNextApproverEmployee(), entity.getNextApproverDesignation()));
        }else if (entity.getReceiver() == null && entity.getNextApproverName() != null && !entity.getNextApproverName().isEmpty()) {
            holder.receiverTv.setText(MessageFormat.format(LabelUtils.MESSAGE_FORMAT_DOUBLE, entity.getNextApproverName(), entity.getNextApproverDesignation()));
        }
        else {
            holder.receiverTv.setText("-");
        }
    }

    private void showMainCategory(ViewHolder holder, String mainCategory) {
        if (mainCategory != null && !mainCategory.isEmpty()) {
            holder.mainCategoryTr.setVisibility(View.VISIBLE);
            holder.mainCategoryTv.setText(mainCategory);
        } else {
            holder.mainCategoryTv.setText("-");
        }
    }

    private ViewHolder setHolderIds(ViewHolder holder, View convertView) {
        holder.titleTV = convertView.findViewById(R.id.title_tv);
        holder.requisitionNoTr = convertView.findViewById(R.id.requisition_no_tr);
        holder.requisitionDateTr = convertView.findViewById(R.id.requisition_date_tr);
        holder.mainCategoryTr = convertView.findViewById(R.id.main_category_tr);
        holder.modeOfAllotmentTr = convertView.findViewById(R.id.mode_of_allotment_tr);
        holder.iwaAmountTr = convertView.findViewById(R.id.iwa_amount_tr);
        holder.iwaDateTr = convertView.findViewById(R.id.iwa_date_tr);
        holder.iwaNoTr = convertView.findViewById(R.id.iwa_no_tr);
        holder.tsnAmountTr = convertView.findViewById(R.id.tsn_amount_tr);
        holder.tsnDateTr = convertView.findViewById(R.id.tsn_date_tr);
        holder.tsnNoTr = convertView.findViewById(R.id.tsn_no_tr);
        holder.ecvTr = convertView.findViewById(R.id.ecv_tr);
        holder.estimatedAmountTr = convertView.findViewById(R.id.estimated_amount_tr);
        holder.agreementAmountTr = convertView.findViewById(R.id.agreement_amount_tr);
        holder.tenderPercentageTr = convertView.findViewById(R.id.tender_percentage_tr);
        holder.contractorNameMobTr = convertView.findViewById(R.id.contractor_name_mob_tr);
        holder.dateAndTimeTr = convertView.findViewById(R.id.date_and_time_tr);
        holder.modifiedAtTr = convertView.findViewById(R.id.modified_at_tr);
        holder.senderTr = convertView.findViewById(R.id.sender_tr);
        holder.receiverTr = convertView.findViewById(R.id.receiver_tr);
        holder.statgeTr = convertView.findViewById(R.id.statge_tr);
        holder.statusTr = convertView.findViewById(R.id.status_tr);
        holder.winLblTv = convertView.findViewById(R.id.win_lbl_tv);
        holder.wincodeTv = convertView.findViewById(R.id.wincode_tv);
        holder.requisitionNoTv = convertView.findViewById(R.id.requisition_no_tv);
        holder.requisitionDateTv = convertView.findViewById(R.id.requisition_date_tv);
        holder.mainCategoryTv = convertView.findViewById(R.id.main_category_tv);
        holder.modeOfAllotmentTv = convertView.findViewById(R.id.mode_of_allotment_tv);
        holder.iwaAmountLabelTv = convertView.findViewById(R.id.iwa_amount_label_tv);
        holder.iwaAmountTv = convertView.findViewById(R.id.iwa_amount_tv);
        holder.iwaDateLabelTv = convertView.findViewById(R.id.iwa_date_label_tv);
        holder.iwaDateTv = convertView.findViewById(R.id.iwa_date_tv);
        holder.iwaNoLabelTv = convertView.findViewById(R.id.iwa_no_label_tv);
        holder.iwaNoTv = convertView.findViewById(R.id.iwa_no_tv);
        holder.tsnAmountLabelTv = convertView.findViewById(R.id.tsn_amount_label_tv);
        holder.tsnAmountTv = convertView.findViewById(R.id.tsn_amount_tv);
        holder.tsnDateLabelTv = convertView.findViewById(R.id.tsn_date_label_tv);
        holder.tsnDateTv = convertView.findViewById(R.id.tsn_date_tv);
        holder.tsnNoLabelTv = convertView.findViewById(R.id.tsn_no_label_tv);
        holder.tsnNoTv = convertView.findViewById(R.id.tsn_nob_tv);
        holder.ecvTv = convertView.findViewById(R.id.ecv_tv);
        holder.estimatedAmountTv = convertView.findViewById(R.id.estimated_amount_tv);
        holder.agreementAmountTv = convertView.findViewById(R.id.agreement_amount_tv);
        holder.tenderPercentageTv = convertView.findViewById(R.id.tender_percentage_tv);
        holder.contractorNameMobTv = convertView.findViewById(R.id.contractor_name_mob_tv);
        holder.dateAndTimeTv = convertView.findViewById(R.id.date_and_time_tv);
        holder.modifiedAtTv = convertView.findViewById(R.id.modified_at_tv);
        holder.senderTv = convertView.findViewById(R.id.sender_tv);
        holder.receiverTv = convertView.findViewById(R.id.receiver_tv);
        holder.stageTv = convertView.findViewById(R.id.stage_tv);
        holder.statusTv = convertView.findViewById(R.id.status_tv);
        return holder;
    }

    static class ViewHolder {
        private TextView titleTV;
        private TableRow requisitionNoTr;
        private TableRow requisitionDateTr;
        private TableRow mainCategoryTr;
        private TableRow modeOfAllotmentTr;
        private TableRow iwaAmountTr;
        private TableRow iwaDateTr;
        private TableRow iwaNoTr;
        private TableRow tsnAmountTr;
        private TableRow tsnDateTr;
        private TableRow tsnNoTr;
        private TableRow ecvTr;
        private TableRow estimatedAmountTr;
        private TableRow agreementAmountTr;
        private TableRow tenderPercentageTr;
        private TableRow contractorNameMobTr;
        private TableRow dateAndTimeTr;
        private TableRow modifiedAtTr;
        private TableRow senderTr;
        private TableRow receiverTr;
        private TableRow statgeTr;
        private TableRow statusTr;
        private TextView winLblTv;
        private TextView wincodeTv;
        private TextView requisitionNoTv;
        private TextView requisitionDateTv;
        private TextView mainCategoryTv;
        private TextView modeOfAllotmentTv;
        private TextView iwaAmountLabelTv;
        private TextView iwaAmountTv;
        private TextView iwaDateLabelTv;
        private TextView iwaDateTv;
        private TextView iwaNoLabelTv;
        private TextView iwaNoTv;
        private TextView tsnAmountLabelTv;
        private TextView tsnAmountTv;
        private TextView tsnDateLabelTv;
        private TextView tsnDateTv;
        private TextView tsnNoLabelTv;
        private TextView tsnNoTv;
        private TextView ecvTv;
        private TextView estimatedAmountTv;
        private TextView agreementAmountTv;
        private TextView tenderPercentageTv;
        private TextView contractorNameMobTv;
        private TextView dateAndTimeTv;
        private TextView modifiedAtTv;
        private TextView senderTv;
        private TextView receiverTv;
        private TextView stageTv;
        private TextView statusTv;
    }
}