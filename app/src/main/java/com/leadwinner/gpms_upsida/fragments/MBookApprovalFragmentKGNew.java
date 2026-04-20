package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneBOQDAO;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.InputFieldsEnableStatusEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.MeasurmentUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.MBookUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;
import com.leadwinner.gpms_upsida.utils.calculatorinputview.activities.ScientificCalNew;

import org.json.JSONObject;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class MBookApprovalFragmentKGNew extends Fragment implements View.OnClickListener,
        Toolbar.OnMenuItemClickListener,
        View.OnLongClickListener,
        AlertDailogForDraftMBookFragment.
                DraftConfirmSubmissionListener,
        CompoundButton.OnCheckedChangeListener {

    public TextView previous_tv;
    private View rootView;
    private TableLayout measurement_tl;
    private TextView boq_tv;
    private TextView boqDescription_tv;
    private TextView uom_tv;
    private TextView coefficient_header_tv;
    private TextView descriptionHeaderTv;
    private TextView diameter_header_tv;
    private TextView count_header_tv;
    private TextView number_header_tv;
    private TextView length_header_tv;
    private TextView breadth_header_tv;
    private TextView height_header_tv;
    private TextView quantity_header_tv;
    private TextView confirm_tv;
    private TextView checkmeasured_tv;
    private TextView measuredQuantity_tv;
    private TextView deviationsDeduction_tv;
    private TextView finalQuantity_tv;
    private ImageView newBOQ_iv;
    private MBookRecordingEntity mbookRecordingEntity;
    private int index;
    private String mbookRecordingId;
    private boolean isDrafts;
    private boolean isCurrentPersonAdding = false;
    private BOQMeasurementEntity boqMeasurementEntity;
    private List<ImageEntity> previousImagesList;
    private Context context;
    private EditText activeEdittext;
    private AlertDialog activeDialog;
    private Intent pendingCalcIntent;
    private String winCode, workName;
    private LinearLayout milestone_tr;
    private TextView milestone_tv;
    private ImageView milestoneInfo_iv;
    private CheckBox selectAllMeasurements;

    private boolean isHeightEtEnabled = false;
    private boolean isLengthEtEnabled = false;
    private boolean isBreadthEtEnabled = false;
    private boolean hasDiameter = false;
    private TextView executed_quantity_tv;
    private TextView approved_quantity_tv;
    private TextView boqNumberTv;


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.fragment_boq_measurements_approval_new, container, false);
            measurement_tl = (TableLayout) rootView.findViewById(R.id.measurement_tl);
            boq_tv = (TextView) rootView.findViewById(R.id.boq_tv);
            newBOQ_iv = (ImageView) rootView.findViewById(R.id.new_boq_iv);
            boqDescription_tv = (TextView) rootView.findViewById(R.id.boq_description_tv);
            uom_tv = (TextView) rootView.findViewById(R.id.uom_tv);

            breadth_header_tv = (TextView) rootView.findViewById(R.id.breadth_header_tv);
            height_header_tv = (TextView) rootView.findViewById(R.id.height_header_tv);
            diameter_header_tv = (TextView) rootView.findViewById(R.id.diameter_header_tv);
            count_header_tv = (TextView) rootView.findViewById(R.id.count_header_tv);
            number_header_tv = (TextView) rootView.findViewById(R.id.number_header_tv);
            length_header_tv = (TextView) rootView.findViewById(R.id.length_header_tv);
            quantity_header_tv = (TextView) rootView.findViewById(R.id.quantity_header_tv);
            descriptionHeaderTv = (TextView) rootView.findViewById(R.id.descriptionHeaderTv);
            coefficient_header_tv = (TextView) rootView.findViewById(R.id.coefficient_header_tv);
            diameter_header_tv.setVisibility(View.VISIBLE);
            executed_quantity_tv = rootView.findViewById(R.id.executed_quantity_tv);
            approved_quantity_tv = rootView.findViewById(R.id.approved_quantity_tv);
            boqNumberTv = rootView.findViewById(R.id.boqNumber_tv);
            measuredQuantity_tv = (TextView) rootView.findViewById(R.id.measured_quantity_tv);
            checkmeasured_tv = (TextView) rootView.findViewById(R.id.checkmeasured_tv);
            deviationsDeduction_tv = (TextView) rootView.findViewById(R.id.deviations_deduction_tv);
            finalQuantity_tv = (TextView) rootView.findViewById(R.id.final_quantity_tv);
            confirm_tv = (TextView) rootView.findViewById(R.id.confirm_tv);
            previous_tv = (TextView) rootView.findViewById(R.id.previous_tv);
            TextView next_tv = (TextView) rootView.findViewById(R.id.next_tv);
            TextView previousMeasurements_tv = (TextView) rootView.findViewById(R.id.previous_measurements_tv);
            ImageView addMeasurement_iv = (ImageView) rootView.findViewById(R.id.add_measurement_bottom_iv);
            milestone_tv = (TextView) rootView.findViewById(R.id.milestone_tv);
            milestone_tr = (LinearLayout) rootView.findViewById(R.id.milestone_tr);
            milestoneInfo_iv = (ImageView) rootView.findViewById(R.id.milestone_info_iv);
            selectAllMeasurements = (CheckBox) rootView.findViewById(R.id.selectAllMeasurements);
            selectAllMeasurements.setOnCheckedChangeListener(this);
            context = getActivity();
            mbookRecordingId = requireArguments().getString("mbook_recording_id", null);
            isDrafts = requireArguments().getBoolean("is_drafts", false);
            index = requireArguments().getInt("index", 0);
            winCode = requireArguments().getString("win_code", null);
            workName = requireArguments().getString("work_name", null);
            ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.mbook_info));
            if (index == 0) {
                previous_tv.setVisibility(View.INVISIBLE);
            } else {
                previous_tv.setVisibility(View.VISIBLE);
            }
            addMeasurement_iv.setOnClickListener(this);
            confirm_tv.setOnClickListener(this);
            previous_tv.setOnClickListener(this);
            next_tv.setOnClickListener(this);
            previousMeasurements_tv.setOnClickListener(this);
            setHasOptionsMenu(true);
            populateData();
        }
        return rootView;
    }

    public void getHeaderCount(Context context, String UOM) {
        InputFieldsEnableStatusEntity inputFieldsEnableStatusEntity = HideDataUtils.getHeaderCount(context, UOM);
        isLengthEtEnabled = inputFieldsEnableStatusEntity.isLengthEtEnabled();
        isBreadthEtEnabled = inputFieldsEnableStatusEntity.isBreadthEtEnabled();
        isHeightEtEnabled = inputFieldsEnableStatusEntity.isHeightEtEnabled();
        hasDiameter = inputFieldsEnableStatusEntity.isHasDiameter();

    }


    private void populateData() {
        if (index == 0 && requireArguments().getSerializable("mbook_recording") == null) {
            mbookRecordingEntity = ((MainActivity) requireActivity()).getmBookRecordingEntity();
        } else {
            mbookRecordingEntity = (MBookRecordingEntity) requireArguments().getSerializable("mbook_recording");
        }

        previousImagesList = mbookRecordingEntity.getmBookRecordingPreviousImages();
        if (mbookRecordingEntity.getmBookRecordingPreviousImages() == null) {
            mbookRecordingEntity.setmBookRecordingPreviousImages(previousImagesList);
        }

        boqMeasurementEntity = ((MainActivity) requireActivity()).getBOQMeasurementAtIndex(index);
        boolean performConfirmClick = false;
        if (boqMeasurementEntity.getIsMeasured() == DBUtils.IS_MEASURED) {
            performConfirmClick = true;
        } else {
            boqMeasurementEntity = mbookRecordingEntity.getBoqMeasurementsList().get(index);
        }
        boqMeasurementEntity.setExecutedQuantity((float) Utils.getQuantity2(BOQDAO.getTempExecutedQuantity(context, boqMeasurementEntity.getBoqItemNumber()).getExecutedQuantity()));
        boqMeasurementEntity.setApprovedQuantity((float) Utils.getQuantity2(BOQDAO.getTempExecutedQuantity(context, boqMeasurementEntity.getBoqItemNumber()).getApprovedQuantity()));
        executed_quantity_tv.setText(Utils.getQuantity(boqMeasurementEntity.getExecutedQuantity()));
        approved_quantity_tv.setText(Utils.getQuantity(boqMeasurementEntity.getApprovedQuantity()));
        boq_tv.setText(boqMeasurementEntity.getAliasName());
        if (boqMeasurementEntity.isNewBOQ()) {
            newBOQ_iv.setVisibility(View.VISIBLE);
        }
        boqNumberTv.setText(boqMeasurementEntity.getBoqItemNumber());
        boqDescription_tv.setText(boqMeasurementEntity.getBoqItemDescription());
        uom_tv.setText(boqMeasurementEntity.getUomName());
        String milestoneName = "";
        if (boqMeasurementEntity.getMilestoneNumber() != null &&
                !boqMeasurementEntity.getMilestoneNumber().isEmpty()) {
            milestone_tr.setVisibility(View.VISIBLE);
            milestoneName = MilestoneBOQDAO.loadMilestoneName(context, boqMeasurementEntity.getMilestoneNumber());
            milestone_tv.setText(MessageFormat.format("{0}\n{1}", milestoneName, boqMeasurementEntity.getMilestoneNumber()));
        }
        final String finalMilestoneName = milestoneName;
        milestoneInfo_iv.setOnClickListener(v -> {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            Bundle bundle = new Bundle();
            bundle.putString("milestone_number", boqMeasurementEntity.getMilestoneNumber());
            bundle.putString("milestone_name", finalMilestoneName);
            DialogFragment historyListFragment = MilestoneViewPopup.newInstance();
            historyListFragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction1 = manager.beginTransaction();
            historyListFragment.setCancelable(true);
            historyListFragment.show(fragmentTransaction1, "Dialog");
        });
        this.boqMeasurementEntity.setBoqId(boqMeasurementEntity.getBoqId());
        this.boqMeasurementEntity.setUomId(boqMeasurementEntity.getUomId());
        this.boqMeasurementEntity.setAliasName(boqMeasurementEntity.getAliasName());
        this.boqMeasurementEntity.setBoqItemNumber(boqMeasurementEntity.getBoqItemNumber());

        if (hasDiameter) {
            breadth_header_tv.setText(context.getString(R.string.coefficient));

        } else {
            breadth_header_tv.setText(context.getString(R.string.breadth_width));
        }
        getHeaderCount(context, boqMeasurementEntity.getUomName());

        HideDataUtils.hideHeaderFields(context, boqMeasurementEntity.getUomName(), count_header_tv, number_header_tv, diameter_header_tv, coefficient_header_tv, length_header_tv,
                quantity_header_tv, descriptionHeaderTv, height_header_tv, breadth_header_tv);
        setAllMeasurements();
        if (performConfirmClick) {
            confirm_tv.performClick();
        }

//        Utils.showPreviousDeviationsButton(context, isDrafts, mbookRecordingId, boqMeasurementEntity.getBoqId(), recorded_deviations_tr);
    }


    @SuppressLint("UseCompatLoadingForDrawables")
    private void setAllMeasurements() {
        try {
            List<MeasurementEntity> measurementsList = mbookRecordingEntity
                    .getBoqMeasurementsList().get(index).getMeasurementsList();
            if (measurementsList != null && !measurementsList.isEmpty()) {
                int noOfMeasurements = measurementsList.size();

                for (int i = 1; i <= noOfMeasurements; i++) {
                    addMeasurementRow(measurement_tl.getChildCount());
                    View view = measurement_tl.getChildAt(i);
                    MeasurementEntity measurementEntity = measurementsList.get(i - 1);
                    view.setTag(R.string.tag_ref_no, measurementEntity.getColorCodingReferenceNumber());
                    view.setTag(R.string.tag_color_code, measurementEntity.getColorCoding());
                    view.setTag(R.string.tag_is_new_record, measurementEntity.isNewRecord());
                    JSONObject colorCodeJson = null;
                    if (!measurementEntity.isNewRecord() && measurementEntity.getColorCoding() != null) {
                        colorCodeJson = new JSONObject(measurementEntity.getColorCoding());
                    }

                    CheckBox checkBoxPerCal = (CheckBox) view.findViewById(R.id.checkBoxMeasurement);
                    checkBoxPerCal.setVisibility(View.VISIBLE);
                    EditText length_et = (EditText) view.findViewById(R.id.length_et);
                    EditText breadth_et = (EditText) view.findViewById(R.id.breadth_et);
                    EditText diameter_et = (EditText) view.findViewById(R.id.diameter_et);
                    EditText count_et = (EditText) view.findViewById(R.id.count_et);
                    EditText numbers_et = (EditText) view.findViewById(R.id.numbers_et);
                    EditText description_et = (EditText) view.findViewById(R.id.description_et);
                    EditText coefficient_et = view.findViewById(R.id.coefficient_et);
                    EditText height_et = view.findViewById(R.id.height_et);


                    EditText quantity_et = (EditText) view.findViewById(R.id.row_wise_quantity_et);
                    ImageView comment_iv = (ImageView) view.findViewById(R.id.comment_iv);
                    if (isDrafts) {
                        comment_iv.setVisibility(View.VISIBLE);
                        if (measurementEntity.isHasComments()) {
                            comment_iv.setBackgroundResource(R.drawable.ic_comment_enable);
                        } else if (!measurementEntity.isHasComments()) {
                            comment_iv.setBackgroundResource(R.drawable.ic_comment_disable);
                        }
                        checkBoxPerCal.setChecked(measurementEntity.isCheckedForPercentage());


                    } else {
                        comment_iv.setVisibility(View.GONE);
                    }
                    try {

                        if (measurementEntity.isDeviation()) {
                            length_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                            breadth_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                            coefficient_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                            count_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                            numbers_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                            diameter_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                            height_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                            quantity_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
                            description_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    checkBoxPerCal.setChecked(measurementEntity.isCheckedForPercentage());
                    diameter_et.setText(MessageFormat.format("{0}", measurementEntity.getDiameter()));
                    coefficient_et.setText(MessageFormat.format("{0}", measurementEntity.getCoefficient()));
                    height_et.setText(MessageFormat.format("{0}", measurementEntity.getHeight()));
                    length_et.setText(MessageFormat.format("{0}", measurementEntity.getLength()));
                    breadth_et.setText(MessageFormat.format("{0}", measurementEntity.getWidth()));
                    numbers_et.setText(MessageFormat.format("{0}", measurementEntity.getNumbers()));
                    count_et.setText(MessageFormat.format("{0}", measurementEntity.getCount()));
                    quantity_et.setText(MessageFormat.format("{0}", measurementEntity.getMeasurementsQuantity()));
                    view.setTag(R.string.id, measurementEntity.getMeasurementId());
                    view.setTag(R.string.comment_status, measurementEntity.isHasComments());

                    if (measurementEntity.isNewRecord()) {
                        length_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                        count_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                        breadth_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                        numbers_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                        description_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                        quantity_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                        diameter_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                        coefficient_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                        height_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (measurementEntity.getColorCoding() != null) {
                        assert colorCodeJson != null;
                        if (colorCodeJson.getBoolean("length")) {
                            length_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }

                        if (colorCodeJson.getBoolean("count")) {
                            count_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }

                        if (colorCodeJson.getBoolean("width")) {
                            breadth_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }

                        if (colorCodeJson.getBoolean("numbers")) {
                            numbers_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                        if (colorCodeJson.has("height") && colorCodeJson.getBoolean("height")) {
                            height_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }


                        //todo enable
                        if (colorCodeJson.getBoolean("diameter")) {
                            diameter_et.setTextColor(getResources().getColor(R.color.colorPrimary));
                        }
                    }

                    try {
                        if (measurementEntity.getDescription() != null) {
                            if (measurementEntity.getDescription().contains("{")) {
                                JsonParser parser = new JsonParser();
                                JsonObject descriptionJson = parser.parse(measurementEntity.getDescription()).getAsJsonObject();
                                JsonObject descJson = descriptionJson.getAsJsonObject(getString(R.string.json_description));
                                if (descJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
                                    description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                } else {
                                    description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                                }
                                if (descJson.get(Utils.DESCRIPTION_REMARKS) != null) {
                                    description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                                    description_et.setText(descJson.get(Utils.DESCRIPTION_REMARKS).getAsString());
                                } else {
                                    description_et.setTag(R.string.editable, "");
                                }
                            } else {
                                if (measurementEntity.getDescription() != null && measurementEntity.getDescription().isEmpty()) {
                                    description_et.setTag(R.string.editable, measurementEntity.getDescription().replace("\"", ""));
                                    description_et.setText(measurementEntity.getDescription());
                                } else {
                                    description_et.setTag(R.string.editable, "");

                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        description_et.setText(measurementEntity.getDescription());

                    }
                }
                if (isDrafts) {
                    getAllMeasurements();
                    calculateQuantities();
                }
            } else {
                addMeasurementRow(measurement_tl.getChildCount());
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.add_measurement_bottom_iv:
                isCurrentPersonAdding = true;
                addMeasurementRow(measurement_tl.getChildCount());
                break;
            case R.id.confirm_tv:
                selectAllMeasurements.setEnabled(false);
                if (getAllMeasurements() && calculateQuantities()) {
                    ((MainActivity) requireActivity()).setAllMeasurement(boqMeasurementEntity, index);
                }
                break;
            case R.id.next_tv:
                Bundle bundle = new Bundle();
                bundle.putSerializable("mbook_recording", mbookRecordingEntity);
                bundle.putInt("index", ++index);
                bundle.putBoolean("is_drafts", isDrafts);
                bundle.putString("win_code", winCode);
                bundle.putString("work_name", workName);
                Fragment fragment;
                if (index < mbookRecordingEntity.getBoqMeasurementsList().size()) {
                    fragment = new MBookApprovalFragmentKGNew();
                } else {
                    fragment = new MBookApprovalFragmentLastPage();
                }

                bundle.putString("mbook_recording_id", mbookRecordingId);
                fragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
                fragmentTransaction.replace(R.id.container, fragment);
                fragmentTransaction.commit();
                break;

            case R.id.previous_tv:
                Bundle previousBundle = new Bundle();
                previousBundle.putSerializable("mbook_recording", mbookRecordingEntity);
                previousBundle.putBoolean("is_drafts", isDrafts);
                previousBundle.putString("win_code", winCode);
                previousBundle.putString("work_name", workName);
                Fragment previousFragment;
                FragmentTransaction previousFragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();

                if (index > 0) {
                    previousBundle.putInt("index", --index);
                    previousBundle.putString("mbook_recording_id", mbookRecordingId);
                    previousFragment = new MBookApprovalFragmentKGNew();
                    previousFragment.setArguments(previousBundle);
                    previousFragmentTransaction.replace(R.id.container, previousFragment, previousFragment.getClass().getName());
                    previousFragmentTransaction.commit();
                } else {
                    ((MainActivity) requireActivity()).showAlert(true);
                }
                break;
            case R.id.remark_ll:
                addRemark();
                activeDialog.dismiss();
                break;
            case R.id.calc_ll:
                showCalculator();
                activeDialog.dismiss();
                break;
            case R.id.copy_ll:
                Utils.copyToClipBoard(context, activeEdittext.getText().toString());
                activeDialog.dismiss();
                break;
            case R.id.paste_ll:
                String data = Utils.getTextFromClipBoard(context);
                activeEdittext.setText(data);
                activeDialog.dismiss();
                break;
        }
    }


    /**
     * This method will add measurement row and set listeners for calculator
     */
    private void addMeasurementRow(final int position) {
        final View measurement = MeasurmentUtils.addMeasurementRow(measurement_tl, context,
                R.layout.measurements_table_item_kg_dclc_new, position, boqMeasurementEntity.getUomName());
        final CheckBox checkBoxPerCal = (CheckBox) measurement.findViewById(R.id.checkBoxMeasurement);
        checkBoxPerCal.setVisibility(View.VISIBLE);
        final EditText length_et = (EditText) measurement.findViewById(R.id.length_et);
        final EditText breadth_et = (EditText) measurement.findViewById(R.id.breadth_et);
        final EditText count_et = (EditText) measurement.findViewById(R.id.count_et);
        final EditText coefficient_et = (EditText) measurement.findViewById(R.id.coefficient_et);
        final EditText height_et = (EditText) measurement.findViewById(R.id.height_et);
        final EditText diameter_et = (EditText) measurement.findViewById(R.id.diameter_et);
        final EditText number_et = (EditText) measurement.findViewById(R.id.numbers_et);
        final EditText quantity_et = (EditText) measurement.findViewById(R.id.row_wise_quantity_et);
        final EditText description_et = (EditText) measurement.findViewById(R.id.description_et);
        ImageView addMeasurement_iv = (ImageView) measurement.findViewById(R.id.add_measurement_iv);
        ImageView comment_iv = (ImageView) measurement.findViewById(R.id.comment_iv);
        comment_iv.setOnClickListener(v -> {
            FragmentTransaction transaction = requireActivity()
                    .getSupportFragmentManager().beginTransaction();
            CommentDialogFragment dialog = CommentDialogFragment.newInstance(
                    boqMeasurementEntity.getMeasurementsList().get(position - 1).getMeasurementId(), "", true);
            dialog.show(transaction, "dialog");
        });
        coefficient_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
        length_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
        height_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
        breadth_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
        number_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
        diameter_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
        count_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));


        length_et.setTag(R.string.editable, "");
        length_et.setTag(R.string.non_editable, "");


        count_et.setTag(R.string.editable, "");
        count_et.setTag(R.string.non_editable, "");

        diameter_et.setTag(R.string.editable, "");
        diameter_et.setTag(R.string.non_editable, "");

        breadth_et.setTag(R.string.editable, "");
        breadth_et.setTag(R.string.non_editable, "");

        number_et.setTag(R.string.editable, "");
        number_et.setTag(R.string.non_editable, "");

        height_et.setTag(R.string.editable, "");
        height_et.setTag(R.string.non_editable, "");

        description_et.setTag(R.string.editable, "");
        description_et.setTag(R.string.non_editable, "");

        count_et.setOnLongClickListener(this);
        height_et.setOnLongClickListener(this);
        length_et.setOnLongClickListener(this);
        breadth_et.setOnLongClickListener(this);
        number_et.setOnLongClickListener(this);
        height_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
                if (pendingCalcIntent == null) {
                    height_et.setTag(R.string.non_editable, "");
                }
                if (s != null && !s.toString().isEmpty())
                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                if (!Objects.requireNonNull(s).toString().isEmpty()) height_et.setError(null);
            }
        });
        length_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
                if (pendingCalcIntent == null) {
                    length_et.setTag(R.string.non_editable, "");
                }
                if (s != null && !s.toString().isEmpty())
                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                if (!Objects.requireNonNull(s).toString().isEmpty()) length_et.setError(null);

            }
        });
        breadth_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
                if (pendingCalcIntent == null) {
                    breadth_et.setTag(R.string.non_editable, "");
                }
                if (s != null && !s.toString().isEmpty())
                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                if (!Objects.requireNonNull(s).toString().isEmpty()) breadth_et.setError(null);
            }
        });

        number_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
                if (pendingCalcIntent == null) {
                    number_et.setTag(R.string.non_editable, "");
                }
                if (s != null && !s.toString().isEmpty())
                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                if (!Objects.requireNonNull(s).toString().isEmpty()) number_et.setError(null);
            }
        });

        count_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
                if (pendingCalcIntent == null) {
                    count_et.setTag(R.string.non_editable, "");
                }
                if (s != null && !s.toString().isEmpty())
                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                if (!Objects.requireNonNull(s).toString().isEmpty()) count_et.setError(null);
            }
        });

        diameter_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

                if (Validation.isValidQuantity(diameter_et.getText().toString())) {
                    float coeficient1 = Utils.calculatingCoeficient(diameter_et);
                    coefficient_et.setText(MessageFormat.format("{0}", coeficient1));
                }
                quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
                if (pendingCalcIntent == null) {
                    diameter_et.setTag(R.string.non_editable, "");
                }
                if (s != null && !s.toString().isEmpty())
                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                if (!Objects.requireNonNull(s).toString().isEmpty()) diameter_et.setError(null);

            }
        });
        coefficient_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {

                try {
                    quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));

                    if (pendingCalcIntent == null) {
                        diameter_et.setTag(R.string.non_editable, "");
                    }
                    if (s != null && !s.toString().isEmpty())
                        Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                    if (!Objects.requireNonNull(s).toString().isEmpty()) diameter_et.setError(null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });


        addMeasurement_iv.setOnClickListener(v -> {
            String tag = v.getTag().toString();
            int measurementChildCount = measurement_tl.getChildCount();

            for (int i = 1; i < measurementChildCount; i++) {
                if (tag.equals(measurement_tl.getChildAt(i).getTag().toString())) {
                    isCurrentPersonAdding = true;
                    addMeasurementRow(i + 1);
                }
            }
        });
        HideDataUtils.hideInputFields(context, boqMeasurementEntity.getUomName(), count_et, number_et, length_et, breadth_et, diameter_et, quantity_et, description_et,
                height_et, coefficient_et);
    }
    /**
     * This method will add deduction row and set listeners for calculator
     */
    private boolean getAllMeasurements() {
        List<MeasurementEntity> measurementsList = new ArrayList<>();
        try {

            int noOfMeasurements = measurement_tl.getChildCount();
            for (int i = 1; i < noOfMeasurements; i++) {
                View view = measurement_tl.getChildAt(i);
                if (view != null) {
                    EditText length_et = (EditText) view.findViewById(R.id.length_et);
                    EditText breadth_et = (EditText) view.findViewById(R.id.breadth_et);
                    EditText heightEt = (EditText) view.findViewById(R.id.height_et);
                    EditText numbers_et = (EditText) view.findViewById(R.id.numbers_et);
                    EditText diameter_et = (EditText) view.findViewById(R.id.diameter_et);
                    EditText count_et = (EditText) view.findViewById(R.id.count_et);
                    EditText quantity_et = (EditText) view.findViewById(R.id.row_wise_quantity_et);
                    EditText description_et = (EditText) view.findViewById(R.id.description_et);
                    EditText coefficient_et = (EditText) view.findViewById(R.id.coefficient_et);
                    MeasurementEntity measurementEntity = new MeasurementEntity();
                    measurementEntity.setColorCodingReferenceNumber((String) view.getTag(R.string.tag_ref_no));
                    measurementEntity.setColorCoding((String) view.getTag(R.string.tag_color_code));
                    if (view.getTag(R.string.tag_is_new_record) != null) {
                        measurementEntity.setIsNewRecord((boolean) view.getTag(R.string.tag_is_new_record));
                    }
                    String aaa = String.valueOf(view.getTag(R.string.id));

                    if (aaa.equals("null")) {
                        measurementEntity.setMeasurementId(UUID.randomUUID().toString());
                    } else {
                        measurementEntity.setMeasurementId(aaa);
                        measurementEntity.setId(aaa);
                        if (isDrafts) {
                            boolean isHascomment = (boolean) view.getTag(R.string.comment_status);
                            measurementEntity.setHasComments(isHascomment);
                        }
                    }
                    String coefficient = coefficient_et.getText().toString();
                    String height = heightEt.getText().toString();
                    String length = length_et.getText().toString();
                    String breadth = breadth_et.getText().toString();
                    String numbers = numbers_et.getText().toString();
                    String count = count_et.getText().toString();
                    String quantity = quantity_et.getText().toString();
                    String diameter = diameter_et.getText().toString();

                    JsonObject description = new JsonObject();

                    JsonObject heightJson = new JsonObject();
                    heightJson.addProperty(Utils.DESCRIPTION_CALCULATION, heightEt.getTag(R.string.non_editable).toString());
                    heightJson.addProperty(Utils.DESCRIPTION_REMARKS, heightEt.getTag(R.string.editable).toString());
                    description.add(getString(R.string.json_height), heightJson);

                    JsonObject lengthJson = new JsonObject();
                    lengthJson.addProperty(Utils.DESCRIPTION_CALCULATION, length_et.getTag(R.string.non_editable).toString());
                    lengthJson.addProperty(Utils.DESCRIPTION_REMARKS, length_et.getTag(R.string.editable).toString());
                    description.add(getString(R.string.json_length), lengthJson);

                    JsonObject breadthJson = new JsonObject();
                    breadthJson.addProperty(Utils.DESCRIPTION_CALCULATION, breadth_et.getTag(R.string.non_editable).toString());
                    breadthJson.addProperty(Utils.DESCRIPTION_REMARKS, breadth_et.getTag(R.string.editable).toString());
                    description.add(getString(R.string.json_breadth), breadthJson);

                    JsonObject numbersJson = new JsonObject();
                    numbersJson.addProperty(Utils.DESCRIPTION_CALCULATION, numbers_et.getTag(R.string.non_editable).toString());
                    numbersJson.addProperty(Utils.DESCRIPTION_REMARKS, numbers_et.getTag(R.string.editable).toString());
                    description.add(getString(R.string.json_number), numbersJson);

                    JsonObject countJson = new JsonObject();
                    countJson.addProperty(Utils.DESCRIPTION_CALCULATION, count_et.getTag(R.string.non_editable).toString());
                    countJson.addProperty(Utils.DESCRIPTION_REMARKS, count_et.getTag(R.string.editable).toString());
                    description.add(getString(R.string.json_count), countJson);

                    JsonObject descriptionJson = new JsonObject();
                    descriptionJson.addProperty(Utils.DESCRIPTION_CALCULATION, description_et.getTag(R.string.non_editable).toString());
                    descriptionJson.addProperty(Utils.DESCRIPTION_REMARKS, description_et.getText().toString());
                    description.add(getString(R.string.json_description), descriptionJson);
                    if (isHeightEtEnabled) {
                        if (height.isEmpty() || count.equals("-") || !Validation.isValidQuantity(height) || Float.parseFloat(height) == 0.0) {
                            heightEt.setError(getString(R.string.height_req));
                            return false;
                        }
                    }
                    if (hasDiameter) {
                        if (diameter.isEmpty() || diameter.equals("-") || !Validation.isValidQuantity(diameter) || Float.parseFloat(diameter) == 0.0) {
                            diameter_et.setError(getString(R.string.diameter_req));
                            return false;
                        }
                        if (coefficient.isEmpty() || coefficient.equals("-") || !Validation.isValidQuantity(coefficient) || Float.parseFloat(coefficient) == 0.0) {
                            coefficient_et.setError(getString(R.string.coefficient_req));
                            return false;
                        }
                    }
                    if (isLengthEtEnabled) {
                        if (length.isEmpty() || length.equals("-") || !Validation.isValidQuantity(length) || Float.parseFloat(length) == 0.0) {
                            length_et.setError(getString(R.string.length_req));
                            return false;
                        }
                    }

                    if (isBreadthEtEnabled) {
                        if (breadth.isEmpty() || breadth.equals("-") || !Validation.isValidQuantity(breadth) || Float.parseFloat(breadth) == 0.0) {
                            breadth_et.setError(getString(R.string.breadth_req));
                            return false;
                        }
                    }

                    if (numbers.isEmpty() || numbers.equals("-") || !Validation.isValidQuantity(numbers) || Float.parseFloat(numbers) == 0.0) {
                        numbers_et.setError(getString(R.string.number_req));
                        return false;
                    }

                    if (count.isEmpty() || count.equals("-") || !Validation.isValidQuantity(count) || Float.parseFloat(count) == 0.0) {
                        count_et.setError(getString(R.string.count_req));
                        return false;
                    }
                    if (hasDiameter) {
                        if (Validation.isValidQuantity(diameter)) {
                            measurementEntity.setDiameter(Float.parseFloat(diameter));
                        } else {
                            diameter_et.setError(getString(R.string.diameter_req));
                            return false;
                        }
                        if (Validation.isValidQuantity(coefficient)) {
                            measurementEntity.setCoefficient(Float.parseFloat(coefficient));
                        } else {
                            coefficient_et.setError(getString(R.string.diameter_req));
                            return false;
                        }
                    }

                    if (isLengthEtEnabled) {
                        if (Validation.isValidQuantity(length)) {
                            measurementEntity.setLength(Float.parseFloat(length));
                        } else {
                            length_et.setError(getString(R.string.length_req));
                            return false;
                        }
                    }
                    if (isHeightEtEnabled) {
                        if (Validation.isValidQuantity(length)) {
                            measurementEntity.setHeight(Float.parseFloat(height));
                        } else {
                            length_et.setError(getString(R.string.height_req));
                            return false;
                        }
                    }

                    if (Validation.isValidQuantity(breadth)) {
                        measurementEntity.setWidth(Float.parseFloat(breadth));
                    } else {
                        breadth_et.setText("1");
                        measurementEntity.setWidth(1);
                    }

                    if (Validation.isValidQuantity(numbers)) {
                        measurementEntity.setNumbers(Float.parseFloat(numbers));
                    } else {
                        numbers_et.setText("1");
                        measurementEntity.setNumbers(1);
                    }

                    if (Validation.isValidQuantity(count)) {
                        measurementEntity.setCount(Float.parseFloat(count));
                    } else {
                        count_et.setText("1");
                        measurementEntity.setCount(1);
                    }

                    try {
                        if (!lengthJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
                                !lengthJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
                            measurementEntity.setLexpression(lengthJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
                        } else {
                            measurementEntity.setLexpression(String.valueOf(measurementEntity.getLength()));
                        }
                        if (!breadthJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
                                !breadthJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
                            measurementEntity.setWexpression(breadthJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
                        } else {
                            measurementEntity.setWexpression(String.valueOf(measurementEntity.getWidth()));
                        }

                        if (!numbersJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
                                !numbersJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
                            measurementEntity.setNexpression(numbersJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
                        } else {
                            measurementEntity.setNexpression(String.valueOf(measurementEntity.getNumbers()));
                        }
                        if (countJson.get(Utils.DESCRIPTION_CALCULATION) != null && !countJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
                                !countJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
                            measurementEntity.setCexpression(countJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
                        } else {
                            measurementEntity.setCexpression(String.valueOf(measurementEntity.getCount()));
                        }
                        if (heightJson.get(Utils.DESCRIPTION_CALCULATION) != null && !heightJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
                                !heightJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
                            measurementEntity.setHexpression(heightJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
                        } else {
                            measurementEntity.setHexpression(String.valueOf(measurementEntity.getHeight()));
                        }

                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }

                    if (!LocationAlertUtils.isLocationEnabled(context)) {
                        ((MainActivity) requireActivity()).showGPSAlert();
                        return false;
                    }

                    JsonObject desc = description;
                    JsonParser parser = new JsonParser();
                    Log.w("pie", "des1 " + description.toString());
                    if (description.toString().contains("π")) {
                        String des = description.toString().replace("π", "&pi;");
                        desc = parser.parse(des).getAsJsonObject();

                    }
                    measurementEntity.setDescription(desc.toString());
                    measurementEntity.setMeasurementsQuantity(Float.parseFloat(quantity));
                    measurementEntity.setMeasurementsOrder(i);
                    measurementEntity.setCreatedAt(new Date().getTime());
                    Location location = ((MainActivity) requireActivity()).getLastLocation();
                    if (location != null) {
                        measurementEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                    }
                    CheckBox checkBoxMeasurement = (CheckBox) view.findViewById(R.id.checkBoxMeasurement);
                    measurementEntity.setCheckedForPercentage(checkBoxMeasurement.isChecked());
                    checkBoxMeasurement.setEnabled(false);
                    measurementsList.add(measurementEntity);
                }
            }
            boqMeasurementEntity.setMeasurementsList(measurementsList);
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return true;
    }

    private boolean calculateQuantities() {
        double quantity = 0;
        double checkedPercentage = 0;
        double deviationsDeduction = 0;
        double finalQuantity;
        double tempFinalQuantity;
        double totQ = 0;
        double positiveMeasurementsquantity = 0;
        double negativeMeasurementsquantity = 0;

        for (MeasurementEntity measurementEntity : boqMeasurementEntity.getMeasurementsList()) {
            if (hasDiameter) {
                quantity = quantity + ((measurementEntity.getLength() != 0 ? measurementEntity.getLength() : 1) * (measurementEntity.getCoefficient() != 0 ? measurementEntity.getCoefficient() : 1) * (measurementEntity.getWidth() != 0 ? measurementEntity.getWidth() : 1) *
                        (measurementEntity.getHeight() != 0 ? measurementEntity.getHeight() : 1) * (measurementEntity.getNumbers() != 0 ? measurementEntity.getNumbers() : 1) * (measurementEntity.getCount() != 0 ? measurementEntity.getCount() : 1));

                tempFinalQuantity = ((measurementEntity.getLength() != 0 ? measurementEntity.getLength() : 1) * (measurementEntity.getCoefficient() != 0 ? measurementEntity.getCoefficient() : 1) * (measurementEntity.getWidth() != 0 ? measurementEntity.getWidth() : 1) *
                        (measurementEntity.getHeight() != 0 ? measurementEntity.getHeight() : 1) * (measurementEntity.getNumbers() != 0 ? measurementEntity.getNumbers() : 1) * (measurementEntity.getCount() != 0 ? measurementEntity.getCount() : 1));
            } else {
                quantity = quantity + ((measurementEntity.getLength() != 0 ? measurementEntity.getLength() : 1) * (measurementEntity.getWidth() != 0 ? measurementEntity.getWidth() : 1) *
                        (measurementEntity.getHeight() != 0 ? measurementEntity.getHeight() : 1) * (measurementEntity.getNumbers() != 0 ? measurementEntity.getNumbers() : 1) * (measurementEntity.getCount() != 0 ? measurementEntity.getCount() : 1));

                tempFinalQuantity = ((measurementEntity.getLength() != 0 ? measurementEntity.getLength() : 1) * (measurementEntity.getWidth() != 0 ? measurementEntity.getWidth() : 1) *
                        (measurementEntity.getHeight() != 0 ? measurementEntity.getHeight() : 1) * (measurementEntity.getNumbers() != 0 ? measurementEntity.getNumbers() : 1) * (measurementEntity.getCount() != 0 ? measurementEntity.getCount() : 1));
            }
            if (tempFinalQuantity > 0) {
                positiveMeasurementsquantity += tempFinalQuantity;
                measurementEntity.setDeviation(false);
                totQ += tempFinalQuantity;
                if (measurementEntity.isCheckedForPercentage())
                    checkedPercentage += tempFinalQuantity;
            } else {
                measurementEntity.setDeviation(true);
                totQ += -tempFinalQuantity;
                negativeMeasurementsquantity += -tempFinalQuantity;
                if (measurementEntity.isCheckedForPercentage())
                    checkedPercentage += -tempFinalQuantity;
            }
        }
        if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 1000) {
            negativeMeasurementsquantity = negativeMeasurementsquantity / 1000;
            positiveMeasurementsquantity = positiveMeasurementsquantity / 1000;
        } else if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 100) {
            negativeMeasurementsquantity = negativeMeasurementsquantity / 100;
            positiveMeasurementsquantity = positiveMeasurementsquantity / 100;
        }

        if (Math.abs(negativeMeasurementsquantity) > (positiveMeasurementsquantity + boqMeasurementEntity.getExecutedQuantity())) {
            Utils.showDialog(context, getString(R.string.deviation_Excess_alert), getString(R.string.excessDeviation));
            return false;
        }


        if (hasDiameter) {
            quantity = quantity / UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName());
            deviationsDeduction = (deviationsDeduction / UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()));
        }

        boqMeasurementEntity.setMeasuredQuantity((float) positiveMeasurementsquantity);
        boqMeasurementEntity.setDeviationsDeduction((float) negativeMeasurementsquantity);

        finalQuantity = boqMeasurementEntity.getMeasuredQuantity() - boqMeasurementEntity.getDeviationsDeduction();
        boolean b = Utils.getDataToShowAlertDialogForBoqExceeds(context, boqMeasurementEntity, (float) finalQuantity);
        if (!b) {
            return false;
        }
        Utils.changeEditabilityOfFormNew(context, false, (ScrollView) rootView);
        boqMeasurementEntity.setIsMeasured(DBUtils.IS_MEASURED);
        measuredQuantity_tv.setText(MessageFormat.format("  {0}", Utils.getQuantity(boqMeasurementEntity.getMeasuredQuantity())));
        deviationsDeduction_tv.setText(MessageFormat.format("- {0}", Utils.getQuantity(boqMeasurementEntity.getDeviationsDeduction())));
        finalQuantity_tv.setText(Utils.getQuantity(finalQuantity));
        double ch = (checkedPercentage / totQ) * 100;
        boqMeasurementEntity.setCheckedPercentage(Utils.getQuantity2(ch));
        checkmeasured_tv.setText(MessageFormat.format("{0} %", Utils.getQuantity2(ch)));
        if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 1000) {
            finalQuantity_tv.setText(MessageFormat.format("{0} MT", Utils.getQuantity(finalQuantity)));
        } else if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 100) {
            finalQuantity_tv.setText(MessageFormat.format("{0} QTL", Utils.getQuantity(finalQuantity)));
        }

        return true;
    }

    @Override
    public void onStart() {
        requireActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
        ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.mbook_check_measurement_menu);
        ((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);
        if (!confirm_tv.isEnabled()) {
            MenuItem moreMenu = ((MainActivity) context).toolbar.getMenu().findItem(R.id.more);
            MenuItem draftItem = moreMenu.getSubMenu().findItem(R.id.save);
            draftItem.setVisible(false);
        }
        super.onStart();
    }

    @Override
    public void onStop() {
        requireActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
        super.onStop();
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.save:
                showDraftConfirmationDialog();
                break;

            case R.id.view_image:
                Utils.showMBRecordingImages((ArrayList<ImageEntity>) previousImagesList, context);
                break;

            case R.id.edit:
                selectAllMeasurements.setEnabled(true);

                Utils.changeEditabilityOfFormNew(context, true, (ScrollView) rootView);
                break;

            case R.id.calculate:
                Utils.launchCalculator(context);
                break;
        }
        return false;
    }

    private void showDraftConfirmationDialog() {
        FragmentTransaction transaction = requireActivity()
                .getSupportFragmentManager().beginTransaction();
        AlertDailogForDraftMBookFragment dialog = AlertDailogForDraftMBookFragment.newInstance(
                getString(R.string.confirmation_message_for_drafts),
                MBookApprovalFragmentKGNew.this);
        Bundle bundle = new Bundle();
        bundle.putString("work_name", workName);
        bundle.putString("wincode", winCode);
        bundle.putBoolean("isFromDrafts", isDrafts);
        dialog.setArguments(bundle);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onDraftConfirmation(boolean status) {
        if (status) {
            Utils.savePartialMBook(context, mbookRecordingEntity);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        Utils.refreshMeasurementData(context, measurement_tl, boqMeasurementEntity);

        if (pendingCalcIntent != null) {
            updateCalcData();
            pendingCalcIntent = null;
        }
    }

    @Override
    public boolean onLongClick(View v) {
        v.requestFocus();
        int[] location = new int[2];
        v.getLocationOnScreen(location);
        activeDialog = Utils.showContextMenu(requireActivity(), location[0], location[1] - v.getHeight() * 3, this);
        activeEdittext = (EditText) v;
        return false;
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == ScientificCalNew.REQUEST_RESULT_SUCCESSFUL) {
            pendingCalcIntent = data;
        }

    }

    // This will sets the calculator result to focused edit text
    private void updateCalcData() {
        String result = pendingCalcIntent.getStringExtra(ScientificCalNew.RESULT);
        String expression = pendingCalcIntent.getStringExtra(ScientificCalNew.EXPRESSION);
        activeEdittext.setText(result);
        activeEdittext.setTag(R.string.non_editable, expression);
        pendingCalcIntent = null;
    }

    /**
     * This method will show the calculator
     */
    private void showCalculator() {
        Intent calculatorIntent = new Intent(getActivity(), ScientificCalNew.class);
        calculatorIntent.putExtra(ScientificCalNew.TITLE_ACTIVITY, getString(R.string.app_name));
        calculatorIntent.putExtra(ScientificCalNew.PARENT_ACTIVITY, MainActivity.class.getName());
        calculatorIntent.putExtra(ScientificCalNew.VALUE, activeEdittext.getText().toString());
        calculatorIntent.putExtra(ScientificCalNew.EXPRESSION, activeEdittext.getTag(R.string.non_editable).toString());

        startActivityForResult(calculatorIntent, ScientificCalNew.REQUEST_RESULT_SUCCESSFUL);
    }


    /**
     * This method is used for adding remark.
     */
    private void addRemark() {
        final String remark = activeEdittext.getTag(R.string.editable).toString();
        final AlertDialog.Builder alert = new AlertDialog.Builder(context);

        alert.setMessage(getString(R.string.remarks));

        // Set an EditText view to get user input
        final EditText input = new EditText(context);
        input.setTextColor(Color.BLACK);
        input.setImeOptions(EditorInfo.IME_FLAG_NO_EXTRACT_UI);
        alert.setView(input);
        input.setText(remark);
        alert.setPositiveButton(context.getString(R.string.ok),
                (dialog, whichButton) -> {
                    activeEdittext.setTag(R.string.editable, input.getText().toString());
                    HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
                });
        alert.setNegativeButton(context.getString(R.string.cancel), null);
        alert.show();
    }

    //Selection Of All Measurements
    //added By Parvez
    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (buttonView.getId() == R.id.selectAllMeasurements) {
            Utils.selectAllMeasurements(context, isChecked, (ScrollView) rootView);
        }
    }
}
