package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import androidx.appcompat.widget.Toolbar;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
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

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.WorksListAdminAdapter;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.dao.entity.WatchlistEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.OnModifyWatchlistListener;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.TaskComplete;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 21/12/2017.
 */
public class WatchlistAdminFragment extends ListFragment implements
        OnModifyWatchlistListener, TextWatcher, TextView.OnEditorActionListener, View.OnClickListener, AbsListView.OnScrollListener, Toolbar.OnMenuItemClickListener {
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv, close_search_tv, iv_close_search;
    private FloatingActionButton filter_fab;
    private HttpHelper netHelper;
    private Context context;
    private String ulbId;
    private List<WorksListEntity> worksList;
    private WorksListAdminAdapter adapter;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private ListView list;

    private int itemShown = 0;
    private int firstItem = 0, nextFirstItem;
    private int temp = -1;
    private boolean userScrolled = false;
    private int count;
    private int totalRecords = -1;
    private String search="";
    private ImageView iv_search;
    private LoginResponseEntity loginDetails;
    private PaginationEntity paginationEntity;
    private boolean search_flag = false;
    private LinearLayout ll_close_search;
    private boolean isWatch = false;
    private String prevOperation = "";
    private ArrayList<String> mainCategoryIds;
    private ArrayList<String> workStatusIds;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        //  if (rootView == null) {
        View rootView = inflater.inflate(R.layout.general_list_no_divider, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
        list = (ListView) rootView.findViewById(android.R.id.list);
        close_search_tv = (TextView) rootView.findViewById(R.id.close_search_tv);
        ll_close_search = (LinearLayout) rootView.findViewById(R.id.ll_close_search);
        iv_search = (ImageView) rootView.findViewById(R.id.iv_search);
      /*  bottomLayout = (RelativeLayout) rootView
                .findViewById(R.id.loadItemsLayout_listView);*/
        iv_close_search = (TextView) rootView.findViewById(R.id.iv_close_search);
        iv_close_search.setOnClickListener(this);

        context = getActivity();
        loginDetails = Utils.getLoginDetails(context);
        filteredData = new LinkedHashMap<>();
        netHelper = new HttpHelper(getActivity());
        search_flag = false;
        isWatch = false;
        search = "";
 
        search_et.setText(null);
        temp = -1;
        try {
            Context context = getActivity(); // Use context from the Activity
            if (context != null) {

//                ContentResolver resolver = getActivity().getContentResolver();
//                Cursor ulbIdCursor = resolver.query(OperationsProvider.CONTENT_URI_ULB, null, null, null, null);
                List<ULBEntity> ulbsList = ULBDAO.loadAllULBs(context);
                ulbId = String.valueOf(ulbsList.get(0).getId());
            }
        }catch(Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        worksList = new ArrayList<>();
        getWorksList();
        // setHasOptionsMenu(true);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        // list.setOnScrollListener(this);
        filter_fab.setOnClickListener(this);
        iv_search.setOnClickListener(this);
        //  }
        return rootView;
    }

    @Override
    public void onResume() {
        super.onResume();
        SPHelper.setSP(getActivity(), "menu_worklist", "0");
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.works_menu_admin);
        ((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
        // worksList = new ArrayList<>();
        // temp = -1;
        search = "";
        search_et.setText(null);
    }
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        Fragment fragment = null;
        Bundle b = new Bundle();
        switch (item.getItemId()) {
            /*case R.id.mbook_count:
                fragment = new InboxFragmentOffline();
                break;

            case R.id.estimations_count:
                fragment = new LineEstimationsListFragment();
                break;

            case R.id.detailed_estimations_count:
                fragment = new DetailedEstimatesListFragment();
                break;*/

            case R.id.archive_works:
                b.putString("ulb_id",ulbId);
               
                fragment = new ArchiveWorksListFragment();
                fragment.setArguments(b);
                break;

            /*case R.id.speech_recognation:
                promptSpeechInput();
                break;*/

            /*case R.id.filter:
                showFilter();
                break;*/
        }

        if (fragment != null) {
            FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        }
        return false;
    }



    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        SPHelper.setSP(getActivity(), "menu_worklist", "1");
        super.onStop();
    }

    private void getWorksList() {



//            ulbId = getArguments().getString("ulb_id");
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                /*getWorksTask = new GetWorksTask();
                getWorksTask.execute();*/
                getWorkListData();
            } else {
                Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            }

            iv_search.setVisibility(View.VISIBLE);
            iv_close_search.setVisibility(View.VISIBLE);
           
       
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.filter_fab:
                SPHelper.setSP(context,"works_ulb_id",ulbId);
                ((FragmentWorksTabParent) getParentFragment()).showFilter();
                break;
            case R.id.iv_search:

                firstItem = 0;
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
                    worksList.clear();
                   /* getWorksTask = new GetWorksTask();
                    getWorksTask.execute();*/
                    getWorkListData();
                } else {
                    Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
                }
                ll_close_search.setVisibility(View.VISIBLE);
                close_search_tv.setText("" + search);
                break;
            case R.id.iv_close_search:

                firstItem = 0;
                temp = -1;
                search_flag = false;
                userScrolled = false;
                search_et.setText("");
                search = null;
                HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                    worksList.clear();
                    /*getWorksTask = new GetWorksTask();
                    getWorksTask.execute();*/
                    getWorkListData();
                } else {
                    Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
                }
                ll_close_search.setVisibility(View.GONE);
                break;
        }
    }

    private void getFilterWorkList() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getContext())) {
           /* GetWorksTask getWorksTask = new GetWorksTask();
            getWorksTask.execute();*/
            getWorkListData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }
    private void getWorkListData() {
        APIService apiService = ApiUtils.getAPIService();

        final AdminMobileReqEntity adminMobReqEntity = Utils.setAdminMobReqEntity(context,"");

        adminMobReqEntity.setSearchValue(search);
        adminMobReqEntity.setMainCategories(mainCategoryIds);
        adminMobReqEntity.setWorkStatuses(workStatusIds);
        adminMobReqEntity.setForWatchList(true);
        if (temp == -1) {
            adminMobReqEntity.setOffset(firstItem);
            progressBar.setVisibility(View.VISIBLE);
        } else if(temp == 0){
            adminMobReqEntity.setOffset(nextFirstItem);
        }
        apiService.getAdminWorkList(adminMobReqEntity).enqueue(new Callback<PaginationEntity>() {
            @Override
            public void onResponse(Call<PaginationEntity> call, Response<PaginationEntity> response) {
               
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    paginationEntity = response.body();
                   
                    try {
                        if (temp == -1) {
                            progressBar.setVisibility(View.GONE);
                        } else {
                        }
                        showWorksList();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(getContext(), getContext().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<PaginationEntity> call, Throwable t) {
             
                progressBar.setVisibility(View.GONE);

            }
        });
    }

    private void showWorksList() {

        if (Utils.isAdmin(context) || Utils.isSuperAdmin(context)) {
            if (paginationEntity != null) {
                list.setOnScrollListener(this);
                if (paginationEntity.getResults() != null) {

                    if (search_flag) {
                        try {

                            nextFirstItem = 1 + paginationEntity.getOffset();
                            totalRecords = paginationEntity.getTotalRecords();

                        /*if (paginationEntity.getResults().size() > 0) {
                            worksList.clear();
                            Log.w("Http: ", "Steps search work list clear");
                        }*/
                            if (isWatch) {
                                worksList.clear();
                                isWatch = false;
                            }
                            if (paginationEntity.getResults().size() > 0) {
                                for (int i = 0; i < paginationEntity.getResults().size(); i++) {
                                    worksList.add(paginationEntity.getResults().get(i));
                                   // Log.w("Http : ", "Steps worklist added");
                                }
                                adapter = new WorksListAdminAdapter(getActivity(), worksList, WatchlistAdminFragment.this, msg_tv);
                                filter_fab.setVisibility(View.VISIBLE);
                                msg_tv.setVisibility(View.GONE);
                                list.setVisibility(View.VISIBLE);
                            }else {
                                msg_tv.setText(getString(R.string.no_data));
                                msg_tv.setVisibility(View.VISIBLE);
                                list.setVisibility(View.GONE);
                                filter_fab.setVisibility(View.VISIBLE);
                            }
                           // Log.w("search Flag", "worklist size :" + worksList.size());

                            setListAdapter(adapter);
                            // list.setSelectionFromTop(count - 2, 0);
                            adapter.notifyDataSetChanged();
                            count = worksList.size();
                            //Log.w("scroll2", " totalRecords: " + totalRecords +
                             //    " count : " + count);
                            temp = 0;
                            if (count == totalRecords) {
                                userScrolled = false;
                            } else {
                                userScrolled = true;
                                search_flag = false;
                            }

                        } catch (Exception e) {
                           // Log.w("aaa", e.toString());
                        }
                    } else {
                        try {

                            nextFirstItem = 1 + paginationEntity.getOffset();
                            totalRecords = paginationEntity.getTotalRecords();
                            if (isWatch) {
                                worksList.clear();
                                isWatch = false;
                            }
                            if (paginationEntity.getResults().size() > 0) {
                                for (int i = 0; i < paginationEntity.getResults().size(); i++) {
                                    worksList.add(paginationEntity.getResults().get(i));
                                  //  Log.w("Http : ", "Steps worklist added");
                                }
                                adapter = new WorksListAdminAdapter(getActivity(), worksList, WatchlistAdminFragment.this, msg_tv);
                                filter_fab.setVisibility(View.VISIBLE);
                                msg_tv.setVisibility(View.GONE);
                                list.setVisibility(View.VISIBLE);
                            }else {
                                msg_tv.setText(getString(R.string.no_data));
                                msg_tv.setVisibility(View.VISIBLE);
                                list.setVisibility(View.GONE);
                                filter_fab.setVisibility(View.VISIBLE);
                            }
                        //    Log.w("search Flag false", "worklist size false :" + worksList.size());

                            setListAdapter(adapter);
                            if (temp == 0) {
                                list.setSelectionFromTop(count - 3, 0);
                            }
                            adapter.notifyDataSetChanged();
                            count = worksList.size();
                           // Log.w("scroll2", " totalRecords: " + totalRecords +
                                 //   " count : " + count);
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

                List<WorksListEntity> watchlist1 = new ArrayList<>();
                for (WorksListEntity entity : worksList) {
                    if (entity.isAddedToWatchlist()) {
                        watchlist1.add(entity);
                    }
                }
                ((FragmentWorksTabParent) getParentFragment()).setWatchlist(watchlist1);

                search_et.setVisibility(View.VISIBLE);
                iv_search.setVisibility(View.VISIBLE);
          /*  search_et.addTextChangedListener(this);
            search_et.setOnEditorActionListener(this);*/

            } else {
                msg_tv.setText(getString(R.string.no_data));
                msg_tv.setVisibility(View.VISIBLE);
                list.setVisibility(View.GONE);
                filter_fab.setVisibility(View.GONE);
            }
            progressBar.setVisibility(View.GONE);
            if (search_et.getText().toString().length() != 0) {
                adapter.search(search_et.getText().toString());
            }
            // bottomLayout.setVisibility(View.GONE);

        }



    }

    public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {

        // We have to do this because we will do filter on search data not doing filter on filter data again
        String FILTER = "filter";
        if (prevOperation.equals(FILTER)) {
            worksList.clear();
            worksList.addAll(worksList);

        }

        prevOperation = FILTER;


        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {
            ArrayList<String> statusId;
            ArrayList<String> workType;

            workStatusIds = new ArrayList<>();
            mainCategoryIds = new ArrayList<>();
            if (filter.get(FilterFragmentAdmin.STATUS) != null) {
                statusId = filter.get(FilterFragmentAdmin.STATUS);
                for (String s : statusId)
                    workStatusIds.add(s);

            }
            if (filter.get(FilterFragmentAdmin.WORK_TYPE) != null) {
                workType = filter.get(FilterFragmentAdmin.WORK_TYPE);
                for (String s : workType)
                    mainCategoryIds.add(s);
            }



           /* tempWorkList = new ArrayList<>();
            for (WorksListEntity entity : worksList) {

                if ((workType.size() == 0 || workType.contains(entity.getMainCategoryId())) &&
                        (statusId.size() == 0 || statusId.contains(entity.getStatusId() + "")) *//* &&
                        (district.size() == 0 || district.contains(entity.getDistrict()))*//*) {
                    tempWorkList.add(entity);
                    mainCategoryIds.add(entity.getMainCategoryId());
                    workStatusIds.add(String.valueOf(entity.getStatusId()));
                }
            }*/
            worksList.clear();
            firstItem = 0;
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
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

        int lastInScreen = firstVisibleItem + visibleItemCount;
        if (Utils.isAdmin(context)) {
            if (userScrolled && lastInScreen == totalItemCount &&
                    count != totalRecords && totalItemCount != totalRecords && !search_flag) {
          /*  Log.w("lastInScreen",lastInScreen+"");
            Log.w("totalItemCount",totalItemCount+"");*/
                userScrolled = false;
              //  Log.w("Http: ", "Steps Onscroll");
                getWorksList();
            }
        } else {
            if (userScrolled && lastInScreen == totalItemCount && count != totalRecords && totalItemCount != totalRecords) {
          /*  Log.w("lastInScreen",lastInScreen+"");
            Log.w("totalItemCount",totalItemCount+"");*/
                userScrolled = false;
                getWorksList();
            }
        }
        if (Utils.isAdmin(context)) {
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
        } else {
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
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();


    }

    @Override
    public void onModifyWatchlist(String workId, String operation, TaskComplete taskComplete) {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
          /*  modifyWatchlistTask = new ModifyWatchlistTask(workId, operation, taskComplete);
            modifyWatchlistTask.execute();*/
            modifyWatchListData(workId, operation, taskComplete);
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void modifyWatchListData(final String workId, final String operation, TaskComplete taskComplete) {
        final ProgressDialog dialog = ProgressDialog.show(getActivity(), "", getString(R.string.please_wait_dialog));
        WatchlistEntity watchlistEntity = new WatchlistEntity();
        watchlistEntity.setWinCode(workId);
        watchlistEntity.setOperation(operation);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(),new Gson().toJson(watchlistEntity));
        APIService apiService = ApiUtils.getAPIService();
        apiService.modifyWatchList(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                dialog.dismiss();
               // Log.w("http",response.toString());
                if (response.code() == Utils.OK) {
                    Toast.makeText(getActivity(), getString(R.string.watchlist_update_success), Toast.LENGTH_SHORT).show();
                    firstItem = 0;
                    temp = -1;
                    search_flag = false;
                    userScrolled = false;
                    search_et.setText("");
                    search = null;
                    isWatch = true;
                    ll_close_search.setVisibility(View.GONE);
                    getWorksList();
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(getActivity(), getString(R.string.watchlist_update_fail), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }

        });

        taskComplete.onComplete();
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

    public LinkedHashMap<String, ArrayList<String>> getFilteredData() {
        return filteredData;
    }
}

