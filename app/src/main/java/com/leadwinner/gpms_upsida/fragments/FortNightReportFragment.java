package com.leadwinner.gpms_upsida.fragments;


import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AlertDialog;
import android.text.InputFilter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ForNightlyReportsDateEntity;
import com.leadwinner.gpms_upsida.dao.entity.FortNightStartEndDateSavingEntity;
import com.leadwinner.gpms_upsida.dao.entity.FortNightTargetQuantitySavingEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneListEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneListItemsEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.DecimalDigitsInputFilter;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Created by Srinivasv on 11/16/2017.
 */
public class FortNightReportFragment extends Fragment implements View.OnClickListener {

    private LinearLayout milestone_ll, contract_period_ll,aggrement_date_ll;
    private Context context;
    private ProgressDialog dialog;
    private MilestoneListEntity milestoneListEntity;
    private String workId;
    private TextView contract_period_tv;
    private TextView aggrement_date_tv;
    private Button submit_btn;
    private List<FortNightStartEndDateSavingEntity> fortNightStartEndDateSavingEntityList;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fort_night_report_parent_fragment, container, false);
        context = getActivity();
        milestone_ll = (LinearLayout) rootView.findViewById(R.id.milestone_ll);
        contract_period_ll = (LinearLayout) rootView.findViewById(R.id.contract_period_ll);
        aggrement_date_ll=(LinearLayout) rootView.findViewById(R.id.aggrement_date_ll);

        TextView enggDesignation_tv = (TextView) rootView.findViewById(R.id.engg_designation_tv);
        TextView work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        contract_period_tv = (TextView) rootView.findViewById(R.id.contract_period_tv);
        aggrement_date_tv = (TextView) rootView.findViewById(R.id.aggrement_date_tv);
        EditText engg_name_et = (EditText) rootView.findViewById(R.id.engg_name_et);

        ImageView enggSignature_iv = (ImageView) rootView.findViewById(R.id.engg_signature_iv);
        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);

        enggSignature_iv.setOnClickListener(this);
        submit_btn.setOnClickListener(this);

        Bundle bundle = getArguments();
        workId = bundle.getString("work_id");
        String workName = bundle.getString("work_name");


        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

        work_name_tv.setText("" + workName);
        enggDesignation_tv.setText("" + loginDetails.getDesignation());
        engg_name_et.setText("" + loginDetails.getEmployeeName() );

        milestoneListEntity = new MilestoneListEntity();
        fortNightStartEndDateSavingEntityList = new ArrayList<FortNightStartEndDateSavingEntity>();
        getMilestoneData();


        return rootView;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {

            case R.id.submit_btn:
                if (getFortNightReportData()) {
                    AlertDialog.Builder builder;
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        builder = new AlertDialog.Builder(context, android.R.style.Theme_Material_Dialog_Alert);
                    } else {
                        builder = new AlertDialog.Builder(context);
                    }
                    builder
                            .setMessage("Do you want to submit?")
                            .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    // continue with delete
                                    sendMilestoneData();
                                    Log.w("savingEntity", ": " + new Gson().toJson(fortNightStartEndDateSavingEntityList));
                                }
                            })
                            .setNegativeButton(android.R.string.no, new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    // do nothing
                                    dialog.dismiss();
                                }
                            })
                            .setIcon(android.R.drawable.ic_dialog_alert)
                            .show();

                }
                break;
        }

    }

    //Sending MileStone List data
    private void sendMilestoneData() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            new SendMileStoneListTask().execute();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }


    private class SendMileStoneListTask extends AsyncTask<Void, Void, Void> {
        private final HttpHelper netHelper = new HttpHelper(context);
        private boolean status;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                status = netHelper.sendMileStoneTargetList(workId, fortNightStartEndDateSavingEntityList);

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            dialog.dismiss();
            if (status) {
                Toast.makeText(context, "success", Toast.LENGTH_LONG).show();
                ((MainActivity) getActivity()).onBack();
            } else {
                Toast.makeText(context, "failed", Toast.LENGTH_LONG).show();
            }

        }
    }


    //Getting Milestone List
    private void getMilestoneData() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            new GetMileStoneListTask().execute();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }


    private class GetMileStoneListTask extends AsyncTask<Void, Void, Void> {
        private final HttpHelper netHelper = new HttpHelper(context);

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                milestoneListEntity = netHelper.getMileStoneList(workId);
                Log.w("milestoneList", ": " + milestoneListEntity);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            dialog.dismiss();
            try {
                if (milestoneListEntity != null && !milestoneListEntity.isAreFortNightsCreated()) {
                    if (milestoneListEntity.getMileStonesList().isEmpty()) {
                        contract_period_ll.setVisibility(View.GONE);
                        submit_btn.setVisibility(View.GONE);
                        aggrement_date_ll.setVisibility(View.GONE);
                        Toast.makeText(getActivity(),
                                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    } else {
                        populateData();
                        contract_period_ll.setVisibility(View.VISIBLE);
                        aggrement_date_ll.setVisibility(View.VISIBLE);
                        submit_btn.setVisibility(View.VISIBLE);
                    }
                } else if (milestoneListEntity != null && milestoneListEntity.isAreFortNightsCreated()) {
                    if (!milestoneListEntity.getMileStonesList().isEmpty()) {
                        contract_period_ll.setVisibility(View.VISIBLE);
                        aggrement_date_ll.setVisibility(View.VISIBLE);
                    }
                    submit_btn.setVisibility(View.GONE);
                    populateDataForView();
                }
            }catch (Exception e){
                Log.e(Utils.EXCEPTION,e.toString());
            }

        }
    }

    private void populateData() {
        if (!milestoneListEntity.getMileStonesList().isEmpty()) {
            contract_period_tv.setText("" + milestoneListEntity.getContractPeriod() + " Days");
            if(milestoneListEntity.getAgreementDate()!=0) {
                aggrement_date_tv.setText("" + DateAndTimeUtils.getTotalDateFormatted(milestoneListEntity.getAgreementDate()));
            }else{
                aggrement_date_tv.setText(" - ");
            }
            for (int i = 0; i < milestoneListEntity.getMileStonesList().size(); i++) {
                MilestoneListItemsEntity milestoneListItemsEntity = milestoneListEntity.getMileStonesList().get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                final View convertView = inflater.inflate(R.layout.fortnights_child_list_item, null);
                final TextView approximate_quantity_tv = (TextView) convertView.findViewById(R.id.approximate_quantity_tv);
                final TextView start_date_tv = (TextView) convertView.findViewById(R.id.start_date_tv);
                final TextView end_date_tv = (TextView) convertView.findViewById(R.id.end_date_tv);
                TextView uom_name_tv = (TextView) convertView.findViewById(R.id.uom_name_tv);
                TextView milestone_num_tv = (TextView) convertView.findViewById(R.id.milestone_num_tv);
                TextView milestone_name = (TextView) convertView.findViewById(R.id.milestone_name_tv);
                Button validate_btn = (Button) convertView.findViewById(R.id.validate_btn);
                final TextView error_tv = (TextView) convertView.findViewById(R.id.error_tv);

                final ImageView validate_check_iv=(ImageView)convertView.findViewById(R.id.validate_check_iv);


                approximate_quantity_tv.setText("" + milestoneListItemsEntity.getApprovedQuantity());
                uom_name_tv.setText("" + milestoneListItemsEntity.getUomName());
                milestone_num_tv.setText("" + milestoneListItemsEntity.getMilestoneNumber());
                milestone_name.setText("" + milestoneListItemsEntity.getMilestoneName());
                final String milestone_name_for_dialog = milestoneListItemsEntity.getMilestoneName();

                milestone_name.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        Utils.showContentDialog(context, "" + milestone_name_for_dialog);
                    }
                });


                convertView.setTag(R.string.milestone_id, milestoneListItemsEntity.getId());


                start_date_tv.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        // TODO Auto-generated method stub
                        final Calendar c = Calendar.getInstance();
                        int mYear = c.get(Calendar.YEAR); // current year
                        int mMonth = c.get(Calendar.MONTH); // current month
                        int mDay = c.get(Calendar.DAY_OF_MONTH); // current day
                        // date picker dialog
                        DatePickerDialog datePickerDialog = new DatePickerDialog(context,
                                new DatePickerDialog.OnDateSetListener() {

                                    @Override
                                    public void onDateSet(DatePicker view, int year,
                                                          int monthOfYear, int dayOfMonth) {
                                        // set day of month , month and year value in the edit text
                                        start_date_tv.setText(dayOfMonth + "/"
                                                + (monthOfYear + 1) + "/" + year);

                                    }
                                }, mYear, mMonth, mDay);
                        datePickerDialog.show();

                    }
                });

                end_date_tv.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        // TODO Auto-generated method stub
                        final Calendar c = Calendar.getInstance();
                        int mYear = c.get(Calendar.YEAR); // current year
                        int mMonth = c.get(Calendar.MONTH); // current month
                        int mDay = c.get(Calendar.DAY_OF_MONTH); // current day
                        // date picker dialog
                        DatePickerDialog datePickerDialog = new DatePickerDialog(context,
                                new DatePickerDialog.OnDateSetListener() {

                                    @Override
                                    public void onDateSet(DatePicker view, int year,
                                                          int monthOfYear, int dayOfMonth) {
                                        // set day of month , month and year value in the edit text
                                        end_date_tv.setText(dayOfMonth + "/"
                                                + (monthOfYear + 1) + "/" + year);

                                    }
                                }, mYear, mMonth, mDay);
                        datePickerDialog.show();

                    }
                });

              /*  if(milestoneListEntity.isAreFortNightsCreated()){
                    start_date_tv.setText(Utils.getTotalDateFormatted((long) milestoneListItemsEntity.getStartDate()));
                    end_date_tv.setText(Utils.getTotalDateFormatted((long) milestoneListItemsEntity.getEndDate()));
                    start_date_tv.setClickable(false);
                    end_date_tv.setClickable(false);
                }
*/
                final LinearLayout ll_inflater = (LinearLayout) convertView.findViewById(R.id.insert_point);

                final LinearLayout milestone_view_ll = (LinearLayout) convertView.findViewById(R.id.milestone_view_ll);
                final TextView milestone_name_tv = (TextView) convertView.findViewById(R.id.milestone_name_tv);
                milestone_view_ll.setVisibility(View.VISIBLE);

                if (i > 0) {
                    milestone_view_ll.setVisibility(View.GONE);
                    milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                }


                milestone_num_tv.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        for (int m = 0; m < milestoneListEntity.getMileStonesList().size(); m++) {
                            View aa = milestone_ll.getChildAt(m);
                            LinearLayout milestone_view_ll = (LinearLayout) aa.findViewById(R.id.milestone_view_ll);
                            TextView milestone_name_tv = (TextView) aa.findViewById(R.id.milestone_name_tv);
                            if (milestone_view_ll.getVisibility() == View.VISIBLE) {
                                milestone_view_ll.setVisibility(View.GONE);
                                milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                            }

                        }

                        if (milestone_view_ll.getVisibility() == View.VISIBLE) {
                            milestone_view_ll.setVisibility(View.GONE);
                            milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                            Log.w("aaaaa", "ifff");
                        } else {
                            Log.w("aaaaa", "elssseee");
                            milestone_view_ll.setVisibility(View.VISIBLE);
                            milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                        }
                    }
                });

                for (int j = 0; j < milestoneListEntity.getForNightlyReportsDate().size(); j++) {
                    ForNightlyReportsDateEntity forNightlyReportsDateEntity = milestoneListEntity.getForNightlyReportsDate().get(j);

                    View view = inflater.inflate(R.layout.fortnight_date_ll, null);

                    TextView serial_no_tv = (TextView) view.findViewById(R.id.serial_no_tv);
                    TextView tv_fromDate = (TextView) view.findViewById(R.id.tv_fromDate);
                    TextView tv_toDate = (TextView) view.findViewById(R.id.tv_toDate);
                    final EditText et_quantity = (EditText) view.findViewById(R.id.et_quantity);
                    et_quantity.setFilters(new InputFilter[] {new DecimalDigitsInputFilter(9,8,999999999.99999999)});
                  /*  if(milestoneListEntity.isAreFortNightsCreated()){
                        et_quantity.setText(""+forNightlyReportsDateEntity.getTargetQty());
                        et_quantity.setEnabled(false);
                    }*/
                    tv_fromDate.setTag(R.string.start_date, (long) forNightlyReportsDateEntity.getFromDate());
                    tv_toDate.setTag(R.string.end_date, (long) forNightlyReportsDateEntity.getToDate());


                    tv_fromDate.setText("" + DateAndTimeUtils.getTotalDateFormatted((long) forNightlyReportsDateEntity.getFromDate()));
                    tv_toDate.setText("" + DateAndTimeUtils.getTotalDateFormatted((long) forNightlyReportsDateEntity.getToDate()));
                    int serialNum = j + 1;
                    serial_no_tv.setText("" + serialNum);

                    ll_inflater.addView(view, j);
                }


                validate_btn.setOnClickListener(new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {
                        validate_check_iv.setVisibility(View.GONE);

                        long startDate = 0, endDate = 0;
                        float afterEnteringQty = 0;
                        try {
                            String startDateString = start_date_tv.getText().toString();
                            String endDateString = end_date_tv.getText().toString();
                           // TextView approximate_quantity_tv = (TextView) convertView.findViewById(R.id.approximate_quantity_tv);

                             afterEnteringQty = Float.parseFloat(approximate_quantity_tv.getText().toString());

                            if (startDateString.isEmpty()) {
                                 error_tv.setText("Select start date ");
                                return ;
                            }
                            if (endDateString.isEmpty()) {
                                error_tv.setText("Select end date");
                                return ;
                            }


                            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                            Date date_start, date_end;
                            date_start = sdf.parse(startDateString);
                            date_end = sdf.parse(endDateString);
                            startDate = date_start.getTime();
                            endDate = date_end.getTime();
                        } catch (ParseException e) {
                            Log.e(Utils.EXCEPTION,e.toString());
                        }

                        int noOfFortNights = ll_inflater.getChildCount();
                        float sumTargetQuantity = 0;
                        long targetStartDate = 0, targetEndDate = 0;

                        for (int j = 0; j < noOfFortNights; j++) {
                            View view = ll_inflater.getChildAt(j);

                            TextView tv_fromDate = (TextView) view.findViewById(R.id.tv_fromDate);
                            TextView tv_toDate = (TextView) view.findViewById(R.id.tv_toDate);
                            EditText et_quantity = (EditText) view.findViewById(R.id.et_quantity);
                            et_quantity.setFilters(new InputFilter[] {new DecimalDigitsInputFilter(9,8,999999999.99999999)});

                            if (et_quantity.getText().toString().isEmpty()) {
                                error_tv.setText("Please enter target quantity");
                                return ;
                            }

                            sumTargetQuantity = sumTargetQuantity + Float.parseFloat(et_quantity.getText().toString());

                            if (j == 0) {
                                targetStartDate = (Long) tv_fromDate.getTag(R.string.start_date);
                            }
                            targetEndDate = (Long) tv_toDate.getTag(R.string.end_date);

                            //to find Enter target is within the start date and end date
                            Date tempMilestoneStartDate, tempMilestoneEndDate, tempFortnightStartDate, tempFortNightEndDate;
                            tempMilestoneStartDate = new Date(startDate);
                            tempMilestoneEndDate = new Date(endDate);
                            tempFortnightStartDate = new Date((Long) tv_fromDate.getTag(R.string.start_date));
                            tempFortNightEndDate = new Date((Long) tv_toDate.getTag(R.string.end_date));

                            if (((tempMilestoneStartDate.after(tempFortnightStartDate) || tempMilestoneStartDate.equals(tempFortnightStartDate))
                                    && (tempMilestoneStartDate.before(tempFortNightEndDate) || tempMilestoneStartDate.equals(tempFortNightEndDate)))
                                    || ((tempMilestoneEndDate.after(tempFortnightStartDate) || tempMilestoneEndDate.equals(tempFortnightStartDate))
                                    && (tempMilestoneEndDate.before(tempFortNightEndDate) || tempMilestoneEndDate.equals(tempFortNightEndDate)))
                                    ||(tempFortnightStartDate.after(tempMilestoneStartDate) && tempFortNightEndDate.before(tempMilestoneEndDate))) {


                            } else {
                                if (Float.parseFloat(et_quantity.getText().toString()) != 0) {
                                    error_tv.setText("Target quantity should be in start date and End date");
                                    return;
                                }
                            }
                        }

                        Date milestoneStartDate, milestoneEndDate, milestonetargetStartDate, milestonetargetEndDate;
                        milestoneStartDate = new Date(startDate);
                        milestoneEndDate = new Date(endDate);
                        milestonetargetStartDate = new Date(targetStartDate);
                        milestonetargetEndDate = new Date(targetEndDate);


                        if (milestoneEndDate.before(milestonetargetStartDate) ||
                                milestoneEndDate.after(milestonetargetEndDate)) {

                             error_tv.setText("Milestone End date should be in Contract period");
                            return;

                        }

                        if (milestoneEndDate.before(milestoneStartDate)) {
                            error_tv.setText("Milestone End date must be after Start date");
                            return;

                        }

                        if (milestoneStartDate.before(milestonetargetStartDate) ||
                                milestoneStartDate.after(milestonetargetEndDate)) {
                            error_tv.setText("Milestone Start date should be in Contract period");
                            return ;
                        }


                        if (sumTargetQuantity!= afterEnteringQty || sumTargetQuantity > afterEnteringQty) {
                            error_tv.setText("Target Quantity should be equal to approved Quantity");
                            return ;
                        }

                        error_tv.setText("");
                        validate_check_iv.setVisibility(View.VISIBLE);
                    }
                });

                milestone_ll.addView(convertView);

            }
        }
    }


    private void populateDataForView() {
        try {
            if (!milestoneListEntity.getMileStonesList().isEmpty()) {
                contract_period_tv.setText("" + milestoneListEntity.getContractPeriod() + " Days");
                if(milestoneListEntity.getAgreementDate()!=0) {
                    aggrement_date_tv.setText("" + DateAndTimeUtils.getTotalDateFormatted(milestoneListEntity.getAgreementDate()));
                }else{
                    aggrement_date_tv.setText(" - ");
                }
                for (int i = 0; i < milestoneListEntity.getMileStonesList().size(); i++) {
                    MilestoneListItemsEntity milestoneListItemsEntity = milestoneListEntity.getMileStonesList().get(i);
                    LayoutInflater inflater = LayoutInflater.from(context);
                    View convertView = inflater.inflate(R.layout.fortnights_child_list_item, null);
                    TextView approximate_quantity_tv = (TextView) convertView.findViewById(R.id.approximate_quantity_tv);
                    final TextView start_date_tv = (TextView) convertView.findViewById(R.id.start_date_tv);
                    final TextView end_date_tv = (TextView) convertView.findViewById(R.id.end_date_tv);
                    TextView uom_name_tv = (TextView) convertView.findViewById(R.id.uom_name_tv);
                    TextView milestone_num_tv = (TextView) convertView.findViewById(R.id.milestone_num_tv);
                    TextView milestone_name = (TextView) convertView.findViewById(R.id.milestone_name_tv);
                    RelativeLayout validate_rl=(RelativeLayout)convertView.findViewById(R.id.validate_rl);
                    validate_rl.setVisibility(View.GONE);

                    approximate_quantity_tv.setText("" + milestoneListItemsEntity.getApprovedQuantity());
                    uom_name_tv.setText("" + milestoneListItemsEntity.getUomName());
                    milestone_num_tv.setText("" + milestoneListItemsEntity.getMilestoneNumber());
                    milestone_name.setText("" + milestoneListItemsEntity.getMilestoneName());


                    convertView.setTag(R.string.milestone_id, milestoneListItemsEntity.getId());
                    start_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(milestoneListItemsEntity.getStartDate()));
                    end_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(milestoneListItemsEntity.getEndDate()));

                    LinearLayout ll_inflater = (LinearLayout) convertView.findViewById(R.id.insert_point);

                    final LinearLayout milestone_view_ll = (LinearLayout) convertView.findViewById(R.id.milestone_view_ll);
                    final TextView milestone_name_tv = (TextView) convertView.findViewById(R.id.milestone_name_tv);
                    milestone_view_ll.setVisibility(View.VISIBLE);

                    if (i > 0) {
                        milestone_view_ll.setVisibility(View.GONE);
                        milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                    }


                    milestone_num_tv.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            for (int m = 0; m < milestoneListEntity.getMileStonesList().size(); m++) {
                                View aa = milestone_ll.getChildAt(m);
                                LinearLayout milestone_view_ll = (LinearLayout) aa.findViewById(R.id.milestone_view_ll);
                                TextView milestone_name_tv = (TextView) aa.findViewById(R.id.milestone_name_tv);
                                if (milestone_view_ll.getVisibility() == View.VISIBLE) {
                                    milestone_view_ll.setVisibility(View.GONE);
                                    milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                                }

                            }

                            if (milestone_view_ll.getVisibility() == View.VISIBLE) {
                                milestone_view_ll.setVisibility(View.GONE);
                                milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                                Log.w("aaaaa", "ifff");
                            } else {
                                Log.w("aaaaa", "elssseee");
                                milestone_view_ll.setVisibility(View.VISIBLE);
                                milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                            }
                        }
                    });

                    for (int j = 0; j < milestoneListEntity.getMileStonesList().get(i).getForNightlyReportsDate().size(); j++) {
                        ForNightlyReportsDateEntity forNightlyReportsDateEntity = milestoneListEntity.getMileStonesList().get(i).getForNightlyReportsDate().get(j);

                        View view = inflater.inflate(R.layout.fortnight_date_ll, null);

                        TextView serial_no_tv = (TextView) view.findViewById(R.id.serial_no_tv);
                        TextView tv_fromDate = (TextView) view.findViewById(R.id.tv_fromDate);
                        TextView tv_toDate = (TextView) view.findViewById(R.id.tv_toDate);
                        EditText et_quantity = (EditText) view.findViewById(R.id.et_quantity);
                        et_quantity.setFilters(new InputFilter[] {new DecimalDigitsInputFilter(9,8,999999999.99999999)});

                        et_quantity.setText("" + forNightlyReportsDateEntity.getTargetQty());
                        et_quantity.setEnabled(false);

                        tv_fromDate.setTag(R.string.start_date, (long) forNightlyReportsDateEntity.getFromDate());
                        tv_toDate.setTag(R.string.end_date, (long) forNightlyReportsDateEntity.getToDate());


                        tv_fromDate.setText("" + DateAndTimeUtils.getTotalDateFormatted((long) forNightlyReportsDateEntity.getFromDate()));
                        tv_toDate.setText("" + DateAndTimeUtils.getTotalDateFormatted((long) forNightlyReportsDateEntity.getToDate()));
                        int serialNum = j + 1;
                        serial_no_tv.setText("" + serialNum);

                        ll_inflater.addView(view, j);
                    }

                    milestone_ll.addView(convertView);

                }
            }
        } catch (Exception e) {
            Log.w("Exception", "" + e.toString());
        }
    }


    private boolean getFortNightReportData() {

        fortNightStartEndDateSavingEntityList = new ArrayList<FortNightStartEndDateSavingEntity>();
        int noOfMileStones = milestone_ll.getChildCount();
        for (int i = 0; i < noOfMileStones; i++) {
            FortNightStartEndDateSavingEntity fortNightStartEndDateSavingEntity = new FortNightStartEndDateSavingEntity();

            View convertView = milestone_ll.getChildAt(i);
            final TextView start_date_tv = (TextView) convertView.findViewById(R.id.start_date_tv);
            final TextView end_date_tv = (TextView) convertView.findViewById(R.id.end_date_tv);
            TextView approximate_quantity_tv = (TextView) convertView.findViewById(R.id.approximate_quantity_tv);
            TextView error_tv = (TextView) convertView.findViewById(R.id.error_tv);
            final LinearLayout milestone_view_ll = (LinearLayout) convertView.findViewById(R.id.milestone_view_ll);
            final TextView milestone_name_tv = (TextView) convertView.findViewById(R.id.milestone_name_tv);
            error_tv.setText("");
            float quantity = Float.parseFloat(approximate_quantity_tv.getText().toString());

            fortNightStartEndDateSavingEntity.setId(String.valueOf(convertView.getTag(R.string.milestone_id)));
            long startDate = 0, endDate = 0;
            try {
                String startDateString = start_date_tv.getText().toString();
                String endDateString = end_date_tv.getText().toString();

                if (startDateString.isEmpty()) {
                    milestone_view_ll.setVisibility(View.VISIBLE);
                    milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                    error_tv.setText("Select start date");
                    return false;
                }

                if (endDateString.isEmpty()) {
                    milestone_view_ll.setVisibility(View.VISIBLE);
                    milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                    error_tv.setText("Select end date");
                    return false;
                }

                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                Date date_start, date_end;
                date_start = sdf.parse(startDateString);
                date_end = sdf.parse(endDateString);
                startDate = date_start.getTime();
                endDate = date_end.getTime();
            } catch (ParseException e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }

            fortNightStartEndDateSavingEntity.setStartDate(startDate);
            fortNightStartEndDateSavingEntity.setEndDate(endDate);

            LinearLayout ll_inflater = (LinearLayout) convertView.findViewById(R.id.insert_point);


           /* milestone_view_ll.setVisibility(View.VISIBLE);

            if (i > 0) {
                milestone_view_ll.setVisibility(View.GONE);
                milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
            }*/
            List<FortNightTargetQuantitySavingEntity> fortNightTargetQuantitySavingEntityList = new ArrayList<>();

            int noOfFortNights = ll_inflater.getChildCount();
            float sumTargetQuantity = 0;
            long targetStartDate = 0, targetEndDate = 0;
            for (int j = 0; j < noOfFortNights; j++) {
                FortNightTargetQuantitySavingEntity fortNightTargetQuantitySavingEntity = new FortNightTargetQuantitySavingEntity();
                View view = ll_inflater.getChildAt(j);

                TextView tv_fromDate = (TextView) view.findViewById(R.id.tv_fromDate);
                TextView tv_toDate = (TextView) view.findViewById(R.id.tv_toDate);
                EditText et_quantity = (EditText) view.findViewById(R.id.et_quantity);
                et_quantity.setFilters(new InputFilter[] {new DecimalDigitsInputFilter(9,8,999999999.99999999)});

                fortNightTargetQuantitySavingEntity.setFromDate((Long) tv_fromDate.getTag(R.string.start_date));
                fortNightTargetQuantitySavingEntity.setToDate((Long) tv_toDate.getTag(R.string.end_date));
                if (!et_quantity.getText().toString().isEmpty()) {
                    fortNightTargetQuantitySavingEntity.setTargetQty(Float.parseFloat(et_quantity.getText().toString()));
                } else if (et_quantity.getText().toString().isEmpty()) {
                   /* fortNightTargetQuantitySavingEntity.setTargetQty(Float.parseFloat("0"));
                    et_quantity.setText("0");*/
                    milestone_view_ll.setVisibility(View.VISIBLE);
                    milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                    error_tv.setText("Please enter target quantity");
                    return false;
                }
                fortNightTargetQuantitySavingEntityList.add(fortNightTargetQuantitySavingEntity);

                sumTargetQuantity = sumTargetQuantity + Float.parseFloat(et_quantity.getText().toString());

                if (j == 0) {
                    targetStartDate = fortNightTargetQuantitySavingEntity.getFromDate();
                }
                targetEndDate = fortNightTargetQuantitySavingEntity.getToDate();

                //to find Enter target is within the start date and end date
                Date tempMilestoneStartDate, tempMilestoneEndDate, tempFortnightStartDate, tempFortNightEndDate;
                tempMilestoneStartDate = new Date(startDate);
                tempMilestoneEndDate = new Date(endDate);
                tempFortnightStartDate = new Date((Long) tv_fromDate.getTag(R.string.start_date));
                tempFortNightEndDate = new Date((Long) tv_toDate.getTag(R.string.end_date));

                if (((tempMilestoneStartDate.after(tempFortnightStartDate) || tempMilestoneStartDate.equals(tempFortnightStartDate))
                        && (tempMilestoneStartDate.before(tempFortNightEndDate) || tempMilestoneStartDate.equals(tempFortNightEndDate)))
                        || ((tempMilestoneEndDate.after(tempFortnightStartDate) || tempMilestoneEndDate.equals(tempFortnightStartDate))
                        && (tempMilestoneEndDate.before(tempFortNightEndDate) || tempMilestoneEndDate.equals(tempFortNightEndDate)))
                        ||(tempFortnightStartDate.after(tempMilestoneStartDate) && tempFortNightEndDate.before(tempMilestoneEndDate))) {


                } else {
                    if (Float.parseFloat(et_quantity.getText().toString()) != 0) {
                        error_tv.setText("Target quantity should be in start date and End date");
                        return false;
                    }
                }
            }

            Date milestoneStartDate, milestoneEndDate, milestonetargetStartDate, milestonetargetEndDate;
            milestoneStartDate = new Date(fortNightStartEndDateSavingEntity.getStartDate());
            milestoneEndDate = new Date(fortNightStartEndDateSavingEntity.getEndDate());
            milestonetargetStartDate = new Date(targetStartDate);
            milestonetargetEndDate = new Date(targetEndDate);


            if (milestoneEndDate.before(milestonetargetStartDate) ||
                    milestoneEndDate.after(milestonetargetEndDate)) {

                milestone_view_ll.setVisibility(View.VISIBLE);
                milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                error_tv.setText("Milestone End date should be in Contract period");
                return false;

            }

            if (milestoneEndDate.before(milestoneStartDate)) {

               /* for (int m = 0; m < noOfMileStones; m++) {
                    View aa = milestone_ll.getChildAt(m);
                    if (milestone_view_ll.getVisibility() == View.VISIBLE) {
                        milestone_view_ll.setVisibility(View.GONE);
                        milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                    }

                }*/

                milestone_view_ll.setVisibility(View.VISIBLE);
                milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                error_tv.setText("Milestone End date must be after Start date");
                return false;

            }

            if (milestoneStartDate.before(milestonetargetStartDate) ||
                    milestoneStartDate.after(milestonetargetEndDate)) {

                milestone_view_ll.setVisibility(View.VISIBLE);
                milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                error_tv.setText("Milestone Start date should be in Contract period");
                return false;
            }


            if (sumTargetQuantity !=  quantity || sumTargetQuantity > quantity) {

                milestone_view_ll.setVisibility(View.VISIBLE);
                milestone_name_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                error_tv.setText("Target Quantity should be equal to approved Quantity");
                return false;
            }

            fortNightStartEndDateSavingEntity.setMileStonesForNightlyEntities(fortNightTargetQuantitySavingEntityList);
            fortNightStartEndDateSavingEntityList.add(fortNightStartEndDateSavingEntity);
        }

        return true;
    }

    public void onBack() {
        if (!milestoneListEntity.isAreFortNightsCreated()) {
            ((MainActivity) getActivity()).showAlert(true);
        }else{
            ((MainActivity) getActivity()).onBack();
        }
    }

}


