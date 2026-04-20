package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.widget.AppCompatRadioButton;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DPRBOQListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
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
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 3/17/2018.
 */

public class DPRHistoryViewNew extends Fragment implements View.OnClickListener {

    private View rootView;

    private Context context;
    private String dprRecordNum,workName;
    TextView workName_tv;

    private List<DPRFormEntity> dprList;
    private DPRFormEntity dprFormEntity;
    private ProgressBar progressBar;
    private View imageDivider;
    TextView dprDate_tv, address_tv, imageHeader_tv, dpr_submited_by_tv,previous_tv, next_tv;
    private LinearLayout mbRecords_ll, images_ll;
    private ImageView contractorSignature_iv;
    private TableRow tr_address;
    private RelativeLayout msg_rl;
    private int index;
    private LinearLayout view_ll;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
            rootView = inflater.inflate(R.layout.dpr_view_for_history_new, container, false);
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);

            context = getActivity();
            dprRecordNum = getArguments().getString("dpr_record_id");
            workName=getArguments().getString("work_name");
            workName_tv.setText(getArguments().getString("work_name"));
            tr_address = (TableRow) rootView.findViewById(R.id.tr_address);
            dpr_submited_by_tv = (TextView) rootView.findViewById(R.id.dpr_submited_by_tv);
            dprDate_tv = (TextView) rootView.findViewById(R.id.dpr_date_tv);
            address_tv = (TextView) rootView.findViewById(R.id.dpr_address_tv);
            contractorSignature_iv = (ImageView) rootView.findViewById(R.id.contractor_signature_iv);
            imageHeader_tv = (TextView) rootView.findViewById(R.id.image_header_tv);
            imageDivider = rootView.findViewById(R.id.image_divider);
            images_ll = (LinearLayout) rootView.findViewById(R.id.images_ll);
            mbRecords_ll = (LinearLayout) rootView.findViewById(R.id.mb_records_ll);
            previous_tv = (TextView) rootView.findViewById(R.id.previous_tv);
            next_tv = (TextView) rootView.findViewById(R.id.next_tv);
            msg_rl = (RelativeLayout) rootView.findViewById(R.id.msg_rl);;
            view_ll=(LinearLayout)rootView.findViewById(R.id.view_ll);
            dprList = new ArrayList<>();

            index = getArguments().getInt("index", 0);
            dprList = ((MainActivity) (context)).getDprFormEntityList();
            dprFormEntity=new DPRFormEntity();

            if (dprList == null) {
                getDprRecords();
            } else {
                dprFormEntity=dprList.get(index);
                populateData();
            }

            previous_tv.setOnClickListener(this);
            next_tv.setOnClickListener(this);

        return rootView;
    }

    private void getDprRecords() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getDprView();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void getDprView() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, dprRecordNum);
        //mobileRequestEntity.setForApproval(false);
        apiService.getDPRHistoryData(mobileRequestEntity).enqueue(new Callback<List<DPRFormEntity>>() {
            @Override
            public void onResponse(Call<List<DPRFormEntity>> call, Response<List<DPRFormEntity>> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    dprList = response.body();
                    if (dprList != null && !dprList.isEmpty()) {
                        ((MainActivity) context).setDprFormEntityList(dprList);
                        populateData();
                    }else{
                        msg_rl.setVisibility(View.VISIBLE);
                        view_ll.setVisibility(View.GONE);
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
            public void onFailure(Call<List<DPRFormEntity>> call, Throwable t) {
                Utils.failureCase(context, progressBar, t.toString());
            }
        });
    }


    private void populateData() {
        dprFormEntity=dprList.get(index);
        tr_address.setVisibility(View.GONE);
        dprDate_tv.setText("  "+ DateAndTimeUtils.getFormattedDateTime(new Date(dprFormEntity.getCreatedAt())));
        dpr_submited_by_tv.setText("  "+dprFormEntity.getEngineerEmployeeName());
        address_tv.setText(dprFormEntity.getGpsAddress());
        Picasso.get().load(HttpHelper.IMAGE_URL + dprFormEntity.getSignature())
                .placeholder(R.drawable.ic_loading).into(contractorSignature_iv);

            List<DPRBOQListEntity> dprboqListEntities = dprFormEntity.getDprBOQsEntities();

            for (int i = 0; i < dprboqListEntities.size(); i++) {
                DPRBOQListEntity dprboqListEntity = dprboqListEntities.get(i);
                LayoutInflater inflater = LayoutInflater.from(context);
                View boqItemView = inflater.inflate(R.layout.dpr_boq_item_view_form, null);
                final TableLayout boqMeasurements_tl = (TableLayout) boqItemView.findViewById(R.id.boq_measurements_tl);
                final TextView boqItemNumber_tv = (TextView) boqItemView.findViewById(R.id.boq_item_number_tv);
                TextView boq_tv = (TextView) boqItemView.findViewById(R.id.boq_tv);
                TextView boqDescription_tv = (TextView) boqItemView.findViewById(R.id.boq_description_tv);
                ImageView newBOQ_iv = (ImageView) boqItemView.findViewById(R.id.new_boq_iv);
                TextView uom_tv = (TextView) boqItemView.findViewById(R.id.uom_tv);
                TextView approxQuantity_et = (TextView) boqItemView.findViewById(R.id.approximate_quantity_et);
                TextView comments_et = (TextView) boqItemView.findViewById(R.id.comments_et);
                AppCompatRadioButton statusCompleted_rb = (AppCompatRadioButton) boqItemView.findViewById(R.id.status_completed_rb);
                AppCompatRadioButton statusNotCompleted_rb = (AppCompatRadioButton) boqItemView.findViewById(R.id.status_not_completed_rb);

                statusCompleted_rb.setClickable(false);
                statusNotCompleted_rb.setClickable(false);

                boqItemNumber_tv.setText(dprboqListEntity.getBoqItemNumber());
                if (i > 0) {
                    boqMeasurements_tl.setVisibility(View.GONE);
                    boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                }

                boqItemNumber_tv.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (boqMeasurements_tl.getVisibility() == View.VISIBLE) {
                            boqMeasurements_tl.setVisibility(View.GONE);
                            boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
                        } else {
                            boqMeasurements_tl.setVisibility(View.VISIBLE);
                            boqItemNumber_tv.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_collapse, 0);
                        }
                    }
                });

                boq_tv.setText(dprboqListEntity.getAliasName());
                boqDescription_tv.setText(dprboqListEntity.getBoqItemDescription());
                if (dprboqListEntity.isNewBOQ()) {
                    newBOQ_iv.setVisibility(View.VISIBLE);
                }
                uom_tv.setText(dprboqListEntity.getUomName());
                approxQuantity_et.setText(Float.toString(dprboqListEntity.getExecutedQuantity()));
                comments_et.setText(dprboqListEntity.getComments());
                if (dprboqListEntity.isBoqStatus()) {
                    statusCompleted_rb.setChecked(true);
                    statusNotCompleted_rb.setChecked(false);
                } else {
                    statusCompleted_rb.setChecked(false);
                    statusNotCompleted_rb.setChecked(true);
                }
                mbRecords_ll.addView(boqItemView, mbRecords_ll.getChildCount());
            }
        if(dprList.size()==1){
            previous_tv.setVisibility(View.GONE);
            next_tv.setVisibility(View.GONE);
        }else if (index==dprList.size()-1) {
            previous_tv.setVisibility(View.VISIBLE);
        }else if(index==0 && dprList.size()>1){
            next_tv.setVisibility(View.VISIBLE);
        }else{
            previous_tv.setVisibility(View.VISIBLE);
            next_tv.setVisibility(View.VISIBLE);
        }
        showImages(dprFormEntity,imageHeader_tv,images_ll);
    }

    private void showImages(final DPRFormEntity dprFormEntity,TextView imageHeader_tv,LinearLayout images_ll) {
        if (dprFormEntity.getDprImages() != null && !dprFormEntity.getDprImages().isEmpty()) {
            imageHeader_tv.setVisibility(View.VISIBLE);
            imageDivider.setVisibility(View.VISIBLE);
            images_ll.setVisibility(View.VISIBLE);
            for (int i = 0; i < dprFormEntity.getDprImages().size(); i++) {
                ImageView imageView = new ImageView(context);
                imageView.setTag(i);
                imageView.setLayoutParams(new LinearLayout.LayoutParams(100, ViewGroup.LayoutParams.MATCH_PARENT));
                Picasso.get().load(HttpHelper.IMAGE_URL + dprFormEntity.getDprImages().get(i))
                        .placeholder(R.drawable.ic_loading).into(imageView);
                images_ll.addView(imageView, i);
                imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showFullImage((Integer) v.getTag(),dprFormEntity);
                    }
                });
                List<String> dprImageList = new ArrayList<>();
                dprImageList.add(dprFormEntity.getDprImages().get(i));
            }
        } else {
            imageHeader_tv.setVisibility(View.GONE);
            imageDivider.setVisibility(View.GONE);
            images_ll.setVisibility(View.GONE);
        }
    }

    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position,DPRFormEntity dprFormEntity) {
        List<String> imageNamesList = new ArrayList<>(dprFormEntity.getDprImages());
        for (int i = 0; i < dprFormEntity.getDprImages().size(); i++) {
            imageNamesList.add(dprFormEntity.getDprImages().get(i));
        }
        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageNamesList);
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

    @Override
    public void onClick(View v) {
        Bundle bundle = new Bundle();
        bundle.putString("work_name",workName);
        switch (v.getId()) {
            case R.id.previous_tv:
                bundle.putInt("index", --index);
                break;

            case R.id.next_tv:
                bundle.putInt("index", ++index);
                break;
        }

        Fragment fragment = new DPRHistoryViewNew();
        fragment.setArguments(bundle);
        FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.container, fragment);
        fragmentTransaction.commit();
    }
}
