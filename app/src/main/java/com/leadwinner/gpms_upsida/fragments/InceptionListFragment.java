package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.WorkInceptionListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.models.AlertFilterDailogUtils;
import com.leadwinner.gpms_upsida.models.EmployeeDetailsUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 22/03/2018.
 */

public class InceptionListFragment extends ListFragment implements
        AbsListView.OnScrollListener
, TextWatcher, TextView.OnEditorActionListener,Utils.FilterDialogListener,View.OnClickListener {
    private View rootView;
    private Context context;
    private TextView msg_tv, winCode_tv;
    private List<WorkInceptionEntity> list;
    private ProgressDialog dialog;
    private WorkInceptionListAdapter adapter;
    private Bundle bundle;
    private EditText search_et;
    private String qcInspectionid;
    private boolean isActiveWork;
    private int itemShown = 0;
    private int temp = -1;
    private ImageView searchClear;
    private LinearLayout layout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.inception_list, container, false);
        context = getActivity();
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        searchClear=rootView.findViewById(R.id.imageClear);
        layout=rootView.findViewById(R.id.linear);
        winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        search_et.addTextChangedListener(this);
        search_et.setOnEditorActionListener(this);
        winCode_tv.setVisibility(View.GONE);
        prepareFilterIcons();
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        bundle = getArguments();

        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.inception));
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getInceptionList();
        } else {
            layout.setVisibility(View.GONE);
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
       SearchUtil.clearImageButton(search_et,searchClear);
        //search_et.setVisibility(View.GONE);
        return rootView;

    }

    private void getInceptionList() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, requireArguments().getString("win_code"));
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getInceptionListData(mobileRequestEntity).enqueue(new Callback<List<WorkInceptionEntity>>() {
            @Override
            public void onResponse(Call<List<WorkInceptionEntity>> call, Response<List<WorkInceptionEntity>> response) {
                dialog.dismiss();
                if (response.isSuccessful()) {
                    Log.e("API Response", response.body().toString());

                    ((MainActivity)context).cliearFilterData();
                    list = response.body();
                    if (list != null && !list.isEmpty()) {
                        adapter = new WorkInceptionListAdapter(getActivity(), list, msg_tv,1);
                        setListAdapter(adapter);
                        search_et.setVisibility(View.VISIBLE);
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                        msg_tv.setVisibility(View.GONE);
                        layout.setVisibility(View.VISIBLE);


                    }else {
                        msg_tv.setVisibility(View.VISIBLE);
                        msg_tv.setText(getString(R.string.no_data_found));
                        setListAdapter(null);

                    }
                } else {
                    msg_tv.setVisibility(View.VISIBLE);
                    msg_tv.setText(getString(R.string.no_data_found));
                    setListAdapter(null);
                }

            }

            @Override
            public void onFailure(Call<List<WorkInceptionEntity>> call, Throwable t) {
                t.printStackTrace();
                msg_tv.setVisibility(View.VISIBLE);
                msg_tv.setText(getString(R.string.no_data_found));
                dialog.dismiss();
            }
        });
    }
    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

        int lastInScreen = firstVisibleItem + visibleItemCount;
        int totalRecords = -1;

/*        if (loginDetails.isAdmin()) {*/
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
      /*  } else {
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
        }*/
    }
    public void prepareFilterIcons(){
        FloatingActionButton filterFab = rootView.findViewById(R.id.filter_fab);
        filterFab.setOnClickListener(this);
        filterFab.show();
    }
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.filter_fab) {
            EmployeeDetailsUtils.getEmployeesForFilter(context, Utils.MODULES.INCP.name(),false);
            AlertFilterDailogUtils.setOnFilterDialogListener(this);
        }
    }
    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {

        try {
               getInceptionList();
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        try {
            boolean ii=Utils.getPermission2(context,Utils.PERMISSION_MOB_INCEPTION_VIEW);
            if (ii)
            {
                WorkInceptionEntity entity = (WorkInceptionEntity) l.getItemAtPosition(position);
                Fragment fragment = new InceptionViewFragment();
                Bundle bundle1 = new Bundle();
                bundle1.putString("work_name", entity.getWorkName());
                bundle1.putString("winCode", entity.getWinCode());
                fragment.setArguments(bundle1);
                FragmentManager manager = requireActivity().getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                transaction.addToBackStack(fragment.getClass().getName());
                transaction.replace(R.id.container, fragment);
                transaction.commit();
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
       if (adapter!=null)adapter.search(s.toString());
        SearchUtil.searchingList(search_et,searchClear);

    }



    @Override
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        return false;
    }

}

