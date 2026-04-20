package com.leadwinner.gpms_upsida.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ExpandableListView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ExpandableListAdapter;
import com.leadwinner.gpms_upsida.utils.SPHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Created by Srinivasv on 3/12/2018.
 */

public class HelpFragment extends Fragment implements View.OnClickListener {

    ExpandableListAdapter listAdapter;
    ExpandableListView expListView;
    private List<String> listDataHeader;
    private Context context;
    HashMap<String, List<String>> listDataChild;
    private Button class_room_btn;
    private TextView classroom_code_tv;
    private String classRoomCode;
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.help, container, false);
        context=getActivity();
        ExpandableListView expListView=(ExpandableListView)rootView.findViewById(R.id.exp_lv_help);
        classroom_code_tv=(TextView)rootView.findViewById(R.id.classroom_code_tv);
        class_room_btn= (Button)rootView.findViewById(R.id.class_room_btn);
        class_room_btn.setOnClickListener(this);

        classRoomCode = SPHelper.getSP(context, "classRoomCode");
        classroom_code_tv.setText("To join in the classroom please use the classroom code: "+classRoomCode);
        // preparing list data
        prepareListData();
        listAdapter = new ExpandableListAdapter(context, listDataHeader,listDataChild);
        expListView.setAdapter(listAdapter);
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.gpms_help));

        expListView.setOnGroupCollapseListener(new ExpandableListView.OnGroupCollapseListener() {

            @Override
            public void onGroupCollapse(int groupPosition) {

            }
        });

        expListView.setOnGroupExpandListener(new ExpandableListView.OnGroupExpandListener() {

            @Override
            public void onGroupExpand(int groupPosition) {

            }
        });


        return rootView;
    }

    private void prepareListData() {
        listDataHeader = new ArrayList<String>();

        // Adding child data
        listDataHeader.add("Inception");
        listDataHeader.add(SPHelper.getSP(context, "estimationLabel"));
        listDataHeader.add(SPHelper.getSP(context, "detailedEstimateLabelName"));
        listDataHeader.add(SPHelper.getSP(context, "adminSanctionAbbrevation"));
        listDataHeader.add(SPHelper.getSP(context, "technicalSanctionAbbrevation"));
        listDataHeader.add("Tender and Procurement");
        listDataHeader.add("Work Order");
        listDataHeader.add("Measurement Book Recording");


        listDataChild = new HashMap<String, List<String>>();
        // Adding child data
        List<String> inception = new ArrayList<String>();
        inception.add(getString(R.string.help_inception_url));
        listDataChild.put(listDataHeader.get(0), inception); // Header, Child data

        List<String> estimation = new ArrayList<String>();
        estimation.add(getString(R.string.help_estimation_url));
        listDataChild.put(listDataHeader.get(1), estimation); // Header, Child data

        List<String> detailedEstimation = new ArrayList<String>();
        detailedEstimation.add(getString(R.string.help_detailed_estimation_url));
        listDataChild.put(listDataHeader.get(2), detailedEstimation);

        List<String> adminSanction = new ArrayList<String>();
        adminSanction.add(getString(R.string.help_admin_url));
        listDataChild.put(listDataHeader.get(3), adminSanction);

        List<String> technicalSanction = new ArrayList<String>();
        technicalSanction.add(getString(R.string.help_technical_sanction_url));
        listDataChild.put(listDataHeader.get(4), technicalSanction);

        List<String> tenderAndProcurement = new ArrayList<String>();
        tenderAndProcurement.add(getString(R.string.help_tender_and_procurement_url));
        listDataChild.put(listDataHeader.get(5), tenderAndProcurement);

        List<String> workOrder = new ArrayList<String>();
        workOrder.add(getString(R.string.help_work_order_url));
        listDataChild.put(listDataHeader.get(6), workOrder);

        List<String> mbrecording = new ArrayList<String>();
        mbrecording.add(getString(R.string.help_mbook_recording_url));
        listDataChild.put(listDataHeader.get(7), mbrecording);

    }

    @Override
    public void onClick(View v) {

        //https://play.google.com/store/apps/details?id=com.google.android.apps.classroom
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
