package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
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
import com.leadwinner.gpms_upsida.dao.DelayReasonDAO;
import com.leadwinner.gpms_upsida.dao.FiledReportRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.DelayReasonListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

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
 * Created by Srinivasv on 05/13/2019.
 */

public class DPRFormFragment extends Fragment implements View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener,
        AlertDailogForMBookFragment.ConfirmSubmissionListener,
        AlertDailogForFRNameAddFragment.ConfirmSubmissionListener, CommonCamera {
    private static final int MAX_PHOTOS = 5;
    LinearLayout Maincontainer;
    private View rootView;
    private TextView workName_tv, pictureCount_tv, winCode_tv;
    private LinearLayout imageThumb_ll;
    private ImageView thumb1_iv;
    private ImageView thumb2_iv;
    private ImageView thumb3_iv;
    private ImageView thumb4_iv;
    private ImageView thumb5_iv;
    private ImageView contractorSignature_iv;
    private ImageView enginnerSignature_iv;
    private ImageView thumb1Del_iv;
    private ImageView thumb2Del_iv;
    private ImageView thumb3Del_iv;
    private ImageView thumb4Del_iv;
    private ImageView thumb5Del_iv;
    private int pictureCount;
    private Context context;
    private List<DPRImageEntity> dprImageList;
    private String winCode;
    private Button submit_btn;
    private DPRFormEntity dprFormEntity;
    private double estimatedAmount;
    private List<DelayReasonListEntity> dprDelayReasonList;
    private boolean contractorSignatureCaptured;
    private EditText comments_et;
    private Spinner delay_reason_sp;
    private ImageView addReason;
    private GPMSApplication application;
    private Uri getUri;
    private String imagePath;
    private Bitmap bitmap;
    private long time;
    private View view;
   // private FieldReportRoomDAO fieldReportRoomDAO;
    private FiledReportRoomDataBase filedReportRoomDataBase;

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

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.dpr_form_fragment, container, false);
            context = getActivity();
            LocationAlertUtils.showLocationAlert(context);
            application = (GPMSApplication) requireActivity().getApplication();
            Maincontainer = rootView.findViewById(R.id.layout_root);
            ((MainActivity) context).setToolbarTitle("" + SPHelper.getSP(context, "dprLabel"));
            dprFormEntity = new DPRFormEntity();
            filedReportRoomDataBase = new FiledReportRoomDataBase();
            workName_tv = rootView.findViewById(R.id.work_name_tv);
            winCode_tv = rootView.findViewById(R.id.win_code_tv);
            pictureCount_tv = rootView.findViewById(R.id.picture_count_tv);
            contractorSignature_iv = rootView.findViewById(R.id.contractor_signature_iv);
            enginnerSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
            comments_et = rootView.findViewById(R.id.comments_et);
            delay_reason_sp = rootView.findViewById(R.id.delay_reason_sp);
            TextView enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
            EditText enggName_et = rootView.findViewById(R.id.engg_name_et);
            EditText contractor_name_et = rootView.findViewById(R.id.contractor_name_et);
            TextView select_emp_fr_tv = rootView.findViewById(R.id.select_emp_fr_tv);
            TextView take_picture_tv = rootView.findViewById(R.id.take_picture_tv);
            take_picture_tv.setText(MessageFormat.format("{0} (max.5)", getString(R.string.take_picture)));
            addReason = rootView.findViewById(R.id.addReason);
            submit_btn = rootView.findViewById(R.id.submit_btn);
            imageThumb_ll = rootView.findViewById(R.id.image_thumb_ll);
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
            addReason.setOnClickListener(this);
            dprImageList = new ArrayList<>();
            select_emp_fr_tv.setText(MessageFormat.format("Select Emplyoee to Forward {0} :", SPHelper.getSP(requireActivity(), "dprLabel")));
            ImageView takePicture_iv = rootView.findViewById(R.id.take_picture_iv);
            winCode = requireArguments().getString("win_code", null);
            if (getArguments() != null && getArguments().containsKey("estimatedAmount")) {
                estimatedAmount = getArguments().getDouble("estimatedAmount");
            }
            winCode_tv.setText(winCode);
            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            enggDesignation_tv.setText(loginDetails.getDesignation());
            enggName_et.setText(MessageFormat.format("{0}", loginDetails.getEmployeeName()));
            contractor_name_et.setText(DBUtils.getContractorName(context, winCode));
            takePicture_iv.setOnClickListener(this);
            contractorSignature_iv.setOnClickListener(this);
            enginnerSignature_iv.setOnClickListener(this);
            submit_btn.setOnClickListener(this);
            populateData();
        }
        return rootView;
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void populateData() {
        workName_tv.setText(requireArguments().getString("work_name"));
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)&&Utils.isApprovalFlowEnabled(context, Utils.MODULES.DPR.name())) {
            view = CreateApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.DPR.name(), winCode, estimatedAmount, Maincontainer, 2, "SUBMIT");
        }
        getDelayReason();
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.take_picture_iv, () -> {
            if (pictureCount < MAX_PHOTOS) {
                openCamera("DPR_IMAGE");
            } else {
                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_LONG).show();
            }
        });

        actionsMap.put(R.id.engg_signature_iv, () -> {
            Intent intent = new Intent(getActivity(), SignatureActivity.class);
            startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
        });

        actionsMap.put(R.id.contractor_signature_iv, () -> {
            Intent intent = new Intent(getActivity(), SignatureActivity.class);
            startActivityForResult(intent, Utils.CAPTURE_CONTRACTOR_SIGNATURE);
        });

        actionsMap.put(R.id.submit_btn, () -> {
            submit_btn.setEnabled(false);
            if (Utils.isApprovalFlowEnabled(context, Utils.MODULES.DPR.name())) {
                ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData(winCode, Utils.MODULES.DPR.name(), context, comments_et);

                if (approvalFlowSubmissionEntity != null) {
                    dprFormEntity.setNextApproverEmployeeId(approvalFlowSubmissionEntity.getNextApproverEmployeeId());
                    dprFormEntity.setNextApproverDesignation(approvalFlowSubmissionEntity.getNextApproverEmployeeDesignantion());
                    dprFormEntity.setComments(approvalFlowSubmissionEntity.getComments());
                    if (validateEntries()) {
                        showFRPopup();
                    }
                } else {
                    submit_btn.setEnabled(true);
                }
            } else {
                if (validateEntries()) {
                    showFRPopup();
                }
            }
        });

        for (int i = 0; i < 5; i++) {
            final int index = i;
            actionsMap.put(context.getResources().getIdentifier("thumb" + (i + 1) + "_iv", "id", context.getPackageName()), () -> showFullImage(index));
            actionsMap.put(context.getResources().getIdentifier("thumb" + (i + 1) + "_del_iv", "id", context.getPackageName()), () -> {
                dprImageList.remove(index);
                moveImages(index);
            });
        }

        actionsMap.put(R.id.addReason, this::showFRNameAddPopup);

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validateEntries() {
        if (!LocationAlertUtils.isLocationEnabled(context)) {
            submit_btn.setEnabled(true);
            ((MainActivity) requireActivity()).showGPSAlert();
            return false;
        }
        if (dprImageList.size() > 0) {

        } else {
            Toast.makeText(getActivity(), getString(R.string.progress_pic_req), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!contractorSignatureCaptured) {
            submit_btn.setEnabled(true);
            Toast.makeText(context, getString(R.string.enginner_sign), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (comments_et.getText().toString().isEmpty()) {
            Toast.makeText(getActivity(), R.string.please_physical_status, Toast.LENGTH_SHORT).show();
            submit_btn.setEnabled(true);
            return false;
        }
        if (delay_reason_sp.getSelectedItemPosition() == 0) {
            Toast.makeText(getActivity(), getString(R.string.select_reason), Toast.LENGTH_SHORT).show();
            submit_btn.setEnabled(true);
            return false;
        }
        dprFormEntity.setDprReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_FIELD_REPORT));
        dprFormEntity.setCreatedAt(new Date().getTime());
        dprFormEntity.setWinCode(requireArguments().getString("win_code"));
        dprFormEntity.setContractorCode(Utils.getLoginDetails(context).getContractorCode());
        dprFormEntity.setImageEntities(dprImageList);
        new validEntries().execute();
        return true;
    }

    //For capturing location getting address taking time so we are showing progress dialog in that time
    private void location() {
        Location location = ((MainActivity) context).getLastLocation();
        if (location != null) {
            if (dprFormEntity.getGpsLocation() == null) {
                dprFormEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                dprFormEntity.setGpsAddress(Utils.getAddress(context, location));
            }
        }
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            new SendFieldReportTask().execute();
        } else {
            submit_btn.setEnabled(true);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void getDelayReason() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getDelayReasonSpinnerList();
            addReason.setVisibility(View.VISIBLE);

        } else {
            addReason.setVisibility(View.GONE);
            dprDelayReasonList = DelayReasonDAO.getDelayReasons(context);
            getDelayReasonList();
        }
    }

    private void getDelayReasonSpinnerList() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getDelayReasonList(mobileRequestEntity).enqueue(new Callback<List<DelayReasonListEntity>>() {
            @Override
            public void onResponse(@NonNull Call<List<DelayReasonListEntity>> call, @NonNull Response<List<DelayReasonListEntity>> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    dprDelayReasonList = response.body();
                    if (dprDelayReasonList != null) {
                        try {
                            DelayReasonDAO.saveDelayReasons(context, dprDelayReasonList);
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                        getDelayReasonList();
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<DelayReasonListEntity>> call, @NonNull Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }

    private void getDelayReasonList() {
        final List<String> delayReasonList = new ArrayList<>();
        delayReasonList.add("Select Reason");
        for (DelayReasonListEntity entity : dprDelayReasonList) {
            delayReasonList.add(entity.getDelayReasonsName());
        }
        ArrayAdapter<String> asnListAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, delayReasonList);
        delay_reason_sp.setAdapter(asnListAdapter);

        delay_reason_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                if (delay_reason_sp.getSelectedItemPosition() == 0) {
                    dprFormEntity.setDelayReasonsId(null);
                    dprFormEntity.setDelayReasonsName(null);

                } else {
                    dprFormEntity.setDelayReasonsId(dprDelayReasonList.get(delay_reason_sp.getSelectedItemPosition() - 1).getDelayReasonsId());
                    dprFormEntity.setDelayReasonsName(dprDelayReasonList.get(delay_reason_sp.getSelectedItemPosition() - 1).getDelayReasonsName());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {

            }

        });

    }

    @Override
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.DPR.name());
        cameraFrament.setCurrentFragment(this);
        FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.add(R.id.container, cameraFrament);
        transaction.commit();
    }

    @Override
    public void cameraActivity() {
        if (getBitmap() != null && getGetUri() != null) {
            ImageUtil.compressImage(context, getGetUri());
            pictureCount++;
            DPRImageEntity imageEntity = new DPRImageEntity();
            imageEntity.setImage(getImagePath());
            imageEntity.setCreatedAt(getTime());
            Location location = ((MainActivity) requireActivity()).getLastLocation();
            if (location != null) {
                imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            }
//            imageEntity.setImage(Utils.convertToBase64(getBitmap()));
            if (getBitmap() != null) {
                setThumb(getBitmap());
            }
            if (location != null) {
                String address = Utils.address(context, location);
                imageEntity.setGpsAddress(address);
                imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            }
            if (location != null) {
                if (dprFormEntity.getGpsLocation() == null) {
                    dprFormEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                }
            }
            if (dprImageList == null) {
                dprImageList = new ArrayList<>();
            }
            dprImageList.add(imageEntity);
            showImageCount();
            if (pictureCount < MAX_PHOTOS) {
                showTakePictureAlert();
            } else {
                Toast.makeText(context,
                        getString(R.string.max_photo_limit),
                        Toast.LENGTH_LONG).show();
            }
        } else {
            Toast.makeText(context, getString(R.string.cancel_Image), Toast.LENGTH_SHORT).show();
        }
        dprFormEntity.setDelayReasons(comments_et.getText().toString());
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            dprFormEntity.setEngineerSignature(Utils.convertToBase64Sign(path));
            enginnerSignature_iv.setImageDrawable(sign);
            contractorSignatureCaptured = true;
        }
        if (requestCode == Utils.CAPTURE_CONTRACTOR_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            dprFormEntity.setContractorSignature(Utils.convertToBase64Sign(path));
            contractorSignature_iv.setImageDrawable(sign);
            contractorSignatureCaptured = true;
        }
        super.onActivityResult(requestCode, resultCode, data);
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
        }
        if (pictureCount == 4) {
            thumb4Del_iv.setVisibility(View.GONE);
        }
        if (pictureCount == 5) {
            thumb5Del_iv.setVisibility(View.GONE);
        }
        pictureCount--;
        showImageCount();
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
                    openCamera("DPR_IMAGE");
                    dialog.dismiss();
                });
        builder.setNegativeButton(getString(android.R.string.no),
                (dialog, which) -> {
                    dialog.dismiss();
                    submit_btn.setEnabled(true);
                });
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

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position) {
        ArrayList<String> imageNamesList = new ArrayList<>(dprImageList.size());
        for (DPRImageEntity entity : dprImageList) {
            imageNamesList.add(entity.getImage());
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", imageNamesList);
        DialogFragment fragment = DialogFragmentImageFullView.newInstance();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }


    public void onBack() {
        ((MainActivity) requireActivity()).showAlert(true);
    }

    private void showFRNameAddPopup() {
        FragmentTransaction transaction = requireActivity()
                .getSupportFragmentManager().beginTransaction();

        AlertDailogForFRNameAddFragment dialog = AlertDailogForFRNameAddFragment.newInstance(
                getString(R.string.confirmation_message), winCode, false, 0, context,
                DPRFormFragment.this);
        Bundle bundle = new Bundle();
        bundle.putString("wincode", winCode);

        dialog.setArguments(bundle);
        dialog.show(transaction, "dialog");
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onFRNameConfirmation(boolean status) {
        if (status) {
            getDelayReason();
        }
    }

    public void showFRPopup() {
        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.field_report_submit_popup, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setTitle(Html.fromHtml("<font color='#000000'>" + "Confirmation" + "</font>"));
            alert.setIcon(R.drawable.ic_alert);
            alert.setView(alertLayout);
            alert.setCancelable(true);

            final Button ok_btn = alertLayout.findViewById(R.id.ok_btn);
            final Button cancel = alertLayout.findViewById(R.id.cancel);

            final AlertDialog dialog = alert.create();
            ok_btn.setOnClickListener(v -> {
                dialog.dismiss();
                new SendFieldReportTask().execute();
            });
            cancel.setOnClickListener(v -> {
                dialog.dismiss();
                submit_btn.setEnabled(true);

            });

            dialog.setOnDismissListener(dialogInterface -> submit_btn.setEnabled(true));
            dialog.show();

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void saveImages(List<DPRImageEntity> imageEntities, Long id) {
        imageEntities.forEach(dprImageEntity -> dprImageEntity.setDprId(id));
        filedReportRoomDataBase.saveFRImages(context,imageEntities);
    }

    @SuppressLint("StaticFieldLeak")
    private class validEntries extends AsyncTask<String, String, String> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_Wait));
            progressDialog.show();
        }

        @Override
        protected String doInBackground(String... strings) {
            location();
            return null;
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            progressDialog.dismiss();

        }
    }

    @SuppressLint("StaticFieldLeak")
    private class SendFieldReportTask extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(getActivity(), "", getString(R.string.please_wait_dialog));
        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected Void doInBackground(Void... params) {
            dprFormEntity.setStatus(String.valueOf(DBUtils.SYNC_OUTBOX));
            Long id = FiledReportRoomDataBase.saveFileReport(context,dprFormEntity);
            saveImages(dprFormEntity.getImageEntities(),id);
            application.requestForcedSync();
          //  FieldReportDAO.viewTableDate((context).getContentResolver());
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            requireActivity().getSupportFragmentManager().popBackStackImmediate();
        }
    }
}
