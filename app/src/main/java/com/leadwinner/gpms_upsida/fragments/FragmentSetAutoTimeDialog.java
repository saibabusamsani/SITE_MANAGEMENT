package com.leadwinner.gpms_upsida.fragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import com.leadwinner.gpms_upsida.R;


public class FragmentSetAutoTimeDialog extends DialogFragment {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, android.R.style.Theme_Dialog);
    }

    public static FragmentSetAutoTimeDialog newInstance(String message) {
        FragmentSetAutoTimeDialog frag = new FragmentSetAutoTimeDialog();
        Bundle args = new Bundle();
        args.putString("message", message);
        frag.setArguments(args);
        return frag;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        String message = getArguments().getString("message");
        return new AlertDialog.Builder(getActivity())
                .setTitle(message)
                .setMessage(getString(R.string.auto_time))
                .setPositiveButton(R.string.ok,
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog,
                                                int whichButton) {
                                startActivityForResult(new Intent(
                                        android.provider.Settings.ACTION_DATE_SETTINGS), 0);
                                dialog.dismiss();
                            }
                        }).create();
    }

}
