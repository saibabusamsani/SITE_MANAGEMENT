package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.FunctionariesDAO;
import com.leadwinner.gpms_upsida.dao.entity.ContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.AreaHierarchyUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A placeholder fragment containing a simple view.
 */
public class LOASnapshot extends Fragment {

    private TextView lineEstimateNo_tv;
    private TextView name_tv;
    private TextView ecv_tv;
    private TextView estimateAmount_tv;
    private TextView department_tv;
    private TextView locality_tv;
    private TextView natureOfWork_tv;
    private TextView mainCategory_tv;
    private TextView typeOfWork_tv;
    private TextView contractorName_tv;
    private TextView address_tv;
    private TextView contactNo_tv;
    private TextView email_tv;
    private TextView code_tv;
    private TextView regdNo_tv;
    private TextView panNo_tv;
    private TextView tinNo_tv;
    private TextView aadharNo_tv;
    private TextView technicalSanctionNumber_tv;
    private TextView technicalSanctionDate_tv;
    private TextView technicalSanctionBy_tv;
    private TextView adminSanctionNumber_tv;
    private TextView adminSanctionDate_tv;
    private TextView adminSanctionBy_tv;
    private TextView workLocation_tv, locality_lable, ward_lable;
    private TextView tv_recommended_by;
    private LinearLayout functionaries_ll;
    private ProgressBar progressBar;
    private WorkEntity workEntity;
    private String winCode;
    private Context context;
    private TextView work_identification_no_tv;
    private TextView tv_admin_sanc_loa_snap,tv_adminsanc_no,tv_admin_sanc_date,tv_admin_sanc_by,tv_admin_sanc_amount;
    private TextView parentWork;
    private TextView tv_department;
    private TextView tsn_tv;
    private TextView tsn_no_tv;
    private TextView tsn_date_tv;
    private TextView tsn_by_tv;
    private TableRow parentWork_tr;
    TableLayout area_details_list;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.loa_snapshot, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        progressBar.setVisibility(View.GONE);
        lineEstimateNo_tv = (TextView) rootView.findViewById(R.id.line_estimate_no_tv);
        name_tv = (TextView) rootView.findViewById(R.id.name_tv);
        ecv_tv = (TextView) rootView.findViewById(R.id.ecv_tv);
        estimateAmount_tv = (TextView) rootView.findViewById(R.id.estimated_amount_tv);
        department_tv = (TextView) rootView.findViewById(R.id.department_tv);
        locality_tv = (TextView) rootView.findViewById(R.id.locality_tv);
        locality_lable = (TextView) rootView.findViewById(R.id.locality_lable);
        ward_lable = (TextView) rootView.findViewById(R.id.ward_lable);
        natureOfWork_tv = (TextView) rootView.findViewById(R.id.nature_of_work_tv);
        mainCategory_tv = (TextView) rootView.findViewById(R.id.main_category_tv);
        typeOfWork_tv = (TextView) rootView.findViewById(R.id.type_of_work_tv);
        contractorName_tv = (TextView) rootView.findViewById(R.id.contractor_name_tv);
        address_tv = (TextView) rootView.findViewById(R.id.address_tv);
        contactNo_tv = (TextView) rootView.findViewById(R.id.contact_no_tv);
        email_tv = (TextView) rootView.findViewById(R.id.email_tv);
        code_tv = (TextView) rootView.findViewById(R.id.code_tv);
        regdNo_tv = (TextView) rootView.findViewById(R.id.regd_no_tv);
        panNo_tv = (TextView) rootView.findViewById(R.id.pan_no_tv);
        tinNo_tv = (TextView) rootView.findViewById(R.id.tin_no_tv);
        aadharNo_tv = (TextView) rootView.findViewById(R.id.aadhar_no_tv);
        technicalSanctionNumber_tv = (TextView) rootView.findViewById(R.id.technical_sanction_number_tv);
        technicalSanctionDate_tv = (TextView) rootView.findViewById(R.id.technical_sanction_date_tv);
        technicalSanctionBy_tv = (TextView) rootView.findViewById(R.id.technical_sanction_by_tv);
        adminSanctionNumber_tv = (TextView) rootView.findViewById(R.id.admin_sanction_number_tv);
        adminSanctionDate_tv = (TextView) rootView.findViewById(R.id.admin_sanction_date_tv);
        adminSanctionBy_tv = (TextView) rootView.findViewById(R.id.admin_sanction_by_tv);
        functionaries_ll = (LinearLayout) rootView.findViewById(R.id.functionaries_ll);
        workLocation_tv = (TextView) rootView.findViewById(R.id.ward_tv);
        tv_recommended_by= (TextView) rootView.findViewById(R.id.tv_recommended_by);
        work_identification_no_tv=(TextView)rootView.findViewById(R.id.work_identification_no_tv);
        tv_admin_sanc_loa_snap=(TextView) rootView.findViewById(R.id.tv_admin_sanc_loa_snap);
        tv_adminsanc_no=(TextView) rootView.findViewById(R.id.tv_admin_sanc_number);
        tv_admin_sanc_date=(TextView) rootView.findViewById(R.id.tv_admin_sanc_date);
        tv_admin_sanc_by=(TextView) rootView.findViewById(R.id.tv_admin_sanc_by);

        tsn_tv = (TextView)rootView.findViewById(R.id.tsn_tv);
        tsn_no_tv = (TextView)rootView.findViewById(R.id.tsn_no_tv);
        tsn_date_tv = (TextView)rootView.findViewById(R.id.tsn_date_tv);
        tsn_by_tv = (TextView)rootView.findViewById(R.id.tsn_by_tv);


        parentWork = (TextView) rootView.findViewById(R.id.parent_work_tv);
        tv_department = (TextView)rootView.findViewById(R.id.tv_department);
        parentWork_tr = (TableRow) rootView.findViewById(R.id.tr_parent);
        area_details_list = (TableLayout) rootView.findViewById(R.id.area_details_list);

        context = getActivity();

        ward_lable.setText("" + SPHelper.getSP(context, "wardLableName"));
        locality_lable.setText("" + SPHelper.getSP(context, "localityLableName"));

        tv_admin_sanc_loa_snap.setText("" + SPHelper.getSP(context,"adminSanctionLabel"));
        tv_adminsanc_no.setText("" + SPHelper.getSP(context,"adminSanctionLabel") + " Number ");
        tv_admin_sanc_date.setText("" + SPHelper.getSP(context,"adminSanctionLabel") + " Date ");
        tv_admin_sanc_by.setText("" + SPHelper.getSP(context,"adminSanctionLabel") + " By ");

        tsn_tv.setText("" + SPHelper.getSP(context,"technicalSanctionLabel"));
        tsn_no_tv.setText("" + SPHelper.getSP(context,"technicalSanctionLabel")+ " Number");
        tsn_date_tv.setText("" + SPHelper.getSP(context,"technicalSanctionLabel")+ " Date");
        tsn_by_tv.setText("" + SPHelper.getSP(context,"technicalSanctionLabel") + " By");

        tv_department.setText("" + SPHelper.getSP(context,"departmentLabel"));

        winCode = getArguments().getString("win_code", null);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                /*getWorksTask = new GetWorksTask();
                getWorksTask.execute();*/
            getWorksInfo();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }

        Utils.checkModuleVisibility(context,(ViewGroup) rootView);

        return rootView;
    }


    private void getWorksInfo() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getSnashotDetails(mobileRequestEntity).enqueue(new Callback<WorkEntity>() {
            @Override
            public void onResponse(Call<WorkEntity> call, Response<WorkEntity> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    workEntity = response.body();
                    try {
                        if (workEntity != null) {
                            populateData();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }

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
            public void onFailure(Call<WorkEntity> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });

    }

    /*  private class GetWorksTask extends AsyncTask<Void, Void, Void> {

          @Override
          protected Void doInBackground(Void... params) {
              try {
                  workEntity = netHelper.getWorkDetails(workId);
              } catch (Exception e) {
                  Log.e(Utils.EXCEPTION,e.toString());
              }
              return null;
          }

          @Override
          protected void onPostExecute(Void aVoid) {
              super.onPostExecute(aVoid);
              if (workEntity != null) {
                  populateData();
              }
          }
      }
  */
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        /*if (getWorksTask != null) {
            getWorksTask.cancel(true);
            getWorksTask = null;
        }*/
    }

    private void populateData() {
        try {
        progressBar.setVisibility(View.GONE);
        ((MainActivity) context).setToolbarTitle("" + workEntity.getSubject());
        lineEstimateNo_tv.setText(workEntity.getLineEstimateNumber());
        name_tv.setText(workEntity.getSubject());
        ecv_tv.setText(Utils.getAmount(workEntity.getEstimatedContractValue()));
        estimateAmount_tv.setText(Utils.getAmount(workEntity.getEstimateAmount()));
        department_tv.setText(workEntity.getDepartment());
        // ward_tv.setText(workEntity.getWard());

        // ward_tv.setText(workEntity.getDistrict()+" (D) - "+workEntity.getMandal()+" (M) - "+workEntity.getVillage()+" (V) ");
/*        if(workEntity.getWorkLocationType() == 1){
            ward_tv.setText(workEntity.getDistrictName()+" (D) - "+workEntity.getMandalName()+" (M) - "+workEntity.getVillageName()+" (V) ");
            ll_parliament.setVisibility(View.VISIBLE);
            ll_assembly.setVisibility(View.VISIBLE);
            if(workEntity.getParliamentaryConstituency() != null && workEntity.getAssemblyConstituency()!=null){
                parliamentry_tv.setText(""+workEntity.getParliamentaryConstituency());
                assembly_tv.setText(""+workEntity.getAssemblyConstituency());
            }else {
                parliamentry_tv.setText("-");
                assembly_tv.setText("-");
            }
        }else {
            ward_tv.setText(workEntity.getCapitalCityRegion()+"");
            ll_parliament.setVisibility(View.GONE);
            ll_assembly.setVisibility(View.GONE);

        }*/
        if (workEntity.isSkipAgreement() == true){
                parentWork.setText(workEntity.getParentWinCode()+" - " + workEntity.getParentWorkName() );
            } else {
                parentWork_tr.setVisibility(View.GONE);
            }

        if (workEntity.getLocality() != null) {
            locality_tv.setText(workEntity.getLocality());
        } else {
            locality_tv.setText(" - ");
        }
        natureOfWork_tv.setText(workEntity.getNatureOfWork());
        mainCategory_tv.setText(workEntity.getMainCategory());
        typeOfWork_tv.setText(workEntity.getWorkType().toString().replace(" ","")
                .replace("[","").replace("]",""));
        work_identification_no_tv.setText(workEntity.getWinCode());
        workLocation_tv.setText(workEntity.getWard());
        if(workEntity.getRecommendedBy()!=null) {
            tv_recommended_by.setText(workEntity.getRecommendedBy());
        }else {
            tv_recommended_by.setText("-");
        }
        ContractorEntity contractorEntity = workEntity.getContractor();
        if (contractorEntity != null) {
            contractorName_tv.setText(contractorEntity.getName());
            address_tv.setText(contractorEntity.getAddress());
            contactNo_tv.setText(contractorEntity.getMobileNumber());
            if(contractorEntity.getEmail()!=null){
                email_tv.setText(contractorEntity.getEmail());
            }else{
                email_tv.setText(" - ");
            }
            code_tv.setText(contractorEntity.getCode());
            regdNo_tv.setText(contractorEntity.getRegistrationNumber());
            panNo_tv.setText(contractorEntity.getPan());
            if(contractorEntity.getTinNumber()!=null) {
                tinNo_tv.setText(contractorEntity.getTinNumber());
            }else{
                tinNo_tv.setText(" - ");
            }
            aadharNo_tv.setText(contractorEntity.getAadharNumber());
        }

        ContractorEntity contractorArchiveEntity = workEntity.getContractorEntity();
        if (contractorArchiveEntity != null) {
            contractorName_tv.setText(contractorArchiveEntity.getName());
            address_tv.setText(contractorArchiveEntity.getAddress());
            contactNo_tv.setText(contractorArchiveEntity.getMobileNumber());
            if(contractorArchiveEntity.getEmail()!=null){
                email_tv.setText(contractorArchiveEntity.getEmail());
            }else{
                email_tv.setText(" - ");
            }
            code_tv.setText(contractorArchiveEntity.getCode());
            regdNo_tv.setText(contractorArchiveEntity.getRegistrationNumber());
            panNo_tv.setText(contractorArchiveEntity.getPan());
            if(contractorArchiveEntity.getTinNumber()!=null){
                tinNo_tv.setText(contractorArchiveEntity.getTinNumber());
            }else{
                tinNo_tv.setText(" - ");
            }
            aadharNo_tv.setText(contractorArchiveEntity.getAadharNumber());
        }

        technicalSanctionNumber_tv.setText(workEntity.getTechnicalSanctionNumber());
        if (workEntity.getTechnicalSanctionDate() != 0) {
            technicalSanctionDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(workEntity.getTechnicalSanctionDate())));
        }
        if(workEntity.getTechnicalSanctionBy()!=null && !workEntity.getTechnicalSanctionBy().isEmpty())
        {
            technicalSanctionBy_tv.setText(workEntity.getTechnicalSanctionBy());
        }
        else {
            technicalSanctionBy_tv.setText(" -  ");
        }
        if(workEntity.getAdminSanctionNumber()!=null && !workEntity.getAdminSanctionNumber().isEmpty())
        {
            adminSanctionNumber_tv.setText(workEntity.getAdminSanctionNumber());
        }
        else
        {
            adminSanctionBy_tv.setText(" - ");
        }

            if (workEntity.getAdminSanctionDate() != 0) {
                adminSanctionDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(workEntity.getAdminSanctionDate())));
            }

        if(workEntity.getAdminSanctionBy()!=null && !workEntity.getAdminSanctionBy().isEmpty())
        {
            adminSanctionBy_tv.setText(workEntity.getAdminSanctionBy());
        }
        else
        {
            adminSanctionBy_tv.setText(" - ");
        }
        if (workEntity.getAdminSanctionDate() != 0) {
            adminSanctionDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(workEntity.getAdminSanctionDate())));
        }
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        boolean isArchive = getArguments().getBoolean("is_archive", false);
            if (loginDetails.isAdmin() || loginDetails.isSuperAdmin() || isArchive) {
                //addFunctionariesForArchive();
                addFunctionaries();
            } else {
                addFunctionaries();
                //  addFunctionariesForArchive();
            }


            JsonObject jsonObject=null;
            if (loginDetails.isAdmin() || loginDetails.isSuperAdmin() || isArchive) {
                jsonObject= workEntity.getAreas();

            } else
            {
                jsonObject= new JsonParser().parse(getArguments().getString("areaDetails")).getAsJsonObject();

            }

            setAreaDetails(jsonObject);

        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }


    }
    public void setAreaDetails(JsonObject areaDetails)
    {

        LinkedHashMap<String,String> map = new Gson().fromJson(areaDetails, new TypeToken<LinkedHashMap<String, String>>(){}.getType());
        ArrayList<String> keyList = new ArrayList(map.keySet());
        Collections.reverse(keyList);
        for (int i = keyList.size() - 1; i >= 0; i--) {
            //get key
            String key = keyList.get(i);
            String value = map.get(key);

            View  view =  AreaHierarchyUtils.addAreaDetails(area_details_list, context, R.layout.area_details_item);
            TextView title =(TextView)view.findViewById(R.id.title);
            TextView valuetv =(TextView)view.findViewById(R.id.value);

            title.setText(key);
            valuetv.setText(value);

        }

    }

    private void addFunctionariesForArchive() {
        for (FunctionariesEntity entity : workEntity.getFunctionariesData()) {
            LayoutInflater inflater = LayoutInflater.from(context);
            View functionariesItem = inflater.inflate(R.layout.functionaries_item_new, null);
            functionaries_ll.addView(functionariesItem);

            TextView name_tv = (TextView) functionariesItem.findViewById(R.id.name_tv);
            TextView designation_tv = (TextView) functionariesItem.findViewById(R.id.designation_tv);

            name_tv.setText(entity.getEmployeeName());
            designation_tv.setText(entity.getDesignationName());

        }

    }


    private void addFunctionaries() {
        List<String> functonariesIdList = workEntity.getFunctionaries();

        for (String ids : functonariesIdList) {
            FunctionariesEntity functionariesEntity = FunctionariesDAO.getFunctionaries(context, ids);

            LayoutInflater inflater = LayoutInflater.from(context);
            View functionariesItem = inflater.inflate(R.layout.functionaries_item_new, null);
            functionaries_ll.addView(functionariesItem);

            TextView name_tv = (TextView) functionariesItem.findViewById(R.id.name_tv);
            TextView designation_tv = (TextView) functionariesItem.findViewById(R.id.designation_tv);

            name_tv.setText(functionariesEntity.getEmployeeName());
            designation_tv.setText(functionariesEntity.getDesignation());

        }

    }
}
