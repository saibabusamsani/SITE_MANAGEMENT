package com.leadwinner.gpms_upsida;

import android.app.Activity;
import android.content.Intent;
import android.gesture.GestureOverlayView;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Environment;
import androidx.fragment.app.FragmentActivity;

import android.os.Parcelable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;

import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;

import static com.leadwinner.gpms_upsida.GPMSApplication.secureScreen;

public class SignatureActivity extends FragmentActivity implements
        GestureOverlayView.OnGestureListener, View.OnClickListener {
    private Button doneBtn;
    private Button retryBtn;
    private GestureOverlayView gestureView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        secureScreen(SignatureActivity.this);
        super.onCreate(savedInstanceState);
        if (savedInstanceState!=null)savedInstanceState.clear();

        setContentView(R.layout.fragment_sign);
        gestureView = (GestureOverlayView) findViewById(R.id.signaturePad);
        retryBtn = (Button) findViewById(R.id.btn_retry);
        doneBtn = (Button) findViewById(R.id.btn_done);
        gestureView.addOnGestureListener(this);
        doneBtn.setEnabled(false);
        retryBtn.setEnabled(false);
        doneBtn.setOnClickListener(this);
        retryBtn.setOnClickListener(this);
        doneBtn.setBackgroundColor(getResources().getColor(R.color.grey_table_header));
        retryBtn.setBackgroundColor(getResources().getColor(R.color.grey_table_header));

        doneBtn.setTextColor(getResources().getColor(R.color.black));
        retryBtn.setTextColor(getResources().getColor(R.color.black));

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btn_retry:
                gestureView.cancelClearAnimation();
                gestureView.clear(true);
                doneBtn.setEnabled(false);
                retryBtn.setEnabled(false);

                doneBtn.setBackgroundColor(getResources().getColor(R.color.grey_table_header));
                retryBtn.setBackgroundColor(getResources().getColor(R.color.grey_table_header));

                doneBtn.setTextColor(getResources().getColor(R.color.black));
                retryBtn.setTextColor(getResources().getColor(R.color.black));

                break;
            case R.id.btn_done:
                String filePath = captureSignature();
                Intent intent = new Intent();
                intent.putExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE, filePath);
                setResult(Activity.RESULT_OK, intent);

                finish();
                break;
        }
    }

    private String captureSignature() {
        try {

            gestureView.setDrawingCacheEnabled(true);
            Bitmap bm = Bitmap.createBitmap(gestureView.getDrawingCache());
            /*
             * if(bm.toString() == null){ return null; }
			 */

            File mediaStorageDir = new File(GPMSApplication.getAct().getExternalFilesDir(Environment.DIRECTORY_PICTURES), ".nomedia");

            if (!mediaStorageDir.exists()) {
                if (!mediaStorageDir.mkdirs()) {
                    // Log.d("Camera Guide",
                    // "Required media storage does not exist");
                    return null;
                }
            }
            /*SimpleDateFormat dateFormat = new SimpleDateFormat(
                    "yyyyMMdd_HHmmss", Locale.ENGLISH);
			String date = dateFormat.format(new Date());*/
            String signaturefile = "signature_" + new Date().getTime() + ".png";
            File f = new File(mediaStorageDir + File.separator + signaturefile);
            f.createNewFile();
            FileOutputStream os = new FileOutputStream(f);
            // compress to specified format (PNG), quality - which is ignored
            // for PNG, and out stream
            bm.compress(Bitmap.CompressFormat.PNG, 100, os);
            os.close();

            return f.getPath();

        } catch (Exception e) {
            // Log.v("Gestures", e.getMessage());
            Log.e(Utils.EXCEPTION,e.toString());
            return null;
        }

    }

    @Override
    public void onGesture(GestureOverlayView overlay, MotionEvent event) {
        doneBtn.setEnabled(true);
        retryBtn.setEnabled(true);

        doneBtn.setBackgroundColor(getResources().getColor(R.color.blue_button));
        retryBtn.setBackgroundColor(getResources().getColor(R.color.blue_button));

        doneBtn.setTextColor(getResources().getColor(R.color.white));
        retryBtn.setTextColor(getResources().getColor(R.color.white));
    }

    @Override
    public void onGestureCancelled(GestureOverlayView overlay, MotionEvent event) {
        Log.d("signature :", "onGesstureCancelled");

    }

    @Override
    public void onGestureEnded(GestureOverlayView overlay, MotionEvent event) {

    }

    @Override
    public void onGestureStarted(GestureOverlayView overlay, MotionEvent event) {

    }
}
