package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by office999 on 26/07/2016.
 */
public class ULBAnalyticsFirstEntity implements Serializable {

    private WorkStagesAnalyticsEntity workStages;

    private List<ChartDataEntity> mainCategory;

    private List<ChartDataEntity> typeOfFund;

    private List<ChartDataEntity> statusOfWork;

    private List<ChartDataEntity> natureOfWork;

    private ULBFinancialDetails financialDetails;

    public WorkStagesAnalyticsEntity getWorkStages() {
        return workStages;
    }

    public List<ChartDataEntity> getMainCategory() {
        return mainCategory;
    }

    public List<ChartDataEntity> getTypeOfFund() {
        return typeOfFund;
    }

    public List<ChartDataEntity> getStatusOfWork() {
        return statusOfWork;
    }

    public List<ChartDataEntity> getNatureOfWork() {
        return natureOfWork;
    }

    public ULBFinancialDetails getFinancialDetails() {
        return financialDetails;
    }

    @Override
    public String toString() {
        return "ULBAnalyticsFirstEntity{" +
                "workStages=" + workStages +
                ", mainCategory=" + mainCategory +
                ", typeOfFund=" + typeOfFund +
                ", statusOfWork=" + statusOfWork +
                ", natureOfWork=" + natureOfWork +
                ", financialDetails=" + financialDetails +
                '}';
    }
}
