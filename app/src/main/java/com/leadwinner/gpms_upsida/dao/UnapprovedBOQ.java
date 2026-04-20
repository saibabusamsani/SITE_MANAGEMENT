package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class UnapprovedBOQ implements BaseColumns {

    public static final String TABLE_NAME = "unapprovedBOQ";

    public static final String BOQ_ID = "boqId";

    public static final String EMPLOYEE_ID = "employeeId";

    public static final String SERIAL_NO = "serialNo";

    public static final String WORK_ORDER_ID = "workOrderId";

    public static final String BOQ_ITEM_NUMBER = "boqItemNumber";

    public static final String ALIAS_NAME = "aliasName";

    public static final String ITEM_DESCRIPTION = "itemDescription";

    public static final String UOM_ID = "uomId";

    public static final String UOM_NAME = "uomName";

    public static final String APPROVED_QUANTITY = "approvedQuantity";

    public static final String APPROVED_RATE = "approvedRate";

    public static final String UNITS = "units";

    public static final String NEXT_APPROVER_ID = "nextApproverId";

    public static final String APPROVED_AMOUNT = "approvedAmount";

    public static final String CREATED_AT = "createdAt";

    public static final String GPS_LOCATION = "gpsLocation";

    public static final String REFERENCE_NUMBER = "referenceNumber";

    public static final String SYNC_STATUS = "syncStatus";

    public static final String MILESTONE_ID = "milestoneId";

    public static final String MILESTONE_NUMBER= "milestoneNumber";

    public static final String CREATED_BY = "createdBy";

    public static final String COMMENTS="comments";


}
