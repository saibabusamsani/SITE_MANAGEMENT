package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ObservationWorkListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsSecondEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 6/06/2018.
 */

public class ObservationsWorksList extends ListFragment implements View.OnClickListener,
        AbsListView.OnScrollListener {

    private final int pageSize = 99999;
    public ObservationWorkListAdapter adapter;
    PaginationEntity entity;
    String stage;
    ListView list;
    private View rootView;
    private ProgressBar progressBar;
    private TextView msg_tv, header_tv;
    private EditText search_et;
    private List<ULBObservationTrackerEntity> workList;
    private FloatingActionButton filter_fab;
    private Context context;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private String ulbId;
    private ULBAnalyticsSecondEntity workListEntity;
    private int offset = 0;
    private String mainCategory, scheme, budgetHead, wards, workStatus;
    private long strStartDate, strEndDate;
    private String sender;
    private String receiver;
    private int itemShown = 0;
    private boolean userScrolled = false, isLastPage = false;
    private int count;
    private int totalRecords = -1;
    private LinearLayout linearLayout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.general_list, container, false);
            this.context = getContext();
            progressBar = rootView.findViewById(R.id.progress_bar);
            header_tv = rootView.findViewById(R.id.header_tv);
            msg_tv = rootView.findViewById(R.id.msg_tv);
            search_et = rootView.findViewById(R.id.search_et);
            filter_fab = rootView.findViewById(R.id.filter_fab);
            list = rootView.findViewById(android.R.id.list);
            linearLayout = rootView.findViewById(R.id.linear);
            linearLayout.setVisibility(View.GONE);
            filteredData = new LinkedHashMap<>();
            progressBar.setVisibility(View.VISIBLE);
            stage = getArguments().getString("stage");
            mainCategory = getArguments().getString("mainCategory");
            scheme = getArguments().getString("scheme");
            budgetHead = getArguments().getString("budgetHead");
            wards = getArguments().getString("wards");
            workStatus = getArguments().getString("workStatus");
            strStartDate = getArguments().getLong("strStartDate");
            strEndDate = getArguments().getLong("strEndDate");
            sender = getArguments().getString("employeeNameSender");
            receiver = getArguments().getString("employeeNameReciever");

            switch (stage) {
                case "REQUISITIONS":
                    ((MainActivity) context).setToolbarTitle(getString(R.string.requisition));
                    break;
                case "IN_PRINCIPLE_WORK_APPROVAL":
                    ((MainActivity) context).setToolbarTitle(SPHelper.getSP(context, LabelUtils.IN_PRINCIPAL_WORK_APPROVAL_ABBREVATION));
                    break;
                case "ESTIMATIONS":
                    ((MainActivity) context).setToolbarTitle(SPHelper.getSP(context, LabelUtils.ESTIMATION_LABEL));
                    break;
                case "PROCUREMENTS":
                    ((MainActivity) context).setToolbarTitle(context.getResources().getString(R.string.procurement));
                    break;
                case "DETAILED_ESTIMATIONS":
                    ((MainActivity) context).setToolbarTitle(SPHelper.getSP(context, LabelUtils.DETAILED_ESTIMATE_LABEL_NAME));
                    break;
                case "INCEPTIONS":
                    ((MainActivity) context).setToolbarTitle(context.getResources().getString(R.string.inception));
                    break;
                case "ADMIN_SANCTIONS":
                    ((MainActivity) context).setToolbarTitle(SPHelper.getSP(context, LabelUtils.ADMIN_SANCTION_LABEL));
                    break;
                case "TECHNICAL_SANCTIONS":
                    ((MainActivity) context).setToolbarTitle(SPHelper.getSP(context, LabelUtils.TECHNICAL_SANCTION_LABEL));
                    break;
                case "WORK_ORDERS":
                    ((MainActivity) context).setToolbarTitle(context.getResources().getString(R.string.work_order));
                    break;
                default:break;
            }
            workList = new ArrayList<>();
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(Objects.requireNonNull(getActivity()))) {
                getWorkListData();
            } else {
                Toast.makeText(getActivity(),
                        getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
            }
            list.setOnScrollListener(this);
            filter_fab.setOnClickListener(this);
        }
        return rootView;
    }

    private void getWorkListData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(), "");
        APIService apiService = ApiUtils.getAPIService();
        if (strStartDate != 0 || strEndDate != 0) {
            mobileRequestEntity.setToDate(strEndDate);
            mobileRequestEntity.setFromDate(strStartDate);
        } else {
            mobileRequestEntity.setToDate(null);
            mobileRequestEntity.setFromDate(null);
        }
        progressBar.setVisibility(View.VISIBLE);
        mobileRequestEntity.setStage(stage);
        mobileRequestEntity.setPageSize(pageSize);
        mobileRequestEntity.setOffset(offset);
        mobileRequestEntity.setMainCategory(mainCategory);
        mobileRequestEntity.setWardName(wards);
        mobileRequestEntity.setBudget(budgetHead);
        mobileRequestEntity.setScheme(scheme);
        mobileRequestEntity.setStatus(workStatus);
        mobileRequestEntity.setSender(sender);
        mobileRequestEntity.setReceiver(receiver);
        apiService.getFilteredWorkList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    JsonObject object = response.body().getAsJsonObject();
                    JsonElement yourJson = object.get("results");
                    Type listType = new TypeToken<List<ULBObservationTrackerEntity>>() {
                    }.getType();

                    ArrayList<ULBObservationTrackerEntity> list1 = new Gson().fromJson(yourJson, listType);
                    workList.addAll(list1);
                    Log.w("Http", "" + yourJson.toString());
                    offset = offset + 1;
                    totalRecords = Integer.parseInt(String.valueOf(object.get("totalRecords")));
                    if (!workList.isEmpty()) {

                        adapter = new ObservationWorkListAdapter(context, workList, stage);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(getContext(), rootView.findViewById(android.R.id.list));
                        filter_fab.hide();
                        search_et.setVisibility(View.GONE);

                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }
                    count = workList.size();
                    if (offset > 2) {
                        list.setSelectionFromTop(count - 5, 0);
                    }
                    if (workList.size() == totalRecords) {
                        isLastPage = true;
                        userScrolled = false;
                    } else {
                        userScrolled = true;
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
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
        bundle.putString("winCode", details.getWinCode());
        bundle.putString("work_name", details.getWorkName());
        bundle.putString("detailed_estimate_entity", details.getWinCode());
        bundle.putString("procurement_id", details.getWinCode());
        bundle.putString("win_code", details.getWinCode());
        bundle.putBoolean("isFromObservations", true);
        Fragment fragment = null;
        switch (stage) {
            case "ESTIMATIONS":
                fragment = new LineEstimationDetailsFragment();
                break;
            case "REQUISITIONS":
                fragment = new RequisitionDetailsViewFragment();
                break;
            case "IPWA":
                fragment = new InPrincipleWAViewFragment();
                break;
            case "PROCUREMENTS":
                fragment = new ProcurementDetailedFragment();
                break;
            case "DETAILED_ESTIMATIONS":
                fragment = new DetailedEstimationDetailFragment();
                break;
            case "INCEPTIONS":
                fragment = new InceptionViewFragment();
                break;
            default:
                break;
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

        FragmentTransaction transaction = Objects.requireNonNull(getActivity()).getSupportFragmentManager().beginTransaction();
        transaction.addToBackStack(filterFragment.getClass().getName());
        transaction.add(R.id.container, filterFragment);
        transaction.commit();
    }

    public LinkedHashMap<String, ArrayList<String>> getFilteredData() {
        return filteredData;
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        int lastInScreen = firstVisibleItem + visibleItemCount;
        Log.w("Http: ", "" + userScrolled);
        Log.w("Http: ", "lastInScreen " + lastInScreen);
        Log.w("Http: ", "totalItemCount " + totalItemCount);
        Log.w("Http: ", "count " + count);
        Log.w("Http: ", "totalRecords " + totalRecords);
        if (userScrolled && lastInScreen == totalItemCount &&
                count != totalRecords && totalItemCount != totalRecords) {
            Log.w("lastInScreen", lastInScreen + "");
            Log.w("totalItemCount", totalItemCount + "");
            userScrolled = false;

            getWorkListData();
        }

        if (lastInScreen != itemShown) {
            final Toast toast = Toast.makeText(
                    context,
                    (lastInScreen - 1) + " of " + totalRecords,
                    Toast.LENGTH_LONG);
            toast.show();

            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    toast.cancel();
                }
            }, 800);
            itemShown = lastInScreen;
        }
    }
}