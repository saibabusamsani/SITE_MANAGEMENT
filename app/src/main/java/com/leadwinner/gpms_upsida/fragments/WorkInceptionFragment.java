package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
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

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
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
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.maps.android.clustering.Cluster;
import com.google.maps.android.clustering.ClusterManager;
import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.InceptionInfoWindowAdapter;
import com.leadwinner.gpms_upsida.dao.InceptionDraftRoom;
import com.leadwinner.gpms_upsida.dao.MainCategoryDaoRoom;
import com.leadwinner.gpms_upsida.dao.RequisitionDAO;
import com.leadwinner.gpms_upsida.dao.SchemesDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.ClientDAO;
import com.leadwinner.gpms_upsida.dao.entity.ClientEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.Images;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.SchemesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.CreateApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Created by Lopamudra on 11/04/2017.
 */

public class WorkInceptionFragment extends Fragment
        implements ClusterManager.OnClusterClickListener,
        GoogleMap.OnMarkerClickListener,
        GoogleMap.InfoWindowAdapter,
        View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener,
        AdapterView.OnItemSelectedListener,
        OnMapReadyCallback {

    private static final int MAX_PHOTOS = 3;
    public List<Marker> mMarkers;
    public List<String> itemsImageList;
    APIService apiService;
    InceptionLocationEntity locationEntity;
    View view;
    private View rootView;
    private MapView mMapView;
    private TextView locationAccuracy_tv;
    private TextView enggDesignation_tv;
    private ImageView enggSignature_iv;
    private EditText workName_et, comments_et, enggName_et;
    private final InputFilter filter = new InputFilter() {
        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {

            String blockCharacters = "(~*@#^|$%!";
            if (source != null && blockCharacters.contains(("" + source))) {
                workName_et.setError("Special Characters'" + blockCharacters + "' are not allowed");
                return "";
            } else workName_et.setError("");

            return null;
        }
    };
    private Spinner workTypes_sp;
    private Spinner work_dept_sp;
    private Button submit_btn;
    private boolean enggSignatureCaptured;
    private boolean isFromdraft = false;
    private GoogleMap mMap;
    private Context context;
    private int index;
    private List<MainCategoryEntity> workTypeList;
    private List<ClientEntity> clientList;
    private List<InceptionLocationEntity> locationsList;
    private WorkInceptionEntity workInceptionEntity;
    ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        String enggPath = Objects.requireNonNull(result.getData()).getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                        Drawable enggSign = Drawable.createFromPath(enggPath);
                        String encodedImageSign = Utils.convertToBase64Sign(enggPath);
                        workInceptionEntity.setEngineerSignature(encodedImageSign);
                        enggSignature_iv.setImageDrawable(enggSign);
                        enggSignatureCaptured = true;
                    }
                }
            });
    private LinearLayout images_linearLayout;
    private List<String> itemsImageListEncoded;
    private List<String> imageNames;
    private GPMSApplication application;
    private String wincode;
    private boolean isClientModuleEnabled = false;
    private boolean isFromRequisition;
    private boolean isFromIPWA;
    private boolean isFromInception;
    private Spinner scheme_sp;
    private String scheme;
    private Uri getUri;
    private String imagePath;
    private Bitmap bitmap;
    private long time;
    private String imageFileName;
    private List<SchemesListEntity> schemesList;


    public String getImageFileName() {
        return imageFileName;
    }

    public void setImageFileName(String imageFileName) {
        this.imageFileName = imageFileName;
    }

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
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MapsInitializer.initialize(requireActivity().getApplicationContext());
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        String workname;
        if (rootView == null) {
            context = getActivity();
            rootView = inflater.inflate(R.layout.work_inception_fragment, container, false);
            mMapView = rootView.findViewById(R.id.map);
            LinearLayout maincontainer = rootView.findViewById(R.id.layout_root);
            locationAccuracy_tv = rootView.findViewById(R.id.location_accuracy_tv);
            TextView pickLocation_tv = rootView.findViewById(R.id.pick_location_tv);
            TextView work_name_label_tv = rootView.findViewById(R.id.work_name_label_tv);
            enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
            workName_et = rootView.findViewById(R.id.work_name_et);
            workName_et.setFilters(new InputFilter[]{filter});
            comments_et = rootView.findViewById(R.id.comments_et);
            enggName_et = rootView.findViewById(R.id.engg_name_et);
            TextView site_observations_tv = rootView.findViewById(R.id.site_observations_tv);
            site_observations_tv.setText(MessageFormat.format("{0}\n {1}", getString(R.string.enter_site_observation), Html.fromHtml("<font color='#FF0000'>" + "( Note*: Max characters limit is 2550 )" + "</font>")));
            images_linearLayout = rootView.findViewById(R.id.images_ll);
            LinearLayout user_dept_ll = rootView.findViewById(R.id.user_dept_ll);
            enggSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
            workTypes_sp = rootView.findViewById(R.id.work_type_sp);
            scheme_sp = rootView.findViewById(R.id.scheme_sp);
            work_dept_sp = rootView.findViewById(R.id.work_dept_sp);
            Spinner ulb_sp = rootView.findViewById(R.id.ulb_sp);
            submit_btn = rootView.findViewById(R.id.submit_btn);
            Button saveAsDraft_btn = rootView.findViewById(R.id.saveAsDraft_btn);
            locationsList = new ArrayList<>();
            workInceptionEntity = new WorkInceptionEntity();
            ((MainActivity) context).setToolbarTitle(requireActivity().getResources().getString(R.string.inception));
            itemsImageList = new ArrayList<>();
            apiService = ApiUtils.getAPIService();
            mMap = null;
            mMapView.onCreate(savedInstanceState);
            mMapView.getMapAsync(this);
            MapsInitializer.initialize(requireActivity());
//            ((MainActivity) context).toolbar.setVisibility(View.VISIBLE);
            String workLabel = SPHelper.getSP(context, "workNameLabel");
            work_name_label_tv.setText(MessageFormat.format("{0}", workLabel));
            isClientModuleEnabled = Utils.isEnabled(context, Utils.MODULES.CLIENT);
            if (isClientModuleEnabled) {
                user_dept_ll.setVisibility(View.VISIBLE);
            } else {
                user_dept_ll.setVisibility(View.GONE);
            }
            mMapView.setOnTouchListener((v, event) -> {
                ((ScrollView) rootView).requestDisallowInterceptTouchEvent(true);
                return mMapView.onTouchEvent(event);
            });

            application = (GPMSApplication) requireActivity().getApplication();
            workTypes_sp.setOnItemSelectedListener(this);
            work_dept_sp.setOnItemSelectedListener(this);
            scheme_sp.setOnItemSelectedListener(this);
            ulb_sp.setOnItemSelectedListener(this);

            pickLocation_tv.setOnClickListener(this);
            enggSignature_iv.setOnClickListener(this);
            submit_btn.setOnClickListener(this);
            saveAsDraft_btn.setOnClickListener(this);
            isClientModuleEnabled = Utils.isEnabled(context, Utils.MODULES.CLIENT);
            if (isClientModuleEnabled) {
                user_dept_ll.setVisibility(View.VISIBLE);
                TextView user_dept_label_tv = rootView.findViewById(R.id.user_dept_label_tv);
                user_dept_label_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, "clientLabel")));
            } else {
                user_dept_ll.setVisibility(View.GONE);
            }

            try {
                if (getArguments() != null) {
                    isFromRequisition = getArguments().containsKey("isFromRequisition") && getArguments().getBoolean("isFromRequisition");
                    isFromIPWA = getArguments().containsKey("isFromIPWA") && getArguments().getBoolean("isFromIPWA");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (getArguments() != null) {
                Bundle bundle = getArguments();
                isFromInception = bundle.getBoolean("inception");
                if (!isFromInception && isFromRequisition) {
                    wincode = getArguments().getString("wincode");
                    workname = getArguments().getString("work_name");
                    scheme = getArguments().getString("scheme");
                    workName_et.setText(workname);
                }
            }

            if (getArguments() != null && getArguments().containsKey("wincode")) {
                wincode = getArguments().getString("wincode");
                workname = getArguments().getString("workname");

                workName_et.setText(workname);
            }

            getWorkInceptionSetupInfo();
            initMap();
            populateData();
            LocationAlertUtils.showLocationAlert(context);

            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name())) {
                view = CreateApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.INCP.name(), null, 0, maincontainer, 2, "SUBMIT");
            }
        }
        LocationAlertUtils.showLocationAccuracy(context, locationAccuracy_tv);

        if (getArguments() != null && getArguments().containsKey("wincode")) {
            wincode = getArguments().getString("wincode");
            workname = getArguments().getString("workname");

            workName_et.setText(workname);
        }
        return rootView;
    }

    private void getWorkInceptionSetupInfo() {
//        workTypeList = MainCategoryDAO.loadAllMainCategories(context.getContentResolver());
        workTypeList = MainCategoryDaoRoom.loadAllMainCategories(context);
        if (isClientModuleEnabled)
            clientList = ClientDAO.loadAllClients(context);
        schemesList = SchemesDAO.loadAllSchemes(context);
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
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        if (Utils.getLoginDetails(context).getBoundaryLatLng() != null) {
            String[] latlng = Utils.getLoginDetails(context).getBoundaryLatLng().split(",");
            for (String s : latlng) {
                String latLngObject = s;
                latLngObject = latLngObject.replace("{", "");
                latLngObject = latLngObject.replace("}", "");
                latLngObject = latLngObject.replace("[", "");
                latLngObject = latLngObject.replace("]", "");
                String[] latlngArray = latLngObject.split(":");
                builder.include(new LatLng(Double.parseDouble(latlngArray[0]), Double.parseDouble(latlngArray[1])));
            }
            LatLngBounds bounds = builder.build();
            //get width and height to current display screen
            int width = getResources().getDisplayMetrics().widthPixels;
            int height = getResources().getDisplayMetrics().heightPixels;

            // 20% padding
//            int padding = (int) (width * 0.02);

            //set latlong bounds
            mMap.setLatLngBoundsForCameraTarget(bounds);

            //move camera to fill the bound to screen
            mMap.moveCamera(CameraUpdateFactory.newLatLngBounds(bounds, width, height, 0));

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
                e.printStackTrace();
            }
        }
        googleMap.setMyLocationEnabled(true);
        initMap();
    }

    private void populateWorkType() {
        List<String> workTypeNamesList = new ArrayList<>();
        workTypeNamesList.add("Select mainCategory.....");
        for (MainCategoryEntity entity : workTypeList) {
            workTypeNamesList.add(entity.getName());
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item, workTypeNamesList);
        workTypes_sp.setAdapter(adapter);
        try {
            if (getArguments() != null && getArguments().containsKey("mainCategory")
                    && getArguments().getString("mainCategory") != null) {
                workTypes_sp.setSelection(workTypeNamesList.indexOf(getArguments().getString("mainCategory")));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            clientList = ClientDAO.loadAllClients(context);
            if (!clientList.isEmpty()) {
                List<String> userDeptList = new ArrayList<>();
                userDeptList.add("Select " + SPHelper.getSP(context, "clientLabel"));
                for (ClientEntity entity : clientList) {
                    userDeptList.add(entity.getClientName());
                }
                ArrayAdapter<String> deptAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, userDeptList);
                work_dept_sp.setAdapter(deptAdapter);
                if (getArguments() != null && getArguments().containsKey("client_name") && getArguments().getString("client_name") != null) {
                    work_dept_sp.setSelection(userDeptList.indexOf(getArguments().getString("client_name")));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            List<String> schemeList = new ArrayList<>();
            schemeList.add("Select Scheme....");
            for (SchemesListEntity entity : schemesList) {
                schemeList.add(entity.getName());
            }
            ArrayAdapter<String> schemeAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, schemeList);
            scheme_sp.setAdapter(schemeAdapter);
            if (!isFromInception && isFromRequisition) {

                if (schemeList.contains(scheme)) {
                    scheme_sp.setSelection(schemeList.indexOf(scheme));
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        switch (parent.getId()) {
            case R.id.work_type_sp:
                if (workTypes_sp.getSelectedItemPosition() != 0) {
                    workInceptionEntity.setMainCategory(workTypeList.get(position - 1).getName());
                }
                break;
            case R.id.work_dept_sp:
                if (work_dept_sp.getSelectedItemPosition() != 0)
                    workInceptionEntity.setClientCode(clientList.get(position - 1).getClientCode());
                break;
            case R.id.scheme_sp:
                if (scheme_sp.getSelectedItemPosition() != 0) {
                    workInceptionEntity.setSchemeCode(schemesList.get(position - 1).getCode());
                    workInceptionEntity.setScheme(schemesList.get(position - 1).getName());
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
                openActivity();
                break;

            case R.id.submit_btn:
                isFromdraft = false;
                if (locationsList.size() != 0) {
                    if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.INCP.name())) {
                        ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = CreateApprovalFlowHelper.getValidateData("", Utils.MODULES.INCP.name(), context, comments_et);
                        if (approvalFlowSubmissionEntity != null) {
                            workInceptionEntity.setNextApproverEmployeeId(approvalFlowSubmissionEntity.getNextApproverEmployeeId());
                            workInceptionEntity.setDescription(comments_et.getText().toString());
                            workInceptionEntity.setComments(approvalFlowSubmissionEntity.getComments());
                            validateEntries();
                        }
                    } else {
                        validateEntries();
                    }
                } else {
                    Toast.makeText(context, getString(R.string.inception_picture_toast), Toast.LENGTH_LONG).show();
                    locationsList.remove(index - 1);
                    --index;
                    showLocations();
                }
                break;
            case R.id.saveAsDraft_btn:
                isFromdraft = true;
                workInceptionEntity.setFromInceptionPage(true);
                workInceptionEntity.setEdited(true);

                validateEntries();
                break;
        }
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
            if (locationsList.size() > 0) {
                openCamera(locationEntity.getImageIdentificationReferenceNumber());
            } else {
                Toast.makeText(context, getString(R.string.toast_location_failure), Toast.LENGTH_SHORT).show();
            }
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
                mMap.setInfoWindowAdapter(new InceptionInfoWindowAdapter(context, locationsList));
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

    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.INCP.name());
        cameraFrament.setCurrentFragment(this);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.replace(R.id.container, cameraFrament);
        transaction.commit();
    }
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
            if (locationsList.size() > 0) {
                setLocationAndImages(imageEntity);
            } else {
                setLocationDetails();
            }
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
            try {
                img_thumb.setTag(itemsImageListEncoded.size() - 1 + "," + locationEntity.getSequence() + "," + locationEntity.getImageIdentificationReferenceNumber());
                remove.setTag(itemsImageListEncoded.size() - 1 + "," + locationEntity.getSequence() + "," + locationEntity.getImageIdentificationReferenceNumber());
                img_thumb.setOnClickListener(v -> {
                    String[] tags = v.getTag().toString().split(",");
                    int location = Integer.parseInt(tags[1]);
                    int position12 = Integer.parseInt(tags[0]);
                    showFullImage(position12, itemsImageListEncoded);
                });
                remove.setOnClickListener(v -> {
                            String[] tags = v.getTag().toString().split(",");
                            int location = Integer.parseInt(tags[1]) - 1;
                            int position1 = Integer.parseInt(tags[0]);
                            String id = tags[2];
                            Log.d("positionNumber", "onClick: " + position1);
                            try {
                                for (int loc = 0; loc < locationsList.size(); loc++) {
                                    for (int i = 0; i <= locationsList.get(loc).getImageFileNames().size(); i++) {
                                        Log.d("locationListSize", "onClick: " + locationsList.get(loc).getImageFileNames().size());
                                        if (position1 == i && loc == location) {
                                            locationsList.get(loc).getImageFileNames().remove(position1);
                                        }
                                    }
                                    if (locationsList.get(loc).getImageFileNames().isEmpty()) {
                                        if (locationsList.size() > loc)
                                            locationsList.remove(loc);
                                        --index;
                                    }
                                }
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

    public void openActivity() {
        activityResultLauncher.launch(new Intent(getActivity(), SignatureActivity.class));
    }
    private void setLocationAndImages(ImageEntity imageEntity) {
        List<ImageEntity> imageList = null;
        if (locationsList.size() <= index || locationsList.get(index) == null) {
            imageList = locationsList.get(index - 1).getFieldImages();
        }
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
    }

    private void showTakePictureAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.picture_alert));
        builder.setPositiveButton(getString(android.R.string.yes),
                (dialog, which) -> {
                    if (locationsList.size() > 0) {
                        openCamera(locationsList.get(index - 1).getImageIdentificationReferenceNumber());
                    } else {
                        Toast.makeText(context, getString(R.string.toast_location_failure), Toast.LENGTH_SHORT).show();
                    }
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
        }
        if (!isFromdraft && !enggSignatureCaptured) {
            Toast.makeText(getActivity(), getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
            return;
        }
        workInceptionEntity.setCreatedAt(new Date().getTime());
        Location location = ((MainActivity) requireActivity()).getLastLocation();
        if (location != null) {
            workInceptionEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_location_req), Toast.LENGTH_SHORT).show();
            return;
        }
        if (isClientModuleEnabled) {
            if (work_dept_sp.getSelectedItemPosition() == 0) {
                Toast.makeText(context, "Please Select " + SPHelper.getSP(context, "clientLabel"), Toast.LENGTH_SHORT).show();
                return;
            }
            workInceptionEntity.setClientName(work_dept_sp.getSelectedItem() + "");
        } else {
            workInceptionEntity.setClientName(null);
            workInceptionEntity.setClientCode(null);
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
        if (isFromdraft) {
            desc = getString(R.string.save_draft2);
        } else {
            desc = getString(R.string.confirmation_message);
        }

        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(desc, WorkInceptionFragment.this);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            if (isFromRequisition) {
                RequisitionDAO.updateRequisition(context, wincode, 1);
            }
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
            workInceptionEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_INCEPTION));
            if (workInceptionEntity.isInceptionInDraft()) {
//                InceptionDraftsDAO.saveOrUpdateInception(context.getContentResolver(), workInceptionEntity);
                Long inceptionId= InceptionDraftRoom.saveOrUpdateInception(context,workInceptionEntity);
                saveLocations(inceptionId,workInceptionEntity.getLocations());
            } else {
                workInceptionEntity.setSyncStatus(DBUtils.SYNC_OUTBOX);
//                InceptionDAO.saveInception(context.getContentResolver(), workInceptionEntity);
                Long inceptionId=InceptionDraftRoom.saveIcneption(context,workInceptionEntity);
                saveLocations(inceptionId,workInceptionEntity.getLocations());
            }
            application.requestForcedSync();
            return null;
        }
        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            Toast.makeText(context, getString(R.string.inception_saved_successfully), Toast.LENGTH_SHORT).show();
            if (isFromRequisition) {
                if (getActivity() != null) {
                    FragmentManager manager = getActivity().getSupportFragmentManager();
                    manager.popBackStackImmediate();
                    FragmentTransaction fragmentTransaction = manager.beginTransaction();
                    Bundle bundle = new Bundle();
                    bundle.putString("wincode", "");
                    RequisitionListFragmentNew requisitionListFragmentNew = new RequisitionListFragmentNew();
                    requisitionListFragmentNew.setArguments(bundle);
                    fragmentTransaction.replace(R.id.container, requisitionListFragmentNew);
                    fragmentTransaction.commit();
                }
            } else if (isFromIPWA) {
                if (getActivity() != null) {
                    Fragment fragment;
                    String backStateName = "GPMS Dashboard";
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_ANALYTICS)) {
                        fragment = new SuperAdminDashboardFragment();
                    } else {
                        fragment = new FragmentWorksTabParent();
                    }
                    FragmentManager manager = getActivity().getSupportFragmentManager();
                    manager.popBackStack(backStateName,
                            FragmentManager.POP_BACK_STACK_INCLUSIVE);
                    FragmentTransaction fragmentTransaction = manager.beginTransaction();
                    fragmentTransaction.replace(R.id.container, fragment, backStateName);
                    fragmentTransaction.addToBackStack(backStateName);
                    fragmentTransaction.commit();
                }
            } else {
                requireActivity();
                requireActivity().getSupportFragmentManager().popBackStackImmediate();
            }
        }
    }
    @RequiresApi(api = Build.VERSION_CODES.N)
    private void saveLocations(Long inceptionId, List<InceptionLocationEntity> inceptionLocationEntities){
        inceptionLocationEntities.forEach(inceptionLocationEntity -> inceptionLocationEntity.setInceptionParentId(inceptionId));
        for (InceptionLocationEntity inceptionLocationEntity :inceptionLocationEntities){
            Long id = GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insertLocation(inceptionLocationEntity);
            saveImages(id,inceptionLocationEntity);
        }
    }
    @RequiresApi(api = Build.VERSION_CODES.N)
    private void saveImages(Long id,InceptionLocationEntity inceptionLocationEntity) {
        List<Images> images=new ArrayList<>();
        for (int i=0;i<=inceptionLocationEntity.getImageFileNames().size()-1;i++)
        {
            Images images1=new Images();
            images1.setImageId(id);
            images1.setImageFileName(inceptionLocationEntity.getImageFileNames().get(i));
            Log.d("ImagesGet", "saveImages: "+ images1.getImageFileName());
            images1.setImageRefrenceNumber(inceptionLocationEntity.getImageIdentificationReferenceNumber());
            images1.setImageFileNameInStorage(inceptionLocationEntity.getImageName().get(i));
            images1.setWinCode(inceptionLocationEntity.getWinCode());
            images1.setReferenceNumber(inceptionLocationEntity.getReferenceNumber());
            images.add(images1);
        }
        GPMSRoomDataBase.getDatabase(context).inceptionDraftDAORoom().insertImages(images);
    }
}