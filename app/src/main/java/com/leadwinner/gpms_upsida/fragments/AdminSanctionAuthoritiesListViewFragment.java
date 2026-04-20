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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityDetailsViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.CustomViewPager;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class AdminSanctionAuthoritiesListViewFragment extends Fragment {
    private CustomViewPager viewPager;
    private String detailedEstimateId;
    private HttpHelper netHelper;
    private ProgressDialog dialog;
    private Context context;
    private AuthorityDetailsViewEntity authorityDetailsEntity;
    private TabLayout tabs;
    private String work_name;
    private String next_approver_id;
    private String ulbId;
    private String ulbGradeId,winCode;
    private String specialType;
    private double estimateAmount;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.admin_sanction_authorities_tab_fragment, container, false);
        context = getContext();
        viewPager = (CustomViewPager) view.findViewById(R.id.viewpager);
        detailedEstimateId = getArguments().getString("detailedEstimateId");
        work_name = getArguments().getString("work_name");
        next_approver_id = getArguments().getString("current_approver_id");
        ulbId=getArguments().getString("uldId");
        ulbGradeId=getArguments().getString("ulbGradeId");
        specialType=getArguments().getString("specialType");
        winCode=getArguments().getString("winCode");
        estimateAmount = getArguments().getDouble("estimate_amount");

        setWork_name(work_name);
        //setDetailedEstimateId(detailedEstimateId);
        setWinCode(winCode);
        tabs = (TabLayout) view.findViewById(R.id.result_tabs);
        LinearLayout linearLayout = (LinearLayout) tabs.getChildAt(0);
        linearLayout.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.GRAY);
        drawable.setSize(1, 1);
        linearLayout.setDividerPadding(5);
        linearLayout.setDividerDrawable(drawable);
        // linearLayout.setBackgroundColor(getResources().getColor(R.color.dark_blue));
        getAdminSanctionListData();

        viewPager.setPagingEnabled(false);
        return view;

    }

    private void getAdminSanctionListData() {

        netHelper = new HttpHelper(context);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
           /* GetAdminSanctionList getAdminSanctionListTask = new GetAdminSanctionList();
            getAdminSanctionListTask.execute();*/
            getAdminPreambleData();

        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }


    private void getAdminPreambleData() {
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getAuthorityDataView(mobileRequestEntity).enqueue(new Callback<AuthorityDetailsViewEntity>() {
            @Override
            public void onResponse(Call<AuthorityDetailsViewEntity> call, Response<AuthorityDetailsViewEntity> response) {
                dialog.dismiss();
                if (response.code()==Utils.OK) {
                    authorityDetailsEntity=response.body();
                    if (authorityDetailsEntity != null) {
                        setAuthorityDetailsEntity(authorityDetailsEntity);
                    } else {
                        Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_SHORT).show();
                    }
                    // AdminSanctionTabAdapter pagerAdapter = new AdminSanctionTabAdapter(getFragmentManager(), toBeCheckedList, authoritiesList);
                    /// viewPager.setAdapter(pagerAdapter);
                    setupViewPager(viewPager);
                    tabs.setupWithViewPager(viewPager);


                    disableTab(1);
                    disableTab(2);

                    if (authorityDetailsEntity != null && authorityDetailsEntity.getResponse().getAuthorityStatus() != null) {

                        if (authorityDetailsEntity.getResponse().getAuthorityStatus() == 1) {
                            viewPager.setCurrentItem(1);
                            enableTab(1);
                        } else if (authorityDetailsEntity.getResponse().getAuthorityStatus() == 2) {
                            viewPager.setCurrentItem(2);
                            enableTab(1);
                            enableTab(2);
                        } else if (authorityDetailsEntity.getResponse().getAuthorityStatus() == 3) {
                            viewPager.setCurrentItem(2);
                            enableTab(1);
                            enableTab(2);
                        } else {
                            viewPager.setCurrentItem(0);
                        }
                    }



                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }else{
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AuthorityDetailsViewEntity> call, Throwable t) {
                Utils.failureCase(context,dialog,t.toString());

            }
        });

    }


   /* private class GetAdminSanctionList extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                authorityDetailsEntity = netHelper.getAuthoritiesListDeatails(detailedEstimateId);
                Log.w("authorityDetailsEntity", authorityDetailsEntity.toString());
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            dialog.dismiss();
            if (authorityDetailsEntity != null) {
                setAuthorityDetailsEntity(authorityDetailsEntity);
            } else {
                Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_SHORT).show();
            }
            // AdminSanctionTabAdapter pagerAdapter = new AdminSanctionTabAdapter(getFragmentManager(), toBeCheckedList, authoritiesList);
            /// viewPager.setAdapter(pagerAdapter);
            setupViewPager(viewPager);
            tabs.setupWithViewPager(viewPager);


            disableTab(1);
            disableTab(2);

            if (authorityDetailsEntity != null && authorityDetailsEntity.getResponse().getAuthorityStatus() != null) {

                if (authorityDetailsEntity.getResponse().getAuthorityStatus() == 1) {
                    viewPager.setCurrentItem(1);
                    enableTab(1);
                } else if (authorityDetailsEntity.getResponse().getAuthorityStatus() == 2) {
                    viewPager.setCurrentItem(2);
                    enableTab(1);
                    enableTab(2);
                } else if (authorityDetailsEntity.getResponse().getAuthorityStatus() == 3) {
                    viewPager.setCurrentItem(2);
                    enableTab(1);
                    enableTab(2);
                } else {
                    viewPager.setCurrentItem(0);
                }
            }


        }
    }*/

    public void enableTab(int i) {
        LinearLayout tabStrip = ((LinearLayout) tabs.getChildAt(0));

        tabStrip.getChildAt(i).setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return false;
            }
        });
    }

    private void disableTab(int i) {
        LinearLayout tabStrip = ((LinearLayout) tabs.getChildAt(0));

        tabStrip.getChildAt(i).setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
    }

    // Add Fragments to Tabs
    private void setupViewPager(ViewPager viewPager) {

        Adapter adapter = new Adapter(getChildFragmentManager());
        adapter.addFragment(new PreambleFragmentNew(), "Preamble");
        adapter.addFragment(new MinutesOfMeetingFragment(), "Minutes Of Meeting");
        adapter.addFragment(new ResolutiondetailsFragment(), "Resolution");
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

    public String getDetailedEstimateId() {
        return detailedEstimateId;
    }

    private void setDetailedEstimateId(String detailedEstimateId) {
        this.detailedEstimateId = detailedEstimateId;
    }

    private void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getWinCode() {
        return winCode;
    }
    public AuthorityDetailsViewEntity getAuthorityDetailsEntity() {
        return authorityDetailsEntity;
    }

    private void setAuthorityDetailsEntity(AuthorityDetailsViewEntity authorityDetailsEntity) {
        this.authorityDetailsEntity = authorityDetailsEntity;
    }

    public String getWork_name() {
        return work_name;
    }

    private void setWork_name(String work_name) {
        this.work_name = work_name;
    }

    public String getNext_approver_id() {
        return next_approver_id;
    }


    public String getSpecialType() {
        return specialType;
    }

    public String getUlbGradeId() {
        return ulbGradeId;
    }

    public String getUlbId() {
        return ulbId;
    }

    public double getEstimateAmount() {
        return estimateAmount;
    }

}

