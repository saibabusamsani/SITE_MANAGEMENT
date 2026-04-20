package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 6/06/2016.
 */
public class MobileInfoEntity implements Serializable {
    private String regId;
    private String deviceId;
    private String deviceModel;
    private String versionName;

    public void setRegId(String regId) {
        this.regId = regId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    public void setVersionName(String versionName) {
        this.versionName = versionName;
    }

    @Override
    public String toString() {
        return "MobileInfoEntity{" +
                "regId='" + regId + '\'' +
                ", deviceId='" + deviceId + '\'' +
                ", deviceModel='" + deviceModel + '\'' +
                ", versionName='" + versionName + '\'' +
                '}';
    }
}
