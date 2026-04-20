package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by office999 on 11/07/2016.
 */
public class WorkAnalyticsEntity implements Serializable {
    private List<BOQAnalyticsEntity> boqsList;
    private List<MilestoneAnalyticsEntity> mileStonesList;
    //    private int numberOfMilestoneInspections;
    private MBookAnalyticsEntity mbookInfo;
    private BillAnalyticsEntity billSummary;
    private List<FunctionariesEntity> functionariesList;
    private List<String> inspectionImages;
    private List<String> mbRecordingImages;
    private List<String> dprImages;
    private String winCode;
    private ApprovedVsExecutedAnalyticsEntity approvedVsExecuted;
    private float ecv;


    public List<BOQAnalyticsEntity> getBoqsList() {
        return boqsList;
    }

    public List<MilestoneAnalyticsEntity> getMileStonesList() {
        return mileStonesList;
    }

    public MBookAnalyticsEntity getMbookInfo() {
        return mbookInfo;
    }

    public List<FunctionariesEntity> getFunctionariesList() {
        return functionariesList;
    }

    public List<String> getInspectionImages() {
        return inspectionImages;
    }

    public List<String> getMbRecordingImages() {
        return mbRecordingImages;
    }

    public List<String> getDprImages() {
        return dprImages;
    }

    public ApprovedVsExecutedAnalyticsEntity getApprovedVsExecuted() {
        return approvedVsExecuted;
    }

    public BillAnalyticsEntity getBillSummary() {
        return billSummary;
    }

    public float getEcv() {
        return ecv;
    }

    @Override
    public String toString() {
        return "WorkAnalyticsEntity{" +
                "boqsList=" + boqsList +
                ", mileStonesList=" + mileStonesList +
                ", mbookInfo=" + mbookInfo +
                ", billSummary=" + billSummary +
                ", functionariesList=" + functionariesList +
                ", inspectionImages=" + inspectionImages +
                ", mbRecordingImages=" + mbRecordingImages +
                ", dprImages=" + dprImages +
                ", winCode='" + winCode + '\'' +
                ", approvedVsExecuted=" + approvedVsExecuted +
                ", ecv=" + ecv +
                '}';
    }
}
