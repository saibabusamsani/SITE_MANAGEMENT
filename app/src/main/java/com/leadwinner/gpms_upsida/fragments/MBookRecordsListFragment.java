package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.ContentResolver;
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

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.MBookRecordsListAdapter;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 9/8/2016.
 */
public class MBookRecordsListFragment extends ListFragment implements TextWatcher,
        TextView.OnEditorActionListener, View.OnClickListener {
    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private MBookRecordsListAdapter adapter;
    private HttpHelper netHelper;
    private Context context;
    private List<MBookRecordsListEntity> mbookRecordsList;
    private String winCode, workName;
    private LoginResponseEntity loginResponseEntity;
    private TextView etlWorksList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = rootView.findViewById(R.id.progress_bar);
        search_et = rootView.findViewById(R.id.search_et);
        msg_tv = rootView.findViewById(R.id.msg_tv);
        TextView workName_tv = rootView.findViewById(R.id.work_name_tv);
        FloatingActionButton filter_fab = rootView.findViewById(R.id.filter_fab);
        etlWorksList = rootView.findViewById(R.id.etlWorksList);
        etlWorksList.setVisibility(View.VISIBLE);

        etlWorksList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                msg_tv.setVisibility(View.GONE);
                getMBookRecordsList(etlWorksList.getText().toString().equals(getString(R.string.show_etl_records)));
            }
        });
        filter_fab.hide();


        context = getActivity();
        if (getArguments() != null) {
            winCode = getArguments().getString("win_code");
            workName = getArguments().getString("work_name", "");
            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.mbook_history));
            // to display from work details
        } else {
            winCode = ((ConsolidationTabParent) getParentFragment()).getWinCode();
            workName = ((ConsolidationTabParent) getParentFragment()).getWorkName();
        }

        if (winCode != null) {
            workName_tv.setText(workName);
            workName_tv.setVisibility(View.VISIBLE);
        }
        ContentResolver resolver = context.getContentResolver();
        if (WorkDAO.isETLWork(context, winCode))
        {
            etlWorksList.setText(getString(R.string.show_etl_records));
            etlWorksList.setVisibility(View.VISIBLE);
        }else{
            etlWorksList.setVisibility(View.GONE);

        }

        loginResponseEntity = Utils.getLoginDetails(context);
        netHelper = new HttpHelper(context);
        ((MainActivity) context).mbookRecordsList = null;
        getMBookRecordsList(false);
        filter_fab.setOnClickListener(this);
        return rootView;
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.filter_fab) {
            showFilter();
        }
    }

    private void getMBookRecordsList(boolean isForETL) {
        Log.w("FragEst", "inside getDetailedEstimatesList");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getMBListData(isForETL);
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getMBListData(boolean isForETL) {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setETLWork(isForETL);
        progressBar.setVisibility(View.VISIBLE);
        apiService.getMBHistoryList(mobileRequestEntity).enqueue(new Callback<List<MBookRecordsListEntity>>() {
            @Override
            public void onResponse(Call<List<MBookRecordsListEntity>> call, Response<List<MBookRecordsListEntity>> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    mbookRecordsList = response.body();
                    if (isForETL){
                        etlWorksList.setText(getString(R.string.show_active_records));
                    }else{
                        etlWorksList.setText(getString(R.string.show_etl_records));
                    }
                    if (mbookRecordsList != null && !mbookRecordsList.isEmpty()) {
                        adapter = new MBookRecordsListAdapter(context, mbookRecordsList, msg_tv, winCode);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, rootView.findViewById(android.R.id.list));
                        search_et.setVisibility(View.VISIBLE);
                        search_et.addTextChangedListener(MBookRecordsListFragment.this);
                        search_et.setOnEditorActionListener(MBookRecordsListFragment.this);
                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                        msg_tv.setText(getString(R.string.no_data_found));
                        setListAdapter(null);

                        if (((MainActivity) requireActivity()).toolbar.getMenu() != null
                                && ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.filter) != null) {
                            ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.filter).setVisible(false);
                        }
                    }

                    if (search_et.getText().toString().length() != 0) {
                        adapter.search(search_et.getText().toString());
                    }

                } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                    Utils.saveTransferredData(context, response.body().toString());
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<MBookRecordsListEntity>> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }


    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        try {
            boolean ii=Utils.getPermission2(context,Utils.PERMISSION_MOB_MBOOK_HISTORY_VIEW);
            Log.e("getPermission12",ii+"");
            if (ii)
            {
               /* if (!loginResponseEntity.isSuperAdmin() && !loginResponseEntity.isAdmin() && !hasPermission()) {
                    Toast.makeText(context, getString(R.string.permission_denied), Toast.LENGTH_LONG).show();
                    return;
                }*/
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
            }else {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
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

    /*@Override
    public void onStart() {
        super.onStart();
        ((MainActivity)context).setToolbarTitle(getActivity().getResources().getString(R.string.mbook_history));

        // Below condition is like this because the onStart may get called before the completion of async task. Here null condion is okay because if there is not list we will get size 0.
        if (detailedEstimationsList == null || detailedEstimationsList.size() != 0) {
            ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.only_filter_menu);
            ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        }

    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }*/

    /*@Override
    public boolean onMenuItemClick(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.filter:
                showFilter();
                break;
        }
        return false;
    }*/
    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }

    @Override
    public void onStart() {
        super.onStart();

    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            // Load your data here or do network operations here
            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.mbook_history));
        }// to display from consolidation tabs
    }
}


