package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ULBObservationTrackerAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.SearchUtil;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 5/06/2018.
 */

public class ULBObersrvationFragment extends ListFragment implements View.OnClickListener {

    private String ulbId;

    private View rootView;
    private Context context;
    private TextView header_tv;
    private ULBObservationTrackerAdapter adapter;
    private FloatingActionButton filter_fab;
    private List<ULBObservationTrackerEntity> dataList;
    private ListView listView;
    private String mainCategory;
    private String scheme;
    private String budgetHead;
    private String wards;
    private String workStatus;
    private String sender;
    private String ulbName;
    private String ulbCode;
    private String receiver;
    private String senderEmployeeName;
    private String receiverEmployeeName;
    private long strStartDate;
    private long strEndDate;
    private ImageView searchClear;
    private LinearLayout linearLayout;
    private TextView msg_tv;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.ulb_obersvationlist_general_list, container, false);
        context = getActivity();
        ProgressBar progressBar = rootView.findViewById(R.id.progress_bar);
        EditText search_et = rootView.findViewById(R.id.search_et);
        header_tv = rootView.findViewById(R.id.header_tv);
        filter_fab = rootView.findViewById(R.id.filter_fab);
        listView = rootView.findViewById(android.R.id.list);
        searchClear = rootView.findViewById(R.id.imageClear);
        msg_tv = rootView.findViewById(R.id.msg_tv);
        linearLayout = rootView.findViewById(R.id.linear);
        linearLayout.setVisibility(View.GONE);

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getObservationData();

        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
        filter_fab.setOnClickListener(this);
        search_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
			/*	if (adapter != null) adapter.search(editable.toString());
				SearchUtil.searchingList(search_et, searchClear);*/
            }
        });
        SearchUtil.clearImageButton(search_et, searchClear);
        // }
        return rootView;
    }

    private void getObservationData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(), "");
//		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), "");

        if (strStartDate != 0 || strEndDate != 0 || mainCategory != null
                || wards != null || budgetHead != null || scheme != null || workStatus != null || sender != null || receiver != null) {
            header_tv.setVisibility(View.VISIBLE);
            List<String> list = new ArrayList<>();
            if (mainCategory != null) {
                list.add("Main Category-" + mainCategory);
            }
            if (wards != null) {
                list.add(" Wards - " + wards);
            }
            if (budgetHead != null) {
                list.add(" Budget Head - " + budgetHead);
            }
            if (scheme != null) {
                list.add(" Scheme - " + scheme);
            }
            if (workStatus != null) {
                list.add(" Work Status - " + workStatus);
            }
            if (strStartDate != 0) {
                list.add(" Start date - " + DateAndTimeUtils.getTotalDateFormatted(strStartDate));
            }

            if (strEndDate != 0) {
                list.add(" End date - " + DateAndTimeUtils.getTotalDateFormatted(strEndDate));
            }

            if (sender != null) {
                list.add(" Sender - " + senderEmployeeName);
            }
            if (receiver != null) {
                list.add(" receiver - " + receiverEmployeeName);
            }
            if (ulbCode != null) {
                list.add(" ulbCode - " + ulbCode);
            }
           /* header_tv.setText("category-" +mainCategory +", wards- "+wards+ ", Budget head- "+budgetHead+"\n"
            +"scheme-"+scheme+", Work Status "+ workStatus);*/
            Log.d("listobservationdata", "getObservationData: " + list.toString());
            header_tv.setText("" + list.toString());
            header_tv.setTextSize((float) 15.0);
        } else {
            header_tv.setVisibility(View.GONE);
        }


        if (strStartDate != 0 || strEndDate != 0) {
            mobileRequestEntity.setToDate(strEndDate);
            mobileRequestEntity.setFromDate(strStartDate);
        } else {
            mobileRequestEntity.setToDate(null);
            mobileRequestEntity.setFromDate(null);
        }

        mobileRequestEntity.setMainCategory(mainCategory);
        mobileRequestEntity.setWardName(wards);
        mobileRequestEntity.setBudget(budgetHead);
        mobileRequestEntity.setScheme(scheme);
        mobileRequestEntity.setSender(sender);
        mobileRequestEntity.setReceiver(receiver);
        mobileRequestEntity.setStatus(workStatus);
        mobileRequestEntity.setUlbCode(ulbCode);
//		((MainActivity) context).setSender(sender);
//		((MainActivity) context).setReceiver(receiver);
//		 Log.w("listofdata", "" + mobileRequestEntity1.toString());
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.progress_loading));
        apiService.getUlbObservationListData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    try {
                        JsonObject object = response.body().getAsJsonObject();

                        String inception = String.valueOf(object.get("inceptions"));
                        Log.d("inceptionString", "onResponse: " + inception);
                        String estimations = String.valueOf(object.get("estimations"));
                        String detailedEstimations = String.valueOf(object.get("detailedEstimations"));
                        String asn = String.valueOf(object.get("asn"));
                        String tsn = String.valueOf(object.get("tsn"));
                        String procurements = String.valueOf(object.get("procurements"));
                        String workOrders = String.valueOf(object.get("workOrders"));
                        String mbRecordings = String.valueOf(object.get("mbRecordings"));
                        String bills = String.valueOf(object.get("bills"));
                        String hindrances = String.valueOf(object.get("hindrances"));
                        String qcInspections = String.valueOf(object.get("qcInspections"));
                        String dprs = String.valueOf(object.get("dprs"));
                        String eoats = String.valueOf(object.get("eoats"));
                        String requisitions = String.valueOf(object.get("requisitions"));
                        String inPrincipleWorkApproval = String.valueOf(object.get("inPrincipleWorkApproval"));
                        String supplementary = String.valueOf(object.get("supplimentary"));
                        String sd = String.valueOf(object.get("sd"));
                        Log.d("supplementaryString", "onResponse: " + supplementary);

                        dataList = new ArrayList<>();
                        if (SPHelper.getBooleanSP(context, getString(R.string.requisition))) {
                            dataList.add(new ULBObservationTrackerEntity("Requisitions", requisitions, Utils.Stages.REQUISITIONS));
                        } else {
                            if (Utils.isEnabled(getContext(), Utils.MODULES.IPWA)) {
                                dataList.add(new ULBObservationTrackerEntity(SPHelper.getSP(context, "inPrincipalWorkApprovalAbbrevation"), inPrincipleWorkApproval, Utils.Stages.IN_PRINCIPLE_WORK_APPROVAL));
                            }
                        }
                        dataList.add(new ULBObservationTrackerEntity("Inception", inception, Utils.Stages.INCEPTIONS));
                        dataList.add(new ULBObservationTrackerEntity("" + SPHelper.getSP(getContext(), "estimationLabel"), estimations, Utils.Stages.ESTIMATIONS));
                        dataList.add(new ULBObservationTrackerEntity(SPHelper.getSP(context, "detailedEstimateLabelName"), detailedEstimations, Utils.Stages.DETAILED_ESTIMATIONS));
                        if (Utils.isEnabled(getContext(), Utils.MODULES.ASN)) {
                            dataList.add(new ULBObservationTrackerEntity("" + SPHelper.getSP(getContext(), "adminSanctionLabel"), asn, Utils.Stages.ADMIN_SANCTIONS));
                        }
                        dataList.add(new ULBObservationTrackerEntity("" + SPHelper.getSP(getContext(), "technicalSanctionLabel"), tsn, Utils.Stages.TECHNICAL_SANCTIONS));
                        dataList.add(new ULBObservationTrackerEntity("Procurements", procurements, Utils.Stages.PROCUREMENTS));
                        dataList.add(new ULBObservationTrackerEntity("LOA & Work Orders", workOrders, Utils.Stages.WORK_ORDERS));
                        dataList.add(new ULBObservationTrackerEntity("MBook Recordings", mbRecordings, Utils.Stages.MBRECORDINGS));
                        dataList.add(new ULBObservationTrackerEntity("QC Inspections", qcInspections, Utils.Stages.QC_INSPECTIONS));
                        dataList.add(new ULBObservationTrackerEntity("" + SPHelper.getSP(getContext(), "dprLabel"), dprs, Utils.Stages.DPRS));
                        dataList.add(new ULBObservationTrackerEntity("Hindrances", hindrances, Utils.Stages.HINDRANCES));
                        dataList.add(new ULBObservationTrackerEntity("EOATs", eoats, Utils.Stages.EOATS));
                        dataList.add(new ULBObservationTrackerEntity("Bills", bills, Utils.Stages.BILLS));
                        dataList.add(new ULBObservationTrackerEntity("Supplementary", supplementary, Utils.Stages.SUPPLEMENTARY));
                        dataList.add(new ULBObservationTrackerEntity("sd", sd, Utils.Stages.SD));
//                        dataList.add(new ULBObservationTrackerEntity("WorkSlips", workSlips, Utils.Stages.WORK_SLIPS));

                        // dataList = response.body();
                        if (dataList != null) {
                            filter_fab.show();
                            adapter = new ULBObservationTrackerAdapter(getActivity(), dataList, msg_tv);
                            listView.setAdapter(adapter);
                            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));

                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().toString();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.filter_fab) {
            SPHelper.setSP(context, "works_ulb_id", ulbId);

            ObservationFilterFragment filterFragment = new ObservationFilterFragment();
            filterFragment.setCurrentFragment(this);

            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            String backStackName = filterFragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            transaction.add(R.id.container, filterFragment);
            transaction.commit();
        }
    }

    public void applyFilter() {

        getObservationData();

    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        ULBObservationTrackerEntity details = dataList.get(position);
        Bundle bundle = new Bundle();
        bundle.putString("win_code", details.getWinCode());
        bundle.putString("work_name", details.getWorkName());
        bundle.putString("stage", "" + details.getStage());
        bundle.putString("mainCategory", "" + mainCategory);
        bundle.putString("scheme", "" + scheme);
        bundle.putString("budgetHead", "" + budgetHead);
        bundle.putString("wards", "" + wards);
        bundle.putString("workStatus", "" + workStatus);
        bundle.putLong("strStartDate", strStartDate);
        bundle.putLong("strEndDate", strEndDate);
        bundle.putString("employeeNameSender", "" + sender);
        bundle.putString("employeeNameReciever", "" + receiver);
        bundle.putString("ulbCode",ulbCode);
        Fragment fragment = null;
        switch (details.getStage()) {
            case INCEPTIONS:
            case IN_PRINCIPLE_WORK_APPROVAL:
            case ESTIMATIONS:
            case REQUISITIONS:
            case PROCUREMENTS:
            case DETAILED_ESTIMATIONS:
            case ADMIN_SANCTIONS:
            case TECHNICAL_SANCTIONS:
            case WORK_ORDERS:
                fragment = new ObservationsWorksList();
                break;
            case QC_INSPECTIONS:
                fragment = new ObservationsQCInspectionList();
                break;
            case MBRECORDINGS:
                fragment = new ObservationsMBRecordList();
                break;
            case HINDRANCES:
                fragment = new ObservationsHindranceList();
                break;
            case EOATS:
                fragment = new ObservationsEOATList();
                break;
            case DPRS:
                fragment = new ObservationsDPRList();
                break;
            case BILLS:
                fragment = new ObservationsBillList();
                break;
            case SUPPLEMENTARY:
                fragment = new ObservationSupplementaryList();
                break;
            case SD:
                fragment = new ObservationSDlistFragment();
        }
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getBudgetHead() {
        return budgetHead;
    }

    public void setBudgetHead(String budgetHead) {
        this.budgetHead = budgetHead;
    }

    public String getWards() {
        return wards;
    }

    public void setWards(String wards) {
        this.wards = wards;
    }

    public String getWorkStatus() {
        return workStatus;
    }

    public void setWorkStatus(String workStatus) {
        this.workStatus = workStatus;
    }

    public void setStrStartDate(long strStartDate) {
        this.strStartDate = strStartDate;
    }

    public void setStrEndDate(long strEndDate) {
        this.strEndDate = strEndDate;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getSenderEmployeeName() {
        return senderEmployeeName;
    }

    public void setSenderEmployeeName(String senderEmployeeName) {
        this.senderEmployeeName = senderEmployeeName;
    }

    public String getReceiverEmployeeName() {
        return receiverEmployeeName;
    }

    public void setReceiverEmployeeName(String receiverEmployeeName) {
        this.receiverEmployeeName = receiverEmployeeName;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }
    /* @Override
    public void selectedData(String mainCategory, String scheme, String budgetHead, String wards, String workStatus) {
       // Toast.makeText(getContext(), ""+mainCategory, Toast.LENGTH_SHORT).show();
        Log.w("http","selected filter"+mainCategory);
        this.mainCategory = mainCategory;
        this.scheme = scheme;
        this.budgetHead = budgetHead;
        this.wards = wards;
        this.workStatus = workStatus;
        getObservationData();
    }*/
}
