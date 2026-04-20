package com.leadwinner.gpms_upsida.fragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

public class FragmentAlertDialogForSync extends DialogFragment {

    private Dialog alertDialog = null;
    public static Fragment fragmentMain;

    public interface ConfirmSubmissionListener {
        void onConfirmation(boolean status);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE,  R.style.Dialog_No_Border);
        new DBUtils(getActivity()).syncMasterData(0);

    }

    public static FragmentAlertDialogForSync newInstance(String message,Fragment fragment){
        FragmentAlertDialogForSync frag = new FragmentAlertDialogForSync();
        fragmentMain=fragment;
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
               .create();
        return alertDialog;
    }

    @Override
    public void onCancel(DialogInterface dialog) {
        super.onCancel(dialog);

    }


    @Override
    public void onPause() {
        super.onPause();
        getActivity().unregisterReceiver(updateListReceiver);
    }

    @Override
    public void onResume() {
        super.onResume();
        getActivity().registerReceiver(updateListReceiver, new IntentFilter("OUTBOX_REFRESH"));
    }

    private final BroadcastReceiver updateListReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                if (intent.getExtras()!=null&&intent.getExtras().containsKey("syncCompleted")) {

                  String syncCompleted = intent.getExtras().getString("syncCompleted");
            Log.i("syncCompleted","123123"+syncCompleted);

            assert syncCompleted != null;
            if (syncCompleted.equals("true")) {
                Log.i("syncCompleted","124124");


                    FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    transaction.addToBackStack(fragmentMain.getClass().getName());
                    transaction.replace(R.id.container, fragmentMain);
                    transaction.commit();
                    dismiss();
                    alertDialog.dismiss();

            } else {
                Log.i("syncCompleted","125125");

            }


        }
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        }
    };
}
