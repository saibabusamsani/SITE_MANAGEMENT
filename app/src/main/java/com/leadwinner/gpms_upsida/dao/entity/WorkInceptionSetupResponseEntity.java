package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 11/04/2017.
 */
public class WorkInceptionSetupResponseEntity implements Serializable {

    private List<MainCategoryEntity> typeOfWorks;

    private List<ULBEntity> ulbsList;

    public List<ULBEntity> getUlbsList() {
        return ulbsList;
    }

    public List<MainCategoryEntity> getTypeOfWorks() {
        return typeOfWorks;
    }

    @Override
    public String toString() {
        return "WorkInceptionSetupResponseEntity{" +
                "typeOfWorks=" + typeOfWorks +
                ", ulbsList=" + ulbsList +
                '}';
    }
}
