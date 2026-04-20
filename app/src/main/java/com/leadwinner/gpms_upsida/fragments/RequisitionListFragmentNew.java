package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.RequisitionAdaper;
import com.leadwinner.gpms_upsida.dao.RequisitionDAO;
import com.leadwinner.gpms_upsida.dao.RequisitionFunctinariesDAO;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * @author Parvez
 * The type Requisition list fragment new.
 */
public class RequisitionListFragmentNew extends ListFragment
        implements Utils.FilterDialogListener, TextWatcher, TextView.OnEditorActionListener,
        AbsListView.OnScrollListener, View.OnClickListener {

    /**
     * The Adapter.
     */
    public RequisitionAdaper adapter;
    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private ProgressDialog dialog;
    private Context context;
    private String ulbId;
    private List<RequisitionEntity> requisitionList;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private int itemShown = 0;
    private int temp = -1;
    private String search = "";
    private LoginResponseEntity loginDetails;
    private int menuTemp = 0;
    private String empId = "";
    private FloatingActionButton filter_fab;
    private ImageView searchClear;
    private LinearLayout layout;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.requisition_list, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        searchClear = rootView.findViewById(R.id.imageClear);
        layout = rootView.findViewById(R.id.linear);
        msg_tv = rootView.findViewById(R.id.msg_tv);
        search_et = rootView.findViewById(R.id.search_et);

        filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);


        context = getActivity();
        loginDetails = Utils.getLoginDetails(context);
        filteredData = new LinkedHashMap<>();

        search = "";
        Log.w("aaaaaaaaa", search);
        empId = SPHelper.getSP(context, "empDesgId");
        search_et.setText(null);
        temp = -1;
        requisitionList = new ArrayList<>();
        getWorksList();
        // setHasOptionsMenu(true);
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.requisition));

        /*
         * If a User Logged in as Admin or Super admin we are fetching works from server directly.*/
        if (loginDetails.isSuperAdmin() || loginDetails.isAdmin()) {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getRequisitionList();
            } else {
                layout.setVisibility(View.GONE);
                msg_tv.setText(getString(R.string.no_data_found));
                msg_tv.setVisibility(View.VISIBLE);
                Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
            }
        }

        // list.setOnScrollListener(this);
        //	filter_fab.setOnClickListener(this);
        search_et.setOnClickListener(this);
        SearchUtil.clearImageButton(search_et, searchClear);
        //  }
        return rootView;
    }

    @Override
    public void onResume() {
        super.onResume();
        search = "";
        search_et.setText(null);

    }

    @Override
    public void onPause() {
        super.onPause();

    }

    @Override
    public void onStart() {
        super.onStart();
        menuTemp = 0;

    }

    /*
     * Removing the menu on Fragment Stop */
    @Override
    public void onStop() {
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
        SPHelper.setSP(getActivity(), "menu_worklist", "1");
        super.onStop();
    }

    /*
     * Retreiving works from local DB by passing Employee id to RequisitionDAO.loadAllWorksEmpWise() method.
      *As a work can have multiple Employees assigned to it ,
      We are retreiving the works which are assigned to current employee.
     */
    private void getWorksList() {

        if (getArguments() != null) {
            ulbId = getArguments().getString("ulb_id");
        }
        requisitionList.clear();
        try {
            Context context = getActivity();
            if (context == null) {
                return;
            }
//            ContentResolver resolver = requireActivity().getContentResolver();
            requisitionList = RequisitionDAO.loadAllWorksEmpWise(RequisitionFunctinariesDAO.getWorkId(empId, context), context, empId);
//            Cursor ulbIdCursor = resolver.query(OperationsProvider.CONTENT_URI_ULB, null, null, null, null);
            List<ULBEntity> ulbsList = ULBDAO.loadAllULBs(context);
            ulbId = String.valueOf(ulbsList.get(0).getId());
            //   }

        } catch (Exception e) {
            e.printStackTrace();
        }
        showWorksList();

    }

    /*
     *Below method retrieves works from the server which are in Requisitiom State
     *
     * Passing @MobileRequestEntity  as Body which contains all
     * the information about current employee.
     *
     * @params : MobileRequestEntity mobileRequestEntity as Body
     *
     * @retrieves :Retrieves Requisition list .*/
    private void getRequisitionList() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getRequisitionListData(mobileRequestEntity).enqueue(new Callback<List<RequisitionEntity>>() {
            @Override
            public void onResponse(Call<List<RequisitionEntity>> call, Response<List<RequisitionEntity>> response) {
                dialog.dismiss();

				if (response.isSuccessful()) {
                    requisitionList = response.body();
                    if (requisitionList != null && !requisitionList.isEmpty()) {
                        showWorksList();
                        layout.setVisibility(View.VISIBLE);

                    } else {

                        msg_tv.setVisibility(View.VISIBLE);
                        msg_tv.setText(getString(R.string.no_data_found));
                    }
                } else {
                    msg_tv.setVisibility(View.VISIBLE);
                    msg_tv.setText(getString(R.string.no_data_found));
                }

            }

            @Override
            public void onFailure(Call<List<RequisitionEntity>> call, Throwable t) {
                t.printStackTrace();
                msg_tv.setVisibility(View.VISIBLE);
                msg_tv.setText(getString(R.string.no_data_found));
                dialog.dismiss();
            }
        });
    }


    /*
     * On List item  click we are taking the required data from Requisition entity and
     * addning it to Bundle ,setting that bundle to Fragment as an arguments*/
    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        try {
            if (Utils.getPermission2(context, Utils.PERMISSION_MOB_REQUISITION_VIEW)) {
                Fragment fragment = new RequisitionListViewFragment();

                if (fragment != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("wincode", requisitionList.get(position).getWinCode());
                    bundle.putString("fileNumber", requisitionList.get(position).getFileNumber());
                    bundle.putString("work_name", requisitionList.get(position).getWorkName());
                    bundle.putString("ulb_code", requisitionList.get(position).getUlbCode());
                    bundle.putString("ulb_name", requisitionList.get(position).getUlbName());
                    bundle.putString("memo_no", requisitionList.get(position).getMemoNumber());
                    bundle.putString("client_name", requisitionList.get(position).getClientName());
                    bundle.putString("mainCategory", requisitionList.get(position).getMainCategory());
                    bundle.putLong("requisition_date", requisitionList.get(position).getRequisitionDate());
                    bundle.putString("scheme", requisitionList.get(position).getScheme());
                    bundle.putString("ward", requisitionList.get(position).getWard());
                    bundle.putString("department", requisitionList.get(position).getDepartment());
                    bundle.putString("natureOfWork", requisitionList.get(position).getNatureOfWork());
                    bundle.putString("recomondedBy", requisitionList.get(position).getRecommendedBy());
                    bundle.putString("areas", requisitionList.get(position).getAreas().toString());
                    bundle.putString("description", requisitionList.get(position).getRequisitionDescription());
                    bundle.putStringArrayList("typeOfWorks", (ArrayList<String>) requisitionList.get(position).getTypeOfWorks());
                    fragment.setArguments(bundle);
                    FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
                    fragmentTransaction.replace(R.id.container, fragment);
                    fragmentTransaction.addToBackStack(fragment.getClass().getName());
                    fragmentTransaction.commit();
                }
            } else {
                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void prepareFilterIcons() {
        FloatingActionButton filter_fab = (FloatingActionButton) rootView.findViewById(R.id.filter_fab);
        filter_fab.setOnClickListener(this);
        filter_fab.show();
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.filter_fab:
                SPHelper.setSP(context, "works_ulb_id", ulbId);
                //showFilter();
                break;
            case R.id.search_et:
                temp = -1;
                search = search_et.getText().toString().trim();
                break;
        }
    }
    /*
     * After retriecing the requisition list showWorksList() is called to show the list by setting all data to an adapter*/

    private void showWorksList() {
        if (requisitionList != null && !requisitionList.isEmpty()) {
            setListAdapter(null);
            adapter = new RequisitionAdaper(getActivity(), requisitionList, msg_tv, loginDetails.getEmployeeDesignationId());
            setListAdapter(adapter);
            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
            filter_fab.hide();
            search_et.setVisibility(View.VISIBLE);
            search_et.addTextChangedListener(this);
            search_et.setOnEditorActionListener(this);
            msg_tv.setVisibility(View.GONE);
            layout.setVisibility(View.VISIBLE);
//			prepareFilterIcons();
        } else {
            layout.setVisibility(View.GONE);
            msg_tv.setText(getString(R.string.no_data));
            msg_tv.setVisibility(View.VISIBLE);
        }
        progressBar.setVisibility(View.GONE);
        if (search_et.getText().toString().length() != 0) {
        }

    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    /*
     * Added Pagination onScroll of a listview .
     * while scrolling are showing toast with current visible item index*/
    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

        int lastInScreen = firstVisibleItem + visibleItemCount;
        int totalRecords = -1;


        getWorksList();


        if (loginDetails.isAdmin()) {
            if (lastInScreen != itemShown) {
                final Toast toast = Toast.makeText(
                        context,
                        String.valueOf(lastInScreen) + " of " + totalRecords,
                        Toast.LENGTH_LONG);
                toast.show();

                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        toast.cancel();
                    }
                }, 800);
                itemShown = lastInScreen;
            }
        } else {
            if (lastInScreen != itemShown) {
                final Toast toast = Toast.makeText(
                        context,
                        String.valueOf(lastInScreen) + " of " + totalItemCount,
                        Toast.LENGTH_LONG);
                toast.show();

                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        toast.cancel();
                    }
                }, 800);
                itemShown = lastInScreen;
            }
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
        if (adapter != null) adapter.search(s.toString());
        SearchUtil.searchingList(search_et, searchClear);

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

    /**
     * Gets filtered data.
     *
     * @return the filtered data
     */
    public LinkedHashMap<String, ArrayList<String>> getFilteredData() {
        return filteredData;
    }

    /**
     * Show filter.
     * Popup will be shown up here with required filtering options.
     */
	/*public void showFilter() {
		FilterFragment filterFragment = new FilterFragment();
		filterFragment.setCurrentFragment(this);
		FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
		transaction.addToBackStack("GPMS Dashboard");
		transaction.add(R.id.container, filterFragment);
		transaction.commit();
	}
*/
    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {

    }

}
