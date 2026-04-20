package com.leadwinner.gpms_upsida.sync;

import android.accounts.Account;
import android.content.AbstractThreadedSyncAdapter;
import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SyncResult;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.AddedToWatchlistDAO;
import com.leadwinner.gpms_upsida.dao.AdhocBOQMeasurementDAONew;
import com.leadwinner.gpms_upsida.dao.AdhocDeviationDAONew;
import com.leadwinner.gpms_upsida.dao.AdhocMBookImagesDAONew;
import com.leadwinner.gpms_upsida.dao.AdhocMBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.AdhocMBookRecordingNew;
import com.leadwinner.gpms_upsida.dao.AdhocMeasurementDAONew;
import com.leadwinner.gpms_upsida.dao.AreaDAO;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.BOQMeasurementDAONew;
import com.leadwinner.gpms_upsida.dao.ContractorDAO;
import com.leadwinner.gpms_upsida.dao.FieldReport;
import com.leadwinner.gpms_upsida.dao.FiledReportRoomDataBase;
import com.leadwinner.gpms_upsida.dao.FunctionariesDAO;
import com.leadwinner.gpms_upsida.dao.IPWADAO;
import com.leadwinner.gpms_upsida.dao.InceptionDraftRoom;
import com.leadwinner.gpms_upsida.dao.MBookImagesDAONew;
import com.leadwinner.gpms_upsida.dao.MBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.MBookRecordingNew;
import com.leadwinner.gpms_upsida.dao.MainCategoryDaoRoom;
import com.leadwinner.gpms_upsida.dao.MeasurementDAONew;
import com.leadwinner.gpms_upsida.dao.MilestoneChecklistDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneInspection;
import com.leadwinner.gpms_upsida.dao.MilestoneInspectionChecklistDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneInspectionDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneInspectionImagesDAO;
import com.leadwinner.gpms_upsida.dao.PartialBOQMeasurementDAONew;
import com.leadwinner.gpms_upsida.dao.PartialDeviationDAONew;
import com.leadwinner.gpms_upsida.dao.PartialMBookImagesDAONew;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingNew;
import com.leadwinner.gpms_upsida.dao.PartialMeasurementDAONew;
import com.leadwinner.gpms_upsida.dao.QCInspection;
import com.leadwinner.gpms_upsida.dao.QCInspectionDAO;
import com.leadwinner.gpms_upsida.dao.SMS;
import com.leadwinner.gpms_upsida.dao.SMSDAO;
import com.leadwinner.gpms_upsida.dao.SMSDeliveryDAO;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.UnapprovedBOQ;
import com.leadwinner.gpms_upsida.dao.UnapprovedBOQDAO;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.WorkFunctonariesDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.dao.entity.Images;
import com.leadwinner.gpms_upsida.dao.entity.InceptionLocationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LocationImagesDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSEntity;
import com.leadwinner.gpms_upsida.dao.entity.WardDaoSync;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionLocationAssociation;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.DbBitmapUtility;
import com.leadwinner.gpms_upsida.utils.QcInspectionAPiCall;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 20/05/2016.
 */
class SyncAdapter extends AbstractThreadedSyncAdapter {

    private final Context context;

    public SyncAdapter(Context context) {
        super(context, true);
        this.context = context;
    }

    @Override
    public void onPerformSync(Account account, Bundle extras, String authority,
                              ContentProviderClient provider, SyncResult syncResult) {
        // Below code is for sending broadcast to the outbox before the sync for disabling the sync menu option.

        sendNewBOQ();
        sendMilestoneInspection();
        sendSMS();
        sendQCInspection();
        sendAdhocMBookRecording();
        sendMBookRecording();
        sendDraftRecording();
        sendInceptionData();
        sendInceptionDraftData();
        sendFieldReportData();

//        sendDraftsMBookRecording();

        if (Utils.isULBTransferred(context)) {
            clearDatabase();
            Intent logoutIntent = new Intent("LOGOUT");
            LocalBroadcastManager.getInstance(context).sendBroadcast(logoutIntent);
        } else if (Utils.isWorkTransferred(context)) {
            clearWorksRelatedData();
        }

    }

    private void sendDraftRecording() {
        List<MBookRecordingEntity> mbookRecordingList = PartialMBookRecordingDAONew.loadDraftMBRecording(context);

        if (mbookRecordingList.isEmpty()) {
            return;
        }
        for (final MBookRecordingEntity entity : mbookRecordingList) {
            APIService apiService = ApiUtils.getAPIService();
            final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));

            try {
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

                    String urls;
                    if (entity.getIsCheckMeasurement() == DBUtils.MBOOK_CHECK_MEASUREMENT) {
                        urls = "measurementbooks/drafts/checkmeasure";

                        /*
                         * if we are saving in drafts for first time @entity1.getMainMbReferenceNumber() will be null
                         * so we are sending mbreferenceNumber-Ex-REC/123/2. After getting response from server we are setting MbreferenceNumber to
                         * MainMBreferenceNumber--Ex-REC/123/2 and DraftMBreferenceNumber and MBreferenceNumber -Ex-DRAFT/REC/123/2(this will come from server)
                         * */
                        if (entity.getMainMbReferenceNumber() != null) {
                            mobileRequestEntity.setMbReferenceNumbers(entity.getMainMbReferenceNumber());
                        } else {
                            mobileRequestEntity.setMbReferenceNumbers(entity.getMbReferenceNumber());
                        }

                    } else {
                        urls = "measurementbooks/drafts";
                    }
                    outBoxRefreshStart();
                    apiService.sendOfflineDraftData(urls, mobileRequestEntity).enqueue(new Callback<JsonElement>() {
                        @Override
                        public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {

                            outBoxRefreshStop();
                            if (response.code() == Utils.CREATED) {
                                JsonObject mbObject = null;
                                if (response.body() != null) {
                                    mbObject = response.body().getAsJsonObject();
                                }
                                MBookRecordingEntity responseEntity = new Gson().fromJson(mbObject, new TypeToken<MBookRecordingEntity>() {
                                }.getType());
                                changeSyncStatus(DBUtils.PARTIAL_MBOOK, entity.getReferenceNumber());
                                PartialMBookRecordingDAONew.updateMBreferenceNumber(context, Objects.requireNonNull(responseEntity).getMbReferenceNumber(),
                                        responseEntity.getReferenceNumber());
                                try {
                                    if (((MainActivity) GPMSApplication.getAct()).getmBookRecordingEntity() != null) {
                                        ((MainActivity) GPMSApplication.getAct()).getmBookRecordingEntity().setMbReferenceNumber(responseEntity.getMbReferenceNumber());
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                if (entity.getIsCheckMeasurement() == DBUtils.MBOOK_CHECK_MEASUREMENT) {
                                    if (responseEntity.getMainMbReferenceNumber() != null) {
                                        MBookRecordingDAONew.updateDraftRefNumberForCheckM(context, responseEntity.getMainMbReferenceNumber(), responseEntity.getDraftMbReferenceNumber());
                                    } else {
                                        MBookRecordingDAONew.updateDraftRefNumberForCheckM(context, responseEntity.getMbReferenceNumber(), responseEntity.getDraftMbReferenceNumber());
                                    }
                                }
                                PartialMBookRecordingDAONew.updateMBookRecording(context, responseEntity, 0);
                            } else if (response.code() == Utils.ALREADY_SUBMITTED) {
                                if (entity.getIsCheckMeasurement() == DBUtils.MBOOK_CHECK_MEASUREMENT) {
                                    PartialMBookRecordingDAONew.deleteMBookRecordingFromDrafts(context, entity.getDraftMbReferenceNumber(), Utils.getLoginDetails(context).getEmployeeDesignationId());
                                    MBookRecordingDAONew.deletedFromDraft(context, entity.getDraftMbReferenceNumber());
                                } else {
                                    PartialMBookRecordingDAONew.deleteMBookRecording(context, entity.getReferenceNumber());
                                }

                            } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                                if (response.body() != null) {
                                    Utils.saveTransferredData(context, response.body().toString());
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
                                Utils.sessionExpired(context, msg);
                            } else {
                                Toast.makeText(context,
                                                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                        .show();
                            }
                        }

                        @Override
                        public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
                            outBoxRefreshStop();
                            Toast.makeText(context,
                                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                    .show();
                        }
                    });
                } else {
                    Toast.makeText(context,
                                    context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                            .show();

                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

        }
    }

    private void sendMBookRecording() {
        List<MBookRecordingEntity> mbookRecordingList = MBookRecordingDAONew.loadMBRecordingWithoutNewBOQ(context);

        if (mbookRecordingList.isEmpty()) {
            return;
        }
        int i = 0;
        for (final MBookRecordingEntity entity : mbookRecordingList) {
            APIService apiService = ApiUtils.getAPIService();
            final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));
            try {

                if (entity.getBoqStatus() == Utils.BOQ_UNAPPROVED) {
                    if (entity.getBoqMeasurementsList().get(i).getBoqItemNumber() != null) {
                        i++;
                        try {

                            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                                outBoxRefreshStart();
                                final int finalI = i;
                                apiService.saveUnApprovedBOQMBook(mobileRequestEntity).enqueue(new Callback<Void>() {
                                    @Override
                                    public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                                        outBoxRefreshStop();
                                        if (response.code() == Utils.CREATED) {
                                            changeSyncStatus(DBUtils.MBOOK, entity.getReferenceNumber());

                                            //if the boq is approved in cloud but not approved in mobile, then save it into boq table and remove from unapprovedBOQ table
                                            if (entity.getBoqMeasurementsList().get(finalI).getBoqItemNumber() != null && entity.getBoqMeasurementsList().get(finalI).getBoqItemNumber() != null) {
                                                BOQEntity boqEntity = UnapprovedBOQDAO.loadBOQ(entity.getBoqMeasurementsList().get(finalI).getBoqItemNumber(), context);
                                                boqEntity.setBoqItemNumber(entity.getBoqMeasurementsList().get(finalI).getBoqItemNumber());
                                                BOQDAO.saveApprovedBOQ(context, boqEntity);
                                                UnapprovedBOQDAO.deleteBOQ(entity.getBoqMeasurementsList().get(finalI).getBoqItemNumber(), context);
                                            }

                                        } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                                            if (response.body() != null) {
                                                Utils.saveTransferredData(context, response.body().toString());
                                            }
                                        } else if (response.code() == Utils.UNAUTHORISED) {
                                            String msg = "Session expired";
                                            try {
                                                assert response.errorBody() != null;
                                                msg = response.errorBody().string();
                                            } catch (Exception e) {
                                                Log.e(Utils.EXCEPTION, e.toString());
                                            }
                                            Utils.sessionExpired(context, msg);
                                        }
                                    }

                                    @Override
                                    public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                                        outBoxRefreshStop();
                                        Toast.makeText(context,
                                                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                                .show();
                                    }
                                });

                            } else {
                                Toast.makeText(context,
                                                context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                                        .show();

                            }
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                    }
                } else {
                    try {

                        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {


                            final MBookRecordingEntity entity1 = entity;
                            String urls = "";
                            //TODO add transit record urls if required
                            if (entity1.getIsCheckMeasurement() == DBUtils.MBOOK_CHECK_MEASUREMENT) {
                                urls = "measurementbooks/checkmeasure";
                            } else {
                                urls = "measurementbooks";
                            }

                            outBoxRefreshStart();
                            apiService.sendOfflineMBData(urls, mobileRequestEntity).enqueue(new Callback<Void>() {
                                @Override
                                public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                                    outBoxRefreshStop();
                                    try {

                                        if (response.code() == Utils.ALREADY_SUBMITTED) {
                                            try {
                                                MBookRecordingDAONew.deleteMBookRecordingSync(context.getContentResolver(), entity1.getReferenceNumber(), context);
                                                MBookRecordingDAONew.deleteMBookRecording(context);
                                                Toast.makeText(context, entity1.getMbReferenceNumber() + " Record already check measured from cloud", Toast.LENGTH_SHORT).show();
                                                PartialMBookRecordingDAONew.deleteMBookRecording(context, entity1.getReferenceNumber());
                                            } catch (Exception e) {
                                                Log.e(Utils.EXCEPTION, e.toString());
                                            }
                                        } else if (response.code() == Utils.CREATED) {
                                            changeSyncStatus(DBUtils.MBOOK, entity1.getReferenceNumber());
                                            Toast.makeText(context,
                                                            "Created Successfully", Toast.LENGTH_SHORT)
                                                    .show();
                                            PartialMBookRecordingDAONew.deleteMBookRecording(context, entity1.getReferenceNumber());

                                        } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                                            assert false;
                                            Utils.saveTransferredData(context, response.body().toString());
                                        } else if (response.code() == Utils.UNAUTHORISED) {
                                            String msg = "Session expired";
                                            try {
                                                assert response.errorBody() != null;
                                                msg = response.errorBody().string();
                                            } catch (Exception e) {
                                                Log.e(Utils.EXCEPTION, e.toString());
                                            }
                                            Utils.sessionExpired(context, msg);
                                        } else {
                                            Toast.makeText(context,
                                                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                                    .show();
                                        }
                                    } catch (Exception e) {
                                        Log.e(Utils.EXCEPTION, e.toString());
                                    }
                                }

                                @Override
                                public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                                    outBoxRefreshStop();
                                    Toast.makeText(context,
                                                    context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                            .show();
                                }
                            });
                        } else {
                            Toast.makeText(context,
                                            context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                                    .show();

                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                }

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }


        }
    }

    private void sendMilestoneInspection() {
        List<MilestoneInspectionEntity> inspectionList = MilestoneInspectionDAO.loadAllMilestoneInspections(context);
        if (inspectionList.isEmpty()) {
            return;
        }
        for (final MilestoneInspectionEntity entity : inspectionList) {
            try {
                APIService apiService = ApiUtils.getAPIService();
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));
                    outBoxRefreshStart();
                    apiService.sendOfflineData("inspections/workinitializationinspection",
                            mobileRequestEntity).enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                            outBoxRefreshStop();
                            MilestoneInspectionEntity entity1 = entity;
                            if (response.code() == Utils.CREATED) {
                                changeSyncStatus(DBUtils.MILESTONE_INSPECTION, entity1.getReferenceNumber());
                                LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                                //update milestone progress percentage
                                if (!(loginDetails.isAdmin() || loginDetails.isSuperAdmin())) {
                                    GPMSRoomDataBase.getDatabase(context).mileStoneDAORoom().updateStatus((float) entity1.getWorkProgressPercentage(),
                                            entity1.getStatusId().equals("5"), entity1.getMilestoneId());
                                }
                            } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                                assert response.body() != null;
                                Utils.saveTransferredData(context, response.body().toString());
                            } else if (response.code() == Utils.UNAUTHORISED) {
                                String msg = "Session expired";
                                try {
                                    if (response.errorBody() != null) {
                                        msg = response.errorBody().toString();
                                    }
                                } catch (Exception e) {
                                    Log.e(Utils.EXCEPTION, e.toString());
                                }
                                Utils.sessionExpired(context, msg);
                            } else {
                                Toast.makeText(context,
                                                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                        .show();
                            }
                        }

                        @Override
                        public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                            outBoxRefreshStop();
                        }
                    });
                } else {
                    Toast.makeText(context,
                                    context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                            .show();

                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

        }
    }

    private void sendSMS() {
        Cursor cursor = buildSyncQuery(DBUtils.SMS);
        Cursor smsCursor;
        List<SMSEntity> smsList = null;

        if (cursor == null || cursor.getCount() == 0) {
            return;
        }

        while (cursor.moveToNext()) {

//            smsCursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_SMS, null,
//                    SMS.MESSAGE_REFERENCE_NUMBER + "=?", new String[]{cursor.getString(cursor.getColumnIndex(SMSDelivery.MESSAGE_REFERENCE_NUMBER))}, null);
//
//            if (smsCursor == null || smsCursor.getCount() == 0) {
//                continue;
//            }

            List<SMSEntity> list = SMSDAO.loadSMS(context);
            if (list.size() == 0) {
                continue;
            }

            if (smsList == null) {
                smsList = list;
            } else {

                smsList.addAll(list);
            }
        }

        assert smsList != null;
        if (smsList.isEmpty()) {
            return;
        }

        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(smsList));

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            outBoxRefreshStart();

            final List<SMSEntity> finalSmsList = smsList;
            apiService.sendOfflineSMS(mobileRequestEntity).enqueue(new Callback<Void>() {
                @Override
                public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                    outBoxRefreshStop();
                    if (response.code() == Utils.OK) {
                        for (SMSEntity entity : finalSmsList) {
                            changeSyncStatus(DBUtils.SMS, entity.getMessageReferenceNumber());
                        }
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            if (response.errorBody() != null) {
                                msg = response.errorBody().toString();
                            }
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                        Utils.sessionExpired(context, msg);
                    }
                }

                @Override
                public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                    outBoxRefreshStop();
                    Toast.makeText(context,
                                    context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            });
        } else {
            Toast.makeText(context,
                            context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();

        }
    }

    private void sendQCInspection() {
        List<QCInspectionEntity> inspectionList = QCInspectionDAO.loadAllQCInspections(context);
        if (inspectionList.isEmpty()) {
            return;
        }
        for (QCInspectionEntity entity : inspectionList) {
            boolean response = false;
            outBoxRefreshStart();
            try {
                QcInspectionAPiCall qcInspectionFragment = new QcInspectionAPiCall(context);
                response = qcInspectionFragment.sendQCInspection(entity);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            outBoxRefreshStop();
            if (response) {
                changeSyncStatus(DBUtils.QC_INSPECTION, entity.getReferenceNumber());
            }
        }
    }

    private void sendNewBOQ() {
//        List<BOQEntity> boqList = UnapprovedBOQDAO.loadBOQs(buildSyncQuery(DBUtils.BOQ_CREATION));
        List<BOQEntity> boqList = UnapprovedBOQDAO.loadBOQs(context);
        if (boqList.isEmpty()) {
            return;
        }
        try {
            APIService apiService = ApiUtils.getAPIService();
            final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(boqList));
            mobileRequestEntity.setNewBoqAbbrevation(SPHelper.getSP(context, "newBoqAbbrevation"));

            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                outBoxRefreshStart();

                apiService.sendOfflineBOQ(mobileRequestEntity).enqueue(new Callback<List<BOQEntity>>() {
                    @Override
                    public void onResponse(@NonNull Call<List<BOQEntity>> call, @NonNull Response<List<BOQEntity>> response) {
                        outBoxRefreshStop();
                        if (response.code() == Utils.CREATED) {
                            List<BOQEntity> boqResponseEntityList = response.body();

                            if (boqResponseEntityList != null) {
                                UnapprovedBOQDAO.updateNewBOQ(boqResponseEntityList, context);
                                BOQDAO.saveOrUpdateNewBOQToApprovedList(context, boqResponseEntityList);
                                UnapprovedBOQDAO.deleteUnapprovedBOQS(boqResponseEntityList, context);
                            }
                        } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                            if (response.body() != null) {
                                Utils.saveTransferredData(context, response.body().toString());
                            }
                        } else if (response.code() == Utils.UNAUTHORISED) {
                            String msg = "Session expired";
                            try {
                                if (response.errorBody() != null) {
                                    msg = response.errorBody().toString();
                                }
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, msg);
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<List<BOQEntity>> call, @NonNull Throwable t) {
                        //   Log.w("Http", "" + t.toString());
                        outBoxRefreshStop();
                        Toast.makeText(context,
                                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                });
            } else {
                Toast.makeText(context,
                                context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();

            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }


    private void sendAdhocMBookRecording() {
        List<MBookRecordingEntity> mbookRecordingList = AdhocMBookRecordingDAONew.loadAllMBRecording(context);
        if (mbookRecordingList.isEmpty()) {
            return;
        }
        for (final MBookRecordingEntity entity : mbookRecordingList) {
            try {
                APIService apiService = ApiUtils.getAPIService();

                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));
                    outBoxRefreshStart();
                    apiService.saveEmergencyWork(mobileRequestEntity).enqueue(new Callback<Void>() {
                        @Override
                        public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                            outBoxRefreshStop();
                            if (response.code() == Utils.CREATED) {
                                changeSyncStatus(DBUtils.ADHOC_MBOOK, entity.getReferenceNumber());
                            } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                                //Utils.saveTransferredData(context, response.body().toString());
                                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                            } else if (response.code() == Utils.UNAUTHORISED) {
                                String msg = "Session expired";
                                try {
                                    if (response.errorBody() != null) {
                                        msg = response.errorBody().toString();
                                    }
                                } catch (Exception e) {
                                    Log.e(Utils.EXCEPTION, e.toString());
                                }
                                Utils.sessionExpired(context, msg);
                            } else {
                                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                            }
                        }

                        @Override
                        public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                            Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                            outBoxRefreshStop();
                        }
                    });
                } else {
                    Toast.makeText(context,
                                    context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                            .show();

                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
    }

    private void sendInceptionData() {
//        List<WorkInceptionEntity> workInceptionEntity = InceptionDAO.loadAllInceptionRecords(context.getContentResolver(), DBUtils.SYNC_OUTBOX, DBUtils.BOOLEAN_FALSE);
        List<WorkInceptionLocationAssociation> association = InceptionDraftRoom.getIncetpionList(context, DBUtils.SYNC_OUTBOX, DBUtils.BOOLEAN_FALSE);
        Log.d("association", "sendInceptionData: " + association.toString());
//        List<WorkInceptionLocationAssociation> associationList=InceptionDraftRoom.getInceptionList(context);
        List<WorkInceptionEntity> entity = new ArrayList<>();
        for (WorkInceptionLocationAssociation locationAssociation : association) {
            WorkInceptionEntity workInceptionEntity = locationAssociation.getWorkInceptionEntity();
            Log.d("workInceptionEntity", "sendInceptionData: " + workInceptionEntity.toString());
            if (locationAssociation.getInceptionLocationEntities().size() != 0) {
                List<InceptionLocationEntity> inceptionLocationEntities = new ArrayList<>();
                for (LocationImagesDetailsEntity locationImagesDetailsEntity : locationAssociation.getInceptionLocationEntities()) {
                    Log.d("workInceptionEntity", "sendInceptionData: " + locationAssociation.getInceptionLocationEntities().toString());
                    List<Images> images = new ArrayList<>(locationImagesDetailsEntity.getImages());
                    List<String> encodedList = new ArrayList<>();
                    if (images.size() != 0) {
                        for (int i = 0; i <= images.size() - 1; i++) {
                            File image = new File(images.get(i).getImageFileName());
                            BitmapFactory.Options bmOptions = new BitmapFactory.Options();
                            Bitmap bitmap = BitmapFactory.decodeFile(image.getAbsolutePath(), bmOptions);
                            bitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), true);
                            String encodedImage = Utils.convertToBase64(bitmap);
                            images.get(i).setImageFileName(encodedImage);
                            encodedList.add(encodedImage);
                        }
                        locationImagesDetailsEntity.getInceptionLocationEntity().setImageFileNames(encodedList);
                    }
                    inceptionLocationEntities.add(locationImagesDetailsEntity.getInceptionLocationEntity());
                    Log.d("inceptionLocation", "sendInceptionData: " + inceptionLocationEntities);
                }
                workInceptionEntity.setLocations(inceptionLocationEntities);
                Log.d("locationsGet", "sendInceptionData: " + workInceptionEntity.getLocations().toString());
                entity.add(workInceptionEntity);
            }
        }
        Log.d("entityData", "sendInceptionData: " + entity);
        if (entity.isEmpty()) {
            return;
        }
        for (final WorkInceptionEntity inceptionEntity : entity) {
            try {

                APIService apiService = ApiUtils.getAPIService();
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(inceptionEntity));
                    Log.d("responsecode", "mobileRequestEntity json : " + mobileRequestEntity);

                    Log.e("INSERTInceptionJSON", String.valueOf(mobileRequestEntity));

                    mobileRequestEntity.setWinCodeAbbrevation(SPHelper.getSP(context, "+"));
                    outBoxRefreshStart();
                    apiService.createInception(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
                        @Override
                        public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {
                            outBoxRefreshStop();
                            if (response.code() == Utils.CREATED) {
                                Log.d("responsecode", "onResponse: " + response.code());
//                                InceptionDAO.updateInception(context.getContentResolver(), inceptionEntity.getReferenceNumber(), inceptionEntity);
                                InceptionDraftRoom.updateInceptionActive(context, DBUtils.SYNC_SENT_ITEMS, inceptionEntity.getReferenceNumber());
                                try {
                                    IPWADAO.deleteIPWARecord(context, inceptionEntity.getWinCode());
                                } catch (Exception e) {
                                    Log.e(Utils.EXCEPTION, e.toString());
                                }
                                Toast.makeText(context, context.getString(R.string.toast_inception_success), Toast.LENGTH_SHORT).show();
                            } else if (response.code() == Utils.UNAUTHORISED) {
                                String msg = "Session expired";
                                try {
                                    if (response.errorBody() != null) {
                                        msg = response.errorBody().toString();
                                    }
                                } catch (Exception e) {
                                    Log.e(Utils.EXCEPTION, e.toString());
                                }
                                Utils.sessionExpired(context, msg);
                            } else {
                                Toast.makeText(context, context.getString(R.string.toast_inception_failure), Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
                            Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    Toast.makeText(context,
                                    context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                            .show();

                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
    }

    private void sendInceptionDraftData() {
        List<WorkInceptionLocationAssociation> workInceptionEntity = InceptionDraftRoom.getDraftInceptionList(context);
        if (workInceptionEntity.isEmpty()) {
            return;
        }
        for (final WorkInceptionLocationAssociation entity : workInceptionEntity) {
            if (entity.getWorkInceptionEntity().isSubmitStatus()) {
                entity.getWorkInceptionEntity().setInceptionInDraft(false);
            }
            if (entity.getWorkInceptionEntity().isFromInceptionPage()) {
                saveInception(entity);
            } else if (!entity.getWorkInceptionEntity().isFromInceptionPage() && entity.getWorkInceptionEntity().isInceptionInDraft()
                    && entity.getWorkInceptionEntity().isEdited()) {
                updateInceptionDraftData(entity);
            } else if (!entity.getWorkInceptionEntity().isInceptionInDraft()) {
                saveInception(entity);
            }
        }
    }

    private void saveInception(final WorkInceptionLocationAssociation association) {
        WorkInceptionEntity entity = association.getWorkInceptionEntity();
        if (association.getInceptionLocationEntities().size() != 0) {
            List<InceptionLocationEntity> inceptionLocationEntities = new ArrayList<>();
            for (LocationImagesDetailsEntity locationImagesDetailsEntity : association.getInceptionLocationEntities()) {
                List<Images> images = new ArrayList<>(locationImagesDetailsEntity.getImages());
                List<String> encodedList = new ArrayList<>();
                if (images.size() != 0) {
                    for (int i = 0; i <= images.size() - 1; i++) {
                        Bitmap bitmap = DbBitmapUtility.loadImageFromStorage(context, images.get(i).getImageFileNameInStorage());
                        String encodedImage = Utils.convertToBase64(bitmap);
                        images.get(i).setImageFileName(encodedImage);
                        encodedList.add(encodedImage);
                    }
                    locationImagesDetailsEntity.getInceptionLocationEntity().setReferenceNumber(association.getWorkInceptionEntity().getWinCode());
                    locationImagesDetailsEntity.getInceptionLocationEntity().setImageFileNames(encodedList);
                    locationImagesDetailsEntity.getInceptionLocationEntity().setImages(images);
                }
                inceptionLocationEntities.add(locationImagesDetailsEntity.getInceptionLocationEntity());
            }
            entity.setLocations(inceptionLocationEntities);
        }
        try {
            APIService apiService = ApiUtils.getAPIService();
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));
                Log.d("responsecode", "mobileRequestEntity json : " + mobileRequestEntity);
                mobileRequestEntity.setWinCodeAbbrevation(SPHelper.getSP(context, "winCodeAbbrevation"));
                outBoxRefreshStart();
                apiService.createInception(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
                    @Override
                    public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {
                        outBoxRefreshStop();
                        if (response.code() == Utils.CREATED) {
                            Log.d("responsecode", "onResponseDraft Save : " + response.code());
                            if (!entity.isInceptionInDraft() && entity.getNextApproverEmployeeId()
                                    != null && !entity.getNextApproverEmployeeId().isEmpty()) {
//                                InceptionDraftsDAO.deleteSingleInception(context.getContentResolver(), entity);
                                InceptionDraftRoom.deleteSingleInception(context, entity);
                            } else {
                                if (response.body() != null) {
                                    entity.setWinCode(response.body().getAsJsonObject().get("winCode").getAsString());
                                }
//                                InceptionDraftsDAO.updateInception(context.getContentResolver(), entity.getReferenceNumber(), entity);
                                if (!entity.isFromInceptionPage()) {
                                    InceptionDraftRoom.deleteSingleInception(context, entity);
                                }
                                InceptionDraftRoom.updateInception(context, entity.getReferenceNumber(), entity);
                            }
                            Toast.makeText(context, context.getString(R.string.toast_inception_success), Toast.LENGTH_SHORT).show();
                        } else if (response.code() == Utils.UNAUTHORISED) {
                            String msg = "Session expired";
                            try {
                                if (response.errorBody() != null) {
                                    msg = response.errorBody().toString();
                                }
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, msg);
                        } else {
                            Toast.makeText(context, context.getString(R.string.toast_inception_failure), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
                        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                Toast.makeText(context,
                                context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();

            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

    }

    private void updateInceptionDraftData(final WorkInceptionLocationAssociation workInceptionLocationAssociation) {
        WorkInceptionEntity entity = workInceptionLocationAssociation.getWorkInceptionEntity();
        if (workInceptionLocationAssociation.getInceptionLocationEntities().size() != 0) {
            List<InceptionLocationEntity> inceptionLocationEntities = new ArrayList<>();
            for (LocationImagesDetailsEntity locationImagesDetailsEntity : workInceptionLocationAssociation.getInceptionLocationEntities()) {
                List<Images> images = new ArrayList<>(locationImagesDetailsEntity.getImages());
                List<String> encodedList = new ArrayList<>();
                if (images.size() != 0) {
                    for (int i = 0; i <= images.size() - 1; i++) {
                        Bitmap bitmap = DbBitmapUtility.loadImageFromStorage(context, images.get(i).getImageFileNameInStorage());
                        String encodedImage = Utils.convertToBase64(bitmap);
                        images.get(i).setImageFileName(encodedImage);
                    }
                    locationImagesDetailsEntity.getInceptionLocationEntity().setImageFileNames(encodedList);
                    locationImagesDetailsEntity.getInceptionLocationEntity().setImages(images);
                }
                inceptionLocationEntities.add(locationImagesDetailsEntity.getInceptionLocationEntity());
            }
            entity.setLocations(inceptionLocationEntities);
        }
        try {
            APIService apiService = ApiUtils.getAPIService();
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));
                mobileRequestEntity.setWinCodeAbbrevation(SPHelper.getSP(context, "winCodeAbbrevation"));
                outBoxRefreshStart();
                apiService.updateInceptionDraft(mobileRequestEntity).enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                        outBoxRefreshStop();
                        if (response.code() == Utils.OK) {
                            Log.d("responsecode", "onResponseDraftData : " + response.code());
                            if (!entity.isInceptionInDraft()) {
                                InceptionDraftRoom.deleteSingleInception(context, entity);
                            }
                            InceptionDraftRoom.updateEditStatus(context, entity.getReferenceNumber(), entity);
                            Toast.makeText(context, context.getString(R.string.toast_inception_success), Toast.LENGTH_SHORT).show();
                        } else if (response.code() == Utils.UNAUTHORISED) {
                            String msg = "Session expired";
                            try {
                                if (response.errorBody() != null) {
                                    msg = response.errorBody().toString();
                                }
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, msg);
                        } else {
                            Toast.makeText(context, context.getString(R.string.toast_inception_failure), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                Toast.makeText(context,
                                context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();

            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.N)
    private void sendFieldReportData() {

       /* List<DPRStatusListEntity> dprFormEntity = FieldReportDAO.loadFieldReports(buildSyncQuery(DBUtils.FIELD_REPORT), context.getContentResolver());
        if (dprFormEntity.isEmpty()) {
            return;
        }*/
        List<DPRStatusListEntity> dprFormEntity = FiledReportRoomDataBase.getDPRData(context, DBUtils.SYNC_OUTBOX);
        if (dprFormEntity.isEmpty()) {
            return;
        }
        Log.w("FRSave", "sendFieldReportData: " + dprFormEntity + dprFormEntity.size());
        for (final DPRStatusListEntity entity : dprFormEntity) {
            try {
                APIService apiService = ApiUtils.getAPIService();
                MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));
                mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context, "dprLabel"));
                apiService.sendDPRList(mobileRequestEntity).enqueue(new Callback<Void>() {
                    @Override
                    public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                        if (response.code() == Utils.CREATED) {
                            //  FieldReportDAO.viewTableDate(context.getContentResolver());
                            FiledReportRoomDataBase.updateStatus(context, DBUtils.SYNC_SENT_ITEMS, entity.getDprReferenceNumber());
//                            changeSyncStatus(DBUtils.FIELD_REPORT, entity.getDprReferenceNumber());
                            //  FieldReportDAO.viewTableDate(context.getContentResolver());
                            Toast.makeText(context, context.getString(R.string.successfully_submit), Toast.LENGTH_SHORT).show();
                        } else if (response.code() == Utils.UNAUTHORISED) {
                            String msg = "Session expired";
                            try {
                                if (response.errorBody() != null) {
                                    msg = response.errorBody().toString();
                                }
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, msg);
                        } else {
                            Toast.makeText(context, context.getString(R.string.dpr_update_fail), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                        t.printStackTrace();
                        Toast.makeText(context,
                                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                });

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
    }


    private void outBoxRefreshStart() {
        Intent outBoxInitialIntent = new Intent();
        outBoxInitialIntent.setAction("OUTBOX_REFRESH");
        outBoxInitialIntent.putExtra("type", "start");
        if (context != null) {
            context.sendBroadcast(outBoxInitialIntent);
        }

    }

    private void outBoxRefreshStop() {

// Below code is for sending broadcast to the outbox before the sync for disabling the sync menu option.
        Intent outBoxIntent = new Intent();
        outBoxIntent.setAction("OUTBOX_REFRESH");
        outBoxIntent.putExtra("type", "end");
        if (context != null) {
            context.sendBroadcast(outBoxIntent);
        }
    }

    private Cursor buildSyncQuery(int operation) {
        Cursor cursor = null;
        switch (operation) {
            case DBUtils.MBOOK:
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
                        null, MBookRecordingNew.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_OUTBOX}, null);
                break;

            case DBUtils.MILESTONE_INSPECTION:
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_MILESTONE_INSPECTION,
                        null, MilestoneInspection.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_OUTBOX},
                        MilestoneInspection.CREATED_AT + " ASC");
                break;

            case DBUtils.SMS:
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_SMS,
                        new String[]{"DISTINCT " + SMS.MESSAGE_REFERENCE_NUMBER}, SMS.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_OUTBOX},
                        null);
                break;

            case DBUtils.QC_INSPECTION:
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_QC_INSPECTION,
                        null, QCInspection.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_OUTBOX}, null);
                break;

            case DBUtils.BOQ_CREATION:
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_UNAPPROVED_BOQ,
                        null, UnapprovedBOQ.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_OUTBOX}, null);
                break;

            case DBUtils.PARTIAL_MBOOK:
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW,
                        null, PartialMBookRecordingNew.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_SENT_DRAFT_PENDING}, null);
                break;

            case DBUtils.ADHOC_MBOOK:
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_ADHOC_MBOOK_RECORDING_NEW,
                        null, AdhocMBookRecordingNew.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_OUTBOX}, null);
                break;
            case DBUtils.FIELD_REPORT:
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_FR,
                        null, FieldReport.SYNC_STATUS + "=?", new String[]{"" + DBUtils.SYNC_OUTBOX}, null);
                break;


        }
        return cursor;
    }

    private void changeSyncStatus(int operation, String referenceNumber) {
        ContentValues values = new ContentValues();
        GPMSRoomDataBase gpmsRoomDataBase = GPMSRoomDataBase.getDatabase(context);
        switch (operation) {
            case DBUtils.MBOOK:
                gpmsRoomDataBase.mBookRecordingRoomDAONew().updateSyncStatus(referenceNumber, DBUtils.SYNC_SENT_ITEMS);
                break;
            case DBUtils.MILESTONE_INSPECTION:
                gpmsRoomDataBase.milestoneInspectionDAORoom().updateSyncStatus(referenceNumber, DBUtils.SYNC_SENT_ITEMS);
                break;

            case DBUtils.SMS:
                gpmsRoomDataBase.smsdaoRoom().updateSyncStatus(referenceNumber, DBUtils.SYNC_SENT_ITEMS);
                break;

            case DBUtils.QC_INSPECTION:
                gpmsRoomDataBase.qcInspectionDAORoom().updateSyncStatus(referenceNumber, DBUtils.SYNC_SENT_ITEMS);
                break;

            case DBUtils.PARTIAL_MBOOK:
                try {
                    gpmsRoomDataBase.partialMBookRecordingDAONewRoom().updateSyncStatus(referenceNumber, DBUtils.SYNC_SENT_DRAFT_SENT, DBUtils.BOOLEAN_FALSE);
                } catch (SQLiteConstraintException e) {
                    e.printStackTrace();
                }

                break;

            case DBUtils.ADHOC_MBOOK:
                gpmsRoomDataBase.adhocMBookRecordingDAONewRoom().updateSyncStatus(referenceNumber, DBUtils.SYNC_SENT_ITEMS);
                break;
           /* case DBUtils.FIELD_REPORT:
                values.put(FieldReport.SYNC_STATUS, DBUtils.SYNC_SENT_ITEMS);
                context.getContentResolver().update(OperationsProvider.CONTENT_URI_FR, values,
                        FieldReport.FR_REFERENCE_NUMBER + "=?", new String[]{referenceNumber});*/
            //  break;
        }
    }

    /**
     * This method will clear the data in the database
     */
    private void clearDatabase() {
        List<MBookRecordingEntity> mbookRecordingList = MBookRecordingDAONew.loadAllMBRecording(context);

        if (!mbookRecordingList.isEmpty()) {
            return;
        }

        List<MBookRecordingEntity> adhocMbookRecordingList = AdhocMBookRecordingDAONew.loadAllMBRecording(context);
        if (!adhocMbookRecordingList.isEmpty()) {
            return;
        }


        List<MilestoneInspectionEntity> inspectionList = MilestoneInspectionDAO.loadAllMilestoneInspections(context);
        if (!inspectionList.isEmpty()) {
            return;
        }

        Cursor cursor = buildSyncQuery(DBUtils.SMS);
        if (cursor != null && cursor.getCount() != 0) {
            return;
        }

        AdhocBOQMeasurementDAONew.deleteBoqMeasurement(context);
        AdhocMBookRecordingDAONew.deleteMbookRecordings(context);
        AdhocMBookImagesDAONew.deleteMbookImages(context);
        AdhocMeasurementDAONew.deleteMeasurements(context);
        AdhocDeviationDAONew.deleteDeviations(context);
        BOQDAO.deleteBoqs(context);
        BOQMeasurementDAONew.deleteBoqMeasurement(context);
        ContractorDAO.deleteContractors(context);
        FunctionariesDAO.deleteFunctionaries(context);
        MBookImagesDAONew.deleteMBookImages(context);
        MBookRecordingDAONew.deleteMbookRecordings(context);
        MeasurementDAONew.deleteMeasurements(context);
        MilestoneChecklistDAO.deleteMilestonesCheckList(context);
        MilestoneDAO.deleteMilestones(context);
        MilestoneInspectionChecklistDAO.deleteMilestoneInspectionCheckList(context);
        MilestoneInspectionDAO.deleteMilestoneInspections(context);
        MilestoneInspectionImagesDAO.deleteMilestoneInspectionImages(context);
        PartialBOQMeasurementDAONew.deletePartialBOQMeasurements(context);
        PartialDeviationDAONew.deletePartialDeviations(context);
        PartialMBookImagesDAONew.deletePartialMbookImages(context);
        PartialMBookRecordingDAONew.deletePartialMbookRecordings(context);
        PartialMeasurementDAONew.deletePartialMeasurements(context);
        SMSDAO.deleteSMS(context);
        SMSDeliveryDAO.deleteSMSDelivery(context);
        ULBDAO.deleteULB(context);
        WorkFunctonariesDAO.deleteWorkFunctionaries(context);
        WorkDAO.deleteWorks(context);
//        MainCategoryDAO.deleteMainCategories(context.getContentResolver());
        MainCategoryDaoRoom.delete(context);
//        WardDAO.deleteWards(context.getContentResolver());
        WardDaoSync.deleteAll(context);
        AreaDAO.deleteWorkAreas(context);

        AddedToWatchlistDAO.deleteAddedToWatchlist(context);
    }

    /**
     * This method will clear the data related to transit works
     */
    private void clearWorksRelatedData() {
        String[] transferredWorks = Utils.getTransferredWorks(context);

        for (int i = 0; i < transferredWorks.length; i++) {
            WorkDAO.deleteWork(context, transferredWorks[i]);
        }

    }

}
