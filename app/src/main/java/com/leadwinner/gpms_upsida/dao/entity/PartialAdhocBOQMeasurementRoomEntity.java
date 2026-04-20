package com.leadwinner.gpms_upsida.dao.entity;


    import androidx.room.Entity;
import androidx.room.PrimaryKey;

    @Entity(tableName = "partialAdhocBOQMeasurement")
    public class PartialAdhocBOQMeasurementRoomEntity {

        @PrimaryKey(autoGenerate = true)
        private int id;

        private String boqMeasurementId;

        private String mbookRecordingId;

        private String boqId;

        private String boqName;

        private int uomId;

        private double measuredQuantity;

        private double deviationsAddition;

        private double deviationsDeduction;

        private String uomName;

        // Getters and Setters
        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getBoqMeasurementId() {
            return boqMeasurementId;
        }

        public void setBoqMeasurementId(String boqMeasurementId) {
            this.boqMeasurementId = boqMeasurementId;
        }

        public String getMbookRecordingId() {
            return mbookRecordingId;
        }

        public void setMbookRecordingId(String mbookRecordingId) {
            this.mbookRecordingId = mbookRecordingId;
        }

        public String getBoqId() {
            return boqId;
        }

        public void setBoqId(String boqId) {
            this.boqId = boqId;
        }

        public String getBoqName() {
            return boqName;
        }

        public void setBoqName(String boqName) {
            this.boqName = boqName;
        }

        public int getUomId() {
            return uomId;
        }

        public void setUomId(int uomId) {
            this.uomId = uomId;
        }

        public double getMeasuredQuantity() {
            return  measuredQuantity;
        }

        public void setMeasuredQuantity(double measuredQuantity) {
            this.measuredQuantity = measuredQuantity;
        }

        public double getDeviationsAddition() {
            return  deviationsAddition;
        }

        public void setDeviationsAddition(double deviationsAddition) {
            this.deviationsAddition = deviationsAddition;
        }

        public double getDeviationsDeduction() {
            return deviationsDeduction;
        }

        public void setDeviationsDeduction(double deviationsDeduction) {
            this.deviationsDeduction = deviationsDeduction;
        }

        public String getUomName() {
            return uomName;
        }

        public void setUomName(String uomName) {
            this.uomName = uomName;
        }
    }


