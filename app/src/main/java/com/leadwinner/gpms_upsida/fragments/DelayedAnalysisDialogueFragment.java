package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ETLInfoFilterAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DelayedAnalysisDialogueFragment extends DialogFragment {

    ETLInfoFilterAdapter adapter;
    ListView listView;
    List<ULBEntity> responseEntity;
    private Context context;
    private ProgressDialog dialog;

    public static DelayedAnalysisDialogueFragment newInstance(String title,ULBSelected ulbSelected) {
        DelayedAnalysisDialogueFragment delayedAnalysisDialogueFragment = new DelayedAnalysisDialogueFragment();
        delayedAnalysisDialogueFragment.setTargetFragment((Fragment) ulbSelected, 1);
        Bundle args = new Bundle();
        args.putString("message", title);
        delayedAnalysisDialogueFragment.setArguments(args);
        return delayedAnalysisDialogueFragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.Dialog_No_Border);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_phy_vs_fin_filter_dialog, container, false);
        context = getActivity();
        listView = rootView.findViewById(R.id.physical_financial_filter_lv);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            String mainCategory = "";
            getdata(mainCategory);
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
        return rootView;
    }

    public void getdata(String mainCategory) {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        if (mainCategory == null) {
            if (mainCategory.equals("ALL") || mainCategory.isEmpty()) {
                mobileRequestEntity.setMainCategory("");
            } else {
                mobileRequestEntity.setMainCategory(mainCategory);
            }
        } else {
            mobileRequestEntity.setMainCategory("");
        }
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getETlInfofilter(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                dialog.dismiss();
                if (response.isSuccessful()) {
                    JsonObject jsonObject = Objects.requireNonNull(response.body()).getAsJsonObject();
                    responseEntity = new Gson().fromJson(jsonObject.get("response").getAsJsonObject().get("ulbList").getAsJsonArray(), new TypeToken<List<ULBEntity>>() {
                    }.getType());

                    if (responseEntity != null) {
                        ULBEntity ulbEntity = new ULBEntity();
                        ulbEntity.setName("All");
                        ulbEntity.setUlbCode("");
                        responseEntity.add(0, ulbEntity);
                        populateData();
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                dialog.dismiss();
            }
        });
    }
    private void populateData() {
        adapter = new ETLInfoFilterAdapter(context, responseEntity);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(DelayedAnalysisDialogueFragment.this.getContext(), "" + responseEntity.get(i).getUlbCode(), Toast.LENGTH_SHORT).show();
                ((ULBSelected) DelayedAnalysisDialogueFragment.this.getTargetFragment()).selectedName(""+responseEntity.get(i).getUlbCode());
                DelayedAnalysisDialogueFragment.this.getDialog().dismiss();
            }
        });

    }
    public interface ULBSelected{
        void selectedName(String name);
    }
}
