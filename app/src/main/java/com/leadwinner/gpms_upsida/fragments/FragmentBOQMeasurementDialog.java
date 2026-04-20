package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstBOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.DecimalFormat;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FragmentBOQMeasurementDialog extends DialogFragment implements View.OnClickListener {

    private View rootView;
    private TableLayout measurement_tl;
    private TextView loading_tv;
    private String boqId;
    private boolean isBeforeWO;
    //private GetBOQMeasurementsTask getBOQMeasurementsTask;
    private Context context;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_FRAME,
                android.R.style.Theme_Holo_Light_Dialog);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.fragment_dialog_boq_measurements, container, false);
            measurement_tl = (TableLayout) rootView.findViewById(R.id.measurement_tl);
            TextView boqMeasurementHeader_tv = (TextView) rootView.findViewById(R.id.boq_measurement_header_tv);
            loading_tv = (TextView) rootView.findViewById(R.id.loading_tv);
//            lengthHeader_tv = (TextView) rootView.findViewById(R.id.length_header_tv);
//            breadthHeader_tv = (TextView) rootView.findViewById(R.id.breadth_header_tv);
//            heightHeader_tv = (TextView) rootView.findViewById(R.id.height_header_tv);
//            quantityHeader_tv = (TextView) rootView.findViewById(R.id.quantity_header_tv);

            context = getActivity();
            boqId = getArguments().getString("boq_id", null);
            isBeforeWO = getArguments().getBoolean("is_before_wo");
            boqMeasurementHeader_tv.setText(getArguments().getString("boq_alias_name", ""));
            getBOQMeasurements();

            boqMeasurementHeader_tv.setOnClickListener(this);
        }
        return rootView;
    }

    private void getBOQMeasurements() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
         /*   getBOQMeasurementsTask = new GetBOQMeasurementsTask();
            getBOQMeasurementsTask.execute();*/
            getBOQMeasurementData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getBOQMeasurementData() {
        APIService apiService = ApiUtils.getAPIService();

        loading_tv.setVisibility(View.VISIBLE);
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, boqId);

        apiService.getBoqMeasurementDetails(mobileRequestEntity).enqueue(new Callback<List<DetailedEstBOQMeasurementEntity>>() {
            @Override
            public void onResponse(Call<List<DetailedEstBOQMeasurementEntity>> call, Response<List<DetailedEstBOQMeasurementEntity>> response) {
                Log.w("Http", "" + response.toString());
                loading_tv.setVisibility(View.GONE);
                if (response.code()==Utils.OK) {
                    List<DetailedEstBOQMeasurementEntity> measurementList  =response.body();
                    if (measurementList != null && !measurementList.isEmpty()) {
                        Log.w("MeasurementDialog", measurementList.toString());
                        addMeasurementRow(measurementList);
                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }
            }

            @Override
            public void onFailure(Call<List<DetailedEstBOQMeasurementEntity>> call, Throwable t) {
                loading_tv.setVisibility(View.GONE);
                Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
       /* if (getBOQMeasurementsTask != null) {
            getBOQMeasurementsTask.cancel(true);
            getBOQMeasurementsTask = null;
        }*/
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.boq_measurement_header_tv:
                this.dismiss();
                break;
        }
    }

    private void addMeasurementRow(List<DetailedEstBOQMeasurementEntity> measurementsList) {
        float totalQuantity = 0;
        for (DetailedEstBOQMeasurementEntity entity : measurementsList) {
            LayoutInflater inflater = LayoutInflater.from(context);
            final View measurement = inflater.inflate(R.layout.boq_measurements_table_item, null);
            EditText length_et = (EditText) measurement.findViewById(R.id.length_et);
            EditText breadth_et = (EditText) measurement.findViewById(R.id.breadth_et);
            EditText height_et = (EditText) measurement.findViewById(R.id.height_et);
            EditText quantity_et = (EditText) measurement.findViewById(R.id.quantity_et);
            EditText number_et = (EditText) measurement.findViewById(R.id.numbers_et);
            EditText description_et = (EditText) measurement.findViewById(R.id.description_et);

            //if data is there, then only render to view
            if (entity.getItemName() != null) {
                description_et.setText(entity.getItemName());
            }

            if (entity.getLength() != 0) {
                length_et.setText("" + entity.getLength());
            }

            if (entity.getWidth() != 0) {
                breadth_et.setText("" + entity.getWidth());
            }

            if (entity.getHeight() != 0) {
                height_et.setText("" + entity.getHeight());
            }

            DecimalFormat formatter = new DecimalFormat("###.#");
            number_et.setText("" + formatter.format(entity.getCount())
                    + " x " + formatter.format(entity.getNumbers()));
            quantity_et.setText("" + entity.getQuantity());
            totalQuantity += entity.getQuantity();
            //    String description = entity.getDescription();

            measurement_tl.addView(measurement);
        }

        LayoutInflater inflater = LayoutInflater.from(context);
        final View measurement = inflater.inflate(R.layout.boq_measurements_total_quantity, null);
        EditText quantity_et = (EditText) measurement.findViewById(R.id.quantity_et);

        quantity_et.setText(Utils.getQuantity(totalQuantity));
        measurement_tl.addView(measurement);

    }

}
