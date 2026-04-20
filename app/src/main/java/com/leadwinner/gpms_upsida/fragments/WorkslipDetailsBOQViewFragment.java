package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BillsBOQListAdapter;
import com.leadwinner.gpms_upsida.adapters.WorkSlipAdapter;
import com.leadwinner.gpms_upsida.dao.entity.BillDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.BillTaxDeductionEntity;
import com.leadwinner.gpms_upsida.dao.entity.BillsDetailsResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkSlipBoqsItem;
import com.leadwinner.gpms_upsida.utils.NonScrollListView;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class WorkslipDetailsBOQViewFragment extends Fragment {
    private View rootView;
    private ProgressBar progressBar;
    private TextView header_tv, work_slip_header_tv;
    private NonScrollListView boq_lv;
    private String winCode, workName, bill_num;
    private List<BillDetailsEntity> boqList;
    private List<BillTaxDeductionEntity> billTaxList;
    private BillsDetailsResponseEntity billEntity;
    private List<BillDetailsEntity> billGeneratedList;
    private List<String> boqIdsList;
    private BillsDetailsResponseEntity responseEntity;
    private Context context;
    private LinearLayout ll_view;
    private LayoutInflater inflater;
    private NonScrollListView worklist_lv;
    private TextView values_of_work_one_tv;
    private TextView final_amount_tv;
    private TextView tender_percentage_tv;
    private TextView gross_amount_tv;
    private TextView tender_percentage_lable_tv;
    private float tenderPercentage;
    private List<WorkSlipBoqsItem> workSlipList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        this.inflater = inflater;
        rootView = inflater.inflate(R.layout.workslip_boq_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        header_tv = (TextView) rootView.findViewById(R.id.header_tv);
        work_slip_header_tv = (TextView) rootView.findViewById(R.id.work_slip_header_tv);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        boq_lv = (NonScrollListView) rootView.findViewById(R.id.boq_lv);
        worklist_lv = (NonScrollListView) rootView.findViewById(R.id.worklist_lv);
        values_of_work_one_tv = (TextView) rootView.findViewById(R.id.values_of_work_one_tv);
        final_amount_tv = (TextView) rootView.findViewById(R.id.final_amount_tv);
        tender_percentage_tv = (TextView) rootView.findViewById(R.id.tender_percentage_tv);
        gross_amount_tv = (TextView) rootView.findViewById(R.id.gross_amount_tv);
        tender_percentage_lable_tv = (TextView) rootView.findViewById(R.id.tender_percentage_lable_tv);

        ll_view = (LinearLayout) rootView.findViewById(R.id.ll_view);

        context = getActivity();
        boqList = new ArrayList<>();
        billTaxList = new ArrayList<>();
        billEntity = new BillsDetailsResponseEntity();
        workSlipList = new ArrayList<>();
        billGeneratedList = new ArrayList<>();
        winCode = getArguments().getString("win_code", null);
        workName = getArguments().getString("work_name", null);
        bill_num = getArguments().getString("bill_num", null);
        tenderPercentage = getArguments().getFloat("tenderPercentage");
       try {

           ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.work_slip));
           workSlipList = (List<WorkSlipBoqsItem>) getArguments().getSerializable("workSlipList");

           if (getArguments()!=null&&getArguments().containsKey("isFromWorkslip"))
        {
            showWorkSlipsAndBoqsList(workSlipList, boqList);

        }



       }catch (Exception e)
       {
         Log.e(Utils.EXCEPTION,e.toString());
           progressBar.setVisibility(View.GONE);
       }
       // workName_tv.setText(getArguments().getString("work_name", ""));
        return rootView;
    }

    private void showWorkSlipsAndBoqsList(List<WorkSlipBoqsItem> workSlipList, List<BillDetailsEntity> boqList) {
        if (boqList != null && !boqList.isEmpty()) {
            try {
                BillsBOQListAdapter adapter = new BillsBOQListAdapter(getActivity(), boqList, false, billGeneratedList);
                boq_lv.setAdapter(adapter);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        if (workSlipList != null && !workSlipList.isEmpty()) {
            work_slip_header_tv.setVisibility(View.VISIBLE);
            WorkSlipAdapter adapter = new WorkSlipAdapter(context, workSlipList);
            worklist_lv.setAdapter(adapter);
        }
        progressBar.setVisibility(View.GONE);
    }



}
