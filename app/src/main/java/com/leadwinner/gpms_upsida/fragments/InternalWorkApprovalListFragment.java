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
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ToBeListAdapter;
import com.leadwinner.gpms_upsida.dao.FunctionariesDAO;
import com.leadwinner.gpms_upsida.dao.entity.AdminSanctionListEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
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

/**
 * Created by Administrator on 9/18/2017.
 */

public class InternalWorkApprovalListFragment extends ListFragment implements View.OnClickListener,
        Utils.FilterDialogListener {
    View rootView;
    private TextView msg_tv;
    private HttpHelper netHelper;
    private ProgressDialog dialog;
    private Context context;
    private List<AdminSanctionListEntity> adminSanctionList;
    private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity;
    private double estAmount;
    private FloatingActionButton filter_fab;
    private String senderSearchValue = null;
    private String receiverSearchValue = null;
    private String statusSearchValue = null;
    private ToBeListAdapter adapter;
    private EditText search_et;
    private ImageView imageClear;
    private LinearLayout layout;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.to_be_checked_list, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        filter_fab = rootView.findViewById(R.id.filter_fab);
        imageClear = rootView.findViewById(R.id.imageClear);
        layout = rootView.findViewById(R.id.linear);
        filter_fab.setOnClickListener(this);

        context = getActivity();
        getAdminSanctionListData();
        search_et = rootView.findViewById(R.id.search_et);
        search_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (adapter != null) adapter.search(editable.toString());
                SearchUtil.searchingList(search_et, imageClear);
            }
        });
        SearchUtil.clearImageButton(search_et, imageClear);
        ((MainActivity) context).setToolbarTitle("" + SPHelper.getSP(context, "udAsnLabel"));
        return rootView;
    }

    /*
    * Getting List of works for admin Sanctions from server
    * */
    private void getAdminSanctionListData()
    {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            sendRequestForIPWList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    public void sendRequestForIPWList() {
        /*
         *we are passing parameter 1, so that from server we get only Checked list.
         * */
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setStatusType(1);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));

        APIService apiService = ApiUtils.getAPIService();
        apiService.getIWAListData(mobileRequestEntity).enqueue(new Callback<List<AdminSanctionListEntity>>() {
            @Override
            public void onResponse(Call<List<AdminSanctionListEntity>> call, Response<List<AdminSanctionListEntity>> response) {
                Log.w("Http", "" + response.toString());
                ((MainActivity) context).cliearFilterData();

                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    adminSanctionList = response.body();
                    if (adminSanctionList != null && adminSanctionList.size() > 0) {
                        adapter = new ToBeListAdapter(getContext(), adminSanctionList, Utils.ApprovalStages.UDASN.name(), msg_tv);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                        filter_fab.show();
                        search_et.setVisibility(View.VISIBLE);

                        msg_tv.setVisibility(View.GONE);
                        layout.setVisibility(View.VISIBLE);


                    } else {
                        setListAdapter(null);
                        search_et.setVisibility(View.GONE);
//                        filter_fab.hide();
                        msg_tv.setVisibility(View.VISIBLE);
                        layout.setVisibility(View.GONE);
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
            public void onFailure(Call<List<AdminSanctionListEntity>> call, Throwable t) {
                /*Log.w("Http", "" + t.toString());
                dialog.dismiss();*/
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        estAmount = ((AdminSanctionListEntity) l.getItemAtPosition(position)).getEstimatedAmount();
        try {
            boolean ii = Utils.getPermission2(context, Utils.PERMISSION_MOB_UDASN_VIEW);
            Log.e("getPermission12", ii + "");
            if (ii) {
                if (((AdminSanctionListEntity) l.getItemAtPosition(position)).getCurrentStatus() != null) {
                    Fragment fragment;
                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    Bundle bundle = new Bundle();

                    fragment = new InternalWorkAprrovalViewFragment();

                    bundle.putString("winCode", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getWinCode());
                    bundle.putString("fileNumber", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getFileNumber());
                    bundle.putString("nextApproverEmployeeId", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getNextApproverEmployeeId());
                    bundle.putString("nextApproverDesignation", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getNextApproverDesignation());
                    bundle.putString("nextApproverName", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getNextApproverName());
                    bundle.putBoolean("isFromList", true);
                    bundle.putDouble("estimateAmt", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getEstimatedAmount());
                    bundle.putString("work_name", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getWorkName());
                    bundle.putBoolean("isPreliminaryEstimate", ((AdminSanctionListEntity) l.getItemAtPosition(position)).isPreliminaryEstimate());
                    bundle.putString("status", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getCurrentStatus());
                    bundle.putString("uldId", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getUlbId());
                    bundle.putString("id", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getId());

                    fragment.setArguments(bundle);
                    FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
                    fragmentTransaction.replace(R.id.container, fragment);
                    fragmentTransaction.addToBackStack(fragment.getClass().getName());
                    fragmentTransaction.commit();
                }
            } else {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.filter_fab) {
            EmployeeDetailsUtils.getEmployeesForFilter(context, Utils.MODULES.UDASN.name(), false);
            AlertFilterDailogUtils.setOnFilterDialogListener(this);
        }
    }

    public List<DropdownDataEntity> prepareDataForFilters() {
        List<DropdownDataEntity> dropdownDataEntities = new ArrayList<>();
        for (FunctionariesEntity functionariesEntity : FunctionariesDAO.getAllFunctionaries(context)) {
            DropdownDataEntity dropdownDataEntity = new DropdownDataEntity();
            dropdownDataEntity.setCode(functionariesEntity.getId());
            dropdownDataEntity.setName(functionariesEntity.getEmployeeName());
            dropdownDataEntities.add(dropdownDataEntity);

        }
        return dropdownDataEntities;
    }

    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {
        Log.e("onFinishedFilter123", ((MainActivity) context).getSender() + "  " +
                ((MainActivity) context).getReceiver() + "  -" +
                ((MainActivity) context).getStatus());
        try {
            senderSearchValue = ((MainActivity) context).getSender();
            receiverSearchValue = ((MainActivity) context).getReceiver();
            statusSearchValue = ((MainActivity) context).getStatus();
            sendRequestForIPWList();
        } catch (Exception e) {

        }

    }

    @Override
    public void onStart() {
        super.onStart();
        AnalitcsUtils.addAnalyticsButtn(context, Utils.WORK_STAGES.ADMIN_SANCTIONS.name());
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
