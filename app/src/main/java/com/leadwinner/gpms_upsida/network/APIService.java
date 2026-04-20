package com.leadwinner.gpms_upsida.network;

import com.google.gson.JsonElement;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.AdminSanctionListEntity;
import com.leadwinner.gpms_upsida.dao.entity.AdminSyncEntity;
import com.leadwinner.gpms_upsida.dao.entity.AsnView;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityDetailsViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQPaginationEntity;
import com.leadwinner.gpms_upsida.dao.entity.BillOrWorkSlipsAmountEntity;
import com.leadwinner.gpms_upsida.dao.entity.BillsDetailsResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.ConsolidationEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRStatusListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DelayReasonListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationParentEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstBOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DraftCommentsEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeesAndAuthoritiesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.EoatEntity;
import com.leadwinner.gpms_upsida.dao.entity.GalleryImagesEntity;
import com.leadwinner.gpms_upsida.dao.entity.HindranceRegisterEntity;
import com.leadwinner.gpms_upsida.dao.entity.IpwaListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LOAViewDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordsViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneStatusHistoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ModeOfAllotmentEntity;
import com.leadwinner.gpms_upsida.dao.entity.NotificationListEntity;
import com.leadwinner.gpms_upsida.dao.entity.OtpStatusEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationDetailedEstEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationEntity;
import com.leadwinner.gpms_upsida.dao.entity.PendingRecordEntity;
import com.leadwinner.gpms_upsida.dao.entity.PrefaceDetails;
import com.leadwinner.gpms_upsida.dao.entity.PreliminaryDeatilsEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionListEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionEntity;
import com.leadwinner.gpms_upsida.dao.entity.RevertDesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.RevisedASNListEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAMainCategoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAMainDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAPredictiveEntity;
import com.leadwinner.gpms_upsida.dao.entity.SAPredictiveWorksEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSDeliveryEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.SetupSyncResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.SocialAuditEntity;
import com.leadwinner.gpms_upsida.dao.entity.SubdivisionsEntity;
import com.leadwinner.gpms_upsida.dao.entity.SummeryListEntity;
import com.leadwinner.gpms_upsida.dao.entity.ToBeCheckedHistoryListEntity;
import com.leadwinner.gpms_upsida.dao.entity.TopTenDelayedWorksEntity;
import com.leadwinner.gpms_upsida.dao.entity.TypewiseWorkDetails;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsEmployeeEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsFirstEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBAnalyticsSecondEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBFinancialDetails;
import com.leadwinner.gpms_upsida.dao.entity.ULBObservationTrackerEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.dao.entity.VisualAuditListEntity;
import com.leadwinner.gpms_upsida.dao.entity.VisualizationEntity;
import com.leadwinner.gpms_upsida.dao.entity.WardEntity;
import com.leadwinner.gpms_upsida.dao.entity.WardwiseFinancialDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkAnalyticsEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkFinancialDetails;
import com.leadwinner.gpms_upsida.dao.entity.WorkInceptionEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkStagesPaginationEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkWiseDocumentEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkslipViewEntity;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Url;

/**
 * The interface Api service.
 */
public interface APIService {

    /**
     * Terms and condition request otp call.
     *
     * @param employeeId the employee id
     * @return the call
     */
    @POST("authentication/otp/generate")
    Call<OtpStatusEntity> termsAndConditionRequestOtp(@Query("employeeId") String employeeId, @Query("regId") String regId);

    /**
     * Terms and condition verify otp call.
     *
     * @param employeeId the employee id
     * @param otp        the otp
     * @return the call
     */
    @POST("authentication/otp/validate")
    Call<OtpStatusEntity> termsAndConditionVerifyOtp(@Query("employeeId") String employeeId, @Query("otp") String otp);

    /**
     * Gets otp for change password.
     *
     * @param employeeId the employee id
     * @return the otp for change password
     */
    @POST("changepassword/generateotp")
    Call<OtpStatusEntity> getOtpForChangePassword(@Query("employeeId") String employeeId);

    /**
     * Verify otp for change password call.
     *
     * @param employeeId the employee id
     * @param otp        the otp
     * @return the call
     */
    @POST("changepassword/otp/validate")
    Call<OtpStatusEntity> verifyOtpForChangePassword(@Query("employeeId") String employeeId, @Query("otp") String otp);


    /**
     * Change password call.
     *
     * @param employeeId the employee id
     * @param password   the password
     * @param token      the token
     * @return the call
     */
    @POST("changepassword/newpassword")
    Call<OtpStatusEntity> changePassword(@Query("employeeId") String employeeId, @Query("password") String password, @Query("token") String token);

    /**
     * Terms and condition accepting call.
     *
     * @param employeeId the employee id
     * @return the call
     */
    @POST("authentication/update/aggreementflag")
    Call<Void> termsAndConditionAccepting(@Query("employeeId") String employeeId);


    /**
     * Login call.
     *
     * @param mobileLoginRequestEntity the mobile login request entity
     * @return the call
     */
    @POST("authentication/validatelogin")
    Call<LoginResponseEntity> login(@Body LoginRequestEntity mobileLoginRequestEntity);

    /**
     * Logout call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("authentication/logout")
    Call<Void> logout(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets procurement list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the procurement list
     */
    @POST("online/procurements/list")
    Call<List<ProcurementListEntity>> getProcurementList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets procurement view details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the procurement view details
     */
    @POST("online/procurements/view")
    Call<JsonElement> getProcurementViewDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Create inception call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("online/workinceptions")
    Call<JsonElement> createInception(@Body MobileRequestEntity mainEntity);

    /**
     * Gets estimation list.
     *
     * @param mainEntity the main entity
     * @return the estimation list
     */
    @POST("online/estimations/list")
    Call<List<LineEstimationListEntity>> getEstimationList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets estimation view.
     *
     * @param mainEntity the main entity
     * @return the estimation view
     */
    @POST("online/estimations/view")
    Call<LineEstimationEntity> getEstimationView(@Body MobileRequestEntity mainEntity);

    /**
     * Gets doc estimation view.
     *
     * @param mainEntity the main entity
     * @return the doc estimation view
     */
    @POST("online/preview")
    Call<JsonElement> getDocEstimationView(@Body MobileRequestEntity mainEntity);

    /**
     * Gets detail est list.
     *
     * @param mainEntity the main entity
     * @return the detail est list
     */
    @POST("online/detailedestimations/list")
    Call<List<DetailedEstimationsListEntity>> getDetailEstList(@Body MobileRequestEntity mainEntity);


    /**
     * Gets asn list.
     *
     * @return the asn list
     */
    @POST("online/documents/save")
//	Call<List<JsonElement>> saveDocuments(@Body MobileRequestEntity mobileRequestEntity, @Query("documentEncodedString")FileSystemResource fileSystemResource);
    Call<JsonElement> saveDocuments(@Body MobileRequestEntity mobileRequestEntity);


    @POST("asn")
    Call<List<AdminSanctionListEntity>> getAsnList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets authority data view.
     *
     * @param mainEntity the main entity
     * @return the authority data view
     */
    @POST("asn/authoritydetails")
    Call<AuthorityDetailsViewEntity> getAuthorityDataView(@Body MobileRequestEntity mainEntity);

    /**
     * Send tsn data call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("tsn/update")
    Call<Void> sendTSNData(@Body MobileRequestEntity mainEntity);

    /**
     * Gets flow of work.
     *
     * @param mainEntity the main entity
     * @return the flow of work
     */
    @POST("asn/view")
//todo
    Call<AuthorityStatusWithWorkFlowEntity> getFlowOfWork(@Body MobileRequestEntity mainEntity);

    /**
     * Gets designations for asn.
     *
     * @param mainEntity the main entity
     * @return the designations for asn
     */
    @POST("asn/asntsnapprovals/designations")
    Call<DesignationParentEntity> getDesignationsForAsn(@Body MobileRequestEntity mainEntity);

    /**
     * Gets employees for asn.
     *
     * @param mainEntity the main entity
     * @return the employees for asn
     */
    @POST("asn/employees")
    Call<List<EmployeNamesListEntity>> getEmployeesForAsn(@Body MobileRequestEntity mainEntity);

    /**
     * Gets revert employees for asn.
     *
     * @param mainEntity the main entity
     * @return the revert employees for asn
     */
    @POST("asn/reverted/employees")
//todo
    Call<List<RevertDesignationEntity>> getRevertEmployeesForAsn(@Body MobileRequestEntity mainEntity);

    /**
     * Updating asn call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("asn/update")
//todo
    Call<Void> updatingAsn(@Body MobileRequestEntity mainEntity);

    /**
     * Gets detail est details.
     *
     * @param mainEntity the main entity
     * @return the detail est details
     */
    @POST("online/detailedestimations/view")
    Call<PaginationDetailedEstEntity> getDetailEstDetails(@Body MobileRequestEntity mainEntity);

    /**
     * Gets est details in asn.
     *
     * @param mainEntity the main entity
     * @return the est details in asn
     */
    @POST("asn/all")
    Call<LineEstimationEntity> getEstDetailsInAsn(@Body MobileRequestEntity mainEntity);

    /**
     * Gets inception details in asn.
     *
     * @param mainEntity the main entity
     * @return the inception details in asn
     */
    @POST("asn/all")
    Call<JsonElement> getInceptionDetailsInAsn(@Body MobileRequestEntity mainEntity);

    /**
     * Gets detail est detail in asn.
     *
     * @param mainEntity the main entity
     * @return the detail est detail in asn
     */
    @POST("asn/all")
    Call<PaginationDetailedEstEntity> getDetailEstDetailInAsn(@Body MobileRequestEntity mainEntity);

    /**
     * Gets emp authority list.
     *
     * @param mainEntity the main entity
     * @return the emp authority list
     */
    @POST("asn/forwarddropdowns")
    Call<EmployeesAndAuthoritiesListEntity> getEmpAuthorityList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets otpasn.
     *
     * @param mainEntity the main entity
     * @return the otpasn
     */
    @POST("asn/otp/generate")
    Call<Void> getOTPASN(@Body MobileRequestEntity mainEntity);

    /**
     * Verify otp asn call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("asn/otp/validate")
    Call<OtpStatusEntity> verifyOtpAsn(@Body MobileRequestEntity mainEntity);

    /**
     * Gets revert design list.
     *
     * @param mainEntity the main entity
     * @return the revert design list
     */
    @POST("asn/reverted/employees")
    Call<List<RevertDesignationEntity>> getRevertDesignList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets technical sanction list data.
     *
     * @param mainEntity the main entity
     * @return the technical sanction list data
     */
    @POST("tsn")
    Call<List<AdminSanctionListEntity>> getTechnicalSanctionListData(@Body MobileRequestEntity mainEntity);

    /**
     * Gets technical sanction view data.
     *
     * @param mainEntity the main entity
     * @return the technical sanction view data
     */
    @POST("tsn/view")
    Call<JsonElement> getTechnicalSanctionViewData(@Body MobileRequestEntity mainEntity);

    /**
     * Gets approvals list.
     *
     * @param mainEntity the main entity
     * @return the approvals list
     */
    @POST("asn/approvalshistory")
    Call<List<ToBeCheckedHistoryListEntity>> getApprovalsList(@Body MobileRequestEntity mainEntity);

    /**
     * Sync master data call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("sync/setup")
    Call<SetupSyncResponseEntity> syncMasterData(@Body MobileRequestEntity mainEntity);

    /**
     * Send offline data call.
     *
     * @param url                 the url
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST
    Call<Void> sendOfflineData(@Url String url, @Body MobileRequestEntity mobileRequestEntity);

    /**
     * Send offline mb data call.
     *
     * @param url                 the url
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST
    Call<Void> sendOfflineMBData(@Url String url, @Body MobileRequestEntity mobileRequestEntity);

    /**
     * Send offline draft data call.
     *
     * @param url                 the url
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST
    Call<JsonElement> sendOfflineDraftData(@Url String url, @Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets test check list.
     *
     * @param mainEntity the main entity
     * @return the test check list
     */
    @POST("online/workwise/mbrecordings")
    Call<List<MBookRecordingEntity>> getTestCheckList(@Body MobileRequestEntity mainEntity);

    /**
     * Send offline boq call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("newboq/save")
    Call<List<BOQEntity>> sendOfflineBOQ(@Body MobileRequestEntity mainEntity);

    /**
     * Update new boq call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("newboq/update")
    Call<Void> updateNewBOQ(@Body MobileRequestEntity mainEntity);

    /**
     * Send test check data call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("measurementbooks/testcheck")
    Call<Void> sendTestCheckData(@Body MobileRequestEntity mainEntity);

    /**
     * Gets qc inspection list.
     *
     * @param mainEntity the main entity
     * @return the qc inspection list
     */
    @POST("online/qcinspections/list")
    Call<List<QCInspectionListEntity>> getQCInspectionList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets qc inspection data view.
     *
     * @param mainEntity the main entity
     * @return the qc inspection data view
     */
    @POST("online/qcinspections/view")
    Call<QCInspectionViewEntity> getQCInspectionDataView(@Body MobileRequestEntity mainEntity);

    /**
     * Gets new boq list.
     *
     * @param mainEntity the main entity
     * @return the new boq list
     */
    @POST("newboq/list")
    Call<List<BOQEntity>> getNewBOQList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets boq details.
     *
     * @param mainEntity the main entity
     * @return the boq details
     */
    @POST("newboq/view")
    Call<JsonElement> getBOQDetails(@Body MobileRequestEntity mainEntity);

    /**
     * Gets new boq details.
     *
     * @param mainEntity the main entity
     * @return the new boq details
     */
    @POST("online/newboqs/view")
    Call<BOQEntity> getNewBOQDetails(@Body MobileRequestEntity mainEntity);

    /**
     * Gets mb history list.
     *
     * @param mainEntity the main entity
     * @return the mb history list
     */
    @POST("online/mbookrecordings")
    Call<List<MBookRecordsListEntity>> getMBHistoryList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets mb history view.
     *
     * @param url        the url
     * @param mainEntity the main entity
     * @return the mb history view
     */
    @POST
    Call<MBookRecordsViewEntity> getMBHistoryView(@Url String url, @Body MobileRequestEntity mainEntity);

    /**
     * Send comments from detail est call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("online/savecomments")
    Call<String> sendCommentsFromDetailEst(@Body MobileRequestEntity mainEntity);


    /**
     * Gets documents list.
     *
     * @param mainEntity the main entity
     * @return the documents list
     */
    @POST("online/documents")
    Call<List<WorkWiseDocumentEntity>> getDocumentsList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets milestone boq.
     *
     * @param mainEntity the main entity
     * @return the milestone boq
     */
    @POST("online/milestoneboqs")
    Call<MilestoneViewEntity> getMilestoneBOQ(@Body MobileRequestEntity mainEntity);

    /**
     * Gets work init view.
     *
     * @param mainEntity the main entity
     * @return the work init view
     */
    @POST("inspections")
    Call<List<MilestoneStatusHistoryEntity>> getWorkInitView(@Body MobileRequestEntity mainEntity);

    /**
     * Gets visual audit list.
     *
     * @param mainEntity the main entity
     * @return the visual audit list
     */
    @POST("online/audits")
    Call<Void> getVisualAuditSave(@Body MobileRequestEntity mainEntity);

    @POST("online/audits/list")
    Call<List<VisualAuditListEntity>> getVisualAuditList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets visual audit view.
     *
     * @param mainEntity the main entity
     * @return the visual audit view
     */
    @POST("online/audits/view")
    Call<SocialAuditEntity> getVisualAuditView(@Body MobileRequestEntity mainEntity);

    /**
     * Gets archive work list.
     *
     * @param mainEntity the main entity
     * @return the archive work list
     */
    @POST("online/archiveworks")
    Call<List<WorksListEntity>> getArchiveWorkList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets snashot details.
     *
     * @param mainEntity the main entity
     * @return the snashot details
     */
    @POST("online/workdetails")
    Call<WorkEntity> getSnashotDetails(@Body MobileRequestEntity mainEntity);

    @POST("online/workdetails")
    Call<JsonElement> getSnashotDetails2(@Body MobileRequestEntity mainEntity);

    /**
     * Gets workslip details.
     * http
     *
     * @param mainEntity the main entity
     * @return the workslip details
     */
    @POST("online/workslip")
    Call<WorkslipViewEntity> getWorkslipDetails(@Body MobileRequestEntity mainEntity);

    /**
     * Gets work slip list.
     *
     * @param mainEntity the main entity
     * @return the work slip list
     */
    @POST("online/workslip/list")
    Call<List<ULBObservationTrackerEntity>> getWorkSlipList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets bills or work slips amount.
     *
     * @param mainEntity the main entity
     * @return the bills or work slips amount
     */
    @POST("online/billsorworkslipsamounts")
    Call<List<BillOrWorkSlipsAmountEntity>> getBillsOrWorkSlipsAmount(@Body MobileRequestEntity mainEntity);


    /**
     * Modify watch list call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("online/watchlist/modify")
    Call<Void> modifyWatchList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets boq measurement details.
     *
     * @param entity the entity
     * @return the boq measurement details
     */
    @POST("online/boqs/items")
    Call<List<DetailedEstBOQMeasurementEntity>> getBoqMeasurementDetails(@Body MobileRequestEntity entity);

    /**
     * Gets contractor mb records list.
     *
     * @param entity the entity
     * @return the contractor mb records list
     */
    @POST("online/contractors/mbookrecordings/list")
    Call<List<MBookRecordsListEntity>> getContractorMBRecordsList(@Body MobileRequestEntity entity);

    /**
     * Gets contractor mb recording view.
     *
     * @param mainEntity the main entity
     * @return the contractor mb recording view
     */
    @POST("online/contractors/mbookrecordings/view")
    Call<MBookRecordsViewEntity> getContractorMBRecordingView(@Body MobileRequestEntity mainEntity);

    /**
     * Gets tracker data.
     *
     * @param entity the entity
     * @return the tracker data
     */
    @POST("analytics/trackerinfo")
    Call<WorkAnalyticsEntity> getTrackerData(@Body MobileRequestEntity entity);

    /**
     * Gets images.
     *
     * @param entity the entity
     * @return the images
     */
    @POST("analytics/gallery")
    Call<GalleryImagesEntity> getImages(@Body MobileRequestEntity entity);

    /**
     * Gets admin work list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the admin work list
     */
    @POST("admin/works")
    Call<PaginationEntity> getAdminWorkList(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets work details.
     *
     * @param mainEntity the main entity
     * @return the work details
     */
    @POST("admin/worksgridpagedata")
    Call<WorkEntity> getWorkDetails(@Body AdminMobileReqEntity mainEntity);

    /**
     * Gets dpr list.
     *
     * @param mainEntity the main entity
     * @return the dpr list
     */
    @POST("online/dprs/list")
    Call<List<DPRStatusListEntity>> getDPRList(@Body MobileRequestEntity mainEntity);


    /**
     * Send dpr list call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/dprs/save")
    Call<Void> sendDPRList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets dpr history view.
     *
     * @param entity the entity
     * @return the dpr history view
     */
    @POST("contractors/dailyprogressreport/view")
    Call<DPRFormEntity> getDPRHistoryView(@Body MobileRequestEntity entity);

    /**
     * Gets dpr history list.
     *
     * @param entity the entity
     * @return the dpr history list
     */
    @POST("contractors/dailyprogressreport/list")
    Call<List<DPRStatusListEntity>> getDPRHistoryList(@Body MobileRequestEntity entity);

    /**
     * Gets dpr view data.
     *
     * @param mainEntity the main entity
     * @return the dpr view data
     */
    @POST("online/dprs/view")
    Call<DPRFormEntity> getDPRViewData(@Body MobileRequestEntity mainEntity);

    /**
     * Gets dpr history data.
     *
     * @param mainEntity the main entity
     * @return the dpr history data
     */
    @POST("online/dprs/history")
    Call<List<DPRFormEntity>> getDPRHistoryData(@Body MobileRequestEntity mainEntity);

    /**
     * Send dpr approve call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("online/dprs/approval")
    Call<Void> sendDPRApprove(@Body MobileRequestEntity mainEntity);

    @POST("online/dprs/update")
    Call<Void> updateDPRApprove(@Body MobileRequestEntity mainEntity);

    /**
     * Gets ulb tracker data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the ulb tracker data
     */
    @POST("admin/trackerinfo")
    Call<ULBAnalyticsFirstEntity> getUlbTrackerData(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets work mb info data.
     *
     * @param url                 the url
     * @param mobileRequestEntity the mobile request entity
     * @return the work mb info data
     */
    @POST
    Call<ULBAnalyticsSecondEntity> getWorkMbInfoData(@Url String url, @Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets work employee data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the work employee data
     */
    @POST("admin/employeeworksstatus")
    Call<ULBAnalyticsEmployeeEntity> getWorkEmployeeData(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets admin pending record list.
     *
     * @param adminMobReqEntity the admin mob req entity
     * @return the admin pending record list
     */
    @POST("admin/pendingrecords")
    Call<List<PendingRecordEntity>> getAdminPendingRecordList(@Body MobileRequestEntity adminMobReqEntity);

    /**
     * Gets pending record list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the pending record list
     */
    @POST("online/pendingrecords")
    Call<List<PendingRecordEntity>> getPendingRecordList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets admin type wise work.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the admin type wise work
     */
    @POST("admin/chartsclickeventdata")
    Call<List<TypewiseWorkDetails>> getAdminTypeWiseWork(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets admin boq list.
     *
     * @param mainEntity the main entity
     * @return the admin boq list
     */
    @POST("admin/boqs")
    Call<List<BOQEntity>> getAdminBOQList(@Body MobileRequestEntity mainEntity);


    /**
     * Gets admin milestone list.
     *
     * @param mainEntity the main entity
     * @return the admin milestone list
     */
    @POST("admin/milestones")
    Call<List<MilestoneEntity>> getAdminMilestoneList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets visulization works list.
     *
     * @param mainEntity the main entity
     * @return the visulization works list
     */
    @POST("online/visualization")
    Call<List<VisualizationEntity>> getVisulizationWorksList(@Body MobileRequestEntity mainEntity);

    /**
     * Update read status call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("readstatus/update")
    Call<Void> updateReadStatus(@Body MobileRequestEntity mainEntity);

    /**
     * Update read status all noti call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("readstatus/updateall")
    Call<Void> updateReadStatusAllNoti(@Body MobileRequestEntity mainEntity);

    /**
     * Gets unread count.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the unread count
     */
    @POST("readstatus/unreadcount")
    Call<UnreadCountEntity> getUnreadCount(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets gcm unread count.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the gcm unread count
     */
    @POST("online/notifications/count")
    Call<UnreadCountEntity> getGCMUnreadCount(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets gcm notofication list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the gcm notofication list
     */
    @POST("online/notifications/list")
    Call<List<NotificationListEntity>> getGCMNotoficationList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Update gcm count call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("online/notifications")
    Call<Void> updateGCMCount(@Body MobileRequestEntity mainEntity);

    /**
     * Save emergency work call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("measurementbooks/adhoc")
    Call<Void> saveEmergencyWork(@Body MobileRequestEntity mainEntity);

    /**
     * Admin sync data call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("admin/syncdata")
    Call<AdminSyncEntity> adminSyncData(@Body AdminMobileReqEntity mainEntity);

    /**
     * Gets summery count.
     *
     * @param mainEntity the main entity
     * @return the summery count
     */
    @POST("online/summarycounts")
    Call<List<SummeryListEntity>> getSummeryCount(@Body MobileRequestEntity mainEntity);

    /**
     * Save un approved boqm book call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("measurementbooks")
    Call<Void> saveUnApprovedBOQMBook(@Body MobileRequestEntity mainEntity);

    /**
     * Gets authority status.
     *
     * @param mainEntity the main entity
     * @return the authority status
     */
    @POST("asn/approval/status")
    Call<AuthorityStatusWithWorkFlowEntity> getAuthorityStatus(@Body MobileRequestEntity mainEntity);

    /**
     * Gets authority status 1.
     *
     * @param mainEntity the main entity
     * @return the authority status 1
     */
    @POST("asn/approval/status")
    Call<JsonElement> getAuthorityStatus1(@Body MobileRequestEntity mainEntity);

    /**
     * Send offline sms call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/messages/save")
    Call<Void> sendOfflineSMS(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets sms list.
     *
     * @param mainEntity the main entity
     * @return the sms list
     */
    @POST("online/messages/list")
    Call<SMSResponseEntity> getSMSList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets sms functionary list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the sms functionary list
     */
    @POST("online/messages/functionaries")
    Call<List<SMSDeliveryEntity>> getSMSFunctionaryList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Eoat work detail call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("online/eoat/data")
    Call<JsonElement> eoatWorkDetail(@Body MobileRequestEntity mainEntity);

    /**
     * Gets employees for eoat.
     *
     * @param mainEntity the main entity
     * @return the employees for eoat
     */
    @POST("online/eoat/employees")
    Call<List<EmployeNamesListEntity>> getEmployeesForEoat(@Body MobileRequestEntity mainEntity);

    /**
     * Send eoat form call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/eoat/save")
    Call<Void> sendEoatForm(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Updating eoat call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/eoat/update")
    Call<Void> updatingEoat(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets eoat approval list data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the eoat approval list data
     */
    @POST("online/eoat/approvallogs")
    Call<List<EoatEntity>> getEOATApprovalListData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets eoat list data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the eoat list data
     */
    @POST("online/eoat/list")
    Call<JsonElement> getEOATListData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Send hindrances call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/hindranceregister/save")
    Call<Void> sendHindrances(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * @param mobileRequestEntity
     * @return
     */


    @POST("inspections/qcinspection")
    Call<Void> sendQcinception(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets hindrance list data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the hindrance list data
     */
    @POST("online/hindranceregister/list")
    Call<List<HindranceRegisterEntity>> getHindranceListData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets hindrances view.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the hindrances view
     */
    @POST("online/hindranceregister/view")
    Call<HindranceRegisterEntity> getHindrancesView(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets list data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the list data
     */
    @POST("online/retender/consolidatedprogress")
    Call<ConsolidationEntity> getconsolidationListData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets super admin.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the super admin
     */
    @POST("superadmin/data2")
    Call<SAMainDataEntity> getSuperAdmin(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets super admin analytics.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the super admin analytics
     */
    @POST("superadmin/data1")
    Call<SAMainDataEntity> getSuperAdminAnalytics(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets super admin predictive data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the super admin predictive data
     */
    @POST("superadmin/predictiveanalytics")
    Call<JsonElement> getSuperAdminPredictiveData(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets admin physical or financial data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the admin physical or financial data
     */
    @POST("web/analytics/phyvsfin/list")
    Call<List<SAPredictiveEntity>> getAdminPhysicalOrFinancialData(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets admin phyor finance filter.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the admin phyor finance filter
     */
    @POST("web/analytics/phyvsfin/ulblist")
    Call<JsonElement> getAdminPhyorFinanceFilter(@Body AdminMobileReqEntity mobileRequestEntity);

    /*
     *get Admin Etl info filter
     * @param MobileRequestEntity the Mobile Request entity
     */
    @POST("superadmin/migratedworkscount")
    Call<JsonElement> getETlInfofilter(@Body MobileRequestEntity mobileRequestEntity);

    @POST("superadmin/ulbdropdown")
    Call<JsonElement> getDelayAnalysisFilter(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets super admin work analytics.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the super admin work analytics
     */
    @POST("superadmin/predictiveanalytics/innerpage")
    Call<SAPredictiveWorksEntity> getSuperAdminWorkAnalytics(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets sub divisions list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the sub divisions list
     */
    @POST("superadmin/localities")
    Call<List<SubdivisionsEntity>> getSubDivisionsList(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets category list from subdivision.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the category list from subdivision
     */
    @POST("superadmin/categorywiseworks")
    Call<List<SAMainCategoryEntity>> getCategoryListFromSubdivision(@Body AdminMobileReqEntity mobileRequestEntity);


    /**
     * Gets sa type wise work.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the sa type wise work
     */
    @POST("superadmin/percentagewise/innerpage")
    Call<JsonElement> getSATypeWiseWork(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets admin ulb finance data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the admin ulb finance data
     */
    @POST("analytics/ulb/finance")
    Call<ULBFinancialDetails> getAdminULBFinanceData(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets admin ward finance data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the admin ward finance data
     */
    @POST("analytics/ward/finance")
    Call<List<WardwiseFinancialDetailsEntity>> getAdminWardFinanceData(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets admin wardwise financial details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the admin wardwise financial details
     */
    @POST("analytics/ward/link")
    Call<ArrayList<WorkFinancialDetails>> getAdminWardwiseFinancialDetails(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets admin work typewise financial details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the admin work typewise financial details
     */
    @POST("analytics/worktype")
    Call<ArrayList<WorkFinancialDetails>> getAdminWorkTypewiseFinancialDetails(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets sa scheme wise work.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the sa scheme wise work
     */
    @POST("superadmin/schemes/inner")
    Call<List<TypewiseWorkDetails>> getSASchemeWiseWork(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Send draft comments call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("measurementbooks/drafts/comments/save")
    Call<Void> sendDraftComments(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets draft comments list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the draft comments list
     */
    @POST("measurementbooks/drafts/comments/view")
    Call<List<DraftCommentsEntity>> getDraftCommentsList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Share record call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("measurementbooks/drafts/share")
    Call<Void> shareRecord(@Body MobileRequestEntity mainEntity);

    /**
     * Shared mb record call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("measurementbooks/drafts/sharedwithme")
    Call<List<MBookRecordingEntity>> sharedMBRecord(@Body MobileRequestEntity mainEntity);

    /**
     * Delete draft call.
     *
     * @param mobileRequestEntity1 the mobile request entity 1
     * @return the call
     */
    @POST("measurementbooks/drafts/delete")
    Call<Void> deleteDraft(@Body MobileRequestEntity mobileRequestEntity1);

    /**
     * Gets eoat view view.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the eoat view view
     */
    @POST("online/eoat/view")
    Call<EoatEntity> getEoatViewView(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets ulb observation list data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the ulb observation list data
     */
    @POST("admin/daterangecounts")
    Call<JsonElement> getUlbObservationListData(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets ulb observation filter data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the ulb observation filter data
     */
    @POST("admin/filterdropdowns")
    Call<JsonElement> getUlbObservationFilterData(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets filtered work list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the filtered work list
     */
    @POST("admin/alllists")
    Call<JsonElement> getFilteredWorkList(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets work stages list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the work stages list
     */
    @POST("admin/workstages/clickevent")
    Call<JsonElement> getWorkStagesList(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets bills list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the bills list
     */
    @POST("online/bills/list")
    Call<List<ULBObservationTrackerEntity>> getBillsList(@Body MobileRequestEntity mobileRequestEntity);


    @POST("online/bills/taxes")
    Call<JsonElement> getCumulativeTaxesData(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/bills/all/taxes")
    Call<JsonElement> getAllBillTaxes(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets bills details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the bills details
     */
    @POST("online/bills/view")
    Call<JsonElement> getBillsDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets bills boq details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the bills boq details
     */
    @POST("online/bills/viewabstract")
    Call<BillsDetailsResponseEntity> getBillsBOQDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets bills qc inspection list.
     *
     * @param mainEntity the main entity
     * @return the bills qc inspection list
     */
    @POST("online/qcinspections/list")
    Call<List<QCInspectionListEntity>> getBillsQCInspectionList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets inception list data.
     *
     * @param mainEntity the main entity
     * @return the inception list data
     */
    @POST("online/workinceptions/list")
    Call<List<WorkInceptionEntity>> getInceptionListData(@Body MobileRequestEntity mainEntity);

    /**
     * Gets version code.
     *
     * @param mainEntity the main entity
     * @return the version code
     */
    @POST("authentication/mobile/version")
    Call<JsonElement> getVersionCode(@Body MobileRequestEntity mainEntity);

    /**
     * Gets loa details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the loa details
     */
    @POST("online/loa/details")
    Call<LOAViewDetailsEntity> getLoaDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Send generate loa call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/loa/generate")
    Call<Void> sendGenerateLoa(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets loa issued list.
     *
     * @param mainEntity the main entity
     * @return the loa issued list
     */
    @POST("online/loa/list")
    Call<List<ProcurementListEntity>> getLoaIssuedList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets issued loa details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the issued loa details
     */
    @POST("online/loa/view")
    Call<LOAViewDetailsEntity> getIssuedLoaDetails(@Body MobileRequestEntity mobileRequestEntity);


    /**
     * Gets procurement tech evaluation.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the procurement tech evaluation
     */
    @POST("procurement/approval/technicalevalutionstatement/view")
    Call<JsonElement> getProcurementTechEvaluation(@Body MobileRequestEntity mobileRequestEntity);


    /**
     * Gets count.
     *
     * @param mainEntity the main entity
     * @return the count
     */
    @POST("online/pending/counts")
    Call<UnreadCountForAllEntity> getCount(@Body MobileRequestEntity mainEntity);

    /**
     * Gets tech eva contractor work list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the tech eva contractor work list
     */
    @POST("aaa")
    Call<List<ProcurementListEntity>> getTechEvaContractorWorkList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets work stages list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the work stages list
     */
    @POST("works/search")
    Call<WorkStagesPaginationEntity> getWorkStagesList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets schemes list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the schemes list
     */
    @POST("works/search/data")
    Call<JsonElement> getSchemesList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets activity lists.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the activity lists
     */
    @POST("works/approval/logs")
    Call<JsonElement> getActivityLists(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets super admin work list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the super admin work list
     */
    @POST("superadmin/categorywiseworkslist")
    Call<JsonElement> getSuperAdminWorkList(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Gets drawing list.
     *
     * @param mainEntity the main entity
     * @return the drawing list
     */
    @POST("online/drawing/list")
    Call<JsonElement> getDrawingList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets drawing details.
     *
     * @param mainEntity the main entity
     * @return the drawing details
     */
    @POST("online/drawing/view")
    Call<JsonElement> getDrawingDetails(@Body MobileRequestEntity mainEntity);

    /**
     * Gets compairing url.
     *
     * @param mainEntity the main entity
     * @return the compairing url
     */
    @POST("online/drawing/version/compare")
    Call<JsonElement> getCompairingUrl(@Body MobileRequestEntity mainEntity);

    /**
     * Gets version list.
     *
     * @param mainEntity the main entity
     * @return the version list
     */
    @POST("online/drawing/version/list")
    Call<JsonElement> getVersionList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets tes list data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the tes list data
     */
    @POST("online/tes/list")
    Call<JsonElement> getTESListData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets designations for procurement.
     *
     * @param mainEntity the main entity
     * @return the designations for procurement
     */
    @POST("works/departmentdesignations")
    Call<DesignationParentEntity> getDesignationsForProcurement(@Body MobileRequestEntity mainEntity);

    /**
     * Gets tes view data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the tes view data
     */
    @POST("procurement/approval/technicalevalutionstatement/view")
    Call<JsonElement> getTESViewData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets contractor analtics data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the contractor analtics data
     */
    @POST("procurement/approval/contractor/works/analytics")
    Call<JsonElement> getContractorAnalticsData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets contractor analytics work list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the contractor analytics work list
     */
    @POST("procurement/approval/contractor/works")
    Call<JsonElement> getContractorAnalyticsWorkList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Send tes approval data call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("procurement/approval/technicalevalutionstatement/update")
    Call<Void> sendTESApprovalData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Send tes recall data call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("procurement/approval/recall/tender")
    Call<Void> sendTESRecallData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets revert employees for tes.
     *
     * @param mainEntity the main entity
     * @return the revert employees for tes
     */
    @POST("procurement/approval/employeesforrevert")
    Call<List<RevertDesignationEntity>> getRevertEmployeesForTES(@Body MobileRequestEntity mainEntity);

    /**
     * Gets financial bid list data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the financial bid list data
     */
    @POST("procurement/approval/financialbid/view")
    Call<JsonElement> getFinancialBidListData(@Body MobileRequestEntity mobileRequestEntity);


    /**
     * Send fb approval data call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("procurement/approval/financialbid/update")
    Call<Void> sendFBApprovalData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets fb suggestion data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the fb suggestion data
     */
    @POST("procurement/approval/suggestions")
    Call<JsonElement> getFBSuggestionData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Send nomination approval data call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("procurement/approval/nomination/update")
    Call<Void> sendNominationApprovalData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Send nomination recall data call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("procurement/approval/nomination/recall/tender")
    Call<Void> sendNominationRecallData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets nomination approval history data.
     *
     * @param url                 the url
     * @param mobileRequestEntity the mobile request entity
     * @return the nomination approval history data
     */
    @POST
    Call<JsonElement> getNominationApprovalHistoryData(@Url String url, @Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets recall history data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the recall history data
     */
    @POST("procurement/approval/recall/history")
    Call<JsonElement> getRecallHistoryData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets fbboq items data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the fbboq items data
     */
    @POST("procurement/approval/boqs/view")
    Call<JsonElement> getFBBOQItemsData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets wards list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the wards list
     */
    @POST("superadmin/wards")
    Call<List<WardEntity>> getWardsList(@Body AdminMobileReqEntity mobileRequestEntity);

    /**
     * Send etl images call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("works/save/etlimages")
    Call<Void> sendEtlImages(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets dpr listt.
     *
     * @param entity the entity
     * @return the dpr listt
     */
    @POST("contractors/dprboqs")
    Call<BOQPaginationEntity> getDPRListt(@Body MobileRequestEntity entity);

    /**
     * Gets delayedwworks.
     *
     * @param entity the entity
     * @return the delayedwworks
     */
    @POST("delayanalysis/gettingMonthsDelayed")
    Call<JsonElement> getDelayedwworks(@Body MobileRequestEntity entity);

    /**
     * Gets div delayed.
     *
     * @param entity the entity
     * @return the div delayed
     */
    @POST("delayanalysis/gettingDivisionsDelayed")
    Call<JsonElement> getDivDelayed(@Body MobileRequestEntity entity);

    /**
     * Gets user dept delayed.
     *
     * @param entity the entity
     * @return the user dept delayed
     */
    @POST("delayanalysis/gettingCountDelayedofUserDepartment")
    Call<JsonElement> getUserDeptDelayed(@Body MobileRequestEntity entity);

    /**
     * Gets top ten delay list.
     *
     * @param entity the entity
     * @return the top ten delay list
     */
    @POST("delayanalysis/gettingTopTenDelayList")
    Call<List<TopTenDelayedWorksEntity>> getTopTenDelayList(@Body MobileRequestEntity entity);

    /**
     * Gets inner page of user departmrnt.
     *
     * @param entity the entity
     * @return the inner page of user departmrnt
     */
    @POST("delayanalysis/gettingListOfDelayedofUserDepartment")
    Call<List<TopTenDelayedWorksEntity>> getInnerPageOfUserDepartmrnt(@Body MobileRequestEntity entity);

    /**
     * Gets inner page of divisiions.
     *
     * @param entity the entity
     * @return the inner page of divisiions
     */
    @POST("delayanalysis/gettingListOfUlbDelayed")
    Call<List<TopTenDelayedWorksEntity>> getInnerPageOfDivisiions(@Body MobileRequestEntity entity);

    /**
     * Gets inner page of delay by months.
     *
     * @param entity the entity
     * @return the inner page of delay by months
     */
    @POST("delayanalysis/gettingListOfMonthsDelayed")
    Call<List<TopTenDelayedWorksEntity>> getInnerPageOfDelayByMonths(@Body MobileRequestEntity entity);

    /**
     * Gets area list.
     *
     * @param entity the entity
     * @return the area list
     */
    @POST("works/areas/list")
    Call<JsonElement> getAreaList(@Body MobileRequestEntity entity);

    /**
     * Gets emp assigned permissions.
     *
     * @param entity the entity
     * @return the emp assigned permissions
     */
    @POST("online/permissions/list")
    Call<JsonElement> getEmpAssignedPermissions(@Body MobileRequestEntity entity);

    /**
     * Refresh auth token call.
     *
     * @param entity the entity
     * @return the call
     */
    @POST("authentication/refreshtoken")
    Call<JsonElement> refreshAuthToken(@Body MobileRequestEntity entity);

    /**
     * Gets delay reason list.
     *
     * @param entity the entity
     * @return the delay reason list
     */
    @POST("online/dprs/delayreasons")
    Call<List<DelayReasonListEntity>> getDelayReasonList(@Body MobileRequestEntity entity);

    /**
     * Send dp rdata call.
     *
     * @param entity the entity
     * @return the call
     */
    @POST("online/dprs/approval")
    Call<Void> sendDPRdata(@Body MobileRequestEntity entity);


    /**
     * Gets dpr approvals list.
     *
     * @param mainEntity the main entity
     * @return the dpr approvals list
     */
    @POST("online/dprs/history")
    Call<List<ToBeCheckedHistoryListEntity>> getDPRApprovalsList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets loa details updated.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the loa details updated
     */
    @POST("online/loa/format")
    Call<JsonElement> getLoaDetailsUpdated(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets designations for approvals.
     *
     * @param mainEntity the main entity
     * @return the designations for approvals
     */
    @POST("works/asntsnapprovals/designations")
    Call<JsonElement> getDesignationsForApprovals(@Body MobileRequestEntity mainEntity);

    /**
     * Save approvals call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("works/approvals/save")
    Call<Void> saveApprovals(@Body MobileRequestEntity mainEntity);

    /**
     * Gets issued loa list.
     *
     * @param mainEntity the main entity
     * @return the issued loa list
     */
    @POST("online/workorders")
    Call<List<ProcurementListEntity>> getIssuedLoaList(@Body MobileRequestEntity mainEntity);

    /**
     * Gets in principle work approval sanc list data.
     *
     * @param mainEntity the main entity
     * @return the in principle work approval sanc list data
     */
    @POST("online/ipwa/list")
    Call<List<IpwaListEntity>> getInPrincipleWorkApprovalSancListData(@Body MobileRequestEntity mainEntity);

    /**
     * Gets ipwa data.
     *
     * @param mainEntity the main entity
     * @return the ipwa data
     */
    @POST("ipwa")
    Call<JsonElement> getIPWAData(@Body MobileRequestEntity mainEntity);

    /**
     * Gets ipw aview.
     *
     * @param mainEntity the main entity
     * @return the ipw aview
     */
    @POST("ipwa/view")
    Call<JsonElement> getIPWAview(@Body MobileRequestEntity mainEntity);

    /**
     * Gets asn or go aview.
     *
     * @param mainEntity the main entity
     * @return the asn or go aview
     */
    @POST("asnorgo/view")
    Call<JsonElement> getAsnOrGoAview(@Body MobileRequestEntity mainEntity);

    /**
     * Asnor go view call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("asnorgo/view")
    Call<JsonElement> AsnorGoView(@Body MobileRequestEntity mainEntity);

    /**
     * Gets iwa list data.
     *
     * @param mainEntity the main entity
     * @return the iwa list data
     */
    @POST("asnorgo")
    Call<List<AdminSanctionListEntity>> getIWAListData(@Body MobileRequestEntity mainEntity);

    @POST("asnorgo/masterudasnlist")
    Call<List<AsnView>> getUtilizationData(@Body MobileRequestEntity mainEntity);

    /**
     * Update asnor go call.
     *
     * @param mainEntity the main entity
     * @return the call
     */
    @POST("asnorgo/update")
    Call<Void> updateAsnorGo(@Body MobileRequestEntity mainEntity);

    /**
     * Delayreasonsave call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/dprs/delayreasonsave")
    Call<Void> delayreasonsave(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets preliminary view.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the preliminary view
     */
//Preliminary Estimation API's start
    @POST("preliminary/view")
    Call<PreliminaryDeatilsEntity> getPreliminaryView(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Update preliminary details call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("preliminary/update")
    Call<Void> updatePreliminaryDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets prefaceview.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the prefaceview
     */
    @POST("preliminary/preface/view")
    Call<PrefaceDetails> getPrefaceview(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Update prefacedetails call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("preliminary/preface/save")
    Call<Void> updatePrefacedetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets preliminary modeofallotment list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the preliminary modeofallotment list
     */
    @POST("preliminary/modeofallotment/list")
    Call<List<ModeOfAllotmentEntity>> getPreliminaryModeofallotmentList(@Body MobileRequestEntity mobileRequestEntity);
    //Preliminary Estimation API's end

    /**
     * Gets utilization reports details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the utilization reports details
     */
    @POST("utilizationreport/utilizationreportdetails")
    Call<JsonElement> getUtilizationReportsDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets utilization works details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the utilization works details
     */
    @POST("utilizationreport/adminsanctionworkslist")
    Call<JsonElement> getUtilizationWorksDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets utilization bills details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the utilization bills details
     */
    @POST("utilizationreport/bills/adminsanctionworks")
    Call<JsonElement> getUtilizationBillsDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets finance details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the finance details
     */
    @POST("superadmin/financedetails")
    Call<List<WardwiseFinancialDetailsEntity>> getFinanceDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets work status list data.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the work status list data
     */
    @POST("admin/workstatus/clickevent")
    Call<JsonElement> getWorkStatusListData(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets spill over reports division wise.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the spill over reports division wise
     */
    @POST("admin/spillover/division")
    Call<JsonElement> getSpillOverReportsDivisionWise(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets spill over reports userdepartment wise.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the spill over reports userdepartment wise
     */
    @POST("admin/spillover/userdepartment")
    Call<JsonElement> getSpillOverReportsUserdepartmentWise(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets user department list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the user department list
     */
    @POST("web/analytics/dashboards/userdept")
    Call<JsonElement> getUserDepartmentList(@Body MobileRequestEntity mobileRequestEntity);


    /**
     * Gets user department works list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the user department works list
     */
    @POST("web/analytics/dashboards/userdepts/inner")
    Call<JsonElement> getUserDepartmentWorksList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets count of stages.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the count of stages
     */
    @POST("web/analytics/dashboards/profile/count")
    Call<JsonElement> getCountOfStages(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets works list by stages.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the works list by stages
     */
    @POST("web/analytics/dashboards/clickevent")
    Call<JsonElement> getWorksListByStages(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Update profile image call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/profileimage")
    Call<JsonElement> updateProfileImage(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets revised asn list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the revised asn list
     */
    @POST("asnorgo/history")
    Call<List<RevisedASNListEntity>> getRevisedASNList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Update inception draft call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/workinceptions/update/draft")
    Call<Void> updateInceptionDraft(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets inception images.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the inception images
     */

    @POST("online/workinceptions/update/images")
    Call<Void> updateInceptionImages(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/workinceptions/images")
    Call<JsonElement> getInceptionImages(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets total etl migration works.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the total etl migration works
     */
    @POST("admin/migratedworkscount")
    Call<JsonElement> getTotalETLMigrationWorks(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets total etl migration works stages.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the total etl migration works stages
     */
    @POST("admin/migratedworksstagewisecount")
    Call<JsonElement> getTotalETLMigrationWorksStages(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets total etl migration works details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the total etl migration works details
     */
    @POST("admin/migratedworks")
    Call<JsonElement> getTotalETLMigrationWorksDetails(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets etld ata.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the etld ata
     */
    @POST("admin/etldatacount")
    Call<JsonElement> getETLDAta(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets loa template list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the loa template list
     */
    @POST("online/loa/loatemplatelist")
    Call<JsonElement> getLOATemplateList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets type of item.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the type of item
     */
    @POST("asn/typeOfItem")
    Call<JsonElement> getTypeOfItem(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets functionaries.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the functionaries
     */
    @POST("admin/functionaries")
    Call<JsonElement> getFunctionaries(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets work order list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the work order list
     */
    @POST("online/workorder/list")
    Call<JsonElement> getWorkOrderList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets loa approval list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the loa approval list
     */
    @POST("online/loa/approval/list")
    Call<List<ProcurementListEntity>> getLOAApprovalList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets work order template list.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the work order template list
     */
    @POST("online/workorder/templatelist")
    Call<JsonElement> getWorkOrderTemplateList(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets work order view.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the work order view
     */
    @POST("online/workorder/view")
    Call<JsonElement> getWorkOrderView(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Create work order call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/workorder")
    Call<Void> createWorkOrder(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets work order format.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the work order format
     */
    @POST("online/workorder/format")
    Call<JsonElement> getWorkOrderFormat(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Update work order format call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/workorder/update")
    Call<Void> updateWorkOrderFormat(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/loa/update")
    Call<Void> updateLOA(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Gets financial details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the financial details
     */
    @POST("online/workorder/commonheader")
    Call<JsonElement> getCommonHeaders(@Body MobileRequestEntity mobileRequestEntity);

    @POST("works/requisition/view")
    Call<JsonElement> getRequisitionDetailsForAsn2(@Body MobileRequestEntity mainEntity);

    @POST("works/requisition/view")
    Call<RequisitionEntity> getRequisitionDetailsForAsn(@Body MobileRequestEntity mainEntity);

    @POST("online/requisitions/list")
    Call<List<RequisitionEntity>> getRequisitionListData(@Body MobileRequestEntity mainEntity);


    /**
     * Gets financial details.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the financial details
     */
    @POST("asnorgo/getfinancialdetails")
    Call<JsonElement> getFinancialDetails(@Body MobileRequestEntity mobileRequestEntity);

    @POST("asnorgo/savefinancialdata")
    Call<Void> savefinancialdata(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/document/check")
    Call<JsonElement> checkFolder(@Body MobileRequestEntity mobileRequestEntity);

    /**
     * Update fcm token call.
     *
     * @param mobileRequestEntity the mobile request entity
     * @return the call
     */
    @POST("online/updateregid")
    Call<Void> updateFCMToken(@Body MobileRequestEntity mobileRequestEntity);

    @POST("procurement/approval/details")
    Call<JsonElement> getIWAAndTSNDetails(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/detailedestimations/getdetails")
    Call<JsonElement> getUploadedDEDetails(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/dropdownsforemployeefilter")
    Call<JsonElement> getDropdownsForEmployeeFilter(@Body MobileRequestEntity mobileRequestEntity);

    @POST("works/filter/data")
    Call<JsonElement> getFilterData(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/eoat/savereason")
    Call<Void> saveReason(@Body MobileRequestEntity mobileRequestEntity);


    @POST("works/action/count")
    Call<JsonElement> getAnaliticsByModule(@Body MobileRequestEntity mobileRequestEntity);

    @POST("contractors/view")
    Call<JsonElement> getContractorView(@Body MobileRequestEntity mobileRequestEntity);

    @POST("works/csorYear")
    Call<JsonElement> getCsors(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/notifications/messages")
    Call<JsonElement> getAlertsAndMessages(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/notifications/savemessages")
    Call<Void> saveAlertsAndMessages(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/notifications/messages/functionaries")
    Call<JsonElement> getFunctionariesForAlerts(@Body MobileRequestEntity mobileRequestEntity);

    @POST("online/notifications/getfunctionaries")
    Call<JsonElement> getSelectedFunctionariesForAlerts(@Body MobileRequestEntity mobileRequestEntity);

    @POST("web/analytics/phyvsfin/sdList")
    Call<JsonElement> getSDModuleListData(@Body MobileRequestEntity mobileRequestEntity);

    @POST("analytics/employee/pendingcounts")
    Call<JsonElement> getPendingCount(@Body MobileRequestEntity mobileRequestEntity);

    @POST("analytics/employee/pendingcounts/list")
    Call<JsonElement> getPendingCountDetails(@Body MobileRequestEntity mobileRequestEntity);

}