package com.leadwinner.gpms_upsida.fragments;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by Administrator on 10/28/2017.
 */

public class AlertDailogForMBookFragment extends DialogFragment implements View.OnClickListener {


    public interface ConfirmSubmissionListener {
        void onConfirmation(boolean status);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE,  R.style.Dialog_No_Border);
    }

    public static AlertDailogForMBookFragment newInstance(String message,
                                                          ConfirmSubmissionListener listener) {
        AlertDailogForMBookFragment frag = new AlertDailogForMBookFragment();
        frag.setTargetFragment((Fragment) listener, 1);
        Bundle args = new Bundle();
        args.putString("message", message);
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.summery_mbookdailog, container, false);
        TextView work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        TextView wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
        TextView confirm_tv = (TextView) rootView.findViewById(R.id.confirm_tv);
        Button no_btn = (Button) rootView.findViewById(R.id.no_btn);
        Button yes_btn = (Button) rootView.findViewById(R.id.yes_btn);
        Button close_button = (Button) rootView.findViewById(R.id.close_button);
        LinearLayout ll_summery = (LinearLayout) rootView.findViewById(R.id.ll_summery);
        no_btn.setOnClickListener(this);
        yes_btn.setOnClickListener(this);
        close_button.setOnClickListener(this);
        work_name_tv.setText("" + getArguments().getString("work_name"));
        wincode_tv.setText("" + getArguments().getString("wincode"));
        confirm_tv.setText(getString(R.string.confirmation_message));
        List<BOQMeasurementEntity> boqMeasurementEntities = ((MainActivity) getActivity()).getAllMeasurement();


        for (int i = 0; i < boqMeasurementEntities.size(); i++) {

            LinearLayout summeryLayout = (LinearLayout) LayoutInflater.from(getActivity()).inflate(R.layout.mbook_summery, null);

            TextView aliasName = (TextView) summeryLayout.findViewById(R.id.work_name_tv);
            TextView total_ecv_tv = (TextView) summeryLayout.findViewById(R.id.total_ecv_tv);

            aliasName.setText((1 + i) + ". " + boqMeasurementEntities.get(i).getAliasName());
            total_ecv_tv.setText("- " + String.valueOf(boqMeasurementEntities.get(i).getMeasuredQuantity() - boqMeasurementEntities.get(i).getDeviationsDeduction()) + " " + boqMeasurementEntities.get(i).getUomName());

            ll_summery.addView(summeryLayout, i);

        }
        return rootView;
    }

    @Override
    public void onClick(View v) {
        // Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.yes_btn, () -> {
            ((ConfirmSubmissionListener) getTargetFragment()).onConfirmation(true);
            getDialog().dismiss();
        });

        actionsMap.put(R.id.no_btn, () -> {
            ((ConfirmSubmissionListener) getTargetFragment()).onConfirmation(false);
            getDialog().dismiss();
        });

        actionsMap.put(R.id.close_button, () -> {
            ((ConfirmSubmissionListener) getTargetFragment()).onConfirmation(false);
            getDialog().dismiss();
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


    @Override
    public void onCancel(DialogInterface dialog) {
        super.onCancel(dialog);
        ((ConfirmSubmissionListener) getTargetFragment())
                .onConfirmation(false);
    }

}

