package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 15/02/2018.
 */
@Deprecated /**
 @deprecated AdminMobileReqEntity is deprecated, use MobileRequestEntity instead.*/
public class AdminMobileReqEntity implements Serializable {
    private String employeeDesignationId;  // employee id will replaced to designation id according to selected designation
    private String data;
    private String ulbCode;
    private String ulbName;
    private String employeeId;  // this is master employee id

    // For detailed estimate pagination
    private int pageSize;
    private int offset;
    private List<String> mainCategories;
    private List<String> workStatuses;
    private String searchValue;
    private boolean forWatchList;

    public boolean isPreliminaryEstimate() {
        return isPreliminaryEstimate;
    }

    public void setPreliminaryEstimate(boolean preliminaryEstimate) {
        isPreliminaryEstimate = preliminaryEstimate;
    }

    private boolean isPreliminaryEstimate;
    private String wardName;
    private String wardCode;
    private String localityName;
    private String localityCode;
    private String mainCategory;
    private boolean superAdmin;
    private int designationId;
    private boolean admin;
    private Long fromDate;
    private Long toDate;
    private String scheme;
    private String budget;
    private String status;
    private String stage;
    private String ward;
    private Integer areaId;
    private String locality;
    // for lineEstList,DetailsEstList,ProcurementList & tracker chart click events
    private int type;
    private String token;
    private String sender;
    private String reciever;

    public int getDesignationId() {
        return designationId;
    }

    public void setDesignationId(int designationId) {
        this.designationId = designationId;
    }

    public Integer getAreaId() {
        return areaId;
    }

    public void setAreaId(Integer areaId) {
        this.areaId = areaId;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getEmployeeDesignationId() {
        return employeeDesignationId;
    }

    public void setEmployeeDesignationId(String employeeDesignationId) {
        this.employeeDesignationId = employeeDesignationId;
    }

    public String getToken() {
        return token;

    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public List<String> getMainCategories() {
        return mainCategories;
    }

    public void setMainCategories(List<String> mainCategories) {
        this.mainCategories = mainCategories;
    }

    public List<String> getWorkStatuses() {
        return workStatuses;
    }

    public void setWorkStatuses(List<String> workStatuses) {
        this.workStatuses = workStatuses;
    }

    public String getSearchValue() {
        return searchValue;
    }

    public void setSearchValue(String searchValue) {
        this.searchValue = searchValue;
    }

    public boolean isForWatchList() {
        return forWatchList;
    }

    public void setForWatchList(boolean forWatchList) {
        this.forWatchList = forWatchList;
    }

    public String getWardCode() {
        return wardCode;
    }

    public void setWardCode(String wardCode) {
        this.wardCode = wardCode;
    }

    public String getWardName() {
        return wardName;
    }

    public void setWardName(String wardName) {
        this.wardName = wardName;
    }

    public String getLocalityName() {
        return localityName;
    }

    public void setLocalityName(String localityName) {
        this.localityName = localityName;
    }

    public String getLocalityCode() {
        return localityCode;
    }

    public void setLocalityCode(String localityCode) {
        this.localityCode = localityCode;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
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

    public void setFromDate(Long fromDate) {
        this.fromDate = fromDate;
    }

    public void setToDate(Long toDate) {
        this.toDate = toDate;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getBudget() {
        return budget;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setStage(String stage) {
        this.stage = stage;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getReceiver() {
        return reciever;
    }

    public void setReceiver(String reciever) {
        this.reciever = reciever;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    @Override
    public String toString() {
        return "AdminMobileReqEntity{" +
                "employeeDesignationId='" + employeeDesignationId + '\'' +
                ", data='" + data + '\'' +
                ", ulbCode='" + ulbCode + '\'' +
                ", employeeId='" + employeeId + '\'' +
                ", pageSize=" + pageSize +
                ", offset=" + offset +
                ", mainCategories=" + mainCategories +
                ", workStatuses=" + workStatuses +
                ", searchValue='" + searchValue + '\'' +
                ", forWatchList=" + forWatchList +
                ", wardName='" + wardName + '\'' +
                ", wardCode='" + wardCode + '\'' +
                ", localityName='" + localityName + '\'' +
                ", localityCode='" + localityCode + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", superAdmin=" + superAdmin +
                ", admin=" + admin +
                ", fromDate=" + fromDate +
                ", toDate=" + toDate +
                ", scheme='" + scheme + '\'' +
                ", budget='" + budget + '\'' +
                ", status='" + status + '\'' +
                ", stage='" + stage + '\'' +
                ", ward='" + ward + '\'' +
                ", locality='" + locality + '\'' +
                ", type=" + type +
                '}';
    }
}
