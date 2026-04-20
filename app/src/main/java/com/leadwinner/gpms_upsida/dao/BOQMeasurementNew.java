package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class BOQMeasurementNew implements BaseColumns {

    public static final String TABLE_NAME = "boqMeasurement";

    public static final String MBOOK_RECORDING_ID = "mbookRecordingId";

    public static final String BOQ_MEASUREMENT_ID = "boqMeasurementId";

    public static final String BOQ_ID = "boqId";

    public static final String MEASURED_QUANTITY = "measuredQuantity";

    public static final String DEVIATIONS_ADDITION = "deviationsAddition";

    public static final String DEVIATIONS_DEDUCTION = "deviationsDeduction";

    //for check measurement
    public static final String BOQ_ITEM_NUMBER = "boqItemNumber";

    public static final String ALIAS_NAME = "aliasName";

    public static final String IS_NEW_BOQ = "isNewBOQ";

    public static final String UOM_ID = "uomId";

    public static final String UOM_NAME = "uomName";

    public static final String BOQ_ITEM_DESCRIPTION = "boqItemDescription";

    public static final String SNO = "serialNo";

    //for new boq created in mobile
    public static final String REFERENCE_NUMBER = "referenceNumber";

    public static final String MILESTONE_NUMBER = "milestoneNumber";

    public static final String TEMP_EXECUTED_QUANTITY = "tempExecutedQuantity";
    public static final String CHECK_MEASURED_PER_CAL = "checkedPercentage";

}
