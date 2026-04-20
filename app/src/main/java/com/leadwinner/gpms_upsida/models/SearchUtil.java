package com.leadwinner.gpms_upsida.models;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

public class SearchUtil {

    public static void searchingList(EditText seaEditText, ImageView imageClear) {
        if (seaEditText.getText().toString() != null) {
            imageClear.setVisibility(View.VISIBLE);
        }
        seaEditText.setOnKeyListener((view, i, keyEvent) -> {
            if (i == KeyEvent.KEYCODE_DEL) {
                imageClear.setVisibility(View.GONE);
            }
            return false;
        });
    }
    public static void clearImageButton(EditText seaEditText,ImageView imageClear) {
        imageClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                seaEditText.getText().clear();
                imageClear.setVisibility(View.GONE);
            }
        });


    }
}
