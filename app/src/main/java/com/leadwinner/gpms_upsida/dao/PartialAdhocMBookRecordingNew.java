package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class PartialAdhocMBookRecordingNew implements BaseColumns {

    public static final String TABLE_NAME = "partialAdhocMBookRecording";

    public static final String ID = "_id";

    public static final String WORK_NAME = "workName";

    public static final String RECORDING_DATE = "recordingDate";

    public static final String CREATED_AT = "createdAt";

    public static final String CREATED_BY = "createdBy";

    public static final String EMPLOYEE_ID = "employeeId";

    public static final String GPS_LOCATION = "gpsLocation";

    public static final String COMMENTS = "comments";

    public static final String REFERENCE_NUMBER = "referenceNumber";

    public static final String ENGINEER_SIGNATURE = "engineerSignature";

    public static final String CONTRACTOR_NAME = "contractorName";

    public static final String CONTRACTOR_SIGNATURE = "contractorSignature";

    public static final String SYNC_STATUS = "syncStatus";

    public static final String ULB_ID = "ulbId";
}
