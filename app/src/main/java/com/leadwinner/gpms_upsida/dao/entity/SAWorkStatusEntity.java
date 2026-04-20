package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 7/04/2018.
 */

public class SAWorkStatusEntity {

    private int count;

    private String status;

    public int getCount() {
        return count;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "SAWorkStagesEntity{" +
                "count=" + count +
                ", status='" + status + '\'' +
                '}';
    }
}
