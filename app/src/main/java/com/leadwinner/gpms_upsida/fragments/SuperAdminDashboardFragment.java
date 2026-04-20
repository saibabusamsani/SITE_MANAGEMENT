package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import com.google.android.material.tabs.TabLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SetupAreasEntity;
import com.leadwinner.gpms_upsida.models.AreaHierarchyUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Created by Lopamudra on 5/04/2018.
 */

public class SuperAdminDashboardFragment extends Fragment {

    Bundle b;
    private String winCode, workName,dprAllList;
    ViewPager viewPager;
    View view;
    TabLayout tabs;
    Context context;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.super_admin_tab, container, false);
        context = getActivity();
        viewPager = (ViewPager) view.findViewById(R.id.viewpager);
        tabs = (TabLayout) view.findViewById(R.id.result_tabs);
        b = getArguments();

        setupViewPager(viewPager);
        tabs.setupWithViewPager(viewPager);
        tabs.addOnTabSelectedListener(onTabSelectedListener(viewPager));
        LinearLayout linearLayout = (LinearLayout) tabs.getChildAt(0);
        linearLayout.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.GRAY);
        drawable.setSize(1, 1);
        linearLayout.setDividerPadding(5);
        linearLayout.setDividerDrawable(drawable);

        return view;

    }

    // Add Fragments to Tabs
    private void setupViewPager(ViewPager viewPager) {
        Adapter adapter = new Adapter(getChildFragmentManager());
        adapter.addFragment(new NeedsActionFragment(), "Needs Action");

        if (Utils.getPermission2(context,Utils.PERMISSION_MOB_PROJECTS_OVERVIEW))
        {
            adapter.addFragment(new SuperAdminTabOne(), "Work Progress \n Analytics");
            adapter.addFragment(new SuperAdminTabTwo(), "Category Wise \n Analytics");
        }

        if (Utils.getPermission2(context,Utils.MOB_STATE_FINANCIAL_DETAILS))
        {
            if (Utils.isSuperAdmin(context)){
                adapter.addFragment(new FinancialDetailsListFragment(), SPHelper.getSP(context, "ulbLableName") +"  \nWise Financial Details");

            }else {

                List<SetupAreasEntity> areasEntities= AreaHierarchyUtils.getAreaHierarchy(context);
                if (areasEntities!=null){
                    adapter.addFragment(new FinancialDetailsListFragment(), areasEntities.get(0).getName() + " \nWise Financial Details");
                }else {
                    adapter.addFragment(new FinancialDetailsListFragment(), "Financial Details");

                }
            }

        }
       /* String ulbId = Utils.getLoginDetails(context).getUlbCode();
        Fragment fragment = new FinancialAnalyticsTabParent();
        Bundle bundle = new Bundle();
        bundle.putString("ulb_id", ulbId);
        bundle.putString("circle_name", Utils.getLoginDetails(context).getUlbLabel());
        fragment.setArguments(bundle);
        adapter.addFragment(fragment, "Financial Analytics");
*/
        if (Utils.getPermission2(context,Utils.PERMISSION_MOB_OBSERVATION_ANALYTICS))
        {
            adapter.addFragment(new ULBObersrvationFragment(), "Observation");
        }


        adapter.addFragment(new SuperAdminTabThree(), "Performance \n Analytics");


        if (Utils.getPermission2(context,Utils.PERMISSION_MOB_PHY_FINC_ANALYTICS))

        {
            adapter.addFragment(new SuperAdminTabFour(), "Physical Vs \n Financial");
        }

        if (Utils.getPermission2(context,Utils.PERMISSION_MOB_DELAY_ANALYSIS_ANALYTICS))
        {
            adapter.addFragment(new DelayAnalysis(), "Delay Analysis");

        }
        if (Utils.getPermission2(context,Utils.PERMISSION_MOB_SPILL_OVER_ANALYTICS))
        {
            adapter.addFragment(new SpillOverAnalysisListFragment(), "Spill-Over Analysis");


        }
        if (Utils.isEnabled(context, Utils.MODULES.CLIENT)
                && Utils.getPermission2(context,Utils.PERMISSION_MOB_USER_DEPARTMENT_ANALYTICS))
        {
            adapter.addFragment(new UserDepartmentsListFragment(), SPHelper.getSP(context, "clientLabel"));
        }
        adapter.addFragment(new FragmentAnalyticsETLInfoTabParent(),"ETL Info");
        adapter.addFragment(new BillTaxesAnalyticsFragment(),"Bill Taxes");
        adapter.addFragment(new SDModuleAnalyticsList(),"SD");

        viewPager.setAdapter(adapter);
        adapter.notifyDataSetChanged();
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabs));
        viewPager.setOffscreenPageLimit(0);
        onTabSelectedListener(viewPager);

    }
    private TabLayout.OnTabSelectedListener onTabSelectedListener(final ViewPager viewPager) {

        return new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());

                try {
                    if (tab.getPosition()==2)
                    {
                        if (Utils.getPermission2(context,Utils.MOB_STATE_FINANCIAL_DETAILS))
                        {

                            ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.financial_details_menu);
                        }

                    }else {
                        ((MainActivity) getActivity()).toolbar.getMenu().clear();

                    }
                }catch (Exception e){
                    Log.e(Utils.EXCEPTION,e.toString());
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        };
    }
    static class Adapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();
        private final List<String> mFragmentTitleList = new ArrayList<>();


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
        public int getItemPosition(Object object) {
            return POSITION_NONE;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            super.destroyItem(container, position, object);
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitleList.get(position);
        }
    }
    public boolean isLastTab(){

        if (tabs.getSelectedTabPosition()!=0){
            Objects.requireNonNull(tabs.getTabAt(0)).select();
            return false;
        }

        return true;
    }
}
