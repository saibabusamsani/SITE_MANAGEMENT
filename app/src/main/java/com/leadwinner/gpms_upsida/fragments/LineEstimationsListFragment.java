package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.LineEstimationsListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AnalitcsUtils;
import com.leadwinner.gpms_upsida.models.EmployeeDetailsUtils;
import com.leadwinner.gpms_upsida.models.AlertFilterDailogUtils;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 30/04/2016.
 */
public class LineEstimationsListFragment extends ListFragment implements TextView.OnEditorActionListener,
        TextWatcher,  Utils.FilterDialogListener,View.OnClickListener ,Callback<List<LineEstimationListEntity>> {
    private View rootView;
    //  private GetLineEstimatesTask getLineEstimatesTask;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private FloatingActionButton filter_fab;
    public LineEstimationsListAdapter adapter;
    private Context context;
    private List<LineEstimationListEntity> lineEstimationsList;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private boolean isInternalPage;
    private String ulbId;
    private ImageView searchClear;
    private LinearLayout layout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        searchClear=rootView.findViewById(R.id.imageClear);
        layout=rootView.findViewById(R.id.linear);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
        filter_fab.show();

        /*if (getArguments() != null) {
            ulbId = getArguments().getString("ulb_id", null);
        }*/
        context = getActivity();
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        ulbId = loginDetails.getUlbCode();

        //    search_et.setText("");
        filteredData = new LinkedHashMap<>();
        isInternalPage = getArguments().getBoolean("is_internal_page");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

            getLineEstimatesList();

        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
        ((MainActivity) context).setToolbarTitle(SPHelper.getSP(getContext(),"estimationLabel")+"");

        filter_fab.setOnClickListener(this);
        SearchUtil.clearImageButton(search_et,searchClear);
        return rootView;
    }



    private void getLineEstimatesList() {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        APIService apiService = ApiUtils.getAPIService();

    
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(ulbId));
            apiService.getEstimationList(mobileRequestEntity).enqueue(this);
      

        progressBar.setVisibility(View.VISIBLE);

    }


    @Override
    public void onResponse(Call<List<LineEstimationListEntity>> call, Response<List<LineEstimationListEntity>> response) {

        if (response.isSuccessful()) {
            ((MainActivity)context).cliearFilterData();

            lineEstimationsList = response.body();
            Log.w("lineEstimationsList","data not coming from api"+lineEstimationsList.toString());
            if (lineEstimationsList != null && !lineEstimationsList.isEmpty()) {

               // Collections.reverse(lineEstimationsList);
                adapter = new LineEstimationsListAdapter(getActivity(), lineEstimationsList, msg_tv);
                setListAdapter(adapter);
                Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                //  updateUnreadCount(Utils.getUnreadEstimatesCount(lineEstimationsList));

                search_et.setVisibility(View.VISIBLE);
                msg_tv.setVisibility(View.GONE);
                layout.setVisibility(View.VISIBLE);

                search_et.addTextChangedListener(LineEstimationsListFragment.this);
                search_et.setOnEditorActionListener(LineEstimationsListFragment.this);
            }else if(response.code()==Utils.UNAUTHORISED){
                String msg = "Session expired";
                try {
                    msg = response.errorBody().string().toString();
                }catch (Exception e){
                    Log.e(Utils.EXCEPTION,e.toString());
                }
                Utils.sessionExpired(context,""+msg);
            } else {
                msg_tv.setVisibility(View.VISIBLE);
                msg_tv.setText(getString(R.string.no_data_found));
                searchClear.setVisibility(View.GONE);
                if (adapter!=null)
                {
                    //adapter.update();
                    getListView().setAdapter(null);
                }

                if (((MainActivity) getActivity()).toolbar.getMenu() != null
                        && ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.filter) != null) {
                    ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.filter).setVisible(false);
                }
            }
            if (search_et.getText().toString().length() != 0) {
                adapter.search(search_et.getText().toString());
            }
            progressBar.setVisibility(View.GONE);
        }
    }

    @Override
    public void onFailure(Call<List<LineEstimationListEntity>> call, Throwable t) {
        Toast.makeText(context,
                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                .show();
        Log.w("Http", "" + t.toString());
        progressBar.setVisibility(View.GONE);
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);



        try {
            boolean ii=Utils.getPermission2(context,Utils.PERMISSION_ESTIMATES_VIEW_NEW);
            Log.e("getPermission12",ii+"");
            if (ii)
            {
                String winCode = ((LineEstimationListEntity) l.getItemAtPosition(position)).getWinCode();
                boolean isEstimationApproved = ((LineEstimationListEntity) l.getItemAtPosition(position)).isEstimationApproved();

        /*if (((LineEstimationListEntity) l.getItemAtPosition(position)).getReadStatus() == 0) {
            Utils.changeReadStatusData(context, winCode, Utils.ReadStatusType.ESTIMATION);
        }*/


                Fragment fragment = new LineEstimationDetailsFragment();

                if (fragment != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("winCode", winCode);
                    bundle.putBoolean("isEstimationApproved", isEstimationApproved);
                    fragment.setArguments(bundle);
                    FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
                    fragmentTransaction.replace(R.id.container, fragment);
                    fragmentTransaction.addToBackStack(fragment.getClass().getName());
                    fragmentTransaction.commit();
                }
            }else
            {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }
        }catch ( Exception e)
        {
            Log.e(Utils.EXCEPTION,e.toString());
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
        if (adapter != null)adapter.search(s.toString());
        SearchUtil.searchingList(search_et,searchClear);
    }

    //after entering text for search, hide soft keyboard
    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    /*@Override
    public void onStart() {
        super.onStart();

        // Below condition is like this because the onStart may get called before the completion of async task. Here null condion is okay because if there is not list we will get size 0.
        if (lineEstimationsList == null || lineEstimationsList.size() != 0) {
            ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.only_filter_menu);
            ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        }

    }

    @Override
    public void onStop() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }*/

    private void showFilter() {

        FilterFragment filterFragment = new FilterFragment();
        filterFragment.setCurrentFragment(this);

        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.addToBackStack(filterFragment.getClass().getName());
        transaction.add(R.id.container, filterFragment);
        transaction.commit();
    }

    public LinkedHashMap<String, ArrayList<String>> getFilteredData() {
        return filteredData;
    }

//    public void prepareFilterIcons(){
//        FloatingActionButton filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
//        filter_fab.setOnClickListener(this);
//        filter_fab.show();
//    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
        case R.id.filter_fab:
            EmployeeDetailsUtils.getEmployeesForFilter(context, Utils.MODULES.EST.name(),false);
            AlertFilterDailogUtils.setOnFilterDialogListener(this);
        }
    }
    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {

        try {
            getLineEstimatesList();
        }catch (Exception e){

        }

    }
    @Override
    public void onStart() {
        super.onStart();
        AnalitcsUtils.addAnalyticsButtn(context, Utils.WORK_STAGES.ESTIMATIONS.name());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) getActivity()).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        }catch (Exception e){
        }
    }
}
