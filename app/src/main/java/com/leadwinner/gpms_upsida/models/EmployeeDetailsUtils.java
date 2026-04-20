package com.leadwinner.gpms_upsida.models;

import android.app.ProgressDialog;
import android.content.Context;
import android.util.Log;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.utils.Utils.dialog;


public class EmployeeDetailsUtils {
    /**
     * Get employee name designation string.
     *
     * @param empName        the emp name
     * @param empDesignation the emp designation
     * @return the string
     */
    public static String getEmployeeNameDesignation(String empName,String empDesignation){
        StringBuilder empData=new StringBuilder();

        if (empName!=null){
            empData.append(empName);
            if (empDesignation!=null){
                empData.append("(").append(empDesignation).append(")");
            }else {
                empData.append("-");
            }
        }else {
            empData.append("-");
        }
        return empData.toString();
    }
    /**
     * Gets employees for filter.
     *
     * @param context    the context
     * @param moduleName the module name
     */

    public static void getEmployeesForFilter(final Context context,String moduleName, boolean isFromRequisition) {
        dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));

        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.getFilterData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", response.body().toString());
                if (dialog!=null&&dialog.isShowing())dialog.dismiss();
                if (response.isSuccessful()) {

                    try {

                        JsonObject jsonObject = response.body().getAsJsonObject().get("response").getAsJsonObject();
                        JsonArray jsonArray = jsonObject.get("employeeFilter").getAsJsonObject().get("designations").getAsJsonArray();
                        JsonArray workApprovalStatuses = jsonObject.get("statusFilter").getAsJsonArray();
                        JsonArray clientFilter = jsonObject.get("clientFilter").getAsJsonArray();
                        if (!jsonArray.isJsonNull()) {
                            List<DropdownDataEntity> dataEntities = new ArrayList<>();
                            List<DropdownDataEntity> workStatuses = new ArrayList<>();
                            for (int i = 0; i < jsonArray.size(); i++) {
                                DropdownDataEntity dropdownDataEntity = new DropdownDataEntity();
                                dropdownDataEntity.setName(jsonArray.get(i).getAsJsonObject().get("employeeName").getAsString());
                                dropdownDataEntity.setDesignationName(jsonArray.get(i).getAsJsonObject().get("name").getAsString());
                                dropdownDataEntity.setCode(jsonArray.get(i).getAsJsonObject().get("employeeDesignationId").getAsString());
                                dataEntities.add(dropdownDataEntity);
                            }
                            for (int i = 0; i < workApprovalStatuses.size(); i++) {
                                DropdownDataEntity dropdownDataEntity = new DropdownDataEntity();
                                dropdownDataEntity.setName(workApprovalStatuses.get(i).getAsString());
                                dropdownDataEntity.setDesignationName("");
                                dropdownDataEntity.setCode(workApprovalStatuses.get(i).getAsString());
                                workStatuses.add(dropdownDataEntity);
                            }
                            List<DropdownDataEntity> clientFilterList = new ArrayList<>();
                            for (int i = 0; i < clientFilter.size(); i++) {
                                DropdownDataEntity dropdownDataEntity = new DropdownDataEntity();
                                dropdownDataEntity.setName(clientFilter.get(i).getAsJsonObject().get("clientName").getAsString());
                                dropdownDataEntity.setDesignationName(null);
                                dropdownDataEntity.setCode(clientFilter.get(i).getAsJsonObject().get("clientCode").getAsString());
                                clientFilterList.add(dropdownDataEntity);
                            }
                            List<DropdownDataEntity> ulbListData = new ArrayList<>();
                            if (jsonObject.get("employeeFilter").getAsJsonObject().has("ulbList")) {
                                JsonArray ulbList = jsonObject.get("employeeFilter").getAsJsonObject().get("ulbList").getAsJsonArray();
                                for (int i = 0; i < ulbList.size(); i++) {
                                    DropdownDataEntity dropdownDataEntity = new DropdownDataEntity();
                                    dropdownDataEntity.setName(ulbList.get(i).getAsJsonObject().get("ulbName").getAsString());
                                    dropdownDataEntity.setDesignationName(null);
                                    dropdownDataEntity.setCode(ulbList.get(i).getAsJsonObject().get("ulbCode").getAsString());
                                    ulbListData.add(dropdownDataEntity);
                                }
                            }
                            AlertFilterDailogUtils.getAlertDialogForFilter(context,dataEntities,dataEntities,workStatuses,clientFilterList,ulbListData,moduleName, isFromRequisition);

                        }


                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {

                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                if (dialog!=null&&dialog.isShowing())dialog.dismiss();

            }
        });
    }

}
