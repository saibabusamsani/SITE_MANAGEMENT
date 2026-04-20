package com.leadwinner.gpms_upsida.fragments;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;

import com.leadwinner.gpms_upsida.R;

/**
 * Created by Lopamudra on 19/01/2018.
 */

public class ChangeIpDialog extends Dialog {

    public ChangeIpDialog(@NonNull Context context) {
        super(context);

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_change_ip);
        //btn_set = (Button)findViewById(R.id.btn_set);
       // et_enter_ip = (EditText)findViewById(R.id.et_enter_ip);
       /* if(SPHelper.getSP(context,"ip") != null){
            BASE_URL = SPHelper.getSP(context,"ip");
            et_enter_ip.setText(BASE_URL);
        }else {
            et_enter_ip.setText("http://192.168.0.99:8081/gpms_std/mobile/");
        }

        btn_set.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ip = et_enter_ip.getText().toString().trim();
                BASE_URL =ip;
                SPHelper.setSP(context,"ip",BASE_URL);
                dismiss();
            }
        });*/

    }
}
