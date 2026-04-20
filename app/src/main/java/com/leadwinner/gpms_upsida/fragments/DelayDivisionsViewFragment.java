package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.TopTenDelayedWorksListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.TopTenDelayedWorksEntity;
import com.leadwinner.gpms_upsida.dao.entity.TypewiseWorkDetails;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Chandana Dara on 1/24/2017.
 */
public class DelayDivisionsViewFragment extends Fragment {

    private View rootView;
    private TextView msg_tv;
    private ProgressBar progressBar;
    private List<TypewiseWorkDetails> typewiseWorksList;
    private int index;
    private String typeId;
    private Context context;
    private String ulb_id,percentage,ulbCode;
    private int clientCode;
    private List<TopTenDelayedWorksEntity> delayByDivisions;
    private TopTenDelayedWorksListAdapter topTenDelayedWorksAdapter;
    private ListView list;
    ListView physical_financial_details_lv;
    private TextView delay_divisions_tv;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.delay_by_user_dept, null);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        TextView title_tv = (TextView) rootView.findViewById(R.id.header_tv);
        delay_divisions_tv=(TextView)rootView.findViewById(R.id.delay_divisions_tv);
        delay_divisions_tv.setVisibility(View.VISIBLE);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        list = (ListView)rootView.findViewById(R.id.list);
        physical_financial_details_lv = (ListView) rootView.findViewById(R.id.topTenDelayedWorksList);
        // index = getArguments().getInt("index");
       // percentage=getArguments().getString("percentage");
        ulbCode = getArguments().getString("ulbCode");
        clientCode = getArguments().getInt("clientCode");
        context = getContext();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.app_name));

       // title_tv.setText(""+percentage);

        getTypewiseWorksList();
        return rootView;
    }

    private void getTypewiseWorksList() {
       // Log.w("FragEst", "inside getTypewiseWorksList");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            /*GetTypewiseWorks getTypewiseWorksListTask = new GetTypewiseWorks();
            getTypewiseWorksListTask.execute();*/
            getDivisionsData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getDivisionsData() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setUlbCode(ulbCode);
        mobileRequestEntity.setClientCode(clientCode);
        apiService.getInnerPageOfDivisiions(mobileRequestEntity).enqueue(new Callback<List<TopTenDelayedWorksEntity>>() {
            @Override
            public void onResponse(Call<List<TopTenDelayedWorksEntity>> call, Response<List<TopTenDelayedWorksEntity>> response) {
                Log.w("Http", response.toString());


                if (response.code() == Utils.OK) {

                   //  JsonObject jsonObject=response.body().getAsJsonObject();

                   // delayByDivisions = new Gson().fromJson(jsonObject,new TypeToken<List<TopTenDelayedWorksEntity>>(){}.getType());
                    delayByDivisions = response.body();

                    if (delayByDivisions != null && delayByDivisions.size()>0) {

                        topTenDelayedWorksAdapter = new TopTenDelayedWorksListAdapter(getActivity(), delayByDivisions);
                        physical_financial_details_lv.setAdapter(topTenDelayedWorksAdapter);
                        ListAdapter listadp = physical_financial_details_lv.getAdapter();

                        if (listadp != null) {
                            int totalHeight = 0;
                            for (int i = 0; i < listadp.getCount(); i++) {
                                View listItem = listadp.getView(i, null, physical_financial_details_lv);
                                listItem.measure(0, 0);
                                totalHeight += listItem.getMeasuredHeight();
                            }
                            ViewGroup.LayoutParams params = physical_financial_details_lv.getLayoutParams();
                            params.height = totalHeight + (physical_financial_details_lv.getDividerHeight() * (listadp.getCount() - 1));
                            physical_financial_details_lv.setLayoutParams(params);
                            physical_financial_details_lv.requestLayout();
                        }
                    }
                    dialog.dismiss();


                } else if (response.code() == Utils.UNAUTHORISED) {
                    dialog.dismiss();
                    String msg = "Session expired";

                    //  msg = response.errorBody().string().toString();

                    Utils.sessionExpired(context, "" + msg);
                }
                else {
                    dialog.dismiss();
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<List<TopTenDelayedWorksEntity>> call, Throwable t) {
                t.printStackTrace();
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

   /*  @Override
   public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        TypewiseWorkDetails details = typewiseWorksList.get(position);
        Bundle bundle = new Bundle();
        bundle.putString("win_code", details.getWinCode());
        bundle.putString("work_name", details.getWorkName());

        Fragment fragment = new FragmentAnalyticsTabParent();
        FragmentTransaction transaction = getFragmentManager().beginTransaction();
        String backStackName = fragment.getClass().getName();
        transaction.addToBackStack(backStackName);
        fragment.setArguments(bundle);
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }*/
}
