package com.leadwinner.gpms_upsida.fragments;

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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DPRBOQListEntity;
import com.leadwinner.gpms_upsida.dao.entity.DPRFormEntity;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.MainActivity;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Administrator on 8/30/2017.
 */

public class DPRStatusListViewFragment extends Fragment {
    private View rootView;
    private TextView dprDate_tv, workName_tv, imageHeader_tv, address_tv;
    private LinearLayout mbRecords_ll, images_ll;
    private ImageView contractorSignature_iv;
    private Context context;
    private List<ImageEntity> measurementImageList;
    private String mbReferenceNumber;
    private DPRFormEntity dprFormEntity;
    private HttpHelper netHelper;
    private ProgressBar progressBar;
    private View imageDivider;
    private EditText contractorName_et;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.dpr_form_view, container, false);
            context = getActivity();
            dprFormEntity = new DPRFormEntity();
            dprDate_tv = (TextView) rootView.findViewById(R.id.dpr_date_tv);
            workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
            mbRecords_ll = (LinearLayout) rootView.findViewById(R.id.mb_records_ll);
            dprDate_tv = (TextView) rootView.findViewById(R.id.dpr_date_tv);
            contractorSignature_iv = (ImageView) rootView.findViewById(R.id.contractor_signature_iv);
            progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
            imageHeader_tv = (TextView) rootView.findViewById(R.id.image_header_tv);
            address_tv = (TextView) rootView.findViewById(R.id.address_tv);
            imageDivider = (View) rootView.findViewById(R.id.image_divider);
            images_ll = (LinearLayout) rootView.findViewById(R.id.images_ll);
            contractorName_et=(EditText)rootView.findViewById(R.id.contractor_name_et);
            contractorName_et.setVisibility(View.GONE);
            mbReferenceNumber = getArguments().getString("mb_record_id");
            ((MainActivity)context).setToolbarTitle(getResources().getString(R.string.dpr));
            // ((MainActivity) getActivity()).setTitle(getString(R.string.dpr));

            getMBookRecords();

        }
        return rootView;
    }

    private void getMBookRecords() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getDPRData();

        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }
    }
    private void getDPRData() {
        APIService apiService = ApiUtils.getAPIService();
        progressBar.setVisibility(View.VISIBLE);
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, mbReferenceNumber);
        apiService.getDPRHistoryView(mobileRequestEntity).enqueue(new Callback<DPRFormEntity>() {
            @Override
            public void onResponse(Call<DPRFormEntity> call, Response<DPRFormEntity> response) {
                Log.w("Http", response.toString());
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful()) {
                    dprFormEntity = response.body();
                    if (dprFormEntity != null) {
                        populateData();
                    }
                } else {
                    Toast.makeText(context,
                            context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }

            }

            @Override
            public void onFailure(Call<DPRFormEntity> call, Throwable t) {
                t.printStackTrace();
                progressBar.setVisibility(View.GONE);
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }


    private void populateData() {
        Log.w("MBViewFrag", dprFormEntity.toString());
        workName_tv.setText(getArguments().getString("work_name"));
        dprDate_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(dprFormEntity.getCreatedAt())));
        address_tv.setText(dprFormEntity.getGpsAddress());
        Picasso.get().load(HttpHelper.IMAGE_URL + dprFormEntity.getContractorSignature())
                .placeholder(R.drawable.ic_loading).into(contractorSignature_iv);
        List<DPRBOQListEntity> dprboqListEntities = dprFormEntity.getDprBOQsEntities();
        Log.w("dprboqListEntities", dprboqListEntities.toString());
        for (int i = 0; i < dprboqListEntities.size(); i++) {
            DPRBOQListEntity boqMeasurementEntity = dprboqListEntities.get(i);
            Log.w("boqMeasurementEntity", boqMeasurementEntity.toString());
            LayoutInflater inflater = LayoutInflater.from(context);
            View boqItemView = inflater.inflate(R.layout.dpr_boq_item_form, null);
            final TableLayout boqMeasurements_tl = (TableLayout) boqItemView.findViewById(R.id.boq_measurements_tl);
            final TextView boqItemNumber_tv = (TextView) boqItemView.findViewById(R.id.boq_item_number_tv);
            TextView boq_tv = (TextView) boqItemView.findViewById(R.id.boq_tv);
            TextView boqDescription_tv = (TextView) boqItemView.findViewById(R.id.boq_description_tv);
            ImageView newBOQ_iv = (ImageView) boqItemView.findViewById(R.id.new_boq_iv);
            TextView uom_tv = (TextView) boqItemView.findViewById(R.id.uom_tv);
            EditText approxQuantity_et = (EditText) boqItemView.findViewById(R.id.approximate_quantity_et);
            EditText comments_et = (EditText) boqItemView.findViewById(R.id.comments_et);
            RadioGroup status_rg = (RadioGroup) boqItemView.findViewById(R.id.status_rg);
            RadioButton statusCompleted_rb = (RadioButton) boqItemView.findViewById(R.id.status_completed_rb);
            RadioButton statusNotCompleted_rb = (RadioButton) boqItemView.findViewById(R.id.status_not_completed_rb);

            statusCompleted_rb.setClickable(false);
            statusNotCompleted_rb.setClickable(false);

            Log.w("getBoqItemNumber", boqMeasurementEntity.getBoqItemNumber());
            boqItemNumber_tv.setText(boqMeasurementEntity.getBoqItemNumber());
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


            boq_tv.setText(boqMeasurementEntity.getAliasName());
            boqDescription_tv.setText(boqMeasurementEntity.getItemDescription());
            if (boqMeasurementEntity.isNewBOQ()) {
                newBOQ_iv.setVisibility(View.VISIBLE);
            }
            uom_tv.setText(boqMeasurementEntity.getUomName());
            approxQuantity_et.setText(Float.toString(boqMeasurementEntity.getExecutedQuantity()));
            approxQuantity_et.setEnabled(false);
            comments_et.setText(boqMeasurementEntity.getComments());
            comments_et.setEnabled(false);
            if (boqMeasurementEntity.isBoqStatus()) {
                statusCompleted_rb.setChecked(true);
                statusNotCompleted_rb.setChecked(false);
            } else {
                statusCompleted_rb.setChecked(false);
                statusNotCompleted_rb.setChecked(true);
            }
            mbRecords_ll.addView(boqItemView, mbRecords_ll.getChildCount());

        }
        showImages();
    }

    private void showImages() {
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
                        showFullImage((Integer) v.getTag());
                    }
                });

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
    private void showFullImage(int position) {
        List<String> imageNamesList = new ArrayList<>(dprFormEntity.getDprImages().size());
        for (String entity : dprFormEntity.getDprImages()) {
            imageNamesList.add(entity);
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageNamesList);
        DialogFragment fragment = DialogFragmentImageFullView.newInstance();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = getActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

}
