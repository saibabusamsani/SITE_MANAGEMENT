package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.PorterDuff;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.FunctionariesDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneDAO;
import com.leadwinner.gpms_upsida.dao.UnapprovedBOQDAO;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 30/11/2016.
 */
public class BOQCreateFragment extends Fragment implements View.OnClickListener,
        AdapterView.OnItemSelectedListener, FragmentAlertDialog.ConfirmSubmissionListener {

    View view;
    List<String> uomsList;
    private LinearLayout MainContainer;
    private EditText boqAliasEt;
    private EditText itemDescriptionEt;
    private EditText quantityEt;
    private EditText unitsEt;
    private EditText rateEt;
    private EditText approvedAmountEt;
    private Spinner uomSp;
    private Spinner milestoneSp;
    private Button submitBtn;
    private String winCode;
    private String boqItemNumber;
    private Context context;
    private BOQEntity boqEntity;
    private double rate, quantity;
    private int units = 1;
    private List<MilestoneEntity> milestonesEntityList;
    private GPMSApplication application;
    private WorkEntity workEntity;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_boq_create, container, false);
        boqAliasEt =  rootView.findViewById(R.id.boq_alias_et);
        itemDescriptionEt = rootView.findViewById(R.id.description_et);
        quantityEt = rootView.findViewById(R.id.quantity_et);
        unitsEt =  rootView.findViewById(R.id.units_et);
        rateEt =  rootView.findViewById(R.id.rate_et);
        approvedAmountEt = rootView.findViewById(R.id.approved_amount_et);
        uomSp = rootView.findViewById(R.id.uom_sp);
        milestoneSp = rootView.findViewById(R.id.milestone_sp);
        submitBtn = rootView.findViewById(R.id.submit_btn);
        MainContainer =  rootView.findViewById(R.id.layout_root);

        context = getActivity();
        ((MainActivity) context).setToolbarTitle(SPHelper.getSP(context, "newBoqLabel"));

        uomsList = UomDAO.getUoms(context);
        uomsList.add(0, "Select UOM");
        ArrayAdapter<String> uomAdapter = new ArrayAdapter<String>(context, R.layout.spinner_item, uomsList);
        uomSp.setAdapter(uomAdapter);
        uomSp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

        winCode = getArguments().getString("win_code");
        ContentResolver resolver = context.getContentResolver();
        workEntity = WorkDAO.loadWorkDetails(winCode, context);
        boqEntity = new BOQEntity();

        populateData();
        uomSp.setOnItemSelectedListener(this);
        milestoneSp.setOnItemSelectedListener(this);
        submitBtn.setOnClickListener(this);
        calculateAmount();

        application = (GPMSApplication) getActivity().getApplication();
        if (getArguments() != null && getArguments().containsKey("nextApproverEmpId")) {
         //   String nextapproverEmpId = getArguments().getString("nextApproverEmpId");
        }
        return rootView;
    }

    private void populateData() {
        //Milestones List
        milestonesEntityList = MilestoneDAO.loadMilestonesForBOQMapping(context,winCode);
        List<String> milestonesList = new ArrayList<>(milestonesEntityList.size());
        milestonesList.add(getString(R.string.select));
        for (MilestoneEntity entity : milestonesEntityList) {
            milestonesList.add(entity.getMilestoneName());
        }

        ArrayAdapter<String> milestoneSpinnerAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, milestonesList);
        milestoneSp.setAdapter(milestoneSpinnerAdapter);
        milestoneSp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

        /*
         * We are getting Functionaries Ids from WorkList entity and getting Fuctionary details by passing Each Id
         * */
        List<String> functonariesIdList = workEntity.getFunctionaries();
        /*
         * We should not show current emp in next approver List. so we are removing Emp Id from List
         * */
        functonariesIdList.remove(Utils.getLoginDetails(context).getEmployeeDesignationId());
        List<FunctionariesEntity> functionariesEntityList = new ArrayList<>();
        FunctionariesEntity functionariesEntity;
        for (String ids : functonariesIdList) {
            functionariesEntity = FunctionariesDAO.getFunctionaries(context, ids);
            functionariesEntityList.add(functionariesEntity);

        }
        List<String> functionariesList = new ArrayList<>(functionariesEntityList.size());
        functionariesList.add(getString(R.string.select));
        for (FunctionariesEntity entity : functionariesEntityList) {
            functionariesList.add(entity.getEmployeeName() + " ( " + entity.getDesignation() + " )");
        }
        if (getArguments() != null) {
            if (getArguments().containsKey("isFromApprovalList")
                    || getArguments().containsKey("isFromEdit")) {
                boqItemNumber = getArguments().getString("boqItemNumber");
                getNewBOQDetails();
            } else if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.NEW_BOQ.name())) {
                view = CreateApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.NEW_BOQ.name(), winCode, 0, (ViewGroup) MainContainer, 2, "SUBMIT");
            }
        }


    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.submit_btn) {
            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.NEW_BOQ.name()) && !submitBtn.getText().toString().equals("UPDATE")) {


                final EditText comments_et = (EditText) view.findViewById(R.id.comments_et);
                ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData(winCode, Utils.MODULES.NEW_BOQ.name(), context, comments_et);
                if (approvalFlowSubmissionEntity != null) {
                    boqEntity.setNextApproverEmployeeId(approvalFlowSubmissionEntity.getNextApproverEmployeeId());
                    boqEntity.setComments(approvalFlowSubmissionEntity.getComments());
                    validateEntries();
                }

            } else {
                validateEntries();
            }

            //  validateEntries();
        }
    }

    private void validateEntries() {
        String aliasName = boqAliasEt.getText().toString();
        String rate = rateEt.getText().toString();
        String units = unitsEt.getText().toString();
        String quantity = quantityEt.getText().toString();
        String description = itemDescriptionEt.getText().toString();

        if (Validation.isValidText(aliasName)) {
            boqEntity.setShortName(aliasName);
        } else {
            Toast.makeText(context, getString(R.string.alias_name_req), Toast.LENGTH_LONG).show();
            return;
        }

        if (Validation.isValidQuantity(rate)) {
            boqEntity.setApprovedRate(Double.parseDouble(rate));
        } else {
            Toast.makeText(context, getString(R.string.rate_req), Toast.LENGTH_LONG).show();
            return;
        }

        if (Validation.isValidQuantity(units)) {
            boqEntity.setUnits(Integer.parseInt(units));
        } else {
            unitsEt.setText("1");
            boqEntity.setUnits(1);
        }

        if (Validation.isValidQuantity(quantity)) {
            boqEntity.setApprovedQuantity(Float.parseFloat(quantity));
        } else {
            Toast.makeText(context, getString(R.string.quantity_req), Toast.LENGTH_LONG).show();
            return;
        }

        if (Validation.isValidText(description)) {
            boqEntity.setItemDescription(description);
        } else {
            Toast.makeText(context, getString(R.string.description_req), Toast.LENGTH_LONG).show();
            return;
        }

        /*if (nextApprover_sp.getSelectedItemPosition() == 0) {
            Toast.makeText(context, getString(R.string.toast_next_approver), Toast.LENGTH_LONG).show();
            return;
        } else {
            boqEntity.setNextApproverId(functionariesEntityList.get(nextApprover_sp.getSelectedItemPosition() - 1).getId());
        }
*/
        if (milestoneSp.getSelectedItemPosition() != 0) {
            boqEntity.setMilestoneNumber(milestonesEntityList.get(milestoneSp.getSelectedItemPosition() - 1).getMilestoneNumber());
        } else {
            boqEntity.setMilestoneNumber(null);
        }
        if (uomSp.getSelectedItemPosition() != 0) {
            boqEntity.setUomName((String) uomSp.getSelectedItem());

        } else {
            Toast.makeText(context, getString(R.string.select_uoms), Toast.LENGTH_SHORT).show();
            return;
        }

        // boqEntity.setUomId(uomSp.getSelectedItemPosition() + 1);
        boqEntity.setApprovedAmount(calculateAmount());

        /*if (!enggSignatureCaptured) {
            Toast.makeText(context, getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }*/

        if (!LocationAlertUtils.isLocationEnabled(context)) {
            ((MainActivity) getActivity()).showGPSAlert();
            return;
        }

        boqEntity.setCreatedAt(new Date().getTime());
        boqEntity.setWinCode(winCode);
        boqEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_BOQ_CREATION));
        boqEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());
        boqEntity.setCreatedBy(SPHelper.getSP(context, "empDesgId"));
        Location location = ((MainActivity) getActivity()).getLastLocation();
        if (location != null) {
            boqEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }
        showConfirmationDialog(getString(R.string.confirmation_message_submit));
    }

    private void showConfirmationDialog(String confirmationMsg) {
        Log.w("BOQCreateFrag", boqEntity.toString());
        submitBtn.setEnabled(false);
       /* FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();*/
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(confirmationMsg, BOQCreateFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            if (submitBtn.getText().toString().equals("UPDATE")) {
                updateNewBOQ();
            } else if (NetworkConnectivityUtils.checkForNetworkConnectivity(context) && Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.NEW_BOQ.name()) && !submitBtn.getText().toString().equals("UPDATE")) {

                sendNewBOQ();

            } else {
                new SendBOQApprovalStatusTask().execute();
            }
        } else {
            submitBtn.setEnabled(true);
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    private double calculateAmount() {
        if (units == 0) {
            Toast.makeText(context, getString(R.string.units_req), Toast.LENGTH_LONG).show();
            units = 1;
            unitsEt.setText("1");
        }
        double amount = (rate / units) * quantity;
        approvedAmountEt.setText(Utils.getAmount(amount));
        return amount;
    }

    @Override
    public void onResume() {
        super.onResume();
        rateEt.addTextChangedListener(new GenericTextWatcher(rateEt));
        unitsEt.addTextChangedListener(new GenericTextWatcher(unitsEt));
        quantityEt.addTextChangedListener(new GenericTextWatcher(quantityEt));
    }

    @Override
    public void onPause() {
        super.onPause();
        rateEt.removeTextChangedListener(new GenericTextWatcher(rateEt));
        unitsEt.removeTextChangedListener(new GenericTextWatcher(unitsEt));
        quantityEt.removeTextChangedListener(new GenericTextWatcher(quantityEt));
    }

    private void sendNewBOQ() {
        List<BOQEntity> boqList = new ArrayList<>();
        boqList.add(boqEntity);
        if (boqList.isEmpty()) {
            return;
        }

        try {

            APIService apiService = ApiUtils.getAPIService();
            final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(boqList));
            mobileRequestEntity.setNewBoqAbbrevation("" + SPHelper.getSP(context, "newBoqAbbrevation"));
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                apiService.sendOfflineBOQ(mobileRequestEntity).enqueue(new Callback<List<BOQEntity>>() {
                    @Override
                    public void onResponse(Call<List<BOQEntity>> call, Response<List<BOQEntity>> response) {
                        //           Log.w("Http", "" + response.toString());

                        if (response.code() == Utils.CREATED) {
                            submitBtn.setEnabled(true);

                            Toast.makeText(context, getString(R.string.submitted), Toast.LENGTH_SHORT).show();
                            getFragmentManager().popBackStackImmediate();

                        } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                            Utils.saveTransferredData(context, response.body().toString());
                        } else if (response.code() == Utils.UNAUTHORISED) {
                            String msg = "Session expired";
                            try {
                                msg = response.errorBody().string();
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, "" + msg);
                        } else {
                            submitBtn.setEnabled(true);
                            Toast.makeText(context,
                                    context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                    .show();

                        }
                    }

                    @Override
                    public void onFailure(Call<List<BOQEntity>> call, Throwable t) {
                        //   Log.w("Http", "" + t.toString());
                        submitBtn.setEnabled(true);

                        Toast.makeText(context,
                                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            } else {
                submitBtn.setEnabled(true);

                Toast.makeText(context,
                        context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();

            }
        } catch (Exception e) {
            submitBtn.setEnabled(true);
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

    private void updateNewBOQ() {
        List<BOQEntity> boqList = new ArrayList<>();
        boqEntity.setBoqItemNumber(boqItemNumber);
        boqList.add(boqEntity);
        if (boqList.isEmpty()) {
            return;
        }

        try {

            APIService apiService = ApiUtils.getAPIService();
            final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(boqList));
            mobileRequestEntity.setNewBoqAbbrevation("" + SPHelper.getSP(context, "newBoqAbbrevation"));

            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

                apiService.updateNewBOQ(mobileRequestEntity).enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(Call<Void> call, Response<Void> response) {
                        //           Log.w("Http", "" + response.toString());

                        if (response.code() == Utils.CREATED) {
                            submitBtn.setEnabled(true);

                            Toast.makeText(context, getString(R.string.submitted), Toast.LENGTH_SHORT).show();
                            getFragmentManager().popBackStackImmediate();

                        } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                            Utils.saveTransferredData(context, response.body().toString());
                        } else if (response.code() == Utils.UNAUTHORISED) {
                            String msg = "Session expired";
                            try {
                                msg = response.errorBody().string();
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, "" + msg);
                        } else {
                            submitBtn.setEnabled(true);
                            Toast.makeText(context,
                                    context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                    .show();

                        }
                    }

                    @Override
                    public void onFailure(Call<Void> call, Throwable t) {
                        //   Log.w("Http", "" + t.toString());
                        submitBtn.setEnabled(true);

                        Toast.makeText(context,
                                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            } else {
                submitBtn.setEnabled(true);

                Toast.makeText(context,
                        context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();

            }
        } catch (Exception e) {
            submitBtn.setEnabled(true);
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

    private void getNewBOQDetails() {

        try {

            APIService apiService = ApiUtils.getAPIService();
            final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, boqItemNumber);
            mobileRequestEntity.setWinCode(winCode);
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

                apiService.getBOQDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
                    @SuppressLint("SetTextI18n")
                    @Override
                    public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                        //           Log.w("Http", "" + response.toString());

                        if (response.code() == Utils.OK) {
                            submitBtn.setEnabled(true);


                            BOQEntity boqEntity = new Gson().fromJson(response.body().getAsJsonObject().get("boqDetails").getAsJsonObject(), new TypeToken<BOQEntity>() {
                            }.getType());

                            boqAliasEt.setText(boqEntity.getAliasName());
                            itemDescriptionEt.setText(boqEntity.getItemDescription());
                            quantityEt.setText(MessageFormat.format("{0}", boqEntity.getApprovedQuantity()));
                            unitsEt.setText(MessageFormat.format("{0}", boqEntity.getUnits()));
                            rateEt.setText(""+boqEntity.getApprovedRate());
                            approvedAmountEt.setText(MessageFormat.format("{0}", boqEntity.getApprovedAmount()));
                            uomSp.setSelection(uomsList.indexOf(boqEntity.getUomName()));
                            submitBtn.setVisibility(View.GONE);
                            ((MainActivity) context).setReferenceNumber(boqItemNumber);

                            if (getArguments() != null && getArguments().containsKey("isFromEdit")) {
                                submitBtn.setVisibility(View.VISIBLE);
                                submitBtn.setText("UPDATE");
                                enableForm();

                            } else if (boqEntity.getNextApproverEmployeeId() != null && boqEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId()) &&
                                    !boqEntity.getCurrentStatus().equals("APPROVED") &&
                                    Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.NEW_BOQ.name())) {
                                disableForm();
                                ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.NEW_BOQ.name(), winCode, 0, (ViewGroup) MainContainer, 1, "SUBMIT");
                            }

                            if (boqEntity.getNextApproverEmployeeId() != null &&
                                    !boqEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId()) &&
                                    Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.NEW_BOQ.name())) {
                                if (getArguments().containsKey("isFromApprovalList")) {
                                    disableForm();
                                }

                            } else if (getArguments() != null && !getArguments().containsKey("isFromEdit")) {
                                disableForm();

                            }


                        } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                            Utils.saveTransferredData(context, response.body().toString());
                        } else if (response.code() == Utils.UNAUTHORISED) {
                            String msg = "Session expired";
                            try {
                                msg = response.errorBody().string();
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, "" + msg);
                        } else {
                            submitBtn.setEnabled(true);
                            Toast.makeText(context,
                                    context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                    .show();

                        }
                    }

                    @Override
                    public void onFailure(Call<JsonElement> call, Throwable t) {
                        //   Log.w("Http", "" + t.toString());
                        submitBtn.setEnabled(true);

                        Toast.makeText(context,
                                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            } else {
                submitBtn.setEnabled(true);

                Toast.makeText(context,
                        context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();

            }
        } catch (Exception e) {
            submitBtn.setEnabled(true);
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

    public void disableForm() {
        boqAliasEt.setEnabled(false);
        itemDescriptionEt.setEnabled(false);
        quantityEt.setEnabled(false);
        rateEt.setEnabled(false);
        uomSp.setEnabled(false);
        unitsEt.setEnabled(false);
    }

    public void enableForm() {
        boqAliasEt.setEnabled(true);
        itemDescriptionEt.setEnabled(true);
        quantityEt.setEnabled(true);
        rateEt.setEnabled(true);
        uomSp.setEnabled(true);
        unitsEt.setEnabled(true);
    }

    @SuppressLint("StaticFieldLeak")
    private class SendBOQApprovalStatusTask extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            //if (context!=null) progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {
            UnapprovedBOQDAO.saveNewBOQ(context, boqEntity);
            application.requestForcedSync();
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            //  if (progressDialog!=null && progressDialog.isShowing())progressDialog.dismiss();
            Toast.makeText(context, getString(R.string.submitted), Toast.LENGTH_SHORT).show();

            getActivity().getSupportFragmentManager().popBackStackImmediate();
        }
    }


    private class GenericTextWatcher implements TextWatcher {

        private final View view;

        private GenericTextWatcher(View view) {
            this.view = view;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        @Override
        public void afterTextChanged(Editable s) {
            int id = view.getId();
            if (id == R.id.rate_et) {
                if (s.toString().isEmpty()) {
                    rate = 0;
                } else {
                    rate = Double.parseDouble(s.toString());
                }
            } else if (id == R.id.units_et) {
                if (s.toString().isEmpty()) {
                    units = 1;
                } else {
                    units = Integer.parseInt(s.toString());
                }
            } else if (id == R.id.quantity_et) {
                if (s.toString().isEmpty()) {
                    quantity = 0;
                } else {
                    quantity = Double.parseDouble(s.toString());
                }
            }
            calculateAmount();
        }
    }


}
