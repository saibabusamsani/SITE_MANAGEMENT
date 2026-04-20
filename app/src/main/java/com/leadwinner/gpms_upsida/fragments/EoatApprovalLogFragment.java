package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.EoatApprovalAdapter;
import com.leadwinner.gpms_upsida.dao.entity.EoatEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * Created by Lopamudra on 23/03/2018.
 */

public class EoatApprovalLogFragment extends DialogFragment {

    EoatApprovalAdapter adapter;
    private List<EoatEntity> list;
    View rootView;
    Context context;
    private TextView workName_tv, msg_tv, winCode_tv;
    private ProgressDialog dialog;
    EditText search_et;
    private ListView listView;
    String refNumber;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, android.R.style.Theme_Dialog);
    }

    public static EoatApprovalLogFragment newInstance() {
        EoatApprovalLogFragment frag = new EoatApprovalLogFragment();
        Bundle args = new Bundle();
        args.putString("title", "Approval History");
        frag.setArguments(args);
        return frag;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.approval_history__for_eoat_list_view, container, false);
        init();
        context = getActivity();
        Bundle bundle = getArguments();
        refNumber = bundle.getString("id");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getApprovalList();
        } else {
         //   msg_tv.setVisibility(View.VISIBLE);
          //  msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
        return rootView;
    }

    private void getApprovalList() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, refNumber);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getEOATApprovalListData(mobileRequestEntity).enqueue(new Callback<List<EoatEntity>>() {
            @Override
            public void onResponse(Call<List<EoatEntity>> call, Response<List<EoatEntity>> response) {
                Log.w("Http", response.toString());
                Log.w("Apporve ",""+response.body().toString());

                dialog.dismiss();
                if (response.isSuccessful()) {
                    list = response.body();
                    Log.w("Apporve ",""+list.toString());

                    if (list != null && !list.isEmpty()) {
                        adapter = new EoatApprovalAdapter(getActivity(), list);
                        listView.setAdapter(adapter);
                      //  search_et.setVisibility(View.GONE);

                    } else {
                      //  msg_tv.setVisibility(View.VISIBLE);
                    }
                } else {
                  //  msg_tv.setVisibility(View.VISIBLE);
                 //   msg_tv.setText(getString(R.string.no_data_found));
                }

            }

            @Override
            public void onFailure(Call<List<EoatEntity>> call, Throwable t) {
                t.printStackTrace();
              //  msg_tv.setVisibility(View.VISIBLE);
              //  msg_tv.setText(getString(R.string.no_data_found));
                dialog.dismiss();
            }
        });
    }

    private void init() {
    //    search_et = (EditText) rootView.findViewById(R.id.search_et);
     ////   workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
      //  winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
      //  msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        listView = (ListView) rootView.findViewById(android.R.id.list);
    }
}
