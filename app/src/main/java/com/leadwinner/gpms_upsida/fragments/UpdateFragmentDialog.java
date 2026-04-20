package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.appcompat.widget.AppCompatCheckBox;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.models.GCMPreferencesUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

/**
 * Created by office999 on 17/12/2015.
 */
public class UpdateFragmentDialog extends DialogFragment implements OnClickListener {

    private View rootView;
    private Button no_btn;
    private Button yes_btn;
    private Button ok_btn;
    private Context context;
    private String currentVersion,onlineVersion;
    private TextView confirm_tv;
    private LinearLayout btn_ll;
    private ProgressBar progressBar;
    private AppCompatCheckBox dont_show_cb;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.Dialog_No_Border);
    }

    public static UpdateFragmentDialog newInstance(String title) {
        UpdateFragmentDialog frag = new UpdateFragmentDialog();
        Bundle args = new Bundle();
        args.putString("title", title);
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.dialog_update, container, false);
            context = getActivity();
            confirm_tv = (TextView) rootView.findViewById(R.id.confirm_tv);
            no_btn = (Button) rootView.findViewById(R.id.no_btn);
            yes_btn = (Button) rootView.findViewById(R.id.yes_btn);
            ok_btn = (Button) rootView.findViewById(R.id.ok_btn);
            Button close_button = (Button) rootView.findViewById(R.id.close_button);
            btn_ll=(LinearLayout)rootView.findViewById(R.id.btn_ll);
            progressBar=(ProgressBar)rootView.findViewById(R.id.progress_bar);
            progressBar.setVisibility(View.VISIBLE);
            no_btn.setOnClickListener(this);
            yes_btn.setOnClickListener(this);
            close_button.setOnClickListener(this);
            ok_btn.setOnClickListener(this);

             dont_show_cb = (AppCompatCheckBox) rootView.findViewById(R.id.dont_show_cb);

            try {
                currentVersion = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                Log.w("Version", "Current Vrsion : " + currentVersion+", pka  : "+context.getPackageName());


                progressBar.setVisibility(View.GONE);
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {

                    if (!currentVersion.equals(getArguments().getString("playstore_version"))) {
                        Log.w("Version", "True");
                        confirm_tv.setText(context.getResources().getString(R.string.please_update)+" "+getArguments().getString("playstore_version"));
                        btn_ll.setVisibility(View.VISIBLE);
                        ok_btn.setVisibility(View.GONE);
                    }else {
                        Log.w("Version", "False");
                        confirm_tv.setText(context.getResources().getString(R.string.app_is_update));
                        btn_ll.setVisibility(View.GONE);
                        ok_btn.setVisibility(View.VISIBLE);
                    }
                } else {
                    confirm_tv.setText(context.getResources().getString(R.string.toast_no_internet));
                    btn_ll.setVisibility(View.GONE);
                    ok_btn.setVisibility(View.VISIBLE);

                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }

        }
        return rootView;
    }


    @Override
    public void onClick(View view) {
        SharedPreferences preferences = GCMPreferencesUtils.getGCMPreferences(context);
        final SharedPreferences.Editor editor = preferences.edit();

        switch (view.getId()) {
            case R.id.no_btn:
            case R.id.close_button:
                if (dont_show_cb.isChecked()) {
                    editor.putBoolean("dont_show_update_status", true);
                    editor.apply();
                }
                no_btn.setEnabled(false);
                getDialog().dismiss();
                no_btn.setEnabled(true);

                break;

            case R.id.yes_btn:
                yes_btn.setEnabled(false);
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    final String appPackageName = context.getPackageName(); // getPackageName() from Context or Activity object
                    try {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
                    } catch (android.content.ActivityNotFoundException anfe) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
                    }
                } else {
                    yes_btn.setEnabled(true);
                    Toast.makeText(context, R.string.toast_no_internet,
                            Toast.LENGTH_SHORT).show();
                }
                getDialog().dismiss();
                break;
            case R.id.ok_btn:
                if (dont_show_cb.isChecked()) {
                    editor.putBoolean("dont_show_update_status", true);
                    editor.apply();
                }
                getDialog().dismiss();
                break;
            default:
                break;
        }
    }

}
