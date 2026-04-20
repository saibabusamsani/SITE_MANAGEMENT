package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.tabs.TabLayout;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.DetailedEstimatesDetailedAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationApprovalEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationProvisionsEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationsEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationDetailedEstEntity;
import com.leadwinner.gpms_upsida.dao.entity.PrefaceDetails;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailEstimationFullViewForSanctionFragment extends Fragment
        implements AdapterView.OnItemSelectedListener, View.OnClickListener, AbsListView.OnScrollListener {

    private ListView detailedEstimates_lv;
    private TextView noMsg_tv;
    private DetailedEstimatesDetailedAdapter adapter;
    private DetailedEstimationsEntity entity;
    private DetailedEstimationApprovalEntity detailedEstimationApprovalEntity;
    private HttpHelper netHelper;
    private Context context;
    private GetDetailedEstimateTask getDetailedEstimatesTask;
    private ProgressBar progressBar;
    private LayoutInflater inflater;
    private String detailEstimateId;
    private PaginationDetailedEstEntity paginationDetailedEstEntity;
    private int itemShown = 0;
    private int offset = 1;
    private boolean userScrolled = false, isLastPage = false;
    private int count;
    private int totalRecords = -1;
    private List<DetailedEstimationDetailsEntity> detailsList;
    private String winCode;
    private boolean isPrefaceCreated;
    private TextView preface_view_tv;
    private TabLayout typeOfItemsTab;
    private View headerView ;
    private View footerView ;
    private double items_totalApprovedAmount=0;


    public static DetailEstimationFullViewForSanctionFragment newInstance(String title) {
        DetailEstimationFullViewForSanctionFragment frag = new DetailEstimationFullViewForSanctionFragment();
        Bundle args = new Bundle();
        args.putString("title", title);
        frag.setArguments(args);
        return frag;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        this.inflater = inflater;
        View rootView = inflater.inflate(R.layout.detail_estimation_for_asn, null);
        context = getActivity();
        netHelper = new HttpHelper(context);
        detailedEstimates_lv = rootView.findViewById(android.R.id.list);
        progressBar = rootView.findViewById(R.id.progress_bar);
        noMsg_tv = rootView.findViewById(R.id.msg_tv);
        Button view_more_btn = rootView.findViewById(R.id.detailed_estimation_view_btn);
        typeOfItemsTab = rootView.findViewById(R.id.typeOfItems);
        typeOfItemsTab.setTabMode(TabLayout.MODE_SCROLLABLE);

        view_more_btn.setVisibility(View.GONE);
        detailEstimateId = getArguments().getString("detailEstimatedId");
        winCode = getArguments().getString("winCode", null);

        detailedEstimates_lv.setOnScrollListener(this);
        detailsList = new ArrayList<>();
        getDeatilEstimationsEntity();

        preface_view_tv = rootView.findViewById(R.id.preface_view_tv);
        preface_view_tv.setOnClickListener(this);


        return rootView;
    }


    private void getDeatilEstimationsEntity() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getTypeOfItems();

        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getData(String typeOfItem) {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        progressBar.setVisibility(View.VISIBLE);
        mobileRequestEntity.setPageSize(50);
        mobileRequestEntity.setOffset(offset);
        mobileRequestEntity.setLastPage(isLastPage);
        mobileRequestEntity.setTypeOfItem(typeOfItem);
        mobileRequestEntity.setType(5);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getDetailEstDetailInAsn(mobileRequestEntity).enqueue(new Callback<PaginationDetailedEstEntity>() {
            @Override
            public void onResponse(Call<PaginationDetailedEstEntity> call, Response<PaginationDetailedEstEntity> response) {
                Log.w("response", "" + response.toString());
                if (response.isSuccessful()) {
                    paginationDetailedEstEntity = response.body();
                    if (paginationDetailedEstEntity != null) {
                        entity = paginationDetailedEstEntity.getMapResults();

                        detailedEstimationApprovalEntity = new DetailedEstimationApprovalEntity();

                        populateData();
                        getPrefaceDetails();
                    } else {
                        noMsg_tv.setVisibility(View.VISIBLE);
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
                progressBar.setVisibility(View.GONE);
            }

            @Override
            public void onFailure(Call<PaginationDetailedEstEntity> call, Throwable t) {
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
                Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);
            }
        });
    }
    private void getPrefaceDetails() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,  "");
            mobileRequestEntity.setWinCode(winCode);

            progressBar.setVisibility(View.VISIBLE);

            APIService apiService = ApiUtils.getAPIService();
            apiService.getPrefaceview(mobileRequestEntity).enqueue(new Callback<PrefaceDetails>() {
                @Override
                public void onResponse(Call<PrefaceDetails> call, Response<PrefaceDetails> response) {


                    progressBar.setVisibility(View.GONE);
                    if (response.isSuccessful())
                    {

                        PrefaceDetails prefaceDetails=response.body();
                       if (prefaceDetails.isPrefaceCompleted()){
                           preface_view_tv.setVisibility(View.VISIBLE);
                       }else {
                           preface_view_tv.setVisibility(View.GONE);
                       }

                    }

                }

                @Override
                public void onFailure(Call<PrefaceDetails> call, Throwable t) {
                    Log.w("Http", "" + t.toString());

                    progressBar.setVisibility(View.GONE);

                }
            });

        } else {

            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

        }
    }
    private void getTypeOfItems() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,  winCode);
            mobileRequestEntity.setWinCode(winCode);

            progressBar.setVisibility(View.VISIBLE);

            APIService apiService = ApiUtils.getAPIService();
            apiService.getTypeOfItem(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
                @Override
                public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {


                    progressBar.setVisibility(View.GONE);
                    if (response.isSuccessful())
                    {
                        JsonArray typeOfItemList=response.body().getAsJsonArray();
                        typeOfItemsTab.removeAllTabs();
                        typeOfItemsTab.addTab(typeOfItemsTab.newTab().setText("All"), true);
                        for (int i=0;i<typeOfItemList.size();i++){
                        typeOfItemsTab.addTab(typeOfItemsTab.newTab().setText(typeOfItemList.get(i).
                                getAsJsonObject().get("typeOfItem").getAsString()));
                        }
                        getData(null);

                        typeOfItemsTab.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
                            @Override
                            public void onTabSelected(TabLayout.Tab tab) {
                                offset=1;
                                isLastPage=false;
                                detailedEstimates_lv.removeAllViewsInLayout();
                                detailedEstimates_lv.setAdapter(null);
                                if (detailsList!=null)detailsList.clear();
                               if (paginationDetailedEstEntity!=null&&paginationDetailedEstEntity.getResults()!=null){
                                   paginationDetailedEstEntity.getResults().clear();
                               }

                                if (tab.getPosition()==0){
                                   getData(null);
                               }else {
                                   getData(tab.getText().toString());

                               }
                            }

                            @Override
                            public void onTabUnselected(TabLayout.Tab tab) {

                            }

                            @Override
                            public void onTabReselected(TabLayout.Tab tab) {

                            }
                        });


                    }

                }

                @Override
                public void onFailure(Call<JsonElement> call, Throwable t) {
                    Log.w("Http", "" + t.toString());

                    progressBar.setVisibility(View.GONE);

                }
            });

        } else {

            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {

    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        int lastInScreen = firstVisibleItem + visibleItemCount;

        if (userScrolled && lastInScreen == totalItemCount &&
                count != totalRecords && totalItemCount != totalRecords) {
          /*  Log.w("lastInScreen",lastInScreen+"");
            Log.w("totalItemCount",totalItemCount+"");*/
            userScrolled = false;
            Log.w("Http: ", "Steps Onscroll");
            if (typeOfItemsTab.getSelectedTabPosition()==0){
                getData(null);
            }else {
                getData(typeOfItemsTab.getTabAt(typeOfItemsTab.getSelectedTabPosition()).getText().toString());

            }
        }

        if (lastInScreen != itemShown) {
            final Toast toast = Toast.makeText(
                    context,
                    (lastInScreen - 1) + " of " + totalRecords,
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

    private class GetDetailedEstimateTask extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressBar.setVisibility(View.VISIBLE);
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                int pageSize = 50;
                paginationDetailedEstEntity = netHelper.getDetailEstimationDetails(detailEstimateId, offset, pageSize, isLastPage);
                Log.w("dEntity", "e" + entity);

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressBar.setVisibility(View.GONE);
            if (paginationDetailedEstEntity != null) {
                entity = paginationDetailedEstEntity.getMapResults();

                detailedEstimationApprovalEntity = new DetailedEstimationApprovalEntity();

                populateData();
            } else {
                noMsg_tv.setVisibility(View.VISIBLE);
            }
        }
    }


    private void populateData() {

        if (offset == 1) {
            Log.e("FirstTime", "offset - " +offset);

            if (headerView!=null)detailedEstimates_lv.removeHeaderView(headerView);
            if (footerView!=null)detailedEstimates_lv.removeFooterView(footerView);

             headerView = inflater.inflate(R.layout.detailed_estimate_detail_view, null);
            TextView ulbname_tv = headerView.findViewById(R.id.ulbname_tv);
            TextView ulb_magnitude_tv = headerView.findViewById(R.id.ulb_magnitude_tv);
            TextView adminSactionNumber_tv = headerView.findViewById(R.id.admin_sanction_number_tv);
            TextView adminSanctionDate_tv = headerView.findViewById(R.id.admin_sanction_date_tv);
            TextView adminSanctionBy_tv = headerView.findViewById(R.id.admin_sanction_by_tv);
            TextView technicalSanctionNumber_tv = headerView.findViewById(R.id.technical_sanction_number_tv);
            TextView technicalSanctionDate_tv = headerView.findViewById(R.id.technical_sanction_date_tv);
            TextView technicalSanctionBy_tv = headerView.findViewById(R.id.technical_sanction_by_tv);
            TextView tv_admin_sanc_detail_est = headerView.findViewById(R.id.tv_admin_sanc_detail_est);
            TextView tv_adminsanc_no = headerView.findViewById(R.id.tv_admin_sanc_number);
            TextView tv_admin_sanc_date = headerView.findViewById(R.id.tv_admin_sanc_date);
            TextView tv_admin_sanc_by = headerView.findViewById(R.id.tv_admin_sanc_by);
            TableLayout asn_tsn_tl=headerView.findViewById(R.id.asn_tsn_tl);
            asn_tsn_tl.setVisibility(View.GONE);
            TextView tsn_tv = headerView.findViewById(R.id.tsn_tv);
            TextView tsn_no_tv = headerView.findViewById(R.id.tsn_no_tv);
            TextView tsn_date_tv = headerView.findViewById(R.id.tsn_date_tv);
            TextView tsn_by_tv = headerView.findViewById(R.id.tsn_by_tv);
            LinearLayout iwa_view = headerView.findViewById(R.id.iwa_view);
            if (Utils.isEnabled(context, Utils.MODULES.ASN)) {
                iwa_view.setVisibility(View.VISIBLE);
            } else {
                iwa_view.setVisibility(View.GONE);

            }

            ulbname_tv.setText(getArguments().getString("ulbname"));
            ulb_magnitude_tv.setText(getArguments().getString("ulbMagnitude"));
            ulbname_tv.setVisibility(View.GONE);
            ulb_magnitude_tv.setVisibility(View.GONE);
            TextView workName_tv = headerView.findViewById(R.id.work_name_tv);
            TextView estimate_tv = headerView.findViewById(R.id.estimate_tv);
            detailedEstimates_lv.addHeaderView(headerView);
            if (entity.getWorkName() != null){
                workName_tv.setText(entity.getWorkName());
            }



            if (entity.getAdminSanctionNumber() != null) {
                adminSactionNumber_tv.setText("" + entity.getAdminSanctionNumber());
                if (entity.getAdminSanctionBy() != null && !entity.getAdminSanctionBy().isEmpty()) {
                    adminSanctionBy_tv.setText("" + entity.getAdminSanctionBy());
                } else {
                    adminSanctionBy_tv.setText(" - ");
                }
                adminSanctionDate_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(entity.getAdminSanctionDate())));

            } else {
                adminSactionNumber_tv.setText("   -   ");
                adminSanctionBy_tv.setText("   -   ");
                adminSanctionDate_tv.setText("   -   ");
            }

       //     tv_admin_sanc_detail_est.setText("" + SPHelper.getSP(context, "adminSanctionLabel"));
            tv_adminsanc_no.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Number ");
            tv_admin_sanc_date.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Date ");
            tv_admin_sanc_by.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " By ");
            tsn_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel"));
            tsn_no_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Number");
            tsn_date_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Date");
            tsn_by_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + "By");
            if (entity.getTechnicalSanctionNumber() != null) {
                technicalSanctionNumber_tv.setText("" + entity.getTechnicalSanctionNumber());
                if (entity.getTechnicalSanctionBy() != null && !entity.getTechnicalSanctionBy().isEmpty()) {
                    technicalSanctionBy_tv.setText("" + entity.getTechnicalSanctionBy());
                } else {
                    technicalSanctionBy_tv.setText(" - ");
                }
                technicalSanctionDate_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(entity.getTechnicalSanctionDate())));
            } else {
                technicalSanctionNumber_tv.setText("   -    ");
                technicalSanctionBy_tv.setText("   -    ");
                technicalSanctionDate_tv.setText("   -    ");

            }

            estimate_tv.setVisibility(View.VISIBLE);
            totalRecords = paginationDetailedEstEntity.getTotalRecords();
            detailsList.clear();
            items_totalApprovedAmount=0;
            if (paginationDetailedEstEntity.getResults().size() > 0) {

                for (int i = 0; i < paginationDetailedEstEntity.getResults().size(); i++) {
                    detailsList.add(paginationDetailedEstEntity.getResults().get(i));
                    items_totalApprovedAmount=items_totalApprovedAmount+detailsList.get(i).getApprovedAmount();
                    Log.w("Http : ", "Steps worklist added");
                }
                adapter = new DetailedEstimatesDetailedAdapter(getActivity(), detailsList, 1, entity.isTechnicalSanctioned());
            }
            Log.w("search Flag", "worklist size :" + detailsList.size());
            detailedEstimates_lv.setAdapter(adapter);
            count = detailsList.size();
            if (offset > 2) {
                detailedEstimates_lv.setSelectionFromTop(count - 50, 0);
            }
            if (detailsList.size() == totalRecords) {
                isLastPage = true;
                userScrolled = false;
            } else {
                userScrolled = true;
                offset = offset + 1;

            }
            // list.setSelectionFromTop(count - 2, 0);
            adapter.notifyDataSetChanged();
            //Sending Value "1" as a status to know its passing from this fragment
            if (isLastPage) {
                Log.e("FirstTime", "offset222 - " +offset);

                footerView = inflater.inflate(R.layout.detailed_estimate_detailed_list_footer, null);
                TextView totalECVValue_tv = footerView.findViewById(R.id.total_ecv_tv);
                TextView modifiedBy_tv = footerView.findViewById(R.id.modified_by_tv);
                TextView modifiedAt_tv = footerView.findViewById(R.id.modified_at);
                LinearLayout ecv_tr =  footerView.findViewById(R.id.ecv_tr);

                TextView additionalRate_tv = footerView.findViewById(R.id.additional_rate_tv);

                if (entity.getNoteDescription() != null && !entity.getNoteDescription().isEmpty()) {
                    additionalRate_tv.setText(entity.getNoteDescription());
                    additionalRate_tv.setVisibility(View.VISIBLE);
                }

                modifiedBy_tv.setText(entity.getModifiedByDesignation() + " (" + entity.getModifiedByEmployeeName() + ")");
                modifiedAt_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getModifiedAt())));
                detailedEstimates_lv.addFooterView(footerView);

                totalECVValue_tv.setText(Utils.getAmount(entity.getEstimatedContractValue()));

                LinearLayout provisional_ll = footerView.findViewById(R.id.provision_ll);
                List<DetailedEstimationProvisionsEntity> provisions = entity.getDetailedEstimateProvisionsEntities();
                TextView total_tv = footerView.findViewById(R.id.total_tv);

                if (typeOfItemsTab.getSelectedTabPosition()==0){
                    if (provisions!=null&&!provisions.isEmpty()) {
                  for (int i = 0; i < provisions.size(); i++) {
                      DetailedEstimationProvisionsEntity provisionsEntity = provisions.get(i);
                      View provisionView = inflater.inflate(R.layout.provision_item, null);
                      provisional_ll.addView(provisionView);
                      TextView name_tv = provisionView.findViewById(R.id.name_tv);
                      TextView value_tv = provisionView.findViewById(R.id.value_tv);

                      if (provisionsEntity.getPercentage() == 0) {
                          name_tv.setText(provisionsEntity.getProvisionName());
                      } else {
                          name_tv.setText(provisionsEntity.getProvisionName() + " ( " + provisionsEntity.getPercentage() + "% )");
                      }
                      value_tv.setText(Utils.getAmount(provisionsEntity.getProvisionAmount()));
                  }
              }
                total_tv.setText(Utils.getAmount(entity.getEstimatedAmount()));




              }else{
                    ecv_tr.setVisibility(View.GONE);
                    total_tv.setText(Utils.getAmount(items_totalApprovedAmount));

                }


            }
        } else {
            Log.e("FirstTime", "offset333 - " +offset);

            offset = offset + 1;
            totalRecords = paginationDetailedEstEntity.getTotalRecords();
            if (paginationDetailedEstEntity!=null&&paginationDetailedEstEntity.getResults()!=null
                    &&paginationDetailedEstEntity.getResults().size() > 0) {
                for (int i = 0; i < paginationDetailedEstEntity.getResults().size(); i++) {
                    detailsList.add(paginationDetailedEstEntity.getResults().get(i));
                    Log.w("Http : ", "Steps worklist added");
                }
                adapter = new DetailedEstimatesDetailedAdapter(getActivity(), detailsList, 1, entity.isTechnicalSanctioned());
            }
            Log.w("search Flag", "worklist size :" + detailsList.size());
            detailedEstimates_lv.setAdapter(adapter);
            count = detailsList.size();
            if (offset >= 2) {
                detailedEstimates_lv.setSelectionFromTop(count - 50, 0);
            }
            if (detailsList.size() == totalRecords) {
                isLastPage = true;
                userScrolled = false;
            } else {
                userScrolled = true;
            }
            // list.setSelectionFromTop(count - 2, 0);
            adapter.notifyDataSetChanged();
            //Sending Value "1" as a status to know its passing from this fragment
            if (isLastPage) {
                View footerView = inflater.inflate(R.layout.detailed_estimate_detailed_list_footer, null);
                TextView totalECVValue_tv = footerView.findViewById(R.id.total_ecv_tv);
                TextView modifiedBy_tv = footerView.findViewById(R.id.modified_by_tv);
                TextView modifiedAt_tv = footerView.findViewById(R.id.modified_at);
                LinearLayout ecv_tr =  footerView.findViewById(R.id.ecv_tr);

                TextView additionalRate_tv = footerView.findViewById(R.id.additional_rate_tv);

                if (entity!=null&&entity.getNoteDescription() != null && !entity.getNoteDescription().isEmpty()) {
                    additionalRate_tv.setText(entity.getNoteDescription());
                    additionalRate_tv.setVisibility(View.VISIBLE);
                }

                if (entity!=null)  modifiedBy_tv.setText(entity.getModifiedByDesignation() + " (" + entity.getModifiedByEmployeeName() + ")");
                if (entity!=null)  modifiedAt_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getModifiedAt())));
                detailedEstimates_lv.addFooterView(footerView);

               if (entity!=null)totalECVValue_tv.setText(Utils.getAmount(entity.getEstimatedContractValue()));

                LinearLayout provisional_ll = footerView.findViewById(R.id.provision_ll);
                List<DetailedEstimationProvisionsEntity> provisions=null;
                if (entity!=null) {
                     provisions = entity.getDetailedEstimateProvisionsEntities();
                } TextView total_tv = footerView.findViewById(R.id.total_tv);

                if (typeOfItemsTab.getSelectedTabPosition()==0){
                    if (provisions!=null&&!provisions.isEmpty()){

                     for (int i = 0; i < provisions.size(); i++) {
                    DetailedEstimationProvisionsEntity provisionsEntity = provisions.get(i);
                    View provisionView = inflater.inflate(R.layout.provision_item, null);
                    provisional_ll.addView(provisionView);
                    TextView name_tv = provisionView.findViewById(R.id.name_tv);
                    TextView value_tv = provisionView.findViewById(R.id.value_tv);

                    if (provisionsEntity.getPercentage() == 0) {
                        name_tv.setText(provisionsEntity.getProvisionName());
                    } else {
                        name_tv.setText(provisionsEntity.getProvisionName() + " ( " + provisionsEntity.getPercentage() + "% )");
                    }
                    value_tv.setText(Utils.getAmount(provisionsEntity.getProvisionAmount()));
                }
                        if (entity!=null)  total_tv.setText(Utils.getAmount(entity.getEstimatedAmount()));

                }

                }else {
                    ecv_tr.setVisibility(View.GONE);
                 total_tv.setText(Utils.getAmount(items_totalApprovedAmount));
             }

        }
        }


        //  serviceProvider_tv.setText(serviceProvider_tv.getText() + " ( " + entity.getServiceChargePercentage() + "% )");
        // serviceProviderAmount_tv.setText(Utils.getAmount(context, entity.getServiceChargeAmount()));
        // gst_tv.setText(gst_tv.getText() + " ( " + entity.getGstPercentage() + "% )");
        // gstAmount_tv.setText(Utils.getAmount(context, entity.getGstAmount()));
        //  finalEstimatedAmount_tv.setText(Utils.getAmount(context, entity.getFinalEstimatedAmount()));

        //    lumpSumValue_tv.setVisibility(View.VISIBLE);
        // estimate_tv.setText(getString(R.string.estimate_amount) + ": " + Utils.getAmount(context, entity.getFinalEstimatedAmount()));
        //    lumpSumValue_tv.setText(getString(R.string.rupee) + " " + Math.round(entity.getLumpSumAmount()));

    }


    @Override
    public void onClick(View v) {
        // Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.engg_signature_iv, () ->
                startActivityForResult(new Intent(getActivity(), SignatureActivity.class), Utils.CAPTURE_ENGG_SIGNATURE)
        );

        actionsMap.put(R.id.preface_view_tv, this::showPrefaceDetails);

    /* Uncomment if needed
    actionsMap.put(R.id.verify_btn, () -> validateEntries(VERIFY));
    actionsMap.put(R.id.approve_btn, () -> validateEntries(APPROVE));
    */

    /* Uncomment if needed
    actionsMap.put(R.id.iv_close, () -> getDialog().dismiss());
    */

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }



    private void showPrefaceDetails() {
        PreliminaryEstimateViewFragment fragment = new PreliminaryEstimateViewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("detailEstimatedId", "");
        bundle.putString("winCode", winCode);
        bundle.putString("workFlowType", "DETAILED_ESTIMATION");
        bundle.putString("currentStatus", "APPROVED");
        bundle.putBoolean("isFromDE", getArguments().containsKey("isFromDE"));
        fragment.setArguments(bundle);
        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.add(R.id.container, fragment);
        transaction.commit();
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE && resultCode == Activity.RESULT_OK) {
            String enggPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            String encodedImageSign = Utils.convertToBase64Sign(enggPath);
            detailedEstimationApprovalEntity.setSignature(encodedImageSign);
            //enggSignature_iv.setImageDrawable(enggSign);

        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        if (getDetailedEstimatesTask != null) {
            getDetailedEstimatesTask.cancel(true);
            getDetailedEstimatesTask = null;
        }
    }

}


