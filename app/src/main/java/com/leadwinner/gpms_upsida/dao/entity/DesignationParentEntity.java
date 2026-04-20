package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 9/23/2017.
 */
public class DesignationParentEntity {

    private List<DesignationEntity> designations;

    private boolean hasAuthorities;

    public List<DesignationEntity> getDesignations() {
        return designations;
    }

    @Override
    public String toString() {
        return "DesignationParentEntity{" +
                "designations=" + designations +
                ", hasAuthorities=" + hasAuthorities +
                '}';
    }
}

