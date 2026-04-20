package com.leadwinner.gpms_upsida.dao;

import android.provider.BaseColumns;

/**
 * Created by office999 on 12/05/2016.
 */
public class ULB implements BaseColumns {

    public static final String TABLE_NAME = "ulbEmpDesignation";

    public static final String ID = "_id";

    public static final String EMP_ID = "employeeId";

    public static final String EMP_ULB_DESIGNATION_ID="empUlbDesignationId";

    public static final String DESIGNATION_ID = "designationId";

    public static final String DESIGNATION_NAME = "designationName";

    public static final String DESIGNATION_ACRONY = "designationAcronym";

    public static final String ULB_NAME = "ulbName";

    public static final String ULB_CODE = "ulbCode";

    public static final String ULB_GRADE_ID = "ulbGradeId";

    public static final String ULB_GRADE_NAME = "ulbGradeName";

    public static final String ULB_MAGNITUDE = "ulbMagnitude";

    public static final String DISTRICT_NAME = "districtName";

    public static final String NO_OF_WORKS_IN_PROGRESS = "noOfWorksInProgress";

    public static final String TOTAL_WORKS = "totalWorks";

    public static final String ACTIVE_STATUS = "activeStatus";

    public static final String FROM_DATE="fromDate";

    public static final String TO_DATE="toDate";

    public static final String LATITUDE="latitude";

    public static final String LONGITUDE="longitude";

    public static final String BOUNDARY_LATLNG="boundaryLatLng";

}
