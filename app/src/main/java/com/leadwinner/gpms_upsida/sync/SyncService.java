package com.leadwinner.gpms_upsida.sync;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/**
 * Service to manage SyncAdapter lifetime
 */
public class SyncService extends Service {

    private SyncAdapter syncAdapter;

    /**
     * @see Service#onCreate()
     */
    @Override
    public void onCreate() {
        synchronized (SyncAdapter.class) {
            syncAdapter = setupSyncAdapter();
        }
    }

    /**
     * @see Service#onBind(Intent)
     */
    @Override
    public IBinder onBind(Intent intent) {
        return syncAdapter.getSyncAdapterBinder();
    }

    private SyncAdapter setupSyncAdapter() {
        return new SyncAdapter(getApplicationContext());
    }
}
