package com.leadwinner.gpms_upsida.dao.entity;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

/**
 * Created by office999 on 1/06/2016.
 */
public class LoginRequestEntity implements Serializable {


    @SerializedName("employeeId")
    @Expose
    private String employeeId;
    @SerializedName("password")
    @Expose
    private String password;
    @SerializedName("regId")
    @Expose
    private String regId;
    @SerializedName("deviceId")
    @Expose
    private String deviceId;
    @SerializedName("deviceModel")
    @Expose
    private String deviceModel;
    @SerializedName("versionName")
    @Expose
    private String versionName;

    private String mobileIpAddress;
    private String mobileLastLocation;

    public String getMobileIpAddress() {
        return mobileIpAddress;
    }

    public void setMobileIpAddress(String mobileIpAddress) {
        this.mobileIpAddress = mobileIpAddress;
    }

    public String getMobileLastLocation() {
        return mobileLastLocation;
    }

    public void setMobileLastLocation(String mobileLastLocation) {
        this.mobileLastLocation = mobileLastLocation;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRegId() {
        return regId;
    }

    public void setRegId(String regId) {
        this.regId = regId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceModel() {
        return deviceModel;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public String getVersionName() {
        return versionName;
    }

    public void setVersionName(String versionName) {
        this.versionName = versionName;
    }

    @Override
    public String toString() {
        return "LoginRequestEntity{" +
                "employeeId='" + employeeId + '\'' +
                ", password='" + password + '\'' +
                ", regId='" + regId + '\'' +
                ", deviceId='" + deviceId + '\'' +
                ", deviceModel='" + deviceModel + '\'' +
                ", versionName='" + versionName + '\'' +
                '}';
    }
}
