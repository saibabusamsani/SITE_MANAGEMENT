package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import androidx.appcompat.widget.Toolbar;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.VisualAuditListAdapter;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.VisualAuditListEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 12/28/2017.
 */
public class VisualAuditListFragment extends ListFragment implements Toolbar.OnMenuItemClickListener, TextWatcher, TextView.OnEditorActionListener {

    private Context context;
    private TextView msg_tv;
    private List<VisualAuditListEntity> visualAuditListEntityList;
    private ProgressDialog dialog;
    private VisualAuditListAdapter adapter;
    private Bundle bundle;
    private EditText search_et;
    /*
    * We are showing List of visualAudit and on toolbar we are Icon to create Visual audit
    * */

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        search_et =  rootView.findViewById(R.id.search_et);
        TextView workName_tv =  rootView.findViewById(R.id.work_name_tv);
        TextView winCode_tv =  rootView.findViewById(R.id.win_code_tv);
        msg_tv =  rootView.findViewById(R.id.msg_tv);
        bundle = getArguments();
        workName_tv.setText(Objects.requireNonNull(bundle).getString("work_name"));
        winCode_tv.setText(bundle.getString("win_code"));
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.social_audit));
        getVisualAuditList();
        setHasOptionsMenu(true);
        String fileNumber;
        if (getArguments()!=null&&getArguments().containsKey(Utils.FILE_NUMBER))
        {
            fileNumber = getArguments().getString(Utils.FILE_NUMBER, null);
        }else {
            fileNumber =" - ";
        }
		Utils.addFileNumberUI(context, bundle.getString("win_code"), fileNumber, (ViewGroup) rootView, 0, true, true, 2, null, R.color.background);
        return rootView;
    }


    private void getVisualAuditList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            visualAuditList();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
    }

    private void visualAuditList() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, bundle.getString("win_code"));
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getVisualAuditList(mobileRequestEntity).enqueue(new Callback<List<VisualAuditListEntity>>() {
            @Override
            public void onResponse(@NonNull Call<List<VisualAuditListEntity>> call, @NonNull Response<List<VisualAuditListEntity>> response) {
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    visualAuditListEntityList = response.body();
                    try {
                        if (visualAuditListEntityList != null && !visualAuditListEntityList.isEmpty()) {
                            adapter = new VisualAuditListAdapter(getActivity(), visualAuditListEntityList, msg_tv);
                            setListAdapter(adapter);
                            search_et.setVisibility(View.VISIBLE);

                        } else {
                            msg_tv.setVisibility(View.VISIBLE);
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                }  else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }  else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<VisualAuditListEntity>> call, @NonNull Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
        search_et.addTextChangedListener(this);
        search_et.setOnEditorActionListener(this);
    }

    /*
    * Onclick on menu Item we are navigating to the create Visual audit
    * */
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        List<PermissionEntityNew> permissionEntities = loginDetails.getPermissions();
        boolean permissionExist=false;
        if(permissionEntities!=null && !permissionEntities.isEmpty()) {
            for (int i = 0; i < permissionEntities.size(); i++) {
                if (Utils.PERMISSION_VISUAL_AUDIT_CREATE_NEW.equals(permissionEntities.get(i).getPermission())) {
                    permissionExist = true;
                }
            }
        }
        if (!permissionExist) {
            Toast.makeText(context, "" + getResources().getString(R.string.permission_denied_asn), Toast.LENGTH_SHORT).show();
        } else {
            Fragment fragment = new SocialAuditFragment();
            Bundle bundle_new = new Bundle();
            bundle_new.putString("win_code", bundle.getString("win_code"));
            FragmentManager manager = requireActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle_new);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
        return false;
    }

    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        VisualAuditListEntity entity = (VisualAuditListEntity) l.getItemAtPosition(position);

        String visualAuditId = entity.getId();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            if (entity.getReadStatus() == DBUtils.INBOX_UNREAD) {
                Utils.changeReadStatusData(context, visualAuditId, Utils.ReadStatusType.AUDIT);
            }
             if (Utils.getPermission2(context,Utils.PERMISSION_MOB_VISUAL_AUDIT_VIEW))
            {
                Fragment fragment = new VisualAuditViewFragment();
                Bundle bundle1 = new Bundle();
                bundle1.putString("visual_audit", visualAuditId);
                bundle1.putString("work_name", bundle.getString("work_name"));
                bundle1.putString("win_code", bundle.getString("win_code"));
                fragment.setArguments(bundle1);
                FragmentManager manager = requireActivity().getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                transaction.addToBackStack(fragment.getClass().getName());
                fragment.setArguments(bundle1);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }else
            {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }
        }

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
    public void onStart() {
        super.onStart();
        if(WorkDAO.allowForRecordingforVisual(context,bundle.getString("win_code"),context.getContentResolver())) {
            ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.create_new_qc_inspection);
            ((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);
        }

    }

    @Override
    public void onStop() {
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }


}

