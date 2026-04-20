package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.VersionEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DrawingViewFragment extends Fragment {
    private TextView work_name_tv;
    private TextView winCode_tv;
    private TextView natureOfWork_tv;
    private TextView mainCategory_tv;
    private TextView typeOfWork_tv;
    private TextView functionariesHeader_tv;
    private ProgressBar progressBar;
    private String winCode;
    private Context context;
    private View functionariesDivider_vw;
    private LinearLayout functionaries_ll;
    private LinearLayout drawingFiles_LL;
    private String accessToken;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.drawing_details, container, false);
        context = getActivity();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        winCode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
        natureOfWork_tv = (TextView) rootView.findViewById(R.id.nature_of_work_tv);
        mainCategory_tv = (TextView) rootView.findViewById(R.id.main_category_tv);
        typeOfWork_tv = (TextView) rootView.findViewById(R.id.type_of_work_tv);
        functionaries_ll = (LinearLayout) rootView.findViewById(R.id.functionaries_ll);
        functionariesHeader_tv = (TextView) rootView.findViewById(R.id.functionaries_lbl_tv);
        functionariesDivider_vw = rootView.findViewById(R.id.functionaries_divider_vw);
        winCode = getArguments().getString("winCode", null);
        drawingFiles_LL = (LinearLayout) rootView.findViewById(R.id.drawing_file_ll);

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getDrawingInfo();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }

        return rootView;
    }

    private void getDrawingInfo() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        apiService.getDrawingDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    JsonObject drawingJsonObject = response.body().getAsJsonObject();
                    populateData(drawingJsonObject);
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });

    }

    private void populateData(JsonObject drawingJsonObject) {
        JsonObject responseObject = drawingJsonObject.getAsJsonObject("response");
        accessToken = responseObject.get("accessToken").getAsString();
        JsonArray drawingDetailsJsonList = responseObject.getAsJsonArray("drawingDetails");
        List<VersionEntity> drawingList = new ArrayList<>();
        drawingList = new Gson().fromJson(drawingDetailsJsonList, new TypeToken<List<VersionEntity>>() {
        }.getType());

        mDrawingListView(drawingList);

        JsonObject workDetailsObject = responseObject.getAsJsonObject("workDetails");
        winCode_tv.setText(winCode);
        work_name_tv.setText(workDetailsObject.get("workName").getAsString());
        mainCategory_tv.setText(workDetailsObject.get("mainCategory").getAsString());
        typeOfWork_tv.setText(workDetailsObject.get("typeOfWorks").getAsJsonArray().toString());
        natureOfWork_tv.setText(workDetailsObject.get("natureOfWork").getAsString());
        JsonArray functionariesJsonArray = responseObject.getAsJsonArray("functionaries");
        addFunctionaries(functionariesJsonArray);

    }

    private void mDrawingListView(List<VersionEntity> drawingList) {
        for (int i = 0; i < drawingList.size(); i++) {
            final VersionEntity entity = drawingList.get(i);
            LinearLayout drawingLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.drawing_files_list_item, null);
            TextView drawing_file_name_tv = (TextView) drawingLayout.findViewById(R.id.drawing_file_name_tv);
            TextView tv_dwg_click = (TextView) drawingLayout.findViewById(R.id.tv_dwg_click);
            drawing_file_name_tv.setText(entity.getDwgFileName());
            drawingFiles_LL.addView(drawingLayout, i);
            tv_dwg_click.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Fragment fragment = new DwgFileViewFragment();
                    if (fragment != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("accessToken", accessToken);
                        bundle.putString("winCode", winCode);
                        bundle.putString("urn", entity.getUrn());
                        bundle.putString("dwgFileName", entity.getDwgFileName());
                        bundle.putString("fileNumber", entity.getFileNumber());

                        fragment.setArguments(bundle);
                        FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
                        fragmentTransaction.replace(R.id.container, fragment);
                        fragmentTransaction.addToBackStack(fragment.getClass().getName());
                        fragmentTransaction.commit();
                    }
                }
            });
        }
    }

    private void addFunctionaries(JsonArray functionariesJsonArray) {
        List<FunctionariesEntity> functionariesList = new Gson().fromJson(functionariesJsonArray, new TypeToken<List<FunctionariesEntity>>() {
        }.getType());
        if (functionariesList != null && !functionariesList.isEmpty()) {
            for (int i = 0; i < functionariesList.size(); i++) {
                FunctionariesEntity entity = functionariesList.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View functionariesItem = inflater.inflate(R.layout.functionaries_item_new, null);
                functionaries_ll.addView(functionariesItem);
                TextView name_tv = (TextView) functionariesItem.findViewById(R.id.name_tv);
                TextView designation_tv = (TextView) functionariesItem.findViewById(R.id.designation_tv);
                name_tv.setText(entity.getEmployeeName());
                designation_tv.setText(entity.getDesignation());
            }
        } else {
            functionariesHeader_tv.setVisibility(View.GONE);
            functionariesDivider_vw.setVisibility(View.GONE);
        }
    }

}
