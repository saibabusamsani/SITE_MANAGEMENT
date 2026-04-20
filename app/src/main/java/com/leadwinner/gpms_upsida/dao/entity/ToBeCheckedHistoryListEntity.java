package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 9/20/2017.
 */
public class ToBeCheckedHistoryListEntity {


    private String approverDesignationName;

    private long date;

    private String employeeDesignationName;

    private String status;

    private String comments;

    private String approverEmployeeName;

    private String employeeName;

    private String modeOfAllotment;

    private long createdAt;

    private String currentApproverDesignation;
    private String currentApproverName;
    private String nextApproverName;
    private String nextApproverDesignation;
    private String noteFile;
    private String delayReasonsName;

    private String delayReasons;

    public String getDelayReasonsName() {
        return delayReasonsName;
    }

    public void setDelayReasonsName(String delayReasonsName) {
        this.delayReasonsName = delayReasonsName;
    }

    public String getDelayReasons() {
        return delayReasons;
    }

    public void setDelayReasons(String delayReasons) {
        this.delayReasons = delayReasons;
    }

    public String getEmployeeDesignationName() {
        return employeeDesignationName;
    }

    public String getStatus() {
        return status;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getComments() {
        return comments;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    public String getApproverDesignationName() {
        return approverDesignationName;
    }

    public long getDate() {
        return date;
    }

    public String getApproverEmployeeName() {
        return approverEmployeeName;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getCurrentApproverDesignation() {
        return currentApproverDesignation;
    }

    public String getCurrentApproverName() {
        return currentApproverName;
    }

    public String getNextApproverName() {
        return nextApproverName;
    }

    public String getNextApproverDesignation() {
        return nextApproverDesignation;
    }

    public String getNoteFile() {
        return noteFile;
    }

    @Override
    public String toString() {
        return "ToBeCheckedHistoryListEntity{" +
                "approverDesignationName='" + approverDesignationName + '\'' +
                ", date=" + date +
                ", employeeDesignationName='" + employeeDesignationName + '\'' +
                ", status='" + status + '\'' +
                ", comments='" + comments + '\'' +
                ", approverName='" + approverEmployeeName + '\'' +
                ", employeeName='" + employeeName + '\'' +
                '}';
    }
}
