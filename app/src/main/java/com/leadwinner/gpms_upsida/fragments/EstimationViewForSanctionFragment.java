package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AreaHierarchyUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class EstimationViewForSanctionFragment extends Fragment implements
        Callback<LineEstimationEntity>, View.OnClickListener {
    View rootView;
    private TextView winCode_tv;
    private TextView description_tv;
    private TextView department_tv;
    private TextView location_tv;
    private TextView ulb_tv;
    private TextView parentWork;
    private TextView natureOfWork_tv;
    private TextView mainCategory_tv;
    private TextView typeOfWork_tv, ward_tv;
    private TextView subTypeOfWork_tv;
    private TextView fundType_tv;
    private TextView budgetHead_tv;
    private TextView function_tv;
    private TextView scheme_tv;
    private TextView subScheme_tv;
    private TextView functionariesHeader_tv;
    private TextView tv_recommended_by;
    private TextView is_go_work_lbl;
    private ProgressBar progressBar;
    private LineEstimationEntity lineEstimationEntity;
    private String winCode;
    private Context context;
    private View functionariesDivider_vw;
    private LinearLayout functionaries_ll;
    private TableRow parentWork_tr;
    private TableLayout area_details_list;
    private TextView tv_department;
    private TextView tv_estimationCreatedAt;
    private TextView is_go_tv;
    private TextView asn_doc_tv;
    private LinearLayout clientASNDetails;
    private LinearLayout userDeptASNDetails;
    private ImageView approvalLogs_iv;
    private TextView document_tv;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.line_estimation_details_for_asn, container, false);
        context = getActivity();
        progressBar = rootView.findViewById(R.id.progress_bar);
        winCode_tv = rootView.findViewById(R.id.wincode_tv);
        description_tv = rootView.findViewById(R.id.description_tv);
        department_tv = rootView.findViewById(R.id.department_tv);
        ward_tv = rootView.findViewById(R.id.ward_tv);
        location_tv = rootView.findViewById(R.id.location_tv);
        ulb_tv = rootView.findViewById(R.id.ulb_tv);
        parentWork = rootView.findViewById(R.id.parent_work_tv);
        natureOfWork_tv = rootView.findViewById(R.id.nature_of_work_tv);
        mainCategory_tv = rootView.findViewById(R.id.main_category_tv);
        typeOfWork_tv = rootView.findViewById(R.id.type_of_work_tv);
        subTypeOfWork_tv = rootView.findViewById(R.id.subtype_of_work_tv);
        parentWork_tr = rootView.findViewById(R.id.tr_parent);
        tv_department = rootView.findViewById(R.id.tv_department);
        asn_doc_tv = rootView.findViewById(R.id.asn_doc_tv);
        is_go_tv = rootView.findViewById(R.id.is_go_tv);
        clientASNDetails = rootView.findViewById(R.id.clientASNDetails);
        userDeptASNDetails = rootView.findViewById(R.id.userDeptASNDetails);
        document_tv = rootView.findViewById(R.id.document_tv);

        fundType_tv = rootView.findViewById(R.id.fund_type_tv);
        budgetHead_tv = rootView.findViewById(R.id.budget_head_tv);
        function_tv = rootView.findViewById(R.id.functions_tv);
        scheme_tv = rootView.findViewById(R.id.scheme_tv);
        subScheme_tv = rootView.findViewById(R.id.sub_scheme_tv);
        functionaries_ll = rootView.findViewById(R.id.functionaries_ll);
        functionariesHeader_tv = rootView.findViewById(R.id.functionaries_lbl_tv);
        functionariesDivider_vw = rootView.findViewById(R.id.functionaries_divider_vw);
        tv_recommended_by = rootView.findViewById(R.id.tv_recommended_by);
        is_go_work_lbl = rootView.findViewById(R.id.is_go_work_lbl);

        area_details_list = rootView.findViewById(R.id.area_details_list);
        approvalLogs_iv = rootView.findViewById(R.id.approvalLogs_iv);
        if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.EST.name())) {
            approvalLogs_iv.setVisibility(View.VISIBLE);
            approvalLogs_iv.setOnClickListener(this);

        }
        tv_department.setText("" + SPHelper.getSP(context, "departmentLabel"));
        is_go_work_lbl.setText("Is " + SPHelper.getSP(context, "udAsnLabel") + " Work");
        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        if (winCode.isEmpty()) {
            winCode = getArguments().getString("winCode", null);
            ((MainActivity)(context)).setAllStagesWorkWincode(winCode);
        }
        TextView estimationCreatedAt_title = rootView.findViewById(R.id.estimationCreatedAt_title);
        tv_estimationCreatedAt = rootView.findViewById(R.id.tv_estimationCreatedAt);
        estimationCreatedAt_title.setText( SPHelper.getSP(context, "estimationLabel")+"Created at ");
        asn_doc_tv.setOnClickListener(this);
        getLineEstimationInfo();
        ((MainActivity) context).setToolbarTitle(winCode);
        Utils.checkModuleVisibility(context, (ViewGroup) rootView);
        addMenuItem();
        return rootView;
    }
    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

    }
  /*  @Override
    public boolean onMenuItemClick(MenuItem item) {
       *//* Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        switch (item.getItemId()) {
            case R.id.doclist:
                Fragment fragment = new DocumentsForALLViewFragment();
                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                bundle.putString("win_code", winCode);
                String backStackName = fragment.getClass().getName();
                fragmentTransaction.addToBackStack(backStackName);
                fragment.setArguments(bundle);
                fragmentTransaction.replace(R.id.container, fragment);
                fragmentTransaction.commit();
                break;
            case R.id.alert_messages:
                AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel(getContext(), winCode, Utils.MODULES.INCP.name());
                alertsAndMessagesModel.getAlertsAndMessages(context, winCode, Utils.MODULES.INCP.name());
                break;
            default:
                break;
        }
        return false;*//*
    }*/

   /* @Override
    public void onStart() {
        super.onStart();

     //   ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.doc);
//        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.alerts_messages);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);

    }
    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }*/


    private void getLineEstimationInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
            progressBar.setVisibility(View.VISIBLE);
            mobileRequestEntity.setType(6);
            APIService apiService = ApiUtils.getAPIService();
            Log.e("API_called","Estimation");
            apiService.getEstDetailsInAsn(mobileRequestEntity).enqueue(this);
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    @Override
    public void onResponse(Call<LineEstimationEntity> call, Response<LineEstimationEntity> response) {
        if (response.isSuccessful()) {
            lineEstimationEntity = response.body();
            if (lineEstimationEntity != null) {
                populateData();
            }
        } else if (response.code() == Utils.UNAUTHORISED) {
            String msg = "Session expired";
            try {
                msg = response.errorBody().string();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            Utils.sessionExpired(context, "" + msg);
        } else {
            Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
        }

    }

    @Override
    public void onFailure(Call<LineEstimationEntity> call, Throwable t) {

        Toast.makeText(context,
                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                .show();
        progressBar.setVisibility(View.GONE);

    }

    /* private class GetLineEstimationDetailsTask extends AsyncTask<Void, Void, Void> {
         private final HttpHelper netHelper = new HttpHelper(context);

         @Override
         protected Void doInBackground(Void... params) {
             try {
                 lineEstimationEntity = netHelper.getLineEstimationForASNDetails(lineEstimationId);
                 Log.w("estimation", "e" + lineEstimationEntity);
             } catch (Exception e) {
                 Log.e(Utils.EXCEPTION,e.toString());
             }
             return null;
         }

         @Override
         protected void onPostExecute(Void aVoid) {
             super.onPostExecute(aVoid);
             if (lineEstimationEntity != null) {
                 populateData();
             }
         }
     }
 */
    @Override
    public void onDestroyView() {
        super.onDestroyView();
     /*   if (getLineEstimationDetailsTask != null) {
            getLineEstimationDetailsTask.cancel(true);
            getLineEstimationDetailsTask = null;
        }*/
    }

    private void populateData() {
        progressBar.setVisibility(View.GONE);
        winCode_tv.setText(lineEstimationEntity.getWinCode());
        description_tv.setText(lineEstimationEntity.getDescription());
        department_tv.setText(lineEstimationEntity.getDepartment());

        location_tv.setText(lineEstimationEntity.getLocation());
        ulb_tv.setText(lineEstimationEntity.getUlb());
        natureOfWork_tv.setText(lineEstimationEntity.getNatureOfWork());
        mainCategory_tv.setText(lineEstimationEntity.getMainCategory());
        if (lineEstimationEntity.getWorkType() != null) {
            typeOfWork_tv.setText(lineEstimationEntity.getWorkType().toString().replace(" ", "")
                    .replace("[", "").replace("]", ""));
        } else {
            typeOfWork_tv.setText("-");
        }
        subTypeOfWork_tv.setText(lineEstimationEntity.getWorkSubType());
//        modeOdAllotment_tv.setText(lineEstimationEntity.getModeOfAllotment());
//        estimatedAmount_tv.setText(getString(R.string.rupee) + lineEstimationEntity.getEstimatedAmount());
//        sanctionedAmount_tv.setText(getString(R.string.rupee) + lineEstimationEntity.getModeOfAllotment());
       if (lineEstimationEntity.getFundCode()!=null){
           if (lineEstimationEntity.getFundType()!=null){
               fundType_tv.setText(lineEstimationEntity.getFundCode()+" - "+lineEstimationEntity.getFundType());

           }else {
               fundType_tv.setText(lineEstimationEntity.getFundCode()+" - ");

           }
       }else {
           fundType_tv.setText(" - ");

       }
       if (lineEstimationEntity.getBudgetCode()!=null){
           if (lineEstimationEntity.getBudgetHeadName()!=null){
               budgetHead_tv.setText(lineEstimationEntity.getBudgetCode()+" - "+lineEstimationEntity.getBudgetHeadName());

           }else {
               budgetHead_tv.setText(lineEstimationEntity.getBudgetCode()+" - ");

           }
       }else {
           budgetHead_tv.setText(" - ");

       }
       if (lineEstimationEntity.getFunctionCode()!=null){
           if (lineEstimationEntity.getFunctionName()!=null){
               function_tv.setText(lineEstimationEntity.getFunctionCode()+" - "+lineEstimationEntity.getFunctionName());

           }else {
               function_tv.setText(lineEstimationEntity.getFunctionCode()+" - ");

           }
       }else {
           function_tv.setText(" - ");

       }
       if (lineEstimationEntity.getSchemeCode()!=null){
           if (lineEstimationEntity.getScheme()!=null){
               scheme_tv.setText(lineEstimationEntity.getSchemeCode()+" - "+lineEstimationEntity.getScheme());

           }else {
               scheme_tv.setText(lineEstimationEntity.getSchemeCode()+" - ");

           }
       }else {
           scheme_tv.setText(" - ");

       }
        if (lineEstimationEntity.getSubSchemeCode()!=null){
           if (lineEstimationEntity.getSubScheme()!=null){
               subScheme_tv.setText(lineEstimationEntity.getSubSchemeCode()+" - "+lineEstimationEntity.getSubScheme());

           }else {
               subScheme_tv.setText(lineEstimationEntity.getSubSchemeCode()+" - ");

           }
       }else {
            subScheme_tv.setText(" - ");

       }


        if (lineEstimationEntity.getRecommendedBy() != null) {
            tv_recommended_by.setText(lineEstimationEntity.getRecommendedBy());
        } else {
            tv_recommended_by.setText("-");
        }
        String wardLable, localityLable;
        wardLable = SPHelper.getSP(context, "wardLableName");
        localityLable = SPHelper.getSP(context, "localityLableName");

        if (lineEstimationEntity.getLocality() != null) {
            ward_tv.setText(lineEstimationEntity.getWard() + " ( " + wardLable + " ) - " +
                    lineEstimationEntity.getLocality() + " ( " + localityLable + " )");
        } else {
            ward_tv.setText(lineEstimationEntity.getWard() + " ( " + wardLable + " ) ");
        }

        if (lineEstimationEntity.isSkipAgreement()) {
            parentWork.setText(lineEstimationEntity.getParentWinCode() + " - " + lineEstimationEntity.getParentWorkName());
        } else {
            parentWork_tr.setVisibility(View.GONE);
        }
        if (lineEstimationEntity.isAdminSanctionedWork()) {
            is_go_tv.setText("Yes");
            clientASNDetails.setVisibility(View.GONE);
            userDeptASNDetails.setVisibility(View.GONE);
        } else {
            is_go_tv.setText("No");
            clientASNDetails.setVisibility(View.VISIBLE);
            userDeptASNDetails.setVisibility(View.VISIBLE);
        }

        if (lineEstimationEntity.getEstimationFile() == null) {
            document_tv.setText(" - ");
            document_tv.setTextColor(Color.WHITE);
        } else {
            document_tv.setText(lineEstimationEntity.getEstimationFile());

        }
        document_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (lineEstimationEntity.getEstimationFile() != null) {
                    try {
                        final String path = URLEncoder.encode(lineEstimationEntity.getEstimationFile(), "UTF-8").replace("+", "%20");
                        Utils.downloadFiles(context, path, path);
                    } catch (UnsupportedEncodingException e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

                }
            }
        });
        asn_doc_tv.setOnClickListener(view -> {
            if (lineEstimationEntity.getUdAsnFile() != null && !lineEstimationEntity.getUdAsnFile().isEmpty()) {
                try {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + lineEstimationEntity.getUdAsnFile()));
                    startActivity(browserIntent);
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
            }
        });
        tv_estimationCreatedAt.setText(DateAndTimeUtils.getFormattedDateTimeForQcInspection(lineEstimationEntity.getEstimationCreatedAt()));
		Utils.addFileNumberUI(context, winCode, lineEstimationEntity.getFileNumber(), (ViewGroup) rootView, 3, true, true, 2, new float[]{0.47f, 0.05f, 0.48f}, R.color.background);
        addFunctionaries();


        if (lineEstimationEntity.getAreas() != null && !lineEstimationEntity.getAreas().isEmpty()) {
            ArrayList<String> keyList = new ArrayList(lineEstimationEntity.getAreas().keySet());
            Collections.reverse(keyList);
            for (int i = keyList.size() - 1; i >= 0; i--) {
                //get key
                String key = keyList.get(i);
                String value = lineEstimationEntity.getAreas().get(key);

                View view = AreaHierarchyUtils.addAreaDetails(area_details_list, context, R.layout.area_details_item);
                TextView title = view.findViewById(R.id.title);
                TextView valuetv = view.findViewById(R.id.value);

                title.setText(key);
                valuetv.setText(value);

            }


        }
        Utils.changeLableText(context, (ViewGroup) rootView, lineEstimationEntity);


    }

    private void addFunctionaries() {
        List<FunctionariesEntity> functionariesList = lineEstimationEntity.getFunctionaries();
        Log.w("WorkDetailsFragment", "functionariesList : " + functionariesList);
        if (functionariesList != null && !functionariesList.isEmpty()) {
            for (int i = 0; i < functionariesList.size(); i++) {
                FunctionariesEntity entity = functionariesList.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View functionariesItem = inflater.inflate(R.layout.functionaries_item_new, null);
                functionariesItem.setBackgroundResource(R.color.background);

                functionaries_ll.addView(functionariesItem);

                //    TextView serialNo_tv = (TextView) functionariesItem.findViewById(R.id.serial_no_tv);
                TextView name_tv = functionariesItem.findViewById(R.id.name_tv);
                TextView designation_tv = functionariesItem.findViewById(R.id.designation_tv);

                //    serialNo_tv.setText((i + 1) + ".");
                name_tv.setText(entity.getName());
                designation_tv.setText(entity.getDesignation());
            }
        } else {
            functionariesHeader_tv.setVisibility(View.GONE);
            functionariesDivider_vw.setVisibility(View.GONE);
        }
    }
    @Override
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        bundle.putString("detailEstimatedId", "");
        bundle.putString("winCode", winCode);
        bundle.putString("workFlowType", "ESTIMATION");
        DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
        historyListFragment.setArguments(bundle);
        historyListFragment.setCancelable(false);
        historyListFragment.show(fragmentTransaction, "Dialog");
    }
}

