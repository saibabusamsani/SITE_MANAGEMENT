package com.leadwinner.gpms_upsida.network;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.dao.entity.AlertsEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeeDetailsAnalyticsEntity;
import com.leadwinner.gpms_upsida.dao.entity.FortNightStartEndDateSavingEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneListEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationDetailedEstEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSDeliveryEntity;
import com.leadwinner.gpms_upsida.dao.entity.SocialAuditEntity;
import com.leadwinner.gpms_upsida.dao.entity.ToBeCheckedHistoryListEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsEmployeeEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkAnalyticsEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionSetupResponseEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.JsonDateDeserializer;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Created by office999 on 7/04/2016.
 */

//test
public class HttpHelper {

    private static final String TAG = "HttpHelper";
    private final RestTemplate restTemplate;
    public static final String FORCE_SYNC = "isForcedSync";
    public static final String SENDER_ID = "876826637342";
    private final Context context;
    boolean status = false;


    public HttpHelper(Context context) {
        this.context = context;
        List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>();
        interceptors.add(new RequestResponseLoggingInterceptor());
        ClientHttpRequestFactory factory = new BufferingClientHttpRequestFactory(new SimpleClientHttpRequestFactory());

        restTemplate = new RestTemplate(factory);
        restTemplate.setInterceptors(interceptors);

    }
    public static class RequestResponseLoggingInterceptor implements ClientHttpRequestInterceptor {

        @Override
        public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {

            HttpHeaders headers = request.getHeaders();
            if (SPHelper.getAuthToken() != null) {
                headers.add("Authorization", "Bearer " + SPHelper.getAuthToken());
            } else {
                headers.add("Authorization", "Bearer ");
            }
            ClientHttpResponse response = null;
            try {
                response = execution.execute(request, body);

                Log.w("RestInterceptor", request.getURI().getPath() + " \n"
                        + response.getStatusCode() + "  \n" + request.getHeaders().toSingleValueMap());
                if (response.getStatusCode() == HttpStatus.FORBIDDEN && NetworkConnectivityUtils.checkForNetworkConnectivity(GPMSApplication.getAct())) {
                    Utils.refreshAuthToken(GPMSApplication.getAct());
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            return response;
        }
    }


    private MobileRequestEntity getMobileRequestEntity() {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        MobileRequestEntity mobileRequestEntity = null;
        if (loginDetails != null) {
            mobileRequestEntity = new MobileRequestEntity();
            mobileRequestEntity.setDeviceId(Settings.Secure.getString(context.getContentResolver(),
                    Settings.Secure.ANDROID_ID));
            mobileRequestEntity.setDesignationId(loginDetails.getDesignationId());
            mobileRequestEntity.setIsAdmin(loginDetails.isAdmin());
            mobileRequestEntity.setEmployeeDesignationId(loginDetails.getEmployeeDesignationId());
            mobileRequestEntity.setIsSuperAdmin(loginDetails.isSuperAdmin());
            mobileRequestEntity.setUlbCode(loginDetails.getUlbCode());
            mobileRequestEntity.setUlbGradeId(loginDetails.getUlbGradeId());
            mobileRequestEntity.setBaseEmployeeId(loginDetails.getBaseEmployeeId());
            mobileRequestEntity.setEmployeeId(loginDetails.getEmployeeId());
            mobileRequestEntity.setEmployeeName(loginDetails.getEmployeeName());
            mobileRequestEntity.setToken("Bearer " + loginDetails.getToken());
            if ((Activity)context instanceof MainActivity) {
                mobileRequestEntity.setSenderSearchValue(((MainActivity) context).getSender());
                mobileRequestEntity.setReceiverSearchValue(((MainActivity) context).getReceiver());
                mobileRequestEntity.setFilterStatus(((MainActivity) context).getStatus());
                mobileRequestEntity.setClientCode(((MainActivity) context).getClientCode());
                mobileRequestEntity.setSearchValue(((MainActivity) context).getSearchValue());
                if (loginDetails.isSuperAdmin()) {
                    mobileRequestEntity.setUlbCode(((MainActivity) context).getUlbCode());
                }
            }
        }
        return mobileRequestEntity;
    }

//public static final String MAIN_URL = "https://gpmsuate.com/gpms/"; // Development
public static final String MAIN_URL = "https://gpmsuate.com/gpms/";//upsida
//public static final String MAIN_URL = "https://gpmslive.com/gpms_wbphidcl/";
//public static final String MAIN_URL = "https://gpmsuate.com/gpms_upsida/"; //urida
//    https://gpmsuate.com/gpms_upsida/login
//    https://gpmsuate.com/gpms_upsida/
// public static final String MAIN_URL = "http://192.168.0.136:8081/gpms/"; //sandeep //pruthvi

    //public static final String MAIN_URL = "https://gpmsuate.com/gpms_urida/"; //urida
    
    public static final String BASE_URL =     MAIN_URL+"mobile/";
    public static final String IMAGE_URL =      MAIN_URL+"mobile/projectsimages/";
    public static final String DOCUMENT_URL =        MAIN_URL+"mobile/projectdocs/";
    public static final String DE_DOCUMENT_URL = MAIN_URL+"mobile/projectsimages/excels/";
    public static final String DOCUMENT_URL2 = MAIN_URL+"mobileimages/";


    private static  final String API_ADMIN_SANCTION_LIST = "asn";


    private String getLoginUri() {
        final String API_LOGIN = "authentication/validatelogin";
        return BASE_URL + API_LOGIN;
    }


    private String getAlertsListUri() {
        final String API_ALERTS = "alerts";
        return BASE_URL + API_ALERTS;
    }


    private String getUpdateReadStatusUri() {
        final String API_UPDATE_INBOX_READ_STATUS = "sync/update/readstatus";
        return BASE_URL + API_UPDATE_INBOX_READ_STATUS;
    }

    private String getWorkAnalyticsUri(String workId) {
        final String API_WORK_ANALYTICS = "analytics/work";
        return BASE_URL + API_WORK_ANALYTICS + "/" + workId;
    }

    private String getEmployeeAnalyticsUri(String employeeId) {
        final String API_EMPLOYEE_ANALYTICS = "analytics/link/employee";
        return BASE_URL + API_EMPLOYEE_ANALYTICS + "/" + employeeId;
    }


    private String getUserProfileUri() {
        final String API_USER_PROFILE = "online/userprofile";
        return BASE_URL + API_USER_PROFILE;
    }


    private String getDetailEstimationDetailsUri(String detailEstimationId) {
        final String API_DETAIL_ESTIMATION_DETAILS = "online/detailedestimates";
        return BASE_URL + API_DETAIL_ESTIMATION_DETAILS + "/" + detailEstimationId;
    }

    private String getAsnTsnReadStatusUri(String asnTsnId) {
        return BASE_URL + API_ADMIN_SANCTION_LIST + "/" + asnTsnId + "/readstatusupdate";
    }


    private String getLogoutUri() {
        final String API_LOGOUT = "authentication/logout";
        return BASE_URL + API_LOGOUT;
    }

    private String getQCInspectionSaveUri() {
        final String API_QC_INSPECTION = "inspections/qcinspection";
        return BASE_URL + API_QC_INSPECTION;
    }

    private String getWorkInceptionDropdownsUri() {
        final String API_WORK_INCEPTION_DROPDOWNS = "online/workinception/dropdowns";
        return BASE_URL + API_WORK_INCEPTION_DROPDOWNS;
    }

    private String getAuditSaveUri() {
        final String API_AUDIT_SAVE = "online/audits";
        return BASE_URL + API_AUDIT_SAVE;
    }


    private String getEmployeeULBAnalyticsUri(String ulbId) {
        final String API_ULB_ANALYTICS_EMPLOYEE = "analytics/ulb3";
        return BASE_URL + API_ULB_ANALYTICS_EMPLOYEE + "/" + ulbId;
    }

    private String getHistorySanctionListtUri() {
        final String API_HISTORY_SANCTION_LIST = "asn/approvalshistory";
        return BASE_URL + API_HISTORY_SANCTION_LIST;
    }

    private String sendMileStoneTargetUri() {
        final String API_MILESTONE_TARGET_SAVING = "online/savefornightydates";
        return BASE_URL + API_MILESTONE_TARGET_SAVING;
    }

    private String getAuthorizedRecordSaveUri() {
        final String API_AUTHORIZED_RECORDS_SAVE = "asn/update/authorities";
        return BASE_URL + API_AUTHORIZED_RECORDS_SAVE;
    }

    private String getMileStoneListUri() {
        final String API_MILESTONELIST = "online/fortnightmilestones";
        return BASE_URL + API_MILESTONELIST;
    }

    private String getSmsFuntionaryListUri(String messageId) {
        final String API_SMS_FUNCTIONARYS = "alerts/functionaries";
        return BASE_URL + API_SMS_FUNCTIONARYS + "/" + messageId;
    }

    public LoginResponseEntity login(LoginRequestEntity requestEntity) {
        LoginResponseEntity responseEntity = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileLoginRequestEntity", new Gson().toJson(requestEntity));

        ResponseEntity response = restTemplate.postForEntity(getLoginUri(), part, String.class);
        if (response.getStatusCode() == HttpStatus.OK) {
            responseEntity = new Gson().fromJson(response.getBody().toString(), LoginResponseEntity.class);
        }
        return responseEntity;
    }


    public void changeInboxReadStatus(List<String> mbReferenceList) {

        MobileRequestEntity mobileRequestEntity = getMobileRequestEntity();
        mobileRequestEntity.setPermissionId(Utils.PERMISSION_MB_RECORDS_VIEW);
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mbReferenceNumbers", new Gson().toJson(mbReferenceList));
        part.add("mobileRequestEntity", new Gson().toJson(mobileRequestEntity));

        try {
            ResponseEntity response = restTemplate.postForEntity(
                    getUpdateReadStatusUri(), part, String.class);
          //  Log.w(TAG, "read status response : " + response);
            status = response.getStatusCode() == HttpStatus.OK;
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
    }

    public WorkAnalyticsEntity getWorkAnalyticsInfo(String workId) {
        WorkAnalyticsEntity analyticsEntity = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));

        try {
            ResponseEntity response = restTemplate.postForEntity(
                    getWorkAnalyticsUri(workId), part, String.class);

            if (response.getStatusCode() == HttpStatus.OK) {
                analyticsEntity = new Gson().fromJson(response.getBody().toString(), WorkAnalyticsEntity.class);
              //  Log.w(TAG, response.getBody().toString());
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return analyticsEntity;
    }


    public EmployeeDetailsAnalyticsEntity getEmployeeAnalyticsInfo(String employeeId, String ulbId) {
        EmployeeDetailsAnalyticsEntity employeeAnalyticsEntity = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));

        part.add("ulbId", ulbId);
        try {
            ResponseEntity response = restTemplate.postForEntity(
                    getEmployeeAnalyticsUri(employeeId), part, String.class);

            if (response.getStatusCode() == HttpStatus.OK) {
                employeeAnalyticsEntity = new Gson().fromJson(response.getBody().toString(), EmployeeDetailsAnalyticsEntity.class);
               // Log.w(TAG, response.getBody().toString());
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return employeeAnalyticsEntity;
    }

    public List<AlertsEntity> getAlertsList(String workId) {
        List<AlertsEntity> alertsList = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));
        if (workId != null) {
            part.add("workOrderId", workId);
        }

        try {
            ResponseEntity response = restTemplate.postForEntity(getAlertsListUri(), part, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                Type listType = new TypeToken<List<AlertsEntity>>() {
                }.getType();
                GsonBuilder builder = new GsonBuilder();
                builder.registerTypeAdapter(Date.class, new JsonDateDeserializer());
                alertsList = builder.create().fromJson(response.getBody().toString(),
                        listType);
               // Log.w(TAG, response.getBody().toString());
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return alertsList;
    }

    public LoginResponseEntity getUserProfile() {
        LoginResponseEntity loginResponseEntity = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));

        try {
            ResponseEntity response = restTemplate.postForEntity(
                    getUserProfileUri(), part, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                loginResponseEntity = new Gson().fromJson(response.getBody().toString(), LoginResponseEntity.class);
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
      //  Log.w(TAG, "" + loginResponseEntity);
        return loginResponseEntity;
    }

    public PaginationDetailedEstEntity getDetailEstimationDetails(String detailEstimationId, int offset, int pageSize, boolean isLastPage) {
        PaginationDetailedEstEntity detailEstimationEntity = null;

        MobileRequestEntity mobileRequestEntity = getMobileRequestEntity();
        mobileRequestEntity.setPermissionId(Utils.PERMISSION_ESTIMATES_VIEW);
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(mobileRequestEntity));
        part.add("offset", new Gson().toJson(offset));
        part.add("pageSize", new Gson().toJson(pageSize));
        part.add("isLastPage", new Gson().toJson(isLastPage));
       // Log.w(TAG, "Detail Est. Details Uri : " + part.toString());

        try {
            ResponseEntity response = restTemplate.postForEntity(
                    getDetailEstimationDetailsUri(detailEstimationId), part, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                detailEstimationEntity = new Gson().fromJson(response.getBody().toString(), PaginationDetailedEstEntity.class);
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return detailEstimationEntity;
    }




    public boolean changeReadStatusOfAsn(String asnTsnId) {

        MobileRequestEntity mobileRequestEntity = getMobileRequestEntity();
        mobileRequestEntity.setPermissionId(Utils.PERMISSION_ESTIMATES_VIEW);
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(mobileRequestEntity));
       // Log.w(TAG, "Est.Read Status Details Uri : " + getAsnTsnReadStatusUri(asnTsnId));

        try {
            ResponseEntity response = restTemplate.postForEntity(
                    getAsnTsnReadStatusUri(asnTsnId), part, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
              //  Log.w(TAG, "Estimations read status changed.");
                return true;
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

        return false;
    }

    public boolean logout() {
        boolean status = false;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));

      //  Log.w(TAG, "mobileRequestEntity : " + new Gson().toJson(getMobileRequestEntity()));
       // Log.w(TAG, "Logout Uri : " + getLogoutUri());
        try {

            ResponseEntity response = restTemplate.postForEntity(
                    getLogoutUri(), part, String.class);
           // Log.w(TAG, "Logout PreliminaryDeatilsEntity : " + response.toString());
            status = response.getStatusCode() == HttpStatus.OK;
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
                status = true;
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return status;
    }


    public boolean saveQCInspection(QCInspectionEntity qcInspectionEntity) {
        boolean status = false;
        MobileRequestEntity mobileRequestEntity = getMobileRequestEntity();
        if (mobileRequestEntity != null) {
            //    mobileRequestEntity.setPermissionId(Utils.PERMISSION_MB_RECORDS_CREATE);

          //  Log.w(TAG, "qcInspectionEntity json : " + new Gson().toJson(qcInspectionEntity));
            MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
            part.add("inspectionString", new Gson().toJson(qcInspectionEntity));
            part.add("mobileRequestEntity", new Gson().toJson(mobileRequestEntity));

            for (ImageEntity imageEntity : qcInspectionEntity.getInspectionImagesEntities()) {
                FileSystemResource measurementImage = new FileSystemResource(imageEntity.getImage());
                if (measurementImage.exists()) {
                    part.add("inspectionImages", measurementImage);
                }
            }

            FileSystemResource inspectorSignature = new FileSystemResource(
                    qcInspectionEntity.getInspectorSignature());
            if (inspectorSignature.exists()) {
                part.add("inspectorSignature", inspectorSignature);
            }

            if (qcInspectionEntity.getContractorSignature() != null) {
                FileSystemResource contractorSignature = new FileSystemResource(
                        qcInspectionEntity.getContractorSignature());
                if (contractorSignature.exists()) {
                    part.add("contractorSignature", contractorSignature);
                }
            }

          if (qcInspectionEntity.getInspectionDocuments()!=null) {
              for (QCInspectionDocumentEntity documentEntity : qcInspectionEntity.getInspectionDocuments()) {
                  FileSystemResource document = new FileSystemResource(documentEntity.getName());
                  if (document.exists()) {
                      part.add("inspectionDocuments", document);
                  }
              }
          }else {
              part.add("inspectionDocuments", null);

          }

            try {
                ResponseEntity response = restTemplate.postForEntity(
                        getQCInspectionSaveUri(), part, String.class);
             //   Log.w(TAG, response.toString());
                if (response.getStatusCode() == HttpStatus.CREATED) {
                    status = true;
                }
            } catch (HttpClientErrorException e) {
                Log.e(Utils.EXCEPTION,e.toString());
                if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                    String msg = "Session expired";
                    msg = e.getResponseBodyAsString().toString();
                    Utils.sessionExpired(context, "" + msg);
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        return status;
    }


    public WorkInceptionSetupResponseEntity getWorkInceptionDropdowns() {
        WorkInceptionSetupResponseEntity responseEntity = null;

        MobileRequestEntity mobileRequestEntity = getMobileRequestEntity();
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(mobileRequestEntity));

        try {
            ResponseEntity response = restTemplate.postForEntity(getWorkInceptionDropdownsUri(), part, String.class);

            if (response.getStatusCode() == HttpStatus.OK) {
                responseEntity = new Gson().fromJson(response.getBody().toString(),
                        WorkInceptionSetupResponseEntity.class);
               // Log.w(TAG, response.getBody().toString());
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return responseEntity;
    }


    public boolean saveSocialAudit(SocialAuditEntity socialAuditEntity) {
        boolean status = false;
        MobileRequestEntity mobileRequestEntity = getMobileRequestEntity();
        if (mobileRequestEntity != null) {
            MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
            part.add("auditString", new Gson().toJson(socialAuditEntity));
            part.add("mobileRequestEntity", new Gson().toJson(mobileRequestEntity));

            for (String image : socialAuditEntity.getImagesFileNames()) {
                FileSystemResource imageFile = new FileSystemResource(image);
                if (imageFile.exists()) {
                    part.add("images", imageFile);
                }
            }

            FileSystemResource videoFile = new FileSystemResource(socialAuditEntity.getVideoFileName());
            if (videoFile.exists()) {
                part.add("videoFile", videoFile);
            }

            FileSystemResource enggSignature = new FileSystemResource(socialAuditEntity.getEngineerSignature());
            if (enggSignature.exists()) {
                part.add("engineerSignature", enggSignature);
            }

            if (socialAuditEntity.getResidentSignature() != null) {
                FileSystemResource residentSignature = new FileSystemResource(socialAuditEntity.getResidentSignature());
                if (residentSignature.exists()) {
                    part.add("residentSignature", residentSignature);
                }
            }

           // Log.w("part", part.toString());
            try {



                ResponseEntity response = restTemplate.postForEntity(getAuditSaveUri(), part, String.class);

               // Log.w(TAG, response.toString());
                if (response.getStatusCode() == HttpStatus.CREATED) {
                    status = true;
                }
            } catch (HttpClientErrorException e) {
                Log.e(Utils.EXCEPTION,e.toString());
                if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                    String msg = "Session expired";
                    msg = e.getResponseBodyAsString().toString();
                    Utils.sessionExpired(context, "" + msg);
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        return status;
    }

    public List<ToBeCheckedHistoryListEntity> getHistorySanctionList(String detailedEstimateId,
                                                                     String winCode, String workFlowType) {
        List<ToBeCheckedHistoryListEntity> adminHistorySanctionList = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));
        part.add("winCode", winCode);
        part.add("workFlowType", workFlowType);

      //  Log.w("part", new Gson().toJson(part));
       // Log.w("withoutGson", part.toString());
        try {
            ResponseEntity response = null;

            response = restTemplate.postForEntity(getHistorySanctionListtUri(), part, String.class);

            if (response.getStatusCode() == HttpStatus.OK) {
                Type listType = new TypeToken<List<ToBeCheckedHistoryListEntity>>() {
                }.getType();
                GsonBuilder builder = new GsonBuilder();
                builder.registerTypeAdapter(Date.class, new JsonDateDeserializer());
                adminHistorySanctionList = builder.create().fromJson(response.getBody().toString(),
                        listType);
           //     Log.w(TAG, response.getBody().toString());
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return adminHistorySanctionList;
    }


    public boolean saveAuthoritesDeatails(AuthorityDetailsEntity authorityDetailsEntity) {
        boolean status = false;
        MobileRequestEntity mobileRequestEntity = getMobileRequestEntity();
        if (mobileRequestEntity != null) {
            mobileRequestEntity.setPermissionId(Utils.PERMISSION_MB_RECORDS_CREATE);

           // Log.w(TAG, "mb json : " + new Gson().toJson(authorityDetailsEntity));
            MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
            part.add("authoritiesString", new Gson().toJson(authorityDetailsEntity));
            part.add("mobileRequestEntity", new Gson().toJson(mobileRequestEntity));

            if (authorityDetailsEntity.getPreambleDocument() != null) {
                FileSystemResource preambleDocument = new FileSystemResource(
                        authorityDetailsEntity.getPreambleDocument());
                if (preambleDocument.exists()) {
                    part.add("preambleDocument", preambleDocument);
                }

            }
            if (authorityDetailsEntity.getMeetingMinutesDocument() != null) {
                FileSystemResource meetingMinutesDocument = new FileSystemResource(
                        authorityDetailsEntity.getMeetingMinutesDocument());
                if (meetingMinutesDocument.exists()) {
                    part.add("meetingMinutesDocument", meetingMinutesDocument);
                }
            }
            if (authorityDetailsEntity.getResolutionDocument() != null) {
                FileSystemResource resolutionDocument = new FileSystemResource(
                        authorityDetailsEntity.getResolutionDocument());
                if (resolutionDocument.exists()) {
                    part.add("resolutionDocument", resolutionDocument);
                }
            }
            if (authorityDetailsEntity.getResolutionSignature() != null) {
                FileSystemResource resolutionSignature = new FileSystemResource(
                        authorityDetailsEntity.getResolutionSignature());
                if (resolutionSignature.exists()) {
                    part.add("resolutionSignature", resolutionSignature);
                }
            }

            try {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.MULTIPART_FORM_DATA);
                HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<MultiValueMap<String, Object>>(part, headers);
                ResponseEntity response = restTemplate.postForEntity(getAuthorizedRecordSaveUri(), requestEntity, String.class);
                if (response.getStatusCode() == HttpStatus.OK) {
                    status = true;
                }
            } catch (HttpClientErrorException e) {
                Log.e(Utils.EXCEPTION,e.toString());
                if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                    String msg = "Session expired";
                    msg = e.getResponseBodyAsString().toString();
                    Utils.sessionExpired(context, "" + msg);
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        return status;
    }



    public MilestoneListEntity getMileStoneList(String workId) {
        MilestoneListEntity milestoneListEntity = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));
        part.add("workOrderId", workId);
        try {
            ResponseEntity response = null;
            response = restTemplate.postForEntity(getMileStoneListUri(), part, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                milestoneListEntity = new Gson().fromJson(response.getBody().toString(),
                        MilestoneListEntity.class);
               // Log.w(TAG, response.getBody().toString());
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return milestoneListEntity;
    }


    public boolean sendMileStoneTargetList(String workOrderId, List<FortNightStartEndDateSavingEntity> fortNightStartEndDateSavingEntityList) {
        boolean status = false;
      //  Log.w(TAG, "json : " + new Gson().toJson(fortNightStartEndDateSavingEntityList));

        MobileRequestEntity mobileRequestEntity = getMobileRequestEntity();
        mobileRequestEntity.setPermissionId(Utils.PERMISSION_MB_RECORDS_VIEW);
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mileStones", new Gson().toJson(fortNightStartEndDateSavingEntityList));
        part.add("mobileRequestEntity", new Gson().toJson(mobileRequestEntity));
        part.add("workOrderId", workOrderId);

        try {
            ResponseEntity response = restTemplate.postForEntity(
                    sendMileStoneTargetUri(), part, String.class);
          //  Log.w(TAG, "read status response : " + response);
            status = response.getStatusCode() == HttpStatus.OK;
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return status;
    }

    public ULBAnalyticsEmployeeEntity getEmployeeULBAnalyticsInfo(String ulbId) {
        ULBAnalyticsEmployeeEntity analyticsEntity = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));

        try {
            ResponseEntity response = restTemplate.postForEntity(
                    getEmployeeULBAnalyticsUri(ulbId), part, String.class);

            if (response.getStatusCode() == HttpStatus.OK) {
                analyticsEntity = new Gson().fromJson(response.getBody().toString(), ULBAnalyticsEmployeeEntity.class);
              //  Log.w(TAG, response.getBody().toString());
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return analyticsEntity;
    }


    public List<SMSDeliveryEntity> getSmsFunctionaryList(String messageId) {
        List<SMSDeliveryEntity> pendingRecordsList = null;
        MultiValueMap<String, Object> part = new LinkedMultiValueMap<>();
        part.add("mobileRequestEntity", new Gson().toJson(getMobileRequestEntity()));

        try {
            ResponseEntity response = restTemplate.postForEntity(
                    getSmsFuntionaryListUri(messageId), part, String.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                Type listType = new TypeToken<List<SMSDeliveryEntity>>() {
                }.getType();
                GsonBuilder builder = new GsonBuilder();
                builder.registerTypeAdapter(Date.class, new JsonDateDeserializer());
                pendingRecordsList = builder.create().fromJson(response.getBody().toString(),
                        listType);
             //   Log.w(TAG, response.getBody().toString());
            }
        } catch (HttpClientErrorException e) {
            Log.e(Utils.EXCEPTION,e.toString());
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                DBUtils.logout(context);
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return pendingRecordsList;
    }
    public void chooseFile(Context context)
    {
        Intent chooseFile;
        Intent intent;
        chooseFile = new Intent(Intent.ACTION_GET_CONTENT);
        chooseFile.setType("file/*");
        chooseFile.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
        intent = Intent.createChooser(chooseFile, "Choose a file");
        ((Activity)context).startActivityForResult(intent, 01);
    }
}