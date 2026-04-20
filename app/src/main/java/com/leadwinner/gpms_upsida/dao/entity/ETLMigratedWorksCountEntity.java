package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class ETLMigratedWorksCountEntity {
    private int migratedWorksCriteria;
    private List<UlbListItem> ulbList;
    private int totalWorks;
    private int activeWorks;
    private int detailedEstimationStage;
    private int procurementStage;
    private int workOrderStage;
    private int finalStage;

    public int getMigratedWorksCriteria() {
        return migratedWorksCriteria;
    }

    public void setMigratedWorksCriteria(int migratedWorksCriteria) {
        this.migratedWorksCriteria = migratedWorksCriteria;
    }

    public List<UlbListItem> getUlbList() {
        return ulbList;
    }

    public void setUlbList(List<UlbListItem> ulbList) {
        this.ulbList = ulbList;
    }

    public int getTotalWorks() {
        return totalWorks;
    }

    public void setTotalWorks(int totalWorks) {
        this.totalWorks = totalWorks;
    }

    public int getActiveWorks() {
        return activeWorks;
    }

    public void setActiveWorks(int activeWorks) {
        this.activeWorks = activeWorks;
    }

    public int getDetailedEstimationStage() {
        return detailedEstimationStage;
    }

    public void setDetailedEstimationStage(int detailedEstimationStage) {
        this.detailedEstimationStage = detailedEstimationStage;
    }

    public int getProcurementStage() {
        return procurementStage;
    }

    public void setProcurementStage(int procurementStage) {
        this.procurementStage = procurementStage;
    }

    public int getWorkOrderStage() {
        return workOrderStage;
    }

    public void setWorkOrderStage(int workOrderStage) {
        this.workOrderStage = workOrderStage;
    }

    public int getFinalStage() {
        return finalStage;
    }

    public void setFinalStage(int finalStage) {
        this.finalStage = finalStage;
    }

    @Override
    public String toString() {
        return
                "ETLMigratedWorksCountEntity{" +
                        "migratedWorksCriteria = '" + migratedWorksCriteria + '\'' +
                        ",ulbList = '" + ulbList + '\'' +
                        ",totalWorks = '" + totalWorks + '\'' +
                        ",activeWorks = '" + activeWorks + '\'' +
                        "}";
    }
}