package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.CameraX.CommonCamera;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneBOQDAO;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.InputFieldsEnableStatusEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.TestCheckEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.MBookUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;
import com.squareup.picasso.Picasso;

import org.json.JSONObject;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 9/03/2017.
 */
/*
 * Verified Percentage Calculation is added by Parvez
 * @line No .  1705 (Method Name is calculateQuantities )
 * Added two Values ""checkedQuantity, checkeddeviationsDeduction""
 *
 * */
public class MBookTestCheckViewFragmentNew extends Fragment implements View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener,
        CompoundButton.OnCheckedChangeListener, CommonCamera {

    private static final int MAX_PHOTOS = 20;
    public TextView previous_tv;
    MobileRequestEntity mobileRequestEntity;
    String enggSign, contractorSign;
    double totCheckedPercantage = 0.0;
    View rootView;
    private LinearLayout mbRecords_ll, images_ll, imageThumb_ll;
    private TextView workName_tv, date_tv, submittedBy_tv, location_tv, comments_tv, imageHeader_tv, enggDesignation_tv,
            next_tv;
    private TextView pictureCount_tv;
    private TableLayout signatures_tl;
    private EditText addComments_et, enggName_et, contractorName_et;
    private ImageView thumb1_iv;
    private ImageView thumb2_iv;
    private ImageView thumb3_iv;
    private ImageView thumb4_iv;
    private ImageView thumb5_iv;
    private ImageView thumb1Del_iv;
    private ImageView thumb2Del_iv;
    private ImageView thumb3Del_iv;
    private ImageView thumb4Del_iv;
    private ImageView thumb5Del_iv;
    private ImageView enggSignature_iv;
    private ImageView contractorSignature_iv;
    private View imageDivider;
    private TableRow navigation_tr;
    private Button testCheck_btn;
    private MBookRecordingEntity mbookRecordingEntity;
    private int pictureCount, index;
    private List<ImageEntity> measurementImageList;
    private boolean enggSignatureCaptured;
    private TestCheckEntity testCheckEntity;
    private Context context;
    private boolean isStopped;
    private boolean isHeightEtEnabled = false;
    private boolean isLengthEtEnabled = false;
    private boolean isBreadthEtEnabled = false;
    private boolean hasDiameter = false;
    private Uri getUri;
    private String imagePath;
    private Bitmap bitmap;
    private long time;

    public Uri getGetUri() {
        return getUri;
    }

    public void setGetUri(Uri getUri) {
        this.getUri = getUri;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.mbook_test_check_view, container, false);

        mbRecords_ll =  rootView.findViewById(R.id.mb_records_ll);
        images_ll =  rootView.findViewById(R.id.images_ll);
        workName_tv =  rootView.findViewById(R.id.work_name_tv);
        date_tv =  rootView.findViewById(R.id.date_tv);
        submittedBy_tv =  rootView.findViewById(R.id.submitted_by_tv);
        location_tv =  rootView.findViewById(R.id.location_tv);
        comments_tv =  rootView.findViewById(R.id.comments_tv);
        imageHeader_tv =  rootView.findViewById(R.id.image_header_tv);
        enggDesignation_tv =  rootView.findViewById(R.id.engg_designation_tv);
        signatures_tl =  rootView.findViewById(R.id.signatures_tl);
        addComments_et =  rootView.findViewById(R.id.add_comments_et);
        enggName_et =  rootView.findViewById(R.id.engg_name_et);
        contractorName_et =  rootView.findViewById(R.id.contractor_name_et);
        enggSignature_iv =  rootView.findViewById(R.id.engg_signature_iv);
        contractorSignature_iv =  rootView.findViewById(R.id.contractor_signature_iv);
        previous_tv =  rootView.findViewById(R.id.previous_tv);
        next_tv =  rootView.findViewById(R.id.next_tv);
        imageDivider = rootView.findViewById(R.id.image_divider);
        navigation_tr =  rootView.findViewById(R.id.navigation_tr);
        testCheck_btn =  rootView.findViewById(R.id.test_check_btn);
        ImageView takePicture_iv =  rootView.findViewById(R.id.take_picture_iv);
        pictureCount_tv =  rootView.findViewById(R.id.picture_count_tv);
        imageThumb_ll =  rootView.findViewById(R.id.image_thumb_ll);


        thumb1_iv =  rootView.findViewById(R.id.thumb1_iv);
        thumb2_iv =  rootView.findViewById(R.id.thumb2_iv);
        thumb3_iv =  rootView.findViewById(R.id.thumb3_iv);
        thumb4_iv =  rootView.findViewById(R.id.thumb4_iv);
        thumb5_iv =  rootView.findViewById(R.id.thumb5_iv);

        thumb1Del_iv =  rootView.findViewById(R.id.thumb1_del_iv);
        thumb2Del_iv =  rootView.findViewById(R.id.thumb2_del_iv);
        thumb3Del_iv =  rootView.findViewById(R.id.thumb3_del_iv);
        thumb4Del_iv =  rootView.findViewById(R.id.thumb4_del_iv);
        thumb5Del_iv =  rootView.findViewById(R.id.thumb5_del_iv);

        thumb1_iv.setOnClickListener(this);
        thumb2_iv.setOnClickListener(this);
        thumb3_iv.setOnClickListener(this);
        thumb4_iv.setOnClickListener(this);
        thumb5_iv.setOnClickListener(this);

        thumb1Del_iv.setOnClickListener(this);
        thumb2Del_iv.setOnClickListener(this);
        thumb3Del_iv.setOnClickListener(this);
        thumb4Del_iv.setOnClickListener(this);
        thumb5Del_iv.setOnClickListener(this);

        context = getActivity();
        LocationAlertUtils.showLocationAlert(context);
        index = requireArguments().getInt("index", 0);
        mbookRecordingEntity = ((MainActivity) (context)).getMbookTestCheckDetails(index);
        if (measurementImageList == null) {
            measurementImageList = mbookRecordingEntity.getmBookRecordingImages();
        }
        mbookRecordingEntity.setId(null);
        populateData();
        takePicture_iv.setOnClickListener(this);
        previous_tv.setOnClickListener(this);
        next_tv.setOnClickListener(this);
        return rootView;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Intent intent;
        Fragment fragment = null;
        Bundle bundle = null;
        switch (v.getId()) {
            case R.id.take_picture_iv:
                if (pictureCount < MAX_PHOTOS) {
                    openCamera("TEST_CHECK_IMAGE");
                } else {
                    Toast.makeText(context,
                            getString(R.string.max_photo_limit),
                            Toast.LENGTH_LONG).show();
                }
                break;

            case R.id.previous_tv:
                if (index > 0) {
                    setDataToEntity();
                    fragment = new MBookTestCheckViewFragmentNew();
                    bundle = new Bundle();
                    bundle.putInt("index", --index);
                    bundle.putStringArrayList("all_mb_ref", requireArguments().getStringArrayList("all_mb_ref"));
                } else {
                    ((MainActivity) requireActivity()).showAlert(true);
                }
                break;
            case R.id.next_tv:
                setDataToEntity();
                fragment = new MBookTestCheckViewFragmentNew();
                bundle = new Bundle();
                bundle.putInt("index", ++index);
                bundle.putStringArrayList("all_mb_ref", requireArguments().getStringArrayList("all_mb_ref"));
                break;
            case R.id.engg_signature_iv:
                intent = new Intent(context, SignatureActivity.class);
                startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;
            case R.id.contractor_signature_iv:
                intent = new Intent(context, SignatureActivity.class);
                startActivityForResult(intent, Utils.CAPTURE_CONTRACTOR_SIGNATURE);
                break;
            case R.id.test_check_btn:
                validateEntries();
                break;
            case R.id.thumb1_iv:
                showFullImage(0, 1);
                break;

            case R.id.thumb2_iv:
                showFullImage(1, 1);
                break;

            case R.id.thumb3_iv:
                showFullImage(2, 1);
                break;

            case R.id.thumb4_iv:
                showFullImage(3, 1);
                break;

            case R.id.thumb5_iv:
                showFullImage(4, 1);
                break;

            case R.id.thumb1_del_iv:
                measurementImageList.remove(0);
                moveImages(0);
                break;

            case R.id.thumb2_del_iv:
                measurementImageList.remove(1);
                moveImages(1);
                break;

            case R.id.thumb3_del_iv:
                measurementImageList.remove(2);
                moveImages(2);
                break;

            case R.id.thumb4_del_iv:
                measurementImageList.remove(3);
                moveImages(3);
                break;

            case R.id.thumb5_del_iv:
                measurementImageList.remove(4);
                moveImages(4);
                break;
        }
        if (fragment != null) {
            bundle.putString("mb_record_id", mbookRecordingEntity.getMbReferenceNumber());
            bundle.putString("work_order_id", mbookRecordingEntity.getWorkOrderId());
            bundle.putLong("created_at", mbookRecordingEntity.getCreatedAt());
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.commit();
        }
    }

    @SuppressLint("InflateParams")
    private void populateData() {
        workName_tv.setText(mbookRecordingEntity.getWorkName());
        date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(mbookRecordingEntity.getRecordingDate())));
        comments_tv.setText(mbookRecordingEntity.getPreviousComments());
        location_tv.setText(mbookRecordingEntity.getGpsAddress());
        submittedBy_tv.setText(mbookRecordingEntity.getSenderDesignation());
        addComments_et.setText(mbookRecordingEntity.getComments());

        List<BOQMeasurementEntity> boqMeasurementList = mbookRecordingEntity.getBoqMeasurementsList();

        for (int i = 0; i < boqMeasurementList.size(); i++) {
            final BOQMeasurementEntity boqMeasurementEntity = boqMeasurementList.get(i);
            boqMeasurementEntity.setId();
            LayoutInflater inflater = LayoutInflater.from(context);
            final View boqMeasurement = inflater.inflate(R.layout.test_check_boq_measurements_view_new, null);
            final TableLayout boqMeasurements_tl = (TableLayout) boqMeasurement.findViewById(R.id.boq_measurements_tl);
            final TextView checkMeasured_tv = (TextView) boqMeasurement.findViewById(R.id.checkmeasured_tv);
            TextView executed_quantity_tv = boqMeasurement.findViewById(R.id.executed_quantity_tv);
            TextView approvedQuantityTv = boqMeasurement.findViewById(R.id.approved_quantity_tv);
            TextView boqNumberTv = boqMeasurement.findViewById(R.id.boqNumber_tv);
            TextView lengthHeader_tv = boqMeasurement.findViewById(R.id.length_header_tv);
            TextView breadthHeader_tv = boqMeasurement.findViewById(R.id.breadth_header_tv);
            TextView heightHeader_tv = boqMeasurement.findViewById(R.id.height_header_tv);
            TextView count_header_tv = boqMeasurement.findViewById(R.id.count_header_tv);
            TextView number_header_tv = boqMeasurement.findViewById(R.id.number_header_tv);
            TextView coefficient_header_tv = boqMeasurement.findViewById(R.id.coefficient_header_tv);
            TextView quantity_header_tv = boqMeasurement.findViewById(R.id.quantity_header_tv);
            TextView descriptionHeaderTv = boqMeasurement.findViewById(R.id.descriptionHeaderTv);
            TextView diameterHeader_tv =  boqMeasurement.findViewById(R.id.diameter_header_tv);
            final TextView boqItemNumber_tv =  boqMeasurement.findViewById(R.id.boq_item_number_tv);
            TextView boq_tv =  boqMeasurement.findViewById(R.id.boq_tv);
            ImageView newBOQ_iv =  boqMeasurement.findViewById(R.id.new_boq_iv);
            TextView boqDescription_tv =  boqMeasurement.findViewById(R.id.boq_description_tv);
            TextView uom_tv =  boqMeasurement.findViewById(R.id.uom_tv);
            final TextView measuredQuantity_tv =  boqMeasurement.findViewById(R.id.measured_quantity_tv);
            final TextView deviationsDeduction_tv =  boqMeasurement.findViewById(R.id.deviations_deduction_tv);
            final TextView finalQuantity_tv =  boqMeasurement.findViewById(R.id.final_quantity_tv);
            final TableLayout measurement_tl =  boqMeasurement.findViewById(R.id.measurement_tl);
            final TextView edit_tv =  boqMeasurement.findViewById(R.id.edit_tv);
            final TextView confirm_tv =  boqMeasurement.findViewById(R.id.confirm_tv);
            final TextView milestone_tv =  boqMeasurement.findViewById(R.id.milestone_tv);
            final LinearLayout milestone_tr =  boqMeasurement.findViewById(R.id.milestone_tr);
            final ImageView milestoneInfo_iv =  boqMeasurement.findViewById(R.id.milestone_info_iv);
            final CheckBox selectAllMeasurements =  boqMeasurement.findViewById(R.id.selectAllMeasurements);
            boqMeasurement.setId(i);
            selectAllMeasurements.setOnCheckedChangeListener((compoundButton, b) -> Utils.selectAllMeasurements(context, b, boqMeasurement));
            selectAllMeasurements.setEnabled(false);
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
            try {
                executed_quantity_tv.setText(Utils.getQuantity(boqMeasurementEntity.getExecutedQuantity()));
                BOQEntity tempBOQEntity = BOQDAO.getTempExecutedQuantity(context, boqMeasurementEntity.getBoqItemNumber());
                if (boqMeasurementEntity.getApprovedQuantity() == 0) {
                    boqMeasurementEntity.setApprovedQuantity(tempBOQEntity.getApprovedQuantity());
                }
                approvedQuantityTv.setText(Utils.getQuantity(boqMeasurementEntity.getApprovedQuantity()));
                boqNumberTv.setText(boqMeasurementEntity.getBoqItemNumber());
            } catch (Exception e) {
                e.printStackTrace();
            }

            uom_tv.setText(boqMeasurementEntity.getUomName());
            measuredQuantity_tv.setText(MessageFormat.format(" {0}", Utils.getQuantity(boqMeasurementEntity.getMeasuredQuantity())));
            deviationsDeduction_tv.setText(MessageFormat.format("-{0}", Utils.getQuantity(boqMeasurementEntity.getDeviationsDeduction())));
            finalQuantity_tv.setText(Utils.getQuantity(boqMeasurementEntity.getMeasuredQuantity()
                    - boqMeasurementEntity.getDeviationsDeduction()));

            String milestoneName = "";
            if (boqMeasurementEntity.getMilestoneNumber() != null &&
                    !boqMeasurementEntity.getMilestoneNumber().isEmpty()) {
                milestone_tr.setVisibility(View.VISIBLE);
                milestoneName = MilestoneBOQDAO.loadMilestoneName(context, boqMeasurementEntity.getMilestoneNumber());
                milestone_tv.setText(MessageFormat.format(" {0}\n {1}", milestoneName, boqMeasurementEntity.getMilestoneNumber()));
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
            mbRecords_ll.addView(boqMeasurement, mbRecords_ll.getChildCount());
            getHeaderCount(context, boqMeasurementEntity.getUomName());
            HideDataUtils.hideHeaderFields(context, boqMeasurementEntity.getUomName(), count_header_tv, number_header_tv, diameterHeader_tv, coefficient_header_tv, lengthHeader_tv,
                    quantity_header_tv, descriptionHeaderTv, heightHeader_tv, breadthHeader_tv);
            for (MeasurementEntity measurementEntity : boqMeasurementEntity.getMeasurementsList()) {
                measurementEntity.setId();
                addMeasurementRow(measurementEntity, boqMeasurementEntity.getUomName(),
                        measurement_tl, boqMeasurementEntity, i);
            }
            edit_tv.setOnClickListener(v -> {
                selectAllMeasurements.setEnabled(true);
                Utils.changeEditabilityOfTestCheckForm(context, true, boqMeasurement, testCheck_btn);
                next_tv.setTextColor(context.getResources().getColor(R.color.black));
                next_tv.setBackgroundColor(context.getResources().getColor(R.color.grey_table_header));
                next_tv.setEnabled(false);
            });
            final int position = i;
            confirm_tv.setOnClickListener(v -> {
                getHeaderCount(context, boqMeasurementEntity.getUomName());
                if (getAllMeasurements(measurement_tl, position, boqMeasurementEntity)) {
                    if (calculateQuantities(boqMeasurementEntity)) {
                        selectAllMeasurements.setEnabled(false);
                        float finalQuantity = (boqMeasurementEntity.getMeasuredQuantity() - boqMeasurementEntity.getDeviationsDeduction());
                        Utils.getDataToShowAlertDialogForBoqExceeds(context, boqMeasurementEntity, finalQuantity);
                        Utils.changeEditabilityOfTestCheckForm(context, false, boqMeasurement, testCheck_btn);
                        checkMeasured_tv.setText(MessageFormat.format("{0} %", Utils.getQuantity(boqMeasurementEntity.getCheckedPercentage())));
                        measuredQuantity_tv.setText(MessageFormat.format(" {0}", Utils.getQuantity(boqMeasurementEntity.getMeasuredQuantity())));
                        deviationsDeduction_tv.setText(MessageFormat.format("-{0}", Utils.getQuantity(boqMeasurementEntity.getDeviationsDeduction())));
                        finalQuantity_tv.setText(Utils.getQuantity(finalQuantity));
                        if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 1000) {
                            finalQuantity_tv.setText(MessageFormat.format("{0} MT", Utils.getQuantity(finalQuantity)));
                        } else if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 100) {
                            finalQuantity_tv.setText(MessageFormat.format("{0} QTL", Utils.getQuantity(finalQuantity)));
                        }
                        next_tv.setEnabled(true);
                        next_tv.setTextColor(context.getResources().getColor(R.color.white));
                        next_tv.setBackgroundColor(context.getResources().getColor(R.color.blue_button));
                    } else {
                        Toast.makeText(context, getString(R.string.deduction_worning), Toast.LENGTH_SHORT).show();
                    }
                }
            });
            confirm_tv.performClick();
            selectAllMeasurements.setEnabled(true);
            Utils.changeEditabilityOfTestCheckForm(context, true, boqMeasurement, testCheck_btn);
        }
        if (index > 0) {
            previous_tv.setVisibility(View.VISIBLE);
        }
        if (index < ((MainActivity) context).getMbookTestCheckList().size() - 1) {
            next_tv.setVisibility(View.VISIBLE);
        } else {
            testCheckEntity = new TestCheckEntity();
            signatures_tl.setVisibility(View.VISIBLE);
            testCheck_btn.setVisibility(View.VISIBLE);
            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            enggDesignation_tv.setText(loginDetails.getDesignation());
            enggName_et.setText(MessageFormat.format("{0}", loginDetails.getEmployeeName()));
            contractorName_et.setText(mbookRecordingEntity.getContractorName());
            enggSignature_iv.setOnClickListener(this);
            contractorSignature_iv.setOnClickListener(this);
            testCheck_btn.setOnClickListener(this);
        }
        if (((MainActivity) context).getMbookTestCheckList().size() == 1) {
            navigation_tr.setVisibility(View.GONE);
        }
        setCapturedDataToView();
        showImages();
    }

    public void getHeaderCount(Context context, String UOM) {
        InputFieldsEnableStatusEntity inputFieldsEnableStatusEntity = HideDataUtils.getHeaderCount(context, UOM);
        isLengthEtEnabled = inputFieldsEnableStatusEntity.isLengthEtEnabled();
        isBreadthEtEnabled = inputFieldsEnableStatusEntity.isBreadthEtEnabled();
        isHeightEtEnabled = inputFieldsEnableStatusEntity.isHeightEtEnabled();
        hasDiameter = inputFieldsEnableStatusEntity.isHasDiameter();

    }

    @SuppressLint({"InflateParams", "UseCompatLoadingForDrawables"})
    private void addMeasurementRow(MeasurementEntity entity, final String uomName, TableLayout measurement_tl, BOQMeasurementEntity boqMeasurementEntity, int index) {
        try {
            LayoutInflater inflater = LayoutInflater.from(context);
            final View measurement = inflater.inflate(R.layout.measurements_table_item_kg_dclc_new, null);
            final EditText length_et =  measurement.findViewById(R.id.length_et);
            final EditText breadth_et =  measurement.findViewById(R.id.breadth_et);
            final EditText diameter_et =  measurement.findViewById(R.id.diameter_et);
            final EditText coefficientEt =  measurement.findViewById(R.id.coefficient_et);
            final EditText height_et =  measurement.findViewById(R.id.height_et);
            final EditText number_et =  measurement.findViewById(R.id.numbers_et);
            final EditText count_et =  measurement.findViewById(R.id.count_et);
            final EditText quantity_et =  measurement.findViewById(R.id.row_wise_quantity_et);
            final EditText description_et =  measurement.findViewById(R.id.description_et);
            ImageView deleteMeasurement_iv =  measurement.findViewById(R.id.delete_measurement_iv);
            ImageView addMeasurement_iv =  measurement.findViewById(R.id.add_measurement_iv);
            ImageView addDeviation_iv =  measurement.findViewById(R.id.add_deviation_iv);

            number_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
            count_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));

            measurement.setTag(R.string.tag_ref_no, entity.getColorCodingReferenceNumber());
            measurement.setTag(R.string.tag_color_code, entity.getColorCoding());
            measurement.setTag(R.string.tag_is_new_record, entity.isNewRecord());

            deleteMeasurement_iv.setVisibility(View.GONE);
            addMeasurement_iv.setVisibility(View.GONE);
            addDeviation_iv.setVisibility(View.GONE);

            CheckBox checkBoxPerCal =  measurement.findViewById(R.id.checkBoxMeasurement);
            checkBoxPerCal.setVisibility(View.VISIBLE);
            checkBoxPerCal.setChecked(entity.isCheckedForPercentage());
            entity.setCheckedForPercentage(checkBoxPerCal.isChecked());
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
            if (entity.isNewRecord()) {
                coefficientEt.setBackgroundColor(getResources().getColor(R.color.green_light_background));
            }

            checkBoxPerCal.setOnCheckedChangeListener((compoundButton, b) -> {
            });

            if (entity != null) {
                JSONObject colorCodeJson = null;
                if (!entity.isNewRecord() && entity.getColorCoding() != null) {
                    colorCodeJson = new JSONObject(entity.getColorCoding());
                }

                if (length_et != null) {
                    length_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
                    length_et.setText(MessageFormat.format("{0}", entity.getLength()));
                    if (entity.isNewRecord()) {
                        length_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson != null && colorCodeJson.getBoolean("length")) {
                        length_et.setTextColor(getResources().getColor(R.color.red));
                    }
                    length_et.addTextChangedListener(new TextWatcher() {
                        @Override
                        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                        }

                        @Override
                        public void onTextChanged(CharSequence s, int start, int before, int count) {
                        }

                        @Override
                        public void afterTextChanged(Editable s) {
                            calculateQuantityForMeasurements(uomName, measurement, quantity_et, "1");

                            try {
                                if (s != null && !s.toString().isEmpty())
                                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        }
                    });
                }
                if (diameter_et != null) {
                    diameter_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
                    diameter_et.setText(MessageFormat.format("{0}", entity.getDiameter()));
                    if (entity.isNewRecord()) {
                        diameter_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson != null && colorCodeJson.getBoolean("length")) {
                        diameter_et.setTextColor(getResources().getColor(R.color.red));
                    }
                    diameter_et.addTextChangedListener(new TextWatcher() {
                        @Override
                        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                        }

                        @Override
                        public void onTextChanged(CharSequence s, int start, int before, int count) {
                        }

                        @Override
                        public void afterTextChanged(Editable s) {
                            if (hasDiameter) {
                                breadth_et.setError(null);
                                if (diameter_et != null && Validation.isValidQuantity(diameter_et.getText().toString())) {
                                    float coeficient1 = Utils.calculatingCoeficient(diameter_et);
                                    coefficientEt.setText(MessageFormat.format("{0}", coeficient1));
                                }
                            }
                            calculateQuantityForMeasurements(uomName, measurement, quantity_et, "1");
                            try {
                                if (s != null && !s.toString().isEmpty())
                                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        }
                    });
                }
                if (coefficientEt != null) {
                    coefficientEt.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
                    coefficientEt.setText(MessageFormat.format("{0}", entity.getCoefficient()));
                    coefficientEt.addTextChangedListener(new TextWatcher() {
                        @Override
                        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                        }

                        @Override
                        public void onTextChanged(CharSequence s, int start, int before, int count) {
                        }

                        @Override
                        public void afterTextChanged(Editable s) {

                            calculateQuantityForMeasurements(uomName, measurement, quantity_et, "1");
                            try {
                                if (s != null && !s.toString().isEmpty())
                                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        }
                    });

                }

                if (breadth_et != null) {
                    breadth_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
                    breadth_et.setText(MessageFormat.format("{0}", entity.getWidth()));
                    if (entity.isNewRecord()) {
                        breadth_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson != null && colorCodeJson.getBoolean("width")) {
                        breadth_et.setTextColor(getResources().getColor(R.color.red));
                    }
                    breadth_et.addTextChangedListener(new TextWatcher() {
                        @Override
                        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                        }

                        @Override
                        public void onTextChanged(CharSequence s, int start, int before, int count) {
                        }

                        @Override
                        public void afterTextChanged(Editable s) {
                            calculateQuantityForMeasurements(uomName, measurement, quantity_et, "1");
                            try {
                                if (s != null && !s.toString().isEmpty())
                                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                }
                if (height_et != null) {
                    height_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
                    height_et.setText(MessageFormat.format("{0}", entity.getHeight()));
                    if (entity.isNewRecord()) {
                        height_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    } else if (colorCodeJson != null && colorCodeJson.getBoolean("height")) {
                        height_et.setTextColor(getResources().getColor(R.color.red));
                    }
                    height_et.addTextChangedListener(new TextWatcher() {
                        @Override
                        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                        }

                        @Override
                        public void onTextChanged(CharSequence s, int start, int before, int count) {
                        }

                        @Override
                        public void afterTextChanged(Editable s) {
                            calculateQuantityForMeasurements(uomName, measurement, quantity_et, "1");
                            try {
                                if (s != null && !s.toString().isEmpty())
                                    Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        }
                    });
                }
                number_et.setText(MessageFormat.format("{0}", entity.getNumbers()));
                if (entity.isNewRecord()) {
                    number_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                } else if (colorCodeJson != null && colorCodeJson.getBoolean("numbers")) {
                    number_et.setTextColor(getResources().getColor(R.color.red));
                }
                number_et.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        calculateQuantityForMeasurements(uomName, measurement, quantity_et, "1");
                        try {
                            if (s != null && !s.toString().isEmpty())
                                Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
                count_et.setText(MessageFormat.format("{0}", entity.getCount()));
                if (entity.isNewRecord()) {
                    count_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                } else if (colorCodeJson != null && colorCodeJson.getBoolean("count")) {
                    count_et.setTextColor(getResources().getColor(R.color.red));
                }
                count_et.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        calculateQuantityForMeasurements(uomName, measurement, quantity_et, "1");
                        try {
                            if (s != null && !s.toString().isEmpty())
                                Utils.checkForDeviationExcessQuanity(context, boqMeasurementEntity, measurement_tl);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                    }
                });
                calculateQuantityForMeasurements(uomName, measurement, quantity_et, "1");
                if (entity.isNewRecord()) {
                    description_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                    quantity_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
                }

                try {
                    if (entity.getDescription() != null && !entity.getDescription().isEmpty()) {
                        JsonParser parser = new JsonParser();
                        JsonObject descriptionJson = parser.parse(entity.getDescription()).getAsJsonObject();
                        if (length_et != null) {
                            if (descriptionJson != null && descriptionJson.has(getString(R.string.json_length))) {
                                JsonObject lengthJson = descriptionJson.getAsJsonObject(getString(R.string.json_length));
                                length_et.setTag(R.string.non_editable, lengthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                length_et.setTag(R.string.editable, lengthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                            } else {
                                length_et.setTag(R.string.non_editable, "");
                                length_et.setTag(R.string.editable, "");
                            }
                        }
                        if (breadth_et != null) {
                            if (descriptionJson != null && descriptionJson.has(getString(R.string.json_breadth))) {
                                JsonObject breadthJson = descriptionJson.getAsJsonObject(getString(R.string.json_breadth));
                                breadth_et.setTag(R.string.non_editable, breadthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                breadth_et.setTag(R.string.editable, breadthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                            } else {
                                breadth_et.setTag(R.string.non_editable, "");
                                breadth_et.setTag(R.string.editable, "");
                            }
                        }
                        if (height_et != null) {
                            if (descriptionJson != null && descriptionJson.has(getString(R.string.json_height))) {
                                JsonObject heightJson = descriptionJson.getAsJsonObject(getString(R.string.json_height));
                                height_et.setTag(R.string.non_editable, heightJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                height_et.setTag(R.string.editable, heightJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                            } else {
                                height_et.setTag(R.string.non_editable, "");
                                height_et.setTag(R.string.editable, "");
                            }
                        }
                        if (descriptionJson != null && descriptionJson.has(getString(R.string.json_number))) {
                            JsonObject numberJson = descriptionJson.getAsJsonObject(getString(R.string.json_number));
                            if (numberJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
                                number_et.setTag(R.string.non_editable, numberJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                            } else {
                                number_et.setTag(R.string.non_editable, "");

                            }
                            if (numberJson.get(Utils.DESCRIPTION_REMARKS) != null) {
                                number_et.setTag(R.string.editable, numberJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                            } else {
                                number_et.setTag(R.string.editable, "");

                            }
                        } else {
                            number_et.setTag(R.string.non_editable, "");
                            number_et.setTag(R.string.editable, "");
                        }

                        if (descriptionJson != null && descriptionJson.has(getString(R.string.json_count))) {
                            JsonObject countJson = descriptionJson.getAsJsonObject(getString(R.string.json_count));
                            if (countJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
                                count_et.setTag(R.string.non_editable, countJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                            } else {
                                count_et.setTag(R.string.non_editable, "");

                            }
                            if (countJson.get(Utils.DESCRIPTION_REMARKS) != null) {
                                count_et.setTag(R.string.editable, countJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                            } else {
                                count_et.setTag(R.string.editable, "");

                            }
                        } else {
                            count_et.setTag(R.string.non_editable, "");
                            count_et.setTag(R.string.editable, "");
                        }

                        if (descriptionJson != null && descriptionJson.has(getString(R.string.json_description))) {

                            JsonObject descJson = descriptionJson.getAsJsonObject(getString(R.string.json_description));
                            description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                            description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                        } else {
                            description_et.setTag(R.string.non_editable, "");
                            description_et.setTag(R.string.editable, "");
                        }
                        Utils.updateDescription(context, measurement, uomName);
                    }
                } catch (Exception e) {
                    Log.w(context.getString(R.string.exception), "" + e);
                }
            }
            HideDataUtils.hideInputFields(context, uomName, count_et, number_et, length_et, breadth_et, diameter_et, quantity_et, description_et,
                    height_et, coefficientEt);
            measurement_tl.addView(measurement, measurement_tl.getChildCount());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

//	private void addDeviationRow(DeviationEntityNew entity, final String uomName, TableLayout deviation_tl) {
//		try {
//			LayoutInflater inflater = LayoutInflater.from(context);
//			final View deviation = inflater.inflate(R.layout.deviations_table_item_diameter_kgs, null);
//
//			final EditText length_et = (EditText) deviation.findViewById(R.id.length_et);
//			final EditText breadth_et = (EditText) deviation.findViewById(R.id.breadth_et);
//			final EditText diameter_et = (EditText) deviation.findViewById(R.id.diameter_et);
//			final EditText coefficientEt = (EditText) deviation.findViewById(R.id.coefficient_et);
////			if (hasDiameter) {
////				coefficientEt.setEnabled(false);
////			}
//			final EditText height_et = (EditText) deviation.findViewById(R.id.height_et);
//			final EditText number_et = (EditText) deviation.findViewById(R.id.numbers_et);
//			final EditText count_et = (EditText) deviation.findViewById(R.id.count_et);
//			final EditText quantity_et = (EditText) deviation.findViewById(R.id.row_wise_quantity_et);
//			final EditText description_et = (EditText) deviation.findViewById(R.id.description_et);
//
//			final View view = (View) deviation.findViewById(R.id.view);
//			view.setVisibility(View.VISIBLE);
//
//			ImageView deleteMeasurement_iv = (ImageView) deviation.findViewById(R.id.delete_measurement_iv);
//			number_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
//
//			deviation.setTag(R.string.tag_ref_no, entity.getColorCodingReferenceNumber());
//			deviation.setTag(R.string.tag_color_code, entity.getColorCoding());
//			deviation.setTag(R.string.tag_is_new_record, entity.isNewRecord());
//
//			deleteMeasurement_iv.setVisibility(View.GONE);
//
//			if (entity != null) {
//				JSONObject colorCodeJson = null;
//				if (!entity.isNewRecord() && entity.getColorCoding() != null) {
//					colorCodeJson = new JSONObject(entity.getColorCoding());
//				}
//
//
//				if (length_et != null) {
//					length_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
//					length_et.setText("" + entity.getLength());
//					if (entity.isNewRecord()) {
//						length_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
//					} else
//						if (colorCodeJson != null && colorCodeJson.getBoolean("length")) {
//							length_et.setTextColor(getResources().getColor(R.color.red));
//						}
//					length_et.addTextChangedListener(new TextWatcher() {
//						@Override
//						public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//						}
//
//						@Override
//						public void onTextChanged(CharSequence s, int start, int before, int count) {
//						}
//
//						@Override
//						public void afterTextChanged(Editable s) {
//							quantity_et.setError(null);
//							calculateQuantityForMeasurements(uomName, deviation, quantity_et, "2");
//						}
//					});
//				}
//
//				if (diameter_et != null) {
//					diameter_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
//					diameter_et.setText("" + entity.getDiameter());
//					if (entity.isNewRecord()) {
//						diameter_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
//					} else
//						if (colorCodeJson != null && colorCodeJson.getBoolean("length")) {
//							diameter_et.setTextColor(getResources().getColor(R.color.red));
//						}
//
//					diameter_et.addTextChangedListener(new TextWatcher() {
//						@Override
//						public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//						}
//
//						@Override
//						public void onTextChanged(CharSequence s, int start, int before, int count) {
//						}
//
//						@Override
//						public void afterTextChanged(Editable s) {
//							if (hasDiameter) {
//								breadth_et.setError(null);
//								if (diameter_et != null && Validation.isValidQuantity(diameter_et.getText().toString())) {
//									float coeficient1 = Utils.calculatingCoeficient(diameter_et);
//									coefficientEt.setText("" + coeficient1);
//								}
//							}
//							quantity_et.setError(null);
//							calculateQuantityForMeasurements(uomName, deviation, quantity_et, "2");
//						}
//					});
//				}
//				if (coefficientEt != null) {
//					coefficientEt.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
//					coefficientEt.setText("" + entity.getCoefficient());
//
//					coefficientEt.addTextChangedListener(new TextWatcher() {
//						@Override
//						public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//						}
//
//						@Override
//						public void onTextChanged(CharSequence s, int start, int before, int count) {
//						}
//
//						@Override
//						public void afterTextChanged(Editable s) {
//
//							quantity_et.setError(null);
//							calculateQuantityForMeasurements(uomName, deviation, quantity_et, "2");
//						}
//					});
//				}
//
//				if (breadth_et != null) {
//					breadth_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
//					breadth_et.setText("" + entity.getWidth());
//					if (entity.isNewRecord()) {
//						breadth_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
//					} else
//						if (colorCodeJson != null && colorCodeJson.getBoolean("width")) {
//							breadth_et.setTextColor(getResources().getColor(R.color.red));
//						}
//					breadth_et.addTextChangedListener(new TextWatcher() {
//						@Override
//						public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//						}
//
//						@Override
//						public void onTextChanged(CharSequence s, int start, int before, int count) {
//						}
//
//						@Override
//						public void afterTextChanged(Editable s) {
//							quantity_et.setError(null);
//							calculateQuantityForMeasurements(uomName, deviation, quantity_et, "2");
//						}
//					});
//				}
//
//				if (height_et != null) {
//					height_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
//					height_et.setText("" + entity.getHeight());
//					if (entity.isNewRecord()) {
//						height_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
//					} else
//						if (colorCodeJson != null && colorCodeJson.getBoolean("height")) {
//							height_et.setTextColor(getResources().getColor(R.color.red));
//						}
//					height_et.addTextChangedListener(new TextWatcher() {
//						@Override
//						public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//						}
//
//						@Override
//						public void onTextChanged(CharSequence s, int start, int before, int count) {
//						}
//
//						@Override
//						public void afterTextChanged(Editable s) {
//							quantity_et.setError(null);
//							calculateQuantityForMeasurements(uomName, deviation, quantity_et, "2");
//						}
//					});
//				}
//
//				number_et.setText("" + entity.getNumbers());
//				if (entity.isNewRecord()) {
//					number_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
//				} else
//					if (colorCodeJson != null && colorCodeJson.getBoolean("numbers")) {
//						number_et.setTextColor(getResources().getColor(R.color.red));
//					}
//				number_et.addTextChangedListener(new TextWatcher() {
//					@Override
//					public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//					}
//
//					@Override
//					public void onTextChanged(CharSequence s, int start, int before, int count) {
//					}
//
//					@Override
//					public void afterTextChanged(Editable s) {
//						quantity_et.setError(null);
//						calculateQuantityForMeasurements(uomName, deviation, quantity_et, "2");
//					}
//				});
//
//				count_et.setText("" + entity.getCount());
//				if (entity.isNewRecord()) {
//					count_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
//				} else
//					if (colorCodeJson != null && colorCodeJson.getBoolean("count")) {
//						count_et.setTextColor(getResources().getColor(R.color.red));
//					}
//				count_et.addTextChangedListener(new TextWatcher() {
//					@Override
//					public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//					}
//
//					@Override
//					public void onTextChanged(CharSequence s, int start, int before, int count) {
//					}
//
//					@Override
//					public void afterTextChanged(Editable s) {
//						quantity_et.setError(null);
//						calculateQuantityForMeasurements(uomName, deviation, quantity_et, "2");
//					}
//				});
//
//
//				calculateQuantityForMeasurements(uomName, deviation, quantity_et, "2");
//
//				//Setting background color for description and quantity edittext if it is new record
//				if (entity.isNewRecord()) {
//					description_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
//					quantity_et.setBackgroundColor(getResources().getColor(R.color.green_light_background));
//				}
//
//				if (entity.getDescription() != null) {
//					JsonParser parser = new JsonParser();
//					JsonObject descriptionJson = parser.parse(entity.getDescription()).getAsJsonObject();
//
//					if (length_et != null) {
//
//						if (descriptionJson != null && descriptionJson.has(getString(R.string.json_length))) {
//							JsonObject lengthJson = descriptionJson.getAsJsonObject(getString(R.string.json_length));
//							length_et.setTag(R.string.non_editable, lengthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
//							length_et.setTag(R.string.editable, lengthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
//						} else {
//							length_et.setTag(R.string.non_editable, "");
//							length_et.setTag(R.string.editable, "");
//						}
//					}
//
//                     /* if (diameter_et != null) {
//                        JsonObject diameterJson = descriptionJson.getAsJsonObject(getString(R.string.json_diameter));
//                        diameter_et.setTag(R.string.non_editable, diameterJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
//                        diameter_et.setTag(R.string.editable, diameterJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
//                    }*/
//
//					if (breadth_et != null) {
//						if (descriptionJson != null && descriptionJson.has(getString(R.string.json_breadth))) {
//							JsonObject breadthJson = descriptionJson.getAsJsonObject(getString(R.string.json_breadth));
//							breadth_et.setTag(R.string.non_editable, breadthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
//							breadth_et.setTag(R.string.editable, breadthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
//						} else {
//							breadth_et.setTag(R.string.non_editable, "");
//							breadth_et.setTag(R.string.editable, "");
//						}
//					}
//
//					if (height_et != null) {
//						if (descriptionJson != null && descriptionJson.has(getString(R.string.json_height))) {
//							JsonObject heightJson = descriptionJson.getAsJsonObject(getString(R.string.json_height));
//							height_et.setTag(R.string.non_editable, heightJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
//							height_et.setTag(R.string.editable, heightJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
//						} else {
//							height_et.setTag(R.string.non_editable, "");
//							height_et.setTag(R.string.editable, "");
//						}
//					}
//
//					if (descriptionJson != null && descriptionJson.has(getString(R.string.json_number))) {
//						JsonObject numberJson = descriptionJson.getAsJsonObject(getString(R.string.json_number));
//						if (numberJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
//							number_et.setTag(R.string.non_editable, numberJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
//						} else {
//							number_et.setTag(R.string.non_editable, "");
//
//						}
//						if (numberJson.get(Utils.DESCRIPTION_REMARKS) != null) {
//							number_et.setTag(R.string.editable, numberJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
//						} else {
//							number_et.setTag(R.string.editable, "");
//
//						}
//					} else {
//						number_et.setTag(R.string.non_editable, "");
//						number_et.setTag(R.string.editable, "");
//					}
//					if (descriptionJson != null && descriptionJson.has(getString(R.string.json_count))) {
//						JsonObject countJson = descriptionJson.getAsJsonObject(getString(R.string.json_count));
//						if (countJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
//							count_et.setTag(R.string.non_editable, countJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
//						} else {
//							count_et.setTag(R.string.non_editable, "");
//
//						}
//						if (countJson.get(Utils.DESCRIPTION_REMARKS) != null) {
//							count_et.setTag(R.string.editable, countJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
//						} else {
//							count_et.setTag(R.string.editable, "");
//
//						}
//					} else {
//						count_et.setTag(R.string.non_editable, "");
//						count_et.setTag(R.string.editable, "");
//					}
//
//					if (descriptionJson != null && descriptionJson.has(getString(R.string.json_description))) {
//						JsonObject descJson = descriptionJson.getAsJsonObject(getString(R.string.json_description));
//						description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
//						description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
//					} else {
//						description_et.setTag(R.string.non_editable, "");
//						description_et.setTag(R.string.editable, "");
//					}
//					Utils.updateDescription(context, deviation, uomName);
//				}
//			}
//
////			description_et.setOnClickListener(new View.OnClickListener() {
////				@Override
////				public void onClick(View v) {
////					Utils.showMbookMeasurementCommentDialog(context, (View) v.getParent(), uomName, true);
////				}
////			});
//			HideDataUtils.hideInputFields(context, uomName, count_et, number_et, length_et, breadth_et, diameter_et, quantity_et, description_et,
//					height_et, coefficientEt);
//
//			deviation_tl.addView(deviation, deviation_tl.getChildCount());
//		} catch (Exception e) {
//			Log.e(Utils.EXCEPTION, e.toString());
//		}
//	}

    private void showImages() {
        if (mbookRecordingEntity.getmBookRecordingPreviousImages() != null
                && !mbookRecordingEntity.getmBookRecordingPreviousImages().isEmpty()) {
            ArrayList<String> previousImageNamesList = new ArrayList<>(mbookRecordingEntity.getmBookRecordingPreviousImages().size());
            imageHeader_tv.setVisibility(View.VISIBLE);
            imageDivider.setVisibility(View.VISIBLE);
            images_ll.setVisibility(View.VISIBLE);
            for (int i = 0; i < mbookRecordingEntity.getmBookRecordingPreviousImages().size(); i++) {
                previousImageNamesList.add(mbookRecordingEntity.getmBookRecordingPreviousImages().get(i).getImage());
                ImageView imageView = new ImageView(context);
                imageView.setTag(i);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(100, ViewGroup.LayoutParams.MATCH_PARENT));
                Picasso.get().load(HttpHelper.IMAGE_URL
                        + mbookRecordingEntity.getmBookRecordingPreviousImages().get(i).getImage())
                        .placeholder(R.drawable.ic_loading).into(imageView);
                images_ll.addView(imageView, i);
                imageView.setOnClickListener(v -> showFullImage((Integer) v.getTag(), 2));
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
    private void showFullImage(int position, int flag) {
        isStopped = true;
        ArrayList<String> imageNamesList = new ArrayList<>();
        try {
            if (flag == 1) {
                for (ImageEntity imageEntity : measurementImageList) {
                    imageNamesList.add(imageEntity.getImage());
                }
            } else {
                imageNamesList = new ArrayList<>(mbookRecordingEntity.getmBookRecordingPreviousImages().size());
                for (ImageEntity imageEntity : mbookRecordingEntity.getmBookRecordingPreviousImages()) {
                    imageNamesList.add(imageEntity.getImage());
                }
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("image_list", imageNamesList);
            DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
            bundle.putInt("position", position);
            fragment.setArguments(bundle);
            FragmentManager manager = requireActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            fragment.show(fragmentTransaction, "Dialog");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean getAllMeasurements(TableLayout measurement_tl, int position,
                                       BOQMeasurementEntity boqMeasurementEntity) {
        List<MeasurementEntity> measurementsList = new ArrayList<>();
        try {

            int noOfMeasurements = measurement_tl.getChildCount();
            for (int i = 1; i < noOfMeasurements; i++) {
                View view = measurement_tl.getChildAt(i);
                if (view != null) {
                    EditText length_et =  view.findViewById(R.id.length_et);
                    EditText breadth_et =  view.findViewById(R.id.breadth_et);
                    EditText height_et =  view.findViewById(R.id.height_et);
                    EditText diameter_et =  view.findViewById(R.id.diameter_et);
                    EditText numbers_et =  view.findViewById(R.id.numbers_et);
                    EditText quantity_et =  view.findViewById(R.id.row_wise_quantity_et);
                    EditText description_et =  view.findViewById(R.id.description_et);
                    EditText count_et =  view.findViewById(R.id.count_et);
                    EditText coefficientEt =  view.findViewById(R.id.coefficient_et);

                    final MeasurementEntity measurementEntity = new MeasurementEntity();
                    measurementEntity.setColorCodingReferenceNumber((String) view.getTag(R.string.tag_ref_no));
                    measurementEntity.setColorCoding((String) view.getTag(R.string.tag_color_code));
                    measurementEntity.setIsNewRecord(false);

                    CheckBox checkBoxPerCal =  view.findViewById(R.id.checkBoxMeasurement);
                    measurementEntity.setCheckedForPercentage(checkBoxPerCal.isChecked());

                    checkBoxPerCal.setOnCheckedChangeListener((compoundButton, b) -> measurementEntity.setCheckedForPercentage(b));
                    JsonObject description = new JsonObject();
                    if (isLengthEtEnabled && length_et != null) {
                        String length = length_et.getText().toString();
                        if (length.isEmpty() || length.equals("-") || !Validation.isValidQuantity(length) || Float.parseFloat(length) == 0.0) {
                            length_et.setError(getString(R.string.length_req));
                            return false;
                        }
                        if (Validation.isValidQuantity(length)) {
                            measurementEntity.setLength(Float.parseFloat(length));
                        } else {
                            length_et.setError(getString(R.string.length_req));
                            return false;
                        }
                        JsonObject lengthJson = new JsonObject();
                        if (length_et.getTag(R.string.non_editable) != null) {
                            lengthJson.addProperty(Utils.DESCRIPTION_CALCULATION, length_et.getTag(R.string.non_editable).toString());
                            lengthJson.addProperty(Utils.DESCRIPTION_REMARKS, length_et.getTag(R.string.editable).toString());
                        } else {
                            lengthJson.addProperty(Utils.DESCRIPTION_CALCULATION, "");
                            lengthJson.addProperty(Utils.DESCRIPTION_REMARKS, "");
                        }
                        description.add(getString(R.string.json_length), lengthJson);
                    }
                    if (hasDiameter && diameter_et != null) {
                        String diameter = diameter_et.getText().toString();
                        if (diameter.isEmpty() || diameter.equals("-") || !Validation.isValidQuantity(diameter) || Float.parseFloat(diameter) == 0.0) {
                            diameter_et.setError(getString(R.string.diameter_req));
                            return false;
                        }
                        if (Validation.isValidQuantity(diameter)) {
                            measurementEntity.setDiameter(Float.parseFloat(diameter));
                        } else {
                            diameter_et.setError(getString(R.string.diameter_req));
                            return false;
                        }
                    }
                    if (isBreadthEtEnabled && breadth_et != null) {
                        String breadth = breadth_et.getText().toString();
                        if (breadth.isEmpty() || breadth.equals("-") || !Validation.isValidQuantity(breadth) || Float.parseFloat(breadth) == 0.0) {
                            breadth_et.setError(getString(R.string.breadth_req));
                            return false;
                        }
                        if (Validation.isValidQuantity(breadth)) {
                            measurementEntity.setWidth(Float.parseFloat(breadth));
                        } else {

                            breadth_et.setError(getString(R.string.breadth_req));
                            return false;
                        }
                    }
                    JsonObject breadthJson = new JsonObject();
                    if (Objects.requireNonNull(breadth_et).getTag(R.string.non_editable) != null) {
                        breadthJson.addProperty(Utils.DESCRIPTION_CALCULATION, breadth_et.getTag(R.string.non_editable).toString());
                        breadthJson.addProperty(Utils.DESCRIPTION_REMARKS, breadth_et.getTag(R.string.editable).toString());
                    } else {
                        breadthJson.addProperty(Utils.DESCRIPTION_CALCULATION, "");
                        breadthJson.addProperty(Utils.DESCRIPTION_REMARKS, "");
                    }
                    description.add(getString(R.string.json_breadth), breadthJson);
                    if (isHeightEtEnabled && height_et != null) {
                        String height = height_et.getText().toString();
                        if (height.isEmpty() || height.equals("-") || !Validation.isValidQuantity(height) || Float.parseFloat(height) == 0.0) {
                            height_et.setError(getString(R.string.height_req));
                            return false;
                        }
                        if (Validation.isValidQuantity(height)) {
                            measurementEntity.setHeight(Float.parseFloat(height));
                        } else {
                            height_et.setError(getString(R.string.height_req));
                            return false;
                        }
                        JsonObject heightJson = new JsonObject();
                        if (height_et.getTag(R.string.non_editable) != null) {
                            heightJson.addProperty(Utils.DESCRIPTION_CALCULATION, height_et.getTag(R.string.non_editable).toString());
                            heightJson.addProperty(Utils.DESCRIPTION_REMARKS, height_et.getTag(R.string.editable).toString());
                        } else {
                            heightJson.addProperty(Utils.DESCRIPTION_CALCULATION, "");
                            heightJson.addProperty(Utils.DESCRIPTION_REMARKS, "");
                        }
                        description.add(getString(R.string.json_height), heightJson);
                    }

                    if (numbers_et != null) {
                        String numbers = numbers_et.getText().toString();

                        if (numbers.isEmpty() || numbers.equals("-") || !Validation.isValidQuantity(numbers) || Float.parseFloat(numbers) == 0.0) {
                            numbers_et.setError(getString(R.string.number_req));
                            return false;
                        }

                        if (Validation.isValidQuantity(numbers)) {
                            measurementEntity.setNumbers(Float.parseFloat(numbers));
                        } else {
                            numbers_et.setText("1");
                            measurementEntity.setNumbers(1);
                        }

                        JsonObject numbersJson = new JsonObject();
                        if (numbers_et.getTag(R.string.non_editable) != null) {
                            numbersJson.addProperty(Utils.DESCRIPTION_CALCULATION, numbers_et.getTag(R.string.non_editable).toString());
                            numbersJson.addProperty(Utils.DESCRIPTION_REMARKS, numbers_et.getTag(R.string.editable).toString());
                        } else {
                            numbersJson.addProperty(Utils.DESCRIPTION_CALCULATION, "");
                            numbersJson.addProperty(Utils.DESCRIPTION_REMARKS, "");
                        }
                        description.add(getString(R.string.json_count), numbersJson);
                    }
                    if (count_et != null) {
                        String count = count_et.getText().toString();

                        if (count.isEmpty() || count.equals("-") || !Validation.isValidQuantity(count) || Float.parseFloat(count) == 0.0) {
                            count_et.setError(getString(R.string.count_req));
                            return false;
                        }

                        if (Validation.isValidQuantity(count)) {
                            measurementEntity.setCount(Float.parseFloat(count));
                        } else {
                            count_et.setText("1");
                            measurementEntity.setCount(1);
                        }
                    }
                    if (hasDiameter) {
                        if (Validation.isValidQuantity(coefficientEt.getText().toString())) {
                            measurementEntity.setCoefficient(Float.parseFloat(coefficientEt.getText().toString()));
                        } else {
                            measurementEntity.setCoefficient(1);
                        }
                    }
                    JsonObject descriptionJson = new JsonObject();
                    if (description_et.getTag(R.string.non_editable) != null) {
                        descriptionJson.addProperty(Utils.DESCRIPTION_CALCULATION, description_et.getTag(R.string.non_editable).toString());
                        descriptionJson.addProperty(Utils.DESCRIPTION_REMARKS, description_et.getText().toString());
                    } else {
                        descriptionJson.addProperty(Utils.DESCRIPTION_CALCULATION, "");
                        descriptionJson.addProperty(Utils.DESCRIPTION_REMARKS, "");
                    }
                    description.add(getString(R.string.json_description), descriptionJson);
                    if (!LocationAlertUtils.isLocationEnabled(context)) {
                        ((MainActivity) requireActivity()).showGPSAlert();
                        return false;
                    }
                    JsonObject desc = description;
                    JsonParser parser = new JsonParser();
                    if (description.toString().contains("π")) {
                        String des = description.toString().replace("π", "&pi;");
                        desc = parser.parse(des).getAsJsonObject();
                    }
                    measurementEntity.setDescription(desc.toString());
                    measurementEntity.setMeasurementsQuantity(Float.parseFloat(quantity_et.getText().toString()));
                    measurementEntity.setMeasurementsOrder(i);
                    measurementEntity.setCreatedAt(new Date().getTime());
                    Location location = ((MainActivity) requireActivity()).getLastLocation();
                    if (location != null) {
                        measurementEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                    }
                    measurementsList.add(measurementEntity);
                }
            }
            boqMeasurementEntity.setMeasurementsList(measurementsList);
            mbookRecordingEntity.getBoqMeasurementsList().set(position, boqMeasurementEntity);
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return true;
    }


    private boolean calculateQuantities(BOQMeasurementEntity boqMeasurementEntity) {
        double quantity = 0;
        double deviationsDeduction = 0;
        float checkedQuantity = 0;
        float tempFinalQuantity;
        float totQ = 0;
        double positiveMeasurementsquantity = 0;
        double negativeMeasurementsquantity = 0;
        try {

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
                        checkedQuantity += tempFinalQuantity;
                } else {
                    measurementEntity.setDeviation(true);
                    totQ += -tempFinalQuantity;
                    negativeMeasurementsquantity += -tempFinalQuantity;
                    if (measurementEntity.isCheckedForPercentage())
                        checkedQuantity += -tempFinalQuantity;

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

            double ch = (checkedQuantity / totQ) * 100;
            boqMeasurementEntity.setCheckedPercentage(Utils.getQuantity2(ch));


        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return true;
    }

    @Override
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.TESTCHECK.name());
        cameraFrament.setCurrentFragment(this);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.add(R.id.container, cameraFrament);
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.commit();
    }

    //	private void dispatchTakePictureIntent(String imageName) {
//		// Check if there is a camera.
//		PackageManager packageManager = context.getPackageManager();
//		if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
//			Toast.makeText(context, getString(R.string.no_camera),
//					Toast.LENGTH_SHORT).show();
//			return;
//		}
//
//		if (Build.VERSION.SDK_INT >= 24) {
//			try {
//				Method m = StrictMode.class.getMethod("disableDeathOnFileUriExposure");
//				m.invoke(null);
//			} catch (Exception e) {
//				Log.e(Utils.EXCEPTION, e.toString());
//			}
//		}
//
//		// Camera exists? Then proceed...
//		Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//
//		// Ensure that there's a camera activity to handle the intent
//		CameraActivity activity = (CameraActivity) getActivity();
//		if (takePictureIntent.resolveActivity(activity.getPackageManager()) != null) {
//			// Create the File where the photo should go.
//			// If you don't do this, you may get a crash in some devices.
//			long dateTime = new Date().getTime();
//			Uri photoFile = OutPutMediaFilesUtils.getOutputMediaFile(imageName, dateTime, Utils.FILE_TYPE_IMAGE);
//			// Continue only if the File was successfully created
//			if (photoFile != null) {
//				activity.setCapturedImageURI(photoFile);
//				activity.setCurrentPhotoPath(photoFile.getPath());
//				activity.setDateTime(dateTime);
//				activity.setLocation(((MainActivity) getActivity()).getLastLocation());
//				takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT,
//						activity.getCapturedImageURI());
//				takePictureIntent.putExtra("return-data", true);
//				startActivityForResult(takePictureIntent,
//						Utils.CAPTURE_IMAGE);
//			}
//		}
//	}
    @Override
    public void cameraActivity() {
        if(getBitmap()!=null && getGetUri()!=null) {
            ImageUtil.compressImage(context, getGetUri());
            pictureCount++;
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setImage(Utils.convertToBase64(getBitmap()));
            imageEntity.setCreatedAt(getTime());
            if (getBitmap() != null) {
                setThumb(getBitmap());
            }
            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            if (loginDetails != null) {
                imageEntity.setEmployeeId(loginDetails.getEmployeeDesignationId());
            }
            Location location = ((MainActivity) requireActivity()).getLastLocation();
            if (location != null) {
                if (mbookRecordingEntity.getGpsLocation() == null) {
                    mbookRecordingEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                }
            }
            if (location != null) {
                imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            }
            if (measurementImageList == null) {
                measurementImageList = new ArrayList<>();
            }
            measurementImageList.add(imageEntity);

            showImageCount();
            if (pictureCount < MAX_PHOTOS) {
                showTakePictureAlert();
            } else {
                Toast.makeText(context,
                        getString(R.string.max_photo_limit),
                        Toast.LENGTH_LONG).show();
            }
        }else{
            Toast.makeText(context,getString(R.string.cancel_Image),Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//		CameraActivity activity = (CameraActivity) getActivity();
//		if (requestCode == Utils.CAPTURE_IMAGE) {
//			if (resultCode == Activity.RESULT_OK) {
//				ImageUtil.compressImage(context, ((CameraActivity) requireActivity()).getCapturedImageURI());
//				pictureCount++;
//				ImageEntity imageEntity = new ImageEntity();
//				InputStream is = null;
//				try {
//					is = context.getContentResolver().openInputStream(((CameraActivity) requireActivity()).getCapturedImageURI());
//				} catch (FileNotFoundException e) {
//					e.printStackTrace();
//				}
//				Bitmap ThumbImage = BitmapFactory.decodeStream(is);
//				imageEntity.setImage(Utils.convertToBase64(ThumbImage));
//				imageEntity.setCreatedAt(activity.getDateTime());
//				setThumb(ThumbImage);
//				LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
//				if (loginDetails != null) {
//					imageEntity.setEmployeeId(loginDetails.getEmployeeDesignationId());
//				}
//				Location location = activity.getLocation();
//				if (location != null) {
//					if (mbookRecordingEntity.getGpsLocation() == null) {
//						mbookRecordingEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
//					}
//				}
//				if (location != null) {
//					imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
//				}
//
//				Log.w("FragMBookDetails", imageEntity.toString());
//				if (measurementImageList == null) {
//					measurementImageList = new ArrayList<>();
//				}
//				measurementImageList.add(imageEntity);
//
//				showImageCount();
//				if (pictureCount < MAX_PHOTOS) {
//					showTakePictureAlert();
//				} else {
//					//   takePicture_iv.setEnabled(false);
//					Toast.makeText(context,
//							getString(R.string.max_photo_limit),
//							Toast.LENGTH_LONG).show();
//				}
//			}
//		}

        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            enggSign = Utils.convertToBase64Sign(path);
            enggSignature_iv.setImageDrawable(sign);
            enggSignatureCaptured = true;
        }

        if (requestCode == Utils.CAPTURE_CONTRACTOR_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            contractorSign = Utils.convertToBase64Sign(path);
            contractorSignature_iv.setImageDrawable(sign);
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private void setThumb(Bitmap ThumbImage) {
        switch (pictureCount) {
            case 1:
                thumb1_iv.setImageBitmap(ThumbImage);
                thumb1Del_iv.setVisibility(View.VISIBLE);
                break;

            case 2:
                thumb2_iv.setImageBitmap(ThumbImage);
                thumb2Del_iv.setVisibility(View.VISIBLE);
                break;

            case 3:
                thumb3_iv.setImageBitmap(ThumbImage);
                thumb3Del_iv.setVisibility(View.VISIBLE);
                break;

            case 4:
                thumb4_iv.setImageBitmap(ThumbImage);
                thumb4Del_iv.setVisibility(View.VISIBLE);
                break;

            case 5:
                thumb5_iv.setImageBitmap(ThumbImage);
                thumb5Del_iv.setVisibility(View.VISIBLE);
                break;

            default:
                break;
        }
    }

    private void showImageCount() {
        if (pictureCount > 0) {
            pictureCount_tv.setText(MessageFormat.format("{0}", pictureCount));
            pictureCount_tv.setVisibility(View.VISIBLE);
            imageThumb_ll.setVisibility(View.VISIBLE);
        } else {
            pictureCount_tv.setVisibility(View.GONE);
            imageThumb_ll.setVisibility(View.GONE);
        }
    }

    private void showTakePictureAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(getString(R.string.picture_alert));
        builder.setPositiveButton(getString(android.R.string.yes),
                (dialog, which) -> {
                    openCamera("MEASUREMENT_IMAGE");
                    dialog.dismiss();
                });
        builder.setNegativeButton(getString(android.R.string.no),
                (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    /**
     * This method will moves the images to left
     */
    private void moveImages(int position) {
        if (position == 0) {
            thumb1_iv.setImageDrawable(thumb2_iv.getDrawable());
            thumb2_iv.setImageDrawable(thumb3_iv.getDrawable());
            thumb3_iv.setImageDrawable(thumb4_iv.getDrawable());
            thumb4_iv.setImageDrawable(thumb5_iv.getDrawable());
            thumb5_iv.setImageDrawable(null);
        } else if (position == 1) {
            thumb2_iv.setImageDrawable(thumb3_iv.getDrawable());
            thumb3_iv.setImageDrawable(thumb4_iv.getDrawable());
            thumb4_iv.setImageDrawable(thumb5_iv.getDrawable());
            thumb5_iv.setImageDrawable(null);
        } else if (position == 2) {
            thumb3_iv.setImageDrawable(thumb4_iv.getDrawable());
            thumb4_iv.setImageDrawable(thumb5_iv.getDrawable());
            thumb5_iv.setImageDrawable(null);
        } else if (position == 3) {
            thumb4_iv.setImageDrawable(thumb5_iv.getDrawable());
            thumb5_iv.setImageDrawable(null);
        } else if (position == 4) {
            thumb5_iv.setImageDrawable(null);
        }

        if (pictureCount == 1) {
            thumb1Del_iv.setVisibility(View.GONE);
        } else if (pictureCount == 2) {
            thumb2Del_iv.setVisibility(View.GONE);
        } else if (pictureCount == 3) {
            thumb3Del_iv.setVisibility(View.GONE);
        } else if (pictureCount == 4) {
            thumb4Del_iv.setVisibility(View.GONE);
        } else if (pictureCount == 5) {
            thumb5Del_iv.setVisibility(View.GONE);
        }
        pictureCount--;
        showImageCount();
    }

    private void setCapturedDataToView() {
        if (measurementImageList != null && !measurementImageList.isEmpty()) {
            pictureCount = measurementImageList.size();
            pictureCount_tv.setText(MessageFormat.format("{0}", pictureCount));
            pictureCount_tv.setVisibility(View.VISIBLE);
            imageThumb_ll.setVisibility(View.VISIBLE);
            byte[] imageBytes;
            if (pictureCount > 0) {
                imageBytes = Base64.decode(measurementImageList.get(0).getImage(), Base64.DEFAULT);
                Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                thumb1_iv.setImageBitmap(decodedImage);
                thumb1Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 1) {
                imageBytes = Base64.decode(measurementImageList.get(1).getImage(), Base64.DEFAULT);
                Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                thumb2_iv.setImageBitmap(decodedImage);
                thumb2Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 2) {
                imageBytes = Base64.decode(measurementImageList.get(2).getImage(), Base64.DEFAULT);
                Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                thumb3_iv.setImageBitmap(decodedImage);
                thumb3Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 3) {
                imageBytes = Base64.decode(measurementImageList.get(3).getImage(), Base64.DEFAULT);
                Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                thumb4_iv.setImageBitmap(decodedImage);
                thumb4Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 4) {
                imageBytes = Base64.decode(measurementImageList.get(4).getImage(), Base64.DEFAULT);
                Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                thumb5_iv.setImageBitmap(decodedImage);
                thumb5Del_iv.setVisibility(View.VISIBLE);
            }
        }
    }

    private void validateEntries() {
        setDataToEntity();

        if (!enggSignatureCaptured) {
            Toast.makeText(context, getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (!LocationAlertUtils.isLocationEnabled(context)) {
            ((MainActivity) requireActivity()).showGPSAlert();
            return;
        }

        testCheckEntity.setCreatedAt(new Date().getTime());
        testCheckEntity.setMbookRecordings(((MainActivity) context).getMbookTestCheckList());
        showConfirmationDialog();
    }

    private void setDataToEntity() {
        String comments = addComments_et.getText().toString();
        String previousComments = comments_tv.getText().toString();
        if (measurementImageList != null && measurementImageList.size() > 0) {
            mbookRecordingEntity.setmBookRecordingImages(measurementImageList);
        }
        mbookRecordingEntity.setPreviousComments(previousComments);
        if (comments.trim().length() > 0) {
            mbookRecordingEntity.setComments(comments);
        }
        mbookRecordingEntity.setCreatedAt(new Date().getTime());
        mbookRecordingEntity.setCreatedBy(SPHelper.getSP(context, "empDesgId"));
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            if (mbookRecordingEntity.getGpsLocation() == null) {
                mbookRecordingEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            }
        }
        totCheckedPercantage = 0;
        for (BOQMeasurementEntity boqMeasurementEntity : mbookRecordingEntity.getBoqMeasurementsList()) {
            totCheckedPercantage = totCheckedPercantage + boqMeasurementEntity.getCheckedPercentage();
        }
        mbookRecordingEntity.setCheckedPercentage((totCheckedPercantage / mbookRecordingEntity.getBoqMeasurementsList().size()));
        Log.e("checTot", mbookRecordingEntity.getCheckedPercentage() + "   -  " + mbookRecordingEntity.getBoqMeasurementsList().size());


        ((MainActivity) context).getMbookTestCheckList().set(index, mbookRecordingEntity);
    }

    private void showConfirmationDialog() {
        testCheck_btn.setEnabled(false);
        Log.w("FragMBTestChkFinal", testCheckEntity.getMbookRecordings().toString());
        FragmentTransaction transaction = requireActivity()
                .getSupportFragmentManager().beginTransaction();
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                MBookTestCheckViewFragmentNew.this);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            sendData();
        } else {
            testCheck_btn.setEnabled(true);
        }
    }

    private void sendData() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(testCheckEntity.getMbookRecordings()));
        mobileRequestEntity.setContractorSignature(contractorSign);
        mobileRequestEntity.setEngineerSignature(enggSign);

        /*
         * we are commenting this based on reference numbers we are clearing total list in testcheck
         * to avoid this we are commenting this below line
         * */
        //  mobileRequestEntity.setAllMBReferenceNumbers(getArguments().getStringArrayList("all_mb_ref"));

        apiService.sendTestCheckData(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.CREATED) {
                   /* for (int i = 0; i < testCheckEntity.getMbookRecordings().size(); i++) {
                        for(int j=0;j<testCheckEntity.getMbookRecordings().get(i).getBoqMeasurementsList().size();j++) {
                            BOQDAO.saveOrUpdateTempExecutedQuantiity(context,testCheckEntity.getMbookRecordings().get(i).getBoqMeasurementsList().get(j));
                        }
                    }*/
                    Toast.makeText(context, getString(R.string.toast_test_check_success), Toast.LENGTH_SHORT).show();
                    ((MainActivity) requireActivity()).setMbookTestCheckList(null);
                    ((MainActivity) requireActivity()).onBack();

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, getString(R.string.toast_test_check_failure), Toast.LENGTH_SHORT).show();
                    testCheck_btn.setEnabled(true);
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.w("MBViewFrag", "inside onResume");
        if (isStopped) {
            setDataToEntity();
            Bundle bundle = new Bundle();
            bundle.putInt("index", index);
            bundle.putStringArrayList("all_mb_ref", requireArguments().getStringArrayList("all_mb_ref"));
            Fragment fragment = new MBookTestCheckViewFragmentNew();
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.commit();
            isStopped = false;
        }
    }

    /*
     * For KG,MT,QTL we are changing quantity calculations for that we using this method
     * @param forMeasurementOrDeduction=1 then method is calling from measurements else from deductions
     * */
    public void calculateQuantityForMeasurements(String uomName, View measurementsView, EditText quantity_et, String forMeasurementOrDeduction) {
        if (forMeasurementOrDeduction.equals("1")) {
            quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurementsView, uomName));
        } else {
            quantity_et.setText(MessageFormat.format("( - ){0}", MBookUtils.getQuantityForKGsUOMS(measurementsView, uomName)));
        }
    }

    //Selection Of All Measurements
    //added By Parvez
    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        Log.v("ranjith", "called oncheckedchanged");
        if (buttonView.getId() == R.id.selectAllMeasurements) {
            Utils.selectAllMeasurements(context, isChecked, buttonView.getRootView());
        }
    }
}
