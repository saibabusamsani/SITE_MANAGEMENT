package com.leadwinner.gpms_upsida.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.dao.FunctionariesDAO;
import com.leadwinner.gpms_upsida.dao.WorkFunctonariesDAO;
import com.leadwinner.gpms_upsida.dao.entity.ApprovalFlowSubmissionEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.fragments.BOQCreateFragment;
import com.leadwinner.gpms_upsida.fragments.QCInspectionFragment;
import com.leadwinner.gpms_upsida.fragments.SanctionApprovalHistoryListFragment;
import com.leadwinner.gpms_upsida.fragments.WorkInceptionFragment;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class CreateApprovalFlowHelper
{

    String toEmpName="-1";
    static   String toEmpdesignationName="-1";
    static String employeeId="-1";

    static String approvalFlowComment="";
    /**
     * The Signature captured.
     */
    static  boolean signatureCaptured=false;
    static  boolean statusSelected=false;
    static  String status="";
    static  String moduleData="";
    String  modeOfExecution="-1";

    public static View view;
    public static ApprovalFlowSubmissionEntity approvalFlowSubmissionEntity = null;

    Context context;
    CreateApprovalFlowHelper(final Context context)
    {
        this.context=context;

    }

    public static  View loadApprovalView(final Context context, final String module, final String winCode,
                                         double estimateAmount , ViewGroup viewGroup, final int approvalType,
                                         final String buttonText)
    {
        LayoutInflater inflater = LayoutInflater.from(context);
        view = inflater.inflate(R.layout.approval_flow_common_page, null);
        String tag = UUID.randomUUID().toString();
        SPHelper.setSP(context,"approvalType",""+approvalType);
        toEmpdesignationName="-1";
        employeeId="-1";
        status="";
        moduleData="";

        final TextView comments_tv =  view.findViewById(R.id.comments_tv);
        final EditText comments_et = (EditText) view.findViewById(R.id.comments_et);
        final Spinner designation_spinner = (Spinner) view.findViewById(R.id.designation_spinner);
        final Spinner employee_spinner = (Spinner) view.findViewById(R.id.employee_spinner);
        final ImageView sign = (ImageView) view.findViewById(R.id.engg_signature_iv);
        final Button submit_btn = (Button) view.findViewById(R.id.submit_btn);
        final ImageView approvalLogs_iv = (ImageView) view.findViewById(R.id.approvalLogs_iv);
        final LinearLayout approval_btns = (LinearLayout) view.findViewById(R.id.approval_btns);
        final TextView signTitle = (TextView) view.findViewById(R.id.signTitle);
        final TextView status_tv = (TextView) view.findViewById(R.id.status_tv);
        status_tv.setText("Select Next Approver Employee");
        status_tv.setVisibility(View.GONE);
        submit_btn.setText(buttonText);

        comments_tv.setText(context.getString(R.string.comments)+" \n( Note*: Max characters limit is 1000 ) : ");

            approval_btns.setVisibility(View.GONE);
            submit_btn.setVisibility(View.GONE);
             signTitle.setVisibility(View.GONE);
             sign.setVisibility(View.GONE);

        approvalLogs_iv.setVisibility(View.GONE);
        approvalLogs_iv.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view)
            {
                Bundle bundle = new Bundle();
                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

                FragmentTransaction fragmentTransaction = manager.beginTransaction();
                bundle.putString("detailEstimatedId", "");
                bundle.putString("winCode", winCode);
                bundle.putString("workFlowType", module);
                DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                historyListFragment.setArguments(bundle);
                historyListFragment.setCancelable(false);
                historyListFragment.show(fragmentTransaction, "Dialog");

            }
        });
        approvalFlowSubmissionEntity =new ApprovalFlowSubmissionEntity();

        submit_btn.setOnClickListener(view -> getValidateData(winCode,module,context,comments_et));


        sign.setOnClickListener(view -> {
            Intent intent = new Intent(context, SignatureActivity.class);
            ((Activity)context).startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);

        });
//        if(view.getParent()!=null)
//        {
//            ((ViewGroup) view.getParent()).removeView(view);
//        }
        viewGroup.addView(view);

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context))
        {
            getDesignationsToDropDown(context,winCode,module,estimateAmount,designation_spinner,employee_spinner);

        } else {

            if (module.equals(Utils.ApprovalStages.NEW_BOQ.name())||
                    module.equals(Utils.ApprovalStages.INCP.name()))
            {
                showOfflineDesignations(context,module,winCode,context.getContentResolver(),designation_spinner,employee_spinner);


            }
            else if (module.equals(Utils.ApprovalStages.QC_INSPECTION.name()))
            {
                showOfflineDesignations(context,module,winCode,context.getContentResolver(),designation_spinner,employee_spinner);

            }else {
                Toast.makeText(context,
                        context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                        .show();
            }
        }
        comments_et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                approvalFlowComment=comments_et.getText().toString();
                Log.d("ApprovalFlow", "Comment entered: " + approvalFlowComment);
            }
        });
    return  view;
    }

    public static void getDesignationsToDropDown(final Context context,final String winCode,final String module,final double estiAmount, final Spinner spinner, final Spinner employee_spinner) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setRequiredOtherDetails(false);
        mobileRequestEntity.setWinCode(winCode);
        mobileRequestEntity.setStatus("SUBMITTED");
        mobileRequestEntity.setEsimatedAmount(estiAmount);
        if (module.equals("ESTIMATION"))
        {
            mobileRequestEntity.setSanctionType("10");
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context,"estimationLabel"));
        }else if (module.equals(Utils.ApprovalStages.LOA.name()))
        {
            mobileRequestEntity.setSanctionType("11");

        }
        else if (module.equals(Utils.ApprovalStages.IPWA.name()))
        {
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context,"inPrincipalWorkApprovalLabel"));
            mobileRequestEntity.setSanctionType("12");

        }  else if (module.equals(Utils.ApprovalStages.UDASN.name()))
        {
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context,"udAsnLabel"));
            mobileRequestEntity.setSanctionType("13");

        } else if (module.equals(Utils.ApprovalStages.NEW_BOQ.name()))
        {
            mobileRequestEntity.setNotificationModuleLabelName(SPHelper.getSP(context,"newBoqLabel"));
            mobileRequestEntity.setSanctionType("14");

        }
        else if (module.equals(Utils.ApprovalStages.QC_INSPECTION.name()))
        {
            mobileRequestEntity.setSanctionType("15");

        }else if (module.equals(Utils.ApprovalStages.INCP.name()))
        {
            mobileRequestEntity.setSanctionType("0");

        }else if (module.equals(Utils.ApprovalStages.EOAT.name()))
        {
            mobileRequestEntity.setSanctionType("17");

        }else if (module.equals(Utils.ApprovalStages.DPR.name()))
        {
            mobileRequestEntity.setSanctionType("8");

        }else if (module.equals(Utils.ApprovalStages.TES.name()))
        {
            mobileRequestEntity.setSanctionType("3");

        }else if (module.equals(Utils.ApprovalStages.FB.name()))
        {
            mobileRequestEntity.setSanctionType("4");

        }
        else if (module.equals(Utils.ApprovalStages.WO.name()))
        {
            mobileRequestEntity.setSanctionType("18");

        }
        apiService.getDesignationsForApprovals(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    JsonObject jsonObject=response.body().getAsJsonObject().get("response").getAsJsonObject();

                  try {

                     /* List<DesignationEntity> designationlistEntity =new Gson().fromJson(jsonObject.get("designations").getAsJsonArray(),new TypeToken<List <DesignationEntity>>(){}.getType());

                    if (designationlistEntity != null) {
                        final List<String> designationsList = new ArrayList<>();
                        designationsList.add("Select Designation");
                        final List<String> idList = new ArrayList<>();
                        idList.add("-1");
                        for (DesignationEntity entity : designationlistEntity) {
                            designationsList.add(entity.getName());
                            idList.add(entity.getId());
                        }
                        populateDesignationListToSpinner(spinner,employee_spinner,designationsList,
                                idList,winCode,context,module);
                    }*/

                      final List<String> designationsList = new ArrayList<>();
                      List<DesignationEntity> designationlistEntity=null;
                      final List<String> idList = new ArrayList<>();
                      if (jsonObject.has("designations")){
                          designationlistEntity = new Gson().fromJson(jsonObject.get("designations").getAsJsonArray(), new TypeToken<List<DesignationEntity>>() {
                          }.getType());
                          if (designationlistEntity != null) {
                              designationsList.add("Select Designation");
                              idList.add("-1");
                              for (DesignationEntity entity : designationlistEntity) {
                                  designationsList.add(entity.getName());
                                  idList.add(entity.getId());
                              }
                          }
                      }



                      if (jsonObject.has("isRigidApprovalFlow")&&jsonObject.get("isRigidApprovalFlow").getAsBoolean()){

                          if (!jsonObject.get("hasNoPermission").getAsBoolean()){
                              if (!jsonObject.get("isLastDesignation").getAsBoolean()){


                                  populateDesignationListToSpinner(spinner, employee_spinner, designationsList,
                                          idList, winCode, context,module,true);
                              }else {
                                  Toast.makeText(context, "Please add employee to hierarchy", Toast.LENGTH_SHORT).show();
                              }
                          }else {
                              Toast.makeText(context, "Employee does not have appropriate permissions", Toast.LENGTH_SHORT).show();
                          }
                      }else {

                          populateDesignationListToSpinner(spinner, employee_spinner, designationsList,
                                  idList, winCode, context,module,false);
                      }

                      if(jsonObject.has("badgeType")&&jsonObject.get("badgeType").getAsInt()==5){
                          Toast.makeText(context, ""+jsonObject.get("message").getAsString(), Toast.LENGTH_SHORT).show();
                      }

                    if(jsonObject.has("hasOTP")&&jsonObject.get("hasOTP").getAsBoolean()){
                         approvalFlowSubmissionEntity.setHasOTP(true);
                                  }



                   } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                }else if(response.code()== Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());

            }
        });
    }

    private static void populateDesignationListToSpinner(final Spinner designation_spn, final Spinner employee_spinner, final List<String> designationsList,
                                                         final List<String> idList, final String winCode,
                                                         final Context context, final String module, final boolean isRigidApprovalFlow) {

      //  CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, designationsList);

         ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item, designationsList);
        designation_spn.setAdapter(adapter);
        designation_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                String selectedDesignationId = idList.get(designation_spn.getSelectedItemPosition());
                toEmpdesignationName = designationsList.get(designation_spn.getSelectedItemPosition());
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    getEmployessToDropDown(context, employee_spinner, winCode, selectedDesignationId);
                } else {

                    if (module.equals(Utils.ApprovalStages.NEW_BOQ.name())) {
                        Utils.showOfflineDialog(context, new BOQCreateFragment());

                    } else if (module.equals(Utils.ApprovalStages.QC_INSPECTION.name())) {
                        Utils.showOfflineDialog(context, new QCInspectionFragment());

                    } else if (module.equals(Utils.ApprovalStages.INCP.name())) {
                        Utils.showOfflineDialog(context, new WorkInceptionFragment());

                    } else {
                        Toast.makeText(context,
                                context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                                .show();
                    }

                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });

        if (isRigidApprovalFlow) {
            designation_spn.setSelection(1);
            designation_spn.setEnabled(false);
        } else {
            designation_spn.setEnabled(true);

        }
    }
    public static void getEmployessToDropDown(final Context context,final Spinner spinner,String winCode,String selectedDesignationId) {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, selectedDesignationId);
        mobileRequestEntity.setWinCode(winCode);
        apiService.getEmployeesForAsn(mobileRequestEntity).enqueue(new Callback<List<EmployeNamesListEntity>>() {
            @Override
            public void onResponse(Call<List<EmployeNamesListEntity>> call, Response<List<EmployeNamesListEntity>> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    try {
                        Log.w("getEmployessToDrop", response.body().size()+"  "+response.toString());
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    List<EmployeNamesListEntity>   employeeNamesList = response.body();
                    if (employeeNamesList != null)
                    {
                        final List<String> namesList = new ArrayList<>();
                        namesList.add("Select Employee");
                        final List<String> employeeIdList = new ArrayList<>();
                        employeeIdList.add("-1");
                        final List<String> empDesignationList = new ArrayList<>();
                        empDesignationList.add("Select designation");

                        for (EmployeNamesListEntity entity : employeeNamesList) {
                            namesList.add(entity.getEmployeeName());
                            employeeIdList.add(entity.getEmployeeDesignationId());
                            empDesignationList.add(entity.getDesignation());
                        }
                        populateEmployeeNamesList(context,spinner,namesList, empDesignationList,
                                employeeIdList);
                    }
                } else if(response.code()== Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<List<EmployeNamesListEntity>> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });

    }


    /*
     *   passing Emp names,id,designation to ArrayList. From arrayList we fetching info on Selected position assiging to variables
     *  toEmpName,toEmpdesignationName,employeeId
     * **/
    private static void populateEmployeeNamesList(final Context context, final Spinner employee_spn,
                                                  final List<String> namesList, final List<String> empDesignationList,
                                                  final List<String> employeeIdList) {

      //  CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, namesList);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item, namesList);
        employee_spn.setAdapter(adapter);


        employee_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {

                employeeId = employeeIdList.get(employee_spn.getSelectedItemPosition());
                 }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
            }

        });
    }



    public static ApprovalFlowSubmissionEntity getValidateData(String winCode,String module, Context context, EditText comments_et) {


            if (!employeeId.equals("-1")) {
                approvalFlowSubmissionEntity.setNextApproverEmployeeId(employeeId);
            } else {
                Toast.makeText(context, context.getString(R.string.select_next_approver), Toast.LENGTH_SHORT)
                        .show();


                return null;
            }




            if ((status.equals("REVERTED"))
                    && comments_et.getText().toString().isEmpty()) {
                Toast.makeText(context, context.getString(R.string.please_comments), Toast.LENGTH_SHORT)
                        .show();
                return null;
            }

            approvalFlowSubmissionEntity.setWinCode(winCode);

           /* if (!signatureCaptured) {
                Toast.makeText(context, context.getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
                //  submit_btn.setEnabled(true);
                return null;
            }*/




            approvalFlowSubmissionEntity.setType(module);
            approvalFlowSubmissionEntity.setStatus(status);
            approvalFlowSubmissionEntity.setComments(approvalFlowComment);


            //After validating total information we are showing Conformation dialog
         /*   CreateApprovalFlowHelper createApprovalFlowHelper =new CreateApprovalFlowHelper(context);
            createApprovalFlowHelper.showConfirmationDialog(context,status,module);*/

     return approvalFlowSubmissionEntity;

    }

    public   void showConfirmationDialog (final Context context, String status , final String module ) {
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
        alertDialog.setTitle("Confirmation..");
        alertDialog.setMessage("Are sure you want to "+status+" this?");
        alertDialog.setPositiveButton(context.getString(R.string.yes), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {

                sendData(context,module);
            }
        });
        alertDialog.setNegativeButton(context.getString(R.string.no), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        alertDialog.show();
    }



    public static void activityResult(int requestCode, int resultCode, Intent data)
    {

        if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
                && resultCode == Activity.RESULT_OK) {
            String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);

            String encodedImage = Utils.convertToBase64Sign(path);
            Drawable sign = Drawable.createFromPath(path);
            ImageView engg_signature_iv=(ImageView)view.findViewById(R.id.engg_signature_iv);
            //adminSanctionToBeCheckedEntity.setSignature(encodedImage);
            engg_signature_iv.setImageDrawable(sign);
            signatureCaptured = true;
        }


    }




    private void sendData(final Context context, String module) {
        final ProgressDialog  progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        String data=getData(moduleData,new Gson().toJson(approvalFlowSubmissionEntity));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, data);
        APIService apiService = ApiUtils.getAPIService();
        apiService.saveApprovals(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                Log.e("response",response.toString());
                if (response.code() == Utils.CREATED) {
                   /* LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context.getContentResolver(), loginDetails.getEmployeeDesignationId());
                    int count=unreadCountEntity.getUnreadAsnCount();
                    UnreadCountDAO.updateUnreadCount(context.getContentResolver(), Utils.ReadStatusType.ESTIMATION, loginDetails.getEmployeeDesignationId(), --count);
                    Utils.requestForCounts(context,context.getContentResolver());
                 */
                    Toast.makeText(context, context.getString(R.string.submitted), Toast.LENGTH_SHORT).show();
                    ((MainActivity) context).onBack();
                }else if(response.code()== Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {

                    Toast.makeText(context, context.getString(R.string.failed), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });
    }
    public static String getData(String  json1, String  json2)
    {
        try {
            JSONObject JSON1 = new JSONObject(json1);
            JSONObject JSON2 = new JSONObject(json2);
            while (JSON2.keys().hasNext())
            {
                String key=JSON2.keys().next();
                JSON2.put(key, JSON1.get(key));

            }

            return JSON2.toString();
        } catch (JSONException e) {
            throw new RuntimeException("JSON Exception" + e);
        }}


    public static void showOfflineDesignations(final Context context, String module, String winCode,
                                               ContentResolver resolver, final Spinner designationsSpinner,
                                               final Spinner empNamesSpinner)
    {
        final List<FunctionariesEntity> entities = new ArrayList<>();
        final List<String> employeeDesignationIds = new ArrayList<>();
        List<String> designations = new ArrayList<>();
        final List<String> employee = new ArrayList<>();

        designations.add("Select Designation");
        if (module.equals(Utils.ApprovalStages.INCP.name()))
        {
            entities.addAll(FunctionariesDAO.getAllFunctionaries(context));
            for (FunctionariesEntity  functionariesEntity : entities) {
               if (!designations.contains(functionariesEntity.getDesignation())){
                   designations.add(functionariesEntity.getDesignation());
               }
            }

        }else {
       final List<String> functionariesIds = WorkFunctonariesDAO.getFunctIdList(winCode,context);


        for (String ids : functionariesIds) {
            FunctionariesEntity functionariesEntity = FunctionariesDAO.getFunctionaries(context, ids);
            designations.add(functionariesEntity.getDesignation());
            entities.add(functionariesEntity);
        }
        }
        ArrayAdapter<String> designationsSpinnerAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, designations);
     //   CustomSpinnerForEoatDesiAdapter designationsSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, designations);
        designationsSpinner.setAdapter(designationsSpinnerAdapter);
        designationsSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l)
            {

                if (designationsSpinner.getSelectedItemPosition()!=0) {
                    employee.clear();
                    employee.add("Select Employee");
                    String empdesId=Utils.getLoginDetails(context).getEmployeeDesignationId();

                    for (int i1 = 0; i1 < entities.size(); i1++) {
                        if (entities.get(i1).getDesignation().equals(designationsSpinner.getSelectedItem() + "")&&
                                !entities.get(i1).getId().equals(empdesId)) {
                            employee.add(entities.get(i1).getEmployeeName());
                            employeeDesignationIds.add(entities.get(i1).getId());
                        }

                    }
                    Log.w("employeeId",designationsSpinner.getSelectedItem()+"  des");

                    showOfflineEmployeeDropDown(context, employee, employeeDesignationIds,empNamesSpinner);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });




    }


    public static void  showOfflineEmployeeDropDown(Context context, List<String> employees, final List<String> employeeDesignationIds, final Spinner empNamesSpinner)
    {
        ArrayAdapter<String> empNamesListAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, employees);

        //   CustomSpinnerForEoatDesiAdapter empNamesListAdapter = new CustomSpinnerForEoatDesiAdapter(context, employees);
        empNamesSpinner.setAdapter(empNamesListAdapter);
        empNamesSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (empNamesSpinner.getSelectedItemPosition()!=0)
                {
                    try {
                        Log.w("employeeId",employeeDesignationIds.get(empNamesSpinner.getSelectedItemPosition()-1));
                        employeeId=employeeDesignationIds.get(empNamesSpinner.getSelectedItemPosition()-1);
                        Log.w("employeeId",employeeId);

                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                }else{
                    employeeId="-1";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

    }

}
