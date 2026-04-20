package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 6/04/2017.
 */
public class MBookRecordOverwriteResponseEntity implements Serializable {

    private int responseCode;

    private String message;

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "MBookRecordOverwriteResponseEntity{" +
                "responseCode=" + responseCode +
                ", message='" + message + '\'' +
                '}';
    }
}
