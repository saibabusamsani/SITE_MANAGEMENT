package com.leadwinner.gpms_upsida.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.SMSAdapter;
import com.leadwinner.gpms_upsida.adapters.SMSInboxAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSResponseEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FragmentMessages extends ListFragment {
    private Context context;
    private TextView no_msg_tv;
    private ProgressBar progressBar;
    private View rootView;
    private String win_code;
    private SMSResponseEntity smsResList;
    private String inboxId;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        rootView = inflater.inflate(R.layout.general_list_no_divider, null);
        no_msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);

        context = getActivity();
        if (getArguments() != null) {
            win_code = getArguments().getString("win_code");
        }
        getSMSList();

        return rootView;
    }

    private void getSMSList() {

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
           getSMSListData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getSMSListData() {
        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,win_code);
        progressBar.setVisibility(View.VISIBLE);
        apiService.getSMSList(mobileRequestEntity).enqueue(new Callback<SMSResponseEntity>() {
            @Override
            public void onResponse(Call<SMSResponseEntity> call, Response<SMSResponseEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    smsResList = response.body();

                    if (smsResList != null) {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                            if (Objects.equals(getArguments().getString("type"), "inbox")) {
                                if (!smsResList.getInbox().isEmpty()) {
                                    Log.w("smsResList", smsResList.getInbox().toString());
                                    SMSInboxAdapter inboxAdapter = new SMSInboxAdapter(context, smsResList.getInbox());
                                    setListAdapter(inboxAdapter);
                                } else {
                                    no_msg_tv.setVisibility(View.VISIBLE);

                                }
                            } else if (Objects.equals(getArguments().getString("type"), "sent")) {
                                if (!smsResList.getSent().isEmpty()) {
                                    SMSAdapter adapter = new SMSAdapter(context, smsResList.getSent());
                                    setListAdapter(adapter);
                                } else {
                                    no_msg_tv.setVisibility(View.VISIBLE);
                                }
                            }
                        }
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                    }
                }  else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<SMSResponseEntity> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                progressBar.setVisibility(View.GONE);
                Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();

            }

        });
    }

    @Override
    public void onListItemClick(ListView l, View v,  int position, long id) {
        super.onListItemClick(l, v, position, id);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            if (Objects.equals(getArguments().getString("type"), "inbox")) {
                inboxId=smsResList.getInbox().get(position).getId();
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
                    if (smsResList.getInbox().get(position).getReadStatus()==0) {
                      updateUnread();
                    }
                }

                AlertDialog alertDialog = new AlertDialog.Builder(
                        getContext()).create();
                alertDialog.setTitle(getString(R.string.message));
                alertDialog.setMessage(smsResList.getInbox().get(position).getMessage());
                alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        getSMSList();
                    }
                });
                alertDialog.setCancelable(false);
                alertDialog.setCanceledOnTouchOutside(false);
                alertDialog.show();
               // Utils.showContentDialog(context, smsResList.getInbox().get(position).getMessage());

            }
        }

    }

    private void updateUnread() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            Utils.changeReadStatusData(context,inboxId, Utils.ReadStatusType.MESSAGES);
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

}
