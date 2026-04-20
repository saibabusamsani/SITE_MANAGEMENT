package com.leadwinner.gpms_upsida.models;

import android.net.Uri;
import android.os.Environment;
import android.util.Log;

import androidx.core.content.FileProvider;

import com.leadwinner.gpms_upsida.GPMSApplication;

import java.io.File;
import java.net.URI;
import java.util.Date;

import static android.os.Build.VERSION.SDK;
import static android.os.Build.VERSION.SDK_INT;


public class OutPutMediaFilesUtils {
    /**
     * The constant FILE_TYPE_IMAGE.
     */
    public static final int FILE_TYPE_IMAGE = 1;
    /**
     * The constant FILE_TYPE_VIDEO.
     */
    public static final int FILE_TYPE_VIDEO = 2;
    /**
     * Gets output media file.
     *
     * @param imageName the image name
     * @return the output media file
     */
    public static Uri getOutputMediaFile(String imageName) {

        File mediaStorageDir = new File(
                Environment
                        .getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
                ".nomedia");

        if (!mediaStorageDir.exists()) {
            if (!mediaStorageDir.mkdirs()) {
                Log.d("Camera Guide", "Required media storage does not exist");
                return null;
            }
        }

        /*// Create a media file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss",
                Locale.getDefault()).format(new Date());*/

        File mediaFile;
        mediaFile = new File(mediaStorageDir.getPath() + File.separator
                + imageName + "_" + new Date().getTime() + ".jpg");
        return Uri.fromFile(mediaFile);
    }
    /**
     * Gets output media file.
     *
     * @param name     the name
     * @param dateTime the date time
     * @param fileType the file type
     * @return the output media file
     */
    public static Uri getOutputMediaFile(String name, long dateTime, int fileType) {

        File mediaStorageDir = new File(
                GPMSApplication.getAct().getExternalFilesDir(Environment.DIRECTORY_PICTURES),
                ".nomedia");
        Log.d("mediaStorageDir", "mediaStorageDir - "+mediaStorageDir);

        if (!mediaStorageDir.exists()) {
            if (!mediaStorageDir.mkdirs()) {
                // Log.d("Camera Guide", "Required media storage does not exist");
                return null;
            }
        }

        File mediaFile = null;
        switch (fileType) {
            case FILE_TYPE_IMAGE:
                mediaFile = new File(mediaStorageDir.getPath() + File.separator
                        + name + "_" + dateTime + ".jpg");
                break;

            case FILE_TYPE_VIDEO:
                mediaFile = new File(mediaStorageDir.getPath() + File.separator
                        + name + "_" + dateTime + ".3gp");
                break;
        }
        Uri photoFile;
        if(SDK_INT>=30)
        {
            photoFile=FileProvider.getUriForFile(GPMSApplication.getAct(),GPMSApplication.getAct().getApplicationContext().getPackageName()+".provider.GenericFileProvider",mediaFile);
        }
        else
        {
            photoFile= Uri.fromFile(mediaFile);
        }
        return photoFile;
    }
}
