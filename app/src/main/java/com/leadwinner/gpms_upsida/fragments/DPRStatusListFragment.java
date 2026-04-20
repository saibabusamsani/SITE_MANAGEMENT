package com.leadwinner.gpms_upsida.fragments;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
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
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DPRListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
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
public class DPRStatusListFragment extends ListFragment implements View.OnClickListener, TextWatcher, TextView.OnEditorActionListener {

    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView workName_tv, msg_tv, winCode_tv;
    private Context context;
    private List<DPRStatusListEntity> dprStatusListEntity;
    private DPRListAdapter adapter;
    private Bundle bundle;
    private String workId, winCode, status, workName;
    private ImageView help_iv;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.dpr_list1, container, false);
        context = getActivity();
        bundle = getArguments();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        help_iv = (ImageView) rootView.findViewById(R.id.help_iv);

        workId = getArguments().getString("work_id", null);
        winCode = getArguments().getString("win_code", null);
        workName = getArguments().getString("work_name", null);
        status = getArguments().getString("dpr_boq_status_list", null);
        workName_tv.setText(workName);
        winCode_tv.setText(winCode);
        help_iv.setOnClickListener(this);
        getDPRList();
        search_et.addTextChangedListener(this);
        search_et.setOnEditorActionListener(this);
        return rootView;
    }

    private void getDPRList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            // new DPRListTask().execute();
            getDPRListData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getDPRListData() {
        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getDPRHistoryList(mobileRequestEntity).enqueue(new Callback<List<DPRStatusListEntity>>() {
            @Override
            public void onResponse(Call<List<DPRStatusListEntity>> call, Response<List<DPRStatusListEntity>> response) {
                Log.w("Http", response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    dprStatusListEntity = response.body();
                    if (dprStatusListEntity != null && !dprStatusListEntity.isEmpty()) {
                        Log.w("dprStatusListEntity", dprStatusListEntity.toString());
                        adapter = new DPRListAdapter(context, dprStatusListEntity, msg_tv, status);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                        search_et.setVisibility(View.VISIBLE);

                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<List<DPRStatusListEntity>> call, Throwable t) {
                t.printStackTrace();
                progressBar.setVisibility(View.GONE);
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    @Override
    public void onClick(View v) {
        Utils.showContentDialog(context, "Red color-In progress\n" + "Green color-Completed");
    }

    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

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
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        String dprRecordId = ((DPRStatusListEntity) l.getItemAtPosition(position)).getDprReferenceNumber();

        Fragment fragment = new DPRStatusListViewFragment();
        Bundle bundle = new Bundle();
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        bundle.putString("mb_record_id", dprRecordId);
        bundle.putString("work_name", workName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }
}


