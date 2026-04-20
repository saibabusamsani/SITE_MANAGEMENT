package com.leadwinner.gpms_upsida.dao.entity;

public class SAWorkStagesEntity {
    private int workOrders;
    private int requisitions;
    private int preliminaryEstimate;
    private int iwadone;
    private int readyForLoa;
    private int procurements;
    private int inPrincipalWorkApproval;
    private int inceptions;
    private int detaildEstimations;
    private int tsndone;
    private int retenderworks;
    private int estimations;
    private int adminScantionDone;
    private int loa;

       public int getWorkOrders() {
              return workOrders;
       }

       public void setWorkOrders(int workOrders) {
              this.workOrders = workOrders;
       }

       public int getRequisitions() {
              return requisitions;
       }

       public void setRequisitions(int requisitions) {
              this.requisitions = requisitions;
       }

       public int getPreliminaryEstimate() {
              return preliminaryEstimate;
       }

       public void setPreliminaryEstimate(int preliminaryEstimate) {
              this.preliminaryEstimate = preliminaryEstimate;
       }

       public int getIwadone() {
              return iwadone;
       }

       public void setIwadone(int iwadone) {
              this.iwadone = iwadone;
       }

       public int getReadyForLoa() {
              return readyForLoa;
       }

       public void setReadyForLoa(int readyForLoa) {
              this.readyForLoa = readyForLoa;
       }

       public int getProcurements() {
              return procurements;
       }

       public void setProcurements(int procurements) {
              this.procurements = procurements;
       }

       public int getInPrincipalWorkApproval() {
              return inPrincipalWorkApproval;
       }

       public void setInPrincipalWorkApproval(int inPrincipalWorkApproval) {
              this.inPrincipalWorkApproval = inPrincipalWorkApproval;
       }

       public int getInceptions() {
              return inceptions;
       }

       public void setInceptions(int inceptions) {
              this.inceptions = inceptions;
       }

       public int getDetaildEstimations() {
              return detaildEstimations;
       }

       public void setDetaildEstimations(int detaildEstimations) {
              this.detaildEstimations = detaildEstimations;
       }

       public int getTsndone() {
              return tsndone;
       }

       public void setTsndone(int tsndone) {
              this.tsndone = tsndone;
       }

       public int getRetenderworks() {
              return retenderworks;
       }

       public void setRetenderworks(int retenderworks) {
              this.retenderworks = retenderworks;
       }

       public int getEstimations() {
              return estimations;
       }

       public void setEstimations(int estimations) {
              this.estimations = estimations;
       }

       public int getAdminScantionDone() {
              return adminScantionDone;
       }

       public void setAdminScantionDone(int adminScantionDone) {
              this.adminScantionDone = adminScantionDone;
       }

       public int getLoa() {
              return loa;
       }

       public void setLoa(int loa) {
              this.loa = loa;
       }

       @Override
       public String toString() {
              return "SAWorkStagesEntity{" +
                      "workOrders=" + workOrders +
                      ", requisitions=" + requisitions +
                      ", preliminaryEstimate=" + preliminaryEstimate +
                      ", iwadone=" + iwadone +
                      ", readyForLoa=" + readyForLoa +
                      ", procurements=" + procurements +
                      ", inPrincipalWorkApproval=" + inPrincipalWorkApproval +
                      ", inceptions=" + inceptions +
                      ", detaildEstimations=" + detaildEstimations +
                      ", tsndone=" + tsndone +
                      ", retenderworks=" + retenderworks +
                      ", estimations=" + estimations +
                      ", adminScantionDone=" + adminScantionDone +
                      ", loa=" + loa +
                      '}';
       }
}
