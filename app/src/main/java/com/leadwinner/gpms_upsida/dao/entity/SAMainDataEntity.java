package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 7/04/2018.
 */

public class SAMainDataEntity implements Serializable {

    private SAOverAllProgessEntity overallProgress;

    private List<SAMainCategoryEntity> mainCategories;

    private SAWorkProgressEntity workProgressCategorisation;

    private List<SAWorkStatusEntity> workStatus;

    private SAWorkStagesEntity workStages;

    private SANeedAttentionEntity needsAttention;

    private List<ULBEntity> ulbs;

    private List<SASchemesEntity> schemes;

    private List<DivisionsEntity> wards;


    public SAOverAllProgessEntity getOverallProgress() {
        return overallProgress;
    }

    public List<SAMainCategoryEntity> getMainCategories() {
        return mainCategories;
    }

    public SAWorkProgressEntity getWorkProgressCategorisation() {
        return workProgressCategorisation;
    }

    public SANeedAttentionEntity getNeedsAttention() {
        return needsAttention;
    }

    public List<ULBEntity> getUlbs() {
        return ulbs;
    }

    public void setUlbs(List<ULBEntity> ulbs) {
        this.ulbs = ulbs;
    }

    public List<SAWorkStatusEntity> getWorkStatus() {
        return workStatus;
    }

    public SAWorkStagesEntity getWorkStages() {
        return workStages;
    }

    public List<SASchemesEntity> getSchemes() {
        return schemes;
    }

    public List<DivisionsEntity> getWards() {
        return wards;
    }

    @Override
    public String toString() {
        return "SAMainDataEntity{" +
                "overallProgress=" + overallProgress +
                ", mainCategories=" + mainCategories +
                ", workProgressCategorisation=" + workProgressCategorisation +
                ", workStatus=" + workStatus +
                ", workStages=" + workStages +
                ", needsAttention=" + needsAttention +
                ", ulbs=" + ulbs +
                ", schemes=" + schemes +
                ", wards=" + wards +
                '}';
    }
}
