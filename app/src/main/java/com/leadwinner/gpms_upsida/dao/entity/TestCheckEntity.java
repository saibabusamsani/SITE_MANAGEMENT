package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 7/05/2017.
 */
public class TestCheckEntity implements Serializable {

    private List<MBookRecordingEntity> mbookRecordings;

    private List<String> allMBReferenceNumbers;

    private String engineerSignature;

    private String contractorSignature;

    private long createdAt;

    private String gpsLocation;

    public List<MBookRecordingEntity> getMbookRecordings() {
        return mbookRecordings;
    }

    public void setMbookRecordings(List<MBookRecordingEntity> mbookRecordings) {
        this.mbookRecordings = mbookRecordings;
    }

    public List<String> getAllMBReferenceNumbers() {
        return allMBReferenceNumbers;
    }

    public void setAllMBReferenceNumbers(List<String> allMBReferenceNumbers) {
        this.allMBReferenceNumbers = allMBReferenceNumbers;
    }

    public String getEngineerSignature() {
        return engineerSignature;
    }

    public void setEngineerSignature(String engineerSignature) {
        this.engineerSignature = engineerSignature;
    }

    public String getContractorSignature() {
        return contractorSignature;
    }

    public void setContractorSignature(String contractorSignature) {
        this.contractorSignature = contractorSignature;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "TestCheckEntity{" +
                "mbookRecordings=" + mbookRecordings +
                ", allMBReferenceNumbers=" + allMBReferenceNumbers +
                ", engineerSignature='" + engineerSignature + '\'' +
                ", contractorSignature='" + contractorSignature + '\'' +
                ", createdAt=" + createdAt +
                ", gpsLocation='" + gpsLocation + '\'' +
                '}';
    }
}
