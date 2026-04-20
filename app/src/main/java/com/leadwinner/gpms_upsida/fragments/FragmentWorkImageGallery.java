package com.leadwinner.gpms_upsida.fragments;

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
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.MediaStore;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;


import com.google.android.gms.maps.model.LatLng;
import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.CameraActivity;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.GalleryGridAdapter;
import com.leadwinner.gpms_upsida.dao.entity.EtlImageUpload;
import com.leadwinner.gpms_upsida.dao.entity.GalleryImagesEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.OutPutMediaFilesUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.Utils;
//import com.nbsp.materialfilepicker.MaterialFilePicker;
//import com.nbsp.materialfilepicker.ui.FilePickerActivity;
/*import com.vincent.filepicker.Constant;
import com.vincent.filepicker.activity.NormalFilePickActivity;*/

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
/*import java.util.regex.Pattern;


import easyfilepickerdialog.kingfisher.com.library.model.DialogConfig;
import easyfilepickerdialog.kingfisher.com.library.model.SupportFile;
import easyfilepickerdialog.kingfisher.com.library.view.FilePickerDialogFragment;*/
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class FragmentWorkImageGallery extends Fragment implements  View.OnClickListener
       {

    private View rootView;
    private GridView images_gv;
    private TextView msg_tv,winCode_tv,workName_tv,save;
    private List<String> images;
    private Context context;
    private ProgressDialog dialog;
    private GalleryImagesEntity galleryImagesEntity;
    private Bundle bundle;
    private List<String> itemsImageListEncoded;
    private TextView locationAccuracy_tv;
    InceptionLocationEntity locationEntity;
    private int index;
    private EtlImageUpload workInceptionEntity;
    private List<String> itemsImageList;
    private List<InceptionLocationEntity> locationsList;
    private static final int MAX_PHOTOS = 5;
    private LinearLayout images_linearLayout;
    private HorizontalScrollView imageL;
    APIService apiService;
    private Button capture_btn;

    public static final int RC_PHOTO_PICKER_PERM = 123;
    public static final int RC_FILE_PICKER_PERM = 321;
    private static final int CUSTOM_REQUEST_CODE = 532;
    private int MAX_ATTACHMENT_COUNT = 10;
    private ArrayList<String> photoPaths = new ArrayList<>();
    private ArrayList<String> docPaths = new ArrayList<>();

    private static final String          //If you need to show a few different mode pickers in one activity,
            PICK_DIALOG = "PICK_DIALOG";  //you can distinguish them by this tag in onResult callback.
    final String rootPath = Environment.getExternalStorageDirectory().getAbsolutePath();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater
                .inflate(R.layout.fragment_gallery, container, false);
        workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        winCode_tv=(TextView)rootView.findViewById(R.id.win_code_tv);
        images_gv = (GridView) rootView.findViewById(R.id.images_gv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        save = (TextView) rootView.findViewById(R.id.upload_tv);
        imageL=(HorizontalScrollView)rootView.findViewById(R.id.imageL);
        images_linearLayout=(LinearLayout)rootView.findViewById(R.id.images_ll);
        capture_btn=(Button) rootView.findViewById(R.id.capture_btn);

        context=getActivity();
        bundle=getArguments();
        Log.w("bundle",bundle.toString());
        workName_tv.setText(""+bundle.getString("work_name"));
        winCode_tv.setText(""+bundle.getString("win_code"));
        getImages();
        if (getArguments()!=null&&getArguments().getString("type").equals("etl"))
        {
            imageL.setVisibility(View.VISIBLE);
            capture_btn.setVisibility(View.VISIBLE);

        }

        apiService = ApiUtils.getAPIService();


        itemsImageList = new ArrayList<String>();
        locationsList = new ArrayList<>();
        workInceptionEntity = new EtlImageUpload();

        save.setOnClickListener(this);
        capture_btn.setOnClickListener(this);

        images_gv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
               /* Bundle bundle = new Bundle();
                bundle.putStringArrayList("image_list", (ArrayList<String>) images);
                FragmentTransaction ft = getActivity().getSupportFragmentManager()
                        .beginTransaction();
                Fragment fragment = new FullViewFragment();
                bundle.putInt("position", position);
                fragment.setArguments(bundle);
                ft.replace(R.id.container, fragment);
               // ft.addToBackStack(fragment.getClass().getName());
                ft.commit();*/
                DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("image_list", (ArrayList<String>) images);
                bundle.putInt("position", position);
                bundle.putBoolean("is_local_image", false);
                fragment.setArguments(bundle);
                FragmentManager manager = getActivity().getSupportFragmentManager();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                fragment.show(fragmentTransaction, "Dialog");
            }
        });



        return rootView;
    }


    private void getImages() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            // new getImagesTask().execute();
            getImageListData();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet),
                    Toast.LENGTH_LONG).show();
        }
    }

    private void getImageListData() {
        APIService apiService = ApiUtils.getAPIService();

        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, bundle.getString("win_code"));

        apiService.getImages(mobileRequestEntity).enqueue(new Callback<GalleryImagesEntity>() {
            @Override
            public void onResponse(Call<GalleryImagesEntity> call, Response<GalleryImagesEntity> response) {
                dialog.dismiss();
                if (response.isSuccessful()) {
                    galleryImagesEntity  =response.body();
                    /*if (galleryImagesEntity != null) {*/
                        if (galleryImagesEntity.getMbRecordingImages()!=null &&!galleryImagesEntity.getMbRecordingImages().isEmpty() && getArguments().getString("type").equals("recording")) {
                            images = galleryImagesEntity.getMbRecordingImages();
                        }
                        else if (galleryImagesEntity.getMilestoneImages()!=null &&!galleryImagesEntity.getMilestoneImages().isEmpty() && getArguments().getString("type").equals("inspection") ) {
                            images = galleryImagesEntity.getMilestoneImages();
                        }
                        else  if (galleryImagesEntity.getDprImages()!=null &&!galleryImagesEntity.getDprImages().isEmpty() && getArguments().getString("type").equals("dpr") ){
                            images=galleryImagesEntity.getDprImages();
                        }
                        else  if (galleryImagesEntity.getEtlImageArray()!=null && !galleryImagesEntity.getEtlImageArray().isEmpty() && getArguments().getString("type").equals("etl") ){
                            images=galleryImagesEntity.getEtlImageArray();
                          //  Utils.choose(getActivity());
                        }

                        if (images != null && !images.isEmpty()) {
                            images_gv.setAdapter(new GalleryGridAdapter(getActivity(),
                                    R.layout.fragment_gallery, R.layout.grid_item_layout, images,true,false));
                            msg_tv.setVisibility(View.GONE);
                        } else {
                            msg_tv.setVisibility(View.VISIBLE);
                        }

                    /*}else {
                        msg_tv.setVisibility(View.VISIBLE);
                    }*/
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }  else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                    // DBUtils.logout(context);
                }
            }

            @Override
            public void onFailure(Call<GalleryImagesEntity> call, Throwable t) {
                dialog.dismiss();
                Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    public void onBack() {
        ((MainActivity) getActivity()).onBack();

    }


    @Override
    public void onClick(View view) {
        switch (view.getId())
        {
            case  R.id.upload_tv:
            {
               sendData();
               break;
            }
            case  R.id.capture_btn:
            {
               if (itemsImageListEncoded==null)
               {
                   itemsImageListEncoded = new ArrayList<String>();
               }
              if (itemsImageListEncoded!=null&&itemsImageListEncoded.size()<5)
              {
                  imageL.setVisibility(View.VISIBLE);
                //  setLocationDetails();


                  onPickPhoto();

              }else
              {
                  Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
              }
              break;
            }

        }
    }


    private void setLocationDetails() {
        Location location = ((MainActivity) getActivity()).getLastLocation();
        if (location != null) {
           // Utils.showLocationAccuracy(context, locationAccuracy_tv);

            locationEntity = new InceptionLocationEntity();
            locationEntity.setCreatedAt(new Date().getTime());
            locationEntity.setSequence(++index);
            locationEntity.setLatLng(new LatLng(location.getLatitude(), location.getLongitude()));
            locationEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            locationEntity.setAccuracy(location.getAccuracy());
            locationEntity.setImageIdentificationReferenceNumber(UUID.randomUUID().toString());

            locationsList.add(locationEntity);

            workInceptionEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());

            dispatchTakePictureIntent(locationEntity.getImageIdentificationReferenceNumber());

            /*mMap = null;
            initMap();*/
        } else {
            Toast.makeText(context, getString(R.string.toast_location_failure), Toast.LENGTH_SHORT).show();
        }
    }
    private void dispatchTakePictureIntent(String imageName) {
        PackageManager packageManager = context.getPackageManager();
        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
            Toast.makeText(context, getString(R.string.no_camera),
                    Toast.LENGTH_SHORT).show();
            return;
        }

        //For android version 7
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
            Uri photoFile = OutPutMediaFilesUtils.getOutputMediaFile(imageName, dateTime, Utils.FILE_TYPE_IMAGE);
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
    public void onPickPhoto() {
        int maxCount = MAX_ATTACHMENT_COUNT - docPaths.size();
        if ((docPaths.size() + photoPaths.size()) == MAX_ATTACHMENT_COUNT) {
            Toast.makeText(getActivity(), "Cannot select more than " + MAX_ATTACHMENT_COUNT + " items",
                    Toast.LENGTH_SHORT).show();
        } else {

       /*     new MaterialFilePicker()
                    .withActivity(this)
                    .withRequestCode(1)
                    .withFilter(Pattern.compile(".*\\.txt$")) // Filtering files and directories by file name using regexp
                    .withFilterDirectories(true) // Set directories filterable (false by default)
                    .withHiddenFiles(true) // Show hidden files and folders
                    .start();
            DialogConfig dialogConfig = new DialogConfig.Builder()
                    .enableMultipleSelect(true) // default is false
                    .enableFolderSelect(false) // default is false
                    .initialDirectory(Environment.getExternalStorageDirectory().getAbsolutePath()) // default is sdcard
                    .supportFiles(new SupportFile(".doc",R.drawable.doc),new SupportFile(".docx",R.drawable.doc),
                            new SupportFile(".xls", R.drawable.xls), new SupportFile(".xlsx", R.drawable.xls),new SupportFile(".pdf", R.drawable.pdf)) // default is showing all file types.
                    .build();


            new FilePickerDialogFragment.Builder()
                    .configs(dialogConfig)
                   .onFilesSelected(new FilePickerDialogFragment.OnFilesSelectedListener() {
                        @Override
                        public void onFileSelected(List<File> list) {
                            Log.e("file11", "total Selected file: " + list.size());
                            for (File file : list) {
                                Log.e("file", "Selected file: " + file.getAbsolutePath());
                            }
                        }
                    })

                    .build()
                    .show(getActivity().getSupportFragmentManager(), null);
        }*/

       /* new MaterialFilePicker()
                .withActivity(getActivity())
                .withRequestCode(1)
                .withFilterDirectories(true) // Set directories filterable (false by default)
                .withHiddenFiles(true) // Show hidden files and folders
                .start();
*/
       /* Intent intent4 = new Intent(context, NormalFilePickActivity.class);
        intent4.putExtra(Constant.MAX_NUMBER, 9);
        intent4.putExtra(NormalFilePickActivity.SUFFIX, new String[] {"xlsx", "xls", "doc", "docx", "ppt", "pptx", "pdf"});
        startActivityForResult(intent4, Constant.REQUEST_CODE_PICK_FILE);
*/
       // onPickDoc();
    }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
                case Utils.CAPTURE_IMAGE:
                    try
                    {
                        CameraActivity activity = (CameraActivity) getActivity();
                    ImageUtil.compressImage(context, ((CameraActivity) getActivity()).getCapturedImageURI());

                    ImageEntity imageEntity = new ImageEntity();
                    imageEntity.setImage(activity.getCurrentPhotoPath());
                    imageEntity.setCreatedAt(activity.getDateTime());

                    String encodedImage = Utils.convertToBase64(activity.getCurrentPhotoPath());
                    itemsImageList.add(activity.getCurrentPhotoPath());
                    itemsImageListEncoded.add(encodedImage);

                    List<ImageEntity> imageList = locationsList.get(index - 1).getFieldImages();
                    if (imageList == null) {
                        imageList = new ArrayList<>();
                    }
                    imageList.add(imageEntity);



                  //  showLocations();
                        workInceptionEntity.setWinCode(bundle.getString("win_code"));
                    workInceptionEntity.setImageFileNames(itemsImageListEncoded);

                    final String path=activity.getCurrentPhotoPath();
                    LayoutInflater inflater  = (LayoutInflater)context. getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                    final View rowView = inflater.inflate(R.layout.image_thumbnail, null);
                    ImageView img_thumb = (ImageView) rowView.findViewById(R.id.img_thumb);
                    //  delete_image = (ImageView) rowView.findViewById(R.id.thumb1_del_iv);
                    Bitmap ThumbImage = BitmapFactory.decodeFile(path);
                    if (ThumbImage!=null) {
                        img_thumb.setImageBitmap(ThumbImage);
                        images_linearLayout.setVisibility(View.VISIBLE);
                        save.setVisibility(View.VISIBLE);
                        images_linearLayout .addView(rowView);
                    }

                    final int position = images_linearLayout.indexOfChild(rowView);
                    Log.w("MilestoneFrag", "add child : "+position);
                    img_thumb.setTag(position);
                    //  delete_image.setTag(position);
                    img_thumb.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            int position = (Integer) v.getTag();
                            showFullImage(position,itemsImageList);
                        }
                    });

                        locationsList.get(index - 1).setFieldImages(imageList);
                        if (imageList.size() < MAX_PHOTOS) {
                            showTakePictureAlert();
                        } else {
                            Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
                        }
                    }catch (Exception e)
                    {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }


                    break;

                case Utils.CAPTURE_ENGG_SIGNATURE:
                    String enggPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                    Drawable enggSign = Drawable.createFromPath(enggPath);
                    String encodedImageSign = Utils.convertToBase64Sign(enggPath);

                   // workInceptionEntity.setEngineerSignature(encodedImageSign);

                    break;
            }

            if (requestCode == 1) {
              //  String filePath = data.getStringExtra(FilePickerActivity.RESULT_FILE_PATH);
                // Do anything with file
            }
        } else {
            if (requestCode == Utils.CAPTURE_IMAGE && locationsList.get(index - 1).getFieldImages() == null) {
                Toast.makeText(context, getString(R.string.inception_picture_toast), Toast.LENGTH_LONG).show();
                locationsList.remove(index - 1);
                --index;
                //showLocations();
                /*mMarkers.get(index-1).remove();
                mMarkers.remove(index-1);
                --index;
                showLocations();*/
                /*mMap = null;
                initMap();*/
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
    private void showFullImage(int position, List<String> imageList) {
        //    List<String> imageNamesList = new ArrayList<>(itemsImageList.size());
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageList);
        FragmentTransaction ft = getActivity().getSupportFragmentManager()
                .beginTransaction();
        Fragment fragment = new FullViewFragment();
        bundle.putBoolean("is_single image_view",false);
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", true);
        fragment.setArguments(bundle);
        ft.replace(R.id.container, fragment);

        ft.commit();

    }

    private void showTakePictureAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.picture_alert));
        builder.setPositiveButton(getString(android.R.string.yes),
                new DialogInterface.OnClickListener() {

                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dispatchTakePictureIntent(locationsList.get(index - 1).getImageIdentificationReferenceNumber());
                        dialog.dismiss();

                    }
                });
        builder.setNegativeButton(getString(android.R.string.no),
                new DialogInterface.OnClickListener() {

                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();

                    }
                });
        builder.show();
    }
    public void sendData(){
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));

        //submit_btn.setEnabled(true);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,new Gson().toJson(workInceptionEntity));
        apiService.sendEtlImages(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                dialog.dismiss();
                Log.w("Http",""+response.toString());
                if (response.code()==Utils.CREATED) {
                    Toast.makeText(context, getString(R.string.etlImageUploaded), Toast.LENGTH_SHORT).show();
                    getImages();

                    save.setVisibility(View.GONE);
                    imageL.setVisibility(View.GONE);
                    images_linearLayout.removeAllViewsInLayout();
                    //getActivity().getSupportFragmentManager().popBackStackImmediate();
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, getString(R.string.toast_inception_failure), Toast.LENGTH_SHORT).show();
                    //submit_btn.setEnabled(true);
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                dialog.dismiss();
                Log.w("Http",""+t.toString());
                Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
            }
        });
    }




}
