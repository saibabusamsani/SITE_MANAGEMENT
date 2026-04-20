package com.leadwinner.gpms_upsida.models;

import androidx.annotation.NonNull;

public class EnumUtils {
    /**
     * The enum Migration stages.
     */
    public enum MigrationStages {
        ESTIMATION,
        DETAILED_ESTIMATION,
        PROCUREMENT,
        WORK_ORDER,
        FINAL_STAGE;
        @NonNull
        @Override
        public String toString() {
            return name();
        }
    }
    /**
     * The enum Work order status.
     */
    public enum WorkOrderStatus {
        COMPLETED,
        INITIALIZED,
        TO_BE_STARTED,
        ON_HOLD,
        IN_PROGRESS,
        TERMINATED;

        @Override
        public String toString() {
            return super.toString();
        }
    }


}
