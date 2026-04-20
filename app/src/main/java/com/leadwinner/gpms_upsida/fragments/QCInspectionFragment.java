package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.CameraX.CommonCamera;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.dao.ContractorDAO;
import com.leadwinner.gpms_upsida.dao.QCChecklistDAO;
import com.leadwinner.gpms_upsida.dao.QCInspectionDAO;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCChecklistEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.QcInspectionAPiCall;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class QCInspectionFragment extends Fragment implements View.OnClickListener,
        DatePickerDialog.OnDateSetListener,
        FragmentAlertDialog.ConfirmSubmissionListener, AdapterView.OnItemSelectedListener, RadioGroup.OnCheckedChangeListener,
        CommonCamera {

    private static final int MAX_PHOTOS = 3;
    LinearLayout Maincontainer;
    View view;
    String encodeFileToBase64Binary;
    String fileExtension = null;
    String path = null;
    private TextView workName_tv;
    private TextView workTypeName_tv;
    private TextView inspectionDate_tv;
    private TextView pictureCount_tv;
    private TextView inspectionHeader_tv;
    private TextView enggDesignation_tv;
    private TextView msg_tv;
    private View divider;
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
    private LinearLayout imageThumb_ll;
    private FlowLayout uploadedFiles_fl;
    private EditText chainageEt;
    private EditText frequencyTestEt;
    private EditText name_et, comments_et, contractorName_et, enggName_et;
    private RadioButton statusPass_rb, statusFail_rb;
    private Button submit_btn;
    private int pictureCount;
    private boolean enggSignatureCaptured;
    private Date inspectionDate;
    private String winCode;
    private String range;
    private String description;
    private QCInspectionEntity qcInspectionEntity;
    private List<ImageEntity> imageList;
    private List<QCInspectionDocumentEntity> documentList;
    private List<QCChecklistEntity> checklistsFromDb;
    private GPMSApplication application;
    private Context context;
    private LinearLayout qc_ll;
    private Uri getUri;
    private String imagePath;
    private Bitmap bitmap;
    private ArrayList<String> typeOfWorks;
    private long time;

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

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

    @SuppressLint("CutPasteId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.qc_inspection, container, false);
        Spinner testTypes_sp = rootView.findViewById(R.id.test_type_sp);
        workName_tv = rootView.findViewById(R.id.work_name_tv);
        TextView chainageTv = rootView.findViewById(R.id.chainageTv);
        workTypeName_tv = rootView.findViewById(R.id.inspection_header_tv);
        chainageEt = rootView.findViewById(R.id.chainageEt);
        frequencyTestEt = rootView.findViewById(R.id.frequencyTestEt);
        inspectionDate_tv = rootView.findViewById(R.id.inspection_date_tv);
        qc_ll = rootView.findViewById(R.id.qc_ll);
        name_et = rootView.findViewById(R.id.name_et);

        Maincontainer = rootView.findViewById(R.id.layout_root);

        imageThumb_ll = rootView.findViewById(R.id.image_thumb_ll);
        uploadedFiles_fl = rootView.findViewById(R.id.uploaded_files_fl);
        thumb1_iv = rootView.findViewById(R.id.thumb1_iv);
        thumb2_iv = rootView.findViewById(R.id.thumb2_iv);
        thumb3_iv = rootView.findViewById(R.id.thumb3_iv);
        thumb4_iv = rootView.findViewById(R.id.thumb4_iv);
        thumb5_iv = rootView.findViewById(R.id.thumb5_iv);

        thumb1Del_iv = rootView.findViewById(R.id.thumb1_del_iv);
        thumb2Del_iv = rootView.findViewById(R.id.thumb2_del_iv);
        thumb3Del_iv = rootView.findViewById(R.id.thumb3_del_iv);
        thumb4Del_iv = rootView.findViewById(R.id.thumb4_del_iv);
        thumb5Del_iv = rootView.findViewById(R.id.thumb5_del_iv);
        ImageView takePicture_iv = rootView.findViewById(R.id.take_picture_iv);

        TextView upload_tv = rootView.findViewById(R.id.upload_tv);
        msg_tv = rootView.findViewById(R.id.msg_tv);
        RadioGroup status_rg = rootView.findViewById(R.id.status_rg);
        statusPass_rb = rootView.findViewById(R.id.status_pass_rb);
        statusFail_rb = rootView.findViewById(R.id.status_fail_rb);
        comments_et = rootView.findViewById(R.id.comments_et);
        enggSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
        contractorSignature_iv = rootView.findViewById(R.id.contractor_signature_iv);
        pictureCount_tv = rootView.findViewById(R.id.picture_count_tv);
        contractorName_et = rootView.findViewById(R.id.contractor_name_et);
        enggName_et = rootView.findViewById(R.id.engg_name_et);
        inspectionHeader_tv = rootView.findViewById(R.id.inspection_header_tv);
        enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
        divider = rootView.findViewById(R.id.header_divider);
        submit_btn = rootView.findViewById(R.id.submit_btn);


        context = getActivity();
        LocationAlertUtils.showLocationAlert(context);

        inspectionDate = new Date();
        winCode = requireArguments().getString("win_code");
        typeOfWorks=requireArguments().getStringArrayList("typeOfworks");
        application = (GPMSApplication) requireActivity().getApplication();
        qcInspectionEntity = new QCInspectionEntity();
        qcInspectionEntity.setStatus(1);
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.qc_inspection));
        imageList = new ArrayList<>();
        inspectionDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(inspectionDate));

        if (Utils.getLoginDetails(context) != null &&
                !(Utils.isAdmin(context) || Utils.isSuperAdmin(context))) {
            populateData();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
        }


        ArrayAdapter adapter = ArrayAdapter.createFromResource(context, R.array.qc_inspection_test_types, R.layout.spinner_item);
        testTypes_sp.setAdapter(adapter);
        testTypes_sp.getBackground().setColorFilter(context.getResources()
                .getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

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

        testTypes_sp.setOnItemSelectedListener(this);
        status_rg.setOnCheckedChangeListener(this);
        upload_tv.setOnClickListener(this);
        inspectionDate_tv.setOnClickListener(this);
        takePicture_iv.setOnClickListener(this);
        enggSignature_iv.setOnClickListener(this);
        contractorSignature_iv.setOnClickListener(this);
        submit_btn.setOnClickListener(this);
        chainageTv.setText(MessageFormat.format("{0} \n( Note*: Max characters limit is 25 ) : ", context.getString(R.string.chainage)));
        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
            comments_et.setVisibility(View.GONE);
        } else {
            comments_et.setVisibility(View.VISIBLE);
        }
//        chainageEt.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                String str=chainageEt.getText().toString();
//                int textLength=chainageEt.getText().length();
//                if (textLength == 3) {
//                    if (!str.contains("/")) {
//                        chainageEt.setText(new StringBuilder(chainageEt.getText().toString()).insert(str.length() - 1, "+").toString());
//                        chainageEt.setSelection(chainageEt.getText().length());
////                        str+="+";
////                        chainageEt.setText(str);
////                        chainageEt.setSelection(str.length());
//                    }
//                }
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//
//            }
//        });
        application = (GPMSApplication) requireActivity().getApplication();
        return rootView;
    }
    @SuppressLint("InflateParams")
    private void populateData() {
        workName_tv.setText(WorkDAO.getWorkNameFromWorkId(context,winCode));
        String workTypeMap = WorkDAO.getMainCategory(winCode, context);
        workTypeName_tv.setText(workTypeMap);
        checklistsFromDb = QCChecklistDAO.loadAllChecklist(workTypeMap, typeOfWorks, context);
        if (checklistsFromDb != null && !checklistsFromDb.isEmpty()) {
            inspectionHeader_tv.setVisibility(View.VISIBLE);
            divider.setVisibility(View.VISIBLE);
            for (int i = 0; i < checklistsFromDb.size(); i++) {
                LayoutInflater inflater = LayoutInflater.from(context);
                View convertView = inflater.inflate(R.layout.qc_inspection_checklist_item, null);
                TextView tv_checklist =  convertView.findViewById(R.id.checklist);
                TextView yes_tv =  convertView.findViewById(R.id.yes_tv);
                TextView no_tv =  convertView.findViewById(R.id.no_tv);
                TextView unsure_tv =  convertView.findViewById(R.id.unsure_tv);
                TextView rangeTv=convertView.findViewById(R.id.rangeTv);
                EditText rangeEt=convertView.findViewById(R.id.rangeEt);
                TextView descriptionTv=convertView.findViewById(R.id.description_tv);
                EditText descriptionEt=convertView.findViewById(R.id.description_et);
                LinearLayout range_ll=convertView.findViewById(R.id.range_ll);
                LinearLayout description_ll=convertView.findViewById(R.id.description_ll);
                ConstraintLayout expanableView=convertView.findViewById(R.id.expandableView);
                CardView cardView=convertView.findViewById(R.id.card_view);
                tv_checklist.setOnClickListener(v -> {
                    if(expanableView.getVisibility()==View.GONE)
                    {
                        TransitionManager.beginDelayedTransition(cardView,new AutoTransition());
//                            tv_checklist.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_keyboard_arrow_down_24, 0);
                        expanableView.setVisibility(View.VISIBLE);
                    }
                    else {
                        TransitionManager.beginDelayedTransition(cardView,new AutoTransition());
//                            tv_checklist.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_keyboard_arrow_up_24, 0);
                        expanableView.setVisibility(View.GONE);
                    }
                });
                rangeTv.setText(MessageFormat.format("{0} \n( Note*: Max characters limit is 50 ) : ", context.getString(R.string.range)));
                descriptionTv.setText(MessageFormat.format("{0} \n( Note*: Max characters limit is 500 ) : ", context.getString(R.string.actual_value_received)));
                qc_ll.addView(convertView, qc_ll.getChildCount());
                yes_tv.setTag(checklistsFromDb.get(i));
                no_tv.setTag(checklistsFromDb.get(i));
                unsure_tv.setTag(checklistsFromDb.get(i));
                final int finalI= i;
                final View myView = convertView;

                tv_checklist.setText(checklistsFromDb.get(i).getQuestion());
                checklistsFromDb.get(i).setQuestion(checklistsFromDb.get(i).getQuestion());
                Log.w("aaa", checklistsFromDb.get(i).getQuestion());
                yes_tv.setOnClickListener(v -> {

                    View vv = v.findViewWithTag(v.getTag());
                    TextView yes_tv1 =  vv.findViewById(R.id.yes_tv);
                    range=rangeEt.getText().toString();
                    description=descriptionEt.getText().toString();
                    checklistsFromDb.get(finalI).setRange(range);
                    checklistsFromDb.get(finalI).setRemarks(description);
                    yes_tv1.setBackgroundColor(context.getResources().getColor(R.color.green_dark));
                    yes_tv1.setTextColor(context.getResources().getColor(R.color.white));

                    TextView no_tv1 =  myView.findViewById(R.id.no_tv);
                    no_tv1.setBackgroundColor(context.getResources().getColor(R.color.white));
                    no_tv1.setTextColor(context.getResources().getColor(R.color.black));

                    TextView unsure_tv1 =  myView.findViewById(R.id.unsure_tv);
                    unsure_tv1.setBackgroundColor(context.getResources().getColor(R.color.white));
                    unsure_tv1.setTextColor(context.getResources().getColor(R.color.black));
                    range_ll.setVisibility(View.VISIBLE);
                    description_ll.setVisibility(View.VISIBLE);
                    checklistsFromDb.get(finalI).setStatus(Utils.CHECKLIST_CHECKED);
                });

                no_tv.setOnClickListener(v -> {
                    View vv = v.findViewWithTag(v.getTag());
                    TextView no_tv12 =  vv.findViewById(R.id.no_tv);
                    range=rangeEt.getText().toString();
                    description=descriptionEt.getText().toString();
                    checklistsFromDb.get(finalI).setRange(range);
                    checklistsFromDb.get(finalI).setRemarks(description);
                    no_tv12.setBackgroundColor(context.getResources().getColor(R.color.red));
                    no_tv12.setTextColor(context.getResources().getColor(R.color.white));

                    TextView yes_tv12 =  myView.findViewById(R.id.yes_tv);
                    yes_tv12.setBackgroundColor(context.getResources().getColor(R.color.white));
                    yes_tv12.setTextColor(context.getResources().getColor(R.color.black));

                    range_ll.setVisibility(View.VISIBLE);
                    description_ll.setVisibility(View.VISIBLE);
                    TextView unsure_tv12 =  myView.findViewById(R.id.unsure_tv);
                    unsure_tv12.setBackgroundColor(context.getResources().getColor(R.color.white));
                    unsure_tv12.setTextColor(context.getResources().getColor(R.color.black));
                    checklistsFromDb.get(finalI).setStatus(Utils.CHECKLIST_UNCHECKED);
                });
                unsure_tv.setOnClickListener(v -> {
                    View vv = v.findViewWithTag(v.getTag());
                    TextView unsure_tv13 = vv.findViewById(R.id.unsure_tv);
                    unsure_tv13.setBackgroundColor(context.getResources().getColor(R.color.yellow));
                    unsure_tv13.setTextColor(context.getResources().getColor(R.color.white));
                    range_ll.setVisibility(View.GONE);
                    description_ll.setVisibility(View.GONE);
                    TextView yes_tv13 = myView.findViewById(R.id.yes_tv);
                    yes_tv13.setBackgroundColor(context.getResources().getColor(R.color.white));
                    yes_tv13.setTextColor(context.getResources().getColor(R.color.black));

                    TextView no_tv13 = myView.findViewById(R.id.no_tv);
                    no_tv13.setBackgroundColor(context.getResources().getColor(R.color.white));
                    no_tv13.setTextColor(context.getResources().getColor(R.color.black));
                    checklistsFromDb.get(finalI).setStatus(Utils.CHECKLIST_NA);
                });
            }


            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
                view = CreateApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.QC_INSPECTION.name(), winCode, 0,  Maincontainer, 2, "SUBMIT");
            }
        } else {
            msg_tv.setText(getString(R.string.no_checklist));
            msg_tv.setVisibility(View.VISIBLE);
        }

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (loginDetails != null) {
            enggName_et.setText(String.format("%s", loginDetails.getEmployeeName()));
            enggDesignation_tv.setText(loginDetails.getDesignation());
            qcInspectionEntity.setEmployeeId(loginDetails.getEmployeeDesignationId());
        }

        @SuppressLint("Recycle")
//        Cursor workCursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_WORK_ORDER,
//                new String[]{Work.CONTRACTOR_ID}, Work.WORK_ID + "=?", new String[]{winCode}, null);
        String contractorCode = GPMSRoomDataBase.getDatabase(context).workDAO().getContractorCode(winCode);
        if (contractorCode != null) {
            Log.w("InspFrag", "cnrtId : " + contractorCode + "\ncnrt name : " + ContractorDAO.loadContractorName(context, contractorCode));
            contractorName_et.setText(ContractorDAO.loadContractorName(context, contractorCode));
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        qcInspectionEntity.setTestType((String) parent.getItemAtPosition(position));
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Intent intent = new Intent(getActivity(), SignatureActivity.class);
        switch (v.getId()) {
            case R.id.upload_tv:
                showFileChooser();
                break;

            case R.id.inspection_date_tv:
                FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
                getDatePicker(inspectionDate, transaction);
                break;

            case R.id.take_picture_iv:
                if (pictureCount < MAX_PHOTOS) {
                    openCamera("MEASUREMENT_IMAGE");
                } else {
                    Toast.makeText(context,
                            getString(R.string.max_photo_limit),
                            Toast.LENGTH_LONG).show();
                }
                break;

            case R.id.thumb1_iv:
                showFullImage(0);
                break;

            case R.id.thumb2_iv:
                showFullImage(1);
                break;

            case R.id.thumb3_iv:
                showFullImage(2);
                break;

            case R.id.thumb4_iv:
                showFullImage(3);
                break;

            case R.id.thumb5_iv:
                showFullImage(4);
                break;

            case R.id.thumb1_del_iv:
                imageList.remove(0);
                moveImages(0);
                break;

            case R.id.thumb2_del_iv:
                imageList.remove(1);
                moveImages(1);
                break;

            case R.id.thumb3_del_iv:
                imageList.remove(2);
                moveImages(2);
                break;

            case R.id.thumb4_del_iv:
                imageList.remove(3);
                moveImages(3);
                break;

            case R.id.thumb5_del_iv:
                imageList.remove(4);
                moveImages(4);
                break;

            case R.id.engg_signature_iv:
                startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;

            case R.id.contractor_signature_iv:
                startActivityForResult(intent, Utils.CAPTURE_CONTRACTOR_SIGNATURE);
                break;

            case R.id.submit_btn:
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
                        ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData(winCode, Utils.MODULES.QC_INSPECTION.name(), context, comments_et);
                        if (approvalFlowSubmissionEntity != null) {
                            qcInspectionEntity.setNextApproverEmployeeId(approvalFlowSubmissionEntity.getNextApproverEmployeeId());
                            qcInspectionEntity.setComments(approvalFlowSubmissionEntity.getComments());
                            validateEntries();
                        }

                    } else {
                        validateEntries();
                    }
                } else if (!NetworkConnectivityUtils.checkForNetworkConnectivity(context) && Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
                    ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData(winCode, Utils.MODULES.QC_INSPECTION.name(), context, comments_et);
                    qcInspectionEntity.setNextApproverEmployeeId(Objects.requireNonNull(approvalFlowSubmissionEntity).getNextApproverEmployeeId());
                    qcInspectionEntity.setComments(approvalFlowSubmissionEntity.getComments());
                    validateEntries();
                } else if (!NetworkConnectivityUtils.checkForNetworkConnectivity(context) && !Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
                    validateEntries();
                }

                break;
        }
    }

    private void showFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);

        intent.setType("*/*");
        try {
            startActivityForResult(intent, Utils.UPLOAD_FILE);
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(context, "Please install a File Manager.",
                    Toast.LENGTH_SHORT).show();
        }
    }

 public static String getFileNameFromUri(Context context, Uri uri) {
     String result = null;
     if (uri.getScheme().equals("content")) {
         Cursor cursor = context.getContentResolver().query(uri, null, null, null, null);
         try {
             if (cursor != null && cursor.moveToFirst()) {
                 result = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
             }
         } finally {
             if (cursor != null) cursor.close();
         }
     }
     if (result == null) {
         result = uri.getPath();
         int cut = result.lastIndexOf('/');
         if (cut != -1) {
             result = result.substring(cut + 1);
         }
     }
     return result;
 }

    private void showFullImage(int position) {
        ArrayList<String> imageNamesList = new ArrayList<>(imageList.size());
        for (ImageEntity entity : imageList) {
            imageNamesList.add(entity.getImage());
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", imageNamesList);
        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", true);
        fragment.setArguments(bundle);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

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
    @Override
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.QC_INSPECTION.name());
        cameraFrament.setCurrentFragment(this);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.add(R.id.container, cameraFrament);
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.commit();
    }
//    private void dispatchTakePictureIntent(String imageName) {
//        PackageManager packageManager = context.getPackageManager();
//        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY)) {
//            Toast.makeText(context, getString(R.string.no_camera),
//                    Toast.LENGTH_SHORT).show();
//            return;
//        }
//        if (Build.VERSION.SDK_INT >= 24) {
//            try {
//                Method m = StrictMode.class.getMethod(getString(R.string.disableDeathOnFileUriExposure));
//                m.invoke(null);
//            } catch (Exception e) {
//                Log.e(Utils.EXCEPTION, e.toString());
//            }
//        }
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
    @Override
    public void cameraActivity() {
        if(getGetUri()!=null && getImagePath()!=null) {
            ImageUtil.compressImage(context, getGetUri());
            pictureCount++;
            if(getBitmap()!=null)
            {
                setThumb(bitmap);
            }
            ImageEntity imageEntity=new ImageEntity();
            imageEntity.setImage(Utils.convertToBase64(getBitmap()));
            imageEntity.setCreatedAt(getTime());
            Location location=((MainActivity) context).getLastLocation();
            if(location !=null)
            {
                imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            }
            if (imageList == null) {
                imageList = new ArrayList<>();
            }
            imageList.add(imageEntity);
            showImageCount();
            if (pictureCount < MAX_PHOTOS) {
                showTakePictureAlert();
            } else {
                Toast.makeText(context,
                        getString(R.string.max_photo_limit),
                        Toast.LENGTH_LONG).show();
            }
        }else {
            Toast.makeText(context,getString(R.string.cancel_Image),Toast.LENGTH_SHORT).show();
        }
    }

    @SuppressLint("InflateParams")
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
//                case Utils.CAPTURE_IMAGE:
//                    CameraActivity activity = (CameraActivity) getActivity();
//                    ImageUtil.compressImage(context, ((CameraActivity) requireActivity()).getCapturedImageURI());
//                    pictureCount++;
//                    InputStream is = null;
//                    try {
//                        is = context.getContentResolver().openInputStream(((CameraActivity) requireActivity()).getCapturedImageURI());
//                    } catch (FileNotFoundException e) {
//                        e.printStackTrace();
//                    }
//                    Bitmap thumbImage = BitmapFactory.decodeStream(is);
//                    setThumb(thumbImage);
//                    ImageEntity imageEntity = new ImageEntity();
//                    imageEntity.setImage(Utils.convertToBase64(thumbImage));
//                    imageEntity.setCreatedAt(Objects.requireNonNull(activity).getDateTime());
//                    Location location = activity.getLocation();
//                    if (location != null) {
//                        imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
//                    }
//
//                    if (imageList == null) {
//                        imageList = new ArrayList<>();
//                    }
//                    imageList.add(imageEntity);
//                    showImageCount();
//                    if (pictureCount < MAX_PHOTOS) {
//                        showTakePictureAlert();
//                    } else {
//                        Toast.makeText(context,
//                                getString(R.string.max_photo_limit),
//                                Toast.LENGTH_LONG).show();
//                    }
//                    break;

                case Utils.CAPTURE_ENGG_SIGNATURE:
                    String enggPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                    Drawable enggSign = Drawable.createFromPath(enggPath);
                    String enggEncoded = Utils.convertToBase64Sign(enggPath);
                    qcInspectionEntity.setInspectorSignature(enggEncoded);
                    enggSignature_iv.setImageDrawable(enggSign);
                    enggSignatureCaptured = true;
                    break;

                case Utils.CAPTURE_CONTRACTOR_SIGNATURE:
                    String contractorPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                    Drawable contractorSign = Drawable.createFromPath(contractorPath);
                    String encodedImageSign = Utils.convertToBase64Sign(contractorPath);
                    qcInspectionEntity.setContractorSignature(encodedImageSign);
                    contractorSignature_iv.setImageDrawable(contractorSign);
                    break;
//case Utils.UPLOAD_FILE:
//    Uri uri = data.getData();
//    try {
//        path = PathUtil.getPath(context, uri);
//    } catch (URISyntaxException e) {
//        e.printStackTrace();
//    }
//
//
//    if (documentList == null) {
//        documentList = new ArrayList<>();
//    } else {
//        documentList.clear();
//        uploadedFiles_fl.removeAllViews();
//    }
//
//    if (path != null) {
//        QCInspectionDocumentEntity documentEntity = new QCInspectionDocumentEntity();
//        File file = new File(path);
//        encodeFileToBase64Binary = encodeFileToBase64Binary(file);
//        documentEntity.setName(encodeFileToBase64Binary);
//
//        String fileName = path.substring(path.lastIndexOf("/") + 1);
//        fileExtension = fileName.substring(fileName.lastIndexOf(".") + 1);
//        documentEntity.setFileExtension(fileExtension);
//
//        documentList.add(documentEntity);
//        TextView uploadedFileName = (TextView) LayoutInflater.from(context).inflate(R.layout.outbox_text_item, null);
//        uploadedFileName.setText(MessageFormat.format("{0} ;  ", fileName));
//        uploadedFiles_fl.addView(uploadedFileName);
//        Toast.makeText(context, "File uploaded successfully", Toast.LENGTH_SHORT).show();
//
//    } else {
//        Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
//    }
//    break;

                case Utils.UPLOAD_FILE:
                    Uri uri = data.getData();
                    if (documentList == null) {
                        documentList = new ArrayList<>();
                    } else {
                        documentList.clear();
                        uploadedFiles_fl.removeAllViews();
                    }
                    if (uri != null) {
                        try {
                            InputStream inputStream = context.getContentResolver().openInputStream(uri);
                            byte[] bytes = new byte[inputStream.available()];
                            inputStream.read(bytes);
                            inputStream.close();
                            String base64 = Base64.encodeToString(bytes, Base64.NO_WRAP);

                            QCInspectionDocumentEntity documentEntity = new QCInspectionDocumentEntity();
                            documentEntity.setName(base64);

                            String fileName = getFileNameFromUri(context, uri);
                            String fileExtension = fileName.substring(fileName.lastIndexOf(".") + 1);
                            documentEntity.setFileExtension(fileExtension);

                            documentList.add(documentEntity);
                            TextView uploadedFileName = (TextView) LayoutInflater.from(context).inflate(R.layout.outbox_text_item, null);
                            uploadedFileName.setText(MessageFormat.format("{0} ;  ", fileName));
                            uploadedFiles_fl.addView(uploadedFileName);
                            Toast.makeText(context, "File uploaded successfully", Toast.LENGTH_SHORT).show();
                        } catch (Exception e) {
                            Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
                    }
                    break;

            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private String encodeFileToBase64Binary(File yourFile) {
        int size = (int) yourFile.length();
        byte[] bytes = new byte[size];
        try {
            BufferedInputStream buf = new BufferedInputStream(new FileInputStream(yourFile));
            buf.read(bytes, 0, bytes.length);
            buf.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return Base64.encodeToString(bytes, Base64.NO_WRAP);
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
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.picture_alert));
        builder.setPositiveButton(getString(android.R.string.yes),
                (dialog, which) -> {
                    openCamera("QC_INSPECTION_IMAGE");
                    dialog.dismiss();

                });
        builder.setNegativeButton(getString(android.R.string.no),
                (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void setThumb(Bitmap image) {
        switch (pictureCount) {
            case 1:
                thumb1_iv.setImageBitmap(image);
                thumb1Del_iv.setVisibility(View.VISIBLE);
                break;

            case 2:
                thumb2_iv.setImageBitmap(image);
                thumb2Del_iv.setVisibility(View.VISIBLE);
                break;

            case 3:
                thumb3_iv.setImageBitmap(image);
                thumb3Del_iv.setVisibility(View.VISIBLE);
                break;

            case 4:
                thumb4_iv.setImageBitmap(image);
                thumb4Del_iv.setVisibility(View.VISIBLE);
                break;

            case 5:
                thumb5_iv.setImageBitmap(image);
                thumb5Del_iv.setVisibility(View.VISIBLE);
                break;

            default:
                break;
        }
    }

    private void getDatePicker(Date date, FragmentTransaction transaction) {
        DatePickerFragment picker;
        if (date != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            int day = c.get(Calendar.DATE);
            int month = c.get(Calendar.MONTH);
            int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack(this);
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        } else {
            picker = new DatePickerFragment();
            picker.setCallBack(this);
        }
        picker.show(transaction, "dialog");
    }

    @Override
    public void onDateSet(DatePicker view, int year, int monthOfYear,
                          int dayOfMonth) {

        Calendar c = Calendar.getInstance();
        c.set(year, monthOfYear, dayOfMonth);
        inspectionDate = c.getTime();
        Date date2 = Calendar.getInstance().getTime();
        if (inspectionDate.after(date2)) {
            Toast.makeText(context, R.string.select_proper_date, Toast.LENGTH_SHORT).show();
            FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
            getDatePicker(inspectionDate, transaction);
        } else {
            String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(inspectionDate);
            inspectionDate_tv.setText(date_str);
        }
    }

    private void validateEntries() {
        String name = name_et.getText().toString();
        String comments = comments_et.getText().toString();
        String chainage=chainageEt.getText().toString();
        String frequencyTest=frequencyTestEt.getText().toString();
        qcInspectionEntity.setChainageNumber(chainage);
        if (Validation.isValidText(name)) {
            qcInspectionEntity.setName(name);
        } else {
            Toast.makeText(getActivity(), getString(R.string.inspection_name_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (Validation.isValidText(comments)) {
            qcInspectionEntity.setRemarks(comments);
        }

        if (imageList.size() > 0) {
            qcInspectionEntity.setInspectionImagesEntities(imageList);
            Log.w("QCImages", "validateEntries: " + imageList.size());
        } else {
            Toast.makeText(getActivity(), getString(R.string.progress_pic_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (!enggSignatureCaptured) {
            Toast.makeText(getActivity(), getString(R.string.inspector_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (documentList != null && !documentList.isEmpty()) {
            qcInspectionEntity.setInspectionDocuments(documentList);
        }
        qcInspectionEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeId());
        qcInspectionEntity.setWinCode(winCode);
        qcInspectionEntity.setFrequencyTest(frequencyTest);
        qcInspectionEntity.setInspectedAt(inspectionDate.getTime());
        qcInspectionEntity.setCreatedAt(new Date().getTime());
        qcInspectionEntity.setCreatedBy(SPHelper.getSP(context, "empDesgId"));
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            qcInspectionEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }
        qcInspectionEntity.setInspectionChecklistStatusEntities(checklistsFromDb);
        qcInspectionEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_QC_INSPECTION));
        Log.w("QCInspFrag", "Entity : " + qcInspectionEntity.toString());
        showConfirmationDialog();
    }

    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                QCInspectionFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context) && Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
                QcInspectionAPiCall qcInspectionAPiCall = new QcInspectionAPiCall(context);
                boolean callStatus = qcInspectionAPiCall.sendQCInspection(qcInspectionEntity);
                submit_btn.setEnabled(true);
                if (callStatus) {
                    requireActivity().getSupportFragmentManager().popBackStackImmediate();
                    Toast.makeText(getActivity(), getString(R.string.qc_inspection_submit), Toast.LENGTH_SHORT).show();
                }
                Log.w("status", "Entity : " + callStatus);
                submit_btn.setEnabled(true);
            } else if (!Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
                QcInspectionAPiCall qcInspectionAPiCall = new QcInspectionAPiCall(context);
                boolean callStatus = qcInspectionAPiCall.sendQCInspection(qcInspectionEntity);
                submit_btn.setEnabled(true);
                if (callStatus) {
                    requireActivity().getSupportFragmentManager().popBackStackImmediate();
                    Toast.makeText(getActivity(), getString(R.string.qc_inspection_submit), Toast.LENGTH_SHORT).show();
                }
                submit_btn.setEnabled(true);
            } else {
                new QCInspectionTask().execute();
            }

        } else {
            submit_btn.setEnabled(true);
        }
    }

    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (statusPass_rb.isChecked()) {
            Log.w("QCInspFrag", "status : " + 1);
            statusPass_rb.setButtonDrawable(R.drawable.ic_checkbox_check);
            statusFail_rb.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
            qcInspectionEntity.setStatus(1);
        } else {
            statusFail_rb.setButtonDrawable(R.drawable.ic_checkbox_check);
            statusPass_rb.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
            Log.w("QCInspFrag", "status : " + 0);
            qcInspectionEntity.setStatus(0);
        }
    }

    @SuppressLint("StaticFieldLeak")
    private class QCInspectionTask extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(getActivity(), "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                QCInspectionDAO.saveQCInspection(context, qcInspectionEntity);
                application.requestForcedSync();
                submit_btn.setEnabled(true);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
//            Toast.makeText(requireActivity(), getString(R.string.qc_inspection_submit), Toast.LENGTH_SHORT).show();
            LayoutInflater inflater = getLayoutInflater();
            View layout = inflater.inflate(R.layout.custom_toast,  view.findViewById(R.id.custom_toast));
            TextView tv =  layout.findViewById(R.id.tvMessage);
            tv.setText("" + getResources().getString(R.string.qc_inspection_submit));
            Toast toast = new Toast(context);
            toast.setDuration(Toast.LENGTH_LONG);
            toast.setView(layout);
            toast.show();
            requireActivity().getSupportFragmentManager().popBackStackImmediate();

        }
    }

}
