package com.leadwinner.gpms_upsida.dao.entity;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

    @Entity(tableName = "mbookHierarcy")
    public class MBookHierarchyRoomEntity {

        @PrimaryKey(autoGenerate = true)
        private int id;

        private String workOrderId;

        private String employeeDesignationId;

        private int hierarchyLevel;

        private String mbookReferenceNumber;

        private int hierarchyOrder;

        // Getters and Setters
        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getWorkOrderId() {
            return workOrderId;
        }

        public void setWorkOrderId(String workOrderId) {
            this.workOrderId = workOrderId;
        }

        public String getEmployeeDesignationId() {
            return employeeDesignationId;
        }

        public void setEmployeeDesignationId(String employeeDesignationId) {
            this.employeeDesignationId = employeeDesignationId;
        }

        public int getHierarchyLevel() {
            return hierarchyLevel;
        }

        public void setHierarchyLevel(int hierarchyLevel) {
            this.hierarchyLevel = hierarchyLevel;
        }

        public String getMbookReferenceNumber() {
            return mbookReferenceNumber;
        }

        public void setMbookReferenceNumber(String mbookReferenceNumber) {
            this.mbookReferenceNumber = mbookReferenceNumber;
        }

        public int getHierarchyOrder() {
            return hierarchyOrder;
        }

        public void setHierarchyOrder(int hierarchyOrder) {
            this.hierarchyOrder = hierarchyOrder;
        }
    }


