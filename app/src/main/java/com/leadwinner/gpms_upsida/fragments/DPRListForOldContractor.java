package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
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
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DPRAllListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 8/31/2017.
 */
public class DPRListForOldContractor extends ListFragment implements TextWatcher, TextView.OnEditorActionListener {

    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private Context context;
    private List<DPRStatusListEntity> dprStatusListEntity;
    private DPRAllListAdapter adapter;
    private String status;
    private String dprRecordId,workName;
    private String winCode;
    private boolean isActiveWork;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.dpr_list, container, false);
        context = getActivity();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);

        winCode = ((ConsolidationTabParent)getParentFragment()).getWinCode();
        workName = ((ConsolidationTabParent)getParentFragment()).getWorkName();
        status = ((ConsolidationTabParent)getParentFragment()).getDprAllList();
        workName_tv.setText(workName);
        //isActiveWork = getArguments().getBoolean("is_active_work");

        getDPRList();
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
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        if (status.equals("dprAllBoqList")) {
            mobileRequestEntity.setForApproval(false);
        } else {
            mobileRequestEntity.setForApproval(true);
        }
        apiService.getDPRList(mobileRequestEntity).enqueue(new Callback<List<DPRStatusListEntity>>() {
            @Override
            public void onResponse(Call<List<DPRStatusListEntity>> call, Response<List<DPRStatusListEntity>> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    dprStatusListEntity=response.body();
                    if (dprStatusListEntity != null && dprStatusListEntity.size()>0) {
                        Log.w("dprStatusListEntity", dprStatusListEntity.toString());
                        adapter = new DPRAllListAdapter(context, dprStatusListEntity, msg_tv, status,
                                winCode,workName);
                        setListAdapter(adapter);
                        search_et.setVisibility(View.VISIBLE);
                    } else {
                        setListAdapter(null);
                        msg_tv.setVisibility(View.VISIBLE);
                    }
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else{
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<DPRStatusListEntity>> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
        search_et.addTextChangedListener(this);
        search_et.setOnEditorActionListener(this);
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {

    }

    @Override
    public void afterTextChanged(Editable s) {
        if(adapter!=null) {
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
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        dprRecordId = ((DPRStatusListEntity) l.getItemAtPosition(position)).getDprReferenceNumber();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            Fragment fragment = null;
            fragment = new DPRAllBoqViewFragment();
            Bundle bundle=new Bundle();
            bundle.putString("win_code",winCode);
            bundle.putString("dpr_record_id", dprRecordId);
            if(fragment!=null) {
                fragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
                fragmentTransaction.replace(R.id.container, fragment);
                fragmentTransaction.addToBackStack(fragment.getClass().getName());
                fragmentTransaction.commit();
            }
        }
    }
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            // Load your data here or do network operations here
            ((MainActivity)context).setToolbarTitle(getResources().getString(R.string.work_status));
        }// to display from consolidation tabs

    }
}
