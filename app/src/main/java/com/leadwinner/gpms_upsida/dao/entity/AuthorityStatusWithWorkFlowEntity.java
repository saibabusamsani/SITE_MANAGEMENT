package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 10/7/2017.
 */
public class AuthorityStatusWithWorkFlowEntity {

    private boolean hasAuthorities;

    private boolean hasApprove;
    private boolean hasForward;
    private boolean hasRevert;
    private boolean hasRecall;
    private boolean hasNonRelevent;
    private boolean hasReject;
    private boolean hasScrutinized;
    private boolean hasChecked;
    private ModeOfAllotmentDetailsEntity modeOfAllotmentDetails;
    private List<WorkFlowStatusEntity> workFlow;
    private boolean approvalStatus;
    private List<DesignationEntity> modeOfAllotements;
    private boolean hasRecords;
    private boolean hasSchemeWiseRec;
    private boolean hasScheme;
    private String message;
    private byte badgeType;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public byte getBadgeType() {
        return badgeType;
    }

    public void setBadgeType(byte badgeType) {
        this.badgeType = badgeType;
    }

    public ModeOfAllotmentDetailsEntity getModeOfAllotmentDetails() {
        return modeOfAllotmentDetails;
    }

    public void setModeOfAllotmentDetails(ModeOfAllotmentDetailsEntity modeOfAllotmentDetails) {
        this.modeOfAllotmentDetails = modeOfAllotmentDetails;
    }

    public boolean isHasChecked() {
        return hasChecked;
    }

    public void setHasChecked(boolean hasChecked) {
        this.hasChecked = hasChecked;
    }

    public boolean isHasScrutinized() {
        return hasScrutinized;
    }

    public void setHasScrutinized(boolean hasScrutinized) {
        this.hasScrutinized = hasScrutinized;
    }

    public boolean isHasNonRelevent() {
        return hasNonRelevent;
    }

    public void setHasNonRelevent(boolean hasNonRelevent) {
        this.hasNonRelevent = hasNonRelevent;
    }

    public boolean isHasReject() {
        return hasReject;
    }

    public void setHasReject(boolean hasReject) {
        this.hasReject = hasReject;
    }

    public boolean isHasApprove() {
        return hasApprove;
    }

    public void setHasApprove(boolean hasApprove) {
        this.hasApprove = hasApprove;
    }

    public boolean isHasForward() {
        return hasForward;
    }

    public void setHasForward(boolean hasForward) {
        this.hasForward = hasForward;
    }

    public boolean isHasRevert() {
        return hasRevert;
    }

    public void setHasRevert(boolean hasRevert) {
        this.hasRevert = hasRevert;
    }

    public boolean isHasRecall() {
        return hasRecall;
    }

    public void setHasRecall(boolean hasRecall) {
        this.hasRecall = hasRecall;
    }

    public boolean isHasAuthorities() {
        return hasAuthorities;
    }

    public void setHasAuthorities(boolean hasAuthorities) {
        this.hasAuthorities = hasAuthorities;
    }

    public List<WorkFlowStatusEntity> getWorkFlow() {
        return workFlow;
    }

    public void setWorkFlow(List<WorkFlowStatusEntity> workFlow) {
        this.workFlow = workFlow;
    }

    public boolean isApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(boolean approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public List<DesignationEntity> getModeOfAllotements() {
        return modeOfAllotements;
    }

    public void setModeOfAllotements(List<DesignationEntity> modeOfAllotements) {
        this.modeOfAllotements = modeOfAllotements;
    }

    public boolean isHasRecords() {
        return hasRecords;
    }

    public void setHasRecords(boolean hasRecords) {
        this.hasRecords = hasRecords;
    }

    public boolean isHasSchemeWiseRec() {
        return hasSchemeWiseRec;
    }

    public void setHasSchemeWiseRec(boolean hasSchemeWiseRec) {
        this.hasSchemeWiseRec = hasSchemeWiseRec;
    }

    public boolean isHasScheme() {
        return hasScheme;
    }

    public void setHasScheme(boolean hasScheme) {
        this.hasScheme = hasScheme;
    }

    @Override
    public String toString() {
        return "AuthorityStatusWithWorkFlowEntity{" +
                "hasAuthorities=" + hasAuthorities +
                ", hasApprove=" + hasApprove +
                ", hasForward=" + hasForward +
                ", hasRevert=" + hasRevert +
                ", hasRecall=" + hasRecall +
                ", hasNonRelevent=" + hasNonRelevent +
                ", hasReject=" + hasReject +
                ", hasScrutinized=" + hasScrutinized +
                ", hasChecked=" + hasChecked +
                ", approvalStatus=" + approvalStatus +
                ", hasRecords=" + hasRecords +
                ", hasSchemeWiseRec=" + hasSchemeWiseRec +
                ", hasScheme=" + hasScheme +
                ", modeOfAllotmentDetails=" + modeOfAllotmentDetails +
                ", workFlow=" + workFlow +
                ", modeOfAllotements=" + modeOfAllotements +
                '}';
    }
}
