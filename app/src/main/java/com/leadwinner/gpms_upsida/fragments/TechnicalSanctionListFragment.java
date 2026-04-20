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
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ToBeListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminSanctionListEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertFilterDailogUtils;
import com.leadwinner.gpms_upsida.models.AnalitcsUtils;
import com.leadwinner.gpms_upsida.models.EmployeeDetailsUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Administrator on 9/18/2017.
 */

public class TechnicalSanctionListFragment extends ListFragment implements Utils.FilterDialogListener, View.OnClickListener {
    APIService apiService;
    ToBeListAdapter adapter;
    EditText searchEt;

    private ProgressDialog progressDialog;
    private Context context;
    private List<AdminSanctionListEntity> technicalSanctionList;
    private TextView msgTv;
    private double estAmount;
    private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity;
    private ImageView searchClear;
    private LinearLayout layout;
    private View view;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.to_be_checked_list, container, false);
        context = getActivity();
        msgTv = view.findViewById(R.id.msg_tv);
        searchClear = view.findViewById(R.id.imageClear);
        layout = view.findViewById(R.id.linear);
        FloatingActionButton filter_fab = view.findViewById(R.id.filter_fab);
        filter_fab.setOnClickListener(this);
        filter_fab.show();

        technicalSanctionList = new ArrayList<>();
        apiService = ApiUtils.getAPIService();
        getTechnicalSanction();
        ((MainActivity) context).setToolbarTitle("" + SPHelper.getSP(context, "technicalSanctionLabel"));
        searchEt = view.findViewById(R.id.search_et);
        searchEt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (adapter != null) adapter.search(editable.toString());
                SearchUtil.searchingList(searchEt, searchClear);

            }
        });
        SearchUtil.clearImageButton(searchEt, searchClear);
        return view;
    }

    private void getTechnicalSanction() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            /*GetTechnicalSanctionList getTechnicalSanctionList = new GetTechnicalSanctionList();
            getTechnicalSanctionList.execute();*/
            getTechnicalSanctionList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getTechnicalSanctionList() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(4));
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getTechnicalSanctionListData(mobileRequestEntity).enqueue(new Callback<List<AdminSanctionListEntity>>() {
            @Override
            public void onResponse(Call<List<AdminSanctionListEntity>> call, Response<List<AdminSanctionListEntity>> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    ((MainActivity) context).cliearFilterData();

                    technicalSanctionList = response.body();
                    if (technicalSanctionList != null && technicalSanctionList.size() > 0) {

                        adapter = new ToBeListAdapter(getContext(), technicalSanctionList, Utils.ApprovalStages.TSN.name(), msgTv);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) view.findViewById(android.R.id.list));
                        msgTv.setVisibility(View.GONE);
                        layout.setVisibility(View.VISIBLE);

                    } else {
                        msgTv.setVisibility(View.VISIBLE);
                        layout.setVisibility(View.GONE);

                        setListAdapter(null);
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<AdminSanctionListEntity>> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });
    }


    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        /* ToBeCheckedEntity details = toBeCheckedEntities.get(position);*/
        estAmount = ((AdminSanctionListEntity) l.getItemAtPosition(position)).getEstimatedAmount();
        getAuthorityStatus(l, v, position, id);

    }

    /*
     * Getting status user has authority to approve work or not
     * */
    private void getAuthorityStatus(ListView l, View v, int position, long id) {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            sendRequestForAuthorityStatus(l, v, position, id);
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }


    public void sendRequestForAuthorityStatus(final ListView l, View v, final int position, long id) {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setEsimatedAmount(estAmount);
        mobileRequestEntity.setType(2);
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));

        APIService apiService = ApiUtils.getAPIService();
        apiService.getAuthorityStatus(mobileRequestEntity).enqueue(new Callback<AuthorityStatusWithWorkFlowEntity>() {
            @Override
            public void onResponse(Call<AuthorityStatusWithWorkFlowEntity> call, Response<AuthorityStatusWithWorkFlowEntity> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    authorityStatusWithWorkFlowEntity = response.body();
                    if (authorityStatusWithWorkFlowEntity != null) {


                        try {
                            boolean ii = Utils.getPermission2(context, Utils.PERMISSION_MOB_TSN_VIEW);
                            Log.e("getPermission12", ii + "");
                            if (ii) {
                                Bundle bundle = new Bundle();
                                bundle.putString("winCode", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getWinCode());
                                bundle.putString("fileNumber", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getFileNumber());

                                Fragment fragment = new TSNViewFragment();
                                FragmentTransaction transaction = requireFragmentManager().beginTransaction();
                                String backStackName = fragment.getClass().getName();
                                transaction.addToBackStack(backStackName);
                                fragment.setArguments(bundle);
                                transaction.replace(R.id.container, fragment);
                                transaction.commit();
                            } else {
                                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
                            }
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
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
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthorityStatusWithWorkFlowEntity> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.filter_fab) {
            EmployeeDetailsUtils.getEmployeesForFilter(context, Utils.MODULES.TSN.name(), false);
            AlertFilterDailogUtils.setOnFilterDialogListener(this);
        }
    }

    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {

        try {
            getTechnicalSanction();
        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    @Override
    public void onStart() {
        super.onStart();
        AnalitcsUtils.addAnalyticsButtn(context, Utils.WORK_STAGES.TECHNICAL_SANCTIONS.name());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) Objects.requireNonNull(getActivity())).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
