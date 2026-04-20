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
import com.leadwinner.gpms_upsida.adapters.ProcurementsListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ProcurementsListFragment extends ListFragment implements TextView.OnEditorActionListener,
        TextWatcher, View.OnClickListener, Callback<List<ProcurementListEntity>> {

    public ProcurementsListAdapter adapter;
    String ulbId;
    private View rootView;
    private ProgressBar progressBar;
    private TextView msg_tv;
    private EditText search_et;
    private Context context;
    private FloatingActionButton filter_fab;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private ImageView searchClear;
    private LinearLayout layout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        searchClear = rootView.findViewById(R.id.imageClear);
        layout = rootView.findViewById(R.id.linear);
        filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
        filteredData = new LinkedHashMap<>();
        context = getActivity();
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        ulbId = loginDetails.getUlbCode();
        boolean isInternalPage = Objects.requireNonNull(getArguments()).getBoolean("is_internal_page");
        ((MainActivity) context).setToolbarTitle(Objects.requireNonNull(getActivity()).getResources().getString(R.string.procurement));

        getProcurementList();
        filter_fab.setOnClickListener(this);
       SearchUtil.clearImageButton(search_et,searchClear);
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

        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);

        MobileRequestEntity mobileRequestEntity;
        if (Utils.isAdmin(context) || Utils.isSuperAdmin(context)) {

            mobileRequestEntity = Utils.setMobReqEntity(context, ulbId);
            mobileRequestEntity.setType(3);
            // apiService.getAdminProcureList(adminMobReqEntity).enqueue(this);
        } else {
            mobileRequestEntity = Utils.setMobReqEntity(context, "");
        }
        apiService.getProcurementList(mobileRequestEntity).enqueue(this);

    }

    /*@Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        String winCode = ((ProcurementListEntity) l.getItemAtPosition(position)).getWinCode();

        if (((ProcurementListEntity) l.getItemAtPosition(position)).getReadStatus() == DBUtils.INBOX_UNREAD) {
            Utils.changeReadStatusData(context, winCode, Utils.ReadStatusType.PROCUREMENT);
        }


        Fragment fragment = new ProcurementDetailedFragment();

        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("procurement_id", winCode);
            bundle.putString("win_code", winCode);
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        }
    }
*/
    @Override
    public void onResponse(Call<List<ProcurementListEntity>> call, Response<List<ProcurementListEntity>> response) {
        progressBar.setVisibility(View.GONE);
        if (response.code() == Utils.OK) {
            List<ProcurementListEntity> procurementsList = response.body();
            try {
                if (procurementsList != null && procurementsList.size() != 0) {
                    adapter = new ProcurementsListAdapter(getActivity(), procurementsList, msg_tv);
                    setListAdapter(adapter);
                    Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                    filter_fab.show();
                    search_et.setVisibility(View.VISIBLE);
                    search_et.addTextChangedListener(ProcurementsListFragment.this);
                    search_et.setOnEditorActionListener(ProcurementsListFragment.this);

                } else {
                    filter_fab.hide();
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
                if (response.errorBody() != null) {
                    msg = response.errorBody().toString();
                }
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
        SearchUtil.searchingList(search_et, searchClear);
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
        if (v.getId() == R.id.filter_fab) {
            showFilter();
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

}
