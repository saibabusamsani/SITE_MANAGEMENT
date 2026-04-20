package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.AsnTsnUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * The type All tabs view fragment.
 */
public class AllTabsViewFragment extends Fragment implements Toolbar.OnMenuItemClickListener {
    /**
     * The Context.
     */
    Context context;
    private int type;
    private boolean flag;
    private boolean isProcurementCreated;
    private boolean hasRecallHistory;
    private boolean isFinancialBidStageCompleted;
    private boolean isTechnicalEvalutionStageCompleted;
    private boolean isSentForFinancialBidApproval;
    private boolean isSentForTechnicalEvalutionApproval;
    private boolean isSentForNominationApproval;
    private boolean isAdminSanctionedWork = false;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.admin_sanction_tab_fragment, container, false);
        ViewPager viewPager = view.findViewById(R.id.viewpager);
        TabLayout tabs = view.findViewById(R.id.result_tabs);
        tabs.setupWithViewPager(viewPager);
        LinearLayout linearLayout = (LinearLayout) tabs.getChildAt(0);
        linearLayout.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.GRAY);
        drawable.setSize(1, 1);
        linearLayout.setDividerPadding(5);
        linearLayout.setDividerDrawable(drawable);


        context = getActivity();
        ((MainActivity) context).setToolbarTitle(((MainActivity) context).getAllStagesWorkWincode());

        if (getArguments() != null && getArguments().containsKey("isAdminSanctionedWork")) {
            isAdminSanctionedWork = getArguments().getBoolean("isAdminSanctionedWork");
        }
        isProcurementCreated = ((MainActivity) context).isProcurementCreated();
        hasRecallHistory = ((MainActivity) context).isHasRecallHistory();
        isFinancialBidStageCompleted = ((MainActivity) context).isFinancialBidStageCompleted();
        isTechnicalEvalutionStageCompleted = ((MainActivity) context).isTechnicalEvalutionStageCompleted();
        isSentForFinancialBidApproval = ((MainActivity) context).isSentForFinancialBidApproval();
        isSentForTechnicalEvalutionApproval = ((MainActivity) context).isSentForTechnicalEvalutionApproval();
        isSentForNominationApproval = ((MainActivity) context).isSentForNominationApproval();
        ((MainActivity) context).setPageNo(1);
        ((MainActivity) context).setFolderId(null);
        type = ((MainActivity) context).getType();
        setupViewPager(viewPager);
        if (type == 1 || type == 2) {
            tabs.setTabMode(TabLayout.MODE_FIXED);
        } else {
            tabs.setTabMode(TabLayout.MODE_SCROLLABLE);
        }
        return view;

    }

    /*
     * Below method Adds Fragments to Tabs.
     *  */
    private void setupViewPager(ViewPager viewPager) {
        AllTabsViewFragment.Adapter adapter = new AllTabsViewFragment.Adapter(getChildFragmentManager());
        PreliminaryEstimateViewFragment fragment = new PreliminaryEstimateViewFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isFromAllViews", true);
        fragment.setArguments(bundle);
        if (type == 0) {
            if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                adapter.addFragment(new RequisitionDetailsViewFragment(), getString(R.string.requisition));

            } else {
                if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                    adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));
                }
            }
        } else if (type == 1) {
            if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                adapter.addFragment(new RequisitionDetailsViewFragment(), getString(R.string.requisition));

            } else {
                if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                    adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));
                }

            }
            adapter.addFragment(new InceptionDetailsFragment(), "Project Survey \n Inception");
        } else if (type == 2) {
            if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                adapter.addFragment(new RequisitionDetailsViewFragment(), getString(R.string.requisition));

            } else {
                if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                    adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));
                }

            }
            adapter.addFragment(new InceptionDetailsFragment(), "Project Survey \n Inception");
            adapter.addFragment(new EstimationViewForSanctionFragment(), "" + SPHelper.getSP(getContext(), "estimationLabel"));
        } else if (type == 3) {
            if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                adapter.addFragment(new RequisitionDetailsViewFragment(), getString(R.string.requisition));

            } else {
                if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                    adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));
                }

            }
            adapter.addFragment(new InceptionDetailsFragment(), "Project Survey \n Inception");
            adapter.addFragment(new EstimationViewForSanctionFragment(), "" + SPHelper.getSP(getContext(), "estimationLabel"));
            if (getArguments() != null && getArguments().getBoolean("isPreliminaryEstimate")) {

                adapter.addFragment(fragment, "" + SPHelper.getSP(getContext(), "preliminaryEstimateLabel"));

            } else {
                adapter.addFragment(new DetailEstimationViewForAllViewsFragment(), SPHelper.getSP(context, "detailedEstimateLabelName"));

            }
            if (isAdminSanctionedWork) {
                adapter.addFragment(new InternalWorkViewFragment(), "" + SPHelper.getSP(getContext(), "udAsnLabel"));
            } else {
                adapter.addFragment(new ASNAndTSNDetailsFragment(), AsnTsnUtils.getAsnTsnLabelName(context));
            }
            if (isSentForNominationApproval && !isProcurementCreated) {
                adapter.addFragment(new NominationViewAllTabFragment(), "Nomination");
            }
        } else if (type == 4) {
            if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                adapter.addFragment(new RequisitionDetailsViewFragment(), getString(R.string.requisition));

            } else {
                if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                    adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));
                }
            }
            adapter.addFragment(new InceptionDetailsFragment(), "Project Survey \n Inception");
            adapter.addFragment(new EstimationViewForSanctionFragment(), "" + SPHelper.getSP(getContext(), "estimationLabel"));
            if (getArguments() != null && getArguments().getBoolean("isPreliminaryEstimate")) {

                adapter.addFragment(fragment, "" + SPHelper.getSP(getContext(), "preliminaryEstimateLabel"));

            } else {
                adapter.addFragment(new DetailEstimationViewForAllViewsFragment(), SPHelper.getSP(context, "detailedEstimateLabelName"));

            }
            if (isAdminSanctionedWork) {
                adapter.addFragment(new InternalWorkViewFragment(), "" + SPHelper.getSP(getContext(), "udAsnLabel"));
            } else {
                adapter.addFragment(new ASNAndTSNDetailsFragment(), AsnTsnUtils.getAsnTsnLabelName(context));
            }
            if (isProcurementCreated) {
                adapter.addFragment(new ProcurementDetailedFragment(), "Procurement");
            } else if (isSentForTechnicalEvalutionApproval && !isSentForFinancialBidApproval) {
                adapter.addFragment(new TESViewAllTabFragment(), "Technical Evaluation Statement");
            } else if (isSentForFinancialBidApproval) {
                adapter.addFragment(new TESViewAllTabFragment(), "Technical Evaluation Statement");
                adapter.addFragment(new FinancialBiddingViewAllTabFragment(), "Financial Bidding");
            } else if (isSentForNominationApproval) {
                adapter.addFragment(new NominationViewFragment(), "Nomination");
            }
        } else if (type == 5) {
            if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));

            }
            adapter.addFragment(new InceptionDetailsFragment(), "Project Survey \n Inception");
            adapter.addFragment(new EstimationViewForSanctionFragment(), "" + SPHelper.getSP(getContext(), "estimationLabel"));
            if (getArguments() != null && getArguments().getBoolean("isPreliminaryEstimate")) {

                adapter.addFragment(fragment, "" + SPHelper.getSP(getContext(), "preliminaryEstimateLabel"));

            } else {
                adapter.addFragment(new DetailEstimationViewForAllViewsFragment(), SPHelper.getSP(context, "detailedEstimateLabelName"));

            }
            if (isAdminSanctionedWork) {
                adapter.addFragment(new InternalWorkViewFragment(), "" + SPHelper.getSP(getContext(), "udAsnLabel"));
            } else {
                adapter.addFragment(new ASNAndTSNDetailsFragment(), AsnTsnUtils.getAsnTsnLabelName(context));
            }
            adapter.addFragment(new ProcurementDetailedFragment(), "Procurement");
            adapter.addFragment(new LOAAndWorkOrderFragment(), "LOA");
        } else if (type == 6) {
            if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                adapter.addFragment(new RequisitionDetailsViewFragment(), getString(R.string.requisition));

            } else {
                if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                    adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));
                }

            }
            adapter.addFragment(new InceptionDetailsFragment(), "Project Survey \n Inception");
            adapter.addFragment(new EstimationViewForSanctionFragment(), "" + SPHelper.getSP(getContext(), "estimationLabel"));
            if (getArguments() != null && getArguments().getBoolean("isPreliminaryEstimate")) {

                adapter.addFragment(fragment, "" + SPHelper.getSP(getContext(), "preliminaryEstimateLabel"));

            } else {
                adapter.addFragment(new DetailEstimationViewForAllViewsFragment(), SPHelper.getSP(context, "detailedEstimateLabelName"));

            }
            if (isAdminSanctionedWork) {
                adapter.addFragment(new InternalWorkViewFragment(), "" + SPHelper.getSP(getContext(), "udAsnLabel"));
            } else {
                adapter.addFragment(new ASNAndTSNDetailsFragment(), AsnTsnUtils.getAsnTsnLabelName(context));
            }
            adapter.addFragment(new ProcurementDetailedFragment(), "Procurement");
            adapter.addFragment(new LOAAndWorkOrderFragment(), "LOA");
            if (Utils.isEnabled(getActivity(), Utils.MODULES.WO)) {
                adapter.addFragment(new WorkOrderDetailsViewFragment(), "Workorder");
            }
        } else if (type == 7) {
            if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                adapter.addFragment(new RequisitionDetailsViewFragment(), getString(R.string.requisition));

            } else {
                if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                    adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));
                }

            }
            adapter.addFragment(new InceptionDetailsFragment(), "Work Survey \n Inception");
            adapter.addFragment(new EstimationViewForSanctionFragment(), "" + SPHelper.getSP(getContext(), "estimationLabel"));
            if (getArguments() != null && getArguments().getBoolean("isPreliminaryEstimate")) {

                adapter.addFragment(fragment, "" + SPHelper.getSP(getContext(), "preliminaryEstimateLabel"));

            } else {
                adapter.addFragment(new DetailEstimationViewForAllViewsFragment(), SPHelper.getSP(context, "detailedEstimateLabelName"));

            }
            if (isAdminSanctionedWork) {
                adapter.addFragment(new InternalWorkViewFragment(), "" + SPHelper.getSP(getContext(), "udAsnLabel"));
            } else {
                adapter.addFragment(new ASNAndTSNDetailsFragment(), AsnTsnUtils.getAsnTsnLabelName(context));
            }
            adapter.addFragment(new TESViewAllTabFragment(), "Technical Evaluation Statement");
        } else if (type == 8) {
            if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                adapter.addFragment(new RequisitionDetailsViewFragment(), getString(R.string.requisition));

            } else {
                if (Utils.isEnabled(getActivity(), Utils.MODULES.IPWA)) {
                    adapter.addFragment(new InPrincipleWAViewFragment(), "" + SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel"));
                }

            }
            adapter.addFragment(new InceptionDetailsFragment(), "Work Survey \n Inception");
            adapter.addFragment(new EstimationViewForSanctionFragment(), "" + SPHelper.getSP(getContext(), "estimationLabel"));
            if (getArguments() != null && getArguments().getBoolean("isPreliminaryEstimate")) {

                adapter.addFragment(fragment, "" + SPHelper.getSP(getContext(), "preliminaryEstimateLabel"));

            } else {
                adapter.addFragment(new DetailEstimationViewForAllViewsFragment(), SPHelper.getSP(context, "detailedEstimateLabelName"));

            }
            if (isAdminSanctionedWork) {
                adapter.addFragment(new InternalWorkViewFragment(), "" + SPHelper.getSP(getContext(), "udAsnLabel"));
            } else {
                adapter.addFragment(new ASNAndTSNDetailsFragment(), AsnTsnUtils.getAsnTsnLabelName(context));
            }
        }
        adapter.addFragment(new DocumentsForALLViewFragment(), "Documents");

        viewPager.setAdapter(adapter);
        viewPager.setOffscreenPageLimit(1);
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {


        return false;
    }

    /**
     * The type Adapter.
     */
    static class Adapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();
        private final List<String> mFragmentTitleList = new ArrayList<>();


        /**
         * Instantiates a new Adapter.
         *
         * @param manager the manager
         */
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

        /**
         * Add fragment.
         *
         * @param fragment the fragment
         * @param title    the title
         */
        public void addFragment(Fragment fragment, String title) {
            mFragmentList.add(fragment);
            mFragmentTitleList.add(title);
            Log.w("mFragmentList", " " + mFragmentList.toString());
            Log.w("mFragmentList", " " + "----------------------------");
            Log.w("mFragmentList", " " + mFragmentTitleList.toString());
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitleList.get(position);
        }
    }


}
