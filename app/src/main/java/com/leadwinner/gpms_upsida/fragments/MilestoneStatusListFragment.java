package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.StatusListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneStatusHistoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A placeholder fragment containing a simple view.
 */
public class MilestoneStatusListFragment extends ListFragment {
    private View rootView;
    private ProgressBar progressBar;
    private List<MilestoneStatusHistoryEntity> statusHistoryList;
    private HttpHelper netHepler;
    private String milestoneNumber, milestoneName;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);

        Context context = getActivity();
        ((MainActivity) context).setToolbarTitle(""+ SPHelper.getSP(context,"milestonesLabel"));
        netHepler = new HttpHelper(getActivity());
        milestoneNumber = getArguments().getString("milestone_number", null);
        milestoneName = getArguments().getString("milestone_name", null);
        getStatusList();
        return rootView;
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        Fragment fragment;
        MilestoneStatusHistoryEntity statusHistoryEntity = (MilestoneStatusHistoryEntity) l.getItemAtPosition(position);
        if (statusHistoryEntity.getMilestoneType() == Utils.MILESTONE_INITIATION) {
            fragment = new InitialInspectionViewFragment();
        } else {
            fragment = new StatusInfoFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("status", statusHistoryEntity);
        bundle.putString("milestone_name", milestoneName);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }

    private void getStatusList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            /*getStatusListTask = new GetStatusListTask();
            getStatusListTask.execute();*/
            getMilestoneList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getMilestoneList() {

        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(),milestoneNumber);
        progressBar.setVisibility(View.VISIBLE);

        APIService apiService = ApiUtils.getAPIService();
        apiService.getWorkInitView(mobileRequestEntity).enqueue(new Callback<List<MilestoneStatusHistoryEntity>>() {
            @Override
            public void onResponse(Call<List<MilestoneStatusHistoryEntity>> call, Response<List<MilestoneStatusHistoryEntity>> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                try {
                    if (response.code() == Utils.OK) {
                        statusHistoryList = response.body();
                        if (statusHistoryList != null && statusHistoryList.size() > 0) {
                            StatusListAdapter adapter = new StatusListAdapter(getActivity(), statusHistoryList);
                            setListAdapter(adapter);
                        } else {
                            Toast.makeText(getActivity(), getString(R.string.no_status_available), Toast.LENGTH_SHORT).show();
                            getActivity().getSupportFragmentManager().popBackStackImmediate();
                        }
                        Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));

                    }  else if(response.code()==Utils.UNAUTHORISED){
                        String msg = "Session expired";
                        try {
                            msg = response.errorBody().string().toString();
                        }catch (Exception e){
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        Utils.sessionExpired(getContext(),""+msg);
                    } else {
                        Toast.makeText(getActivity(), getActivity().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION,e.toString());
                }
            }

            @Override
            public void onFailure(Call<List<MilestoneStatusHistoryEntity>> call, Throwable t) {
                Utils.failureCase(getContext(),progressBar,t.toString());


            }
        });

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

}
