package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class PartialAdhocBOQMeasurementNew implements BaseColumns {

    public static final String TABLE_NAME = "partialAdhocBOQMeasurement";

    public static final String ID = "_id";

    public static final String MBOOK_RECORDING_ID = "mbookRecordingId";

    public static final String BOQ_MEASUREMENT_ID = "boqMeasurementId";

    public static final String BOQ_ID = "boqId";

    public static final String BOQ_NAME = "boqName";

    public static final String UOM_ID = "uomId";

    public static final String MEASURED_QUANTITY = "measuredQuantity";

    public static final String DEVIATIONS_ADDITION = "deviationsAddition";

    public static final String DEVIATIONS_DEDUCTION = "deviationsDeduction";

    public static final String UOM_NAME = "uomName";

}
