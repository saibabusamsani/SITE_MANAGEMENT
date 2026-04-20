package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.text.Html;
import android.text.InputFilter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.DeviationEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordsViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.DecimalDigitsInputFilter;
import com.leadwinner.gpms_upsida.utils.MBookUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import org.json.JSONObject;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 9/03/2017.
 */
public class MBookRecordsViewFragmentNew extends Fragment implements View.OnClickListener {
    private ProgressBar progressBar;
    private LinearLayout mbRecords_ll, images_ll,overallCheckedPercantage;
    private TextView engg_tv, workName_tv, date_tv, status_tv, location_tv, comments_tv, imageHeader_tv, enggDesignation_tv,
            previous_tv, next_tv, contractor_no_sign_tv;
    private EditText enggName_et, contractorName_et;
    private ImageView enggSignature_iv, contractorSignature_iv;
    private View imageDivider;
    private MBookRecordsViewEntity mbookRecordsViewEntity;
    private MBookRecordingEntity mBookRecordingEntity;
    private int index;
    private String mbReferenceNumber, workOrderId, senderId, mBookId;
    private long createdAt;
    private Context context;
    private boolean isStopped;
    private HttpHelper netHelper;
    private ImageView isRecordFrom_iv;
    private TextView overallCheckedPercantageLbl;
    private TextView periodOfWorkTV;
    private TextView date_of_measurement_tv;
    private TextView tender_number_tv;
    private TextView contractor_name_tv;
    private TextView work_order_no_tv;
    private TextView agreement_no_tv;


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        //Log.w("MBViewFrag", "inside onCreateView");
        View rootView = inflater.inflate(R.layout.mbook_records_view, container, false);
        progressBar = rootView.findViewById(R.id.progress_bar);
        mbRecords_ll = rootView.findViewById(R.id.mb_records_ll);
        images_ll = rootView.findViewById(R.id.images_ll);
        overallCheckedPercantage = rootView.findViewById(R.id.overallCheckedPercantage);
        engg_tv = rootView.findViewById(R.id.engg_tv);
        workName_tv = rootView.findViewById(R.id.work_name_tv);
        date_tv = rootView.findViewById(R.id.date_tv);
        status_tv = rootView.findViewById(R.id.status_tv);
        location_tv = rootView.findViewById(R.id.location_tv);
        comments_tv = rootView.findViewById(R.id.comments_tv);
        imageHeader_tv = rootView.findViewById(R.id.image_header_tv);
        enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
        enggName_et = rootView.findViewById(R.id.engg_name_et);
        contractorName_et = rootView.findViewById(R.id.contractor_name_et);
        enggSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
        contractorSignature_iv = rootView.findViewById(R.id.contractor_signature_iv);
        previous_tv = rootView.findViewById(R.id.previous_tv);
        next_tv = rootView.findViewById(R.id.next_tv);
        imageDivider = rootView.findViewById(R.id.image_divider);
        contractor_no_sign_tv = rootView.findViewById(R.id.contractor_no_sign_tv);
        isRecordFrom_iv= rootView.findViewById(R.id.is_record_from_iv);
        overallCheckedPercantageLbl= rootView.findViewById(R.id.overallCheckedPercantageLbl);
        periodOfWorkTV=rootView.findViewById(R.id.periodOfWorkTV);
        date_of_measurement_tv=rootView.findViewById(R.id.date_of_measurement_tv);
        tender_number_tv=rootView.findViewById(R.id.tender_number_tv);
        contractor_name_tv=rootView.findViewById(R.id.contractor_name_tv);
        work_order_no_tv=rootView.findViewById(R.id.work_order_no_tv);
        agreement_no_tv=rootView.findViewById(R.id.agreement_no_tv);

        context = getActivity();
        index = getArguments().getInt("index", 0);
        mbookRecordsViewEntity = ((MainActivity) (context)).getMbookRecordsList(index);

        if (mbookRecordsViewEntity == null) {
            mbReferenceNumber = getArguments().getString("mb_record_id");
            mBookId = getArguments().getString("mbook_id");
            workOrderId = getArguments().getString("work_order_id");
            senderId = getArguments().getString("sender_id");
            createdAt = getArguments().getLong("created_at");
            getMBookRecords();
        } else {
            populateData();
        }

        previous_tv.setOnClickListener(this);
        next_tv.setOnClickListener(this);
        ((MainActivity)context).setToolbarTitle(getResources().getString(R.string.mbook_history));
        return rootView;
    }

    @Override
    public void onClick(View v) {
        Bundle bundle = new Bundle();
        bundle.putString("mb_record_id", mbookRecordsViewEntity.getMbReferenceNumber());
        bundle.putString("work_order_id", mbookRecordsViewEntity.getWorkOrderId());
        bundle.putString("sender_id", mbookRecordsViewEntity.getSenderId());
        bundle.putLong("created_at", mbookRecordsViewEntity.getCreatedAt());
        switch (v.getId()) {
            case R.id.previous_tv:
                bundle.putInt("index", --index);
                break;

            case R.id.next_tv:
                bundle.putInt("index", ++index);
                break;
        }

        Fragment fragment = new MBookRecordsViewFragmentNew();
        fragment.setArguments(bundle);
        FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.container, fragment);
        fragmentTransaction.commit();
    }

    private void getMBookRecords() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

            getMBookRecordsData();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getMBookRecordsData() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, mbReferenceNumber);
        progressBar.setVisibility(View.VISIBLE);
        String url = "";
        if (senderId == null) {
            url = "online/mbookrecordings/view";
        } else {
            mobileRequestEntity.setCreatedAt(createdAt);
            url = "online/mbookrecordings/previous";
        }
        apiService.getMBHistoryView(url, mobileRequestEntity).enqueue(new Callback<MBookRecordsViewEntity>() {
            @Override
            public void onResponse(Call<MBookRecordsViewEntity> call, Response<MBookRecordsViewEntity> response) {
                progressBar.setVisibility(View.GONE);
                Log.w("Http", "" + response.toString());
                if (response.code() == Utils.OK) {
                    mbookRecordsViewEntity = response.body();
                    if (mbookRecordsViewEntity != null) {
                        ((MainActivity) context).setMbookRecordsList(mbookRecordsViewEntity);
                        populateData();
                    }

                } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                    Utils.saveTransferredData(context, response.body().toString());
                }  else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }  else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }
            }

            @Override
            public void onFailure(Call<MBookRecordsViewEntity> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                //Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void populateData() {
        //Log.w("MBViewFrag", mbookRecordsViewEntity.toString());
        engg_tv.setText(Html.fromHtml("<u>" + mbookRecordsViewEntity.getSenderEmployeeName()
                + " (" + mbookRecordsViewEntity.getSenderDesignation() + ")</u>"));
        workName_tv.setText(mbookRecordsViewEntity.getWorkName());
        date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(mbookRecordsViewEntity.getRecordingDate())));
        status_tv.setText(mbookRecordsViewEntity.getCurrentStatus());
        if (mbookRecordsViewEntity.getCurrentStatus().equals("SUBMITTED"))
        {
            overallCheckedPercantage.setVisibility(View.GONE);
        }
        location_tv.setText(mbookRecordsViewEntity.getGpsAddress());
        if (mbookRecordsViewEntity.getComments() != null) {
            comments_tv.setText(mbookRecordsViewEntity.getComments());
        } else {
            comments_tv.setText(" - ");
        }
        if(mbookRecordsViewEntity.isRecordedFromCloud()){
            isRecordFrom_iv.setImageResource(R.drawable.ic_cloud);
        }else{
            isRecordFrom_iv.setImageResource(R.drawable.ic_mobile);
        }
        enggDesignation_tv.setText(mbookRecordsViewEntity.getSenderDesignation());
        enggName_et.setText("" + mbookRecordsViewEntity.getSenderEmployeeName());
        contractorName_et.setText(mbookRecordsViewEntity.getContractorName());
        if(mbookRecordsViewEntity.getEngineerSignature() != null){
            Picasso.get().load(HttpHelper.IMAGE_URL + mbookRecordsViewEntity.getEngineerSignature())
                    .placeholder(R.drawable.ic_loading).into(enggSignature_iv);
        }

        if (mbookRecordsViewEntity.getContractorSignature() != null) {
            Picasso.get().load(HttpHelper.IMAGE_URL + mbookRecordsViewEntity.getContractorSignature())
                    .placeholder(R.drawable.ic_loading).into(contractorSignature_iv);
        } else {
            contractor_no_sign_tv.setVisibility(View.VISIBLE);
        }
         overallCheckedPercantageLbl.setText(Utils.getQuantity2(mbookRecordsViewEntity.getCheckedPercentage())+" %");
        try {
            if (mbookRecordsViewEntity.getPeriodOfWork() != null && !mbookRecordsViewEntity.getPeriodOfWork().isEmpty()){
                periodOfWorkTV.setText(mbookRecordsViewEntity.getPeriodOfWork());
        }else{
                periodOfWorkTV.setText("-");
            }
            if (mbookRecordsViewEntity.getDateOfMeasurement() !=0){
                date_of_measurement_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(mbookRecordsViewEntity.getDateOfMeasurement())));
        }else{
            date_of_measurement_tv.setText("-");
            }
    }catch (Exception e){
            e.printStackTrace();
        }
        try {
            if (mbookRecordsViewEntity.getTenderNumber() != null && !mbookRecordsViewEntity.getTenderNumber().isEmpty()){
                tender_number_tv.setText(mbookRecordsViewEntity.getTenderNumber());
        }else{
                tender_number_tv.setText("-");
            }
            if (mbookRecordsViewEntity.getContractorName() != null && !mbookRecordsViewEntity.getContractorName().isEmpty()){
                contractor_name_tv.setText(mbookRecordsViewEntity.getContractorName());
        }else{
                contractor_name_tv.setText("-");
            }
            if (mbookRecordsViewEntity.getWorkOrderNumber() != null && !mbookRecordsViewEntity.getWorkOrderNumber().isEmpty()){
                work_order_no_tv.setText(mbookRecordsViewEntity.getWorkOrderNumber());
        }else{
                work_order_no_tv.setText("-");
            }
            if (mbookRecordsViewEntity.getAgreementNumber() != null && !mbookRecordsViewEntity.getAgreementNumber().isEmpty()){
                agreement_no_tv.setText(mbookRecordsViewEntity.getAgreementNumber());
        }else{
                agreement_no_tv.setText("-");
            }
    }catch (Exception e){
            e.printStackTrace();
        }


        List<BOQMeasurementEntity> boqMeasurementList = mbookRecordsViewEntity.getBoqMeasurementsList();

        for (int i = 0; i < boqMeasurementList.size(); i++) {
            BOQMeasurementEntity boqMeasurementEntity = boqMeasurementList.get(i);
            LayoutInflater inflater = LayoutInflater.from(context);
            View boqMeasurement = inflater.inflate(R.layout.boq_measurements_view_new, null);

            final TableLayout boqMeasurements_tl = boqMeasurement.findViewById(R.id.boq_measurements_tl);

            TextView checkmeasured_tv = boqMeasurement.findViewById(R.id.checkmeasured_tv);
            TextView lengthHeader_tv = boqMeasurement.findViewById(R.id.length_header_tv);
            TextView breadthHeader_tv = boqMeasurement.findViewById(R.id.breadth_header_tv);
            TextView heightHeader_tv = boqMeasurement.findViewById(R.id.height_header_tv);
            TextView diameterHeader_tv = boqMeasurement.findViewById(R.id.diameter_header_tv);
            TextView count_header_tv =  boqMeasurement.findViewById(R.id.count_header_tv);
            TextView number_header_tv =  boqMeasurement.findViewById(R.id.number_header_tv);
            TextView coefficient_header_tv =  boqMeasurement.findViewById(R.id.coefficient_header_tv);
            TextView quantity_header_tv =  boqMeasurement.findViewById(R.id.quantity_header_tv);
            TextView descriptionHeaderTv =  boqMeasurement.findViewById(R.id.descriptionHeaderTv);

            final TextView boqItemNumber_tv = boqMeasurement.findViewById(R.id.boq_item_number_tv);
            TextView boq_tv = boqMeasurement.findViewById(R.id.boq_tv);
            ImageView newBOQ_iv = boqMeasurement.findViewById(R.id.new_boq_iv);
            TextView boqDescription_tv = boqMeasurement.findViewById(R.id.boq_description_tv);
            TextView uom_tv = boqMeasurement.findViewById(R.id.uom_tv);
            TextView measuredQuantity_tv = boqMeasurement.findViewById(R.id.measured_quantity_tv);
            TextView deviationsDeduction_tv = boqMeasurement.findViewById(R.id.deviations_deduction_tv);
            TextView finalQuantity_tv = boqMeasurement.findViewById(R.id.final_quantity_tv);
            TableLayout measurement_tl = boqMeasurement.findViewById(R.id.measurement_tl);
            LinearLayout colorCodeSignificance_ll= boqMeasurement.findViewById(R.id.color_code_significance_ll);
            TextView newRowColor_tv = boqMeasurement.findViewById(R.id.new_row_color_tv);
            TextView valueChange_tv = boqMeasurement.findViewById(R.id.value_change_tv);
            TableRow verified_percentage_ll = boqMeasurement.findViewById(R.id.verified_percentage_tv);

            final View view = boqMeasurement.findViewById(R.id.view);
            view.setVisibility(View.GONE);

            if (mbookRecordsViewEntity.getCurrentStatus().equals("SUBMITTED"))
            {
                verified_percentage_ll.setVisibility(View.GONE);
            }
            if(mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("CHECK_MEASURED")){
                valueChange_tv.setBackgroundColor(getResources().getColor(R.color.colorPrimary));
            }else if(mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")){
                valueChange_tv.setBackgroundColor(getResources().getColor(R.color.red));
            }else{
                colorCodeSignificance_ll.setVisibility(View.GONE);
            }


            if (i > 0) {
                boqMeasurements_tl.setVisibility(View.GONE);
                boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
            }

            boqItemNumber_tv.setOnClickListener(v -> {
                if (boqMeasurements_tl.getVisibility() == View.VISIBLE) {
                    boqMeasurements_tl.setVisibility(View.GONE);
                    boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                } else {
                    boqMeasurements_tl.setVisibility(View.VISIBLE);
                    boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                }
            });

            boqItemNumber_tv.setText(boqMeasurementEntity.getBoqItemNumber());
            boq_tv.setText(boqMeasurementEntity.getAliasName());
            if (boqMeasurementEntity.isNewBOQ()) {
                newBOQ_iv.setVisibility(View.VISIBLE);
            }
            boqDescription_tv.setText(boqMeasurementEntity.getBoqItemDescription());
            uom_tv.setText(boqMeasurementEntity.getUomName());
            checkmeasured_tv.setText(MessageFormat.format("{0}%", boqMeasurementEntity.getCheckedPercentage()));
            measuredQuantity_tv.setText(MessageFormat.format(" {0}", Utils.getQuantity(boqMeasurementEntity.getMeasuredQuantity())));
            deviationsDeduction_tv.setText(MessageFormat.format("-{0}", Utils.getQuantity(boqMeasurementEntity.getDeviationsDeduction())));
            finalQuantity_tv.setText(Utils.getQuantity(boqMeasurementEntity.getMeasuredQuantity()
                    + boqMeasurementEntity.getDeviationsAddition() - boqMeasurementEntity.getDeviationsDeduction()));

            HideDataUtils.hideHeaderFields(context,boqMeasurementEntity.getUomName(),count_header_tv,number_header_tv,diameterHeader_tv,coefficient_header_tv,lengthHeader_tv,
                    quantity_header_tv,descriptionHeaderTv,heightHeader_tv ,breadthHeader_tv);

            mbRecords_ll.addView(boqMeasurement, mbRecords_ll.getChildCount());
//            showMeasurementHeaders(boqMeasurementEntity.getUomName(), lengthHeader_tv, breadthHeader_tv, heightHeader_tv);

            for (MeasurementEntity measurementEntity : boqMeasurementEntity.getMeasurementsList()) {
                addMeasurementRow(measurementEntity, boqMeasurementEntity.getUomName(),
                        measurement_tl);
            }
        }

        if (index > 0) {
            previous_tv.setVisibility(View.VISIBLE);
        }

        if (!mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("SUBMITTED")) {
            next_tv.setVisibility(View.VISIBLE);
        }

        showImages();
    }




    @SuppressLint("UseCompatLoadingForDrawables")
    private void addMeasurementRow(MeasurementEntity entity, final String uomName, TableLayout measurement_tl) {
        try {
            LayoutInflater inflater = LayoutInflater.from(context);
            final View measurement = inflater.inflate(R.layout.measurements_table_item_kg_dclc_new, null);

            final CheckBox checkMeasered = measurement.findViewById(R.id.checkBoxMeasurement);
            if (entity.isCheckedForPercentage())
            {
                checkMeasered.setChecked(entity.isCheckedForPercentage());
            }
            checkMeasered.setVisibility(View.GONE);
            checkMeasered.setEnabled(false);

            final EditText length_et = measurement.findViewById(R.id.length_et);
            final EditText breadth_et = measurement.findViewById(R.id.breadth_et);
            final EditText height_et = measurement.findViewById(R.id.height_et);
            final EditText diameter_et = measurement.findViewById(R.id.diameter_et);
            final EditText coefficientEt = measurement.findViewById(R.id.coefficient_et);
            if (UomDAO.hasDiameter(context,uomName)) {
                coefficientEt.setEnabled(false);
            }
            final EditText number_et = measurement.findViewById(R.id.numbers_et);
            final EditText count_et = measurement.findViewById(R.id.count_et);
            final EditText quantity_et = measurement.findViewById(R.id.row_wise_quantity_et);
            final EditText description_et = measurement.findViewById(R.id.description_et);
            ImageView deleteMeasurement_iv = measurement.findViewById(R.id.delete_measurement_iv);
            ImageView addMeasurement_iv = measurement.findViewById(R.id.add_measurement_iv);
            ImageView addDeviation_iv = measurement.findViewById(R.id.add_deviation_iv);

            deleteMeasurement_iv.setVisibility(View.GONE);
            addMeasurement_iv.setVisibility(View.GONE);
            addDeviation_iv.setVisibility(View.GONE);


            try {

                if (entity.isDeviation()) {
                    length_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                    breadth_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                    coefficientEt.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                    count_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                    number_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                    diameter_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                    height_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                    quantity_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                    description_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));

                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (entity != null) {
                JSONObject colorCodeJson = null;
                if (!entity.isNewRecord()) {
                    colorCodeJson = new JSONObject(entity.getColorCoding());
                }
                if (coefficientEt != null) {
                    coefficientEt.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
                    coefficientEt.setText("" + entity.getCoefficient());
                }
                if (length_et != null) {
                    length_et.setText("" + entity.getLength());
                    length_et.setEnabled(false);

                    if (entity.isNewRecord()) {
                        length_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson.getBoolean("length")) {
                        if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                            length_et.setTextColor(getResources().getColor(R.color.red));
                        } else {
                            length_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }
                }

                if (diameter_et != null) {
                    diameter_et.setText("" + entity.getDiameter());
                    diameter_et.setEnabled(false);

                    //todo uncomment
                    if (entity.isNewRecord()) {
                        diameter_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson.getBoolean("diameter")) {
                        if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                            diameter_et.setTextColor(getResources().getColor(R.color.red));
                        } else {
                            diameter_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }
                }

                if (breadth_et != null) {
                    breadth_et.setText("" + entity.getWidth());
                    breadth_et.setEnabled(false);

                    if (entity.isNewRecord()) {
                        breadth_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson.getBoolean("width")) {
                        if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                            breadth_et.setTextColor(getResources().getColor(R.color.red));
                        } else {
                            breadth_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }
                }

                if (height_et != null) {
                    height_et.setText("" + entity.getHeight());
                    height_et.setEnabled(false);

                    if (entity.isNewRecord()) {
                        height_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson.getBoolean("height")) {
                        if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                            height_et.setTextColor(getResources().getColor(R.color.red));
                        } else {
                            height_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }
                }

                number_et.setText("" + entity.getNumbers());
                number_et.setEnabled(false);

                if (entity.isNewRecord()) {
                    number_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                } else if (colorCodeJson.getBoolean("numbers")) {
                    if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                        number_et.setTextColor(getResources().getColor(R.color.red));
                    } else {
                        number_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                    }
                }

                count_et.setText("" + entity.getCount());
                count_et.setEnabled(false);
                count_et.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        try {
                            count_et.clearFocus();
                        }catch (Exception e){
                            Log.e(Utils.EXCEPTION,e.toString());
                        }

                    }
                });
                count_et.clearFocus();

                if (entity.isNewRecord()) {
                    count_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                } else if (colorCodeJson.getBoolean("count")) {
                    if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                        count_et.setTextColor(getResources().getColor(R.color.red));
                    } else {
                        count_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                    }
                }

                quantity_et.setText("" + entity.getMeasurementsQuantity());

                if (entity.isNewRecord()) {
                    description_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    quantity_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                }

                try {
                    if (entity.getDescription() != null) {
                        JsonParser parser = new JsonParser();
                        JsonObject descriptionJson = parser.parse(entity.getDescription()).getAsJsonObject();

                    if (length_et != null&&descriptionJson.has(getString(R.string.json_length))) {
                        JsonObject lengthJson = descriptionJson.getAsJsonObject(getString(R.string.json_length));
                        length_et.setTag(R.string.non_editable, lengthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        length_et.setTag(R.string.editable, lengthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }else {
                        length_et.setTag(R.string.non_editable,"");
                        length_et.setTag(R.string.editable,"");
                    }

                    if (breadth_et != null&&descriptionJson.has(getString(R.string.json_breadth))) {
                        JsonObject breadthJson = descriptionJson.getAsJsonObject(getString(R.string.json_breadth));
                        breadth_et.setTag(R.string.non_editable, breadthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        breadth_et.setTag(R.string.editable, breadthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }else {
                        breadth_et.setTag(R.string.non_editable,"");
                        breadth_et.setTag(R.string.editable,"");
                    }

                    if (height_et != null&&descriptionJson.has(getString(R.string.json_height))) {
                        JsonObject heightJson = descriptionJson.getAsJsonObject(getString(R.string.json_height));
                        height_et.setTag(R.string.non_editable, heightJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        height_et.setTag(R.string.editable, heightJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }else {
                        height_et.setTag(R.string.non_editable,"");
                        height_et.setTag(R.string.editable,"");
                    }

                    //todo uncomment
                    /*if (diameter_et != null) {
                        JsonObject diameterJson = descriptionJson.getAsJsonObject(getString(R.string.json_diameter));
                        diameter_et.setTag(R.string.non_editable, diameterJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        diameter_et.setTag(R.string.editable, diameterJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }*/

                        JsonObject countJson = descriptionJson.getAsJsonObject(getString(R.string.json_count));
                        number_et.setTag(R.string.non_editable, countJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        number_et.setTag(R.string.editable, countJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

                        if (descriptionJson.has(getString(R.string.json_description))) {
                            JsonObject descJson = descriptionJson.getAsJsonObject(getString(R.string.json_description));
                            if (descJson.has(Utils.DESCRIPTION_CALCULATION) && descJson.has(Utils.DESCRIPTION_REMARKS)) {
                                description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                            } else {
                                description_et.setTag(R.string.non_editable,"");
                                description_et.setTag(R.string.editable,"");
                            }
                        }
                        description_et.setEnabled(false);
                        Utils.updateDescription(context, measurement, uomName);
                    }
                } catch (Exception e) {
                    Log.w(context.getString(R.string.exception), "" + e);

                }

                try {

                    if (entity.isDeviation()) {
                        length_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                        breadth_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                        diameter_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                        coefficientEt.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                        count_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                        number_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                        height_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                        quantity_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                        description_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));

                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
//                if (entity.getDeviationsEntities() != null && !entity.getDeviationsEntities().isEmpty()) {
//                    for (DeviationEntityNew deviationEntity : entity.getDeviationsEntities()) {
//                        addDeviationRow(deviationEntity, uomName,
//                                (TableLayout) measurement.findViewById(R.id.single_measurement_tl));
//                    }
//                }
            }

            HideDataUtils.hideInputFields(context,uomName,count_et,number_et,length_et,breadth_et,diameter_et,quantity_et,description_et,
                    height_et,coefficientEt);

//            description_et.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    Utils.showMbookMeasurementCommentDialog(context, (View) v.getParent(), uomName, false);
//                }
//            });


            measurement_tl.addView(measurement, measurement_tl.getChildCount());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
            e.printStackTrace();
        }
    }

    private void addDeviationRow(DeviationEntityNew entity, final String uomName, TableLayout deviation_tl) {
        try {
            LayoutInflater inflater = LayoutInflater.from(context);
            final View deviation = inflater.inflate(R.layout.deviations_table_item_diameter_kgs, null);
            final EditText length_et = deviation.findViewById(R.id.length_et);
            final EditText breadth_et = deviation.findViewById(R.id.breadth_et);
            final EditText diameter_et = deviation.findViewById(R.id.diameter_et);
            final EditText height_et = deviation.findViewById(R.id.height_et);
            final EditText number_et = deviation.findViewById(R.id.numbers_et);
            final EditText quantity_et = deviation.findViewById(R.id.row_wise_quantity_et);
            final EditText description_et = deviation.findViewById(R.id.description_et);
            ImageView deleteMeasurement_iv = deviation.findViewById(R.id.delete_measurement_iv);
            final EditText count_et = deviation.findViewById(R.id.count_et);
            final View view = deviation.findViewById(R.id.view);
            final EditText coefficientEt = deviation.findViewById(R.id.coefficient_et);
            if (UomDAO.hasDiameter(context,uomName)) {
                coefficientEt.setEnabled(false);
            }
            view.setVisibility(View.GONE);
            deleteMeasurement_iv.setVisibility(View.GONE);

            if (entity != null) {
                JSONObject colorCodeJson = null;
                if (!entity.isNewRecord()) {
                    colorCodeJson = new JSONObject(entity.getColorCoding());
                }

                if (coefficientEt != null) {
                    coefficientEt.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
                    coefficientEt.setText("" + entity.getCoefficient());
                }
                if (length_et != null) {
                    length_et.setText("" + entity.getLength());
                    length_et.setEnabled(false);

                    if (entity.isNewRecord()) {
                        length_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson.getBoolean("length")) {
                        if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                            length_et.setTextColor(getResources().getColor(R.color.red));
                        } else {
                            length_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }
                }

                if (breadth_et != null) {
                    breadth_et.setText("" + entity.getWidth());
                    breadth_et.setEnabled(false);

                    if (entity.isNewRecord()) {
                        breadth_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson.getBoolean("width")) {
                        if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                            breadth_et.setTextColor(getResources().getColor(R.color.red));
                        } else {
                            breadth_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }
                }

                if (height_et != null) {
                    height_et.setText("" + entity.getHeight());
                    height_et.setEnabled(false);

                    if (entity.isNewRecord()) {
                        height_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson.getBoolean("height")) {
                        if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                            height_et.setTextColor(getResources().getColor(R.color.red));
                        } else {
                            height_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }
                }

                if (diameter_et != null) {
                    diameter_et.setText("" + entity.getDiameter());
                    diameter_et.setEnabled(false);
                    //todo uncomment
                    if (entity.isNewRecord()) {
                        diameter_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson.getBoolean("diameter")) {
                        if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                            diameter_et.setTextColor(getResources().getColor(R.color.red));
                        } else {
                            diameter_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }
                }

                number_et.setText("" + entity.getNumbers());
                number_et.setEnabled(false);

                if (entity.isNewRecord()) {
                    number_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                } else if (colorCodeJson.getBoolean("numbers")) {
                    if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                        number_et.setTextColor(getResources().getColor(R.color.red));
                    } else {
                        number_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                    }
                }

                count_et.setText("" + entity.getCount());
                count_et.setEnabled(false);

                if (entity.isNewRecord()) {
                    count_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                } else if (colorCodeJson.getBoolean("count")) {
                    if (mbookRecordsViewEntity.getCurrentStatus().equalsIgnoreCase("TEST_CHECKED")) {
                        count_et.setTextColor(getResources().getColor(R.color.red));
                    } else {
                        count_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                    }
                }

                quantity_et.setText("( - )" + entity.getDeviationQuantity());

                if (entity.isNewRecord()) {
                    description_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    quantity_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                }

                if (entity.getDescription() != null) {
                    JsonParser parser = new JsonParser();
                    JsonObject descriptionJson = parser.parse(entity.getDescription()).getAsJsonObject();

                    if (length_et != null&&descriptionJson.has(getString(R.string.json_length))) {

                        JsonObject lengthJson = descriptionJson.getAsJsonObject(getString(R.string.json_length));
                        length_et.setTag(R.string.non_editable, lengthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        length_et.setTag(R.string.editable, lengthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }else {
                        length_et.setTag(R.string.non_editable,"");
                        length_et.setTag(R.string.editable,"");
                    }


                    //todo uncomment
                   /* if (diameter_et != null) {
                        JsonObject diameterJson = descriptionJson.getAsJsonObject(getString(R.string.json_diameter));
                        diameter_et.setTag(R.string.non_editable, diameterJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        diameter_et.setTag(R.string.editable, diameterJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }*/

                    if (breadth_et != null&&descriptionJson.has(getString(R.string.json_breadth))) {
                        JsonObject breadthJson = descriptionJson.getAsJsonObject(getString(R.string.json_breadth));
                        breadth_et.setTag(R.string.non_editable, breadthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        breadth_et.setTag(R.string.editable, breadthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }else {
                        breadth_et.setTag(R.string.non_editable,"");
                        breadth_et.setTag(R.string.editable,"");
                    }



                    if (height_et != null&&descriptionJson.has(getString(R.string.json_height))) {
                        JsonObject heightJson = descriptionJson.getAsJsonObject(getString(R.string.json_height));
                        height_et.setTag(R.string.non_editable, heightJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        height_et.setTag(R.string.editable, heightJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }else {
                        height_et.setTag(R.string.non_editable,"");
                        height_et.setTag(R.string.editable,"");
                    }


                    JsonObject countJson = descriptionJson.getAsJsonObject(getString(R.string.json_count));
                    number_et.setTag(R.string.non_editable, countJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                    number_et.setTag(R.string.editable, countJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

                    JsonObject descJson = descriptionJson.getAsJsonObject(getString(R.string.json_description));
                    description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                    description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

                    Utils.updateDescription(context, deviation, uomName);
                }
            }

//            description_et.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    Utils.showMbookMeasurementCommentDialog(context, (View) v.getParent(), uomName, false);
//                }
//            });
            HideDataUtils.hideInputFields(context,uomName,count_et,number_et,length_et,breadth_et,diameter_et,quantity_et,description_et,
                    height_et,coefficientEt);

            deviation_tl.addView(deviation, deviation_tl.getChildCount());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }

    private void showImages() {
        if (mbookRecordsViewEntity.getMbImagesList() != null && !mbookRecordsViewEntity.getMbImagesList().isEmpty()) {
            imageHeader_tv.setVisibility(View.VISIBLE);
            imageDivider.setVisibility(View.VISIBLE);
            images_ll.setVisibility(View.VISIBLE);
            for (int i = 0; i < mbookRecordsViewEntity.getMbImagesList().size(); i++) {
                ImageView imageView = new ImageView(context);
                imageView.setTag(i);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(100, ViewGroup.LayoutParams.MATCH_PARENT));
                Picasso.get().load(HttpHelper.IMAGE_URL + mbookRecordsViewEntity.getMbImagesList().get(i))
                        .placeholder(R.drawable.ic_loading).into(imageView);
                images_ll.addView(imageView, i);
                imageView.setOnClickListener(v -> showFullImage((Integer) v.getTag()));
            }
        } else {
            imageHeader_tv.setVisibility(View.GONE);
            imageDivider.setVisibility(View.GONE);
            images_ll.setVisibility(View.GONE);
        }
    }

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position) {
       /* Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) mbookRecordsViewEntity.getMbImagesList());
        FragmentTransaction ft = getActivity().getSupportFragmentManager()
                .beginTransaction();
        Fragment fragment = new FullViewFragment();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        ft.replace(R.id.container, fragment);
        ft.addToBackStack(null);
        ft.commit();*/
        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) mbookRecordsViewEntity.getMbImagesList());
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

    @Override
    public void onStop() {
        super.onStop();
        //Log.w("MBViewFrag", "inside onStop");
        isStopped = true;
    }

    @Override
    public void onResume() {
        super.onResume();
        //Log.w("MBViewFrag", "inside onResume");
        if (isStopped) {
            Bundle bundle = new Bundle();
            bundle.putString("mb_record_id", mbookRecordsViewEntity.getMbReferenceNumber());
            bundle.putString("work_order_id", mbookRecordsViewEntity.getWorkOrderId());
            bundle.putString("sender_id", mbookRecordsViewEntity.getSenderId());
            bundle.putLong("created_at", mbookRecordsViewEntity.getCreatedAt());
            bundle.putInt("index", index);

            Fragment fragment = new MBookRecordsViewFragmentNew();
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.commit();

            isStopped = false;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }
}
