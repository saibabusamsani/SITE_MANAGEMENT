package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class Milestone implements BaseColumns {

    public static final String TABLE_NAME = "milestone";

    public static final String MILESTONE_ID = "milestoneId";

    public static final String WORK_ORDER_ID = "workOrderId";

    public static final String MILESTONE_NUMBER = "milestoneNumber";

    public static final String MILESTONE_NAME = "milestoneName";

    public static final String DESCRIPTION = "description";

    public static final String WEIGHTAGE_PERCENTAGE = "weightagePercentage";

    public static final String PROGRESS_PERCENTAGE = "progressPercentage";

    public static final String START_DATE = "startDate";

    public static final String END_DATE = "endDate";

    public static final String MILESTONE_TYPE = "milestoneType";

    public static final String IS_INSPECTION_COMPLETED = "isInspectionCompleted";

    public static final String MILESTONE_READ_STATUS = "mileStoneReadStatus";

    public static final String MILESTONE_STATUS = "milestoneStatus";

    public static final String STAGE_ID = "stageId";



}
