package com.leadwinner.gpms_upsida.adapters;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.leadwinner.gpms_upsida.dao.entity.EmployeeDetailsAnalyticsEntity;
import com.leadwinner.gpms_upsida.fragments.EmployeeWiseDetailedEstAnalyticsFragment;
import com.leadwinner.gpms_upsida.fragments.EmployeeWiseEstimationsAnalyticsFragment;
import com.leadwinner.gpms_upsida.fragments.EmployeeWiseProcurementAnalyticsFragment;
import com.leadwinner.gpms_upsida.fragments.EmployeeWiseWorkOrdersAnalyticsFragment;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class EmployeeAnalyticsPagerAdapter extends FragmentPagerAdapter {

    private final EmployeeDetailsAnalyticsEntity employeeInfo;

    public EmployeeAnalyticsPagerAdapter(FragmentManager fm, EmployeeDetailsAnalyticsEntity employeeInfo) {
        super(fm);
        this.employeeInfo = employeeInfo;
    }

    @Override
    public Fragment getItem(int position) {
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putSerializable("employee_details", employeeInfo);
        switch (position) {
            case 0:
                fragment = new EmployeeWiseEstimationsAnalyticsFragment();
                break;

            case 1:
                fragment = new EmployeeWiseDetailedEstAnalyticsFragment();
                break;

            case 2:
                fragment = new EmployeeWiseProcurementAnalyticsFragment();
                break;

            case 3:
                fragment = new EmployeeWiseWorkOrdersAnalyticsFragment();
                break;
        }

        assert fragment != null;
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getCount() {
        return 4;
    }

    @Override
    public CharSequence getPageTitle(int position) {
        switch (position) {
            case 0:
                return "Estimations" + " (" + employeeInfo.getEstimationDetails().size() + ")";

            case 1:
                return "Detailed Est" + " (" + employeeInfo.getDetailedEstimationDetails().size() + ")";

            case 2:
                return "Procurements" + " (" + employeeInfo.getProcurementDetails().size() + ")";

            case 3:
                return "Work Orders" + " (" + employeeInfo.getWorkOrderDetails().size() + ")";
        }
        return "";
    }

}
