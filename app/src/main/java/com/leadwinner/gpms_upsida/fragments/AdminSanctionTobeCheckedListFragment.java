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
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ToBeListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminSanctionListEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertFilterDailogUtils;
import com.leadwinner.gpms_upsida.models.EmployeeDetailsUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Administrator on 9/18/2017.
 */

public class AdminSanctionTobeCheckedListFragment extends ListFragment implements Utils.FilterDialogListener, View.OnClickListener {

    ToBeListAdapter adapter;
    View rootView;
    private TextView msgTv;
    private EditText searchEt;
    private ProgressDialog dialog;
    private Context context;
    private List<AdminSanctionListEntity> adminSanctionList;
    private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity;
    private double estAmount;
    private ImageView imageClear;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        //if (rootView == null) {
        rootView = inflater.inflate(R.layout.to_be_checked_list, container, false);
        msgTv =  rootView.findViewById(R.id.msg_tv);
        imageClear = rootView.findViewById(R.id.imageClear);
        FloatingActionButton filter_fab = rootView.findViewById(R.id.filter_fab);
        filter_fab.setOnClickListener(this);
        filter_fab.show();
        searchEt = rootView.findViewById(R.id.search_et);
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
                SearchUtil.searchingList(searchEt, imageClear);

            }
        });
        imageClear.setOnClickListener(view -> {

            searchEt.getText().clear();
            imageClear.setVisibility(View.GONE);
        });
        context = getActivity();
        getAdminSanctionListData();
        //  }
        return rootView;
    }

    /*
     * Getting List of works for admin Sanctions from server
     * */
    private void getAdminSanctionListData() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(Objects.requireNonNull(getActivity()))) {
            sendRequestForAsnList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    public void sendRequestForAsnList() {
        /*
         *we are passing parameter 1, so that from server we get only Checked list.
         * */
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setStatusType(1);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));

        APIService apiService = ApiUtils.getAPIService();
        apiService.getAsnList(mobileRequestEntity).enqueue(new Callback<List<AdminSanctionListEntity>>() {
            @Override
            public void onResponse(Call<List<AdminSanctionListEntity>> call, Response<List<AdminSanctionListEntity>> response) {
                adminSanctionList = response.body();
            }

            @Override
            public void onFailure(Call<List<AdminSanctionListEntity>> call, Throwable t) {

            }
        });


        apiService.getAsnList(mobileRequestEntity).enqueue(new Callback<List<AdminSanctionListEntity>>() {
            @Override
            public void onResponse(Call<List<AdminSanctionListEntity>> call, Response<List<AdminSanctionListEntity>> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    ((MainActivity) context).cliearFilterData();

                    adminSanctionList = response.body();
                    if (adminSanctionList != null && adminSanctionList.size() > 0) {
                        adapter = new ToBeListAdapter(getContext(), adminSanctionList, Utils.ApprovalStages.ASN.name(), msgTv);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, rootView.findViewById(android.R.id.list));
                        searchEt.setVisibility(View.VISIBLE);
                        msgTv.setVisibility(View.GONE);


                    } else {
                        setListAdapter(null);
                        searchEt.setVisibility(View.GONE);
                        msgTv.setVisibility(View.VISIBLE);
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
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
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    /*
    * if current user was commissioner or  Additional commissioner it will navigate to CommissionerToBeCheckedApprovalViewFragment().
    * if Current user was engineer then it will navigate to AdminSanctionToBeCheckedViewFragment
    * */

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        estAmount = ((AdminSanctionListEntity) l.getItemAtPosition(position)).getEstimatedAmount();
        getAuthorityStatus(l,position);

    }

    private void getAuthorityStatus(ListView l, int position) {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(Objects.requireNonNull(getActivity()))) {
            sendRequestForAuthorityStatus(l, position);
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }
    public void sendRequestForAuthorityStatus(final ListView l, final int position) {
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(((AdminSanctionListEntity) l.getItemAtPosition(position)).getWinCode());
        mobileRequestEntity.setEsimatedAmount(estAmount);
        mobileRequestEntity.setType(1);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getAuthorityStatus(mobileRequestEntity).enqueue(new Callback<AuthorityStatusWithWorkFlowEntity>() {
            @Override
            public void onResponse(Call<AuthorityStatusWithWorkFlowEntity> call, Response<AuthorityStatusWithWorkFlowEntity> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    authorityStatusWithWorkFlowEntity = response.body();
                    if (authorityStatusWithWorkFlowEntity!= null) {

                        try {
                            boolean ii = Utils.getPermission2(context, Utils.PERMISSION_MOB_ASN_VIEW);
                            Log.e("getPermission12", ii + "");
                                if (ii) {

                                    Fragment fragment;
                                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                                    Bundle bundle = new Bundle();
                                    fragment = new IWAFragment();

                                    if (authorityStatusWithWorkFlowEntity.isApprovalStatus() ) {
                                        bundle.putBoolean("isAdminSanctionedWork",((AdminSanctionListEntity) l.getItemAtPosition(position)).isAdminSanctionedWork());
                                    }
                                        bundle.putString("winCode", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getWinCode());
                                        bundle.putString("fileNumber", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getFileNumber());
                                        bundle.putString("id", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getId());
                                        bundle.putDouble("estimationAmount", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getEstimatedAmount());
                                        bundle.putString("workName", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getWorkName());
                                        bundle.putString("status", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getCurrentStatus());
                                        bundle.putString("phoneNumber", loginDetails.getMobileNumber());
                                        bundle.putString("currentEmployee", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getCurrentApproverId());
                                        bundle.putString("ulbId", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getUlbId());
                                        bundle.putString("ulbName", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getUlbName());
                                        bundle.putString("ulbGradeId", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getUlbGradeId());
                                        bundle.putString("specialType", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getSpecialType());
                                        bundle.putBoolean("authorityStatus", authorityStatusWithWorkFlowEntity.isApprovalStatus());
                                        bundle.putBoolean("isPreliminaryEstimate", ((AdminSanctionListEntity) l.getItemAtPosition(position)).isPreliminaryEstimate());
                                        bundle.putString("nextApproverEmployeId", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getNextApproverEmployeeId());

                                    fragment.setArguments(bundle);
                                    FragmentTransaction fragmentTransaction = Objects.requireNonNull(getActivity()).getSupportFragmentManager().beginTransaction();
                                    fragmentTransaction.replace(R.id.container, fragment);
                                    fragmentTransaction.addToBackStack(fragment.getClass().getName());
                                    fragmentTransaction.commit();
                            }else {
                                    Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
                                }
                            }catch (Exception e){
                                Log.e(Utils.EXCEPTION,e.toString());
                            }

                        }
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            msg = response.errorBody().string();
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        Utils.sessionExpired(context, "" + msg);
                    } else {
                        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<AuthorityStatusWithWorkFlowEntity> call, Throwable t) {
                    Utils.failureCase(context, dialog, t.toString());
                }
            });
        }
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.filter_fab) {
            EmployeeDetailsUtils.getEmployeesForFilter(context, Utils.MODULES.ASN.name(),false);
            AlertFilterDailogUtils.setOnFilterDialogListener(this);
        }
    }
    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {

        try {
            getAdminSanctionListData();
        }catch (Exception e){
            e.printStackTrace();

        }

    }

}
