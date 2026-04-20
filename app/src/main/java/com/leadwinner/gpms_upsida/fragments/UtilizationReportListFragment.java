package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.JsonElement;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.UtilizationReportAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminSanctionListEntity;
import com.leadwinner.gpms_upsida.dao.entity.AsnView;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UtilizationReportViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.UtilizationWorksListEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.IOException;
import java.util.List;

import okhttp3.internal.Util;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UtilizationReportListFragment  extends ListFragment implements View.OnClickListener, Utils.FilterDialogListener
{
    View rootView;
    private TextView msg_tv;
    private HttpHelper netHelper;
    private ProgressDialog dialog;
    private Context context;
    private List<AsnView> utilizationReportViewEntityList;
    private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity;
    private double estAmount;
    private FloatingActionButton filter_fab;
    private String senderSearchValue=null;
    private String receiverSearchValue=null;
    private String statusSearchValue=null;
    private EditText search_et;
    private UtilizationReportAdapter utilizationReportAdapter;
    private ImageView imageClear;
    private LinearLayout layout;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
         rootView = inflater.inflate(R.layout.to_be_checked_list, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        filter_fab =  rootView.findViewById(R.id.filter_fab);
        imageClear=rootView.findViewById(R.id.imageClear);
        layout=rootView.findViewById(R.id.linear);
        filter_fab.setOnClickListener(this);
        context = getActivity();
        getUtilizationData();
        search_et = rootView.findViewById(R.id.search_et);

        search_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (utilizationReportAdapter!=null)utilizationReportAdapter.search(editable.toString());
                if(search_et.getText().toString()!=null) {
                    imageClear.setVisibility(View.VISIBLE);
                }
                search_et.setOnKeyListener(new View.OnKeyListener() {
                    @Override
                    public boolean onKey(View view, int i, KeyEvent keyEvent) {
                        if(i==keyEvent.KEYCODE_DEL)
                        {
                            imageClear.setVisibility(View.GONE);
                        }
                        return false;
                    }
                });
            }
        });
        imageClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                search_et.getText().clear();
                imageClear.setVisibility(View.GONE);
            }
        });
        ((MainActivity)context).setToolbarTitle("Utilization Report");
        return rootView;
        
    }
    private void getUtilizationData()
    {
        if(NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity()))
        {
            sendRequestforUtilization();
        }
        else
        {
            Toast.makeText(getActivity(), "No Internet.Please check Your connection", Toast.LENGTH_SHORT).show();
            msg_tv.setVisibility(View.VISIBLE);
//            msg_tv.setText(getString(R.string.no_data_found));
        }
    }
    public void sendRequestforUtilization()
    {
        MobileRequestEntity mobileRequestEntity=Utils.setMobReqEntity(context,"");
        mobileRequestEntity.setStatusType(1);
        dialog=ProgressDialog.show(context,"","Please Wait");
        APIService apiService=ApiUtils.getAPIService();
        apiService.getUtilizationData(mobileRequestEntity).enqueue(new Callback<List<AsnView>>() {
            @Override
            public void onResponse(Call<List<AsnView>> call, Response<List<AsnView>> response) {
                ((MainActivity)context).cliearFilterData();
                dialog.dismiss();
                Log.d("responseUtilization11", "onResponse: "+response.body());
                if(response.code()==Utils.OK)
                {
                    utilizationReportViewEntityList=response.body();
                    Log.d("responseUtilization", "onResponse: "+response.body());
                    if(utilizationReportViewEntityList != null && utilizationReportViewEntityList.size() > 0)
                    {
                        utilizationReportAdapter=new UtilizationReportAdapter(getContext(),utilizationReportViewEntityList,Utils.ApprovalStages.UDASN.name(),msg_tv);
                        setListAdapter(utilizationReportAdapter);
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                      //  filter_fab.show();
                        search_et.setVisibility(View.VISIBLE);
                        msg_tv.setVisibility(View.GONE);
                        layout.setVisibility(View.VISIBLE);
                    }
                    else
                    {
                        setListAdapter(null);
                        search_et.setVisibility(View.GONE);
//                        filter_fab.hide();
                        msg_tv.setVisibility(View.VISIBLE);
                        msg_tv.setText(getString(R.string.no_data_found));
                        layout.setVisibility(View.GONE);
                    }

                }else if(response.code()==Utils.UNAUTHORISED)
                {
                    String msg="Session expired";

                    try {
                        msg=response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                }
                else
                {
                    Toast.makeText(context,context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<AsnView>> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }
//    @Override
//    public void onListItemClick(ListView l, View v, int position, long id) {
//        super.onListItemClick(l, v, position, id);
//        estAmount = ((AdminSanctionListEntity) l.getItemAtPosition(position)).getEstimatedAmount();
//        try {
//            boolean ii=Utils.getPermission2(context,Utils.PERMISSION_MOB_UDASN_VIEW);
//            Log.e("getPermission12",ii+"");
//            if (ii)
//            {
//                if (((AdminSanctionListEntity) l.getItemAtPosition(position)).getCurrentStatus()!=null){
//                    Fragment fragment;
//                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
//                    Bundle bundle = new Bundle();
//
//                    fragment = new InternalWorkAprrovalViewFragment();
//
//                    bundle.putString("winCode", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getWinCode());
//                    bundle.putString("fileNumber", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getFileNumber());
//                    bundle.putString("nextApproverEmployeeId", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getNextApproverEmployeeId());
//                    bundle.putString("nextApproverDesignation", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getNextApproverDesignation());
//                    bundle.putString("nextApproverName", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getNextApproverName());
//                    bundle.putBoolean("isFromList",true);
//                    bundle.putDouble("estimateAmt", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getEstimatedAmount());
//                    bundle.putString("work_name", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getWorkName());
//                    bundle.putBoolean("isPreliminaryEstimate", ((AdminSanctionListEntity) l.getItemAtPosition(position)).isPreliminaryEstimate());
//                    bundle.putString("status", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getCurrentStatus());
//                    bundle.putString("uldId", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getUlbId());
//                    bundle.putString("id", ((AdminSanctionListEntity) l.getItemAtPosition(position)).getId());
//
//                    fragment.setArguments(bundle);
//                    FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
//                    fragmentTransaction.replace(R.id.container, fragment);
//                    fragmentTransaction.addToBackStack(fragment.getClass().getName());
//                    fragmentTransaction.commit();
//                }
//            }
//            else
//            {
//                Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
//            }
//
//        }catch (Exception e){
//            Log.e(Utils.EXCEPTION,e.toString());
//        }
//
//    }


    @Override
    public void onClick(View view) {

    }

    @Override
    public void onFinishedFilterDialog(String receiver, String sender) {

    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) getActivity()).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
