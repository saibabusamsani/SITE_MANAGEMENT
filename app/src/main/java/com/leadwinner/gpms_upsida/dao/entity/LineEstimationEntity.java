package com.leadwinner.gpms_upsida.dao.entity;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * Created by office999 on 8/06/2016.
 */
public class LineEstimationEntity {
    private String id;

    private String lineEstimateNumber;

    private String subject;

    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    private String description;

    private String department;

    private String ward;

    private String location;

    private String locality;

    private String ulb;

    private String natureOfWork;

    private String mainCategory;

    private List<String> typeOfWorks;

    private String workSubType;

    private String modeOfAllotment;

    private double estimatedAmount;

    public long getEstimationCreatedAt() {
        return estimationCreatedAt;
    }

    public void setEstimationCreatedAt(long estimationCreatedAt) {
        this.estimationCreatedAt = estimationCreatedAt;
    }

    private long estimationCreatedAt;

    private double sanctionedAmount;

    private String fundType;

    private String schemeCode;
    private String functionCode;
    private String budgetCode;
    private String subSchemeCode;

    public String getSchemeCode() {
        return schemeCode;
    }

    public void setSchemeCode(String schemeCode) {
        this.schemeCode = schemeCode;
    }

    public String getFunctionCode() {
        return functionCode;
    }

    public void setFunctionCode(String functionCode) {
        this.functionCode = functionCode;
    }

    public String getBudgetCode() {
        return budgetCode;
    }

    public void setBudgetCode(String budgetCode) {
        this.budgetCode = budgetCode;
    }

    public String getSubSchemeCode() {
        return subSchemeCode;
    }

    public void setSubSchemeCode(String subSchemeCode) {
        this.subSchemeCode = subSchemeCode;
    }

    public String getFundCode() {
        return fundCode;
    }

    public void setFundCode(String fundCode) {
        this.fundCode = fundCode;
    }

    private String fundCode;

    private String budgetHeadName;

    private String functionName;

    private String scheme;

    private String subScheme;

    private String technicalSanctionNumber;

    private long technicalSanctionDate;

    private String technicalSanctionBy;

    private String adminSanctionNumber;

    private long adminSanctionDate;

    private String adminSanctionBy;

    private boolean isDetailedEstimateGenerated;

    private String recommendedBy;

    private String districtId;

    private String mandalId;

    private String villageId;

    private String districtName;
    private String mandalName;
    private String villageName;

    //added by Parvez
    private String clientName;
    private String udAsnNumber;
    private long udAsnDate;
    private String udAsnDescription;
    private String yearOfSanction;
    private int totalNoOfWorks;
    private String udAsnFile;
    private double udAsnAmount;
    private String clientLabel;
    private String udAsnLabel;
    private String workGroupName;
    private boolean isEstimationApproved;
    private boolean isAdminSanctionedWork;
    private String capitalCityRegion;
    private String capitalCityRegionId;
    private int workLocationType;
    private LinkedHashMap<String, String> areas;
    private boolean skipAgreement;
    private String parentWinCode;
    private String parentWorkName;
    private String dwgFile;
    private String estimationFile;
    private String nextApproverEmployeeId;
    private List<FunctionariesEntity> functionaries;

    public boolean isEstimationApproved() {
        return isEstimationApproved;
    }

    public void setEstimationApproved(boolean estimationApproved) {
        isEstimationApproved = estimationApproved;
    }

    public String getWorkGroupName() {
        return workGroupName;
    }

    public void setWorkGroupName(String workGroupName) {
        this.workGroupName = workGroupName;
    }

    public boolean isAdminSanctionedWork() {
        return isAdminSanctionedWork;
    }

    public void setAdminSanctionedWork(boolean adminSanctionedWork) {
        isAdminSanctionedWork = adminSanctionedWork;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getUdAsnNumber() {
        return udAsnNumber;
    }

    public void setUdAsnNumber(String udAsnNumber) {
        this.udAsnNumber = udAsnNumber;
    }

    public long getUdAsnDate() {
        return udAsnDate;
    }

    public void setUdAsnDate(long udAsnDate) {
        this.udAsnDate = udAsnDate;
    }

    public String getUdAsnDescription() {
        return udAsnDescription;
    }

    public void setUdAsnDescription(String udAsnDescription) {
        this.udAsnDescription = udAsnDescription;
    }

    public String getYearOfSanction() {
        return yearOfSanction;
    }

    public void setYearOfSanction(String yearOfSanction) {
        this.yearOfSanction = yearOfSanction;
    }
//end

    public int getTotalNoOfWorks() {
        return totalNoOfWorks;
    }

    public void setTotalNoOfWorks(int totalNoOfWorks) {
        this.totalNoOfWorks = totalNoOfWorks;
    }

    public String getUdAsnFile() {
        return udAsnFile;
    }

    public void setUdAsnFile(String udAsnFile) {
        this.udAsnFile = udAsnFile;
    }

    public double getUdAsnAmount() {
        return udAsnAmount;
    }

    public void setUdAsnAmount(double udAsnAmount) {
        this.udAsnAmount = udAsnAmount;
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

    public LinkedHashMap<String, String> getAreas() {
        return areas;
    }

    public void setAreas(LinkedHashMap areas) {
        this.areas = areas;
    }

    public boolean isSkipAgreement() {
        return skipAgreement;
    }

    public void setSkipAgreement(boolean skipAgreement) {
        this.skipAgreement = skipAgreement;
    }

    public String getParentWinCode() {
        return parentWinCode;
    }

    public void setParentWinCode(String parentWinCode) {
        this.parentWinCode = parentWinCode;
    }

    public String getParentWorkName() {
        return parentWorkName;
    }

    public void setParentWorkName(String parentWorkName) {
        this.parentWorkName = parentWorkName;
    }

    public String getEstimationFile() {
        return estimationFile;
    }

    public void setEstimationFile(String estimationFile) {
        this.estimationFile = estimationFile;
    }

    public String getLineEstimateNumber() {
        return lineEstimateNumber;
    }

    public String getSubject() {
        return subject;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getDescription() {
        return description;
    }

    public String getDepartment() {
        return department;
    }

    public String getWard() {
        return ward;
    }

    public String getLocality() {
        return locality;
    }

    public String getLocation() {
        return location;
    }

    public String getUlb() {
        return ulb;
    }

    public String getNatureOfWork() {
        return natureOfWork;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public List<String> getWorkType() {
        return typeOfWorks;
    }

    public String getWorkSubType() {
        return workSubType;
    }

    public String getFundType() {
        return fundType;
    }

    public String getBudgetHeadName() {
        return budgetHeadName;
    }

    public String getFunctionName() {
        return functionName;
    }

    public String getScheme() {
        return scheme;
    }

    public String getSubScheme() {
        return subScheme;
    }

    public boolean isDetailedEstimateGenerated() {
        return isDetailedEstimateGenerated;
    }

    public List<FunctionariesEntity> getFunctionaries() {
        return functionaries;
    }

    public String getRecommendedBy() {
        return recommendedBy;
    }

    public String getDwgFile() {
        return dwgFile;
    }

    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    @Override
    public String toString() {
        return "LineEstimationEntity{" +
                "id='" + id + '\'' +
                ", lineEstimateNumber='" + lineEstimateNumber + '\'' +
                ", subject='" + subject + '\'' +
                ", winCode='" + winCode + '\'' +
                ", description='" + description + '\'' +
                ", department='" + department + '\'' +
                ", ward='" + ward + '\'' +
                ", location='" + location + '\'' +
                ", locality='" + locality + '\'' +
                ", ulb='" + ulb + '\'' +
                ", natureOfWork='" + natureOfWork + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", typeOfWork='" + typeOfWorks + '\'' +
                ", workSubType='" + workSubType + '\'' +
                ", modeOfAllotment='" + modeOfAllotment + '\'' +
                ", estimatedAmount=" + estimatedAmount +
                ", sanctionedAmount=" + sanctionedAmount +
                ", fundType='" + fundType + '\'' +
                ", budgetHeadName='" + budgetHeadName + '\'' +
                ", functionName='" + functionName + '\'' +
                ", scheme='" + scheme + '\'' +
                ", subScheme='" + subScheme + '\'' +
                ", technicalSanctionNumber='" + technicalSanctionNumber + '\'' +
                ", technicalSanctionDate=" + technicalSanctionDate +
                ", technicalSanctionBy='" + technicalSanctionBy + '\'' +
                ", adminSanctionNumber='" + adminSanctionNumber + '\'' +
                ", adminSanctionDate=" + adminSanctionDate +
                ", adminSanctionBy='" + adminSanctionBy + '\'' +
                ", isDetailedEstimateGenerated=" + isDetailedEstimateGenerated +
                ", recommendedBy='" + recommendedBy + '\'' +
                ", districtId='" + districtId + '\'' +
                ", mandalId='" + mandalId + '\'' +
                ", villageId='" + villageId + '\'' +
                ", districtName='" + districtName + '\'' +
                ", mandalName='" + mandalName + '\'' +
                ", villageName='" + villageName + '\'' +
                ", capitalCityRegion='" + capitalCityRegion + '\'' +
                ", capitalCityRegionId='" + capitalCityRegionId + '\'' +
                ", workLocationType=" + workLocationType +
                ", functionaries=" + functionaries +
                '}';
    }
}
