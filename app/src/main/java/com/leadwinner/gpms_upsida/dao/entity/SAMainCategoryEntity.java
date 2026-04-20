package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 7/04/2018.
 */

public class SAMainCategoryEntity {

    private String mainCategory;
    private int count;
    private double remainingAmount;
    private double approvedAmount;
    private double executedAmount;
    private int intialized;
    private int notStarted;
    private int inprogress;
    private int onhold;

    public void setIntialized(int intialized) {
        this.intialized = intialized;
    }

    public void setNotStarted(int notStarted) {
        this.notStarted = notStarted;
    }

    public void setInprogress(int inprogress) {
        this.inprogress = inprogress;
    }

    public void setOnhold(int onhold) {
        this.onhold = onhold;
    }

    public void setCompleted(int completed) {
        this.completed = completed;
    }

    private int completed;
    private String percentage;
    private String name;

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public double getRemainingAmount() {
        return remainingAmount;
    }

    public void setRemainingAmount(double remainingAmount) {
        this.remainingAmount = remainingAmount;
    }

    public double getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(double approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public double getExecutedAmount() {
        return executedAmount;
    }

    public void setExecutedAmount(double executedAmount) {
        this.executedAmount = executedAmount;
    }

    public String getPercentage() {
        return percentage;
    }

    public void setPercentage(String percentage) {
        this.percentage = percentage;
    }

    public int getIntialized() {
        return intialized;
    }

    public int getNotStarted() {
        return notStarted;
    }

    public int getInprogress() {
        return inprogress;
    }

    public int getOnhold() {
        return onhold;
    }

    public int getCompleted() {
        return completed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "SAMainCategoryEntity{" +
                "mainCategory='" + mainCategory + '\'' +
                ", count=" + count +
                ", remainingAmount=" + remainingAmount +
                ", approvedAmount=" + approvedAmount +
                ", executedAmount=" + executedAmount +
                ", intialized=" + intialized +
                ", notStarted=" + notStarted +
                ", inprogress=" + inprogress +
                ", onhold=" + onhold +
                ", completed=" + completed +
                ", percentage='" + percentage + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
