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
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.SummeryListGridAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.SummeryListEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Administrator on 10/14/2017.
 */

public class SummeryListFragment extends Fragment {
    private List<SummeryListEntity> summeryListEntities;
    private TextView msg_tv;
    private HttpHelper netHelper;
    private ProgressDialog dialog;
    private Context context;
    private GridView gridView;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.summery_fragment_popup, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        TextView date_tv = (TextView) rootView.findViewById(R.id.date_tv);
        gridView = (GridView) rootView.findViewById(R.id.gridView);
        context = getActivity();
        netHelper = new HttpHelper(context);

        Calendar c = Calendar.getInstance();
        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
        String formattedDate = df.format(c.getTime());
        date_tv.setText(formattedDate);
        getSummeryListData();
      /*  SummeryListAdapter adapter = new SummeryListAdapter(getContext(), summeryListEntities);
        setListAdapter(adapter);*/
        return rootView;
    }

    private void getSummeryListData() {

        netHelper = new HttpHelper(context);
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            getSummeryList();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }


    private void getSummeryList() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        APIService apiService = ApiUtils.getAPIService();
        apiService.getSummeryCount(mobileRequestEntity).enqueue(new Callback<List<SummeryListEntity>>() {
            @Override
            public void onResponse(Call<List<SummeryListEntity>> call, Response<List<SummeryListEntity>> response) {
                Log.w("Http", "" + response.toString());
                if (response.code() == Utils.OK) {
                    try {
                        summeryListEntities = response.body();
                        if (summeryListEntities != null && summeryListEntities.size() > 0) {
                            SummeryListGridAdapter adapter = new SummeryListGridAdapter(getContext(), summeryListEntities);
                            gridView.setAdapter(adapter);
                        } else {
                            msg_tv.setVisibility(View.VISIBLE);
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
                }
            }

            @Override
            public void onFailure(Call<List<SummeryListEntity>> call, Throwable t) {

            }
        });

    }

}
