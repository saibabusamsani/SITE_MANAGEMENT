package com.leadwinner.gpms_upsida.dao.data;

import java.util.Map;

/**
 * Created by office999 on 24/05/2016.
 */
public class Outbox {
    private String id;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;
    private int type;
    private long createdAt;
    private String workIdentificationNumber;
    private String workName;
    private Map<String, String> details;
    private boolean isShared;
    private String mbRefNumber;
    private boolean isSynced;
    private String draftMbRefNum;

    public int getHierarchyLevel() {
        return hierarchyLevel;
    }

    public void setHierarchyLevel(int hierarchyLevel) {
        this.hierarchyLevel = hierarchyLevel;
    }

    private int hierarchyLevel;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getWorkIdentificationNumber() {
        return workIdentificationNumber;
    }

    public void setWorkIdentificationNumber(String workIdentificationNumber) {
        this.workIdentificationNumber = workIdentificationNumber;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public Map<String, String> getDetails() {
        return details;
    }

    public void setDetails(Map<String, String> details) {
        this.details = details;
    }

    public boolean isShared() {
        return isShared;
    }

    public void setShared(boolean shared) {
        isShared = shared;
    }

    public String getMbRefNumber() {
        return mbRefNumber;
    }

    public void setMbRefNumber(String mbRefNumber) {
        this.mbRefNumber = mbRefNumber;
    }

    public boolean isSynced() {
        return isSynced;
    }

    public void setSynced(boolean synced) {
        isSynced = synced;
    }

    public String getDraftMbRefNum() {
        return draftMbRefNum;
    }

    public void setDraftMbRefNum(String draftMbRefNum) {
        this.draftMbRefNum = draftMbRefNum;
    }

    @Override
    public String toString() {
        return "Outbox{" +
                "id='" + id + '\'' +
                ", type=" + type +
                ", createdAt=" + createdAt +
                ", workIdentificationNumber='" + workIdentificationNumber + '\'' +
                ", workName='" + workName + '\'' +
                ", details=" + details +
                ", isShared=" + isShared +
                ", mbRefNumber='" + mbRefNumber + '\'' +
                ", isSynced=" + isSynced +
                ", draftMbRefNum='" + draftMbRefNum + '\'' +
                '}';
    }
}
