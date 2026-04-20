package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DPRObservationListAdapter;
import com.leadwinner.gpms_upsida.adapters.ObservationBillListAdapter;
import com.leadwinner.gpms_upsida.adapters.ObservationSupplementaryAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationEntity;
import com.leadwinner.gpms_upsida.dao.entity.SupplementaryListEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsSecondEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ObservationSupplementaryList extends ListFragment implements View.OnClickListener, AbsListView.OnScrollListener
{
    private View rootView;
    private ProgressBar progressBar;
    private TextView msg_tv;
    private EditText search_et;
    private List<SupplementaryListEntity> workList;
    private FloatingActionButton filter_fab;
    private Context context;
    public ObservationSupplementaryAdapter adapter;
    private LinkedHashMap<String,ArrayList<String>> filterData;
    private ULBAnalyticsSecondEntity workListEntity;
    PaginationEntity entity;
    private int pageSize = 99999;
    private int offset = 0;
    String stage;
    private String mainCategory, scheme, budgetHead, wards, workStatus;
    private String sender;
    private String receiver;
    private long strStartDate, strEndDate;
    private int itemShown = 0;
    private boolean userScrolled = false, isLastPage = false;
    private int count;
    private int totalRecords = -1;
    ListView list;
  //  private ImageView searchClear;
    private LinearLayout linearLayout;
    private ImageView searchClear;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        if(rootView==null)
        {
            rootView=inflater.inflate(R.layout.general_list,container,false);
            this.context = getContext();
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            TextView header_tv = (TextView) rootView.findViewById(R.id.header_tv);
            msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
            searchClear = rootView.findViewById(R.id.imageClear);
            search_et=rootView.findViewById(R.id.search_et);
//            search_et = (EditText) rootView.findViewById(R.id.search_et);
            filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
            list = (ListView) rootView.findViewById(android.R.id.list);
            linearLayout=rootView.findViewById(R.id.linear);
            linearLayout.setVisibility(View.GONE);
            LinkedHashMap<String, ArrayList<String>> filteredData = new LinkedHashMap<>();

            filterData = new LinkedHashMap<>();
            progressBar.setVisibility(View.VISIBLE);
            stage = getArguments().getString("stage");
            mainCategory = getArguments().getString("mainCategory");
            scheme = getArguments().getString("scheme");
            budgetHead = getArguments().getString("budgetHead");
            wards = getArguments().getString("wards");
            workStatus = getArguments().getString("workStatus");
            strStartDate = getArguments().getLong("strStartDate");
            strEndDate = getArguments().getLong("strEndDate");
            sender=getArguments().getString("employeeNameSender");
            receiver=getArguments().getString("employeeNameReciever");
            Log.d("receivername", "onCreateView: "+receiver);
            Log.d("senderName", "onCreateView: "+sender);

            if ("SUPPLEMENTARY".equals(stage)) {
                ((MainActivity) context).setToolbarTitle("SUPPLEMENTARY");
            }
            workList=new ArrayList<>();
            if(NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity()))
            {
                getWorkListData();
            }
            list.setOnScrollListener(this);
            filter_fab.setOnClickListener(this);
            search_et.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void afterTextChanged(Editable editable) {
                   /* if (adapter != null) adapter.search(editable.toString());
                    SearchUtil.searchingList(search_et, searchClear);*/
                }
            });
            SearchUtil.clearImageButton(search_et, searchClear);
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
                Log.w("SUPPLEMENTARY", "" + response.body());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    JsonObject object = response.body().getAsJsonObject();
                    /*JsonArray arry = new Gson().fromJson(object.get("results"), new TypeToken<JsonArray>() {
                    }.getType());*/
                    JsonElement yourJson = object.get("results");
                    Type listType = new TypeToken<List<SupplementaryListEntity>>() {
                    }.getType();

                    ArrayList<SupplementaryListEntity> list1 = new Gson().fromJson(yourJson, listType);
                    workList.addAll(list1);
//                    Log.w("Http", "" + yourJson.toString());
                    offset = offset + 1;
                    totalRecords = Integer.parseInt(String.valueOf(object.get("totalRecords")));
                    if (workList != null && !workList.isEmpty()) {
                        adapter = new ObservationSupplementaryAdapter(getContext(), workList, stage,msg_tv);
                        setListAdapter(adapter);
                        search_et.setVisibility(View.VISIBLE);
                        msg_tv.setVisibility(View.GONE);
                        try {
                            Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));
                        }catch (Exception e){
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        filter_fab.hide();
//                        search_et.setVisibility(View.GONE);

                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                        msg_tv.setText(getString(R.string.no_data_found));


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
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    @Override
    public void onScrollStateChanged(AbsListView absListView, int i) {

    }

    @Override
    public void onScroll(AbsListView view, int fristVisiableItem, int visiableItemCount, int totalItemCount) {
        int lastInScreen= fristVisiableItem+visiableItemCount;

        if(userScrolled && lastInScreen == totalItemCount && count !=totalRecords && totalItemCount!=totalRecords)
        {
            userScrolled=false;
            getWorkListData();
        }
        if(lastInScreen!=itemShown)
        {
            final Toast toast=Toast.makeText(context,
                    String.valueOf(lastInScreen - 1)+" of "+String.valueOf(totalRecords),Toast.LENGTH_LONG);
            toast.show();

            Handler handler=new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    toast.cancel();
                }
            },800);
            itemShown=lastInScreen;
        }

    }
    @Override
    public void onClick(View view) {
        switch(view.getId()) {
            case R.id.filter_fab:
                showfilter();
                break;
        }

    }
    private void showfilter()
    {
        FilterFragment filterFragment=new FilterFragment();
        filterFragment.setCurrentFragment(this);
        FragmentTransaction fragmentTransaction=getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransaction.addToBackStack(filterFragment.getClass().getName());
        fragmentTransaction.add(R.id.container,filterFragment);
        fragmentTransaction.commit();
    }
    public LinkedHashMap<String,ArrayList<String>> getFilterData()
    {
        return filterData;
    }
}
