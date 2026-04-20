package com.leadwinner.gpms_upsida.fragments;

import android.os.AsyncTask;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.material.tabs.TabLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.EmployeeAnalyticsPagerAdapter;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeDetailsAnalyticsEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeWorkStatusAnalyticsEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class EmployeeAnalyticsTabParent extends Fragment {
    private TabLayout tabLayout;
    private TextView employee_tv;
    private ViewPager viewPager;
    private EmployeeWorkStatusAnalyticsEntity employeeEntity;
    private EmployeeDetailsAnalyticsEntity employeeDetailsAnalyticsEntity;
    private GetEmployeeAnalyticsInfoTask getEmployeeAnalyticsInfoTask;
    private String ulbId;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.employee_analytics_tab_parent, container, false);
        tabLayout = (TabLayout) rootView.findViewById(R.id.tabs);
        employee_tv = (TextView) rootView.findViewById(R.id.employee_tv);
        viewPager = (ViewPager) rootView.findViewById(R.id.view_pager);

        employeeEntity = (EmployeeWorkStatusAnalyticsEntity) getArguments().getSerializable("employee_info");
        ulbId = getArguments().getString("ulb_id");

        if (employeeEntity != null) {
            showEmployeeAnalyticsInfo();
        }
        return rootView;
    }

    /**
     * Checks if internet connection is available or not. And executes the AsyncTask only if there is internet connectivity,
     * otherwise shows corresponding message to the user.
     */
    private void showEmployeeAnalyticsInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getEmployeeAnalyticsInfoTask = new GetEmployeeAnalyticsInfoTask();
            getEmployeeAnalyticsInfoTask.execute();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private class GetEmployeeAnalyticsInfoTask extends AsyncTask<Void, Void, Void> {
        final HttpHelper netHelper = new HttpHelper(getActivity());

        @Override
        protected Void doInBackground(Void... params) {
            try {
                employeeDetailsAnalyticsEntity = netHelper.getEmployeeAnalyticsInfo(employeeEntity.getEmployeeId(),ulbId);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            if (employeeDetailsAnalyticsEntity != null) {
                employee_tv.setText(Html.fromHtml("<u>" + employeeEntity.getEmployeeName() + " (" + employeeEntity.getDesignationName() + ")</u>"));
                EmployeeAnalyticsPagerAdapter pagerAdapter = new EmployeeAnalyticsPagerAdapter(getChildFragmentManager(), employeeDetailsAnalyticsEntity);
                viewPager.setAdapter(pagerAdapter);
                tabLayout.setupWithViewPager(viewPager);
            } else {
                Toast.makeText(getActivity(), getString(R.string.no_data_found), Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (getEmployeeAnalyticsInfoTask != null) {
            getEmployeeAnalyticsInfoTask.cancel(true);
            getEmployeeAnalyticsInfoTask = null;
        }
    }
}
