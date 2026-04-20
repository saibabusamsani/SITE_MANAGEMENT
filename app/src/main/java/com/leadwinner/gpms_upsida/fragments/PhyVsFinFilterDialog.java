package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.PhyVsFinFilterAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 17/12/2015.
 */
public class PhyVsFinFilterDialog extends DialogFragment {

    private View rootView;
    private ProgressDialog dialog;
    private Context context;
    private String mainCategory="";
    List<ULBEntity> responseEntity;
    private LinearLayout btn_ll;
    ListView listView;
    PhyVsFinFilterAdapter adapter;
    private ProgressBar progressBar;
    private boolean fromTab = true;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.Dialog_No_Border);
    }

    public static PhyVsFinFilterDialog newInstance(String title , ULBSelected listener) {
        PhyVsFinFilterDialog frag = new PhyVsFinFilterDialog();
        frag.setTargetFragment((Fragment) listener, 1);
        Bundle args = new Bundle();
        args.putString("message", title);
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.fragment_phy_vs_fin_filter_dialog, container, false);
            context = getActivity();
            btn_ll = (LinearLayout) rootView.findViewById(R.id.btn_ll);

        }
        init();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getdata(mainCategory);
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
        return rootView;
    }


    private void getdata(String mainCategory) {
        APIService apiService = ApiUtils.getAPIService();
        final AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, "");
       /* if (mainCategory.equals("All") || mainCategory.isEmpty()) {
            mobileRequestEntity.setMainCategory("");
        } else {
            mobileRequestEntity.setMainCategory(mainCategory);
        }*/
        if (mainCategory!=null  ) {
            if (mainCategory.equals("All") || mainCategory.isEmpty()) {
                mobileRequestEntity.setMainCategory("");
            } else {
                mobileRequestEntity.setMainCategory(mainCategory);
            }
        }else {
            mobileRequestEntity.setMainCategory("");
        }

        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getAdminPhyorFinanceFilter(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    JsonObject jsonObject=response.body().getAsJsonObject();
                    responseEntity = new Gson().fromJson(jsonObject.get("ulbList").getAsJsonArray(),new TypeToken<List<ULBEntity>>(){}.getType());

                    if (responseEntity != null) {
                        ULBEntity ulbEntity = new ULBEntity();
                        ulbEntity.setUlbName("All");
                        ulbEntity.setUlbCode(null);
                        responseEntity.add(0,ulbEntity);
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
        adapter = new PhyVsFinFilterAdapter(context, responseEntity);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                 Toast.makeText(getContext(), "" + responseEntity.get(i).getUlbCode(), Toast.LENGTH_SHORT).show();
                ((PhyVsFinFilterDialog.ULBSelected) getTargetFragment())
                        .selectedName(""+responseEntity.get(i).getUlbCode());
                getDialog().dismiss();
            }
        });
    }

    public interface ULBSelected {

        void selectedName(String name);
    }
    private void init() {

        listView = (ListView) rootView.findViewById(R.id.physical_financial_filter_lv);
    }

  /*  @Override
    public void onCancel(DialogInterface dialog) {
        super.onCancel(dialog);
        ((PhyVsFinFilterDialog.ULBSelected) getTargetFragment())
                .selectedName("");
    }
*/
}
