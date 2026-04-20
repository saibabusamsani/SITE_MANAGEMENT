package com.leadwinner.gpms_upsida.dao.entity;

public class BillOrWorkSlipsAmountEntity {
    private String billNumber;
    private String workSlipReferenceNumber;
    private double paidAmount;
    private double approvedExcessAmount;

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public String getWorkSlipReferenceNumber() {
        return workSlipReferenceNumber;
    }

    public void setWorkSlipReferenceNumber(String workSlipReferenceNumber) {
        this.workSlipReferenceNumber = workSlipReferenceNumber;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public double getApprovedExcessAmount() {
        return approvedExcessAmount;
    }

    public void setApprovedExcessAmount(double approvedExcessAmount) {
        this.approvedExcessAmount = approvedExcessAmount;
    }
}
