package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.SanctionApprovalHistoryListItemAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ToBeCheckedHistoryListEntity;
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
 * Created by Srinivasv on 9/20/2017.
 */
public class SanctionApprovalHistoryListFragment extends DialogFragment {

    private Context context;
    private ListView listView;
    private HttpHelper netHelper;
    private List<ToBeCheckedHistoryListEntity> toBeCheckedHistoryList = null;
    private ProgressBar progressBar;
    private String detailedEstimatedId, winCode, workFlowType;
    private TextView close_tv;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, android.R.style.Theme_Dialog);
    }

    public static SanctionApprovalHistoryListFragment newInstance() {
        SanctionApprovalHistoryListFragment frag = new SanctionApprovalHistoryListFragment();
        Bundle args = new Bundle();
        args.putString("title", "Approval History");
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {


        netHelper = new HttpHelper(context);
        View rootView = inflater.inflate(R.layout.sanction_approval_history_list_view, container, false);
        context = getActivity();
        listView = (ListView) rootView.findViewById(android.R.id.list);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        close_tv=(TextView)rootView.findViewById(R.id.close_tv);
        close_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        detailedEstimatedId = getArguments().getString("detailedEstimateId");
        winCode = getArguments().getString("winCode");
        workFlowType = getArguments().getString("workFlowType");
        getHistoryList();

        return rootView;
    }

    private void getHistoryList() {

        netHelper = new HttpHelper(context);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
          /*  GetHistorySanctionList getHistorySanctionList = new GetHistorySanctionList();
            getHistorySanctionList.execute();*/
            getApproverList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getApproverList() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,winCode);
        mobileRequestEntity.setWorkFlowType(workFlowType);
        if (workFlowType.equals(Utils.MODULES.NEW_BOQ.name())||
                workFlowType.equals(Utils.MODULES.QC_INSPECTION.name()))
        {
            mobileRequestEntity.setReferenceNumber(getArguments().getString("referenceNumber"));

        }
        if (getArguments()!=null&&getArguments().containsKey("referenceNumber")){
            mobileRequestEntity.setReferenceNumber(getArguments().getString("referenceNumber"));

        }
        apiService.getApprovalsList(mobileRequestEntity).enqueue(new Callback<List<ToBeCheckedHistoryListEntity>>() {
            @Override
            public void onResponse(Call<List<ToBeCheckedHistoryListEntity>> call, Response<List<ToBeCheckedHistoryListEntity>> response) {
                progressBar.setVisibility(View.GONE);
                Log.w("historyapproval", "" + response.toString());
                if (response.code()==Utils.OK){
                    toBeCheckedHistoryList=response.body();
                    Log.d("checkedlist", "onResponse: "+response.body());
                    if (toBeCheckedHistoryList != null && toBeCheckedHistoryList.size() > 0) {
                        SanctionApprovalHistoryListItemAdapter adapter = new SanctionApprovalHistoryListItemAdapter(getContext(), toBeCheckedHistoryList);
                        listView.setAdapter(adapter);
                    }else
                    {
                        Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_SHORT).show();
                    }
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }

            }

            @Override
            public void onFailure(Call<List<ToBeCheckedHistoryListEntity>> call, Throwable t) {
                Utils.failureCase(context,progressBar,t.toString());

            }
        });
    }

    private class GetHistorySanctionList extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressBar.setVisibility(View.VISIBLE);
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                toBeCheckedHistoryList = netHelper.getHistorySanctionList(detailedEstimatedId, winCode, workFlowType);
                Log.w("historyList", toBeCheckedHistoryList.toString());
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressBar.setVisibility(View.GONE);
            if (toBeCheckedHistoryList != null && toBeCheckedHistoryList.size() > 0) {
                SanctionApprovalHistoryListItemAdapter adapter = new SanctionApprovalHistoryListItemAdapter(getContext(), toBeCheckedHistoryList);
                listView.setAdapter(adapter);
            } else {
                Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_SHORT).show();
            }
        }
    }

}
