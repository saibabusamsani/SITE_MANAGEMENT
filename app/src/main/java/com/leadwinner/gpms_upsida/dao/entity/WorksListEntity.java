package com.leadwinner.gpms_upsida.dao.entity;

import android.util.Log;

import java.util.List;

/**
 * Created by office999 on 8/06/2016.
 */
public class WorksListEntity {
    private String id;      //work order id

    private long createdAt;

    private String workName;

    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    public String getArchiveConstants() {
        return archiveConstants;
    }

    public void setArchiveConstants(String archiveConstants) {
        this.archiveConstants = archiveConstants;
    }

    private String archiveConstants;

    //TODO remove statusId
    private int statusId;

    //Todo renamed statusName to status
    private String status;
    ;

    private String workTypeId;

    private String mainCategory;
    private String modeOfAllotment;

    private List<String> typeOfWorks;

    private double latitude;

    private double longitude;

    private boolean addedToWatchlist;

    private float workProgressPercentage;

    private String ward;

    public String getBillType() {
        return billType;
    }

    public void setBillType(String billType) {
        this.billType = billType;
    }

    private String billType;
    private String wardCode;

    public void setContractorName(String contractorName) {
        this.contractorName = contractorName;
    }

    public String getAgreementNumber() {
        return agreementNumber;
    }

    public void setAgreementNumber(String agreementNumber) {
        this.agreementNumber = agreementNumber;
    }

    private String agreementNumber;

    private String contractorName;      //For doing MBook before WO

    private String mainCategoryId;

    private String locality;
    private String areas;
    private List<InceptionLocationEntity> locations;
    private String gpsLocation;
    private boolean isRetenderedWork;
    private boolean isMigratedFromTransitional;

    public String getWorkOrderNumber() {
        return workOrderNumber;
    }

    public void setWorkOrderNumber(String workOrderNumber) {
        this.workOrderNumber = workOrderNumber;
    }

    private String workOrderNumber;
    ;
    private boolean isLatestRetenderedWork; // isActive = false then restrict all mbrecording

    public long getStartDate() {
        return startDate;
    }

    public void setStartDate(long startDate) {
        this.startDate = startDate;
    }

    public long getEndDate() {
        return endDate;
    }

    public void setEndDate(long endDate) {
        this.endDate = endDate;
    }

    private long startDate;
    private long endDate;
    public String getAreas() {
        return areas;
    }

    public void setAreas(String areas) {
        this.areas = areas;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public boolean isMigratedFromTransitional() {
        return isMigratedFromTransitional;
    }

    public void setMigratedFromTransitional(boolean migratedFromTransitional) {
        isMigratedFromTransitional = migratedFromTransitional;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSubject() {
        return workName;
    }

    public void setSubject(String subject) {
        this.workName = subject;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        Log.d("WorksListEntity", "Setting winCode: " + winCode);
        this.winCode = winCode;
    }

    public int getStatusId() {
        return statusId;
    }

    public void setStatusId(int statusId) {
        this.statusId = statusId;
    }

    public String getStatusName() {
        return status;
    }

    public void setStatusName(String statusName) {
        this.status = statusName;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public List<String> getWorkType() {
        return typeOfWorks;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public boolean isAddedToWatchlist() {
        return addedToWatchlist;
    }

    public void setAddedToWatchlist(boolean addedToWatchlist) {
        this.addedToWatchlist = addedToWatchlist;
    }

    public float getWorkProgressPercentage() {
        return workProgressPercentage;
    }

    public void setWorkProgressPercentage(float workProgressPercentage) {
        this.workProgressPercentage = workProgressPercentage;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getWardId() {
        return wardCode;
    }

    public String getContractorName() {
        return contractorName;
    }

    public List<InceptionLocationEntity> getLocations() {
        return locations;
    }

    public String getMainCategoryId() {
        return mainCategoryId;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isRetenderedWork() {
        return isRetenderedWork;
    }

    public void setRetenderedWork(boolean retenderedWork) {
        isRetenderedWork = retenderedWork;
    }

    public boolean isLatestRetenderedWork() {
        return isLatestRetenderedWork;
    }

    public void setLatestRetenderedWork(boolean latestRetenderedWork) {
        isLatestRetenderedWork = latestRetenderedWork;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    @Override
    public String toString() {
        return "WorksListEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", workName='" + workName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", statusId=" + statusId +
                ", status='" + status + '\'' +
                ", workTypeId='" + workTypeId + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", typeOfWork='" + typeOfWorks + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", addedToWatchlist=" + addedToWatchlist +
                ", workProgressPercentage=" + workProgressPercentage +
                ", ward='" + ward + '\'' +
                ", wardCode='" + wardCode + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", mainCategoryId='" + mainCategoryId + '\'' +
                ", locality='" + locality + '\'' +
                ", locations=" + locations +
                ", isRetenderedWork=" + isRetenderedWork +
                ", isLatestRetenderedWork=" + isLatestRetenderedWork +
                ", isModeOdAllotment=" + modeOfAllotment +
                '}';
    }
}
