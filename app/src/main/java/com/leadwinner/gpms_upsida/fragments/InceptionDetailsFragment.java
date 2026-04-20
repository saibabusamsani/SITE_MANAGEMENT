package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Location;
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
import androidx.annotation.Nullable;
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
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.InceptionInfoViewAdapter;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class InceptionDetailsFragment extends Fragment implements OnMapReadyCallback, Callback<JsonElement> ,Toolbar.OnMenuItemClickListener{
    ProgressDialog progressDialog;
    private TextView locationAccuracyTv;
    private TextView mainCategoryTv;
    private TextView userDeptTv;
    private TextView schemeTv;
    private TextView commentsEt;
    private TextView enggDesignationTv;
    private TextView enggNameEt;
    private TextView msgTv;
    private LinearLayout imagesLl;
    private ImageView enggSignatureIv;
    private View rootView;
    private GoogleMap map;
    private Context context;
    private MapView mapView;
    private List<Marker> mMarkers;
    private String winCode;
    private WorkInceptionEntity workInceptionEntity;
    private List<InceptionLocationEntity> locationsList;
    private LoginResponseEntity loginDetails;
    private List<String> fieldImages;
    private LinearLayout llDataAvaliable;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MapsInitializer.initialize(requireActivity().getApplicationContext());
    }

    @SuppressLint({"ClickableViewAccessibility", "InflateParams"})
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.inception_details_view, null);
        context = getActivity();
        mapView = rootView.findViewById(R.id.map);
        enggDesignationTv = rootView.findViewById(R.id.engg_designation_tv);
        locationAccuracyTv = rootView.findViewById(R.id.location_accuracy_tv);
        mainCategoryTv = rootView.findViewById(R.id.main_category_tv);
        userDeptTv = rootView.findViewById(R.id.user_dept_tv);
        schemeTv = rootView.findViewById(R.id.scheme_tv);
        commentsEt = rootView.findViewById(R.id.comments_et);
        enggNameEt = rootView.findViewById(R.id.engg_name_et);
        msgTv = rootView.findViewById(R.id.msg_tv);
        imagesLl = rootView.findViewById(R.id.images_ll);
        llDataAvaliable = rootView.findViewById(R.id.ll_data_availble);
        enggSignatureIv = rootView.findViewById(R.id.engg_signature_iv);
        enggNameEt = rootView.findViewById(R.id.engg_name_et);
        locationsList = new ArrayList<>();
        fieldImages = new ArrayList<>();
        workInceptionEntity = new WorkInceptionEntity();
        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (getArguments() != null && getArguments().containsKey("winCode")) {
            winCode = getArguments().getString("winCode", null);
        }
        ((MainActivity) context).setToolbarTitle(winCode);
        loginDetails = Utils.getLoginDetails(context);
        if (Utils.isEnabled(context, Utils.MODULES.CLIENT)) {
            schemeTv.setVisibility(View.VISIBLE);
            userDeptTv.setVisibility(View.VISIBLE);
        } else {
            schemeTv.setVisibility(View.GONE);
            userDeptTv.setVisibility(View.GONE);
        }
        TextView approvalLogs = rootView.findViewById(R.id.approvalLogs);
        approvalLogs.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            FragmentManager fragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            bundle.putString("detailEstimatedId", "");
            bundle.putString("winCode", winCode);
            bundle.putString("workFlowType", Utils.ApprovalStages.INCP.name());
            DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
            historyListFragment.setArguments(bundle);
            historyListFragment.setCancelable(true);
            historyListFragment.show(fragmentTransaction, "Dialog");
        });
        map = null;
        mapView.onCreate(savedInstanceState);
        mapView.getMapAsync(this);
        MapsInitializer.initialize(context);
        mapView.setOnTouchListener((v, event) -> {

            ((ScrollView) rootView).requestDisallowInterceptTouchEvent(true);
            return mapView.onTouchEvent(event);
        });
        getGetInceptionInfo();
   //     addMenuItem();
        return rootView;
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

    public void getGetInceptionInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
            mobileRequestEntity.setType(1);
            APIService apiService = ApiUtils.getAPIService();
            apiService.getInceptionDetailsInAsn(mobileRequestEntity).enqueue(this);
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
        if (response.isSuccessful()) {
            assert response.body() != null;
//            workInceptionEntity=new Gson().fromJson(response.body().getAsJsonArray(),new TypeToken<WorkInceptionEntity>(){
//            }.getType());
            workInceptionEntity = new Gson().fromJson(response.body().getAsJsonObject(), new TypeToken<WorkInceptionEntity>() {
            }.getType());

            if (workInceptionEntity != null && workInceptionEntity.isFromInception()) {
                mainCategoryTv.setText(workInceptionEntity.getMainCategory());
                if (workInceptionEntity.getClientName() != null)
                    userDeptTv.setText(MessageFormat.format("{0}{1}", SPHelper.getSP(context, "clientLabel"), workInceptionEntity.getClientName()));
                else
                    userDeptTv.setText("-");
                if (workInceptionEntity != null)
                    schemeTv.setText(MessageFormat.format(getString(R.string.scheme) + " : {0}", workInceptionEntity.getScheme()));
                else
                    schemeTv.setText("-");
                if (workInceptionEntity.getDesignation() != null) {
                    enggDesignationTv.setText(MessageFormat.format(" {0}", workInceptionEntity.getDesignation()));
                } else {
                    enggDesignationTv.setText(" - ");
                }

                if (workInceptionEntity.getName() != null) {
                    enggNameEt.setText(MessageFormat.format(" {0}", workInceptionEntity.getName()));
                } else {
                    enggNameEt.setText(" - ");
                }
                if (workInceptionEntity.getWorkName() != null) {
                    locationAccuracyTv.setText(MessageFormat.format("{0}", workInceptionEntity.getWorkName()));
                }
                try {

                    commentsEt.setText(workInceptionEntity.getDescription());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                Picasso.get().load(HttpHelper.IMAGE_URL + workInceptionEntity.getEngineerSignature()).into(enggSignatureIv);
                for (int i = 0; i < workInceptionEntity.getLocations().size(); i++) {
                    try {
                        locationsList.add(workInceptionEntity.getLocations().get(i));
                        fieldImages.addAll(workInceptionEntity.getLocations().get(i).getImageFileNames());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (fieldImages != null) {
                    for (int i = 0; i < fieldImages.size(); i++) {
                        ImageView imageView = new ImageView(context);
                        imageView.setTag(i);
                        imageView.setLayoutParams(new LinearLayout.LayoutParams(100, 100));
                        Picasso.get().load(HttpHelper.IMAGE_URL + fieldImages.get(i)).placeholder(R.drawable.ic_loading).into(imageView);
                        imagesLl.addView(imageView, i);
                        imageView.setOnClickListener(v -> showFullImage((Integer) v.getTag()));
                    }
                }
                Utils.addFileNumberUI(context, winCode, workInceptionEntity.getFileNumber(), (ViewGroup) rootView, 0, true, true, 2, null, R.color.transparent_black);
                initMap();
            } else {
                llDataAvaliable.setVisibility(View.GONE);
                msgTv.setVisibility(View.VISIBLE);
            }


        } else if (response.code() == Utils.UNAUTHORISED) {
            String msg = " Session Expired";
            try {
                assert response.errorBody() != null;
                msg = response.errorBody().toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
            Utils.sessionExpired(context, "" + msg);
        } else {
            Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
        }
        progressDialog.dismiss();

    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        map = googleMap;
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
            //set latlong bounds
            map.setLatLngBoundsForCameraTarget(bounds);
            //move camera to fill the bound to screen
//        mMap.moveCamera(CameraUpdateFactory.newLatLngBounds(bounds, width, height, 0));
            try {
                Location location = ((MainActivity) context).getLastLocation();
                map.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 14));
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

            //set zoom to level to current so that you won't be able to zoom out viz. move outside bounds
            map.setMinZoomPreference(map.getCameraPosition().zoom);
        } else {
            map = googleMap;
            if (ActivityCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                return;
            }
            googleMap.setMyLocationEnabled(false);
            map = googleMap;
            try {
                Location location = ((MainActivity) context).getLastLocation();
                map.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 14));
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
        initMap();
    }

    public void showFullImage(int position) {
        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) fieldImages);
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

    private void initMap() {
        // if (mMap == null) {
        //  mMap = ((CustomMapFragment) getChildFragmentManager().findFragmentById(R.id.fragment_map)).getMap();
        if (map != null) {
            // mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
            UiSettings set = map.getUiSettings();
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
                    map.moveCamera(updatePosition);
                    //    mMap.clear();
                }
            }

        }
        //}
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
                Marker marker = map.addMarker(markerOptions);
                CameraUpdate updatePosition = CameraUpdateFactory.newLatLngZoom(position, 16);
                map.moveCamera(updatePosition);
                if (i > 0) {
                    String[] latlong1 = locationsList.get(i - 1).getGpsLocation().split(",");
                    double latitude1 = Double.parseDouble(latlong1[0]);
                    double longitude1 = Double.parseDouble(latlong1[1]);
                    LatLng position1 = new LatLng(latitude1, longitude1);
                    map.addPolyline(new PolylineOptions()
                            .add(position1, position)
                            .width(5)
                            .color(Color.RED));
                }

                map.setInfoWindowAdapter(new InceptionInfoViewAdapter(context, locationsList));
                mMarkers.add(marker);
                map.setOnMarkerClickListener(marker1 -> {
                    Log.w("WorkInceptionFrag", "marker clicked : " + locationsList.get(Integer.parseInt(marker1.getSnippet())));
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
    public void onFailure(Call<JsonElement> call, Throwable t) {
        llDataAvaliable.setVisibility(View.GONE);
        msgTv.setVisibility(View.VISIBLE);
        progressDialog.dismiss();
    }

    @Override
    public void onResume() {
        super.onResume();
        try {
            ((MainActivity) requireActivity()).toolbar.getMenu().clear();

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        	((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.alerts_messages);
        ((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
        mapView.onResume();
        initMap();
    }
    @Override
    public void onStop() {
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();

        super.onStop();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        if (item.getItemId() == R.id.alert_messages) {
            AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel(getContext(), winCode, Utils.MODULES.IPWA.name());

        }
        return false;
    }
}
