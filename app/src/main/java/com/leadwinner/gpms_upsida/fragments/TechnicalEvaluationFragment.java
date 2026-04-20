package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.adapters.TechnicalEvaluationContractorAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationParentEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TechnicalEvaluationFragment extends Fragment implements Toolbar.OnMenuItemClickListener, View.OnClickListener {

    private View rootView;
    private Context context;
    private ProcurementEntity workDetails;
    private ArrayList<ProcurementEntity> contractorList;
    private ArrayList<ProcurementEntity> historyList;
    private ProgressBar progressBar;
    private String procurementId, winCode;
    TechnicalEvaluationContractorAdapter adapter;
    RecyclerView rv_contractor_list;
    private TextView submitted_by_tv;
    private TextView next_approver_tv;
    private LinearLayout forward_ll;
    private Spinner designation_spn, employee_spn, revert_employee_spn;
    private String selectedDesignationId = null;
    private String employeeId = "-1";
    private String toEmpdesignationName = " - ";
    private String toEmpName = " - ";
    private DesignationParentEntity designationParentEntity = null;
    private List<EmployeNamesListEntity> employeeNamesList = null;
    private ImageView checked_tick_mark_iv;
    private ImageView resubmit_tick_mark_iv;
    private ImageView reject_tick_mark_iv;
    private ImageView non_relavent_tick_mark_iv;
    public static ArrayList<String> removableList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        context = getContext();
        rootView = inflater.inflate(R.layout.procurement_technical_evaluation, null);

        initializeData();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getProcurmentDetailsForView();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }


        return rootView;
    }

    private void initializeData() {

        procurementId = getArguments().getString("procurement_id");
        winCode = getArguments().getString("win_code");

        submitted_by_tv = (TextView) rootView.findViewById(R.id.submitted_by_tv);
        next_approver_tv = (TextView) rootView.findViewById(R.id.next_approver_tv);
        rv_contractor_list = (RecyclerView) rootView.findViewById(R.id.rv_contractor_list);
        forward_ll = (LinearLayout) rootView.findViewById(R.id.forward_ll);

        designation_spn = (Spinner) rootView.findViewById(R.id.designation_spinner);
        employee_spn = (Spinner) rootView.findViewById(R.id.employee_spinner);
        revert_employee_spn = (Spinner) rootView.findViewById(R.id.revert_employee_spinner);

        checked_tick_mark_iv = (ImageView) rootView.findViewById(R.id.checked_tick_mark_iv);
        resubmit_tick_mark_iv = (ImageView) rootView.findViewById(R.id.resubmit_tick_mark_iv);
        reject_tick_mark_iv = (ImageView) rootView.findViewById(R.id.reject_tick_mark_iv);


        ImageView forward_circle_iv = (ImageView) rootView.findViewById(R.id.forward_iv);
        ImageView approve_circle_iv = (ImageView) rootView.findViewById(R.id.approve_iv);
        ImageView reject_circle_iv = (ImageView) rootView.findViewById(R.id.reject_iv);

        ImageView engineering_signature_iv = (ImageView) rootView.findViewById(R.id.engg_signature_iv);
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (loginDetails.getDesignationId() == 14) {
            approve_circle_iv.setVisibility(View.VISIBLE);
            resubmit_tick_mark_iv.setVisibility(View.VISIBLE);
        } else {
            approve_circle_iv.setVisibility(View.GONE);
            resubmit_tick_mark_iv.setVisibility(View.GONE);
        }
        engineering_signature_iv.setOnClickListener(this);
        forward_circle_iv.setOnClickListener(this);
        approve_circle_iv.setOnClickListener(this);
        reject_circle_iv.setOnClickListener(this);

    }


    private void getProcurmentDetailsForView() {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getProcurementTechEvaluation(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.code() == Utils.OK) {
                    JsonObject object = response.body().getAsJsonObject();
                    JsonElement workInfo = object.get("info");
                    JsonElement contractor_list = object.get("contractorSelectionProcessEntities");
                    JsonElement history_list = object.get("contractorSelectionProcessHistoryEntities");

                    Gson gson = new Gson();
                    workDetails = gson.fromJson(workInfo, ProcurementEntity.class);

                    Type listType = new TypeToken<List<ProcurementEntity>>() {
                    }.getType();

                    contractorList = new Gson().fromJson(contractor_list, listType);
                    historyList = new Gson().fromJson(history_list, listType);

                    if (workDetails != null) {
                        populateData();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                //   Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    private void populateData() {

        if (contractorList != null && contractorList.size() > 0) {
            adapter = new TechnicalEvaluationContractorAdapter(contractorList, context);
            RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(context);
            rv_contractor_list.setLayoutManager(mLayoutManager);
            rv_contractor_list.setItemAnimator(new DefaultItemAnimator());
            rv_contractor_list.setAdapter(adapter);
            DividerItemDecoration itemDecorator = new DividerItemDecoration(context, DividerItemDecoration.VERTICAL);
            itemDecorator.setDrawable(ContextCompat.getDrawable(context, R.drawable.divider));
            rv_contractor_list.addItemDecoration(itemDecorator);
        }

        submitted_by_tv.setText("" + workDetails.getCurrentApproverName());
        next_approver_tv.setText("" + workDetails.getNextApproverName());

        //    getEmployeeDesignationList();

    }

    private void getEmployeeDesignationList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getDesignationsToDropDown();
        } else {
            Toast.makeText(getActivity(),
                            getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    public void getDesignationsToDropDown() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setRequiredOtherDetails(false);
        mobileRequestEntity.setSanctionType("1");
        apiService.getDesignationsForAsn(mobileRequestEntity).enqueue(new Callback<DesignationParentEntity>() {
            @Override
            public void onResponse(Call<DesignationParentEntity> call, Response<DesignationParentEntity> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    designationParentEntity = response.body();
                    if (designationParentEntity != null) {
                        populateDesignationListToSpinner();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<DesignationParentEntity> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());

            }
        });
    }


    /**
     * Assigning Employee Designation  info to Spinner when he select Checked Button
     * *
     */
    private void populateDesignationListToSpinner() {
        final List<String> designationsList = new ArrayList<>();
        designationsList.add("Select Designation");
        final List<String> idList = new ArrayList<>();
        idList.add("-1");
        for (DesignationEntity entity : designationParentEntity.getDesignations()) {
            designationsList.add(entity.getName());
            idList.add(entity.getId());
        }
        CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, designationsList);

        // ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item_for_asn_tsn, designationsList);
        designation_spn.setAdapter(adapter);
        designation_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                selectedDesignationId = idList.get(position);
                if (position != 0) {
                    getEmployeeNameList();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
    }

    /**
     * Assigning Employee name  info to Spinner when he select designation in above spinner
     * *
     */
    private void getEmployeeNameList() {
        Log.w("empid", "id" + selectedDesignationId);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getEmployessToDropDown();
        } else {
            Toast.makeText(getActivity(),
                            getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }


    public void getEmployessToDropDown() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, selectedDesignationId);
        mobileRequestEntity.setWinCode(winCode);
        apiService.getEmployeesForAsn(mobileRequestEntity).enqueue(new Callback<List<EmployeNamesListEntity>>() {
            @Override
            public void onResponse(Call<List<EmployeNamesListEntity>> call, Response<List<EmployeNamesListEntity>> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    employeeNamesList = response.body();
                    if (employeeNamesList != null) {
                        populateEmployeeNamesList();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<EmployeNamesListEntity>> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });

    }


    /*
     *   passing Emp names,id,designation to ArrayList. From arrayList we fetching info on Selected position assiging to variables
     *  toEmpName,toEmpdesignationName,employeeId
     * **/
    private void populateEmployeeNamesList() {
        final List<String> namesList = new ArrayList<>();
        namesList.add("Select Employee");
        final List<String> employeeIdList = new ArrayList<>();
        employeeIdList.add("-1");
        final List<String> empDesignationList = new ArrayList<>();
        empDesignationList.add("Select designation");
        for (EmployeNamesListEntity entity : employeeNamesList) {
            namesList.add(entity.getEmployeeName());
            employeeIdList.add(entity.getEmployeeDesignationId());
            empDesignationList.add(entity.getDesignation());
        }
        CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, namesList);

        // ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item_for_asn_tsn, namesList);
        employee_spn.setAdapter(adapter);


        employee_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                toEmpName = namesList.get(position);
                toEmpdesignationName = empDesignationList.get(position);
                employeeId = employeeIdList.get(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
    }

    @Override
    public void onStart() {
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.approval_log_eprocurement_menu);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        super.onStart();
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        super.onStop();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {

        Bundle bundle = new Bundle();
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            if (loginDetails.isAdmin() || loginDetails.isSuperAdmin()) {
                Toast.makeText(context, "" + getResources().getString(R.string.permission_denied_asn), Toast.LENGTH_SHORT).show();
            } else {
                bundle.putSerializable("history_list", historyList);
                DialogFragment historyListFragment = ProcurementLogFragment.newInstance();
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                historyListFragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction1 = manager.beginTransaction();
                historyListFragment.show(fragmentTransaction1, "Dialog");
            }
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }

        return false;
    }

    @Override
    public void onClick(View view) {
        int viewId = view.getId();

        if (viewId == R.id.checked_iv) {
            employeeId = "-1";
            getEmployeeDesignationList();

    /* selection_LL.setVisibility(View.VISIBLE);
    comment_ll.setVisibility(View.VISIBLE);
    revert_ll.setVisibility(View.GONE); */

            checked_tick_mark_iv.setVisibility(View.VISIBLE);
            resubmit_tick_mark_iv.setVisibility(View.GONE);
            reject_tick_mark_iv.setVisibility(View.GONE);
            non_relavent_tick_mark_iv.setVisibility(View.GONE);

        } else if (viewId == R.id.non_relevent_iv) {
            employeeId = "-1";
            getEmployeeDesignationList();

    /* selection_LL.setVisibility(View.GONE);
    revert_ll.setVisibility(View.VISIBLE);
    comment_ll.setVisibility(View.VISIBLE); */

            checked_tick_mark_iv.setVisibility(View.GONE);
            resubmit_tick_mark_iv.setVisibility(View.GONE);
            reject_tick_mark_iv.setVisibility(View.GONE);
            non_relavent_tick_mark_iv.setVisibility(View.VISIBLE);

        } else if (viewId == R.id.engg_signature_iv) {
            Intent intent = new Intent(context, SignatureActivity.class);
            startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
        }

// Uncomment if needed
/* else if (viewId == R.id.submit_btn) {
    submit_btn.setEnabled(false);
    if (Utils.checkForNetworkConnectivity(getActivity())) {
        getValidateData();
    } else {
        Toast.makeText(getActivity(),
                getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                .show();
        submit_btn.setEnabled(true);
    }
} */

    }
}
