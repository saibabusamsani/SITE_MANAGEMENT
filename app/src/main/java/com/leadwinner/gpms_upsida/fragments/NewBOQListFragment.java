package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.NewBOQListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A placeholder fragment containing a simple view.
 */
public class NewBOQListFragment extends ListFragment implements TextView.OnEditorActionListener,
        TextWatcher {
    private View rootView;
    private TextView msg_tv;
    private ProgressBar progressBar;
    private EditText search_et;
    private NewBOQListAdapter adapter;
    private Context context;
    private String winCode;
    private List<BOQEntity> boqList;
    private boolean isActiveWork;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        context = getActivity();
        rootView = inflater.inflate(R.layout.general_list_no_divider, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);

        boqList = new ArrayList<>();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.new_boq));
        winCode = getArguments().getString("win_code");
        isActiveWork = getArguments().getBoolean("is_active_work");

        if (getArguments() != null && getArguments().containsKey("work_name")) {
            workName_tv.setText(getArguments().getString("work_name", ""));
            workName_tv.setVisibility(View.VISIBLE);
        }
        getNewBOQs();
        return rootView;
    }

    private void getNewBOQs() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {

            getBOQList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getBOQList() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setWinCode(winCode);
        apiService.getNewBOQList(mobileRequestEntity).enqueue(new Callback<List<BOQEntity>>() {
            @Override
            public void onResponse(Call<List<BOQEntity>> call, Response<List<BOQEntity>> response) {
                Log.w("Http", "" + response.toString());
                Log.w("BOQLifst", "" + response.body());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    boqList = response.body();
                    if (boqList != null && !boqList.isEmpty()) {
                        adapter = new NewBOQListAdapter(context, boqList, msg_tv, winCode, isActiveWork);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));

                        search_et.setVisibility(View.VISIBLE);
                        search_et.addTextChangedListener(NewBOQListFragment.this);
                        search_et.setOnEditorActionListener(NewBOQListFragment.this);
                    } else {
                        setListAdapter(null);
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

                } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                    Utils.saveTransferredData(context, response.body().toString());
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<BOQEntity>> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });

    }

    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        return false;
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {

    }

    @Override
    public void afterTextChanged(Editable s) {
        if (adapter != null) {
            adapter.search(s.toString());
        }
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        BOQEntity boqEntity = (BOQEntity) l.getItemAtPosition(position);
        Fragment fragment = new BOQCreateFragment();
        Bundle bundle = new Bundle();
        bundle.putString("win_code", winCode);
        bundle.putString("boqItemNumber", boqEntity.getBoqItemNumber());
        bundle.putString("nextApproverEmpId", boqEntity.getNextApproverEmployeeId());
        bundle.putBoolean("isFromApprovalList", true);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }


}
