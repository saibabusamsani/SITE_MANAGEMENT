package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BOQListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Administrator on 9/2/2017.
 */

public class MilestoneViewFragment extends ListFragment implements TextWatcher, TextView.OnEditorActionListener {
    private View rootView;
    private ProgressBar progressBar;
    private MilestoneViewEntity milestoneViewEntity;
    private String milestoneNumber, milestoneName;
    private TextView days_tv,start_date_tv, end_date_tv, percentage_completed_tv, status_tv, description_tv, msg_tv, milestone_name_tv;
    private EditText search_et;
    private BOQListAdapter adapter;
    private Context context;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.milestone_view, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        milestone_name_tv = (TextView) rootView.findViewById(R.id.milestone_name_tv);
        start_date_tv = (TextView) rootView.findViewById(R.id.start_date_tv);
        end_date_tv = (TextView) rootView.findViewById(R.id.end_date_tv);
        percentage_completed_tv = (TextView) rootView.findViewById(R.id.percentage_completed_tv);
        status_tv = (TextView) rootView.findViewById(R.id.status_tv);
        description_tv = (TextView) rootView.findViewById(R.id.description_tv);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        days_tv = (TextView) rootView.findViewById(R.id.days_tv);

        context = getActivity();
        milestoneNumber = getArguments().getString("milestone_number", null);

        getBOQList();
        ((MainActivity)context).setToolbarTitle(getResources().getString(R.string.milestone));
        return rootView;
    }

    private void getBOQList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
           /* GetMilestoneViewTask getMilestoneViewTask = new GetMilestoneViewTask();
            getMilestoneViewTask.execute();*/
           getMilestoneList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getMilestoneList() {

        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,milestoneNumber);
        progressBar.setVisibility(View.VISIBLE);

        APIService apiService = ApiUtils.getAPIService();
        apiService.getMilestoneBOQ(mobileRequestEntity).enqueue(new Callback<MilestoneViewEntity>() {
            @Override
            public void onResponse(Call<MilestoneViewEntity> call, Response<MilestoneViewEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                try {
                    if (response.code() == Utils.OK) {
                        milestoneViewEntity = response.body();
                        if (milestoneViewEntity != null) {
                            populate();
                        }
                    }  else if(response.code()==Utils.UNAUTHORISED){
                        String msg = "Session expired";
                        try {
                            msg = response.errorBody().string().toString();
                        }catch (Exception e){
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        Utils.sessionExpired(context,""+msg);
                    } else {
                        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION,e.toString());
                }
            }

            @Override
            public void onFailure(Call<MilestoneViewEntity> call, Throwable t) {
                Utils.failureCase(context,progressBar,t.toString());


            }
        });
    }

    private void populate() {
        milestone_name_tv.setText(milestoneViewEntity.getMilestoneName());
        start_date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(milestoneViewEntity.getStartDate())));
        end_date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(milestoneViewEntity.getEndDate())));
        try {
            Date dateBefore = new Date(milestoneViewEntity.getStartDate());
            Date dateAfter =new Date(milestoneViewEntity.getEndDate());
            long difference = dateAfter.getTime() - dateBefore.getTime();
            float daysBetween = ((difference / (1000*60*60*24))+1);
            int days= (int) daysBetween;
            days_tv.setText(""+days);
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }


        if (milestoneViewEntity.getProgressPercentage() != null) {
            Log.w("ProgressPercen", milestoneViewEntity.getProgressPercentage());
            percentage_completed_tv.setText(milestoneViewEntity.getProgressPercentage());
        }
        if (milestoneViewEntity.getMilestoneStatus() != null) {
            if (milestoneViewEntity.getMilestoneStatus().equals(Utils.MILESTONE_STATUS_COMPLETED)) {
                status_tv.setText(getString(R.string.completed));
            } else {
                status_tv.setText(getString(R.string.in_progress));
            }
        }

        showBOQs(milestoneViewEntity.getBoqEntities());
        description_tv.setText(milestoneViewEntity.getDescription());
    }

    private void showBOQs(List<BOQEntity> boqList) {
        if (boqList != null && !boqList.isEmpty()) {
            adapter = new BOQListAdapter(getActivity(), boqList,true,msg_tv);
            setListAdapter(adapter);
            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
            search_et.setVisibility(View.VISIBLE);
            search_et.addTextChangedListener(this);
            search_et.setOnEditorActionListener(this);
        } else {
            msg_tv.setVisibility(View.VISIBLE);
        }
        if (search_et.getText().toString().length() != 0) {
            adapter.search(search_et.getText().toString());
        }
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    //entering text for search
    @Override
    public void afterTextChanged(Editable s) {
        adapter.search(s.toString());
    }

    // after entering text for search, hide soft keyboard
    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }
}