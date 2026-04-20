package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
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
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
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
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.maps.android.clustering.Cluster;
import com.google.maps.android.clustering.ClusterManager;
import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.InceptionInfoViewAdapter;
import com.leadwinner.gpms_upsida.dao.InceptionDraftRoom;
import com.leadwinner.gpms_upsida.dao.MainCategoryDaoRoom;
import com.leadwinner.gpms_upsida.dao.SchemesDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.ClientDAO;
import com.leadwinner.gpms_upsida.dao.entity.ClientEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.Images;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LocationImagesDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.SchemesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionLocationAssociation;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.LoderUtils;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.CustomMapTileProvider;
import com.leadwinner.gpms_upsida.utils.DbBitmapUtility;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;
import com.squareup.picasso.Picasso;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Created by Lopamudra on 11/04/2017.
 */

public class WorkInceptionDraftFragment extends Fragment
        implements ClusterManager.OnClusterClickListener,
        GoogleMap.OnMarkerClickListener,
        GoogleMap.InfoWindowAdapter,
        View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener,
        AdapterView.OnItemSelectedListener,
        OnMapReadyCallback {

    private static final int MAX_PHOTOS = 3;
    APIService apiService;
    InceptionLocationEntity locationEntity;
    LinearLayout Maincontainer;
    View view;
    List<String> workTypeNamesList = new ArrayList<>();
    List<String> userDeptList = new ArrayList<>();
    List<String> schemeDropdownList = new ArrayList<>();
    private View rootView;
    private MapView mMapView;
    private TextView locationAccuracy_tv;
    private TextView enggDesignation_tv;
    private ImageView enggSignature_iv;
    private List<String> imageNames;
    private EditText workName_et, comments_et, enggName_et;
    private Spinner workTypes_sp;
    private Spinner scheme_sp;
    private Button submit_btn;
    private boolean enggSignatureCaptured;
    private GoogleMap mMap;
    private Context context;
    public List<Marker> mMarkers;
    private int index;
    private List<MainCategoryEntity> workTypeList;
    private List<InceptionLocationEntity> locationsList;
    private WorkInceptionEntity workInceptionEntity;
    private WorkInceptionLocationAssociation workInceptionLocationAssociation;
    private LinearLayout images_linearLayout;
    public List<String> itemsImageList;
    private List<String> itemsImageListEncoded;
    public TextView work_name_label_tv;
    private GPMSApplication application;
    private String wincode;
    private boolean isFromdraft = false;
    private boolean submitButton = false;
    private List<ClientEntity> clientList;
    private Spinner work_dept_sp;
    private boolean isClientModuleEnabled = false;
    private List<SchemesListEntity> schemesList;
    private TextView viewMoreTv;
    private Uri getUri;
    private String imagePath;
    private Bitmap bitmap;
    private String imageFileName;

    private long time;

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String getImageFileName() {
        return imageFileName;
    }

    public void setImageFileName(String imageFileName) {
        this.imageFileName = imageFileName;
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
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MapsInitializer.initialize(requireActivity().getApplicationContext());
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.work_inception_fragment, container, false);
            mMapView = rootView.findViewById(R.id.map);
            Maincontainer = rootView.findViewById(R.id.layout_root);
            locationAccuracy_tv = rootView.findViewById(R.id.location_accuracy_tv);
            TextView pickLocation_tv = rootView.findViewById(R.id.pick_location_tv);
            work_name_label_tv = rootView.findViewById(R.id.work_name_label_tv);
            enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
            workName_et = rootView.findViewById(R.id.work_name_et);
            comments_et = rootView.findViewById(R.id.comments_et);
            enggName_et = rootView.findViewById(R.id.engg_name_et);
            Button saveAsDraft_btn = rootView.findViewById(R.id.saveAsDraft_btn);

            images_linearLayout = rootView.findViewById(R.id.images_ll);

            enggSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
            enggSignature_iv.setVisibility(View.GONE);
            workTypes_sp = rootView.findViewById(R.id.work_type_sp);
            Spinner ulb_sp = rootView.findViewById(R.id.ulb_sp);
            submit_btn = rootView.findViewById(R.id.submit_btn);
            scheme_sp = rootView.findViewById(R.id.scheme_sp);

            work_dept_sp = rootView.findViewById(R.id.work_dept_sp);
            viewMoreTv = rootView.findViewById(R.id.viewMoreTv);
            viewMoreTv.setVisibility(View.VISIBLE);


            context = getActivity();
            LocationAlertUtils.showLocationAlert(context);

            itemsImageList = new ArrayList<>();
            locationsList = new ArrayList<>();
            getInceptionRecord();
//            if (workInceptionEntity == null) {
//                LoderUtils.showLoader(context);
//                workInceptionEntity = InceptionDraftsDAO.getInceptionRecord(context.getContentResolver(), requireArguments().getString("winCode"), requireArguments().getString("referenceNumber"));
//                new GetInceptionList().execute();
//            }
//            LoderUtils.closeLoader();

            LinearLayout user_dept_ll = rootView.findViewById(R.id.user_dept_ll);
            isClientModuleEnabled = Utils.isEnabled(context, Utils.MODULES.CLIENT);
            if (isClientModuleEnabled) {
                user_dept_ll.setVisibility(View.VISIBLE);
                TextView user_dept_label_tv = rootView.findViewById(R.id.user_dept_label_tv);
                user_dept_label_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, "clientLabel")));
            } else {
                user_dept_ll.setVisibility(View.GONE);
            }
            getWorkInceptionSetupInfo();
            final ProgressDialog myPd_ring=ProgressDialog.show(context, "Please wait",
                    "Please Wait Data Loading", true);
            myPd_ring.setCancelable(false);
            myPd_ring.show();
            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    WorkInceptionDraftFragment.this.populateData();
                    myPd_ring.dismiss();
                }
            }, 5000);
//            new Handler().postDelayed(this::populateData, 2000);
//            if(workInceptionEntity!=null) {

//            }
            ((MainActivity) context).setToolbarTitle(requireActivity().getResources().getString(R.string.inception));
            apiService = ApiUtils.getAPIService();
            mMap = null;
            mMapView.onCreate(savedInstanceState);
            mMapView.getMapAsync(this);
            MapsInitializer.initialize(requireActivity());
            String workLabel = SPHelper.getSP(context, "workNameLabel");
            work_name_label_tv.setText(MessageFormat.format("{0}", workLabel));
            TextView user_dept_label_tv = rootView.findViewById(R.id.user_dept_label_tv);
            user_dept_label_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, "clientLabel")));
//            populateData();
            mMapView.setOnTouchListener((v, event) -> {
                ((ScrollView) rootView).requestDisallowInterceptTouchEvent(true);
                return mMapView.onTouchEvent(event);
            });

            application = (GPMSApplication) requireActivity().getApplication();
            workTypes_sp.setOnItemSelectedListener(this);
            ulb_sp.setOnItemSelectedListener(this);
            work_dept_sp.setOnItemSelectedListener(this);
            scheme_sp.setOnItemSelectedListener(this);

            pickLocation_tv.setOnClickListener(this);
            enggSignature_iv.setOnClickListener(this);
            submit_btn.setOnClickListener(this);
            saveAsDraft_btn.setOnClickListener(this);
            viewMoreTv.setOnClickListener(this);

            initMap();

        }
        LocationAlertUtils.showLocationAccuracy(context, locationAccuracy_tv);

        if (getArguments() != null && getArguments().containsKey("wincode")) {
            wincode = getArguments().getString("wincode");
            String workname = getArguments().getString("workname");

            workName_et.setText(workname);
        }
        return rootView;
    }

    private void getWorkInceptionSetupInfo() {

//        workTypeList = MainCategoryDAO.loadAllMainCategories(context.getContentResolver());
        workTypeList = MainCategoryDaoRoom.loadAllMainCategories(context);
        populateWorkType();
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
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
        googleMap.setMyLocationEnabled(true);
        mMap = googleMap;
        try {
            Location location = ((MainActivity) context).getLastLocation();
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 14));
        } catch (Exception e) {
            e.printStackTrace();
        }

        initMap();
    }


    private void populateWorkType() {
        workTypeNamesList.add("Select mainCategory.....");
        for (MainCategoryEntity entity : workTypeList) {
            workTypeNamesList.add(entity.getName());
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item, workTypeNamesList);
        workTypes_sp.setAdapter(adapter);
        try {
            clientList = ClientDAO.loadAllClients(context);
            if (userDeptList != null) userDeptList.clear();
            if (userDeptList != null) {
                userDeptList.add("Select " + SPHelper.getSP(context, "clientLabel"));
            }
            if (!clientList.isEmpty()) {
                for (ClientEntity entity : clientList) {
                    if (userDeptList != null) {
                        userDeptList.add(entity.getClientName());
                    }
                }
                ArrayAdapter<String> deptAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, userDeptList);
                work_dept_sp.setAdapter(deptAdapter);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            schemesList = SchemesDAO.loadAllSchemes(context);

            if (schemeDropdownList != null) schemeDropdownList.clear();
            if (schemeDropdownList != null) {
                schemeDropdownList.add("Select Scheme....");
            }
            for (SchemesListEntity entity : schemesList) {
                if (schemeDropdownList != null) {
                    schemeDropdownList.add(entity.getName());
                }
            }
            ArrayAdapter<String> schemeAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, schemeDropdownList);
            scheme_sp.setAdapter(schemeAdapter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        switch (parent.getId()) {
            case R.id.work_type_sp:
                try {
                    if (workTypes_sp.getSelectedItemPosition() != 0)
                        workInceptionEntity.setMainCategory(workTypeList.get(workTypes_sp.getSelectedItemPosition() - 1).getName());
                } catch (Exception e) {
                    e.printStackTrace();
                }


                break;
            case R.id.work_dept_sp:
                try {
                    if (work_dept_sp.getSelectedItemPosition() != 0)
                        workInceptionEntity.setClientCode(clientList.get(position - 1).getClientCode());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case R.id.scheme_sp:
                try {
                    if (scheme_sp.getSelectedItemPosition() != 0)
                        workInceptionEntity.setSchemeCode(schemesList.get(position - 1).getCode());
                    workInceptionEntity.setScheme(schemesList.get(position - 1).getName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    private void populateData() {
        LoginResponseEntity loginInfo = Utils.getLoginDetails(context);
        if (loginInfo != null) {
            enggDesignation_tv.setText(loginInfo.getDesignation());
            enggName_et.setText(MessageFormat.format("{0} ", loginInfo.getEmployeeName()));
        }
        if (workInceptionEntity.getWorkName() == null) {
            workName_et.setText("--");
        } else {
            workName_et.setText(workInceptionEntity.getWorkName());
        }
        if (workTypeNamesList.contains(workInceptionEntity.getMainCategory())) {
            workTypes_sp.setSelection(workTypeNamesList.indexOf(workInceptionEntity.getMainCategory()));
        }
        try {
            if (workInceptionEntity.getClientName() != null) {
                work_dept_sp.setSelection(userDeptList.indexOf(workInceptionEntity.getClientName()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (workInceptionEntity.getScheme() != null) {
                scheme_sp.setSelection(schemeDropdownList.indexOf(workInceptionEntity.getScheme()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        comments_et.setText(workInceptionEntity.getDescription());
        if (workInceptionEntity.getEngineerSignature() != null) {
            Bitmap ThumbImage1 = Utils.convertBase64ToBitmap(workInceptionEntity.getEngineerSignature());
            if (ThumbImage1 != null) {
                enggSignature_iv.setImageBitmap(ThumbImage1);
                enggSignatureCaptured = true;

            }
        }
        ShowimagesWithLocations();
    }

    public void ShowimagesWithLocations() {
        if (workInceptionEntity.getLocations() != null) {
            if (workInceptionEntity.getLocations().size() > 1) {
                ImagesToBeLoaded(1);
                viewMoreTv.setVisibility(View.VISIBLE);
            } else {
                viewMoreTv.setVisibility(View.GONE);
                ImagesToBeLoaded(workInceptionEntity.getLocations().size());
            }
        }
    }

    public void ImagesToBeLoaded(int size) {
        for (int location = 0; location < workInceptionEntity.getLocations().size(); location++) {
            ++index;
            InceptionLocationEntity inceptionLocationEntity = workInceptionEntity.getLocations().get(location);
            if (location < size) {
                itemsImageListEncoded = new ArrayList<>();
                addImages(inceptionLocationEntity, location);
            }
            locationsList.add(inceptionLocationEntity);

        }
        showLocations();
    }

    @SuppressLint("InflateParams")
    public void addImages(InceptionLocationEntity inceptionLocationEntity, int location) {
        if (inceptionLocationEntity.getImageFileNames() != null) {
            List<String> imagesArray;
            if (inceptionLocationEntity.getImageName()!=null) {
                imagesArray = inceptionLocationEntity.getImageName();
            }else
            {
                imagesArray=inceptionLocationEntity.getImageFileNames();
            }
            for (int i = 0; i < imagesArray.size(); i++) {

                LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                final View rowView = inflater.inflate(R.layout.image_thumbnail, null);
                TextView remove = rowView.findViewById(R.id.remove);
                remove.setVisibility(View.VISIBLE);
                final ImageView img_thumb = rowView.findViewById(R.id.img_thumb);
                if (imagesArray.get(i).length() > 250) {
                    File image = new File(inceptionLocationEntity.getImageFileNames().get(i));
                    BitmapFactory.Options bmOptions = new BitmapFactory.Options();
                    Bitmap bitmap = BitmapFactory.decodeFile(image.getAbsolutePath(), bmOptions);
                    Bitmap ThumbImage = Utils.convertBase64ToBitmap(inceptionLocationEntity.getImageFileNames().get(i));
                    if (bitmap != null) {
                        img_thumb.setImageBitmap(bitmap);
                    }
                    itemsImageListEncoded.add(bitmapToBase64(bitmap));
                } else {
                    Bitmap ThumbImage = DbBitmapUtility.loadImageFromStorage(context, imagesArray.get(i));
                    Picasso.get().load(DbBitmapUtility.getImageUrls(context,imagesArray.get(i))).into(img_thumb);
                    itemsImageListEncoded.add(bitmapToBase64(ThumbImage));
                }


                images_linearLayout.setVisibility(View.VISIBLE);
                images_linearLayout.addView(rowView);

                img_thumb.setTag(i + "," + location + "," + inceptionLocationEntity.getImageIdentificationReferenceNumber());
                remove.setTag(i + "," + location + "," + inceptionLocationEntity.getImageIdentificationReferenceNumber());
                Log.i("position", "" + location);

                remove.setOnClickListener(v -> {
                            try {
                                String[] tags = v.getTag().toString().split(",");
                                int location1 = Integer.parseInt(tags[1]);
                                int position = Integer.parseInt(tags[0]);
                                Log.i("position1", location1 + "   " + position);

                                try {
                                    for (int loc = 0; loc < workInceptionEntity.getLocations().size(); loc++) {
                                        if (location1 == loc) {
                                            Log.i("position12", "  " + loc);
                                            for (int i1 = 0; i1 < workInceptionEntity.getLocations().get(loc).getImageFileNames().size(); i1++) {
                                                if (position == i1) {
                                                    Log.i("position123", "" + i1);
                                                    locationsList.get(loc).getImageFileNames().remove(position);

                                                }
                                            }
                                            if (locationsList.get(loc).getImageFileNames().isEmpty()) {
                                                if (locationsList.size() > loc)
                                                    locationsList.remove(loc);
                                                --index;

                                            }
                                        }

                                    }


                                    workInceptionEntity.setLocations(locationsList);
                                    images_linearLayout.removeView((View) v.getParent());
                                    images_linearLayout.requestFocus();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    Log.i("position12", "" + e.toString());

                                }


                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                );

                img_thumb.setOnClickListener(v -> {
                    try {
                        int locationPosition = Integer.parseInt(v.getTag().toString().split(",")[1]);
                        int position = Integer.parseInt(v.getTag().toString().split(",")[0]);
                        showFullImage(position, itemsImageListEncoded);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                });

            }
        }
        try {
            String[] latlong = inceptionLocationEntity.getGpsLocation().split(",");
            double latitude = Double.parseDouble(latlong[0]);
            double longitude = Double.parseDouble(latlong[1]);
            inceptionLocationEntity.setLatLng(new LatLng(latitude, longitude));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadMoreImages(WorkInceptionEntity workInceptionEntity) {
        try {
            viewMoreTv.setVisibility(View.GONE);
            LoderUtils.showLoader(context);
            new Handler().postDelayed(() -> {
                if (workInceptionEntity != null) {
                    images_linearLayout.removeAllViews();
                    images_linearLayout.removeAllViewsInLayout();
                    images_linearLayout.requestFocus();
                    for (int location = 0; location < workInceptionEntity.getLocations().size(); location++) {
                        itemsImageListEncoded = new ArrayList<>();
                        addImages(workInceptionEntity.getLocations().get(location), location);
                    }
                    LoderUtils.closeLoader();
                }
            }, 3000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private String bitmapToBase64(Bitmap bitmap) {
        byte[] byteArray;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return Base64.encodeToString(byteArray, Base64.DEFAULT);
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.pick_location_tv:

                /*
                 * we have to initialize this array List every time when he click on capture button
                 * because we have to send image names separate for each location
                 * */
                setLocationDetails();
                break;

            case R.id.engg_signature_iv:
                startActivityForResult(new Intent(getActivity(), SignatureActivity.class), Utils.CAPTURE_ENGG_SIGNATURE);
                break;


            case R.id.submit_btn:
                isFromdraft = true;
                submitButton = true;
                workInceptionEntity.setFromInceptionPage(false);
                workInceptionEntity.setEdited(false);
                workInceptionEntity.setSubmitStatus(true);
                if (enggSignature_iv.getVisibility() == View.VISIBLE) {
                    if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name())) {
                        ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData("", Utils.MODULES.INCP.name(), context, comments_et);
                        if (approvalFlowSubmissionEntity != null) {
                            workInceptionEntity.setNextApproverEmployeeId(approvalFlowSubmissionEntity.getNextApproverEmployeeId());
                            workInceptionEntity.setComments(approvalFlowSubmissionEntity.getComments());
                            validateEntries();
                        }
                    } else {
                        validateEntries();
                    }
                } else {
                    enggSignature_iv.setVisibility(View.VISIBLE);
                    if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name())) {
                        view = CreateApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.INCP.name(), null, 0, Maincontainer, 2, "SUBMIT");
                        Toast.makeText(context, getString(R.string.select_next_approver), Toast.LENGTH_SHORT).show();
                    }
                }
                break;
            case R.id.saveAsDraft_btn:
                isFromdraft = true;
                submitButton = false;
                workInceptionEntity.setFromInceptionPage(false);
                workInceptionEntity.setEdited(true);
                validateEntries();
                break;
            case R.id.viewMoreTv:
                loadMoreImages(workInceptionEntity);
                break;
        }
    }

    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.INCP_DRAFT.name());
        cameraFrament.setCurrentFragment(this);
        FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.replace(R.id.container, cameraFrament);
        transaction.commit();
    }

    private void showFullImage(int position, List<String> imageList) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageList);
        FragmentTransaction ft = requireActivity().getSupportFragmentManager()
                .beginTransaction();
        Fragment fragment = new FullViewFragment();
        bundle.putBoolean("is_single image_view", false);
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", true);
        fragment.setArguments(bundle);
        ft.replace(R.id.container, fragment);
        ft.addToBackStack(null);
        ft.commit();

    }

    private void setLocationDetails() {
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            LocationAlertUtils.showLocationAccuracy(context, locationAccuracy_tv);

            locationEntity = new InceptionLocationEntity();
            itemsImageListEncoded = new ArrayList<>();
            imageNames = new ArrayList<>();
            locationEntity.setCreatedAt(new Date().getTime());
            locationEntity.setSequence(++index);
            locationEntity.setLatLng(new LatLng(location.getLatitude(), location.getLongitude()));
            locationEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
            locationEntity.setAccuracy(location.getAccuracy());
            locationEntity.setImageIdentificationReferenceNumber(UUID.randomUUID().toString());
            locationsList.add(locationEntity);
            locationEntity.setImageFileNames(itemsImageListEncoded);
            locationEntity.setImageName(imageNames);
            openCamera(locationEntity.getImageIdentificationReferenceNumber());


        } else {
            Toast.makeText(context, getString(R.string.toast_location_failure), Toast.LENGTH_SHORT).show();
        }
    }

    private void showLocations() {

        for (int i = 0; i < locationsList.size(); i++) {
            try {
                LatLng position = locationsList.get(i).getLatLng();
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(position);
                markerOptions.snippet(String.valueOf(i));
                Marker marker = mMap.addMarker(markerOptions);

                if (i > 0) {
                    mMap.addPolyline(new PolylineOptions()
                            .add(locationsList.get(i - 1).getLatLng(), locationsList.get(i).getLatLng())
                            .width(5)
                            .color(Color.RED));
                }
                mMap.setInfoWindowAdapter(new InceptionInfoViewAdapter(context, locationsList));
                mMarkers.add(marker);
                CameraUpdate updatePosition = CameraUpdateFactory.newLatLngZoom(locationsList.get(i).getLatLng(), 18);
                mMap.moveCamera(updatePosition);
                mMap.setOnMarkerClickListener(marker1 -> {
                    marker1.showInfoWindow();
                    return true;
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void initMap() {
        if (mMap != null) {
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
                }
            }
        }
    }

    //    // Check if there is a camera.
//    private void dispatchTakePictureIntent(String imageName) {
//        PackageManager packageManager = context.getPackageManager();
//        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
//            Toast.makeText(context, getString(R.string.no_camera),
//                    Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        //For android version 7
//        if (Build.VERSION.SDK_INT >= 24) {
//            try {
//                Method m = StrictMode.class.getMethod("disableDeathOnFileUriExposure");
//                m.invoke(null);
//            } catch (Exception e) {
//                e.printStackTrace();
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
    @SuppressLint("InflateParams")
    public void cameraActivity() {
        if (getGetUri() != null && getBitmap() != null) {
            ImageUtil.compressImage(context, getGetUri());
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setImage(getImagePath());
            String encodedImage = Utils.convertToBase64(getBitmap());
            itemsImageList.add(getImagePath());
            itemsImageListEncoded.add(getImagePath());
            imageNames.add(getImageFileName());
            List<ImageEntity> imageList = locationsList.get(index - 1).getFieldImages();
            if (imageList == null) {
                imageList = new ArrayList<>();
            }
            imageList.add(imageEntity);

            locationsList.get(index - 1).setFieldImages(imageList);
            if (imageList.size() < MAX_PHOTOS) {
                showTakePictureAlert();
            } else {
                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
            }
            showLocations();
            try {
                LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                final View rowView = inflater.inflate(R.layout.image_thumbnail, null);
                ImageView img_thumb = rowView.findViewById(R.id.img_thumb);
                TextView remove = rowView.findViewById(R.id.remove);
                remove.setVisibility(View.VISIBLE);
                if (getBitmap() != null) {
                    img_thumb.setImageBitmap(getBitmap());
                    images_linearLayout.setVisibility(View.VISIBLE);
                    images_linearLayout.addView(rowView);
                }
//            final int position = images_linearLayout.indexOfChild(rowView);
                img_thumb.setTag(itemsImageListEncoded.size() - 1 + "," + locationEntity.getSequence() + "," + locationEntity.getImageIdentificationReferenceNumber());
                remove.setTag(itemsImageListEncoded.size() - 1 + "," + locationEntity.getSequence() + "," + locationEntity.getImageIdentificationReferenceNumber());
                img_thumb.setOnClickListener(v -> {
                    String[] tags = v.getTag().toString().split(",");
//                int location = Integer.parseInt(tags[1]);
                    int position12 = Integer.parseInt(tags[0]);
                    showFullImage(position12, itemsImageListEncoded);
                });
                remove.setOnClickListener(v -> {
                            String[] tags = v.getTag().toString().split(",");
                            int location = Integer.parseInt(tags[1]);
                            int position1 = Integer.parseInt(tags[0]);
                            try {
                                for (int loc = 0; loc < workInceptionEntity.getLocations().size(); loc++) {
                                    for (int i = 0; i < workInceptionEntity.getLocations().get(loc).getImageFileNames().size(); i++) {
                                        if (position1 == i && loc == location) {
                                            locationsList.get(loc).getImageFileNames().remove(position1);
                                        }
                                    }
                                    if (locationsList.get(loc).getImageFileNames().size() <= 1) {
                                        if (locationsList.get(loc).getImageFileNames().isEmpty()) {
                                            if (locationsList.size() > loc)
                                                locationsList.remove(position1);
                                            --index;
                                        }
                                    }
                                }
                                workInceptionEntity.setLocations(locationsList);
                                images_linearLayout.removeView((View) v.getParent());
                                images_linearLayout.requestFocus();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE) {
                String enggPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                Drawable enggSign = Drawable.createFromPath(enggPath);
                String encodedImageSign = Utils.convertToBase64Sign(enggPath);

                workInceptionEntity.setEngineerSignature(encodedImageSign);
                enggSignature_iv.setImageDrawable(enggSign);
                enggSignatureCaptured = true;
            }
        } else {
            if (requestCode == Utils.CAPTURE_IMAGE && locationsList.get(index - 1).getFieldImages() == null) {
                Toast.makeText(context, getString(R.string.inception_picture_toast), Toast.LENGTH_LONG).show();
                locationsList.remove(index - 1);
                --index;
                showLocations();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private void showTakePictureAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.picture_alert));
        builder.setPositiveButton(getString(android.R.string.yes),
                (dialog, which) -> {
                    openCamera(locationsList.get(index - 1).getImageIdentificationReferenceNumber());
                    dialog.dismiss();

                });
        builder.setNegativeButton(getString(android.R.string.no),
                (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void validateEntries() {
        String workName = workName_et.getText().toString();
        String comments = comments_et.getText().toString();
        if (Validation.isValidText(workName)) {
            workInceptionEntity.setWorkName(workName);
        } else {
            Toast.makeText(getActivity(), getString(R.string.work_name_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (Validation.isValidText(comments)) {
            workInceptionEntity.setDescription(comments);
        }
        if (locationsList != null && !locationsList.isEmpty()) {
            workInceptionEntity.setLocations(locationsList);
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_location_req), Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isFromdraft && !enggSignatureCaptured) {
            Toast.makeText(getActivity(), getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }
        workInceptionEntity.setCreatedAt(new Date().getTime());
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            workInceptionEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }
        if (isClientModuleEnabled) {
            if (work_dept_sp.getSelectedItemPosition() == 0) {
                Toast.makeText(context, "Please Select " + SPHelper.getSP(context, "clientLabel"), Toast.LENGTH_SHORT).show();
                return;
            } else if (workTypes_sp.getSelectedItemPosition() == 0) {
                Toast.makeText(context, "Please Select Main Category", Toast.LENGTH_SHORT).show();
                return;
            } else if (scheme_sp.getSelectedItemPosition() == 0) {
                Toast.makeText(context, "Please Select Scheme", Toast.LENGTH_SHORT).show();
                return;
            }
            workInceptionEntity.setClientName(work_dept_sp.getSelectedItem() + "");
        }
        workInceptionEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());
        if (getArguments() != null && getArguments().containsKey("wincode")) {
            workInceptionEntity.setWinCode(wincode);
        }
        showConfirmationDialog();
    }

    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);
        String desc;
        FragmentTransaction transaction = requireActivity()
                .getSupportFragmentManager().beginTransaction();
        if (!submitButton) {
            desc = getString(R.string.save_draft2);

        } else {
            desc = getString(R.string.confirmation_message);

        }
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(desc, WorkInceptionDraftFragment.this);

        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            new SaveInceptionTask().execute();
        } else {
            submit_btn.setEnabled(true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        mMapView.onResume();
        initMap();
    }

    @Override
    public View getInfoContents(@NonNull Marker arg0) {
        return null;
    }

    @Override
    public View getInfoWindow(@NonNull Marker arg0) {
        return null;
    }

    @Override
    public boolean onClusterClick(Cluster cluster) {
        return false;
    }

    @Override
    public boolean onMarkerClick(@NonNull Marker marker) {
        return false;
    }

    private void setUpMap() {
        mMap.setMapType(GoogleMap.MAP_TYPE_NONE);

        mMap.addTileOverlay(new TileOverlayOptions().tileProvider(new CustomMapTileProvider(getResources().getAssets())));
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            CameraUpdate updatePosition = CameraUpdateFactory.newLatLngZoom(
                    new LatLng(location.getLatitude(), location.getLongitude()), 12);
            mMap.moveCamera(updatePosition);
        }
    }


    @SuppressLint("StaticFieldLeak")
    private class SaveInceptionTask extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected Void doInBackground(Void... params) {
            workInceptionEntity.setInceptionInDraft(isFromdraft);
            if (workInceptionEntity.getReferenceNumber() == null || workInceptionEntity.getReferenceNumber().isEmpty()) {
                workInceptionEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_INCEPTION));
            }
//            InceptionDraftsDAO.saveOrUpdateInception(context.getContentResolver(), workInceptionEntity);
            Long inceptionId = InceptionDraftRoom.saveOrUpdateInception(context, workInceptionEntity);
            saveLocations(inceptionId, workInceptionEntity.getLocations());
            application.requestForcedSync();
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            Toast.makeText(context, getString(R.string.inception_saved_successfully), Toast.LENGTH_SHORT).show();
            if (getArguments() != null && getArguments().containsKey("wincode")) {
                FragmentManager manager = requireActivity().getSupportFragmentManager();
                manager.popBackStackImmediate();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle = new Bundle();
                bundle.putString("wincode", "");
                InPrincipleWorkApprovalSanctionListFragment inPrincipleWorkApprovalSanctionListFragment = new InPrincipleWorkApprovalSanctionListFragment();
                inPrincipleWorkApprovalSanctionListFragment.setArguments(bundle);
                fragmentTransaction.replace(R.id.container, inPrincipleWorkApprovalSanctionListFragment);
                fragmentTransaction.commit();
            } else {
                requireActivity().getSupportFragmentManager().popBackStackImmediate();

            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    private void saveLocations(Long inceptionId, List<InceptionLocationEntity> inceptionLocationEntities) {
        for (InceptionLocationEntity inceptionLocationEntity : inceptionLocationEntities) {
            inceptionLocationEntity.setInceptionParentId(inceptionId);
            Long id = GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insertLocation(inceptionLocationEntity);
            saveImages(id, inceptionLocationEntity);
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    private void saveImages(Long id, InceptionLocationEntity inceptionLocationEntity) {
        List<Images> images = new ArrayList<>();
        List<String> imageFileNames = inceptionLocationEntity.getImageFileNames();
        List<String> imageNames = inceptionLocationEntity.getImageName();

        if (imageFileNames != null && imageNames != null) {
            for (int i = 0; i < imageFileNames.size(); i++) {
                GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().deleteImagesBasedOnLocationId(id);
                Images images1 = new Images();
                images1.setImageId(id);
                images1.setImageFileName(imageFileNames.get(i));
                images1.setImageFileNameInStorage(imageNames.get(i));
                images1.setImageRefrenceNumber(inceptionLocationEntity.getImageIdentificationReferenceNumber());
                images1.setWinCode(inceptionLocationEntity.getWinCode());
                images1.setReferenceNumber(inceptionLocationEntity.getReferenceNumber());
                images.add(images1);
            }
            GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insertImages(images);
        }
    }


    private void getInceptionRecord() {
        workInceptionLocationAssociation = InceptionDraftRoom.getInceptionRecord(context, requireArguments().getString("winCode"), requireArguments().getString("referenceNumber"));
        workInceptionEntity = workInceptionLocationAssociation.getWorkInceptionEntity();
        if (workInceptionLocationAssociation.getInceptionLocationEntities().size() != 0) {
            List<InceptionLocationEntity> inceptionLocationEntities = new ArrayList<>();
            for (LocationImagesDetailsEntity locationImagesDetailsEntity : workInceptionLocationAssociation.getInceptionLocationEntities()) {
                List<Images> images = new ArrayList<>(locationImagesDetailsEntity.getImages());
                if (images.size() != 0) {
                    locationImagesDetailsEntity.getInceptionLocationEntity().setImages(images);
                }
                inceptionLocationEntities.add(locationImagesDetailsEntity.getInceptionLocationEntity());
            }
            workInceptionEntity.setLocations(inceptionLocationEntities);
            Log.d("InceptionLocations", "getInceptionRecord: " + workInceptionEntity.getLocations());

        }
    }

    private class GetInceptionList extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {

            return null;
        }

        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
        }
    }
}