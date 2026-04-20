package com.leadwinner.gpms_upsida.fragments;

import android.app.DatePickerDialog;
import android.app.DatePickerDialog.OnDateSetListener;
import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class DatePickerFragment extends DialogFragment {
    private OnDateSetListener mFragment;
    private int year;
    private int monthOfYear;
    private int dayOfMonth;

    public void setCallBack(OnDateSetListener mFragment) {
        this.mFragment = mFragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Bundle bundle = getArguments();
        if (bundle != null) {
            year = bundle.getInt("year");
            monthOfYear = bundle.getInt("monthOfYear");
            dayOfMonth = bundle.getInt("dayOfMonth");
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), mFragment, year, monthOfYear, dayOfMonth);
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        return datePickerDialog;
    }

}
