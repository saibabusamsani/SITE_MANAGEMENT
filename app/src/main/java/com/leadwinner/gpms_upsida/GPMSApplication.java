package com.leadwinner.gpms_upsida;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import androidx.multidex.MultiDexApplication;
import android.util.Log;

import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.TypefaceUtil;


public class GPMSApplication extends MultiDexApplication {
    private static final String TAG = GPMSApplication.class.getName();
    private Account appAccount;
    // An account type, in the form of a domain name
    private static final String ACCOUNT_TYPE = "com.leadwinner.gpms_upsida.android.account";
    // The account name
    private static final String ACCOUNT = "crda";

    private static Context CURRENT_ACTIVITY ;

    @Override
    public void onCreate() {
        super.onCreate();
        setupAppAccount();
        TypefaceUtil.overrideFont(getApplicationContext(), "SERIF", "fonts/Quicksand-Regular.ttf"); // font from assets: "assets/fonts/Roboto-Regular.ttf
        registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle bundle)
            {
                CURRENT_ACTIVITY=activity;
            }

            @Override
            public void onActivityStarted(Activity activity) {

            }

            @Override
            public void onActivityResumed(Activity activity) {

            }

            @Override
            public void onActivityPaused(Activity activity) {

            }

            @Override
            public void onActivityStopped(Activity activity) {

            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {

            }

            @Override
            public void onActivityDestroyed(Activity activity) {

            }
        });
    }
    public static Context getAct(){
        return CURRENT_ACTIVITY;  }
    public void requestForcedSync() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(ContentResolver.SYNC_EXTRAS_EXPEDITED, true);
        bundle.putBoolean(ContentResolver.SYNC_EXTRAS_MANUAL, true);
        bundle.putBoolean(HttpHelper.FORCE_SYNC, true);
        ContentResolver.requestSync(appAccount, OperationsProvider.AUTHORITY,
                bundle);
    }

    public static void secureScreen(Activity activity){
        //activity.getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
    }

    private void setupAppAccount() {
        AccountManager accountManager = AccountManager.get(this);
        Account[] accounts = accountManager.getAccountsByType(ACCOUNT_TYPE);
        if (accounts.length > 0) {
            appAccount = accounts[0];
            return;
        }
        Log.i(TAG, "No Account found, Creating...");
        appAccount = new Account(ACCOUNT, ACCOUNT_TYPE);
        // Enable AutoSync
        // requestForcedSync();
        accountManager.addAccountExplicitly(appAccount, null, null);
        ContentResolver.setSyncAutomatically(appAccount,
                OperationsProvider.AUTHORITY, true);
        ContentResolver.setIsSyncable(appAccount, OperationsProvider.AUTHORITY,
                1);

    }
}
