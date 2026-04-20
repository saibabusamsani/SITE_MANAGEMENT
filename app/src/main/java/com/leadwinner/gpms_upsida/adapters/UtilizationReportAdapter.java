package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.AsnView;
import com.leadwinner.gpms_upsida.fragments.UtilizationReportViewFragment;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

public class UtilizationReportAdapter extends ArrayAdapter {
    private final Context context;
    private final String moduleName;
    private final List<AsnView> asnViews;
    private final List<AsnView> toBeCheckedEntities;
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private String prevOperation = "";
    private final TextView msgTv;

    public UtilizationReportAdapter(Context context, List<AsnView> toBeCheckedEntities, String moduleName,TextView msgTv) {
        super(context, R.layout.utilization_list_item, toBeCheckedEntities);
        this.context = context;
        this.moduleName = moduleName;
        this.msgTv=msgTv;
        this.toBeCheckedEntities = toBeCheckedEntities;
        asnViews = new ArrayList<>(toBeCheckedEntities.size());
        asnViews.addAll(toBeCheckedEntities);
    }

//    @Override
//    public int getCount() {
//        return asnViews.size();
//    }
//
//    @Override
//    public Object getItem(int i) {
//        return asnViews.get(i);
//    }
//
//    @Override
//    public long getItemId(int i) {
//        return 0;
//    }

    @Override
    public View getView(final int position, View view, ViewGroup viewGroup) {
        final AsnView asnView = (AsnView) getItem(position);
        ViewHolder viewHolder;
        if (view == null) {
            LayoutInflater layoutInflate = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = layoutInflate.inflate(R.layout.utilization_list_item, null);
            viewHolder = new ViewHolder();
            viewHolder.admin_order_amount_tv = view.findViewById(R.id.admin_order_amount_tv);
            viewHolder.admin_order_number_tv = view.findViewById(R.id.admin_order_number_tv);
            viewHolder.go_order_date_tv = view.findViewById(R.id.admin_order_date_tv);
            viewHolder.yearOfSanction_tv = view.findViewById(R.id.yearOfSanction_tv);
            viewHolder.description_tv = view.findViewById(R.id.description_tv);
            viewHolder.senderTabler = (LinearLayout) view.findViewById(R.id.senderTr);
            viewHolder.receiverTabler =(LinearLayout)  view.findViewById(R.id.receiverTr);
            viewHolder.utilization_report_tv = view.findViewById(R.id.utilization_report_tv);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        if (asnView != null) {
            viewHolder.admin_order_amount_tv.setText(String.valueOf((int) asnView.getUdAsnAmount()));
            viewHolder.admin_order_number_tv.setText(asnView.getUdAsnNumber());

            viewHolder.yearOfSanction_tv.setText(asnView.getYearOfSanction());
            viewHolder.description_tv.setText(asnView.getDescription());
            Fragment topFragment = ((MainActivity)context).getTopFragmentIfItBelongsToForm();

            if (asnView.getUdAsnDate() != 0) {
                viewHolder.go_order_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(asnView.getUdAsnDate()));
            } else {
                viewHolder.go_order_date_tv.setText("-");
            }
                //mHolder.utilization_report_tv.setVisibility(View.VISIBLE)
        }

         try{
            TableRow tr=(TableRow) viewHolder.admin_order_amount_tv.getParent();
            if (Utils.isApprovalFlowEnabled(context,moduleName)){
                tr.setVisibility(View.VISIBLE);
            }else { tr.setVisibility(View.GONE);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
//        HideDataUtils.hideData(context,viewHolder.utilization_report_tv,null,moduleName,asnView.getCurrentStatus(),true);
//        HideDataUtils.hideData(context,null,viewHolder.senderTabler,moduleName,asnView.getCurrentApproverEmployeeName(), asnViews.getCurrentApproverDesignation(), asnViews.getCurrentStatus(),false);
//        HideDataUtils.hideData(context,null,viewHolder.receiverTabler,moduleName,asnView.getNextApproverEmployee(), asnViews.getNextApproverDesignation(), asnViews.getCurrentStatus(),false);
        viewHolder.utilization_report_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                if (asnView != null) {
                    bundle.putString("udAsnId", asnView.getId());
                    bundle.putString("udAsnNumber",asnView.getUdAsnNumber());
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
        Utils.addFileNumberUI(context, asnView.getWinCode(), asnView.getUdAsnFile(), (ViewGroup) view, 2, true, true, 2, null, R.color.transparent_black);
          view.setBackgroundResource(R.color.background);
        return view;
    }

    static class ViewHolder {
        TextView admin_order_number_tv;
        TextView go_order_date_tv;
        TextView yearOfSanction_tv;
        TextView description_tv;
        TextView admin_order_amount_tv;
        TextView utilization_report_tv;
        private LinearLayout senderTabler;
        private LinearLayout receiverTabler;

    }

    public void search(String search) {
        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            toBeCheckedEntities.clear();
            toBeCheckedEntities.addAll(asnViews);
        }
        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            toBeCheckedEntities.clear();
            toBeCheckedEntities.addAll(asnViews);
        }
        Log.d("TotalList", "Total "+toBeCheckedEntities);

        if (searchText.length() != 0) {
            List<AsnView> tempLineEstimations = new ArrayList<>();
            for (AsnView entity : toBeCheckedEntities) {
                if (entity.getUdAsnNumber().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getYearOfSanction() != null && entity.getYearOfSanction().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        (String.valueOf((int) entity.getUdAsnAmount())) != null && (String.valueOf((int) entity.getUdAsnAmount())).toLowerCase(Locale.getDefault()).contains(searchText) ||
                        entity.getDescription() != null && entity.getDescription().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    tempLineEstimations.add(entity);
                    Log.d("tempLineEstimations", "search: " + tempLineEstimations.toString());
                }
            }
            toBeCheckedEntities.clear();
            toBeCheckedEntities.addAll(tempLineEstimations);
            Log.d("tempLineEstimations", "toatlList: " + toBeCheckedEntities.toString());

            Log.d("tempLineEstimations", "beforetoatlList: " + toBeCheckedEntities.toString());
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

