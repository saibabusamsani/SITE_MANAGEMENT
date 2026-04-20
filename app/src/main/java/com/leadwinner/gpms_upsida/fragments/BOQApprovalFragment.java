package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BOQApprovalFunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 30/11/2016.
 */
public class BOQApprovalFragment extends Fragment implements View.OnClickListener,
        AdapterView.OnItemSelectedListener, FragmentAlertDialog.ConfirmSubmissionListener {

    private TextView boqAlias_tv, itemDescription_tv;
    private EditText quantity_et, units_et, rate_et, approvedAmount_et, comments_et, milestone_et;
    private Spinner milestone_sp, nextApprover_sp;
    private Button verify_btn, approve_btn;
    private String boq_item_no;
    private Context context;
    private BOQEntity boqEntity;
    private ProgressDialog dialog;
    APIService apiService;
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_boq_approval, container, false);
        boqAlias_tv = (TextView) rootView.findViewById(R.id.boq_alias_tv);
        itemDescription_tv = (TextView) rootView.findViewById(R.id.item_description_tv);
        milestone_et = (EditText) rootView.findViewById(R.id.milestone_et);
        quantity_et = (EditText) rootView.findViewById(R.id.quantity_et);
        units_et = (EditText) rootView.findViewById(R.id.units_et);
        rate_et = (EditText) rootView.findViewById(R.id.rate_et);
        approvedAmount_et = (EditText) rootView.findViewById(R.id.approved_amount_et);
        comments_et = (EditText) rootView.findViewById(R.id.comments_et);
        milestone_sp = (Spinner) rootView.findViewById(R.id.milestone_sp);
        nextApprover_sp = (Spinner) rootView.findViewById(R.id.next_approver_sp);
        verify_btn = (Button) rootView.findViewById(R.id.verify_btn);
        approve_btn = (Button) rootView.findViewById(R.id.approve_btn);
        apiService = ApiUtils.getAPIService();
        context = getActivity();
        boq_item_no = getArguments().getString("boq_item_no", null);
        if (boq_item_no != null) {
            getBOQDetails();
        }

        milestone_sp.setOnItemSelectedListener(this);
        nextApprover_sp.setOnItemSelectedListener(this);
        verify_btn.setOnClickListener(this);
        approve_btn.setOnClickListener(this);
        return rootView;
    }

    private void getBOQDetails() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
          /*  getBOQDetailsTask = new GetBOQDetailsTask();
            getBOQDetailsTask.execute();*/
            getBOQDetailsData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getBOQDetailsData() {
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, boq_item_no);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        dialog.setCancelable(false);
        apiService.getNewBOQDetails(mobileRequestEntity).enqueue(new Callback<BOQEntity>() {
            @Override
            public void onResponse(Call<BOQEntity> call, Response<BOQEntity> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    boqEntity = response.body();
                    if (boqEntity != null && isAdded()) {
                        populateData();

                        verify_btn.setEnabled(true);
                        approve_btn.setEnabled(true);
                    }

                } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                    Utils.saveTransferredData(context, response.body().toString());
                }  else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<BOQEntity> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    //populate data to the respective fields
    private void populateData() {

        boqAlias_tv.setText(boqEntity.getAliasName());
        itemDescription_tv.setText(boqEntity.getItemDescription());
        units_et.setText(boqEntity.getUnits() + " " + boqEntity.getUomName());
        quantity_et.setText(Utils.getQuantity(boqEntity.getApprovedQuantity()));
        rate_et.setText(Utils.getAmount(boqEntity.getApprovedRate()));

        double approvedAmount = (boqEntity.getApprovedRate() / boqEntity.getUnits()) * boqEntity.getApprovedQuantity();
        approvedAmount_et.setText(Utils.getAmount(Math.round(approvedAmount)));

        if (boqEntity.getMilestoneName() != null) {
            milestone_et.setText(boqEntity.getMilestoneName());
            milestone_sp.setVisibility(View.GONE);
        } else {
            //Milestones List
            List<String> milestonesList = new ArrayList<>(boqEntity.getMilestonesList().size());
            milestonesList.add(getString(R.string.select));
            for (MilestoneEntity entity : boqEntity.getMilestonesList()) {
                milestonesList.add(entity.getMilestoneName());
            }
            ArrayAdapter<String> milestoneSpinnerAdapter = new ArrayAdapter<>(getActivity(), R.layout.spinner_item, milestonesList);
            milestone_sp.setAdapter(milestoneSpinnerAdapter);
            milestone_sp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);
            milestone_et.setVisibility(View.GONE);
        }

        //Functionaries List
        List<String> functionariesList = new ArrayList<>(boqEntity.getFunctionaries().size());
        functionariesList.add(getString(R.string.select));
        for (BOQApprovalFunctionariesEntity entity : boqEntity.getFunctionaries()) {
            functionariesList.add(entity.getEmployeeName() + " " + " ( " + entity.getDesignation() + " )");
        }
        ArrayAdapter<String> nextApproverSpinnerAdapter = new ArrayAdapter<>(getActivity(), R.layout.spinner_item, functionariesList);
        nextApprover_sp.setAdapter(nextApproverSpinnerAdapter);
        nextApprover_sp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);
    }

    @Override
    public void onClick(View v) {
        AtomicReference<String> confirmationMsg = new AtomicReference<>(getString(R.string.confirmation_message_submit));

        // Map to associate view IDs with actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        actionsMap.put(R.id.verify_btn, () -> {
            if (nextApprover_sp.getSelectedItemPosition() == 0) {
                Toast.makeText(context, getString(R.string.toast_next_approver), Toast.LENGTH_LONG).show();
                return;
            }
            boqEntity.setNextApproverId(boqEntity.getFunctionaries()
                    .get(nextApprover_sp.getSelectedItemPosition() - 1)
                    .getEmployeeDesignationId());
            boqEntity.setNewBOQApprovalStatus(Utils.STATUS_VERIFIED);
        });

        actionsMap.put(R.id.approve_btn, () -> {
            nextApprover_sp.setSelection(0);
            boqEntity.setNextApproverId(null);
            boqEntity.setNewBOQApprovalStatus(Utils.STATUS_APPROVED);
            confirmationMsg.set(getString(R.string.confirmation_message_approve));
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            Toast.makeText(context, "Action not defined for this view", Toast.LENGTH_SHORT).show();
            return;
        }

        // Common logic after the switch/map actions
        if (milestone_sp.getVisibility() == View.VISIBLE) {
            if (milestone_sp.getSelectedItemPosition() != 0) {
                boqEntity.setMilestoneNumber(boqEntity.getMilestonesList()
                        .get(milestone_sp.getSelectedItemPosition() - 1)
                        .getMilestoneNumber());
            } else {
                boqEntity.setMilestoneNumber(null);
            }
        }

        boqEntity.setComments(comments_et.getText().toString());
        Log.w("BOQAprFrag", "boqEntity : " + boqEntity);
        showConfirmationDialog(confirmationMsg.get());
    }


    private void showConfirmationDialog(String confirmationMsg) {
       /* FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();*/
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(confirmationMsg, BOQApprovalFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                //new SendBOQApprovalStatusTask().execute();
                sendBOQApprovalStatus();
            } else {
                Toast.makeText(context,
                        getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
            }
        }
    }

    private void sendBOQApprovalStatus() {
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(boqEntity));
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        dialog.setCancelable(false);
        apiService.sendOfflineData("online/newboqs/statusupdate",mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.CREATED) {
                    Toast.makeText(context, getString(R.string.status_update_success), Toast.LENGTH_SHORT).show();
                    getActivity().getSupportFragmentManager().popBackStackImmediate();
                } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                    Utils.saveTransferredData(context, response.body().toString());
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context, getString(R.string.status_update_fail), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                dialog.dismiss();
                Toast.makeText(context, getString(R.string.status_update_fail), Toast.LENGTH_SHORT).show();
            }
        });
    }


    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }
}
