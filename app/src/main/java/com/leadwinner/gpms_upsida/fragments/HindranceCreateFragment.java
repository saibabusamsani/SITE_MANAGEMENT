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
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.CameraX.CommonCamera;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.dao.entity.HindranceRegisterEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 22/03/2018.
 */

public class HindranceCreateFragment extends Fragment implements View.OnClickListener, FragmentAlertDialog.ConfirmSubmissionListener, CommonCamera {

    View rootView;
    private Context context;
    APIService apiService;
    String work_name, winCode;
    private TextView pictureCount_tv;
    private TextView work_name_tv;
    private TextView wincode_tv;
    private TextView date_of_occurence_tv;
    private TextView date_of_clearance_tv;
    private TextView engg_designation_tv;
    private ImageView engg_signature_iv;
    private ImageView contractor_signature_iv;
    private EditText nature_of_hindrance_et;
    private EditText contractor_applied_date_et;
    private EditText engg_approved_date_et;
    private EditText overlapping_period_et;
    private EditText engg_name_et;
    private EditText contractor_name_et;
    private EditText comments_et;
    private Button submit_btn;
    HindranceRegisterEntity registerEntity;
    private boolean enggSignatureCaptured;
    private boolean contractorSignatureCaptured;
    private LinearLayout imageThumb_ll;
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
    private int pictureCount;
    private static final int MAX_PHOTOS = 5;
    private List<String> imagesList;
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
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.hindrance_create_fragment, container, false);
        context = getActivity();
        LocationAlertUtils.showLocationAlert(context);
        init();
        registerEntity = new HindranceRegisterEntity();
        work_name = requireArguments().getString("work_name");
        winCode = requireArguments().getString("win_code");
        work_name_tv.setText(work_name);
        wincode_tv.setText(winCode);
        contractor_name_et.setText(DBUtils.getContractorName(context, winCode));
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        engg_designation_tv.setText(loginDetails.getDesignation());
        engg_name_et.setText(MessageFormat.format("{0}", loginDetails.getEmployeeName()));
        apiService = ApiUtils.getAPIService();
        imagesList = new ArrayList<>();
        String fileNumber;
        if (getArguments() != null && getArguments().containsKey(Utils.FILE_NUMBER)) {
            fileNumber = getArguments().getString(Utils.FILE_NUMBER, null);
        } else {
            fileNumber = " - ";
        }
        Utils.changeLableName(context, (ViewGroup) rootView);
        Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 4, true, true, 2, new float[]{0.5f, 0.05f, 0.45f}, R.color.background);

        return rootView;
    }

    @SuppressLint("SimpleDateFormat")
    private void init() {
        work_name_tv =  rootView.findViewById(R.id.work_name_tv);
        wincode_tv =  rootView.findViewById(R.id.wincode_tv);
        date_of_occurence_tv =  rootView.findViewById(R.id.date_of_occurence_tv);
        date_of_clearance_tv =  rootView.findViewById(R.id.date_of_clearance_tv);
        engg_designation_tv =  rootView.findViewById(R.id.engg_designation_tv);
        pictureCount_tv =  rootView.findViewById(R.id.picture_count_tv);
        engg_signature_iv =  rootView.findViewById(R.id.engg_signature_iv);
        contractor_signature_iv =  rootView.findViewById(R.id.contractor_signature_iv);
        nature_of_hindrance_et =  rootView.findViewById(R.id.nature_of_hindrance_et);
        contractor_applied_date_et =  rootView.findViewById(R.id.contractor_applied_date_et);
        engg_approved_date_et =  rootView.findViewById(R.id.engg_approved_date_et);
        overlapping_period_et =  rootView.findViewById(R.id.overlapping_period_et);
        engg_name_et =  rootView.findViewById(R.id.engg_name_et);
        contractor_name_et =  rootView.findViewById(R.id.contractor_name_et);
        comments_et =  rootView.findViewById(R.id.comments_et);
        submit_btn =  rootView.findViewById(R.id.submit_btn);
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
        ImageView takePicture_iv =  rootView.findViewById(R.id.take_picture_iv);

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
        takePicture_iv.setOnClickListener(this);

        engg_signature_iv.setOnClickListener(this);
        contractor_signature_iv.setOnClickListener(this);
        submit_btn.setOnClickListener(this);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
        Date date = new Date();
        date_of_occurence_tv.setText(sdf.format(date));
        engg_approved_date_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                Calendar c;
                try {
                    Date currentDate = new Date();
                    SimpleDateFormat sdf;
                    c = Calendar.getInstance();
                    c.setTime(currentDate);
                    if (!engg_approved_date_et.getText().toString().trim().isEmpty()) {
                        c.add(Calendar.DATE, Integer.parseInt(engg_approved_date_et.getText().toString().trim()));    //14 dats add
                        sdf = new SimpleDateFormat("dd MMM yyyy");
                        Date resultdate = new Date(c.getTimeInMillis());
                        registerEntity.setDateOfClearance(resultdate.getTime());
                        String dateInString = sdf.format(resultdate);
                        date_of_clearance_tv.setText(MessageFormat.format("{0}", dateInString));
                    } else {
                        date_of_clearance_tv.setText("");
                    }
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
            }
        });
    }
    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {

        Intent intent = new Intent(getActivity(), SignatureActivity.class);

        switch (v.getId()) {
            case R.id.engg_signature_iv:
                startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;
            case R.id.contractor_signature_iv:
                startActivityForResult(intent, Utils.CAPTURE_CONTRACTOR_SIGNATURE);
                break;
            case R.id.submit_btn:
                validateData();
                break;
            case R.id.take_picture_iv:
                if (pictureCount < MAX_PHOTOS) {
                    openCamera("HINDRANCE_IMAGE");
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
                imagesList.remove(0);
                moveImages(0);
                break;

            case R.id.thumb2_del_iv:
                imagesList.remove(1);
                moveImages(1);
                break;

            case R.id.thumb3_del_iv:
                imagesList.remove(2);
                moveImages(2);
                break;

            case R.id.thumb4_del_iv:
                imagesList.remove(3);
                moveImages(3);
                break;

            case R.id.thumb5_del_iv:
                imagesList.remove(4);
                moveImages(4);
                break;
        }
    }

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imagesList);
        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", true);
        fragment.setArguments(bundle);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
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
//                Log.e(Utils.EXCEPTION, e.toString());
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


    @SuppressLint("SimpleDateFormat")
    private void validateData() {

        registerEntity.setWinCode(winCode);
        Date dateOfO = null;
        try {
            dateOfO = new SimpleDateFormat("dd MMM yyyy").parse(date_of_occurence_tv.getText().toString());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        if (nature_of_hindrance_et.getText().toString().isEmpty()) {
            Toast.makeText(getActivity(), getString(R.string.enter_hindrance), Toast.LENGTH_SHORT).show();
            return;
        }

        if (contractor_applied_date_et.getText().toString().isEmpty()
                || engg_approved_date_et.getText().toString().isEmpty()) {
            Toast.makeText(getActivity(), getString(R.string.enter_day), Toast.LENGTH_SHORT).show();
            return;
        }

        if (!enggSignatureCaptured) {
            Toast.makeText(getActivity(), getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }
        if (!contractorSignatureCaptured) {
            Toast.makeText(context, getString(R.string.contractor_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }
        if (!overlapping_period_et.getText().toString().isEmpty()) {
            registerEntity.setOverlappingPeriod(Integer.parseInt(overlapping_period_et.getText().toString().trim()));
        }


        if (imagesList.size() > 0) {
            registerEntity.setImages(imagesList);
        } else {
            Toast.makeText(getActivity(), getString(R.string.progress_pic_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (contractor_applied_date_et.getText().toString().trim().equals("")) {
            contractor_applied_date_et.setError(getString(R.string.enter_day));
            return;
        }

        if (engg_approved_date_et.getText().toString().trim().equals("")) {
            engg_approved_date_et.setError(getString(R.string.enter_day));
            return;
        }

        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            registerEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            registerEntity.setGpsAddress(Utils.getAddress(context, location));
        }
        registerEntity.setDateOfOccurence(Objects.requireNonNull(dateOfO).getTime());
        registerEntity.setNatureOfHindrance(nature_of_hindrance_et.getText().toString());
        registerEntity.setNumberOfDaysContractorApplied(Integer.parseInt(contractor_applied_date_et.getText().toString().trim()));
        registerEntity.setNumberOfDaysEngineersRecommended(Integer.parseInt(engg_approved_date_et.getText().toString().trim()));
        registerEntity.setRemarks(comments_et.getText().toString());

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            showConfirmationDialog();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet),
                    Toast.LENGTH_LONG).show();
        }


    }

    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);

        /*FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();*/
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                HindranceCreateFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            sendData();
        } else {
            submit_btn.setEnabled(true);
        }
    }


    private void sendData() {
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(registerEntity));
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.sendHindrances(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                dialog.dismiss();
                submit_btn.setEnabled(true);
                if (response.isSuccessful()) {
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
            }
            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
                submit_btn.setEnabled(true);
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
//                case Utils.CAPTURE_IMAGE:
//                    ImageUtil.compressImage(context, ((CameraActivity) requireActivity()).getCapturedImageURI());
//                    pictureCount++;
//                    InputStream is = null;
//                    try {
//                        is = context.getContentResolver().openInputStream(((CameraActivity) requireActivity()).getCapturedImageURI());
//                    } catch (FileNotFoundException e) {
//                        e.printStackTrace();
//                    }
//                    Bitmap thumbImage = BitmapFactory.decodeStream(is);
//
//                    setThumb(thumbImage);
//                    imagesList.add(Utils.convertToBase64(thumbImage));
//                    showImageCount();
//                    if (pictureCount < MAX_PHOTOS) {
//                        showTakePictureAlert();
//                    } else {
//                        //   takePicture_iv.setEnabled(false);
//                        Toast.makeText(context,
//                                getString(R.string.max_photo_limit),
//                                Toast.LENGTH_LONG).show();
//                    }
//
//                    break;
                case Utils.CAPTURE_ENGG_SIGNATURE:
                    String enggPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                    Drawable enggSign = Drawable.createFromPath(enggPath);
                    String encodedImageSign = Utils.convertToBase64Sign(enggPath);
                    registerEntity.setEngineerSignature(encodedImageSign);
                    engg_signature_iv.setImageDrawable(enggSign);
                    enggSignatureCaptured = true;
                    break;

                case Utils.CAPTURE_CONTRACTOR_SIGNATURE:
                    String contractorPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                    String encodedImageSign1 = Utils.convertToBase64Sign(contractorPath);
                    Drawable contractorSign = Drawable.createFromPath(contractorPath);
                    registerEntity.setContractorSignature(encodedImageSign1);
                    contractor_signature_iv.setImageDrawable(contractorSign);
                    contractorSignatureCaptured = true;

                    break;


            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private void showTakePictureAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(getString(R.string.picture_alert));
        builder.setPositiveButton(getString(android.R.string.yes),
                (dialog, which) -> {
                    openCamera("HINDRANCE_IMAGE");
                    dialog.dismiss();

                });
        builder.setNegativeButton(getString(android.R.string.no),
                (dialog, which) -> dialog.dismiss());
        builder.show();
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
    public void cameraActivity() {
        if(getGetUri()!=null && getBitmap()!=null) {
            ImageUtil.compressImage(context, getGetUri());
            pictureCount++;
            setThumb(getBitmap());
            imagesList.add(Utils.convertToBase64(getBitmap()));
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
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.HINDRANCE.name());
        cameraFrament.setCurrentFragment(this);
        FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.add(R.id.container, cameraFrament);
        transaction.commit();
    }
}
