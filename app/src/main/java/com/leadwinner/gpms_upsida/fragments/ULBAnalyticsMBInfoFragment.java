package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ULBAnalyticsMBInfoListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsSecondEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksAndMBookInfoAnalyticsEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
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

/**
 * Created by Lopamudra on 21/01/2017.
 */
public class ULBAnalyticsMBInfoFragment extends ListFragment implements TextView.OnEditorActionListener,
        TextWatcher, View.OnClickListener {

    private View rootView;
    private ProgressBar progressBar;
    private TextView msg_tv, header_tv;
    private List<WorksAndMBookInfoAnalyticsEntity> workAndMBInfoList;
    private FloatingActionButton filter_fab;
    private Context context;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private EditText search_et;
    public ULBAnalyticsMBInfoListAdapter adapter;
    private String ulbId;

    private ULBAnalyticsSecondEntity secondAnalyticsEntity;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        context = getContext();
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.general_list, container, false);
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            header_tv = (TextView) rootView.findViewById(R.id.header_tv);
            msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
            search_et = (EditText) rootView.findViewById(R.id.search_et);
            filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);

            filteredData = new LinkedHashMap<>();

            ulbId = getArguments().getString("ulb_id");

            if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            /*GetSecondAnalyticsInfoTask getSecondAnalyticsInfoTask = new GetSecondAnalyticsInfoTask();
            getSecondAnalyticsInfoTask.execute();*/
                getSecondAnalyticsData();
            } else {
                Toast.makeText(getActivity(),
                        getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
            }

            search_et.addTextChangedListener(this);
            search_et.setOnEditorActionListener(this);

            filter_fab.setOnClickListener(this);
        }
        ((MainActivity)context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        return rootView;
    }

    private void getSecondAnalyticsData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(), ulbId);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getWorkMbInfoData("admin/worksmbrecordingsinfo", mobileRequestEntity).enqueue(new Callback<ULBAnalyticsSecondEntity>() {
            @Override
            public void onResponse(Call<ULBAnalyticsSecondEntity> call, Response<ULBAnalyticsSecondEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    secondAnalyticsEntity = response.body();
                    if (secondAnalyticsEntity != null) {

                        workAndMBInfoList = secondAnalyticsEntity.getWorksAndMbInfo();

                        header_tv.setText(Html.fromHtml("<u>Mbook Info for " + getArguments().getString("circle_name") + "</u>"));
                        header_tv.setVisibility(View.VISIBLE);

                        adapter = new ULBAnalyticsMBInfoListAdapter(getActivity(), workAndMBInfoList, msg_tv);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));
                        filter_fab.setVisibility(View.GONE);
                        search_et.setVisibility(View.VISIBLE);


                    }
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<ULBAnalyticsSecondEntity> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        WorksAndMBookInfoAnalyticsEntity details = workAndMBInfoList.get(position);
        Bundle bundle = new Bundle();
        bundle.putString("win_code", details.getWinCode());
        bundle.putString("work_name", details.getWorkName());

        Fragment fragment = new FragmentAnalyticsTabParent();
        FragmentTransaction transaction = getFragmentManager().beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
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
        if (adapter != null) {
            adapter.search(s.toString());
        }
    }

    //after entering text for search, hide soft keyboard
    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.filter_fab:
                showFilter();
                break;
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
