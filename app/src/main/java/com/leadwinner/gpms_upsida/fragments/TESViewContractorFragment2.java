package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AlertDialog;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.TESContractorEntity;
import com.leadwinner.gpms_upsida.models.ContractorDetailsUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.SensorOrientationChangeNotifier;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import okhttp3.internal.Util;

import static com.leadwinner.gpms_upsida.network.HttpHelper.IMAGE_URL;

public class TESViewContractorFragment2 extends Fragment implements SensorOrientationChangeNotifier.Listener {

    private Context context;
    View view;
    private ProgressDialog progressDialog;
    APIService apiService;

    JsonArray contractorData;
    JsonArray nitParameterData;

    List<String> headingList = new ArrayList<>();
    List<String> contractorList = new ArrayList<>();
    List<String> parameterList = new ArrayList<>();
    TableLayout fixedColumn;
    TableLayout scrollablePart;
    TableRow row;
    TableRow.LayoutParams wrapWrapTableRowParams;
    int fixedRowHeight = 90;
    int fixedHeaderHeight = 60;
    private int typeOfCover = 0;
    List<TESContractorEntity> contractorReqList = new ArrayList();
    LoginResponseEntity loginDetails;
    Button submit_btn;
    private boolean isTechnicalEvalutionStageCompleted = false;
    private boolean hasContractors = false;
    private boolean hasApprove = false;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (view == null) {
            view = inflater.inflate(R.layout.tes_view_contractor_fragment2, container, false);
            context = getActivity();

            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.technical_evaluation_statement));
            apiService = ApiUtils.getAPIService();
            loginDetails = Utils.getLoginDetails(context);
            submit_btn = (Button) view.findViewById(R.id.submit_btn);

            ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.technical_evaluation_statement));
            try {
                String s = SPHelper.getSP(context, "contractorData");

                contractorData = new Gson().fromJson(s, JsonArray.class);

                String contractorUpdtaeList = SPHelper.getSP(context, "contractorDataUpdate");

                if (contractorUpdtaeList.equals("-1") || contractorUpdtaeList.equals("[]")) {
                    contractorReqList = new Gson().fromJson(s, new TypeToken<List<TESContractorEntity>>() {
                    }.getType());
                } else {
                    contractorReqList = new Gson().fromJson(contractorUpdtaeList, new TypeToken<List<TESContractorEntity>>() {
                    }.getType());
                }

                String s1 = SPHelper.getSP(context, "nitParameterData");

                nitParameterData = new Gson().fromJson(s1, JsonArray.class);

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }

            String cover = SPHelper.getSP(context, "typeOfCover");
            typeOfCover = Integer.parseInt(cover);
            isTechnicalEvalutionStageCompleted = SPHelper.getBooleanSP(context, "isTechnicalEvalutionStageCompleted");
            hasContractors = SPHelper.getBooleanSP(context, "hasContractors");
            hasApprove = SPHelper.getBooleanSP(context, "hasApprove");

            fixedColumn = (TableLayout) view.findViewById(R.id.fixed_column);
            scrollablePart = (TableLayout) view.findViewById(R.id.scrollable_part);


            showData();

            if (hasApprove && !isTechnicalEvalutionStageCompleted) {
                submit_btn.setVisibility(View.VISIBLE);
            } else {
                submit_btn.setVisibility(View.GONE);
            }
            submit_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    int noDeletes = 0;
                    for (int i = 0; i < contractorReqList.size(); i++) {
                        if (contractorReqList.get(i).isDeleted()) {
                            noDeletes++;
                        }
                    }
                    if (noDeletes != contractorReqList.size()) {
                        String message = "";
                        String contractr = "";
                        if (typeOfCover == 1) {
                            for (int i = 0; i < contractorReqList.size(); i++) {
                                if (contractorReqList.get(i).isSelected()) {
                                    contractr = contractorReqList.get(i).getContractorName();
                                }
                            }if(!contractr.isEmpty()){
                                message = "Do you want to select " + contractr + " ?";
                            }else {
                                message = "Do you want to proceed ?";
                            }
                        } else if(noDeletes>0){
                            message = "Do you want to remove selected contractors ?";
                        }else{
                            message = "Do you want to proceed ?";
                        }

                        new AlertDialog.Builder(getContext())
                                .setMessage(message)
                                .setCancelable(false)
                                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        SPHelper.setSP(context, "contractorDataUpdate", new Gson().toJson(contractorReqList));
                                        ((MainActivity) getActivity()).onBack();
                                    }
                                })
                                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                    }
                                })
                                .show();


                    }else {
                        Toast.makeText(context, "Can not delete all contractors.", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.technical_evaluation_statement));

    }

    private void showData() {

        headingList.add("Notice Inviting Tender (NIT) Conditions");
        try {


            for (int i = 0; i < contractorData.size(); i++) {
                headingList.add(contractorData.get(i).getAsJsonObject().get("contractorName").getAsString());
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

        try {
            for (int i = 0; i < contractorData.size(); i++) {
                contractorList.add(contractorData.get(i).getAsJsonObject().get("contractorName").getAsString());
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        try {
            if (hasContractors) {
                JsonArray array2 = contractorData.get(0).getAsJsonObject().get("technicalEvalutionStatementEntities").getAsJsonArray();

                for (int j = 0; j < array2.size(); j++) {
                    parameterList.add(array2.get(j).getAsJsonObject().get("parameter").getAsString());
                }
            } else {
                for (int j = 0; j < nitParameterData.size(); j++) {
                    parameterList.add(nitParameterData.get(j).getAsJsonObject().get("parameters").getAsString());
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

        wrapWrapTableRowParams = new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT);


        row = new TableRow(getActivity());
        //header (fixed vertically)
       /* TableLayout header = (TableLayout) view.findViewById(R.id.table_header);
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);
        row.setBackgroundColor(Color.YELLOW);
        for (int i = 0; i < headingList.size(); i++) {
            if (i == 0) {
                row.addView(makeTableRowWithText(headingList.get(i), 30, 60, ""));
            } else {
                row.addView(makeTableRowWithText(headingList.get(i), 20, 60, ""));
            }
        }

        header.addView(row);*/

        prepareHeaders();

        prepareData();

        if (hasContractors) {

            prepareRemarks();

            prepareComments();

            prepareDocument();

            if (typeOfCover == 1) {
                prepareTenderPercentage();

                prepareTCV();

            }

            prepareHistory();

            if (hasApprove && !isTechnicalEvalutionStageCompleted) {
                prepareSelection();
            }

            if (isTechnicalEvalutionStageCompleted) {
                showSelections();
            }

        }
    }

    private void showSelections() {
        TextView fixedView = makeTableRowForColumn("Contractor Selected Status", 30, fixedRowHeight, "");
        fixedView.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        fixedView.setTextColor(getActivity().getResources().getColor(R.color.white));

        fixedColumn.addView(fixedView);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);

        for (int k = 0; k < contractorList.size(); k++) {
            String comment = "-";
            String status = "";
            boolean isDeleted = false;
            boolean isSelected = false;

            try {
                if(typeOfCover == 1){
                    isSelected = contractorData.get(k).getAsJsonObject().get("isSelected").getAsBoolean();
                    if (isSelected) {
                        status = "Y";
                    } else {
                        status = "N";
                    }
                }else {
                    isDeleted = contractorData.get(k).getAsJsonObject().get("isDeleted").getAsBoolean();
                    if (isDeleted) {
                        status = "N";
                    } else {
                        status = "Y";
                    }
                }

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }

            row.addView(makeTableRowData(comment, status, 20, fixedRowHeight));
        }

        scrollablePart.addView(row);

    }

    private void prepareDocument() {

        TextView docTV = makeTableRowForColumn("Documents", 30, fixedRowHeight, "");
        docTV.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        docTV.setTextColor(getActivity().getResources().getColor(R.color.white));
        fixedColumn.addView(docTV);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);

        for (int k = 0; k < contractorList.size(); k++) {
            String document = "-";
            try {
                document = contractorData.get(k).getAsJsonObject().get("document").getAsString();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            row.addView(makeTableRowForDocuments(document, 20, fixedRowHeight));

        }
        scrollablePart.addView(row);

    }

    private void prepareSelection() {
        String lable = "";
        if (typeOfCover == 1) {
            lable = "Select";
        } else {
            lable = "Remove";
        }
        TextView historyTV = makeTableRowForColumn(lable, 30, fixedRowHeight, "");
        historyTV.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        historyTV.setTextColor(getActivity().getResources().getColor(R.color.white));
        fixedColumn.addView(historyTV);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);

        for (int k = 0; k < contractorList.size(); k++) {

            row.addView(makeTableRowForCheckBox(k, 20, fixedRowHeight, contractorData.get(k).getAsJsonObject().get("contractorCode")
                    .getAsString()));

        }
        scrollablePart.addView(row);
    }

    private void prepareTCV() {
        TextView commentsTV = makeTableRowForColumn("TCV(Tender Contract Value)", 30, fixedRowHeight, "");
        commentsTV.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        commentsTV.setTextColor(getActivity().getResources().getColor(R.color.white));
        fixedColumn.addView(commentsTV);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);

        for (int k = 0; k < contractorList.size(); k++) {

            double tenderContractValue = 0;
            try {
                tenderContractValue = contractorData.get(k).getAsJsonObject().get("tenderContractValue").getAsDouble();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            row.addView(makeTableRowForOther(Utils.getAmount(tenderContractValue), 20, fixedRowHeight));

        }
        scrollablePart.addView(row);
    }

    private void prepareTenderPercentage() {
        TextView commentsTV = makeTableRowForColumn("Tender Percentage", 30, fixedRowHeight, "");
        commentsTV.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        commentsTV.setTextColor(getActivity().getResources().getColor(R.color.white));
        fixedColumn.addView(commentsTV);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);

        for (int k = 0; k < contractorList.size(); k++) {

            String tenderPercentage = "";
            try {
                float tenderPercentage1 = contractorData.get(k).getAsJsonObject().get("tenderPercentage").getAsFloat();
                if (tenderPercentage1 < 0) {
                    tenderPercentage1 = tenderPercentage1;
                    tenderPercentage = tenderPercentage1 + " Less";
                } else if (tenderPercentage1 > 0) {
                    tenderPercentage = tenderPercentage1 + " Excess";
                } else {
                    tenderPercentage = tenderPercentage1 + "";
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            row.addView(makeTableRowForOther(tenderPercentage, 20, fixedRowHeight));

        }
        scrollablePart.addView(row);
    }

    public static String fmt(double d) {
        if (d == (long) d)
            return String.format("%d", (long) d);
        else
            return String.format("%s", d);
    }

    private void prepareHistory() {
        TextView historyTV = makeTableRowForColumn("Contractor Work History", 30, fixedRowHeight, "");
        historyTV.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        historyTV.setTextColor(getActivity().getResources().getColor(R.color.white));
        fixedColumn.addView(historyTV);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);

        for (int k = 0; k < contractorList.size(); k++) {

            row.addView(makeTableRowWithTextHead("Show", 30, fixedRowHeight, contractorData.get(k).getAsJsonObject().get("contractorCode")
                    .getAsString()));

        }
        scrollablePart.addView(row);
    }

    private void prepareComments() {
        TextView commentsTV = makeTableRowForColumn("Comments", 30, fixedRowHeight, "");
        commentsTV.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        commentsTV.setTextColor(getActivity().getResources().getColor(R.color.white));
        fixedColumn.addView(commentsTV);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);

        for (int k = 0; k < contractorList.size(); k++) {

            String comments = "";
            try {
                comments = contractorData.get(k).getAsJsonObject().get("remarks").getAsString();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            row.addView(makeTableRowForOther(comments, 20, fixedRowHeight));

        }
        scrollablePart.addView(row);
    }

    private void prepareRemarks() {
        TextView remarkTV = makeTableRowForColumn("Remark", 30, fixedRowHeight, "");
        remarkTV.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        remarkTV.setTextColor(getActivity().getResources().getColor(R.color.white));
        fixedColumn.addView(remarkTV);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);

        for (int k = 0; k < contractorList.size(); k++) {

            String remark = "";
            boolean isEligible = contractorData.get(k).getAsJsonObject().get("isEligible").getAsBoolean();
            if (isEligible) {
                remark = "Eligible";
            } else {
                remark = "Not Eligible";
            }
            row.addView(makeTableRowForOther(remark, 20, fixedRowHeight));

        }
        scrollablePart.addView(row);
    }

    private void prepareData() {

        for (int i = 0; i < parameterList.size(); i++) {
            TextView fixedView = makeTableRowForColumn(parameterList.get(i), 30, fixedRowHeight, "");
            fixedView.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
            fixedView.setTextColor(getActivity().getResources().getColor(R.color.white));

            fixedColumn.addView(fixedView);
            row = new TableRow(getActivity());
            row.setLayoutParams(wrapWrapTableRowParams);
            row.setGravity(Gravity.CENTER);

            for (int k = 0; k < contractorList.size(); k++) {
                String comment = "-";
                String status = "";

                try {
                    comment = contractorData.get(k).getAsJsonObject().get("technicalEvalutionStatementEntities").getAsJsonArray()
                            .get(i).getAsJsonObject().get("comments").getAsString();
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION,e.toString());
                }
                try {
                    status = contractorData.get(k).getAsJsonObject().get("technicalEvalutionStatementEntities").getAsJsonArray()
                            .get(i).getAsJsonObject().get("status").getAsString();
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION,e.toString());
                }
                row.addView(makeTableRowData(comment, status, 20, fixedRowHeight));
            }

            scrollablePart.addView(row);
        }
    }

    private void prepareHeaders() {
        TextView fixedView1 = makeTableRowForColumn("Notice Inviting Tender (NIT) Conditions", 40, fixedRowHeight, "");
        // fixedView.setBackgroundColor(Color.BLUE);
        fixedView1.setBackgroundColor(getActivity().getResources().getColor(R.color.blue));
        fixedView1.setTextColor(getActivity().getResources().getColor(R.color.white));
        fixedView1.setTypeface(null, Typeface.BOLD);

        fixedColumn.addView(fixedView1);
        row = new TableRow(getActivity());
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);
        row.setBackgroundColor(getActivity().getResources().getColor(R.color.blue));
        for (int k = 0; k < contractorData.size(); k++) {

            row.addView(makeTableRowWithTextHead(contractorData.get(k).getAsJsonObject().get("contractorName").getAsString(), 30, fixedRowHeight, ""));

        }

        scrollablePart.addView(row);
    }

    //util method
    private TextView recyclableTextView;
    private LinearLayout recyclableLL;

    public LinearLayout makeTableRowData(final String text, String status, int widthInPercentOfScreenWidth, int fixedHeightInPixels) {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        recyclableLL = new LinearLayout(getActivity());
        recyclableLL.setBackground(getActivity().getResources().getDrawable(R.drawable.border_white));
        TableRow.LayoutParams lp = new TableRow.LayoutParams(widthInPercentOfScreenWidth * screenWidth / 100,
                fixedHeightInPixels); // or set height to any fixed value you want

        recyclableLL.setLayoutParams(lp);
        TextView textView = new TextView(context);
        textView.setBackgroundColor(getActivity().getResources().getColor(R.color.black));
        recyclableLL.setGravity(Gravity.CENTER);
        textView.setGravity(Gravity.CENTER);
        if (status != null) {
            if (status.equals("N")) {
                textView.setBackgroundDrawable(getActivity().getResources().getDrawable(R.drawable.ic_no));
            } else if (status.equals("Y")) {
                textView.setBackgroundDrawable(getActivity().getResources().getDrawable(R.drawable.ic_yes));
            } else {
                textView.setText("N/A");
                textView.setTextColor(getActivity().getResources().getColor(R.color.white));
            }
        }
        recyclableLL.addView(textView);
//        recyclableLL.setPadding(3, 3, 3, 3);
        recyclableLL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Utils.showContentDialog(context, text);
            }
        });
        return recyclableLL;
    }

    public LinearLayout makeTableRowForCheckBox(final int position, int widthInPercentOfScreenWidth, int fixedHeightInPixels,
                                                final String contractorCode) {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        recyclableLL = new LinearLayout(getActivity());
        recyclableLL.setBackground(getActivity().getResources().getDrawable(R.drawable.border_white));
        TableRow.LayoutParams lp = new TableRow.LayoutParams(widthInPercentOfScreenWidth * screenWidth / 100,
                fixedHeightInPixels); // or set height to any fixed value you want

        recyclableLL.setLayoutParams(lp);

        CheckBox cb = new CheckBox(context);
        recyclableLL.setGravity(Gravity.CENTER);
        cb.setGravity(Gravity.CENTER);
        cb.setBackgroundColor(getResources().getColor(R.color.grey_background));
        cb.setId(R.id.check_box_suggestion);
        try {
            if (typeOfCover == 1) {
                if (contractorReqList.get(position).isSelected()) {
                    cb.setChecked(true);
                }
            } else {
                if (contractorReqList.get(position).isDeleted()) {
                    cb.setChecked(true);
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        cb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (typeOfCover == 1) {
                    try {
                        for (int i = 0; i < row.getChildCount(); i++) {
                            contractorReqList.get(i).setSelected(false);
                            View llView = row.getChildAt(i);
                            CheckBox checkBoxView = (CheckBox) llView.findViewById(R.id.check_box_suggestion);
                            checkBoxView.setChecked(false);
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                    contractorReqList.get(position).setSelected(true);
                    View llView = row.getChildAt(position);
                    CheckBox checkBoxView = (CheckBox) llView.findViewById(R.id.check_box_suggestion);
                    checkBoxView.setChecked(true);
                } else {
                    View llView = row.getChildAt(position);
                    CheckBox checkBoxView = (CheckBox) llView.findViewById(R.id.check_box_suggestion);
                    if (checkBoxView.isChecked()) {
                        contractorReqList.get(position).setDeleted(true);
                    } else {
                        contractorReqList.get(position).setDeleted(false);
                    }

                }

            }
        });
        recyclableLL.addView(cb);

        Log.w("**********", " child count" + recyclableLL.getChildCount());
//        recyclableLL.setPadding(3, 3, 3, 3);
        return recyclableLL;
    }

    public TextView makeTableRowForColumn(final String text, int widthInPercentOfScreenWidth, int fixedHeightInPixels,
                                          final String contractorCode) {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        recyclableTextView = new TextView(getActivity());
        recyclableTextView.setText(text);
        recyclableTextView.setTextColor(Color.BLACK);
        recyclableTextView.setTextSize(16);
        recyclableTextView.setMaxLines(1);
        recyclableTextView.setEllipsize(TextUtils.TruncateAt.END);
        recyclableTextView.setGravity(Gravity.CENTER);
        recyclableTextView.setBackground(getActivity().getResources().getDrawable(R.drawable.border_black));
        recyclableTextView.setTypeface(null, Typeface.BOLD);

        recyclableTextView.setWidth(widthInPercentOfScreenWidth * screenWidth / 100);
        recyclableTextView.setHeight(fixedHeightInPixels);
//        recyclableTextView.setPadding(3, 3, 3, 3);
        recyclableTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Toast.makeText(context, "Hello...."+text, Toast.LENGTH_SHORT).show();
                if (contractorCode != null && !contractorCode.isEmpty()) {
                    //    Toast.makeText(context, "Hello...."+contractorCode, Toast.LENGTH_SHORT).show();
                    Bundle bundle = new Bundle();
                    bundle.putString("contractorCode", contractorCode);
                    Fragment fragment = new ContractorAnalyticsFragment();
                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    String backStackName = fragment.getClass().getName();
                    fragment.setArguments(bundle);
                    transaction.addToBackStack(backStackName);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();
                } else {
                    Utils.showContentDialog(context, text);
                }

            }
        });
        return recyclableTextView;
    }

    public TextView makeTableRowWithTextHead(final String text, int widthInPercentOfScreenWidth, int fixedHeightInPixels,
                                             final String contractorCode) {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        recyclableTextView = new TextView(getActivity());
        recyclableTextView.setText(text);
        recyclableTextView.setTag(contractorCode);
        recyclableTextView.setTextColor(Color.WHITE);
        recyclableTextView.setTextSize(16);
        recyclableTextView.setTypeface(null, Typeface.BOLD);
        recyclableTextView.setGravity(Gravity.CENTER);
        recyclableTextView.setBackground(getActivity().getResources().getDrawable(R.drawable.border_white));

        //recyclableTextView.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        recyclableTextView.setWidth(widthInPercentOfScreenWidth * screenWidth / 100);
        recyclableTextView.setHeight(fixedHeightInPixels);
//        recyclableTextView.setPadding(3, 3, 3, 3);
        recyclableTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Toast.makeText(context, "Hello...."+text, Toast.LENGTH_SHORT).show();
                if (contractorCode != null && !contractorCode.isEmpty()) {
                    //    Toast.makeText(context, "Hello...."+contractorCode, Toast.LENGTH_SHORT).show();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("contractorCode", contractorCode);
//                    Fragment fragment = new ContractorAnalyticsFragment();
//                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
//                    FragmentTransaction transaction = manager.beginTransaction();
//                    String backStackName = fragment.getClass().getName();
//                    fragment.setArguments(bundle);
//                    transaction.addToBackStack(backStackName);
//                    transaction.replace(R.id.container, fragment);
//                    transaction.commit();
                    ContractorDetailsUtils.contractorDetailsSelection(context,contractorCode);
                } else {
                    Utils.showContentDialog(context, text);
                }

            }
        });
        return recyclableTextView;
    }

    public TextView makeTableRowForOther(final String text, int widthInPercentOfScreenWidth, int fixedHeightInPixels) {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        recyclableTextView = new TextView(getActivity());
        recyclableTextView.setText(text);
        recyclableTextView.setTextColor(Color.WHITE);
        recyclableTextView.setTextSize(16);
        recyclableTextView.setTypeface(null, Typeface.BOLD);
        recyclableTextView.setGravity(Gravity.CENTER);
        recyclableTextView.setBackground(getActivity().getResources().getDrawable(R.drawable.border_white));

        //recyclableTextView.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        recyclableTextView.setWidth(widthInPercentOfScreenWidth * screenWidth / 100);
        recyclableTextView.setHeight(fixedHeightInPixels);
//        recyclableTextView.setPadding(3, 3, 3, 3);
        recyclableTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Utils.showContentDialog(context, text);

            }
        });
        return recyclableTextView;
    }

    public TextView makeTableRowForDocuments(final String text, int widthInPercentOfScreenWidth, int fixedHeightInPixels) {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        recyclableTextView = new TextView(getActivity());
        recyclableTextView.setText(text);
        recyclableTextView.setTextColor(Color.WHITE);
        recyclableTextView.setTextSize(16);
        recyclableTextView.setTypeface(null, Typeface.BOLD);
        recyclableTextView.setGravity(Gravity.CENTER);
        recyclableTextView.setBackground(getActivity().getResources().getDrawable(R.drawable.border_white));

        //recyclableTextView.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        recyclableTextView.setWidth(widthInPercentOfScreenWidth * screenWidth / 100);
        recyclableTextView.setHeight(fixedHeightInPixels);
//        recyclableTextView.setPadding(3, 3, 3, 3);
        recyclableTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (!text.equals("-")) {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(IMAGE_URL + text));
                    startActivity(browserIntent);
                    // Utils.showContentDialog(context, text);
                }
            }
        });
        return recyclableTextView;
    }

    @Override
    public void onStart() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        SensorOrientationChangeNotifier.getInstance(getActivity()).addListener(this);
        super.onStart();
    }

    @Override
    public void onStop() {
        getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        SensorOrientationChangeNotifier.getInstance(getActivity()).remove(this);
        SPHelper.setSP(context, "contractorDataUpdate", new Gson().toJson(contractorReqList));
        super.onStop();
    }

    @Override
    public void onOrientationChange(int orientation) {
        if (orientation == 90 || orientation == 270) {
            // Do some landscape stuff
            getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        } else {
            // Do some portrait stuff
            getActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        }
    }
}
