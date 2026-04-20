package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class PartialMeasurementNew implements BaseColumns {

    public static final String TABLE_NAME = "partialMeasurement";

    public static final String MEASUREMENT_ID = "measurementId";

    public static final String ID = "id";

    public static final String BOQ_MEASUREMENT_ID = "boqMeasurementId";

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

    public static final String COLOR_CODE_REF_NUM = "colorCodeRefNumber";

    public static final String COLOR_CODING = "colorCoding";

    public static final String IS_NEW_RECORD = "isNewRecord";

    public static final String HAS_COMMENTS = "hasComments";

    public static final String IS_CHECKED_FOR_PERCENTAGE = "isCheckedForPercentage";

    public static final String L_EXPRESSION =  "lexpression";

    public static final String W_EXPRESSION =  "wexpression";

    public static final String H_EXPRESSION =  "hexpression";

    public static final String C_EXPRESSION =  "cexpression";

    public static final String N_EXPRESSION =  "nexpression";

    public static final String COEFFICIENT =  "coefficient";

    public static final String IS_DEVIATION =  "isDeviation";

}
