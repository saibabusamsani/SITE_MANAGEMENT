package com.leadwinner.gpms_upsida.adapters;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.leadwinner.gpms_upsida.fragments.WorkTypewiseFinancialGraphFragment;

import java.util.List;

/**
 * Created by Chandana Dara on 1/23/2017.
 */
public class WorkTypewiseFinancialDetailsViewpagerAdapter extends FragmentPagerAdapter {

    private final List<Bundle> bundles;

    public WorkTypewiseFinancialDetailsViewpagerAdapter(FragmentManager fragmentManager, List<Bundle> bundle) {
        super(fragmentManager);
        this.bundles = bundle;
    }

    // Returns total number of pages
    @Override
    public int getCount() {
        return 3;
    }

    // Returns the fragment to display for that page
    @Override
    public Fragment getItem(int position) {
        Fragment fragment = new WorkTypewiseFinancialGraphFragment();
        fragment.setArguments(bundles.get(position));

        return fragment;
    }

    // Returns the page title for the top indicator
    @Override
    public CharSequence getPageTitle(int position) {
        return "";
    }
}
