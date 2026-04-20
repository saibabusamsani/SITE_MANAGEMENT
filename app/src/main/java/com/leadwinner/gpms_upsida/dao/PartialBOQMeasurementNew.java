package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class PartialBOQMeasurementNew implements BaseColumns {

    public static final String TABLE_NAME = "partialBOQMeasurement";

    public static final String MBOOK_RECORDING_ID = "mbookRecordingId";

    public static final String ID = "id";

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

    public static final String IS_MEASURED = "isMeasured";

    public static final String SNO = "serialNo";

    public static final String REFERENCE_NUMBER = "referenceNumber";

    public static final String MILESTONE_NUMBER = "milestoneNumber";

    public static final String CHECKED_PERCENTAGE = "checkedPercentage";

    public static final String UNITS = "units";

    public static final String APPROVED_QUANTITY = "approvedQuantity";

}
