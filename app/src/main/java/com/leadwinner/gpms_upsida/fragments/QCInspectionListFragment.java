package com.leadwinner.gpms_upsida.fragments;


import android.app.Activity;
import android.app.ProgressDialog;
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
import com.leadwinner.gpms_upsida.adapters.QCInspectionListAdapter;
import com.leadwinner.gpms_upsida.dao.QCChecklistDAO;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionListEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 8/16/2017.
 */
public class QCInspectionListFragment extends ListFragment implements Toolbar.OnMenuItemClickListener, TextView.OnEditorActionListener, TextWatcher {

    private Context context;
    private TextView msg_tv;
    private List<QCInspectionListEntity> qcInspectionEntity;
    private ProgressDialog dialog;
    private QCInspectionListAdapter adapter;
    private EditText search_et;
    private String winCode;
    private ArrayList<String> typOfWorks;
    LayoutInflater li;
    View rootView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        li = getLayoutInflater();
        search_et =  rootView.findViewById(R.id.search_et);
        TextView workName_tv =  rootView.findViewById(R.id.work_name_tv);
        TextView winCode_tv =  rootView.findViewById(R.id.win_code_tv);
        msg_tv =  rootView.findViewById(R.id.msg_tv);
        String workName;
        if (getArguments() != null) {
            workName = getArguments().getString("work_name", null);
            winCode = getArguments().getString("win_code", null);
            (requireActivity()).setTitle(getString(R.string.qc_inspection));// to display from work details
        } else {
            winCode = ((ConsolidationTabParent) requireParentFragment()).getWinCode();
            workName = ((ConsolidationTabParent) requireParentFragment()).getWorkName();
        }
        workName_tv.setText(workName);
        winCode_tv.setText(winCode);
        getQcInspectionList();
        setHasOptionsMenu(true);
        typOfWorks=requireArguments().getStringArrayList("typeOfworks");
        search_et.addTextChangedListener(this);
        search_et.setOnEditorActionListener(this);
        String fileNumber;
        if (getArguments()!=null&&getArguments().containsKey(Utils.FILE_NUMBER))
       {
           fileNumber = getArguments().getString(Utils.FILE_NUMBER, null);
       }else {
           fileNumber =" - ";
       }
		Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 0, true, true, 2, null, R.color.background);
        return rootView;
    }


    private void getQcInspectionList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getQCInspectionListOnline();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
    }

    private void getQCInspectionListOnline() {
        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getQCInspectionList(mobileRequestEntity).enqueue(new Callback<List<QCInspectionListEntity>>() {
            @Override
            public void onResponse(@NonNull Call<List<QCInspectionListEntity>> call, @NonNull Response<List<QCInspectionListEntity>> response) {
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    qcInspectionEntity = response.body();
                    try {
                        if (qcInspectionEntity != null && !qcInspectionEntity.isEmpty()) {
                            adapter = new QCInspectionListAdapter(getActivity(), qcInspectionEntity, msg_tv);
                            setListAdapter(adapter);
                            search_et.setVisibility(View.VISIBLE);
                        } else {
                            msg_tv.setVisibility(View.VISIBLE);
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<QCInspectionListEntity>> call, @NonNull Throwable t) {
                dialog.dismiss();
            }
        });
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        String workTypeMap = WorkDAO.getMainCategory(winCode, context);
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        List<PermissionEntityNew> permissionEntities = loginDetails.getPermissions();
        boolean permissionExist = false;
        if (permissionEntities != null && !permissionEntities.isEmpty()) {
            for (int i = 0; i < permissionEntities.size(); i++) {
                if (Utils.PERMISSION_QC_INCEPTION_CREATE_NEW.equals(permissionEntities.get(i).getPermission())) {
                    permissionExist = true;
                }
            }
        }
        if (!permissionExist) {
            Toast.makeText(context, "" + getResources().getString(R.string.permission_denied_asn), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!QCChecklistDAO.isChecklistAvailable(workTypeMap,typOfWorks, context)) {
            LayoutInflater inflater = getLayoutInflater();
            View layout = inflater.inflate(R.layout.custom_toast,  rootView.findViewById(R.id.custom_toast));
            TextView tv =  layout.findViewById(R.id.tvMessage);
            tv.setText(MessageFormat.format("{0}", getResources().getString(R.string.checklist_not_avaliable)));
            Toast toast = new Toast(context);
            toast.setDuration(Toast.LENGTH_LONG);
            toast.setView(layout);
            toast.show();
            return false;
        }

        Fragment fragment = new QCInspectionFragment();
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
    public boolean onEditorAction(TextView textView, int actionId, KeyEvent keyEvent) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void afterTextChanged(Editable editable) {
        if (adapter != null) {
            adapter.search(editable.toString());
        }
    }


    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        try {
            boolean ii=Utils.getPermission2(context,Utils.PERMISSION_MOB_QC_VIEW);
            if (ii)
            {
                QCInspectionListEntity entity = (QCInspectionListEntity) l.getItemAtPosition(position);
                String qcInspectionid = entity.getReferenceNumber();
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
                    if (entity.getReadStatus() == DBUtils.INBOX_UNREAD) {
                        Utils.changeReadStatusData(context, qcInspectionid, Utils.ReadStatusType.QC);
                    }
                    Fragment fragment = new QCInspectionViewFragment();
                    Bundle bundle1 = getArguments();
                    bundle1.putString("qcReferenceNumber", entity.getReferenceNumber());
                    fragment.setArguments(bundle1);
                    FragmentManager manager = requireActivity().getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    transaction.addToBackStack(fragment.getClass().getName());
                    fragment.setArguments(bundle1);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();
                }
            }else {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }

        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        if (WorkDAO.allowForRecording(context, winCode)) {
            try {
                ((MainActivity) requireActivity()).toolbar.getMenu().clear();

            }catch (Exception e)
            {
                e.printStackTrace();
            }
            ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.create_new_qc_inspection);
            ((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);

            Menu menu=((MainActivity) requireActivity()).toolbar.getMenu();
            MenuItem inceptio_create = menu.findItem(R.id.create);
            inceptio_create.setVisible(Utils.getPermission2(context, Utils.PERMISSION_QC_INCEPTION_CREATE_NEW));
        }
    }



    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.qc_inspection));
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
    }

    @Override
    public void onStop() {
        super.onStop();
    }
}
