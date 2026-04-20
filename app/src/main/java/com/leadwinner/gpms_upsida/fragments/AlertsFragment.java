package com.leadwinner.gpms_upsida.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.ListFragment;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.AlertsListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AlertsEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.AlertsDateComparator;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A placeholder fragment containing a simple view.
 */
public class AlertsFragment extends ListFragment implements View.OnClickListener {

    private View rootView;
    private TextView msg_tv;
    private GetAlertsTask getAlertsTask;
    private ProgressBar progressBar;
    private HttpHelper netHelper;
    private String winCode;
    private List<AlertsEntity> alertsList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        netHelper = new HttpHelper(getActivity());
        if (getArguments() != null) {
            winCode = getArguments().getString("win_code", null);
        }
        //TODO get wincode
        Context context = getActivity();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.alerts));
        workName_tv.setText(getArguments().getString("work_name", ""));
        workName_tv.setVisibility(View.VISIBLE);
        workName_tv.setOnClickListener(this);

        getAlertsList();
        return rootView;
    }

    private void getAlertsList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getAlertsTask = new GetAlertsTask();
            getAlertsTask.execute();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    @Override
    public void onClick(View v) {
        // Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.work_name_tv, () ->
                Utils.showContentDialog(getActivity(), getArguments().getString("work_name", "")));

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }


    private class GetAlertsTask extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressBar.setVisibility(View.VISIBLE);
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                alertsList = netHelper.getAlertsList(winCode);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressBar.setVisibility(View.GONE);
            if (alertsList != null && !alertsList.isEmpty()) {
                Log.w("AlertsFrag", alertsList.toString());
                Collections.sort(alertsList, new AlertsDateComparator());
                AlertsListAdapter adapterNew = new AlertsListAdapter(getActivity(), alertsList);
                setListAdapter(adapterNew);
                Utils.showListItemsDetails(getContext(), (ListView) rootView.findViewById(android.R.id.list));
            } else {
                msg_tv.setText(getString(R.string.no_data));
                msg_tv.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (getAlertsTask != null) {
            getAlertsTask.cancel(true);
            getAlertsTask = null;
        }
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        LayoutInflater inflater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        AlertsEntity entity = (AlertsEntity) l.getItemAtPosition(position);
        assert inflater != null;
        View headerView = inflater.inflate(R.layout.dialog_header, null);
        TextView header_tv = (TextView) headerView.findViewById(R.id.header_tv);
        header_tv.setTypeface(Typeface.DEFAULT);
        header_tv.setText(entity.getSenderDesignation() + " ("
                + entity.getSenderFirstName() + " " + entity.getSenderLastName() + ")");

        View contentView = inflater.inflate(R.layout.alerts_dialog_custom_view, null);
        TextView message_tv = (TextView) contentView.findViewById(R.id.message_tv);
        TextView date_tv = (TextView) contentView.findViewById(R.id.time_tv);

        message_tv.setText(entity.getMessage());
        date_tv.setText(DateAndTimeUtils.getFormattedDateTime(entity.getCreatedAt()));

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setView(contentView);
        builder.setCustomTitle(headerView);
        builder.setPositiveButton(getString(R.string.ok), null);
        builder.show();
    }
}
