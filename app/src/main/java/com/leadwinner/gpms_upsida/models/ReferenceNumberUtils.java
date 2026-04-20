package com.leadwinner.gpms_upsida.models;

import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.UUID;

public class ReferenceNumberUtils
{

    /**
     * Generates a unique Reference no by concating certain string and date.
     *
     * @param type Used to identify which type of record.
     * @return Unique reference no by appending the given information.
     */
    public static String generateReferenceNumber(int type) {
        StringBuffer referenceNumber = new StringBuffer();
        switch (type) {
            case Utils.CAPTURE_MEASUREMENT_BOOK:
                referenceNumber.append("MBOOK_");
                break;

            case Utils.CAPTURE_INSPECTION:
                referenceNumber.append("INSP_");
                break;

            case Utils.CAPTURE_ADHOC_MBOOK:
                referenceNumber.append("ADHOC_");
                break;

            case Utils.CAPTURE_CHECK_MEASUREMENT_BOOK:
                referenceNumber.append("CHK_MB_");
                break;

            case Utils.CAPTURE_QC_INSPECTION:
                referenceNumber.append("QC_INSP_");
                break;

            case Utils.CAPTURE_BOQ_CREATION:
                referenceNumber.append("BOQ_");
                break;

            case Utils.CAPTURE_MBOOK_BEFORE_WO:
                referenceNumber.append("MB_BEFORE_WO_");
                break;

            case Utils.CAPTURE_SOCIAL_AUDIT:
                referenceNumber.append("SOCIAL_AUDIT_");
                break;
            case Utils.CAPTURE_INCEPTION:
                referenceNumber.append("INCEPTION_");
                break;
            case Utils.CAPTURE_LOCATION:
                referenceNumber.append("LOCATION_");
                break;
            case Utils.CAPTURE_FIELD_REPORT:
                referenceNumber.append("FR_");
                break;
        }
        referenceNumber.append(UUID.randomUUID().toString());
        return referenceNumber.toString();
    }

}
