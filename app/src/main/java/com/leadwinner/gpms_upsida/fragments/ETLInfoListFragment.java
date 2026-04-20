package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ETLWorksStagesListDetailAdapter;
import com.leadwinner.gpms_upsida.dao.entity.ETLMigratedWorksCountEntity;
import com.leadwinner.gpms_upsida.dao.entity.ETLMigratedWorksStagesDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.EnumUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ETLInfoListFragment extends Fragment implements View.OnClickListener, ETLInfoFilterDialogueFragment.ULBSelected {

    private Context context;
    private TextView total_works_tv;
    private TextView migrated_works_tv;
    private TextView active_works_tv;
    private TextView detailed_estimations_tv;
    private TextView procurements_tv;
    private TextView work_orders_tv;
    private TextView final_stage_tv;
    private TextView table_stages_header;
    private APIService apiService;
    private ETLMigratedWorksCountEntity etlMigratedWorksCountEntity, etlMigratedWorksCountEntityStages;
    private List<ETLMigratedWorksStagesDetailsEntity> etlMigratedWorksStagesDetailsEntities;
    private ListView stages_list;
    private String ulbCodeSt;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.etl_info_list, container, false);
        context = getActivity();
        apiService = ApiUtils.getAPIService();
        total_works_tv = rootView.findViewById(R.id.total_works_tv);
        migrated_works_tv = rootView.findViewById(R.id.migrated_works_tv);
        active_works_tv = rootView.findViewById(R.id.active_works_tv);
        FloatingActionButton filter_fab = rootView.findViewById(R.id.filter_fab);
        detailed_estimations_tv = rootView.findViewById(R.id.detailed_estimations_tv);
        procurements_tv = rootView.findViewById(R.id.procurements_tv);
        work_orders_tv = rootView.findViewById(R.id.work_orders_tv);
        final_stage_tv = rootView.findViewById(R.id.final_stage_tv);
        TextView deTitleTv = rootView.findViewById(R.id.deTitleTv);
        deTitleTv.setText(SPHelper.getSP(context, "detailedEstimateLabelName"));
        TextView tv_total_works = rootView.findViewById(R.id.tv_total_works);
        TextView tv_migrated_works = rootView.findViewById(R.id.tv_migrated_works);
        TextView tv_active_works = rootView.findViewById(R.id.tv_active_works);
        table_stages_header = rootView.findViewById(R.id.table_stages_header);
        stages_list = rootView.findViewById(R.id.stages_list);
        LinearLayout detailed_estimations_ll = rootView.findViewById(R.id.detailed_estimations_ll);
        LinearLayout procurement_ll = rootView.findViewById(R.id.procurement_ll);
        LinearLayout work_order_ll = rootView.findViewById(R.id.work_order_ll);
        LinearLayout final_ll = rootView.findViewById(R.id.final_ll);
        if (Utils.getLoginDetails(context).isSuperAdmin()) {
            filter_fab.show();
        } else {
            filter_fab.hide();
        }
        filter_fab.setOnClickListener(this);
        detailed_estimations_ll.setOnClickListener(this);
        procurement_ll.setOnClickListener(this);
        work_order_ll.setOnClickListener(this);
        final_ll.setOnClickListener(this);
        tv_total_works.setText(MessageFormat.format("Total {0}", SPHelper.getSP(context, "worksLabel")));
        tv_migrated_works.setText(MessageFormat.format("Migrated {0}", SPHelper.getSP(context, "worksLabel")));
        tv_active_works.setText(MessageFormat.format("Active {0}", SPHelper.getSP(context, "worksLabel")));
        getCount();
        return rootView;
    }

    private void getCount() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            LoginResponseEntity  loginResponseEntity=Utils.getLoginDetails(context);
            if(!loginResponseEntity.isSuperAdmin())
            {
                getEtlWorksCount(loginResponseEntity.getUlbCode());
                getWorkStagesCount(loginResponseEntity.getUlbCode());
            }
            else {
                getEtlWorksCount("");
                getWorkStagesCount("");
            }

        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }

    }

    private void getEtlWorksCount(String ulbCode) {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setUlbCode(ulbCode);
        Log.d("ulbCode", "getEtlWorksCount: "+mobileRequestEntity.getUlbCode());
        apiService.getTotalETLMigrationWorks(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        Log.d("response", "EtlWorksCount: "+response.body());
                        etlMigratedWorksCountEntity = new Gson().fromJson(response.body().getAsJsonObject(), new TypeToken<ETLMigratedWorksCountEntity>() {
                        }.getType());
                    }
                    if (etlMigratedWorksCountEntity != null) {
                        total_works_tv.setText(MessageFormat.format("{0}", etlMigratedWorksCountEntity.getTotalWorks()));
                        migrated_works_tv.setText(MessageFormat.format("{0}", etlMigratedWorksCountEntity.getMigratedWorksCriteria()));
                        active_works_tv.setText(MessageFormat.format("{0}", etlMigratedWorksCountEntity.getActiveWorks()));
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });

    }

    private void getWorkStagesCount(String ulbCode) {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,"");
        mobileRequestEntity.setUlbCode(ulbCode);
        Log.d("ulbcode123", "getWorkStagesCount: "+mobileRequestEntity.getUlbCode());
        apiService.getTotalETLMigrationWorksStages(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        Log.d("response", "getWorkStagesCount: "+response.body());
                        etlMigratedWorksCountEntityStages = new Gson().fromJson(response.body().getAsJsonObject(), new TypeToken<ETLMigratedWorksCountEntity>() {
                        }.getType());
                    }
                    if (etlMigratedWorksCountEntityStages != null) {
                        detailed_estimations_tv.setText(MessageFormat.format("{0}", etlMigratedWorksCountEntityStages.getDetailedEstimationStage()));
                        procurements_tv.setText(MessageFormat.format("{0}", etlMigratedWorksCountEntityStages.getProcurementStage()));
                        work_orders_tv.setText(MessageFormat.format("{0}", etlMigratedWorksCountEntityStages.getWorkOrderStage()));
                        final_stage_tv.setText(MessageFormat.format("{0}", etlMigratedWorksCountEntityStages.getFinalStage()));
                    }
                    getDetailsOfStages(EnumUtils.MigrationStages.DETAILED_ESTIMATION.toString());
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });

    }

    private void getDetailsOfStages(String migrationStage) {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, migrationStage);
        mobileRequestEntity.setUlbCode(ulbCodeSt);
        apiService.getTotalETLMigrationWorksDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        Log.d("response", "getDetailsOfStages: "+response.body());
                        etlMigratedWorksStagesDetailsEntities = new Gson().fromJson(response.body().getAsJsonArray(), new TypeToken<List<ETLMigratedWorksStagesDetailsEntity>>() {
                        }.getType());
                        if (etlMigratedWorksStagesDetailsEntities != null) {
                            ETLWorksStagesListDetailAdapter etlWorksStagesListDetailAdapter = new ETLWorksStagesListDetailAdapter(context, etlMigratedWorksStagesDetailsEntities);
                            stages_list.setAdapter(etlWorksStagesListDetailAdapter);
                            Utils.expandListView(stages_list);
                        }
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });

    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Define actions for each view
        actionsMap.put(R.id.detailed_estimations_ll, () -> {
            table_stages_header.setText(MessageFormat.format("{0}s", SPHelper.getSP(context, "detailedEstimateLabelName")));
            getDetailsOfStages(EnumUtils.MigrationStages.DETAILED_ESTIMATION.toString());
        });

        actionsMap.put(R.id.procurement_ll, () -> {
            table_stages_header.setText("Procurements");
            getDetailsOfStages(EnumUtils.MigrationStages.PROCUREMENT.toString());
        });

        actionsMap.put(R.id.work_order_ll, () -> {
            table_stages_header.setText("Work Orders");
            getDetailsOfStages(EnumUtils.MigrationStages.WORK_ORDER.toString());
        });

        actionsMap.put(R.id.final_ll, () -> {
            table_stages_header.setText("Final Stage");
            getDetailsOfStages(EnumUtils.MigrationStages.FINAL_STAGE.toString());
        });

        actionsMap.put(R.id.filter_fab, () -> {
            ETLInfoFilterDialogueFragment dialog = ETLInfoFilterDialogueFragment.newInstance(
                    getString(R.string.confirmation_message), ETLInfoListFragment.this);
            dialog.show(getFragmentManager(), "dialog");
        });

        // Execute the action associated with the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
        public void selectedName (String ulbCode){
            getEtlWorksCount(ulbCode);
            getWorkStagesCount(ulbCode);
            ulbCodeSt=ulbCode;
        }
    }

