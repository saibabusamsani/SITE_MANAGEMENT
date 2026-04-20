package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.EmployeeWiseEstimationsAnalyticsListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeDetailsAnalyticsEntity;

/**
 * Created by Lopamudra on 24/01/2017.
 */
public class EmployeeWiseEstimationsAnalyticsFragment extends ListFragment {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.general_list, container, false);
        TextView msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);

        EmployeeDetailsAnalyticsEntity employeeEntity = (EmployeeDetailsAnalyticsEntity) getArguments().getSerializable("employee_details");
        if (employeeEntity != null && employeeEntity.getEstimationDetails() != null
                && !employeeEntity.getEstimationDetails().isEmpty()) {
            EmployeeWiseEstimationsAnalyticsListAdapter adapter = new EmployeeWiseEstimationsAnalyticsListAdapter(getActivity(), employeeEntity.getEstimationDetails());
            setListAdapter(adapter);
        } else {
            msg_tv.setVisibility(View.VISIBLE);
        }

        return rootView;
    }

    /*@Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        Fragment fragment = new LineEstimationsListFragment();
        FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.container, fragment);
        fragmentTransaction.addToBackStack(fragment.getClass().getName());
        fragmentTransaction.commit();
    }*/
}
