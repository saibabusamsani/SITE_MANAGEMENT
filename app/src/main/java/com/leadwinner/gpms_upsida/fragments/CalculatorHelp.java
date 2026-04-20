package com.leadwinner.gpms_upsida.fragments;


import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.webkit.WebView;

import com.leadwinner.gpms_upsida.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class CalculatorHelp extends Activity {
    private WebView description_wv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_calculator_help);
        description_wv=(WebView)findViewById(R.id.description_wv);
        description_wv.loadUrl("file:///android_asset/html/cal_help.html");
    }

}
