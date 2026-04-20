package com.leadwinner.gpms_upsida.fragments;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.TechnicalSanctionViewEntity;
import com.leadwinner.gpms_upsida.models.AsnTsnUtils;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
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


public class TSNViewFragment extends Fragment implements
        View.OnClickListener {


    LinearLayout mainContainer;
    View approvalComponentView;
    View rootView;
    private Context context;
    private String winCode;
    private String workName;
    private double estimationAmt;
    private ProgressDialog progressDialog;
    private String status;
    private TextView estimate_amt_tv, work_status_tv, work_name_tv;
    private TechnicalSanctionViewEntity technicalSanctionViewEntity;
    private String udAsnLabel;
    private String detailedEstimationLabel;
    private String preliminaryEstimateLabel;
    private String inPrincipalWorkApprovalLabel;
    private String requisition;
    private String estimationLabel;
    private String asnTsnLogsLabel;
    private String Document;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.tsn_view_fragment, container, false);

        context = getActivity();
        estimate_amt_tv = rootView.findViewById(R.id.est_amt_tv);
        work_status_tv = rootView.findViewById(R.id.work_status_tv);
        work_name_tv = rootView.findViewById(R.id.work_name_tv);
        TextView winCodeTv = rootView.findViewById(R.id.wincode_tv);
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

        mainContainer = rootView.findViewById(R.id.container);
        assert getArguments() != null;
        winCode = getArguments().getString(Utils.WIN_CODE);
        String fileNumber = getArguments().getString(Utils.FILE_NUMBER);
        getViewData(winCode);
        winCodeTv.setText("(" + winCode + ")");
        ((MainActivity) (Objects.requireNonNull(context))).setAllStagesWorkWincode(winCode);
        udAsnLabel = SPHelper.getSP(requireContext(), "udAsnLabel");
        preliminaryEstimateLabel = SPHelper.getSP(requireContext(), "preliminaryEstimateLabel");
        estimationLabel = SPHelper.getSP(requireContext(), "estimationLabel");
        detailedEstimationLabel = SPHelper.getSP(requireContext(), "detailedEstimateLabelName");
        inPrincipalWorkApprovalLabel = SPHelper.getSP(requireContext(), "inPrincipalWorkApprovalLabel");
        requisition = getString(R.string.requisition);
        Document = getString(R.string.document);
        asnTsnLogsLabel = AsnTsnUtils.getAsnTsnLabelName(context);
        ((MainActivity) context).setToolbarTitle("" + SPHelper.getSP(context, LabelUtils.TECHNICAL_SANCTION_LABEL));
        rootView.setOnTouchListener((view1, motionEvent) -> {
            view1.performClick();
            return view1.onTouchEvent(motionEvent);
        });
        Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 2, true, true, 2, null, R.color.background);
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

        InceptionDetailsFragment inceptionViewFragment = new InceptionDetailsFragment();
        EstimationViewForSanctionFragment estimationViewForSanctionFragment = new EstimationViewForSanctionFragment();
        DetailEstimationViewForSanctionFragment detailEstimationViewForSanctionFragment = new DetailEstimationViewForSanctionFragment();
        InPrincipleWAViewFragment inPrincipleWAViewFragment = new InPrincipleWAViewFragment();
        ASNAndTSNDetailsFragment asnAndTSNDetailsFragment = new ASNAndTSNDetailsFragment();
        PreliminaryEstimateViewFragment preliminaryEstimateViewFragment = new PreliminaryEstimateViewFragment();
        InternalWorkViewFragment internalWorkAprrovalViewFragment = new InternalWorkViewFragment();
        RequisitionDetailsViewFragment requisitionDetailsViewFragment = new RequisitionDetailsViewFragment();
        DocumentsForALLViewFragment documentsForALLViewFragment = new DocumentsForALLViewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("detailEstimatedId", "");
        bundle.putString(Utils.WIN_CODE, winCode);
        bundle.putString("workFlowType", "DETAILED_ESTIMATION");
        bundle.putString("currentStatus", status);
        bundle.putBoolean("isFromASN", false);
        bundle.putBoolean("isFromASN", false);
        bundle.putBoolean("isFromAllViews", true);
        inceptionViewFragment.setArguments(bundle);
        estimationViewForSanctionFragment.setArguments(bundle);
        detailEstimationViewForSanctionFragment.setArguments(bundle);
        inPrincipleWAViewFragment.setArguments(bundle);
        asnAndTSNDetailsFragment.setArguments(bundle);
        internalWorkAprrovalViewFragment.setArguments(bundle);
        preliminaryEstimateViewFragment.setArguments(bundle);
        requisitionDetailsViewFragment.setArguments(bundle);
        documentsForALLViewFragment.setArguments(bundle);
        TSNViewFragment.Adapter adapter = new Adapter(getChildFragmentManager());

        if (!getString(R.string.inception).equals("-1")) {
            adapter.addFragment(inceptionViewFragment, "" + getString(R.string.inception));
        }
        if (!estimationLabel.equals("-1")) {
            adapter.addFragment(estimationViewForSanctionFragment, " " + estimationLabel);
        }
        if (!detailedEstimationLabel.equals("-1")) {
            adapter.addFragment(detailEstimationViewForSanctionFragment, "" + detailedEstimationLabel);
        }
        if (!inPrincipalWorkApprovalLabel.equals("-1")) {
            adapter.addFragment(inPrincipleWAViewFragment, "" + inPrincipalWorkApprovalLabel);
        }
        if (!asnTsnLogsLabel.equals("-1")) {
            adapter.addFragment(asnAndTSNDetailsFragment, "" + asnTsnLogsLabel);
        }
        if (!preliminaryEstimateLabel.equals("-1")) {
            adapter.addFragment(preliminaryEstimateViewFragment, "" + preliminaryEstimateLabel);
        }
        if (!udAsnLabel.equals("-1")) {
            adapter.addFragment(internalWorkAprrovalViewFragment, "" + udAsnLabel);
        }
        if (!requisition.equals("-1")) {
            adapter.addFragment(requisitionDetailsViewFragment, "" + requisition);
        }
        if (!Document.equals("-1")) {
            adapter.addFragment(documentsForALLViewFragment, "" + Document);
        }

        viewPager.setAdapter(adapter);
    }


    @Override
    public void onClick(View v) {


    }

    private void getViewData(final String winCode) {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        APIService apiService = ApiUtils.getAPIService();
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getTechnicalSanctionViewData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {

                if (response.isSuccessful()) {
                    technicalSanctionViewEntity = new Gson().fromJson(Objects.requireNonNull(response.body()).getAsJsonObject(), new TypeToken<TechnicalSanctionViewEntity>() {
                    }.getType());
                    status = technicalSanctionViewEntity.getCurrentStatus();
                    estimationAmt = technicalSanctionViewEntity.getEstimatedAmount();
                    ((MainActivity) context).setEstimatedAmount(estimationAmt);
                    workName = technicalSanctionViewEntity.getWorkName();
                    estimate_amt_tv.setText(MessageFormat.format("Estimate Amount: {0}", Utils.getAmount(estimationAmt)));
                    work_status_tv.setText(MessageFormat.format("{0}{1}", getString(R.string.status_lbl), status));
                    work_name_tv.setText(workName);
                    progressDialog.dismiss();


                    ((MainActivity) context).setDetailedEstimateUploaded(technicalSanctionViewEntity.isDetailedEstimateUploaded());
                    try {
                        if (!technicalSanctionViewEntity.isTechnicalSanctioned()
                                && technicalSanctionViewEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
                            approvalComponentView = ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.TSN.name(), winCode, estimationAmt, mainContainer, 1, "SUBMIT");
                        } else if (technicalSanctionViewEntity.isTechnicalSanctioned() &&
                                technicalSanctionViewEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId()))
                        {
                            ((MainActivity) context).setFromFarwordApproved(true);
                            ((MainActivity) context).setIWATSNDTO(technicalSanctionViewEntity.getTechnicalSanctionNumber(),
                                    technicalSanctionViewEntity.getTechnicalSanctionAmount(), technicalSanctionViewEntity.getCssr(), technicalSanctionViewEntity.getPlinthArea());
                            approvalComponentView = ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.TSN.name(), winCode, estimationAmt, mainContainer, 1, "SUBMIT");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().toString();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Log.w("tsnViewResponse", "Error- " + t.toString());
                Utils.failureCase(context, progressDialog, t.toString());

            }
        });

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