package com.leadwinner.gpms_upsida.dao.entity;

import com.google.gson.JsonObject;

import java.util.List;

public class RequisitionEntity {

    private long requisitionDate;

    private String memoNumber;

    private String clientName;

    private String ward;

    private String wardName;
    private String mainCategory;
    private String scheme;
    private List<String> typeOfWorks;
    private String schemeCode;
    private String winCode;
    private String inceptionCreatedAt;
    private String workName;
    private String department;
    private String recommendedBy;
    private String natureOfWork;
    private Integer IS_INCEPTION_CREATED;

    public void setFunctionaries(List<String> functionaries) {
        this.functionaries = functionaries;
    }

    private List<String> functionaries;
    private String type;
    private boolean isFromInception;
    private String ulbCode;
    private String ulbName;
    private String fileNumber;
    private JsonObject areas;
    private String requisitionDescription;
    private String typeOfWork;

    public String getWardName() {
        return wardName;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public List<String> getTypeOfWorks() {
        return typeOfWorks;
    }

    public void setTypeOfWorks(List<String> typeOfWorks) {
        this.typeOfWorks = typeOfWorks;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getSchemeCode() {
        return schemeCode;
    }

    public void setSchemeCode(String schemeCode) {
        this.schemeCode = schemeCode;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRecommendedBy() {
        return recommendedBy;
    }

    public void setRecommendedBy(String recommendedBy) {
        this.recommendedBy = recommendedBy;
    }

    public String getNatureOfWork() {
        return natureOfWork;
    }

    public void setNatureOfWork(String natureOfWork) {
        this.natureOfWork = natureOfWork;
    }

    public Integer getIsInception_created() {
        return IS_INCEPTION_CREATED;
    }

    public void setis_inception_created(Integer IS_INCEPTION_CREATED) {
        this.IS_INCEPTION_CREATED = IS_INCEPTION_CREATED;
    }

    public List<String> getFunctionaries() {
        return functionaries;
    }

    public String getRequisitionDescription() {
        return requisitionDescription;
    }

    public void setRequisitionDescription(String requisitionDescription) {
        this.requisitionDescription = requisitionDescription;
    }

    public JsonObject getAreas() {
        return areas;
    }

    public void setAreas(JsonObject areas) {
        this.areas = areas;
    }

    public String getTypeOfWork() {
        return typeOfWork;
    }

    public void setTypeOfWork(String typeOfWork) {
        this.typeOfWork = typeOfWork;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    public long getRequisitionDate() {
        return requisitionDate;
    }

    public void setRequisitionDate(long requisitionDate) {
        this.requisitionDate = requisitionDate;
    }

    public String getMemoNumber() {
        return memoNumber;
    }

    public void setMemoNumber(String memoNumber) {
        this.memoNumber = memoNumber;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getInceptionCreatedAt() {
        return inceptionCreatedAt;
    }

    public void setInceptionCreatedAt(String inceptionCreatedAt) {
        this.inceptionCreatedAt = inceptionCreatedAt;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isFromInception() {
        return isFromInception;
    }

    public void setFromInception(boolean fromInception) {
        isFromInception = fromInception;
    }
}
