package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.EoatMultiSpinnerAdapter;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.EoatEntity;
import com.leadwinner.gpms_upsida.dao.entity.EoatSpinnerEntity;
import com.leadwinner.gpms_upsida.dao.entity.Hindrances;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class EOATFragment extends Fragment implements View.OnClickListener,
        RadioGroup.OnCheckedChangeListener, FragmentAlertDialog.ConfirmSubmissionListener, AlertDailogForFRNameAddFragment.ConfirmSubmissionListener {

    private static final int MAX_PHOTOS = 20;
    private final EoatEntity eoatEntity = new EoatEntity();
    List<String> itemsImageListEncoded = new ArrayList<>();
    List<String> itemsImageList = new ArrayList<>();
    LinearLayout Maincontainer;
    ImageView addFund;
    View view;
    private Context context;
    private TextView startDate_tv;
    private TextView endDate_tv;
    private TextView previousWorkPeriod_tv;
    private EditText otherReasonForExtension_et;
    private Spinner reasonForExtension_spinner;
    private EditText extensionDays;
    private TextView extenionPeriodDate_tv;
    private EditText comment_tv;
    private ImageView engiSignature_iv;
    private TextView contractorName_tv;
    private EditText penalityAmount_et;
    private LinearLayout selectHindrance_ll;
    private String work_name;
    private String winCode;
    private APIService apiService;
    private EoatEntity responseEntity;
    private List<Hindrances> reasonsList;
    private String workEndDate;
    private Button submit_btn;
    private double estAmount;
    private boolean contractorSignatureCaptured;
    private RadioButton penality_not_applicable_rb;
    private LinearLayout penality_ll;
    private ProgressDialog dialog;
    private TextView select_hindrance_tv;
    private View rootView;
    private ArrayList<EoatSpinnerEntity> spinnerEntityArrayList;
    private LinearLayout images_linearLayout;
    private Uri getUri;
    private String imagePath;
    private Bitmap bitmap;
    private long time;
    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public Uri getGetUri() {
        return getUri;
    }

    public void setGetUri(Uri getUri) {
        this.getUri = getUri;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.eoat_form, container, false);
            context = getActivity();
            LocationAlertUtils.showLocationAlert(context);
            TextView workName_tv = rootView.findViewById(R.id.work_name_tv);
            TextView winCode_tv = rootView.findViewById(R.id.wincode_tv);
            startDate_tv = rootView.findViewById(R.id.start_date_tv);
            endDate_tv = rootView.findViewById(R.id.end_date_tv);
            previousWorkPeriod_tv = rootView.findViewById(R.id.work_peroid_tv);
            otherReasonForExtension_et = rootView.findViewById(R.id.other_reason_et);
            reasonForExtension_spinner = rootView.findViewById(R.id.reason_for_extension_spinner);
            extensionDays = rootView.findViewById(R.id.days_et);
            extenionPeriodDate_tv = rootView.findViewById(R.id.extension_work_peroid_date_tv);
            comment_tv = rootView.findViewById(R.id.comments_et);
            engiSignature_iv = rootView.findViewById(R.id.engi_signature_iv);
            penalityAmount_et = rootView.findViewById(R.id.penality_amount_et);
            EditText engineerName_et = rootView.findViewById(R.id.engineer_name_et);
            selectHindrance_ll = rootView.findViewById(R.id.hindrance_ll);
            submit_btn = rootView.findViewById(R.id.submit_btn);
            contractorName_tv = rootView.findViewById(R.id.contractor_name_tv);
            TextView estimateAmount_tv = rootView.findViewById(R.id.estimate_amount_tv);
            TextView eoat_request_header = rootView.findViewById(R.id.eoat_request_header);
            penality_ll = rootView.findViewById(R.id.penality_ll);
            RadioGroup penality_rg = rootView.findViewById(R.id.penality_rg);
            RadioGroup eoat_type_rg = rootView.findViewById(R.id.eoat_type_sp);
            select_hindrance_tv = rootView.findViewById(R.id.select_hindrance_tv);
            eoatEntity.setPenaltyApplicable(2);
            images_linearLayout = rootView.findViewById(R.id.images_ll);
            penality_not_applicable_rb = rootView.findViewById(R.id.penality_not_applicable_rb);
            addFund = rootView.findViewById(R.id.addFund);
            addFund.setOnClickListener(this);
            penality_rg.setOnCheckedChangeListener(this);
            TextView pickLocation_tv = rootView.findViewById(R.id.pick_location_tv);
            pickLocation_tv.setOnClickListener(this);
            Maincontainer = rootView.findViewById(R.id.layout_root);

            eoat_type_rg.setOnCheckedChangeListener((radioGroup, i) -> {
                RadioButton radioButton = radioGroup.findViewById(i);
                if (radioButton.getId() == R.id.provisional_rb) {
                    eoatEntity.setTypeOfEoat(1);
                    penality_not_applicable_rb.setVisibility(View.VISIBLE);
                } else {
                    eoatEntity.setTypeOfEoat(2);
                    penality_not_applicable_rb.setVisibility(View.GONE);
                }
            });
            engiSignature_iv.setOnClickListener(this);
            submit_btn.setOnClickListener(this);

            if (getArguments() != null) {
                work_name = getArguments().getString("work_name");
                winCode = getArguments().getString("win_code");
                estAmount = getArguments().getDouble("estimateAmount");
            }
            if (SPHelper.getSP(context, "eoatLabel").equals("-1")) {
                assert getActivity() != null;
                eoat_request_header.setText(getActivity().getString(R.string.request_eoat));
            } else {
                eoat_request_header.setText(MessageFormat.format("Request for {0}", SPHelper.getSP(context, "eoatLabel")));
            }
            workName_tv.setText(work_name);
            winCode_tv.setText(winCode);
            estimateAmount_tv.setText(Utils.getAmount(estAmount));
            apiService = ApiUtils.getAPIService();
            reasonsList = new ArrayList<>();
            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            engineerName_et.setText(loginDetails.getEmployeeName());
            if (SPHelper.getSP(context, "eoatLabel").equals("-1")) {
                ((MainActivity) context).setToolbarTitle("EOAT");
            } else {
                ((MainActivity) context).setToolbarTitle("" + SPHelper.getSP(context, "eoatLabel"));
            }
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getWorkData();
            } else {
                Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            }


            extensionDays.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @SuppressLint("SimpleDateFormat")
                @Override
                public void afterTextChanged(Editable editable) {
                    Calendar c;

                    String dateInString = workEndDate;
                    SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
                    c = Calendar.getInstance();
                    try {
                        c.setTime(Objects.requireNonNull(sdf.parse(dateInString)));
                    } catch (ParseException e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    if (!extensionDays.getText().toString().trim().isEmpty()) {
                        c.add(Calendar.DATE, Integer.parseInt(extensionDays.getText().toString().trim()));    //14 dats add
                        sdf = new SimpleDateFormat("dd MMM yyyy");
                        Date resultdate = new Date(c.getTimeInMillis());
                        eoatEntity.setExtendedDate(resultdate.getTime());
                        dateInString = sdf.format(resultdate);
                        extenionPeriodDate_tv.setText(MessageFormat.format("{0}", dateInString));
                    } else {
                        extenionPeriodDate_tv.setText("");
                    }
                }
            });

            penalityAmount_et.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void afterTextChanged(Editable editable) {
                    double agreementPerc = Utils.calculatePercentage(((MainActivity) context).getAgreementAmount(), 20.0);


                    penalityAmount_et.getText().toString();
                    if (!penalityAmount_et.getText().toString().isEmpty() && Double.parseDouble(penalityAmount_et.getText().toString()) > agreementPerc) {
                        penalityAmount_et.setTextColor(Color.RED);
                        penalityAmount_et.setError("Penalty Amount should not exceed 20% of Agreement Amount");
                    } else {
                        penalityAmount_et.setTextColor(Color.BLACK);
                        penalityAmount_et.setError(null);

                    }
                }
            });
        }


        if (Utils.isApprovalFlowEnabled(context, Utils.MODULES.EOAT.name())) {
            try {
                Maincontainer.removeAllViews();
                Maincontainer.removeAllViewsInLayout();
            } catch (Exception e) {
                e.printStackTrace();
            }
            view = CreateApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.EOAT.name(), winCode, estAmount, Maincontainer, 2, "SUBMIT");
        }
        Utils.checkModuleVisibility(context, (ViewGroup) rootView);

        String fileNumber;
        if (getArguments() != null && getArguments().containsKey(Utils.FILE_NUMBER)) {
            fileNumber = getArguments().getString(Utils.FILE_NUMBER, null);
        } else {
            fileNumber = " - ";
        }
        Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 2, true, true, 2, new float[]{0.47f, 0.05f, 0.48f}, R.color.background);
        return rootView;
    }

    private void getWorkData() {
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.eoatWorkDetail(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {
                dialog.dismiss();
                if (response.isSuccessful()) {
                    JsonObject jsonObject = Objects.requireNonNull(response.body()).getAsJsonObject();
                    int maxLogSize = 1000;
                    for (int i = 0; i <= jsonObject.toString().length() / maxLogSize; i++) {
                        int start = i * maxLogSize;
                        int end = (i + 1) * maxLogSize;
                        end = Math.min(end, jsonObject.toString().length());
                        Log.v("jsonObject", jsonObject.toString().substring(start, end));
                    }
                    try {
                        responseEntity = new Gson().fromJson(jsonObject, new TypeToken<EoatEntity>() {
                        }.getType());
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    if (responseEntity != null) {
                        if (responseEntity.isCanSubmitEOAT()) {
                            populateData();
                        } else {
                            dialog.dismiss();
                            try {
                                AlertDialog.Builder b = new AlertDialog.Builder(context)
                                        .setMessage(responseEntity.getMessage())
                                        .setPositiveButton("OK",
                                                (dialog, whichButton) -> requireActivity().getSupportFragmentManager().popBackStackImmediate()
                                        );
                                b.setCancelable(false);
                                b.show();
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                        }
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        dialog.dismiss();
                        String msg = "Session expired";
                        try {
                            assert response.errorBody() != null;
                            msg = response.errorBody().string();
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                        Utils.sessionExpired(context, "" + msg);
                    }
                } else {
                    dialog.dismiss();
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
                Log.w("Http", "" + t.toString());
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });

    }


    private void populateData() {
        workEndDate = DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(responseEntity.getEndDate()));
        startDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(responseEntity.getStartDate())));
        endDate_tv.setText(workEndDate);
        previousWorkPeriod_tv.setText(MessageFormat.format("{0} Days", responseEntity.getContractPeriod()));
        contractorName_tv.setText(MessageFormat.format("{0}", responseEntity.getContractorName()));
        reasonsList = responseEntity.getHindrances();
        spinnerEntityArrayList = new ArrayList<>();
        for (int i = 0; i < reasonsList.size(); i++) {
            EoatSpinnerEntity spinnerEntity = new EoatSpinnerEntity();
            spinnerEntity.setTitle(reasonsList.get(i).getName());
            spinnerEntity.setSelected(false);
            spinnerEntityArrayList.add(spinnerEntity);
        }

        EoatMultiSpinnerAdapter myAdapter = new EoatMultiSpinnerAdapter(context, 0, spinnerEntityArrayList, otherReasonForExtension_et);
        reasonForExtension_spinner.setAdapter(myAdapter);

        assigningHindrenceCB();

    }

    @SuppressLint("InflateParams")
    private void assigningHindrenceCB() {
        if (responseEntity.getHindrancesArray().size() > 0) {
            selectHindrance_ll.setVisibility(View.VISIBLE);
            selectHindrance_ll.removeAllViews();
            selectHindrance_ll.requestFocus();
            for (int i = 0; i < responseEntity.getHindrancesArray().size(); i++) {
                LayoutInflater inflater = LayoutInflater.from(context);
                View convertView = inflater.inflate(R.layout.hindrance_list_item_checkbox, null);
                AppCompatCheckBox checkBox = convertView.findViewById(R.id.hindrance_cb);
                TextView viewmore_btn = convertView.findViewById(R.id.view_more_btn);
                selectHindrance_ll.addView(convertView);
                checkBox.setText(responseEntity.getHindrancesArray().get(i).getNatureOfHindrance());
                checkBox.setTag(R.string.hindrance_rn, responseEntity.getHindrancesArray().get(i).getHindrenceReferenceNumber());
                final int finalI = i;
                viewmore_btn.setOnClickListener(v -> {
                    Fragment fragment = new HinderanceViewFragment();
                    Bundle bundle1 = new Bundle();
                    bundle1.putString("id", responseEntity.getHindrancesArray().get(finalI).getHindrenceReferenceNumber());
                    bundle1.putString("work_name", work_name);
                    bundle1.putString("win_code", winCode);
                    fragment.setArguments(bundle1);
                    FragmentManager manager = requireActivity().getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    transaction.addToBackStack(fragment.getClass().getName());
                    fragment.setArguments(bundle1);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();
                });
            }

        } else {
            selectHindrance_ll.setVisibility(View.GONE);
            select_hindrance_tv.setVisibility(View.GONE);
        }
    }

    /**
     * Assigning Employee name  info to Spinner when he select designation in above spinner
     * *
     */


    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.submit_btn) {
            if (Utils.isApprovalFlowEnabled(context, Utils.MODULES.EOAT.name())) {

                ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData(winCode, Utils.MODULES.EOAT.name(), context, comment_tv);
                if (approvalFlowSubmissionEntity != null) {
                    eoatEntity.setNextApproverEmployeeId(approvalFlowSubmissionEntity.getNextApproverEmployeeId());
                    eoatEntity.setNextApproverDesignation(approvalFlowSubmissionEntity.getNextApproverEmployeeDesignantion());
                    eoatEntity.setComments(approvalFlowSubmissionEntity.getComments());
                    validateData();
                }
            } else {
                validateData();

            }
        } else if (id == R.id.engi_signature_iv) {
            Intent intent = new Intent(context, SignatureActivity.class);
            startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
        } else if (id == R.id.addFund) {
            showFRNameAddPopup(context, winCode);
        } else if (id == R.id.pick_location_tv) {/*
         * we have to initialize this array List every time when he click on capture button
         * because we have to send image names separate for each location
         * */
            if (itemsImageListEncoded.size() < MAX_PHOTOS) {
                openCamera();
            } else {
                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
            }
        }

    }

    public void openCamera() {
        if (itemsImageListEncoded.size() < MAX_PHOTOS) {
            CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.EOAT.name());
            cameraFrament.setCurrentFragment(this);
            FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
            String backStackName = cameraFrament.getClass().getName();
            transaction.addToBackStack(backStackName);
            transaction.add(R.id.container, cameraFrament);
            transaction.commit();
        } else {
            Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
        }
    }

//    private void dispatchTakePictureIntent(String imageName) {
//        PackageManager packageManager = context.getPackageManager();
//        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)) {
//            Toast.makeText(context, getString(R.string.no_camera),
//                    Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        //For android version 7
//        if (Build.VERSION.SDK_INT >= 24) {
//            try {
//                Method m = StrictMode.class.getMethod(requireActivity().getString(R.string.disableDeathOnFileUriExposure));
//                m.invoke(null);
//            } catch (Exception e) {
//                Log.e(Utils.EXCEPTION, e.toString());
//            }
//        }
//
//        // Camera exists? Then proceed...
//        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//
//        // Ensure that there's a camera activity to handle the intent
//        CameraActivity activity = (CameraActivity) getActivity();
//        if (takePictureIntent.resolveActivity(Objects.requireNonNull(activity).getPackageManager()) != null) {
//            // Create the File where the photo should go.
//            // If you don't do this, you may get a crash in some devices.
//            long dateTime = new Date().getTime();
//            Uri photoFile = OutPutMediaFilesUtils.getOutputMediaFile(imageName, dateTime, Utils.FILE_TYPE_IMAGE);
//            // Continue only if the File was successfully created
//            if (photoFile != null) {
//                activity.setCapturedImageURI(photoFile);
//                activity.setCurrentPhotoPath(photoFile.getPath());
//                activity.setDateTime(dateTime);
//                activity.setLocation(((MainActivity) getActivity()).getLastLocation());
//                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT,
//                        activity.getCapturedImageURI());
//                takePictureIntent.putExtra("return-data", true);
//                startActivityForResult(takePictureIntent,
//                        Utils.CAPTURE_IMAGE);
//            }
//        }
//    }


    private void showTakePictureAlert() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.picture_alert));
        builder.setPositiveButton(getString(android.R.string.yes),
                (dialog, which) -> {
                    openCamera();
                    dialog.dismiss();
                });
        builder.setNegativeButton(getString(android.R.string.no),
                (dialog, which) -> dialog.dismiss());
        builder.show();
    }


    @SuppressLint("SimpleDateFormat")
    private void validateData() {
        ArrayList<String> selectedHindrenceList = new ArrayList<>();
        for (int i = 0; i < spinnerEntityArrayList.size(); i++) {
            if (spinnerEntityArrayList.get(i).isSelected()) {
                selectedHindrenceList.add(spinnerEntityArrayList.get(i).getTitle());
            }
        }
        if (selectedHindrenceList.size() == 0) {
            Toast.makeText(context, "Please select Reason for extension", Toast.LENGTH_SHORT).show();
            return;
        } else {
            eoatEntity.setReasonsArray(selectedHindrenceList);
        }

        if (extensionDays.getText().toString().isEmpty() || Integer.parseInt(extensionDays.getText().toString()) == 0) {
            Toast.makeText(context, "Extension period minimum 1day", Toast.LENGTH_SHORT).show();
            return;
        }

        Date extendedDate = null;
        try {
            extendedDate = new SimpleDateFormat("dd MMM yyyy").parse(extenionPeriodDate_tv.getText().toString());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        if (eoatEntity.getTypeOfEoat() == 0) {
            Toast.makeText(context, getString(R.string.select_type_oeoat), Toast.LENGTH_SHORT).show();
        }

        if (eoatEntity.isPenaltyApplicable() == 1) {
            penalityAmount_et.getText().toString();
            if (!penalityAmount_et.getText().toString().isEmpty() && Double.parseDouble(penalityAmount_et.getText().toString()) != 0) {
                double agreementPerc = Utils.calculatePercentage(((MainActivity) context).getAgreementAmount(), 20.0);
                if (Double.parseDouble(penalityAmount_et.getText().toString()) > agreementPerc) {
                    Toast.makeText(context, "Penalty Amount should not exceed 20% of Agreement Amount", Toast.LENGTH_SHORT).show();
                    return;
                }
                eoatEntity.setPenaltyAmount(Double.parseDouble(penalityAmount_et.getText().toString()));
            } else {
                penalityAmount_et.setError("Please enter penality Amount");
                return;
            }
        } else {
            eoatEntity.setPenaltyAmount(0);
        }
        if (!contractorSignatureCaptured) {
            Toast.makeText(context, getString(R.string.contractor_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }

        List<Hindrances> selectedHindranceList = new ArrayList<>();
        for (int i = 0; i < responseEntity.getHindrancesArray().size(); i++) {
            View view = selectHindrance_ll.getChildAt(i);
            CheckBox checkBox = view.findViewById(R.id.hindrance_cb);
            if (checkBox.isChecked()) {
                Hindrances hindrances = new Hindrances();
                hindrances.setId(responseEntity.getHindrancesArray().get(i).getHindrenceReferenceNumber());
                hindrances.setRemarks(responseEntity.getHindrancesArray().get(i).getRemarks());
                selectedHindranceList.add(hindrances);
            }
        }
        if (!selectedHindranceList.isEmpty()) {
            eoatEntity.setHindrances(selectedHindranceList);
        }
        eoatEntity.setWinCode(winCode);
        eoatEntity.setWorkName(work_name);
        eoatEntity.setExtenstionPeriod(Integer.parseInt(extensionDays.getText().toString()));
        if (!comment_tv.getText().toString().isEmpty()) {
            eoatEntity.setComments(comment_tv.getText().toString());
        }
        if (!itemsImageListEncoded.isEmpty()) {
            eoatEntity.setEoatImages(itemsImageListEncoded);
        } else {
            eoatEntity.setEoatImages(null);

        }

        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            eoatEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            showConfirmationDialog();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet),
                    Toast.LENGTH_LONG).show();
        }


    }

    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                EOATFragment.this);
        if (getFragmentManager() != null) {
            dialog.show(getFragmentManager(), "dialog");
        }
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            sendData();
        } else {
            submit_btn.setEnabled(true);
        }
    }

    @SuppressLint("InflateParams")
    private void sendData() {
        if (!dialog.isShowing()) {
            dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(eoatEntity));
        mobileRequestEntity.setEoatAbbrevationLabel("" + SPHelper.getSP(context, "eoatAbbrevationLabel"));
        mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "eoatAbbrevationLabel"));
        apiService.sendEoatForm(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    requireActivity().getSupportFragmentManager().popBackStackImmediate();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
                submit_btn.setEnabled(true);

            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
                submit_btn.setEnabled(true);

            }
        });


    }

    @SuppressLint("InflateParams")
    public void cameraActivity() {
        if (getBitmap() != null && getGetUri() != null) {
            ImageUtil.compressImage(context, getGetUri());
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setImage(getImagePath());
            imageEntity.setCreatedAt(getTime());
            String encodedImage = Utils.convertToBase64(getBitmap());
            itemsImageList.add(getImagePath());
            itemsImageListEncoded.add(encodedImage);
            if (itemsImageListEncoded.size() < MAX_PHOTOS) {
                showTakePictureAlert();
            } else {
                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
            }
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            final View rowView = inflater.inflate(R.layout.image_thumbnail, null);
            ImageView img_thumb = rowView.findViewById(R.id.img_thumb);
            img_thumb.setTag(itemsImageListEncoded.size());
            if (getBitmap() != null) {
                img_thumb.setImageBitmap(getBitmap());
                images_linearLayout.setVisibility(View.VISIBLE);
                images_linearLayout.addView(rowView);
            }
            img_thumb.setOnClickListener(v -> {
                int position = (Integer) v.getTag();
                showFullImage(position, itemsImageListEncoded);
            });
        } else
        {
            Toast.makeText(context,getString(R.string.cancel_Image),Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            String encodedImageSign = Utils.convertToBase64Sign(path);
            eoatEntity.setEngineerSignature(encodedImageSign);
            engiSignature_iv.setImageDrawable(sign);
            contractorSignatureCaptured = true;
        }
//        } else if (resultCode == Activity.RESULT_OK && requestCode == Utils.CAPTURE_IMAGE) {
//            CameraActivity activity = (CameraActivity) getActivity();
//            ImageUtil.compressImage(context, ((CameraActivity) requireActivity()).getCapturedImageURI());
//
//            ImageEntity imageEntity = new ImageEntity();
//            imageEntity.setImage(Objects.requireNonNull(activity).getCurrentPhotoPath());
//            imageEntity.setCreatedAt(activity.getDateTime());
//            InputStream is = null;
//            try {
//                is = context.getContentResolver().openInputStream(((CameraActivity) requireActivity()).getCapturedImageURI());
//            } catch (FileNotFoundException e) {
//                e.printStackTrace();
//            }
//            Bitmap ThumbImage = BitmapFactory.decodeStream(is);
//
//            String encodedImage = Utils.convertToBase64(ThumbImage);
//            itemsImageList.add(activity.getCurrentPhotoPath());
//            itemsImageListEncoded.add(encodedImage);
//
//
//            if (itemsImageListEncoded.size() < MAX_PHOTOS) {
//                showTakePictureAlert();
//            } else {
//                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
//            }
//
//            final String path = activity.getCurrentPhotoPath();
//            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//            final View rowView = inflater.inflate(R.layout.image_thumbnail, null);
//            ImageView img_thumb =  rowView.findViewById(R.id.img_thumb);
//            img_thumb.setTag(itemsImageListEncoded.size());
//            //  delete_image = (ImageView) rowView.findViewById(R.id.thumb1_del_iv);
////            Bitmap ThumbImage1=BitmapFactory.decodeFile(path);
//            if (ThumbImage != null) {
//                img_thumb.setImageBitmap(ThumbImage);
//                images_linearLayout.setVisibility(View.VISIBLE);
//                images_linearLayout.addView(rowView);
//            }
//            img_thumb.setOnClickListener(v -> {
//                int position = (Integer) v.getTag();
//                showFullImage(position, itemsImageListEncoded);
//            });
//
//        }

        super.onActivityResult(requestCode, resultCode, data);
    }

    private void showFullImage(int position, List<String> imageList) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageList);
        FragmentTransaction ft = requireActivity().getSupportFragmentManager()
                .beginTransaction();
        Fragment fragment = new FullViewFragment();
        bundle.putBoolean("is_single image_view", false);
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", true);
        fragment.setArguments(bundle);
        ft.replace(R.id.container, fragment);
        ft.addToBackStack(null);
        ft.commit();
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        RadioButton radioButton = group.findViewById(checkedId);

        // Create a Map to associate RadioButton IDs with their corresponding actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Define actions for each RadioButton
        actionsMap.put(R.id.penality_yes_rb, () -> {
            eoatEntity.setPenaltyApplicable(1);
            penality_ll.setVisibility(View.VISIBLE);
            double penaltyAmount = (estAmount * 0.1);
            penalityAmount_et.setText("" + penaltyAmount);
        });

        actionsMap.put(R.id.penality_no_rb, () -> {
            eoatEntity.setPenaltyApplicable(2);
            eoatEntity.setPenaltyAmount(0);
            penalityAmount_et.setText("");
            penality_ll.setVisibility(View.GONE);
        });

        actionsMap.put(R.id.penality_not_applicable_rb, () -> {
            eoatEntity.setPenaltyApplicable(3);
            eoatEntity.setPenaltyAmount(0);
            penalityAmount_et.setText("");
            penality_ll.setVisibility(View.GONE);
        });

        // Execute the action associated with the selected RadioButton
        Runnable action = actionsMap.get(radioButton.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected cases
            Toast.makeText(radioButton.getContext(), "Action not defined for this option", Toast.LENGTH_SHORT).show();
        }
    }


    private void showFRNameAddPopup(Context context, String winCode) {
        FragmentTransaction transaction = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
        AlertDailogForFRNameAddFragment dialog = AlertDailogForFRNameAddFragment.newInstance(
                context.getString(R.string.confirmation_message), winCode, true, 5, context, this);
        Bundle bundle = new Bundle();
        bundle.putString("wincode", winCode);
        bundle.putBoolean("isFromASN", false);
        bundle.putInt("type", 5);

        dialog.setArguments(bundle);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onFRNameConfirmation(boolean status) {
        if (status) {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getWorkData();
            } else {
                Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            }
        }
    }
}
