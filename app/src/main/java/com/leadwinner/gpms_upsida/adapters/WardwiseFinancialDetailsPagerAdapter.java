package com.leadwinner.gpms_upsida.adapters;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.leadwinner.gpms_upsida.fragments.WardwiseFinancialGraphFragment;

import java.util.List;

/**
 * Created by Chandana Dara on 1/30/2017.
 */
public class WardwiseFinancialDetailsPagerAdapter extends FragmentPagerAdapter {
    private List<Bundle> bundles;

    public WardwiseFinancialDetailsPagerAdapter(FragmentManager fragmentManager, List<Bundle> bundle) {
        super(fragmentManager);
        this.bundles = bundle;
    }

    // Returns total number of pages
    @Override
    public int getCount() {
        return bundles.size();
    }

    // Returns the fragment to display for that page
    @Override
    public Fragment getItem(int position) {
        Fragment fragment = new WardwiseFinancialGraphFragment();
        fragment.setArguments(bundles.get(position));

        return fragment;
    }

    // Returns the page title for the top indicator
    @Override
    public CharSequence getPageTitle(int position) {
        return "";
    }
}
