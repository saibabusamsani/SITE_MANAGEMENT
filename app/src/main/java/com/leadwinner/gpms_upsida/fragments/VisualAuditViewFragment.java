package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.SocialAuditEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 12/28/2017.
 */
public class VisualAuditViewFragment extends Fragment {

    private EditText name_et;
    private EditText contactNo_et;
    private EditText email_et;
    private EditText comments_et;
    private EditText enggName_et;
    private TextView enggDesignation_tv;
    private ImageView videoThumb_iv;
    private ImageView videoPlay_iv;
    private ImageView thumbDel_iv;
    private ImageView enggSignature_iv;
    private ImageView residentSignature_iv;
    private FrameLayout video_frame;
    private Context context;
    private String visualAuditId;
    private SocialAuditEntity socialAuditEntity;
    private LinearLayout images_ll;
    private List<String> imageNamesList;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.social_audit, container, false);
        context = getActivity();
        name_et = rootView.findViewById(R.id.name_et);
        name_et.setEnabled(false);
        contactNo_et = rootView.findViewById(R.id.contact_no_et);
        contactNo_et.setEnabled(false);
        email_et = rootView.findViewById(R.id.email_et);
        email_et.setEnabled(false);
        comments_et = rootView.findViewById(R.id.comments_et);
        comments_et.setEnabled(false);
        enggName_et = rootView.findViewById(R.id.engg_name_et);

        enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
        ImageView picture_iv = rootView.findViewById(R.id.picture_iv);
        picture_iv.setVisibility(View.GONE);

        enggSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
        residentSignature_iv = rootView.findViewById(R.id.resident_signature_iv);
        Button submit_btn = rootView.findViewById(R.id.submit_btn);
        submit_btn.setVisibility(View.GONE);
        images_ll = rootView.findViewById(R.id.images_ll);
        video_frame = rootView.findViewById(R.id.video_frame);
        videoThumb_iv = rootView.findViewById(R.id.video_thumb_iv);
        videoPlay_iv = rootView.findViewById(R.id.video_play_iv);
        thumbDel_iv = rootView.findViewById(R.id.thumb_del_iv);
        TextView take_picture_tv = rootView.findViewById(R.id.take_picture_tv);
        take_picture_tv.setText(getString(R.string.images));
        visualAuditId = requireArguments().getString("visual_audit");
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            visualAuditView();
        } else {
            Toast.makeText(context,
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
        return rootView;
    }

    private void visualAuditView() {
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, visualAuditId);
        apiService.getVisualAuditView(mobileRequestEntity).enqueue(new Callback<SocialAuditEntity>() {
            @Override
            public void onResponse(@NonNull Call<SocialAuditEntity> call, @NonNull Response<SocialAuditEntity> response) {
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    socialAuditEntity = response.body();
                    if (socialAuditEntity != null) {
                        setDateToView();
                    } else {
                        Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                }
            }

            @Override
            public void onFailure(@NonNull Call<SocialAuditEntity> call, @NonNull Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    @SuppressLint("SetTextI18n")
    private void setDateToView() {
        name_et.setText("" + socialAuditEntity.getResidentName());
        contactNo_et.setText("" + socialAuditEntity.getResidentMobileNumber());
        if (socialAuditEntity.getResidentEmail() != null) {
            email_et.setText("" + socialAuditEntity.getResidentEmail());
        } else {
            email_et.setText("    -   ");
        }
        if (socialAuditEntity.getFeedback() != null) {
            comments_et.setText("" + socialAuditEntity.getFeedback());
        } else {
            comments_et.setText(" - ");
        }
        enggDesignation_tv.setText("" + socialAuditEntity.getEngineerDesignation());
        enggName_et.setText("" + socialAuditEntity.getEngineerName());
        Picasso.get().load(HttpHelper.DOCUMENT_URL + socialAuditEntity.getEngineerSignature())
                .placeholder(R.drawable.ic_loading).into(enggSignature_iv);
        Picasso.get().load(HttpHelper.DOCUMENT_URL + socialAuditEntity.getResidentSignature())
                .placeholder(R.drawable.ic_loading).into(residentSignature_iv);
        imageNamesList = new ArrayList<>();
        for (int i = 0; i < socialAuditEntity.getImagesFileNames().size(); i++) {
            imageNamesList.add(socialAuditEntity.getImagesFileNames().get(i));
            ImageView imageView = new ImageView(context);
            imageView.setTag(i);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(100, 100));
            Picasso.get().load(HttpHelper.IMAGE_URL
                    + socialAuditEntity.getImagesFileNames().get(i))
                    .placeholder(R.drawable.ic_loading).into(imageView);
            images_ll.addView(imageView, i);
            imageView.setOnClickListener(v -> showFullImage((Integer) v.getTag(), imageNamesList));
        }

        if (socialAuditEntity.getVideoFileName() != null) {
            video_frame.setVisibility(View.VISIBLE);
            videoThumb_iv.setVisibility(View.VISIBLE);
            videoPlay_iv.setVisibility(View.VISIBLE);
            thumbDel_iv.setVisibility(View.GONE);
            Bitmap bmThumbnail = ThumbnailUtils.createVideoThumbnail(HttpHelper.IMAGE_URL + socialAuditEntity.getVideoFileName(),
                    MediaStore.Video.Thumbnails.MICRO_KIND);
            videoThumb_iv.setImageBitmap(bmThumbnail);
        }

        videoThumb_iv.setOnClickListener(v -> {
            Fragment fragment = new VideoFragment();
            Bundle bundle1 = new Bundle();
            bundle1.putString("url", HttpHelper.IMAGE_URL + socialAuditEntity.getVideoFileName());
            fragment.setArguments(bundle1);
            FragmentManager manager = requireActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack(fragment.getClass().getName());
            fragment.setArguments(bundle1);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        });
    }


    /**
     * Shows the image in full screen
     *
     * @param position Position of the current image in the list
     */
    private void showFullImage(int position, List<String> imageList) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageList);
        FragmentTransaction ft = requireActivity().getSupportFragmentManager()
                .beginTransaction();
        Fragment fragment = new FullViewFragment();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        ft.replace(R.id.container, fragment);
        ft.addToBackStack(null);
        ft.commit();
    }
}
