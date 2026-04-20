package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Lopamudra on 21/02/2018.
 */

public class AdminSyncEntity {

    private List<String> mainCategories;

    private List<String> wards;

    private UnreadCountForAllEntity unReadCounts;

    public List<String> getMainCategories() {
        return mainCategories;
    }

    public void setMainCategories(List<String> mainCategories) {
        this.mainCategories = mainCategories;
    }

    public List<String> getWards() {
        return wards;
    }

    public void setWards(List<String> wards) {
        this.wards = wards;
    }

    public UnreadCountForAllEntity getUnReadCounts() {
        return unReadCounts;
    }

    public void setUnReadCounts(UnreadCountForAllEntity unReadCounts) {
        this.unReadCounts = unReadCounts;
    }

    @Override
    public String toString() {
        return "AdminSyncEntity{" +
                "mainCategories=" + mainCategories +
                ", wards=" + wards +
                ", unReadCounts=" + unReadCounts +
                '}';
    }
}
