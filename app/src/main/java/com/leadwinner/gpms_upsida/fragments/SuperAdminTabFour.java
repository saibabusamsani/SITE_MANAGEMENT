package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.PhysicalFinanceListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAPredictiveEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 18/04/2018.
 */

public class SuperAdminTabFour extends ListFragment implements
        PhyVsFinFilterDialog.ULBSelected, View.OnClickListener, AbsListView.OnScrollListener {
    private final int pageSize = 9999;
    View view;
    Context context;
    List<SAPredictiveEntity> responseEntity;
    ListView list;
    PhysicalFinanceListAdapter adapter;
    String ulbcode;
    //  for work sorting
    Comparator<SAPredictiveEntity> workDescending = new Comparator<SAPredictiveEntity>() {
        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        @Override
        public int compare(SAPredictiveEntity o1, SAPredictiveEntity o2) {

            return String.CASE_INSENSITIVE_ORDER.compare(o2.getWorkName(), o1.getWorkName());
        }
    };
    Comparator<SAPredictiveEntity> workAcending = new Comparator<SAPredictiveEntity>() {
        @RequiresApi(api = Build.VERSION_CODES.KITKAT)
        @Override
        public int compare(SAPredictiveEntity o1, SAPredictiveEntity o2) {

            return String.CASE_INSENSITIVE_ORDER.compare(o1.getWorkName(), o2.getWorkName());
        }
    };
    Comparator<SAPredictiveEntity> wincodeDescending = new Comparator<SAPredictiveEntity>() {
        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        @Override
        public int compare(SAPredictiveEntity o1, SAPredictiveEntity o2) {

            return String.CASE_INSENSITIVE_ORDER.compare(o2.getWinCode(), o1.getWinCode());
        }
    };
    Comparator<SAPredictiveEntity> wincodeAcending = new Comparator<SAPredictiveEntity>() {
        @RequiresApi(api = Build.VERSION_CODES.KITKAT)
        @Override
        public int compare(SAPredictiveEntity o1, SAPredictiveEntity o2) {

            return String.CASE_INSENSITIVE_ORDER.compare(o1.getWinCode(), o2.getWinCode());
        }
    };
    private int offset = 0;
    private int count;
    private int itemShown = 0;
    private int totalRecords = -1;
    private boolean isLastPage = false;
    private boolean userScrolled = false;
    private ProgressDialog dialog;
    private SAPredictiveEntity resEntity;
    private String wardName, mainCategory = "", localityName, localityCode;
    private Bundle bundle;
    private FloatingActionButton filter_fab;
    private boolean fromTab = true;
    private TextView tv_ulb_lable;
    private TextView work_name_tv, wincode_tv;
    private TextView fileNumber_tv;
    private int workFlag, estimateFlag;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.fragment_super_admin_tab_four, container, false);
            context = getActivity();
            bundle = getArguments();
            fileNumber_tv = view.findViewById(R.id.fileNumber_tv);
            if (bundle != null) {
                wardName = bundle.getString("wardName");
                mainCategory = bundle.getString("mainCategory");
                localityName = bundle.getString("localityName");
                localityCode = bundle.getString("localityCode");

                fromTab = false;
            }
            init();
            tv_ulb_lable.setText("" + SPHelper.getSP(context, "ulbLableName"));
            if (Utils.getLoginDetails(context).isSuperAdmin()) {
                tv_ulb_lable.setVisibility(View.VISIBLE);

            } else {
                tv_ulb_lable.setVisibility(View.GONE);
            }
            responseEntity = new ArrayList<SAPredictiveEntity>();
            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getdata("");
            } else {
                Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
            }
        }
        if (Utils.getLoginDetails(context).isSuperAdmin()) {
            filter_fab.show();
        } else filter_fab.hide();

        if (Utils.isEnabled(context, Utils.MODULES.FN)) {
            fileNumber_tv.setVisibility(View.VISIBLE);
        } else {
            fileNumber_tv.setVisibility(View.GONE);
        }

        Utils.changeLableName(context, (ViewGroup) view);

        return view;
    }

    private void getdata(String ulbCode) {
        APIService apiService = ApiUtils.getAPIService();
        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, ulbCode);

        if (bundle != null) {
            mobileRequestEntity.setWardName(wardName);
            mobileRequestEntity.setLocalityName(localityName);
            mobileRequestEntity.setLocalityCode(localityCode);
        }
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getAdminPhysicalOrFinancialData(mobileRequestEntity).enqueue(new Callback<List<SAPredictiveEntity>>() {
            @Override
            public void onResponse(Call<List<SAPredictiveEntity>> call, Response<List<SAPredictiveEntity>> response) {
                dialog.dismiss();
                if (response.isSuccessful()) {
                    responseEntity.clear();
                    responseEntity = response.body();
                    if (responseEntity != null) {
                        populateData();
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }
            }

            @Override
            public void onFailure(Call<List<SAPredictiveEntity>> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                dialog.dismiss();
            }
        });
    }

    private void populateData() {
        adapter = new PhysicalFinanceListAdapter(context, responseEntity);
        setListAdapter(adapter);
        if (fromTab) {
            filter_fab.show();
        } else {
            filter_fab.hide();
        }
    }

    private void init() {
        tv_ulb_lable = view.findViewById(R.id.tv_ulb_lable);
        work_name_tv = view.findViewById(R.id.workname_tv);
        wincode_tv = view.findViewById(R.id.win_lbl_tv);
        work_name_tv.setOnClickListener(this);
        wincode_tv.setOnClickListener(this);

        list = view.findViewById(R.id.list);
        filter_fab = view.findViewById(R.id.filter_fab);
        filter_fab.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.work_name_tv:
                if (responseEntity != null && !responseEntity.isEmpty()) {
                    if (workFlag == 0) {
                        Collections.sort(responseEntity, workDescending);
                        work_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, android.R.drawable.arrow_down_float, 0);
                        workFlag = 1;
                    } else if (workFlag == 1) {
                        Collections.sort(responseEntity, workAcending);
                        work_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, android.R.drawable.arrow_up_float, 0);
                        workFlag = 0;
                    }
                    adapter.notifyDataSetChanged();
                }
                break;

            case R.id.win_code_tv:
                if (responseEntity != null && !responseEntity.isEmpty()) {
                    if (workFlag == 0) {
                        Collections.sort(responseEntity, wincodeDescending);
                        wincode_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, android.R.drawable.arrow_down_float, 0);
                        workFlag = 1;
                    } else if (workFlag == 1) {
                        Collections.sort(responseEntity, wincodeAcending);
                        wincode_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, android.R.drawable.arrow_up_float, 0);
                        workFlag = 0;
                    }
                    adapter.notifyDataSetChanged();
                }


                break;
            case R.id.filter_fab: {
                PhyVsFinFilterDialog dialog = PhyVsFinFilterDialog.newInstance(
                        getString(R.string.confirmation_message), SuperAdminTabFour.this);
                dialog.show(getFragmentManager(), "dialog");
                break;
            }

        }
    }

    @Override
    public void onStart() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_SENSOR);
        super.onStart();
    }

    @Override
    public void onStop() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        super.onStop();
    }

    @Override
    public void selectedName(String ulbCode) {
        getdata(ulbCode);
        ulbcode = ulbCode;
    }

    @Override
    public void onScrollStateChanged(AbsListView absListView, int i) {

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

            getdata(null);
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
