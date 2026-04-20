package com.leadwinner.gpms_upsida.utils;

import android.app.ProgressDialog;
import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class QcInspectionAPiCall {
    private final Context context;
    boolean status = false;
    private ProgressDialog dialog;

    public QcInspectionAPiCall(Context context) {
        this.context = context;
    }

    public boolean sendQCInspection(QCInspectionEntity inspectionList) {

        List<String> inspectionImages = new ArrayList<>();
        List<Map<String, Object>> inspectionDocuments = new ArrayList<>();
        if (inspectionList == null) {
            return status;
        } else {
            try {

                if (inspectionList.getInspectionImagesEntities() != null) {
                    for (ImageEntity imageEntity : inspectionList.getInspectionImagesEntities()) {
                        if (imageEntity != null) {

                            inspectionImages.add(imageEntity.getImage());
                        }
                    }
                }


                if (inspectionList.getInspectionDocuments() != null) {
                    for (QCInspectionDocumentEntity qcInspectionDocumentEntity : inspectionList.getInspectionDocuments()) {
                        if (qcInspectionDocumentEntity != null) {
                            Map<String, Object> map = new HashMap<>();
                            map.put("name", qcInspectionDocumentEntity.getName());
                            map.put("fileExtension", qcInspectionDocumentEntity.getFileExtension());
                            inspectionDocuments.add(map);
                        }
                    }
                }


                APIService apiService = ApiUtils.getAPIService();
                MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, null);
                mobileRequestEntity.setInspectionString(new Gson().toJson(inspectionList));
                mobileRequestEntity.setInspectionImages(inspectionImages);
                mobileRequestEntity.setInspectionDocuments(inspectionDocuments);
                mobileRequestEntity.setContractorSignature(inspectionList.getContractorSignature());
                mobileRequestEntity.setInspectorSignature(inspectionList.getInspectorSignature());
                dialog = ProgressDialog.show(context, "", "please wait....");
                apiService. sendQcinception(mobileRequestEntity).enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                        dialog.dismiss();
                        if (response.code() == Utils.CREATED) {
                            status = true;
                            Toast.makeText(context, context.getString(R.string.qc_inspection_submit), Toast.LENGTH_SHORT).show();
                            ((FragmentActivity) context).getSupportFragmentManager().popBackStackImmediate();
                        } else if (response.code() == Utils.UNAUTHORISED) {
                            String msg = "Session expired";
                            try {
                                if (response.errorBody() != null) {
                                    msg = response.errorBody().toString();
                                }
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, "" + msg);
                        } else {
                            Toast.makeText(context, context.getString(R.string.qc_inspection_fail), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                        t.printStackTrace();
                        dialog.dismiss();
                        Toast.makeText(context,context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                    }
                });
                return status;

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
                return status;
            }
        }
    }
}
