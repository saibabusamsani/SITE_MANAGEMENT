package com.leadwinner.gpms_upsida.fragments;

import android.app.DatePickerDialog;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.widget.Toolbar;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.entity.LOATemplateEntity;
import com.leadwinner.gpms_upsida.dao.entity.LOAViewDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * The type Loa issued view fragment.
 */
public class LOAApproveView_Updated extends Fragment implements FragmentAlertDialog.ConfirmSubmissionListener{

    /**
     * The Loa template list.
     */
    private  final List<String> loaTemplateList = new ArrayList<>();
    /**
     * The Maincontainer.
     */
    private  LinearLayout Maincontainer;
    /**
     * The Loa view.
     */
    private WebView loaView;
    private View rootView;
    private Context context;
    private TextView contractorName_tv;
    private EditText roc_et;
    private EditText desc_et;
    private TextView date_tv;
    private TextView heading_ulb_name_tv;
    private TextView sincerly_ulb_name_tv;
    private ImageView commissioner_signature_iv;
    private Button generate_loa_btn;
    private ProgressBar progressBar;
    private LOAViewDetailsEntity loaViewDetailsEntity;
    private Date date;
    private String winCode;
    private LOAViewDetailsEntity sendLoaViewDetailsEntity;
    private boolean loaSignatureCaptured = false;
    private Date date1;
    private TextView additional_info_tv;
    private TextView ulb_name_tv;
    /**
     * The constant loaTemplateId.
     */
    public static int loaTemplateId;
    private LinearLayout loa_view_ll;
    private Spinner loa_template_sp;
    private List<LOATemplateEntity> loaTemplateEntities;
    private boolean isFirstTime = true;
    private double estimatedAmount = 0;
    private TextView edit_btn;

    private static long dateInlong;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        if (rootView == null) {

            rootView = inflater.inflate(R.layout.loa_issued_page, container, false);
            context = getActivity();
            Maincontainer = (LinearLayout) rootView.findViewById(R.id.layout_root);
            contractorName_tv = (TextView) rootView.findViewById(R.id.contractor_name_tv);
            roc_et = (EditText) rootView.findViewById(R.id.roc_et);
            roc_et.setEnabled(false);
            date_tv = (TextView) rootView.findViewById(R.id.date_tv);
            loaView = (WebView) rootView.findViewById(R.id.loaView);
            edit_btn = rootView.findViewById(R.id.edit_btn);
            desc_et = rootView.findViewById(R.id.desc_et);

            heading_ulb_name_tv =  (TextView) rootView.findViewById(R.id.heading_ulb_name_tv);
            heading_ulb_name_tv.setVisibility(View.GONE);
            sincerly_ulb_name_tv = (TextView) rootView.findViewById(R.id.sincerly_ulb_name_tv);
            commissioner_signature_iv = (ImageView) rootView.findViewById(R.id.commissioner_signature_iv);
            generate_loa_btn = (Button) rootView.findViewById(R.id.generate_loa_btn);
            additional_info_tv = (TextView) rootView.findViewById(R.id.additional_info_tv);
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            ulb_name_tv = (TextView) rootView.findViewById(R.id.ulb_name_tv);
            loa_view_ll = rootView.findViewById(R.id.loa_view_ll);
            loa_template_sp = rootView.findViewById(R.id.loa_template_sp);
            if (getArguments() != null) {
                winCode = getArguments().getString("win_code");
            }

            if (getArguments()!=null&&getArguments().containsKey("estimatedAmount")){
                estimatedAmount=getArguments().getDouble("estimatedAmount");
            }
            generate_loa_btn.setVisibility(View.GONE);
            generate_loa_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (generate_loa_btn.getText().toString().equals(getString(R.string.save))) {
                        validateData();
                    }
                }
            });
            getLoaData();

            date = new Date();

            date = new Date();
            sendLoaViewDetailsEntity = new LOAViewDetailsEntity();
            sendLoaViewDetailsEntity.setLoaDate(date.getTime());
            edit_btn.setVisibility(View.GONE);

            edit_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    generate_loa_btn.setVisibility(View.VISIBLE);
                    generate_loa_btn.setText(getString(R.string.save));
                    edit_btn.setVisibility(View.GONE);
                    Maincontainer.setVisibility(View.GONE);
                    roc_et.setEnabled(true);
                    desc_et.setEnabled(true);
                    date_tv.setEnabled(true);
                    loa_template_sp.setEnabled(true);
                }
            });
           date_tv.setEnabled(false);
           desc_et.setEnabled(false);
        }
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.loa));
        addMenuItem();

        return rootView;
    }
    private void getDatePickerForFromDate(final Date date, FragmentTransaction transaction) {
        DatePickerFragment picker = null;
        if (date != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            int day = c.get(Calendar.DATE);
            int month = c.get(Calendar.MONTH);
            int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack(new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker datePicker, int year, int month,
                        int dayOfMonth) {
                    Calendar c = Calendar.getInstance();
                    c.set(year, month, dayOfMonth);
                    date1 = c.getTime();
                    long dateLong = date.getTime();
                    if (date1.before(date)) {
                        reasonAlertDialog(date1, dateLong);
                    } else if (date1.after(new Date())) {
                        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                        getDatePickerForFromDate(date, transaction);
                    } else if (date1 != null && DateAndTimeUtils.getStatusHistoryFormattedDate(date).equals(DateAndTimeUtils.getStatusHistoryFormattedDate(date1))) {
                        String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                        date_tv.setText(Html.fromHtml("<b>" + date_str + "</b>"));
                        date_tv.setTextColor(Color.BLACK);

                        try {

                            dateInlong = date1.getTime();
                            sendLoaViewDetailsEntity.setLoaDate(date1.getTime());
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                    }
                }
            });
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        }
        if (picker != null) picker.show(transaction, "dialog");
    }



    private void getLoaData() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            loa_view_ll.setVisibility(View.VISIBLE);
            sendRequestForLoaData();
//            getLoaDetails();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void sendRequestForLoaData() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setForView(true);
        apiService.getIssuedLoaDetails(mobileRequestEntity).enqueue(new Callback<LOAViewDetailsEntity>() {
            @Override
            public void onResponse(Call<LOAViewDetailsEntity> call, Response<LOAViewDetailsEntity> response) {
                Log.w("Http", "" + response.body().toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    loaViewDetailsEntity = response.body();
                    if (loaViewDetailsEntity != null) {

                        if(isFirstTime){
                            getAllTemplates();
                            isFirstTime = false;
                        }
                        populateDate();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<LOAViewDetailsEntity> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

    private void getLoaDetails() {
        progressBar.setVisibility(View.VISIBLE);
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setLoaTemplateId(loaTemplateId);
        APIService apiService = ApiUtils.getAPIService();
        mobileRequestEntity.setForView(true);
        apiService.getLoaDetailsUpdated(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    // JsonObject jsonObject=response.body().getAsJsonObject();
                    //String laoView=jsonObject.get("loaView").getAsString();
                    //roc_et.setText(jsonObject.get("lrNumber").getAsString());


                    String laoView = response.body().getAsString();
                    String l2 = laoView.replace("projectsimages/", HttpHelper.IMAGE_URL);
                    final String mimeType = "text/html";
                    final String encoding = "UTF-8";
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP)
                        loaView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
                    loaView.getSettings().setJavaScriptEnabled(true);
                    loaView.getSettings().setLoadsImagesAutomatically(true);
                    loaView.loadDataWithBaseURL(null, l2, mimeType, encoding, null);

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }


    private void populateDate() {
        try {
            ((MainActivity) context).setToolbarTitle("" + loaViewDetailsEntity.getWinCode());


            if (loaViewDetailsEntity.getLoaDescription() != null) {
                additional_info_tv.setVisibility(View.GONE);
                additional_info_tv.setText(Html.fromHtml("\t " + loaViewDetailsEntity.getLoaDescription()));
                desc_et.setText(Html.fromHtml("\t " + loaViewDetailsEntity.getLoaDescription()));
            }
//            generate_loa_btn.setVisibility(View.GONE);
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }
        if (loaViewDetailsEntity.getLoaNumber()!=null){
            roc_et.setText(loaViewDetailsEntity.getLoaNumber());
        }

        if (loaViewDetailsEntity.getLoaDate()!=0){
            date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(loaViewDetailsEntity.getLoaDate()));
            date_tv.setTextColor(Color.BLACK);

            date1 = DateAndTimeUtils.getFormattedDateFromLongToDate(loaViewDetailsEntity.getLoaDate());
        }else {

        }


       if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())
                &&loaViewDetailsEntity.isLOAApproved()&&loaViewDetailsEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
           Maincontainer.removeAllViews();
           Maincontainer.removeAllViewsInLayout();
           ((MainActivity)context).setFromFarwordApproved(true);

               ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.LOA.name(), winCode, estimatedAmount, (ViewGroup)
                       Maincontainer, 1, "SUBMIT");


               }

        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())) {
            commissioner_signature_iv.setVisibility(View.GONE);
        } else {
            commissioner_signature_iv.setVisibility(View.VISIBLE);
            if (loaViewDetailsEntity.getLoaSignature() != null) {
                Picasso.get().load(HttpHelper.IMAGE_URL + loaViewDetailsEntity.getLoaSignature())
                        .placeholder(R.drawable.ic_loading).into(commissioner_signature_iv);
            }
        }

    }

    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

    }


    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }


//    @Override
//    public boolean onMenuItemClick(MenuItem item) {
//        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
//        Bundle bundle=new Bundle();
//        Switch(item.getItemId()):
//        {
//            case R.id.doclist:
//                FragmentTransaction fragmentTransaction = manager.beginTransaction();
//                Fragment fragment = new DocumentsForCommissioner();
//                Bundle bundle1 = new Bundle();
//                bundle1.putInt("page_no", 1);
//                bundle1.putString("win_code", winCode);
//                String backStackName = fragment.getClass().getName();
//                fragmentTransaction.addToBackStack(backStackName);
//                fragment.setArguments(bundle1);
//                fragmentTransaction.replace(R.id.container, fragment);
//                fragmentTransaction.commit();
//
//            case R.id.alert_messages:
//                break;
//
//        }
//        return false;
//    }

    /**
     * Gets all templates.
     */
    public void getAllTemplates() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getLOATemplateList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    JsonObject jsonObject = null;
                    if (response.body() != null) {
                        jsonObject = response.body().getAsJsonObject();
                    }
                    if (jsonObject != null) {
                        loaTemplateEntities = new Gson().fromJson(jsonObject.get("results").getAsJsonArray(), new TypeToken<List<LOATemplateEntity>>() {
                        }.getType());
                    }
                    loaTemplateList.add("Select LOA Template");

                    for (LOATemplateEntity entity : loaTemplateEntities) {

                        loaTemplateList.add(entity.getName());

                    }
                    CustomSpinnerForEoatDesiAdapter loaTemplateListAdapter = new CustomSpinnerForEoatDesiAdapter(context, loaTemplateList);
                    loa_template_sp.setAdapter(loaTemplateListAdapter);
                    if (loaViewDetailsEntity.getLoaTemplateName() != null) {
                        loa_template_sp.setSelection(loaTemplateList.indexOf(loaViewDetailsEntity.getLoaTemplateName()));
                    }
//                    if(loaViewDetailsEntity.isLOAApproved()){
                    loa_template_sp.setEnabled(false);
//                    }
                    loa_template_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                            LOATemplateEntity loaTemplateEntity = new LOATemplateEntity();
                            if (loa_template_sp.getSelectedItemPosition() == 0) {
                                loaTemplateEntity.setId(0);
                                loaTemplateEntity.setName(null);

                            } else {
                                loaTemplateEntity.setId(loaTemplateEntities.get(loa_template_sp.getSelectedItemPosition() - 1).getId());
                                loaTemplateEntity.setName(loaTemplateEntities.get(loa_template_sp.getSelectedItemPosition() - 1).getName());
                                loaTemplateId = loaTemplateEntity.getId();
                                loa_view_ll.setVisibility(View.VISIBLE);
                                sendRequestForLoaData();
                                getLoaDetails();

                            }
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        if (response.errorBody() != null) {
                            msg = response.errorBody().string();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }
    private void showConfirmationDialog() {
        FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                LOAApproveView_Updated.this);
        dialog.show(transaction, "dialog");
    }

    @Override
    public void onConfirmation(boolean status) {

        updateLOA();

    }
    private void reasonAlertDialog(final Date date, final long dateLong) {
        LayoutInflater li = LayoutInflater.from(context);
        View promptsView = li.inflate(R.layout.loa_comment_dialog, null);

        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(
                context);

        // set prompts.xml to alertdialog builder
        alertDialogBuilder.setView(promptsView);

        final EditText userInput = (EditText) promptsView
                .findViewById(R.id.reason_et);

        // set dialog message
        alertDialogBuilder
                .setCancelable(false)
                .setPositiveButton("OK",
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                // get user input and set it to result
                                // edit text
                                if (!userInput.getText().toString().isEmpty()) {
                                    dateInlong = date.getTime();
                                    String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
                                    sendLoaViewDetailsEntity.setLoaDate(date.getTime());
                                    sendLoaViewDetailsEntity.setLoaDateComment(userInput.getText().toString());
                                    sendLoaViewDetailsEntity.setLoaTemplateId(loaTemplateId);
                                    date_tv.setText(Html.fromHtml("<b>" + date_str + "</b>"));
                                    date_tv.setTextColor(Color.BLACK);

                                } else {
                                    Toast.makeText(context, "Please enter reason", Toast.LENGTH_SHORT)
                                            .show();
                                    reasonAlertDialog(date, dateLong);
                                    return;
                                }
                            }
                        })
                .setNegativeButton("Cancel",
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {
                                dialog.cancel();
                            }
                        });

        // create alert dialog
        AlertDialog alertDialog = alertDialogBuilder.create();

        alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialogInterface) {
//				date_tv.setText("");

            }
        });
        // show it
        alertDialog.show();

    }

    private void validateData() {

        sendLoaViewDetailsEntity.setWinCode(winCode);
        if (!roc_et.getText().toString().isEmpty()) {
            sendLoaViewDetailsEntity.setLoaNumber(roc_et.getText().toString());
        } else {
            Toast.makeText(context, getString(R.string.enter_roc), Toast.LENGTH_SHORT).show();
            return;
        }
        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())) {

        } else {
            if (!loaSignatureCaptured) {
                Toast.makeText(context, getString(R.string.signature_req), Toast.LENGTH_SHORT).show();
                return;
            }
        }


        if (date1 != null ) {
//			sendworkOrderDetailsEntity.setWoDateComment("");
        }else {
            Toast.makeText(context, getString(R.string.select_date), Toast.LENGTH_SHORT).show();
            return;
        }
//        String bdate=Utils.getStatusHistoryFormattedDate(date1);
//        String tdate=Utils.getStatusHistoryFormattedDate(date);
//        Log.e("date ", bdate+"  "+tdate);
//        if (!bdate.equals(tdate) &&sendLoaViewDetailsEntity.getLoaDateComment()!=null&&sendLoaViewDetailsEntity.getLoaDateComment().isEmpty()) {
//            Toast.makeText(context, getString(R.string.select_date), Toast.LENGTH_SHORT).show();
//        }


        sendLoaViewDetailsEntity.setLoaDescription(desc_et.getText().toString());
        sendLoaViewDetailsEntity.setLoaTemplateId(loaTemplateId);
        sendLoaViewDetailsEntity.setLoaDate(date1.getTime());


        showConfirmationDialog();
    }

    private void updateLOA() {
        progressBar.setVisibility(View.VISIBLE);
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(sendLoaViewDetailsEntity));
        mobileRequestEntity.setMilestoneAbbrevationLabel("" + SPHelper.getSP(context, "milestoneAbbrevationLabel"));
        mobileRequestEntity.setWinCode(winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.updateLOA(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("loaFormat", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.CREATED) {
                    edit_btn.setVisibility(View.VISIBLE);
                    generate_loa_btn.setVisibility(View.GONE);
                    Maincontainer.setVisibility(View.VISIBLE);
                    generate_loa_btn.setText(getString(R.string.generate_loa));
                    roc_et.setEnabled(false);
                    desc_et.setEnabled(false);
                    date_tv.setEnabled(false);
                    loa_template_sp.setEnabled(false);

                    Toast.makeText(context, getString(R.string.loa) + " updated successfully !", Toast.LENGTH_SHORT).show();
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }

}
