package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */

public class BOQ implements BaseColumns {

    public static final String TABLE_NAME = "boq";

    public static final String BOQ_ID = "boqId";

    public static final String SERIAL_NO = "serialNo";

    public static final String WORK_ORDER_ID = "workOrderId";

    public static final String BOQ_ITEM_NUMBER = "boqItemNumber";

    public static final String ALIAS_NAME = "aliasName";

    public static final String ITEM_DESCRIPTION = "itemDescription";

    public static final String IS_NEW_BOQ = "isNewBOQ";

    public static final String IS_SOR = "isSOR";

    public static final String UOM_ID = "uomId";

    public static final String UOM_NAME = "uomName";

    public static final String APPROVED_QUANTITY = "approvedQuantity";

    public static final String APPROVED_RATE = "approvedRate";

    public static final String UNITS = "units";

    public static final String MILESTONE_ID = "milestoneId";

    public static final String MILESTONE_NUMBER = "milestoneNumber";

    public static final String EXECUTED_QUANTITY = "executedQuantity";

    public static final String EXECUTED_AMOUNT = "executedAmount";

    public static final String TEMP_EXECUTED_QUANTITY = "tempExecutedQuantity";

    public static final String EMPLOYEE_ID = "employeeId";

}
