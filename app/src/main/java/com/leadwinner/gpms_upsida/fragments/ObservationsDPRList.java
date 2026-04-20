package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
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
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.LinearLayout;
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
import com.leadwinner.gpms_upsida.adapters.DPRObservationListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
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

public class ObservationsDPRList extends ListFragment implements TextWatcher, TextView.OnEditorActionListener,
        AbsListView.OnScrollListener  {

    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private Context context;
    private List<DPRStatusListEntity> dprStatusListEntity;
    private DPRObservationListAdapter adapter;
    private Bundle bundle;
    private String status;
    private String dprRecordId;
    private String winCode;
    private int pageSize = 99999;
    private int offset = 1;
    String stage;
    private String mainCategory, scheme, budgetHead, wards, workStatus;
    private long strStartDate, strEndDate;
    private String sender;
    private String receiver;
    ListView list;
    private int itemShown = 0;
    private boolean userScrolled = false, isLastPage = false;
    private int count;
    private int totalRecords = -1;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.dpr_list, container, false);
        context = getActivity();
        bundle = getArguments();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        list = (ListView) rootView.findViewById(android.R.id.list);
        winCode = getArguments().getString("win_code", null);
        status = getArguments().getString("dpr_boq_status_list", null);
        workName_tv.setVisibility(View.GONE);
        stage = getArguments().getString("stage");
        mainCategory = getArguments().getString("mainCategory");
        scheme = getArguments().getString("scheme");
        budgetHead = getArguments().getString("budgetHead");
        wards = getArguments().getString("wards");
        workStatus = getArguments().getString("workStatus");
        strStartDate = getArguments().getLong("strStartDate");
        strEndDate = getArguments().getLong("strEndDate");
        sender=getArguments().getString("employeeNameSender");
        receiver=getArguments().getString("employeeNameReciever");
        getDPRList();
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.dpr));
        list.setOnScrollListener(this);
        return rootView;
    }

    private void getDPRList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            dprList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void dprList() {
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
                    Type listType = new TypeToken<List<DPRStatusListEntity>>() {
                    }.getType();

                    List<DPRStatusListEntity> dprList = new Gson().fromJson(yourJson, listType);

                    dprStatusListEntity = dprList;
                    Log.w("Http", "" + yourJson.toString());
                    totalRecords = Integer.parseInt(String.valueOf(object.get("totalRecords")));
                    if (dprStatusListEntity != null && dprStatusListEntity.size() > 0) {
                        Log.w("dprStatusListEntity", dprStatusListEntity.toString());
                        adapter = new DPRObservationListAdapter(context, dprStatusListEntity, msg_tv, status,
                                winCode, getArguments().getString("work_name", null));
                        setListAdapter(adapter);
                        search_et.setVisibility(View.GONE);
                    } else {
                        setListAdapter(null);
                        msg_tv.setVisibility(View.VISIBLE);
                    }
                    count = dprStatusListEntity.size();
                    if (offset > 2) {
                        list.setSelectionFromTop(count - 5, 0);
                    }
                    if (dprStatusListEntity.size() == totalRecords) {
                        isLastPage = true;
                        userScrolled = false;
                    } else {
                        userScrolled = true;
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
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

        int lastInScreen = firstVisibleItem + visibleItemCount;
        //Log.w("Http: ", ""+userScrolled);
        //Log.w("Http: ", "lastInScreen "+lastInScreen);
        //Log.w("Http: ", "totalItemCount "+totalItemCount);
        //Log.w("Http: ", "count "+count);
        //Log.w("Http: ", "totalRecords "+totalRecords);
        if (userScrolled && lastInScreen == totalItemCount &&
                count != totalRecords && totalItemCount != totalRecords) {
            //Log.w("lastInScreen",lastInScreen+"");
            //Log.w("totalItemCount",totalItemCount+"");
            userScrolled = false;

            dprList();
        }

        if (lastInScreen != itemShown) {
            final Toast toast = Toast.makeText(
                    context,
                    String.valueOf(lastInScreen - 1) + " of " + String.valueOf(totalRecords),
                    Toast.LENGTH_LONG);
            toast.show();

            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    toast.cancel();
                }
            }, 800);
            itemShown = lastInScreen;
        }
    }


    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        dprRecordId = ((DPRStatusListEntity) l.getItemAtPosition(position)).getDprReferenceNumber();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {


            Fragment fragment = null;

            fragment = new DPRAllBoqViewFragment();
            if (((DPRStatusListEntity) l.getItemAtPosition(position)).getReadStatus() == DBUtils.INBOX_UNREAD) {
                Utils.changeReadStatusData(context, dprRecordId, Utils.ReadStatusType.CONTRACTOR_DPR);
            }

            bundle.putString("winCode", ((DPRStatusListEntity) l.getItemAtPosition(position)).getWinCode());
            bundle.putString("id", ((DPRStatusListEntity) l.getItemAtPosition(position)).getId());
            bundle.putDouble("estimationAmount", ((DPRStatusListEntity) l.getItemAtPosition(position)).getEstimatedAmount());
            bundle.putString("workName", ((DPRStatusListEntity) l.getItemAtPosition(position)).getWorkName());
            bundle.putString("status", ((DPRStatusListEntity) l.getItemAtPosition(position)).getStatus());
            // bundle.putString("phoneNumber", loginDetails.getMobileNumber());
            bundle.putString("nextApprover", ((DPRStatusListEntity) l.getItemAtPosition(position)).getCurrentApproverId());
            bundle.putString("ulbId", ((DPRStatusListEntity) l.getItemAtPosition(position)).getUlbId());
            bundle.putString("ulbName", ((DPRStatusListEntity) l.getItemAtPosition(position)).getUlbName());
            bundle.putString("ulbGradeId", ((DPRStatusListEntity) l.getItemAtPosition(position)).getUlbGradeId());
            bundle.putString("specialType", ((DPRStatusListEntity) l.getItemAtPosition(position)).getSpecialType());
            bundle.putString("delayReasons", ((DPRStatusListEntity) l.getItemAtPosition(position)).getDelayReasons());
            bundle.putString("delayReasonsId", ((DPRStatusListEntity) l.getItemAtPosition(position)).getDelayReasonsId());
            bundle.putString("dprReferenceNumber", ((DPRStatusListEntity) l.getItemAtPosition(position)).getDprReferenceNumber());
            bundle.putString("sender", ((DPRStatusListEntity) l.getItemAtPosition(position)).getSender());
            if (fragment != null) {
                fragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
                fragmentTransaction.replace(R.id.container, fragment);
                fragmentTransaction.addToBackStack(fragment.getClass().getName());
                fragmentTransaction.commit();
            }
        }
    }

}
