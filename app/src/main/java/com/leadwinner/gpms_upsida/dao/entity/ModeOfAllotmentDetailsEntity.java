package com.leadwinner.gpms_upsida.dao.entity;

public class ModeOfAllotmentDetailsEntity {
    private String modeOfAllotment;
    private Byte modeOfAllotmentId;
    private Byte modeOfAllotmentType;

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }

    public void setModeOfAllotment(String modeOfAllotment) {
        this.modeOfAllotment = modeOfAllotment;
    }

    public Byte getModeOfAllotmentId() {
        return modeOfAllotmentId;
    }

    public void setModeOfAllotmentId(Byte modeOfAllotmentId) {
        this.modeOfAllotmentId = modeOfAllotmentId;
    }

    public Byte getModeOfAllotmentType() {
        return modeOfAllotmentType;
    }

    public void setModeOfAllotmentType(Byte modeOfAllotmentType) {
        this.modeOfAllotmentType = modeOfAllotmentType;
    }
}
