package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BillListAdapter;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsSecondEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BillsListFragment extends ListFragment implements View.OnClickListener {

    public BillListAdapter adapter;
    PaginationEntity entity;
    String stage;
    ListView list;
    private View rootView;
    //  private ProgressBar progressBar;
    private TextView workName_tv, msg_tv, winCode_tv;
    private EditText search_et;
    private List<ULBObservationTrackerEntity> workList;
    private Context context;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private String ulbId;
    private ULBAnalyticsSecondEntity workListEntity;
    private ProgressDialog dialog;
    private String winCode;
    private String fileNumber;
    private TextView etlWorksList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.context = getContext();
        rootView = inflater.inflate(R.layout.qc_inspection_list, container, false);
        // progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        etlWorksList = rootView.findViewById(R.id.etlWorksList);
        etlWorksList.setVisibility(View.VISIBLE);
        etlWorksList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                msg_tv.setVisibility(View.GONE);
                if (etlWorksList.getText().toString().equals(getString(R.string.show_etl_bills))){
                    etlWorksList.setText(getString(R.string.show_active_bills));
                    getWorkListData(true);


                }else{
                    etlWorksList.setText(getString(R.string.show_etl_bills));
                    getWorkListData(false);
                }
            }
        });

        list = (ListView) rootView.findViewById(android.R.id.list);

        filteredData = new LinkedHashMap<>();
        //  progressBar.setVisibility(View.VISIBLE);
        stage = getArguments().getString("stage");
        winCode = getArguments().getString("win_code");
        workName_tv.setText(getArguments().getString("work_name"));
        winCode_tv.setText(getArguments().getString("win_code"));
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        workList = new ArrayList<>();
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            switch (stage) {
                case "BILLS":
                    etlWorksList.setVisibility(View.VISIBLE);
                    getWorkListData(false);
                    break;
                case "WORK_SLIPS":
                    etlWorksList.setVisibility(View.GONE);
                    getWorkSlipListData();
                    break;
            }

        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }

        //    search_et.addTextChangedListener(ObservationsWorksList.this);
        //  search_et.setOnEditorActionListener(ObservationsWorksList.this);

        if (getArguments()!=null&&getArguments().containsKey(Utils.FILE_NUMBER))
        {
            fileNumber = getArguments().getString(Utils.FILE_NUMBER, null);
        }else {
            fileNumber=" - ";
        }
		Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 0, true, true, 2, null, R.color.background);

        ContentResolver resolver = context.getContentResolver();
        if (WorkDAO.isETLWork(context,winCode))
        {
            etlWorksList.setVisibility(View.VISIBLE);
        }else{
            etlWorksList.setVisibility(View.GONE);

        }
        return rootView;
    }

    private void getWorkListData(boolean isForETL) {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), winCode);
        mobileRequestEntity.setETLWork(isForETL);
        APIService apiService = ApiUtils.getAPIService();
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        //  progressBar.setVisibility(View.VISIBLE);
        apiService.getBillsList(mobileRequestEntity).enqueue(new Callback<List<ULBObservationTrackerEntity>>() {
            @Override
            public void onResponse(Call<List<ULBObservationTrackerEntity>> call, Response<List<ULBObservationTrackerEntity>> response) {
                //progressBar.setVisibility(View.GONE);
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    workList = response.body();

                    if (workList != null && !workList.isEmpty()) {

                        adapter = new BillListAdapter(context, workList, stage);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));

                        search_et.setVisibility(View.GONE);

                    } else {
                        setListAdapter(null);
                        msg_tv.setVisibility(View.VISIBLE);
                    }


                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<ULBObservationTrackerEntity>> call, Throwable t) {
                //Utils.failureCase(context, progressBar, t.toString());
                dialog.dismiss();
            }
        });
    }

    private void getWorkSlipListData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), winCode);
        APIService apiService = ApiUtils.getAPIService();
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        //  progressBar.setVisibility(View.VISIBLE);
        apiService.getWorkSlipList(mobileRequestEntity).enqueue(new Callback<List<ULBObservationTrackerEntity>>() {
            @Override
            public void onResponse(Call<List<ULBObservationTrackerEntity>> call, Response<List<ULBObservationTrackerEntity>> response) {
                //progressBar.setVisibility(View.GONE);
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    workList = response.body();
                    if (workList != null && !workList.isEmpty()) {

                        adapter = new BillListAdapter(context, workList, stage);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));

                        search_et.setVisibility(View.GONE);

                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }


                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<ULBObservationTrackerEntity>> call, Throwable t) {
                //Utils.failureCase(context, progressBar, t.toString());
                dialog.dismiss();
            }
        });
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.filter_fab) {
            showFilter();
        }
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        ULBObservationTrackerEntity details = workList.get(position);
        Bundle bundle = new Bundle();
        bundle.putString("work_name", details.getWorkName());
        bundle.putString("win_code", winCode);
        bundle.putString("bill_num", details.getBillNumber());


        Fragment fragment = null;
        try {
            switch (stage) {

                case "BILLS":


                    boolean ii = Utils.getPermission2(context, Utils.PERMISSION_MOB_BILL_VIEW);
                    if (ii) {
                        bundle.putString("status", details.getStatus());
                        bundle.putString("empDetails", details.getSubmittedByEmployee()
                                + " (" + details.getSubmittedByDesignation() + ")");
                        fragment = new BillDetailsFragment();

                    } else {
                        Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
                    }

                    break;
                case "WORK_SLIPS":

                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_WORKSLIPS_VIEW)) {
                        bundle.putString("workslipRefNumber", details.getWorkSlipReferenceNumber());
                        bundle.putString("status", details.getCurrentStatus());
                        bundle.putString("empDetails", details.getCreatedEmployeeName()
                                + " (" + details.getCreatedEmployeeDesignation() + ")");
                        fragment = new WorkslipDetailedFragment();

                    } else {
                        Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
                    }
                    break;
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }


        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    private void showFilter() {

        FilterFragment filterFragment = new FilterFragment();
        filterFragment.setCurrentFragment(this);

        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.addToBackStack(filterFragment.getClass().getName());
        transaction.add(R.id.container, filterFragment);
        transaction.commit();
    }

    public LinkedHashMap<String, ArrayList<String>> getFilteredData() {
        return filteredData;
    }


}