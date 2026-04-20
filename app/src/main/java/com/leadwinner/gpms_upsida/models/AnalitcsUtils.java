package com.leadwinner.gpms_upsida.models;

import android.app.ProgressDialog;
import android.content.Context;
import android.util.Log;
import android.view.Gravity;
import android.widget.Toast;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.utils.Utils.dialog;
import static com.leadwinner.gpms_upsida.utils.Utils.getApprovalFlowConstant;

public class AnalitcsUtils {

    public static void getAnalitcsByModule(final Context context, String moduleName) {
        dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));

        APIService apiService = ApiUtils.getAPIService();
        Log.e("getPermission1223", "--" + moduleName + "--");

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWorkStage(moduleName);
        apiService.getAnaliticsByModule(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                try {
                    if (dialog != null && dialog.isShowing()) dialog.dismiss();
                    if (response.isSuccessful()) {
                        JsonObject jsonObject = Objects.requireNonNull(response.body()).getAsJsonObject().get("response").getAsJsonObject();
                        if (jsonObject.get("approvedCount").getAsInt() == 0 && jsonObject.get("pendingCount").getAsInt() == 0) {
                            Toast toast = Toast.makeText(context, context.getString(R.string.no_data_found), Toast.LENGTH_SHORT);
                            toast.setGravity(Gravity.CENTER, 0, 0);
                            toast.show();
                        } else {
                            AlertFilterDailogUtils.getAlertDialogForBOQExecution(context, getApprovalFlowConstant(moduleName), jsonObject);

                        }
                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            msg = Objects.requireNonNull(response.errorBody()).string();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    if (dialog != null && dialog.isShowing()) dialog.dismiss();

                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                if (dialog != null && dialog.isShowing()) dialog.dismiss();

            }
        });
    }

    public static void addAnalyticsButtn(Context context, String moduleName) {
        try {
            boolean ii = Utils.isApprovalFlowEnabled(context, getApprovalFlowConstant(moduleName));
            Log.e("getPermission1223", ii + "--" + moduleName + "--" + getApprovalFlowConstant(moduleName));
            if (ii) {
                try {
                    ((MainActivity) context).toolbar.getMenu().clear();
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
                ((MainActivity) context).toolbar.inflateMenu(R.menu.analytics);
                ((MainActivity) context).toolbar.setOnMenuItemClickListener(item -> {
                    getAnalitcsByModule(context, moduleName);
                    return false;
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

}
