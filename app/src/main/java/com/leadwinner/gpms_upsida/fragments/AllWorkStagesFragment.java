package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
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
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.WorkStagesListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkStagesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkStagesPaginationEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 21/12/2017.
 */
public class AllWorkStagesFragment extends ListFragment implements TextWatcher, TextView.OnEditorActionListener, View.OnClickListener, AbsListView.OnScrollListener {
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv, close_search_tv, iv_close_search,header_tv;
    private FloatingActionButton filter_fab;
    private Context context;
    private List<WorkStagesListEntity> workStagesList;
    public WorkStagesListAdapter adapter;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private ListView list;

    private int itemShown = 0;
    private int firstItem = 1, nextFirstItem;
    private int temp = -1;
    private boolean userScrolled = false;
    private int count;
    private int totalRecords = -1;
    private String search = "";
    private ImageView iv_search;
    private LoginResponseEntity loginDetails;
    private WorkStagesPaginationEntity paginationEntity;
    private boolean search_flag = false;
    private LinearLayout ll_close_search;
    private String prevOperation = "";
    private ArrayList<String> mainCategoryIds;
    private ArrayList<String> workStatusIds;
    private ArrayList<String> wardIds;
    private ArrayList<String> schemeIds;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        //  if (rootView == null) {
        View rootView = inflater.inflate(R.layout.general_list_no_divider, container, false);
        context = getActivity();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        search_et.setHint(SPHelper.getSP(context,"winCodeLabel")+", "+SPHelper.getSP(context,"workNameLabel")+", Category, Scheme");
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
        list = (ListView) rootView.findViewById(android.R.id.list);
        close_search_tv = (TextView) rootView.findViewById(R.id.close_search_tv);
        header_tv = (TextView) rootView.findViewById(R.id.header_tv);
        ll_close_search = (LinearLayout) rootView.findViewById(R.id.ll_close_search);
        iv_search = (ImageView) rootView.findViewById(R.id.iv_search);
      /*  bottomLayout = (RelativeLayout) rootView
                .findViewById(R.id.loadItemsLayout_listView);*/
        iv_close_search = (TextView) rootView.findViewById(R.id.iv_close_search);
        iv_close_search.setOnClickListener(this);

        loginDetails = Utils.getLoginDetails(context);
        filteredData = new LinkedHashMap<>();
        search_flag = false;
        search = "";
       // Log.w("aaaaaaaaa", search);
        search_et.setText(null);
        temp = -1;

        workStagesList = new ArrayList<>();
        workStatusIds = new ArrayList<>();
        mainCategoryIds = new ArrayList<>();
        wardIds = new ArrayList<>();
        schemeIds = new ArrayList<>();
        try {
            getWorksList();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        filter_fab.setOnClickListener(this);
        iv_search.setOnClickListener(this);
        search_et.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    mSearch();
                    return true;
                }
                return false;
            }
        });
        //  }
        return rootView;
    }

    @Override
    public void onResume() {
        super.onResume();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
        // worksList = new ArrayList<>();
        // temp = -1;
        search = "";
        search_et.setText(null);
    }


    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        SPHelper.setSP(getActivity(), "menu_worklist", "1");
        super.onStop();
    }

    private void getWorksList() {


        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                /*getWorksTask = new GetWorksTask();
                getWorksTask.execute();*/
            getWorkListData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }

        iv_search.setVisibility(View.VISIBLE);
        iv_close_search.setVisibility(View.VISIBLE);
      //  Log.w("aaaa", "aaa  " + loginDetails.isAdmin());
    }

    private void getFilterWorkList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getContext())) {
            /*GetWorksTask getWorksTask = new GetWorksTask();
            getWorksTask.execute();*/
            getWorkListData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {

        // We have to do this because we will do filter on search data not doing filter on filter data again
        String FILTER = "filter";
        if (prevOperation.equals(FILTER)) {
            workStagesList.clear();
            workStagesList.addAll(workStagesList);

        }

        prevOperation = FILTER;


        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {
            ArrayList<String> statusId;
            ArrayList<String> workType;

            workStatusIds = new ArrayList<>();
            mainCategoryIds = new ArrayList<>();
            wardIds = new ArrayList<>();
            schemeIds = new ArrayList<>();
            if (filter.get(FilterFragment.STATUS) != null) {
                statusId = filter.get(FilterFragment.STATUS);
                for (String s : statusId)
                    workStatusIds.add(s);

            }
            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
                for (String s : workType)
                    mainCategoryIds.add(s);
            }

            if (filter.get(FilterFragment.WARD) != null) {
                workType = filter.get(FilterFragment.WARD);
                for (String s : workType)
                    wardIds.add(s);
              if (wardIds!=null&&!wardIds.isEmpty())
              {
                if (wardIds!=null&&wardIds.size()>1)
                {
                    header_tv.setVisibility(View.VISIBLE);
                    header_tv.setText(wardIds.get(1));
                } // Log.e("areaIds",wardIds.toString());
              }
            }

            if (filter.get(FilterFragment.SCHEME) != null) {
                workType = filter.get(FilterFragment.SCHEME);
                for (String s : workType)
                    schemeIds.add(s);
            }
            workStagesList.clear();
            firstItem = 1;
            temp = -1;
            search_flag = false;
            userScrolled = false;
            search_et.setText("");
            search = null;
            getFilterWorkList();
            // worksList.addAll(tempWorkList);
        }
       /* list.notifyDataSetChanged();
        modifyVisibility();*/
    }

    @Override
    public void onClick(View v) {
        // Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        actionsMap.put(R.id.filter_fab, this::showFilter);

        actionsMap.put(R.id.iv_search, this::mSearch);

        actionsMap.put(R.id.iv_close_search, () -> {
            firstItem = 1;
            temp = -1;
            search_flag = false;
            userScrolled = false;
            search_et.setText("");
            search = null;
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);

            if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                workStagesList.clear();
                // Uncomment if needed
                // getWorksTask = new GetWorksTask();
                // getWorksTask.execute();
                getWorkListData();
            } else {
                Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            }
            ll_close_search.setVisibility(View.GONE);
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }


    private void mSearch(){
        firstItem = 1;
        temp = -1;
        search_flag = true;
        userScrolled = false;
        search = search_et.getText().toString().trim();
        if (search.isEmpty()) {
            Toast.makeText(getActivity(), "please enter search text", Toast.LENGTH_SHORT).show();
            return;
        }
        HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            workStagesList.clear();
                   /* getWorksTask = new GetWorksTask();
                    getWorksTask.execute();*/
            getWorkListData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
        ll_close_search.setVisibility(View.VISIBLE);
        close_search_tv.setText(search);
    }

    private void getWorkListData() {
        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");

        mobileRequestEntity.setSearchValue(search);
        if (mainCategoryIds != null && !mainCategoryIds.isEmpty()) {
            mobileRequestEntity.setMainCategory(mainCategoryIds.get(0));
        }
        if (workStatusIds != null && !workStatusIds.isEmpty()) {
            mobileRequestEntity.setWorkOrderStatus(workStatusIds.get(0));
        }
        if (wardIds != null && !wardIds.isEmpty()) {
            mobileRequestEntity.setAreaId(Integer.parseInt(wardIds.get(0)));
           // Log.w("test", "ward:" + wardIds.get(0).toString());
        }

        if (schemeIds != null && !schemeIds.isEmpty()) {
            mobileRequestEntity.setScheme(schemeIds.get(0));
           // Log.w("test", "scheme:" + schemeIds.get(0).toString());

        }
        mobileRequestEntity.setPageSize(50);
        if (temp == -1) {
            mobileRequestEntity.setOffset(firstItem);
            progressBar.setVisibility(View.VISIBLE);
        } else if (temp == 0) {
            mobileRequestEntity.setOffset(nextFirstItem);
        }
        apiService.getWorkStagesList(mobileRequestEntity).enqueue(new Callback<WorkStagesPaginationEntity>() {
            @Override
            public void onResponse(Call<WorkStagesPaginationEntity> call, Response<WorkStagesPaginationEntity> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    paginationEntity = response.body();
                    try {
                        if (temp == -1) {
                            progressBar.setVisibility(View.GONE);
                        } else {
                            progressBar.setVisibility(View.VISIBLE);
                        }
                        showWorksList();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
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
                    Toast.makeText(getContext(), getContext().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<WorkStagesPaginationEntity> call, Throwable t) {
              //  Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);

            }
        });
    }

    private void showWorksList() {

        if (paginationEntity != null) {
            list.setOnScrollListener(this);
            if (paginationEntity.getResults() != null) {


                if (search_flag) {
                    try {

                        nextFirstItem = 1 + paginationEntity.getOffset();
                        totalRecords = paginationEntity.getTotalRecords();

                        if (paginationEntity.getResults().size() > 0) {
                            workStagesList.clear();
                            for (int i = 0; i < paginationEntity.getResults().size(); i++) {
                                workStagesList.add(paginationEntity.getResults().get(i));
                               // Log.w("Http : ", "Steps worklist added");
                            }
                            adapter = new WorkStagesListAdapter(getActivity(), workStagesList, msg_tv);
                            filter_fab.show();
                            msg_tv.setVisibility(View.GONE);
                            list.setVisibility(View.VISIBLE);
                        } else {
                            msg_tv.setText(getString(R.string.no_data));
                            msg_tv.setVisibility(View.VISIBLE);
                            list.setVisibility(View.GONE);
                            filter_fab.show();
                        }
                       // Log.w("search Flag", "worklist size :" + workStagesList.size());

                        setListAdapter(adapter);
                        // list.setSelectionFromTop(count - 2, 0);
                        adapter.notifyDataSetChanged();
                        count = workStagesList.size();
                        //Log.w("scroll2", " totalRecords: " + totalRecords +" count : " + count);
                        temp = 0;
                        if (count == totalRecords) {
                            userScrolled = false;
                        } else {
                            userScrolled = true;
                            search_flag = false;
                        }

                    } catch (Exception e) {
                      //  Log.w("aaa", e.toString());
                    }
                } else {
                    try {

                        nextFirstItem = 1 + paginationEntity.getOffset();
                        totalRecords = paginationEntity.getTotalRecords();
                        if (paginationEntity.getResults().size() > 0) {
                            for (int i = 0; i < paginationEntity.getResults().size(); i++) {
                                workStagesList.add(paginationEntity.getResults().get(i));
                               // Log.w("Http : ", "Steps worklist added");
                            }
                            adapter = new WorkStagesListAdapter(getActivity(), workStagesList, msg_tv);
                            filter_fab.show();
                            msg_tv.setVisibility(View.GONE);
                            list.setVisibility(View.VISIBLE);
                        } else {
                            msg_tv.setText(getString(R.string.no_data));
                            msg_tv.setVisibility(View.VISIBLE);
                            list.setVisibility(View.GONE);
                            filter_fab.show();
                        }
                       // Log.w("search Flag false", "worklist size false :" + workStagesList.size());

                        setListAdapter(adapter);
                        if (temp == 0) {
                            list.setSelectionFromTop(count - 3, 0);
                        }
                        adapter.notifyDataSetChanged();
                        count = workStagesList.size();
                        //Log.w("scroll2", " totalRecords: " + totalRecords + " count : " + count);
                        temp = 0;
                        if (count == totalRecords) {
                            userScrolled = false;
                        } else {
                            userScrolled = true;
                            search_flag = false;
                        }
                    } catch (Exception e) {
                      //  Log.w("aaa", e.toString());
                    }
                }

            } else {
                Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
            }

            search_et.setVisibility(View.VISIBLE);
            iv_search.setVisibility(View.VISIBLE);
          /*  search_et.addTextChangedListener(this);
            search_et.setOnEditorActionListener(this);*/

        } else {
            msg_tv.setText(getString(R.string.no_data));
            msg_tv.setVisibility(View.VISIBLE);
            list.setVisibility(View.GONE);
            filter_fab.hide();
        }
        progressBar.setVisibility(View.GONE);
        if (search_et.getText().toString().length() != 0) {
           // adapter.search(search_et.getText().toString());
        }
        // bottomLayout.setVisibility(View.GONE);
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

        int lastInScreen = firstVisibleItem + visibleItemCount;
        // if (loginDetails.isAdmin()) {
        if (userScrolled && lastInScreen == totalItemCount &&
                count != totalRecords && totalItemCount != totalRecords && !search_flag) {
          /*  Log.w("lastInScreen",lastInScreen+"");
            Log.w("totalItemCount",totalItemCount+"");*/
            userScrolled = false;
            Log.w("Http: ", "Steps Onscroll");
            try {
                getWorksList();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
       /* } else {
            if (userScrolled && lastInScreen == totalItemCount && count != totalRecords && totalItemCount != totalRecords) {
          *//*  Log.w("lastInScreen",lastInScreen+"");
            Log.w("totalItemCount",totalItemCount+"");*//*
                userScrolled = false;
                getWorksList();
            }
        }*/
        //   if (loginDetails.isAdmin()) {
        if (lastInScreen != itemShown) {
            final Toast toast = Toast.makeText(
                    context,
                    String.valueOf(lastInScreen) + " of " + totalRecords,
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
        /*} else {
            if (lastInScreen != itemShown) {
                final Toast toast = Toast.makeText(
                        context,
                        String.valueOf(lastInScreen) + " of " + totalItemCount,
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
        }*/
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }


    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {

    }

    //entering text for search
    @Override
    public void afterTextChanged(Editable s) {
        adapter.search(s.toString());

    }

    // after entering text for search, hide soft keyboard
    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    public void showFilter() {

     
        header_tv.setText("");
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
