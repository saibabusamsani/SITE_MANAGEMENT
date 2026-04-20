package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.LoginActivity;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.TermsAndConditions;
import com.leadwinner.gpms_upsida.ULBAndDesignationListActivity;
import com.leadwinner.gpms_upsida.dao.AddedToWatchlistDAO;
import com.leadwinner.gpms_upsida.dao.ArchivedWorksRemovableDAO;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.ContractorDAO;
import com.leadwinner.gpms_upsida.dao.DelayReasonDAO;
import com.leadwinner.gpms_upsida.dao.FiledReportRoomDataBase;
import com.leadwinner.gpms_upsida.dao.FunctionariesDAO;
import com.leadwinner.gpms_upsida.dao.IPWADAO;
import com.leadwinner.gpms_upsida.dao.InceptionDraftRoom;
import com.leadwinner.gpms_upsida.dao.MBookHierarchyDAO;
import com.leadwinner.gpms_upsida.dao.MBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.MainCategoryDaoRoom;
import com.leadwinner.gpms_upsida.dao.MilestoneDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneReadStatusDAO;
import com.leadwinner.gpms_upsida.dao.ModeOfAllotmentDAO;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.QCChecklistDAO;
import com.leadwinner.gpms_upsida.dao.RequisitionDAO;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.UnapprovedBOQ;
import com.leadwinner.gpms_upsida.dao.UnapprovedBOQDAO;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.Work;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.WorkFunctonariesDAO;
import com.leadwinner.gpms_upsida.dao.WorkStageDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.data.Outbox;
import com.leadwinner.gpms_upsida.dao.entity.AdhocBOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.AdhocMBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.BoqMeasurementRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.ClientDAO;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookRecordingRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneInspectionRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocBOQMeasurementRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialAdhocMBookRecordingRoomEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialBOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.PartialMBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;
import com.leadwinner.gpms_upsida.dao.entity.SetupSyncRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.SetupSyncResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnapprovedRoomBOQ;
import com.leadwinner.gpms_upsida.dao.entity.WardDaoSync;
import com.leadwinner.gpms_upsida.models.GCMPreferencesUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by office999 on 16/05/2016.
 */
public class DBUtils {
    public static final int MBOOK = 151;
    public static final int ADHOC_MBOOK = 152;
    public static final int IPWA_LIST = 152;
    public static final int MILESTONE_INSPECTION = 153;
    public static final int PARTIAL_MBOOK = 154;
    public static final int PARTIAL_ADHOC_MBOOK = 155;
    public static final int QC_INSPECTION = 156;
    public static final int BOQ_CREATION = 157;
    public static final int INCEPTION = 158;
    public static final int FIELD_REPORT = 159;
    public static final int MBOOK_RECORDING = 0;
    public static final int MBOOK_CHECK_MEASUREMENT = 1;
    public static final int INBOX_UNREAD = 0;
    public static final int INBOX_READ = 1;
    public static final int BOOLEAN_TRUE = 1;
    public static final int BOOLEAN_FALSE = 0;
    public static final int SYNC_PENDING = 0;
    public static final int SYNC_OUTBOX = 1;
    public static final int SYNC_SENT_ITEMS = 2;
    public static final int SYNC_DELETED = 3;
    public static final int SYNC_SENT_DRAFT_PENDING = 5;
    public static final int SYNC_SENT_DRAFT_SENT = 6;
    public static final int SYNC_SENT_DELETE_FOR_SUBMISSION = 7;
    public static final String ADD_TO_WATCHLIST = "ADD";
    public static final String REMOVE_FROM_WATCHLIST = "REMOVE";
    public static final int INSPECTION_PROGRESS_IMAGE = 1;
    public static final int INSPECTION_ITEMS_IMAGE = 2;
    public static final int INSPECTION_DEFECTS_IMAGE = 3;
    public static final int WORK_STATUS_STARTED = 5;
    public static final int WORK_STATUS_NOT_STARTED = 4;
    public static final int IS_MEASURED = 1;
    public static final int SMS = 100;
    public static final int MESSAGE_ISACTIVE = 11;
    public static final int MESSAGE_ISBILLGENERATED = 22;
    public static final int MESSAGE_ISACTIVEUSER = 33;
    private final Context context;
    SetupSyncResponseEntity responseEntity;
    SetupSyncRequestEntity requestEntity;
    boolean syncStatus;

    public DBUtils(Context context) {
        this.context = context;
    }

    public static boolean getBooleanField(Cursor cursor, String columnName) {
        int information = cursor.getInt(cursor.getColumnIndex(columnName));
        return information == BOOLEAN_TRUE;
    }

    public static boolean getBooleanFieldDraft(Cursor cursor, String columnName) {
        int information = cursor.getInt(cursor.getColumnIndex(columnName));
        return information == SYNC_SENT_DRAFT_SENT;
    }

    public static String getContractorName(Context context, String workId) {
        String contractorName = null;
        String contractorCode = GPMSRoomDataBase.getDatabase(context).workDAO().getContractorCode(workId);
        if (contractorCode != null) {
            contractorName = ContractorDAO.loadContractorName(context, contractorCode);
        }
        return contractorName;
    }

    public static void logout(Context context) {

        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.cancelAll();

        SharedPreferences.Editor outState = context
                .getSharedPreferences(
                        context.getString(R.string.login_preferences),
                        Context.MODE_PRIVATE).edit();
        outState.clear();
        outState.apply();
        context.deleteFile(
                context.getString(R.string.login_preferences));
        SharedPreferences.Editor transferredState = context
                .getSharedPreferences(
                        context.getString(R.string.transfer_preferences),
                        Context.MODE_PRIVATE).edit();
        transferredState.clear();
        transferredState.apply();
        context.deleteFile(
                context.getString(R.string.transfer_preferences));
        deleteDB(context, true);
        SPHelper.clearSP(context);
        try {
            //Intent intent = new Intent((MainActivity) context, LoginActivity.class);
            //context.startActivity(intent);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                ((MainActivity) context).finishAffinity();
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
            System.exit(0);
        }

    }

    public static String getDBPlaceholders(int len) {
        StringBuilder sb = new StringBuilder(len * 2 - 1);
        sb.append("?");
        for (int i = 1; i < len; i++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    private static void deleteDB(Context context, boolean isULBListDelete) {
        GPMSRoomDataBase gpmsRoomDataBase = GPMSRoomDataBase.getDatabase(context);
        if (isULBListDelete) {
            //from logout button data will delede in background
            gpmsRoomDataBase.ulbdaoRoom().deleteAll();
        } else {
            //if exception came while syncing
            gpmsRoomDataBase.workDAO().deleteAllWorks();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_WORK_ORDER, null, null);
            gpmsRoomDataBase.functionariesDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_FUNCTIONARIES, null, null);
            gpmsRoomDataBase.contractorRoomDAO().deleteAllContractors();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_CONTRACTOR, null, null);
            gpmsRoomDataBase.boqRoomDao().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_BOQ, null, null);
            gpmsRoomDataBase.mileStoneDAORoom().deleteAllMilestones();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MILESTONES, null, null);
//            gpmsRoomDataBase.mileStoneDAORoom().deleteAllMilestones();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_CHECKLIST, null, null);
            gpmsRoomDataBase.milestoneChecklistDaoRoom().deleteAllMilestoneChecklists();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MILESTONE_CHECKLIST, null, null);
            gpmsRoomDataBase.mainCategoryDAO().deleteAll();
            gpmsRoomDataBase.wardDAO().delete();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_WARD, null, null);
            GPMSRoomDataBase.getDatabase(context).qcChecklistDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_QC_CHECKLIST, null, null);
            MBookRecordingDAONew.deleteMBookRecording(context);
            gpmsRoomDataBase.unapprovedBOQRoomDAO().deleteBasedOnSyncStatus(DBUtils.SYNC_OUTBOX);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_UNAPPROVED_BOQ,
//                    UnapprovedBOQ.SYNC_STATUS + "!=?", new String[]{"" + DBUtils.SYNC_OUTBOX});
            gpmsRoomDataBase.workFunctionariesDao().deleteAllWorkFunctionaries();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_WORK_FUNCTONORIES, null, null);
            gpmsRoomDataBase.milestoneReadStatusDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MILESTONES_READ_STATUS, null, null);
            gpmsRoomDataBase.addedToWatchlistRoomDao().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_ADDED_WATCHLIST, null, null);
            gpmsRoomDataBase.mBookHierarchyDAO().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MBOOK_HIERARCHY, null, null);
            gpmsRoomDataBase.unreadCountDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_UNREAD_COUNT_ALL, null, null);
            gpmsRoomDataBase.smsdaoRoom().deleteAllSMS();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_SMS, null, null);
            gpmsRoomDataBase.partialMBookRecordingDAONewRoom().deleteAllMBookRecordings();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW, null, null);
            gpmsRoomDataBase.partialBOQMeasurementDAONewRoom().deleteAllBOQMeasurements();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW, null, null);
            gpmsRoomDataBase.partialMeasurementDAORoom().deleteAllPartialMeasurements();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_MEASUREMENT_NEW, null, null);
            gpmsRoomDataBase.partialDeviationDAONewRoom().deleteAllDeviations();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_DEVIATION_NEW, null, null);
            gpmsRoomDataBase.partialMBookImagesRoomDAONew().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_IMAGES_NEW, null, null);
            gpmsRoomDataBase.draftCommentsDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_DRAFT_COMMENTS, null, null);
            gpmsRoomDataBase.mBookRecordingDAO().deleteAllMBookRecordings();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW, null, null);
            gpmsRoomDataBase.boqMeasurementDAONewRoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_BOQ_MEASUREMENT_NEW, null, null);
            gpmsRoomDataBase.measurementDAONewRoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MEASUREMENT_NEW, null, null);
            gpmsRoomDataBase.clientRoomDao().deleteAllClients();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_CLIENT, null, null);
            gpmsRoomDataBase.mBookImagesDAONewRoom().deleteAllMBookImages();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MBOOK_IMAGES_NEW, null, null);
            gpmsRoomDataBase.milestoneBOQDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MILESTONEBOQ, null, null);
            //   context.getContentResolver().delete(OperationsProvider.CONTENT_URI_TYPE_OF_WORK, null, null);
            gpmsRoomDataBase.schemesRoomDao().deleteAllSchemes();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_SCHEME, null, null);

//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_INCEPTION,
//                    Inception.SYNC_STATUS + "!=?", new String[]{"" + DBUtils.SYNC_OUTBOX});
            gpmsRoomDataBase.uomRoomDao().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_UOMS, null,null);
            gpmsRoomDataBase.areaDAORoom().deleteWorkAreas();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_AREAS, null,null);
            gpmsRoomDataBase.ipwaListRoomDao().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_IPWA, null,null);
            //  context.getContentResolver().delete(OperationsProvider.CONTENT_URI_FR,
            //       FieldReport.SYNC_STATUS + "!=?", new String[]{"" + DBUtils.SYNC_OUTBOX});
            //  context.getContentResolver().delete(OperationsProvider.CONTENT_URI_DELAY_REASONS, null,null);
            DelayReasonDAO.deleteDelayReasons(context);
            FiledReportRoomDataBase.deleteDprRecords(context);
//           InceptionDraftsDAO.deleteInception(context.getContentResolver());
            InceptionDraftRoom.deleteInception(context);
            DbBitmapUtility.deleteRecursive(context);
            gpmsRoomDataBase.workStageRoomDao().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_WORK_STAGES, null, null);
            gpmsRoomDataBase.requisitionDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_REQUISITION, null, null);
            gpmsRoomDataBase.requisitionFunctinariesDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_REQUISITION_FUNCTIONARIES, null, null);
            gpmsRoomDataBase.modeOfAllotementRoomDAO().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MODE_OF_ALLOTMENT, null, null);
        }

    }

    public boolean syncMasterData(final int path) {
        ProgressDialog dialog = null;

        requestEntity = new SetupSyncRequestEntity();
        requestEntity.setSyncTime(SPHelper.getSyncTime(context, context.getString(R.string.pref_master_last_sync_time)));
        requestEntity.setInboxSyncTime(SPHelper.getSyncTime(context, context.getString(R.string.pref_inbox_last_sync_time)));


        APIService apiService = ApiUtils.getAPIService();
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            if (path != 4) {
                try {
                    dialog = ProgressDialog.show(context, "", context.getString(R.string.progress_loading));
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
            }

            final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(requestEntity));
            mobileRequestEntity.setRegId(SPHelper.getSP(context, "FCMToken"));
            final ProgressDialog finalDialog = dialog;
            apiService.syncMasterData(mobileRequestEntity).enqueue(new Callback<SetupSyncResponseEntity>() {
                @Override
                public void onResponse(Call<SetupSyncResponseEntity> call, Response<SetupSyncResponseEntity> response) {

                    Log.w("Http", String.valueOf(response));

                    if (response.code() == Utils.OK) {


                        if (response.body() != null) {
                            responseEntity = response.body();
                            // responseEntity = new Gson().fromJson(response.body().getAsJsonObject(),new TypeToken<SetupSyncResponseEntity>(){}.getType());
                        }

                        if (requestEntity.getSyncTime() == 0) {
                            Log.w("Http", "deleteDB" + responseEntity.isRequisitionModuleEnabled());

                            deleteDB(context, false);
                        }
                        Log.w("Http", "req" + responseEntity.isRequisitionModuleEnabled());

                        SPHelper.setSyncTime(context, context.getString(R.string.pref_master_last_sync_time), responseEntity.getSyncTime());
                        SPHelper.setSyncTime(context, context.getString(R.string.pref_inbox_last_sync_time), responseEntity.getSyncTime());
                        SPHelper.setBooleanSP(context, context.getString(R.string.requisition), responseEntity.isRequisitionModuleEnabled());

                        // editor.apply();
                        syncStatus = true;
                        if (requestEntity.getSyncTime() == 0) {
                            Intent intent = new Intent();
                            if (responseEntity.getMobileLoginResponseEntity().isSuperAdmin() ||
                                    responseEntity.getMobileLoginResponseEntity().getEmployeeDesignationIds().size() == 1) {
                                intent.setClass(context, MainActivity.class);
                                intent.putExtra("login_details", responseEntity.getMobileLoginResponseEntity().getEmployeeId());
                                LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                                loginDetails.setEmployeeDesignationId(responseEntity.getMobileLoginResponseEntity().getUlbList().get(0).getEmployeeDesignationId());
                                loginDetails.setDesignation(responseEntity.getMobileLoginResponseEntity().getUlbList().get(0).getDesignationName());
                                loginDetails.setDesignationId(responseEntity.getMobileLoginResponseEntity().getUlbList().get(0).getDesignationId());
                                loginDetails.setUlbCode(responseEntity.getMobileLoginResponseEntity().getUlbList().get(0).getUlbCode());
                                loginDetails.setUlbGradeId(responseEntity.getMobileLoginResponseEntity().getUlbList().get(0).getUlbGradeId());
                                loginDetails.setBoundaryLatLng(responseEntity.getMobileLoginResponseEntity().getUlbList().get(0).getBoundaryLatLng());
                                // loginDetails.setEmployeeDesignationId(responseEntity.getUlbList().get(0).getEmployeeDesignationId());
                                SPHelper.setSP(context, "empDesgId", responseEntity.getMobileLoginResponseEntity().getUlbList().get(0).getEmployeeDesignationId());
                                SPHelper.setSP(context, "ulbCodeLogo", responseEntity.getMobileLoginResponseEntity().getUlbList().get(0).getUlbCode());
                                SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(loginDetails));
                                SharedPreferences preferences1 = GCMPreferencesUtils.getGCMPreferences(context);
                                SharedPreferences.Editor editor1 = preferences1.edit();
                                editor1.putString(context.getString(R.string.pref_login_details), new Gson().toJson(loginDetails));
                                editor1.commit();
                            } else {
                                intent.setClass(context, ULBAndDesignationListActivity.class);
                            }


                            Log.w("aaaaaaaa", "sync last");
                            if (path != 4) {
                                finalDialog.dismiss();
                            }
                            if (path == 1) {
                                context.startActivity(intent);
                                ((LoginActivity) context).finish();
                            } else if (path == 2) {
                                context.startActivity(intent);
                                ((TermsAndConditions) context).finish();
                            } else {
                                context.startActivity(intent);
                                ((MainActivity) context).finish();
                            }
                        } else {
                            if (path != 4) {
                                finalDialog.dismiss();
                                FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
                                Fragment fragment = manager.findFragmentById(R.id.container);
                                if (fragment != null) {
                                    FragmentTransaction transaction = manager.beginTransaction();
                                    transaction.detach(fragment);
                                    transaction.attach(fragment);
                                    transaction.commit();
                                }
                                Toast.makeText(context,
                                                context.getString(R.string.toast_sync_success), Toast.LENGTH_SHORT)
                                        .show();
                                outBoxRefreshStop();
                            }
                        }
                        populateData(responseEntity, requestEntity.getSyncTime());

                    } else if (response.code() == Utils.UNAUTHORISED) {
                        try {
                            if (path != 4) {
                                finalDialog.dismiss();
                            }
                            syncStatus = false;
                            String msg = "Session expired";
                            try {
                                msg = response.errorBody().string();
                            } catch (Exception e) {
                                Log.e(Utils.EXCEPTION, e.toString());
                            }
                            Utils.sessionExpired(context, msg);
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION, e.toString());
                        }
                    } else {
                        if (path != 4) {
                            finalDialog.dismiss();
                        }
                        syncStatus = false;

                        Intent intent1 = new Intent();
                        if (requestEntity.getSyncTime() == 0) {
                            intent1.setClass(context, MainActivity.class);
                        }
                        if (path == 1) {
                            context.startActivity(intent1);
                            ((LoginActivity) context).finish();
                        } else if (path == 2) {
                            context.startActivity(intent1);
                            ((TermsAndConditions) context).finish();
                        }

                        Toast.makeText(context,
                                        context.getString(R.string.toast_sync_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                }

                @Override
                public void onFailure(Call<SetupSyncResponseEntity> call, Throwable t) {
                    if (path != 4) {
                        finalDialog.dismiss();
                    }
                    Log.w("Http", String.valueOf(t));
                    syncStatus = false;
                }
            });
        } else {
            Toast.makeText(context,
                            context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
            syncStatus = false;
        }
        return syncStatus;

    }

    private void populateData(final SetupSyncResponseEntity responseEntity, long syncTime) {
        try {
            LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
            loginDetails.setPermissions(responseEntity.getMobileLoginResponseEntity().getPermissions());
            loginDetails.setModules(responseEntity.getModules());
            loginDetails.setApprovalFlows(responseEntity.getApprovalFlows());
            SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(loginDetails));
            if (responseEntity.getMobileLoginResponseEntity().getTotalWorks() != null
                    && !responseEntity.getMobileLoginResponseEntity().getTotalWorks().isEmpty()) {
                for (int i = 0; i < responseEntity.getMobileLoginResponseEntity().getTotalWorks().size(); i++) {
                    ULBDAO.saveOrUpdateNoOfWorks(context, responseEntity.getMobileLoginResponseEntity().getTotalWorks());
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        try {
            if (responseEntity.getMainCategoryList() != null && !responseEntity.getMainCategoryList().isEmpty()) {
//                MainCategoryDAO.saveOrUpdateMainCategory(context.getContentResolver(), responseEntity.getMainCategoryList(), syncTime);
                MainCategoryDaoRoom.saveOrUpdate(context, responseEntity.getMainCategoryList(), (int) syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getContractorsList() != null && !responseEntity.getContractorsList().isEmpty()) {
                ContractorDAO.saveOrUpdateContractor(context, responseEntity.getContractorsList(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {

            if (responseEntity.getWorksList() != null && !responseEntity.getWorksList().isEmpty()) {
                WorkDAO.saveOrUpdateWorks(context, responseEntity.getWorksList(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            Log.w("jhgfgghjhg", "entered into fun");
            if (responseEntity.getFunctionariesAssignedToWorks() != null && !responseEntity.getFunctionariesAssignedToWorks().isEmpty()) {
                WorkFunctonariesDAO.saveFunctionaries(context, responseEntity.getFunctionariesAssignedToWorks(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        try {
            if (responseEntity.getClientEntities() != null && !responseEntity.getClientEntities().isEmpty()) {
                ClientDAO.saveOrUpdateClient(context, responseEntity.getClientEntities(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        try {
            if (responseEntity.getEmployeeDetailsDTOs() != null && !responseEntity.getEmployeeDetailsDTOs().isEmpty()) {
                FunctionariesDAO.saveFunctionaries(context, responseEntity.getEmployeeDetailsDTOs(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getMilestonesList() != null && !responseEntity.getMilestonesList().isEmpty()) {
                MilestoneDAO.saveOrUpdateMilestones(context, responseEntity.getMilestonesList(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getRequisitionEntityList() != null && !responseEntity.getRequisitionEntityList().isEmpty()) {
                RequisitionDAO.saveOrUpdateRequisition(context, responseEntity.getRequisitionEntityList(), syncTime);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (responseEntity.getBoqsList() != null && !responseEntity.getBoqsList().isEmpty()) {
                BOQDAO.saveOrUpdateBOQ(context, responseEntity.getBoqsList(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getEmployeeInMBookHierarchyOrderStatusDTOs() != null && !responseEntity.getEmployeeInMBookHierarchyOrderStatusDTOs().isEmpty()) {
                MBookHierarchyDAO.saveOrUpdateMBookHierarchy(context, responseEntity.getEmployeeInMBookHierarchyOrderStatusDTOs(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getmBookRecordingsList() != null && !responseEntity.getmBookRecordingsList().isEmpty()) {

                MBookRecordingDAONew.saveMBookRecordingList(context.getContentResolver(),
                        responseEntity.getmBookRecordingsList(), context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getDraftMbRecordings() != null && !responseEntity.getDraftMbRecordings().isEmpty()) {

                PartialMBookRecordingDAONew.saveDraftMBookRecordingList(context,
                        responseEntity.getDraftMbRecordings());
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getInspectionChecklist() != null && !responseEntity.getInspectionChecklist().isEmpty()) {
//                QCChecklistDAO.saveOrUpdateChecklists(context.getContentResolver(), responseEntity.getInspectionChecklist(), syncTime);
                QCChecklistDAO.saveOrUpdateChecklists(context, responseEntity.getInspectionChecklist(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getNewBOQsList() != null && !responseEntity.getNewBOQsList().isEmpty()) {
                UnapprovedBOQDAO.saveOrUpdateBOQ(context, responseEntity.getNewBOQsList());
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getEmployeeWatchlistStatus() != null && !responseEntity.getEmployeeWatchlistStatus().isEmpty()) {
                AddedToWatchlistDAO.saveAddToWatchlist(context, responseEntity.getEmployeeWatchlistStatus(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
       /* try {
            if (responseEntity.getUnReadCountDTOs() != null && !responseEntity.getUnReadCountDTOs().isEmpty()) {
                UnreadCountDAO.saveOrUpdateUnreadCountAll(context, responseEntity.getUnReadCountDTOs(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }*/
        try {
            if (responseEntity.getWardsList() != null && !responseEntity.getWardsList().isEmpty()) {
//                WardDAO.saveOrUpdateWard(context.getContentResolver(), responseEntity.getWardsList(), syncTime);
                WardDaoSync.saveOrUpdateWard(responseEntity.getWardsList(), syncTime, context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getMileStonesReadStatusEntities() != null && !responseEntity.getMileStonesReadStatusEntities().isEmpty()) {
                MilestoneReadStatusDAO.saveOrUpdateMilestones(context, responseEntity.getMileStonesReadStatusEntities(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getArchivedWorksWincodes() != null && !responseEntity.getArchivedWorksWincodes().isEmpty()) {
                ArchivedWorksRemovableDAO.removeWorks(context, responseEntity.getArchivedWorksWincodes(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        try {
            if (responseEntity.getTransferedWorksWincodes() != null && !responseEntity.getTransferedWorksWincodes().isEmpty()) {
                WorkFunctonariesDAO.updateTransferFunctionaries(context, responseEntity.getTransferedWorksWincodes());
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        try {
            if (responseEntity.getApprovedBOQItemNumbers() != null && !responseEntity.getApprovedBOQItemNumbers().isEmpty()) {
                for (String boqItemNumber : responseEntity.getApprovedBOQItemNumbers()) {
//                    context.getContentResolver().delete(OperationsProvider.CONTENT_URI_UNAPPROVED_BOQ, UnapprovedBOQ.BOQ_ITEM_NUMBER + "=?", new String[]{boqItemNumber});
                    UnapprovedBOQDAO.deleteBOQ(boqItemNumber, context);
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        try {
            if (responseEntity.getCheckMeasuredMbRecords() != null && !responseEntity.getCheckMeasuredMbRecords().isEmpty()) {
                for (String refNumber : responseEntity.getCheckMeasuredMbRecords()) {
                    MBookRecordingDAONew.deleteMBookRecordingSync(context.getContentResolver(), refNumber, context);
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getUoms() != null && !responseEntity.getUoms().isEmpty()) {

                UomDAO.saveUOMS(context, responseEntity.getUoms());

            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getIPWAList() != null && !responseEntity.getIPWAList().isEmpty()) {

                IPWADAO.saveOrUpdateIPWA(context, responseEntity.getIPWAList(), syncTime);

            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        try {
            if (responseEntity.getDelayReasons() != null && !responseEntity.getDelayReasons().isEmpty()) {

                DelayReasonDAO.saveDelayReasons(context, responseEntity.getDelayReasons());

            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getMasterStages() != null && !responseEntity.getMasterStages().isEmpty()) {

                WorkStageDAO.saveOrUpdateWorkStages(context, responseEntity.getMasterStages(), syncTime);

            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        try {
            if (responseEntity.getModeOfAllotmentList() != null && !responseEntity.getModeOfAllotmentList().isEmpty()) {
                ModeOfAllotmentDAO.saveModeOfAllotment(context.getApplicationContext(), responseEntity.getModeOfAllotmentList(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        //  if(responseEntity.)

        new SaveInceptiondraft().execute();
        syncCompleted("true");
       /* try {
            if (responseEntity.getMilestoneBOQsList() != null && !responseEntity.getMilestoneBOQsList().isEmpty()) {
                MilestoneBOQDAO.saveOrUpdateMilestone(context.getContentResolver(), responseEntity.getMilestoneBOQsList(), syncTime);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }*/

    }

    public List<Outbox> loadOutbox(String employeeId) {
        List<Outbox> outboxList = new ArrayList<>();

        List<Outbox> mbookList = buildQuery(MBOOK, SYNC_OUTBOX, employeeId);
        if (mbookList != null && !mbookList.isEmpty()) {
            outboxList.addAll(mbookList);
        }

        List<Outbox> adhocMBookList = buildQuery(ADHOC_MBOOK, SYNC_OUTBOX, employeeId);
        if (adhocMBookList != null && !adhocMBookList.isEmpty()) {
            outboxList.addAll(adhocMBookList);
        }

        List<Outbox> inspectionList = buildQuery(MILESTONE_INSPECTION, SYNC_OUTBOX, employeeId);
        if (inspectionList != null && !inspectionList.isEmpty()) {
            outboxList.addAll(inspectionList);
        }

        List<Outbox> qcInspectionList = buildQuery(QC_INSPECTION, SYNC_OUTBOX, employeeId);
        if (qcInspectionList != null && !qcInspectionList.isEmpty()) {
            outboxList.addAll(qcInspectionList);
        }

        List<Outbox> newBOQList = buildQuery(BOQ_CREATION, SYNC_OUTBOX, employeeId);
        if (newBOQList != null && !newBOQList.isEmpty()) {
            outboxList.addAll(newBOQList);
        }
        List<Outbox> inceptionList = buildQuery(INCEPTION, SYNC_OUTBOX, employeeId);
        if (inceptionList != null && !inceptionList.isEmpty()) {
            outboxList.addAll(inceptionList);
        }
        return outboxList;
    }

    public List<Outbox> loadSentItems(String employeeId) {
        List<Outbox> sentItemsList = new ArrayList<Outbox>();

        List<Outbox> mbookList = buildQuery(MBOOK, SYNC_SENT_ITEMS, employeeId);
        if (mbookList != null && !mbookList.isEmpty()) {
            sentItemsList.addAll(mbookList);
        }

        List<Outbox> adhocMBookList = buildQuery(ADHOC_MBOOK, SYNC_SENT_ITEMS, employeeId);
        if (adhocMBookList != null && !adhocMBookList.isEmpty()) {
            sentItemsList.addAll(adhocMBookList);
        }

        List<Outbox> inspectionList = buildQuery(MILESTONE_INSPECTION, SYNC_SENT_ITEMS, employeeId);
        if (inspectionList != null && !inspectionList.isEmpty()) {
            sentItemsList.addAll(inspectionList);
        }

        List<Outbox> qcInspectionList = buildQuery(QC_INSPECTION, SYNC_SENT_ITEMS, employeeId);
        if (qcInspectionList != null && !qcInspectionList.isEmpty()) {
            sentItemsList.addAll(qcInspectionList);
        }

        List<Outbox> newBOQList = buildQuery(BOQ_CREATION, SYNC_SENT_ITEMS, employeeId);
        if (newBOQList != null && !newBOQList.isEmpty()) {
            sentItemsList.addAll(newBOQList);
        }
        List<Outbox> inceptionList = buildQuery(INCEPTION, SYNC_SENT_ITEMS, employeeId);
        if (inceptionList != null && !inceptionList.isEmpty()) {
            sentItemsList.addAll(inceptionList);
        }
        return sentItemsList;
    }

    public List<Outbox> loadDrafts(String employeeId) {
        List<Outbox> draftsList = new ArrayList<Outbox>();

        List<Outbox> mbookList = buildQuery(PARTIAL_MBOOK, 0, employeeId);
        if (mbookList != null && !mbookList.isEmpty()) {
            draftsList.addAll(mbookList);
        }

        List<Outbox> adhocMBookList = buildQuery(PARTIAL_ADHOC_MBOOK, 0, employeeId);
        if (adhocMBookList != null && !adhocMBookList.isEmpty()) {
            draftsList.addAll(adhocMBookList);
        }

        return draftsList;
    }

    private List<Outbox> buildQuery(int type, int status, String employeeId) {
        ContentResolver resolver = context.getContentResolver();
        List<Outbox> outboxList = null;
        Uri uri;
        Cursor cursor;
        GPMSRoomDataBase gpmsRoomDataBase = GPMSRoomDataBase.getDatabase(context);
        switch (type) {
            case MBOOK:
                List<MbookRecordingRoomEntity> list = gpmsRoomDataBase.mBookRecordingRoomDAONew().getRecordsForDBUtils(status, employeeId);
                if (list != null) {
                    outboxList = new ArrayList<>();
                    for (MbookRecordingRoomEntity mbookRecordingRoomEntity : list) {


                        Outbox outbox = new Outbox();
                        outbox.setId(mbookRecordingRoomEntity.getReferenceNumber());
                        outbox.setType(MBOOK);
                        outbox.setCreatedAt(mbookRecordingRoomEntity.getCreatedAt());
                        outbox.setWorkIdentificationNumber(mbookRecordingRoomEntity.getWinCode());
                        outbox.setWorkName(mbookRecordingRoomEntity.getWorkName());
                        List<BoqMeasurementRoomEntity> boqList = gpmsRoomDataBase.boqMeasurementDAONewRoom().loadAllByMBookRecordingId(mbookRecordingRoomEntity.getReferenceNumber());

                        if (boqList != null) {
                            Map<String, String> details = new LinkedHashMap<>();
                            for (BoqMeasurementRoomEntity boqMeasurementRoomEntity : boqList) {
                                details.put(boqMeasurementRoomEntity.getBoqItemNumber(),
                                        boqMeasurementRoomEntity.getAliasName());
                            }

                            outbox.setDetails(details);
                        }

                        outboxList.add(outbox);
                    }
                }
                break;


            case MILESTONE_INSPECTION:

                List<MilestoneInspectionRoomEntity> inspectionRoomEntities = gpmsRoomDataBase.milestoneInspectionDAORoom().getFilteredMilestones(status, employeeId);

                if (inspectionRoomEntities != null) {
                    outboxList = new ArrayList<>();
                    for (MilestoneInspectionRoomEntity entity : inspectionRoomEntities) {

                       /* Cursor milestoneCursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONES, new String[]{Milestone.WORK_ORDER_ID},
                                Milestone.MILESTONE_ID + "=?", new String[]{cursor.getString(cursor.getColumnIndex(MilestoneInspection.MILESTONE_ID))}, null);
*/
                        //Cursor workCursor = null;
                       /* if (milestoneCursor.moveToNext()) {
                            workCursor = resolver.query(OperationsProvider.CONTENT_URI_WORK_ORDER, new String[]{Work.WORK_IDENTIFICATION_NUMBER},
                                    Work.WORK_ID + "=?", new String[]{milestoneCursor.getString(milestoneCursor.getColumnIndex(Milestone.WOR K_ORDER_ID))}, null);
                        }*/

                        Outbox outbox = new Outbox();
                        outbox.setId(entity.getReferenceNumber());
                        outbox.setWorkIdentificationNumber(entity.getWinCode());
                        outbox.setWorkName(entity.getWorkName());
                        outbox.setType(MILESTONE_INSPECTION);
                        outbox.setCreatedAt(entity.getCreatedAt());
                        HashMap<String, String> details = new LinkedHashMap<>();
                        details.put(entity.getMilestoneId(), entity.getMilestoneName());
                       /* if (workCursor != null && workCursor.moveToNext()) {
                            outbox.setWinCode(workCursor.getString(workCursor.getColumnIndex(Work.WORK_IDENTIFICATION_NUMBER)));
                        }*/
                        outbox.setDetails(details);
                        outboxList.add(outbox);
                    }
                }
                break;

            case PARTIAL_MBOOK:
//                uri = OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW;
//                cursor = resolver.query(uri, new String[]{PartialMBookRecordingNew.REFERENCE_NUMBER,
//                                PartialMBookRecordingNew.CREATED_AT, PartialMBookRecordingNew.WIN_CODE,
//                                PartialMBookRecordingNew.WORK_NAME, PartialMBookRecordingNew.MB_REFERENCE_NUMBER,
//                                PartialMBookRecordingNew.SHARED, PartialMBookRecordingNew.SYNC_STATUS,
//                                PartialMBookRecordingNew.DRAFT_MB_REFERENCE_NUMBER,
//                                PartialMBookRecordingNew.HIERARCHY_LEVEL
//                        },
//                        PartialMBookRecordingNew.EMPLOYEE_ID + "=? and "
//                                + PartialMBookRecordingNew.SYNC_STATUS + " !=? ",
//                        new String[]{employeeId, "" + DBUtils.SYNC_SENT_DELETE_FOR_SUBMISSION}, PartialMBookRecordingNew.CREATED_AT + " DESC");

                List<PartialMBookRecordingEntity> mBookRecordingEntities = gpmsRoomDataBase.partialMBookRecordingDAONewRoom().getFilteredMBookRecordings(status, employeeId);

                if (mBookRecordingEntities != null) {
                    outboxList = new ArrayList<>();
                    for (PartialMBookRecordingEntity entity : mBookRecordingEntities) {
                        Outbox outbox = new Outbox();
                        outbox.setId(entity.getReferenceNumber());
                        outbox.setType(PARTIAL_MBOOK);
                        outbox.setCreatedAt(entity.getCreatedAt());
                        outbox.setWorkIdentificationNumber(entity.getWinCode());
                        outbox.setWorkName(entity.getWorkName());
                        outbox.setMbRefNumber(entity.getMbReferenceNumber());
                        outbox.setShared(entity.getShared() != 0);
                        outbox.setSynced(entity.getSyncStatus() != 0);
                        outbox.setDraftMbRefNum(entity.getDraftMbReferenceNumber());
                        outbox.setHierarchyLevel(entity.getHierarchyLevel());
//                        Log.e("heirarchyLevel",outbox.getHierarchyLevel()+ "  - 6 ");


//                        Uri contentUriBoqMeasurement = OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW;
//                        Cursor boqCursor = resolver.query(contentUriBoqMeasurement, null,
//                                PartialBOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
//                                new String[]{cursor.getString(cursor.getColumnIndex(PartialMBookRecordingNew.REFERENCE_NUMBER))},
//                                PartialBOQMeasurementNew.SNO + " ASC");
                        List<PartialBOQMeasurementEntity> filteredMBookRecordings = gpmsRoomDataBase.partialBOQMeasurementDAONewRoom().getBOQMeasurementsByMbookRecordingId(entity.getReferenceNumber());
                        if (filteredMBookRecordings != null) {
                            Map<String, String> details = new LinkedHashMap<>();
                            for (PartialBOQMeasurementEntity measurement : filteredMBookRecordings) {
                                details.put(measurement.getBoqItemNumber(),
                                        measurement.getAliasName());
                            }
                            outbox.setDetails(details);
                        }
                        outboxList.add(outbox);
                    }
                }

                break;


            case QC_INSPECTION:
//                uri = OperationsProvider.CONTENT_URI_QC_INSPECTION;
//                cursor = resolver.query(uri, new String[]{QCInspection.REFERENCE_NUMBER, QCInspection.CREATED_AT, QCInspection.NAME, QCInspection.WORK_ID},
//                        QCInspection.SYNC_STATUS + "=? and " + QCInspection.EMPLOYEE_ID + "=?",
//                        new String[]{"" + status, employeeId}, QCInspection.CREATED_AT + " DESC");
                List<QCInspectionEntity> filteredQCInspections = gpmsRoomDataBase.qcInspectionDAORoom().filteredQCInspections(status, employeeId);

                if (filteredQCInspections != null) {
                    outboxList = new ArrayList<>();
                    for (QCInspectionEntity entity : filteredQCInspections) {
                        Outbox outbox = new Outbox();
                        outbox.setId(entity.getReferenceNumber());
                        outbox.setType(QC_INSPECTION);
                        outbox.setCreatedAt(entity.getCreatedAt());
                        Map<String, String> details = new LinkedHashMap<>();
                        details.put(entity.getReferenceNumber(), entity.getName());
                        String workId = entity.getWorkOrderId();
                        outbox.setWorkIdentificationNumber(WorkDAO.getWinCode(workId, context));
                        outbox.setWorkName(WorkDAO.getWorkNameFromWorkId(context, workId));
                        outbox.setDetails(details);

                        outboxList.add(outbox);
                    }
                }
                break;

            case BOQ_CREATION:
//                uri = OperationsProvider.CONTENT_URI_UNAPPROVED_BOQ;
//                cursor = resolver.query(uri, new String[]{UnapprovedBOQ.REFERENCE_NUMBER, UnapprovedBOQ.CREATED_AT,
//                                UnapprovedBOQ.ALIAS_NAME, UnapprovedBOQ.WORK_ORDER_ID},
//                        UnapprovedBOQ.SYNC_STATUS + "=? and " + UnapprovedBOQ.EMPLOYEE_ID + "=?",
//                        new String[]{"" + status, employeeId}, UnapprovedBOQ.CREATED_AT + " DESC");
                List<UnapprovedRoomBOQ> unapprovedRoomBOQS = gpmsRoomDataBase.unapprovedBOQRoomDAO().filteredUnApprovedBOQ(status, employeeId);
                if (unapprovedRoomBOQS != null) {
                    outboxList = new ArrayList<>();
                    for (UnapprovedRoomBOQ unapprovedRoomBOQ : unapprovedRoomBOQS) {
                        Outbox outbox = new Outbox();
                        outbox.setId(unapprovedRoomBOQ.getReferenceNumber());
                        outbox.setType(BOQ_CREATION);
                        outbox.setCreatedAt(unapprovedRoomBOQ.getCreatedAt());
                        Map<String, String> details = new LinkedHashMap<>();
                        details.put(unapprovedRoomBOQ.getReferenceNumber(), unapprovedRoomBOQ.getAliasName());
                        String workId = unapprovedRoomBOQ.getWorkOrderId();
                        outbox.setWorkIdentificationNumber(WorkDAO.getWinCode(workId, context));
                        outbox.setWorkName(WorkDAO.getWorkNameFromWorkId(context, workId));
                        outbox.setDetails(details);
                        outboxList.add(outbox);
                    }
                }
                break;

            case PARTIAL_ADHOC_MBOOK:
//                uri = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_MBOOK_RECORDING_NEW;
//                cursor = resolver.query(uri, new String[]{PartialAdhocMBookRecordingNew.REFERENCE_NUMBER,
//                                PartialAdhocMBookRecordingNew.CREATED_AT, PartialAdhocMBookRecordingNew.WORK_NAME},
//                        PartialAdhocMBookRecordingNew.EMPLOYEE_ID + "=?",
//                        new String[]{employeeId}, PartialAdhocMBookRecordingNew.CREATED_AT + " DESC");
                List<PartialAdhocMBookRecordingRoomEntity> partialAdhocMBookRecordingRoomEntities =
                        gpmsRoomDataBase.mBookRecordingDAO().getFilteredData(status, employeeId);
                if (partialAdhocMBookRecordingRoomEntities != null) {
                    outboxList = new ArrayList<>();
                    for (PartialAdhocMBookRecordingRoomEntity entity : partialAdhocMBookRecordingRoomEntities) {

                        Outbox outbox = new Outbox();
                        outbox.setId(entity.getReferenceNumber());
                        outbox.setType(PARTIAL_ADHOC_MBOOK);
                        outbox.setCreatedAt(entity.getCreatedAt());
                        outbox.setWorkName(entity.getWorkName());

//                        Uri contentUriBoqMeasurement = OperationsProvider.CONTENT_URI_ADHOC_PARTIAL_BOQ_MEASUREMENT_NEW;
//                        Cursor boqCursor = resolver.query(contentUriBoqMeasurement, null, PartialAdhocBOQMeasurementNew.MBOOK_RECORDING_ID + "=?",
//                                new String[]{cursor.getString(cursor.getColumnIndex(PartialAdhocMBookRecordingNew.REFERENCE_NUMBER))}, null);

                        List<PartialAdhocBOQMeasurementRoomEntity> entityList =
                                gpmsRoomDataBase.partialAdhocBOQMeasurementRDAO().loadMeasurementsByRecordingId(entity.getReferenceNumber());


                        if (entityList != null) {
                            Map<String, String> details = new LinkedHashMap<>();
                            for (PartialAdhocBOQMeasurementRoomEntity boqMeasurementRoomEntity : entityList) {
                                details.put(boqMeasurementRoomEntity.getBoqId(),
                                        boqMeasurementRoomEntity.getBoqName());
                            }

                            outbox.setDetails(details);
                        }

                        outboxList.add(outbox);
                    }
                }
                break;

            case ADHOC_MBOOK:
//                uri = OperationsProvider.CONTENT_URI_ADHOC_MBOOK_RECORDING_NEW;
//                cursor = resolver.query(uri, new String[]{AdhocMBookRecordingNew.REFERENCE_NUMBER,
//                                AdhocMBookRecordingNew.CREATED_AT, AdhocMBookRecordingNew.WORK_NAME},
//                        AdhocMBookRecordingNew.SYNC_STATUS + "=? and " + AdhocMBookRecordingNew.EMPLOYEE_ID + "=?",
//                        new String[]{"" + status, employeeId}, AdhocMBookRecordingNew.CREATED_AT + " DESC");

                List<AdhocMBookRecordingEntity> entityList =
                        gpmsRoomDataBase.adhocMBookRecordingDAONewRoom().filteredMBookRecordings(status, employeeId);

                if (entityList != null) {
                    outboxList = new ArrayList<>();
                    for (AdhocMBookRecordingEntity mbookRecordingRoomEntity : entityList) {
                        Outbox outbox = new Outbox();
                        outbox.setId(mbookRecordingRoomEntity.getReferenceNumber());
                        outbox.setType(ADHOC_MBOOK);
                        outbox.setCreatedAt(mbookRecordingRoomEntity.getCreatedAt());
                        outbox.setWorkName(mbookRecordingRoomEntity.getWorkName());

//                        Uri contentUriBoqMeasurement = OperationsProvider.CONTENT_URI_ADHOC_BOQ_MEASUREMENT_NEW;
//                        Cursor boqCursor = resolver.query(contentUriBoqMeasurement, null,
//                                AdhocBOQMeasurementNew.MBOOK_RECORDING_ID + "=?", new String[]{
//                                        cursor.getString(cursor.getColumnIndex(AdhocMBookRecordingNew.REFERENCE_NUMBER))}, null);

                        List<AdhocBOQMeasurementEntity> mbookRecordingRoomEntities =
                                gpmsRoomDataBase.adhocBOQMeasurementDAONewRoom().loadBOQMeasurements(mbookRecordingRoomEntity.getReferenceNumber());

                        if (mbookRecordingRoomEntities != null) {
                            Map<String, String> details = new LinkedHashMap<>();
                            for (AdhocBOQMeasurementEntity entity : mbookRecordingRoomEntities) {
                                details.put(entity.getBoqId(),
                                        entity.getBoqName());
                            }
                            outbox.setDetails(details);
                        }
                        outboxList.add(outbox);
                    }
                }
                break;
            case INCEPTION:
//                uri = OperationsProvider.CONTENT_URI_INCEPTION;
//                cursor = resolver.query(uri, new String[]{Inception.REFERENCE_NUMBER, Inception.CREATED_AT, Inception.WORK_NAME, Inception.MAIN_CATEGORY},
//                        Inception.SYNC_STATUS + "=? and " + Inception.EMPLOYEE_ID + "=?",
//                        new String[]{"" + status, employeeId}, Inception.CREATED_AT + " DESC");
//
//                if (cursor != null && cursor.getCount() > 0) {
//                    outboxList = new ArrayList<>();
//                    while (cursor.moveToNext()) {
//
//                        Outbox outbox = new Outbox();
//                        outbox.setId(cursor.getString(cursor.getColumnIndex(Inception.REFERENCE_NUMBER)));
//                        outbox.setType(INCEPTION);
//                        outbox.setCreatedAt(cursor.getLong(cursor.getColumnIndex(Inception.CREATED_AT)));
//                        Map<String, String> details = new LinkedHashMap<>();
//                        details.put(cursor.getString(cursor.getColumnIndex(Inception.REFERENCE_NUMBER)), cursor.getString(cursor.getColumnIndex(Inception.WORK_NAME)));
//                        outbox.setWorkIdentificationNumber(cursor.getString(cursor.getColumnIndex(Inception.MAIN_CATEGORY)));
//                        outbox.setWorkName(cursor.getString(cursor.getColumnIndex(Inception.WORK_NAME)));
//                        outbox.setDetails(details);
//
//                        outboxList.add(outbox);
//                    }
//                    cursor.close();
//                }
                break;

        }
        return outboxList;
    }

    public void outBoxRefreshStop() {

// Below code is for sending broadcast to the outbox before the sync for disabling the sync menu option.
        Intent outBoxIntent = new Intent();
        outBoxIntent.setAction("OUTBOX_REFRESH");
        outBoxIntent.putExtra("type", "end");
        if (context != null) {
            context.sendBroadcast(outBoxIntent);
        }
    }

    public void inceptionsave(boolean isEnd) {
        Intent outBoxInitialIntent = new Intent();
        outBoxInitialIntent.setAction("OUTBOX_REFRESH");
        outBoxInitialIntent.putExtra("type", "end");
        outBoxInitialIntent.putExtra("isInception", isEnd);
        if (context != null) {
            context.sendBroadcast(outBoxInitialIntent);
        }

    }

    public void syncCompleted(String isEnd) {
        Intent outBoxInitialIntent = new Intent();
        outBoxInitialIntent.setAction("OUTBOX_REFRESH");
        outBoxInitialIntent.putExtra("type", "end");
        outBoxInitialIntent.putExtra("syncCompleted", isEnd);
        if (context != null) {
            context.sendBroadcast(outBoxInitialIntent);
        }

    }

    private static class DeleteDB extends AsyncTask<Void, Void, Void> {
        Context context;

        public DeleteDB(Context context) {
            this.context = context;

        }

        @Override
        protected Void doInBackground(Void... voids) {
            GPMSRoomDataBase gpmsRoomDataBase = GPMSRoomDataBase.getDatabase(context);
            gpmsRoomDataBase.workDAO().deleteAllWorks();
            gpmsRoomDataBase.functionariesDAORoom().deleteAll();
            gpmsRoomDataBase.contractorRoomDAO().deleteAllContractors();
            gpmsRoomDataBase.boqRoomDao().deleteAll();
            gpmsRoomDataBase.mileStoneDAORoom().deleteAllMilestones();
            gpmsRoomDataBase.milestoneChecklistDaoRoom().deleteAllMilestoneChecklists();
            gpmsRoomDataBase.wardDAO().delete();
            gpmsRoomDataBase.qcChecklistDAORoom().deleteAll();
            gpmsRoomDataBase.unapprovedBOQRoomDAO().deleteBasedOnSyncStatus(DBUtils.SYNC_OUTBOX);
            gpmsRoomDataBase.workFunctionariesDao().deleteAllWorkFunctionaries();
            gpmsRoomDataBase.milestoneReadStatusDAORoom().deleteAll();
            gpmsRoomDataBase.addedToWatchlistRoomDao().deleteAll();
            gpmsRoomDataBase.mBookHierarchyDAO().deleteAll();
            gpmsRoomDataBase.unreadCountDAORoom().deleteAll();
            gpmsRoomDataBase.partialMBookRecordingDAONewRoom().deleteAllMBookRecordings();
            gpmsRoomDataBase.partialBOQMeasurementDAONewRoom().deleteAllBOQMeasurements();
            gpmsRoomDataBase.partialMeasurementDAORoom().deleteAllPartialMeasurements();
            gpmsRoomDataBase.partialDeviationDAONewRoom().deleteAllDeviations();
            gpmsRoomDataBase.partialMBookImagesRoomDAONew().deleteAll();
            gpmsRoomDataBase.draftCommentsDAORoom().deleteAll();
            gpmsRoomDataBase.clientRoomDao().deleteAllClients();
            gpmsRoomDataBase.milestoneBOQDAORoom().deleteAll();
            gpmsRoomDataBase.schemesRoomDao().deleteAllSchemes();
            gpmsRoomDataBase.uomRoomDao().deleteAll();
            gpmsRoomDataBase.areaDAORoom().deleteWorkAreas();
            gpmsRoomDataBase.ipwaListRoomDao().deleteAll();
            gpmsRoomDataBase.workStageRoomDao().deleteAll();
            gpmsRoomDataBase.requisitionDAORoom().deleteAll();
            gpmsRoomDataBase.requisitionFunctinariesDAORoom().deleteAll();
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_WORK_ORDER, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_FUNCTIONARIES, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_CONTRACTOR, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_BOQ, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MILESTONES, null, null);
            gpmsRoomDataBase.requisitionFunctinariesDAORoom().deleteAll();
            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_CHECKLIST, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MILESTONE_CHECKLIST, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_WARD, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_QC_CHECKLIST, null, null);
            MBookRecordingDAONew.deleteMBookRecording(context);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_UNAPPROVED_BOQ,
//                    UnapprovedBOQ.SYNC_STATUS + "!=?", new String[]{"" + DBUtils.SYNC_OUTBOX});
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_WORK_FUNCTONORIES, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MILESTONES_READ_STATUS, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_ADDED_WATCHLIST, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MBOOK_HIERARCHY, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_UNREAD_COUNT_ALL, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_BOQ_MEASUREMENT_NEW, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_MEASUREMENT_NEW, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_DEVIATION_NEW, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_PARTIAL_MBOOK_IMAGES_NEW, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_DRAFT_COMMENTS, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_CLIENT, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_MILESTONEBOQ, null, null);
            //  context.getContentResolver().delete(OperationsProvider.CONTENT_URI_TYPE_OF_WORK, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_SCHEME, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_INCEPTION,
//                    Inception.SYNC_STATUS + "!=?", new String[]{"" + DBUtils.SYNC_OUTBOX});
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_UOMS, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_AREAS, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_IPWA, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_FR,
//                    FieldReport.SYNC_STATUS + "!=?", new String[]{"" + DBUtils.SYNC_OUTBOX});
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_DELAY_REASONS, null, null);
            gpmsRoomDataBase.delayReasonsRoomDAO().deleteDelayReasons();
//            InceptionDraftsDAO.deleteInception(context.getContentResolver());
            InceptionDraftRoom.deleteInception(context);
            DbBitmapUtility.deleteRecursive(context);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_WORK_STAGES, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_REQUISITION, null, null);
//            context.getContentResolver().delete(OperationsProvider.CONTENT_URI_REQUISITION_FUNCTIONARIES, null, null);
            DelayReasonDAO.deleteDelayReasons(context);
            FiledReportRoomDataBase.deleteDprRecords(context);

            // System.exit(0);
            return null;
        }
    }

    class SaveInceptiondraft extends AsyncTask<Void, Void, Void> {
        ProgressDialog dialog = null;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();


            try {
                if (context != null && !((Activity) context).isFinishing()) {
                    dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));

                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }


            inceptionsave(false);

        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected Void doInBackground(Void... params) {
            try {
                if (responseEntity.getInceptionDraftWorks() != null && !responseEntity.getInceptionDraftWorks().isEmpty()) {

//                    InceptionDraftsDAO.saveOrUpdateInceptionList(context.getContentResolver(), responseEntity.getInceptionDraftWorks());
                    InceptionDraftRoom.saveOrUpdateInceptionList(context, responseEntity.getInceptionDraftWorks());
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            try {
                if (context != null && !((Activity) context).isFinishing() && dialog != null && dialog.isShowing()) {
                    if (dialog != null && dialog.isShowing()) dialog.dismiss();

                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }


            inceptionsave(true);

        }
    }

}
