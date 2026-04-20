package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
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
import android.view.Menu;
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
import com.leadwinner.gpms_upsida.adapters.WorksListAdapter;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.Work;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.WorkFunctonariesDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountEntity;
import com.leadwinner.gpms_upsida.dao.entity.WatchlistEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;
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
 * A placeholder fragment containing a simple view.
 */
public class WorksListFragment extends ListFragment implements
        OnModifyWatchlistListener, TextWatcher, TextView.OnEditorActionListener, View.OnClickListener, AbsListView.OnScrollListener, Toolbar.OnMenuItemClickListener {
    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv, close_search_tv, iv_close_search;
    private FloatingActionButton filter_fab;
   // private ModifyWatchlistTask modifyWatchlistTask;
    private GetWorksTask getWorksTask;

    private Context context;
    private String ulbId;
    private List<WorksListEntity> worksList;
    /**
     * The Adapter.
     */
    public WorksListAdapter adapter;
    private boolean isNormalUser;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private ListView list;

    private int itemShown = 0;
    private int temp = -1;


    private String search = "";
    private ImageView iv_search;
    private LoginResponseEntity loginDetails;

    private LinearLayout ll_close_search;

    private int menuTemp = 0;
    private String empId = "";
    private Menu notificationMenu;
    private UnreadCountEntity unreadCountEntity;
    private LinearLayout  ll_search;
    private ImageView serachClear;
    private LinearLayout layout;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        //  if (rootView == null) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
        list = (ListView) rootView.findViewById(android.R.id.list);
        close_search_tv = (TextView) rootView.findViewById(R.id.close_search_tv);
        ll_close_search = (LinearLayout) rootView.findViewById(R.id.ll_close_search);
     //   iv_search = (ImageView) rootView.findViewById(R.id.iv_search);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        serachClear = rootView.findViewById(R.id.imageClear);
        layout=rootView.findViewById(R.id.linear);
      /*  bottomLayout = (RelativeLayout) rootView
                .findViewById(R.id.loadItemsLayout_listView);*/
      //  iv_close_search = (TextView) rootView.findViewById(R.id.iv_close_search);
      //  iv_close_search.setOnClickListener(this);

        context = getActivity();
        loginDetails = Utils.getLoginDetails(context);
        filteredData = new LinkedHashMap<>();

        search = "";
      //  Log.w("aaaaaaaaa", search);
        empId = SPHelper.getSP(context, "empDesgId");
        search_et.setText(null);
        temp = -1;
        worksList = new ArrayList<>();
        getWorksList();
        // setHasOptionsMenu(true);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        // list.setOnScrollListener(this);
        filter_fab.setOnClickListener(this);
    //    iv_search.setOnClickListener(this);
        //  }
        SearchUtil.clearImageButton(search_et,serachClear);

        return rootView;
    }

    @Override
    public void onResume() {
        super.onResume();
        SPHelper.setSP(getActivity(), "menu_worklist", "0");
        try {
            ((MainActivity) getActivity()).toolbar.getMenu().clear();
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        if (menuTemp == 0) {
            ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.works_menu);
            menuTemp = 1;
            notificationMenu = ((MainActivity) getActivity()).toolbar.getMenu();

            getNotificationCount();

        }
        ((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
        // worksList = new ArrayList<>();
        // temp = -1;
        search = "";
        search_et.setText(null);
    }



    private void getNotificationCount() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getUnreadCount();
        }
    }

    private void getUnreadCount() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(),"");
        APIService apiService = ApiUtils.getAPIService();
        apiService.getGCMUnreadCount(mobileRequestEntity).enqueue(new Callback<UnreadCountEntity>() {
            @Override
            public void onResponse(Call<UnreadCountEntity> call, Response<UnreadCountEntity> response) {

                //Log.w("http",":"+response.toString());
                if (response.code() == Utils.OK) {
                    unreadCountEntity = response.body();
                    if (unreadCountEntity != null && unreadCountEntity.getGcmUnreadCount() != 0) {
                        try {
                            MenuItem menuItem = notificationMenu.findItem(R.id.notification);
                            menuItem.setIcon(buildCounterDrawable(unreadCountEntity.getGcmUnreadCount()));
                        }catch(Exception e){
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                    }

                }  else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, context.getResources().getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<UnreadCountEntity> call, Throwable t) {
               // Utils.failureCase(context, dialog, t.toString());
            }

        });

    }

    private Drawable buildCounterDrawable(int count) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.notification_update_count_layout, null);
        view.setBackgroundResource(R.drawable.ic_noti);
        TextView textView = (TextView) view.findViewById(R.id.notification_count_tv);

        if (count == 0) {
            textView.setVisibility(View.GONE);
        } else {
            textView.setText("" + count);
        }

        view.measure(
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());

        view.setDrawingCacheEnabled(true);
        view.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
        Bitmap bitmap = Bitmap.createBitmap(view.getDrawingCache());
        view.setDrawingCacheEnabled(false);

        return new BitmapDrawable(getResources(), bitmap);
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
                b.putString("ulb_id", ulbId);
               // Log.w("Http", "ulb_id" + ulbId);
                fragment = new ArchiveWorksListFragment();
                fragment.setArguments(b);
                break;
            case R.id.daily_updates:
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                    fragment = new SummeryListFragment();
                } else {
                    Toast.makeText(getActivity(),
                            getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                            .show();
                }
                //  fragment.setArguments(getArguments());
                break;
            case R.id.notification:
                fragment = new NotificationList();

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
    public void onStart() {
        super.onStart();
        menuTemp = 0;

    }

    @Override
    public void onStop() {
        SPHelper.setSP(getActivity(), "menu_worklist", "1");
        super.onStop();
    }


    private void getWorksList() {

        if (getArguments() != null) {
            ulbId = getArguments().getString("ulb_id");
        }
      //  Log.w("aaaa", "bbb  " + loginDetails.isAdmin());
     //   iv_search.setVisibility(View.GONE);
    //    iv_close_search.setVisibility(View.GONE);
        isNormalUser = true;
           /* if(loginDetails.getUlbList().size() == 1){*/
      //  Log.w("bbb", empId);
        //List<String> workIdsList = WorkFunctonariesDAO.getWorkId(empId, context.getContentResolver());
       // Log.w("bbb",workIdsList.toString());
        worksList.clear();
        try {
            //1583778600000
         //   for (String workId : workIdsList) {
                       ContentResolver resolver = getActivity().getContentResolver();
              if (Utils.isAdmin(context)||Utils.isSuperAdmin(context))
              {
//                  Cursor cursor2 = resolver.query(OperationsProvider.CONTENT_URI_WORK_ORDER, null, null, null, Work.CREATED_AT + " DESC");
                  worksList=WorkDAO.loadAllWorks(context);
              }else
              {
                  worksList=WorkDAO.loadAllWorksEmpWise(WorkFunctonariesDAO.getWorkId(empId, context), context.getContentResolver(),empId,context);

              }

                //to pass filter we are getting ulbid
//                Cursor ulbIdCursor = resolver.query(OperationsProvider.CONTENT_URI_ULB, null, null, null, null);
                List<ULBEntity> ulbsList = ULBDAO.loadAllULBs(context);
                ulbId = String.valueOf(ulbsList.get(0).getId());
         //   }

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

            /*}else {
                ulbId = getArguments().getString("ulb_id");
                worksList = WorkDAO.loadWorkULBWise(ulbId, context.getContentResolver());
            }
*/
        showWorksList();

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.filter_fab:
                SPHelper.setSP(context, "works_ulb_id", ulbId);
                ((FragmentWorksTabParent) getParentFragment()).showFilter();
                break;
           /* case R.id.iv_search:

                temp = -1;

                search = search_et.getText().toString().trim();
                if (search.isEmpty()) {
                    Toast.makeText(getActivity(), "please enter search text", Toast.LENGTH_SHORT).show();
                    return;
                }
                HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                    worksList.clear();
                    getWorksTask = new GetWorksTask();
                    getWorksTask.execute();
                } else {
                    Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
                }
                ll_close_search.setVisibility(View.VISIBLE);
                close_search_tv.setText("" + search);
                break;*/
           /* case R.id.iv_close_search:

                temp = -1;

                search_et.setText("");
                search = null;
                HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                    worksList.clear();
                    getWorksTask = new GetWorksTask();
                    getWorksTask.execute();
                } else {
                    Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
                }
                ll_close_search.setVisibility(View.GONE);
                break;*/
        }
    }

    private class GetWorksTask extends AsyncTask<Void, Void, Void> {
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            if (temp == -1) {
                progressBar.setVisibility(View.VISIBLE);
            } else {
                //progressBar.setVisibility(View.VISIBLE);
            }
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                //  worksList = netHelper.getWorksList(ulbId);
                if (temp == -1) {
                    //    paginationEntity = netHelper.getWorksList1(ulbId, firstItem, search);
                } else if (temp == 0) {
                    //   paginationEntity = netHelper.getWorksList1(ulbId, nextFirstItem, search);
                }

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (temp == -1) {
                progressBar.setVisibility(View.GONE);
            } else {
            }
            showWorksList();
        }
    }

    private void showWorksList() {

            if (worksList != null && !worksList.isEmpty()) {
                //Log.w("WorksListFrag", worksList.toString());
                adapter = new WorksListAdapter(getActivity(), worksList, WorksListFragment.this, msg_tv,loginDetails.getEmployeeDesignationId());
                setListAdapter(adapter);
                Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));

                //storing watchlist works in parent tabhost to be used in watchlist tab
                try
                {
                List<WorksListEntity> watchlist = new ArrayList<>();
                for (WorksListEntity entity : worksList) {
                    if (entity.isAddedToWatchlist()) {
                        watchlist.add(entity);
                    }
                }
                   // Log.w("FragParent", "watchlist : " + watchlist.size());

                    ((FragmentWorksTabParent) getParentFragment()).setWatchlist(watchlist);
               }catch (Exception e)
               {
                   Log.e(Utils.EXCEPTION,e.toString());
               }

                search_et.setVisibility(View.VISIBLE);
                search_et.addTextChangedListener(this);
                search_et.setOnEditorActionListener(this);
                filter_fab.show();
                msg_tv.setVisibility(View.GONE);
                list.setVisibility(View.VISIBLE);
            } else {
                msg_tv.setText(getString(R.string.no_data));
                msg_tv.setVisibility(View.VISIBLE);
                list.setVisibility(View.GONE);
                filter_fab.hide();
            }
            progressBar.setVisibility(View.GONE);
            if (search_et.getText().toString().length() != 0) {
                adapter.search(search_et.getText().toString());
            }
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

        int lastInScreen = firstVisibleItem + visibleItemCount;
        int totalRecords = -1;



                getWorksList();


        if (loginDetails.isAdmin()) {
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
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        if (getWorksTask != null) {
            getWorksTask.cancel(true);
            getWorksTask = null;
        }

       /* if (modifyWatchlistTask != null) {
            modifyWatchlistTask.cancel(true);
            modifyWatchlistTask = null;
        }*/
    }

    @Override
    public void onModifyWatchlist(String workId, String operation, TaskComplete taskComplete) {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            /*modifyWatchlistTask = new ModifyWatchlistTask(workId, operation, taskComplete);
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
               // Log.w("http",":"+response.toString());
                if (response.code() == Utils.OK) {
                    Toast.makeText(getActivity(), getString(R.string.watchlist_update_success), Toast.LENGTH_SHORT).show();
                    if (isNormalUser) {
                        updateWatchlist(workId, operation);
                    } else {
                        temp = -1;

                        search_et.setText("");
                        search = null;

                        ll_close_search.setVisibility(View.GONE);
                        //getWorksList();
                    }

                }  else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }

        });

        taskComplete.onComplete();
        getWorksList();
    }

    private void updateWatchlist(String workId, String operation) {
//        ContentValues values = new ContentValues();
//        if (operation == DBUtils.ADD_TO_WATCHLIST) {
//            values.put(Work.ADDED_TO_WATCHLIST, DBUtils.BOOLEAN_TRUE);
//        } else {
//            values.put(Work.ADDED_TO_WATCHLIST, DBUtils.BOOLEAN_FALSE);
//        }
//        getActivity().getContentResolver().update(OperationsProvider.CONTENT_URI_WORK_ORDER, values,
//                Work.WORK_IDENTIFICATION_NUMBER + "=?", new String[]{workId});
        int addedToWatchlist = (operation == DBUtils.ADD_TO_WATCHLIST) ? DBUtils.BOOLEAN_TRUE : DBUtils.BOOLEAN_FALSE;
        GPMSRoomDataBase.getDatabase(context).workDAO().updateAddToWatchList(addedToWatchlist, workId);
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
        if (adapter != null) adapter.search(s.toString());
        SearchUtil.searchingList(search_et, serachClear);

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

    /**
     * Gets filtered data.
     *
     * @return the filtered data
     */
    public LinkedHashMap<String, ArrayList<String>> getFilteredData() {
        return filteredData;
    }
}
