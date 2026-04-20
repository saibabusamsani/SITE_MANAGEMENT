package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.DetailedEstimatesDetailedAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationApprovalEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationProvisionsEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationsEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationDetailedEstEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 6/09/2016.
 */
public class DetailedEstimationDetailFragment extends Fragment
        implements AdapterView.OnItemSelectedListener, View.OnClickListener, AbsListView.OnScrollListener, Toolbar.OnMenuItemClickListener {

    String fileName = String.valueOf(new Date().getTime());
    private ListView detailedEstimates_lv;
    private TextView noMsg_tv;
    private DetailedEstimatesDetailedAdapter adapter;
    private String winCode;
    private DetailedEstimationsEntity entity;
    private PaginationDetailedEstEntity paginationDetailedEstEntity;
    private DetailedEstimationApprovalEntity detailedEstimationApprovalEntity;
    private HttpHelper netHelper;
    private Context context;
    private ProgressBar progressBar;
    private LayoutInflater inflater;
    private int itemShown = 0;
    private int offset = 1;
    private boolean userScrolled = false, isLastPage = false;
    private int count;
    private int totalRecords = -1;
    private List<DetailedEstimationDetailsEntity> detailsList;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        context = getActivity();
        this.inflater = inflater;
        netHelper = new HttpHelper(context);
        offset = 1;
        View rootView = inflater.inflate(R.layout.general_list, null);
        detailedEstimates_lv = rootView.findViewById(android.R.id.list);
        progressBar = rootView.findViewById(R.id.progress_bar);
        noMsg_tv = rootView.findViewById(R.id.msg_tv);

        detailedEstimates_lv.setOnScrollListener(this);
        detailsList = new ArrayList<>();
        getDeatilEstimationsEntity();

        return rootView;
    }

    private void getDeatilEstimationsEntity() {
        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (winCode.isEmpty()) {
            winCode = getArguments().getString("winCode");
        }
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

            sendData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    public void sendData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        progressBar.setVisibility(View.VISIBLE);

        mobileRequestEntity.setPageSize(50);
        mobileRequestEntity.setOffset(offset);
        mobileRequestEntity.setLastPage(isLastPage);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getDetailEstDetails(mobileRequestEntity).enqueue(new Callback<PaginationDetailedEstEntity>() {
            @Override
            public void onResponse(Call<PaginationDetailedEstEntity> call, Response<PaginationDetailedEstEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                try {
                    if (response.code() == Utils.OK) {
                        paginationDetailedEstEntity = response.body();
                        if (paginationDetailedEstEntity != null) {
                            //  entity = paginationDetailedEstEntity.getMapResults();

                            detailedEstimationApprovalEntity = new DetailedEstimationApprovalEntity();

                            populateData();
                        } else {
                            noMsg_tv.setVisibility(View.VISIBLE);
                        }
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            msg = response.errorBody().string();
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                        Utils.sessionExpired(context, "" + msg);
                    } else {
                        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
            }

            @Override
            public void onFailure(Call<PaginationDetailedEstEntity> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);

            }
        });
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
            getDeatilEstimationsEntity();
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

    private void populateData() {

        if (offset == 1) {
            View headerView = inflater.inflate(R.layout.detailed_estimate_detail_view, null);
            TextView ulbname_tv = headerView.findViewById(R.id.ulbname_tv);
            TextView ulb_magnitude_tv = headerView.findViewById(R.id.ulb_magnitude_tv);
            TextView adminSactionNumber_tv = headerView.findViewById(R.id.admin_sanction_number_tv);
            TextView adminSanctionDate_tv = headerView.findViewById(R.id.admin_sanction_date_tv);
            TextView adminSanctionBy_tv = headerView.findViewById(R.id.admin_sanction_by_tv);
            TextView technicalSanctionNumber_tv = headerView.findViewById(R.id.technical_sanction_number_tv);
            TextView technicalSanctionDate_tv = headerView.findViewById(R.id.technical_sanction_date_tv);
            TextView technicalSanctionBy_tv = headerView.findViewById(R.id.technical_sanction_by_tv);
//            TextView download_btn = (TextView) headerView.findViewById(R.id.download_btn);
            //          LinearLayout pdf_ll=(LinearLayout)headerView.findViewById(R.id.pdf_ll);
            //         TextView tv_admin_sanc_detail_est=(TextView) headerView.findViewById(R.id.tv_admin_sanc_detail_est);
            TextView tv_adminsanc_no = headerView.findViewById(R.id.tv_admin_sanc_number);
            TextView tv_admin_sanc_date = headerView.findViewById(R.id.tv_admin_sanc_date);
            TextView tv_admin_sanc_by = headerView.findViewById(R.id.tv_admin_sanc_by);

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
          /*  if(entity.getAdminSanctionNumber()!=null){
                download_btn.setVisibility(View.GONE);
            }else {
                download_btn.setVisibility(View.GONE);
                pdf_ll.setVisibility(View.GONE);
            }*/

          /*  download_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(MAIN_URL+"web/asn/proceedings/pdf?btnType=1&winCode="+winCode));
                    startActivity(browserIntent);
                    //new DownloadFile().execute(MAIN_URL+"web/asn/proceedings/pdf?btnType=1&winCode="+winCode);
                    //PDFTools.showPDFUrl(context, MAIN_URL+"web/asn/proceedings/pdf?btnType=1&winCode="+winCode);
                }
            });*/
            ulbname_tv.setText("" + getArguments().getString("ulbname"));
            ulb_magnitude_tv.setText("" + getArguments().getString("ulbMagnitude"));
            ulbname_tv.setVisibility(View.GONE);
            ulb_magnitude_tv.setVisibility(View.GONE);
            TextView workName_tv = headerView.findViewById(R.id.work_name_tv);
            TextView estimate_tv = headerView.findViewById(R.id.estimate_tv);
            detailedEstimates_lv.addHeaderView(headerView);
            workName_tv.setText(entity.getWorkName());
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

            //     tv_admin_sanc_detail_est.setText("" + SPHelper.getSP(context,"adminSanctionLabel"));
            tv_adminsanc_no.setText(MessageFormat.format("{0} Number ", SPHelper.getSP(context, "adminSanctionLabel")));
            tv_admin_sanc_date.setText(MessageFormat.format("{0} Date ", SPHelper.getSP(context, "adminSanctionLabel")));
            tv_admin_sanc_by.setText(MessageFormat.format("{0} By ", SPHelper.getSP(context, "adminSanctionLabel")));

            tsn_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, "technicalSanctionLabel")));
            tsn_no_tv.setText(MessageFormat.format("{0} Number ", SPHelper.getSP(context, "technicalSanctionLabel")));
            tsn_date_tv.setText(MessageFormat.format("{0} Date ", SPHelper.getSP(context, "technicalSanctionLabel")));
            tsn_by_tv.setText(MessageFormat.format("{0} By ", SPHelper.getSP(context, "technicalSanctionLabel")));

            if (entity.getTechnicalSanctionNumber() != null) {
                technicalSanctionNumber_tv.setText(MessageFormat.format("{0}", entity.getTechnicalSanctionNumber()));
                if (entity.getTechnicalSanctionBy() != null && entity.getTechnicalSanctionBy().isEmpty()) {
                    technicalSanctionBy_tv.setText(MessageFormat.format("{0}", entity.getTechnicalSanctionBy()));
                } else {
                    technicalSanctionBy_tv.setText(" - ");
                }
                technicalSanctionDate_tv.setText(MessageFormat.format("{0}", DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(entity.getTechnicalSanctionDate()))));
            } else {
                technicalSanctionNumber_tv.setText("   -    ");
                technicalSanctionBy_tv.setText("   -    ");
                technicalSanctionDate_tv.setText("   -    ");

            }
            estimate_tv.setVisibility(View.VISIBLE);
            offset = offset + 1;
            totalRecords = paginationDetailedEstEntity.getTotalRecords();
            if (paginationDetailedEstEntity.getResults().size() > 0) {
                for (int i = 0; i < paginationDetailedEstEntity.getResults().size(); i++) {
                    detailsList.add(paginationDetailedEstEntity.getResults().get(i));
                    Log.w("Http : ", "Steps worklist added");
                }
                adapter = new DetailedEstimatesDetailedAdapter(context, detailsList, 1, entity.isTechnicalSanctioned());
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
            }
            // list.setSelectionFromTop(count - 2, 0);
            adapter.notifyDataSetChanged();
            //Sending Value "1" as a status to know its passing from this fragment
            if (isLastPage) {
                View footerView = inflater.inflate(R.layout.detailed_estimate_detailed_list_footer, null);
                TextView totalECVValue_tv = footerView.findViewById(R.id.total_ecv_tv);
                TextView modifiedBy_tv = footerView.findViewById(R.id.modified_by_tv);
                TextView modifiedAt_tv = footerView.findViewById(R.id.modified_at);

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

                TextView total_tv = footerView.findViewById(R.id.total_tv);

                total_tv.setText(Utils.getAmount(entity.getEstimatedAmount()));
            }
        } else {
            offset = offset + 1;
            totalRecords = paginationDetailedEstEntity.getTotalRecords();
            if (paginationDetailedEstEntity.getResults().size() > 0) {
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

                TextView total_tv = footerView.findViewById(R.id.total_tv);

                total_tv.setText(Utils.getAmount(entity.getEstimatedAmount()));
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

    private void viewPDF() {
        File pdfFile = new File("/storage/sdcard0/Download/" + fileName);  // -> filename = maven.pdf
        Uri path = Uri.fromFile(pdfFile);
        Intent pdfIntent = new Intent(Intent.ACTION_VIEW);
        pdfIntent.setDataAndType(path, "application/pdf");
        pdfIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
       /* if(Build.VERSION.SDK_INT>=24){
            try{
                Method m = StrictMode.class.getMethod("disableDeathOnFileUriExposure");
                m.invoke(null);
            }catch(Exception e){
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }*/

        try {
            startActivity(pdfIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(context, "No Application available to view PDF", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onClick(View v) {
        // Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Define actions for each view
        actionsMap.put(R.id.engg_signature_iv, () ->
                startActivityForResult(new Intent(getActivity(), SignatureActivity.class), Utils.CAPTURE_ENGG_SIGNATURE)
        );

    /* Uncomment and add actions for verify and approve buttons if needed
    actionsMap.put(R.id.verify_btn, () -> validateEntries(VERIFY));
    actionsMap.put(R.id.approve_btn, () -> validateEntries(APPROVE));
    */

        // Execute the action associated with the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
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
    public void onStart() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
        super.onStart();
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        super.onStop();
    }

    @Override
    public void onResume() {
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.detailed_estimate_detail_info_menu);
        ((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
        super.onResume();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        // Create a map to associate menu item IDs with their corresponding actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();

        // Define actions for each menu item
        actionsMap.put(R.id.info, () -> {
            MenuItem menuItem = ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.info);
            MenuItem countItem = menuItem.getSubMenu().findItem(R.id.count);
            MenuItem numberItem = menuItem.getSubMenu().findItem(R.id.number);
            MenuItem lengthItem = menuItem.getSubMenu().findItem(R.id.length);
            MenuItem breadthItem = menuItem.getSubMenu().findItem(R.id.breadth);
            MenuItem heightItem = menuItem.getSubMenu().findItem(R.id.height);

            countItem.setTitle(Html.fromHtml("<html><b>C</b> - Count</html>"));
            numberItem.setTitle(Html.fromHtml("<html><b>N</b> - Number</html>"));
            lengthItem.setTitle(Html.fromHtml("<html><b>L</b> - Length</html>"));
            breadthItem.setTitle(Html.fromHtml("<html><b>B</b> - Breadth</html>"));
            heightItem.setTitle(Html.fromHtml("<html><b>H</b> - Height</html>"));
        });

        actionsMap.put(R.id.log, () -> {
            Bundle bundle = new Bundle();
            bundle.putString("detailEstimatedId", entity.getId());
            bundle.putString("winCode", winCode);
            bundle.putString("workFlowType", "DETAILED_ESTIMATION");
            DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
            historyListFragment.setArguments(bundle);
            historyListFragment.setCancelable(false);
            historyListFragment.show(fragmentTransaction, "Dialog");
        });

        actionsMap.put(R.id.doc, () -> {
            Fragment fragment = new DocumentsForCommissioner();
            Bundle bundle1 = new Bundle();
            bundle1.putInt("page_no", 1);
            bundle1.putString("win_code", winCode);
            String backStackName = fragment.getClass().getName();
            fragmentTransaction.addToBackStack(backStackName);
            fragment.setArguments(bundle1);
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.commit();
        });

        // Execute the action for the selected menu item
        Runnable action = actionsMap.get(item.getItemId());
        if (action != null) {
            action.run();
        } else {
            Toast.makeText(context, "Action not defined for this menu item", Toast.LENGTH_SHORT).show();
        }

        return false;
    }


    @Override
    public void onDestroy() {
        super.onDestroy();

    }

    private class DownloadFile extends AsyncTask<String, String, Void> {
        private ProgressDialog mProgressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            mProgressDialog = new ProgressDialog(context);
            mProgressDialog.setMessage("Downloading file..");
            mProgressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
            mProgressDialog.setCancelable(false);
            mProgressDialog.show();
        }

        @Override
        protected Void doInBackground(String... strings) {

            URL url = null;
            try {
                url = new URL(strings[0]);

                URLConnection conexion = url.openConnection();
                conexion.connect();

                int lenghtOfFile = conexion.getContentLength();
                Log.d("ANDRO_ASYNC", "Lenght of file: " + lenghtOfFile);

                InputStream input = new BufferedInputStream(url.openStream());
                OutputStream output = new FileOutputStream("/storage/sdcard0/Download/" + fileName);

                Log.w("****save_name", "" + fileName);

                byte[] data = new byte[1024];

                long total = 0;

                while ((count = input.read(data)) != -1) {
                    total += count;
                    publishProgress("" + (int) ((total * 100) / lenghtOfFile));
                    output.write(data, 0, count);
                }

                output.flush();
                output.close();
                input.close();
                Log.w("***res", "save");
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            return null;
        }

        protected void onProgressUpdate(String... progress) {
            Log.d("ANDRO_ASYNC", progress[0]);
            mProgressDialog.setProgress(Integer.parseInt(progress[0]));
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            mProgressDialog.dismiss();
            viewPDF();
        }
    }
}




