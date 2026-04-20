package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.SharedDraftListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 5/05/2018.
 */

public class FragmentSharedDraftsList extends ListFragment {
    private Context context;
    private List<MBookRecordingEntity> mBookRecordingEntity;
    private View listView;
    private TextView msg_tv;
    private LinearLayout layout;
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.general_list, container, false);
        context = getActivity();
        ProgressBar progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.draft));
        String employeeId = Utils.getLoginDetails(context).getEmployeeDesignationId();
         listView = rootView.findViewById(android.R.id.list);
         layout=rootView.findViewById(R.id.linear);
        layout.setVisibility(View.GONE);
        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
        }


        progressBar.setVisibility(View.GONE);
        return rootView;
    }

    private void getData() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        final ProgressDialog dialog = ProgressDialog.show(context, "", context.getResources().getString(R.string.please_wait_dialog));
        apiService.sharedMBRecord(mobileRequestEntity).enqueue(new Callback<List<MBookRecordingEntity>>() {
            @Override
            public void onResponse(Call<List<MBookRecordingEntity>> call, Response<List<MBookRecordingEntity>> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    mBookRecordingEntity=response.body();
                    if (mBookRecordingEntity != null && !mBookRecordingEntity.isEmpty()) {
                        setListAdapter(new SharedDraftListAdapter(context, mBookRecordingEntity));
                        listView.setVisibility(View.VISIBLE);
                    } else {
                        listView.setVisibility(View.GONE);
                        msg_tv.setVisibility(View.VISIBLE);

                    }
                }
            }

            @Override
            public void onFailure(Call<List<MBookRecordingEntity>> call, Throwable t) {
                dialog.dismiss();
                Log.w("Http", t);

            }
        });
        Log.w("Http", "error");

    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        MBookRecordingEntity outbox = (MBookRecordingEntity) l.getItemAtPosition(position);
        Fragment fragment = null;
        Bundle bundle = new Bundle();

                List<BOQMeasurementEntity> boqList = outbox.getBoqMeasurementsList();
                ArrayList<String> boqIdList = new ArrayList<>(boqList.size());
                ArrayList<String> aliasNamesOfBOQ = new ArrayList<>(boqList.size());
                ArrayList<String> boqItemDescriptions = new ArrayList<>(boqList.size());
                ArrayList<String> uoms = new ArrayList<>(boqList.size());
                ArrayList<String> boqItemsIds = new ArrayList<>(boqList.size());

                for (BOQMeasurementEntity entity : boqList) {
                    boqIdList.add(entity.getBoqId());
                    aliasNamesOfBOQ.add(entity.getAliasName());
                    boqItemDescriptions.add(entity.getBoqItemDescription());
                    uoms.add(entity.getUomName());
                    boqItemsIds.add(entity.getBoqItemNumber());
                }

                bundle.putStringArrayList("boq_list", boqIdList);
                bundle.putStringArrayList("alias_names_of_boq", aliasNamesOfBOQ);
                bundle.putStringArrayList("boq_item_descriptions", boqItemDescriptions);
                bundle.putStringArrayList("uoms", uoms);
                bundle.putStringArrayList("boq_item_ids", boqItemsIds);
                bundle.putString("win_code", outbox.getWinCode());
                bundle.putBoolean("is_drafts", true);
                bundle.putString("work_name", outbox.getWorkName());
                bundle.putString("mbRefNumber", outbox.getMbReferenceNumber());
        bundle.putSerializable("boqMeasurementList", (Serializable) boqList);
        ((MainActivity) getActivity()).setmBookRecordingEntity(outbox);
        fragment = Utils.getNextMBookFormFragment(uoms.get(0));



        if (fragment != null) {
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack("GPMS Dashboard");
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }


        /*if(fragment != null){
            Bundle bundle = new Bundle();
            bundle.putString("generic_id", outbox.getId());
            fragment.setArguments(bundle);

            String backStateName = FragmentSentItems.class.getName();
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            manager.popBackStack(backStateName,
                    FragmentManager.POP_BACK_STACK_INCLUSIVE);
            fragmentTransaction.replace(R.id.container, fragment, backStateName);
            fragmentTransaction.addToBackStack(backStateName);
            fragmentTransaction.commit();
        }*/
}
