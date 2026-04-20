package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ASNTSNTechnicalFinancialBiddingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WorkStageActivityLogsFragment extends Fragment {

    private View rootView;
    private Context context;
    private LinearLayout parent_asn_tsn_ll;
    private LinearLayout asn_tsn_ll;
    private LinearLayout parent_technical_evalution_ll;
    private LinearLayout technical_evalution_ll;
    private LinearLayout parent_financial_bidder_ll;
    private LinearLayout financial_bidder_ll;
    private LinearLayout parent_nomination_ll;
    private LinearLayout nomination_ll;

    private TextView work_name_tv;
    private TextView category_tv;
    private TextView scheme_tv;
    private TextView admin_tech_sanc_tv;
    private String winCode;
    private List<ASNTSNTechnicalFinancialBiddingEntity> asnTsnLogList;
    private List<ASNTSNTechnicalFinancialBiddingEntity> technicalEvalutionLogList;
    private List<ASNTSNTechnicalFinancialBiddingEntity> financialBiddingLogList;
    private List<ASNTSNTechnicalFinancialBiddingEntity> nominationLogList;
    private WorkEntity workEntity;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.workstage_activity_log_fragment, container, false);
            context = getActivity();
            parent_asn_tsn_ll = (LinearLayout) rootView.findViewById(R.id.parent_asn_tsn_ll);
            asn_tsn_ll = (LinearLayout) rootView.findViewById(R.id.asn_tsn_ll);
            parent_technical_evalution_ll = (LinearLayout) rootView.findViewById(R.id.parent_technical_evalution_ll);
            technical_evalution_ll = (LinearLayout) rootView.findViewById(R.id.technical_evalution_ll);
            parent_financial_bidder_ll = (LinearLayout) rootView.findViewById(R.id.parent_financial_bidder_ll);
            financial_bidder_ll = (LinearLayout) rootView.findViewById(R.id.financial_bidder_ll);
            parent_nomination_ll = (LinearLayout) rootView.findViewById(R.id.parent_nomination_ll);
            nomination_ll = (LinearLayout) rootView.findViewById(R.id.nomination_ll);
            work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
            category_tv = (TextView) rootView.findViewById(R.id.category_tv);
            scheme_tv = (TextView) rootView.findViewById(R.id.scheme_tv);
            admin_tech_sanc_tv = (TextView)rootView.findViewById(R.id.admin_tech_sanc_tv);

            asnTsnLogList = new ArrayList<ASNTSNTechnicalFinancialBiddingEntity>();
            technicalEvalutionLogList = new ArrayList<ASNTSNTechnicalFinancialBiddingEntity>();
            financialBiddingLogList = new ArrayList<ASNTSNTechnicalFinancialBiddingEntity>();
            nominationLogList = new ArrayList<ASNTSNTechnicalFinancialBiddingEntity>();

            admin_tech_sanc_tv.setText("" + SPHelper.getSP(getContext(),"adminSanctionLabel") + " and "+"" +SPHelper.getSP(getContext(),"technicalSanctionLabel"));
            workEntity = new WorkEntity();
            winCode = ((MainActivity) context).getAllStagesWorkWincode();
            ((MainActivity) context).setToolbarTitle(((MainActivity) context).getAllStagesWorkWincode());
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getData();
            } else {
                Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
            }
        }
        Utils.changeLableName(context,(ViewGroup)rootView);

        return rootView;
    }

    private void getData() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        apiService.getActivityLists(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.d("onResponse", "onResponse: "+response.toString());
                dialog.dismiss();

                if (response.isSuccessful()) {

                    JsonObject jsonObject1=response.body().getAsJsonObject();
                    JsonArray asnTsnJsonArray=jsonObject1.getAsJsonArray("asntsnApprovalLogs");
                    JsonArray technicalEvalutionJsonArray=jsonObject1.getAsJsonArray("technicalevalutionApprovalLogs");
                    JsonArray financialBiddingJsonArray=jsonObject1.getAsJsonArray("financialBiddingApprovalLogs");
                    JsonArray nominationJsonArray=jsonObject1.getAsJsonArray("nominationApprovalLogs");
                    JsonObject workInfo=jsonObject1.getAsJsonObject("workInfo");

                    asnTsnLogList = new Gson().fromJson(asnTsnJsonArray, new TypeToken<List<ASNTSNTechnicalFinancialBiddingEntity>>() {
                    }.getType());
                    technicalEvalutionLogList = new Gson().fromJson(technicalEvalutionJsonArray, new TypeToken<List<ASNTSNTechnicalFinancialBiddingEntity>>() {
                    }.getType());
                    financialBiddingLogList = new Gson().fromJson(financialBiddingJsonArray, new TypeToken<List<ASNTSNTechnicalFinancialBiddingEntity>>() {
                    }.getType());
                    nominationLogList = new Gson().fromJson(nominationJsonArray, new TypeToken<List<ASNTSNTechnicalFinancialBiddingEntity>>() {
                    }.getType());
                    workEntity=new Gson().fromJson(workInfo, new TypeToken<WorkEntity>() {
                    }.getType());
                    populate();


                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    dialog.dismiss();
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }


    public void populate() {

        work_name_tv.setText(""+workEntity.getSubject());
       if (workEntity.getMainCategory()!=null)
       {
           category_tv.setText(""+workEntity.getMainCategory());
       }else
       {
           category_tv.setText(" - ");

       }if (workEntity.getScheme()!=null)
       {
           scheme_tv.setText(""+workEntity.getScheme());
       }else
       {
           scheme_tv.setText(" - ");

       }

        if(asnTsnLogList!=null && !asnTsnLogList.isEmpty()){
            for (int i = 0; i < asnTsnLogList.size(); i++) {
                ASNTSNTechnicalFinancialBiddingEntity entity = asnTsnLogList.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View view = inflater.inflate(R.layout.work_stage_activity_log_item, null);
                TextView note_no_tv=(TextView)view.findViewById(R.id.note_no_tv);
                TextView status_tv=(TextView)view.findViewById(R.id.status_tv);
                TextView comment_tv=(TextView)view.findViewById(R.id.comment_tv);
                TextView employee_tv=(TextView)view.findViewById(R.id.employee_tv);
                TextView date_tv=(TextView)view.findViewById(R.id.date_tv);
                TextView recommand_tv=(TextView)view.findViewById(R.id.recommand_tv);

                note_no_tv.setText("Note no #"+(i+1));
                status_tv.setText(""+entity.getStatus());

                if(entity.getNoteFile()!=null){
                    comment_tv.setText(Html.fromHtml(entity.getNoteFile()));
                }else{
                    comment_tv.setText(" - ");
                }
                if(entity.getComments()!=null){
                    comment_tv.setText(Html.fromHtml(entity.getComments()));
                }else{
                    comment_tv.setText(" - ");
                }
                employee_tv.setText(""+entity.getEmployeeName()+"\n"+entity.getEmployeeDesignationName());

                if(entity.getCreatedAt()!=0){
                    date_tv.setText(""+ DateAndTimeUtils.getFormattedDateTimeWithoutSeconds(new Date(entity.getCreatedAt())));
                }else {
                    date_tv.setText(" - ");
                }

                if (entity.getModeOfAllotment()!=null){
                    recommand_tv.setVisibility(View.VISIBLE);
                    recommand_tv.setText(Html.fromHtml("<b>"+"Recommended Mode of Execution: "+"</b>"+entity.getModeOfAllotment()));
                }else{
                    recommand_tv.setVisibility(View.GONE);
                }
            asn_tsn_ll.addView(view);
            }
        }


        if(technicalEvalutionLogList!=null && !technicalEvalutionLogList.isEmpty()){
            for (int i = 0; i < technicalEvalutionLogList.size(); i++) {
                ASNTSNTechnicalFinancialBiddingEntity entity = technicalEvalutionLogList.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View view = inflater.inflate(R.layout.work_stage_activity_log_item, null);
                TextView note_no_tv=(TextView)view.findViewById(R.id.note_no_tv);
                TextView status_tv=(TextView)view.findViewById(R.id.status_tv);
                TextView comment_tv=(TextView)view.findViewById(R.id.comment_tv);
                TextView employee_tv=(TextView)view.findViewById(R.id.employee_tv);
                TextView date_tv=(TextView)view.findViewById(R.id.date_tv);
                TextView recommand_tv=(TextView)view.findViewById(R.id.recommand_tv);
                recommand_tv.setVisibility(View.GONE);

                note_no_tv.setText("Note no #"+(i+1));
//                status_tv.setVisibility(View.GONE);
                if (entity.getStatus()!=null){
                    status_tv.setText(""+entity.getStatus());
                }else {
                    status_tv.setText(" - ");

                }
                if(entity.getNoteFile()!=null){
                    comment_tv.setText(Html.fromHtml(entity.getNoteFile()));
                }else{
                    comment_tv.setText(" - ");
                }
               if (entity.getEmployeeDesignationName()!=null){
                   employee_tv.setText(""+entity.getEmployeeName()+"\n"+entity.getEmployeeDesignationName());
               }else {
                   employee_tv.setText(" - ");

               }

                if(entity.getCreatedAt()!=0){
                    date_tv.setText(""+DateAndTimeUtils.getFormattedDateTimeWithoutSeconds(new Date(entity.getCreatedAt())));
                }else {
                    date_tv.setText(" - ");
                }
                technical_evalution_ll.addView(view);
            }
        }else {
            parent_technical_evalution_ll.setVisibility(View.GONE);
        }

        if(financialBiddingLogList!=null && !financialBiddingLogList.isEmpty()){
            for (int i = 0; i < financialBiddingLogList.size(); i++) {
                ASNTSNTechnicalFinancialBiddingEntity entity = financialBiddingLogList.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View view = inflater.inflate(R.layout.work_stage_activity_log_item, null);
                TextView note_no_tv=(TextView)view.findViewById(R.id.note_no_tv);
                TextView status_tv=(TextView)view.findViewById(R.id.status_tv);
                TextView comment_tv=(TextView)view.findViewById(R.id.comment_tv);
                TextView employee_tv=(TextView)view.findViewById(R.id.employee_tv);
                TextView date_tv=(TextView)view.findViewById(R.id.date_tv);
                TextView recommand_tv=(TextView)view.findViewById(R.id.recommand_tv);
                recommand_tv.setVisibility(View.GONE);
                note_no_tv.setText("Note no #"+(i+1));
//                status_tv.setVisibility(View.GONE);
                if (entity.getStatus()!=null){
                    status_tv.setText(""+entity.getStatus());
                }else {
                    status_tv.setText(" - ");

                }
                if(entity.getComments()!=null){
                    comment_tv.setText(Html.fromHtml(entity.getComments()));
                }else{
                    comment_tv.setText(" - ");
                }
                if(entity.getNoteFile()!=null){
                    comment_tv.setText(Html.fromHtml(entity.getNoteFile()));
                }else{
                    comment_tv.setText(" - ");
                }
                employee_tv.setText(""+entity.getEmployeeName()+"\n"+entity.getEmployeeDesignationName());

                if(entity.getCreatedAt()!=0){
                    date_tv.setText(""+DateAndTimeUtils.getFormattedDateTimeWithoutSeconds(new Date(entity.getCreatedAt())));
                }else {
                    date_tv.setText(" - ");
                }
                financial_bidder_ll.addView(view);
            }
        }else {
            parent_financial_bidder_ll.setVisibility(View.GONE);
        }

        if(nominationLogList!=null && !nominationLogList.isEmpty()){
            for (int i = 0; i < nominationLogList.size(); i++) {
                ASNTSNTechnicalFinancialBiddingEntity entity = nominationLogList.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View view = inflater.inflate(R.layout.work_stage_activity_log_item, null);
                TextView note_no_tv=(TextView)view.findViewById(R.id.note_no_tv);
                TextView status_tv=(TextView)view.findViewById(R.id.status_tv);
                TextView comment_tv=(TextView)view.findViewById(R.id.comment_tv);
                TextView employee_tv=(TextView)view.findViewById(R.id.employee_tv);
                TextView date_tv=(TextView)view.findViewById(R.id.date_tv);
                TextView recommand_tv=(TextView)view.findViewById(R.id.recommand_tv);
                recommand_tv.setVisibility(View.GONE);
                note_no_tv.setText("Note no #"+(i+1));
                if (entity.getStatus()!=null){
                    status_tv.setText(""+entity.getStatus());
                }else {
                    status_tv.setText(" - ");

                }
                if(entity.getNoteFile()!=null){
                    comment_tv.setText(Html.fromHtml(entity.getNoteFile()));
                }else{
                    comment_tv.setText(" - ");
                }
                employee_tv.setText(""+entity.getCurrentApproverName()+"\n"+entity.getCurrentApproverDesignation());

                if(entity.getCreatedAt()!=0){
                    date_tv.setText(""+DateAndTimeUtils.getFormattedDateTimeWithoutSeconds(new Date(entity.getCreatedAt())));
                }else {
                    date_tv.setText(" - ");
                }
                nomination_ll.addView(view);
            }
        }else {
            parent_nomination_ll.setVisibility(View.GONE);
        }

    }
}
