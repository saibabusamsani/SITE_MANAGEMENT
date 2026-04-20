package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import com.google.android.material.tabs.TabLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RecalledHistoryFragment extends Fragment {

    private ProgressDialog progressDialog;
    APIService apiService;
    Context context;
    String winCode;
    private boolean isTESHistory;
    private boolean isNominationHistory;
    ViewPager viewPager;
    JsonObject recallHistoryData ;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.admin_sanction_tab_fragment, container, false);
        viewPager = (ViewPager) view.findViewById(R.id.viewpager);
        TabLayout tabs = (TabLayout) view.findViewById(R.id.result_tabs);
        tabs.setupWithViewPager(viewPager);
        LinearLayout linearLayout = (LinearLayout) tabs.getChildAt(0);
        linearLayout.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.GRAY);
        drawable.setSize(1, 1);
        linearLayout.setDividerPadding(5);
        linearLayout.setDividerDrawable(drawable);

        context = getActivity();
        apiService = ApiUtils.getAPIService();
        ((MainActivity) context).setToolbarTitle(((MainActivity) context).getAllStagesWorkWincode());
        winCode = ((MainActivity) context).getAllStagesWorkWincode();

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getRecallData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }

        tabs.setTabMode(TabLayout.MODE_FIXED);

        return view;

    }

    private void getRecallData() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getRecallHistoryData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    if (response != null) {
                        try {
                            JsonObject object = response.body().getAsJsonObject();
                            setRecallHistoryData(object);

                            JsonArray jsonArray = object.get("technicalEvalutionStageHistory").getAsJsonArray();
                            JsonArray jsonArray3 = object.get("nominationLogsHistory").getAsJsonArray();

                            if(jsonArray != null && jsonArray.size()>0){
                                isTESHistory = true;
                            }
                            if(jsonArray3 != null && jsonArray3.size()>0){
                                isNominationHistory = true;
                            }
                            setupViewPager(viewPager);

                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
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
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                //Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });
    }

    // Based on TYPE value we setting how views we have to show.
    private void setupViewPager(ViewPager viewPager) {
        Adapter adapter = new Adapter(getChildFragmentManager());

        if (isTESHistory) {
            adapter.addFragment(new RecallTESViewFragment(), "TES & Financial Bid");
        }
        if (isNominationHistory) {
            adapter.addFragment(new RecallNominationViewFragment(), "Nomination");
        }
        viewPager.setAdapter(adapter);
    }

    static class Adapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();
        private final List<String> mFragmentTitleList = new ArrayList<>();


        public Adapter(FragmentManager manager) {
            super(manager);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragmentList.get(position);
        }

        @Override
        public int getCount() {
            return mFragmentList.size();
        }

        public void addFragment(Fragment fragment, String title) {
            mFragmentList.add(fragment);
            mFragmentTitleList.add(title);
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitleList.get(position);
        }
    }

    public JsonObject getRecallHistoryData() {
        return recallHistoryData;
    }

    public void setRecallHistoryData(JsonObject recallHistoryData) {
        this.recallHistoryData = recallHistoryData;
    }
}
