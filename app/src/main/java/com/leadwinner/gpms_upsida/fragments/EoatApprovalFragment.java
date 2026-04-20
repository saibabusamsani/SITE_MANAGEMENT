package com.leadwinner.gpms_upsida.fragments;

import static com.leadwinner.gpms_upsida.utils.Utils.showCustomeToast;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatEngiNameAdapter;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.EoatEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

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

/**
 * Created by Srinivasv on 3/23/2018.
 */

public class EoatApprovalFragment extends Fragment implements RadioGroup.OnCheckedChangeListener,
        View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener {

    View rootView;
    private Context context;
    private TextView workName_tv;
    private TextView winCode_tv;
    private TextView startDate_tv;
    private TextView endDate_tv;
    private TextView previousWorkPeriod_tv;
    private EditText hindrences_et;
    private EditText extensionDays;
    private EditText comment_tv;
    private ImageView engiSignature_iv;
    private TextView contractorName_tv;
    private EditText penalityAmount_et;
    private Spinner selectEmployee_spinner;
    private String work_name;
    private String winCode;
    private APIService apiService;
    private String workEndDate;
    private double estAmount;
    private TextView estimateAmount_tv;
    private List<EmployeNamesListEntity> employeeNamesList = null;
    private boolean engineerSignatureCaptured;
    private RadioButton penalityYes_rb;
    private RadioButton penalityNo_rb;
    private RadioButton penality_not_applicable_rb;
    private RadioButton provisional_rb;
    private RadioButton final_rb;
    private RadioButton verify_rb, approve_rb, reject_rb;
    private LinearLayout penality_ll;
    private ProgressDialog dialog;
    private EoatEntity eoatEntity;
    private TextView tv_submitted_by;
    private TextView select_tv;
    private Button submit_btn;
    private EditText recommendedExtensionDays;
    private TextView recommendedExtenionPeriodDate_tv;
    private EoatEntity sendingEoatEntity;
    private TextView previous_comments;
    private LinearLayout selectHindrance_ll;
    private String eoatRefNum;
    private TextView select_hindrance_tv;
    private LinearLayout images_linearLayout;
    private LinearLayout Maincontainer;
    private LinearLayout sign_comment_container;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.eoat_approval_form, container, false);
        context = getActivity();
        workName_tv = rootView.findViewById(R.id.work_name_tv);
        winCode_tv = rootView.findViewById(R.id.wincode_tv);
        startDate_tv = rootView.findViewById(R.id.start_date_tv);
        endDate_tv = rootView.findViewById(R.id.end_date_tv);
        previousWorkPeriod_tv = rootView.findViewById(R.id.work_peroid_tv);
        hindrences_et = rootView.findViewById(R.id.hindrences_et);
        extensionDays = rootView.findViewById(R.id.days_et);
        comment_tv = rootView.findViewById(R.id.comments_et);
        engiSignature_iv = rootView.findViewById(R.id.engi_signature_iv);
        penalityAmount_et = rootView.findViewById(R.id.penality_amount_et);
        EditText engineerName_et = rootView.findViewById(R.id.engineer_name_et);
        selectEmployee_spinner = rootView.findViewById(R.id.employee_employee_spinner);
        tv_submitted_by = rootView.findViewById(R.id.tv_submitted_by);
        select_tv = rootView.findViewById(R.id.select_tv);
        contractorName_tv = rootView.findViewById(R.id.contractor_name_tv);
        estimateAmount_tv = rootView.findViewById(R.id.estimate_amount_tv);
        penality_ll = rootView.findViewById(R.id.penality_ll);
        RadioGroup penality_rg = rootView.findViewById(R.id.penality_rg);
        penalityYes_rb = rootView.findViewById(R.id.penality_yes_rb);
        penalityNo_rb = rootView.findViewById(R.id.penality_no_rb);
        RadioGroup eoat_type_sp = rootView.findViewById(R.id.eoat_type_sp);
        provisional_rb = rootView.findViewById(R.id.provisional_rb);
        final_rb = rootView.findViewById(R.id.final_rb);
        penality_not_applicable_rb = rootView.findViewById(R.id.penality_not_applicable_rb);
        RadioGroup verify_and_approve_rg = rootView.findViewById(R.id.verify_and_approve_rg);
        verify_rb = rootView.findViewById(R.id.verify_rb);
        approve_rb = rootView.findViewById(R.id.approve_rb);
        reject_rb = rootView.findViewById(R.id.reject_rb);
        previous_comments = rootView.findViewById(R.id.previous_comments);
        selectHindrance_ll = rootView.findViewById(R.id.hindrance_ll);
        select_hindrance_tv = rootView.findViewById(R.id.select_hindrance_tv);
        images_linearLayout = rootView.findViewById(R.id.images_ll);
        Maincontainer = rootView.findViewById(R.id.container);
        sign_comment_container = rootView.findViewById(R.id.sign_comment_container);

        submit_btn = rootView.findViewById(R.id.submit_btn);
        recommendedExtensionDays = rootView.findViewById(R.id.recommended_extended_days_et);
        recommendedExtensionDays.requestFocus();
        recommendedExtenionPeriodDate_tv = rootView.findViewById(R.id.recommended_extension_work_peroid_date_tv);

        verify_and_approve_rg.setOnCheckedChangeListener(this);
        penality_rg.setOnCheckedChangeListener(this);
        eoat_type_sp.setOnCheckedChangeListener(this);
        engiSignature_iv.setOnClickListener(this);
        submit_btn.setOnClickListener(this);


        eoatEntity = new EoatEntity();

        work_name = requireArguments().getString("work_name");
        winCode = requireArguments().getString("win_code");
        estAmount = requireArguments().getDouble("estimateAmount");
        eoatRefNum = requireArguments().getString("refNum");
        ((MainActivity) context).setReferenceNumber(eoatRefNum);

        workName_tv.setText(work_name);
        winCode_tv.setText(winCode);
        estimateAmount_tv.setText(Utils.getAmount(estAmount));
        sendingEoatEntity = new EoatEntity();
        apiService = ApiUtils.getAPIService();
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        engineerName_et.setText(loginDetails.getEmployeeName());
        getData();
        Utils.checkModuleVisibility(context, (ViewGroup) rootView);
        return rootView;
    }

    private void getData() {
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, eoatRefNum);
        apiService.getEoatViewView(mobileRequestEntity).enqueue(new Callback<EoatEntity>() {
            @Override
            public void onResponse(@NonNull Call<EoatEntity> call, @NonNull Response<EoatEntity> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    eoatEntity = response.body();
                    if (eoatEntity != null) {
                        populateData();
                    } else {
                        Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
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
                }
            }

            @Override
            public void onFailure(@NonNull Call<EoatEntity> call, @NonNull Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    @SuppressLint("InflateParams")
    private void populateData() {
        workEndDate = DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(eoatEntity.getEndDate()));
        workName_tv.setText(work_name);
        winCode_tv.setText(winCode);
        estimateAmount_tv.setText(Utils.getAmount(estAmount));
        contractorName_tv.setText(DBUtils.getContractorName(context, winCode));
        Utils.addFileNumberUI(context, winCode, eoatEntity.getFileNumber(), (ViewGroup) rootView, 0, true, true, 2, new float[]{0.45f, 0.05f, 0.5f}, R.color.background);

        if (eoatEntity.isInitiatedByContractor()) {
            tv_submitted_by.setText(MessageFormat.format("{0}(Contractor)", eoatEntity.getContractorName()));
        } else if (!eoatEntity.isInitiatedByContractor()) {
            //todo createdby property should be replaced with submitedbyname- should change in server side
            tv_submitted_by.setText(MessageFormat.format("{0}({1})", eoatEntity.getCreatedBy(), eoatEntity.getCreatedByDesignation()));
        }
        startDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(eoatEntity.getStartDate())));
        endDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(eoatEntity.getEndDate())));
        previousWorkPeriod_tv.setText(MessageFormat.format("{0} Days", eoatEntity.getContractPeriod()));
        ArrayList<String> selectedHindrenceList = new ArrayList<>();
        for (int i = 0; i < eoatEntity.getReasonsArray().size(); i++) {
            selectedHindrenceList.add("\n" + (i + 1) + ")" + eoatEntity.getReasonsArray().get(i));
        }
        if (selectedHindrenceList.size() > 0) {
            hindrences_et.setEnabled(false);
            hindrences_et.setText(selectedHindrenceList.toString().replaceAll("\\[", "").replaceAll("]//", ""));
            hindrences_et.setVisibility(View.VISIBLE);
        }
        extensionDays.setText(MessageFormat.format("{0}", eoatEntity.getExtenstionPeriod()));
        if (eoatEntity.getExtensionPeriodApproved() != 0) {
            showApprovalBtns();
            recommendedExtensionDays.setText(MessageFormat.format("{0}", eoatEntity.getExtensionPeriodApproved()));
        } else {
            if (getArguments() != null && !getArguments().containsKey(getString(R.string.isFromEdit))) {
                sign_comment_container.setVisibility(View.GONE);
                showCustomeToast(context, context.getString(R.string.eoatWarning), Toast.LENGTH_LONG);
            } else {
                recommendedExtensionDays.setText(MessageFormat.format("{0}", eoatEntity.getExtenstionPeriod()));
            }
        }
        recommendedExtenionPeriodDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(eoatEntity.getExtendedDate())));
        setExtendedDate();
        if (eoatEntity.isPenaltyApplicable() == 1) {
            penalityYes_rb.setChecked(true);
            penalityAmount_et.setText(MessageFormat.format("{0}", eoatEntity.getPenaltyAmount()));
            penality_ll.setVisibility(View.VISIBLE);
            sendingEoatEntity.setPenaltyApplicable(1);
        } else if (eoatEntity.isPenaltyApplicable() == 2) {
            penalityNo_rb.setChecked(true);
            penalityAmount_et.setText(MessageFormat.format("{0}", eoatEntity.getPenaltyAmount()));
            penality_ll.setVisibility(View.GONE);
            sendingEoatEntity.setPenaltyApplicable(2);
        } else {
            penality_not_applicable_rb.setChecked(true);
            penalityAmount_et.setText(MessageFormat.format("{0}", eoatEntity.getPenaltyAmount()));
            penality_ll.setVisibility(View.GONE);
            sendingEoatEntity.setPenaltyApplicable(3);
        }
        if (eoatEntity.getTypeOfEoat() != 0) {
            if (eoatEntity.getTypeOfEoat() == 1) {
                provisional_rb.setChecked(true);
            } else {
                final_rb.setChecked(true);
            }
        }
        sendingEoatEntity.setEoatStatus(eoatEntity.getEoatStatus());
        previous_comments.setText(eoatEntity.getComments());
        recommendedExtensionDays.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                setExtendedDate();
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


//                double penality=Double.parseDouble(String.valueOf(penalityAmount_et.getText()));
                if (!penalityAmount_et.getText().toString().isEmpty() &&
                        Double.parseDouble(penalityAmount_et.getText().toString().replaceAll(",","")) > agreementPerc) {
                        penalityAmount_et.setTextColor(Color.RED);
                        penalityAmount_et.setError("Penalty Amount should not exceed 20% of Agreement Amount");
                } else {
                    penalityAmount_et.setTextColor(Color.BLACK);
                    penalityAmount_et.setError(null);

                }
            }
        });
        try {
            if (eoatEntity.getEoatImages() != null && !eoatEntity.getEoatImages().isEmpty()) {


                for (final String eoatImage : eoatEntity.getEoatImages()) {

                    LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                    final View rowView = inflater.inflate(R.layout.image_thumbnail, null);
                    ImageView img_thumb = rowView.findViewById(R.id.img_thumb);
                    Picasso.get().load(HttpHelper.IMAGE_URL + eoatImage)
                            .placeholder(R.drawable.ic_no_image)
                            .into(img_thumb);
                    images_linearLayout.setVisibility(View.VISIBLE);
                    images_linearLayout.addView(rowView);
                    final int position = images_linearLayout.indexOfChild(rowView);
                    img_thumb.setTag(position);
                    img_thumb.setOnClickListener(v -> {
                        int position1 = (Integer) v.getTag();
                        List<String> imageNamesList = new ArrayList<>();
                        imageNamesList.add(eoatEntity.getEoatImages().get(position1));
                        showFullImage(position1, imageNamesList);
                    });

                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        getEmployeeNameList();
        assigningHindrenceCB();
    }

    @SuppressLint("InflateParams")
    private void assigningHindrenceCB() {
        if (eoatEntity.getHindranceEntities().size() > 0) {
            selectHindrance_ll.setVisibility(View.VISIBLE);
            selectHindrance_ll.removeAllViews();
            selectHindrance_ll.requestFocus();
            for (int i = 0; i < eoatEntity.getHindranceEntities().size(); i++) {
                LayoutInflater inflater = LayoutInflater.from(context);
                View convertView = inflater.inflate(R.layout.hindrance_list_item_checkbox, null);
                AppCompatCheckBox checkBox = convertView.findViewById(R.id.hindrance_cb);
                TextView viewmore_btn = convertView.findViewById(R.id.view_more_btn);
                selectHindrance_ll.addView(convertView);
                checkBox.setText(eoatEntity.getHindranceEntities().get(i).getNatureOfHindrance());
                checkBox.setTag(R.string.hindrance_rn, eoatEntity.getHindranceEntities().get(i).getHindrenceReferenceNumber());
                final int finalI = i;
                checkBox.setChecked(true);
                checkBox.setEnabled(false);
                viewmore_btn.setOnClickListener(v -> {
                    Fragment fragment = new HinderanceViewFragment();
                    Bundle bundle1 = new Bundle();
                    bundle1.putString("id", eoatEntity.getHindranceEntities().get(finalI).getHindrenceReferenceNumber());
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

    public void showApprovalBtns() {
        if (getArguments() != null && getArguments().containsKey("isFromEdit")) {
            Maincontainer.setVisibility(View.GONE);
            sign_comment_container.setVisibility(View.VISIBLE);
        } else {
            disableViews();
            Maincontainer.setVisibility(View.VISIBLE);
            sign_comment_container.setVisibility(View.GONE);
            if (Utils.isApprovalFlowEnabled(context, Utils.MODULES.EOAT.name())) {
                ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.EOAT.name(), winCode, estAmount, Maincontainer, 1, "SUBMIT");
            }
        }
    }

    private void showFullImage(int position, List<String> imageList) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageList);
        FragmentTransaction ft = requireActivity().getSupportFragmentManager()
                .beginTransaction();
        Fragment fragment = new FullViewFragment();
        bundle.putBoolean("is_single image_view", true);
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        ft.replace(R.id.container, fragment);
        ft.addToBackStack(null);
        ft.commit();

    }

    @SuppressLint("SimpleDateFormat")
    private void setExtendedDate() {
        Calendar c;
        String dateInString = workEndDate;
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
        c = Calendar.getInstance();
        try {
            c.setTime(Objects.requireNonNull(sdf.parse(dateInString)));
        } catch (ParseException e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        if (!recommendedExtensionDays.getText().toString().trim().isEmpty()) {
            c.add(Calendar.DATE, Integer.parseInt(recommendedExtensionDays.getText().toString().trim()));    //14 dats add
            sdf = new SimpleDateFormat("dd MMM yyyy");
            Date resultdate = new Date(c.getTimeInMillis());
            sendingEoatEntity.setExtendedDate(resultdate.getTime());
            dateInString = sdf.format(resultdate);
            recommendedExtenionPeriodDate_tv.setText(MessageFormat.format("{0}", dateInString));
        } else {
            recommendedExtenionPeriodDate_tv.setText("");
        }
    }

    /**
     * Assigning Employee name  info to Spinner when he select designation in above spinner
     * *
     */
    private void getEmployeeNameList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            getEmployessToDropDown();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    public void getEmployessToDropDown() {

        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getEmployeesForEoat(mobileRequestEntity).enqueue(new Callback<List<EmployeNamesListEntity>>() {
            @Override
            public void onResponse(@NonNull Call<List<EmployeNamesListEntity>> call, @NonNull Response<List<EmployeNamesListEntity>> response) {
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    employeeNamesList = response.body();
                    if (employeeNamesList != null) {
                        populateEmployeeNamesList();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<EmployeNamesListEntity>> call, @NonNull Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    /*
     *   passing Emp names,id,designation to ArrayList. From arrayList we fetching info on Selected position assiging to variables
     *  toEmpName,toEmpdesignationName,employeeId
     * **/
    private void populateEmployeeNamesList() {
        final List<String> employeeIdList = new ArrayList<>();
        for (EmployeNamesListEntity entity : employeeNamesList) {
            employeeIdList.add(entity.getEmployeeDesignationId());
        }

        if (employeeIdList.size() > 1) {
            String selectedEmployeeId = employeeIdList.get(0);
            if (selectedEmployeeId != null) {
                eoatEntity.setNextApproverId(selectedEmployeeId);
            }
        }
        if (employeeNamesList.isEmpty()) {
            eoatEntity.setNextApproverId("");
        } else {
            employeeNamesList.size();
        }
        CustomSpinnerForEoatEngiNameAdapter engiNameAdapter = new CustomSpinnerForEoatEngiNameAdapter(context, employeeNamesList);
        selectEmployee_spinner.setAdapter(engiNameAdapter);
        selectEmployee_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                sendingEoatEntity.setNextApproverId(employeeIdList.get(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        // Map to associate RadioButton IDs with their corresponding actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Define actions for each RadioButton
        actionsMap.put(R.id.verify_rb, () -> {
            verify_rb.setButtonDrawable(R.drawable.ic_checkbox_check);
            approve_rb.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
            reject_rb.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
            select_tv.setVisibility(View.VISIBLE);
            selectEmployee_spinner.setVisibility(View.VISIBLE);
            sendingEoatEntity.setEoatStatus("VERIFIED");
        });

        actionsMap.put(R.id.approve_rb, () -> {
            approve_rb.setButtonDrawable(R.drawable.ic_checkbox_check);
            verify_rb.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
            reject_rb.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
            select_tv.setVisibility(View.GONE);
            selectEmployee_spinner.setVisibility(View.GONE);
            sendingEoatEntity.setEoatStatus("APPROVED");
        });

        actionsMap.put(R.id.reject_rb, () -> {
            verify_rb.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
            approve_rb.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
            reject_rb.setButtonDrawable(R.drawable.ic_checkbox_check);
            select_tv.setVisibility(View.GONE);
            selectEmployee_spinner.setVisibility(View.GONE);
            sendingEoatEntity.setEoatStatus("REJECTED");
        });

        actionsMap.put(R.id.penality_yes_rb, () -> {
            penality_ll.setVisibility(View.VISIBLE);
            sendingEoatEntity.setPenaltyApplicable(1);
            penalityAmount_et.setText(MessageFormat.format("{0}", eoatEntity.getPenaltyAmount()));
        });

        actionsMap.put(R.id.penality_no_rb, () -> {
            penality_ll.setVisibility(View.GONE);
            sendingEoatEntity.setPenaltyApplicable(2);
            sendingEoatEntity.setPenaltyAmount(0);
        });

        actionsMap.put(R.id.penality_not_applicable_rb, () -> {
            penality_ll.setVisibility(View.GONE);
            sendingEoatEntity.setPenaltyApplicable(3);
            sendingEoatEntity.setPenaltyAmount(0);
        });

        actionsMap.put(R.id.provisional_rb, () -> {
            sendingEoatEntity.setTypeOfEoat(1);
        });

        actionsMap.put(R.id.final_rb, () -> {
            sendingEoatEntity.setTypeOfEoat(2);
        });

        // Execute the action associated with the selected RadioButton
        Runnable action = actionsMap.get(checkedId);
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected cases
            Toast.makeText(group.getContext(), "Action not defined for this option", Toast.LENGTH_SHORT).show();
        }
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        // Map to associate View IDs with their corresponding actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Define actions for each View ID
        actionsMap.put(R.id.submit_btn, this::validateData);

        actionsMap.put(R.id.engi_signature_iv, () -> {
            Intent intent = new Intent(context, SignatureActivity.class);
            startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
        });

        // Execute the action associated with the clicked View
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected View IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }


    @SuppressLint("SimpleDateFormat")
    private void validateData() {
        sendingEoatEntity.setWinCode(winCode);
        if (recommendedExtensionDays.getText().toString().isEmpty() || Integer.parseInt(recommendedExtensionDays.getText().toString()) == 0) {
            Toast.makeText(context, "Extension period minimum 1day", Toast.LENGTH_SHORT).show();
            return;
        }

        Date extendedDate = null;
        try {
            extendedDate = new SimpleDateFormat("dd MMM yyyy").parse(recommendedExtenionPeriodDate_tv.getText().toString());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        Date dateTime = new Date();
        if (Objects.requireNonNull(extendedDate).before(dateTime)) {
            Toast.makeText(context, getString(R.string.eoat_days_invalid), Toast.LENGTH_SHORT).show();
            return;
        }

        if (eoatEntity.isPenaltyApplicable() == 1) {
            penalityAmount_et.getText().toString();
            if (!penalityAmount_et.getText().toString().isEmpty() && Double.parseDouble(penalityAmount_et.getText().toString().replaceAll(",","")) != 0) {
                double agreementPerc = Utils.calculatePercentage(((MainActivity) context).getAgreementAmount(), 20.0);
                if (Double.parseDouble(penalityAmount_et.getText().toString().replaceAll(",","")) > agreementPerc) {
                    Toast.makeText(context, "Penalty Amount should not exceed 20% of Agreement Amount", Toast.LENGTH_SHORT).show();
                    return;
                }
                eoatEntity.setPenaltyAmount(Double.parseDouble(penalityAmount_et.getText().toString().replaceAll(",","")));
                sendingEoatEntity.setPenaltyAmount(eoatEntity.getPenaltyAmount());
            } else {
                penalityAmount_et.setError("Please enter penality Amount");
                return;
            }
        } else {
            eoatEntity.setPenaltyAmount(0);
        }
        if (!engineerSignatureCaptured) {
            Toast.makeText(getActivity(), getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }

        sendingEoatEntity.setExtensionPeriodApproved(Integer.parseInt(recommendedExtensionDays.getText().toString()));
        sendingEoatEntity.setReferenceNumber(eoatEntity.getReferenceNumber());
        if (!comment_tv.getText().toString().isEmpty()) {
            sendingEoatEntity.setComments(comment_tv.getText().toString());
        } else {
            sendingEoatEntity.setComments("-");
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
                EoatApprovalFragment.this);
        assert getFragmentManager() != null;
        dialog.show(getFragmentManager(), "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            if (!sendingEoatEntity.getEoatStatus().equals("VERIFIED")) {
                sendingEoatEntity.setNextApproverId(null);
            }
            sendData();
        } else {
            submit_btn.setEnabled(true);
        }
    }


    private void sendData() {
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(sendingEoatEntity));
        apiService.updatingEoat(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    Toast.makeText(context,
                            context.getString(R.string.eoat_updated), Toast.LENGTH_SHORT)
                            .show();
                    requireActivity().getSupportFragmentManager().popBackStackImmediate();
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
                submit_btn.setEnabled(true);

            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
                submit_btn.setEnabled(true);

            }
        });
    }

    public void disableViews() {
        extensionDays.setEnabled(false);
        recommendedExtensionDays.setEnabled(false);
        penalityAmount_et.setEnabled(false);
        penalityYes_rb.setEnabled(false);
        penalityNo_rb.setEnabled(false);
        penality_not_applicable_rb.setEnabled(false);
        provisional_rb.setEnabled(false);
        final_rb.setEnabled(false);
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            String encodedImageSign = Utils.convertToBase64Sign(path);
            sendingEoatEntity.setEngineerSignature(encodedImageSign);
            engiSignature_iv.setImageDrawable(sign);
            engineerSignatureCaptured = true;
        }

        super.onActivityResult(requestCode, resultCode, data);
    }

}
