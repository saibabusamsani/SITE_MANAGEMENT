package com.leadwinner.gpms_upsida.models;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.fragments.ContractorAnalyticsFragment;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.leadwinner.gpms_upsida.utils.Utils.dialog;

public class ContractorDetailsUtils {
    /**
     * Gets contractor data.
     *
     * @param context      the context
     * @param contractorId the contractor id
     */

    public static void getContractorData(final Context context,String contractorId) {
        dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        Log.e("geatPermission1223","--"+contractorId+"--");

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setContractorCode(contractorId);
        apiService.getContractorView(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                try {
                    Log.w("Http", contractorId+" -- "+response.body().toString());

                    if (dialog!=null&&dialog.isShowing())dialog.dismiss();
                    if (response.isSuccessful()) {
                        showContractorDetails(context,response.body().getAsJsonObject());

                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            msg = response.errorBody().string();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } else {

                    }

                }catch (Exception e){
                    e.printStackTrace();
                    if (dialog!=null&&dialog.isShowing())dialog.dismiss();

                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                if (dialog!=null&&dialog.isShowing())dialog.dismiss();

            }
        });
    }

    /**
     * Contractor details selection.
     *
     * @param context        the context
     * @param contractorCode the contractor code
     */
    public static void contractorDetailsSelection(final Context context, String contractorCode) {
        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.selection_popup, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setView(alertLayout);
            alert.setCancelable(true);
            final Button contractor_history_btn = (Button) alertLayout.findViewById(R.id.contractor_history_btn);
            final Button contractor_details_btn = (Button) alertLayout.findViewById(R.id.contractor_details_btn);
            final Button close = (Button) alertLayout.findViewById(R.id.close);
            final AlertDialog dialog = alert.create();
            contractor_history_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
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
                }
            });
            contractor_details_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    getContractorData(context,contractorCode);
                }
            });
            close.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });

            dialog.show();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
            e.printStackTrace();
        }
    }
    /*
     * Below method shows details of a contractor*/
    public static void showContractorDetails(final Context context, JsonObject jsonObject) {
        String[] keys={"mobileNumber","name","email","pan","tinNumber","aadharNumber","address","gstNumber","company","bankAccount","bankName","ifscCode","contactPerson","sacNumber","hsnNumber"};
        List<String> keysList= Arrays.asList(keys);
        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.contractor_details_popup, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setView(alertLayout);
            alert.setCancelable(true);
            final Button ok_btn = (Button) alertLayout.findViewById(R.id.ok_btn);
            final LinearLayout detailsLl =  alertLayout.findViewById(R.id.detailsLl);
            Set<Map.Entry<String, JsonElement>> entries = jsonObject.get("response").getAsJsonObject().entrySet();//will return members of your object
            for (Map.Entry<String, JsonElement> entry: entries) {
                if (keysList.contains(entry.getKey())){
                    View row = inflater.inflate(R.layout.row_item, null);
                    TextView title=row.findViewById(R.id.title);
                    TextView value=row.findViewById(R.id.value);
                    title.setText(StringUtils.capitalize(StringUtils.join(StringUtils.splitByCharacterTypeCamelCase(entry.getKey()), StringUtils.SPACE)));
                    if (entry.getValue().isJsonNull()){
                        value.setText("-");
                    }else {
                        value.setText(entry.getValue().getAsString());
                    }
                    detailsLl.addView(row);
                }

            }
            final AlertDialog dialog = alert.create();
            ok_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                }
            });

            dialog.show();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
            e.printStackTrace();
        }
    }

}
