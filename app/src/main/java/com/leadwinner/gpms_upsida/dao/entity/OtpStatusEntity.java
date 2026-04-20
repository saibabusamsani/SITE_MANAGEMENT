package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 10/7/2017.
 */
public class OtpStatusEntity {

    private boolean status;

    private String message;

    private String mobileNumber;
    private String token;

    public boolean getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getNumber() {
        return mobileNumber;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    @Override
    public String toString() {
        return "OtpStatusEntity{" +
                "status='" + status + '\'' +
                ", message='" + message + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                '}';
    }
}
