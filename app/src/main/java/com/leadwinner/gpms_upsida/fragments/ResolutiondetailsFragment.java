package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAO;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityDetailsViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Administrator on 9/21/2017.
 */

public class ResolutiondetailsFragment extends Fragment implements View.OnClickListener,
        FragmentAlertDialog.ConfirmSubmissionListener , OTPFragment.OTPDialogListener{
    private Button submit_btn;
    private Context context;
    private TextView filename_tv;
    private EditText department_et, gist_of_resolution_et, amount_et, comments_et, status_et;
    private AuthorityDetailsEntity authorityDetailsEntity;
    private String detailedEstimateId, nextApproverId,winCode;
    private AuthorityDetailsViewEntity adminSanctionListEntities;
    private ImageView enggSignature_iv;
    private boolean enggSignatureCaptured;
    private ImageView image_iv;
    private Spinner mode_of_selection_spinner;
    private String modeOfExecution="-1";
    private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity = null;
    private double estimateAmount;
    private TextView tv_department;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.resolution_fragment_for_normal_user, container, false);

        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
        filename_tv = (TextView) rootView.findViewById(R.id.filename_tv);
        TextView upload_tv = (TextView) rootView.findViewById(R.id.upload_tv);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        enggSignature_iv = (ImageView) rootView.findViewById(R.id.engg_signature_iv);
        department_et = (EditText) rootView.findViewById(R.id.department_et);
        gist_of_resolution_et = (EditText) rootView.findViewById(R.id.gist_of_resolution_et);
        amount_et = (EditText) rootView.findViewById(R.id.amount_et);
        comments_et = (EditText) rootView.findViewById(R.id.comments_et);
        status_et = (EditText) rootView.findViewById(R.id.status_et);
        authorityDetailsEntity = new AuthorityDetailsEntity();
        image_iv = (ImageView) rootView.findViewById(R.id.image_iv);
        mode_of_selection_spinner=(Spinner)rootView.findViewById(R.id.mode_of_selection_spinner);
        tv_department = (TextView)rootView.findViewById(R.id.tv_department);

       // detailedEstimateId = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getDetailedEstimateId();
        winCode = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getWinCode();
        String work_name = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getWork_name();
        workName_tv.setText(work_name);
       // Log.w("detailedEstimateId", detailedEstimateId);
        nextApproverId = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getNext_approver_id();
        estimateAmount = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getEstimateAmount();

        tv_department.setText("" + SPHelper.getSP(context,"departmentLabel"));

        context = getContext();
        upload_tv.setOnClickListener(this);
        submit_btn.setOnClickListener(this);
        filename_tv.setOnClickListener(this);
        enggSignature_iv.setOnClickListener(this);
        image_iv.setOnClickListener(this);
        adminSanctionListEntities = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getAuthorityDetailsEntity();
        if (adminSanctionListEntities != null && adminSanctionListEntities.getResponse().getResolutionDepartment() != null) {
            Log.w("adminSanctionList4", adminSanctionListEntities.toString());
            populateData();
            //  pager.setCurrentItem(1);
        }
        getModeofExecutionList();
        return rootView;
    }

    private void populateData() {
            department_et.setText(adminSanctionListEntities.getResponse().getResolutionDepartment());
            gist_of_resolution_et.setText(adminSanctionListEntities.getResponse().getResolutionGist());
            amount_et.setText(Double.toString(adminSanctionListEntities.getResponse().getResolutionAmount()));
            comments_et.setText(adminSanctionListEntities.getResponse().getResolutionComments());
            status_et.setText(adminSanctionListEntities.getResponse().getResolutionStatus());
            if (adminSanctionListEntities.getResponse().getResolutionDocument() != null) {
            String path = adminSanctionListEntities.getResponse().getResolutionDocument();
            if (path.contains(".pdf")) {
                image_iv.setImageResource(R.drawable.pdf);
            } else if (path.contains(".doc") || path.contains(".docx")) {
                image_iv.setImageResource(R.drawable.doc);
            } else if (path.contains(".xls") || path.contains(".xlsx")) {
                image_iv.setImageResource(R.drawable.xls);
            } else if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
                Picasso.get().load(HttpHelper.DOCUMENT_URL + adminSanctionListEntities.getResponse().getResolutionDocument())
                        .placeholder(R.drawable.ic_loading).into(image_iv);
            }
            filename_tv.setText(adminSanctionListEntities.getResponse().getResolutionDocument());
            }else {
                image_iv.setVisibility(View.GONE);
            }

    }

    private void getModeofExecutionList() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            // new GetFlowListTask().execute();
            getFlowListData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getFlowListData() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setForAdminSanctionViewPage(true);
        mobileRequestEntity.setEsimatedAmount(estimateAmount);
        apiService.getFlowOfWork(mobileRequestEntity).enqueue(new Callback<AuthorityStatusWithWorkFlowEntity>() {
            @Override
            public void onResponse(Call<AuthorityStatusWithWorkFlowEntity> call, Response<AuthorityStatusWithWorkFlowEntity> response) {
                progressDialog.dismiss();
                if (response.code()== Utils.OK) {
                    authorityStatusWithWorkFlowEntity = response.body();
                    if (authorityStatusWithWorkFlowEntity != null) {
                        addModeofExecutionList();
                    }
                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthorityStatusWithWorkFlowEntity> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());
            }
        });
    }

    private void addModeofExecutionList() {

        final List<String> modeList = new ArrayList<>();
        modeList.add("Select");
        final List<String> idList = new ArrayList<>();
        idList.add("-1");
        for (DesignationEntity entity : authorityStatusWithWorkFlowEntity.getModeOfAllotements()) {
            modeList.add(entity.getName());
        }
        CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, modeList);

        // ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item_for_asn_tsn, designationsList);
        mode_of_selection_spinner.setAdapter(adapter);
        mode_of_selection_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                if (position != 0) {
                    modeOfExecution=mode_of_selection_spinner.getSelectedItem().toString();
                }else {
                    modeOfExecution="-1";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });

    }





    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.engg_signature_iv:
                Intent intent = new Intent(context, SignatureActivity.class);
                startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
                break;
            case R.id.upload_tv:
                showFileChooser();
                break;
            case R.id.submit_btn:
                validateEntries();
                break;
            case R.id.image_iv:
                viewFile();
                break;
        }
    }


    private void viewFile() {
        try {
            String filename = adminSanctionListEntities.getResponse().getResolutionDocument();
            String encodedFilename = URLEncoder.encode(filename, "UTF-8").replace("+", "%20");
            openFile(HttpHelper.DOCUMENT_URL + encodedFilename);
        } catch (ActivityNotFoundException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            //for checking app is installed or not
            boolean isAppInstalled = appInstalledOrNot();
            if (isAppInstalled) {
                Intent LaunchIntent = context.getPackageManager().getLaunchIntentForPackage("com.meltingsource.DocsViewer");
                context.startActivity(LaunchIntent);
            } else {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle("Docs Viewer Required...");
                alertDialog.setMessage("Do you want install Docs Viewer ?");
                alertDialog.setPositiveButton(getString(R.string.yes), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        intent.setData(Uri.parse("market://details?id=" + "com.meltingsource.DocsViewer"));
                        startActivity(intent);

                    }
                });
                alertDialog.setNegativeButton(getString(R.string.no), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
                alertDialog.show();
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
            Toast.makeText(context, getString(R.string.open_file_fail_toast), Toast.LENGTH_SHORT).show();
        }
    }

    private boolean appInstalledOrNot() {
        PackageManager pm = getContext().getPackageManager();
        try {
            pm.getPackageInfo("com.meltingsource.DocsViewer", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
        }

        return false;
    }

    private void openFile(String url) {
        // Create URI
        Uri uri = Uri.parse(url);

        Intent intent = new Intent(Intent.ACTION_VIEW);
        // Check what kind of file you are trying to open, by comparing the url with extensions.
        // When the if condition is matched, plugin sets the correct intent (mime) type,
        // so Android knew what application to use to open the file
        if (url.contains(".doc") || url.contains(".docx")) {
            // Word document
            intent.setDataAndType(uri, "application/msword");
        } else if (url.contains(".pdf")) {
            // PDF file
            intent.setDataAndType(uri, "application/pdf");
        } else if (url.contains(".ppt") || url.contains(".pptx")) {
            // Powerpoint file
            intent.setDataAndType(uri, "application/vnd.ms-powerpoint");
        } else if (url.contains(".xls") || url.contains(".xlsx")) {
            // Excel file
            intent.setDataAndType(uri, "application/vnd.ms-excel");
        } else if (url.contains(".rtf")) {
            // RTF file
            intent.setDataAndType(uri, "application/rtf");
        } else if (url.contains(".wav") || url.contains(".mp3")) {
            // WAV audio file
            intent.setDataAndType(uri, "audio/x-wav");
        } else if (url.contains(".gif")) {
            // GIF file
            intent.setDataAndType(uri, "image/gif");
        } else if (url.contains(".jpg") || url.contains(".jpeg") || url.contains(".png")) {
            // JPG file
            intent.setDataAndType(uri, "image/jpeg");
        } else if (url.contains(".txt")) {
            // Text file
            intent.setDataAndType(uri, "text/plain");
        } else if (url.contains(".3gp") || url.contains(".mpg") || url.contains(".mpeg") || url.contains(".mpe") || url.contains(".mp4") || url.contains(".avi")) {
            // Video files
            intent.setDataAndType(uri, "video/*");
        } else {
            //if you want you can also define the intent type for any other file

            //additionally use else clause below, to manage other unknown extensions
            //in this case, Android will show all applications installed on the device
            //so you can choose which application to usez
            Log.w("DocListFrag", "any type..");
            intent.setDataAndType(uri, "*/*");
        }

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);

        if (url.contains(".zip") || url.contains(".rar")) {
            Intent intent2 = new Intent(Intent.ACTION_VIEW, uri);
            intent2.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            intent2.setPackage("com.android.chrome");
            try {
                startActivity(intent2);
            } catch (ActivityNotFoundException ex) {
                // Chrome browser presumably not installed so allow user to choose instead
                intent2.setPackage(null);
                context.startActivity(intent2);
            }
        }
    }

    private void validateEntries() {
        // Location location = ((MainActivity) getActivity()).getLastLocation();
        // Log.w("location","" + location.toString());
        String department = department_et.getText().toString();
        String gist_of_resolution = gist_of_resolution_et.getText().toString();
        String amount = amount_et.getText().toString();
        String comments = comments_et.getText().toString();
        String status = status_et.getText().toString();


        if (department.isEmpty()) {
            Toast.makeText(context, "please Enter Department", Toast.LENGTH_SHORT).show();
        } else if (gist_of_resolution.isEmpty()) {
            Toast.makeText(context, "please Enter Gist Of Resolution", Toast.LENGTH_SHORT).show();
        } else if (amount_et.getText().toString().contains(" ")) {
            Toast.makeText(context, "please Enter Amount", Toast.LENGTH_SHORT).show();
        } else if (comments.isEmpty()) {
            Toast.makeText(context, "please Enter Comments", Toast.LENGTH_SHORT).show();
        } else if (comments.isEmpty()) {
            Toast.makeText(context, "please Enter Status", Toast.LENGTH_SHORT).show();
        } else if (!enggSignatureCaptured) {
            Toast.makeText(context, getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
        }else if(modeOfExecution=="-1"){
            Toast.makeText(getActivity(), getString(R.string.select_recommended_mode), Toast.LENGTH_SHORT).show();
        } else {
            authorityDetailsEntity.setResolutionDepartment(department);
            authorityDetailsEntity.setResolutionGist(gist_of_resolution);
            authorityDetailsEntity.setResolutionAmount(Double.parseDouble(amount));
            authorityDetailsEntity.setResolutionComments(comments);
            authorityDetailsEntity.setResolutionStatus(status);
            authorityDetailsEntity.setDetailedEstimateId(winCode);
            authorityDetailsEntity.setAuthorityStatus(3);
            authorityDetailsEntity.setNextApproverId(nextApproverId);
            authorityDetailsEntity.setUlbId(((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getUlbId());
            authorityDetailsEntity.setUlbGradeId(((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getUlbGradeId());
            authorityDetailsEntity.setSpecialType(((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getSpecialType());
            authorityDetailsEntity.setModeOfAllotment(modeOfExecution);


            Log.w("FragMBookFinal", authorityDetailsEntity.toString());

            getOtp();
        }
    }

    private void getOtp() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            // new SendingRequestForOTPInfoTask().execute();
            getOTP();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

        }
    }

    private void getOTP() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        // mobileRequestEntity.setForAdminSanction(true);
        mobileRequestEntity.setType(0);
        mobileRequestEntity.setStatus("APPROVED");
        APIService apiService = ApiUtils.getAPIService();
        apiService.getOTPASN(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                //Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code()== Utils.OK) {
                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    FragmentManager manager = getFragmentManager();
                    FragmentTransaction fragmentTransaction = manager.beginTransaction();
                    Bundle bundle = new Bundle();
                    bundle.putString("phoneNumber", loginDetails.getMobileNumber());
                    bundle.putString("winCode", winCode);
                    bundle.putString("sanctionType", "APPROVED");
                    bundle.putInt("type",0);
                    DialogFragment otpFragment = OTPFragment.newInstance(ResolutiondetailsFragment.this);
                    otpFragment.setArguments(bundle);
                    otpFragment.show(fragmentTransaction, "Dialog");


                }else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());

            }
        });
    }

    /*
     * It is interface method After Successfully submitting otp in OTP fragment we are calling this interface method..
     * */

    @Override
    public void onFinishedOTPDialog(String otp, boolean status) {

        if(status){
            showConfirmationDialog();
        }

    }

    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);
        Log.w("FragMBookFinal", authorityDetailsEntity.toString());
        /*FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();*/
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                ResolutiondetailsFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }

    private void showFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        //    intent.addCategory(Intent.CATEGORY_OPENABLE);

        try {
            startActivityForResult(intent, Utils.UPLOAD_FILE);
        } catch (ActivityNotFoundException ex) {
            // Potentially direct the user to the Market with a Dialog
            Toast.makeText(context, "Please install a File Manager.",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
                case Utils.UPLOAD_FILE:
                    Uri uri = data.getData();
                    Log.w("QCFrag", "File Uri: " + uri.getPath());
                    // Get the path
                    final String path = Utils.getPath(context, uri);
                    if (path != null) {
                        authorityDetailsEntity.setResolutionDocument(path);


                        final int THUMBSIZE = 90;
                        Bitmap ThumbImage = ThumbnailUtils.extractThumbnail(BitmapFactory.decodeFile(path),
                                THUMBSIZE, THUMBSIZE);
                        if (path.contains(".pdf")){
                            image_iv.setImageResource(R.drawable.pdf);
                        }else if (path.contains(".doc") || path.contains(".docx")) {
                            image_iv.setImageResource(R.drawable.doc);
                        }else if (path.contains(".xls") || path.contains(".xlsx")) {
                            image_iv.setImageResource(R.drawable.xls);
                        }else if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
                            image_iv.setImageBitmap(ThumbImage);
                        }
                        image_iv.setVisibility(View.VISIBLE);

                        // filename_tv.setText(fileName + " ;  ");
                        image_iv.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                // Toast.makeText(context,"No_preview availabale",Toast.LENGTH_LONG).show();
                                File targetFile = new File(path);
                                Uri targetUri = Uri.fromFile(targetFile);

                                Intent intent;
                                intent = new Intent(Intent.ACTION_VIEW);
                                if (path.contains(".doc") || path.contains(".docx")) {
                                    // Word document
                                    intent.setDataAndType(targetUri, "application/msword");
                                } else if (path.contains(".pdf")) {
                                    // PDF file
                                    intent.setDataAndType(targetUri, "application/pdf");
                                } else if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
                                    // JPG file
                                    intent.setDataAndType(targetUri, "image/jpeg");
                                } else if (path.contains(".xls") || path.contains(".xlsx")) {
                                    // Excel file
                                    intent.setDataAndType(targetUri, "application/vnd.ms-excel");
                                } else {
                                    //if you want you can also define the intent type for any other file
                                    //additionally use else clause below, to manage other unknown extensions
                                    //in this case, Android will show all applications installed on the device
                                    //so you can choose which application to usez
                                    Log.w("DocListFrag", "any type..");
                                    intent.setDataAndType(targetUri, "*/*");
                                }

                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                                startActivity(intent);

                            }
                        });
                    } else {
                        Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
                    }
                    break;
                case Utils.CAPTURE_ENGG_SIGNATURE:

                    String signature_path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
                    Drawable sign = Drawable.createFromPath(signature_path);
                    Log.w("path", "p" + signature_path + "," + sign);
                    authorityDetailsEntity.setResolutionSignature(signature_path);
                    // mbookRecordingEntity.setEngineerSignature(path);
                    enggSignature_iv.setImageDrawable(sign);
                    enggSignatureCaptured = true;
                    break;

            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            new SubMitResolutionDetails().execute();
            submit_btn.setEnabled(true);
        } else {
            submit_btn.setEnabled(true);
        }
    }

    private class SubMitResolutionDetails extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;
        HttpHelper netHelper;
        boolean response;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            netHelper = new HttpHelper(context);
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                response = netHelper.saveAuthoritesDeatails(authorityDetailsEntity);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            if (response) {
                LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context, loginDetails.getEmployeeDesignationId());
                int count=unreadCountEntity.getUnreadAuthorityCount();
                UnreadCountDAO.updateUnreadCount(context, Utils.ReadStatusType.AUTHORIY_RECORD, loginDetails.getEmployeeDesignationId(), --count);
                Utils.requestForCounts(context,context.getContentResolver());

                Toast.makeText(context, getString(R.string.resolution_saved_successfully), Toast.LENGTH_SHORT).show();
                getActivity().getSupportFragmentManager().popBackStackImmediate();
                //  pager.setCurrentItem(2);
                ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).enableTab(1);
                ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).enableTab(2);

            } else {
                Toast.makeText(context, getString(R.string.resolution_record_failure), Toast.LENGTH_SHORT).show();
                submit_btn.setEnabled(true);
            }
        }
    }
}