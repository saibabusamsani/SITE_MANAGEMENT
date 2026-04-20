package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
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
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.QCInspectionListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionListEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.lang.reflect.Type;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 7/06/2018.
 */

public class ObservationsQCInspectionList extends ListFragment implements TextView.OnEditorActionListener, TextWatcher {

    String stage;
    private Context context;
    private TextView msg_tv;
    private List<QCInspectionListEntity> qcInspectionEntity;
    private ProgressDialog dialog;
    private QCInspectionListAdapter adapter;
    private Bundle bundle;
    private EditText search_et;
    private String qcInspectionid;
    private boolean isActiveWork;
    private String winCode, workName;
    private final int pageSize = 99999;
    private int offset = 0;
    private String mainCategory, scheme, budgetHead, wards, workStatus;
    private long strStartDate, strEndDate;
    private String sender;
    private String receiver;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        search_et = rootView.findViewById(R.id.search_et);
        TextView workName_tv = rootView.findViewById(R.id.work_name_tv);
        TextView winCode_tv = rootView.findViewById(R.id.win_code_tv);
        msg_tv = rootView.findViewById(R.id.msg_tv);

        bundle = getArguments();
        if (getArguments() != null) {
            workName = getArguments().getString("work_name", null);
            winCode = getArguments().getString("win_code", null);
            getActivity().setTitle(getString(R.string.qc_inspection));// to display from work details
            stage = getArguments().getString("stage");
            mainCategory = getArguments().getString("mainCategory");
            scheme = getArguments().getString("scheme");
            budgetHead = getArguments().getString("budgetHead");
            wards = getArguments().getString("wards");
            workStatus = getArguments().getString("workStatus");
            strStartDate = getArguments().getLong("strStartDate");
            strEndDate = getArguments().getLong("strEndDate");
            sender = getArguments().getString("employeeNameSender");
            receiver = getArguments().getString("employeeNameReciever");
        } else {
            winCode = ((ConsolidationTabParent) getParentFragment()).getWinCode();
            workName = ((ConsolidationTabParent) getParentFragment()).getWorkName();
        }
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.qc_inspection));
        workName_tv.setVisibility(View.GONE);
        winCode_tv.setVisibility(View.GONE);

        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.qc_inspection));
        getQcInspectionList();
        setHasOptionsMenu(true);
        search_et.addTextChangedListener(this);
        search_et.setOnEditorActionListener(this);
        return rootView;

    }


    private void getQcInspectionList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getQCInspectionListOnline();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
    }

    private void getQCInspectionListOnline() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(), "");
        APIService apiService = ApiUtils.getAPIService();
        if (strStartDate != 0 || strEndDate != 0) {
            mobileRequestEntity.setToDate(strEndDate);
            mobileRequestEntity.setFromDate(strStartDate);
        } else {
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
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getFilteredWorkList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    JsonObject object = response.body().getAsJsonObject();
                    /*JsonArray arry = new Gson().fromJson(object.get("results"), new TypeToken<JsonArray>() {
                    }.getType());*/
                    JsonElement yourJson = object.get("results");
                    Type listType = new TypeToken<List<QCInspectionListEntity>>() {
                    }.getType();

                    qcInspectionEntity = new Gson().fromJson(yourJson, listType);
                    Log.w("Http", "" + yourJson.toString());
                    offset = Integer.parseInt(String.valueOf(object.get("offset")));
                    if (qcInspectionEntity != null) {

                        try {
                            if (qcInspectionEntity != null && !qcInspectionEntity.isEmpty()) {
                                adapter = new QCInspectionListAdapter(getActivity(), qcInspectionEntity, msg_tv);
                                setListAdapter(adapter);
                                search_et.setVisibility(View.GONE);
                            } else {
                                msg_tv.setVisibility(View.VISIBLE);
                            }
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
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
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });

    }


    @Override
    public boolean onEditorAction(TextView textView, int actionId, KeyEvent keyEvent) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void afterTextChanged(Editable editable) {
        if (adapter != null) {
            adapter.search(editable.toString());
        }
    }


    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        QCInspectionListEntity entity = (QCInspectionListEntity) l.getItemAtPosition(position);

        qcInspectionid = entity.getReferenceNumber();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            if (entity.getReadStatus() == DBUtils.INBOX_UNREAD) {
                Utils.changeReadStatusData(context, qcInspectionid, Utils.ReadStatusType.QC);
            }
            Fragment fragment = new QCInspectionViewFragment();
            Bundle bundle1 = new Bundle();
            bundle1.putString("qcReferenceNumber", entity.getReferenceNumber());
            bundle1.putString("work_name", entity.getName());
            bundle1.putString("win_code", entity.getWinCode());
            fragment.setArguments(bundle1);
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack(fragment.getClass().getName());
            fragment.setArguments(bundle1);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }

    }


}
