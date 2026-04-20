package com.leadwinner.gpms_upsida.fragments;


import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.material.tabs.TabLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.IpwaListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Calendar;
import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class InPrincipleWorkApprovalSanctionListViewFragment extends Fragment
        implements  View.OnClickListener, DatePickerDialog.OnDateSetListener,
        Toolbar.OnMenuItemClickListener {


    private Context context;


    private IpwaListEntity ipwaListReqEntity;

    private long ipwaDate;

    private String winCode, phoneNumber, workName;
    private String ipwaName,ipwaNumber,ipwaComment,mainCategory;
    private TabLayout allTabs;
       private double estimationAmt;
    private String ulbId, ulbGradeId, specialType;
    private boolean isAuthorityStatus=false;
    private boolean isInPrincipleWorkApproved;
    private double ecv;
    private String status;
    private TextView  estimate_amt_tv;
    private TextView  work_status_tv;
    private TextView  work_name_tv;
    private TextView  wincode_tv;
    private TextView  ipwaName_tv;
    private TextView  ipwaNumber_tv;
    private TextView  mainCategory_tv;
    private TextView  ipwaDate_tv;
    private TextView  note_file_tv;
    private TextView  document_tv;

    LinearLayout Maincontainer ;
    IpwaListEntity ipwaListEntity;
    private Button createInception;
    private  View rootView;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRetainInstance(true);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
         rootView = inflater.inflate(R.layout.inprinciple_wa_sanction_checked_view_fragment, container, false);
        context = getActivity();


        createInception =   rootView.findViewById(R.id.create_inception);

        createInception.setOnClickListener(this);

         estimate_amt_tv = rootView.findViewById(R.id.est_amt_tv);
         work_status_tv = rootView.findViewById(R.id.work_status_tv);
         Maincontainer = rootView.findViewById(R.id.container);
        document_tv =  rootView.findViewById(R.id.document_tv);
        document_tv.setOnClickListener(this);


         work_name_tv =   rootView.findViewById(R.id.work_name_tv);


         wincode_tv =   rootView.findViewById(R.id.wincode_tv);

         ipwaName_tv =   rootView.findViewById(R.id.resolution_name_tv);
         ipwaNumber_tv =   rootView.findViewById(R.id.resolution_no_tv);
         mainCategory_tv =   rootView.findViewById(R.id.main_category_tv);
         ipwaDate_tv =   rootView.findViewById(R.id.resolution_date_tv);
         note_file_tv =   rootView.findViewById(R.id.note_file_tv);



        allTabs =  rootView.findViewById(R.id.result_tabs);

        winCode=getArguments().getString("winCode");

        getInPrincipleInfo();




        return rootView;
    }
    private void getInPrincipleInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getInPrincipleView();
        } else {
            if (getArguments().containsKey("nextApproverEmployeeId")) {
                if (ipwaListEntity==null)ipwaListEntity=new IpwaListEntity();
                ipwaListEntity.setInPrincipleWorkApprovalNumber(getArguments().getString("ipwaNumber"));
                ipwaListEntity.setInPrincipleWorkApprovalName(getArguments().getString("ipwaName"));
                ipwaListEntity.setInPrincipleWorkApprovalDate(getArguments().getLong("ipwaDate"));
                ipwaListEntity.setResolutionDate(getArguments().getString("resolutionDate"));
                ipwaListEntity.setCurrentStatus(getArguments().getString("currentStatus"));
                ipwaListEntity.setNextApproverEmployeeId(getArguments().getString("nextApproverEmployeeId"));
                ipwaListEntity.setWorkName(getArguments().getString("workName"));
                ipwaListEntity.setInPrincipleWorkApproved(getArguments().getBoolean("isInPrincipleWorkApproved"));
                populateData();
            }
//            Toast.makeText(getActivity(),
//                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
//                    .show();
        }
    }

    private void getInPrincipleView() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,"");
        mobileRequestEntity.setWinCode(winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getIPWAview(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", ""+response.toString());
                //   progressBar.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    // ipwaListEntity = response.body();

                    JsonObject object = response.body().getAsJsonObject();

                    try {
                        if (!object.get("response").isJsonNull())
                        {
                            ipwaListEntity = new Gson().fromJson(object.get("response").getAsJsonObject(), new TypeToken<IpwaListEntity>() {}.getType());
                            if (ipwaListEntity !=null) {

                                populateData();

                            }else
                            {

                            }

                        }
                    }catch (Exception e)
                    {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                }else if(response.code()== Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
                Log.w("Http", ""+t.toString());
                //progressBar.setVisibility(View.GONE);
            }
        });
    }
    private void populateData() {

        //  wincode_tv.setText(ipwaListEntity.getWinCode());
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        phoneNumber = loginDetails.getMobileNumber();
        status =ipwaListEntity.getCurrentStatus();

        isInPrincipleWorkApproved =ipwaListEntity.isInPrincipleWorkApproved();




        if (ipwaListEntity.getInPrincipleWorkApprovalNumber() !=null){
            ipwaNumber_tv.setText(ipwaListEntity.getInPrincipleWorkApprovalNumber());
        }else {
            ipwaNumber_tv.setText(" - ");
        }
        if (ipwaListEntity.getInPrincipleWorkApprovalName() !=null){
            ipwaName_tv.setText(ipwaListEntity.getInPrincipleWorkApprovalName());
        }else {
            ipwaName_tv.setText(" - ");
        }

        if (ipwaListEntity.getInPrincipleWorkApprovalDate() != 0){
            ipwaDate_tv.setText(DateAndTimeUtils.getTotalDateFormatted(ipwaListEntity.getInPrincipleWorkApprovalDate()));
        }else {
            ipwaDate_tv.setText(" - ");
        }

        if (ipwaListEntity.getInPrincipleWorkApprovalComment() !=null){
            note_file_tv.setText(ipwaListEntity.getInPrincipleWorkApprovalComment());
        }else {
            note_file_tv.setText(" - ");
        }
        if (ipwaListEntity.getMainCategory() !=null){
            mainCategory_tv.setText(ipwaListEntity.getMainCategory());
        }else {
            mainCategory_tv.setText(" - ");
        }
        if (ipwaListEntity.getCurrentStatus() !=null){
            work_status_tv.setText(ipwaListEntity.getCurrentStatus());
        }else {
            work_status_tv.setText(" - ");
        }

        estimate_amt_tv.setText("Estimate Amount: " + Utils.getAmount(ipwaListEntity.getEstimatedAmount()));
        wincode_tv.setText("(" + winCode + ")");
        work_name_tv.setText(ipwaListEntity.getWorkName());
        workName = ipwaListEntity.getWorkName();
        Utils.addFileNumberUI(context, winCode, ipwaListEntity.getFileNumber(), (ViewGroup) rootView, 0, true, true, 2, new float[]{0.45f, 0.05f, 0.5f}, R.color.transparent_black);


        ipwaListReqEntity = new IpwaListEntity();
        //technicalSanctionEntity.setDetailedEstimateId(estimationId);
        ipwaListReqEntity.setCurrentStatus("");
        ipwaListReqEntity.setWinCode(winCode);
        ((MainActivity) context).setToolbarTitle(""+ SPHelper.getSP(context,"inPrincipalWorkApprovalLabel"));

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())&&Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.IPWA.name())
                &&!isInPrincipleWorkApproved&&ipwaListEntity.getNextApproverEmployeeId()!=null
                &&ipwaListEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId()))
        {
            ApprovalFlowHelper.loadApprovalView(context,"IPWA",winCode,0,(ViewGroup) Maincontainer,1,"SUBMIT");
        }
        else if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())&&Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.IPWA.name())
                &&!isInPrincipleWorkApproved&&ipwaListEntity.getNextApproverEmployeeId()!=null
                &&ipwaListEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId()))
        {
            ((MainActivity)context).setFromFarwordApproved(true);
            ApprovalFlowHelper.loadApprovalView(context,"IPWA",winCode,0,(ViewGroup) Maincontainer,1,"SUBMIT");
        }
        try {

            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.IPWA.name())){
            if (isInPrincipleWorkApproved&&ipwaListEntity.getNextApproverEmployeeId()!=null
                    &&isInPrincipleWorkApproved&&ipwaListEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
                boolean ii = Utils.getPermission2(context, Utils.PERMISSION_INCEPTION_CREATE);
                Log.e("getPermission12", ii + "");
                if (ii) {
                    createInception.setVisibility(View.VISIBLE);
                } else {
                    createInception.setVisibility(View.GONE);
                }
            }else {
                createInception.setVisibility(View.GONE);

            }
            }else {
                createInception.setVisibility(View.VISIBLE);
            }
        }catch (Exception e)
        {
            Log.e(Utils.EXCEPTION,e.toString());
        }

    }




    // Based on status we are showing scrutiny and approve icons



    @Override
    public void onClick(View v) {
        FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        Bundle bundle = new Bundle();
        bundle.putString("phoneNumber", phoneNumber);
        bundle.putString("workFlowType", "DETAILED_ESTIMATION");
        bundle.putString("winCode", winCode);
        switch (v.getId()) {

            case R.id.document_tv:
                if (ipwaListEntity.getInPrincipleWorkApprovalFile()!=null) {
                    try {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + Uri.parse(ipwaListEntity.getInPrincipleWorkApprovalFile())));
                    startActivity(browserIntent);
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION,e.toString());
                }

                }else {
                    Toast.makeText(context, getString(R.string.no_document_found), Toast.LENGTH_SHORT).show();
                }
                break;
             case R.id.create_inception:
                 try
                 {
                     boolean ii=Utils.getPermission2(context,Utils.PERMISSION_INCEPTION_CREATE);
                     Log.e("getPermission12",ii+"");
                     if (ii)
                     {
                         Fragment fragment = new WorkInceptionFragment();

                         Bundle bundle2 = new Bundle();
                         bundle2.putString("wincode", winCode);
                         bundle2.putString("workname", workName);
                         bundle2.putString("mainCategory", ipwaListEntity.getMainCategory());
                         bundle2.putBoolean("isFromIPWA", true);
                         fragment.setArguments(bundle2);
                         FragmentManager manager = getActivity().getSupportFragmentManager();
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

                 break;


        }

    }


    @Override
    public void onPause() {
        super.onPause();
        getActivity().unregisterReceiver(updateListReceiver);
    }

    private final BroadcastReceiver updateListReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
           String type = intent.getExtras().getString("type");

            assert type != null;
            if (type.equals("start")) {
            } else {
                getInPrincipleInfo();
            }
        }
    };

        private void getDatePicker(Date date, FragmentTransaction transaction) {
        DatePickerFragment picker;
        if (date != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            int day = c.get(Calendar.DATE);
            int month = c.get(Calendar.MONTH);
            int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack(this);
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        } else {
            picker = new DatePickerFragment();
            picker.setCallBack(this);
        }
        picker.show(transaction, "dialog");
    }


    @Override
    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {


        Calendar c = Calendar.getInstance();
        c.set(year, monthOfYear, dayOfMonth);
        //date = c.getTime();
        Date date2 = Calendar.getInstance().getTime();
        //Log.w("selectdate",""+date.getTime()+"currentDate"+date2.getTime());
      /*  if (date.after(date2)) {
            Toast.makeText(context, R.string.select_proper_date, Toast.LENGTH_SHORT).show();
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            getDatePicker(date, transaction);
        } else {
            String date_str = Utils.getStatusHistoryFormattedDate(date);
            date_tv.setText(date_str);
        }*/
    }





    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();

        super.onStop();
    }

    @Override
    public void onResume()
    {
        getActivity().registerReceiver(updateListReceiver, new IntentFilter("OUTBOX_REFRESH"));
        try {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();

    }catch (Exception e){
        Log.e(Utils.EXCEPTION,e.toString());
    }
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.asn_doc_and_log_menu);
        ((MainActivity) context).toolbar.setOnMenuItemClickListener(this);

        super.onResume();
    }






    @Override
    public boolean onMenuItemClick(MenuItem item) {



        Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

        switch (item.getItemId()) {
            case R.id.info:
                Fragment fragment = new DocumentsForCommissioner();
                bundle.putInt("page_no", 1);
                bundle.putString("win_code", winCode);
               // bundle.putString("id", estimationId);
                bundle.putString("phoneNumber", phoneNumber);
                //bundle.putDouble("estimationAmount", estimationAmt);
                bundle.putString("status", status);
                bundle.putString("workName", workName);
                bundle.putString("ulbId", ulbId);
                bundle.putString("ulbGradeId", ulbGradeId);
                bundle.putString("specialType", specialType);
                bundle.putBoolean("authorityStatus", isAuthorityStatus);
             //   bundle.putBoolean("hasApprove", isInPrincipleApprovedStatus);
                Log.w("bundle", bundle.toString());
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
                break;
            case R.id.alert_messages:
                AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel(getContext(),winCode,Utils.MODULES.IPWA.name());
                alertsAndMessagesModel.getAlertsAndMessages(context,winCode,Utils.MODULES.IPWA.name());

                break;

                case R.id.log:
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                bundle.putString("detailEstimatedId", "");
                bundle.putString("winCode", winCode);
                bundle.putString("inPrincipleWorkApprovalName", ipwaName);
                bundle.putString("workFlowType", Utils.MODULES.IPWA.name());
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");
                break;
        }
        return false;
    }


}
