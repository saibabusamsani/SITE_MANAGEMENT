package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerAdapter;
import com.leadwinner.gpms_upsida.adapters.SpillOverAnalysisListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;

import com.leadwinner.gpms_upsida.dao.entity.SpillOverAnalysisListEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class SpillOverAnalysisListFragment extends Fragment implements View.OnClickListener {

    private View rootView;
    private String winCode;
    private String ulbCode;

    private Context context;
    private boolean isActiveWork = false;
    ListView spillOverAnalysisByDivisions;
    ListView spillOverAnalysisByUserDepartment;
    List<SpillOverAnalysisListEntity> spillOverReportsDivisionWiseList;
    List<SpillOverAnalysisListEntity> spillOverReportsUserdepartmentWiseList;
    private TextView division_label_1;
    private TextView user_dept_tv;
    private TextView user_dept_tv2;
    private TextView zoneAmountPendingAtPAO;
    private TextView udAmountPendingAtPAO;
    private Spinner ulb_spinner;
    ArrayList ulbList = new ArrayList<String>();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.spill_over_analysis_fragment, container, false);
        context = getActivity();
        spillOverAnalysisByDivisions = rootView.findViewById(R.id.spillOverAnalysisByDivisions);
        spillOverAnalysisByUserDepartment = rootView.findViewById(R.id.spillOverAnalysisByUserDepartment);
        division_label_1 = (TextView) rootView.findViewById(R.id.division_label);
        user_dept_tv = (TextView) rootView.findViewById(R.id.user_dept_tv);
        user_dept_tv2 = (TextView) rootView.findViewById(R.id.user_dept_tv2);
        ulb_spinner = (Spinner) rootView.findViewById(R.id.ulb_spinner);
        zoneAmountPendingAtPAO =  rootView.findViewById(R.id.zoneAmountPendingAtPAO);
        udAmountPendingAtPAO =  rootView.findViewById(R.id.udAmountPendingAtPAO);
        if (Utils.isEnabled(context, Utils.MODULES.BILL_TYPE)){
            zoneAmountPendingAtPAO.setVisibility(View.VISIBLE);
            udAmountPendingAtPAO.setVisibility(View.VISIBLE);
        }else {
            zoneAmountPendingAtPAO.setVisibility(View.GONE);
            udAmountPendingAtPAO.setVisibility(View.GONE);
        }
        division_label_1.setText("" + SPHelper.getSP(context, "ulbLableName"));
        user_dept_tv.setText("" + SPHelper.getSP(context, "clientLabel"));
        user_dept_tv2.setText(SPHelper.getSP(context, "clientLabel") + " wise Spill Over Analysis");
        if (Utils.getLoginDetails(context).isSuperAdmin()) {
            ulbCode = null;
        } else {
            ulbCode = Utils.getLoginDetails(context).getUlbCode();

        }
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getSpillOverReportsDivisionWise();
            getSpillOverReportsUserdepartmentWise();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

        }



        return rootView;
    }


    @Override
    public void onClick(View v) {
    }


    private void getSpillOverReportsDivisionWise() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.getSpillOverReportsDivisionWise(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {

                dialog.dismiss();
                if (response.isSuccessful()) {
                    JsonObject jsonObject = response.body().getAsJsonObject();
                    spillOverReportsDivisionWiseList = new Gson().fromJson(jsonObject.get("SpillOverAnalysis").getAsJsonArray(), new TypeToken<List<SpillOverAnalysisListEntity>>() {
                    }.getType());
                    SpillOverAnalysisListAdapter spillOverAnalysisListAdapter = new SpillOverAnalysisListAdapter(context, spillOverReportsDivisionWiseList, 1);
                    spillOverAnalysisByDivisions.setAdapter(spillOverAnalysisListAdapter);
                    Utils.expandListView(spillOverAnalysisByDivisions);

                    if (Utils.getLoginDetails(context).isSuperAdmin()) {
                        ulb_spinner.setVisibility(View.VISIBLE);

                        ulbList.clear();
                        ulbList.add("Select " + SPHelper.getSP(context, "ulbLableName"));
                        ulbList.add("All");
                        for (SpillOverAnalysisListEntity spillOverAnalysisListEntity : spillOverReportsDivisionWiseList) {
                            ulbList.add(spillOverAnalysisListEntity.getName());
                        }
                        CustomSpinnerAdapter customSpinnerAdapter = new CustomSpinnerAdapter(context, ulbList);
                        ulb_spinner.setAdapter(customSpinnerAdapter);
                        ulb_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                            @Override
                            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                                if (ulb_spinner.getSelectedItemPosition()==0||
                                        ulb_spinner.getSelectedItem().toString().equals("All")) {
                                    ulbCode = null;
                                    getSpillOverReportsUserdepartmentWise();
                                } else if (!ulb_spinner.getSelectedItem().toString().equals("All") &&
                                        ulb_spinner.getSelectedItemPosition() != 0) {
                                    try {
                                        ulbCode = spillOverReportsDivisionWiseList.get(ulb_spinner.getSelectedItemPosition() - 2).getUlbCode();
                                        getSpillOverReportsUserdepartmentWise();
                                    } catch (Exception e) {

                                    }

                                }
                            }

                            @Override
                            public void onNothingSelected(AdapterView<?> adapterView) {

                            }
                        });
                    } else {
                        ulb_spinner.setVisibility(View.GONE);
                    }

                    //ulbList = new Gson().fromJson(jsonObject,new TypeToken<Ulb>(){}.getType());

                    //  Log.w("Http", jsonObject.toString());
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
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void getSpillOverReportsUserdepartmentWise() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setUlbCode(ulbCode);
        apiService.getSpillOverReportsUserdepartmentWise(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {

                if (response.isSuccessful()) {
                    //  spillOverReportsUserdepartmentWiseList = response.body();
                    JsonObject jsonObject = response.body().getAsJsonObject();
                    spillOverReportsUserdepartmentWiseList = new Gson().fromJson(jsonObject.get("SpillOverAnalysis").getAsJsonArray(), new TypeToken<List<SpillOverAnalysisListEntity>>() {
                    }.getType());
                    Collections.reverse(spillOverReportsUserdepartmentWiseList);
                    SpillOverAnalysisListAdapter spillOverAnalysisListAdapter = new SpillOverAnalysisListAdapter(context, spillOverReportsUserdepartmentWiseList, 2);
                    spillOverAnalysisByUserDepartment.setAdapter(spillOverAnalysisListAdapter);
                    Utils.expandListView(spillOverAnalysisByUserDepartment);
                    dialog.dismiss();

                } else if (response.code() == Utils.UNAUTHORISED) {
                    dialog.dismiss();
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    dialog.dismiss();
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

}

