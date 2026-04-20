package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.ListFragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BillQCInspectionListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionListEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BillDetailsQCFragment extends ListFragment implements TextView.OnEditorActionListener, TextWatcher {

    private Context context;
    private TextView msg_tv;
    private List<QCInspectionListEntity> qcInspectionEntity;
    private ProgressDialog dialog;
    private BillQCInspectionListAdapter adapter;
    private Bundle bundle;
    private EditText search_et;
    private String qcInspectionid;
    private boolean isActiveWork;
    private String winCode, workName;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.qc_inspection_list, container, false);
        context = getActivity();
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        TextView winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        bundle = getArguments();
        if (getArguments() != null) {
            workName = getArguments().getString("work_name", null);
            winCode = getArguments().getString("win_code", null);
            isActiveWork = getArguments().getBoolean("is_active_work");
            ((MainActivity) getActivity()).setTitle(getString(R.string.qc_inspection));// to display from work details
        }
        workName_tv.setText(workName);
        winCode_tv.setText(winCode);

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getQCInspectionListOnline();
        } else {
            msg_tv.setVisibility(View.VISIBLE);
            msg_tv.setText(getString(R.string.no_data_found));
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }

        return rootView;

    }


    private void getQCInspectionListOnline() {
        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getBillsQCInspectionList(mobileRequestEntity).enqueue(new Callback<List<QCInspectionListEntity>>() {
            @Override
            public void onResponse(Call<List<QCInspectionListEntity>> call, Response<List<QCInspectionListEntity>> response) {
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    qcInspectionEntity = response.body();
                    try {
                        if (qcInspectionEntity != null && !qcInspectionEntity.isEmpty()) {
                            adapter = new BillQCInspectionListAdapter(getActivity(), qcInspectionEntity, msg_tv);
                            setListAdapter(adapter);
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
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<QCInspectionListEntity>> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                dialog.dismiss();

            }

        });
    }


    @Override
    public boolean onEditorAction(TextView textView, int actionId, KeyEvent keyEvent) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void afterTextChanged(Editable editable) {
        if (adapter != null) {
            adapter.search(editable.toString());
        }
    }


}
