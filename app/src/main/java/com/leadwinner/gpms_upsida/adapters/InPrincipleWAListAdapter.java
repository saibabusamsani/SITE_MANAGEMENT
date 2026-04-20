package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.core.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.IpwaListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationListEntity;
import com.leadwinner.gpms_upsida.fragments.SanctionApprovalHistoryListFragment;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by Administrator on 9/18/2017.
 */

public class InPrincipleWAListAdapter extends ArrayAdapter {
    private final Context context;
    private IpwaListEntity IpwaListEntity;
    private String searchText = "";
    private List<IpwaListEntity> allIPWAList;
    private List<IpwaListEntity> toBeCheckedEntities;
    private LinkedHashMap<String, ArrayList<String>> filter;
    private String prevOperation = "";

    public InPrincipleWAListAdapter(Context context, List<IpwaListEntity> toBeCheckedEntities) {
        super(context, R.layout.to_be_checked_item, toBeCheckedEntities);
        this.toBeCheckedEntities =toBeCheckedEntities;
        allIPWAList = new ArrayList<>(toBeCheckedEntities.size());
        allIPWAList.addAll(toBeCheckedEntities);
        this.context = context;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final IpwaListEntity adminSanctionListEntity = (IpwaListEntity) getItem(position);

        ViewHolder mHolder;
        if (convertView == null) {
            LayoutInflater layoutInflate = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflate.inflate(R.layout.in_principle_wa_adapter, null);
            mHolder = new ViewHolder();
            mHolder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            //mHolder.price_tv = (TextView) convertView.findViewById(R.id.price_tv);
            mHolder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
//            mHolder.sender_tv = (TextView) convertView.findViewById(R.id.sender_tv);
//            mHolder.recieiver_tv = (TextView) convertView.findViewById(R.id.recieiver_tv);
            mHolder.win_code_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
            mHolder.work_name_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            mHolder.ulbname_tv = (TextView) convertView.findViewById(R.id.ulbname_tv);
            mHolder.resolution_name_tv = (TextView) convertView.findViewById(R.id.resolution_name_tv);
            mHolder.resolutuin_no_tv = (TextView) convertView.findViewById(R.id.resolutuin_no_tv);
            mHolder.ulbname_tv.setVisibility(View.GONE);
            mHolder.info_iv = (ImageView) convertView.findViewById(R.id.info_iv);
            mHolder.relative_layout = (RelativeLayout) convertView.findViewById(R.id.relative_layout);
            mHolder.senderTabler = convertView.findViewById(R.id.senderTr);
            mHolder.receiverTabler = convertView.findViewById(R.id.receiverTr);
            mHolder.modified_at = convertView.findViewById(R.id.modified_at);
            convertView.setTag(mHolder);
        } else {
            mHolder = (ViewHolder) convertView.getTag();

        }

        /*
         * Based on currentstatus property from server we are assigning color to status.
         * */
        if (adminSanctionListEntity.getCurrentStatus() != null) {
            if (adminSanctionListEntity.getCurrentStatus().equals("SUBMITTED")
                    || adminSanctionListEntity.getCurrentStatus().equals("APPROVED")
                    || adminSanctionListEntity.getCurrentStatus().equals("CHECKED")
                    || adminSanctionListEntity.getCurrentStatus().equals("ADMIN_SANCTIONED")
                    || adminSanctionListEntity.getCurrentStatus().equals("TECHNICAL_SANCTIONED")
                    || adminSanctionListEntity.getCurrentStatus().equals("AUTHORITIES_RECORD_VERIFY")
                    || adminSanctionListEntity.getCurrentStatus().equals("PRE_MOM_RESOLUTION")) {
                mHolder.relative_layout.setBackgroundColor(ContextCompat.getColor(context, R.color.green_dark));
            } else if (adminSanctionListEntity.getCurrentStatus().equals("SCRUTINIZED")
                    || adminSanctionListEntity.getCurrentStatus().equals("MODIFIED")
                    || adminSanctionListEntity.getCurrentStatus().equals("FORWARD")
                    || adminSanctionListEntity.getCurrentStatus().equals("REVERTED")
                    || adminSanctionListEntity.getCurrentStatus().equals("NOT_RELEVANT")
                    || adminSanctionListEntity.getCurrentStatus().equals("RE_SUBMIT_PRE_MOM_RESOLUTION")) {
                mHolder.relative_layout.setBackgroundColor(ContextCompat.getColor(context, R.color.orange_button));
            } else if (adminSanctionListEntity.getCurrentStatus().equals("REJECTED")) {
                mHolder.relative_layout.setBackgroundColor(Color.RED);
            }
        }

        if (adminSanctionListEntity.getCurrentStatus()!=null){
            mHolder.status_tv.setVisibility(View.VISIBLE);
            mHolder.status_tv.setText(adminSanctionListEntity.getCurrentStatus());
        }else  mHolder.status_tv.setVisibility(View.GONE);

        // mHolder.price_tv.setText(" " + Utils.getAmount(adminSanctionListEntity.getEstimatedAmount()));
//        StringBuilder senderData=new StringBuilder();
//        StringBuilder receiverData=new StringBuilder();
//        if (adminSanctionListEntity.getCurrentApproverEmployeeName()!=null){
//            senderData.append(adminSanctionListEntity.getCurrentApproverEmployeeName());
//            if (adminSanctionListEntity.getCurrentApproverDesignation()!=null){
//                senderData.append("(").append(adminSanctionListEntity.getCurrentApproverDesignation()).append(")");
//            }else {
//                senderData.append("-");
//
//            }
//        }else {
//            senderData.append("-");
//        }
//
//        if (adminSanctionListEntity.getNextApproverEmployee()!=null){
//            receiverData.append(adminSanctionListEntity.getNextApproverEmployee());
//            if (adminSanctionListEntity.getNextApproverDesignation()!=null){
//                receiverData.append("(").append(adminSanctionListEntity.getNextApproverDesignation()).append(")");
//            }else {
//                receiverData.append("-");
//            }
//        }else {
//            receiverData.append("-");
//        }
//        mHolder.sender_tv.setText(senderData);
//        mHolder.recieiver_tv.setText(receiverData);
//
        if (adminSanctionListEntity.getWorkModifiedAt()!=0){
            mHolder.modified_at.setText(DateAndTimeUtils.getFormattedDateTime(new Date(adminSanctionListEntity.getWorkModifiedAt())));
        }else {
            mHolder.modified_at.setText("-");
        }
        try{
            TableRow tr=(TableRow) mHolder.modified_at.getParent();
            if (Utils.isApprovalFlowEnabled(context,Utils.ApprovalStages.IPWA.name())){
                tr.setVisibility(View.VISIBLE);
            }else { tr.setVisibility(View.GONE);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        mHolder.win_code_tv.setText(adminSanctionListEntity.getWinCode());
        mHolder.work_name_tv.setText(adminSanctionListEntity.getWorkName());
        mHolder.resolution_name_tv.setText(adminSanctionListEntity.getInPrincipleWorkApprovalName());
        mHolder.resolutuin_no_tv.setText(adminSanctionListEntity.getInPrincipleWorkApprovalNumber());
        // mHolder.ulbname_tv.setText(adminSanctionListEntity.getUlbName());
        mHolder.date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(adminSanctionListEntity.getInPrincipleWorkApprovalDate())));

        /*
         * On tapping info image view it will show the dialog with information of flow of work
         * */
        mHolder.info_iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                Bundle bundle = new Bundle();
                bundle.putString("detailedEstimateId", adminSanctionListEntity.getId());
                bundle.putString("winCode", adminSanctionListEntity.getWinCode());
                bundle.putString("workFlowType", Utils.MODULES.IPWA.name());
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction1 = manager.beginTransaction();
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction1, "Dialog");
            }
        });

        /*
         * Based on read status assigning back groud color.
         * if it is unread(i.e, 0) we showing in grey backgroud color
         * if it is in read staus(i.e, 1) we are showing in black background
         * */
       /* if (adminSanctionListEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }*/

        HideDataUtils.hideData(context,mHolder.status_tv,null,Utils.ApprovalStages.IPWA.name(),adminSanctionListEntity.getCurrentApproverEmployeeName(), adminSanctionListEntity.getCurrentApproverDesignation(), adminSanctionListEntity.getCurrentStatus(),true);
        HideDataUtils.hideData(context,null,mHolder.senderTabler,Utils.ApprovalStages.IPWA.name(),adminSanctionListEntity.getCurrentApproverEmployeeName(), adminSanctionListEntity.getCurrentApproverDesignation(), adminSanctionListEntity.getCurrentStatus(),false);
        HideDataUtils.hideData(context,null,mHolder.receiverTabler,Utils.ApprovalStages.IPWA.name(),adminSanctionListEntity.getNextApproverEmployee(), adminSanctionListEntity.getNextApproverDesignation(), adminSanctionListEntity.getCurrentStatus(),false);

        Utils.addFileNumberUI(context, adminSanctionListEntity.getWinCode(), adminSanctionListEntity.getFileNumber(), (ViewGroup) convertView, 2, true, true, 2, null, R.color.transparent_black);

        convertView.setBackgroundResource(R.color.background);
        return convertView;
    }
    public void search(String search) {
        try{



        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            toBeCheckedEntities.clear();
            toBeCheckedEntities.addAll(allIPWAList);

        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            toBeCheckedEntities.clear();
            toBeCheckedEntities.addAll(allIPWAList);
        }

        if (searchText.length() != 0) {
            List<IpwaListEntity> tempLineEstimations = new ArrayList<>();
            for (IpwaListEntity entity : toBeCheckedEntities) {
                if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWorkName() != null && entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getNextApproverEmployee() != null && entity.getNextApproverEmployee().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getCurrentStatus() != null && entity.getCurrentStatus().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getCurrentApproverEmployeeName() != null && entity.getCurrentApproverEmployeeName().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getResolutionName() != null && entity.getResolutionName().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getResolutionNumber() != null && entity.getResolutionNumber().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getFileNumber() != null && entity.getFileNumber().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getMainCategory() != null && entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText)){
                    tempLineEstimations.add(entity);
                }
            }

            toBeCheckedEntities.clear();
            toBeCheckedEntities.addAll(tempLineEstimations);
        }

        // This will apply filter if there is no search

        notifyDataSetChanged();
        }catch (Exception e){

        }
    }


    static class ViewHolder {
        private TextView resolution_name_tv,resolutuin_no_tv,status_tv, price_tv, date_tv,  work_name_tv, win_code_tv,ulbname_tv;
        private ImageView info_iv;
        private RelativeLayout relative_layout;
        private LinearLayout senderTabler;
        private LinearLayout receiverTabler;
        private TextView modified_at;

    }
}
