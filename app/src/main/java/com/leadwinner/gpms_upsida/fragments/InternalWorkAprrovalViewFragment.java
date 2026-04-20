package com.leadwinner.gpms_upsida.fragments;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class InternalWorkAprrovalViewFragment extends Fragment implements View.OnClickListener,
        Toolbar.OnMenuItemClickListener {

    public static String ulbId, winCode, ulbGradeId, specialType, nextApproverEmployeeId,
            nextApproverDesignation, nextApproverName;
    @SuppressLint("StaticFieldLeak")
    private static Context context;
    APIService apiService;

    LoginResponseEntity loginDetails;
    LinearLayout Maincontainer;
    View rootView;
    LinearLayout revisedASNLL;
    ListView revisedASNList;
    TextView showASNHistory_btn;
    double estimateAmt = 0;
    TextView wincodeTv;
    TextView workNameTv;
    TextView estimateAmtTv;
    TextView workStatusTv;
    boolean isPreliminaryEstimate;
    private String estimationId, work_name, status;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.udasn_checked_view, container, false);

        context = getActivity();

        apiService = ApiUtils.getAPIService();
        loginDetails = Utils.getLoginDetails(context);

        Button submitBtn = rootView.findViewById(R.id.submit_btn);


        revisedASNLL = rootView.findViewById(R.id.revisedASNLL);
        revisedASNList = rootView.findViewById(R.id.revisedASNList);
        showASNHistory_btn = rootView.findViewById(R.id.showASNHistory_btn);
        showASNHistory_btn.setOnClickListener(this);
        Maincontainer = rootView.findViewById(R.id.layout_root);
        wincodeTv = rootView.findViewById(R.id.wincode_tv);
        workNameTv = rootView.findViewById(R.id.work_name_tv);
        estimateAmtTv = rootView.findViewById(R.id.est_amt_tv);
        workStatusTv = rootView.findViewById(R.id.work_status_tv);

        ViewPager viewPager = rootView.findViewById(R.id.frame_container);
        TabLayout tabs = rootView.findViewById(R.id.result_tabs);
        Context context = getActivity();
        tabs.setupWithViewPager(viewPager);
        LinearLayout linearLayout = (LinearLayout) tabs.getChildAt(0);
        linearLayout.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.GRAY);
        drawable.setSize(1, 1);
        linearLayout.setDividerPadding(5);
        linearLayout.setDividerDrawable(drawable);
        submitBtn.setOnClickListener(this);

        winCode = Objects.requireNonNull(getArguments()).getString("winCode");
        nextApproverEmployeeId = getArguments().getString("nextApproverEmployeeId");
        nextApproverDesignation = getArguments().getString("nextApproverDesignation");
        nextApproverName = getArguments().getString("nextApproverName");
        if (getArguments().containsKey("isFromList")) {
            try {
                status = getArguments().getString("status");
                estimationId = getArguments().getString("id");
                estimateAmt = getArguments().getDouble("estimateAmt");
                work_name = getArguments().getString("work_name");
                isPreliminaryEstimate = getArguments().getBoolean("isPreliminaryEstimate");
                ulbId = getArguments().getString("uldId");

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

            workNameTv.setText(work_name);
            workStatusTv.setText(getString(R.string.status_lbl) + " " + status);
            wincodeTv.setText("(" + winCode + ")");
            estimateAmtTv.setText(getString(R.string.estimate_amount) + " " + Utils.getAmount(estimateAmt));

            Utils.addFileNumberUI(context, winCode, getArguments().getString("fileNumber"), (ViewGroup) rootView, 2, true, true, 2, null, R.color.background);

            if (status.equals("APPROVED")) {
                getAsnorGoView();

            } else {
                if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.UDASN.name()) && loginDetails.getEmployeeDesignationId().equals(nextApproverEmployeeId)) {

                    ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.UDASN.name(), winCode, estimateAmt, Maincontainer, 1, "SUBMIT");
                }
            }
            //	setupTabLayout();
            setupViewPager(viewPager);

        } else {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(Objects.requireNonNull(context))) {
                getProcurmentDetailsForView();
            } else {
                Toast.makeText(context, context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            }
        }


        Log.w("wincodID", "" + winCode + "," + estimationId + "," + status);
        setHasOptionsMenu(true);
        //	bindWidgetsWithAnEvent();

        ((MainActivity) Objects.requireNonNull(context)).setToolbarTitle("" + SPHelper.getSP(context, "udAsnLabel"));

        rootView.setOnTouchListener((view1, motionEvent) -> {
            view1.performClick();
            return view1.onTouchEvent(motionEvent);
        });

        Utils.changeLableText(context, (ViewGroup) rootView, null);
        ((MainActivity) context).setPageNo(1);
        ((MainActivity) context).setFolderId(null);
        int type = ((MainActivity) context).getType();
        setupViewPager(viewPager);
        if (type == 1 || type == 2) {
            tabs.setTabMode(TabLayout.MODE_FIXED);
        } else {
            tabs.setTabMode(TabLayout.MODE_SCROLLABLE);
        }
        return rootView;
    }

    private void setupViewPager(ViewPager viewPager) {
        setHasOptionsMenu(false);
        InPrincipleWAViewFragment inPrincipleWAViewFragment = new InPrincipleWAViewFragment();
        InceptionViewFragment inceptionViewFragment = new InceptionViewFragment();
        RequisitionDetailsViewFragment requisitionFragment = new RequisitionDetailsViewFragment();
        EstimationViewForSanctionFragment estimationViewForSanctionFragment = new EstimationViewForSanctionFragment();
        DetailEstimationViewForSanctionFragment detailEstimationViewForSanctionFragment = new DetailEstimationViewForSanctionFragment();
        PreliminaryEstimateViewFragment preliminaryEstimateViewFragment = new PreliminaryEstimateViewFragment();
        DocumentsForALLViewFragment documentsForALLViewFragment = new DocumentsForALLViewFragment();

        Bundle bundle = new Bundle();
        bundle.putString("detailEstimatedId", estimationId);
        bundle.putString("winCode", winCode);
        bundle.putString("workFlowType", "DETAILED_ESTIMATION");
        bundle.putString("currentStatus", status);
        bundle.putBoolean("isFromDE", false);
        bundle.putBoolean("isFromGO", true);

        inceptionViewFragment.setArguments(bundle);
        requisitionFragment.setArguments(bundle);
        estimationViewForSanctionFragment.setArguments(bundle);
        detailEstimationViewForSanctionFragment.setArguments(bundle);
        inPrincipleWAViewFragment.setArguments(bundle);
        preliminaryEstimateViewFragment.setArguments(bundle);
        documentsForALLViewFragment.setArguments(bundle);

        InternalWorkAprrovalViewFragment.Adapter adapter = new InternalWorkAprrovalViewFragment.Adapter(getChildFragmentManager());
        if(!SPHelper.getSP(Objects.requireNonNull(getContext()), "inPrincipalWorkApprovalLabel").equals("-1")){
            adapter.addFragment(inPrincipleWAViewFragment, MessageFormat.format("{0}", SPHelper.getSP(Objects.requireNonNull(getContext()), "inPrincipalWorkApprovalLabel")));
        }
        if(!getString(R.string.inception).equals("-1")) {
            adapter.addFragment(inceptionViewFragment, "" + getString(R.string.inception));
        }
        adapter.addFragment(requisitionFragment, "" + getString(R.string.requisition));

        if(!SPHelper.getSP(getContext(), "estimationLabel").equals("-1")) {
            adapter.addFragment(estimationViewForSanctionFragment, "" + SPHelper.getSP(getContext(), "estimationLabel") + "");
        }
        if(!SPHelper.getSP(getContext(), "detailedEstimateLabelName").equals("-1")){
            adapter.addFragment(detailEstimationViewForSanctionFragment, "" + SPHelper.getSP(getContext(), "detailedEstimateLabelName"));
        }
        if(!SPHelper.getSP(getContext(), "preliminaryEstimateLabel").equals("-1")) {
            adapter.addFragment(preliminaryEstimateViewFragment, "" + SPHelper.getSP(getContext(), "preliminaryEstimateLabel"));
        }
        adapter.addFragment(documentsForALLViewFragment, "" + getString(R.string.document));

        viewPager.setAdapter(adapter);

    }

    private void getProcurmentDetailsForView() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        APIService apiService = ApiUtils.getAPIService();

        apiService.getProcurementViewDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.e("responseeee", response.toString() + "     " + response.body());

                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    JsonObject object = Objects.requireNonNull(response.body()).getAsJsonObject();
                    ProcurementEntity procurementEntity = new Gson().fromJson(object, new TypeToken<ProcurementEntity>() {
                    }.getType());
                    if (procurementEntity != null) {
                        try {


                            try {
                                status = procurementEntity.getStatus();
                                estimateAmt = procurementEntity.getEstimatedAmount();
                                work_name = procurementEntity.getWorkName();
                                ulbId = "";
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }

                            workNameTv.setText(work_name);
                            workStatusTv.setText(MessageFormat.format("{0} {1}", getString(R.string.status_lbl), status));
                            wincodeTv.setText(MessageFormat.format("({0})", winCode));


                            estimateAmtTv.setVisibility(View.VISIBLE);
                            workStatusTv.setVisibility(View.VISIBLE);
                            workNameTv.setVisibility(View.VISIBLE);
                            estimateAmtTv.setText(MessageFormat.format("{0} {1}", getString(R.string.estimate_amount), Utils.getAmount(estimateAmt)));
                            isPreliminaryEstimate = procurementEntity.isPreliminaryEstimate();

                            if (!Objects.requireNonNull(getArguments()).containsKey("isFromASN"))
                                Utils.addFileNumberUI(context, winCode, procurementEntity.getFileNumber(), (ViewGroup) rootView, 2, true, true, 2, null, R.color.background);


                            if (status.equals("APPROVED") || getArguments().containsKey("isFromASN")) {
                                if (getArguments().containsKey("isFromASN"))

                                    if (getArguments().containsKey("isFromASN"))

                                        getAsnorGoView();
                            } else {
                                if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.UDASN.name()) && loginDetails.getEmployeeDesignationId().equals(nextApproverEmployeeId) && !status.equals("APPROVED"))/*&&!isEstimationApproved*/ {

                                    ApprovalFlowHelper.loadApprovalView(context, "UDASN", winCode, estimateAmt, Maincontainer, 1, "SUBMIT");
                                }
                            }


                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }

                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    private void getAsnorGoView() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setWinCode(winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.AsnorGoView(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressDialog.dismiss();
                Log.e("response", response.toString());
                if (response.code() == Utils.OK) {
                    if (response.body() != null) {
                        try {
                            JsonObject jsonObject = response.body().getAsJsonObject();
                            estimateAmtTv.setVisibility(View.GONE);
                            workStatusTv.setVisibility(View.GONE);
                            workNameTv.setVisibility(View.GONE);
                            if (!jsonObject.get("response").isJsonNull()) {
                                status = jsonObject.get("response").getAsJsonObject().get("currentStatus").getAsString();
                                estimateAmt = jsonObject.get("response").getAsJsonObject().get("estimatedAmount").getAsDouble();
                                work_name = jsonObject.get("response").getAsJsonObject().get("workName").getAsString();

                                workNameTv.setText(work_name);

                                wincodeTv.setText(MessageFormat.format("({0})", jsonObject.get("response").getAsJsonObject().get("winCode").getAsString()));

                                if (status.equals("APPROVED")) {
                                    estimateAmtTv.setVisibility(View.VISIBLE);
                                    workStatusTv.setVisibility(View.VISIBLE);
                                    workStatusTv.setText(jsonObject.get("response").getAsJsonObject().get("currentStatus").getAsString());
                                    workNameTv.setVisibility(View.VISIBLE);
                                    estimateAmtTv.setText(MessageFormat.format("{0} {1}", getString(R.string.estimate_amount), Utils.getAmount(estimateAmt)));
                                    show(context, jsonObject.get("response").getAsJsonObject());
                                }


                            }
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }


                    }


                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {

                    Toast.makeText(context, context.getString(R.string.failed), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }


    @Override
    public void onClick(View v) {
        Bundle bundle = new Bundle();
        bundle.putString("detailEstimatedId", estimationId);
        bundle.putString("winCode", winCode);
        bundle.putString("workFlowType", "DETAILED_ESTIMATION");

        if (v.getId() == R.id.showASNHistory_btn) {
            if (revisedASNLL.getVisibility() == View.GONE) {
                revisedASNLL.setVisibility(View.VISIBLE);
                Utils.showRevisedASN(context, winCode, revisedASNList);
                showASNHistory_btn.setText(R.string.hide_history);

            } else {
                showASNHistory_btn.setText(R.string.show_history);
                revisedASNLL.setVisibility(View.GONE);


            }
        }
    }

    @Override
    public void onStop() {
        ((MainActivity) Objects.requireNonNull(getActivity())).toolbar.getMenu().clear();

        super.onStop();
    }

    @Override
    public void onResume() {
        try {
            ((MainActivity) Objects.requireNonNull(getActivity())).toolbar.getMenu().clear();

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        ((MainActivity) Objects.requireNonNull(getActivity())).toolbar.inflateMenu(R.menu.alerts_messages);
        ((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
        super.onResume();

    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

        switch (item.getItemId()) {
            case R.id.alert_messages:
                AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel(getContext(), winCode, Utils.MODULES.IPWA.name());
                alertsAndMessagesModel.getAlertsAndMessages(context, winCode, Utils.MODULES.UDASN.name());
                break;

            case R.id.log:
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                bundle.putString("detailEstimatedId", estimationId);
                bundle.putString("winCode", winCode);
                bundle.putString("workFlowType", "UDASN");
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");
                break;
        }
        return false;
    }

    public void show(final Context context, final JsonObject AsnOrGoDetails) {
        LayoutInflater inflater = LayoutInflater.from(context);
        @SuppressLint("InflateParams") View view2 = inflater.inflate(R.layout.udasn_details_view, null);
        Utils.changeLableText(context, (ViewGroup) view2, null);

        TextView admin_sanction_no_tv = view2.findViewById(R.id.admin_sanction_no_tv);
        TextView admin_sanction_date_tv = view2.findViewById(R.id.admin_sanction_date_tv);
        Spinner yearOfSanction_lable_spinner = view2.findViewById(R.id.yearOfSanction_lable_spinner);
        TextView admin_sanction_amount_ett = view2.findViewById(R.id.admin_sanction_amount_ett);
        TextView asn_description_tv = view2.findViewById(R.id.asn_description_tv);
        LinearLayout document_ll = view2.findViewById(R.id.document_ll);
        TextView document_tv = view2.findViewById(R.id.document_tv);
        LinearLayout functions_tr = view2.findViewById(R.id.functions_tr);
        LinearLayout sub_scheme_tr = view2.findViewById(R.id.sub_scheme_tr);
        Utils.isModuleEnabled(context, Utils.MODULES.FUNC, functions_tr);
        Utils.isModuleEnabled(context, Utils.MODULES.SSCHM, sub_scheme_tr);


        TextView fundTypeTv = view2.findViewById(R.id.fundTypeTv);
        TextView budgetHeadTv = view2.findViewById(R.id.budgetHeadTv);
        TextView functionsTv = view2.findViewById(R.id.functionsTv);
        TextView schemeTv = view2.findViewById(R.id.schemeTv);
        TextView subSchemeTv = view2.findViewById(R.id.subSchemeTv);

        LinearLayout work_group_name_ll = view2.findViewById(R.id.work_group_name_ll);
        TextView work_group_name_tv = view2.findViewById(R.id.work_group_name_tv);
        document_ll.setVisibility(View.GONE);
        work_group_name_ll.setVisibility(View.GONE);

        CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, Utils.getYearsDropdown());
        yearOfSanction_lable_spinner.setAdapter(adapter);
        try {


            admin_sanction_no_tv.setText(AsnOrGoDetails.get("udAsnNumber").getAsString());
            admin_sanction_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(AsnOrGoDetails.get("udAsnDate").getAsLong()));
            admin_sanction_amount_ett.setText(Utils.getAmount(AsnOrGoDetails.get("udAsnAmount").getAsDouble()));
            if (!AsnOrGoDetails.get("description").isJsonNull()) {
                asn_description_tv.setText(AsnOrGoDetails.get("description").getAsString());

            } else {
                asn_description_tv.setText("");

            }
            if (AsnOrGoDetails.has("workGroupName") && !AsnOrGoDetails.get("workGroupName").isJsonNull()) {
                work_group_name_tv.setText(AsnOrGoDetails.get("workGroupName").getAsString());
            } else {
                work_group_name_tv.setText("");

            }
            yearOfSanction_lable_spinner.setSelection(Utils.getYearsDropdown().indexOf(AsnOrGoDetails.get("yearOfSanction").getAsString()));
            yearOfSanction_lable_spinner.setEnabled(false);
            document_tv.setOnClickListener(view -> {
                if (!AsnOrGoDetails.get("udAsnFile").isJsonNull()) {
                    try {
                        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + AsnOrGoDetails.get("udAsnFile").getAsString()));
                        startActivity(browserIntent);
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                }
            });
            if (AsnOrGoDetails.get("udAsnFile").isJsonNull()) {
                document_tv.setVisibility(View.GONE);
            }
            if (AsnOrGoDetails.has("fund")
                    && !AsnOrGoDetails.get("fund").isJsonNull()) {
                fundTypeTv.setText(MessageFormat.format("{0}-{1}", AsnOrGoDetails.get("fundCode").getAsString(), AsnOrGoDetails.get("fund").getAsString()));
            } else {
                fundTypeTv.setText("-");
            }
            if (AsnOrGoDetails.has("budget")
                    && !AsnOrGoDetails.get("budget").isJsonNull()) {
                if (AsnOrGoDetails.has("budgetCode") && !AsnOrGoDetails.get("budgetCode").isJsonNull()) {
                    budgetHeadTv.setText(MessageFormat.format("{0}-{1}", AsnOrGoDetails.get("budgetCode").getAsString(), AsnOrGoDetails.get("budget").getAsString()));
                } else {
                    budgetHeadTv.setText(AsnOrGoDetails.get("budget").getAsString());


                }
            } else {
                budgetHeadTv.setText("-");

            }
            if (AsnOrGoDetails.has("function")
                    && !AsnOrGoDetails.get("function").isJsonNull()) {
                functionsTv.setText(MessageFormat.format("{0}-{1}", AsnOrGoDetails.get("functionCode").getAsString(), AsnOrGoDetails.get("function").getAsString()));
            } else {
                functionsTv.setText("-");

            }
            if (AsnOrGoDetails.has("scheme")
                    && !AsnOrGoDetails.get("scheme").isJsonNull()) {
                schemeTv.setText(MessageFormat.format("{0}-{1}", AsnOrGoDetails.get("schemeCode").getAsString(), AsnOrGoDetails.get("scheme").getAsString()));
            } else {
                schemeTv.setText("-");

            }
            if (AsnOrGoDetails.has("subScheme")
                    && !AsnOrGoDetails.get("subScheme").isJsonNull()) {
                subSchemeTv.setText(MessageFormat.format("{0}-{1}", AsnOrGoDetails.get("subSchemeCode").getAsString(), AsnOrGoDetails.get("subScheme").getAsString()));
            } else {
                subSchemeTv.setText("-");

            }


        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        yearOfSanction_lable_spinner.setEnabled(false);

        Maincontainer.addView(view2);


    }

    static class Adapter extends FragmentPagerAdapter {

        private final List<String> mFragmentTitleList = new ArrayList<>();
        private final List<Fragment> mFragmentList = new ArrayList<>();

        public Adapter(FragmentManager manager) {
            super(manager);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragmentList.get(position);
        }

        @Override
        public int getCount() {
            return mFragmentList.size();
        }

        public void addFragment(Fragment fragment, String title) {
            mFragmentList.add(fragment);
            mFragmentTitleList.add(title);
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitleList.get(position);
        }
    }


}