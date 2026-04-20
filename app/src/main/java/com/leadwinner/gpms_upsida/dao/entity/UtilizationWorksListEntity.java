package com.leadwinner.gpms_upsida.dao.entity;

public class UtilizationWorksListEntity {
    private int numberOfBills;
    private double estimatedContractValue;
    private String winCode;
    private String workName;
    private String ulbName;
    private double estimatedAmount;
    private double paidAmount;
    private double totEstimatedContractValue;
    private double totEstimatedAmount;
    private double totPaidAmount;
    private double totNumberOfBills;
    public double getBillAmntIncTax() {
        return billAmntIncTax;
    }

    public void setBillAmntIncTax(double billAmntIncTax) {
        this.billAmntIncTax = billAmntIncTax;
    }

    private double billAmntIncTax;
    public double getAgreementAmount() {
        return agreementAmount;
    }

    public void setAgreementAmount(double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    private double agreementAmount;

    public double getBillInclusiveTaxTotal() {
        return billInclusiveTaxTotal;
    }

    public void setBillInclusiveTaxTotal(double billInclusiveTaxTotal) {
        this.billInclusiveTaxTotal = billInclusiveTaxTotal;
    }

    private double billInclusiveTaxTotal;

    public double getAgreementAmounttotal() {
        return agreementAmounttotal;
    }

    public void setAgreementAmounttotal(double agreementAmounttotal) {
        this.agreementAmounttotal = agreementAmounttotal;
    }

    private double agreementAmounttotal;

    public double getTotEstimatedContractValue() {
        return totEstimatedContractValue;
    }

    public void setTotEstimatedContractValue(double totEstimatedContractValue) {
        this.totEstimatedContractValue = totEstimatedContractValue;
    }

    public double getTotEstimatedAmount() {
        return totEstimatedAmount;
    }

    public void setTotEstimatedAmount(double totEstimatedAmount) {
        this.totEstimatedAmount = totEstimatedAmount;
    }

    public double getTotPaidAmount() {
        return totPaidAmount;
    }

    public void setTotPaidAmount(double totPaidAmount) {
        this.totPaidAmount = totPaidAmount;
    }

    public double getTotNumberOfBills() {
        return totNumberOfBills;
    }

    public void setTotNumberOfBills(double totNumberOfBills) {
        this.totNumberOfBills = totNumberOfBills;
    }

    public int getNumberOfBills() {
        return numberOfBills;
    }

    public void setNumberOfBills(int numberOfBills) {
        this.numberOfBills = numberOfBills;
    }

    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public void setEstimatedContractValue(double estimatedContractValue) {
        this.estimatedContractValue = estimatedContractValue;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public void setWorkName(String workName) {
        this.workName = workName;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public void setEstimatedAmount(double estimatedAmount) {
        this.estimatedAmount = estimatedAmount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public String getUlbName() {
        return ulbName;
    }

    public void setUlbName(String ulbName) {
        this.ulbName = ulbName;
    }

    @Override
    public String toString() {
        return
                "UtilizationWorksListEntity{" +
                        "numberOfBills = '" + numberOfBills + '\'' +
                        ",estimatedContractValue = '" + estimatedContractValue + '\'' +
                        ",winCode = '" + winCode + '\'' +
                        ",workName = '" + workName + '\'' +
                        ",estimatedAmount = '" + estimatedAmount + '\'' +
                        ",paidAmount = '" + paidAmount + '\'' +
                        "}";
    }
}
