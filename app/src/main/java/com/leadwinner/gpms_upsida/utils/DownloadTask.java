package com.leadwinner.gpms_upsida.utils;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.PowerManager;
import androidx.annotation.RequiresApi;
import android.util.Log;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.network.HttpHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class DownloadTask extends AsyncTask<String, Integer, String> {

    private Context context;
    private PowerManager.WakeLock mWakeLock;
    ProgressDialog mProgressDialog;
   private String docUrl;
    private  String fileName;
    String baseDir ;

    public DownloadTask(Context context,String url,String fileName) {
        this.context = context;
        this.docUrl=url;
        this.fileName=fileName;
        mProgressDialog = new ProgressDialog(context);
        mProgressDialog.setMessage("Downloading!");
        mProgressDialog.setIndeterminate(true);
        mProgressDialog.setProgressStyle(ProgressDialog.STYLE_HORIZONTAL);
        mProgressDialog.setCancelable(true);
        baseDir = Environment.getExternalStorageDirectory().getAbsolutePath()+ "/GPMS_Docs/Preliminary";
    }

    @Override
    protected String doInBackground(String... sUrl) {
        InputStream input = null;
        OutputStream output = null;
        HttpURLConnection connection = null;
        try {


            String encodedURL=URLEncoder.encode(docUrl,"UTF-8").replace("+", "%20");
            String url1=HttpHelper.DOCUMENT_URL2+encodedURL;
            Log.e("DOCUMENT_URL2",url1);

            URL url = new URL(url1);
            connection = (HttpURLConnection) url.openConnection();
            connection.connect();

            // expect HTTP 200 OK, so we don't mistakenly save error report
            // instead of the file


            if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) {
                return "Server returned HTTP " + connection.getResponseCode() + " " + connection.getResponseMessage();
            }

            // this will be useful to display download percentage
            // might be -1: server did not report the length
            int fileLength = connection.getContentLength();

            // download the file
            input = connection.getInputStream();

            File myDir = new File(baseDir );
            if (!myDir.exists()) {
                myDir.mkdirs();
            }
         /*   File file=new File(baseDir,"Dummy");
            DownloadManager.Request request=new DownloadManager.Request(Uri.parse(url1))
                    .setTitle("Dummy File")// Title of the Download Notification
                    .setDescription("Downloading")// Description of the Download Notification
                    .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE)// Visibility of the download Notification
                    .setDestinationUri(Uri.fromFile(file))// Uri of the destination file
                 //   .setRequiresCharging(false)// Set if charging is required to begin the download
                    .setAllowedOverMetered(true)// Set if download is allowed on Mobile network
                    .setAllowedOverRoaming(true);// Set if download is allowed on roaming network

        */    output = new FileOutputStream(baseDir  +File.separator + fileName);

            byte data[] = new byte[fileLength];
            long total = 0;
            int count;

            while ((count = input.read(data)) != -1) {
                // allow canceling with back button
                if (isCancelled()) {
                    input.close();
                    return null;
                }

                total += count;
                // publishing the progress....
                if (fileLength > 0) // only if total length is known
                    publishProgress((int) (total * 100 / fileLength));
                output.write(data, 0, count);


            }



        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
            return e.toString();
        } finally {
            try {
                if (output != null)
                    output.close();
                if (input != null)
                    input.close();
            } catch (IOException ignored) {
                ignored.printStackTrace();
            }

            if (connection != null)
                connection.disconnect();
        }
        return null;
    }
     @Override
     protected void onPreExecute() {
         super.onPreExecute();
         // take CPU lock to prevent CPU from going off if the user
         // presses the power button during download
         PowerManager pm = (PowerManager) context.getSystemService(Context.POWER_SERVICE);
         mWakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK,
                 getClass().getName());
         mWakeLock.acquire();
         mProgressDialog.show();
     }

     @Override
     protected void onProgressUpdate(Integer... progress) {
         super.onProgressUpdate(progress);
         // if we get here, length is known, now set indeterminate to false
         mProgressDialog.setIndeterminate(false);
         mProgressDialog.setMax(100);
         mProgressDialog.setProgress(progress[0]);
     }

     @Override
     protected void onPostExecute(String result) {
         mWakeLock.release();
         mProgressDialog.dismiss();
         if (result != null)
             Toast.makeText(context,"Downloading Failed!", Toast.LENGTH_LONG).show();
         else
         {
             File file = new File(baseDir,
                     fileName);
             Utils.openFile(file,context);
             Toast.makeText(context,"File downloaded", Toast.LENGTH_SHORT).show();
         }

     }
}