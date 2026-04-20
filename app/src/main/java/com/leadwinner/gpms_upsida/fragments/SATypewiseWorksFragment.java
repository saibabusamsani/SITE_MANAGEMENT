package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.leadwinner.gpms_upsida.adapters.SATypewiseWorksAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.TypewiseWorkDetails;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Chandana Dara on 1/24/2017.
 */
public class SATypewiseWorksFragment extends ListFragment {

    private View rootView;
    private TextView msg_tv;
    private ProgressBar progressBar;
    private List<TypewiseWorkDetails> typewiseWorksList;
    private int index;
    private String typeId;
    private Context context;
    private String ulb_id,percentage;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.type_wise_works_frag, null);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        TextView title_tv = (TextView) rootView.findViewById(R.id.header_tv);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        index = getArguments().getInt("index");
        percentage=getArguments().getString("percentage");
        context = getContext();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

        title_tv.setText(""+percentage);

        getTypewiseWorksList();
        return rootView;
    }

    private void getTypewiseWorksList() {
        Log.w("FragEst", "inside getTypewiseWorksList");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            /*GetTypewiseWorks getTypewiseWorksListTask = new GetTypewiseWorks();
            getTypewiseWorksListTask.execute();*/
            getTypeWiseWorkListData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getTypeWiseWorkListData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(),"");
        mobileRequestEntity.setType(index);
        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);
        Log.w("Http", "" + mobileRequestEntity.toString());
        apiService.getSATypeWiseWork(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    JsonArray jsonArray;
                    if (response.body() != null) {
                        jsonArray = response.body().getAsJsonArray();
                       try{
                           typewiseWorksList = new Gson().fromJson(jsonArray.get(0).getAsJsonArray(),new TypeToken<List<TypewiseWorkDetails>>(){}.getType());
                       }catch (Exception e){
                           Log.e(Utils.EXCEPTION,e.toString());
                       }
                    }
                    if (typewiseWorksList == null || typewiseWorksList.size() == 0) {
                        msg_tv.setVisibility(View.VISIBLE);
                    } else {
                        msg_tv.setVisibility(View.GONE);
                        SATypewiseWorksAdapter adapter = new SATypewiseWorksAdapter(context, typewiseWorksList);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }  else {
                    Toast.makeText(getContext(), getContext().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(getContext(), progressBar, t.toString());
            }
        });
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        TypewiseWorkDetails details = typewiseWorksList.get(position);
        Bundle bundle = new Bundle();
        bundle.putString("win_code", details.getWinCode());
        bundle.putString("work_name", details.getWorkName());

        Fragment fragment = new FragmentAnalyticsTabParent();
        FragmentTransaction transaction = getFragmentManager().beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }
}
