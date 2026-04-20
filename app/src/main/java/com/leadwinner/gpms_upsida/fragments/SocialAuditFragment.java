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
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.CameraActivity;
import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.CameraX.CommonCamera;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.SocialAuditEntity;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.OutPutMediaFilesUtils;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 19/05/2016.
 */
public class SocialAuditFragment extends Fragment implements View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener, CommonCamera {

    private static final int MAX_PHOTOS = 5;
    private static final int CAPTURE_VIDEO_ACTIVITY_REQUEST_CODE = 200;
    String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
    private EditText name_et;
    private EditText contactNo_et;
    private EditText email_et;
    private EditText comments_et;
    private EditText enggName_et;
    private TextView pictureCount_tv, enggDesignation_tv;
    private ImageView video_iv;
    private ImageView videoThumb_iv;
    private ImageView videoPlay_iv;
    private ImageView thumbDel_iv;
    private ImageView enggSignature_iv;
    private ImageView residentSignature_iv;
    private FrameLayout video_frame;
    private Button submit_btn;
    private Uri fileUri;
    private Context context;
    private String winCode;
    private boolean enggSignatureCaptured;
    private List<String> imageList;
    private SocialAuditEntity socialAuditEntity;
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
    private LinearLayout imageThumb_ll;
    private int pictureCount;
    private View rootView;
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
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.social_audit, container, false);
            context = getActivity();
            LocationAlertUtils.showLocationAlert(context);
            name_et = rootView.findViewById(R.id.name_et);
            contactNo_et = rootView.findViewById(R.id.contact_no_et);
            email_et = rootView.findViewById(R.id.email_et);
            comments_et = rootView.findViewById(R.id.comments_et);
            enggName_et = rootView.findViewById(R.id.engg_name_et);
            pictureCount_tv = rootView.findViewById(R.id.picture_count_tv);
            enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
            ImageView picture_iv = rootView.findViewById(R.id.picture_iv);
            video_iv = rootView.findViewById(R.id.video_iv);
            enggSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
            residentSignature_iv = rootView.findViewById(R.id.resident_signature_iv);
            submit_btn = rootView.findViewById(R.id.submit_btn);
            video_frame = rootView.findViewById(R.id.video_frame);
            videoThumb_iv = rootView.findViewById(R.id.video_thumb_iv);
            videoPlay_iv = rootView.findViewById(R.id.video_play_iv);
            thumbDel_iv = rootView.findViewById(R.id.thumb_del_iv);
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
            winCode = requireArguments().getString("win_code");
            socialAuditEntity = new SocialAuditEntity();
            imageList = new ArrayList<>();
            ((MainActivity) context).setToolbarTitle(requireActivity().getResources().getString(R.string.social_audit));
            populateData();
            picture_iv.setOnClickListener(this);
            video_iv.setOnClickListener(this);
            enggSignature_iv.setOnClickListener(this);
            residentSignature_iv.setOnClickListener(this);
            submit_btn.setOnClickListener(this);
        }
        return rootView;
    }

    private void populateData() {
        LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
        if (loginResponseEntity != null) {
            enggDesignation_tv.setText(loginResponseEntity.getDesignation());
            enggName_et.setText(MessageFormat.format("{0}", loginResponseEntity.getEmployeeName()));
        }
        setDataToView();
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.picture_iv:
                if (pictureCount < MAX_PHOTOS) {
                    openCamera(null);
                } else {
                    Toast.makeText(context,
                            getString(R.string.max_photo_limit),
                            Toast.LENGTH_LONG).show();
                }
                break;
            case R.id.video_iv:
                captureVideo();
                break;
            case R.id.engg_signature_iv:
                Intent enggIntent = new Intent(context, SignatureActivity.class);
                startActivityForResult(enggIntent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;
            case R.id.resident_signature_iv:
                Intent residentIntent = new Intent(context, SignatureActivity.class);
                startActivityForResult(residentIntent, Utils.CAPTURE_OTHERS_SIGNATURE);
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
        ArrayList<String> imageNamesList = new ArrayList<>(imageList.size());
        imageNamesList.addAll(imageList);
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", imageNamesList);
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


    private void setDataToView() {
        if (imageList != null && !imageList.isEmpty()) {
            pictureCount = imageList.size();
            pictureCount_tv.setText(MessageFormat.format("{0}", pictureCount));
            pictureCount_tv.setVisibility(View.VISIBLE);
            imageThumb_ll.setVisibility(View.VISIBLE);

            if (pictureCount > 0) {
                thumb1_iv.setImageBitmap(BitmapFactory.decodeFile(imageList.get(0)));
                thumb1Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 1) {
                thumb2_iv.setImageBitmap(BitmapFactory.decodeFile(imageList.get(1)));
                thumb2Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 2) {
                thumb3_iv.setImageBitmap(BitmapFactory.decodeFile(imageList.get(2)));
                thumb3Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 3) {
                thumb4_iv.setImageBitmap(BitmapFactory.decodeFile(imageList.get(3)));
                thumb4Del_iv.setVisibility(View.VISIBLE);
            }
            if (pictureCount > 4) {
                thumb5_iv.setImageBitmap(BitmapFactory.decodeFile(imageList.get(4)));
                thumb5Del_iv.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.VISUALAUDIT.name());
        cameraFrament.setCurrentFragment(this);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.add(R.id.container, cameraFrament);
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.commit();
    }

//    private void dispatchTakePictureIntent() {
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
//        if (takePictureIntent.resolveActivity(Objects.requireNonNull(activity).getPackageManager()) != null) {
//            // Create the File where the photo should go.
//            // If you don't do this, you may get a crash in some devices.
//            long dateTime = new Date().getTime();
//            Uri photoFile = OutPutMediaFilesUtils.getOutputMediaFile("SOCIAL_AUDIT", dateTime, Utils.FILE_TYPE_IMAGE);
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

    private void captureVideo() {
        // create new Intent with Standard Intent action that can be
        // sent to have the camera application capture an video and return it.

        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Method m = StrictMode.class.getMethod(getString(R.string.disableDeathOnFileUriExposure));
                m.invoke(null);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }

        Intent intent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);

        // create a file to save the video
        fileUri = OutPutMediaFilesUtils.getOutputMediaFile("SOCIAL_AUDIT_VIDEO", new Date().getTime(), Utils.FILE_TYPE_VIDEO);

        // set the image file name
        intent.putExtra(MediaStore.EXTRA_OUTPUT, fileUri);

        // set the video image quality to high
        intent.putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 0);

        intent.putExtra(MediaStore.EXTRA_DURATION_LIMIT, 60);
        // start the Video Capture Intent
        startActivityForResult(intent, CAPTURE_VIDEO_ACTIVITY_REQUEST_CODE);
    }

    @Override
    public void cameraActivity() {
        if(getBitmap()!=null && getGetUri()!=null) {
            ImageUtil.compressImage(context, getGetUri());
            pictureCount++;
            Location location = ((MainActivity) context).getLastLocation();
            if (location != null) {
                socialAuditEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
                socialAuditEntity.setCreatedAt(getTime());
            }
            imageList.add(Utils.convertToBase64(getBitmap()));
            showImageCount();
            if (getBitmap() != null) {
                setThumb(getBitmap());
            }
            if (pictureCount < MAX_PHOTOS) {
                showTakePictureAlert();
            } else {
                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
            }
        }
        else {
            Toast.makeText(context, getString(R.string.cancel_Image),Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        CameraActivity activity = (CameraActivity) getActivity();
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
//                case Utils.CAPTURE_IMAGE:
//                    ImageUtil.compressImage(context, ((CameraActivity) requireActivity()).getCapturedImageURI());
//                    pictureCount++;
//                    Location location = Objects.requireNonNull(activity).getLocation();
//                    if (location != null) {
//                        socialAuditEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
//                        socialAuditEntity.setCreatedAt(activity.getDateTime());
//                    }
//                    InputStream is = null;
//                    try {
//                        is = context.getContentResolver().openInputStream(((CameraActivity) getActivity()).getCapturedImageURI());
//                    } catch (FileNotFoundException e) {
//                        e.printStackTrace();
//                    }
//                    Bitmap thumbImage = BitmapFactory.decodeStream(is);
//                    imageList.add(Utils.convertToBase64(thumbImage));
//                    showImageCount();
//                    setThumb(thumbImage);
//                    if (pictureCount < MAX_PHOTOS) {
//                        showTakePictureAlert();
//                    } else {
//                        Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
//                    }
//                    break;
//                case CAPTURE_VIDEO_ACTIVITY_REQUEST_CODE:
//
//                    video_iv.setImageResource(R.drawable.ic_video_tick);
//                    Log.w("SocialAuditFrag", "video stop : ");
//                    if (fileUri.getPath() != null) {
//                        video_frame.setVisibility(View.VISIBLE);
//                        videoThumb_iv.setVisibility(View.VISIBLE);
//                        videoPlay_iv.setVisibility(View.VISIBLE);
//                        Bitmap bmThumbnail = null;
//                        Bitmap bitmap = null;
//                        Uri imageUri = null;
//                        try {
//                            try {
//                                imageUri = data.getData();
//                                //  bitmap = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver(), imageUri);
//                                //    image = MediaStore.Images.Media.getBitmap(getActivity().getContentResolver() , Uri.parse(fileUri.getPath()));
//                                ParcelFileDescriptor parcelFileDescriptor = requireActivity().getContentResolver().openFileDescriptor(imageUri, "r");
//                                FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
//                                bitmap = BitmapFactory.decodeFileDescriptor(fileDescriptor);
//
//                                parcelFileDescriptor.close();
//                            } catch (IOException e) {
//                                e.printStackTrace();
//                            }
//                            try {
//                                bmThumbnail = BitmapFactory.decodeStream(requireActivity().getContentResolver().openInputStream(fileUri));
//                            } catch (IOException e) {
//                                e.printStackTrace();
//                            }
//                        } catch (Exception e) {
//                            e.printStackTrace();
//                        }
//                        videoThumb_iv.setImageBitmap(bmThumbnail);
//                        socialAuditEntity.setVideoFileName(Utils.convertVideoTOBase64(imageUri, context));
//                    }
//                    videoThumb_iv.setOnClickListener(v -> {
//                        String mime = context.getContentResolver().getType(fileUri);
//                        Intent intent = new Intent();
//                        intent.setAction(Intent.ACTION_VIEW);
//                        intent.setDataAndType(fileUri, mime);
//                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
//                        startActivity(intent);
//
//                    });
//                    thumbDel_iv.setOnClickListener(v -> {
//                        final AlertDialog.Builder builder = new AlertDialog.Builder(context);
//                        builder.setTitle(R.string.remove);
//                        builder.setMessage(R.string.delete_alert);
//
//                        builder.setNegativeButton(R.string.cancel, (dialog, which) -> {
//                        });
//                        builder.setPositiveButton(R.string.remove, (dialog, which) -> {
//                            File file = new File(fileUri.getPath());
//                            context.deleteFile(file.getName());
//                            socialAuditEntity.setVideoFileName(null);
//                            video_iv.setImageResource(R.drawable.ic_video);
//                            video_frame.setVisibility(View.GONE);
//                        });
//                        builder.create();
//                        builder.show();
//                    });
//                    break;


                case CAPTURE_VIDEO_ACTIVITY_REQUEST_CODE:
                    video_iv.setImageResource(R.drawable.ic_video_tick);
                    Log.w("SocialAuditFrag", "video stop : ");
                    if (fileUri != null && fileUri.getPath() != null) {
                        video_frame.setVisibility(View.VISIBLE);
                        videoThumb_iv.setVisibility(View.VISIBLE);
                        videoPlay_iv.setVisibility(View.VISIBLE);

                        Bitmap bmThumbnail = null;
                        try {
                            bmThumbnail = BitmapFactory.decodeStream(requireActivity().getContentResolver().openInputStream(fileUri));
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        videoThumb_iv.setImageBitmap(bmThumbnail);

                        // Use fileUri for Base64 conversion
                        socialAuditEntity.setVideoFileName(Utils.convertVideoTOBase64(fileUri, context));
                    }

                    videoThumb_iv.setOnClickListener(v -> {
                        String mime = context.getContentResolver().getType(fileUri);
                        Intent intent = new Intent();
                        intent.setAction(Intent.ACTION_VIEW);
                        intent.setDataAndType(fileUri, mime);
                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        startActivity(intent);

                    });
                    thumbDel_iv.setOnClickListener(v -> {
                        final AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setTitle(R.string.remove);
                        builder.setMessage(R.string.delete_alert);

                        builder.setNegativeButton(R.string.cancel, (dialog, which) -> {});
                        builder.setPositiveButton(R.string.remove, (dialog, which) -> {
                         File file = new File(fileUri.getPath());
                         if (file.exists()) {
                             file.delete(); // Deletes the file from storage
                         }
                         socialAuditEntity.setVideoFileName(null);
                         video_iv.setImageResource(R.drawable.ic_video);
                         video_frame.setVisibility(View.GONE);
                        });
                        builder.create();
                        builder.show();
                    });
                    break;

                case Utils.CAPTURE_ENGG_SIGNATURE:
                    String enggPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                    Drawable enggSign = Drawable.createFromPath(enggPath);
                    String encodedImageSign = Utils.convertToBase64Sign(enggPath);
                    socialAuditEntity.setEngineerSignature(encodedImageSign);
                    enggSignature_iv.setImageDrawable(enggSign);
                    enggSignatureCaptured = true;
                    break;

                case Utils.CAPTURE_OTHERS_SIGNATURE:
                    String residentPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                    Drawable residentSign = Drawable.createFromPath(residentPath);
                    String encodedImageSign1 = Utils.convertToBase64Sign(residentPath);
                    socialAuditEntity.setResidentSignature(encodedImageSign1);
                    residentSignature_iv.setImageDrawable(residentSign);
                    break;

            }
        }
    }

    private void showImageCount() {
        if (imageList.size() > 0) {
            pictureCount_tv.setText(MessageFormat.format("{0}", imageList.size()));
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
                    openCamera(null);
                    dialog.dismiss();

                });
        builder.setNegativeButton(getString(android.R.string.no),
                (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void validateEntries() {
        String name = name_et.getText().toString();
        String contactNo = contactNo_et.getText().toString();
        String email = email_et.getText().toString();
        String comments = comments_et.getText().toString();

        if (Validation.isValidText(name)) {
            socialAuditEntity.setResidentName(name);
            name_et.setError(null);
        } else {
            name_et.setError(getString(R.string.name_req));
            return;
        }
        if (Validation.isValidText(contactNo)) {
            if (!contactNo.isEmpty() && (contactNo.charAt(0) == '6'
                    || contactNo.charAt(0) == '7' || contactNo.charAt(0) == '8'
                    || contactNo.charAt(0) == '9')) {
                socialAuditEntity.setResidentMobileNumber(contactNo);
                contactNo_et.setError(null);
            } else {
                contactNo_et.setError(getString(R.string.valid_mobile_number));
                return;
            }
        } else {
            contactNo_et.setError(getString(R.string.mobile_no_req));
            return;
        }
        if (!email.isEmpty() && !email.matches(emailPattern)) {
            email_et.setError("please enter valid email id");
            return;
        }

        if (Validation.isValidText(email)) {
            socialAuditEntity.setResidentEmail(email);
        }

        if (Validation.isValidText(comments)) {
            socialAuditEntity.setFeedback(comments);
        }

        socialAuditEntity.setImagesFileNames(imageList);

        if (imageList.size() > 0) {
        } else {
            Toast.makeText(context, getString(R.string.progress_pic_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (socialAuditEntity.getVideoFileName() == null) {
            Toast.makeText(context, getString(R.string.toast_video_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (!enggSignatureCaptured) {
            Toast.makeText(context, getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }
        socialAuditEntity.setWinCode(winCode);
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            socialAuditEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }
        socialAuditEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_SOCIAL_AUDIT));
        showConfirmationDialog();
    }

    public void saveVisualAuditData() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, null);
        mobileRequestEntity.setResidentSignature(socialAuditEntity.getResidentSignature());
        mobileRequestEntity.setEngineerSignature(socialAuditEntity.getEngineerSignature());
        mobileRequestEntity.setVideoFile(socialAuditEntity.getVideoFileName());
        mobileRequestEntity.setImages(imageList);
        mobileRequestEntity.setCreatedAt(socialAuditEntity.getCreatedAt());
        mobileRequestEntity.setAuditString(new Gson().toJson(socialAuditEntity));
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getVisualAuditSave(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                dialog.dismiss();
                if (response.code() == Utils.CREATED) {
                    Toast.makeText(context, getString(R.string.toast_social_audit_success), Toast.LENGTH_SHORT).show();
                    ((FragmentActivity) context).getSupportFragmentManager().popBackStackImmediate();
                } else {
                    Toast.makeText(context, getString(R.string.toast_social_audit_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                dialog.dismiss();
                t.printStackTrace();
                Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
            }
        });
    }

//    public String videoEncoded(File file) {
//        InputStream inputStream;
//        String encodedFile= "", lastVal;
//        try {
//            inputStream = new FileInputStream(file.getAbsolutePath());
//
//            byte[] buffer = new byte[10240];//specify the size to allow
//            int bytesRead;
//            ByteArrayOutputStream output = new ByteArrayOutputStream();
//            Base64OutputStream output64 = new Base64OutputStream(output, Base64.DEFAULT);
//
//            while ((bytesRead = inputStream.read(buffer)) != -1) {
//                output64.write(buffer, 0, bytesRead);
//            }
//            output64.close();
//            encodedFile =  output.toString();
//        } catch (IOException e1 ) {
//            e1.printStackTrace();
//        }
//        lastVal = encodedFile;
//        return lastVal;
//    }

    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);
        Log.w("SocialAuditFrag", socialAuditEntity.toString());
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                SocialAuditFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
                saveVisualAuditData();
            } else {
                Toast.makeText(context,
                        getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
                submit_btn.setEnabled(true);
            }
        } else {
            submit_btn.setEnabled(true);
        }
    }
}
