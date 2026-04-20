package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ArchiveWorksListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A placeholder fragment containing a simple view.
 */
public class ArchiveWorksListFragment extends ListFragment {
    private View rootView;
    private ProgressBar progressBar;
    private TextView msg_tv;
    private HttpHelper netHelper;
    private Context context;
    private String ulbId;
    private List<WorksListEntity> worksList;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list_no_divider, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);

        context = getActivity();
        netHelper = new HttpHelper(getActivity());
        ((MainActivity)context).setToolbarTitle(getResources().getString(R.string.archive_works));
        getWorksList();
        setHasOptionsMenu(true);
        return rootView;
    }

    private void getWorksList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
           getArchiveWorksList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getArchiveWorksList() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.getArchiveWorkList(mobileRequestEntity).enqueue(new Callback<List<WorksListEntity>>() {
            @Override
            public void onResponse(Call<List<WorksListEntity>> call, Response<List<WorksListEntity>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    worksList = response.body();
                    try {
                        if (worksList != null && !worksList.isEmpty()) {
                            ArchiveWorksListAdapter adapter = new ArchiveWorksListAdapter(context, worksList);
                            setListAdapter(adapter);
                            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                        } else {
                            msg_tv.setVisibility(View.VISIBLE);
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                }  else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }  else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<WorksListEntity>> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}
