package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.CameraX.CommonCamera;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.ContractorDAO;
import com.leadwinner.gpms_upsida.dao.Milestone;
import com.leadwinner.gpms_upsida.dao.MilestoneInspectionDAO;
import com.leadwinner.gpms_upsida.dao.Work;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;

import java.lang.reflect.Type;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class InitiationMilestoneInspectionFragment extends Fragment implements View.OnClickListener,
        DatePickerDialog.OnDateSetListener, FragmentAlertDialog.ConfirmSubmissionListener, AdapterView.OnItemSelectedListener, CommonCamera {

    private static final int MAX_PHOTOS = 3;
    private View rootView;
    private TextView inspectionDateTv;
    private TextView progressPictureCountTv;
    private TextView enggDesignationTv;
    private Spinner workStatusSp;
    private ImageView enggSignatureIv;
    private ImageView contractorSignatureIv;
    private ImageView thumb1Iv;
    private ImageView thumb2Iv;
    private ImageView thumb3Iv;
    private ImageView thumb4Iv;
    private ImageView thumb5Iv;
    private ImageView thumb1DelIv;
    private ImageView thumb2DelIv;
    private ImageView thumb3DelIv;
    private ImageView thumb4DelIv;
    private ImageView thumb5DelIv;
    private EditText commentsEt;
    private EditText contractorNameEt;
    private EditText enggName_et;
    private Button submit_btn;
    private int progressPictureCount;
    private int capturedImage;
    private boolean enggSignatureCaptured;
    private Date inspectionDate;
    private String milestoneId;
    private String milestoneName;
    private String winCode;
    private MilestoneInspectionEntity milestoneInspectionEntity;
    private List<String> progressImageList;
    private GPMSApplication application;
    private Context context;
    private LinearLayout imageThumb_ll;
    private String contractorCode;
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

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.fragment_initial_inspection, container, false);
            TextView milestoneName_tv =  rootView.findViewById(R.id.milestone_name_tv);
            inspectionDateTv =  rootView.findViewById(R.id.inspection_date_tv);
            ImageView progressPicture_iv =  rootView.findViewById(R.id.progress_picture_iv);
            enggSignatureIv =  rootView.findViewById(R.id.engg_signature_iv);
            contractorSignatureIv =  rootView.findViewById(R.id.contractor_signature_iv);
            progressPictureCountTv =  rootView.findViewById(R.id.progress_picture_count_tv);
            contractorNameEt =  rootView.findViewById(R.id.contractor_name_et);
            enggName_et =  rootView.findViewById(R.id.engg_name_et);
            enggDesignationTv =  rootView.findViewById(R.id.engg_designation_tv);
            workStatusSp =  rootView.findViewById(R.id.work_status_sp);
            commentsEt =  rootView.findViewById(R.id.comments_et);
            submit_btn =  rootView.findViewById(R.id.submit_btn);

            imageThumb_ll =  rootView.findViewById(R.id.image_thumb_ll);
            thumb1Iv =  rootView.findViewById(R.id.thumb1_iv);
            thumb2Iv =  rootView.findViewById(R.id.thumb2_iv);
            thumb3Iv =  rootView.findViewById(R.id.thumb3_iv);
            thumb4Iv =  rootView.findViewById(R.id.thumb4_iv);
            thumb5Iv =  rootView.findViewById(R.id.thumb5_iv);

            thumb1DelIv =  rootView.findViewById(R.id.thumb1_del_iv);
            thumb2DelIv =  rootView.findViewById(R.id.thumb2_del_iv);
            thumb3DelIv =  rootView.findViewById(R.id.thumb3_del_iv);
            thumb4DelIv =  rootView.findViewById(R.id.thumb4_del_iv);
            thumb5DelIv =  rootView.findViewById(R.id.thumb5_del_iv);

            thumb1Iv.setOnClickListener(this);
            thumb2Iv.setOnClickListener(this);
            thumb3Iv.setOnClickListener(this);
            thumb4Iv.setOnClickListener(this);
            thumb5Iv.setOnClickListener(this);

            thumb1DelIv.setOnClickListener(this);
            thumb2DelIv.setOnClickListener(this);
            thumb3DelIv.setOnClickListener(this);
            thumb4DelIv.setOnClickListener(this);
            thumb5DelIv.setOnClickListener(this);

            context = getActivity();
            inspectionDate = new Date();
            winCode = requireArguments().getString("win_code");
            milestoneId = requireArguments().getString("milestone_id", null);
            milestoneName = requireArguments().getString("milestone_name", "");

            milestoneName_tv.setText(milestoneName);
            milestoneInspectionEntity = new MilestoneInspectionEntity();
            progressImageList = new ArrayList<>();
            ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.milestone));
            contractorNameEt.setText(MessageFormat.format("{0}", DBUtils.getContractorName(context, winCode)));
            inspectionDateTv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(inspectionDate));
            List<String> list=new ArrayList<>();
            list.add("Select status");
            list.add("Started");
            list.add("Not Started");
            CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, list);
            workStatusSp.setAdapter(adapter);
            populateData();
            inspectionDateTv.setOnClickListener(this);
            workStatusSp.setOnItemSelectedListener(this);
            progressPicture_iv.setOnClickListener(this);
            enggSignatureIv.setOnClickListener(this);
            contractorSignatureIv.setOnClickListener(this);
            submit_btn.setOnClickListener(this);
            application = (GPMSApplication) requireActivity().getApplication();
        }
        return rootView;
    }
    @SuppressLint("Recycle")
    private void populateData() {
        String workOrderId = GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom().getWorkId(milestoneId);
        if (workOrderId != null) {
            String contractorId = GPMSRoomDataBase.getDatabase(context).workDAO().getContractorCode(workOrderId);
            if (contractorId != null) {
                contractorCode = contractorId;
                contractorNameEt.setText(ContractorDAO.loadContractorName(context, contractorCode));
            }
        }
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        if (loginDetails != null) {
            enggName_et.setText(MessageFormat.format("{0}", loginDetails.getEmployeeName()));
            enggDesignationTv.setText(loginDetails.getDesignation());
        }
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Intent intent = new Intent(getActivity(), SignatureActivity.class);
        switch (v.getId()) {
            case R.id.inspection_date_tv:
                break;

            case R.id.progress_picture_iv:
                capturedImage = Utils.CAPTURE_PROGRESS_IMAGE;
                if (progressPictureCount < MAX_PHOTOS) {
                    openCamera("PROGRESS_IMAGE");
                } else {
                    Toast.makeText(context,
                            getString(R.string.max_photo_limit),
                            Toast.LENGTH_LONG).show();
                }
                break;
            case R.id.engg_signature_iv:
                startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;
            case R.id.contractor_signature_iv:
                startActivityForResult(intent, Utils.CAPTURE_CONTRACTOR_SIGNATURE);
                break;
            case R.id.submit_btn:
                validateEntries();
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
                progressImageList.remove(0);
                moveImages(0);
                break;
            case R.id.thumb2_del_iv:
                progressImageList.remove(1);
                moveImages(1);
                break;
            case R.id.thumb3_del_iv:
                progressImageList.remove(2);
                moveImages(2);
                break;
            case R.id.thumb4_del_iv:
                progressImageList.remove(3);
                moveImages(3);
                break;
            case R.id.thumb5_del_iv:
                progressImageList.remove(4);
                moveImages(4);
                break;
        }
    }
    @Override
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.MILESTONE.name());
        cameraFrament.setCurrentFragment(this);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.add(R.id.container, cameraFrament);
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.commit();
    }
//    private void dispatchTakePictureIntent(String imageName) {
//        // Check if there is a camera.
//        Context context = getActivity();
//        PackageManager packageManager = context.getPackageManager();
//        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
//            Toast.makeText(context, getString(R.string.no_camera),
//                    Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        if (Build.VERSION.SDK_INT >= 24) {
//            try {
//                Method m = StrictMode.class.getMethod(getString(R.string.disableDeathOnFileUriExposure));
//                m.invoke(null);
//            } catch (Exception e) {
//                Log.e(Utils.EXCEPTION,e.toString());
//            }
//        }
//
//        // Camera exists? Then proceed...
//        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//
//        /*List<ResolveInfo> cameraList = packageManager.queryIntentActivities(
//                takePictureIntent, 0);
//        for (ResolveInfo mInfo : cameraList) {
//            // Log.d(TAG, "PackageName: " + mInfo.activityInfo.packageName);
//            // Log.d(TAG, "ClassName: " + mInfo.activityInfo.name);
//            if (mInfo.activityInfo.packageName
//                    .equalsIgnoreCase(getString(R.string.camera_package_name))) {
//                takePictureIntent
//                        .setComponent(new ComponentName(
//                                mInfo.activityInfo.packageName,
//                                mInfo.activityInfo.name));
//                break;
//            }
//        }*/
//
//        // Ensure that there's a camera activity to handle the intent
//        CameraActivity activity = (CameraActivity) getActivity();
//        if (takePictureIntent.resolveActivity(activity.getPackageManager()) != null) {
//            // Create the File where the photo should go.
//            // If you don't do this, you may get a crash in some devices.
////            Uri photoFile = Utils.getOutputMediaFile(imageName);
//            long dateTime = new Date().getTime();
//            Uri photoFile = OutPutMediaFilesUtils.getOutputMediaFile(imageName, dateTime, Utils.FILE_TYPE_IMAGE);
//            // Continue only if the File was successfully created
//            if (photoFile != null) {
//                activity.setCapturedImageURI(photoFile);
//                activity.setCurrentPhotoPath(photoFile.getPath());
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
        if(getBitmap()!=null && getGetUri()!=null) {
            ImageUtil.compressImage(context, getGetUri());
            if (capturedImage == Utils.CAPTURE_PROGRESS_IMAGE) {
                progressPictureCount++;
                if (getBitmap() != null) {
                    setThumb(getBitmap());
                }
                progressImageList.add(Utils.convertToBase64(getBitmap()));
                showImageCount();
                if (progressPictureCount < MAX_PHOTOS) {
                    showTakePictureAlert();
                } else {
                    Toast.makeText(getActivity(), getString(R.string.max_photo_limit),
                            Toast.LENGTH_LONG).show();
                }
            }
        }else
        {
            Toast.makeText(context, getString(R.string.cancel_Image),Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//        if (requestCode == Utils.CAPTURE_IMAGE) {
//            if (resultCode == Activity.RESULT_OK) {
//                ImageUtil.compressImage(context, ((CameraActivity) requireActivity()).getCapturedImageURI());
//                if (capturedImage == Utils.CAPTURE_PROGRESS_IMAGE) {
//                    progressPictureCount++;
//                    InputStream is = null;
//                    try {
//                        is = context.getContentResolver().openInputStream(((CameraActivity) requireActivity()).getCapturedImageURI());
//                    } catch (FileNotFoundException e) {
//                        e.printStackTrace();
//                    }
//                    Bitmap ThumbImage = BitmapFactory.decodeStream(is);
//                    setThumb(ThumbImage);
//                    progressImageList.add(Utils.convertToBase64(ThumbImage));
//                    showImageCount();
//                    if (progressPictureCount < MAX_PHOTOS) {
//                        showTakePictureAlert();
//                    } else {
//                        Toast.makeText(getActivity(), getString(R.string.max_photo_limit),
//                                Toast.LENGTH_LONG).show();
//                    }
//                }
//            }
//        }

        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            String encodedImageSign = Utils.convertToBase64Sign(path);
            milestoneInspectionEntity.setEngineerSignature(encodedImageSign);
            enggSignatureIv.setImageDrawable(sign);
            enggSignatureCaptured = true;
        }

        if (requestCode == Utils.CAPTURE_CONTRACTOR_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            String encodedImageSign = Utils.convertToBase64Sign(path);
            milestoneInspectionEntity.setContractorSignature(encodedImageSign);
            contractorSignatureIv.setImageDrawable(sign);
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
    private void showImageCount() {
        if (progressPictureCount > 0) {
            progressPictureCountTv.setText(MessageFormat.format("{0}", progressPictureCount));
            progressPictureCountTv.setVisibility(View.VISIBLE);
            imageThumb_ll.setVisibility(View.VISIBLE);
        } else {
            progressPictureCountTv.setVisibility(View.GONE);
            imageThumb_ll.setVisibility(View.GONE);
        }

    }

    private void showTakePictureAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.picture_alert));
        builder.setPositiveButton(getString(android.R.string.yes),
                (dialog, which) -> {
                    openCamera("PROGRESS_IMAGE");
                    dialog.dismiss();

                });
        builder.setNegativeButton(getString(android.R.string.no),
                (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    @Override
    public void onDateSet(DatePicker view, int year, int monthOfYear,
                          int dayOfMonth) {
        Calendar c = Calendar.getInstance();
        c.set(year, monthOfYear, dayOfMonth);
        inspectionDate = c.getTime();
        String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(inspectionDate);
        inspectionDateTv.setText(date_str);
    }

    private void validateEntries() {
        if (workStatusSp.getSelectedItemPosition() == 0) {
            Toast.makeText(context, getString(R.string.work_status_req), Toast.LENGTH_LONG).show();
            return;
        }
        String comments = commentsEt.getText().toString();
        if (Validation.isValidText(comments)) {
            milestoneInspectionEntity.setItemsDescription(comments);
        }
        if (progressImageList.size() > 0) {
            milestoneInspectionEntity.setProgressImageFileNames(progressImageList);
        } else {
            Toast.makeText(getActivity(), getString(R.string.progress_pic_req), Toast.LENGTH_SHORT).show();
            return;
        }
        if (!enggSignatureCaptured) {
            Toast.makeText(getActivity(), getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }
        milestoneInspectionEntity.setMileStoneName(milestoneName);
        milestoneInspectionEntity.setWinCode(winCode);
        milestoneInspectionEntity.setInspectionTime(inspectionDate.getTime());
        milestoneInspectionEntity.setCreatedAt(new Date().getTime());
        milestoneInspectionEntity.setMilestoneId(milestoneId);
        milestoneInspectionEntity.setCreatedBy(SPHelper.getSP(context, "empDesgId"));
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            milestoneInspectionEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }
        milestoneInspectionEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_INSPECTION));
        milestoneInspectionEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());
        milestoneInspectionEntity.setContractorCode(contractorCode);
        showConfirmationDialog();
    }

    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                InitiationMilestoneInspectionFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }
    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            new SendStatusTask().execute();
        } else {
            submit_btn.setEnabled(true);
        }
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        if (position == 1) {
            milestoneInspectionEntity.setStatusId("INITIALIZED");
        } else if (position == 2) {
            milestoneInspectionEntity.setStatusId("TO_BE_STARTED");
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    @SuppressLint("StaticFieldLeak")
    private class SendStatusTask extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(getActivity(), "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                MilestoneInspectionDAO.saveMilestoneInspection(requireActivity(), milestoneInspectionEntity);
                application.requestForcedSync();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            Toast.makeText(getContext(), getResources().getString(R.string.work_intialization_saved_successfully), Toast.LENGTH_SHORT).show();

            if (milestoneInspectionEntity.getStatusId().equals("INITIALIZED")) {
                String isInitialisedOffline;
                isInitialisedOffline = SPHelper.getSP(context, "isInitialisedOffline");
                Gson gson = new Gson();
                Type type = new TypeToken<ArrayList<String>>() {
                }.getType();
                ArrayList<String> arrayList = new ArrayList<>();
                if (!isInitialisedOffline.equals("-1")) {
                    arrayList = gson.fromJson(isInitialisedOffline, type);
                }
                arrayList.add(winCode);
                String json = gson.toJson(arrayList);
                SPHelper.setSP(context, "isInitialisedOffline", json);

            }
            requireActivity().getSupportFragmentManager().popBackStackImmediate();
        }
    }

    /**
     * This method will moves the images to left
     */
    private void moveImages(int position) {
        if (position == 0) {
            thumb1Iv.setImageDrawable(thumb2Iv.getDrawable());
            thumb2Iv.setImageDrawable(thumb3Iv.getDrawable());
            thumb3Iv.setImageDrawable(thumb4Iv.getDrawable());
            thumb4Iv.setImageDrawable(thumb5Iv.getDrawable());
            thumb5Iv.setImageDrawable(null);
        } else if (position == 1) {
            thumb2Iv.setImageDrawable(thumb3Iv.getDrawable());
            thumb3Iv.setImageDrawable(thumb4Iv.getDrawable());
            thumb4Iv.setImageDrawable(thumb5Iv.getDrawable());
            thumb5Iv.setImageDrawable(null);
        } else if (position == 2) {
            thumb3Iv.setImageDrawable(thumb4Iv.getDrawable());
            thumb4Iv.setImageDrawable(thumb5Iv.getDrawable());
            thumb5Iv.setImageDrawable(null);
        } else if (position == 3) {
            thumb4Iv.setImageDrawable(thumb5Iv.getDrawable());
            thumb5Iv.setImageDrawable(null);
        } else if (position == 4) {
            thumb5Iv.setImageDrawable(null);
        }

        if (progressPictureCount == 1) {
            thumb1DelIv.setVisibility(View.GONE);
        } else if (progressPictureCount == 2) {
            thumb2DelIv.setVisibility(View.GONE);
        } else if (progressPictureCount == 3) {
            thumb3DelIv.setVisibility(View.GONE);
        } else if (progressPictureCount == 4) {
            thumb4DelIv.setVisibility(View.GONE);
        } else if (progressPictureCount == 5) {
            thumb5DelIv.setVisibility(View.GONE);
        }
        progressPictureCount--;
        showImageCount();
    }

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) progressImageList);
        FragmentTransaction ft = requireActivity().getSupportFragmentManager()
                .beginTransaction();
        Fragment fragment = new FullViewFragment();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", true);
        fragment.setArguments(bundle);
        ft.replace(R.id.container, fragment);
        ft.addToBackStack(null);
        ft.commit();
    }

    private void setThumb(Bitmap image) {
        switch (progressPictureCount) {
            case 1:
                thumb1Iv.setImageBitmap(image);
                thumb1DelIv.setVisibility(View.VISIBLE);
                break;

            case 2:
                thumb2Iv.setImageBitmap(image);
                thumb2DelIv.setVisibility(View.VISIBLE);
                break;

            case 3:
                thumb3Iv.setImageBitmap(image);
                thumb3DelIv.setVisibility(View.VISIBLE);
                break;

            case 4:
                thumb4Iv.setImageBitmap(image);
                thumb4DelIv.setVisibility(View.VISIBLE);
                break;

            case 5:
                thumb5Iv.setImageBitmap(image);
                thumb5DelIv.setVisibility(View.VISIBLE);
                break;

            default:
                break;
        }
    }
}
