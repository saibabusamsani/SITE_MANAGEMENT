package com.leadwinner.gpms_upsida.fragments;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.CameraActivity;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.dao.entity.DPRApproveEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRBOQListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRcontractorBOQsEntities;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.OutPutMediaFilesUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 8/31/2017.
 */
public class DPRApproveBoqViewFragment extends Fragment implements View.OnClickListener, FragmentAlertDialog.ConfirmSubmissionListener {

    private View rootView;
    private TextView dprDate_tv, address_tv, workName_tv, imageHeader_tv, pictureCount_tv, designation_tv;
    private LinearLayout mbRecords_ll, images_ll, imageThumb_ll;
    private TableRow address_tr;
    private static final int MAX_PHOTOS = 3;
    private Context context;
    private List<ImageEntity> approvalImageList = null;
    private List<String> dprImageList=null;
    private HttpHelper netHelper;
    private ProgressBar progressBar;
    private View imageDivider;
    private ImageView thumb1_iv;
    private ImageView thumb2_iv;
    private ImageView thumb3_iv;
    private ImageView engiSignature_iv;
    private ImageView thumb1Del_iv;
    private ImageView thumb2Del_iv;
    private ImageView thumb3Del_iv;
    private Button submit_btn;
    private EditText engiName_et;
    private int pictureCount;
    private boolean SignatureCaptured;
    private DPRFormEntity dprFormEntity;
    private String dprRecordNum;
    private DPRApproveEntity dprApproveEntity;
    private ProgressDialog dialog;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.dpr_view_for_approve, container, false);
            context = getActivity();
            dprDate_tv = (TextView) rootView.findViewById(R.id.dpr_date_tv);
            workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
            mbRecords_ll = (LinearLayout) rootView.findViewById(R.id.mb_records_ll);
            address_tr = (TableRow) rootView.findViewById(R.id.address_tr);
            dprDate_tv = (TextView) rootView.findViewById(R.id.dpr_date_tv);
            address_tv = (TextView) rootView.findViewById(R.id.dpr_address_tv);
            designation_tv = (TextView) rootView.findViewById(R.id.designation_tv);
            engiSignature_iv = (ImageView) rootView.findViewById(R.id.engi_signature_iv);
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            imageHeader_tv = (TextView) rootView.findViewById(R.id.image_header_tv);
            imageDivider = rootView.findViewById(R.id.image_divider);
            images_ll = (LinearLayout) rootView.findViewById(R.id.images_ll);

            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            images_ll = (LinearLayout) rootView.findViewById(R.id.images_ll);
            engiName_et = (EditText) rootView.findViewById(R.id.engi_name_et);
            submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
            pictureCount_tv = (TextView) rootView.findViewById(R.id.picture_count_tv);

            imageThumb_ll = (LinearLayout) rootView.findViewById(R.id.image_thumb_ll);
            thumb1_iv = (ImageView) rootView.findViewById(R.id.thumb1_iv);
            thumb2_iv = (ImageView) rootView.findViewById(R.id.thumb2_iv);
            thumb3_iv = (ImageView) rootView.findViewById(R.id.thumb3_iv);


            thumb1Del_iv = (ImageView) rootView.findViewById(R.id.thumb1_del_iv);
            thumb2Del_iv = (ImageView) rootView.findViewById(R.id.thumb2_del_iv);
            thumb3Del_iv = (ImageView) rootView.findViewById(R.id.thumb3_del_iv);

            thumb1_iv.setOnClickListener(this);
            thumb2_iv.setOnClickListener(this);
            thumb3_iv.setOnClickListener(this);


            thumb1Del_iv.setOnClickListener(this);
            thumb2Del_iv.setOnClickListener(this);
            thumb3Del_iv.setOnClickListener(this);


            ImageView takePicture_iv = (ImageView) rootView.findViewById(R.id.take_picture_iv);


            dprRecordNum = getArguments().getString("dpr_record_id");


            dprFormEntity = new DPRFormEntity();
            dprApproveEntity = new DPRApproveEntity();

            takePicture_iv.setOnClickListener(this);
            engiSignature_iv.setOnClickListener(this);
            submit_btn.setOnClickListener(this);

            getDprRecords();
        }
        return rootView;
    }

    private void getDprRecords() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
           /* GetDPRFormTask getDPRFormTask = new GetDPRFormTask();
            getDPRFormTask.execute();*/
            getDprView();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }


    private void getDprView() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, dprRecordNum);
        mobileRequestEntity.setForApproval(true);
        apiService.getDPRViewData(mobileRequestEntity).enqueue(new Callback<DPRFormEntity>() {
            @Override
            public void onResponse(Call<DPRFormEntity> call, Response<DPRFormEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    dprFormEntity=response.body();
                    if (dprFormEntity != null) {
                        populateData();
                    }
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else{
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<DPRFormEntity> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }


    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private void populateData() {
        Log.w("MBViewFrag", dprFormEntity.toString());
        workName_tv.setText(getArguments().getString("work_name"));
        dprDate_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(dprFormEntity.getCreatedAt())));
        if(dprFormEntity.getGpsAddress()!=null){
            address_tv.setText(dprFormEntity.getGpsAddress());
        }else{
            address_tr.setVisibility(View.GONE);
        }
        designation_tv.setText(Utils.getLoginDetails(context).getDesignation());
        engiName_et.setText(Utils.getLoginDetails(context).getEmployeeName() + " " );

        List<DPRBOQListEntity> dprboqListEntities = dprFormEntity.getDprBOQsEntities();

        for (int i = 0; i < dprboqListEntities.size(); i++) {
            DPRBOQListEntity boqMeasurementEntity = dprboqListEntities.get(i);
            LayoutInflater inflater = LayoutInflater.from(context);
            View boqItemView = inflater.inflate(R.layout.dpr_boq_item_view_form, null);

            boqItemView.setTag(R.string.id, boqMeasurementEntity.getId());
            boqItemView.setTag(R.string.boqid, boqMeasurementEntity.getBoqItemNumber());
            boqItemView.setTag(R.string.comments, boqMeasurementEntity.getComments());
            boqItemView.setTag(R.string.quantity, boqMeasurementEntity.getExecutedQuantity());

            final TableLayout boqMeasurements_tl = (TableLayout) boqItemView.findViewById(R.id.boq_measurements_tl);
            final TextView boqItemNumber_tv = (TextView) boqItemView.findViewById(R.id.boq_item_number_tv);
            TextView boq_tv = (TextView) boqItemView.findViewById(R.id.boq_tv);
            TextView boqDescription_tv = (TextView) boqItemView.findViewById(R.id.boq_description_tv);
            ImageView newBOQ_iv = (ImageView) boqItemView.findViewById(R.id.new_boq_iv);
            TextView uom_tv = (TextView) boqItemView.findViewById(R.id.uom_tv);
            TextView approxQuantity_et = (TextView) boqItemView.findViewById(R.id.approximate_quantity_et);
            TextView comments_et = (TextView) boqItemView.findViewById(R.id.comments_et);
            AppCompatRadioButton statusCompleted_rb = (AppCompatRadioButton) boqItemView.findViewById(R.id.status_completed_rb);
            AppCompatRadioButton statusNotCompleted_rb = (AppCompatRadioButton) boqItemView.findViewById(R.id.status_not_completed_rb);
            boqItemNumber_tv.setText(boqMeasurementEntity.getBoqItemNumber());
            if (i > 0) {
                boqMeasurements_tl.setVisibility(View.GONE);
                boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
            }

            boqItemNumber_tv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (boqMeasurements_tl.getVisibility() == View.VISIBLE) {
                        boqMeasurements_tl.setVisibility(View.GONE);
                        boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                    } else {
                        boqMeasurements_tl.setVisibility(View.VISIBLE);
                        boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                    }
                }
            });

            boq_tv.setText(boqMeasurementEntity.getAliasName());
            boqDescription_tv.setText(boqMeasurementEntity.getBoqItemDescription());
            if (boqMeasurementEntity.isNewBOQ()) {
                newBOQ_iv.setVisibility(View.VISIBLE);
            }
            uom_tv.setText(boqMeasurementEntity.getUomName());
            approxQuantity_et.setText(Float.toString(boqMeasurementEntity.getExecutedQuantity()));
            comments_et.setText(boqMeasurementEntity.getComments());
            if (boqMeasurementEntity.isBoqStatus()) {
                statusCompleted_rb.setChecked(true);
                statusNotCompleted_rb.setChecked(false);
            } else {
                statusCompleted_rb.setChecked(false);
                statusNotCompleted_rb.setChecked(true);
            }
            mbRecords_ll.addView(boqItemView, mbRecords_ll.getChildCount());
        }
        showImages();
    }

    private void showImages() {
        Log.w("dprEntity",":"+dprFormEntity.getDprImages());
        if (dprFormEntity.getDprImages() != null && !dprFormEntity.getDprImages().isEmpty()) {
            imageHeader_tv.setVisibility(View.VISIBLE);
            imageDivider.setVisibility(View.VISIBLE);
            images_ll.setVisibility(View.VISIBLE);
            for (int i = 0; i < dprFormEntity.getDprImages().size(); i++) {
                ImageView imageView = new ImageView(context);
                imageView.setTag(i);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(100, ViewGroup.LayoutParams.MATCH_PARENT));
                Picasso.get().load(HttpHelper.IMAGE_URL + dprFormEntity.getDprImages().get(i))
                        .placeholder(R.drawable.ic_loading).into(imageView);
                images_ll.addView(imageView, i);
                imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        showFullImage((Integer) v.getTag(), 1);
                    }
                });
                dprImageList = new ArrayList<>();
                dprImageList.add(dprFormEntity.getDprImages().get(i));
            }
        } else {
            imageHeader_tv.setVisibility(View.GONE);
            imageDivider.setVisibility(View.GONE);
            images_ll.setVisibility(View.GONE);
        }
    }


    @Override
    public void onClick(View v) {
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.take_picture_iv, () -> {
            if (pictureCount < MAX_PHOTOS) {
                dispatchTakePictureIntent();
            } else {
                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_LONG).show();
            }
        });

        actionsMap.put(R.id.engi_signature_iv, () -> {
            Intent intent = new Intent(context, SignatureActivity.class);
            startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
        });

        actionsMap.put(R.id.submit_btn, () -> {
            submit_btn.setEnabled(false);
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                validateEntries();
            } else {
                submit_btn.setEnabled(true);
                Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            }
        });

        actionsMap.put(R.id.thumb1_iv, () -> showFullImage(0, 2));
        actionsMap.put(R.id.thumb2_iv, () -> showFullImage(1, 2));
        actionsMap.put(R.id.thumb3_iv, () -> showFullImage(2, 2));

        actionsMap.put(R.id.thumb1_del_iv, () -> {
            approvalImageList.remove(0);
            moveImages(0);
        });

        actionsMap.put(R.id.thumb2_del_iv, () -> {
            approvalImageList.remove(1);
            moveImages(1);
        });

        actionsMap.put(R.id.thumb3_del_iv, () -> {
            approvalImageList.remove(2);
            moveImages(2);
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }


    private void validateEntries() {

        if (!getBoqinfo()) {
            submit_btn.setEnabled(true);
            return;
        } else if (!SignatureCaptured) {
            submit_btn.setEnabled(true);
            Toast.makeText(context, getString(R.string.signature_req), Toast.LENGTH_SHORT).show();
            return;
        }

        dprApproveEntity.setCreatedAt(new Date().getTime());
        dprApproveEntity.setDprReferenceNumber(dprRecordNum);
        dprApproveEntity.setWinCode(getArguments().getString("win_code"));
        dprApproveEntity.setContractorDPRImagesHistoryEntities(approvalImageList);

        new validEntries().execute();


    }

    private void location() {
        Location location = ((MainActivity) context).getLastLocation();
        if (location != null) {
            String address = Utils.getAddress(context, location);
            dprApproveEntity.setGpsAddress(address);
            if (location != null) {
                if (dprApproveEntity.getGpsLocation() == null) {
                    dprApproveEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                }
            }
        }
    }


    private class validEntries extends AsyncTask<String, String, String> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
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
            Log.w("dprApproveEntity", dprApproveEntity.toString());
            showConfirmationDialog();
        }
    }

    private void showConfirmationDialog() {
        FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                DPRApproveBoqViewFragment.this);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            //new DPRApproveFormTask().execute();
            sendDprApprove();
        } else {
            submit_btn.setEnabled(true);
        }
    }

    private void sendDprApprove() {
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(dprApproveEntity));
        apiService.sendDPRApprove(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.code() == Utils.CREATED) {
                    getActivity().getSupportFragmentManager().popBackStackImmediate();
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else{
                    Toast.makeText(context, "Approval Submission Failed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    private boolean getBoqinfo() {
        List<DPRcontractorBOQsEntities> dprBoqList = new ArrayList<>();
        int noOfBOQViews = mbRecords_ll.getChildCount();
        for (int i = 0; i < noOfBOQViews; i++) {
            View view = mbRecords_ll.getChildAt(i);
            if (view != null) {

                AppCompatRadioButton statusCompleted_rb = (AppCompatRadioButton) view.findViewById(R.id.status_completed_rb);

                DPRcontractorBOQsEntities dpRcontractorBOQsEntities = new DPRcontractorBOQsEntities();
                dpRcontractorBOQsEntities.setBoqId((String) view.getTag(R.string.boqid));
               // dpRcontractorBOQsEntities.setId((String) view.getTag(R.string.id));
                dpRcontractorBOQsEntities.setDprReferenceNumber(dprRecordNum);
                dpRcontractorBOQsEntities.setComments((String) view.getTag(R.string.comments));
                try {
                    dpRcontractorBOQsEntities.setExecutedQuantity((Float) view.getTag(R.string.quantity));
                }catch (Exception e){
                    Log.e(Utils.EXCEPTION,e.toString());
                }

                if (statusCompleted_rb.isChecked()) {
                    dpRcontractorBOQsEntities.setBoqStatus(true);
                } else {
                    dpRcontractorBOQsEntities.setBoqStatus(false);
                    if ((approvalImageList == null || approvalImageList.size() == 0)) {
                        submit_btn.setEnabled(true);
                        Toast.makeText(context, getString(R.string.progress_pic_req), Toast.LENGTH_SHORT).show();
                        return false;
                    }
                }
                dprBoqList.add(dpRcontractorBOQsEntities);

            }
        }
        dprApproveEntity.setContractorDPRBOQsEntities(dprBoqList);

        return true;
    }


    private void dispatchTakePictureIntent() {
        // Check if there is a camera.
        PackageManager packageManager = context.getPackageManager();
        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
            Toast.makeText(context, getString(R.string.no_camera),
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Method m = StrictMode.class.getMethod("disableDeathOnFileUriExposure");
                m.invoke(null);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }

        // Camera exists? Then proceed...
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);


        // Ensure that there's a camera activity to handle the intent
        CameraActivity activity = (CameraActivity) getActivity();
        if (takePictureIntent.resolveActivity(activity.getPackageManager()) != null) {
            // Create the File where the photo should go.
            // If you don't do this, you may get a crash in some devices.
            long dateTime = new Date().getTime();
            Uri photoFile = OutPutMediaFilesUtils.getOutputMediaFile("DPR_IMAGE", dateTime, Utils.FILE_TYPE_IMAGE);
            // Continue only if the File was successfully created
            if (photoFile != null) {
                activity.setCapturedImageURI(photoFile);
                activity.setCurrentPhotoPath(photoFile.getPath());
                activity.setDateTime(dateTime);
                activity.setLocation(((MainActivity) getActivity()).getLastLocation());
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT,
                        activity.getCapturedImageURI());
                takePictureIntent.putExtra("return-data", true);
                startActivityForResult(takePictureIntent,
                        Utils.CAPTURE_IMAGE);
            }
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.w("FragMBookDetails", "inside onActivityResult");
        CameraActivity activity = (CameraActivity) getActivity();
        if (requestCode == Utils.CAPTURE_IMAGE) {
            if (resultCode == Activity.RESULT_OK) {
                ImageUtil.compressImage(context, ((CameraActivity) getActivity()).getCapturedImageURI());
                pictureCount++;
                setThumb(BitmapFactory.decodeFile(activity.getCurrentPhotoPath()));
                ImageEntity imageEntity = new ImageEntity();
                String encodedImage = Utils.convertToBase64(activity.getCurrentPhotoPath());
                imageEntity.setImage(encodedImage);
                imageEntity.setCreatedAt(activity.getDateTime());

                Location location = activity.getLocation();
                if (location != null) {
                    String address = Utils.getAddress(context, location);
                    imageEntity.setGpsAddress(address);
                    imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                }
                if (location != null) {
                    if (dprApproveEntity.getGpsLocation() == null) {
                        dprApproveEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                    }
                }
                if (approvalImageList == null) {
                    approvalImageList = new ArrayList<>();
                }
                approvalImageList.add(imageEntity);

                showImageCount();
                if (pictureCount < MAX_PHOTOS) {
                    showTakePictureAlert();
                } else {
                    //   takePicture_iv.setEnabled(false);
                    Toast.makeText(context,
                            getString(R.string.max_photo_limit),
                            Toast.LENGTH_LONG).show();
                }
            }
        }


        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            String encodedImageSign = Utils.convertToBase64Sign(path);
            dprApproveEntity.setSignature(encodedImageSign);
            engiSignature_iv.setImageDrawable(sign);
            SignatureCaptured = true;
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
            thumb3_iv.setImageDrawable(null);

        } else if (position == 1) {
            thumb2_iv.setImageDrawable(thumb3_iv.getDrawable());
            thumb3_iv.setImageDrawable(null);
        } else if (position == 2) {
            thumb3_iv.setImageDrawable(null);
        }

        if (pictureCount == 1) {
            thumb1Del_iv.setVisibility(View.GONE);
        } else if (pictureCount == 2) {
            thumb2Del_iv.setVisibility(View.GONE);
        } else if (pictureCount == 3) {
            thumb3Del_iv.setVisibility(View.GONE);
        }
        pictureCount--;
        showImageCount();
    }


    private void showImageCount() {
        // imageCount_tv.setBackground(getResources().getDrawable(R.drawable.camera_red_bg));
        if (pictureCount > 0) {
            pictureCount_tv.setText("" + pictureCount);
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
                new DialogInterface.OnClickListener() {

                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dispatchTakePictureIntent();
                        dialog.dismiss();

                    }
                });
        builder.setNegativeButton(getString(android.R.string.no),
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                        submit_btn.setEnabled(true);
                    }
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

            default:
                break;
        }
    }

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position, int temp) {

        Bundle bundle = new Bundle();
        List<String> imageNamesList = null;
        if (temp == 1) {
            imageNamesList = new ArrayList<>(dprImageList.size());
            for (int i=0;i<dprImageList.size();i++) {
                imageNamesList.add(dprImageList.get(i));
            }
            bundle.putBoolean("is_local_image", false);
        } else if (temp == 2) {
            imageNamesList = new ArrayList<>(approvalImageList.size());
            for (ImageEntity entity : approvalImageList) {
                imageNamesList.add(entity.getImage());
            }
            bundle.putBoolean("is_local_image", true);
        }
        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageNamesList);
        bundle.putInt("position", position);
        fragment.setArguments(bundle);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }


}
