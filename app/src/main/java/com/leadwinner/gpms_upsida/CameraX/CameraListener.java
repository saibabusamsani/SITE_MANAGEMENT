package com.leadwinner.gpms_upsida.CameraX;

import android.view.View;
import android.widget.ImageView;

public interface CameraListener {

    void takePicture(View view);

    void submitClick(View view);

    void changeCamera(View view);

    void closeBackTo(View view);

    void flashOff(View view, ImageView imageView);

    void close(View view);
}
