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
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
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
import com.leadwinner.gpms_upsida.dao.MBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;
import com.squareup.picasso.Picasso;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MBookApprovalFragmentLastPage extends Fragment implements View.OnClickListener,
        AlertDailogForMBookFragment.ConfirmSubmissionListener, Toolbar.OnMenuItemClickListener, AlertDailogForDraftMBookFragment.DraftConfirmSubmissionListener,
        CommonCamera {

    private static final int MAX_PHOTOS = 20;
    double totCheckedPercantage = 0.0;
    private View rootView;
    private EditText comments_et, enggName_et, contractorName_et;
    private TextView pictureCount_tv, enggDesignation_tv;
    private TextView previous_comments_tv;
    private TextView overallCheckedPercantageLbl;
    private LinearLayout imageThumb_ll;
    private ImageView thumb1_iv;
    private ImageView thumb2_iv;
    private ImageView thumb3_iv;
    private ImageView thumb4_iv;
    private ImageView thumb5_iv;
    private ImageView enggSignature_iv;
    private ImageView contractorSignature_iv;
    private ImageView thumb1Del_iv;
    private ImageView thumb2Del_iv;
    private ImageView thumb3Del_iv;
    private ImageView thumb4Del_iv;
    private ImageView thumb5Del_iv;
    private Button approve_btn;
    private int pictureCount, index;
    private String mbookRecordingId, winCode;
    private boolean enggSignatureCaptured, contractorSignatureCaptured, isDrafts;
    private List<ImageEntity> measurementImageList, previousRecordingImageList;
    private MBookRecordingEntity mbookRecordingEntity;
    private GPMSApplication application;
    private Context context;
    private String workName;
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
        if (savedInstanceState != null) savedInstanceState.clear();

        if (rootView == null) {
            rootView = inflater.inflate(R.layout.fragment_mb_check_measure_last_page, container, false);
            comments_et =  rootView.findViewById(R.id.comments_et);
            enggName_et =  rootView.findViewById(R.id.engg_name_et);
            contractorName_et =  rootView.findViewById(R.id.contractor_name_et);
            pictureCount_tv =  rootView.findViewById(R.id.picture_count_tv);
            enggDesignation_tv =  rootView.findViewById(R.id.engg_designation_tv);
            previous_comments_tv =  rootView.findViewById(R.id.previous_comments_tv);
            overallCheckedPercantageLbl =  rootView.findViewById(R.id.overallCheckedPercantageLbl);
            imageThumb_ll =  rootView.findViewById(R.id.image_thumb_ll);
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

            ImageView takePicture_iv =  rootView.findViewById(R.id.take_picture_iv);
            enggSignature_iv =  rootView.findViewById(R.id.engg_signature_iv);
            contractorSignature_iv =  rootView.findViewById(R.id.contractor_signature_iv);
            approve_btn =  rootView.findViewById(R.id.approve_btn);

            context = getActivity();
            LocationAlertUtils.showLocationAlert(context);

            index = requireArguments().getInt("index", 0);
            winCode = requireArguments().getString("win_code", null);
            workName = requireArguments().getString("work_name", null);
            mbookRecordingId = requireArguments().getString("mbook_recording_id", null);
            isDrafts = requireArguments().getBoolean("is_drafts", false);
            populateData();

            takePicture_iv.setOnClickListener(this);
            enggSignature_iv.setOnClickListener(this);
            contractorSignature_iv.setOnClickListener(this);
            approve_btn.setOnClickListener(this);
            setHasOptionsMenu(true);

            application = (GPMSApplication) requireActivity().getApplication();
        }
        return rootView;
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle oldInstanceState) {
        super.onSaveInstanceState(oldInstanceState);
        oldInstanceState.clear();
    }

    private void populateData() {
        mbookRecordingEntity = ((MainActivity) requireActivity()).getmBookRecordingEntity();

        if (mbookRecordingEntity == null || mbookRecordingEntity.getmBookRecordingImages() == null) {
            mbookRecordingEntity = (MBookRecordingEntity) requireArguments().getSerializable("mbook_recording");
            measurementImageList = new ArrayList<>();
        } else {
            setDataToView();
        }
        for (BOQMeasurementEntity boqMeasurementEntity : mbookRecordingEntity.getBoqMeasurementsList()) {
            totCheckedPercantage = totCheckedPercantage + boqMeasurementEntity.getCheckedPercentage();
        }
        mbookRecordingEntity.setCheckedPercentage(Utils.getQuantity2(totCheckedPercantage / mbookRecordingEntity.getBoqMeasurementsList().size()));
        overallCheckedPercantageLbl.setText(MessageFormat.format(" {0} %", Utils.getQuantity2(totCheckedPercantage / mbookRecordingEntity.getBoqMeasurementsList().size())));

        previousRecordingImageList = mbookRecordingEntity.getmBookRecordingPreviousImages();

        mbookRecordingEntity.setBoqStatus(Utils.BOQ_APPROVED);
        this.mbookRecordingEntity.setWorkOrderId(mbookRecordingEntity.getWorkOrderId());
        this.mbookRecordingEntity.setId(mbookRecordingEntity.getId());
        this.mbookRecordingEntity.setMbookId(mbookRecordingEntity.getMbookId());
        this.mbookRecordingEntity.setMbReferenceNumber(mbookRecordingEntity.getMbReferenceNumber());
        if (mbookRecordingEntity.getPreviousComments() != null) {
            previous_comments_tv.setText(mbookRecordingEntity.getPreviousComments());
        } else {
            previous_comments_tv.setText(" - ");
        }
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        enggDesignation_tv.setText(loginDetails.getDesignation());
        enggName_et.setText(MessageFormat.format("{0}", loginDetails.getEmployeeName()));
        if (mbookRecordingEntity.getContractorName() != null) {
            contractorName_et.setText(mbookRecordingEntity.getContractorName());
        }
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Intent intent;
        switch (v.getId()) {
            case R.id.take_picture_iv:
                if (pictureCount < MAX_PHOTOS) {
                    openCamera("CHECK_MEASUREMENT_IMAGE");
                } else {
                    Toast.makeText(context,
                            getString(R.string.max_photo_limit),
                            Toast.LENGTH_LONG).show();
                }
                break;

            case R.id.engg_signature_iv:
                intent = new Intent(context, SignatureActivity.class);
                startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;

            case R.id.contractor_signature_iv:
                intent = new Intent(context, SignatureActivity.class);
                startActivityForResult(intent, Utils.CAPTURE_CONTRACTOR_SIGNATURE);
                break;

            case R.id.approve_btn:
                mbookRecordingEntity.setIsApproved(true);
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

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position) {
        try {
            ArrayList<String> imageNamesList = new ArrayList<>(measurementImageList.size());
            for (ImageEntity entity : measurementImageList) {
                imageNamesList.add(entity.getImage());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("image_list", imageNamesList);
            DialogFragment fragment = DialogFragmentImageFullView.newInstance();
            bundle.putInt("position", position);
            bundle.putBoolean("is_local_image", imageNamesList.get(position).length() >= 250);
            fragment.setArguments(bundle);
            FragmentManager manager = requireActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            fragment.show(fragmentTransaction, "Dialog");
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

    private void setDataToView() {
        if (mbookRecordingEntity.getComments() != null) {
            comments_et.setText(mbookRecordingEntity.getComments());
        }
        if (mbookRecordingEntity.getPreviousComments() != null) {
            previous_comments_tv.setText(mbookRecordingEntity.getPreviousComments());
        }

        measurementImageList = mbookRecordingEntity.getmBookRecordingImages();
        if (measurementImageList != null && !measurementImageList.isEmpty()) {
            pictureCount = measurementImageList.size();
            pictureCount_tv.setText(MessageFormat.format("{0}", pictureCount));
            pictureCount_tv.setVisibility(View.VISIBLE);
            imageThumb_ll.setVisibility(View.VISIBLE);
            byte[] imageBytes;
            if (pictureCount > 0) {
                if (measurementImageList.get(0).getImage().length() > 250) {
                    imageBytes = Base64.decode(measurementImageList.get(0).getImage(), Base64.DEFAULT);
                    Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                    thumb1_iv.setImageBitmap(decodedImage);
                } else {
                    Picasso.get().load(HttpHelper.IMAGE_URL + measurementImageList.get(0).getImage())
                            .placeholder(R.drawable.ic_loading)
                            .into(thumb1_iv);
                }
                thumb1Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 1) {
                if (measurementImageList.get(1).getImage().length() > 250) {
                    imageBytes = Base64.decode(measurementImageList.get(1).getImage(), Base64.DEFAULT);
                    Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                    thumb2_iv.setImageBitmap(decodedImage);
                } else {
                    Picasso.get().load(HttpHelper.IMAGE_URL + measurementImageList.get(1).getImage())
                            .placeholder(R.drawable.ic_loading)
                            .into(thumb2_iv);
                }
                thumb2Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 2) {
                if (measurementImageList.get(2).getImage().length() > 250) {
                    imageBytes = Base64.decode(measurementImageList.get(2).getImage(), Base64.DEFAULT);
                    Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                    thumb3_iv.setImageBitmap(decodedImage);
                } else {
                    Picasso.get().load(HttpHelper.IMAGE_URL + measurementImageList.get(2).getImage())
                            .placeholder(R.drawable.ic_loading)
                            .into(thumb3_iv);
                }
                thumb3Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 3) {
                if (measurementImageList.get(3).getImage().length() > 250) {
                    imageBytes = Base64.decode(measurementImageList.get(3).getImage(), Base64.DEFAULT);
                    Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                    thumb4_iv.setImageBitmap(decodedImage);
                } else {
                    Picasso.get().load(HttpHelper.IMAGE_URL + measurementImageList.get(3).getImage())
                            .placeholder(R.drawable.ic_loading)
                            .into(thumb4_iv);
                }
                thumb4Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 4) {
                if (measurementImageList.get(4).getImage().length() > 250) {
                    imageBytes = Base64.decode(measurementImageList.get(4).getImage(), Base64.DEFAULT);
                    Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                    thumb5_iv.setImageBitmap(decodedImage);
                } else {
                    Picasso.get().load(HttpHelper.IMAGE_URL + measurementImageList.get(4).getImage())
                            .placeholder(R.drawable.ic_loading)
                            .into(thumb5_iv);
                }
                thumb5Del_iv.setVisibility(View.VISIBLE);
            }
        }
    }

    private void validateEntries() {
        String comments = comments_et.getText().toString();
        mbookRecordingEntity.setRecordingDate(new Date().getTime());
        if (comments.trim().length() > 0) {
            mbookRecordingEntity.setComments(comments);
        } else {
            mbookRecordingEntity.setComments("");
        }

        if (measurementImageList.size() > 0) {
            mbookRecordingEntity.setmBookRecordingImages(measurementImageList);
        }
        if (!enggSignatureCaptured) {
            Toast.makeText(context, getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }
        if (!contractorSignatureCaptured) {
            mbookRecordingEntity.setContractorSignature(null);
        }

        if (!LocationAlertUtils.isLocationEnabled(context)) {
            ((MainActivity) requireActivity()).showGPSAlert();
            return;
        }

        mbookRecordingEntity.setCreatedAt(new Date().getTime());
        mbookRecordingEntity.setCreatedBy(SPHelper.getSP(context, "empDesgId"));
        mbookRecordingEntity.setBoqMeasurementsList(((MainActivity) requireActivity()).getAllMeasurement());
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            if (mbookRecordingEntity.getGpsLocation() == null) {
                mbookRecordingEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            }
        }
        mbookRecordingEntity.setIsCheckMeasurement(DBUtils.MBOOK_CHECK_MEASUREMENT);
        mbookRecordingEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());
        showConfirmationDialog();
    }

    private void showConfirmationDialog() {
        approve_btn.setEnabled(false);
        FragmentTransaction transaction = requireActivity()
                .getSupportFragmentManager().beginTransaction();
        AlertDailogForMBookFragment dialog = AlertDailogForMBookFragment.newInstance(
                getString(R.string.confirmation_message), MBookApprovalFragmentLastPage.this);
        Bundle bundle = new Bundle();
        bundle.putString("work_name", workName);
        bundle.putString("wincode", winCode);
        dialog.setArguments(bundle);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            new SaveMeasurementBookTask().execute();
        } else {
            approve_btn.setEnabled(true);
        }
    }

    @Override
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.CHECKMEASURE.name());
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
//        PackageManager packageManager = context.getPackageManager();
//        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
//            Toast.makeText(context, getString(R.string.no_camera),
//                    Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        if (Build.VERSION.SDK_INT >= 24) {
//            try {
//                Method m = StrictMode.class.getMethod("disableDeathOnFileUriExposure");
//                m.invoke(null);
//            } catch (Exception e) {
//                Log.e(Utils.EXCEPTION,e.toString());
//            }
//        }
//
//        // Camera exists? Then proceed...
//        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//
//        // Ensure that there's a camera activity to handle the intent
//        CameraActivity activity = (CameraActivity) getActivity();
//        if (takePictureIntent.resolveActivity(activity.getPackageManager()) != null) {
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
        if(getGetUri()!=null && getBitmap()!=null) {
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
        }else
        {
            Toast.makeText(context,getString(R.string.cancel_Image),Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //Log.w("FragMBookDetails", "inside onActivityResult");
//        CameraActivity activity = (CameraActivity) getActivity();
//        if (requestCode == Utils.CAPTURE_IMAGE) {
//            if (resultCode == Activity.RESULT_OK) {
//                ImageUtil.compressImage(context, ((CameraActivity) getActivity()).getCapturedImageURI());
//                pictureCount++;
//                ImageEntity imageEntity = new ImageEntity();
//                InputStream is = null;
//                try {
//                    is = context.getContentResolver().openInputStream(((CameraActivity) getActivity()).getCapturedImageURI());
//                } catch (FileNotFoundException e) {
//                    e.printStackTrace();
//                }
//                Bitmap ThumbImage = BitmapFactory.decodeStream(is);
//                imageEntity.setImage(Utils.convertToBase64(ThumbImage));
//                imageEntity.setCreatedAt(activity.getDateTime());
//                setThumb(ThumbImage);
//                LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
//                if (loginDetails != null) {
//                    imageEntity.setEmployeeId(loginDetails.getEmployeeDesignationId());
//                }
//                Location location = activity.getLocation();
//                if (location != null) {
//                    if (mbookRecordingEntity.getGpsLocation() == null) {
//                        mbookRecordingEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
//                    }
//                }
//                if (location != null) {
//                    imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
//                }
//                if (measurementImageList == null) {
//                    measurementImageList = new ArrayList<>();
//                }
//                measurementImageList.add(imageEntity);
//
//                showImageCount();
//                if (pictureCount < MAX_PHOTOS) {
//                    showTakePictureAlert();
//                } else {
//                    //   takePicture_iv.setEnabled(false);
//                    Toast.makeText(context,
//                            getString(R.string.max_photo_limit),
//                            Toast.LENGTH_LONG).show();
//                }
//            }
//        }

        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            String encodedImageSign = Utils.convertToBase64Sign(path);
            mbookRecordingEntity.setEngineerSignature(encodedImageSign);
            enggSignature_iv.setImageDrawable(sign);
            enggSignatureCaptured = true;
        }

        if (requestCode == Utils.CAPTURE_CONTRACTOR_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
            Drawable sign = Drawable.createFromPath(path);
            String encodedImageSign = Utils.convertToBase64Sign(path);
            mbookRecordingEntity.setContractorSignature(encodedImageSign);
            contractorSignature_iv.setImageDrawable(sign);
            contractorSignatureCaptured = true;
        }
        super.onActivityResult(requestCode, resultCode, data);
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

    @Override
    public void onStart() {
        ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.save_and_image_menu);
        ((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);
        super.onStart();
    }

    @Override
    public void onStop() {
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
                Utils.showMBRecordingImages((ArrayList<ImageEntity>) previousRecordingImageList, context);
                break;
        }
        return false;
    }

    private void showDraftConfirmationDialog() {
        FragmentTransaction transaction = requireActivity()
                .getSupportFragmentManager().beginTransaction();
        AlertDailogForDraftMBookFragment dialog = AlertDailogForDraftMBookFragment.newInstance(
                getString(R.string.confirmation_message_for_drafts),
                MBookApprovalFragmentLastPage.this);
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
            storeEnteredData();
            Utils.savePartialMBook(context, mbookRecordingEntity);
        }
    }

    public void onBack() {
        storeEnteredData();
        Bundle bundle = new Bundle();
        bundle.putSerializable("mbook_recording", mbookRecordingEntity);
        bundle.putString("mbook_recording_id", mbookRecordingId);
        bundle.putBoolean("is_drafts", isDrafts);
        bundle.putString("win_code", winCode);
        bundle.putString("work_name", workName);
        FragmentTransaction fragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
        bundle.putInt("index", --index);
        Fragment fragment = Utils.getNextMBookApprovalFragment(mbookRecordingEntity.getBoqMeasurementsList().get(index).getUomName());
        fragment.setArguments(bundle);
        fragmentTransaction.replace(R.id.container, fragment, fragment.getClass().getName());
        //fragmentTransaction.addToBackStack(fragment.getClass().getName());
        fragmentTransaction.commit();
    }

    private void storeEnteredData() {
        String comments = comments_et.getText().toString();

        if (Validation.isValidText(comments)) {
            mbookRecordingEntity.setComments(comments);
        } else {
            mbookRecordingEntity.setComments("");
        }

        if (measurementImageList != null) {
            mbookRecordingEntity.setmBookRecordingImages(measurementImageList);
        }
        mbookRecordingEntity.setBoqMeasurementsList(((MainActivity) requireActivity()).getAllMeasurement());
        ((MainActivity) requireActivity()).setmBookRecordingEntity(mbookRecordingEntity);
    }

    @SuppressLint("StaticFieldLeak")
    private class SaveMeasurementBookTask extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {

            if (isDrafts) {
                if (mbookRecordingEntity.getMainMbReferenceNumber() != null) {
                    mbookRecordingEntity.setMbReferenceNumber(mbookRecordingEntity.getMainMbReferenceNumber());
                    mbookRecordingEntity.setCheckMeasureInDraft(true);
                }
                PartialMBookRecordingDAONew.updateMBookRecording(context, mbookRecordingEntity, 2);
                MBookRecordingDAONew.updateMBookRecordingForSyncPending(context, mbookRecordingEntity);
            } else {
                MBookRecordingDAONew.updateMBookRecording(context, mbookRecordingEntity);
            }
            application.requestForcedSync();
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            ((MainActivity) requireActivity()).setmBookRecordingEntity(null);
            ((MainActivity) requireActivity()).onBack();
        }
    }
}
