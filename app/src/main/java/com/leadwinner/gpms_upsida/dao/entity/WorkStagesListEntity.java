package com.leadwinner.gpms_upsida.dao.entity;

public class WorkStagesListEntity {

    private String deNextApproverDesignation;

    private String deNextApproverName;

    private boolean isAdminSanctioned;

    private boolean isAdminSanctionedWork;

    private boolean isFinancialBidStageCompleted;

    private boolean isProcurementCreated;
    private boolean isNitCompleted;
    private boolean isInPrincipleWorkApproved;
    private boolean isSentForFinancialBidApproval;
    private boolean isSentForTechnicalEvalutionApproval;
    private boolean isTechnicalEvalutionStageCompleted;
    private boolean isTechnicalSanctioned;
    private boolean isPreliminaryEstimate;
    private String mainCategory;
    private String procurementNextApproverDesignation;
    private String procurementNextApproverName;
    private String scheme;
    private String status;
    private int type;
    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;
    private String workName;
    private String nextApproverToGenerateProcurementEmployeeName;
    private String nextApproverToGenerateProcurementDesignation;
    private String loaCreatedByEmployeeName;
    private String loaCreatedByDesignation;
    private boolean isSentForNominationApproval;
    private boolean isEstimationApproved;
    private boolean hasRecallHistory;
    private boolean isLOAApproved;
    public boolean isWoApproved() {
        return isWOApproved;
    }

    public void setWoApproved(boolean woApproved) {
        isWOApproved = woApproved;
    }

    private boolean isWOApproved;
    private boolean isInceptionApproved;

    public boolean isNitCompleted() {
        return isNitCompleted;
    }

    public void setNitCompleted(boolean nitCompleted) {
        isNitCompleted = nitCompleted;
    }

    public boolean isInPrincipleWorkApproved() {
        return isInPrincipleWorkApproved;
    }

    public void setInPrincipleWorkApproved(boolean inPrincipleWorkApproved) {
        isInPrincipleWorkApproved = inPrincipleWorkApproved;
    }

    public boolean isPreliminaryEstimate() {
        return isPreliminaryEstimate;
    }

    public void setPreliminaryEstimate(boolean preliminaryEstimate) {
        isPreliminaryEstimate = preliminaryEstimate;
    }

    public boolean isAdminSanctionedWork() {
        return isAdminSanctionedWork;
    }

    public void setAdminSanctionedWork(boolean adminSanctionedWork) {
        isAdminSanctionedWork = adminSanctionedWork;
    }

    public boolean isEstimationApproved() {
        return isEstimationApproved;
    }

    public void setEstimationApproved(boolean estimationApproved) {
        isEstimationApproved = estimationApproved;
    }

    public boolean isLOAApproved() {
        return isLOAApproved;
    }

    public void setLOAApproved(boolean LOAApproved) {
        isLOAApproved = LOAApproved;
    }

    public String getDeNextApproverDesignation() {
        return deNextApproverDesignation;
    }

    public void setDeNextApproverDesignation(String deNextApproverDesignation) {
        this.deNextApproverDesignation = deNextApproverDesignation;
    }

    public String getDeNextApproverName() {
        return deNextApproverName;
    }

    public void setDeNextApproverName(String deNextApproverName) {
        this.deNextApproverName = deNextApproverName;
    }

    public boolean isAdminSanctioned() {
        return isAdminSanctioned;
    }

    public void setAdminSanctioned(boolean adminSanctioned) {
        isAdminSanctioned = adminSanctioned;
    }

    public boolean isFinancialBidStageCompleted() {
        return isFinancialBidStageCompleted;
    }

    public void setFinancialBidStageCompleted(boolean financialBidStageCompleted) {
        isFinancialBidStageCompleted = financialBidStageCompleted;
    }

    public boolean isProcurementCreated() {
        return isProcurementCreated;
    }

    public void setProcurementCreated(boolean procurementCreated) {
        isProcurementCreated = procurementCreated;
    }

    public boolean isSentForFinancialBidApproval() {
        return isSentForFinancialBidApproval;
    }

    public void setSentForFinancialBidApproval(boolean sentForFinancialBidApproval) {
        isSentForFinancialBidApproval = sentForFinancialBidApproval;
    }

    public boolean isSentForTechnicalEvalutionApproval() {
        return isSentForTechnicalEvalutionApproval;
    }

    public void setSentForTechnicalEvalutionApproval(boolean sentForTechnicalEvalutionApproval) {
        isSentForTechnicalEvalutionApproval = sentForTechnicalEvalutionApproval;
    }

    public boolean isTechnicalEvalutionStageCompleted() {
        return isTechnicalEvalutionStageCompleted;
    }

    public void setTechnicalEvalutionStageCompleted(boolean technicalEvalutionStageCompleted) {
        isTechnicalEvalutionStageCompleted = technicalEvalutionStageCompleted;
    }

    public boolean isTechnicalSanctioned() {
        return isTechnicalSanctioned;
    }

    public void setTechnicalSanctioned(boolean technicalSanctioned) {
        isTechnicalSanctioned = technicalSanctioned;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public String getProcurementNextApproverDesignation() {
        return procurementNextApproverDesignation;
    }

    public void setProcurementNextApproverDesignation(String procurementNextApproverDesignation) {
        this.procurementNextApproverDesignation = procurementNextApproverDesignation;
    }

    public String getProcurementNextApproverName() {
        return procurementNextApproverName;
    }

    public void setProcurementNextApproverName(String procurementNextApproverName) {
        this.procurementNextApproverName = procurementNextApproverName;
    }

    public String getScheme() {
        return scheme;
    }

    public void setScheme(String scheme) {
        this.scheme = scheme;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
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

    public String getNextApproverToGenerateProcurementEmployeeName() {
        return nextApproverToGenerateProcurementEmployeeName;
    }

    public void setNextApproverToGenerateProcurementEmployeeName(String nextApproverToGenerateProcurementEmployeeName) {
        this.nextApproverToGenerateProcurementEmployeeName = nextApproverToGenerateProcurementEmployeeName;
    }

    public String getNextApproverToGenerateProcurementDesignation() {
        return nextApproverToGenerateProcurementDesignation;
    }

    public void setNextApproverToGenerateProcurementDesignation(String nextApproverToGenerateProcurementDesignation) {
        this.nextApproverToGenerateProcurementDesignation = nextApproverToGenerateProcurementDesignation;
    }

    public String getLoaCreatedByEmployeeName() {
        return loaCreatedByEmployeeName;
    }

    public void setLoaCreatedByEmployeeName(String loaCreatedByEmployeeName) {
        this.loaCreatedByEmployeeName = loaCreatedByEmployeeName;
    }

    public String getLoaCreatedByDesignation() {
        return loaCreatedByDesignation;
    }

    public void setLoaCreatedByDesignation(String loaCreatedByDesignation) {
        this.loaCreatedByDesignation = loaCreatedByDesignation;
    }

    public boolean isSentForNominationApproval() {
        return isSentForNominationApproval;
    }

    public void setSentForNominationApproval(boolean sentForNominationApproval) {
        isSentForNominationApproval = sentForNominationApproval;
    }

    public boolean isHasRecallHistory() {
        return hasRecallHistory;
    }

    public boolean isInceptionApproved() {
        return isInceptionApproved;
    }

    public void setInceptionApproved(boolean inceptionApproved) {
        isInceptionApproved = inceptionApproved;
    }

    @Override
    public String toString() {
        return "WorkStagesListEntity{" +
                "deNextApproverDesignation='" + deNextApproverDesignation + '\'' +
                ", deNextApproverName='" + deNextApproverName + '\'' +
                ", isAdminSanctioned=" + isAdminSanctioned +
                ", isFinancialBidStageCompleted=" + isFinancialBidStageCompleted +
                ", isProcurementCreated=" + isProcurementCreated +
                ", isSentForFinancialBidApproval=" + isSentForFinancialBidApproval +
                ", isSentForTechnicalEvalutionApproval=" + isSentForTechnicalEvalutionApproval +
                ", isTechnicalEvalutionStageCompleted=" + isTechnicalEvalutionStageCompleted +
                ", isTechnicalSanctioned=" + isTechnicalSanctioned +
                ", mainCategory='" + mainCategory + '\'' +
                ", procurementNextApproverDesignation='" + procurementNextApproverDesignation + '\'' +
                ", procurementNextApproverName='" + procurementNextApproverName + '\'' +
                ", scheme='" + scheme + '\'' +
                ", status='" + status + '\'' +
                ", type=" + type +
                ", winCode='" + winCode + '\'' +
                ", workName='" + workName + '\'' +
                ", nextApproverToGenerateProcurementEmployeeName='" + nextApproverToGenerateProcurementEmployeeName + '\'' +
                ", nextApproverToGenerateProcurementDesignation='" + nextApproverToGenerateProcurementDesignation + '\'' +
                ", loaCreatedByEmployeeName='" + loaCreatedByEmployeeName + '\'' +
                ", loaCreatedByDesignation='" + loaCreatedByDesignation + '\'' +
                '}';
    }
}
