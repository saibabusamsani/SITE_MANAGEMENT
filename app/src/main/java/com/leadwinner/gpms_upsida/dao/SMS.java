package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by Srinivasv on 8/25/2016.
 */
public class SMS implements BaseColumns {

    public static final String TABLE_NAME = "sms";

    public static final String WIN_CODE = "winCode";

    public static final String WORK_ORDER_ID = "workOrderId";

    public static final String MESSAGE = "message";

    public static final String CREATED_AT = "createdAt";

    public static final String MESSAGE_REFERENCE_NUMBER = "messageReferenceNumber";

    public static final String DELIVERED_AT = "deliveredAt";

    public static final String EMPLOYEE_ID = "employeeId";

    public static final String DELIVERY_STATUS = "deliveryStatus";

    public static final String SYNC_STATUS = "syncStatus";
}
