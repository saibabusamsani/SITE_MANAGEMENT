package com.leadwinner.gpms_upsida.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.util.Log;
import android.widget.ImageView;

import com.leadwinner.gpms_upsida.R;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DbBitmapUtility {

    private static final String TAG ="ImagesTAG" ;

    // convert from bitmap to byte array
    public static byte[] getBytes(Bitmap bitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, stream);
        return stream.toByteArray();
    }

    // convert from byte array to bitmap
    public static Bitmap getImage(byte[] image) {
        return BitmapFactory.decodeByteArray(image, 0, image.length);
    }

    public static String storeImage(Bitmap image,String filename,Context context) {
        File pictureFile = getOutputMediaFile(context,filename);
        if (pictureFile == null) {
            Log.d(TAG,
                    "Error creating media file, check storage permissions: ");// e.getMessage());
            return null;
        }
        try {
            FileOutputStream fos = new FileOutputStream(pictureFile);
            image.compress(Bitmap.CompressFormat.PNG, 90, fos);
            fos.close();
        } catch (FileNotFoundException e) {
            Log.d(TAG, "File not found: " + e.getMessage());
        } catch (IOException e) {
            Log.d(TAG, "Error accessing file: " + e.getMessage());
        }
       return pictureFile.getName();
    }
    /** Create a File for saving an image or video */
    public static File getOutputMediaFile(Context context,String filename){
        // To be safe, you should check that the SDCard is mounted
        // using Environment.getExternalStorageState() before doing this.
        File mediaStorageDir = new File(Environment.getExternalStorageDirectory()
                + "/Android/data/"
                + context.getApplicationContext().getPackageName()
                + "/files");

        // This location works best if you want the created images to be shared
        // between applications and persist after your app has been uninstalled.

        // Create the storage directory if it does not exist
        if (! mediaStorageDir.exists()){
            if (! mediaStorageDir.mkdirs()){
                return null;
            }
        }
        // Create a media file name
        File mediaFile;

        mediaFile = new File(mediaStorageDir.getPath() + File.separator + filename);
        return mediaFile;
    }
    public static File getImageUrls(Context context,String fileName)
    {
        File mediaStorageDir = new File(Environment.getExternalStorageDirectory()
                + "/Android/data/"
                + context.getApplicationContext().getPackageName()
                + "/files");
        File file = null;
        try
        {
            file=new File(mediaStorageDir,fileName);
        }catch (Exception e)
        {
            e.printStackTrace();
        }
//        try {
//            File f=new File(mediaStorageDir,fileName);
//            Bitmap b = BitmapFactory.decodeStream(new FileInputStream(f));
//            return b;
//        }
//        catch (Exception e)
//        {
//            Log.e(Utils.EXCEPTION,e.toString());
//        }

        return  file;
    }
    public static Bitmap loadImageFromStorage(Context context,String fileName)
    {
        File mediaStorageDir = new File(Environment.getExternalStorageDirectory()
                + "/Android/data/"
                + context.getApplicationContext().getPackageName()
                + "/files");
        try {
            File f=new File(mediaStorageDir,fileName);
            Bitmap b = BitmapFactory.decodeStream(new FileInputStream(f));
           return b;
        }
        catch (Exception e)
        {
            Log.e(Utils.EXCEPTION,e.toString());
        }

       return  null;
    }
    public static  void deleteRecursive(Context context) {
      try {
          File fileOrDirectory = new File(Environment.getExternalStorageDirectory()
                  + "/Android/data/"
                  + context.getApplicationContext().getPackageName()
                  + "/files");
          fileOrDirectory.delete();

      }catch (Exception e){
          Log.e(Utils.EXCEPTION,e.toString());
      }

    }
}