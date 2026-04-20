package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 7/04/2018.
 */

public class SAWorkProgressEntity {

    private int zeroToThirty, thirtyToSixty, sixtyToNinety, greaterThanNinety;

    public int getZeroToThirty() {
        return zeroToThirty;
    }

    public int getThirtyToSixty() {
        return thirtyToSixty;
    }

    public int getSixtyToNinety() {
        return sixtyToNinety;
    }

    public int getGreaterThanNinety() {
        return greaterThanNinety;
    }

    @Override
    public String toString() {
        return "SAWorkProgressEntity{" +
                "zeroToThirty=" + zeroToThirty +
                ", thirtyToSixty=" + thirtyToSixty +
                ", sixtyToNinety=" + sixtyToNinety +
                ", greaterThanNinety=" + greaterThanNinety +
                '}';
    }
}
