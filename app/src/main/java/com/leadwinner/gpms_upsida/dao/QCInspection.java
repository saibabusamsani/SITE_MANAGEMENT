package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class QCInspection implements BaseColumns {

    public static final String TABLE_NAME = "qcInspection";

    public static final String NAME = "name";

    public static final String TEST_TYPE = "testType";

    public static final String STATUS = "status";

    public static final String CREATED_AT = "createdAt";

    public static final String INSPECTED_AT = "inspectedAt";

    public static final String GPS_LOCATION = "gpsLocation";

    public static final String EMPLOYEE_ID = "employeeId";

    public static final String REFERENCE_NUMBER = "referenceNumber";

    public static final String WORK_ID = "workOrderId";

    public static final String REMARKS = "remarks";

    public static final String INSPECTOR_SIGNATURE = "inspectorSignature";

    public static final String CONTRACTOR_SIGNATURE = "contractorSignature";

    public static final String SYNC_STATUS = "syncStatus";

    public static final String CREATED_BY = "createdBy";

    public static final String NEXT_APPROVER_EMPLOYEE_ID = "nextApproverEmployeeId";

    public static final String COMMENTS = "comments";

    public static final String FILEEXTENSION = "fileExtension";
}
