package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class AdhocMeasurementNew implements BaseColumns {

    public static final String TABLE_NAME = "adhocMeasurement";

    public static final String ID = "_id";

    public static final String MEASUREMENT_ID = "measurementId";

    public static final String BOQ_MEASUREMENT_ID = "boqMeasurementId";

    public static final String BOQ_ID = "boqId";

    public static final String CREATED_AT = "createdAt";

    public static final String GPS_LOCATION = "gpsLocation";

    public static final String NUMBERS = "numbers";

    public static final String LENGTH = "length";

    public static final String COUNT = "count";

    public static final String BREADTH = "breadth";

    public static final String DIAMETER = "diameter";

    public static final String HEIGHT = "height";

    public static final String DESCRIPTION = "description";

    public static final String MEASUREMENTS_ORDER = "measurementsOrder";

    public static final String MEASUREMENTS_QUANTITY = "measurementsQuantity";
}
