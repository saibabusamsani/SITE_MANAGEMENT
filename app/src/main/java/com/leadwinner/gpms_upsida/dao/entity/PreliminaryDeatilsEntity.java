package com.leadwinner.gpms_upsida.dao.entity;

public class PreliminaryDeatilsEntity {
    private Object otherInfo;
    private boolean flag;
    private PreliminaryDeatilsEntity response;
    private Object message;
    private int status;
    private PreliminaryEstDetails preliminaryEstDetails;
    private PrefaceDetails prefaceDetails;

    public Object getOtherInfo() {
        return otherInfo;
    }

    public void setOtherInfo(Object otherInfo) {
        this.otherInfo = otherInfo;
    }

    public boolean isFlag() {
        return flag;
    }

    public void setFlag(boolean flag) {
        this.flag = flag;
    }

    public PreliminaryDeatilsEntity getResponse() {
        return response;
    }

    public void setResponse(PreliminaryDeatilsEntity response) {
        this.response = response;
    }

    public Object getMessage() {
        return message;
    }

    public void setMessage(Object message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public PreliminaryEstDetails getPreliminaryEstDetails() {
        return preliminaryEstDetails;
    }

    public void setPreliminaryEstDetails(PreliminaryEstDetails preliminaryEstDetails) {
        this.preliminaryEstDetails = preliminaryEstDetails;
    }

    public PrefaceDetails getPrefaceDetails() {
        return prefaceDetails;
    }

    public void setPrefaceDetails(PrefaceDetails prefaceDetails) {
        this.prefaceDetails = prefaceDetails;
    }

    @Override
    public String toString() {
        return
                "PreliminaryDeatilsEntity{" +
                        "otherInfo = '" + otherInfo + '\'' +
                        ",flag = '" + flag + '\'' +
                        ",response = '" + response + '\'' +
                        ",message = '" + message + '\'' +
                        ",status = '" + status + '\'' +
                        ",preliminaryEstDetails = '" + preliminaryEstDetails + '\'' +
                        ",prefaceDetails = '" + prefaceDetails + '\'' +
                        "}";
    }
}
