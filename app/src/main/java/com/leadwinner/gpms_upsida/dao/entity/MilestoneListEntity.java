package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by sravan on 11/16/2017.
 */

public class MilestoneListEntity {

    private List<MilestoneListItemsEntity> mileStonesList;

    private List<ForNightlyReportsDateEntity> forNightlyReportsDate;

    private float contractPeriod;

    private boolean areFortNightsCreated;

    private long agreementDate;


    public List<MilestoneListItemsEntity> getMileStonesList() {
        return mileStonesList;
    }

    public List<ForNightlyReportsDateEntity> getForNightlyReportsDate() {
        return forNightlyReportsDate;
    }

    public float getContractPeriod() {
        return contractPeriod;
    }

    public boolean isAreFortNightsCreated() {
        return areFortNightsCreated;
    }

    public long getAgreementDate() {
        return agreementDate;
    }

    @Override
    public String toString() {
        return "MilestoneListEntity{" +
                "mileStonesList=" + mileStonesList +
                ", forNightlyReportsDate=" + forNightlyReportsDate +
                ", contractPeriod=" + contractPeriod +
                ", areFortNightsCreated=" + areFortNightsCreated +
                ", agreementDate=" + agreementDate +
                '}';
    }
}
