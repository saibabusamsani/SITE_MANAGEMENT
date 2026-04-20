package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

public class BillsDetailsResponseEntity implements Serializable {

    List<BillDetailsEntity> billAndAbstractMBEntities;

    List<BillTaxDeductionEntity> billTaxOrDeductionEntities;
    List<WithHeldTaxEntity> withHeldTaxes;

    List<BillDetailsEntity> billGeneratedQuantities;


    private double finalAmount;

    public double getPriceAdjAmnt() {
        return priceAdjAmnt;
    }

    public void setPriceAdjAmnt(double priceAdjAmnt) {
        this.priceAdjAmnt = priceAdjAmnt;
    }

    private double priceAdjAmnt;

    private double valueOfWorkDone;

    private double grossAmount;

    private double tenderPercentageAmount;
    private double sumOfAdditions;
    private float tenderPercentage;
    private double uptoDateGrossAmount;
    private double uptoPreviousGrossAmount;
    private double sumOfDeductions;
    private double totalNONSORAmount;
    private double uptoDateGrossAmountExcludingNONSOR;
    private int uptoPreviousMobilisationAmount;
    private int mobilisationAdvance;
    private double finalAmountWithHeld;

    public double getFinalAmountWithHeld() {
        return finalAmountWithHeld;
    }

    public void setFinalAmountWithHeld(double finalAmountWithHeld) {
        this.finalAmountWithHeld = finalAmountWithHeld;
    }

    public int getUptoPreviousMobilisationAmount() {
        return uptoPreviousMobilisationAmount;
    }

    public void setUptoPreviousMobilisationAmount(int uptoPreviousMobilisationAmount) {
        this.uptoPreviousMobilisationAmount = uptoPreviousMobilisationAmount;
    }

    public int getMobilisationAdvance() {
        return mobilisationAdvance;
    }

    public void setMobilisationAdvance(int mobilisationAdvance) {
        this.mobilisationAdvance = mobilisationAdvance;
    }

    public List<WithHeldTaxEntity> getWithHeldTaxes() {
        return withHeldTaxes;
    }

    public void setWithHeldTaxes(List<WithHeldTaxEntity> withHeldTaxes) {
        this.withHeldTaxes = withHeldTaxes;
    }

    public double getIncludeTax() {
        return includeTax;
    }

    private double includeTax;
    private boolean haveNONSORBOQS;
    private boolean workSlipApprovalProcessCompleted;

    public double getUptoDateGrossAmount() {
        return uptoDateGrossAmount;
    }

    public void setUptoDateGrossAmount(double uptoDateGrossAmount) {
        this.uptoDateGrossAmount = uptoDateGrossAmount;
    }

    public double getUptoPreviousGrossAmount() {
        return uptoPreviousGrossAmount;
    }

    public void setUptoPreviousGrossAmount(double uptoPreviousGrossAmount) {
        this.uptoPreviousGrossAmount = uptoPreviousGrossAmount;
    }

    public double getSumOfDeductions() {
        return sumOfDeductions;
    }

    public void setSumOfDeductions(double sumOfDeductions) {
        this.sumOfDeductions = sumOfDeductions;
    }

    public double getTotalNONSORAmount() {
        return totalNONSORAmount;
    }

    public void setTotalNONSORAmount(double totalNONSORAmount) {
        this.totalNONSORAmount = totalNONSORAmount;
    }

    public double getUptoDateGrossAmountExcludingNONSOR() {
        return uptoDateGrossAmountExcludingNONSOR;
    }

    public void setUptoDateGrossAmountExcludingNONSOR(double uptoDateGrossAmountExcludingNONSOR) {
        this.uptoDateGrossAmountExcludingNONSOR = uptoDateGrossAmountExcludingNONSOR;
    }

    public boolean isHaveNONSORBOQS() {
        return haveNONSORBOQS;
    }

    public void setHaveNONSORBOQS(boolean haveNONSORBOQS) {
        this.haveNONSORBOQS = haveNONSORBOQS;
    }

    public boolean isWorkSlipApprovalProcessCompleted() {
        return workSlipApprovalProcessCompleted;
    }

    public void setWorkSlipApprovalProcessCompleted(boolean workSlipApprovalProcessCompleted) {
        this.workSlipApprovalProcessCompleted = workSlipApprovalProcessCompleted;
    }

    public double getSumOfAdditions() {
        return sumOfAdditions;
    }

    public void setSumOfAdditions(double sumOfAdditions) {
        this.sumOfAdditions = sumOfAdditions;
    }

    public float getTenderPercentage() {
        return tenderPercentage;
    }

    public double getGrossAmount() {
        return grossAmount;
    }

    public double getTenderPercentageAmount() {
        return tenderPercentageAmount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public double getValueOfWorkDone() {
        return valueOfWorkDone;
    }

    public List<BillDetailsEntity> getBillAndAbstractMBEntities() {
        return billAndAbstractMBEntities;
    }

    public List<BillTaxDeductionEntity> getBillTaxOrDeductionEntities() {
        return billTaxOrDeductionEntities;
    }

    public List<BillDetailsEntity> getBillGeneratedQuantities() {
        return billGeneratedQuantities;
    }
}
