package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by Lopamudra on 27/01/2017.
 */
public class ULBDetailsEntity implements Serializable {
    private String zone;

    private String circle;

    public String getCircle() {
        return circle;
    }

    @Override
    public String toString() {
        return "ULBDetailsEntity{" +
                "zone='" + zone + '\'' +
                ", circle='" + circle + '\'' +
                '}';
    }
}
