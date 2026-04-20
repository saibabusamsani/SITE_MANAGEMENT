package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.MediaStore;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.cardview.widget.CardView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.JsonElement;
import com.leadwinner.gpms_upsida.CameraActivity;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.OTPRequestActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.ULBAndDesignationListActivity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.OutPutMediaFilesUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.DocumentPickerHelper;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 7/22/2016.
 */
public class MyProfileFragment extends Fragment implements View.OnClickListener {

    private Context context;
    private View rootView;
    private TextView name_tv;
    private TextView emp_id;
    private TextView emp_id_tv;
    private TextView department_tv;
    private TextView designation_tv;
    private TextView email_tv;
    private TextView phone_tv;
    private TextView address_tv;
    private TextView pancard_tv;
    private TextView adhar_tv;
    private TextView change_desi_tv;
    private ImageView profile_imv;
    private ImageView transferSync_iv;
    private LinearLayout permissions_ll;
    private CardView card_view_ll;
    private TableRow change__pwd_tr;
    private LoginResponseEntity entity;
    private String type;
    private String profilePicBase64="";

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        context = getActivity();
        rootView = inflater.inflate(R.layout.fragment_my_profile, null);
         entity = Utils.getLoginDetails(context);

        initializeUIElements();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.my_profile));

        return rootView;
    }

    private void initializeUIElements() {
        profile_imv = (ImageView) rootView.findViewById(R.id.my_profile_image);
        TableRow ulb_tr = (TableRow) rootView.findViewById(R.id.ulb_tr);
        ulb_tr.setVisibility(View.GONE);
        name_tv = (TextView) rootView.findViewById(R.id.my_profile_name);
        department_tv = (TextView) rootView.findViewById(R.id.my_profile_department);
        designation_tv = (TextView) rootView.findViewById(R.id.my_profile_designation);
        email_tv = (TextView) rootView.findViewById(R.id.my_profile_email);
        phone_tv = (TextView) rootView.findViewById(R.id.my_profile_phone);
        address_tv = (TextView) rootView.findViewById(R.id.my_profile_address);
        pancard_tv = (TextView) rootView.findViewById(R.id.my_profile_pancard);
        adhar_tv = (TextView) rootView.findViewById(R.id.my_profile_adhar);
        emp_id = (TextView) rootView.findViewById(R.id.emp_id);
        emp_id_tv = (TextView) rootView.findViewById(R.id.emp_id_tv);
        permissions_ll = (LinearLayout) rootView.findViewById(R.id.permissions_ll);
        card_view_ll = (CardView) rootView.findViewById(R.id.card_view_ll);
        change_desi_tv = (TextView) rootView.findViewById(R.id.change_desi_tv);
        change__pwd_tr=(TableRow)rootView.findViewById(R.id.change__pwd_tr);
        transferSync_iv=(ImageView) rootView.findViewById(R.id.transferSync_iv);
        change__pwd_tr.setOnClickListener(this);
        change_desi_tv.setOnClickListener(this);
        transferSync_iv.setOnClickListener(this);
        profile_imv.setOnClickListener(this);
        if( entity.isAdmin() || entity.isSuperAdmin() || entity.getEmployeeDesignationIds().size() == 1){
            change_desi_tv.setVisibility(View.GONE);
        }
        /*Tooltip tooltip = new Tooltip.Builder(profile_imv)
                .setText("Hello tooltip")
                .show();*/
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setDataToView();
    }

    private void setDataToView() {
        Log.w("FragProfile", entity.toString());
        String imagePath = entity.getPhotoPath();

        if (imagePath != null && imagePath.trim().length() != 0) {
            Picasso.get().load(HttpHelper.IMAGE_URL + imagePath)
                    .placeholder(R.drawable.ic_profile_place_holder)
                    .into(profile_imv);
        }
        name_tv.setText("" + entity.getEmployeeName());
        designation_tv.setText(entity.getDesignation());
        email_tv.setText(entity.getEmail());
        phone_tv.setText(entity.getMobileNumber());
        address_tv.setText(entity.getAddress());
        pancard_tv.setText(entity.getPanNumber());
        adhar_tv.setText(entity.getAadharNumber());
        emp_id_tv.setText(entity.getEmployeeId());

     /*   if (entity.isSuperAdmin() || entity.isAdmin()) {
            card_view_ll.setVisibility(View.GONE);
        } else {*/
            card_view_ll.setVisibility(View.VISIBLE);

          try {
              if (entity.getPermissions()!=null)
              {
                  List<PermissionEntityNew> permissionEntities = entity.getPermissions();
                  Collections.sort(permissionEntities);

                  for (int i = 0; i < permissionEntities.size(); i++) {

                      LinearLayout permissionsLayout = (LinearLayout) LayoutInflater.from(getActivity()).inflate(R.layout.permissions_layout, null);

                      TextView permission_tv = (TextView) permissionsLayout.findViewById(R.id.my_profile_permissions);
                    if (permissionEntities.get(i).getModuleName()!=null) {
                        permission_tv.setText(permissionEntities.get(i).getModuleName() +" - "+permissionEntities.get(i).getDescription());
                    }else {
                        permission_tv.setText(permissionEntities.get(i).getTitle());
                    }
                      permissions_ll.addView(permissionsLayout, i);

                  }
              }
          }catch (Exception e)
          {
              Log.e(Utils.EXCEPTION,e.toString());
          }

        // }
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()){
            case R.id.change__pwd_tr:
                Intent i = new Intent(getActivity(), OTPRequestActivity.class);
                startActivity(i);
                break;

            case R.id.change_desi_tv:
                Intent intent = new Intent(getActivity(), ULBAndDesignationListActivity.class);
                startActivity(intent);
                getActivity().finish();
                break;
            case R.id.transferSync_iv:
                showConfirmationDialog(context);
                break;
            case R.id.my_profile_image:
                selectImage(context);
                break;

        }
    }
    protected void dispatchTakePictureIntent(String imageName) {
        // Check if there is a camera.
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA) == false) {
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



    @Override
    public void onDestroyView() {
        super.onDestroyView();
       if (updateListReceiver.isOrderedBroadcast())getActivity().unregisterReceiver(updateListReceiver);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (updateListReceiver.isOrderedBroadcast())getActivity().unregisterReceiver(updateListReceiver);
    }

    private final BroadcastReceiver updateListReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            type = intent.getExtras().getString("type");
            Log.w("syncStatusSuccess","loggggggggg");
            assert type != null;
            if (type.equals("end")) {
//                DBUtils.logout(context);
                logoutTask();
            }
        }
    };


    public void showConfirmationDialog(final Context context) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
        alertDialog.setTitle("Confirmation..");
        alertDialog.setMessage("Are sure you want to do the Transfer Sync?. \n\nAfter Sync you will get logged out from app until Transfer process completed");
        alertDialog.setPositiveButton(context.getString(R.string.proceed), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    boolean syncStatus=   new DBUtils(context).syncMasterData(0);
                    Log.w("syncStatus",""+syncStatus);
                    getActivity().registerReceiver(updateListReceiver, new IntentFilter("OUTBOX_REFRESH"));

                    //  ((GPMSApplication) ((MainActivity) context).getApplication()).requestForcedSync();


                } else {
                    Toast.makeText(context,
                            getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                            .show();
                }

            }
        });
        alertDialog.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        alertDialog.show();
    }
    private void logoutTask() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "",
                getString(R.string.logout_progress_dialog));

        APIService apiService= ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.logout(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                Log.w("Http", "" + response.code());
                if(response.code()==Utils.OK || response.code()==Utils.UNAUTHORISED){
                    DBUtils.logout(context);
                    //Below line close the total application
                    //System.exit(0);
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());
            }
        });
    }
    private void updateEmpProfilePic() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, profilePicBase64);
        apiService.updateProfileImage(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call< JsonElement> call, Response< JsonElement> response) {
                Log.w("Http", response.toString());

                dialog.dismiss();
                if (response.isSuccessful()) {
                    Toast.makeText(context, getString(R.string.profile_updated), Toast.LENGTH_SHORT).show();
                    Utils.updateProfilePic(context,response.body().getAsString());

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call< JsonElement> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void showFileChooser() {
     /*   Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");*/
        //    intent.addCategory(Intent.CATEGORY_OPENABLE);
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_PICK);
        try {
            startActivityForResult(Intent.createChooser(intent, "Select Picture"), Utils.UPLOAD_FILE);
        } catch (android.content.ActivityNotFoundException ex) {
            // Potentially direct the user to the Market with a Dialog
            Toast.makeText(context, "Please install a File Manager.",
                    Toast.LENGTH_SHORT).show();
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
                profile_imv.setImageBitmap(BitmapFactory.decodeFile(activity.getCurrentPhotoPath()));
                profilePicBase64=Utils.convertToBase64(activity.getCurrentPhotoPath());
                updateEmpProfilePic();
            }
        }else if (requestCode == Utils.UPLOAD_FILE) {
            if (resultCode == Activity.RESULT_OK) {
                Uri uri = data.getData();
                Log.w("QCFrag", "File Uri: " + uri.getPath());
                // Get the path
                String path = DocumentPickerHelper.getPath(context, uri);
             if (path!=null){
                 profile_imv.setImageBitmap(BitmapFactory.decodeFile(path));
                profilePicBase64=Utils.convertToBase64(path);
                updateEmpProfilePic();
             }else {
                 Toast.makeText(context, "Please Try Again", Toast.LENGTH_SHORT).show();
             }

                } else {
                Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
            }
        }


        super.onActivityResult(requestCode, resultCode, data);
}
    private void selectImage(final Context context) {
        final CharSequence[] options = { "Remove Photo","Take Photo", "Choose from Gallery","Cancel" };

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Choose your profile picture");
        View view = getLayoutInflater().inflate(R.layout.custome_title, change__pwd_tr, false);
        builder.setCustomTitle(view);

        builder.setItems(options, new DialogInterface.OnClickListener() {

            @Override
            public void onClick(DialogInterface dialog, int item) {

                if (options[item].equals("Take Photo")) {
                    dispatchTakePictureIntent("ProfilePic");


                } else if (options[item].equals("Choose from Gallery")) {
                    showFileChooser();

                } else if (options[item].equals("Remove Photo")) {
                    profile_imv.setImageDrawable(getResources().getDrawable(R.drawable.ic_profile_place_holder));
                    profilePicBase64= null;
                    updateEmpProfilePic();

                } else if (options[item].equals("Cancel")) {
                    dialog.dismiss();
                }
            }
        });
        builder.show();
    }
}
