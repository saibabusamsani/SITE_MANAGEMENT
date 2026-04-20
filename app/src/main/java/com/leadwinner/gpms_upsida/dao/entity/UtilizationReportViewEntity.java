package com.leadwinner.gpms_upsida.dao.entity;


import java.util.List;

public class UtilizationReportViewEntity {


    private AsnView asnView;

    private FundDetails fundDetails;

    private List<FundRecievedListItem> fundRecievedList;

    public AsnView getAsnView() {
        return asnView;
    }

    public void setAsnView(AsnView asnView) {
        this.asnView = asnView;
    }

    public FundDetails getFundDetails() {
        return fundDetails;
    }

    public void setFundDetails(FundDetails fundDetails) {
        this.fundDetails = fundDetails;
    }

    public List<FundRecievedListItem> getFundRecievedList() {
        return fundRecievedList;
    }

    public void setFundRecievedList(List<FundRecievedListItem> fundRecievedList) {
        this.fundRecievedList = fundRecievedList;
    }

    @Override
    public String toString() {
        return
                "UtilizationReportViewEntity{" +
                        "asnView = '" + asnView + '\'' +
                        ",fundDetails = '" + fundDetails + '\'' +
                        ",fundRecievedList = '" + fundRecievedList + '\'' +
                        "}";
    }
}