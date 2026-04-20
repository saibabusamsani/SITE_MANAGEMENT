package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.HashMap;
import java.util.Map;

import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Administrator on 10/28/2017.
 */

public class AlertDailogForFRNameAddFragment extends DialogFragment implements View.OnClickListener {

    public static Context context22;
    ProgressDialog dialog;
    EditText delayReasonName_et;
    Button submit_btn;
    LinearLayout nameLl;
    TextView title2;
    TextView mainTitle;
    TextView admin_sanction_no_lable_tv;
    EditText edittext1;
    LinearLayout descLl;
    EditText description;
    DropdownDataEntity dropdownDataEntity;

    public interface ConfirmSubmissionListener {
        void onFRNameConfirmation(boolean status);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE,  R.style.Dialog_No_Border);
    }


    public static AlertDailogForFRNameAddFragment newInstance(String message,String winCode,boolean isFromASN,int type,Context  context2,
                                                              ConfirmSubmissionListener listener) {
        context22=context2;
        AlertDailogForFRNameAddFragment frag = new AlertDailogForFRNameAddFragment();
       if (listener!=null){
           frag.setTargetFragment((Fragment) listener, 1);
       }
        Bundle args = new Bundle();
        args.putString("winCode", winCode);
        frag.setArguments(args);

        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.delay_reason_add_popup, container, false);
        Button cancel_btn = (Button) rootView.findViewById(R.id.cancel_btn);
         submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
          nameLl = rootView.findViewById(R.id. nameLl);
          title2 = rootView.findViewById(R.id. title2);
        mainTitle = rootView.findViewById(R.id. mainTitle);
          admin_sanction_no_lable_tv = rootView.findViewById(R.id. admin_sanction_no_lable_tv);
          edittext1 = rootView.findViewById(R.id. edittext1);
          descLl = rootView.findViewById(R.id. descLl);
          description = rootView.findViewById(R.id. desc_et);

        delayReasonName_et  = rootView.findViewById(R.id.delayReasonName_et);
        delayReasonName_et.setFilters(Utils.addInputFilters(delayReasonName_et));
        edittext1.setFilters(Utils.addInputFilters(edittext1));

        if (getArguments().containsKey("isFromASN")&&getArguments().getBoolean("isFromASN")){
            nameLl.setVisibility(View.VISIBLE);
            descLl.setVisibility(View.VISIBLE);
            admin_sanction_no_lable_tv.setText("Code");
            if (getArguments().getInt("type")==4){
                mainTitle.setText("Add Fund Details");
            }else {
                mainTitle.setText("Add Budget Head Details");

            }
        }else if(getArguments().containsKey("isFromASN")&&!getArguments().getBoolean("isFromASN")){
           if (getArguments().containsKey("type")&&getArguments().getInt("type")==5){
               nameLl.setVisibility(View.GONE);
            descLl.setVisibility(View.GONE);
            admin_sanction_no_lable_tv.setText("Reason");
                mainTitle.setText("Add Reason");
            }
        }
        cancel_btn.setOnClickListener(this);
        submit_btn.setOnClickListener(this);



        return rootView;
    }

    @Override
    public void onClick(View v) {
        // Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.cancel_btn, () -> {
            if (getArguments().containsKey("isFromASN") && getArguments().getBoolean("isFromASN")) {
                ApprovalFlowHelper.onConfirmation(false);
            } else {
                ((ConfirmSubmissionListener) getTargetFragment()).onFRNameConfirmation(false);
            }
            getDialog().dismiss();
        });

        actionsMap.put(R.id.submit_btn, () -> {
            if (getArguments().containsKey("isFromASN") && getArguments().getBoolean("isFromASN")) {
                if (validateData(false)) {
                    dropdownDataEntity.setType(getArguments().getInt("type"));
                    addBudgetFund(dropdownDataEntity);
                }
            } else if (getArguments().containsKey("isFromASN") && !getArguments().getBoolean("isFromASN")) {
                if (getArguments().containsKey("type") && getArguments().getInt("type") == 5) {
                    if (validateData(true)) {
                        dropdownDataEntity.setType(getArguments().getInt("type"));
                        addEOATReason(dropdownDataEntity.getCode());
                    }
                }
            } else {
                addDelayReason();
            }
            submit_btn.setEnabled(false);
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }

    public boolean validateData(boolean isForReason){
        dropdownDataEntity =new DropdownDataEntity();
            if (delayReasonName_et.getText().toString().equals("")){
                Toast.makeText(context22, "Please enter code", Toast.LENGTH_SHORT).show();
                return false;
            }
               if (!isForReason){
        if (edittext1.getText().toString().equals("")){
            Toast.makeText(context22, "Please enter Name", Toast.LENGTH_SHORT).show();
            return false;
        }
        }
        dropdownDataEntity.setCode(delayReasonName_et.getText().toString());
        dropdownDataEntity.setName(edittext1.getText().toString());
        dropdownDataEntity.setDescription(description.getText().toString());
        return true;
    }

    @Override
    public void onCancel(DialogInterface dialog) {
        super.onCancel(dialog);
        assert getTargetFragment() != null;
        if (getArguments().containsKey("isFromASN")&&getArguments().getBoolean("isFromASN")) {
            ApprovalFlowHelper.onConfirmation(false);
        }else {
            ((ConfirmSubmissionListener) getTargetFragment()).onFRNameConfirmation(false);
        }
    }
    private void addDelayReason() {
        assert getArguments() != null;
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), delayReasonName_et.getText().toString());
        APIService apiService = ApiUtils.getAPIService();
        dialog = ProgressDialog.show(context22, "", getString(R.string.please_wait_dialog));
        //  progressBar.setVisibility(View.VISIBLE);
        apiService.delayreasonsave(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                //progressBar.setVisibility(View.GONE);
                dialog.dismiss();
                if (response.code() == Utils.CREATED)
                {

                    Toast.makeText(context22, "Reason added successfully !", Toast.LENGTH_SHORT).show();
                    ((ConfirmSubmissionListener) getTargetFragment())
                            .onFRNameConfirmation(true);
                    getDialog().dismiss();



                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context22, "" + msg);
                } else {
                    submit_btn.setEnabled(false);

                    Toast.makeText(context22, context22.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                //Utils.failureCase(context2, progressBar, t.toString());
                dialog.dismiss();
                submit_btn.setEnabled(false);

            }
        });
    }
    private void addBudgetFund(DropdownDataEntity dropdownDataEntity) {
        assert getArguments() != null;
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), new Gson().toJson(dropdownDataEntity));
        Log.w("Http", "" + mobileRequestEntity.toString());
        APIService apiService = ApiUtils.getAPIService();
        dialog = ProgressDialog.show(context22, "", getString(R.string.please_wait_dialog));
        //  progressBar.setVisibility(View.VISIBLE);
        apiService.savefinancialdata(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                submit_btn.setEnabled(true);

                Log.w("Http", "" + response.toString());
                //progressBar.setVisibility(View.GONE);
                dialog.dismiss();
                if (response.code() == 302)
                {
                    Toast.makeText(context22, "Code Already Exist", Toast.LENGTH_SHORT).show();
                }  else if (response.code() == Utils.CREATED)
                {

                    Toast.makeText(context22, "Added successfully !", Toast.LENGTH_SHORT).show();
                    if (getArguments().containsKey("isFromASN")&&getArguments().getBoolean("isFromASN")) {
                        try {
                            ApprovalFlowHelper.onConfirmation(true);
                        }catch (Exception e){
                            e.printStackTrace();
                        }
                    }else {
                        ((ConfirmSubmissionListener) getTargetFragment()).onFRNameConfirmation(false);
                    }
                    getDialog().dismiss();



                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context22, "" + msg);
                } else {
                    submit_btn.setEnabled(true);

                    Toast.makeText(context22, context22.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                //Utils.failureCase(context2, progressBar, t.toString());
                dialog.dismiss();
                submit_btn.setEnabled(true);

            }
        });
    }
    private void addEOATReason(String dropdownDataEntity) {
        assert getArguments() != null;
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), dropdownDataEntity);
        Log.w("HttpEoat", "" + mobileRequestEntity.toString());
        APIService apiService = ApiUtils.getAPIService();
        dialog = ProgressDialog.show(context22, "", getString(R.string.please_wait_dialog));
        //  progressBar.setVisibility(View.VISIBLE);
        apiService.saveReason(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                submit_btn.setEnabled(true);

                Log.w("HttpEOAT", "" + response.toString());
                //progressBar.setVisibility(View.GONE);
                dialog.dismiss();
                if (response.code() == 302)
                {
                    Toast.makeText(context22, "Code Already Exist", Toast.LENGTH_SHORT).show();
                }  else if (response.code() == Utils.OK)
                {

                    Toast.makeText(context22, "Added successfully !", Toast.LENGTH_SHORT).show();

                    ((ConfirmSubmissionListener) getTargetFragment()).onFRNameConfirmation(true);
                    getDialog().dismiss();



                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context22, "" + msg);
                } else {
                    submit_btn.setEnabled(true);

                    Toast.makeText(context22, context22.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                //Utils.failureCase(context2, progressBar, t.toString());
                dialog.dismiss();
                submit_btn.setEnabled(true);

            }
        });
    }


}

