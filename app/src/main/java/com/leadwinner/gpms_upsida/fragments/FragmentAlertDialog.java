package com.leadwinner.gpms_upsida.fragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.leadwinner.gpms_upsida.R;

public class FragmentAlertDialog extends DialogFragment {

    private Dialog alertDialog = null;

    public interface ConfirmSubmissionListener {
        void onConfirmation(boolean status);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE,  R.style.Dialog_No_Border);
    }

    public static FragmentAlertDialog newInstance(String message,
                                                  ConfirmSubmissionListener listener) {
        FragmentAlertDialog frag = new FragmentAlertDialog();
        frag.setTargetFragment((Fragment) listener, 1);
        Bundle args = new Bundle();
        args.putString("message", message);
        frag.setArguments(args);
        return frag;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        String message = getArguments().getString("message");
        alertDialog = new AlertDialog.Builder(getActivity())
                .setMessage(message)
                .setPositiveButton(R.string.yes,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog,
                                                int whichButton) {
                                if (alertDialog != null) {
                                    ((AlertDialog) alertDialog).getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(false);
                                }
                                ((ConfirmSubmissionListener) getTargetFragment())
                                        .onConfirmation(true);
                                dialog.dismiss();
                            }
                        })
                .setNegativeButton(R.string.no,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog,
                                                int whichButton) {
                                if (alertDialog != null) {
                                    ((AlertDialog) alertDialog).getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(false);
                                }
                                ((ConfirmSubmissionListener) getTargetFragment())
                                        .onConfirmation(false);
                                dialog.dismiss();
                            }
                        }).create();
        return alertDialog;
    }

    @Override
    public void onCancel(DialogInterface dialog) {
        super.onCancel(dialog);
        ((ConfirmSubmissionListener) getTargetFragment())
                .onConfirmation(false);
    }

}
