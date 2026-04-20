package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Chandana Dara on 1/24/2017.
 */
public class TypewiseWorkDetails {

    private String winCode;

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    private String fileNumber;

    private String workName;

    private long createdAt;

    private String employeeName;

    private String designationName;

    private double estimatedAmount;

    private String contractorName;

    private String modeOfAllotment;

    private String id;

    private String status;

    private String mainCategory;

    private float progressPercentage;

    private String estimatedContractValue;

    private float tenderPercentage;

    private double agreementAmount;
    private double workProgressPercentage;

    private String scheme;

    public String getWinCode() {
        return winCode;
    }

    public String getWorkName() {
        return workName;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignationName() {
        return designationName;
    }

    public double getEstimatedAmount() {
        return estimatedAmount;
    }

    public String getContractorName() {
        return contractorName;
    }

    public String getModeOfAllotment() {
        return modeOfAllotment;
    }


    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public float getProgressPercentage() {
        return progressPercentage;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getEstimatedContractValue() {
        return estimatedContractValue;
    }

    public float getTenderPercentage() {
        return tenderPercentage;
    }

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public String getScheme() {
        return scheme;
    }

    public double getWorkProgressPercentage() {
        return workProgressPercentage;
    }

    @Override
    public String toString() {
        return "TypewiseWorkDetails{" +
                "winCode='" + winCode + '\'' +
                ", workName='" + workName + '\'' +
                ", createdAt=" + createdAt +
                ", employeeName='" + employeeName + '\'' +
                ", designationName='" + designationName + '\'' +
                ", estimatedAmount=" + estimatedAmount +
                ", contractorName='" + contractorName + '\'' +
                ", modeOfAllotment='" + modeOfAllotment + '\'' +
                ", id='" + id + '\'' +
                ", status='" + status + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", progressPercentage=" + progressPercentage +
                '}';
    }
}
