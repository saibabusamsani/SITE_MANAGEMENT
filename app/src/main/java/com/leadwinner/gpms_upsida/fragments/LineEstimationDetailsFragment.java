package com.leadwinner.gpms_upsida.fragments;

import static com.leadwinner.gpms_upsida.utils.Utils.changeLableName;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.AreaHierarchyUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.LabelUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A placeholder fragment containing a simple view.
 */
public class LineEstimationDetailsFragment extends Fragment implements Callback<LineEstimationEntity>,Toolbar.OnMenuItemClickListener {

    TableLayout area_details_list;
    View rootView;
    LinearLayout Maincontainer;
    LinearLayout userDeptASNDetails;
    private TextView winCode_tv;
    private TextView description_tv;
    private TextView department_tv;
    private TextView location_tv;
    private TextView ulb_tv;
    private TextView parentWork;
    private TextView natureOfWork_tv;
    private TextView mainCategory_tv;
    private TextView typeOfWork_tv;
    private TextView subTypeOfWork_tv;
    private TextView fundType_tv;
    private TextView budgetHead_tv;
    private TextView function_tv;
    private TextView scheme_tv;
    private TextView subScheme_tv;
    private TextView functionariesHeader_tv;
    private TextView tv_recommended_by;
    private TextView is_go_tv;
    private TextView tv_estimationCreatedAt;
    private ProgressBar progressBar;
    private LineEstimationEntity lineEstimationEntity;
    private String winCode;
    private Context context;
    private View functionariesDivider_vw;
    private LinearLayout functionaries_ll;
    private TableRow parentWork_tr;
    private boolean isEstimationApproved = false;
    private TextView document_tv;
    private TextView client_DeatilsLabel;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.fragment_line_estimate_details, container, false);
        context = getActivity();
        Maincontainer =rootView.findViewById(R.id.container);
        progressBar = rootView.findViewById(R.id.progress_bar);
        winCode_tv = rootView.findViewById(R.id.wincode_tv);
        description_tv = rootView.findViewById(R.id.description_tv);
        department_tv =rootView.findViewById(R.id.department_tv);
        location_tv = rootView.findViewById(R.id.location_tv);
        ulb_tv = rootView.findViewById(R.id.ulb_tv);
        parentWork = rootView.findViewById(R.id.parent_work_tv);
        parentWork_tr = rootView.findViewById(R.id.tr_parent);
        natureOfWork_tv =  rootView.findViewById(R.id.nature_of_work_tv);
        mainCategory_tv =  rootView.findViewById(R.id.main_category_tv);
        typeOfWork_tv = rootView.findViewById(R.id.type_of_work_tv);
        subTypeOfWork_tv = rootView.findViewById(R.id.subtype_of_work_tv);
        is_go_tv = rootView.findViewById(R.id.is_go_tv);
        TextView is_go_work_lbl = rootView.findViewById(R.id.is_go_work_lbl);
        userDeptASNDetails = rootView.findViewById(R.id.userDeptASNDetails);
        document_tv = rootView.findViewById(R.id.document_tv);
        TextView estimationCreatedAt_title = rootView.findViewById(R.id.estimationCreatedAt_title);
        tv_estimationCreatedAt = rootView.findViewById(R.id.tv_estimationCreatedAt);
        client_DeatilsLabel = rootView.findViewById(R.id.client_DeatilsLabel);
        estimationCreatedAt_title.setText(MessageFormat.format("{0} Created at ", SPHelper.getSP(context, LabelUtils.ESTIMATION_LABEL)));

        fundType_tv =  rootView.findViewById(R.id.fund_type_tv);
        budgetHead_tv =  rootView.findViewById(R.id.budget_head_tv);
        function_tv =  rootView.findViewById(R.id.functions_tv);
        scheme_tv =  rootView.findViewById(R.id.scheme_tv);
        subScheme_tv =  rootView.findViewById(R.id.sub_scheme_tv);
        functionaries_ll =  rootView.findViewById(R.id.functionaries_ll);
        functionariesHeader_tv =  rootView.findViewById(R.id.functionaries_lbl_tv);
        functionariesDivider_vw = rootView.findViewById(R.id.functionaries_divider_vw);
        tv_recommended_by =  rootView.findViewById(R.id.tv_recommended_by);
        area_details_list = rootView.findViewById(R.id.area_details_list);
        TextView tv_department =  rootView.findViewById(R.id.tv_department);
        tv_department.setText(MessageFormat.format("{0}", SPHelper.getSP(context, LabelUtils.DEPARTMENT_LABEL)));
        is_go_work_lbl.setText(MessageFormat.format("Is {0} Work", SPHelper.getSP(context, LabelUtils.UD_ASN_LABEL)));

        // wincode_lable.setText("" + SPHelper.getSP(context,"wincodeLabelName"));
        Utils.checkModuleVisibility(context, (ViewGroup) rootView);



        /*technicalSanctionNumber_tv = (TextView) rootView.findViewById(R.id.technical_sanction_number_tv);
        technicalSanctionDate_tv = (TextView) rootView.findViewById(R.id.technical_sanction_date_tv);
        technicalSanctionBy_tv = (TextView) rootView.findViewById(R.id.technical_sanction_by_tv);
        adminSanctionNumber_tv = (TextView) rootView.findViewById(R.id.admin_sanction_number_tv);
        adminSanctionDate_tv = (TextView) rootView.findViewById(R.id.admin_sanction_date_tv);
        adminSanctionBy_tv = (TextView) rootView.findViewById(R.id.admin_sanction_by_tv);*/

        winCode = getArguments().getString("winCode", null);
        ((MainActivity) (context)).setAllStagesWorkWincode(winCode);
      /*  if (getArguments().containsKey("isEstimationApproved")) {
            isEstimationApproved = getArguments().getBoolean("isEstimationApproved", false);
        }*/
        getLineEstimationInfo();
        changeLableName(context, (ViewGroup) rootView);
//        addMenu();
        return rootView;
    }

    //    private void addMenu() {
//        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
//                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);
//
//    }
    @Override
    public boolean onMenuItemClick(MenuItem item) {
        Bundle bundle = new Bundle();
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
        return false;
    }

    @Override
    public void onStart() {
        super.onStart();

        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.doc);
//        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.alerts_messages);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);

    }
    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        setHasOptionsMenu(false);
        super.onStop();
    }


    private void getLineEstimationInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            getLineEstimateView();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getLineEstimateView() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        Log.w("mobileRequetyinview", mobileRequestEntity.toString());
        APIService apiService = ApiUtils.getAPIService();
        apiService.getEstimationView(mobileRequestEntity).enqueue(this);
    }

    @Override
    public void onResponse(Call<LineEstimationEntity> call, Response<LineEstimationEntity> response) {
        progressBar.setVisibility(View.GONE);
        if (response.isSuccessful()) {
            lineEstimationEntity = response.body();
            populateData();
        } else if (response.code() == Utils.UNAUTHORISED) {
            String msg = "Session expired";
            try {
                msg = response.errorBody().string();
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            Utils.sessionExpired(context, "" + msg);
        } else {
            Toast.makeText(context,
                    getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                    .show();
        }

    }

    @Override
    public void onFailure(Call<LineEstimationEntity> call, Throwable t) {
        Toast.makeText(context,
                getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                .show();
        Log.w("Http", "" + t.toString());
        progressBar.setVisibility(View.GONE);
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            ((MainActivity) Objects.requireNonNull(getActivity())).toolbar.getMenu().clear();
            setHasOptionsMenu(false);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void populateData() {

        if (lineEstimationEntity.isEstimationApproved()) {
            isEstimationApproved = lineEstimationEntity.isEstimationApproved();
        }

        winCode_tv.setText(lineEstimationEntity.getWinCode());
        description_tv.setText(lineEstimationEntity.getDescription());
        department_tv.setText(lineEstimationEntity.getDepartment());
        tv_estimationCreatedAt.setText(DateAndTimeUtils.getFormattedDateTimeForQcInspection(lineEstimationEntity.getEstimationCreatedAt()));

   /*     String wardLable, localityLable;
        wardLable = SPHelper.getSP(context, "wardLableName");
        localityLable = SPHelper.getSP(context, "localityLableName");

        if (lineEstimationEntity.getLocality() != null) {
            ward_tv.setText(lineEstimationEntity.getWard() + " ( " + wardLable + " ) - " +
                    lineEstimationEntity.getLocality() + " ( " + localityLable + " )");
        } else {
            ward_tv.setText(lineEstimationEntity.getWard() + " ( " + wardLable + " ) ");
        }*/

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

        if (lineEstimationEntity.isSkipAgreement()) {
            parentWork.setText(MessageFormat.format("{0} - {1}", lineEstimationEntity.getParentWinCode(), lineEstimationEntity.getParentWorkName()));
        } else {
            parentWork_tr.setVisibility(View.GONE);
        }
        if (lineEstimationEntity.getRecommendedBy() != null) {
            tv_recommended_by.setText(lineEstimationEntity.getRecommendedBy());
        } else {
            parentWork_tr.setVisibility(View.GONE);
        }
//        modeOdAllotment_tv.setText(lineEstimationEntity.getModeOfAllotment());
//        estimatedAmount_tv.setText(getString(R.string.rupee) + lineEstimationEntity.getEstimatedAmount());
//        sanctionedAmount_tv.setText(getString(R.string.rupee) + lineEstimationEntity.getModeOfAllotment());
        if (lineEstimationEntity.getFundType() != null) {
            fundType_tv.setText(lineEstimationEntity.getFundType());
        } else {
            fundType_tv.setText(" - ");
        }
        budgetHead_tv.setText(lineEstimationEntity.getBudgetHeadName());
        function_tv.setText(lineEstimationEntity.getFunctionName());
        if (lineEstimationEntity.getScheme() != null) {
            scheme_tv.setText(lineEstimationEntity.getScheme());

        } else {
            scheme_tv.setText(" - ");
        }

        if (lineEstimationEntity.getSubScheme() != null) {
            subScheme_tv.setText(lineEstimationEntity.getSubScheme());

        } else {
            subScheme_tv.setText(" - ");
        }

        if (lineEstimationEntity.isAdminSanctionedWork() && Utils.isEnabled(context, Utils.MODULES.UDASN)) {
            is_go_tv.setText(R.string.yes);
            client_DeatilsLabel.setVisibility(View.GONE);
            userDeptASNDetails.setVisibility(View.GONE);
        } else {
            is_go_tv.setText(R.string.no);
            client_DeatilsLabel.setVisibility(View.VISIBLE);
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
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                }
            }
        });

        Utils.addFileNumberUI(context, winCode, lineEstimationEntity.getFileNumber(), (ViewGroup) rootView, 3, true, true, 2, new float[]{0.45f, 0.05f, 0.5f}, R.color.background);

        addFunctionaries();

        if (lineEstimationEntity.getAreas() != null && !lineEstimationEntity.getAreas().isEmpty()) {
            ArrayList<String> keyList = new ArrayList(lineEstimationEntity.getAreas().keySet());
            Collections.reverse(keyList);
            for (int i = keyList.size() - 1; i >= 0; i--) {
                //get key
                String key = keyList.get(i);
                String value = lineEstimationEntity.getAreas().get(key);

                View view = AreaHierarchyUtils.addAreaDetails(area_details_list, context, R.layout.area_details_item);
                TextView title = (TextView) view.findViewById(R.id.title);
                TextView valuetv = (TextView) view.findViewById(R.id.value);

                title.setText(key);
                valuetv.setText(value);

            }
        }
        try{
            Utils.changeLableText(context, (ViewGroup) rootView, lineEstimationEntity);
            if (!requireArguments().containsKey("isFromObservations")) {
                if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.EST.name())
                        && !isEstimationApproved && lineEstimationEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
                    ApprovalFlowHelper.loadApprovalView(context, "ESTIMATION", winCode, 0, (ViewGroup) Maincontainer, 1, "SUBMIT");
                }
                else if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.EST.name())&&isEstimationApproved&&
                        lineEstimationEntity.getNextApproverEmployeeId().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())){
                    Log.d("entity approval", "populateData: "+lineEstimationEntity.getNextApproverEmployeeId());
                    ((MainActivity)context).setFromFarwordApproved(true);
                    ApprovalFlowHelper.loadApprovalView(context, "ESTIMATION", winCode, 0, (ViewGroup) Maincontainer, 1, "SUBMIT");

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    private void addFunctionaries() {
        List<FunctionariesEntity> functionariesList = lineEstimationEntity.getFunctionaries();
        Log.w("WorkDetailsFragment", "functionariesList : " + functionariesList);
        if (functionariesList != null && !functionariesList.isEmpty()) {
            for (int i = 0; i < functionariesList.size(); i++) {
                FunctionariesEntity entity = functionariesList.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View functionariesItem = inflater.inflate(R.layout.functionaries_item_new, null);
                functionaries_ll.addView(functionariesItem);

                //    TextView serialNo_tv = (TextView) functionariesItem.findViewById(R.id.serial_no_tv);
                TextView name_tv = (TextView) functionariesItem.findViewById(R.id.name_tv);
                TextView designation_tv = (TextView) functionariesItem.findViewById(R.id.designation_tv);

                //    serialNo_tv.setText((i + 1) + ".");
                name_tv.setText(entity.getName());
                designation_tv.setText(entity.getDesignation());
            }
        } else {
            functionariesHeader_tv.setVisibility(View.GONE);
            functionariesDivider_vw.setVisibility(View.GONE);
        }
    }


}
