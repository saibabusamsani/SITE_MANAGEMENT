package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.IpwaListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InPrincipleWAViewFragment extends Fragment {

    private TextView wincode_tv;
    private TextView resolution_no_tv;
    private TextView resolution_name_tv;
    private TextView resolution_date_tv;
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
    private RelativeLayout contentLL;
    private TextView msg_tv;
    private TextView document_download;

    //  @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.in_principle_view, container, false);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
        resolution_no_tv = (TextView) rootView.findViewById(R.id.resolution_no_tv);
        resolution_name_tv = (TextView) rootView.findViewById(R.id.resolution_name_tv);
        resolution_date_tv = (TextView) rootView.findViewById(R.id.resolution_date_tv);
        note_file_tv = (TextView) rootView.findViewById(R.id.note_file_tv);
        location_tv = (TextView) rootView.findViewById(R.id.location_tv);
        main_category_tv = (TextView) rootView.findViewById(R.id.main_category_tv);
        contentLL = (RelativeLayout) rootView.findViewById(R.id.contentLL);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        document_download = (TextView) rootView.findViewById(R.id.document_download);


        context = getActivity();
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
    public void addMenuItem(){
        AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
                (context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);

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
        APIService apiService = ApiUtils.getAPIService();
        apiService.getIPWAview(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                //   progressBar.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    // ipwaListEntity = response.body();

                    JsonObject object = response.body().getAsJsonObject();

                    try {
                        if (!object.get("response").isJsonNull()) {
                            ipwaListEntity = new Gson().fromJson(object.get("response").getAsJsonObject(), new TypeToken<IpwaListEntity>() {
                            }.getType());
                            if (ipwaListEntity != null) {


                                populateData();

                            } else {
                                contentLL.setVisibility(View.GONE);
                                msg_tv.setVisibility(View.VISIBLE);
                            }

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

        //  wincode_tv.setText(ipwaListEntity.getWinCode());

        if (ipwaListEntity.getInPrincipleWorkApprovalNumber() != null) {
            resolution_no_tv.setText(ipwaListEntity.getInPrincipleWorkApprovalNumber());
        } else {
            resolution_no_tv.setText(" - ");
        }
        if (ipwaListEntity.getInPrincipleWorkApprovalName() != null) {
            resolution_name_tv.setText(ipwaListEntity.getInPrincipleWorkApprovalName());
        } else {
            resolution_name_tv.setText(" - ");
        }

        if (ipwaListEntity.getInPrincipleWorkApprovalDate() != 0) {
            resolution_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(ipwaListEntity.getInPrincipleWorkApprovalDate()));
        } else {
            resolution_date_tv.setText(" - ");
        }

        if (ipwaListEntity.getInPrincipleWorkApprovalComment() != null) {
            note_file_tv.setText(ipwaListEntity.getInPrincipleWorkApprovalComment());
        } else {
            note_file_tv.setText(" - ");
        }
        if (ipwaListEntity.getMainCategory() != null) {
            main_category_tv.setText(ipwaListEntity.getMainCategory());
        } else {
            main_category_tv.setText(" - ");
        }
        if (ipwaListEntity.getInPrincipleWorkApprovalFile() == null)
            document_download.setText(" - ");
        document_download.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ipwaListEntity.getInPrincipleWorkApprovalFile() != null) {
                    try {
                        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + ipwaListEntity.getInPrincipleWorkApprovalFile()));
                        startActivity(browserIntent);
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                } else {

                }
            }
        });

    }
       /* String wardLable,localityLable;
        wardLable = SPHelper.getSP(context,"wardLableName");
        localityLable = SPHelper.getSP(context,"localityLableName");*/


}
