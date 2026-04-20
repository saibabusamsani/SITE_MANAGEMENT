package com.leadwinner.gpms_upsida.adapters;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UserDepartmentWorksListEntity;
import com.leadwinner.gpms_upsida.fragments.FragmentImageFullViewForInceptionView;
import com.leadwinner.gpms_upsida.models.WorkStagesUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by parvez on 10/01/2020.
 */
public class UserDepartmentWiseWorksListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<UserDepartmentWorksListEntity> lineEstimatesList;
    private final int type;

    public UserDepartmentWiseWorksListAdapter(Context context, List<UserDepartmentWorksListEntity> lineEstimatesList, int type) {
        inflater = LayoutInflater.from(context);
        this.lineEstimatesList = lineEstimatesList;
        this.context = context;
        this.type = type;
    }

    @Override
    public int getCount() {
        return lineEstimatesList.size();
    }

    @Override
    public Object getItem(int position) {
        return lineEstimatesList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final UserDepartmentWorksListEntity userDepartmentWorksListEntity = (UserDepartmentWorksListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.user_dept_wise_works_list_item, parent, false);
            holder = new ViewHolder();
            holder.serial_no_tv = convertView.findViewById(R.id.serial_no_tv);
            holder.winCode_workname_label = convertView.findViewById(R.id.winCode_workname_label);
            holder.ecv_tv = convertView.findViewById(R.id.ecv_tv);
            holder.agreement_amount = convertView.findViewById(R.id.agreement_amount);
            holder.physical_stage = convertView.findViewById(R.id.physical_stage);
            holder.executed_amount = convertView.findViewById(R.id.executed_amount);
            holder.status = convertView.findViewById(R.id.status);
            holder.aggregate_percentage = convertView.findViewById(R.id.aggregate_percentage);
            holder.view_images = convertView.findViewById(R.id.view_images);


            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }


        holder.serial_no_tv.setText((position + 1) + "");


        holder.winCode_workname_label.setText(userDepartmentWorksListEntity.getWinCode() + "\n" + userDepartmentWorksListEntity.getWorkName());
        holder.ecv_tv.setText(Utils.getAmount(userDepartmentWorksListEntity.getEstimatedContractValue()));
        holder.agreement_amount.setText(Utils.getAmount(userDepartmentWorksListEntity.getAgreementAmount()));
        holder.physical_stage.setText(WorkStagesUtils.getWorkStage(userDepartmentWorksListEntity.getType()));
        holder.executed_amount.setText(Utils.getAmount(userDepartmentWorksListEntity.getExecutedAmount()));
        if (userDepartmentWorksListEntity.getStatus() == null || userDepartmentWorksListEntity.getStatus().isEmpty()) {
            holder.status.setText("-");
        } else {
            holder.status.setText(userDepartmentWorksListEntity.getStatus());

        }
        holder.aggregate_percentage.setText(Utils.roundTwoDecimalsBigDec(userDepartmentWorksListEntity.getWorkProgressPercentage()) + " %");


        Utils.changeLableName(context, (ViewGroup) convertView);
        holder.view_images.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getInceptionImages(userDepartmentWorksListEntity.getWinCode());
            }
        });
        return convertView;
    }

    private void getInceptionImages(String winCode) {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        apiService.getInceptionImages(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {

                if (response.isSuccessful()) {
                    if (response.body() != null) {
                        JsonArray jsonArray = response.body().getAsJsonArray();
                        if (!jsonArray.isJsonNull()) {
                           try {
                               List<String> imaStrings = new ArrayList<>();

                            for (int i = 0; i < jsonArray.size(); i++) {
                                if (!jsonArray.get(i).isJsonNull()) {
                                    for (int j = 0; j < jsonArray.get(i).getAsJsonArray().size(); j++) {
                                        imaStrings.add(jsonArray.get(j).getAsString());
                                    }

                                }
                            }
                            if (!imaStrings.isEmpty()){
                                showFullImage(0, imaStrings);
                            }else {
                                Toast.makeText(context, "No Images Found", Toast.LENGTH_SHORT).show();

                            }
                           }catch (Exception e){
                               Log.e(Utils.EXCEPTION,e.toString());
                           }
                        }else {
                            Toast.makeText(context, "No Images Found", Toast.LENGTH_SHORT).show();
                        }
                    }else {
                        Toast.makeText(context, "No Images Found", Toast.LENGTH_SHORT).show();
                    }

                    dialog.dismiss();

                } else if (response.code() == Utils.UNAUTHORISED) {
                    dialog.dismiss();
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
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

    private void showFullImage(int position, List<String> imageNamesList) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageNamesList);
        // Fragment fragment = new FullViewFragment();
        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

    static class ViewHolder {
        private TextView serial_no_tv;
        private TextView winCode_workname_label;
        private TextView ecv_tv;
        private TextView agreement_amount;
        private TextView physical_stage;
        private TextView executed_amount;
        private TextView status;
        private TextView aggregate_percentage;
        private TextView view_images;

    }


}
