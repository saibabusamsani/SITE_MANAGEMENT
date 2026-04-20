package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 6/03/2017.
 */
public class MBookRecordsListEntity implements Serializable {

    private String id;

    private long createdAt;

    private String mbReferenceNumber;

    private String workName;

    private String winCode;

    private String employeeName;

    private String designation;

    private String currentStatus;

    private String contractorFirstName;

    private String contractorLastName;

    private String contractorPhoneNumber;

    private List<BOQMBookRecordsListEntity> boqs;

    private int readStatus;

    private String contractorName;

    private String mobileNumber;

    private String submittedByName;

    private String submittedByDesignation;

    private String fileNumber;
    private String mbRefNumber;

    private int pageNumber;

    public int getReadStatus() {
        return readStatus;
    }

    public String getId() {
        return id;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getMbReferenceNumber() {
        return mbReferenceNumber;
    }

    public String getWorkName() {
        return workName;
    }

    public String getWinCode() {
        return winCode;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public String getCurrentStatus() {
        return currentStatus;
    }

    public List<BOQMBookRecordsListEntity> getBoqs() {
        return boqs;
    }

    public String getContractorFirstName() {
        return contractorFirstName;
    }

    public String getContractorPhoneNumber() {
        return contractorPhoneNumber;
    }

    public String getContractorName() {
        return contractorName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getSubmittedByName() {
        return submittedByName;
    }

    public String getSubmittedByDesignation() {
        return submittedByDesignation;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(int pageNumber) {
        this.pageNumber = pageNumber;
    }

    public String getMbRefNumber() {
        return mbRefNumber;
    }

    public void setMbRefNumber(String mbRefNumber) {
        this.mbRefNumber = mbRefNumber;
    }

    @Override
    public String toString() {
        return "MBookRecordsListEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", mbReferenceNumber='" + mbReferenceNumber + '\'' +
                ", workName='" + workName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", designation='" + designation + '\'' +
                ", currentStatus='" + currentStatus + '\'' +
                ", contractorFirstName='" + contractorFirstName + '\'' +
                ", contractorLastName='" + contractorLastName + '\'' +
                ", contractorPhoneNumber='" + contractorPhoneNumber + '\'' +
                ", boqs=" + boqs +
                ", readStatus=" + readStatus +
                ", contractorName='" + contractorName + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", submittedByName='" + submittedByName + '\'' +
                ", submittedByDesignation='" + submittedByDesignation + '\'' +
                '}';
    }
}
