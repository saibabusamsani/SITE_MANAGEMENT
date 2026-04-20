package com.leadwinner.gpms_upsida.utils;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;

/**
 * Created by Srinivasv on 8/25/2016.
 */
public class SyncMasterDataTask extends AsyncTask<Void, Void, Void> {

    private final Context context;
    private ProgressDialog dialog;

    public SyncMasterDataTask(Context context) {
        this.context = context;
    }

    @Override
    protected Void doInBackground(Void... params) {
        new DBUtils(context).syncMasterData(0);
        return null;
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        if (dialog != null) {
            dialog.dismiss();
        }
        super.onPostExecute(aVoid);

    }
}
