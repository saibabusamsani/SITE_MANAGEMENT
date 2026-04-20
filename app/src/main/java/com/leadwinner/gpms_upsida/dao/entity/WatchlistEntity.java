package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 21/04/2016.
 */
public class WatchlistEntity implements Serializable {

    private String winCode;

    private String operation;

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    @Override
    public String toString() {
        return "WatchlistEntity{" +
                ", winCode='" + winCode + '\'' +
                ", operation=" + operation +
                '}';
    }
}
