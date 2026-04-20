package com.leadwinner.gpms_upsida.fragments;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.core.content.ContextCompat;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.SPHelper;

import static com.google.android.gms.wearable.DataMap.TAG;

/**
 * Created by Srinivasv on 10/20/2017.
 */
public class FragmentAlertDialogForAsnAndTsn extends DialogFragment implements View.OnClickListener {
    private View rootView;



    public interface ConfirmSubmissionListener {
        void onConfirmation(boolean status);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE,  R.style.Dialog_No_Border);
    }

    public static FragmentAlertDialogForAsnAndTsn newInstance(String message,
                                                              ConfirmSubmissionListener listener) {
        FragmentAlertDialogForAsnAndTsn frag = new FragmentAlertDialogForAsnAndTsn();
        frag.setTargetFragment((Fragment) listener, 1);
        Bundle args = new Bundle();
        args.putString("message", message);
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.confirmation_dialog_for_asn_tsn, container, false);
            TextView message = (TextView) rootView.findViewById(R.id.message);
            TextView work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
            TextView wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
            TextView confirm_tv = (TextView) rootView.findViewById(R.id.confirm_tv);
            Button no_btn = (Button) rootView.findViewById(R.id.no_btn);
            Button yes_btn = (Button) rootView.findViewById(R.id.yes_btn);
            Button close_button = (Button) rootView.findViewById(R.id.close_button);
            no_btn.setOnClickListener(this);
            yes_btn.setOnClickListener(this);
            close_button.setOnClickListener(this);
            work_name_tv.setText("" + getArguments().getString("work_name"));
            wincode_tv.setText("" + getArguments().getString("wincode"));
            confirm_tv.setText("Do you want proceed ?");
            String status = getArguments().getString("status");
            switch (status) {
                case "CHECKED":
                    if (getArguments().getBoolean("asn", true)) {
                        message.append("" + SPHelper.getSP(getActivity(),"adminSanctionLabel")+" record ");
                    } else {
                        message.append("" + SPHelper.getSP(getActivity(),"technicalSanctionLabel")+" record ");
                    }
                    message.append(getArguments().getString("status").toLowerCase() + " by ");
                    message.append(getColoredString(getArguments().getString("from_name") + " ( " + getArguments().getString("from_designation") +
                            " ) ", ContextCompat.getColor(getActivity(), R.color.black)));
                    message.append(" and sent to ");
                    message.append(getColoredString(getArguments().getString("toEmpName") + " ( " + getArguments().getString("toEmpDesignationName") + " ) . "
                            , ContextCompat.getColor(getActivity(), R.color.black)));

                    break;
                case "REVERTED":
                    if (getArguments().getBoolean("asn", true)) {
                        message.append("" + SPHelper.getSP(getActivity(),"adminSanctionLabel")+" record ");
                    } else {
                        message.append( "" + SPHelper.getSP(getActivity(),"technicalSanctionLabel")+" record ");
                    }
                    message.append(getArguments().getString("status").toLowerCase() + " by ");
                    message.append(getColoredString(getArguments().getString("from_name") + " ( " + getArguments().getString("from_designation") + " ) "
                            , ContextCompat.getColor(getActivity(), R.color.black)));
                    break;
                case "REJECTED":
                    message.append("Are you sure you want to ");
                    String statusChange = getArguments().getString("status");
                    if(statusChange.equals("REVERTED")){
                        statusChange = "REVERT";
                    }else if(statusChange.equals("REJECTED")){
                        statusChange = "REJECT";
                    }
                    message.append(getColoredString(statusChange.toLowerCase(), ContextCompat.getColor(getActivity(), R.color.colorDangerButton)));
                    message.append(" this record ..?");
                    confirm_tv.setVisibility(View.GONE);
                    break;
                case "NOT_RELEVANT":
                    message.append("Record marked as ");
                    message.append(getColoredString("not relevent", ContextCompat.getColor(getActivity(), R.color.colorDangerButton)));
                    message.append(" and sent to ");
                    message.append(getColoredString(getArguments().getString("toEmpName") + " ( " + getArguments().getString("toEmpDesignationName") + " ) . "
                            , ContextCompat.getColor(getActivity(), R.color.black)));


                    break;
                case "APPROVED":
                    if (getArguments().getBoolean("asn", false)) {
                        message.append("" + SPHelper.getSP(getActivity(),"adminSanctionLabel")+" record ");
                    } else {
                        message.append("" + SPHelper.getSP(getContext(),"technicalSanctionLabel")+" record ");
                    }
                    message.append(getArguments().getString("status").toLowerCase() + " by ");
                    message.append(getColoredString(getArguments().getString("from_name") + " ( " + getArguments().getString("from_designation") +
                            " ) ", ContextCompat.getColor(getActivity(), R.color.black)));
                    message.append(" and sent to ");
                    message.append(getColoredString(getArguments().getString("toEmpName") + " ( " + getArguments().getString("toEmpDesignationName") +
                            " ) ", ContextCompat.getColor(getActivity(), R.color.black)));
                    if (getArguments().getBoolean("asn", false)) {
                        message.append(" for "+"" + SPHelper.getSP(getActivity(),"technicalSanctionLabel"));
                    } else {
                        message.append(" for Procurement");

                    }
                    break;
                case "FORWARD":
                    if (getArguments().getBoolean("asn", true)) {
                        message.append("" + SPHelper.getSP(getActivity(),"adminSanctionLabel")+" record ");
                    } else {
                        message.append("" + SPHelper.getSP(getActivity(),"technicalSanctionLabel")+" record ");
                    }
                    message.append(getArguments().getString("status").toLowerCase() + " by ");
                    message.append(getColoredString(getArguments().getString("from_name") + " ( " + getArguments().getString("from_designation") +
                            " ) ", ContextCompat.getColor(getActivity(), R.color.black)));
                    message.append(" and sent to ");
                    message.append(getColoredString(getArguments().getString("toEmpName") + " ( " + getArguments().getString("toEmpDesignationName") + " ) . "
                            , ContextCompat.getColor(getActivity(), R.color.black)));

                    break;
                case "SCRUTINIZED":
                    if (getArguments().getBoolean("asn", false)) {
                        message.append("" + SPHelper.getSP(getActivity(),"adminSanctionLabel")+" record ");
                    } else {
                        message.append("" + SPHelper.getSP(getActivity(),"technicalSanctionLabel")+" record ");
                    }
                    message.append(getArguments().getString("status").toLowerCase() + " by ");
                    message.append(getColoredString(getArguments().getString("from_name") + " ( " + getArguments().getString("from_designation") +
                            " ) ", ContextCompat.getColor(getActivity(), R.color.black)));
                    message.append(" and sent to ");
                    message.append(getColoredString(getArguments().getString("toEmpName") + " ( " + getArguments().getString("toEmpDesignationName") + " ) . "
                            , ContextCompat.getColor(getActivity(), R.color.black)));

                    break;
            }
           /* if (status.equals("APPROVED")) {
                if (getArguments().getBoolean("asn", false)) {
                    message.append("" + SPHelper.getSP(getActivity(),"adminSanctionLabel")+" record ");
                } else {
                    message.append("" + SPHelper.getSP(getActivity(),"technicalSanctionLabel")+" record "+".");
                }
                message.append(getArguments().getString("status").toLowerCase() + " by ");
                message.append(getColoredString(getArguments().getString("from_name") + " ( " + getArguments().getString("from_designation") +
                        " ) ", ContextCompat.getColor(getActivity(), R.color.black)));
              *//*  message.append(" and sent to ");
                message.append(getColoredString(getArguments().getString("toEmpName") + " ( " + getArguments().getString("toEmpDesignationName") + " ) . "
                        , ContextCompat.getColor(getActivity(), R.color.black)));
                message.append(" Technical Sanction ");*//*

            }*/

        }
        return rootView;
    }

    /***
     * @param mString this will setup to your textView
     * @param colorId text will fill with this color.
     * @return string with color, it will append to textView.
     */
    private static Spannable getColoredString(String mString, int colorId) {
        Spannable spannable = new SpannableString(mString);
        spannable.setSpan(new ForegroundColorSpan(colorId), 0, spannable.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        spannable.setSpan(new android.text.style.StyleSpan(android.graphics.Typeface.BOLD), 0, spannable.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        Log.d(TAG, spannable.toString());
        return spannable;
    }

    @Override
    public void onClick(View v) {

        switch (v.getId()) {
            case R.id.yes_btn:
                ((ConfirmSubmissionListener) getTargetFragment())
                        .onConfirmation(true);
                getDialog().dismiss();
                break;
            case R.id.no_btn:
                ((ConfirmSubmissionListener) getTargetFragment())
                        .onConfirmation(false);
                getDialog().dismiss();
                break;
            case R.id.close_button:
                ((ConfirmSubmissionListener) getTargetFragment())
                        .onConfirmation(false);
                getDialog().dismiss();
                break;

        }
    }

    @Override
    public void onCancel(DialogInterface dialog) {
        super.onCancel(dialog);
        ((ConfirmSubmissionListener) getTargetFragment())
                .onConfirmation(false);
    }

}
