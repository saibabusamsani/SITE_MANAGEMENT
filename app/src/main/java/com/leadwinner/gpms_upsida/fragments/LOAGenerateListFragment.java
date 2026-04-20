package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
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
import com.leadwinner.gpms_upsida.adapters.LOAListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.models.AlertFilterDailogUtils;
import com.leadwinner.gpms_upsida.models.AnalitcsUtils;
import com.leadwinner.gpms_upsida.models.EmployeeDetailsUtils;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LOAGenerateListFragment extends ListFragment implements TextView.OnEditorActionListener,
        TextWatcher, View.OnClickListener, Callback<List<ProcurementListEntity>>, Utils.FilterDialogListener {

    public LOAListAdapter adapter;
    String ulbId;
    private View rootView;
    private ProgressBar progressBar;
    private TextView msg_tv;
    private EditText search_et;
    private Context context;
    private List<ProcurementListEntity> procurementsList;
    private FloatingActionButton filter_fab;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private ImageView searchclear;
    private LinearLayout layout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        searchclear = rootView.findViewById(R.id.imageClear);
        layout = rootView.findViewById(R.id.linear);
        filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);

        filteredData = new LinkedHashMap<>();
        context = getActivity();
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        ulbId = loginDetails.getUlbCode();
        boolean isInternalPage = getArguments().getBoolean("is_internal_page");
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.loa));

        getProcurementList();
        filter_fab.setOnClickListener(this);
        SearchUtil.clearImageButton(search_et, searchclear);
        return rootView;
    }

    private void getProcurementList() {
        Log.w("FragEst", "inside getProcurementsList");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getProcurementsList();
            layout.setVisibility(View.VISIBLE);
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            layout.setVisibility(View.GONE);
        }
    }

    private void getProcurementsList() {

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);

        /*if (loginDetails.i sAdmin() || loginDetails.isSuperAdmin()) {
            AdminMobileReqEntity adminMobReqEntity = Utils.setAdminMobReqEntity(getActivity(), ulbId);
            adminMobReqEntity.setType(3);
            apiService.getAdminProcureList(adminMobReqEntity).enqueue(this);
        } else {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
            apiService.getProcurementList(mobileRequestEntity).enqueue(this);
        }*/

        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setLoaGenerated(false);
        apiService.getLoaIssuedList(mobileRequestEntity).enqueue(this);

    }

    @Override
    public void onResponse(Call<List<ProcurementListEntity>> call, Response<List<ProcurementListEntity>> response) {
        progressBar.setVisibility(View.GONE);
        if (response.code() == Utils.OK) {
            ((MainActivity) context).cliearFilterData();
            procurementsList = response.body();
            try {
                if (procurementsList != null && procurementsList.size() != 0) {
                    adapter = new LOAListAdapter(getActivity(), procurementsList, msg_tv, true);
                    setListAdapter(adapter);
                    Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                    filter_fab.show();
                    // search_et.setVisibility(View.GONE);
                    search_et.addTextChangedListener(LOAGenerateListFragment.this);
                    search_et.setOnEditorActionListener(LOAGenerateListFragment.this);
                    msg_tv.setVisibility(View.GONE);

                } else {
                    setListAdapter(null);
                    msg_tv.setVisibility(View.VISIBLE);
                    msg_tv.setText(getString(R.string.no_data_found));
                }
                if (search_et.getText().toString().length() != 0) {
                    adapter.search(search_et.getText().toString());
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        } else if (response.code() == Utils.UNAUTHORISED) {
            String msg = "Session expired";
            try {
                msg = response.errorBody().string();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            Utils.sessionExpired(context, "" + msg);
        }

    }

    @Override
    public void onFailure(Call<List<ProcurementListEntity>> call, Throwable t) {
        Utils.failureCase(context, progressBar, t.toString());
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
        SearchUtil.searchingList(search_et, searchclear);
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

    public void prepareFilterIcons() {
        FloatingActionButton filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
        filter_fab.setOnClickListener(this);
        filter_fab.show();
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.filter_fab) {//            showFilter();
            EmployeeDetailsUtils.getEmployeesForFilter(context, Utils.MODULES.EST.name(), false);
            AlertFilterDailogUtils.setOnFilterDialogListener(this);
        }
    }

    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {

        try {
            getProcurementList();
        } catch (Exception e) {

        }

    }

    @Override
    public void onStart() {
        super.onStart();
        AnalitcsUtils.addAnalyticsButtn(context, Utils.WORK_STAGES.LOA.name());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) getActivity()).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        } catch (Exception e) {
        }
    }
}

