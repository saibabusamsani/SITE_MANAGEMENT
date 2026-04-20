package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class ResponseFormatEntity {
    private int code;
    private int responseCode;
    private PendingCountEntity pendingCountEntity;
   private List<PendingCountFullDetailsEntity> pendingCountFullDetailsEntityList;

    public List<PendingCountFullDetailsEntity> getPendingCountFullDetailsEntityList() {
        return pendingCountFullDetailsEntityList;
    }

    public void setPendingCountFullDetailsEntityList(List<PendingCountFullDetailsEntity> pendingCountFullDetailsEntityList) {
        this.pendingCountFullDetailsEntityList = pendingCountFullDetailsEntityList;
    }

    public PendingCountEntity getPendingCountEntity() {
        return pendingCountEntity;
    }

    public void setPendingCountEntity(PendingCountEntity pendingCountEntity) {
        this.pendingCountEntity = pendingCountEntity;
    }

    public int getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(int responseCode) {
        this.responseCode = responseCode;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
