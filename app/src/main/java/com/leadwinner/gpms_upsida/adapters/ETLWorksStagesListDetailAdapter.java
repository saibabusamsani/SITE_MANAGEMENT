package com.leadwinner.gpms_upsida.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ETLMigratedWorksStagesDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by parvez on 10/01/2020.
 */
public class ETLWorksStagesListDetailAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<ETLMigratedWorksStagesDetailsEntity> etlMigratedWorksStagesDetailsEntities;

    public ETLWorksStagesListDetailAdapter(Context context, List<ETLMigratedWorksStagesDetailsEntity> etlMigratedWorksStagesDetailsEntities) {
        inflater = LayoutInflater.from(context);
        this.etlMigratedWorksStagesDetailsEntities = etlMigratedWorksStagesDetailsEntities;
        this.context = context;
    }

    @Override
    public int getCount() {
        return etlMigratedWorksStagesDetailsEntities.size();
    }

    @Override
    public Object getItem(int position) {
        return etlMigratedWorksStagesDetailsEntities.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final ETLMigratedWorksStagesDetailsEntity etlMigratedWorksStagesDetailsEntity = (ETLMigratedWorksStagesDetailsEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.etl_works_stages_list_detail, parent, false);
            holder = new ViewHolder();
            holder.serial_no_tv = convertView.findViewById(R.id.serial_no_tv);
            holder.winCode_workname_label = convertView.findViewById(R.id.winCode_workname_label);
            holder.main_category_tv = convertView.findViewById(R.id.main_category_tv);
            holder.type_of_work_tv = convertView.findViewById(R.id.type_of_work_tv);
            holder.nature_of_work_tv = convertView.findViewById(R.id.nature_of_work_tv);
            holder.est_amt_tv = convertView.findViewById(R.id.est_amt_tv);
            holder.ecv_tv = convertView.findViewById(R.id.ecv_tv);
            holder.work_stages_tv = convertView.findViewById(R.id.work_stages_tv);
            holder.functionaries_tv = convertView.findViewById(R.id.functionaries_tv);


            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }


        holder.serial_no_tv.setText(MessageFormat.format("{0}", position + 1));


        holder.winCode_workname_label.setText(MessageFormat.format("{0}\n{1}", etlMigratedWorksStagesDetailsEntity.getWinCode(), etlMigratedWorksStagesDetailsEntity.getWorkName()));
        holder.ecv_tv.setText(Utils.getAmount(etlMigratedWorksStagesDetailsEntity.getEstimatedContractValue()));
        holder.main_category_tv.setText(MessageFormat.format("{0}", etlMigratedWorksStagesDetailsEntity.getMainCategory()));
        holder.type_of_work_tv.setText(MessageFormat.format("{0}", etlMigratedWorksStagesDetailsEntity.getTypeOfWorks()));
        if(etlMigratedWorksStagesDetailsEntity.getNatureOfWork()!=null) {
            holder.nature_of_work_tv.setText(MessageFormat.format("{0}", etlMigratedWorksStagesDetailsEntity.getNatureOfWork()));
        }
        else {
            holder.nature_of_work_tv.setText("-");
        }
        holder.work_stages_tv.setText(MessageFormat.format("{0}", etlMigratedWorksStagesDetailsEntity.getMigrationStage()));
        holder.est_amt_tv.setText(Utils.getAmount(etlMigratedWorksStagesDetailsEntity.getEstimatedAmount()));

        holder.functionaries_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getFunctionaries(etlMigratedWorksStagesDetailsEntity.getWinCode());

            }
        });

        Utils.changeLableName(context, (ViewGroup) convertView);
        return convertView;
    }

    static class ViewHolder {
        private TextView serial_no_tv;
        private TextView winCode_workname_label;
        private TextView main_category_tv;
        private TextView type_of_work_tv;
        private TextView nature_of_work_tv;
        private TextView est_amt_tv;
        private TextView ecv_tv;
        private TextView work_stages_tv;
        private TextView functionaries_tv;

    }

    public void getFunctionaries(String winCode){
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getFunctionaries(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if(response.isSuccessful()){
                    if(response.body()!=null){
                        List<FunctionariesEntity> functionariesEntities = new Gson().fromJson(response.body().getAsJsonArray(),new TypeToken<List<FunctionariesEntity>>(){}.getType());
                        openDialog(functionariesEntities);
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
                    Toast.makeText(context,R.string.toast_login_failure, Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {

            }
        });
    }

    public void openDialog(List<FunctionariesEntity> functionariesEntities){

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View alertLayout = inflater.inflate(R.layout.alert_dialog_for_functionaries, null);
        AlertDialog.Builder alert = new AlertDialog.Builder(context);
        alert.setTitle(Html.fromHtml("<font color='#333333'>" + "Functionaries" + "</font>"));
        alert.setIcon(R.drawable.ic_launcher);
        alert.setView(alertLayout);
        alert.setCancelable(true);

        final Button ok_btn = alertLayout.findViewById(R.id.ok_btn);
        final AlertDialog dialog = alert.create();
        final ListView listView = alertLayout.findViewById(R.id.stages_list);
        if(functionariesEntities!=null){
            AlertDialogFunctionariesAdapter alertDialogFunctionariesAdapter = new AlertDialogFunctionariesAdapter(context,functionariesEntities);
            listView.setAdapter(alertDialogFunctionariesAdapter);
            Utils.expandListView(listView);
        }

        ok_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }
}
