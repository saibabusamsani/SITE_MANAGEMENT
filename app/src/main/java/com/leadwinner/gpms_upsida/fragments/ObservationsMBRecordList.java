package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.text.Editable;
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

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.MBookRecordsObservationListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.lang.reflect.Type;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 7/06/2018.
 */

public class ObservationsMBRecordList extends ListFragment implements TextWatcher,
        TextView.OnEditorActionListener, View.OnClickListener {
    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private MBookRecordsObservationListAdapter adapter;
    private HttpHelper netHelper;
    private Context context;
    private List<MBookRecordsListEntity> mbookRecordsList;
    private String winCode, workName;
    private LoginResponseEntity loginResponseEntity;
    private int pageSize = 99999;
    private int offset =0;
    String stage;
    private String mainCategory, scheme, budgetHead, wards, workStatus;
    private long strStartDate,strEndDate;
    private String sender;
    private String receiver;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        FloatingActionButton filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);

        filter_fab.hide();


        context = getActivity();
        if (getArguments() != null) {
            winCode = getArguments().getString("win_code");
            workName = getArguments().getString("work_name", "");
            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.mbook_history));
            // to display from work details
            stage = getArguments().getString("stage");
            mainCategory = getArguments().getString("mainCategory");
            scheme= getArguments().getString("scheme");
            budgetHead=getArguments().getString("budgetHead");
            wards=getArguments().getString("wards");
            workStatus=getArguments().getString("workStatus" );
            strStartDate=getArguments().getLong("strStartDate");
            strEndDate=getArguments().getLong("strEndDate");
            sender=getArguments().getString("employeeNameSender");
            receiver=getArguments().getString("employeeNameReciever");
        } else {
            winCode = ((ConsolidationTabParent) getParentFragment()).getWinCode();
            workName = ((ConsolidationTabParent) getParentFragment()).getWorkName();
        }
        if (winCode != null) {
            workName_tv.setVisibility(View.GONE);
        }

        loginResponseEntity = Utils.getLoginDetails(context);
        netHelper = new HttpHelper(context);
        ((MainActivity) context).mbookRecordsList = null;
        getMBookRecordsList();
        filter_fab.setOnClickListener(this);
        return rootView;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.filter_fab:
                showFilter();
                break;
        }
    }

    private void getMBookRecordsList() {
        Log.w("FragEst", "inside getDetailedEstimatesList");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
          /*  getMBookRecordsTask = new GetMBookRecordsTask();
            getMBookRecordsTask.execute();*/
            getMBListData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getMBListData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(), "");
        APIService apiService = ApiUtils.getAPIService();
        if(strStartDate != 0 || strEndDate !=0){
            mobileRequestEntity.setToDate(strEndDate);
            mobileRequestEntity.setFromDate(strStartDate);
        }else {
            mobileRequestEntity.setToDate(null);
            mobileRequestEntity.setFromDate(null);
        }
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
        progressBar.setVisibility(View.VISIBLE);
        apiService.getFilteredWorkList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    JsonObject object = response.body().getAsJsonObject();
                    /*JsonArray arry = new Gson().fromJson(object.get("results"), new TypeToken<JsonArray>() {
                    }.getType());*/
                    JsonElement yourJson = object.get("results");
                    Type listType = new TypeToken<List<MBookRecordsListEntity>>() {}.getType();

                    mbookRecordsList = new Gson().fromJson(yourJson, listType);
                    Log.w("Http", "" + yourJson.toString());
                    offset = Integer.parseInt(String.valueOf(object.get("offset")));
                    if (mbookRecordsList != null && !mbookRecordsList.isEmpty()) {
                        adapter = new MBookRecordsObservationListAdapter(context, mbookRecordsList, msg_tv, winCode);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));

                        //    filter_fab.setVisibility(View.VISIBLE);
                        search_et.setVisibility(View.GONE);
                        search_et.addTextChangedListener(ObservationsMBRecordList.this);
                        search_et.setOnEditorActionListener(ObservationsMBRecordList.this);
                    } else {
                        //    filter_fab.setVisibility(View.GONE);
                        msg_tv.setVisibility(View.VISIBLE);
                        msg_tv.setText(getString(R.string.no_data_found));
                        if (((MainActivity) getActivity()).toolbar.getMenu() != null
                                && ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.filter) != null) {
                            ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.filter).setVisible(false);
                        }
                    }

                    if (search_et.getText().toString().length() != 0) {
                        adapter.search(search_et.getText().toString());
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
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        if (!loginResponseEntity.isSuperAdmin() && !loginResponseEntity.isAdmin() && !hasPermission()) {
            Toast.makeText(context, getString(R.string.permission_denied), Toast.LENGTH_LONG).show();
            return;
        }
        String mbookRecordId = ((MBookRecordsListEntity) l.getItemAtPosition(position)).getMbReferenceNumber();
        Log.w("MBList", "mb id : " + mbookRecordId);
        Fragment fragment = new MBookRecordsViewFragmentNew();

        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("mb_record_id", mbookRecordId);
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        }
    }

    private boolean hasPermission() {
        //TODO check condition

        List<PermissionEntityNew> permissionEntities = loginResponseEntity.getPermissions();
        if (permissionEntities == null) {
            return false;
        }

        for (int i = 0; i < permissionEntities.size(); i++) {
            switch (permissionEntities.get(i).getPermission()) {
                case Utils.PERMISSION_MB_RECORDS_VIEW_NEW:
                    return true;
            }
        }
        return false;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
     /*   if (getMBookRecordsTask != null) {
            getMBookRecordsTask.cancel(true);
            getMBookRecordsTask = null;
        }*/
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
}


