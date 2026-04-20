package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.core.content.ContextCompat;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.AdminSanctionListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationListEntity;
import com.leadwinner.gpms_upsida.fragments.AdminSanctionFargmentTabParent;
import com.leadwinner.gpms_upsida.fragments.InternalWorkApprovalListFragment;
import com.leadwinner.gpms_upsida.fragments.SanctionApprovalHistoryListFragment;
import com.leadwinner.gpms_upsida.fragments.UtilizationReportViewFragment;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by Administrator on 9/18/2017.
 */

public class ToBeListAdapter extends ArrayAdapter {
    private final Context context;
    private final String moduleName;
    private final List<AdminSanctionListEntity> allAdminSanctionListEntity;
    private final List<AdminSanctionListEntity> toBeCheckedEntities;
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private String prevOperation = "";
    private final TextView msgTv;


    public ToBeListAdapter(Context context, List<AdminSanctionListEntity> toBeCheckedEntities,String moduleName,TextView msgTv) {
        super(context, R.layout.to_be_checked_item, toBeCheckedEntities);
        this.context = context;
        this.moduleName = moduleName;
        this.msgTv=msgTv;
        this.toBeCheckedEntities = toBeCheckedEntities;
        allAdminSanctionListEntity = new ArrayList<>(toBeCheckedEntities.size());
        allAdminSanctionListEntity.addAll(toBeCheckedEntities);
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final AdminSanctionListEntity adminSanctionListEntity = (AdminSanctionListEntity) getItem(position);

        ViewHolder mHolder;
        if (convertView == null) {
            LayoutInflater layoutInflate = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflate.inflate(R.layout.to_be_checked_item, null);
            mHolder = new ViewHolder();
            mHolder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            mHolder.utilization_report_tv = (TextView) convertView.findViewById(R.id.utilization_report_tv);
            mHolder.price_tv = (TextView) convertView.findViewById(R.id.price_tv);
            mHolder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);
            mHolder.sender_tv = (TextView) convertView.findViewById(R.id.senderTv);
            mHolder.win_code_tv = (TextView) convertView.findViewById(R.id.win_code_tv);
            mHolder.work_name_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            mHolder.ulbname_tv = (TextView) convertView.findViewById(R.id.ulbname_tv);
            mHolder.ulbname_tv.setVisibility(View.GONE);
            mHolder.info_iv = (ImageView) convertView.findViewById(R.id.info_iv);
            mHolder.relative_layout = (RelativeLayout) convertView.findViewById(R.id.relative_layout);
            mHolder.senderTabler = (LinearLayout) convertView.findViewById(R.id.senderTr);
            mHolder.receiverTabler =(LinearLayout)  convertView.findViewById(R.id.receiverTr);
            mHolder.recieiver_tv = (TextView) convertView.findViewById(R.id.receiverTv);
            mHolder.modified_at = (TextView) convertView.findViewById(R.id.modified_at);
            convertView.setTag(mHolder);
        } else {
            mHolder = (ViewHolder) convertView.getTag();

        }


        /*
         * Based on currentstatus property from server we are assigning color to status.
         * */
        if (adminSanctionListEntity != null&&adminSanctionListEntity.getCurrentStatus()!=null) {
            View layout = convertView.findViewById(R.id.status_tv);
            GradientDrawable gd = new GradientDrawable(
                    GradientDrawable.Orientation.TOP_BOTTOM,
                    new int[] {0xFF616261,0xFF131313});
            gd.setCornerRadius(0f);
            layout.setBackgroundDrawable(gd);
            switch (adminSanctionListEntity.getCurrentStatus()) {
                case "SUBMITTED":
                case "APPROVED":
                case "CHECKED":
                case "ADMIN_SANCTIONED":
                case "TECHNICAL_SANCTIONED":
                case "AUTHORITIES_RECORD_VERIFY":
                case "PRE_MOM_RESOLUTION":
                    mHolder.status_tv.setBackgroundColor(ContextCompat.getColor(context, R.color.green_dark));
                    break;
                case "SCRUTINIZED":
                case "MODIFIED":
                case "FORWARD":
                case "REVERTED":
                case "NOT_RELEVANT":
                case "RE_SUBMIT_PRE_MOM_RESOLUTION":
                    mHolder.status_tv.setBackgroundColor(ContextCompat.getColor(context, R.color.orange_button));
                    break;
                case "REJECTED":
                    mHolder.status_tv.setBackgroundColor(Color.RED);
                    break;
            }
        }
        if (adminSanctionListEntity != null) {
            mHolder.status_tv.setText(adminSanctionListEntity.getCurrentStatus());
            mHolder.price_tv.setText(Utils.getAmount(adminSanctionListEntity.getEstimatedAmount()));
//            mHolder.sender_tv.setText(MessageFormat.format("{0} ({1})", adminSanctionListEntity.getCurrentApproverDesignation(), adminSanctionListEntity.getCurrentApproverName()));
            mHolder.win_code_tv.setText(adminSanctionListEntity.getWinCode());
            mHolder.work_name_tv.setText(adminSanctionListEntity.getWorkName());
            Fragment topFragment = ((MainActivity)context).getTopFragmentIfItBelongsToForm();

         if (adminSanctionListEntity.getDetailedEstimateCreatedAt()!=0)  {
             mHolder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(adminSanctionListEntity.getDetailedEstimateCreatedAt())));
         }else {
             mHolder.date_tv.setText("-");

         }
            if (adminSanctionListEntity.getWorkModifiedAt()!=0){
                mHolder.modified_at.setText(DateAndTimeUtils.getFormattedDateTime(new Date(adminSanctionListEntity.getWorkModifiedAt())));
            }else {
                mHolder.modified_at.setText("-");
            }


             if (topFragment instanceof AdminSanctionFargmentTabParent)
          {

              //mHolder.utilization_report_tv.setVisibility(View.VISIBLE);
              if (adminSanctionListEntity.getCurrentStatus().equals("APPROVED")) {
                  mHolder.utilization_report_tv.setVisibility(View.VISIBLE);
                  mHolder.receiverTabler.setVisibility(View.VISIBLE);
                  mHolder.recieiver_tv.setText("-");

              } else {
                  mHolder.utilization_report_tv.setVisibility(View.GONE);
                  mHolder.receiverTabler.setVisibility(View.VISIBLE);
                  mHolder.recieiver_tv.setText(MessageFormat.format("{0} ({1})", adminSanctionListEntity.getNextApproverDesignation(), adminSanctionListEntity.getNextApproverName()));
              }




          }else {
                mHolder.utilization_report_tv.setVisibility(View.GONE);
                mHolder.receiverTabler.setVisibility(View.GONE);

            }


        }
        try{
            TableRow tr=(TableRow) mHolder.modified_at.getParent();
            if (Utils.isApprovalFlowEnabled(context,moduleName)){
                tr.setVisibility(View.VISIBLE);
            }else { tr.setVisibility(View.GONE);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        HideDataUtils.hideData(context,mHolder.status_tv,null,moduleName,adminSanctionListEntity.getCurrentApproverEmployeeName(), adminSanctionListEntity.getCurrentApproverDesignation(), adminSanctionListEntity.getCurrentStatus(),true);
        HideDataUtils.hideData(context,null,mHolder.senderTabler,moduleName,adminSanctionListEntity.getCurrentApproverEmployeeName(), adminSanctionListEntity.getCurrentApproverDesignation(), adminSanctionListEntity.getCurrentStatus(),false);
        HideDataUtils.hideData(context,null,mHolder.receiverTabler,moduleName,adminSanctionListEntity.getNextApproverEmployee(), adminSanctionListEntity.getNextApproverDesignation(), adminSanctionListEntity.getCurrentStatus(),false);


        // mHolder.ulbname_tv.setText(adminSanctionListEntity.getUlbName());z


        /*
         * On tapping info image view it will show the dialog with information of flow of work
         * */
        mHolder.info_iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                Bundle bundle = new Bundle();
                if (adminSanctionListEntity != null) {
                    bundle.putString("detailedEstimateId", adminSanctionListEntity.getId());
                    bundle.putString("winCode", adminSanctionListEntity.getWinCode());

                }

                Fragment f = ((FragmentActivity) context).getSupportFragmentManager().findFragmentById(R.id.container);
                if (f instanceof AdminSanctionFargmentTabParent) {
                    bundle.putString("workFlowType", "UDASN");
                } else {
                    bundle.putString("workFlowType", "DETAILED_ESTIMATION");

                }
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction1 = manager.beginTransaction();
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction1, "Dialog");
            }
        });
        mHolder.utilization_report_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                if (adminSanctionListEntity != null) {
                    bundle.putString("winCode", adminSanctionListEntity.getWinCode());
                }
                Fragment fragment = new UtilizationReportViewFragment();
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                fragment.setArguments(bundle);
                transaction.addToBackStack(backStackName);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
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
		Utils.addFileNumberUI(context, adminSanctionListEntity.getWinCode(), adminSanctionListEntity.getFileNumber(), (ViewGroup) convertView, 2, true, true, 2, null, R.color.transparent_black);

        convertView.setBackgroundResource(R.color.background);
        return convertView;
    }

    static class ViewHolder {
        private TextView status_tv, price_tv, date_tv, sender_tv, work_name_tv, win_code_tv, ulbname_tv, utilization_report_tv;
        private ImageView info_iv;
        private RelativeLayout relative_layout;
        private TextView recieiver_tv;
        private TextView modified_at;
        private LinearLayout senderTabler;
        private LinearLayout receiverTabler;

    }
    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            toBeCheckedEntities.clear();
            toBeCheckedEntities.addAll(allAdminSanctionListEntity);

        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            toBeCheckedEntities.clear();
            toBeCheckedEntities.addAll(allAdminSanctionListEntity);
        }

        if (searchText.length() != 0) {
            List<AdminSanctionListEntity> tempLineEstimations = new ArrayList<>();
            for (AdminSanctionListEntity entity : toBeCheckedEntities) {
                if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getWorkName() != null && entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getCurrentStatus() != null && entity.getCurrentStatus().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getCurrentApproverEmployeeName() != null && entity.getCurrentApproverEmployeeName().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getNextApproverName() != null && entity.getNextApproverName().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getCurrentApproverDesignation() != null && entity.getCurrentApproverDesignation().toLowerCase(Locale.getDefault()).contains(searchText)||
                        entity.getNextApproverDesignation() != null && entity.getNextApproverDesignation().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempLineEstimations.add(entity);
                    Log.w("AdmintionList","Search"+tempLineEstimations.toString());
                }
            }

            toBeCheckedEntities.clear();
            Log.w("AdmintionList","ListClear"+toBeCheckedEntities.toString());

            toBeCheckedEntities.addAll(tempLineEstimations);
            Log.w("AdmintionList","AfterSearch"+toBeCheckedEntities.toString());

        }

        notifyDataSetChanged();
        modifyVisibility();

    }
    private void modifyVisibility() {
        if (toBeCheckedEntities == null || toBeCheckedEntities.size() == 0) {
            msgTv.setVisibility(View.VISIBLE);
        } else {
            msgTv.setVisibility(View.GONE);
        }
    }

}
