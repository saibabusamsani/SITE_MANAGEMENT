package com.leadwinner.gpms_upsida.fragments;


import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import androidx.appcompat.widget.Toolbar;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.NotificationAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.NotificationListEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 1/3/2018.
 */

public class NotificationList extends ListFragment implements TextView.OnEditorActionListener, TextWatcher, Toolbar.OnMenuItemClickListener {

    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView msg_tv;
    private Context context;
    private List<NotificationListEntity> notificationLists;
    private NotificationAdapter adapter;
    private ArrayList<String> idList= new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // if(rootView==null) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        context = getActivity();
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);


        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getNotificationList();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }

        // }
        return rootView;
    }

    private void getNotificationList() {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), "");
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        apiService.getGCMNotoficationList(mobileRequestEntity).enqueue(new Callback<List<NotificationListEntity>>() {
            @Override
            public void onResponse(Call<List<NotificationListEntity>> call, Response<List<NotificationListEntity>> response) {

                progressBar.setVisibility(View.GONE);
                Log.w("http", ":" + response.toString());
                if (response.code() == Utils.OK) {
                    notificationLists = response.body();
                    if (notificationLists != null && !notificationLists.isEmpty()) {
                        Log.w("notificationList", ": " + notificationLists);
                        adapter = new NotificationAdapter(context, notificationLists, msg_tv);
                        setListAdapter(adapter);
                        adapter.notifyDataSetChanged();
                        Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                        // updateUnreadCount(Utils.getUnreadEstimatesCount(notificationLists));

                        search_et.setVisibility(View.VISIBLE);
                        search_et.addTextChangedListener(NotificationList.this);
                        search_et.setOnEditorActionListener(NotificationList.this);
                        for (int i = 0; i< notificationLists.size();i++){
                            if(notificationLists.get(i).getReadStatus()==0) {
                                idList.add(notificationLists.get(i).getId());
                            }
                        }
                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                        msg_tv.setText(getString(R.string.no_data_found));
                    }
                    if (search_et.getText().toString().length() != 0) {
                        adapter.search(search_et.getText().toString());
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
                    Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<NotificationListEntity>> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }

        });
    }

    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {

    }

    @Override
    public void afterTextChanged(Editable s) {
        adapter.search(s.toString());
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        NotificationListEntity entity = (NotificationListEntity) l.getItemAtPosition(position);

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
            if (entity.getReadStatus() == 0) {
                updateStatus(entity);
            }
        }

    }

    private void updateStatus(NotificationListEntity entity) {
        Utils.changeReadStatusData(context, entity.getId(), entity.getType());
        notificationLists.clear();
       // getNotificationList();
        FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
        Fragment fragment = manager.findFragmentById(R.id.container);
        if (fragment != null) {
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.detach(fragment);
            transaction.attach(fragment);
            transaction.commit();
        }
    }

    @Override
    public void onStart() {
        super.onStart();

        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.clear_notifications);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        Menu menu = ((MainActivity) getActivity()).toolbar.getMenu();
        for(int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.getItem(i);
            SpannableString spanString = new SpannableString(menu.getItem(i).getTitle().toString());
            spanString.setSpan(new ForegroundColorSpan(Color.BLACK), 0,     spanString.length(), 0); //fix the color to white
            item.setTitle(spanString);
        }
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }


    @Override
    public boolean onMenuItemClick(MenuItem item) {

        readAllNotifications();

        return false;
    }

    private void readAllNotifications() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(idList));
        Log.w("Http", "" + mobileRequestEntity.toString());
        apiService.updateReadStatusAllNoti(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                //    dialog.dismiss();
                if (response.code() == Utils.OK) {
                    try {
                        FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
                        Fragment fragment = manager.findFragmentById(R.id.container);
                        if (fragment != null) {
                            FragmentTransaction transaction = manager.beginTransaction();
                            transaction.detach(fragment);
                            transaction.attach(fragment);
                            transaction.commit();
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
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                // Utils.failureCase(context, dialog, t.toString());
            }
        });
    }
}

