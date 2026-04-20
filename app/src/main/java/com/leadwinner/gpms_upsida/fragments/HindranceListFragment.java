package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.HindranceListAdapter;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.HindranceRegisterEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 22/03/2018.
 */

public class HindranceListFragment extends ListFragment implements Toolbar.OnMenuItemClickListener {
    private View rootView;
    private Context context;
    private TextView workName_tv, msg_tv, winCode_tv;
    private List<HindranceRegisterEntity> list;
    private ProgressDialog dialog;
    private HindranceListAdapter adapter;
    private Bundle bundle;
    private EditText search_et;
    private String qcInspectionid;
    private String fileNumber;
    private boolean isActiveWork;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        bundle = getArguments();
        Log.w("bundle", bundle.toString());
        workName_tv.setText(bundle.getString("work_name"));
        winCode_tv.setText(bundle.getString("win_code"));
        isActiveWork = getArguments().getBoolean("is_active_work");

        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.hindrances));
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getHindracneList();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
        search_et.setVisibility(View.GONE);

        if (getArguments()!=null&&getArguments().containsKey(Utils.FILE_NUMBER))
        {
            fileNumber = getArguments().getString(Utils.FILE_NUMBER, null);
        }else {
            fileNumber=" - ";
        }
		Utils.addFileNumberUI(context, bundle.getString("win_code"), fileNumber, (ViewGroup) rootView, 0, true, true, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);

        return rootView;

    }

    private void getHindracneList() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, getArguments().getString("win_code"));
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getHindranceListData(mobileRequestEntity).enqueue(new Callback<List<HindranceRegisterEntity>>() {
            @Override
            public void onResponse(Call<List<HindranceRegisterEntity>> call, Response<List<HindranceRegisterEntity>> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    list = response.body();
                    if (list != null && !list.isEmpty()) {
                        adapter = new HindranceListAdapter(getActivity(), list, msg_tv);
                        setListAdapter(adapter);
                        search_et.setVisibility(View.GONE);

                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }
                } else {
                    msg_tv.setVisibility(View.VISIBLE);
                    msg_tv.setText(getString(R.string.no_data_found));
                }

            }

            @Override
            public void onFailure(Call<List<HindranceRegisterEntity>> call, Throwable t) {
                t.printStackTrace();
                msg_tv.setVisibility(View.VISIBLE);
                msg_tv.setText(getString(R.string.no_data_found));
                dialog.dismiss();
            }
        });
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        try {
            boolean ii=Utils.getPermission2(context,Utils.PERMISSION_MOB_HINDRANCE_VIEW);
            Log.e("getPermission12",ii+"");
            if (ii)
            {
                HindranceRegisterEntity entity = (HindranceRegisterEntity) l.getItemAtPosition(position);
                if (entity.getReadStatus() == 0 && NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    Utils.changeReadStatusData(context, entity.getHindrenceReferenceNumber(), Utils.ReadStatusType.HINDRANCE_REGISTER);
                }

                Fragment fragment = new HinderanceViewFragment();
                Bundle bundle1 = new Bundle();
                bundle1.putString("id", entity.getHindrenceReferenceNumber());
                bundle1.putString("work_name", bundle.getString("work_name"));
                bundle1.putString("win_code", bundle.getString("win_code"));
                fragment.setArguments(bundle1);
                FragmentManager manager = getActivity().getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                transaction.addToBackStack(fragment.getClass().getName());
                fragment.setArguments(bundle1);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }else {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }

        }catch (Exception w){
            w.printStackTrace();
        }

    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        List<PermissionEntityNew> permissionEntities = loginDetails.getPermissions();
        boolean permissionExist=false;
        if(permissionEntities!=null && !permissionEntities.isEmpty()) {
            for (int i = 0; i < permissionEntities.size(); i++) {
                if (Utils.PERMISSION_HINDRANCE_CREATE.equals(permissionEntities.get(i).getPermission())) {
                    permissionExist = true;
                    break;
                }
            }
        }
        if (!permissionExist) {
            Toast.makeText(context, "" + getResources().getString(R.string.permission_denied_asn), Toast.LENGTH_SHORT).show();
        } else {
            Fragment fragment = new HindranceCreateFragment();
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(getArguments());
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
        return false;
    }

    @Override
    public void onStart() {
        super.onStart();
        if(WorkDAO.allowForRecording(context,bundle.getString("win_code"))) {
            ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.create_new_qc_inspection);
            ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);

            Menu menu=((MainActivity) getActivity()).toolbar.getMenu();
            MenuItem hindrance_create = menu.findItem(R.id.create);

            if (Utils.getPermission2(context,Utils.PERMISSION_HINDRANCE_CREATE))
            {
                hindrance_create.setVisible(true);
            }else
            {
                hindrance_create.setVisible(false);

            }
        }

    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }

    public void onBack() {
        ((MainActivity) getActivity()).onBack();

    }
}
