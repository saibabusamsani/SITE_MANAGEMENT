package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.MBookTestCheckListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 9/8/2016.
 */
public class MBookTestCheckListFragment extends ListFragment implements TextWatcher,
        TextView.OnEditorActionListener, View.OnClickListener {
    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private Button testCheck_btn;
    private MBookTestCheckListAdapter adapter;
    private HttpHelper netHelper;
    private Context context;
    private List<MBookRecordingEntity> mbookRecordsList;
    private LinkedHashMap<Integer, MBookRecordingEntity> selectedMBookRecords;
    private String win_code;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.test_check_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        testCheck_btn = (Button) rootView.findViewById(R.id.test_check_btn);

        selectedMBookRecords = new LinkedHashMap<>();
        context = getActivity();

        win_code = getArguments().getString("win_code");
        netHelper = new HttpHelper(context);
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.test_check));
        getMBookRecordsList();
        testCheck_btn.setOnClickListener(this);
        return rootView;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.test_check_btn:
                if (selectedMBookRecords != null && !selectedMBookRecords.isEmpty()) {

                    //for server side
                    ArrayList<String> allMBReferenceNumbers = new ArrayList<>(mbookRecordsList.size());
                    for (MBookRecordingEntity entity : mbookRecordsList) {
                        allMBReferenceNumbers.add(entity.getMbReferenceNumber());
                    }

                    ((MainActivity) context).setMbookTestCheckList(new ArrayList<>(selectedMBookRecords.values()));
                    Log.w(" ", "mb : " + ((MainActivity) context).getMbookTestCheckList().toString());

                    Fragment fragment = new MBookTestCheckViewFragmentNew();
                    Bundle bundle = new Bundle();
                    bundle.putInt("index", 0);
                    bundle.putStringArrayList("all_mb_ref", allMBReferenceNumbers);
                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    String backStackName = fragment.getClass().getName();
                    transaction.addToBackStack(backStackName);
                    fragment.setArguments(bundle);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();

                } else {
                    Toast.makeText(context, getString(R.string.mb_test_check_selection_toast), Toast.LENGTH_SHORT).show();
                }
                break;
        }
    }

    private void getMBookRecordsList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            /*getMBookRecordsTask = new GetMBookRecordsTask();
            getMBookRecordsTask.execute();*/
            getTestCheckList();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getTestCheckList() {
        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, win_code);
        progressBar.setVisibility(View.VISIBLE);
        apiService.getTestCheckList(mobileRequestEntity).enqueue(new Callback<List<MBookRecordingEntity>>() {
            @Override
            public void onResponse(Call<List<MBookRecordingEntity>> call, Response<List<MBookRecordingEntity>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    mbookRecordsList = response.body();

                    try {
                        if (mbookRecordsList != null && !mbookRecordsList.isEmpty()) {
                            adapter = new MBookTestCheckListAdapter(context, mbookRecordsList, msg_tv);
                            setListAdapter(adapter);
                            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));

                            testCheck_btn.setVisibility(View.VISIBLE);
                            search_et.setVisibility(View.VISIBLE);
                            //    getListView().setVisibility(View.VISIBLE);
                            search_et.addTextChangedListener(MBookTestCheckListFragment.this);
                            search_et.setOnEditorActionListener(MBookTestCheckListFragment.this);
                        } else {
                            testCheck_btn.setVisibility(View.GONE);
                            msg_tv.setVisibility(View.VISIBLE);
                            msg_tv.setText(getString(R.string.no_data_found));
                            setListAdapter(null);
                        }

                        if (search_et.getText().toString().length() != 0) {
                            adapter.search(search_et.getText().toString());
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();

                }
            }

            @Override
            public void onFailure(Call<List<MBookRecordingEntity>> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);

            }
        });

    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        List<PermissionEntityNew> permissionEntities = Utils.getLoginDetails(context).getPermissions();

        PermissionEntityNew permissionEntityNew=   new PermissionEntityNew();
        permissionEntityNew.setPermission(Utils.PERMISSION_MOB_TESTCHECK_VIEW);
        try {
        /*    boolean ii=Utils.getPermission2(permissionEntities,permissionEntityNew);
            Log.e("getPermission12",ii+"");
            if (ii)
            {*/
                MBookRecordingEntity mBookRecordingEntity = (MBookRecordingEntity) l.getItemAtPosition(position);
                CheckedTextView mbookRefNo_ctv = (CheckedTextView) v.findViewById(R.id.mbook_ref_no_ctv);
                if (mbookRefNo_ctv != null) {
                    if (!adapter.checkBoxStates[position]) {
                        adapter.checkBoxStates[position] = true;
                        if(mBookRecordingEntity.getComments()!=null){
                            mBookRecordingEntity.setPreviousComments(mBookRecordingEntity.getComments());
                            mBookRecordingEntity.setComments("");
                        }
                        selectedMBookRecords.put(position, mBookRecordingEntity);
                        Log.w("FragTestChkList", "added");
                    } else {
                        adapter.checkBoxStates[position] = false;
                        selectedMBookRecords.remove(position);
                        Log.w("FragTestChkList", "removed");
                    }
                    mbookRefNo_ctv.setChecked(adapter.checkBoxStates[position]);
                }
            /*}else {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }*/
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    //entering text for search
    @Override
    public void afterTextChanged(Editable s) {
        adapter.search(s.toString());
    }

    //after entering text for search, hide soft keyboard
    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }
}
