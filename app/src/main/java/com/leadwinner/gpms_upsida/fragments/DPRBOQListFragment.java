package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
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

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DPRBOQListAdapter;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.BOQListEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQPaginationEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 8/29/2017.
 */
public class DPRBOQListFragment extends ListFragment implements View.OnClickListener, TextWatcher, TextView.OnEditorActionListener {

    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView header_tv;
    private TextView msg_tv;
    private Button proceed_btn;
    private String workId;
    private String winCode, workName;
    private Map<Integer, String> selectedBOQMap;
    private Map<Integer, String> aliasNamesOfBoq, boqItemDescriptions, uoms;
    private Map<Integer, String> boqsItemIds;
    public ArrayList<String> initiallySelectedBOQIds;
    public ArrayList<String> initiallySelectedAliasNamesOfBOQ, initiallySelectedItemDescriptions, initiallySelectedUOMs;
    public ArrayList<String> initiallySelectedBOQItemIds;
    private BOQPaginationEntity boqEntity;
    public List<String> boqIdsList;
    private DPRBOQListAdapter adapter;
    private Context context;
    private boolean[] enableEditability;
    private FloatingActionButton filter_fab;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.dpr_boq_list, container, false);
        progressBar =  rootView.findViewById(R.id.progress_bar);

        search_et =  rootView.findViewById(R.id.search_et);
        header_tv =  rootView.findViewById(R.id.header_tv);
        TextView workName_tv =  rootView.findViewById(R.id.work_name_tv);
        TextView winCode_tv =  rootView.findViewById(R.id.win_code_tv);
        msg_tv =  rootView.findViewById(R.id.msg_tv);
        proceed_btn =  rootView.findViewById(R.id.proceed_btn);
        filter_fab =  rootView.findViewById(R.id.filter_fab);
        header_tv.setVisibility(View.VISIBLE);
        context = getActivity();
        ((MainActivity) requireContext()).setToolbarTitle(getResources().getString(R.string.field_report));
        selectedBOQMap = new LinkedHashMap<>();
        aliasNamesOfBoq = new LinkedHashMap<>();
        boqItemDescriptions = new LinkedHashMap<>();
        uoms = new LinkedHashMap<>();
        boqsItemIds = new LinkedHashMap<>();
        workId = requireArguments().getString("work_id", null);
        winCode = requireArguments().getString("win_code", null);
        workName = requireArguments().getString("work_name", null);
        workName_tv.setText(workName);
        winCode_tv.setText(winCode);
        getBOQList();
        workName_tv.setOnClickListener(this);
        proceed_btn.setOnClickListener(this);
        filter_fab.setOnClickListener(this);
        setHasOptionsMenu(true);
        return rootView;
    }


    private void getBOQList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getBOQListData();
        } else {
            filter_fab.setVisibility(View.GONE);
            proceed_btn.setVisibility(View.GONE);
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
    }

    private void getBOQListData() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_Wait));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getDPRListt(mobileRequestEntity).enqueue(new Callback<BOQPaginationEntity>() {
            @Override
            public void onResponse(@NonNull Call<BOQPaginationEntity> call, @NonNull Response<BOQPaginationEntity> response) {
                dialog.dismiss();
                if (response.isSuccessful()) {
                    boqEntity = response.body();
                    if (boqEntity != null) {
                        showBOQs(boqEntity.getResults());
                    } else {
                        header_tv.setVisibility(View.INVISIBLE);
                        msg_tv.setVisibility(View.VISIBLE);
                        proceed_btn.setVisibility(View.GONE);
                    }
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }
            @Override
            public void onFailure(@NonNull Call<BOQPaginationEntity> call, @NonNull Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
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

    private void showBOQs(List<BOQListEntity> boqList) {
        if (boqList != null && !boqList.isEmpty()) {

            adapter = new DPRBOQListAdapter(getActivity(), boqEntity.getResults(), msg_tv);
            enableEditability = new boolean[boqList.size()];

            if (boqIdsList != null) {
                for (int i = 0; i < boqIdsList.size(); i++) {
                    String boqId = boqIdsList.get(i);
                    for (int j = 0; j < boqList.size(); j++) {
                        if (boqList.get(j).getId().equals(boqId)) {
                            initiallySelectedBOQIds.add(boqList.get(j).getId());
                            initiallySelectedAliasNamesOfBOQ.add(boqList.get(j).getAliasName());
                            initiallySelectedItemDescriptions.add(boqList.get(j).getItemDescription());
                            initiallySelectedUOMs.add(boqList.get(j).getUomName());
                            initiallySelectedBOQItemIds.add(boqList.get(j).getBoqItemNumber());
                        }
                    }
                }
            }

            for (int i = 0; i < boqList.size(); i++) {
                if (boqIdsList != null && boqIdsList.contains(boqList.get(i).getId())) {
                    enableEditability[i] = false;
                    adapter.checkBoxStates[i] = true;
                    continue;
                }
                enableEditability[i] = true;
            }

            setListAdapter(adapter);
            Utils.showListItemsDetails(context,  rootView.findViewById(android.R.id.list));
            if(!WorkDAO.allowForRecording(context,winCode)){
                proceed_btn.setVisibility(View.GONE);
                Utils.showMessage(context,winCode,context.getContentResolver());
            }else if (!WorkDAO.isMBookCreated(winCode, context)) {
                proceed_btn.setVisibility(View.GONE);
                Toast.makeText(context, getString(R.string.toast_no_mbook), Toast.LENGTH_LONG).show();
            }
            search_et.setVisibility(View.VISIBLE);
            search_et.addTextChangedListener(this);
            search_et.setOnEditorActionListener(this);
        } else {
            header_tv.setVisibility(View.INVISIBLE);
            msg_tv.setVisibility(View.VISIBLE);
            proceed_btn.setVisibility(View.GONE);
        }
        progressBar.setVisibility(View.GONE);
        if (search_et.getText().toString().length() != 0) {
            adapter.search(search_et.getText().toString());
        }
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.work_name_tv, () ->
                Utils.showContentDialog(context, requireArguments().getString("work_name", ""))
        );

        actionsMap.put(R.id.proceed_btn, () -> {
            if ((selectedBOQMap != null && selectedBOQMap.size() > 0) || boqIdsList != null) {
                ArrayList<String> selectedBOQList = new ArrayList<>(selectedBOQMap.values());
                ArrayList<String> aliaseNamesOfBoq = new ArrayList<>(aliasNamesOfBoq.values());
                ArrayList<String> boqItemDescriptions = new ArrayList<>(this.boqItemDescriptions.values());
                ArrayList<String> uoms = new ArrayList<>(this.uoms.values());
                ArrayList<String> boqItemIds = new ArrayList<>(boqsItemIds.values());

                Bundle bundle = new Bundle();
                bundle.putStringArrayList("boq_list", selectedBOQList);
                bundle.putStringArrayList("alias_names_of_boq", aliaseNamesOfBoq);
                bundle.putStringArrayList("boq_item_descriptions", boqItemDescriptions);
                bundle.putStringArrayList("uoms", uoms);
                bundle.putStringArrayList("boq_item_ids", boqItemIds);
                bundle.putString("work_id", workId);
                bundle.putString("win_code", winCode);
                bundle.putString("work_name", workName);

                Fragment fragment = new DPRFormFragment();
                FragmentManager manager = requireActivity().getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            } else {
                Toast.makeText(getActivity(), getString(R.string.boq_req), Toast.LENGTH_SHORT).show();
            }
        });

        actionsMap.put(R.id.filter_fab, () -> {
            Fragment fragment = new DPRStatusListFragment();
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            Bundle bundle = new Bundle();
            bundle.putString("work_id", workId);
            bundle.putString("win_code", winCode);
            bundle.putString("work_name", workName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }



    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        if (enableEditability != null && !enableEditability[position]) {
            return;
        }

        CheckedTextView boqNumber_ctv = v.findViewById(R.id.boq_alias_ctv);
        if (boqNumber_ctv != null) {
            if (!adapter.checkBoxStates[position]) {
                adapter.checkBoxStates[position] = true;
                selectedBOQMap.put(position, ((BOQListEntity) l.getItemAtPosition(position)).getId());
                aliasNamesOfBoq.put(position, ((BOQListEntity) l.getItemAtPosition(position)).getAliasName());
                boqItemDescriptions.put(position, ((BOQListEntity) l.getItemAtPosition(position)).getItemDescription());
                uoms.put(position, ((BOQListEntity) l.getItemAtPosition(position)).getUomName());
                boqsItemIds.put(position, ((BOQListEntity) l.getItemAtPosition(position)).getBoqItemNumber());
                Log.w("FragBOQList", "added");
            } else {
                adapter.checkBoxStates[position] = false;
                selectedBOQMap.remove(position);
                aliasNamesOfBoq.remove(position);
                boqItemDescriptions.remove(position);
                uoms.remove(position);
                boqsItemIds.remove(position);
                Log.w("FragBOQList", "removed");
            }
            boqNumber_ctv.setChecked(adapter.checkBoxStates[position]);
        }
    }
}
