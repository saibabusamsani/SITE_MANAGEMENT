package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BOQAnalyticsEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneAnalyticsEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkAnalyticsEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.BOQAnalyticsCustomMarker;
import com.leadwinner.gpms_upsida.utils.MilestoneAnalyticsCustomMarker;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class WorkAnalyticsFragment extends Fragment implements View.OnClickListener, Toolbar.OnMenuItemClickListener {

    private View rootView;
    private BarChart barChart, boqBarChart;
    private PieChart pieChart;
    private TextView mbRecordingsTotal_tv;
    private TextView mbRecordingsSubmitted_tv;
    private TextView mbRecordingsVerified_tv;
    private TextView mbRecordingsApproved_tv;
    private TextView billPaid_tv;
    private TextView billUnpaid_tv;
    private TextView ecv_tv;
    private TextView milestonesHeader_tv;
    private TextView functionariesHeader_tv;
    private LinearLayout functionaries_ll;
    private String winCode, workName;
    private String fileNumber;
    private GetAnalyticsInfoTask getAnalyticsInfoTask;
    private WorkAnalyticsEntity analyticsEntity;
    private Context context;
    private boolean isActiveWork = false;
    private boolean migratedFromTransitional = false;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.fragment_work_analytics, container, false);
        boqBarChart = (BarChart) rootView.findViewById(R.id.boq_barchart);
        barChart = (BarChart) rootView.findViewById(R.id.barchart);
        pieChart = (PieChart) rootView.findViewById(R.id.piechart);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        mbRecordingsTotal_tv = (TextView) rootView.findViewById(R.id.mb_recordings_total_tv);
        mbRecordingsSubmitted_tv = (TextView) rootView.findViewById(R.id.mb_recordings_submitted_tv);
        mbRecordingsVerified_tv = (TextView) rootView.findViewById(R.id.mb_recordings_verified_tv);
        mbRecordingsApproved_tv = (TextView) rootView.findViewById(R.id.mb_recordings_approved_tv);
        TextView wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
        billPaid_tv = (TextView) rootView.findViewById(R.id.bill_paid_tv);
        billUnpaid_tv = (TextView) rootView.findViewById(R.id.bill_unpaid_tv);
        ecv_tv = (TextView) rootView.findViewById(R.id.ecv_tv);
        TextView snapshot_tv = (TextView) rootView.findViewById(R.id.snapshot_tv);
        TextView works_tv = (TextView) rootView.findViewById(R.id.works_tv);
        milestonesHeader_tv = (TextView) rootView.findViewById(R.id.milestones_header_tv);
        functionariesHeader_tv = (TextView) rootView.findViewById(R.id.functionaries_header_tv);
        functionaries_ll = (LinearLayout) rootView.findViewById(R.id.functionaries_ll);
        RadioGroup work_progress_piechart = (RadioGroup) rootView.findViewById(R.id.work_progress_piechart);
        RadioButton agreement_amount_vs_billGeneratedtv = (RadioButton) rootView.findViewById(R.id.agreement_amount_vs_billGeneratedtv);
        agreement_amount_vs_billGeneratedtv.setChecked(true);
        work_progress_piechart.setOnCheckedChangeListener((radioGroup, i) -> {
            RadioButton radioButton = (RadioButton) radioGroup.findViewById(i);
            if (radioButton.getId() == R.id.agreement_amount_vs_billGeneratedtv) {
                showBOQAnalyticsPieChart(1);
            } else {
                showBOQAnalyticsPieChart(2);
            }
        });

        context = getActivity();

        if (getArguments() != null) {
            workName = getArguments().getString("work_name", null);
            winCode = getArguments().getString("win_code", null);
            if (getArguments().containsKey(fileNumber)) {
                fileNumber = getArguments().getString("fileNumber", null);
            } else {
                fileNumber = null;
            }
            Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 2, true, true, 2, null, R.color.background);


            migratedFromTransitional = getArguments().getBoolean("migratedFromTransitional");
            isActiveWork = getArguments().getBoolean("is_active_work");
            ((MainActivity) context).setToolbarTitle("" + workName);
        } else {
            if (getParentFragment() != null) {
                winCode = ((ConsolidationTabParent) getParentFragment()).getWinCode();
                workName = ((ConsolidationTabParent) getParentFragment()).getWorkName();
            }
            fileNumber = getArguments().getString("fileNumber", null);
        }
        workName_tv.setText(workName);
        wincode_tv.setText(winCode);
        workName_tv.setOnClickListener(this);
        snapshot_tv.setOnClickListener(this);
        works_tv.setOnClickListener(this);
        setHasOptionsMenu(true);

        pieChart.setNoDataText(getString(R.string.please_wait_dialog));
        boqBarChart.setNoDataText(getString(R.string.please_wait_dialog));
        barChart.setNoDataText(getString(R.string.please_wait_dialog));

        getAnalyticsInfo();

        ((MainActivity) Objects.requireNonNull(getActivity())).toolbar.setOnMenuItemClickListener(this);
        return rootView;
    }

    private void getAnalyticsInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(Objects.requireNonNull(getActivity()))) {
            getTrackerData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

            pieChart.setNoDataText(getString(R.string.no_data));
            barChart.setNoDataText(getString(R.string.no_data));
        }
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Fragment fragment = null;

        switch (v.getId()) {
            case R.id.work_name_tv:
                Utils.showContentDialog(context, workName);
                break;

            case R.id.snapshot_tv:
                fragment = new SnapshotFragment();
                break;

            case R.id.works_tv:
                fragment = new WorkDetailsGridFragment();
                break;

            case R.id.call_iv:
                callToNumber(v.getTag().toString());
                break;
        }

        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("win_code", winCode);
            bundle.putString("work_name", workName);
            bundle.putBoolean("is_active_work", isActiveWork);
            FragmentManager manager = Objects.requireNonNull(getActivity()).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }
    private void getTrackerData() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getTrackerData(mobileRequestEntity).enqueue(new Callback<WorkAnalyticsEntity>() {
            @Override
            public void onResponse(Call<WorkAnalyticsEntity> call, Response<WorkAnalyticsEntity> response) {
                dialog.dismiss();
                if (response.isSuccessful()) {
                    analyticsEntity = response.body();
                    if (analyticsEntity != null) {
                        showBOQAnalyticsPieChart(1);
                        showBOQAnalyticsBarChart();
                        showMilestonesAnalyticsBarChart();
                        showOtherInfo();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<WorkAnalyticsEntity> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    @SuppressLint("DefaultLocale")
    private void showBOQAnalyticsPieChart(int type) {
        LoginResponseEntity entity = Utils.getLoginDetails(context);
        double billGenerated = analyticsEntity.getApprovedVsExecuted().getSumOfFinalAmounts();
        double remainingQuantity = analyticsEntity.getApprovedVsExecuted().getAgreementAmount()
                - billGenerated;
        remainingQuantity = remainingQuantity > 0 ? remainingQuantity : 0;
        double billGeneratedPercentage = 0;
        if (analyticsEntity.getApprovedVsExecuted().getAgreementAmount() != 0) {
            billGeneratedPercentage = Utils.roundOneDecimalsBigDec((billGenerated / analyticsEntity.getApprovedVsExecuted().getAgreementAmount()) * 100);
        }
        ArrayList<Entry> entries = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();

        if (type == 1) {
            entries.add(new Entry((float) billGenerated, 0));
            entries.add(new Entry((float) remainingQuantity, 1));

            labels.add(context.getString(R.string.bill_generated) + " - " + Utils.getAmount(billGenerated) + " (" + billGeneratedPercentage + " %)");
            labels.add(context.getString(R.string.remaining_amount) + " - " + Utils.getAmount(remainingQuantity) + " (" + (100.00 - billGeneratedPercentage) + " %)");
        } else {
            try {

                double progressPercentage;
                if(entity.getModules().contains("PHYPROG_PER_QUAN"))
                {
                    progressPercentage=analyticsEntity.getApprovedVsExecuted().getPhysicalPercentage();

                }else {
                    progressPercentage=analyticsEntity.getApprovedVsExecuted().getPhysicalProgressPercentageBasedOnAmount();
                }
                entries.add(new Entry((float) progressPercentage, 0));
                entries.add(new Entry((float) (100 - progressPercentage), 1));

                labels.add("Progress Percentage  - " + Utils.roundTwoDecimalsBigDec(progressPercentage) + " %");
                labels.add(context.getString(R.string.remaining_percentage) + " - " + Utils.roundTwoDecimalsBigDec((100 - progressPercentage)) + " %");
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
        PieDataSet dataset = new PieDataSet(entries, "");
        dataset.setValueFormatter((value, entry, dataSetIndex, viewPortHandler) -> {
            if (value < 5) {
                return "";
            }
            return String.format("%.2f", value);
        });

        int[] customColors = new int[labels.size()];
        for (int i = 0; i < labels.size(); i++) {
            customColors[i] = ColorTemplate.VORDIPLOM_COLORS[i % ColorTemplate.VORDIPLOM_COLORS.length];
        }
        dataset.setColors(customColors);
        ArrayList<String> rgbValues = new ArrayList<>();
        rgbValues.add("(192, 255, 140)");
        rgbValues.add("(255, 247, 140)");
        rgbValues.add("(255, 208, 140)");
        rgbValues.add("(140, 234, 255)");
        rgbValues.add("(255, 140, 157)");

        PieData data = new PieData(labels, dataset);
        pieChart.setData(data);
        pieChart.getLegend().setTextColor(Color.WHITE);
        pieChart.getLegend().setFormSize(13f);
        pieChart.setDescription("");
        pieChart.invalidate();
        pieChart.setDrawSliceText(false);
        if (type == 1) {
            pieChart.setCenterText(context.getString(R.string.agreement_amount) + "\n"
                    + Utils.getAmount(analyticsEntity.getApprovedVsExecuted().getAgreementAmount()));
        }
        pieChart.animateY(3000);

        WebView labels_tv = (WebView) rootView.findViewById(R.id.labels_table);
        StringBuilder text = new StringBuilder("<html style='background-color:rgb(0,0,0);'> <body>");

        int colorsSize = rgbValues.size();
        for (int i = 0; i < customColors.length; i++) {
            text.append("<div style='display:inline-block;margin-right:10px;margin-bottom:2px;'><div style='width:10px;height:10px;background-color:rgb").append(rgbValues.get(i % colorsSize)).append(";display:inline-block;margin-right:3px;margin-left:3px;'></div><div style='display:inline-block;color:rgb(255,255,255);font-size:14px'>").append(labels.get(i)).append("</div></div>");
        }

        text.append("</body></html>");
        labels_tv.loadData(text.toString(), "text/html; charset=utf-8", "utf-8");
        pieChart.getLegend().setWordWrapEnabled(true);
        pieChart.getLegend().setEnabled(false);
    }

    private void showBOQAnalyticsBarChart() {

        List<BOQAnalyticsEntity> boqsList = analyticsEntity.getBoqsList();

        if (boqsList != null && !boqsList.isEmpty()) {

            ArrayList<BarEntry> entries1 = new ArrayList<>();
            ArrayList<BarEntry> entries2 = new ArrayList<>();
            ArrayList<String> labels = new ArrayList<>();


            for (int i = 0; i < boqsList.size(); i++) {
                BOQAnalyticsEntity entity = boqsList.get(i);
                entries1.add(new BarEntry(entity.getApprovedQuantity(), i));
                labels.add((i + 1) + "");
            }

            for (int i = 0; i < boqsList.size(); i++) {
                BOQAnalyticsEntity entity = boqsList.get(i);
                entries2.add(new BarEntry(entity.getExecutedQuantity(), i));
            }
            BarDataSet barDataSet1 = new BarDataSet(entries1, " Approved Quantity ");
            barDataSet1.setBarSpacePercent(25f);
            barDataSet1.setColor(ColorTemplate.VORDIPLOM_COLORS[1]);
            //    barDataSet1.setColor(getResources().getColor(android.R.color.white));
            BarDataSet barDataSet2 = new BarDataSet(entries2, " Executed Quantity ");
            barDataSet2.setBarSpacePercent(25f);
            barDataSet2.setColor(ColorTemplate.VORDIPLOM_COLORS[0]);
            //    barDataSet2.setColor(getResources().getColor(android.R.color.holo_orange_dark));


            ArrayList dataSets = new ArrayList();
            dataSets.add(barDataSet1);
            dataSets.add(barDataSet2);

            BarData data = new BarData(labels, dataSets); // initialize the Bardata with argument labels and dataSet<br />
            data.setValueTextColor(Color.WHITE);

            boqBarChart.setData(data);
            boqBarChart.setDescription("");
            boqBarChart.animateXY(2000, 2000);
            boqBarChart.invalidate();
            boqBarChart.getLegend().setEnabled(true);   // Hide the legend
            boqBarChart.getLegend().setTextColor(Color.WHITE);
            boqBarChart.getAxisLeft().setTextColor(Color.WHITE);
            boqBarChart.getAxisRight().setTextColor(Color.WHITE);
            boqBarChart.getXAxis().setTextColor(Color.WHITE);


            boqBarChart.setMarkerView(new BOQAnalyticsCustomMarker(context,
                    analyticsEntity.getBoqsList()));
            /*
                // allow 20 values to be displayed at once on the x-axis, not more
             */
            boqBarChart.setVisibleXRangeMaximum(20);
            boqBarChart.moveViewToX(10);
        } else {
            boqBarChart.setNoDataText(getString(R.string.no_data));
            boqBarChart.invalidate();
        }

    }

    private void showMilestonesAnalyticsBarChart() {
        List<MilestoneAnalyticsEntity> milestonesList = analyticsEntity.getMileStonesList();
        if (milestonesList != null && !milestonesList.isEmpty()) {

            ArrayList<BarEntry> entries = new ArrayList<>();
            ArrayList<String> labels = new ArrayList<>();

            for (int i = 0; i < milestonesList.size(); i++) {
                MilestoneAnalyticsEntity entity = milestonesList.get(i);
                entries.add(new BarEntry(entity.getProgressPercentage(), i));
                labels.add((i + 1) + "");
            }

            BarDataSet dataSet = new BarDataSet(entries, "% Completed");
            dataSet.setBarSpacePercent(25f);
            dataSet.setColors(ColorTemplate.VORDIPLOM_COLORS);

            BarData data = new BarData(labels, dataSet);
            data.setValueTextColor(Color.WHITE);
            barChart.setData(data);
            barChart.setDescription("");
            barChart.animateXY(2000, 2000);
            barChart.invalidate();
            barChart.getLegend().setEnabled(false);   // Hide the legend
            barChart.getAxisLeft().setTextColor(Color.WHITE);
            barChart.getAxisRight().setTextColor(Color.WHITE);
            barChart.getXAxis().setTextColor(Color.WHITE);
            barChart.setMarkerView(new MilestoneAnalyticsCustomMarker(context,
                    analyticsEntity.getMileStonesList()));
        } else {
            barChart.setNoDataText(getString(R.string.no_data));
            barChart.invalidate();
            milestonesHeader_tv.setVisibility(View.GONE);
            barChart.setVisibility(View.GONE);
        }
    }

    @SuppressLint("StringFormatMatches")
    private void showOtherInfo() {
        if (analyticsEntity.getMbookInfo() != null) {
            int totalRecords = analyticsEntity.getMbookInfo().getSubmitted()
                    + analyticsEntity.getMbookInfo().getVerified()
                    + analyticsEntity.getMbookInfo().getApproved();
            mbRecordingsTotal_tv.setText(getString(R.string.mb_records_analytics, totalRecords));
            mbRecordingsSubmitted_tv.setText(MessageFormat.format("{0}", analyticsEntity.getMbookInfo().getSubmitted()));
            mbRecordingsVerified_tv.setText(MessageFormat.format("{0}", analyticsEntity.getMbookInfo().getVerified()));
            mbRecordingsApproved_tv.setText(MessageFormat.format("{0}", analyticsEntity.getMbookInfo().getApproved()));
        }
        if (analyticsEntity.getBillSummary() != null) {
            billPaid_tv.setText(MessageFormat.format("{0} {1}", getString(R.string.rupee), Math.round(analyticsEntity.getBillSummary().getPaidAmount())));
            billUnpaid_tv.setText(MessageFormat.format("{0} {1}", getString(R.string.rupee), Math.round(analyticsEntity.getBillSummary().getOutstandingAmount())));
            ecv_tv.setText(MessageFormat.format("{0} {1}", getString(R.string.rupee), Math.round(analyticsEntity.getEcv())));
        }
        addFunctionaries();
    }
    @SuppressLint("InflateParams")
    private void addFunctionaries() {
        List<FunctionariesEntity> functionariesList = analyticsEntity.getFunctionariesList();
        if (functionariesList != null && !functionariesList.isEmpty()) {
            for (int i = 0; i < functionariesList.size(); i++) {
                FunctionariesEntity entity = functionariesList.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View functionariesItem = inflater.inflate(R.layout.functionaries_item_analytics, null);
                functionaries_ll.addView(functionariesItem);
                TextView name_tv = (TextView) functionariesItem.findViewById(R.id.name_tv);
                TextView designation_tv = (TextView) functionariesItem.findViewById(R.id.designation_tv);
                ImageView call_iv = (ImageView) functionariesItem.findViewById(R.id.call_iv);
                name_tv.setText(MessageFormat.format("( {0} )", entity.getEmployeeName()));
                designation_tv.setText(entity.getDesignationName());
                if (entity.getPhoneNumber() != null && entity.getPhoneNumber().length() > 0) {
                    call_iv.setTag(entity.getPhoneNumber());
                }
                call_iv.setOnClickListener(this);
            }
        } else {
            functionariesHeader_tv.setVisibility(View.GONE);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (getAnalyticsInfoTask != null) {
            getAnalyticsInfoTask.cancel(true);
            getAnalyticsInfoTask = null;
        }
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        if (item.getItemId() == R.id.view_images) {
            Fragment fragment = new FragmentImagesMenuParent();
            FragmentManager manager = requireActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            Bundle bundle = new Bundle();
            bundle.putString("win_code", winCode);
            bundle.putString("work_name", workName);
            bundle.putBoolean("migratedFromTransitional", migratedFromTransitional);
            fragment.setArguments(bundle);
            transaction.addToBackStack(backStackName);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
        return false;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (analyticsEntity != null) {
            List<String> inspectionImages = analyticsEntity.getInspectionImages();
            List<String> mbRecordingImages = analyticsEntity.getMbRecordingImages();
            if ((inspectionImages != null && !inspectionImages.isEmpty()) ||
                    (mbRecordingImages != null && !mbRecordingImages.isEmpty())) {
                Log.w("FragLBHN", "Inspection image list : " + inspectionImages);
                Log.w("FragLBHN", "MB image list : " + mbRecordingImages);
                Fragment fragment = new FragmentWorkImageGallery();
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("inspection_images", (ArrayList<String>) inspectionImages);
                bundle.putStringArrayList("mbrecording_images", (ArrayList<String>) mbRecordingImages);
                FragmentManager manager = Objects.requireNonNull(getActivity()).getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();
                String backStackName = fragment.getClass().getName();
                transaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            } else {
                Toast.makeText(context, context.getString(R.string.no_image), Toast.LENGTH_SHORT).show();
            }
        }
        return super.onOptionsItemSelected(item);
    }

//    private void sendMessageClick() {
//
//        List<FunctionariesEntity> functionaries = null;
//        LoginResponseEntity entity = Utils.getLoginDetails(context);
//        if (entity != null) {
//            functionaries = analyticsEntity.getFunctionariesList();
//        }
//
//        if (functionaries == null || functionaries.size() == 0) {
//            Toast.makeText(getActivity(), "Functionaries not available.", Toast.LENGTH_LONG).show();
//            return;
//        }
//        Fragment fragment = new SendMsgToFunctionariesFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("win_code", winCode);
//        bundle.putString("work_name", workName);
//        bundle.putSerializable("functionaries", (ArrayList<FunctionariesEntity>) functionaries);
//        FragmentManager manager = Objects.requireNonNull(getActivity()).getSupportFragmentManager();
//        FragmentTransaction transaction = manager.beginTransaction();
//        String backStackName = fragment.getClass().getName();
//        transaction.addToBackStack(backStackName);
//        fragment.setArguments(bundle);
//        transaction.replace(R.id.container, fragment);
//        transaction.commit();
//    }

    public void onStart() {
//        ((MainActivity) Objects.requireNonNull(getActivity())).toolbar.inflateMenu(R.menu.work_analytics_menu);
//        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        super.onStart();
    }

    //    @Override
//    public void onStop() {
//        ((MainActivity) getActivity()).toolbar.getMenu().clear();
//        super.onStop();
//    }

    @Override
    public void onResume() {
        super.onResume();
        ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.work_analytics_menu);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        super.onStart();
    }

    private void callToNumber(String phoneNumber) {
        Intent intent = new Intent(Intent.ACTION_CALL, Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            if (workName != null) {
                ((MainActivity) context).setToolbarTitle("" + workName);
            }
        }
    }

    @SuppressLint("StaticFieldLeak")
    private class GetAnalyticsInfoTask extends AsyncTask<Void, Void, Void> {
        final HttpHelper netHelper = new HttpHelper(getActivity());

        @Override
        protected Void doInBackground(Void... params) {
            try {
                analyticsEntity = netHelper.getWorkAnalyticsInfo(winCode);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            //   Log.w("AnalyticsFrag", "WorkAnalyticsEntity : " + analyticsEntity);
            if (analyticsEntity != null) {
                //    menu.getItem(0).setEnabled(true);
                showBOQAnalyticsPieChart(1);
                showBOQAnalyticsBarChart();
                //    showBOQAnalyticsLineChart();
                showMilestonesAnalyticsBarChart();
                showOtherInfo();
            }
        }
    }
}
