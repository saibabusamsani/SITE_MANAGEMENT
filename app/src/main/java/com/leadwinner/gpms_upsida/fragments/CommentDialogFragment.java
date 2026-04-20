package com.leadwinner.gpms_upsida.fragments;


import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.CommentsListAdapter;
import com.leadwinner.gpms_upsida.dao.DraftCommentsDAO;
import com.leadwinner.gpms_upsida.dao.entity.DraftCommentsEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 20/04/2018.
 */

public class CommentDialogFragment extends DialogFragment {

    private static String mbRefNumber;
    ListView list_view;
    View rootView;
    ImageView send_iv;
    EditText comment_et;
    DraftCommentsEntity entity;
    CommentsListAdapter adapter;
    String measurementId;
    List<DraftCommentsEntity> list = new ArrayList<>();
    boolean isVisible;
    LinearLayout ll_comments;
    Context context;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.Theme_AppCompat_Light_NoActionBar_FullScreen);
    }

    public static CommentDialogFragment newInstance(String message,String mbRefNumber, Boolean isVisible) {
        CommentDialogFragment frag = new CommentDialogFragment();
        // frag.setTargetFragment((Fragment) listener, 1);
        Bundle args = new Bundle();
        args.putString("id", message);
        args.putString("mbRefNumber", mbRefNumber);
        args.putBoolean("isVisible", isVisible);
        frag.setArguments(args);
        return frag;
    }


    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            context=getActivity();
            rootView = inflater.inflate(R.layout.dialog_showing_comments, container, false);
            Bundle bundle = getArguments();
            measurementId = bundle.getString("id");
            mbRefNumber = bundle.getString("mbRefNumber");
            isVisible = bundle.getBoolean("isVisible");

            comment_et = (EditText) rootView.findViewById(R.id.comment_et);
            send_iv = (ImageView) rootView.findViewById(R.id.send_iv);
            list_view = (ListView) rootView.findViewById(R.id.list_view);
            ll_comments = (LinearLayout) rootView.findViewById(R.id.ll_comments);
            /*if (isVisible) {
                ll_comments.setVisibility(View.VISIBLE);
            } else {
                ll_comments.setVisibility(View.GONE);
            }*/
            entity = new DraftCommentsEntity();
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                getListData();
            } else {
                list = DraftCommentsDAO.loadComments(context, measurementId);
                // Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
                if (list != null ) {
                    adapter = new CommentsListAdapter(context, list);
                    list_view.setAdapter(adapter);

                }
            }
            LoginResponseEntity loginResponseEntity = Utils.getLoginDetails(context);
            entity.setEmployeeName(loginResponseEntity.getEmployeeName());
            entity.setDesignationName(loginResponseEntity.getDesignation());
            entity.setCreatedAt(new Date().getTime());
            send_iv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    entity.setComment(comment_et.getText().toString());
                    entity.setMbRecordBOQMeasurementId(measurementId);
                    entity.setMbReferenceNumber(mbRefNumber);
                    // Toast.makeText(context, "id: "+measurementId, Toast.LENGTH_SHORT).show();
                    if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                        sendData();
                        DraftCommentsDAO.saveSingleComment(context, measurementId, entity);
                    } else {
                        Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
                    }
                    dismiss();
                }
            });
        }
        return rootView;
    }

    private void getListData() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, measurementId);

        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getDraftCommentsList(mobileRequestEntity).enqueue(new Callback<List<DraftCommentsEntity>>() {
            @Override
            public void onResponse(Call<List<DraftCommentsEntity>> call, Response<List<DraftCommentsEntity>> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    list = response.body();
                    if (list != null || !list.isEmpty()) {
                        adapter = new CommentsListAdapter(context, list);
                        list_view.setAdapter(adapter);

                        deleteAndSaveNewComments();
                    }
                } else {
                    Toast.makeText(context,  getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }
            }

            @Override
            public void onFailure(Call<List<DraftCommentsEntity>> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                dialog.dismiss();
            }
        });
    }

    private void deleteAndSaveNewComments() {

        DraftCommentsDAO.deleteComments(context, measurementId);

        DraftCommentsDAO.saveComments(context, measurementId,
                list);
    }

    private void sendData() {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(entity));

        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.sendDraftComments(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {

                } else {


                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                dialog.dismiss();
            }
        });
    }

}
