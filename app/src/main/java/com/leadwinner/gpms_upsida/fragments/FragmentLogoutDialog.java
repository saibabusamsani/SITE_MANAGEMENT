package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 17/12/2015.
 */
public class FragmentLogoutDialog extends DialogFragment implements OnClickListener {

    private View rootView;
    private Button no_btn;
    private Button yes_btn;
    private Context context;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.Dialog_No_Border);
    }

    public static FragmentLogoutDialog newInstance(String title) {
        FragmentLogoutDialog frag = new FragmentLogoutDialog();
        Bundle args = new Bundle();
        args.putString("title", title);
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.dialog_logout, container, false);
            context = getActivity();
            TextView confirm_tv = (TextView) rootView.findViewById(R.id.confirm_tv);
            no_btn = (Button) rootView.findViewById(R.id.no_btn);
            yes_btn = (Button) rootView.findViewById(R.id.yes_btn);
            Button close_button = (Button) rootView.findViewById(R.id.close_button);
            no_btn.setOnClickListener(this);
            yes_btn.setOnClickListener(this);
            close_button.setOnClickListener(this);
            confirm_tv.setText(getResources().getString(R.string.confirm_logout));

        }
        return rootView;
    }


    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.no_btn:
            case R.id.close_button:
                no_btn.setEnabled(false);
                getDialog().dismiss();
                no_btn.setEnabled(true);
                break;

            case R.id.yes_btn:
                yes_btn.setEnabled(false);
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    logoutTask();
                } else {
                    yes_btn.setEnabled(true);
                    Toast.makeText(context, R.string.toast_no_internet,
                            Toast.LENGTH_SHORT).show();
                }
                getDialog().dismiss();
                break;
            default:
                break;
        }
    }

    private void logoutTask() {
        final ProgressDialog  progressDialog = ProgressDialog.show(context, "",
                getString(R.string.logout_progress_dialog));

        APIService apiService= ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.logout(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                progressDialog.dismiss();
                Log.w("Http", "" + response.code());
                if(response.code()==Utils.OK || response.code()==Utils.UNAUTHORISED){
                    DBUtils.logout(context);
                    //Below line close the total application
                    //System.exit(0);
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Utils.failureCase(context,progressDialog,t.toString());
            }
        });
    }
}
