package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class MilestoneInspection implements BaseColumns {

    public static final String TABLE_NAME = "milestoneInspection";

    public static final String CREATED_AT = "createdAt";

    public static final String EMPLOYEE_ID = "employeeId";

    public static final String GPS_LOCATION = "gpsLocation";

    public static final String MILESTONE_ID = "milestoneId";

    public static final String MILESTONE_NAME = "milestoneName";

    public static final String INSPECTION_TIME = "inspectionTime";

    public static final String WORK_PROGRESS_PERCENTAGE = "workProgressPercentage";

    public static final String ITEMS_DESCRIPTION = "itemsDescription";

    public static final String DEFECTS_DESCRIPTION = "defectsDescription";

    public static final String ACTION_TO_BE_TAKEN = "actionToBeTaken";

    public static final String CONTRACTOR_SIGNATURE = "contractorSignature";

    public static final String ENGINEER_SIGNATURE = "engineerSignature";

    public static final String REFERENCE_NUMBER = "referenceNumber";

    public static final String SYNC_STATUS = "syncStatus";

    public static final String STATUS_ID = "statusId";

    public static final String WIN_CODE = "winCode";

    public static final String WORK_NAME = "workName";

    public static final String CREATED_BY = "createdBy";

    public static final String CONTRACTOR_CODE = "contractorCode";

}
