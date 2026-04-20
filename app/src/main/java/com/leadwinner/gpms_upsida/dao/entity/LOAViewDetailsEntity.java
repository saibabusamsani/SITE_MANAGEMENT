package com.leadwinner.gpms_upsida.dao.entity;

/**
 * The type Loa view details entity.
 */
public class LOAViewDetailsEntity {

    private double agreementAmount;

    private String mobileNumber;

    private String contractorName;

    private String winCode;

    private String fundCode;

    private String ulbName;

    private double emdAmount;

    private String department;

    private String contractorAddress;

    private double estimatedContractValue;

    private String workName;

    private float tenderPercentage;

    private String fundName;

    private double estimatedAmount;

    private String agreementAmountInWords;

    private String loaNumber;


    /**
     * Gets work order number.
     *
     * @return the work order number
     */
    public String getWorkOrderNumber() {
        return workOrderNumber;
    }

    /**
     * Sets work order number.
     *
     * @param workOrderNumber the work order number
     */
    public void setWorkOrderNumber(String workOrderNumber) {
        this.workOrderNumber = workOrderNumber;
    }

    public boolean isWOApproved() {
        return isWOApproved;
    }

    private boolean isWOApproved;
    private String workOrderNumber;

    private String adminSanctionNumber;

    private String nitNumber;

    private long nitDate;

    private long tenderDate;

    private String tenderNumber;

    private long loaDate;

    public String getLoaDateComment() {
        return loaDateComment;
    }

    private String loaDateComment;

    /**
     * Gets wo date comment.
     *
     * @return the wo date comment
     */
    public String getWoDateComment() {
        return woDateComment;
    }

    /**
     * Sets wo date comment.
     *
     * @param woDateComment the wo date comment
     */
    public void setWoDateComment(String woDateComment) {
        this.woDateComment = woDateComment;
    }

    private String woDateComment;

    private String loaSignature;

    /**
     * Gets wo signature.
     *
     * @return the wo signature
     */
    public String getWoSignature() {
        return workOrderSignature;
    }

    /**
     * Sets wo signature.
     *
     * @param woSignature the wo signature
     */
    public void setWoSignature(String woSignature) {
        this.workOrderSignature = woSignature;
    }

    private String workOrderSignature;

    private String loaCreatedByName;

    private String loaCreatedByDesignationName;

    private double corpusFundAmount;

    private String loaDescription;
    private String nextApproverEmployeeId;
    private String comments;
    private String status;
    private String type;
	private boolean isLOAApproved;
	private int loaTemplateId;

    /**
     * Gets wo template id.
     *
     * @return the wo template id
     */
    public Integer getWoTemplateId() {
        return woTemplateId;
    }

    /**
     * Sets wo template id.
     *
     * @param woTemplateId the wo template id
     */
    public void setWoTemplateId(Integer woTemplateId) {
        this.woTemplateId = woTemplateId;
    }

    private Integer woTemplateId;
    private long workOrderDate;
    private String workOrderFileName;

    /**
     * Gets work order date.
     *
     * @return the work order date
     */
    public long getWorkOrderDate() {
        return workOrderDate;
    }

    /**
     * Sets work order date.
     *
     * @param workOrderDate the work order date
     */
    public void setWorkOrderDate(long workOrderDate) {
        this.workOrderDate = workOrderDate;
    }

    /**
     * Gets work order signature.
     *
     * @return the work order signature
     */
    public String getWorkOrderSignature() {
        return workOrderSignature;
    }

    /**
     * Sets work order signature.
     *
     * @param workOrderSignature the work order signature
     */
    public void setWorkOrderSignature(String workOrderSignature) {
        this.workOrderSignature = workOrderSignature;
    }

    /**
     * Gets work order file name.
     *
     * @return the work order file name
     */
    public String getWorkOrderFileName() {
        return workOrderFileName;
    }

    /**
     * Sets work order file name.
     *
     * @param workOrderFileName the work order file name
     */
    public void setWorkOrderFileName(String workOrderFileName) {
        this.workOrderFileName = workOrderFileName;
    }

    /**
     * Gets work order description.
     *
     * @return the work order description
     */
    public String getWorkOrderDescription() {
        return workOrderDescription;
    }

    /**
     * Sets work order description.
     *
     * @param workOrderDescription the work order description
     */
    public void setWorkOrderDescription(String workOrderDescription) {
        this.workOrderDescription = workOrderDescription;
    }

    private String workOrderDescription;
    private String loaTemplateName;

    /**
     * Gets loa template name.
     *
     * @return the loa template name
     */
    public String getLoaTemplateName() {
        return loaTemplateName;
    }

    /**
     * Sets loa template name.
     *
     * @param loaTemplateName the loa template name
     */
    public void setLoaTemplateName(String loaTemplateName) {
        this.loaTemplateName = loaTemplateName;
    }

    /**
     * Gets loa template id.
     *
     * @return the loa template id
     */
    public int getLoaTemplateId() {
        return loaTemplateId;
    }

    /**
     * Sets loa template id.
     *
     * @param loaTemplateId the loa template id
     */
    public void setLoaTemplateId(int loaTemplateId) {
        this.loaTemplateId = loaTemplateId;
    }

    /**
     * Is loa approved boolean.
     *
     * @return the boolean
     */
    public boolean isLOAApproved() {
        return isLOAApproved;
    }

    /**
     * Sets loa approved.
     *
     * @param LOAApproved the loa approved
     */
    public void setLOAApproved(boolean LOAApproved) {
        isLOAApproved = LOAApproved;
    }


    /**
     * Gets loa description.
     *
     * @return the loa description
     */
    public String getLoaDescription() {
        return loaDescription;
    }

    /**
     * Sets loa description.
     *
     * @param loaDescription the loa description
     */
    public void setLoaDescription(String loaDescription) {
        this.loaDescription = loaDescription;
    }

    /**
     * Gets corpus fund amount.
     *
     * @return the corpus fund amount
     */
    public Double getCorpusFundAmount() {
        return corpusFundAmount;
    }

    /**
     * Sets corpus fund amount.
     *
     * @param corpusFundAmount the corpus fund amount
     */
    public void setCorpusFundAmount(Double corpusFundAmount) {
        this.corpusFundAmount = corpusFundAmount;
    }

    /**
     * Gets next approver employee id.
     *
     * @return the next approver employee id
     */
    public String getNextApproverEmployeeId() {
        return nextApproverEmployeeId;
    }

    /**
     * Sets next approver employee id.
     *
     * @param nextApproverEmployeeId the next approver employee id
     */
    public void setNextApproverEmployeeId(String nextApproverEmployeeId) {
        this.nextApproverEmployeeId = nextApproverEmployeeId;
    }

    /**
     * Gets comments.
     *
     * @return the comments
     */
    public String getComments() {
        return comments;
    }

    /**
     * Sets comments.
     *
     * @param comments the comments
     */
    public void setComments(String comments) {
        this.comments = comments;
    }

    /**
     * Gets status.
     *
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets status.
     *
     * @param status the status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets type.
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets type.
     *
     * @param type the type
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets agreement amount.
     *
     * @return the agreement amount
     */
    public double getAgreementAmount() {
        return agreementAmount;
    }

    /**
     * Gets mobile number.
     *
     * @return the mobile number
     */
    public String getMobileNumber() {
        return mobileNumber;
    }

    /**
     * Gets contractor name.
     *
     * @return the contractor name
     */
    public String getContractorName() {
        return contractorName;
    }

    /**
     * Gets win code.
     *
     * @return the win code
     */
    public String getWinCode() {
        return winCode;
    }

    /**
     * Sets win code.
     *
     * @param winCode the win code
     */
    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    /**
     * Gets fund code.
     *
     * @return the fund code
     */
    public String getFundCode() {
        return fundCode;
    }

    /**
     * Gets ulb name.
     *
     * @return the ulb name
     */
    public String getUlbName() {
        return ulbName;
    }

    /**
     * Gets emd amount.
     *
     * @return the emd amount
     */
    public double getEmdAmount() {
        return emdAmount;
    }

    /**
     * Gets department.
     *
     * @return the department
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Gets contractor address.
     *
     * @return the contractor address
     */
    public String getContractorAddress() {
        return contractorAddress;
    }

    /**
     * Gets estimated contract value.
     *
     * @return the estimated contract value
     */
    public double getEstimatedContractValue() {
        return estimatedContractValue;
    }

    /**
     * Gets work name.
     *
     * @return the work name
     */
    public String getWorkName() {
        return workName;
    }

    /**
     * Gets tender percentage.
     *
     * @return the tender percentage
     */
    public float getTenderPercentage() {
        return tenderPercentage;
    }

    /**
     * Gets fund name.
     *
     * @return the fund name
     */
    public String getFundName() {
        return fundName;
    }

    /**
     * Gets estimated amount.
     *
     * @return the estimated amount
     */
    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    /**
     * Gets agreement amount in words.
     *
     * @return the agreement amount in words
     */
    public String getAgreementAmountInWords() {
        return agreementAmountInWords;
    }

    /**
     * Gets loa number.
     *
     * @return the loa number
     */
    public String getLoaNumber() {
        return loaNumber;
    }

    /**
     * Sets loa number.
     *
     * @param loaNumber the loa number
     */
    public void setLoaNumber(String loaNumber) {
        this.loaNumber = loaNumber;
    }

    /**
     * Gets admin sanction number.
     *
     * @return the admin sanction number
     */
    public String getAdminSanctionNumber() {
        return adminSanctionNumber;
    }

    /**
     * Gets nit number.
     *
     * @return the nit number
     */
    public String getNitNumber() {
        return nitNumber;
    }

    /**
     * Gets nit date.
     *
     * @return the nit date
     */
    public long getNitDate() {
        return nitDate;
    }

    /**
     * Gets tender date.
     *
     * @return the tender date
     */
    public long getTenderDate() {
        return tenderDate;
    }

    /**
     * Gets tender number.
     *
     * @return the tender number
     */
    public String getTenderNumber() {
        return tenderNumber;
    }

    /**
     * Sets loa date comment.
     *
     * @param loaDateComment the loa date comment
     */
    public void setLoaDateComment(String loaDateComment) {
        this.loaDateComment = loaDateComment;
    }

    /**
     * Gets loa signature.
     *
     * @return the loa signature
     */
    public String getLoaSignature() {
        return loaSignature;
    }

    /**
     * Sets loa signature.
     *
     * @param loaSignature the loa signature
     */
    public void setLoaSignature(String loaSignature) {
        this.loaSignature = loaSignature;
    }

    /**
     * Gets loa date.
     *
     * @return the loa date
     */
    public long getLoaDate() {
        return loaDate;
    }

    /**
     * Sets loa date.
     *
     * @param loaDate the loa date
     */
    public void setLoaDate(long loaDate) {
        this.loaDate = loaDate;
    }

    /**
     * Gets loa created by name.
     *
     * @return the loa created by name
     */
    public String getLoaCreatedByName() {
        return loaCreatedByName;
    }

    /**
     * Sets loa created by name.
     *
     * @param loaCreatedByName the loa created by name
     */
    public void setLoaCreatedByName(String loaCreatedByName) {
        this.loaCreatedByName = loaCreatedByName;
    }

    /**
     * Gets loa created by designation name.
     *
     * @return the loa created by designation name
     */
    public String getLoaCreatedByDesignationName() {
        return loaCreatedByDesignationName;
    }

    /**
     * Sets loa created by designation name.
     *
     * @param loaCreatedByDesignationName the loa created by designation name
     */
    public void setLoaCreatedByDesignationName(String loaCreatedByDesignationName) {
        this.loaCreatedByDesignationName = loaCreatedByDesignationName;
    }

    @Override
    public String toString() {
        return "LOAViewDetailsEntity{" +
                "agreementAmount=" + agreementAmount +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", contractorName='" + contractorName + '\'' +
                ", winCode='" + winCode + '\'' +
                ", fundCode='" + fundCode + '\'' +
                ", ulbName='" + ulbName + '\'' +
                ", emdAmount=" + emdAmount +
                ", department='" + department + '\'' +
                ", contractorAddress='" + contractorAddress + '\'' +
                ", estimatedContractValue=" + estimatedContractValue +
                ", workName='" + workName + '\'' +
                ", tenderPercentage=" + tenderPercentage +
                ", fundName='" + fundName + '\'' +
                ", estimatedAmount=" + estimatedAmount +
                ", agreementAmountInWords='" + agreementAmountInWords + '\'' +
                ", loaNumber='" + loaNumber + '\'' +
                ", adminSanctionNumber='" + adminSanctionNumber + '\'' +
                ", nitNumber='" + nitNumber + '\'' +
                ", nitDate=" + nitDate +
                ", tenderDate=" + tenderDate +
                ", tenderNumber='" + tenderNumber + '\'' +
                ", loaDate=" + loaDate +
                ", loaDateComment='" + loaDateComment + '\'' +
                ", loaSignature='" + loaSignature + '\'' +
                '}';
    }
}
