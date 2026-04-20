package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.TechEvaContractosWorkListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TechEvaContractosWorkListFragment extends Fragment {

    private View rootView;
    private Context context;
    private ProgressBar progressBar;
    private TextView msg_tv;
    private EditText search_et;
    List<ProcurementListEntity> list = new ArrayList<>();
    TechEvaContractosWorkListAdapter adapter;
    ListView listView;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        context = getContext();
        rootView = inflater.inflate(R.layout.general_list, null);

        initializeData();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getContractorList();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }


        return rootView;
    }

    private void getContractorList() {

        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);

        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.getTechEvaContractorWorkList(mobileRequestEntity).enqueue(new Callback<List<ProcurementListEntity>>() {
            @Override
            public void onResponse(Call<List<ProcurementListEntity>> call, Response<List<ProcurementListEntity>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    list = response.body();
                    try {
                        if (list != null && list.size() != 0) {
                                adapter = new TechEvaContractosWorkListAdapter(getActivity(), list, msg_tv);
                            listView.setAdapter(adapter);
                            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                            search_et.setVisibility(View.GONE);

                        } else {
                            msg_tv.setVisibility(View.VISIBLE);
                            msg_tv.setText(getString(R.string.no_data_found));
                        }

                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                }
            }

            @Override
            public void onFailure(Call<List<ProcurementListEntity>> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });

    }

    private void initializeData() {
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        listView = (ListView) rootView.findViewById(android.R.id.list);
    }


}
