package com.leadwinner.gpms_upsida.fragments;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.UiSettings;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.CameraX.CommonCamera;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.InceptionInfoViewAdapter;
import com.leadwinner.gpms_upsida.dao.InceptionDraftRoom;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class InceptionViewFragment extends Fragment implements CommonCamera, OnMapReadyCallback, Callback<JsonElement>, Toolbar.OnMenuItemClickListener {

    ProgressDialog progressDialog;
    LinearLayout Maincontainer;
    private View rootView;
    private MapView mMapView;
    private TextView main_category_tv;
    private TextView enggDesignation_tv;
    private TextView comments_et;
    private TextView enggName_et;
    private TextView msg_tv;
    private TextView location_accuracy_tv;
    private TextView user_dept_tv;
    private ImageView enggSignature_iv;
    private GoogleMap mMap;
    private Context context;
    List<Marker> mMarkers;
    private List<InceptionLocationEntity> locationsList;
    private WorkInceptionEntity workInceptionEntity;
    private LinearLayout images_ll;
    private List<String> fieldImages;
    private LinearLayout ll_data_availble;
    private String winCode;
    private LoginResponseEntity loginDetails;
    private TextView approvalLogs;
    private TextView scheme_tv;
    private boolean isEditMode = false;
    private boolean isSubmitEnabled = false;
    private LinearLayout retakeButtonContainer;
    private List<ImageEntity> imageList = new ArrayList<>();
    private List<String> serverImagePaths = new ArrayList<>();



    private String imagePath;
    private Uri getUri;
    private Bitmap bitmap;
    private  long time;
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
    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Override
    public void cameraActivity() {
        if (getGetUri() != null && getImagePath() != null) {
            // Directly add the new image to your fieldImages list for simplicity
            // You can upload/save this image as per your actual backend API structure
            ImageUtil.compressImage(context, getGetUri());

            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setImage(Utils.convertToBase64(getBitmap()));
            imageEntity.setCreatedAt(getTime());

            Location location = ((MainActivity) context).getLastLocation();
            if (location != null) {
                imageEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            }

            imageList.add(imageEntity);

            fieldImages.add(getImagePath()); // Note: ImagePath contains the file path of captured image
            if (workInceptionEntity.getLocations() != null && !workInceptionEntity.getLocations().isEmpty()) {
                workInceptionEntity.getLocations().get(0).getImageFileNames().add(getImagePath());
            }
            serverImagePaths.add(null);

            // Refresh the image list to show new retake image
            isSubmitEnabled = true;
            refreshImagesView();

            Toast.makeText(context, "Image Retake Successful", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Image capture canceled", Toast.LENGTH_SHORT).show();
        }
    }




    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MapsInitializer.initialize(requireActivity().getApplicationContext());
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        rootView = inflater.inflate(R.layout.inception_view, container, false);

        context = getActivity();
        mMapView = rootView.findViewById(R.id.map);


        enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
        comments_et = rootView.findViewById(R.id.comments_et);
        enggName_et = rootView.findViewById(R.id.engg_name_et);
        main_category_tv = rootView.findViewById(R.id.main_category_tv);
        user_dept_tv = rootView.findViewById(R.id.user_dept_tv);
        enggSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
        images_ll = rootView.findViewById(R.id.images_ll);
        ll_data_availble = rootView.findViewById(R.id.ll_data_availble);
        msg_tv = rootView.findViewById(R.id.msg_tv);
        location_accuracy_tv = rootView.findViewById(R.id.location_accuracy_tv);
        Maincontainer = rootView.findViewById(R.id.layout_root);

        locationsList = new ArrayList<>();
        fieldImages = new ArrayList<>();
        workInceptionEntity = new WorkInceptionEntity();
        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (getArguments() != null && getArguments().containsKey("winCode")) {
            winCode = getArguments().getString("winCode", null);
            ((MainActivity) (context)).setAllStagesWorkWincode(winCode);
        }
        ((MainActivity) context).setToolbarTitle(winCode);
        scheme_tv = rootView.findViewById(R.id.scheme_tv);
        loginDetails = Utils.getLoginDetails(context);
        if (Utils.isEnabled(context, Utils.MODULES.CLIENT)) {
            scheme_tv.setVisibility(View.VISIBLE);
            user_dept_tv.setVisibility(View.VISIBLE);
        } else {
            scheme_tv.setVisibility(View.GONE);
            user_dept_tv.setVisibility(View.GONE);
        }

        approvalLogs = rootView.findViewById(R.id.approvalLogs);
        approvalLogs.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            bundle.putString("detailEstimatedId", "");
            bundle.putString("winCode", winCode);
            bundle.putString("workFlowType", Utils.ApprovalStages.INCP.name());
            DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
            historyListFragment.setArguments(bundle);
            historyListFragment.setCancelable(false);
            historyListFragment.show(fragmentTransaction, "Dialog");
        });
        mMap = null;
        mMapView.onCreate(savedInstanceState);

        mMapView.getMapAsync(this);

        MapsInitializer.initialize(requireActivity());
        mMapView.setOnTouchListener((v, event) -> {
            ((ScrollView) rootView).requestDisallowInterceptTouchEvent(true);
            return mMapView.onTouchEvent(event);
        });

        //  NEW CODE: Handle Edit Icon logic
        ImageView editImagesIv = rootView.findViewById(R.id.edit_images_iv);
        editImagesIv.setOnClickListener(v -> {
            isEditMode = !isEditMode;
            refreshImagesView();  // Method to refresh image list with delete icons
        });

        getGetInceptionInfo();

        retakeButtonContainer = rootView.findViewById(R.id.retake_button_container);

        return rootView;
    }

    private void prepareLocationEntitiesForUpdate() {
        for (InceptionLocationEntity location : workInceptionEntity.getLocations()) {
            // Ensure fieldImages list is not null
            if (location.getFieldImages() == null) {
                location.setFieldImages(new ArrayList<>());
            }
            // Ensure imageName list is not null
            if (location.getImageName() == null) {
                location.setImageName(new ArrayList<>());
            }

            // Sync imageFileNames count with fieldImages size (safe fallback)
            if (location.getImageFileNames() == null) {
                location.setImageFileNames(new ArrayList<>());
            }

            // VERY IMPORTANT: If you have imageFileNames updated, but fieldImages empty,
            // we fill fieldImages as blank placeholders just for server compatibility.
            while (location.getFieldImages().size() < location.getImageFileNames().size()) {
                location.getFieldImages().add(new ImageEntity());
            }

            while (location.getImageName().size() < location.getImageFileNames().size()) {
                location.getImageName().add("");  // default empty names
            }
        }
    }

    private Bitmap downloadImageFromUrl(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream input = connection.getInputStream();
            return BitmapFactory.decodeStream(input);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public String downloadAndSaveServerImage(String urlString, String winCode, int index) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream input = connection.getInputStream();
            Bitmap bitmap = BitmapFactory.decodeStream(input);

            if (bitmap != null) {
                File directory = new File(context.getFilesDir(), "InceptionImages");
                if (!directory.exists()) {
                    directory.mkdirs();
                }

                String fileName = winCode + "_img_" + index + ".jpg";
                File file = new File(directory, fileName);
                FileOutputStream fos = new FileOutputStream(file);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fos);
                fos.close();

                return file.getAbsolutePath();  // Return local file path
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private String getFullUrl(String imagePath) {
        if (imagePath.startsWith("http") || imagePath.startsWith("https")) {
            return imagePath;
        } else {
            return HttpHelper.IMAGE_URL + imagePath;
        }
    }


    private void convertImagesToBase64BeforeSubmit() {
        if (workInceptionEntity != null && workInceptionEntity.getLocations() != null && !workInceptionEntity.getLocations().isEmpty()) {

            for (InceptionLocationEntity location : workInceptionEntity.getLocations()) {

                List<String> base64List = new ArrayList<>();

                for (int i = 0; i < location.getImageFileNames().size(); i++) {
                    String imagePath = location.getImageFileNames().get(i);
                    String serverPath = (i < serverImagePaths.size()) ? serverImagePaths.get(i) : null;

                    Bitmap bitmap = null;
                    try {
                        File file = new File(imagePath);
                        if (file.exists()) {
                            bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
                        } else if (serverPath != null) {
                            bitmap = downloadImageFromUrl(serverPath);
                        }

                        if (bitmap != null) {
                            String encodedBase64 = Utils.convertToBase64(bitmap);
                            base64List.add(encodedBase64);

                            // Also update FieldImages
                            ImageEntity imageEntity;
                            if (i < location.getFieldImages().size()) {
                                imageEntity = location.getFieldImages().get(i);
                            } else {
                                imageEntity = new ImageEntity();
                                location.getFieldImages().add(imageEntity);
                            }
                            imageEntity.setImage(encodedBase64);
                        } else {
                            base64List.add("");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        base64List.add("");
                    }
                }

                // VERY VERY IMPORTANT LINE — this solves your problem finally 👇👇👇
                location.setImageFileNames(base64List);  // now imageFileNames itself has base64 data
            }
        }
    }







    private void refreshImagesView() {
        images_ll.removeAllViews();  // Clear previous images
        retakeButtonContainer.removeAllViews();  // Clear previous retake button
        List<String> images = workInceptionEntity.getLocations().get(0).getImageFileNames();


        // Create new LinearLayout to hold all images horizontally or vertically
        LinearLayout imagesContainer = new LinearLayout(context);
        imagesContainer.setOrientation(LinearLayout.HORIZONTAL); // or VERTICAL if you want column view

//        LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams(
//                LinearLayout.LayoutParams.MATCH_PARENT,
//                LinearLayout.LayoutParams.WRAP_CONTENT);
//        imagesContainer.setLayoutParams(containerParams);

        for (int i = 0; i < images.size(); i++) {
            // Inflate custom image layout which includes delete icon
            View imageContainer = LayoutInflater.from(context).inflate(R.layout.image_with_delete, null);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(320,380);
            params.setMargins(10, 0, 10, 0);  // <-- Add left-right margins
            imageContainer.setLayoutParams(params);

            ImageView imageView = imageContainer.findViewById(R.id.img_thumb);
            ImageView deleteIcon = imageContainer.findViewById(R.id.delete_icon);

            String imagePath = images.get(i);

            if (imagePath.startsWith("http") || imagePath.startsWith("https")) {
                Picasso.get().load(imagePath)
                        .placeholder(R.drawable.ic_loading)
                        .into(imageView);
            } else if (imagePath.startsWith("/")) {
                // Local file path case
                File imgFile = new File(imagePath);
                Picasso.get().load(imgFile)
                        .placeholder(R.drawable.ic_loading)
                        .into(imageView);
            }
            else {
                Picasso.get().load(HttpHelper.IMAGE_URL + imagePath)
                        .placeholder(R.drawable.ic_loading)
                        .into(imageView);
            }


            // Tagging the index for identification on delete
            imageView.setTag(i);
            deleteIcon.setTag(i);

            // Show delete icon only if edit mode is ON
            deleteIcon.setVisibility(isEditMode ? View.VISIBLE : View.GONE);

            // Delete click listener
            deleteIcon.setOnClickListener(v -> {
                int index = (int) v.getTag();

                new AlertDialog.Builder(context)
                        .setTitle("Confirm Delete")
                        .setMessage("Are you sure you want to delete this image?")
                        .setPositiveButton("OK", (dialog, which) -> {
//                            dialog.dismiss();  // for now OK just dismisses
                            images.remove(index);
                            serverImagePaths.remove(index);
                            isSubmitEnabled = true;
//                            for (InceptionLocationEntity loc : workInceptionEntity.getLocations()) {
//                                loc.getImageFileNames().remove(index);
//                            }
                            refreshImagesView();

                        })
                        .setNegativeButton("Cancel", (dialog, which) -> {
                            dialog.dismiss();  // cancel also dismisses
                        })
                        .show();
            });

            // (Optional) Click to view full image
            imageView.setOnClickListener(v -> {
                int position = (int) v.getTag();
                showFullImage(position);
            });

            // Add the view dynamically into images_ll
            images_ll.addView(imageContainer);
        }


        if (isEditMode) {
            LinearLayout buttonLayout = new LinearLayout(context);
            buttonLayout.setOrientation(LinearLayout.HORIZONTAL);
            buttonLayout.setGravity(android.view.Gravity.CENTER_HORIZONTAL);

            TextView retakeBtn = new TextView(context);
            retakeBtn.setText("Add More");
            retakeBtn.setTextColor(Color.WHITE);
            retakeBtn.setBackgroundResource(R.drawable.rounded_button_bg); // You can create your rounded button drawable
            retakeBtn.setPadding(30, 20, 30, 20);
            LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            buttonParams.setMargins(20, 30, 20, 20);
//            buttonParams.gravity = android.view.Gravity.CENTER_HORIZONTAL;

            retakeBtn.setLayoutParams(buttonParams);

            retakeBtn.setOnClickListener(v -> openCamera("INCEPTION_UPDATE_IMAGE"));
            buttonLayout.addView(retakeBtn);

            if (isSubmitEnabled) {
                TextView submitBtn = new TextView(context);
                submitBtn.setText("Submit");
                submitBtn.setTextColor(Color.WHITE);
                submitBtn.setBackgroundResource(R.drawable.rounded_button_bg);
                submitBtn.setPadding(30, 20, 30, 20);
                LinearLayout.LayoutParams submitParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                submitParams.setMargins(20, 30, 20, 20);
                submitBtn.setLayoutParams(submitParams);

                submitBtn.setOnClickListener(v -> {
                    Toast.makeText(context, "Submit clicked!", Toast.LENGTH_SHORT).show();
                    // call your submit API here
//                    if (workInceptionEntity.getLocations() != null && !workInceptionEntity.getLocations().isEmpty()) {
//                        for (InceptionLocationEntity location : workInceptionEntity.getLocations()) {
//                            location.setImageFileNames(new ArrayList<>(fieldImages));
//                        }
//                    }
                    prepareLocationEntitiesForUpdate();

                    new Thread(() ->{
                        convertImagesToBase64BeforeSubmit();
                        requireActivity().runOnUiThread(() ->{
                            workInceptionEntity.setEdited(true);
                            workInceptionEntity.setSyncStatus(DBUtils.SYNC_OUTBOX);
                            InceptionDraftRoom.saveOrUpdateInception(context, workInceptionEntity);
                            callUpdateInceptionDraftAPI(workInceptionEntity);
                            isSubmitEnabled = false;
                            isEditMode = false;
                            refreshImagesView();  // optional: hide button after submit
                        });

                    }).start();

                });




                buttonLayout.addView(submitBtn);
            }
            retakeButtonContainer.addView(buttonLayout);
            retakeButtonContainer.setVisibility(View.VISIBLE);
        } else {
            retakeButtonContainer.setVisibility(View.GONE);
        }

    }
    private void callUpdateInceptionDraftAPI(WorkInceptionEntity workInceptionEntity) {

        APIService apiService = ApiUtils.getAPIService();
        Gson gson = new Gson();
        String jsonPayload = gson.toJson(workInceptionEntity);
        Log.e("UpdateInceptionJSON", jsonPayload);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(workInceptionEntity));

        mobileRequestEntity.setWinCodeAbbrevation(SPHelper.getSP(context, "winCodeAbbrevation"));

        apiService.updateInceptionImages(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                if (response.code() == Utils.OK) {
                    Toast.makeText(context, "Inception updated successfully on server", Toast.LENGTH_SHORT).show();
                } else {
                    String errorBody = "";
                    try {
                        if (response.errorBody() != null) {
                            errorBody = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        errorBody = "Error parsing errorBody: " + e.getMessage();
                    }

                    Log.e("InceptionUpdateAPI", "Error Code: " + response.code());
                    Log.e("InceptionUpdateAPI", "Error Body: " + errorBody);

                    Toast.makeText(context, "Failed to update on server. Code: " + response.code(), Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                Toast.makeText(context, "API Failed: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }


    @Override
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.INCEPTIONVIEW.name());
        cameraFrament.setCurrentFragment(this);
        FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
        transaction.add(R.id.container, cameraFrament);
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.commit();
    }





    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        switch (item.getItemId()) {
            case R.id.doclist:
                Fragment fragment = new DocumentsForALLViewFragment();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                bundle.putString("win_code", winCode);
                String backStackName = fragment.getClass().getName();
                fragmentTransaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                fragmentTransaction.replace(R.id.container, fragment);
                fragmentTransaction.commit();
                break;
            case R.id.alert_messages:
                AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel(getContext(), winCode, Utils.MODULES.INCP.name());
                alertsAndMessagesModel.getAlertsAndMessages(context, winCode, Utils.MODULES.INCP.name());
                break;
            default:
                break;
        }
        return false;
    }

    @Override
    public void onStart() {
        super.onStart();

        ((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.doc);
        ((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);
    }

    @Override
    public void onStop() {
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) requireActivity()).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getGetInceptionInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            Log.e("API_called", "--" + winCode);

            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
            //progressBar.setVisibility(View.VISIBLE);
            mobileRequestEntity.setType(1);
            APIService apiService = ApiUtils.getAPIService();
            Log.e("API_called", "Estimation");

            apiService.getInceptionDetailsInAsn(mobileRequestEntity).enqueue(this);
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    @Override
    public void onResponse(@NonNull Call<JsonElement> call, Response<JsonElement> response) {
        if (response.isSuccessful()) {
            JsonObject jsonObject = response.body().getAsJsonObject();
            String statusValue = "";
            if (jsonObject.has("status") && !jsonObject.get("status").isJsonNull()) {
                statusValue = jsonObject.get("status").getAsString();
            }
            workInceptionEntity = new Gson().fromJson(Objects.requireNonNull(response.body()).getAsJsonObject(), new TypeToken<WorkInceptionEntity>() {
            }.getType());
            if (workInceptionEntity != null && workInceptionEntity.isFromInception()) {

                main_category_tv.setText(MessageFormat.format("Main Category: {0}", workInceptionEntity.getMainCategory()));
                if (workInceptionEntity.getClientName() != null)
                    user_dept_tv.setText(MessageFormat.format(SPHelper.getSP(context, "clientLabel") + " : {0}", workInceptionEntity.getClientName()));
                else user_dept_tv.setText("-");

                if (workInceptionEntity.getScheme() != null)
                    scheme_tv.setText(MessageFormat.format(getString(R.string.scheme) + " : {0}", workInceptionEntity.getScheme()));
                else
                    scheme_tv.setText("-");

                if (workInceptionEntity.getDesignation() != null) {
                    enggDesignation_tv.setText(MessageFormat.format(" {0}", workInceptionEntity.getDesignation()));
                } else {
                    enggDesignation_tv.setText(" - ");
                }

                if (workInceptionEntity.getName() != null) {
                    enggName_et.setText(MessageFormat.format(" {0}", workInceptionEntity.getName()));
                } else {
                    enggName_et.setText(" - ");
                }
                if (workInceptionEntity.getWorkName() != null) {
                    location_accuracy_tv.setText(MessageFormat.format("{0}", workInceptionEntity.getWorkName()));
                }
                comments_et.setText(workInceptionEntity.getDescription());
                Picasso.get().load(HttpHelper.IMAGE_URL + workInceptionEntity.getEngineerSignature()).into(enggSignature_iv);
                for (int i = 0; i < workInceptionEntity.getLocations().size(); i++) {
                    locationsList.add(workInceptionEntity.getLocations().get(i));
                    InceptionLocationEntity loc = workInceptionEntity.getLocations().get(i);

                    if (loc.getImageFileNames() == null)
                        loc.setImageFileNames(new ArrayList<>());

                    List<String> updatedLocalFiles = new ArrayList<>();
                    serverImagePaths.clear();

                    for (int j = 0; j < loc.getImageFileNames().size(); j++) {
                        String serverImagePath = loc.getImageFileNames().get(j);
                        String fullServerUrl = getFullUrl(serverImagePath);

                        // Download server image and save locally
                        String localFilePath = downloadAndSaveServerImage(fullServerUrl, winCode, j);

                        if (localFilePath != null) {
                            updatedLocalFiles.add(localFilePath);
                            serverImagePaths.add(fullServerUrl);  // Store server path of this image

                        } else {
                            // As fallback if download fails, keep original server path
                            updatedLocalFiles.add(fullServerUrl);
                            serverImagePaths.add(fullServerUrl);

                        }
                    }

                    loc.setImageFileNames(updatedLocalFiles);  // Now completely local path based

                    // Add to global fieldImages list (used for full image view & refresh)
                    fieldImages.clear();
                    fieldImages.addAll(updatedLocalFiles);
                }


//                if (fieldImages != null) {
//                    for (int i = 0; i < fieldImages.size(); i++) {
//                        ImageView imageView = new ImageView(context);
//                        imageView.setTag(i);
//                        imageView.setLayoutParams(new LinearLayout.LayoutParams(40, 40));
//                        Picasso.get().load(HttpHelper.IMAGE_URL + fieldImages.get(i)).placeholder(R.drawable.ic_loading).into(imageView);
//                        images_ll.addView(imageView, i);
//                        imageView.setOnClickListener(v -> showFullImage((Integer) v.getTag()));
//                    }
//                }
                refreshImagesView();


               ImageView editImageIv = rootView.findViewById(R.id.edit_images_iv);
               editImageIv.setVisibility(View.GONE);
                boolean isForwardApproved = ((MainActivity) context).isFromFarwordApproved();
                Log.e("currentStatus", "currentStatus" + statusValue );


                if (isForwardApproved || statusValue.equalsIgnoreCase("REVERTED")) {
                    editImageIv.setVisibility(View.VISIBLE);
                }
                try {
                    if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name()) &&
                            !workInceptionEntity.isInceptionApproved() &&
                            workInceptionEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId()))
                    {
                        ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.INCP.name(), winCode, 0, Maincontainer, 1, "SUBMIT");
                    } else if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name()) &&
                            workInceptionEntity.isInceptionApproved() &&
                            workInceptionEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
                        ((MainActivity) context).setFromFarwordApproved(true);
                        ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.INCP.name(), winCode, 0, Maincontainer, 1, "SUBMIT");
                    }

                    if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name()) && workInceptionEntity.isInceptionApproved()) {
                        approvalLogs.setVisibility(View.VISIBLE);
                    } else {
                        approvalLogs.setVisibility(View.GONE);
                    }

                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
                Utils.addFileNumberUI(context, winCode, workInceptionEntity.getFileNumber(), (ViewGroup) rootView, 0, true, true, 2, null, R.color.transparent_black);


                initMap();
            } else {
                ll_data_availble.setVisibility(View.GONE);
                msg_tv.setVisibility(View.VISIBLE);
            }

        } else if (response.code() == Utils.UNAUTHORISED) {
            String msg = "Session expired";
            try {
                if (response.errorBody() != null) {
                    msg = response.errorBody().string();
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            Utils.sessionExpired(context, "" + msg);
        } else {
            Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
        }
        progressDialog.dismiss();
    }

    @Override
    public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
        ll_data_availble.setVisibility(View.GONE);
        msg_tv.setVisibility(View.VISIBLE);
        progressDialog.dismiss();
    }


    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        if (loginDetails.getBoundaryLatLng() != null) {
            String[] latlng = loginDetails.getBoundaryLatLng().split(",");
            for (String latLngObject : latlng) {
                latLngObject = latLngObject.replace("{", "");
                latLngObject = latLngObject.replace("}", "");
                latLngObject = latLngObject.replace("[", "");
                latLngObject = latLngObject.replace("]", "");
                String[] latlngArray = latLngObject.split(":");
                builder.include(new LatLng(Double.parseDouble(latlngArray[0]), Double.parseDouble(latlngArray[1])));
            }
            LatLngBounds bounds = builder.build();
            mMap.setLatLngBoundsForCameraTarget(bounds);

            try {
                Location location = ((MainActivity) context).getLastLocation();
                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 14));
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

            //set zoom to level to current so that you won't be able to zoom out viz. move outside bounds
            mMap.setMinZoomPreference(mMap.getCameraPosition().zoom);
        } else {
            mMap = googleMap;
            if (ActivityCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                // TODO: Consider calling
                //    ActivityCompat#requestPermissions
                // here to request the missing permissions, and then overriding
                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                //                                          int[] grantResults)
                // to handle the case where the user grants the permission. See the documentation
                // for ActivityCompat#requestPermissions for more details.
                return;
            }
            googleMap.setMyLocationEnabled(false);
            mMap = googleMap;
            try {
                Location location = ((MainActivity) context).getLastLocation();
                mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 14));
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }


        initMap();
    }

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position) {

        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) fieldImages);
        bundle.putInt("position", position);
//        bundle.putBoolean("is_local_image", true);
        fragment.setArguments(bundle);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

    private void initMap() {
        // if (mMap == null) {
        //  mMap = ((CustomMapFragment) getChildFragmentManager().findFragmentById(R.id.fragment_map)).getMap();
        if (mMap != null) {
            // mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
            UiSettings set = mMap.getUiSettings();
            set.setZoomControlsEnabled(true);
            set.setCompassEnabled(true);
            set.setTiltGesturesEnabled(false);
            set.setRotateGesturesEnabled(false);
            mMarkers = new ArrayList<>(locationsList.size());

            if (locationsList != null && !locationsList.isEmpty()) {
                showLocations();
            } else {
                Location location = ((MainActivity) requireActivity()).getLastLocation();
                if (location != null) {
                    CameraUpdate updatePosition = CameraUpdateFactory.newLatLngZoom(
                            new LatLng(location.getLatitude(), location.getLongitude()), 12);
                    mMap.moveCamera(updatePosition);
                    //    mMap.clear();
                }
            }

        }
    }


    private void showLocations() {

        for (int i = 0; i < locationsList.size(); i++) {
            try {

                String[] latlong = locationsList.get(i).getGpsLocation().split(",");
                double latitude = Double.parseDouble(latlong[0]);
                double longitude = Double.parseDouble(latlong[1]);

                LatLng position = new LatLng(latitude, longitude);
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(position);
                markerOptions.snippet(String.valueOf(i));
                Marker marker = mMap.addMarker(markerOptions);
                CameraUpdate updatePosition = CameraUpdateFactory.newLatLngZoom(position, 16);
                mMap.moveCamera(updatePosition);
                if (i > 0) {
                    String[] latlong1 = locationsList.get(i - 1).getGpsLocation().split(",");
                    double latitude1 = Double.parseDouble(latlong1[0]);
                    double longitude1 = Double.parseDouble(latlong1[1]);
                    LatLng position1 = new LatLng(latitude1, longitude1);
                    mMap.addPolyline(new PolylineOptions()
                            .add(position1, position)
                            .width(5)
                            .color(Color.RED));
                }

                mMap.setInfoWindowAdapter(new InceptionInfoViewAdapter(context, locationsList));
                mMarkers.add(marker);
                mMap.setOnMarkerClickListener(marker1 -> {
                    try {
                        marker1.showInfoWindow();
                    } catch (Exception e) {
                        return false;

                    }
                    return true;
                });
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        mMapView.onResume();
        initMap();
    }
}


