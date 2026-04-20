package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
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
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.EOATListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.EoatEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by Lopamudra on 22/03/2018.
 */

public class EOATListFragment extends ListFragment implements Toolbar.OnMenuItemClickListener {
    private Context context;
    private TextView msg_tv;
    private List<EoatEntity> eoatList;
    private ProgressDialog dialog;
    private EOATListAdapter adapter;
    private Bundle bundle;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        EditText search_et =  rootView.findViewById(R.id.search_et);
        TextView workName_tv =  rootView.findViewById(R.id.work_name_tv);
        TextView winCode_tv =  rootView.findViewById(R.id.win_code_tv);
        msg_tv =  rootView.findViewById(R.id.msg_tv);
        bundle = getArguments();
        workName_tv.setText(Objects.requireNonNull(bundle).getString("work_name"));
        String win_code = bundle.getString("win_code");
        winCode_tv.setText(bundle.getString("win_code"));
        if(SPHelper.getSP(context,"eoatLabel").equals("-1")){
            ((MainActivity) context).setToolbarTitle("EOAT");
        }else {
            ((MainActivity) context).setToolbarTitle(""+ SPHelper.getSP(context,"eoatLabel"));
        }
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getEOATList();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
        search_et.setVisibility(View.GONE);
        String fileNumber;
        if (getArguments()!=null&&getArguments().containsKey(Utils.FILE_NUMBER))
        {
            fileNumber = getArguments().getString(Utils.FILE_NUMBER, null);
        }else {
            fileNumber =" - ";
        }
		Utils.addFileNumberUI(context, win_code, fileNumber, (ViewGroup) rootView, 0, true, true, 2, new float[]{0.45f, 0.05f, 0.5f}, R.color.background);
        return rootView;
    }

    private void getEOATList() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, requireArguments().getString("win_code"));
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getEOATListData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    eoatList=new Gson().fromJson(response.body().getAsJsonObject().get("results")
                            .getAsJsonArray(),new TypeToken<List<EoatEntity>>(){}.getType());
                    Log.w("eot","response"+response.code());
                    if (eoatList != null && !eoatList.isEmpty()) {
                        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                        adapter = new EOATListAdapter(getActivity(), eoatList,
                                bundle.getDouble("estimateAmount"),
                                bundle.getString("work_name"),loginDetails.getEmployeeDesignationId(),0);
                        setListAdapter(adapter);
                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }
                } else {
                    msg_tv.setVisibility(View.VISIBLE);
                    msg_tv.setText(getString(R.string.no_data_found));
                }
            }

            @Override
            public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
                t.printStackTrace();
                msg_tv.setVisibility(View.VISIBLE);
                msg_tv.setText(getString(R.string.no_data_found));
                dialog.dismiss();
            }
        });
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            List<PermissionEntityNew> permissionEntities = loginDetails.getPermissions();
            boolean permissionExist=false;
            if(permissionEntities!=null && !permissionEntities.isEmpty()) {
                for (int i = 0; i < permissionEntities.size(); i++) {
                    if (Utils.PERMISSION_EOAT_CREATE_NEW.equals(permissionEntities.get(i).getPermission())) {
                        permissionExist = true;
                        break;
                    }
                }
            }
            if (!permissionExist) {
                Toast.makeText(context, "" + getResources().getString(R.string.permission_denied_asn), Toast.LENGTH_SHORT).show();
            } else {
                Fragment fragment = new EOATFragment();
                FragmentManager manager = requireActivity().getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(getArguments());
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            }
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }

        return false;
    }
    @Override
    public void onStart() {
        super.onStart();
    try{
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
    }catch (Exception e){
        Log.e(Utils.EXCEPTION,e.toString());
    }
    ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.create_eoat);
            ((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);
        Menu menu=((MainActivity) requireActivity()).toolbar.getMenu();
        MenuItem inceptio_create = menu.findItem(R.id.create);
        inceptio_create.setVisible(Utils.getPermission2(context, Utils.PERMISSION_EOAT_CREATE_NEW));
    }

    @Override
    public void onStop() {
        super.onStop();
    }

    @Override
    public void onDestroyView() {
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onDestroyView();
    }

    public void onBack() {
        ((MainActivity) requireActivity()).onBack();
    }
}
