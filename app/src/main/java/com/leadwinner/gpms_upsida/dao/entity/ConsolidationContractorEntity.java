package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 31/03/2018.
 */

public class ConsolidationContractorEntity {
    private String winCode, contractorName, contractorCode, contractorMobileNumber;

    private double totalExecutedAmount, totalApprovedAmount, paidAmount;

    private int qcInspectionsRecordingsCount, dprRecordingsCount, mbRecordingsCount;


    public String getWinCode() {
        return winCode;
    }

    public String getContractorName() {
        return contractorName;
    }

    public String getContractorCode() {
        return contractorCode;
    }

    public String getContractorMobileNumber() {
        return contractorMobileNumber;
    }

    public double getTotalExecutedAmount() {
        return totalExecutedAmount;
    }

    public double getTotalApprovedAmount() {
        return totalApprovedAmount;
    }

    public int getQcInspectionsRecordingsCount() {
        return qcInspectionsRecordingsCount;
    }

    public int getDprRecordingsCount() {
        return dprRecordingsCount;
    }

    public int getMbRecordingsCount() {
        return mbRecordingsCount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    @Override
    public String toString() {
        return "ConsolidationContractorEntity{" +
                "winCode='" + winCode + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", contractorCode='" + contractorCode + '\'' +
                ", contractorMobileNumber='" + contractorMobileNumber + '\'' +
                ", totalExecutedAmount=" + totalExecutedAmount +
                ", totalApprovedAmount=" + totalApprovedAmount +
                ", paidAmount=" + paidAmount +
                ", qcInspectionsRecordingsCount=" + qcInspectionsRecordingsCount +
                ", dprRecordingsCount=" + dprRecordingsCount +
                ", mbRecordingsCount=" + mbRecordingsCount +
                '}';
    }
}
