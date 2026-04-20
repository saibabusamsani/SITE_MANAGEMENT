package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.HindranceRegisterEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 22/03/2018.
 */

public class HinderanceViewFragment extends Fragment {
    View rootView;
    private Context context;
    APIService apiService;
    String work_name, winCode, id;
    private TextView imageHeader_tv,work_name_tv, wincode_tv, date_of_occurence_tv, date_of_clearance_tv, engg_designation_tv;
    private ImageView engg_signature_iv, contractor_signature_iv;
    private EditText nature_of_hindrance_et, contractor_applied_date_et, engg_approved_date_et, overlapping_period_et, engg_name_et, contractor_name_et, comments_et;
    private Button submit_btn;
    private boolean enggSignatureCaptured;
    private HindranceRegisterEntity responseEntity;
    private LinearLayout images_ll;
    private View imageDivider;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.hindrance_view_fragment, container, false);
        context = getActivity();
        init();
        work_name = getArguments().getString("work_name");
        winCode = getArguments().getString("win_code");
        id = getArguments().getString("id");
        work_name_tv.setText(work_name);
        wincode_tv.setText(winCode);
        apiService = ApiUtils.getAPIService();
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getData();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
        Utils.checkModuleVisibility(context,(ViewGroup) rootView);

        return rootView;

    }

    private void init() {
        work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
        date_of_occurence_tv = (TextView) rootView.findViewById(R.id.date_of_occurence_tv);
        date_of_clearance_tv = (TextView) rootView.findViewById(R.id.date_of_clearance_tv);
        engg_designation_tv = (TextView) rootView.findViewById(R.id.engg_designation_tv);
        engg_signature_iv = (ImageView) rootView.findViewById(R.id.engg_signature_iv);
        contractor_signature_iv = (ImageView) rootView.findViewById(R.id.contractor_signature_iv);
        nature_of_hindrance_et = (EditText) rootView.findViewById(R.id.nature_of_hindrance_et);
        contractor_applied_date_et = (EditText) rootView.findViewById(R.id.contractor_applied_date_et);
        engg_approved_date_et = (EditText) rootView.findViewById(R.id.engg_approved_date_et);
        overlapping_period_et = (EditText) rootView.findViewById(R.id.overlapping_period_et);
        engg_name_et = (EditText) rootView.findViewById(R.id.engg_name_et);
        contractor_name_et = (EditText) rootView.findViewById(R.id.contractor_name_et);
        comments_et = (EditText) rootView.findViewById(R.id.comments_et);
        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
        images_ll = (LinearLayout) rootView.findViewById(R.id.images_ll);
        imageHeader_tv = (TextView) rootView.findViewById(R.id.image_header_tv);
        imageDivider = rootView.findViewById(R.id.image_divider);

        nature_of_hindrance_et.setEnabled(false);
        contractor_applied_date_et.setEnabled(false);
        engg_approved_date_et.setEnabled(false);
        overlapping_period_et.setEnabled(false);
        engg_name_et.setEnabled(false);
        contractor_name_et.setEnabled(false);
        comments_et.setEnabled(false);
        engg_signature_iv.setClickable(false);
        contractor_signature_iv.setClickable(false);
        submit_btn.setVisibility(View.GONE);

    }

    private void getData() {
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, id);
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getHindrancesView(mobileRequestEntity).enqueue(new Callback<HindranceRegisterEntity>() {
            @Override
            public void onResponse(Call<HindranceRegisterEntity> call, Response<HindranceRegisterEntity> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    responseEntity = response.body();
                    if (responseEntity != null) {
                        populateData();

                    } else {
                        Toast.makeText(context,
                                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }

                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(Call<HindranceRegisterEntity> call, Throwable t) {
                Log.w("Http", "" + t.toString());
                dialog.dismiss();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void populateData() {

        date_of_occurence_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(responseEntity.getDateOfOccurence())));
        date_of_clearance_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(responseEntity.getDateOfClearance())));
        engg_designation_tv.setText(""+responseEntity.getDesignationName());
        //engg_signature_iv.setText("");
        // contractor_signature_iv.setText("");
        nature_of_hindrance_et.setText("" + responseEntity.getNatureOfHindrance());
        contractor_applied_date_et.setText("" + responseEntity.getNumberOfDaysContractorApplied());
        engg_approved_date_et.setText("" + responseEntity.getNumberOfDaysEngineersRecommended());
        overlapping_period_et.setText("" + responseEntity.getOverlappingPeriod());
        engg_name_et.setText("" + responseEntity.getEmployeeName());
        contractor_name_et.setText("" + responseEntity.getContractorName());
        comments_et.setText("" + responseEntity.getRemarks());
		Utils.addFileNumberUI(context, winCode, responseEntity.getFileNumber(), (ViewGroup) rootView, 4, true, true, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);

        if(responseEntity.getImages()!=null && !responseEntity.getImages().isEmpty()){
            imageHeader_tv.setVisibility(View.VISIBLE);
            imageDivider.setVisibility(View.VISIBLE);
            images_ll.setVisibility(View.VISIBLE);
            for(int i=0;i<responseEntity.getImages().size();i++){
                ImageView imageView = new ImageView(context);
                imageView.setTag(i);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(100, ViewGroup.LayoutParams.MATCH_PARENT);
                lp.setMargins(5,5,5,5);
                imageView.setLayoutParams(lp);
                Picasso.get().load(HttpHelper.IMAGE_URL + responseEntity.getImages().get(i))
                        .placeholder(R.drawable.ic_loading).into(imageView);
                images_ll.addView(imageView, i);
                imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showFullImage((Integer) v.getTag());
                    }
                });
            }
        } else {
            imageHeader_tv.setVisibility(View.GONE);
            imageDivider.setVisibility(View.GONE);
            images_ll.setVisibility(View.GONE);
        }

        Picasso.get().load(HttpHelper.IMAGE_URL + responseEntity.getContractorSignature())
                .placeholder(R.drawable.ic_loading).into(contractor_signature_iv);

        Picasso.get().load(HttpHelper.IMAGE_URL + responseEntity.getEngineerSignature())
                .placeholder(R.drawable.ic_loading).into(engg_signature_iv);
    }


    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position) {

        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) responseEntity.getImages());
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }
}

