package com.leadwinner.gpms_upsida.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.cardview.widget.CardView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.VersionChecker;

public class MoreFragment extends Fragment implements View.OnClickListener {

    private View rootView;
    private LinearLayout help_ll;
    private LinearLayout check_update_ll;
    private LinearLayout google_class_room_ll;
    private LinearLayout visulization_ll;
    private LinearLayout pending_records_ll;
    private Context context;
    private CardView pending_records_cv;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if(rootView==null) {
            rootView = inflater.inflate(R.layout.more_fragment, null);
            context=getActivity();
            help_ll = (LinearLayout) rootView.findViewById(R.id.help_ll);
            check_update_ll = (LinearLayout) rootView.findViewById(R.id.check_update_ll);
            google_class_room_ll = (LinearLayout) rootView.findViewById(R.id.google_class_room_ll);
            visulization_ll = (LinearLayout) rootView.findViewById(R.id.visulization_ll);
            pending_records_ll = (LinearLayout) rootView.findViewById(R.id.pending_records_ll);
            pending_records_cv = (CardView) rootView.findViewById(R.id.pending_records_cv);

            if(Utils.getLoginDetails(context).isAdmin() || Utils.getLoginDetails(context).isSuperAdmin()){
                pending_records_cv.setVisibility(View.GONE);
            }
            help_ll.setOnClickListener(this);
            check_update_ll.setOnClickListener(this);
            google_class_room_ll.setOnClickListener(this);
            visulization_ll.setOnClickListener(this);
            pending_records_ll.setOnClickListener(this);

        }
        return rootView;
    }

    @Override
    public void onClick(View v) {
        Fragment fragment=null;
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        Bundle bundle = new Bundle();

        switch (v.getId()){
            case R.id.help_ll:
                fragment = new HelpFragment();
                break;
            case R.id.check_update_ll:
                  /* DialogFragment logoutFragment = UpdateFragmentDialog.newInstance(getString(R.string.check_update));
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                logoutFragment.show(fragmentTransaction, "Dialog");*/
                new VersionChecker(context).execute(context.getPackageName());
                ((MainActivity)context).setFromMoreScreen(true);


                break;
            case R.id.google_class_room_ll:
                boolean isAppInstalled = appInstalledOrNot();
                if (isAppInstalled) {
                    Intent LaunchIntent = context.getPackageManager().getLaunchIntentForPackage("com.google.android.apps.classroom");
                    context.startActivity(LaunchIntent);
                } else {
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                    alertDialog.setTitle("ClassRoom application Required...");
                    alertDialog.setMessage("Do you want install?");
                    alertDialog.setPositiveButton(getString(R.string.yes), new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            Intent intent = new Intent(Intent.ACTION_VIEW);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            intent.setData(Uri.parse("market://details?id=" + "com.google.android.apps.classroom"));
                            startActivity(intent);

                        }
                    });
                    alertDialog.setNegativeButton(getString(R.string.no), new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    alertDialog.show();
                }
                break;
            case R.id.visulization_ll:
                fragment = new VisualizationFragment();
                break;
            case R.id.pending_records_ll:
                fragment = new PendingRecordListFragment();
                break;

        }

        if(fragment!=null){
            fragment.setArguments(bundle);
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    private boolean appInstalledOrNot() {
        PackageManager pm = getContext().getPackageManager();
        try {
            pm.getPackageInfo("com.google.android.apps.classroom", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
        }

        return false;
    }
}
