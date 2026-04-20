package com.leadwinner.gpms_upsida.models;

import android.content.Context;

import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

public class AsnTsnUtils {
    /**
     * Get asn tsn label name string.
     *
     * @param context the context
     * @return the string
     */
    public static String getAsnTsnLabelName(Context context){
        String label="";
        if (!Utils.isEnabled(context,Utils.MODULES.ASN)){
            label=  "" + SPHelper.getSP(context, "technicalSanctionAbbrevation") + " Logs";

        }else if (!Utils.isEnabled(context, Utils.MODULES.TSN)){
            label=  "" + SPHelper.getSP(context, "adminSanctionAbbrevation") + " Logs";
        }else {
            label=  "" + SPHelper.getSP(context, "adminSanctionAbbrevation") + " &" + "" + SPHelper.getSP(context, "technicalSanctionAbbrevation") + " Logs";

        }
        return  label;

    }
}
