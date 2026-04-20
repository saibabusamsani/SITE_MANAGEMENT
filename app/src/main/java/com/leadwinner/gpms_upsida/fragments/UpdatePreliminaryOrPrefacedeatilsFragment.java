package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Base64OutputStream;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PrefaceDetails;
import com.leadwinner.gpms_upsida.dao.entity.PreliminaryDeatilsEntity;
import com.leadwinner.gpms_upsida.dao.entity.PreliminaryEstDetails;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DocumentPickerHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class UpdatePreliminaryOrPrefacedeatilsFragment extends Fragment implements
        Callback<PreliminaryDeatilsEntity>, View.OnClickListener,FragmentAlertDialog.ConfirmSubmissionListener {
    private TextView name_tv;
    private TextView winCode_tv;
    private TextView preliminary_est_amt_et;
    private ImageView preliminary_est_doc_Download;
    private TextView preliminary_est_doc_upload;
    private Context context;
    private ProgressBar progressBar;
    private String winCode;
    private PreliminaryDeatilsEntity preliminaryDeatilsEntity;
    private PreliminaryEstDetails preliminaryEstDetails;
    private PrefaceDetails prefaceDetails;
    private boolean isPreliminaryEstimate=false;
    private double preliminaryEstAmount;
    private LinearLayout preliminary_rl;
    private List<QCInspectionDocumentEntity> documentList;
    private LinearLayout uploadedFiles_fl;
    private String path;
    private String fileName;
    private String extension;
    private String base64;
    private ProgressDialog progressDialog;
    private Button submit_btn;
    private LinearLayout pre_preface_tl;
    private EditText rates_et, referrence_et, scope_of_work_et;
    private EditText description_et;
    private EditText recommended_mode_of_exe_et;
    private EditText time_period_et;


    APIService apiService;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.updaye_preliminary_preface_details_view, container, false);
        context = getActivity();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        preliminary_est_amt_et = (TextView) rootView.findViewById(R.id.preliminary_est_amt_et);
        preliminary_est_doc_Download = (ImageView) rootView.findViewById(R.id.preliminary_est_doc_Download);
        preliminary_est_doc_upload = (TextView) rootView.findViewById(R.id.preliminary_est_doc_upload);
        name_tv = (TextView) rootView.findViewById(R.id.name_tv);
        winCode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
        preliminary_rl = (LinearLayout) rootView.findViewById(R.id.preliminary_rl);
        preliminary_rl.setVisibility(View.GONE);
        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
        rates_et = (EditText) rootView.findViewById(R.id.rates_et);
        referrence_et = (EditText) rootView.findViewById(R.id.referrence_et);
        scope_of_work_et = (EditText) rootView.findViewById(R.id.scope_of_work_et);
        time_period_et =  rootView.findViewById(R.id.time_period_et);
        recommended_mode_of_exe_et =  rootView.findViewById(R.id.recommended_mode_of_exe_et);
        description_et = (EditText) rootView.findViewById(R.id.description_et);
        submit_btn.setOnClickListener(this);
        apiService = ApiUtils.getAPIService();
      //  department_tv = (TextView) rootView.findViewById(R.id.department_tv);

        uploadedFiles_fl = (LinearLayout) rootView.findViewById(R.id.uploaded_files_fl);
        pre_preface_tl = (LinearLayout) rootView.findViewById(R.id.pre_preface_tl);
        pre_preface_tl.setVisibility(View.GONE);




        Bundle bundle = getArguments();
        preliminary_est_doc_Download.setOnClickListener(this);
        preliminary_est_doc_upload.setOnClickListener(this);

        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (winCode.isEmpty()) {
            winCode = getArguments().getString("winCode", null);
        }
        Log.w("winCode", "id" + winCode);
        preliminaryEstDetails=new PreliminaryEstDetails();
        prefaceDetails=new PrefaceDetails();
        documentList =new ArrayList<>();
        getPreliminaryEstiData();
        Utils.changeLableName(context,(ViewGroup)rootView);

        return rootView;
    }


    private void getPreliminaryEstiData() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
             MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
             mobileRequestEntity.setWinCode(winCode);
            progressBar.setVisibility(View.VISIBLE);
            mobileRequestEntity.setType(6);

            apiService.getPreliminaryView(mobileRequestEntity).enqueue(this);
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    @Override
    public void onResponse(Call<PreliminaryDeatilsEntity> call, Response<PreliminaryDeatilsEntity> response) {
        if (response.isSuccessful()) {
           preliminaryDeatilsEntity = response.body();
            if (preliminaryDeatilsEntity != null) {
                populateData();
            }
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
    public void onFailure(Call<PreliminaryDeatilsEntity> call, Throwable t) {

        Toast.makeText(context,
                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                .show();
        Log.w("Http", ""+t.toString());
        progressBar.setVisibility(View.GONE);

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }

    private void populateData() {
        progressBar.setVisibility(View.GONE);

       if (getArguments()!=null&&getArguments().getBoolean("isPreliminaryEdit"))
        {
            preliminary_rl.setVisibility(View.VISIBLE);
            name_tv.setText(preliminaryDeatilsEntity.getPreliminaryEstDetails().getWorkName());
        winCode_tv.setText(winCode);
        if (preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryEstAmount() != 0 ){
            preliminary_est_amt_et.setText("" + String.format("%.0f", preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryEstAmount()));
        }else {
            preliminary_est_amt_et.setText(" 0 ");
        }

        preliminary_est_amt_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {

                String s=preliminary_est_amt_et.getText().toString();
              //  double d = Math.round(Double.parseDouble(s) * 100.0) / 100.0;
               try {
                   preliminaryEstAmount= Double.parseDouble(s);
               }catch (Exception e){
                   Log.e(Utils.EXCEPTION,e.toString());
               }
            }
        });

        }else
            {
                preliminary_rl.setVisibility(View.GONE);
            }


        if (preliminaryDeatilsEntity.getPrefaceDetails().isPrefaceCompleted()&&
              getArguments()!=null&&!getArguments().getBoolean("isPreliminaryEdit")) {
            pre_preface_tl.setVisibility(View.VISIBLE);


            recommended_mode_of_exe_et.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceModeOfAllotment());
            rates_et.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceRates());
            referrence_et.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceReference());
            scope_of_work_et.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceScopeOfWork());
            time_period_et.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceTimePeriod());
            description_et.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceDescription());

        }



    }



    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.preliminary_est_doc_Download:
            if (preliminaryDeatilsEntity.getPreliminaryEstDetails().isIsPreliminaryEstimate()) {
                if (preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryDocument()!=null) {
                    Utils.downloadFile(getActivity(), preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryDocument(),
                            String.valueOf(preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryDocument()));
                }else {
                    Toast.makeText(context, getString(R.string.no_document_found), Toast.LENGTH_SHORT).show();
                }
            }

            break;

            case R.id.preliminary_est_doc_upload:
                showFileChooser();
                break;
                case R.id.submit_btn:
                    if (getArguments()!=null&&getArguments().getBoolean("isPreliminaryEdit"))
                    {
                        validateEntries();
                    }else
                        {
                            validatePrefaceEntries();
                        }
                break;
        }

    }

    private void showFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        //    intent.addCategory(Intent.CATEGORY_OPENABLE);

        try {
            startActivityForResult(intent, Utils.UPLOAD_FILE);
        } catch (android.content.ActivityNotFoundException ex) {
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
                    documentList.clear();
                    try {
                      path = DocumentPickerHelper.getPath(context,uri);
                     if (uri != null) {
                        if (documentList == null) {
                            documentList = new ArrayList<>();
                        }
                        File file=new File(path);
                         int file_size = Integer.parseInt(String.valueOf(file.length()/1024));
                         int file_sizeInMB =file_size/1024;
                         Log.w("base64", file_sizeInMB+" : " + file_size);

                         if (file_sizeInMB>25){
                             Toast.makeText(context, "Please Select file of below 25MB", Toast.LENGTH_SHORT).show();
                             return;
                         }
                        base64 =getStringFile(file);
                          Log.w("base64", ": " + base64);


                        QCInspectionDocumentEntity documentEntity = new QCInspectionDocumentEntity();
                        documentEntity.setName(path);
                        documentList.add(documentEntity);
                         fileName = path.substring(path.lastIndexOf("/") + 1);
                         extension = MimeTypeMap.getFileExtensionFromUrl(path);
                        Log.w("QCFrag", extension+"File Path: " + fileName);
                       // Log.w("QCFrag", "File Name: " + fileName);
                        TextView uploadedFileName = (TextView) LayoutInflater.from(context).inflate(R.layout.outbox_text_item, null);
                        uploadedFileName.setText(fileName + " ;  ");
                        uploadedFiles_fl.addView(uploadedFileName);
                    } else {
                        Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
                    }
                  } catch (Exception e)
                  {
                      Log.e(Utils.EXCEPTION,e.toString());
                      e.printStackTrace();
                  }
                    break;
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private void validateEntries() {

        if (base64 != null && !base64.isEmpty()) {
            preliminaryEstDetails.setPreliminaryDocument(base64);
            preliminaryEstDetails.setFileExtension(extension);
        }

        preliminaryEstDetails.setPreliminaryEstAmount(Double.parseDouble(preliminary_est_amt_et.getText().toString()));
        preliminaryEstDetails.setWinCode(winCode);

        showConfirmationDialog();
    }
    private boolean validatePrefaceEntries() {

       if (referrence_et.getText().toString().isEmpty()) {
           submit_btn.setEnabled(true);
           Toast.makeText(context, getString(R.string.enter_reference), Toast.LENGTH_SHORT).show();
           return false;
       }
       if (rates_et.getText().toString().isEmpty()) {
           submit_btn.setEnabled(true);
           Toast.makeText(context, getString(R.string.enter_rates), Toast.LENGTH_SHORT).show();
           return false;
       }
       if (scope_of_work_et.getText().toString().isEmpty()) {
           submit_btn.setEnabled(true);
           Toast.makeText(context, getString(R.string.enter_Scope_of_Work), Toast.LENGTH_SHORT).show();
           return false;
       }

       if (description_et.getText().toString().isEmpty()) {
           submit_btn.setEnabled(true);
           Toast.makeText(context, getString(R.string.enter_description), Toast.LENGTH_SHORT).show();
           return false;
       }
       if (recommended_mode_of_exe_et.getText().toString().isEmpty()) {
            submit_btn.setEnabled(true);
            Toast.makeText(context, getString(R.string.enter_rates), Toast.LENGTH_SHORT).show();
            return false;
        }

       prefaceDetails.setPrefaceReference(referrence_et.getText().toString());
       prefaceDetails.setPrefaceRates(rates_et.getText().toString());
       prefaceDetails.setPrefaceScopeOfWork(scope_of_work_et.getText().toString());
       prefaceDetails.setPrefaceDescription(description_et.getText().toString());
       prefaceDetails.setWinCode(winCode);
           prefaceDetails.setPrefaceModeOfAllotment(recommended_mode_of_exe_et.getText().toString());
           prefaceDetails.setPrefaceTimePeriod(time_period_et.getText().toString());




        showConfirmationDialog();
       return true;
    }
    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);
           FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                UpdatePreliminaryOrPrefacedeatilsFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            Log.w("QCInspFrag", "Entity : " + preliminaryDeatilsEntity.toString());
            if (getArguments()!=null&&getArguments().getBoolean("isPreliminaryEdit"))
            {
                updatePreliminaryDeatils();

            }else
            {
            updatePrefaceDetails();
            }
        } else {
            submit_btn.setEnabled(true);
        }
    }

    private void updatePreliminaryDeatils() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,  new Gson().toJson(preliminaryEstDetails));
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
             APIService apiService = ApiUtils.getAPIService();
            apiService.updatePreliminaryDetails(mobileRequestEntity).enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {

                    progressDialog.dismiss();
                    if (response.isSuccessful())
                    {


                        Toast.makeText(context, "Updated Successfully", Toast.LENGTH_SHORT).show();
                        getFragmentManager().popBackStackImmediate();
                    }

                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                      Log.w("Http", "" + t.toString());
                    submit_btn.setEnabled(true);
                    progressDialog.dismiss();
                }
            });

        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
            submit_btn.setEnabled(true);
        }
    }
    private void updatePrefaceDetails() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,  new Gson().toJson(prefaceDetails));
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
             APIService apiService = ApiUtils.getAPIService();
            apiService.updatePrefacedetails(mobileRequestEntity).enqueue(new Callback<Void>() {
                @Override
                public void onResponse(Call<Void> call, Response<Void> response) {

                    progressDialog.dismiss();
                    if (response.isSuccessful())
                    {


                        Toast.makeText(context, "Updated Successfully", Toast.LENGTH_SHORT).show();
                        getFragmentManager().popBackStackImmediate();
                    }

                }

                @Override
                public void onFailure(Call<Void> call, Throwable t) {
                      Log.w("Http", "" + t.toString());
                    submit_btn.setEnabled(true);
                    progressDialog.dismiss();
                }
            });

        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
            submit_btn.setEnabled(true);
        }
    }
    public String getStringFile(File f) {
        InputStream inputStream = null;
        String encodedFile= "", lastVal;
        try {
            inputStream = new FileInputStream(f.getAbsolutePath());

            byte[] buffer = new byte[10240];//specify the size to allow
            int bytesRead;
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            Base64OutputStream output64 = new Base64OutputStream(output, Base64.DEFAULT);

            while ((bytesRead = inputStream.read(buffer)) != -1) {
                output64.write(buffer, 0, bytesRead);
            }
            output64.close();
            encodedFile =  output.toString();
        }
        catch (FileNotFoundException e1 ) {
            e1.printStackTrace();
        }
        catch (IOException e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        lastVal = encodedFile;
        return lastVal;
    }




}

