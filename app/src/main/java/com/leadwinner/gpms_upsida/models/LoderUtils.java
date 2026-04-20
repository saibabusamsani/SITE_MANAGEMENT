package com.leadwinner.gpms_upsida.models;

import android.app.ProgressDialog;
import android.content.Context;

import com.leadwinner.gpms_upsida.R;

import static com.leadwinner.gpms_upsida.utils.Utils.progressDialog;

public class LoderUtils {
    /**
     * Show loader.
     *
     * @param context the context
     */
    public static void showLoader(final Context context) {
        try {
            progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Close loader.
     */
    public static void closeLoader(){
        if (progressDialog!=null&&progressDialog.isShowing()){
            progressDialog.dismiss();

        }
    }
}
