package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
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

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.PendingRecordListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PendingRecordEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 30/04/2016.
 */
public class PendingRecordListFragment extends ListFragment implements Callback<List<PendingRecordEntity>> {
    private View rootView;
    private ProgressBar progressBar;
    private HttpHelper netHelper;
    private Context context;
    private TextView msg_tv;
    private String mbRefNum,winCode;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        context = getActivity();
        netHelper = new HttpHelper(context);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.pending_records));
        winCode = getArguments().getString("win_code");

        if (winCode != null) {
            workName_tv.setText(getArguments().getString("work_name", ""));
            workName_tv.setVisibility(View.VISIBLE);
        }
        getPendingRecordsList();
        return rootView;
    }

    private void getPendingRecordsList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
           getPendingRecordListData();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getPendingRecordListData() {

        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if(loginDetails.isAdmin() || loginDetails.isSuperAdmin()){
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,winCode);
            apiService.getAdminPendingRecordList(mobileRequestEntity).enqueue(this);
        }else {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,winCode);
            apiService.getPendingRecordList(mobileRequestEntity).enqueue(this);
        }
    }

    @Override
    public void onResponse(Call<List<PendingRecordEntity>> call, Response<List<PendingRecordEntity>> response) {
        progressBar.setVisibility(View.GONE);
        if (response.code() == Utils.OK) {
            List<PendingRecordEntity> pendingRecordsList = response.body();
            if (pendingRecordsList != null && !pendingRecordsList.isEmpty()) {
                PendingRecordListAdapter adapter = new PendingRecordListAdapter(context, pendingRecordsList, winCode);
                setListAdapter(adapter);
                Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
            } else {
                msg_tv.setVisibility(View.VISIBLE);
            }
        } else if(response.code()==Utils.UNAUTHORISED){
            String msg = "Session expired";
            try {
                msg = response.errorBody().string().toString();
            }catch (Exception e){
                Log.e(Utils.EXCEPTION,e.toString());
            }
            Utils.sessionExpired(context,""+msg);
        } else {
            Toast.makeText(getContext(), getContext().getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onFailure(Call<List<PendingRecordEntity>> call, Throwable t) {
        msg_tv.setVisibility(View.VISIBLE);
        progressBar.setVisibility(View.GONE);
        //  Utils.failureCase(getContext(), progressBar, t.toString());
    }


    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        PendingRecordEntity entity = (PendingRecordEntity) l.getItemAtPosition(position);
        mbRefNum = entity.getMbReferenceNumber();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            if (entity.getReadStatus() == DBUtils.INBOX_UNREAD) {
                Utils.changeReadStatusData(context, mbRefNum, Utils.ReadStatusType.PENDING_RECORDS);

            }

            if (Utils.getPermission2(context,Utils.PERMISSION_MOB_PENDING_RECORDS_VIEW))
            {
                Fragment fragment = new FragmentAnalyticsTabParent();
                Bundle bundle = new Bundle();
                bundle.putString("win_code", entity.getWinCode());
                bundle.putString("work_name", entity.getWorkName());
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }   else
            {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }

        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }
}
