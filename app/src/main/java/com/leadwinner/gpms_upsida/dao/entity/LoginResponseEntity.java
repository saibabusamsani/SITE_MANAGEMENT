package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * Created by office999 on 1/06/2016.
 */
public class LoginResponseEntity implements Serializable {

// TODO: 7/11/2017 Remove  ulbGradeId, specialType and instead use it from ulbList
// employeeId is primary key

    private String name;

    private String contractorCode;

    private String employeeName;

    private String baseEmployeeId;  //   //remove

    private String department;

    private String designation;

    private String email;

    private String mobileNumber;

    private String address;

    private String panNumber;

    public String getDetailedEstimationLabel() {
        return detailedEstimationLabel;
    }

    public void setDetailedEstimationLabel(String detailedEstimationLabel) {
        this.detailedEstimationLabel = detailedEstimationLabel;
    }

    private String detailedEstimationLabel;

    public boolean isRequisitionModuleEnabled() {
        return isRequisitionModuleEnabled;
    }

    public void setRequisitionModuleEnabled(boolean requisitionModuleEnabled) {
        isRequisitionModuleEnabled = requisitionModuleEnabled;
    }

    private boolean isRequisitionModuleEnabled;

    private String aadharNumber;
    private String photoPath;
    private List<String> approvalFlows;
    private String token;
    private String password;
    private String newBoqLabel;
    private String newBoqAbbrevation;
    private String winCodeLabel;
    private String departmentLabel;
    private String worksLabel;
    private String fieldReportAbbrevation;
    private String dprAbbrevation;
    private String estimationLabel;
    private String inPrincipalWorkApprovalLabel;
    private String milestonesLabel;
    private String milestoneAbbrevationLabel;
    private String clientLabel;
    private String udAsnLabel;
    private String winCodeAbbrevation;
    private List<PermissionEntityNew> permissions;
    private List<String> modules;
    private List<String> modules2;
    private int status;
    private boolean hasWritePermission;
    private List<ULBEntity> ulbList;
    private List<SetupAreasEntity> areaHierarchy;
    private Map<String, Integer> totalWorks;
    private String employeeId;
    private boolean hasAgreedTerms;
    private String code;
    private List<String> employeeDesignationIds;
    private boolean superAdmin;
    private boolean admin;
    private int designationId;
    private String ulbCode;
    private int ulbGradeId;
    private String employeeDesignationId;
    private String districtLabel;

    public String getInPrincipalWorkApprovalAbbrevation() {
        return inPrincipalWorkApprovalAbbrevation;
    }

    public void setInPrincipalWorkApprovalAbbrevation(String inPrincipalWorkApprovalAbbrevation) {
        this.inPrincipalWorkApprovalAbbrevation = inPrincipalWorkApprovalAbbrevation;
    }

    private String inPrincipalWorkApprovalAbbrevation;
    private String ulbLabel;
    private String wardLabel;
    private String localityLabel;
    private String workNameLabel;
    private String classRoomCode;
    private String adminSanctionLabel;
    private String technicalSanctionLabel;
    private String adminSanctionAbbrevation;
    private String technicalSanctionAbbrevation;
    private String dprLabel;
    private String eoatLabel;
    private String eoatAbbrevationLabel;
    private String preliminaryEstimateLabel;
    private double mbRecordingExcessPercentage;
    private String partBillLabel;
    private String boundaryLatLng;
    private  String supplementaryLabel;


    public String getInceptionLabel() {
        return inceptionLabel;
    }

    public void setInceptionLabel(String inceptionLabel) {
        this.inceptionLabel = inceptionLabel;
    }

    private  String inceptionLabel;

    public String getSupplementaryLabel() {
        return supplementaryLabel;
    }

    public void setSupplementaryLabel(String supplementaryLabel) {
        this.supplementaryLabel = supplementaryLabel;
    }

    public int getAlertDays() {
        return alertDays;
    }

    public void setAlertDays(int alertDays) {
        this.alertDays = alertDays;
    }

    private int alertDays;
    public List<String> getApprovalFlows() {
        return approvalFlows;
    }

    public void setApprovalFlows(List<String> approvalFlows) {
        this.approvalFlows = approvalFlows;
    }

    public String getToken() {
        return token;

    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDprAbbrevation() {
        return dprAbbrevation;
    }

    public void setDprAbbrevation(String dprAbbrevation) {
        this.dprAbbrevation = dprAbbrevation;
    }

    public String getFieldReportAbbrevation() {
        return fieldReportAbbrevation;
    }

    public void setFieldReportAbbrevation(String fieldReportAbbrevation) {
        this.fieldReportAbbrevation = fieldReportAbbrevation;
    }

    public String getWorksLabel() {
        return worksLabel;
    }

    public void setWorksLabel(String workLabel) {
        this.worksLabel = workLabel;
    }

    public String getDepartmentLabel() {
        return departmentLabel;
    }

    public void setDepartmentLabel(String departmentLabel) {
        this.departmentLabel = departmentLabel;
    }

    public String getEstimationLabel() {
        return estimationLabel;
    }

    public void setEstimationLabel(String estimationLabel) {
        this.estimationLabel = estimationLabel;
    }

    public String getInPrincipalWorkApprovalLabel() {
        return inPrincipalWorkApprovalLabel;
    }

    public void setInPrincipalWorkApprovalLabel(String inPrincipalWorkApprovalLabel) {
        this.inPrincipalWorkApprovalLabel = inPrincipalWorkApprovalLabel;
    }

    public String getMilestonesLabel() {
        return milestonesLabel;
    }

    public void setMilestonesLabel(String milestonesLabel) {
        this.milestonesLabel = milestonesLabel;
    }

    public String getMilestoneAbbrevationLabel() {
        return milestoneAbbrevationLabel;
    }

    public void setMilestoneAbbrevationLabel(String milestoneAbbrevationLabel) {
        this.milestoneAbbrevationLabel = milestoneAbbrevationLabel;
    }

    public String getClientLabel() {
        return clientLabel;
    }

    public void setClientLabel(String clientLabel) {
        this.clientLabel = clientLabel;
    }

    public String getUdAsnLabel() {
        return udAsnLabel;
    }

    public void setUdAsnLabel(String udAsnLabel) {
        this.udAsnLabel = udAsnLabel;
    }

    public String getNewBoqLabel() {
        return newBoqLabel;
    }

    public void setNewBoqLabel(String newBoqLabel) {
        this.newBoqLabel = newBoqLabel;
    }

    public String getNewBoqAbbrevation() {
        return newBoqAbbrevation;
    }

    public void setNewBoqAbbrevation(String newBoqAbbrevation) {
        this.newBoqAbbrevation = newBoqAbbrevation;
    }

    public String getWinCodeLabel() {
        return winCodeLabel;
    }

    public void setWinCodeLabel(String winCodeLabel) {
        this.winCodeLabel = winCodeLabel;
    }

    public String getWinCodeAbbrevation() {
        return winCodeAbbrevation;
    }

    public void setWinCodeAbbrevation(String winCodeAbbrevation) {
        this.winCodeAbbrevation = winCodeAbbrevation;
    }

    public List<String> getModules() {
        return modules;
    }

    public void setModules(List<String> modules) {
        this.modules = modules;
    }

    public List<String> getModules2() {
        return modules2;
    }

    public void setModules2(List<String> modules2) {
        this.modules2 = modules2;
    }

    public List<SetupAreasEntity> getAreaHierarchy() {
        return areaHierarchy;
    }

    public void setAreaHierarchy(List<SetupAreasEntity> areaHierarchy) {
        this.areaHierarchy = areaHierarchy;
    }

    public String getPreliminaryEstimateLabel() {
        return preliminaryEstimateLabel;
    }

    public void setPreliminaryEstimateLabel(String preliminaryEstimateLabel) {
        this.preliminaryEstimateLabel = preliminaryEstimateLabel;
    }

    public double getMbRecordingExcessPercentage() {
        return mbRecordingExcessPercentage;
    }

    public void setMbRecordingExcessPercentage(double mbRecordingExcessPercentage) {
        this.mbRecordingExcessPercentage = mbRecordingExcessPercentage;
    }

    public String getPartBillLabel() {
        return partBillLabel;
    }

    public void setPartBillLabel(String partBillLabel) {
        this.partBillLabel = partBillLabel;
    }

    public String getEoatLabel() {
        return eoatLabel;
    }

    public void setEoatLabel(String eoatLabel) {
        this.eoatLabel = eoatLabel;
    }

    public String getEoatAbbrevationLabel() {
        return eoatAbbrevationLabel;
    }

    public void setEoatAbbrevationLabel(String eoatAbbrevationLabel) {
        this.eoatAbbrevationLabel = eoatAbbrevationLabel;
    }

    public String getDprLabel() {
        return dprLabel;
    }

    public void setDprLabel(String fieldReportLabel) {
        this.dprLabel = fieldReportLabel;
    }

    public String getAdminSanctionAbbrevation() {
        return adminSanctionAbbrevation;
    }

    public void setAdminSanctionAbbrevation(String adminSanctionAbbrevation) {
        this.adminSanctionAbbrevation = adminSanctionAbbrevation;
    }

    public String getTechnicalSanctionAbbrevation() {
        return technicalSanctionAbbrevation;
    }

    public void setTechnicalSanctionAbbrevation(String technicalSanctionAbbrevation) {
        this.technicalSanctionAbbrevation = technicalSanctionAbbrevation;
    }

    public String getTechnicalSanctionLabel() {
        return technicalSanctionLabel;
    }

    public void setTechnicalSanctionLabel(String technicalSanctionLabel) {
        this.technicalSanctionLabel = technicalSanctionLabel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContractorCode() {
        return contractorCode;
    }

    public void setContractorCode(String contractorCode) {
        this.contractorCode = contractorCode;
    }

    public String getAdminSanctionLabel() {
        return adminSanctionLabel;
    }

    public void setAdminSanctionLabel(String adminSanctionLabel) {
        this.adminSanctionLabel = adminSanctionLabel;
    }

    public boolean isHasAgreedTerms() {
        return hasAgreedTerms;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public boolean isSuperAdmin() {
        return superAdmin;
    }

    public void setSuperAdmin(boolean superAdmin) {
        this.superAdmin = superAdmin;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public boolean isHasWritePermission() {
        return hasWritePermission;
    }

    public int getUlbGradeId() {
        return ulbGradeId;
    }

    public void setUlbGradeId(int ulbGradeId) {
        this.ulbGradeId = ulbGradeId;
    }

    public List<ULBEntity> getUlbList() {
        return ulbList;
    }

    public List<String> getEmployeeDesignationIds() {
        return employeeDesignationIds;
    }

    public String getBaseEmployeeId() {
        return baseEmployeeId;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public List<PermissionEntityNew> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<PermissionEntityNew> permissions) {
        this.permissions = permissions;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getDesignationId() {
        return designationId;
    }

    public void setDesignationId(int designationId) {
        this.designationId = designationId;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public String getEmployeeDesignationId() {
        return employeeDesignationId;
    }

    public void setEmployeeDesignationId(String employeeDesignationId) {
        this.employeeDesignationId = employeeDesignationId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Map<String, Integer> getTotalWorks() {
        return totalWorks;
    }

    public String getWardLabel() {
        return wardLabel;
    }

    public String getLocalityLabel() {
        return localityLabel;
    }

    public String getClassRoomCode() {
        return classRoomCode;
    }

    public void setClassRoomCode(String classRoomCode) {
        this.classRoomCode = classRoomCode;
    }

    public String getUlbLabel() {
        return ulbLabel;
    }

    public String getWorkNameLabel() {
        return workNameLabel;
    }

    public String getBoundaryLatLng() {
        return boundaryLatLng;
    }

    public void setBoundaryLatLng(String boundaryLatLng) {
        this.boundaryLatLng = boundaryLatLng;
    }

    @Override

    public String toString() {
        return "LoginResponseEntity{" +
                "employeeName='" + employeeName + '\'' +
                ", baseEmployeeId='" + baseEmployeeId + '\'' +
                ", department='" + department + '\'' +
                ", designation='" + designation + '\'' +
                ", email='" + email + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", address='" + address + '\'' +
                ", panNumber='" + panNumber + '\'' +
                ", aadharNumber='" + aadharNumber + '\'' +
                ", photoPath='" + photoPath + '\'' +
                ", permissions=" + permissions +
                ", status=" + status +
                ", hasWritePermission=" + hasWritePermission +
                ", ulbList=" + ulbList +
                ", totalWorks=" + totalWorks +
                ", employeeId='" + employeeId + '\'' +
                ", hasAgreedTerms=" + hasAgreedTerms +
                ", code='" + code + '\'' +
                ", employeeDesignationIds=" + employeeDesignationIds +
                ", superAdmin=" + superAdmin +
                ", admin=" + admin +
                ", designationId=" + designationId +
                ", ulbCode='" + ulbCode + '\'' +
                ", ulbGradeId=" + ulbGradeId +
                ", employeeDesignationId='" + employeeDesignationId + '\'' +
                ", districtLabel='" + districtLabel + '\'' +
                ", ulbLabel='" + ulbLabel + '\'' +
                ", wardLabel='" + wardLabel + '\'' +
                ", localityLabel='" + localityLabel + '\'' +
                ", classRoomCode='" + classRoomCode + '\'' +
                '}';
    }
}
