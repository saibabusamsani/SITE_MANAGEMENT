package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DPRAllListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 5/13/2019.
 */
public class DPRListFragment extends ListFragment
        implements TextWatcher, TextView.OnEditorActionListener, Toolbar.OnMenuItemClickListener {

    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private Context context;
    private List<DPRStatusListEntity> dprStatusListEntity;
    private DPRAllListAdapter adapter;
    private String status;
    private String winCode;
    private double estimatedAmount = 0;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.dpr_list, container, false);
        context = getActivity();
        progressBar = rootView.findViewById(R.id.progress_bar);
        search_et = rootView.findViewById(R.id.search_et);
        TextView workName_tv = rootView.findViewById(R.id.work_name_tv);
        TextView win_code_tv = rootView.findViewById(R.id.win_code_tv);
        msg_tv = rootView.findViewById(R.id.msg_tv);

        winCode = requireArguments().getString("win_code", null);
        status = requireArguments().getString("dpr_boq_status_list", null);
        workName_tv.setText(requireArguments().getString("work_name", null));
        win_code_tv.setText(requireArguments().getString("win_code", null));
        if (getArguments() != null && requireArguments().containsKey("estimatedAmount")) {
            estimatedAmount = requireArguments().getDouble("estimatedAmount");
        }
        getDPRList();
        requireArguments();
        String fileNumber;
        if (requireArguments().containsKey(Utils.FILE_NUMBER)) {
            fileNumber = requireArguments().getString(Utils.FILE_NUMBER, null);
        } else {
            fileNumber = " - ";
        }
        Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 0, true, true, 2, null, R.color.background);
        ((MainActivity) context).setToolbarTitle(SPHelper.getSP(context, "dprLabel"));
        setHasOptionsMenu(true);
        return rootView;
    }

    private void getDPRList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            dprList();
        } else {
            progressBar.setVisibility(View.GONE);
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void dprList() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getDPRList(mobileRequestEntity).enqueue(new Callback<List<DPRStatusListEntity>>() {
            @Override
            public void onResponse(@NonNull Call<List<DPRStatusListEntity>> call, @NonNull Response<List<DPRStatusListEntity>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    dprStatusListEntity = response.body();
                    Log.w("DPRList", "onResponse: "+dprStatusListEntity.size() );
                    if (dprStatusListEntity != null && dprStatusListEntity.size() > 0) {
                        Log.w("dprStatusListEntity", dprStatusListEntity.toString());
                        try {
                            adapter = new DPRAllListAdapter(context, dprStatusListEntity, msg_tv, status,
                                    winCode, requireArguments().getString("work_name", null));
                            setListAdapter(adapter);

                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                        search_et.setVisibility(View.VISIBLE);
                    } else {
                        setListAdapter(null);
                        msg_tv.setVisibility(View.VISIBLE);
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<DPRStatusListEntity>> call, @NonNull Throwable t) {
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
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        String dprRecordId = ((DPRStatusListEntity) l.getItemAtPosition(position)).getDprReferenceNumber();

        try {
            boolean ii = Utils.getPermission2(context, Utils.PERMISSION_MOB_DPR_VIEW);
            Log.e("getPermission12", ii + "");
            if (ii) {
                Bundle bundle = new Bundle();
                bundle.putString("dprReferenceNumber", ((DPRStatusListEntity) l.getItemAtPosition(position)).getDprReferenceNumber());
                Fragment fragment = new DPRAllBoqViewFragment();
                if (((DPRStatusListEntity) l.getItemAtPosition(position)).getReadStatus() == DBUtils.INBOX_UNREAD) {
                    Utils.changeReadStatusData(context, dprRecordId, Utils.ReadStatusType.CONTRACTOR_DPR);
                }
                FragmentTransaction transaction = ((MainActivity) context).getSupportFragmentManager().beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            } else {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }


    }


    @Override
    public boolean onMenuItemClick(MenuItem item) {
        Bundle bundle = new Bundle();
        bundle.putDouble("estimatedAmount", estimatedAmount);
        bundle.putString("win_code", winCode);
        Fragment fragment = new DPRFormFragment();
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(getArguments());
        transaction.replace(R.id.container, fragment);
        transaction.commit();
        return false;
    }

    @Override
    public void onStart() {
        try {
            ((MainActivity) requireActivity()).toolbar.getMenu().clear();

        } catch (Exception e) {
            e.printStackTrace();
        }
        ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.create_dpr);
        ((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);
        Menu menu = ((MainActivity) requireActivity()).toolbar.getMenu();
        MenuItem dpr_create = menu.findItem(R.id.create);
        try {
            boolean ii = Utils.getPermission2(context, Utils.PERMISSION_MOB_DPR_CREATE);
            dpr_create.setVisible(ii);
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        super.onStart();
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
    }
}
