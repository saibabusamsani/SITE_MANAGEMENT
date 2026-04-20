package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.IpwaListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InternalWorkViewFragment extends Fragment {

    private TextView wincode_tv;
    private TextView go_number_tv;
    private TextView work_group_name_tv;
    private TextView go_date_tv;
    private TextView go_amount_tv;
    private TextView yearOfSanction_tv;
    private TextView description_tv;
    private TextView document_tv;
    private TextView note_file_tv;
    private TextView location_tv;
    private TextView main_category_tv;

    private ProgressBar progressBar;
    private LineEstimationEntity lineEstimationEntity;
    private String winCode;
    private Context context;
    private View functionariesDivider_vw;
    private LinearLayout functionaries_ll;
    private IpwaListEntity ipwaListEntity;
    private TextView go_order_details;
    private TextView go_order_number_tv;
    private TextView go_order_date_tv;
    private TextView go_order_amount_tv;

    //  @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.iwa_view, container, false);
        context = getActivity();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
        go_number_tv = (TextView) rootView.findViewById(R.id.go_number_tv);
        work_group_name_tv = (TextView) rootView.findViewById(R.id.work_group_name_tv);
        go_date_tv = (TextView) rootView.findViewById(R.id.go_date_tv);
        go_amount_tv = (TextView) rootView.findViewById(R.id.go_amount_tv);
        yearOfSanction_tv = (TextView) rootView.findViewById(R.id.yearOfSanction_tv);
        description_tv = (TextView) rootView.findViewById(R.id.description_tv);
        note_file_tv = (TextView) rootView.findViewById(R.id.note_file_tv);
        location_tv = (TextView) rootView.findViewById(R.id.location_tv);
        main_category_tv = (TextView) rootView.findViewById(R.id.main_category_tv);
        document_tv = (TextView) rootView.findViewById(R.id.document_tv);

        go_order_details = rootView.findViewById(R.id.go_order_details);
        go_order_number_tv = rootView.findViewById(R.id.go_order_number_tv);
        go_order_date_tv = rootView.findViewById(R.id.go_order_date_tv);
        go_order_amount_tv = rootView.findViewById(R.id.go_order_amount_tv);

        go_order_details.setText(MessageFormat.format("{0} Details", SPHelper.getSP(context, "udAsnLabel")));
        go_order_number_tv.setText(MessageFormat.format("{0} Number", SPHelper.getSP(context, "udAsnLabel")));
        go_order_date_tv.setText(MessageFormat.format("{0} Date", SPHelper.getSP(context, "udAsnLabel")));
        go_order_amount_tv.setText(MessageFormat.format("{0} Amount", SPHelper.getSP(context, "udAsnLabel")));

        //winCode = getArguments().getString("winCode", null);
        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();

        if (getArguments() != null) {
            winCode = getArguments().getString("winCode", null);

        }
        ((MainActivity) context).setToolbarTitle(winCode);
        getInPrincipleInfo();
        addMenuItem();
        return rootView;
    }

    public void addMenuItem() {
        AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel
                (context, winCode, Utils.MODULES.INCP.name(), R.menu.alerts_messages);

    }

    private void getInPrincipleInfo() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getInPrincipleView();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getInPrincipleView() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        // Log.w("mobileRequetyinview",mobileRequestEntity.toString());
        APIService apiService = ApiUtils.getAPIService();
        apiService.getAsnOrGoAview(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                //   progressBar.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    // lineEstimationEntity = response.body();
                    try {
                        JsonObject object = response.body().getAsJsonObject();

                        lineEstimationEntity = new Gson().fromJson(object.get("response").getAsJsonObject(), new TypeToken<LineEstimationEntity>() {
                        }.getType());
                        if (lineEstimationEntity != null) {
                            populateData();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context,
                            getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
                Log.w("Http", "" + t.toString());
                //progressBar.setVisibility(View.GONE);
            }
        });
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    private void populateData() {

        //  wincode_tv.setText(lineEstimationEntity.getWinCode());

        if (lineEstimationEntity.getUdAsnNumber() != null) {
            go_number_tv.setText(lineEstimationEntity.getUdAsnNumber());
        } else {
            go_number_tv.setText(" - ");
        }
        if (lineEstimationEntity.getWorkGroupName() != null) {
            work_group_name_tv.setText(lineEstimationEntity.getWorkGroupName());
        } else {
            work_group_name_tv.setText(" - ");
        }

        if (lineEstimationEntity.getUdAsnDate() != 0) {
            go_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(lineEstimationEntity.getUdAsnDate()));
        } else {
            go_date_tv.setText(" - ");
        }

        if (lineEstimationEntity.getYearOfSanction() != null) {
            yearOfSanction_tv.setText(lineEstimationEntity.getYearOfSanction());
        } else {
            yearOfSanction_tv.setText(" - ");
        }
        if (lineEstimationEntity.getUdAsnAmount() != 0) {
            go_amount_tv.setText(Utils.getAmount(lineEstimationEntity.getUdAsnAmount()));
        } else {
            go_amount_tv.setText(" - ");
        }
        if (lineEstimationEntity.getDescription() != null) {
            description_tv.setText(lineEstimationEntity.getDescription());
        } else {
            description_tv.setText(" - ");
        }
        document_tv.setOnClickListener(view -> {
            if (lineEstimationEntity.getUdAsnFile() != null && !lineEstimationEntity.getUdAsnFile().isEmpty()) {
                try {
                    Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + lineEstimationEntity.getUdAsnFile()));
                    startActivity(browserIntent);
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());
                }
            }
        });
        if (lineEstimationEntity.getUdAsnFile() == null || lineEstimationEntity.getUdAsnFile().isEmpty()) {
            document_tv.setVisibility(View.GONE);
        }
    }
       /* String wardLable,localityLable;
        wardLable = SPHelper.getSP(context,"wardLableName");
        localityLable = SPHelper.getSP(context,"localityLableName");*/


}
