package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.InPrincipleWAListAdapter;
import com.leadwinner.gpms_upsida.dao.IPWADAO;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.IpwaListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertFilterDailogUtils;
import com.leadwinner.gpms_upsida.models.AnalitcsUtils;
import com.leadwinner.gpms_upsida.models.EmployeeDetailsUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

 // Created by Administrator on 9/18/2017.

public class InPrincipleWorkApprovalSanctionListFragment extends ListFragment implements
        TextWatcher, Utils.FilterDialogListener, View.OnClickListener {
    APIService apiService;
    InPrincipleWAListAdapter adapter;
    View view;
    private HttpHelper netHelper;
    private ProgressDialog progressDialog;
    private Context context;
    private List<IpwaListEntity> inPrincipleWorkApprovalSanctionList;
    private TextView msg_tv;
    private double estAmount;
    private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity;
    private EditText search_et;
    private String senderSearchValue = null;
    private String receiverSearchValue = null;
    private String statusSearchValue = null;
    private String ulbCode = null;
    private String searchValue = null;
    private Integer clientCode = null;
    private LinearLayout layout;
    private ImageView searchClear;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.to_be_checked_list, container, false);
        context = getActivity();
        msg_tv = (TextView) view.findViewById(R.id.msg_tv);
        search_et = view.findViewById(R.id.search_et);
        layout = view.findViewById(R.id.linear);
        searchClear = view.findViewById(R.id.imageClear);
        FloatingActionButton filter_fab = (FloatingActionButton) view.findViewById(R.id.filter_fab);
        filter_fab.setOnClickListener(this);
        filter_fab.show();

        netHelper = new HttpHelper(context);
        inPrincipleWorkApprovalSanctionList = new ArrayList<>();
        search_et.addTextChangedListener(this);

        apiService = ApiUtils.getAPIService();
        getInPrincipleWASanction();
        ((MainActivity) context).setToolbarTitle("" + SPHelper.getSP(context, "inPrincipalWorkApprovalLabel"));
        SearchUtil.clearImageButton(search_et, searchClear);
        return view;
    }

    private void getInPrincipleWASanction() {

        netHelper = new HttpHelper(context);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

            getInPrincipleWorkApprovalSanctionList();
        } else {

            inPrincipleWorkApprovalSanctionList = IPWADAO.loadIPWAList(context, Utils.getLoginDetails(context).getEmployeeDesignationId());
            if (inPrincipleWorkApprovalSanctionList != null && inPrincipleWorkApprovalSanctionList.size() > 0) {

                adapter = new InPrincipleWAListAdapter(getContext(), inPrincipleWorkApprovalSanctionList);
                setListAdapter(adapter);
                Utils.showListItemsDetails(context, (ListView) view.findViewById(android.R.id.list));
                layout.setVisibility(View.VISIBLE);

            } else {
                msg_tv.setVisibility(View.VISIBLE);
                layout.setVisibility(View.GONE);
                setListAdapter(null);
            }
        }

    }

    @Override
    public void onStart() {
        super.onStart();
        AnalitcsUtils.addAnalyticsButtn(context, Utils.WORK_STAGES.INPRINCIPLE.name());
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

    private void getInPrincipleWorkApprovalSanctionList() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(4));

        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getIPWAData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", mobileRequestEntity.toString() + "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    ((MainActivity) context).cliearFilterData();
                    inPrincipleWorkApprovalSanctionList = new Gson().fromJson(response.body().getAsJsonArray(), new TypeToken<List<IpwaListEntity>>() {
                    }.getType());
                    if (inPrincipleWorkApprovalSanctionList != null && inPrincipleWorkApprovalSanctionList.size() > 0) {

                        adapter = new InPrincipleWAListAdapter(getContext(), inPrincipleWorkApprovalSanctionList);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) view.findViewById(android.R.id.list));
                        search_et.setVisibility(View.VISIBLE);
                        msg_tv.setVisibility(View.GONE);
                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                        search_et.setVisibility(View.GONE);
                        setListAdapter(null);
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });
    }



    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        //  ToBeCheckedEntity details = toBeCheckedEntities.get(position);

        if (Utils.getPermission2(context, Utils.PERMISSION_MOB_IPWA_VIEW)) {

            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

            estAmount = ((IpwaListEntity) l.getItemAtPosition(position)).getEstimatedAmount();
            Bundle bundle = new Bundle();
            bundle.putString("winCode", ((IpwaListEntity) l.getItemAtPosition(position)).getWinCode());
            bundle.putString("workName", ((IpwaListEntity) l.getItemAtPosition(position)).getWorkName());
            bundle.putString("ipwaNumber", "123");
            bundle.putString("ipwaName", ((IpwaListEntity) l.getItemAtPosition(position)).getInPrincipleWorkApprovalName());
            bundle.putLong("ipwaDate", ((IpwaListEntity) l.getItemAtPosition(position)).getInPrincipleWorkApprovalDate());
            bundle.putString("resolutionDate", ((IpwaListEntity) l.getItemAtPosition(position)).getResolutionDate());
            bundle.putString("currentStatus", ((IpwaListEntity) l.getItemAtPosition(position)).getCurrentStatus());
            bundle.putString("nextApproverEmployeeId", ((IpwaListEntity) l.getItemAtPosition(position)).getNextApproverEmployeeId());
            bundle.putBoolean("isInPrincipleWorkApproved", ((IpwaListEntity) l.getItemAtPosition(position)).isInPrincipleWorkApproved());
            Fragment fragment = new InPrincipleWorkApprovalSanctionListViewFragment();
            FragmentTransaction transaction = getFragmentManager().beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();

        } else {
            Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
        }
    }

     // Getting status user has authority to approve work or not


    private void getAuthorityStatus(ListView l, View v, int position, long id) {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            // sendRequestForAuthorityStatus(l, v, position, id);
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void afterTextChanged(Editable editable) {
        if (adapter != null) adapter.search(editable.toString());
        SearchUtil.searchingList(search_et,searchClear);
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.filter_fab) {
            EmployeeDetailsUtils.getEmployeesForFilter(context, Utils.MODULES.IPWA.name(), false);
            AlertFilterDailogUtils.setOnFilterDialogListener(this);
        }
    }

    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {

        try {
            senderSearchValue = ((MainActivity) context).getSender();
            receiverSearchValue = ((MainActivity) context).getReceiver();
            statusSearchValue = ((MainActivity) context).getStatus();
            clientCode = ((MainActivity) context).getClientCode();
            searchValue = ((MainActivity) context).getSearchValue();
            ulbCode = ((MainActivity) context).getUlbCode();

            getInPrincipleWASanction();
        } catch (Exception e) {

        }
        Log.e("onFinishedFilter123", "senderSearchValue-" + senderSearchValue + "\n" + "receiverSearchValue-" + receiverSearchValue + "  \n" + "statusSearchValue-" + statusSearchValue + "" + "clientCode-" + clientCode + "  \n" + "searchValue-" + searchValue + "\n" + "ulbCode-" + ulbCode);

    }
}
