package com.leadwinner.gpms_upsida.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.fragments.UpdateFragmentDialog;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class VersionChecker extends AsyncTask<String, String, String> {
    String newVersion =null;
     Context mContext;

    public VersionChecker(final Context context) {
        mContext = context;
    }
    @Override
    protected String doInBackground(String... params) {


        try {
        Document document = Jsoup.connect("https://play.google.com/store/apps/details?id=" + params[0]+ "&hl=en")
                .timeout(30000)
                .userAgent("Mozilla/5.0 (Windows; U; WindowsNT 5.1; en-US; rv1.8.1.6) Gecko/20070725 Firefox/2.0.0.6")
                .referrer("http://www.google.com")
                .get();
        if (document != null) {
            Elements element = document.getElementsContainingOwnText("Current Version");
            for (Element ele : element) {
                if (ele.siblingElements() != null) {
                    Elements sibElemets = ele.siblingElements();
                    for (Element sibElemet : sibElemets) {
                        newVersion = sibElemet.text();
                        Log.i("newVersion",newVersion);

                    }
                }
            }
        }
    }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        return newVersion;

    }

    @Override
    protected void onPostExecute(String s) {
        super.onPostExecute(s);
        String currentVersion = null;
        try {
            currentVersion = mContext.getPackageManager().getPackageInfo(mContext.getPackageName(), 0).versionName;

            if (!currentVersion.equals(newVersion)) {
                FragmentManager manager = ((FragmentActivity)mContext).getSupportFragmentManager();
                DialogFragment logoutFragment = UpdateFragmentDialog.newInstance(mContext.getString(R.string.check_update));
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle = new Bundle();
                bundle.putString("playstore_version",newVersion);
                logoutFragment.setArguments(bundle);
                logoutFragment.show(fragmentTransaction, "Dialog");
            }else if (((MainActivity)mContext).isFromMoreScreen()){
                ((MainActivity)mContext).setFromMoreScreen(false);
                FragmentManager manager = ((FragmentActivity)mContext).getSupportFragmentManager();
                DialogFragment logoutFragment = UpdateFragmentDialog.newInstance(mContext.getString(R.string.check_update));
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                Bundle bundle = new Bundle();
                bundle.putString("playstore_version",newVersion);
                logoutFragment.setArguments(bundle);
                logoutFragment.show(fragmentTransaction, "Dialog");
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

    }
}