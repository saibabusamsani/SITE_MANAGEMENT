package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.StrictMode;
import android.provider.Settings;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerAdapter;
import com.leadwinner.gpms_upsida.adapters.RevisedASNListAdapter;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.MBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.MilestoneReadStatusDAO;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAO;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMBookRecordsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailsEstimationsCommentsEntity;
import com.leadwinner.gpms_upsida.dao.entity.DeviationEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionListEntity;
import com.leadwinner.gpms_upsida.dao.entity.RevisedASNListEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.fragments.FragmentAlertDialogForSync;
import com.leadwinner.gpms_upsida.fragments.FragmentImageFullViewForInceptionView;
import com.leadwinner.gpms_upsida.fragments.FragmentWorksTabParent;
import com.leadwinner.gpms_upsida.fragments.MBookApprovalFragmentKGNew;
import com.leadwinner.gpms_upsida.fragments.MBookFormFragmentKGNew;
import com.leadwinner.gpms_upsida.fragments.SuperAdminDashboardFragment;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.GCMPreferencesUtils;
import com.leadwinner.gpms_upsida.models.MeasurmentUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.receiver.AlarmReceiver;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * The type Utils.
 */
public class Utils {
    /**
     * The constant CAPTURE_START.
     */
    public static final int CAPTURE_IMAGE = 101;
    public static final int CAPTURE_PROGRESS_IMAGE = 104;
    public static final int CAPTURE_ENGG_SIGNATURE = 201;
    public static final int CAPTURE_CONTRACTOR_SIGNATURE = 202;
    public static final int CAPTURE_OTHERS_SIGNATURE = 203;
    public static final int UPLOAD_FILE = 204;
    /**
     * The constant START.
     */
    public static final int OK = 200;
    public static final int CREATED = 201;
    public static final int UNAUTHORISED = 401;
    public static final int CAPTURE_MEASUREMENT_BOOK = 301;
    public static final int CAPTURE_INSPECTION = 302;
    public static final int CAPTURE_ADHOC_MBOOK = 303;
    public static final int CAPTURE_CHECK_MEASUREMENT_BOOK = 304;
    public static final int CAPTURE_QC_INSPECTION = 305;
    public static final int CAPTURE_BOQ_CREATION = 306;
    public static final int CAPTURE_MBOOK_BEFORE_WO = 307;
    public static final int CAPTURE_SOCIAL_AUDIT = 308;
    public static final int CAPTURE_INCEPTION = 309;
    public static final int CAPTURE_LOCATION = 310;
    public static final int CAPTURE_FIELD_REPORT = 311;
    public static final int CHECKLIST_UNCHECKED = 0;
    public static final int CHECKLIST_CHECKED = 1;
    public static final int CHECKLIST_NA = 2;
    public static final int ENDPOINT = 404;
    public static final int UNKNOWN =238;
    public static final int INTERNAL_SERVER_ERROR =500;
    public static final int FAILURE =242;
    /**
     * The constant filterDialogListener.
     */
    public static FilterDialogListener filterDialogListener;
    /**
     * The constant UOM_CUM_STOP
     */
    public static final int AUTO_SAVE_TIME = 7000;
    public static final int AUTH_NO_WORKS = -3;
    public static final int AUTH_ACCOUNT_LOCKED = -2;
    public static final int AUTH_UNAUTHORISED = -1;
    public static final int AUTH_FAILURE = 0;
    public static final int AUTH_SUCCESS = 1;
    public static final int AUTH_SESSION_OPEN = 2;
    public static final int AUTH_USER_TRANSFERRED = 3;
    public static final int AUTH_USER_DELETED = 4;
    public static final int AUTH_USER_ACCESS_DENIED = 5;
    public static final int AUTH_USER_NO_ROLES = 10;
    public static final int MILESTONE_INITIATION = 1;
    public static final int DEVIATIONS_ADDITION = 1;
    /**
     * The constant WIN_CODE.
     */
//========================
    //String litterals
    public static final String WIN_CODE = "winCode";
    public static final String ID = "id";
    public static final String EXCEPTION = "Exception";
    public static final String FILE_NUMBER = "fileNumber";
    public static final String DATA = "DATA";
    public static final String MBOOK_PRECISION = "mbookPrecision";


    //======================

    /**
     * The constant PERMISSION_ESTIMATES_VIEW_START
     */
    public static final int PERMISSION_ESTIMATES_VIEW = 42;
    public static final int PERMISSION_EMERGENCY_WORK_CREATE = 43;
    public static final int PERMISSION_MB_RECORDS_CREATE = 44;
    public static final int PERMISSION_MB_RECORDS_VIEW = 45;
    public static final int PERMISSION_MILESTONE_INSPECTION = 46;
    /**
     * The constant PERMISSION_ESTIMATES_VIEW_END
     */


    /**
     * The constant PERMISSION_LIST_START.
     */
    public static final String PERMISSION_INCEPTION_CREATE = "MOB_INCEPTION_CREATE";
    public static final String PERMISSION_MOB_INCEPTION_LIST = "MOB_INCEPTION_LIST";
    public static final String PERMISSION_MOB_INCEPTION_VIEW = "MOB_INCEPTION_VIEW";
    public static final String PERMISSION_MOB_ESTI_LIST = "MOB_ESTI_LIST";
    public static final String PERMISSION_ESTIMATES_VIEW_NEW = "MOB_EST_VIEW";
    public static final String PERMISSION_MOB_ASN_LIST = "MOB_ASN_LIST";
    public static final String PERMISSION_MOB_ASN_VIEW = "MOB_ASN_VIEW";
    public static final String PERMISSION_MOB_TSN_LIST = "MOB_TSN_LIST";
    public static final String PERMISSION_MOB_TSN_VIEW = "MOB_TSN_VIEW";
    public static final String PERMISSION_MOB_PROCUREMENT_LIST = "MOB_PROCUREMENT_LIST";
    public static final String PERMISSION_MOB_PROCUREMENT_VIEW = "MOB_PROCUREMENT_VIEW";
    public static final String PERMISSION_MOB_TES_LIST = "MOB_TES_LIST";
    public static final String PERMISSION_MOB_TES_VIEW = "MOB_TES_VIEW";
    public static final String PERMISSION_MOB_FB_LIST = "MOB_FB_LIST";
    public static final String PERMISSION_MOB_FB_VIEW = "MOB_FB_VIEW";
    public static final String PERMISSION_MOB_NOMINATION_LIST = "MOB_NOMINATION_LIST";
    public static final String PERMISSION_MOB_NOMINATION_VIEW = "MOB_NOMINATION_VIEW";
    public static final String PERMISSION_MOB_LOA_LIST = "MOB_LOA_LIST";
    public static final String PERMISSION_MOB_LOA_VIEW = "MOB_LOA_VIEW";
    public static final String PERMISSION_EMERGENCY_WORK_CREATE_NEW = "MOB_EMERGENCY_WORK_CREATE";
    public static final String PERMISSION_MOB_MS_LIST = "MOB_MS_LIST";
    public static final String PERMISSION_MOB_MS_VIEW = "MOB_MS_VIEW";
    public static final String PERMISSION_MILESTONE_INSPECTION_NEW = "MS_INSPECTIONS";
    public static final String PERMISSION_MB_RECORDS_CREATE_NEW = "MBOOK_RECORDINGS";
    public static final String PERMISSION_MOB_MBOOK_RECORDINGS_LIST = "MOB_MBOOK_RECORDINGS_LIST";
    public static final String PERMISSION_MB_RECORDS_VIEW_NEW = "MBOOK_RECORDINGS_VIEW";
    public static final String PERMISSION_MOB_MBOOK_HISTORY_LIST = "MOB_MBOOK_HISTORY_LIST";
    public static final String PERMISSION_MOB_MBOOK_HISTORY_VIEW = "MOB_MBOOK_HISTORY_VIEW";
    public static final String PERMISSION_MOB_CHECKMEASURE_LIST = "MOB_CHECKMEASURE_LIST";
    public static final String PERMISSION_MOB_CHECKMEASURE_CREATE = "MOB_CHECKMEASURE_CREATE";
    public static final String PERMISSION_MOB_TESTCHECK_LIST = "MOB_TESTCHECK_LIST";
    public static final String PERMISSION_MOB_TESTCHECK_VIEW = "MOB_TESTCHECK_VIEW";
    public static final String PERMISSION_MOB_QC_LIST = "MOB_QC_LIST";
    public static final String PERMISSION_MOB_PENDING_RECORDS_LIST = "MOB_PENDING_RECORDS_LIST";
    public static final String PERMISSION_MOB_PENDING_RECORDS_VIEW = "MOB_PENDING_RECORDS_VIEW";
    public static final String PERMISSION_QC_INCEPTION_CREATE_NEW = "MOB_QC_CREATE";
    public static final String PERMISSION_MOB_QC_VIEW = "MOB_QC_VIEW";
    public static final String PERMISSION_MOB_DOCUMENTS = "MOB_DOCUMENTS";
    public static final String PERMISSION_MOB_DPR_CREATE = "MOB_DPR_CREATE";
    public static final String PERMISSION_MOB_DPR_LIST = "MOB_DPR_LIST";
    public static final String PERMISSION_MOB_DPR_VIEW = "MOB_DPR_VIEW";
    public static final String PERMISSION_MOB_VISUAL_AUDIT_LIST = "MOB_VISUAL_AUDIT_LIST";
    public static final String PERMISSION_VISUAL_AUDIT_CREATE_NEW = "MOB_VISUAL_AUDIT_CREATE";
    public static final String PERMISSION_MOB_VISUAL_AUDIT_VIEW = "MOB_VISUAL_AUDIT_VIEW";
    public static final String PERMISSION_MOB_CON_MBOOK_LIST = "MOB_CON_MBOOK_LIST";
    public static final String PERMISSION_MOB_CON_MBOOK_VIEW = "MOB_CON_MBOOK_VIEW";
    public static final String PERMISSION_MOB_BILL_LIST = "MOB_BILL_LIST";
    public static final String PERMISSION_MOB_BILL_VIEW = "MOB_BILL_VIEW";
    public static final String PERMISSION_MOB_WORKSLIPS_LIST = "MOB_WORKSLIPS_LIST";
    public static final String PERMISSION_MOB_WORKSLIPS_VIEW = "MOB_WORKSLIPS_VIEW";
    public static final String PERMISSION_HINDRANCE_CREATE = "MOB_HINDRANCE_CREATE";
    public static final String PERMISSION_MOB_HINDRANCE_LIST = "MOB_HINDRANCE_LIST";
    public static final String PERMISSION_MOB_HINDRANCE_VIEW = "MOB_HINDRANCE_VIEW";
    public static final String PERMISSION_EOAT_CREATE_NEW = "MOB_EOAT_CREATE";
    public static final String PERMISSION_MOB_EOAT_LIST = "MOB_EOAT_LIST";
    public static final String PERMISSION_MOB_EOAT_VIEW = "MOB_EOAT_VIEW";
    public static final String PERMISSION_MOB_RETENDERING = "MOB_RETENDERING";
    public static final String PERMISSION_MOB_DRAFTS_LIST = "MOB_DRAFTS_LIST";
    public static final String PERMISSION_MOB_SHARED_ME_LIST = "MOB_SHARED_ME_LIST";
    public static final String PERMISSION_MOB_OUTBOX_LIST = "MOB_OUTBOX_LIST";
    public static final String PERMISSION_MOB_OUTBOX_VIEW = "MOB_OUTBOX_VIEW";
    public static final String PERMISSION_MOB_SENT_RECORDS_LIST = "MOB_SENT_RECORDS_LIST";
    public static final String PERMISSION_MOB_SYNC = "MOB_SYNC";
    public static final String PERMISSION_MOB_WORK_SEARCH_LIST = "MOB_WORK_SEARCH_LIST";
    public static final String PERMISSION_MOB_WORK_SEARCH_VIEW = "MOB_WORK_SEARCH_VIEW";
    public static final String PERMISSION_MOB_DRAWING_LIST = "MOB_DRAWING_LIST";
    public static final String PERMISSION_MOB_DRAWING_VIEW = "MOB_DRAWING_VIEW";
    public static final String PERMISSION_BOQ_CREATE_NEW = "MOB_BOQ_CREATE";
    public static final String PERMISSION_MOB_BOQ_LIST = "MOB_BOQ_LIST";
    public static final String PERMISSION_MOB_BOQ_VIEW = "MOB_BOQ_VIEW";
    public static final String PERMISSION_MOB_WORKS_LIST = "MOB_WORKS_LIST";
    public static final String PERMISSION_MOB_ULB = "MOB_ULB";
    public static final String PERMISSION_MOB_ULB_ALL = "MOB_ULB_ALL";
    public static final String PERMISSION_MOB_ANALYTICS = "MOB_ANALYTICS";
    public static final String PERMISSION_MOB_PROJECTS_OVERVIEW = "MOB_PROJECTS_OVERVIEW";
    public static final String PERMISSION_MOB_OBSERVATION_ANALYTICS = "MOB_OBSERVATION_ANALYTICS";
    public static final String PERMISSION_MOB_ETL_MIGRATION_WORKS_ANALYTICS = "MOB_ETL_MIGRATION_WORKS_ANALYTICS";
    public static final String PERMISSION_MOB_PHY_FINC_ANALYTICS = "MOB_PHY_FINC_ANALYTICS";
    public static final String PERMISSION_MOB_DELAY_ANALYSIS_ANALYTICS = "MOB_DELAY_ANALYSIS_ANALYTICS";
    public static final String PERMISSION_MOB_SPILL_OVER_ANALYTICS = "MOB_SPILL_OVER_ANALYTICS";
    public static final String PERMISSION_MOB_DETAILED_ESTIMATIONS_LIST = "MOB_DETAILED_ESTIMATIONS_LIST";
    public static final String PERMISSION_MOB_DETAILED_ESTIMATIONS_VIEW = "MOB_DETAILED_ESTIMATIONS_VIEW";
    public static final String PERMISSION_MOB_VISUALIZATION = "MOB_VISUALIZATION";
    public static final String PERMISSION_MOB_ULB_TOTAL_WORKS = "MOB_ULB_TOTAL_WORKS";
    public static final String PERMISSION_MOB_PERCENTAGE_WORKS_PROGRESS = "MOB_PERCENTAGE_WORKS_PROGRESS";
    public static final String PERMISSION_MOB_STAGE_WISE_WORKS = "MOB_STAGE_WISE_WORKS";
    public static final String PERMISSION_MOB_CATEGORY_STAGE_LIST = "MOB_CATEGORY_STAGE_LIST";
    public static final String MOB_SCHEME_WISE_WORKS = "MOB_SCHEME_WISE_WORKS";
    public static final String MOB_STATUS_OF_WORKS = "MOB_STATUS_OF_WORKS";
    public static final String PERMISSION_MOB_IPWA_LIST = "MOB_IPWA_LIST";
    public static final String PERMISSION_MOB_IPWA_VIEW = "MOB_IPWA_VIEW";
    public static final String PERMISSION_MOB_UDASN_LIST = "MOB_UDASN_LIST";
    public static final String PERMISSION_MOB_UDASN_VIEW = "MOB_UDASN_VIEW";
    public static final String MOB_STATE_FINANCIAL_DETAILS = "MOB_STATE_FINANCIAL_DETAILS";
    public static final String PERMISSION_MOB_USER_DEPARTMENT_ANALYTICS = "MOB_USER_DEPARTMENT_ANALYTICS";
    public static final String PERMISSION_MOB_WO_CREATE = "MOB_WO_CREATE";
    public static final String PERMISSION_MOB_REQUISITION_LIST = "MOB_REQUISITION_LIST";
    public static final String PERMISSION_MOB_REQUISITION_VIEW = "MOB_REQUISITION_VIEW";
    public static final String PERMISSION_MOB_WO_LIST = "MOB_WO_LIST";
    public static final String PERMISSION_MOB_WO_VIEW = "MOB_WO_VIEW";
    public static final String PERMISSION_MOB_LOA_CREATE = "MOB_LOA_CREATE";
    /**
     * The constant PERMISSION_LIST_END.
     */

    /**
     * The constant BOQ_APPROVED_START
     */
    public static final int BOQ_APPROVED = 1;
    public static final int BOQ_UNAPPROVED = 2;
    public static final DecimalFormat precision = new DecimalFormat("0.00");
    public static final int ALARM_INTERVAL = 1000 * 60 * 60 * 2; //2Hrs
    public static final int ALARM_INTERVAL_SMS = 1000 * 60 * 10;
    public static final int SMS = 304;
    public static final String KEY_BUNDLE_SIGNATURE_TYPE = "signature_type";
    // transferred preferences
    public static final String IS_ULB_TRANSFER = "isULBTransfer";
    public static final String WORKS_LIST = "transferredWorks";
    public static final String DESCRIPTION_CALCULATION = "calculation";
    public static final String DESCRIPTION_REMARKS = "remarks";
    public static final int CHART_TYPE_MAIN_CATEGORY = 1;
    public static final int CHART_TYPE_FUND_TYPE = 2;
    //   public static final int ALARM_INTERVAL = 1000*60*5;
    public static final int CHART_TYPE_STATUS_OF_WORK = 3;
    public static final int CHART_TYPE_NATURE_OF_WORK = 4;
    public static final int NON_AUTHORITATIVE_INFORMATION = 203;
    public static final int ALREADY_SUBMITTED = 208;
    public static final int MENU_PROFILE = 100;
    public static final int MENU_RECORDS = 101;
    public static final int MENU_PENDING_RECORDS = 103;
    public static final int MENU_MBOOK_RECORDS = 104;
    public static final int MENU_NEW_BOQS = 105;
    public static final int MENU_ALERTS = 106;
    public static final int MENU_MESSAGES = 107;
    public static final int MENU_INCEPTION = 108;
    public static final int MENU_ESTIMATIONS = 109;
    public static final int MENU_DETAILED_ESTIMATIONS = 110;
    public static final int MENU_EMERGENCY_WORKS = 111;
    public static final int MENU_MBOOK_BEFORE_WO = 112;
    public static final int MENU_VISUALIZATION = 113;
    public static final int MENU_DRAFTS = 114;
    public static final int MENU_OUTBOX = 115;
    public static final int MENU_SENT_RECORDS = 116;
    public static final int MENU_SYNC = 117;
    public static final int MENU_LOGOUT = 118;
    public static final int MENU_PROCUREMENT = 119;
    public static final int MENU_ADMIN_SANCTION = 120;
    public static final int MENU_TECHNICAL_SANCTION = 121;
    public static final int MENU_PASSWORD = 122;
    public static final int MENU_CHANGE_DESIGNATION = 123;
    public static final int FILE_TYPE_IMAGE = 1;
    public static final int FILE_TYPE_VIDEO = 2;
    public static final String MILESTONE_STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_VERIFIED = "VERIFIED";
    public static final String STATUS_APPROVED = "APPROVED";
    public static int itemShown;
    public static AlertDialog dialog = null;
    public static ProgressDialog progressDialog;
    /**
     * The constant progressDialog.
     */

    /**
     * Gets permission.
     *
     * @param permissionEntities the permission entities
     * @param entityNew          the entity new
     * @return the permission
     */
    public static boolean getPermission(List<PermissionEntityNew> permissionEntities, PermissionEntityNew entityNew) {
        boolean bl = false;
        try {
            if (permissionEntities != null) {
                for (PermissionEntityNew i : permissionEntities) {
                    if (i.getPermission().equals(entityNew.getPermission())) {
                        bl = true;
                        return bl;
                    } else {
                        bl = false;


                    }
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return bl;
    }

    /**
     * Update auth token login response entity.
     *
     * @param context the context
     * @param token   the token
     * @return the login response entity
     */
    public static LoginResponseEntity updateAuthToken(Context context, String token) {
        LoginResponseEntity responseEntity = null;
        String loginDetails = SPHelper.getSP(context, context.getString(R.string.pref_login_details));
        if (loginDetails != null && !loginDetails.equals("-1")) {
//            Log.w("Headeradded", ""+token);
            try {
                responseEntity = new Gson().fromJson(loginDetails, LoginResponseEntity.class);
                responseEntity.setToken(token);
                SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(responseEntity));

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

        }
        return responseEntity;
    }

    /**
     * Update profile pic login response entity.
     *
     * @param context   the context
     * @param photoPath the photo path
     * @return the login response entity
     */
    public static LoginResponseEntity updateProfilePic(Context context, String photoPath) {
        LoginResponseEntity responseEntity = null;
        String loginDetails = SPHelper.getSP(context, context.getString(R.string.pref_login_details));
        if (loginDetails != null && !loginDetails.equals("-1")) {
//            Log.w("Headeradded", ""+token);
            try {
                responseEntity = new Gson().fromJson(loginDetails, LoginResponseEntity.class);
                responseEntity.setPhotoPath(photoPath);
                SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(responseEntity));

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

        }
        return responseEntity;
    }

    /**
     * Gets login details.
     *
     * @param context the context
     * @return the login details
     */
    public static LoginResponseEntity getLoginDetails(Context context) {
        LoginResponseEntity responseEntity = null;
        //  SharedPreferences preferences = getGCMPreferences(context);
        // String loginDetails = preferences.getString(context.getString(R.string.pref_login_details), null);
        String loginDetails = SPHelper.getSP(context, context.getString(R.string.pref_login_details));
        if (loginDetails != null && !loginDetails.equals("-1")) {
//            Log.w("Utils", loginDetails + "");
            try {
                responseEntity = new Gson().fromJson(loginDetails, LoginResponseEntity.class);

//                PermissionEntityNew PERMISSION_MOB_ULB = new PermissionEntityNew();
//                PERMISSION_MOB_ULB.setPermission(Utils.PERMISSION_MOB_ULB);
//                responseEntity.setAdmin(Utils.getPermission(responseEntity.getPermissions(), PERMISSION_MOB_ULB));
//
//                PermissionEntityNew PERMISSION_MOB_ULB_ALL = new PermissionEntityNew();
//                PERMISSION_MOB_ULB_ALL.setPermission(Utils.PERMISSION_MOB_ULB_ALL);
//                responseEntity.setSuperAdmin(Utils.getPermission(responseEntity.getPermissions(), PERMISSION_MOB_ULB_ALL));

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

        }
        return responseEntity;
    }

    /**
     * Update emp permissions.
     *
     * @param context          the context
     * @param permissionEntity the permission entity
     */
    public static void updateEmpPermissions(Context context, List<PermissionEntityNew> permissionEntity) {
        LoginResponseEntity responseEntity = null;
        String loginDetails = SPHelper.getSP(context, context.getString(R.string.pref_login_details));
        if (loginDetails != null) {
//            Log.w("Utils", loginDetails + "");
            try {
                responseEntity = new Gson().fromJson(loginDetails, LoginResponseEntity.class);
                responseEntity.setPermissions(permissionEntity);
                SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(responseEntity));
                String sp2 = SPHelper.getSP(context, context.getString(R.string.pref_login_details));
//                Log.w("SPHelper", sp2 + "");

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

        }
    }

    /**
     * Add deviation row new view.
     *
     * @param measurement_tl the measurement tl
     * @param context        the context
     * @param layout         the layout
     * @param position       the position
     * @param uomName        the uom name
     * @return the view
     */
    public static View addDeviationRowNew(final TableLayout measurement_tl, final Context context,
                                          final int layout, final int position, final String uomName) {
        LayoutInflater inflater = LayoutInflater.from(context);
        final View measurement = inflater.inflate(layout, null);
        String tag = UUID.randomUUID().toString();
        measurement.setTag(tag);

        measurement_tl.addView(measurement, position);

        ImageView deleteMeasurement_iv = (ImageView) measurement.findViewById(R.id.delete_measurement_iv);
        final EditText description_et = (EditText) measurement.findViewById(R.id.description_et);

        deleteMeasurement_iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (measurement_tl.getChildCount() > 1) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getString(R.string.delete_alert));
                    builder.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            ((TableLayout) measurement.getParent()).removeView(measurement);
                        }
                    });
                    builder.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {

                        }
                    });
                    builder.show();
                }
            }
        });

        description_et.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // showCommentDialog(description_et, context);
                MeasurmentUtils.showMbookMeasurementCommentDialog(context, (View) v.getParent(), uomName, true);
            }
        });

        return measurement;
    }

    /**
     * Show mb recording images.
     *
     * @param imageEntityList the image entity list
     * @param context         the context
     */
    public static void showMBRecordingImages(ArrayList<ImageEntity> imageEntityList, Context context) {
        Bundle bundle = new Bundle();
        if (imageEntityList != null && !imageEntityList.isEmpty()) {
            ArrayList<String> imageList = new ArrayList<>(imageEntityList.size());
            for (ImageEntity entity : imageEntityList) {
                imageList.add(entity.getImage());
            }
            bundle.putStringArrayList("image_list", imageList);
            DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
            fragment.setArguments(bundle);
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            fragment.show(fragmentTransaction, "Dialog");
        } else {
            Toast.makeText(context, context.getString(R.string.no_image), Toast.LENGTH_SHORT).show();
        }
    }


    /**
     * Gets next m book form fragment.
     *
     * @param uomType the uom type
     * @return the next m book form fragment
     */
    public static Fragment getNextMBookFormFragment(String uomType) {
        Log.d("UOM_Selected", uomType);
        return new MBookFormFragmentKGNew();
    }


    /**
     * Gets next m book approval fragment.
     *
     * @param uomType the uom type
     * @return the next m book approval fragment
     */
    public static Fragment getNextMBookApprovalFragment(String uomType) {
        Fragment fragment = null;
        Log.d("UOM_Selected", uomType);
        fragment = new MBookApprovalFragmentKGNew();

        return fragment;
    }


    /**
     * Change editability of form new.
     *
     * @param context    the context
     * @param isEditable the is editable
     * @param rootView   the root view
     */
    public static void changeEditabilityOfFormNew(Context context, boolean isEditable, ScrollView rootView) {
        TextView confirm_tv = (TextView) rootView.findViewById(R.id.confirm_tv);
        TextView next_tv = (TextView) rootView.findViewById(R.id.next_tv);
        ImageView addMeasurement_iv = (ImageView) rootView.findViewById(R.id.add_measurement_bottom_iv);
        TableLayout measurement_tl = (TableLayout) rootView.findViewById(R.id.measurement_tl);
        MenuItem moreMenu = ((MainActivity) context).toolbar.getMenu().findItem(R.id.more);
        MenuItem draftItem;
        if (moreMenu == null) {
            draftItem = ((MainActivity) context).toolbar.getMenu().findItem(R.id.save);
        } else {
            draftItem = moreMenu.getSubMenu().findItem(R.id.save);
        }

        if (draftItem != null) {
            draftItem.setVisible(!isEditable);
        }
        if (isEditable) {
            Utils.setDisableProperties(context, next_tv);
            Utils.setEnableProperties(context, confirm_tv);
        } else {
            Utils.setDisableProperties(context, confirm_tv);
            Utils.setEnableProperties(context, next_tv);
        }

        Utils.changeEditabilityOfMeasurementRowsNew(context, isEditable, measurement_tl);

        if (addMeasurement_iv != null)
            addMeasurement_iv.setEnabled(isEditable);
    }

    /**
     * Change editability of form for submission new.
     *
     * @param context    the context
     * @param isEditable the is editable
     * @param rootView   the root view
     */
    public static void changeEditabilityOfFormForSubmissionNew(Context context, boolean isEditable, ScrollView rootView) {
        TextView confirm_tv = (TextView) rootView.findViewById(R.id.confirm_tv);
        TextView next_tv = (TextView) rootView.findViewById(R.id.next_tv);
        ImageView addMeasurement_iv = (ImageView) rootView.findViewById(R.id.add_measurement_bottom_iv);
        TableLayout measurement_tl = (TableLayout) rootView.findViewById(R.id.measurement_tl);
        MenuItem moreMenu = ((MainActivity) context).toolbar.getMenu().findItem(R.id.more);
        MenuItem draftItem;
        if (moreMenu == null) {
            draftItem = ((MainActivity) context).toolbar.getMenu().findItem(R.id.save);
        } else {
            draftItem = moreMenu.getSubMenu().findItem(R.id.save);
        }

       /* if (draftItem != null) {
            draftItem.setVisible(!isEditable);
        }*/
        if (isEditable) {
            Utils.setDisableProperties(context, next_tv);
            Utils.setEnableProperties(context, confirm_tv);
        } else {
            Utils.setDisableProperties(context, confirm_tv);
            Utils.setEnableProperties(context, next_tv);
        }

        Utils.changeEditabilityOfMeasurementRowsForSubmissionNew(context, isEditable, measurement_tl);

        if (addMeasurement_iv != null)
            addMeasurement_iv.setEnabled(isEditable);
    }

    /**
     * Change editability of measurement rows new.
     *
     * @param context           the context
     * @param isEditable        the is editable
     * @param measurementLayout the measurement layout
     */
    public static void changeEditabilityOfMeasurementRowsNew(Context context, boolean isEditable, TableLayout measurementLayout) {
        int noOfMeasurements = measurementLayout.getChildCount();
        for (int i = 1; i < noOfMeasurements; i++) {
            View view = measurementLayout.getChildAt(i);
            if (view != null) {
                EditText length_et = (EditText) view.findViewById(R.id.length_et);
                EditText breadth_et = (EditText) view.findViewById(R.id.breadth_et);
                EditText height_et = (EditText) view.findViewById(R.id.height_et);
                EditText diameter_et = (EditText) view.findViewById(R.id.diameter_et);
                EditText count_et = (EditText) view.findViewById(R.id.count_et);
                EditText numbers_et = (EditText) view.findViewById(R.id.numbers_et);
                EditText coefficient_et = (EditText) view.findViewById(R.id.coefficient_et);
                EditText description_et = (EditText) view.findViewById(R.id.description_et);
                ImageView delete_iv = (ImageView) view.findViewById(R.id.delete_measurement_iv);
                ImageView add_iv = (ImageView) view.findViewById(R.id.add_measurement_iv);
                ImageView addDeviation_iv = (ImageView) view.findViewById(R.id.add_deviation_iv);
                CheckBox checkMeasure = (CheckBox) view.findViewById(R.id.checkBoxMeasurement);

                if (checkMeasure != null)
                    checkMeasure.setEnabled(isEditable);
                if (length_et != null)
                    length_et.setEnabled(isEditable);
                if (breadth_et != null)
                    breadth_et.setEnabled(isEditable);
                if (height_et != null)
                    height_et.setEnabled(isEditable);
                if (numbers_et != null)
                    numbers_et.setEnabled(isEditable);
                if (count_et != null)
                    count_et.setEnabled(isEditable);
                if (description_et != null)
                    description_et.setEnabled(isEditable);
                if (delete_iv != null)
                    delete_iv.setEnabled(isEditable);
                if (add_iv != null)
                    add_iv.setEnabled(isEditable);
                if (addDeviation_iv != null)
                    addDeviation_iv.setEnabled(isEditable);
                if (diameter_et != null) {
                    diameter_et.setEnabled(isEditable);
                }
                if (coefficient_et != null) {
                    coefficient_et.setEnabled(isEditable);
                }
                if (isEditable) {
                    delete_iv.setImageResource(R.drawable.ic_mb_delete);
                    add_iv.setImageResource(R.drawable.ic_mb_add_measurement);
                    addDeviation_iv.setImageResource(R.drawable.ic_mb_add_deduction);
                } else {
                    delete_iv.setImageResource(R.drawable.ic_mb_delete_disable);
                    add_iv.setImageResource(R.drawable.ic_mb_add_measurement_disable);
                    addDeviation_iv.setImageResource(R.drawable.ic_mb_add_deduction_disable);
                }
                Utils.changeEditabilityOfDeviationRowsNew(isEditable,
                        (TableLayout) view.findViewById(R.id.single_measurement_tl));
            }
        }
    }

    /**
     * Change editability of measurement rows for submission new.
     *
     * @param context           the context
     * @param isEditable        the is editable
     * @param measurementLayout the measurement layout
     */
    public static void changeEditabilityOfMeasurementRowsForSubmissionNew(Context context, boolean isEditable, TableLayout measurementLayout) {
        int noOfMeasurements = measurementLayout.getChildCount();
        for (int i = 1; i < noOfMeasurements; i++) {
            View view = measurementLayout.getChildAt(i);
            if (view != null) {
                EditText length_et = (EditText) view.findViewById(R.id.length_et);
                EditText breadth_et = (EditText) view.findViewById(R.id.breadth_et);
                EditText height_et = (EditText) view.findViewById(R.id.height_et);
                EditText count_et = (EditText) view.findViewById(R.id.count_et);
                EditText numbers_et = (EditText) view.findViewById(R.id.numbers_et);
                EditText diameter_et = (EditText) view.findViewById(R.id.diameter_et);
                EditText description_et = (EditText) view.findViewById(R.id.description_et);
                EditText coefficient_et = (EditText) view.findViewById(R.id.coefficient_et);
                ImageView delete_iv = (ImageView) view.findViewById(R.id.delete_measurement_iv);
                ImageView add_iv = (ImageView) view.findViewById(R.id.add_measurement_iv);
                ImageView addDeviation_iv = (ImageView) view.findViewById(R.id.add_deviation_iv);
                ImageView copy_row_iv = (ImageView) view.findViewById(R.id.copy_row_iv);

                if (length_et != null)
                    length_et.setEnabled(isEditable);
                if (breadth_et != null)
                    breadth_et.setEnabled(isEditable);
                if (height_et != null)
                    height_et.setEnabled(isEditable);
                if (diameter_et != null) {
                    diameter_et.setEnabled(isEditable);
                }
                if (numbers_et != null)
                    numbers_et.setEnabled(isEditable);
                if (count_et != null)
                    count_et.setEnabled(isEditable);
                if (description_et != null)
                    description_et.setEnabled(isEditable);
                if (delete_iv != null)
                    delete_iv.setEnabled(isEditable);
                if (add_iv != null)
                    add_iv.setEnabled(isEditable);
                if (addDeviation_iv != null)
                    addDeviation_iv.setEnabled(isEditable);
                if (copy_row_iv != null)
                    copy_row_iv.setEnabled(isEditable);
                if (coefficient_et != null)
                    coefficient_et.setEnabled(isEditable);

                if (isEditable) {
                    delete_iv.setImageResource(R.drawable.ic_mb_delete);
                    add_iv.setImageResource(R.drawable.ic_mb_add_measurement);
                    addDeviation_iv.setImageResource(R.drawable.ic_mb_add_deduction);
                    copy_row_iv.setImageResource(R.drawable.ic_copy_row);
                } else {
                    delete_iv.setImageResource(R.drawable.ic_mb_delete_disable);
                    add_iv.setImageResource(R.drawable.ic_mb_add_measurement_disable);
                    addDeviation_iv.setImageResource(R.drawable.ic_mb_add_deduction_disable);
                    copy_row_iv.setImageResource(R.drawable.ic_copy_row_disable);
                }
                Utils.changeEditabilityOfDeviationRowsNew(isEditable,
                        (TableLayout) view.findViewById(R.id.single_measurement_tl));
            }
        }
    }

    /**
     * Change editability of deviation rows new.
     *
     * @param isEditable      the is editable
     * @param deviationLayout the deviation layout
     */
    public static void changeEditabilityOfDeviationRowsNew(boolean isEditable, TableLayout deviationLayout) {
        int noOfDeviations = deviationLayout.getChildCount();
        for (int i = 1; i < noOfDeviations; i++) {
            View view = deviationLayout.getChildAt(i);
            if (view != null) {
                EditText length_et = (EditText) view.findViewById(R.id.length_et);
                EditText breadth_et = (EditText) view.findViewById(R.id.breadth_et);
                EditText height_et = (EditText) view.findViewById(R.id.height_et);
                EditText count_et = (EditText) view.findViewById(R.id.count_et);
                EditText numbers_et = (EditText) view.findViewById(R.id.numbers_et);
                EditText diameter_et = (EditText) view.findViewById(R.id.diameter_et);
                EditText description_et = (EditText) view.findViewById(R.id.description_et);
                ImageView delete_iv = (ImageView) view.findViewById(R.id.delete_measurement_iv);

                if (length_et != null)
                    length_et.setEnabled(isEditable);
                if (breadth_et != null)
                    breadth_et.setEnabled(isEditable);
                if (height_et != null)
                    height_et.setEnabled(isEditable);
                if (count_et != null)
                    count_et.setEnabled(isEditable);
                if (numbers_et != null)
                    numbers_et.setEnabled(isEditable);
                if (description_et != null)
                    description_et.setEnabled(isEditable);
                if (delete_iv != null)
                    delete_iv.setEnabled(isEditable);
                if (diameter_et != null) {
                    diameter_et.setEnabled(isEditable);
                }
                if (isEditable) {
                    delete_iv.setImageResource(R.drawable.ic_mb_delete);
                } else {
                    delete_iv.setImageResource(R.drawable.ic_mb_delete_disable);
                }
            }
        }
    }

    /**
     * Sets enable properties.
     *
     * @param context the context
     * @param tv      the tv
     */
    public static void setEnableProperties(Context context, TextView tv) {
        tv.setTextColor(context.getResources().getColor(R.color.white));
        tv.setBackgroundColor(context.getResources().getColor(R.color.blue_button));
        tv.setEnabled(true);
    }

    /**
     * Sets disable properties.
     *
     * @param context the context
     * @param tv      the tv
     */
    public static void setDisableProperties(Context context, TextView tv) {
        tv.setTextColor(context.getResources().getColor(R.color.black));
        tv.setBackgroundColor(context.getResources().getColor(R.color.grey_table_header));
        tv.setEnabled(false);
    }

    /**
     * Launch calculator.
     *
     * @param context the context
     */
    public static void launchCalculator(Context context) {
//        Log.w("Utils", "inside launchCalculator");
        ArrayList<HashMap<String, Object>> items = new ArrayList<HashMap<String, Object>>();
        final PackageManager pm = context.getPackageManager();
        List<PackageInfo> packs = pm.getInstalledPackages(0);
        for (PackageInfo pi : packs) {
            if (pi.packageName.toLowerCase().contains("calcul")) {
                HashMap<String, Object> map = new HashMap<String, Object>();
                map.put("appName", pi.applicationInfo.loadLabel(pm));
                map.put("packageName", pi.packageName);
                items.add(map);
            }
        }

        if (items.size() >= 1) {
            String packageName = (String) items.get(0).get("packageName");
            Intent i = pm.getLaunchIntentForPackage(packageName);
            if (i != null)
                context.startActivity(i);
        } else {
            //   Log.w("Utils", "Calculator Application not found");
            // Application not found
        }

    }

    /**
     * Is auto time enabled boolean.
     *
     * @param context the context
     * @return the boolean
     */
    public static boolean isAutoTimeEnabled(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            // For JB+
            return Settings.Global.getInt(context.getContentResolver(),
                    Settings.Global.AUTO_TIME, 0) > 0;
        }
        // For older Android versions
        return Settings.System.getInt(context.getContentResolver(),
                Settings.System.AUTO_TIME, 0) > 0;
    }


    /**
     * Sets alarm.
     *
     * @param context  the context
     * @param interval the interval
     */
    public static void setAlarm(Context context, int interval) {
        AlarmManager alarmMgr = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(context, AlarmReceiver.class);
        PendingIntent alarmIntent;
        if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            alarmIntent = PendingIntent.getActivity(
                    context,
                    0, intent,
                    PendingIntent.FLAG_IMMUTABLE);
        }
        else
        {
            alarmIntent = PendingIntent.getActivity(
                    context,
                    0, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT);
        }

        alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, System.currentTimeMillis() + interval,
                interval, alarmIntent);
    }

    /**
     * Sets alarm.
     *
     * @param context  the context
     * @param interval the interval
     * @param sms      the sms
     */
    public static void setAlarm(Context context, int interval, String sms) {
        AlarmManager alarmMgr = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(context, AlarmReceiver.class);
        intent.putExtra("sms", sms);
        PendingIntent alarmIntent;
        if (android.os.Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            alarmIntent = PendingIntent.getActivity(
                    context,
                    0, intent,
                    PendingIntent.FLAG_IMMUTABLE);
        }
        else
        {
            alarmIntent = PendingIntent.getActivity(
                    context,
                    0, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT);
        }

        alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, System.currentTimeMillis() + interval,
                interval, alarmIntent);
    }

    /**
     * Show content dialog.
     *
     * @param context the context
     * @param message the message
     */
    public static void showContentDialog(Context context, String message) {
        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

            View headerView = inflater.inflate(R.layout.dialog_header, null);
            TextView header_tv = (TextView) headerView.findViewById(R.id.header_tv);
            header_tv.setTypeface(Typeface.DEFAULT);
            header_tv.setText(context.getString(R.string.app_name));


            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setMessage(message);
            builder.setCustomTitle(headerView);
            builder.setPositiveButton(context.getString(R.string.ok), null);
            builder.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Show dialog.
     *
     * @param context the context
     * @param header  the header
     * @param message the message
     */
    public static void showDialog(Context context, String header, String message) {

        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

            View headerView = inflater.inflate(R.layout.dialog_header, null);
            TextView header_tv = (TextView) headerView.findViewById(R.id.header_tv);
            header_tv.setTypeface(Typeface.DEFAULT);
            header_tv.setText(header);


            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setMessage(message);
            builder.setCustomTitle(headerView);
            builder.setPositiveButton(context.getString(R.string.ok), null);
            if (builder != null) builder.show();
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    /**
     * Show comment dialog.
     *
     * @param context         the context
     * @param itemId          the item id
     * @param referenceNumber the reference number
     */
//For adding item wise comments in detailed estimate
    public static void showCommentDialog(final Context context, final String itemId, final String referenceNumber) {
        final AlertDialog.Builder alert = new AlertDialog.Builder(context);
        final LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

        alert.setMessage(context.getString(R.string.comments));

        final EditText input = new EditText(context);
        input.setTextColor(Color.BLACK);
        input.setImeOptions(EditorInfo.IME_FLAG_NO_EXTRACT_UI);
        alert.setView(input);

        alert.setPositiveButton(context.getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int whichButton) {
                        DetailsEstimationsCommentsEntity entity = new DetailsEstimationsCommentsEntity();
                        entity.setComment(input.getText().toString());
                        entity.setDetailEstimatesId(itemId);
                        entity.setItemRefNumber(referenceNumber);
                        entity.setEmployeeDesignation(loginDetails.getDesignation());
                        entity.setEmployeeName(loginDetails.getEmployeeName());
                        // new AddCommentsTask(context, entity).execute();
                        addCommentsTask(context, entity);

                    }
                });
        alert.setNegativeButton(context.getString(R.string.cancel), null);
        alert.show();
    }

    private static void addCommentsTask(final Context context, DetailsEstimationsCommentsEntity entity) {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));
        apiService.sendCommentsFromDetailEst(mobileRequestEntity).enqueue(new Callback<String>() {
            @Override
            public void onResponse(Call<String> call, Response<String> response) {
//                Log.w("Http", " " + response);
                if (response.code() == Utils.OK) {
                    try {
                        String jsonString = response.body();
                        // String statusMessage = new JSONObject(jsonString).getString("alert");
                        if (jsonString != null) {
                            Toast.makeText(context, jsonString, Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<String> call, Throwable t) {
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
            }
        });

    }

    /**
     * Save partial m book.
     *
     * @param context             the context
     * @param boqList             the boq list
     * @param aliasNamesOfBoq     the alias names of boq
     * @param boqItemDescriptions the boq item descriptions
     * @param uoms                the uoms
     * @param boqItemsIds         the boq items ids
     * @param workId              the work id
     * @param winCode             the win code
     * @param heirarchyLevel      the heirarchy level
     * @param isFromDrafts        the is from drafts
     */
//For mbook recording
    public static void savePartialMBook(Context context, List<String> boqList, List<String> aliasNamesOfBoq,
                                        List<String> boqItemDescriptions, List<String> uoms,
                                        List<String> boqItemsIds, String workId, String winCode, int heirarchyLevel, boolean isFromDrafts) {
        String referenceNumber = null;
        MBookRecordingEntity mBookRecordingEntity = ((MainActivity) context).getmBookRecordingEntity();

        if (mBookRecordingEntity != null) {
            referenceNumber = mBookRecordingEntity.getReferenceNumber();
        } else {
            mBookRecordingEntity = new MBookRecordingEntity();
        }

        mBookRecordingEntity.setBoqStatus(Utils.BOQ_APPROVED);
        List<BOQMeasurementEntity> boqMeasurementEntityList = ((MainActivity) context).getAllMeasurement();
        if (boqList.size() > boqMeasurementEntityList.size()) {
            for (int i = boqMeasurementEntityList.size(); i < boqList.size(); i++) {
                BOQMeasurementEntity boqMeasurementEntity = new BOQMeasurementEntity();
                boqMeasurementEntity.setBoqId(boqList.get(i));
                boqMeasurementEntity.setAliasName(aliasNamesOfBoq.get(i));
                boqMeasurementEntity.setBoqItemDescription(boqItemDescriptions.get(i));
                boqMeasurementEntity.setUomName(uoms.get(i));
                boqMeasurementEntity.setBoqItemNumber(boqItemsIds.get(i));
                boqMeasurementEntityList.add(boqMeasurementEntity);
            }
        }

        mBookRecordingEntity.setHierarchyLevel(heirarchyLevel);
        mBookRecordingEntity.setBoqMeasurementsList(boqMeasurementEntityList);
        mBookRecordingEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());
        mBookRecordingEntity.setWorkOrderId(workId);
        mBookRecordingEntity.setWinCode(winCode);
        mBookRecordingEntity.setCreatedAt(new Date().getTime());
        Location location = ((MainActivity) context).getLastLocation();
        if (location != null) {
            mBookRecordingEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }

        if (referenceNumber == null) {
            mBookRecordingEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_MEASUREMENT_BOOK));
            PartialMBookRecordingDAONew.savePartialMBookRecording( mBookRecordingEntity, 1, context);
        } else {
            mBookRecordingEntity.setReferenceNumber(referenceNumber);
            try {
                mBookRecordingEntity.setMbReferenceNumber(PartialMBookRecordingDAONew.getMbRefNumber(context, referenceNumber));
                if (isFromDrafts)
                    mBookRecordingEntity.setDraftMbReferenceNumber(PartialMBookRecordingDAONew.getMbRefNumber(context, referenceNumber));
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            PartialMBookRecordingDAONew.updateMBookRecording(context, mBookRecordingEntity, 1);
        }

        ((MainActivity) context).setmBookRecordingEntity(null);
        ((MainActivity) context).onBack();
        Toast.makeText(context, context.getString(R.string.save_draft), Toast.LENGTH_LONG).show();
        ((GPMSApplication) ((MainActivity) context).getApplication()).requestForcedSync();
    }


    /**
     * Auto save partial m book m book recording entity.
     *
     * @param context             the context
     * @param boqList             the boq list
     * @param aliasNamesOfBoq     the alias names of boq
     * @param boqItemDescriptions the boq item descriptions
     * @param uoms                the uoms
     * @param boqItemsIds         the boq items ids
     * @param workId              the work id
     * @param winCode             the win code
     * @param heirarchyLevel      the heirarchy level
     * @param isFromDrafts        the is from drafts
     * @return the m book recording entity
     */
    public static MBookRecordingEntity autoSavePartialMBook(Context context, List<String> boqList, List<String> aliasNamesOfBoq,
                                                            List<String> boqItemDescriptions, List<String> uoms,
                                                            List<String> boqItemsIds, String workId, String winCode, int heirarchyLevel, boolean isFromDrafts) {
        String referenceNumber = null;
        MBookRecordingEntity mBookRecordingEntity = ((MainActivity) context).getmBookRecordingEntity();

        if (mBookRecordingEntity != null) {
            referenceNumber = mBookRecordingEntity.getReferenceNumber();
        } else {
            mBookRecordingEntity = new MBookRecordingEntity();
        }

        mBookRecordingEntity.setBoqStatus(Utils.BOQ_APPROVED);
        List<BOQMeasurementEntity> boqMeasurementEntityList = ((MainActivity) context).getAllMeasurement();
        if (boqList.size() > boqMeasurementEntityList.size()) {
            for (int i = boqMeasurementEntityList.size(); i < boqList.size(); i++) {
                BOQMeasurementEntity boqMeasurementEntity = new BOQMeasurementEntity();
                Log.e("BoqRefNumber", "boqItemNumber" + boqItemsIds.get(i));
                boqMeasurementEntity.setBoqId(boqList.get(i));
                boqMeasurementEntity.setAliasName(aliasNamesOfBoq.get(i));
                boqMeasurementEntity.setBoqItemDescription(boqItemDescriptions.get(i));
                boqMeasurementEntity.setUomName(uoms.get(i));
                boqMeasurementEntity.setBoqItemNumber(boqItemsIds.get(i));
                boqMeasurementEntityList.add(boqMeasurementEntity);
            }
        }

        mBookRecordingEntity.setHierarchyLevel(heirarchyLevel);
        mBookRecordingEntity.setBoqMeasurementsList(boqMeasurementEntityList);
        mBookRecordingEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());
        mBookRecordingEntity.setWorkOrderId(workId);
        mBookRecordingEntity.setWinCode(winCode);
        mBookRecordingEntity.setCreatedAt(new Date().getTime());
        Location location = ((MainActivity) context).getLastLocation();
        if (location != null) {
            mBookRecordingEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }

        if (referenceNumber == null) {

            mBookRecordingEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_MEASUREMENT_BOOK));
            Log.e("BoqRefNumber", "refNumber-New " + mBookRecordingEntity.getMbReferenceNumber());

            PartialMBookRecordingDAONew.savePartialMBookRecording(mBookRecordingEntity, 1, context);
        } else {
            Log.e("BoqRefNumber", "refNumber123- " + referenceNumber);

            mBookRecordingEntity.setReferenceNumber(referenceNumber);
            try {
                mBookRecordingEntity.setMbReferenceNumber(PartialMBookRecordingDAONew.getMbRefNumber(context, referenceNumber));
                if (isFromDrafts)
                    mBookRecordingEntity.setDraftMbReferenceNumber(PartialMBookRecordingDAONew.getMbRefNumber(context, referenceNumber));
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            PartialMBookRecordingDAONew.updateMBookRecording(context, mBookRecordingEntity, 1);
        }

        ((GPMSApplication) ((MainActivity) context).getApplication()).requestForcedSync();
        return mBookRecordingEntity;
    }

    /**
     * Save partial m book.
     *
     * @param context              the context
     * @param mBookRecordingEntity the m book recording entity
     */
//For check measurement
    public static void savePartialMBook(Context context, MBookRecordingEntity mBookRecordingEntity) {
        mBookRecordingEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());
        mBookRecordingEntity.setIsCheckMeasurement(DBUtils.MBOOK_CHECK_MEASUREMENT);
        mBookRecordingEntity.setCreatedAt(new Date().getTime());
        mBookRecordingEntity.setBoqMeasurementsList(((MainActivity) context).getAllMeasurement());
        if (mBookRecordingEntity.getMainMbReferenceNumber() == null) {
            mBookRecordingEntity.setMainMbReferenceNumber(mBookRecordingEntity.getMbReferenceNumber());
        }
        Location location = ((MainActivity) context).getLastLocation();
        if (location != null) {
            mBookRecordingEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
        }
        MBookRecordingEntity entity = PartialMBookRecordingDAONew.loadSingleMBRecording(mBookRecordingEntity.getReferenceNumber(), context);
        if (entity != null) {
            PartialMBookRecordingDAONew.updateMBookRecording(context, mBookRecordingEntity, 1);
        } else {
            PartialMBookRecordingDAONew.savePartialMBookRecording(mBookRecordingEntity, 1, context);
            // MBookRecordingDAONew.deleteMBookRecording(context.getContentResolver(), mBookRecordingEntity.getReferenceNumber());
        }

        if (mBookRecordingEntity.getMainMbReferenceNumber() != null) {
            MBookRecordingDAONew.updateFlagForCheckM(context, mBookRecordingEntity.getMainMbReferenceNumber());
        } else {
            MBookRecordingDAONew.updateFlagForCheckM(context, mBookRecordingEntity.getMbReferenceNumber());
        }

        ((MainActivity) context).setmBookRecordingEntity(null);
        ((MainActivity) context).onBack();
        Toast.makeText(context, context.getString(R.string.save_draft), Toast.LENGTH_LONG).show();
        ((GPMSApplication) ((MainActivity) context).getApplication()).requestForcedSync();
    }

    /**
     * Gets transfer gcm preferences.
     *
     * @param context the context
     * @return the transfer gcm preferences
     */
    public static SharedPreferences getTransferGCMPreferences(Context context) {
        return context.getSharedPreferences(
                context.getString(R.string.transfer_preferences),
                Context.MODE_PRIVATE);
    }

    /**
     * Is transferred boolean.
     *
     * @param context the context
     * @param workId  the work id
     * @return the boolean
     */
    public static boolean isTransferred(Context context, String workId) {
        SharedPreferences transferPrefs = getTransferGCMPreferences(context);
        String worksListIdsString = transferPrefs.getString(Utils.WORKS_LIST, null);

        if (transferPrefs.getBoolean(Utils.IS_ULB_TRANSFER, false)) {
            return true;
        } else if (worksListIdsString != null) {
            String[] workIds = worksListIdsString.split(",");
            if (workIds == null || workIds.length == 0) {
                return false;
            }
            for (int i = 0; i < workIds.length; i++) {
                if (workIds[i].equals(workId)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Save transferred data.
     *
     * @param context the context
     * @param json    the json
     */
    public static void saveTransferredData(Context context, String json) {
        JsonParser parser = new JsonParser();
        JsonObject transferredJson = parser.parse(json).getAsJsonObject();

        SharedPreferences preferences = Utils.getTransferGCMPreferences(context);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean(Utils.IS_ULB_TRANSFER, transferredJson.get(Utils.IS_ULB_TRANSFER).getAsBoolean());

        // Logout the User if the User transfer is ULB transfer
        if (transferredJson.get(Utils.IS_ULB_TRANSFER).getAsBoolean()) {
           /* Intent logoutIntent = new Intent("LOGOUT");
            LocalBroadcastManager.getInstance(context).sendBroadcast(logoutIntent);*/
            try {
                ((MainActivity) context).finish();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }

        if (transferredJson.get(Utils.WORKS_LIST) != null) {
            JsonArray worksList = transferredJson.get(Utils.WORKS_LIST).getAsJsonArray();

            if (worksList != null) {
                String workIdsList = "";

                int workIdsSize = worksList.size();
                workIdsSize -= 1;

                for (int i = 0; i < workIdsSize; i++) {
                    workIdsList += worksList.get(i).getAsString() + ",";
                }

                workIdsList += worksList.get(workIdsSize);

                if (workIdsList.length() > 0) {
                    editor.putString(Utils.WORKS_LIST, workIdsList);
                }
            }
        }

        editor.apply();
    }

    /**
     * This method will return true if the employee got transferred
     *
     * @param context the context
     * @return boolean
     */
    public static boolean isULBTransferred(Context context) {
        SharedPreferences transferPrefs = getTransferGCMPreferences(context);

        return transferPrefs.getBoolean(Utils.IS_ULB_TRANSFER, false);

    }

    /**
     * This method will return true if the work is transferred
     *
     * @param context the context
     * @return boolean
     */
    public static boolean isWorkTransferred(Context context) {
        SharedPreferences transferPrefs = getTransferGCMPreferences(context);
        String worksListIdsString = transferPrefs.getString(Utils.WORKS_LIST, null);

        if (worksListIdsString != null) {
            String[] workIds = worksListIdsString.split(",");
            return workIds != null && workIds.length != 0;
        }

        return false;
    }

    /**
     * This method will return true if the work is transferred
     *
     * @param context the context
     * @return string [ ]
     */
    public static String[] getTransferredWorks(Context context) {
        SharedPreferences transferPrefs = getTransferGCMPreferences(context);
        String worksListIdsString = transferPrefs.getString(Utils.WORKS_LIST, null);

        if (worksListIdsString != null) {
            String[] workIds = worksListIdsString.split(",");

            if (workIds != null && workIds.length != 0) {
                for (int i = 0; i < workIds.length; i++) {
                    workIds[i] = workIds[i].replace(",", "").replace("\"", "");
                }
                return workIds;
            }
        }

        return null;
    }


    /**
     * Gets the current year as int value
     *
     * @return current year
     */
    public static int getCurrentYear() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(Calendar.YEAR);
    }

    /**
     * Get count of unread estimates from the list
     *
     * @param estimationsList List of estimations to get the unread estimates count
     * @return number of unread estimations
     */
    public static int getUnreadEstimatesCount(List<LineEstimationListEntity> estimationsList) {
        int unreadCount = 0;
        for (LineEstimationListEntity entity : estimationsList) {
           /* if (entity.getReadStatus() == DBUtils.INBOX_UNREAD) {
                unreadCount++;
            }*/
        }
        return unreadCount;
    }

    /**
     * Get count of unread estimates from the list
     *
     * @param detailedEstimationsList List of estimations to get the unread estimates count
     * @return number of unread estimations
     */
    public static int getUnreadDetailedEstimatesCount(List<DetailedEstimationsListEntity> detailedEstimationsList) {
        int unreadCount = 0;
        for (DetailedEstimationsListEntity entity : detailedEstimationsList) {
            if (entity.getReadStatus() == DBUtils.INBOX_UNREAD) {
                unreadCount++;
            }
        }
        return unreadCount;
    }

    /**
     * Show context menu alert dialog.
     *
     * @param activity the activity
     * @param x        the x
     * @param y        the y
     * @param listener the listener
     * @return the alert dialog
     */
    public static AlertDialog showContextMenu(Activity activity, int x, int y, View.OnClickListener listener) {
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View dialogView = inflater.inflate(R.layout.mbook_context_menu, null);


        LinearLayout remark_ll = (LinearLayout) dialogView.findViewById(R.id.remark_ll);
        LinearLayout calc_ll = (LinearLayout) dialogView.findViewById(R.id.calc_ll);
        LinearLayout copy_ll = (LinearLayout) dialogView.findViewById(R.id.copy_ll);
        LinearLayout paste_ll = (LinearLayout) dialogView.findViewById(R.id.paste_ll);

        remark_ll.setOnClickListener(listener);
        calc_ll.setOnClickListener(listener);
        copy_ll.setOnClickListener(listener);
        paste_ll.setOnClickListener(listener);
      /*  remark_iv.setOnClickListener(listener);
        calculator_iv.setOnClickListener(listener);
        copy_iv.setOnClickListener(listener);
        paste_iv.setOnClickListener(listener);*/

        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        AlertDialog dialog = builder.create();
        dialog.setView(dialogView);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        WindowManager.LayoutParams wmlp = dialog.getWindow().getAttributes();
        wmlp.gravity = Gravity.TOP | Gravity.LEFT;
        wmlp.x = x;   //x position
        wmlp.y = y;   //y position
        wmlp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        wmlp.height = WindowManager.LayoutParams.WRAP_CONTENT;
        dialog.show();
        dialog.getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
        return dialog;
    }

    /**
     * This method will copy text to clipboard
     *
     * @param context the context
     * @param text    the text
     */
    public static void copyToClipBoard(Context context, String text) {
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("Address", text);
        clipboard.setPrimaryClip(clip);
    }

    /**
     * This method will retrieve text from clipboard
     *
     * @param context the context
     * @return text from clip board
     */
    public static String getTextFromClipBoard(Context context) {
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = clipboard.getPrimaryClip();
        ClipData.Item item;
        if (clip != null) {
            item = clip.getItemAt(0);
            try {
                if (item != null) {
                    return item.getText().toString();
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
        return "";
    }

    /**
     * Clear clip board.
     *
     * @param context the context
     */
    public static void clearClipBoard(Context context) {
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);

        clipboard.setText(null);
    }

    /**
     * Show mbook deviation comment dialog.
     *
     * @param context the context
     * @param row     the row
     * @param enable  the enable
     */
    public static void showMbookDeviationCommentDialog(final Context context, final View row, boolean enable) {
        final EditText quantity_tv = (EditText) row.findViewById(R.id.quantity_et);
        final EditText description_et = (EditText) row.findViewById(R.id.description_et);
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View dialogView = inflater.inflate(R.layout.mbook_description_dialog, null);
        LinearLayout dialogLayout = (LinearLayout) dialogView.findViewById(R.id.dialog_ll);
        addMbookDescriptionChild(quantity_tv, dialogLayout, "Quantity", inflater, enable);
        addMbookDescriptionChild(description_et, dialogLayout, "Description", inflater, enable);
        final AlertDialog.Builder alert = new AlertDialog.Builder(context);
        alert.setView(dialogView);
        alert.setPositiveButton(context.getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int whichButton) {
                        //todo check update description method "" parameter
                        // for the deviation there is no UOM. So we just assinged 0 for method signature purpose.
                        updateDescription(context, row, "");
                        Utils.hideSoftKeyBoard((Activity) context);
                    }
                });
        // alert.setNegativeButton(context.getString(R.string.close), null);
        alert.setCancelable(false);
        alert.show();
    }

    /**
     * Add mbook description child.
     *
     * @param editText     the edit text
     * @param parentLayout the parent layout
     * @param label        the label
     * @param inflater     the inflater
     * @param enable       the enable
     */
    public static void addMbookDescriptionChild(final EditText editText, LinearLayout parentLayout, String label, LayoutInflater inflater, boolean enable) {
        try {
            if (editText == null || editText.getVisibility() == View.GONE) {
                return;
            }
            final LinearLayout lengthLayout = (LinearLayout) inflater.inflate(R.layout.mbook_description_dilaog_item, null);
            TextView label_tv = (TextView) lengthLayout.findViewById(R.id.label_tv);
            EditText nonEditable_tv = (EditText) lengthLayout.findViewById(R.id.non_editable_tv);
            final EditText editable_tv = (EditText) lengthLayout.findViewById(R.id.editable_tv);

            label_tv.setText(label + ":");
            String str_pi = "";
            if (editText.getTag(R.string.non_editable) != null) {
                str_pi = editText.getTag(R.string.non_editable).toString();
            }
            if (editText.getTag(R.string.non_editable).toString().trim().length() != 0) {
                String s1 = editText.getTag(R.string.non_editable).toString();
                if (s1.contains("&pi;")) {
                    str_pi = s1.replace("&pi;", "π");
                }
                nonEditable_tv.setText(str_pi);
            } else {
                nonEditable_tv.setVisibility(View.GONE);
            }
            String str_pi2 = editText.getTag(R.string.editable).toString();
            if (editText.getTag(R.string.editable).toString().trim().length() != 0) {
                String s1 = editText.getTag(R.string.editable).toString();
                if (s1.contains("&pi;")) {
                    str_pi2 = s1.replace("&pi;", "π");
                }
                editable_tv.setText(str_pi2);
            }

            editable_tv.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    editText.setTag(R.string.editable, s.toString());
                }

                @Override
                public void afterTextChanged(Editable s) {
                }
            });

            editable_tv.setEnabled(enable);
            parentLayout.addView(lengthLayout);
        } catch (Exception e) {
            Log.w("Exception", "" + e);

        }
    }

    /**
     * This will set the expressions to description
     *
     * @param context the context
     * @param row     the row
     * @param uomName the uom name
     */
    public static void updateDescription(Context context, View row, String uomName) {
        try {
            EditText description_et = (EditText) row.findViewById(R.id.description_et);
            if (description_et.getTag(R.string.editable).toString() != null
                    && !description_et.getTag(R.string.editable).toString().isEmpty()) {
                description_et.setText(description_et.getTag(R.string.editable).toString());
            } else {
                EditText length_et = (EditText) row.findViewById(R.id.length_et);
                EditText breadth_et = (EditText) row.findViewById(R.id.breadth_et);
                EditText height_et = (EditText) row.findViewById(R.id.height_et);
                EditText number_et = (EditText) row.findViewById(R.id.numbers_et);
                EditText diameter_et = (EditText) row.findViewById(R.id.diameter_et);
                EditText coefficient_et = (EditText) row.findViewById(R.id.coefficient_et);
                EditText count_et = (EditText) row.findViewById(R.id.count_et);

                String description = "";
                if (length_et != null && length_et.getTag() != null && (length_et.getTag(R.string.non_editable).toString().trim().length() != 0 || length_et.getTag(R.string.editable).toString().trim().length() != 0)) {
                    description += context.getString(R.string.length) + ":" + length_et.getTag(R.string.non_editable).toString() + " " + length_et.getTag(R.string.editable).toString() + "\n";
                }
                try {
                    if (coefficient_et != null && coefficient_et.getTag() != null && (coefficient_et.getTag(R.string.non_editable).toString().trim().length() != 0 || coefficient_et.getTag(R.string.editable).toString().trim().length() != 0)) {
                        description += context.getString(R.string.coefficient) + ":" + coefficient_et.getTag(R.string.non_editable).toString() + " " + coefficient_et.getTag(R.string.editable).toString() + "\n";
                    }
                } catch (Exception e) {

                }
                if (breadth_et != null && breadth_et.getTag() != null && (breadth_et.getTag(R.string.non_editable).toString().trim().length() != 0 || breadth_et.getTag(R.string.editable).toString().trim().length() != 0)) {
                    description += context.getString(R.string.breadth) + ": " + breadth_et.getTag(R.string.non_editable).toString() + " " + breadth_et.getTag(R.string.editable).toString() + "\n";
                }
                if (height_et != null && height_et.getTag() != null && (height_et.getTag(R.string.non_editable).toString().trim().length() != 0 || height_et.getTag(R.string.editable).toString().trim().length() != 0)) {
                    description += context.getString(R.string.height) + ": " + height_et.getTag(R.string.non_editable).toString() + " " + height_et.getTag(R.string.editable).toString() + "\n";
                }
                if (count_et != null && count_et.getTag() != null && (count_et.getTag(R.string.non_editable).toString().trim().length() != 0 || count_et.getTag(R.string.editable).toString().trim().length() != 0)) {
                    description += context.getString(R.string.count) + ": " + count_et.getTag(R.string.non_editable).toString() + " " + count_et.getTag(R.string.editable).toString() + "\n";
                }
                if (number_et != null && number_et.getTag() != null && (number_et.getTag(R.string.non_editable).toString().trim().length() != 0 || number_et.getTag(R.string.editable).toString().trim().length() != 0)) {
                    description += context.getString(R.string.Number) + ": " + number_et.getTag(R.string.non_editable).toString() + " " + number_et.getTag(R.string.editable).toString() + "\n";
                }

                String des = description;
                if (description.contains("&pi;")) {
                    des = description.replace("&pi;", "π");
                }

                description_et.setText(des);
            }
        } catch (Exception e) {
            Log.w(context.getString(R.string.exception), "" + e);

        }

    }

    /**
     * Show list items details.
     *
     * @param context  the context
     * @param listView the list view
     */
    public static void showListItemsDetails(final Context context, ListView listView) {
        itemShown = 0;
        listView.setOnScrollListener(new AbsListView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {
            }

            @Override
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                int currentItem = firstVisibleItem + visibleItemCount;
                if (currentItem != itemShown) {
                    final Toast toast = Toast.makeText(
                            context,
                            currentItem + " of " + totalItemCount,
                            Toast.LENGTH_LONG);
                    toast.show();

                    Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            toast.cancel();
                        }
                    }, 800);
                    itemShown = currentItem;
                }
            }
        });
    }

    /**
     * Format the quantity upto three decimal places
     *
     * @param quantity The value to be formatted
     * @return The formatted value
     */
    public static String getQuantity(double quantity) {
        return String.format("%." + SPHelper.getMbookPrecision() + "f", quantity);
    }

    /**
     * Gets quantity 2.
     *
     * @param quantity the quantity
     * @return the quantity 2
     */
    public static double getQuantity2(double quantity) {
        return Double.parseDouble(new DecimalFormat(".##").format(quantity));
    }

    /**
     * Gets check measure percentage.
     *
     * @param checkedQuantity the checked quantity
     * @param totalExQuantity the total ex quantity
     * @return the check measure percentage
     */
    public static double getCheckMeasurePercentage(double checkedQuantity, double totalExQuantity) {
        return checkedQuantity / totalExQuantity * 100;
    }

    /**
     * Format the amount upto two decimal places
     *
     * @param amount The value to be formatted
     * @return The formatted value appended with rupee symbol
     */
    public static String getAmount(double amount) {
        Locale indian = new Locale("en", "IN");
        NumberFormat indianFormat = NumberFormat.getCurrencyInstance(indian);
        return indianFormat.format(amount);
    }

    /**
     * Gets path.
     *
     * @param context the context
     * @param uri     the uri
     * @return the path
     */
    public static String getPath(Context context, Uri uri) {
//        Log.w("Utils", "uri scheme : " + uri.getScheme());
//        Log.w("Utils", "uri path : " + uri.getPath());
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            String[] projection = {"_data"};
            Cursor cursor;

            try {
                cursor = context.getContentResolver().query(uri, projection, null, null, null);
                int column_index = cursor.getColumnIndexOrThrow("_data");
                if (cursor.moveToFirst()) {
                    return cursor.getString(column_index);
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        } else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }

        return null;
    }

    /**
     * Address string.
     *
     * @param context  the context
     * @param location the location
     * @return the string
     */
    public static String address(Context context, Location location) {
        Geocoder geocoder;
        String gpsAddress = null;
        List<Address> addresses = null;
        geocoder = new Geocoder(context, Locale.getDefault());

        try {
            addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5

// String knownName = addresses.get(0).getFeatureName(); //
// Log.w("address",addresses.toString());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        if (addresses != null && addresses.size() > 0) {
            Address address = addresses.get(0);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < address.getMaxAddressLineIndex(); i++) {
                sb.append(address.getAddressLine(i) + ",");
            }
/* sb.append(address.getLocality());
sb.append(address.getPostalCode());
sb.append(address.getCountryName());*/
            gpsAddress = sb.toString();
        }

        return gpsAddress;
    }

    /**
     * Show location accuracy.
     *
     * @param context     the context
     * @param accuracy_tv the accuracy tv
     */
    public static void showLocationAccuracy(Context context, TextView accuracy_tv) {
        Location location = ((MainActivity) context).getLastLocation();
//        Log.w("SnapshotFrag", "Location : " + location);
        if (location != null) {
            int accuracy = (int) location.getAccuracy();
            //    Toast.makeText(context, "Location Accuracy : " + accuracy + " meters", Toast.LENGTH_SHORT).show();
            accuracy_tv.setText("Location Accuracy : " + accuracy + " meters");
        }
        /*final Handler handler = new Handler();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                Location location = ((MainActivity) context).getLastLocation();
                Log.w("SnapshotFrag", "Location : " + location);
                if (location != null) {
                    int accuracy = (int) location.getAccuracy();
                //    Toast.makeText(context, "Location Accuracy : " + accuracy + " meters", Toast.LENGTH_SHORT).show();
                    accuracy_tv.setText("Location Accuracy : " + accuracy + " meters");
                }
                handler.postDelayed(this, 5000);
            }
        };

        handler.postDelayed(runnable, 100);*/
    }

    /**
     * Gets address.
     *
     * @param latitude  the latitude
     * @param longitude the longitude
     * @param context   the context
     * @return the address
     */
    public static String getAddress(double latitude, double longitude, Context context) {
        String addressName = null;
        Geocoder geocoder;
        List<Address> addresses;
        geocoder = new Geocoder(context, Locale.getDefault());

        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
            String address = addresses.get(0).getAddressLine(0); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
            String city = addresses.get(0).getLocality();
            String state = addresses.get(0).getAdminArea();
            String country = addresses.get(0).getCountryName();
            String postalCode = addresses.get(0).getPostalCode();
            //    String knownName = addresses.get(0).getFeatureName();
            addressName = address + ", " + city + ", " + state + " " + postalCode + ", " + country;
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return addressName;
    }

    /**
     * Change editability of test check form.
     *
     * @param context       the context
     * @param isEditable    the is editable
     * @param rootView      the root view
     * @param testCheck_btn the test check btn
     */
    public static void changeEditabilityOfTestCheckForm(Context context, boolean isEditable,
                                                        View rootView, Button testCheck_btn) {
        TextView confirm_tv = (TextView) rootView.findViewById(R.id.confirm_tv);
        TextView edit_tv = (TextView) rootView.findViewById(R.id.edit_tv);
        TableLayout measurement_tl = (TableLayout) rootView.findViewById(R.id.measurement_tl);

        if (isEditable) {
            Utils.setDisableProperties(context, edit_tv);
            Utils.setEnableProperties(context, confirm_tv);
            Utils.setDisableProperties(context, testCheck_btn);
        } else {
            Utils.setDisableProperties(context, confirm_tv);
            Utils.setEnableProperties(context, edit_tv);
            Utils.setEnableProperties(context, testCheck_btn);
        }

        Utils.changeEditabilityOfMeasurementRowsNew(context, isEditable, measurement_tl);
    }

    /**
     * Refresh measurement data.
     *
     * @param context              the context
     * @param measurement_tl       the measurement tl
     * @param boqMeasurementEntity the boq measurement entity
     */
    public static void refreshMeasurementData(Context context, TableLayout measurement_tl,
                                              BOQMeasurementEntity boqMeasurementEntity) {
        if (measurement_tl == null || boqMeasurementEntity == null) {
            return;
        }

        List<MeasurementEntity> measurementList = boqMeasurementEntity.getMeasurementsList();
        for (int i = 1; i <= measurementList.size(); i++) {
            MeasurementEntity entity = measurementList.get(i - 1);
            final View measurement = measurement_tl.getChildAt(i);
            if (measurement == null) {
                continue;
            }
            EditText length_et = (EditText) measurement.findViewById(R.id.length_et);
            EditText breadth_et = (EditText) measurement.findViewById(R.id.breadth_et);
            EditText height_et = (EditText) measurement.findViewById(R.id.height_et);
            EditText count_et = (EditText) measurement.findViewById(R.id.count_et);
            EditText number_et = (EditText) measurement.findViewById(R.id.numbers_et);
            EditText description_et = (EditText) measurement.findViewById(R.id.description_et);

            if (length_et != null)
                length_et.setText("" + entity.getLength());

            if (breadth_et != null)
                breadth_et.setText("" + entity.getWidth());

            if (height_et != null)
                height_et.setText("" + entity.getHeight());

            number_et.setText("" + entity.getNumbers());
            count_et.setText("" + entity.getCount());

            try {
                if (entity.getDescription() != null && !entity.getDescription().isEmpty()) {
                    JsonParser parser = new JsonParser();
                    JsonObject descriptionJson = parser.parse(entity.getDescription()).getAsJsonObject();

                    if (length_et != null) {
                        JsonObject lengthJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_length));
                        length_et.setTag(R.string.non_editable, lengthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        length_et.setTag(R.string.editable, lengthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }

                    if (breadth_et != null) {
                        JsonObject breadthJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_breadth));
                        breadth_et.setTag(R.string.non_editable, breadthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        breadth_et.setTag(R.string.editable, breadthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }

                    if (height_et != null) {
                        JsonObject heightJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_height));
                        height_et.setTag(R.string.non_editable, heightJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                        height_et.setTag(R.string.editable, heightJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                    }

                    JsonObject countJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_count));
                    number_et.setTag(R.string.non_editable, countJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                    number_et.setTag(R.string.editable, countJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

                    JsonObject descJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_description));
                    description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                    description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

                    Utils.updateDescription(context, measurement, boqMeasurementEntity.getUomName());
                }

                refreshDeviationData(context, (TableLayout) measurement.findViewById(R.id.single_measurement_tl),
                        entity, boqMeasurementEntity.getUomName());
            } catch (Exception e) {

            }
        }
    }

    /**
     * Refresh deviation data.
     *
     * @param context              the context
     * @param singleMeasurement_tl the single measurement tl
     * @param measurementEntity    the measurement entity
     * @param uomName              the uom name
     */
    static void refreshDeviationData(Context context, TableLayout singleMeasurement_tl,
                                     MeasurementEntity measurementEntity, String uomName) {
        try {

            List<DeviationEntityNew> deviationsList = measurementEntity.getDeviationsEntities();
            if (deviationsList != null && !deviationsList.isEmpty()) {
                for (int j = 1; j <= deviationsList.size(); j++) {
                    View deviationView = singleMeasurement_tl.getChildAt(j);
                    DeviationEntityNew deviationEntity = deviationsList.get(j - 1);
                    if (singleMeasurement_tl != null) {
                        EditText length_et = (EditText) deviationView.findViewById(R.id.length_et);
                        EditText breadth_et = (EditText) deviationView.findViewById(R.id.breadth_et);
                        EditText height_et = (EditText) deviationView.findViewById(R.id.height_et);
                        EditText count_et = (EditText) deviationView.findViewById(R.id.count_et);
                        EditText numbers_et = (EditText) deviationView.findViewById(R.id.numbers_et);
                        EditText description_et = (EditText) deviationView.findViewById(R.id.description_et);

                        if (length_et != null)
                            length_et.setText(deviationEntity.getLength() + "");

                        if (breadth_et != null)
                            breadth_et.setText(deviationEntity.getWidth() + "");

                        if (height_et != null)
                            height_et.setText(deviationEntity.getHeight() + "");

                        numbers_et.setText(deviationEntity.getNumbers() + "");
                        count_et.setText(deviationEntity.getCount() + "");

                        try {
                            if (deviationEntity.getDescription() != null) {
                                JsonParser parser = new JsonParser();
                                JsonObject descriptionJson = parser.parse(deviationEntity.getDescription()).getAsJsonObject();

                                if (length_et != null) {
                                    JsonObject lengthJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_length));
                                    length_et.setTag(R.string.non_editable, lengthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                    length_et.setTag(R.string.editable, lengthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                                }

                                if (breadth_et != null) {
                                    JsonObject breadthJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_breadth));
                                    breadth_et.setTag(R.string.non_editable, breadthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                    breadth_et.setTag(R.string.editable, breadthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                                }

                                if (height_et != null) {
                                    JsonObject heightJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_height));
                                    height_et.setTag(R.string.non_editable, heightJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                    height_et.setTag(R.string.editable, heightJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
                                }

                                JsonObject countJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_count));
                                numbers_et.setTag(R.string.non_editable, countJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                numbers_et.setTag(R.string.editable, countJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

                                JsonObject descJson = descriptionJson.getAsJsonObject(context.getString(R.string.json_description));
                                description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
                                description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

                                Utils.updateDescription(context, singleMeasurement_tl, uomName);
                            }
                        } catch (Exception e) {

                        }
                    }
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

    /**
     * Getting text from deviation quantity edittext and removing first 5characters"( - )"
     * and returning float value
     *
     * @param quantity text from deviation quantity edittext
     * @return float quantityValue - removing first 5characters"( - )"  from quantity and returning float value
     */
    public static float gettingSubStringofDeviationQuantity(String quantity) {
        StringBuilder str = new StringBuilder(quantity);
        str.delete(0, 5);
        String qua = String.valueOf(str);
        return Float.parseFloat(qua);
    }

    /**
     * Returns the address form location object
     *
     * @param context  Context
     * @param location Location for which address has to be fetched
     * @return Address for the location
     */
    public static String getAddress(Context context, Location location) {
        Geocoder geocoder;
        String gpsAddress = null;
        List<Address> addresses = null;
        geocoder = new Geocoder(context, Locale.getDefault());

        try {
            addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        if (addresses != null && addresses.size() > 0) {
            Address address = addresses.get(0);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < address.getMaxAddressLineIndex(); i++) {
                sb.append(address.getAddressLine(i) + ",");
            }

            gpsAddress = sb.toString();
        }

        return gpsAddress;
    }

    /**
     * Gets pop up for land scape.
     *
     * @param context the context
     */
    /*
     * to show popup for better exp in landScape
     * */
    public static void getPopUpForLandScape(final Context context) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View alertLayout = inflater.inflate(R.layout.alert_dialog_for_landscape, null);
        AlertDialog.Builder alert = new AlertDialog.Builder(context);
        alert.setTitle(Html.fromHtml("<font color='#333333'>" + "GPMS" + "</font>"));
        alert.setIcon(R.drawable.ic_launcher);
        alert.setView(alertLayout);
        alert.setCancelable(true);


        final Button ok_btn = (Button) alertLayout.findViewById(R.id.ok_btn);
        final AppCompatCheckBox dont_show_cb = (AppCompatCheckBox) alertLayout.findViewById(R.id.dont_show_cb);
        SharedPreferences preferences = GCMPreferencesUtils.getGCMPreferences(context);
        final SharedPreferences.Editor editor = preferences.edit();


        final AlertDialog dialog = alert.create();

        ok_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dont_show_cb.isChecked()) {
                    editor.putBoolean("dont_show_checkbox_status", true);
                    editor.apply();
                }
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    /**
     * Gets alert dialog for boq execution.
     *
     * @param context                     the context
     * @param approvedQuantity            the approved quantity
     * @param finalQuantity               the final quantity
     * @param tempExecutedQuantity        the temp executed quantity
     * @param perExceed                   the per exceed
     * @param quantityExceed              the quantity exceed
     * @param mbRecordingExcessPercentage the mb recording excess percentage
     */
    /*
     * to show popup if BOQ execution exceed more than 100%
     * */
    public static void getAlertDialogForBOQExecution(final Context context, float approvedQuantity, float finalQuantity,
                                                     float tempExecutedQuantity, float perExceed, float quantityExceed, float mbRecordingExcessPercentage) {
        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.alert_dialog_for_boq_execution, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setTitle(Html.fromHtml("<font color='#FF0000'>" + "Alert" + "</font>"));
            alert.setIcon(R.drawable.ic_alert);
            alert.setView(alertLayout);
            alert.setCancelable(true);

            final Button ok_btn = (Button) alertLayout.findViewById(R.id.ok_btn);
            TextView approved_qty_tv = (TextView) alertLayout.findViewById(R.id.approved_qty_tv);
            TextView previous_exec_quantity_tv = (TextView) alertLayout.findViewById(R.id.previous_exec_quantity_tv);
            TextView current_executed_quantity_tv = (TextView) alertLayout.findViewById(R.id.current_executed_quantity_tv);
            TextView boq_exceeds_tv = (TextView) alertLayout.findViewById(R.id.boq_exceeds_tv);
            TextView message_tv = (TextView) alertLayout.findViewById(R.id.message_tv);

            approved_qty_tv.setText(Html.fromHtml("<b>" + approvedQuantity + "</b>"));
            previous_exec_quantity_tv.setText(Html.fromHtml("<b>" + new DecimalFormat("##.##").format(tempExecutedQuantity) + "</b>"));
            current_executed_quantity_tv.setText(Html.fromHtml("<b>" + finalQuantity + "</b>"));
            boq_exceeds_tv.setText(Html.fromHtml("BOQ Quantity Exceeds  " + "<b>" + String.format("%.2f", perExceed) + "% ( i.e, " + new DecimalFormat("##.##").format(quantityExceed) + " Quantity )" + "</b>"));
            message_tv.setText("The Excess Quantity of BOQ should not exceed more than " + mbRecordingExcessPercentage + "% on approved Quantity.");
            final AlertDialog dialog = alert.create();
            ok_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });

            dialog.show();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

    /**
     * Gets data to show alert dialog for boq exceeds.
     *
     * @param context              the context
     * @param boqMeasurementEntity the boq measurement entity
     * @param finalQuantity        the final quantity
     * @return the data to show alert dialog for boq exceeds
     */
    public static boolean getDataToShowAlertDialogForBoqExceeds(Context context, BOQMeasurementEntity boqMeasurementEntity, float finalQuantity) {
        try {

            BOQEntity tempBOQEntity = BOQDAO.getTempExecutedQuantity(context, boqMeasurementEntity.getBoqItemNumber());
            float totalQuantity = tempBOQEntity.getTempExecutedQuantity() + finalQuantity;
            boqMeasurementEntity.setTempExecutedQuantity(totalQuantity);
            float approvedQuantity = tempBOQEntity.getApprovedQuantity();
            float quantityPercentage = (totalQuantity / approvedQuantity) * 100;

            float perExceed = quantityPercentage - 100;
            float mbRecordingExcessPercentage = 0;
            try {
                mbRecordingExcessPercentage = Float.parseFloat(SPHelper.getSP(context, "mbRecordingExcessPercentage"));
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            if (perExceed > mbRecordingExcessPercentage) {
                float quantityExceed = totalQuantity - approvedQuantity;
                Utils.getAlertDialogForBOQExecution(context, approvedQuantity, finalQuantity, tempBOQEntity.getTempExecutedQuantity(), perExceed, quantityExceed, mbRecordingExcessPercentage);
                return false;
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return true;
    }

    /**
     * Sets mob req entity.
     *
     * @param context the context
     * @param data    the data
     * @return the mob req entity
     */
    public static MobileRequestEntity setMobReqEntity(Context context, String data) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        final MobileRequestEntity mobileRequestEntity = new MobileRequestEntity();
        if (loginDetails != null) {

            mobileRequestEntity.setDeviceId(Settings.Secure.getString(context.getContentResolver(),
                    Settings.Secure.ANDROID_ID));
            mobileRequestEntity.setEmployeeDesignationId(loginDetails.getEmployeeDesignationId());
            mobileRequestEntity.setDesignationId(loginDetails.getDesignationId());
            mobileRequestEntity.setIsAdmin(loginDetails.isAdmin());
            mobileRequestEntity.setIsSuperAdmin(loginDetails.isSuperAdmin());
            mobileRequestEntity.setEmployeeDesignationIds(loginDetails.getEmployeeDesignationIds());
            mobileRequestEntity.setUlbCode(loginDetails.getUlbCode());
            mobileRequestEntity.setUlbGradeId(loginDetails.getUlbGradeId());
            mobileRequestEntity.setData(data);
            mobileRequestEntity.setEmployeeId(loginDetails.getEmployeeId());
            mobileRequestEntity.setEmployeeName(loginDetails.getEmployeeName());
            mobileRequestEntity.setDesignationName(loginDetails.getDesignation());
            mobileRequestEntity.setContractorCode(loginDetails.getContractorCode());

            mobileRequestEntity.setToken("Bearer " + loginDetails.getToken());
            try {
                if (context != null && context instanceof MainActivity) {
                    mobileRequestEntity.setSenderSearchValue(((MainActivity) context).getSender());
                    mobileRequestEntity.setReceiverSearchValue(((MainActivity) context).getReceiver());
                    mobileRequestEntity.setFilterStatus(((MainActivity) context).getStatus());
                    mobileRequestEntity.setClientCode(((MainActivity) context).getClientCode());
                    mobileRequestEntity.setSearchValue(((MainActivity) context).getSearchValue());
                    mobileRequestEntity.setFilterApplied(((MainActivity) context).isApiFilterApplied());
                    if (isSuperAdmin(context)) {
                        mobileRequestEntity.setUlbCode(((MainActivity) context).getUlbCode());
                    }
                    Log.e("onFinishedFilter123", "senderSearchValue-" + mobileRequestEntity.getSenderSearchValue() +
                            "\n" + "receiverSearchValue-" + mobileRequestEntity.getReceiverSearchValue() + "  \n" +
                            "statusSearchValue-" + mobileRequestEntity.getFilterStatus() + "" + "clientCode-" + mobileRequestEntity.getClientCode()
                            + "  \n" + "searchValue-" + mobileRequestEntity.getSearchValue() + "\n" + "ulbCode-" + mobileRequestEntity.getUlbCode() + "\n" + "isFilterApplied-" + mobileRequestEntity.isFilterApplied() + "--" + ((MainActivity) context).isApiFilterApplied());

                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
//        Log.w("Http", "" + mobileRequestEntity.toString());

        return mobileRequestEntity;
    }

    /**
     * Convert to base 64 string.
     *
     * @param path the path
     * @return the string
     */
    public static String convertToBase64(String path) {
        String encodedImage = "";
        try {
            Bitmap bm = BitmapFactory.decodeFile(path);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            bm.compress(Bitmap.CompressFormat.JPEG, 80, baos);
            //bm is the bitmap object
            byte[] b = baos.toByteArray();
            encodedImage =  Base64.encodeToString(b, Base64.NO_WRAP);
        }catch (Exception e){
            e.printStackTrace();
        }
        return encodedImage;
    }

    public static String convertToBase64(Bitmap path) {
        String encodedImage = "";
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            path.compress(Bitmap.CompressFormat.JPEG, 80, baos);
            //bm is the bitmap object
            byte[] b = baos.toByteArray();
            encodedImage =  Base64.encodeToString(b, Base64.NO_WRAP);
        }catch (Exception e){
            e.printStackTrace();
        }
        return encodedImage;
    }

    /**
     * Convert to base 64 sign string.
     *
     * @param path the path
     * @return the string
     */
    public static String convertToBase64Sign(String path) {
        Bitmap bitmap = BitmapFactory.decodeFile(path);
        Bitmap immagex = Bitmap.createScaledBitmap(bitmap, 350, 350, true);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        immagex.compress(Bitmap.CompressFormat.PNG, 80, baos);
        byte[] b = baos.toByteArray();
        String encodedImageSign = Base64.encodeToString(b, Base64.NO_WRAP);

        return encodedImageSign;
    }

    /**
     * Convert url to base 64 string.
     *
     * @param url the url
     * @return the string
     */
    public static String convertUrlToBase64(String url) {
        URL newurl;
        Bitmap bitmap;
        String base64 = "";
        try {
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);
            newurl = new URL(url);
            bitmap = BitmapFactory.decodeStream(newurl.openConnection().getInputStream());
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 70, outputStream);
            base64 = Base64.encodeToString(outputStream.toByteArray(), Base64.NO_WRAP);
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return base64;
    }

    /**
     * Convert url to bitmap bitmap.
     *
     * @param url the url
     * @return the bitmap
     */
    public static Bitmap convertUrlToBitmap(String url) {
        URL newurl;
        Bitmap bitmap = null;
        String base64 = "";
        try {
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);
            newurl = new URL(url);
            bitmap = BitmapFactory.decodeStream(newurl.openConnection().getInputStream());
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 70, outputStream);
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return bitmap;
    }

    /**
     * Convert base 64 to bitmap bitmap.
     *
     * @param base64Str the base 64 str
     * @return the bitmap
     * @throws IllegalArgumentException the illegal argument exception
     */
    public static Bitmap convertBase64ToBitmap(String base64Str) throws IllegalArgumentException {
        byte[] decodedBytes = null;
        try {
            decodedBytes = Base64.decode(
                    base64Str.substring(base64Str.indexOf(",") + 1),
                    Base64.NO_WRAP
            );
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }


    // converting Video file to Base 64


    public static String convertVideoTOBase64(Uri filePath, Context context) {

        InputStream inputStream = null;
        try {
            inputStream = context.getContentResolver().openInputStream(filePath);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        int bufferSize = 1024;
        byte[] buffer = new byte[bufferSize];
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        int len = 0;
        try {
            while ((len = inputStream.read(buffer)) != -1) {
                byteBuffer.write(buffer, 0, len);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("converted!");

        String videoData = "";
        //Converting bytes into base64
        videoData = Base64.encodeToString(byteBuffer.toByteArray(), Base64.DEFAULT);
        Log.d("VideoData**>  ", videoData);

        String sinSaltoFinal2 = videoData.trim();
        String sinsinSalto2 = sinSaltoFinal2.replaceAll("\n", "");
        Log.d("VideoData**>  ", sinsinSalto2);
        return sinsinSalto2;
    }

    /**
     * Failure case void.
     *
     * @param context        the context
     * @param progressDialog the progress dialog
     * @param t              the t
     * @return the void
     */
    public static Void failureCase(Context context, ProgressDialog progressDialog, String t) {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        // Log.w("Http", t);
        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
        return null;
    }

    /**
     * Failure case void.
     *
     * @param context     the context
     * @param progressBar the progress bar
     * @param t           the t
     * @return the void
     */
    public static Void failureCase(Context context, ProgressBar progressBar, String t) {
        progressBar.setVisibility(View.GONE);
        // Log.w("Http", t);
        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
        return null;
    }

    /**
     * Session expired void.
     *
     * @param context the context
     * @param message the message
     * @return the void
     */
    public static Void sessionExpired(final Context context, String message) {
        try {
            AlertDialog.Builder b = new AlertDialog.Builder(context)
                    .setMessage(message)
                    .setPositiveButton("OK",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int whichButton) {
                                    DBUtils.logout(context);
                                }
                            }
                    );

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                b.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public void onDismiss(DialogInterface dialog) {
                        DBUtils.logout(context);
                    }
                });
            }
            b.show();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return null;

    }

    /**
     * Sets admin mob req entity.
     *
     * @param context the context
     * @param data    the data
     * @return the admin mob req entity
     */
    public static AdminMobileReqEntity setAdminMobReqEntity(Context context, String data) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        AdminMobileReqEntity adminMobReqEntity = null;
        if (loginDetails != null) {
            adminMobReqEntity = new AdminMobileReqEntity();
            adminMobReqEntity.setEmployeeId(loginDetails.getEmployeeId());
            if (!loginDetails.isSuperAdmin()) {
                adminMobReqEntity.setUlbCode(loginDetails.getUlbCode());
                adminMobReqEntity.setEmployeeDesignationId(loginDetails.getEmployeeDesignationId());
            }
            adminMobReqEntity.setDesignationId(loginDetails.getDesignationId());
            adminMobReqEntity.setAdmin(loginDetails.isAdmin());
            adminMobReqEntity.setSuperAdmin(loginDetails.isSuperAdmin());
            adminMobReqEntity.setData(data);
            adminMobReqEntity.setToken("Bearer " + loginDetails.getToken());
        }
//        Log.w("Http", "" + adminMobReqEntity.toString());

        return adminMobReqEntity;
    }

    /**
     * Change read status data.
     *
     * @param context the context
     * @param winCode the win code
     * @param type    the type
     */
    public static void changeReadStatusData(final Context context, final String winCode, final ReadStatusType type) {
        //  final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setReadStatusType(type);
//        Log.w("Http", "" + mobileRequestEntity.toString());
        apiService.updateReadStatus(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
//                Log.w("Http", "" + response.toString());
                //    dialog.dismiss();
                if (response.code() == Utils.OK) {
                    try {

                        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                        UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context, loginDetails.getEmployeeDesignationId());
                        int unreadCount;
                        switch (type) {

                            case ESTIMATION:
                                unreadCount = unreadCountEntity.getUnreadEstimatesCount();
                                UnreadCountDAO.updateUnreadCount
                                        (context, type, loginDetails.getEmployeeDesignationId(), --unreadCount);
                                break;
                            case DETAILED_ESTIMATION:
                                unreadCount = unreadCountEntity.getUnreadDetailedEstimatesCount();
                                UnreadCountDAO.updateUnreadCount
                                        (context, type, loginDetails.getEmployeeDesignationId(), --unreadCount);
                                break;
                            case PROCUREMENT:
                                unreadCount = unreadCountEntity.getUnreadProcurementsCount();
                                UnreadCountDAO.updateUnreadCount
                                        (context, type, loginDetails.getEmployeeDesignationId(), --unreadCount);
                                break;
                            case ADMIN_SANCTION:
                                unreadCount = unreadCountEntity.getUnreadAsnCount();
                                UnreadCountDAO.updateUnreadCount
                                        (context, type, loginDetails.getEmployeeDesignationId(), --unreadCount);
                                break;

                            case AUTHORIY_RECORD:
                                unreadCount = unreadCountEntity.getUnreadAsnCount();
                                UnreadCountDAO.updateUnreadCount
                                        (context, type, loginDetails.getEmployeeDesignationId(), --unreadCount);
                                break;
                            case TECHNICAL_SANCTION:
                                unreadCount = unreadCountEntity.getUnreadTsnCount();
                                UnreadCountDAO.updateUnreadCount
                                        (context, type, loginDetails.getEmployeeDesignationId(), --unreadCount);
                                break;
                            case MILESTONE:
                                Type listType = new TypeToken<List<QCInspectionListEntity>>() {
                                }.getType();
                                GsonBuilder builder = new GsonBuilder();
                                //    builder.registerTypeAdapter(Date.class, new JsonDateDeserializer());
                                ArrayList<String> idList = builder.create().fromJson(winCode,
                                        listType);
                                for (String refId : idList) {
                                    MilestoneReadStatusDAO.changeReadStatusSent(context, refId);

                                }
                                // Below code is for sending broadcast to the outbox after the sync for refreshing the page.
                                Intent outBoxIntent = new Intent();
                                outBoxIntent.setAction("OUTBOX_REFRESH");
                                outBoxIntent.putExtra("type", "end");
                                if (context != null) {
                                    context.sendBroadcast(outBoxIntent);
                                }
                                //winCode is recordId and already updating in list
                                //  MilestoneReadStatusDAO.changeReadStatusSent(context.getContentResolver(), winCode);
                                break;
                            case CHECK_MEASURE:
                                //wincode is mbReferenceNumber
                                Type listType1 = new TypeToken<List<QCInspectionListEntity>>() {
                                }.getType();
                                GsonBuilder builder1 = new GsonBuilder();
                                //    builder.registerTypeAdapter(Date.class, new JsonDateDeserializer());
                                ArrayList<String> idList1 = builder1.create().fromJson(winCode,
                                        listType1);
                                for (String refId : idList1) {
                                    MBookRecordingDAONew.changeReadStatusSent(context, refId);

                                }

                                // Below code is for sending broadcast to the outbox after the sync for refreshing the page.
                                Intent outBoxIntent1 = new Intent();
                                outBoxIntent1.setAction("OUTBOX_REFRESH");
                                outBoxIntent1.putExtra("type", "end");
                                if (context != null) {
                                    context.sendBroadcast(outBoxIntent1);
                                }
                                break;

                        }

                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                // Utils.failureCase(context, dialog, t.toString());
            }
        });

    }

    /**
     * Save partial adhoc m book.
     *
     * @param context  the context
     * @param workName the work name
     */
//    public static void savePartialAdhocMBook(Context context, String workName) {
//        String referenceNumber = null;
//        MBookRecordingEntity mBookRecordingEntity = ((MainActivity) context).getmBookRecordingEntity();
//        if (mBookRecordingEntity != null) {
//            referenceNumber = mBookRecordingEntity.getReferenceNumber();
//        } else {
//            mBookRecordingEntity = new MBookRecordingEntity();
//        }
//
//        List<BOQMeasurementEntity> boqMeasurementEntityList = ((MainActivity) context).getAllMeasurement();
//
//        mBookRecordingEntity.setBoqMeasurementsList(boqMeasurementEntityList);
//        mBookRecordingEntity.setEmployeeId(Utils.getLoginDetails(context).getEmployeeDesignationId());
//        mBookRecordingEntity.setWorkName(workName);
//        mBookRecordingEntity.setCreatedAt(new Date().getTime());
//        if (referenceNumber == null) {
//            mBookRecordingEntity.setReferenceNumber(ReferenceNumberUtils.generateReferenceNumber(Utils.CAPTURE_ADHOC_MBOOK));
//            PartialAdhocMBookRecordingDAONew.saveMBookRecording(context, mBookRecordingEntity);
//        } else {
//            mBookRecordingEntity.setReferenceNumber(referenceNumber);
//            PartialAdhocMBookRecordingDAONew.updateMBookRecording(context, mBookRecordingEntity, 1);
//        }
//
//        ((MainActivity) context).setmBookRecordingEntity(null);
//        ((MainActivity) context).onBack();
//        Toast.makeText(context, context.getString(R.string.save_draft), Toast.LENGTH_LONG).show();
//    }

    /**
     * Validate deduction boolean.
     *
     * @param context              the context
     * @param quantity             the quantity
     * @param measurement_quantity the measurement quantity
     * @param quantity_et          the quantity et
     * @return the boolean
     */
    public static boolean validateDeduction(Context context, String quantity, float measurement_quantity, EditText quantity_et) {
        if (gettingSubStringofDeviationQuantity(quantity) > measurement_quantity) {
            quantity_et.setError(context.getString(R.string.lessthan_measurement_qty));
            Toast.makeText(context, context.getResources().getString(R.string.deduction_worning), Toast.LENGTH_SHORT).show();
            return false;
        } else
            return true;
    }

    /**
     * Validate deduction ua boolean.
     *
     * @param context              the context
     * @param quantity             the quantity
     * @param measurement_quantity the measurement quantity
     * @param quantity_et          the quantity et
     * @return the boolean
     */
    public static boolean validateDeductionUA(Context context, String quantity, float measurement_quantity, EditText quantity_et) {
        if (Float.parseFloat(quantity) > measurement_quantity) {
            quantity_et.setError(context.getString(R.string.lessthan_measurement_qty));
            Toast.makeText(context, context.getResources().getString(R.string.deduction_worning), Toast.LENGTH_SHORT).show();
            return false;
        } else
            return true;
    }

    /**
     * Show message.
     *
     * @param context  the context
     * @param winCode  the win code
     * @param resolver the resolver
     */
    public static void showMessage(Context context, String winCode, ContentResolver resolver) {
        String message = "";
        int type = WorkDAO.messageForValidation(context, winCode);
        switch (type) {
            case DBUtils.MESSAGE_ISACTIVE:
                message = context.getResources().getString(R.string.in_active_work);
                break;
            case DBUtils.MESSAGE_ISBILLGENERATED:
                message = context.getResources().getString(R.string.bill_generated_alert);
                break;
            case DBUtils.MESSAGE_ISACTIVEUSER:
                message = context.getResources().getString(R.string.permission_denied);
                break;
        }
        Toast.makeText(context, "" + message, Toast.LENGTH_SHORT).show();
    }

    /**
     * Request for counts.
     *
     * @param context  the context
     * @param resolver the resolver
     */
    public static void requestForCounts(final Context context, final ContentResolver resolver) {
        APIService apiService = ApiUtils.getAPIService();
//        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.getCount(mobileRequestEntity).enqueue(new Callback<UnreadCountForAllEntity>() {
            @Override
            public void onResponse(Call<UnreadCountForAllEntity> call, Response<UnreadCountForAllEntity> response) {
//                Log.w("Http", response.toString());
                //    dialog.dismiss();
                if (response.isSuccessful()) {
                    UnreadCountForAllEntity entity = response.body();
                    try {
                        if (entity != null) {
                            UnreadCountDAO.saveOrUpdateUnreadCountAdmin(context, entity);
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    //   Utils.sessionExpired(context, "" + msg);
                } else {
                    /*Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();*/
                }

            }

            @Override
            public void onFailure(Call<UnreadCountForAllEntity> call, Throwable t) {
                t.printStackTrace();
                /*Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();*/
            }
        });
    }


    /**
     * Float to number string.
     *
     * @param d the d
     * @return the string
     */
    public static String floatToNumber(double d) {
        if (d == (long) d)
            return String.format("%d", (long) d);
        else
            return String.format("%s", d);
    }

    /**
     * Round two decimals double.
     *
     * @param d the d
     * @return the double
     */
    public static double roundTwoDecimals(double d) {
        double finalValue = Math.round(d * 100.000) / 100.000;

        return finalValue;
    }

    /**
     * Round one decimals big dec double.
     *
     * @param d the d
     * @return the double
     */
    public static double roundOneDecimalsBigDec(double d) {

        BigDecimal bd = new BigDecimal(d).setScale(1, RoundingMode.HALF_UP);
        double finalValue = bd.doubleValue();

        return finalValue;
    }

    /**
     * Round two decimals big dec double.
     *
     * @param d the d
     * @return the double
     */
    public static double roundTwoDecimalsBigDec(double d) {

        BigDecimal bd = new BigDecimal(d).setScale(2, RoundingMode.HALF_UP);
        double finalValue = bd.doubleValue();

        return finalValue;
    }

    /**
     * Round three decimals big dec double.
     *
     * @param d the d
     * @return the double
     */
    public static double roundThreeDecimalsBigDec(double d) {

        BigDecimal bd = new BigDecimal(d).setScale(3, RoundingMode.HALF_UP);
        double finalValue = bd.doubleValue();

        return finalValue;
    }

    /**
     * Calculating coeficient float.
     *
     * @param diameter_et the diameter et
     * @return the float
     */
    /*Giving static values for coeficient as per indian standards
     * Example: if diameter is 4 coeficient will be 0.099
     * */
    public static float calculatingCoeficient(EditText diameter_et) {
        float diameter = Float.parseFloat(diameter_et.getText().toString());
        float coeficient = 0;
        switch ((int) diameter) {
            case 4:
                coeficient = (float) 0.099;
                break;
            case 5:
                coeficient = (float) 0.154;
                break;
            case 6:
                coeficient = (float) 0.222;
                break;
            case 8:
                coeficient = (float) 0.395;
                break;
            case 10:
                coeficient = (float) 0.617;
                break;
            case 12:
                coeficient = (float) 0.888;
                break;
            case 16:
                coeficient = (float) 1.58;
                break;
            case 20:
                coeficient = (float) 2.47;
                break;
            case 25:
                coeficient = (float) 3.85;
                break;
            case 28:
                coeficient = (float) 4.83;
                break;
            case 32:
                coeficient = (float) 6.31;
                break;
            case 36:
                coeficient = (float) 7.99;
                break;
            case 40:
                coeficient = (float) 9.86;
                break;
            default:
                //  coeficient = (float) 0;
                coeficient = (float) getQuantity2(((int) diameter * (int) diameter) / 162);


                break;

        }
        return coeficient;
    }

    /**
     * Display wards locality.
     *
     * @param context  the context
     * @param ward     the ward
     * @param locality the locality
     * @param ward_tv  the ward tv
     */
//setting wards and localities in textview
    public static void displayWardsLocality(Context context, String ward, String locality, TextView ward_tv) {
        String location = "";
        String wardLable, localityLable;
        wardLable = SPHelper.getSP(context, "wardLableName");
        localityLable = SPHelper.getSP(context, "localityLableName");
        if (locality != null) {
            location = ward + " ( " + wardLable + " ) - " +
                    locality + " ( " + localityLable + " )";
        } else {
            location = ward + " ( " + ward + " )";
        }
        ward_tv.setText("" + location);
    }

    /**
     * Choose.
     *
     * @param context the context
     */
    public static void choose(Context context) {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
        intent.setType("file/*");
        ((Activity) context).startActivityForResult(intent, 100);
    }

    /**
     * Select all measurements.
     *
     * @param context     the context
     * @param checkStatus the check status
     * @param rootView    the root view
     */
    public static void selectAllMeasurements(Context context, boolean checkStatus, View rootView) {
        ImageView addMeasurement_iv = (ImageView) rootView.findViewById(R.id.add_measurement_bottom_iv);
        TableLayout measurement_tl = (TableLayout) rootView.findViewById(R.id.measurement_tl);


        Utils.selectAllMeasurements(context, checkStatus, measurement_tl);


    }

    /**
     * Select all measurements.
     *
     * @param context           the context
     * @param checkStatus       the check status
     * @param measurementLayout the measurement layout
     */
    public static void selectAllMeasurements(Context context, boolean checkStatus, TableLayout measurementLayout) {
        int noOfMeasurements = measurementLayout.getChildCount();
        for (int i = 1; i < noOfMeasurements; i++) {
            View view = measurementLayout.getChildAt(i);
            if (view != null) {
                CheckBox checkMeasure = (CheckBox) view.findViewById(R.id.checkBoxMeasurement);

                if (checkMeasure != null)
                    checkMeasure.setChecked(checkStatus);


            }
        }
    }

    /**
     * Is admin boolean.
     *
     * @param context the context
     * @return the boolean
     */
    public static boolean isAdmin(Context context) {

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        PermissionEntityNew permissionEntityNew = new PermissionEntityNew();
        permissionEntityNew.setPermission(Utils.PERMISSION_MOB_ULB);
        return Utils.getPermission2(context, Utils.PERMISSION_MOB_ULB);

    }

    /**
     * Is super admin boolean.
     *
     * @param context the context
     * @return the boolean
     */
    public static boolean isSuperAdmin(Context context) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

        return Utils.getPermission2(context, Utils.PERMISSION_MOB_ULB_ALL);

    }

    /**
     * Gets permission 2.
     *
     * @param context the context
     * @param Per     the per
     * @return the permission 2
     */
    public static boolean getPermission2(Context context, String Per) {

        boolean bl = false;

        try {
            if (getLoginDetails(context) != null) {
                List<PermissionEntityNew> permissionEntities = getLoginDetails(context).getPermissions();
                PermissionEntityNew entityNew = new PermissionEntityNew();
                entityNew.setPermission(Per);
                try {
                    for (PermissionEntityNew i : permissionEntities) {
                        if (i.getPermission().equals(entityNew.getPermission())) {
                            bl = true;
                            return bl;
                        } else {
                            bl = false;


                        }
                    }
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return bl;
    }

    /**
     * Is enabled boolean.
     *
     * @param context    the context
     * @param moduleName the module name
     * @return the boolean
     */
    public static boolean isEnabled(Context context, MODULES moduleName) {
        boolean b = false;
        List<String> enumValues = getLoginDetails(context).getModules();

        for (String mName : enumValues) {
            String sd = moduleName.name();
            if (mName.trim().equals(sd)) {
                b = true;
                return b;
            } else {
                b = false;
            }
        }

        return b;
    }

    /**
     * Is module enabled.
     *
     * @param context    the context
     * @param moduleName the module name
     * @param view       the view
     */
    public static void isModuleEnabled(Context context, MODULES moduleName, ViewGroup view) {
        boolean b = isEnabled(context, moduleName);
        if (b) {
            view.setVisibility(View.VISIBLE);
        } else {
            view.setVisibility(View.GONE);

        }
    }

    /**
     * Check module visibility.
     *
     * @param context      the context
     * @param parentLayout the parent layout
     */
    public static void checkModuleVisibility(Context context, ViewGroup parentLayout) {
        for (int count = 0; count < parentLayout.getChildCount(); count++) {
            View view = parentLayout.getChildAt(count);

            if (view instanceof TableRow) {
                int viewId = view.getId();

                if (viewId == R.id.functions_tr) {
                    isModuleEnabled(context, MODULES.FUNC, (ViewGroup) view);
                } else if (viewId == R.id.department_tr) {
                    isModuleEnabled(context, MODULES.DEPT, (ViewGroup) view);
                } else if (viewId == R.id.nature_of_work_tr) {
                    isModuleEnabled(context, MODULES.NOW, (ViewGroup) view);
                } else if (viewId == R.id.recomemended_tr) {
                    isModuleEnabled(context, MODULES.RECMD, (ViewGroup) view);
                } else if (viewId == R.id.sub_scheme_tr) {
                    isModuleEnabled(context, MODULES.SSCHM, (ViewGroup) view);
                } else if (viewId == R.id.client_tr) {
                    isModuleEnabled(context, MODULES.CLIENT, (ViewGroup) view);
                }
            } else if (view instanceof LinearLayout) {
                int viewId = view.getId();

                if (viewId == R.id.clientASNDetails) {
                    isModuleEnabled(context, MODULES.UDASN, (ViewGroup) view);
                }

                checkModuleVisibility(context, (ViewGroup) view);
            }
            else if (view instanceof ViewGroup) {
                checkModuleVisibility(context, (ViewGroup) view);
            }

        }
        changeLableName(context, parentLayout);

    }

    /**
     * Change lable name.
     *
     * @param context      the context
     * @param parentLayout the parent layout
     */
    public static void changeLableName(Context context, ViewGroup parentLayout) {
        for (int count = 0; count < parentLayout.getChildCount(); count++) {
            View view = parentLayout.getChildAt(count);
            if (view instanceof TextView) {
                int viewId = view.getId();

                if (viewId == R.id.win_lbl_tv || viewId == R.id.wincode_lable || viewId == R.id.win_code_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "winCodeLabel"));
                } else if (viewId == R.id.estimations_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "estimationLabel"));
                } else if (viewId == R.id.workname_tv || viewId == R.id.work_name_label_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "workNameLabel"));
                } else if (viewId == R.id.asn_amt_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "adminSanctionLabel") + " Amount");
                } else if (viewId == R.id.asn_no_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "adminSanctionLabel") + " Number");
                } else if (viewId == R.id.technical_sanction_Amt_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "technicalSanctionLabel") + " Amount");
                } else if (viewId == R.id.tsn_no_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "technicalSanctionLabel") + " Number");
                } else if (viewId == R.id.field_report_ref_no_lbl_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "dprLabel") + " Reference No");
                } else if (viewId == R.id.field_report_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "dprLabel"));
                } else if (viewId == R.id.milestone_name_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "milestonesLabel"));
                } else if (viewId == R.id.preliminary_est_title_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "preliminaryEstimateLabel"));
                } else if (viewId == R.id.preliminary_est_amt_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "preliminaryEstimateLabel") + " Amount");
                } else if (viewId == R.id.preliminary_est_doc_tv) {
                    changelableText(context, view, SPHelper.getSP(context, "preliminaryEstimateLabel") + " Document");
                }

            } else if (view instanceof ViewGroup) {
                changeLableName(context, (ViewGroup) view);
            }
        }
    }

    /**
     * Change text.
     *
     * @param context the context
     * @param view    the view
     */
    public static void changeText(Context context, View view) {
        try {
            TextView textView = (TextView) view;
            textView.setText("" + SPHelper.getSP(context, "winCodeLabel"));

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

    }

    /**
     * Changelable text.
     *
     * @param context the context
     * @param view    the view
     * @param value   the value
     */
    public static void changelableText(Context context, View view, String value) {
        try {
            TextView textView = (TextView) view;
            if (value != null && !value.isEmpty()) {
                textView.setText(value);
            } else {
                textView.setText(" - ");

            }

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

    }

    /**
     * Change lable text.
     *
     * @param context              the context
     * @param parentLayout         the parent layout
     * @param lineEstimationEntity the line estimation entity
     */
    public static void changeLableText(Context context, ViewGroup parentLayout, LineEstimationEntity lineEstimationEntity) {
        for (int count = 0; count < parentLayout.getChildCount(); count++) {
            View view = parentLayout.getChildAt(count);
            if (view instanceof TextView) {
                int viewId = view.getId();

                if (viewId == R.id.client_lable_tv) {
                    changelableText(context, view, "" + SPHelper.getSP(context, "clientLabel"));
                } else if (viewId == R.id.client_DeatilsLabel) {
                    changelableText(context, view, SPHelper.getSP(context, "udAsnLabel") + " Details");
                } else if (viewId == R.id.asn_history_title) {
                    changelableText(context, view, SPHelper.getSP(context, "udAsnLabel") + " History");
                } else if (viewId == R.id.clientName_tv) {
                    changelableText(context, view, lineEstimationEntity.getClientName());
                } else if (viewId == R.id.admin_sanction_no_lable_tv || viewId == R.id.asn_number) {
                    changelableText(context, view, SPHelper.getSP(context, "udAsnLabel") + " No.");
                } else if (viewId == R.id.admin_sanction_no_tv) {
                    if (lineEstimationEntity != null) {
                        changelableText(context, view, lineEstimationEntity.getUdAsnNumber());
                    }
                } else if (viewId == R.id.admin_sanction_date_lable_tv || viewId == R.id.asn_date) {
                    changelableText(context, view, SPHelper.getSP(context, "udAsnLabel") + " Date.");
                } else if (viewId == R.id.admin_sanction_date_tv) {
                    if (lineEstimationEntity != null) {
                        changelableText(context, view, DateAndTimeUtils.getTotalDateFormatted(lineEstimationEntity.getUdAsnDate()));
                    }
                } else if (viewId == R.id.yearOfSanction_tv) {
                    if (lineEstimationEntity != null) {
                        changelableText(context, view, lineEstimationEntity.getYearOfSanction());
                    }
                } else if (viewId == R.id.admin_sanction_amount_lbl || viewId == R.id.asn_amount) {
                    changelableText(context, view, SPHelper.getSP(context, "udAsnLabel") + " Amount.");
                } else if (viewId == R.id.asn_document) {
                    changelableText(context, view, SPHelper.getSP(context, "udAsnLabel") + " Document");
                } else if (viewId == R.id.admin_sanction_amount_tv) {
                    if (lineEstimationEntity != null) {
                        if (lineEstimationEntity.getUdAsnAmount() != 0) {
                            changelableText(context, view, Utils.getAmount(lineEstimationEntity.getUdAsnAmount()));
                        } else {
                            changelableText(context, view, "-");
                        }
                    }
                } else if (viewId == R.id.asn_description_tv) {
                    if (lineEstimationEntity != null) {
                        changelableText(context, view, lineEstimationEntity.getUdAsnDescription());
                    }
                } else if (viewId == R.id.preliminary_estimate_amount) {
                    changelableText(context, view, SPHelper.getSP(context, "preliminaryEstimateLabel") + " Amount");
                } else if (viewId == R.id.preliminary_estimate_document) {
                    changelableText(context, view, SPHelper.getSP(context, "preliminaryEstimateLabel") + " Document");
                }


            } else if (view instanceof ViewGroup) {
                changeLableText(context, (ViewGroup) view, lineEstimationEntity);
            }
        }
    }

    /**
     * Refresh auth token.
     *
     * @param context the context
     */
    public static void refreshAuthToken(final Context context) {
        APIService apiService = ApiUtils.getAPIService();
        LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setPassword(loginResponseEntity.getPassword());
        mobileRequestEntity.setUsername(loginResponseEntity.getEmployeeId());
        apiService.refreshAuthToken(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    try {
                        updateAuthToken(context, response.body().getAsJsonObject().get("token").getAsString());
                        FragmentManager manager = null;
                        if (((Activity) context) instanceof MainActivity) {
                            manager = ((MainActivity) context).getSupportFragmentManager();

                        } else if (((Activity) context) instanceof SignatureActivity) {
                            manager = ((SignatureActivity) context).getSupportFragmentManager();

                        }
                        Fragment fragment = manager.findFragmentById(R.id.container);
                        if (fragment != null) {
                            FragmentTransaction transaction = manager.beginTransaction();
                            transaction.detach(fragment);
                            transaction.attach(fragment);
                            transaction.commit();
                        }

                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {

                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();

            }
        });
    }

    /**
     * Is approval flow enabled boolean.
     *
     * @param context    the context
     * @param moduleName the module name
     * @return the boolean
     */
    public static boolean isApprovalFlowEnabled(Context context, String moduleName) {

        List<String> enumValues = getLoginDetails(context).getApprovalFlows();
        boolean isEnabled = false;
        if (enumValues != null) {
            if (enumValues.contains(moduleName)) {
                isEnabled = true;
                return isEnabled;
            } else {
                isEnabled = false;
            }
        }
        return isEnabled;

    }

    /**
     * Gets years dropdown.
     *
     * @return the years dropdown
     */
    public static ArrayList<String> getYearsDropdown() {
        ArrayList<String> arrayList = new ArrayList();
        for (int i = 0; i < 20; i++) {
            Calendar prevYear = Calendar.getInstance();
            prevYear.add(Calendar.YEAR, 1);
            prevYear.add(Calendar.YEAR, -i);
            arrayList.add((prevYear.get(Calendar.YEAR) - 1) + "-" + (prevYear.get(Calendar.YEAR)));
        }
        return arrayList;
    }

    /**
     * Gets extension of file.
     *
     * @param file the file
     * @return the extension of file
     */
    public static String getExtensionOfFile(File file) {
        String fileExtension = "";
        try {
            // Get file Name first
            String fileName = file.getName();

            // If fileName do not contain "." or starts with "." then it is not a valid file
            if (fileName.contains(".") && fileName.lastIndexOf(".") != 0) {
                fileExtension = fileName.substring(fileName.lastIndexOf(".") + 1);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        return fileExtension;
    }

    /**
     * Gets local ip address.
     *
     * @return the local ip address
     */
    public static String getLocalIpAddress() {
        try {
            for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements(); ) {
                NetworkInterface intf = en.nextElement();
                for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements(); ) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress() && inetAddress instanceof Inet4Address) {
                        return inetAddress.getHostAddress();
                    }
                }
            }
        } catch (SocketException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * Download file.
     *
     * @param context  the context
     * @param file     the file
     * @param fileName the file name
     */
    public static void downloadFile(Context context, String file, String fileName) {
        DownloadTask downloadTask = new DownloadTask(context, file, fileName);
        downloadTask.execute(file);
    }

    /**
     * Download files.
     *
     * @param context  the context
     * @param file     the file
     * @param fileName the file name
     */
    public static void downloadFiles(Context context, String file, String fileName) {
        DownloadTask2 downloadTask = new DownloadTask2(context, file, fileName);
        downloadTask.execute(file);
    }

    /**
     * Open file.
     *
     * @param url the url
     * @param con the con
     */
    public static void openFile(File url, Context con) {

        try {
            Uri uri;
            if (Build.VERSION.SDK_INT < 24) {
                uri = Uri.fromFile(url);

            } else {
                uri = FileProvider.getUriForFile(con, "com.leadwinner.standard.provider.GenericFileProvider", url);
            }


            Intent intent = new Intent(Intent.ACTION_VIEW);
            if (url.toString().toLowerCase().contains(".doc") || url.toString().toLowerCase().contains(".docx")) {
                // Word document
                intent.setDataAndType(uri, "application/msword");
            } else if (url.toString().toLowerCase().contains(".pdf")) {
                // PDF file
                intent.setDataAndType(uri, "application/pdf");
            } else if (url.toString().toLowerCase().contains(".ppt") ||
                    url.toString().toLowerCase().contains(".pptx")) {
                // Powerpoint file
                intent.setDataAndType(uri, "application/vnd.ms-powerpoint");
            } else if (url.toString().toLowerCase().contains(".xls") ||
                    url.toString().toLowerCase().contains(".xlsx")) {
                // Excel file
                intent.setDataAndType(uri, "application/vnd.ms-excel");
            } else if (url.toString().contains(".zip") || url.toString().contains(".rar")) {
                // WAV audio file
                intent.setDataAndType(uri, "application/x-wav");
            } else if (url.toString().contains(".rtf")) {
                // RTF file
                intent.setDataAndType(uri, "application/rtf");
            } else if (url.toString().contains(".wav") || url.toString().contains(".mp3")) {
                // WAV audio file
                intent.setDataAndType(uri, "audio/x-wav");
            } else if (url.toString().contains(".gif")) {
                // GIF file
                intent.setDataAndType(uri, "image/gif");
            } else if (url.toString().toLowerCase().contains(".jpg") || url.toString().toLowerCase().contains(".jpeg")) {
                // JPG file
                intent.setDataAndType(uri, "image/jpeg");
            } else if (url.toString().toLowerCase().contains(".png")) {
                // PNG file
                intent.setDataAndType(uri, "image/png");
            } else if (url.toString().contains(".txt")) {
                // Text file
                intent.setDataAndType(uri, "text/plain");
            } else if (url.toString().contains(".3gp") || url.toString().contains(".mpg") ||
                    url.toString().contains(".mpeg") || url.toString().contains(".mpe") || url.toString().contains(".mp4") || url.toString().contains(".avi")) {
                // Video files
                intent.setDataAndType(uri, "video/*");
            } else {
                intent.setDataAndType(uri, "*/*");
            }

            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            con.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(con, "No application found which can open the file", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

    }

    /**
     * Updated fcm token.
     *
     * @param context the context
     */
    public static void updatedFCMToken(final Context context) {
        try {

            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(task -> {
                if (!task.isSuccessful()) {
                    return;
                }
                Log.w("FirebaseInstanceIdSync", "getToken- " + task.getResult());
                SPHelper.setSP(context, "FCMToken", task.getResult());
                try {
                    refreshFirebaseToken(context);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * Refresh firebase token.
     *
     * @param context the context
     */
    public static void refreshFirebaseToken(final Context context) {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setRegId(SPHelper.getSP(context, "FCMToken"));
        apiService.updateFCMToken(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("updateFCMToken", "" + response.toString());

                if (response.isSuccessful()) {
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    Utils.sessionExpired(context, "" + msg);
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                t.printStackTrace();

            }
        });
    }

    /**
     * Expand list view.
     *
     * @param listView the list view
     */
    public static void expandListView(ListView listView) {
        ListAdapter listadp = listView.getAdapter();
        if (listadp != null) {
            int totalHeight = 0;
            for (int i = 0; i < listadp.getCount(); i++) {
                View listItem = listadp.getView(i, null, listView);
                listItem.measure(0, 0);
                totalHeight += listItem.getMeasuredHeight();
            }
            ViewGroup.LayoutParams params = listView.getLayoutParams();
            params.height = totalHeight + (listView.getDividerHeight() * (listadp.getCount() - 1));
            listView.setLayoutParams(params);
            listView.requestLayout();
        }
    }

    /**
     * Show offline dialog.
     *
     * @param context  the context
     * @param fragment the fragment
     */
    public static void showOfflineDialog(final Context context, final Fragment fragment) {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
        alertDialog.setTitle("No Internet..");
        alertDialog.setMessage("Seems You don't have intenet connectivity,\n\nWhould you like to Switch to offline Mode");
        alertDialog.setPositiveButton(context.getString(R.string.proceed), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {

                FragmentManager manager = null;
                if (((Activity) context) instanceof MainActivity) {
                    manager = ((MainActivity) context).getSupportFragmentManager();

                } else if (((Activity) context) instanceof SignatureActivity) {
                    manager = ((SignatureActivity) context).getSupportFragmentManager();

                }
                Fragment fragment2 = manager.findFragmentById(R.id.container);
                fragment.setArguments(fragment2.getArguments());

                if (fragment != null) {
                    FragmentTransaction transaction = manager.beginTransaction();
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();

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


    /**
     * Convert bundle to json.
     *
     * @param context the context
     * @param bundle  the bundle
     */
    public static void convertBundleToJson(Context context, Bundle bundle) {
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("isFromFCM", bundle.getString("isFromFCM"));
            jsonObject.addProperty("body", bundle.getString("body"));
            jsonObject.addProperty("title", bundle.getString("title"));
            jsonObject.addProperty("winCode", bundle.getString("winCode"));
            jsonObject.addProperty("referenceNumber", bundle.getString("referenceNumber"));
            jsonObject.addProperty("moduleName", bundle.getString("moduleName"));
            jsonObject.addProperty("action", bundle.getString("action"));
            jsonObject.addProperty("nextApproverEmployeeDesignationId", bundle.getString("nextApproverEmployeeDesignationId"));
            SPHelper.setSP(context, "fcmData", jsonObject.toString());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

    }

    /**
     * Gets fcm data.
     *
     * @param context the context
     * @return the fcm data
     */
    public static JsonObject getFCMData(Context context) {
        if (!SPHelper.getSP(context, "fcmData").equals("-1")) {
            String fcmString = SPHelper.getSP(context, "fcmData");
            return new Gson().fromJson(fcmString, JsonObject.class);
        } else {
            return null;
        }

    }

    /**
     * Show revised asn.
     *
     * @param context  the context
     * @param winCode  the win code
     * @param listView the list view
     */
    public static void showRevisedASN(final Context context, final String winCode, final ListView listView) {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        apiService.getRevisedASNList(mobileRequestEntity).enqueue(new Callback<List<RevisedASNListEntity>>() {
            @Override
            public void onResponse(Call<List<RevisedASNListEntity>> call, Response<List<RevisedASNListEntity>> response) {
                Log.w("response", response.toString());
                if (response.isSuccessful()) {
                    try {
                        List<RevisedASNListEntity> revisedASNListEntities = response.body();
                        RevisedASNListAdapter revisedASNListAdapter = new RevisedASNListAdapter(context, revisedASNListEntities);
                        listView.setAdapter(revisedASNListAdapter);


                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                                    context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<List<RevisedASNListEntity>> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context,
                                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    /**
     * Add file number ui.
     *
     * @param context       the context
     * @param winCode       the win code
     * @param fileNumber    the file number
     * @param viewGroup     the view group
     * @param position      the position
     * @param addAtPosition the add at position
     * @param isInnerLayout the is inner layout
     * @param textSizeType  the text size type
     * @param weights       the weights
     * @param color         the color
     */
    public static void addFileNumberUI(Context context, String winCode, String fileNumber, ViewGroup viewGroup,
                                       int position, boolean addAtPosition, boolean isInnerLayout,
                                       int textSizeType, float[] weights, int color) {
        try {
            if (isEnabled(context, MODULES.FN)) {
                try {
                    if (viewGroup.getChildAt(position) != null && viewGroup.getChildAt(position).getId() == R.id.fileNumberRootLayout) {
                        viewGroup.removeViewAt(position);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                View fileNumberLayout = inflater.inflate(R.layout.file_number_layout, null);
                LinearLayout root = fileNumberLayout.findViewById(R.id.fileNumberRootLayout);
                TextView title_tv = fileNumberLayout.findViewById(R.id.title_tv);
                TextView colon_tv = fileNumberLayout.findViewById(R.id.colon);
                TextView fileNumberTv = fileNumberLayout.findViewById(R.id.fileNumberTv);


//				fileNumberLayout.setBackgroundColor(color);

                if (weights != null) {
                    android.widget.TableRow.LayoutParams title = new android.widget.TableRow.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, weights[0]);
                    android.widget.TableRow.LayoutParams colon = new android.widget.TableRow.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, weights[1]);
                    android.widget.TableRow.LayoutParams value = new android.widget.TableRow.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, weights[2]);
                    title_tv.setLayoutParams(title);
                    colon_tv.setLayoutParams(colon);
                    fileNumberTv.setLayoutParams(value);
                }

                if (textSizeType == 1) {
                    int textSize = (int) (context.getResources().getDimension(R.dimen.small) /
                            context.getResources().getDisplayMetrics().density);
                    fileNumberTv.setTextSize(textSize);
                    title_tv.setTextSize(textSize);
                    colon_tv.setTextSize(textSize);
                } else if (textSizeType == 2) {
                    int textSize = (int) (context.getResources().getDimension(R.dimen.medium) /
                            context.getResources().getDisplayMetrics().density);
                    title_tv.setTextSize(textSize);
                    colon_tv.setTextSize(textSize);
                    fileNumberTv.setTextSize(textSize);
                } else {
                    int textSize = (int) (context.getResources().getDimension(R.dimen.large) /
                            context.getResources().getDisplayMetrics().density);
                    fileNumberTv.setTextSize(textSize);
                    colon_tv.setTextSize(textSize);
                    title_tv.setTextSize(textSize);
                }
                if (fileNumber != null && !fileNumber.isEmpty() && fileNumber.equals("-")) {
                    fileNumberTv.setText(fileNumber);
                } else {
                    try {
                        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                            getCommonHeaders(context, winCode, fileNumberTv);
                        } else {
                            fileNumberTv.setText(" - ");

                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        fileNumberTv.setText(" - ");

                    }

                }
                if (!addAtPosition) {
                    if (viewGroup instanceof RelativeLayout) {
                        ViewGroup fileNumberRootLayout = viewGroup.findViewById(R.id.fileNumberRl);
                        try {
                            if (fileNumberRootLayout.getChildAt(position) != null && fileNumberRootLayout.getChildAt(position).getId() == R.id.fileNumberRootLayout) {
                                fileNumberRootLayout.removeViewAt(position);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        fileNumberRootLayout.addView(fileNumberLayout);
                    } else {
                        hideLabels(viewGroup, fileNumber, fileNumberTv, colon_tv, title_tv);
                        viewGroup.addView(fileNumberLayout);
                    }
                } else {
                    if (isInnerLayout) {
                        ViewGroup fileNumberRootLayout = viewGroup.findViewById(R.id.fileNumberLl);
                        try {
                            if (fileNumberRootLayout.getChildAt(position).getId() == R.id.fileNumberRootLayout) {
                                fileNumberRootLayout.removeViewAt(position);
                            }
                            hideLabels(fileNumberRootLayout, fileNumber, fileNumberTv, colon_tv, title_tv);

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        fileNumberRootLayout.addView(fileNumberLayout, position);

                    } else {

                        hideLabels(viewGroup, fileNumber, fileNumberTv, colon_tv, title_tv);
                        viewGroup.addView(fileNumberLayout, position);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Hide labels.
     *
     * @param viewGroup    the view group
     * @param fileNumber   the file number
     * @param fileNumberTv the file number tv
     * @param colon_tv     the colon tv
     * @param title_tv     the title tv
     */
    public static void hideLabels(ViewGroup viewGroup, String fileNumber, TextView fileNumberTv, TextView colon_tv, TextView title_tv) {
        try {
            if (viewGroup instanceof LinearLayout && ((LinearLayout) viewGroup).getOrientation() == LinearLayout.HORIZONTAL) {
                if (fileNumber != null) {
                    if (fileNumber.equals("File Number")) {

                        fileNumberTv.setVisibility(View.GONE);
                        colon_tv.setVisibility(View.GONE);

                    } else {
                        title_tv.setVisibility(View.GONE);
                        colon_tv.setVisibility(View.GONE);
                    }
                } else {
                    fileNumberTv.setText("-");

                }
            }
        } catch (Exception e) {
            fileNumberTv.setText("-");

        }
    }


    /**
     * Gets common headers.
     *
     * @param context      the context
     * @param winCode      the win code
     * @param fileNumberTV the file number tv
     */
    public static void getCommonHeaders(final Context context, String winCode, final View fileNumberTV) {
        APIService apiService = ApiUtils.getAPIService();


        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setWinCode(winCode);
        mobileRequestEntity.setRequired(((MainActivity) context).isRequired());
        apiService.getCommonHeaders(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    try {
                        Log.w("getCommonHeaders", "--" + response.body().toString() + "--" + ((MainActivity) context).isRequired());
                        try {
                            JsonObject jsonObject = response.body().getAsJsonObject().get("response").getAsJsonObject();
                            if (!jsonObject.isJsonNull()) {
                                Log.w("fileNumber", response.body().toString());

                                if (fileNumberTV instanceof EditText) {
                                    if (((MainActivity) context).getModuleName().equals(MODULES.ASN.name())) {
                                        ((EditText) fileNumberTV).setText(jsonObject.get("adminSanctionNumber").getAsString());
                                    } else if (((MainActivity) context).getModuleName().equals(MODULES.TSN.name())) {
                                        ((EditText) fileNumberTV).setText(jsonObject.get("technicalSanctionNumber").getAsString());
                                    } else if (((MainActivity) context).getModuleName().equals(MODULES.WO.name())) {
                                        ((EditText) fileNumberTV).setText(jsonObject.get("workOrderNumber").getAsString());
                                    } else if (((MainActivity) context).getModuleName().equals(MODULES.LOA.name())) {
                                        ((EditText) fileNumberTV).setText(jsonObject.get("loaNumber").getAsString());
                                    } else {
                                        ((EditText) fileNumberTV).setText("");
                                    }
                                } else if (fileNumberTV instanceof TextView) {
                                    if (!jsonObject.get("fileNumber").isJsonNull()) {
                                        ((TextView) fileNumberTV).setText(jsonObject.get("fileNumber").getAsString());
                                    } else {
                                        ((TextView) fileNumberTV).setText("-");

                                    }

                                }
                            }


                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {

                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();

            }
        });
    }

    /**
     * The enum Modules.
     */
    public enum MODULES {
        INCP,
        INCP_DRAFT,
        EST,
        DOC,
        DE_EST,
        ASN,
        TSN,
        PROC,
        NIT,
        TES,
        FB,
        NOM,
        LOA,
        WO,
        FUNC,
        DEPT,
        RECMD,
        NOW,
        SSCHM,
        UDASN,
        CLIENT,
        DUMMY,
        IPWA,
        NEW_BOQ,
        QC_INSPECTION,
        EOAT,
        DPR,
        MBOOK,
        CHECKMEASURE,
        TESTCHECK,
        MILESTONE,
        VISUALAUDIT,
        PA,
        BILL_TYPE,
        CFMS,
        FN,
        BILL_ADJ,
        HINDRANCE,
        PRICE_ADJ,
        BILLS,
        SD,
        GEN,
        INCEPTIONVIEW;

        @Override
        public String toString() {

            return name();

        }
    }

    /**
     * Get approval flow constant string.
     *
     * @param moduleName the module name
     * @return the string
     */
    public static String getApprovalFlowConstant(String moduleName) {
        String approvalFlowConstant = "";
        switch (moduleName) {
            case "INPRINCIPLE": {
                approvalFlowConstant = ApprovalStages.IPWA.name();
                break;
            }
            case "INCEPTIONS": {
                approvalFlowConstant = ApprovalStages.INCP.name();
                break;
            }

            case "ESTIMATIONS": {
                approvalFlowConstant = ApprovalStages.EST.name();
                break;
            }
            case "ADMIN_SANCTIONS": {
                approvalFlowConstant = ApprovalStages.UDASN.name();
                break;
            }

            case "INTERNAL_WORK_APPROVAL": {
                approvalFlowConstant = ApprovalStages.ASN.name();
                break;
            }

            case "TECHNICAL_SANCTIONS": {
                approvalFlowConstant = ApprovalStages.TSN.name();
                break;
            }
            case "TES": {
                approvalFlowConstant = ApprovalStages.TES.name();
                break;
            }
            case "FINANCIAL_BIDDING": {
                approvalFlowConstant = ApprovalStages.FB.name();
                break;
            }
            case "NOMINATION": {
                approvalFlowConstant = ApprovalStages.NOM.name();
                break;
            }
            case "LOA": {
                approvalFlowConstant = ApprovalStages.LOA.name();
                break;
            }

            case "WORK_ORDERS": {
                approvalFlowConstant = ApprovalStages.WO.name();
                break;
            }

        }
        return approvalFlowConstant;
    }

    /**
     * The enum Work stages.
     */
    public enum WORK_STAGES {
        REQUISITIONS,
        INPRINCIPLE,
        INCEPTIONS,
        ESTIMATIONS,
        DETAILED_ESTIMATIONS,
        ADMIN_SANCTIONS,
        INTERNAL_WORK_APPROVAL,
        TECHNICAL_SANCTIONS,
        PROCUREMENTS,
        NIT,
        TES,
        FINANCIAL_BIDDING,
        NOMINATION,
        LOA,
        WORK_ORDERS
    }

    /**
     * The enum Read status type.
     */
    public enum ReadStatusType {
        ESTIMATION,
        DETAILED_ESTIMATION,
        PROCUREMENT,
        WORK_ORDER,
        CONTRACTOR_DPR,
        ADMIN_SANCTION,
        CHECK_MEASURE,
        TECHNICAL_SANCTION,
        NEW_BOQ,
        QC,
        AUDIT,
        MILESTONE,
        PENDING_RECORDS,
        CONTRACTOR_MB_RECORDINGS,
        CONTRACTOR_DPR_FORAPPROVAL,
        MESSAGES,
        GCM_MBRECORDINGS,
        GCM_CONTRACTOR,
        GCM_ESTIMATE_CREATED,
        GCM_DETAILED_ESTIMATE_CREATED,
        GCM_PROCUREMENT_CREATED,
        GCM_WORKORDER_CREATED,
        GCM_ADMIN_SANCTION,
        GCM_TECHNICAL_SANCTION,
        GCM_LOA_ISSUED,
        GCM_AGREEMENT_DETAILS_CREATED,
        GCM_DOCUMENT_UPLOADED,
        GCM_MILESTONE_CREATED,
        GCM_NEW_BOQ_CREATED,
        GCM_CONTRACTOR_MBRECORDINGS,
        GCM_CONTRACTOR_DPR_CREATED,
        GCM_QC_INSPECTION,
        GCM_VISUAL_AUDIT,
        HINDRANCE_REGISTER,
        AUTHORIY_RECORD,
        LOA_RECORD,
        TES,
        FINANCIAL_BIDDING,
        NOMINATION,
        LOA,
        WO,
        REQUISITIONS,
        IPWA;

        @NonNull
        @Override
        public String toString() {
            return name();
        }
    }

    /**
     * The enum Stages.
     */
    public enum Stages {
        INCEPTIONS,
        ESTIMATIONS,
        DETAILED_ESTIMATIONS,
        ADMIN_SANCTIONS,
        TECHNICAL_SANCTIONS,
        PROCUREMENTS,
        WORK_ORDERS,
        MBRECORDINGS,
        BILLS,
        WORK_SLIPS,
        EOATS,
        HINDRANCES,
        QC_INSPECTIONS,
        DPRS,
        LOA,
        REQUISITIONS,
        IN_PRINCIPLE_WORK_APPROVAL,
        UDASN,
        IWA,
        PRELIMINARY_ESTIMATION,

        AGREEMENT_DETAILS,
        SD,
        SUPPLEMENTARY;


        @NonNull
        @Override
        public String toString() {
            return name();
        }
    }

    /**
     * The enum Approval stages.
     */
    public enum ApprovalStages {
        EST,
        ASN,
        TSN,
        NIT,
        TES,
        FB,
        NOM,
        LOA,
        IPWA,
        UDASN,
        NEW_BOQ,
        QC_INSPECTION,
        INCP,
        EOAT,
        DPR,
        WO;

        @NonNull
        @Override
        public String toString() {
            return name();
        }
    }

    /**
     * The enum Notification module name.
     */
    public enum NotificationModuleName {
        IPWA_CREATE("In Principle Work Approval"),
        IPWA_EDIT("In Principle Work Approval"),
        IPWA_FLOW("In Principle Work Approval"),
        IPWA_DELETE("In Principle Work Approval"),
        INCPTN_CREATE("Inception"),
        INCPTN_FLOW("Inception"),
        EST_CREATE("Estimation"),
        EST_EDIT("Estimation"),
        EST_FLOW("Estimation"),
        EST_DELETE("Estimation"),
        PREFACE_CREATE("Preface Details"),
        DETAIL_CREATE("Detail Estimation"),
        DETAIL_EDIT("Detail Estimation"),
        ASN_FLOW("Admin Sanction"),
        IWA_FLOW("Internal Work Approval"),
        TSN_FLOW("Technical Sanction"),
        NIT_CREATE("NIT"),
        NIT_FLOW("NIT"),
        TES_CREATE("Technical Evaluation Statement"),
        TES_FLOW("Technical Evaluation Statement"),
        PROCUREMENT_CREATE("Procurement"),
        PROCUREMENT_DELETE("Procurement"),
        FB_CREATE("Financial Bidding"),
        FB_FLOW("Financial Bidding"),
        NOM_FLOW("Nomination"),
        LOA_CREATE("LOA"),
        LOA_EDIT("LOA"),
        LOA_FLOW("LOA"),
        WO_CREATE("Work Order"),
        NEW_BOQ_CREATE("New BOQ"),
        NEW_BOQ_EDIT("New BOQ"),
        NEW_BOQ_FLOW("New BOQ"),
        NEW_BOQ_DELETE("New BOQ"),
        MS_CREATE("MileStone"),
        MS_EDIT("MileStone"),
        MB_CREATE("MBook"),
        MB_EDIT("MBook"),
        MBR_SUBMIT("MB Recording"),
        MBR_CHECK_MEASURE("MB Recording"),
        MBR_TEST_CHECK("MB Recording"),
        BILL_CREATE("Bill"),
        BILL_FLOW("Bill"),
        WS_CREATE("Work Slip"),
        WS_FLOW("Work Slip"),
        EOAT_CREATE("EOAT"),
        EOAT_FLOW("EOAT"),
        HINDRNC_CREATE("Hindrance"),
        QC_INC_CREATE("QC Inception"),
        QC_INC_FLOW("QC Inception"),
        FR_CREATE("Field Report"),
        FR_FLOW("Field Report"),
        VA_CREATE("Visual Audit"),
        DOC_UPLOAD("Document"),
        DOC_DELETE("Document"),
        WORK_ARCHIVE("Work"),
        BILL_RECIEPT("Bill Reciept"),
        MBR_DRAFT_SUBMIT("MB Recording"),
        PULL_BACK("Work");
        private final String value;

        NotificationModuleName(final String value) {
            this.value = value;
        }

        @NonNull
        @Override
        public String toString() {
            return name();
        }

        /**
         * Gets value.
         *
         * @return the value
         */
        public String getValue() {
            return value;
        }
    }

    /**
     * The enum Notification actions.
     */
    public enum NotificationActions {
        FLOW, CREATE, EDIT, DELETE, CREATE_AND_FORWARD, ARCHIVE, SUBMIT, CHECK_MEASURE, TEST_CHECK, RESTORE, PULL_BACK, DRAFT;

        @NonNull
        @Override
        public String toString() {
            return name();
        }
    }

    /**
     * Calculate percentage double.
     *
     * @param value      the value
     * @param percentage the percentage
     * @return the double
     */
    public static double calculatePercentage(double value, double percentage) {
        return (value * (percentage / 100.0f));
    }

    /**
     * Is work completion alert tobe shown boolean.
     *
     * @param startDate the start date
     * @param days      the days
     * @param winCode   the win code
     * @return the boolean
     */
    public static boolean isWorkCompletionAlertTobeShown(Date startDate, int days, String winCode) {
        Calendar c = Calendar.getInstance();
        c.setTime(startDate);
        c.add(Calendar.DATE, -days);
        long daysDiff = TimeUnit.DAYS.convert((startDate.getTime() - new Date().getTime()), TimeUnit.MILLISECONDS);
        return daysDiff < days;
    }

    /**
     * Open notification flow view page.
     *
     * @param fragment                          the fragment
     * @param context                           the context
     * @param nextApproverEmployeeDesignationId the next approver employee designation id
     */
    public static void openNotificationFlowViewPage(Fragment fragment, Context context, String nextApproverEmployeeDesignationId) {
        Fragment fragment1 = null;
        if (nextApproverEmployeeDesignationId != null && nextApproverEmployeeDesignationId.equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
            fragment1 = fragment;
        } else {
            if (Utils.getPermission2(context, Utils.PERMISSION_MOB_ANALYTICS)) {
                fragment1 = new SuperAdminDashboardFragment();
            } else {
                fragment1 = new FragmentWorksTabParent();
            }
        }
        SPHelper.setSP(context, "fcmData", "-1");
        FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.addToBackStack(fragment1.getClass().getName());
        transaction.replace(R.id.container, fragment1);
        transaction.commit();
    }

    private static void forceSync(Context context, Fragment fragment, Bundle bundle) {
        try {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(GPMSApplication.getAct())) {
                fragment.setArguments(bundle);
                showConfirmationDialog(context, fragment);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Show confirmation dialog.
     *
     * @param context  the context
     * @param fragment the fragment
     */
    public static void showConfirmationDialog(Context context, Fragment fragment) {

        SPHelper.setSP(context, "fcmData", "-1");
        FragmentAlertDialogForSync dialog = FragmentAlertDialogForSync.newInstance(
                context.getString(R.string.please_Wait), fragment);
        dialog.show(((FragmentActivity) context).getSupportFragmentManager(), "dialog");
    }

    /**
     * Gets alert dialog for auto save timer selectiom.
     *
     * @param context the context
     */
    public static void getAlertDialogForAutoSaveTimerSelectiom(final Context context) {
        String[] timeArray = {"5 sec", "10 sec", "15 sec", "20 sec", "25 sec", "30 sec"};
        try {

            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.auto_save_timer_selection, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);

            alert.setIcon(R.drawable.ic_alert);
            alert.setView(alertLayout);
            alert.setCancelable(true);

            final Button okBtn = alertLayout.findViewById(R.id.ok_btn);
            final Spinner counterSp = alertLayout.findViewById(R.id.counter_sp);
            CustomSpinnerAdapter customSpinnerAdapter = new CustomSpinnerAdapter(context, Arrays.asList(timeArray));
            counterSp.setAdapter(customSpinnerAdapter);
            int countTimer = Integer.parseInt(SPHelper.getSP(context, "timerValueForAutoSave"));
            counterSp.setSelection(Arrays.asList(timeArray).indexOf(countTimer + " sec"));
            final AlertDialog dialog = alert.create();

            okBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    SPHelper.setSP(context, "timerValueForAutoSave", counterSp.getSelectedItem().toString().split(" ")[0]);

                }
            });


            dialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets alert dialog for boq list.
     *
     * @param context                 the context
     * @param bookRecordsListEntities the book records list entities
     */
    public static void getAlertDialogForBoqList(final Context context, List<BOQMBookRecordsListEntity> bookRecordsListEntities) {
        try {

            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.boq_list_view, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setView(alertLayout);
            alert.setCancelable(true);

            final Button okBtn = (Button) alertLayout.findViewById(R.id.ok_btn);
            FlowLayout boqsFl = (FlowLayout) alertLayout.findViewById(R.id.boqs_fl);
            if (bookRecordsListEntities != null && !bookRecordsListEntities.isEmpty()) {
                while (boqsFl.getChildCount() != 0) {
                    boqsFl.removeViewAt(boqsFl.getChildCount() - 1);
                }

                for (final BOQMBookRecordsListEntity boqEntity : bookRecordsListEntities) {
                    final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                    boq.setText(boqEntity.getBoqItemNumber() + "  ");
                    boq.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Utils.showContentDialog(context, boqEntity.getItemDescription());
                        }
                    });

                    boqsFl.addView(boq);
                }
            }
            final AlertDialog dialog = alert.create();

            okBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();

                }
            });


            dialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Check for deviation excess quanity.
     *
     * @param context              the context
     * @param boqMeasurementEntity the boq measurement entity
     * @param measurement_tl       the measurement tl
     */
    public static void checkForDeviationExcessQuanity(Context context, BOQMeasurementEntity boqMeasurementEntity, TableLayout measurement_tl) {

        try {
            double positiveMeasurementsquantity = 0;
            double negativeMeasurementsquantity = 0;
            double tempFinalQuantity = 0;
            int noOfMeasurements = measurement_tl.getChildCount();

            for (int i = 1; i < noOfMeasurements; i++) {
                View view = measurement_tl.getChildAt(i);
                if (view != null) {
                    EditText quantity_et = (EditText) view.findViewById(R.id.row_wise_quantity_et);
                    tempFinalQuantity = Double.valueOf(quantity_et.getText().toString());

                    if (tempFinalQuantity > 0) {
                        positiveMeasurementsquantity += tempFinalQuantity;
                    } else {
                        negativeMeasurementsquantity += -tempFinalQuantity;

                    }
                }
            }

            if (negativeMeasurementsquantity > (positiveMeasurementsquantity + boqMeasurementEntity.getExecutedQuantity())) {
                showCustomeToast(context, context.getString(R.string.excessDeviation), Toast.LENGTH_LONG);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Show custome toast.
     *
     * @param context the context
     * @param message the message
     * @param lenght  the lenght
     */
    public static void showCustomeToast(Context context, String message, int lenght) {
        Toast toast = Toast.makeText(context, message, lenght);
//        TextView v =  toast.getView().findViewById(R.id.message);
//        v.setTextSize(17);
        toast.setGravity(Gravity.CENTER_VERTICAL, 0, 0);
        toast.show();
    }


    /**
     * Close loader.
     */
    public static void closeLoader() {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();

        }
    }


    /**
     * Set on filter dialog listener.
     *
     * @param onFilterDialogListener the on filter dialog listener
     */
    public static void setOnFilterDialogListener(FilterDialogListener onFilterDialogListener) {
        filterDialogListener = onFilterDialogListener;
    }

    /**
     * The interface Filter dialog listener.
     */
    public interface FilterDialogListener {
        /**
         * On finished filter dialog.
         *
         * @param receiver the receiver
         * @param sender   the sender
         */
        void onFinishedFilterDialog(String receiver, String sender);
    }


    /**
     * Add input filters input filter [ ].
     *
     * @param editText the edit text
     * @return the input filter [ ]
     */
    public static InputFilter[] addInputFilters(EditText editText) {
        String blockCharacters = "~*@#^|$%!";
        InputFilter filter = new InputFilter() {

            @Override
            public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {

                if (source != null && blockCharacters.contains(("" + source))) {
                    editText.setError("Special Characters'" + blockCharacters + "' are not allowed");
                    return "";
                } else editText.setError("");

                return null;
            }
        };
        return new InputFilter[]{filter};

    }

    /**
     * Hide soft key board.
     *
     * @param activity the activity
     */
    public static void hideSoftKeyBoard(Activity activity) {
        View view = activity.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /**
     * Get decimal digits input filter obj input filter [ ].
     *
     * @param context the context
     * @return the input filter [ ]
     */
    public static InputFilter[] getDecimalDigitsInputFilterObj(Context context) {
        return new InputFilter[]{new DecimalDigitsInputFilter(7, SPHelper.getMbookPrecision(), 99999.999)};

    }
    public static int pastVisiblesItems, visibleItemCount, totalItemCount;

    public static void showRecyclerViewListItemsDetails(final Context context, RecyclerView listView) {
        itemShown = 0;
        RecyclerView.LayoutManager layoutManager = listView.getLayoutManager();
        LinearLayoutManager linearLayout = (LinearLayoutManager) layoutManager;
        listView.setOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                visibleItemCount = recyclerView.getChildCount();
                totalItemCount = linearLayout.getItemCount();
                pastVisiblesItems = linearLayout.findLastVisibleItemPosition();
                int currentItem = dx + pastVisiblesItems;
                if (currentItem != itemShown) {
                    final Toast toast = Toast.makeText(
                            context,
                            (currentItem + 1) + " of " + totalItemCount,
                            Toast.LENGTH_LONG);
                    toast.show();
                    Handler handler = new Handler();
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            toast.cancel();
                        }
                    }, 800);
                    itemShown = currentItem;
                }
            }
        });
    }
}