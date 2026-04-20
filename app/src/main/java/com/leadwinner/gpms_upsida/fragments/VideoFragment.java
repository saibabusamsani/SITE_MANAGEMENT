package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.MediaController;
import android.widget.VideoView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.Utils;

/**
 * Created by Srinivasv on 12/29/2017.
 */
public class VideoFragment extends Fragment {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.video_view, container, false);
        VideoView videoView = (VideoView) rootView.findViewById(R.id.videoView);
        Context context = getActivity();
       /* // Create a progressbar
        pDialog = new ProgressDialog(context);
        // Set progressbar title
        pDialog.setTitle("Visual Audit Video");
        // Set progressbar message
        pDialog.setMessage("Buffering...");
        pDialog.setIndeterminate(false);
        pDialog.setCancelable(true);
        // Show progressbar
        pDialog.show();*/


        try {
            // Start the MediaController
            MediaController mediacontroller = new MediaController(context);
            mediacontroller.setAnchorView(videoView);
            // Get the URL from String VideoURL
            Uri video = Uri.parse(getArguments().getString("url"));
            videoView.setMediaController(mediacontroller);
            videoView.setVideoURI(video);
            videoView.requestFocus();
            videoView.start();


        } catch (Exception e) {
            Log.e("Error", e.getMessage());
            Log.e(Utils.EXCEPTION,e.toString());
        }

               /* videoView.requestFocus();
                videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    // Close the progress bar and play the video
                    public void onPrepared(MediaPlayer mp) {
                        pDialog.dismiss();
                        mp.start();
                    }
                });

                videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {

                    public void onCompletion(MediaPlayer mp) {
                        if (pDialog.isShowing()) {
                            pDialog.dismiss();
                        }
                    }
                });*/

        return rootView;
    }

}
