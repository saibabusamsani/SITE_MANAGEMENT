package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.WorksListSuperAdminAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 21/12/2017.
 */
public class WorksListSuperAdminFragment extends ListFragment {
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private FloatingActionButton filter_fab;
    private Context context;
    private List<WorkEntity> worksList;
    private WorksListSuperAdminAdapter adapter;
    private ListView list;
    private LoginResponseEntity loginDetails;
    private View rootView;
    private String ulbName, mainCategory = "", wardName, wardCode;
    private Bundle bundle;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        //   if (rootView == null) {
        View rootView = inflater.inflate(R.layout.general_list_no_divider, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
        list = (ListView) rootView.findViewById(android.R.id.list);
        TextView close_search_tv = (TextView) rootView.findViewById(R.id.close_search_tv);
        LinearLayout ll_close_search = (LinearLayout) rootView.findViewById(R.id.ll_close_search);
        ImageView iv_search = (ImageView) rootView.findViewById(R.id.iv_search);
        TextView iv_close_search = (TextView) rootView.findViewById(R.id.iv_close_search);

        close_search_tv.setVisibility(View.GONE);
        ll_close_search.setVisibility(View.GONE);
        iv_search.setVisibility(View.GONE);
        iv_close_search.setVisibility(View.GONE);
        bundle = getArguments();
        ulbName = bundle.getString("ulbName");
        mainCategory = bundle.getString("mainCategory");
        wardName = bundle.getString("wardName");
        wardCode = bundle.getString("wardCode");
        context = getActivity();
        loginDetails = Utils.getLoginDetails(context);
        worksList = new ArrayList<>();
        getWorksList();

        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));
        //   }
        return rootView;
    }


    private void getWorksList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getWorkListData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getWorkListData() {
        APIService apiService = ApiUtils.getAPIService();

        final AdminMobileReqEntity adminMobReqEntity = Utils.setAdminMobReqEntity(context, "");
       // adminMobReqEntity.setWard(wardName);
        adminMobReqEntity.setAreaId(Integer.parseInt(wardCode));
        adminMobReqEntity.setMainCategory(mainCategory);
        adminMobReqEntity.setWardCode(wardCode);
        progressBar.setVisibility(View.VISIBLE);
        apiService.getSuperAdminWorkList(adminMobReqEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
             //   Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    JsonArray worksJsonArray = response.body().getAsJsonArray();
                    worksList = new Gson().fromJson(worksJsonArray, new TypeToken<List<WorkEntity>>() {
                    }.getType());
                    adapter = new WorksListSuperAdminAdapter(getActivity(), worksList);
                    setListAdapter(adapter);
                    Utils.showListItemsDetails(context, list);
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(getContext(), getContext().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
                progressBar.setVisibility(View.GONE);

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
               // Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);

            }
        });
    }


}
