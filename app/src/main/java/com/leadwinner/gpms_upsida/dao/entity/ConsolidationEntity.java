package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Lopamudra on 30/03/2018.
 */

public class ConsolidationEntity {

    private ContractorSummaryEntity summaryDetails;

    private List<ConsolidationContractorEntity> contractorsExecutionInfo;

    public ContractorSummaryEntity getSummaryDetails() {
        return summaryDetails;
    }

    public List<ConsolidationContractorEntity> getContractorsExecutionInfo() {
        return contractorsExecutionInfo;
    }

    @Override
    public String toString() {
        return "ConsolidationEntity{" +
                "summaryDetails=" + summaryDetails +
                ", contractorsExecutionInfo=" + contractorsExecutionInfo +
                '}';
    }
}
