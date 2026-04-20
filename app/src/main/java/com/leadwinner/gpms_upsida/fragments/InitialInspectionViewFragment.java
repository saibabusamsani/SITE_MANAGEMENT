package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneStatusHistoryEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * A placeholder fragment containing a simple view.
 */
public class InitialInspectionViewFragment extends Fragment implements View.OnClickListener {

    private LinearLayout progressThumb_ll;
    private TextView milestoneName_tv, date_tv, workStatus_tv, comments_tv, enggDesignation_tv;
    private EditText enggName_et, contractorName_et;
    private ImageView enggSignature_iv, contractorSignature_iv;
    private List<ImageView> progressThumbList;
    private MilestoneStatusHistoryEntity statusEntity;
    private String milestoneName;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_initial_inspection_view, container, false);
        milestoneName_tv = (TextView) rootView.findViewById(R.id.milestone_name_tv);
        date_tv = (TextView) rootView.findViewById(R.id.date_tv);
        workStatus_tv = (TextView) rootView.findViewById(R.id.work_status_tv);
        comments_tv = (TextView) rootView.findViewById(R.id.comments_tv);

        enggSignature_iv = (ImageView) rootView.findViewById(R.id.engg_signature_iv);
        contractorSignature_iv = (ImageView) rootView.findViewById(R.id.contractor_signature_iv);
        enggDesignation_tv = (TextView) rootView.findViewById(R.id.engg_designation_tv);
        enggName_et = (EditText) rootView.findViewById(R.id.engg_name_et);
        contractorName_et = (EditText) rootView.findViewById(R.id.contractor_name_et);

        Context context = getActivity();
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.milestone));
        progressThumb_ll = (LinearLayout) rootView.findViewById(R.id.progress_thumb_ll);

        progressThumbList = new ArrayList<>();
        progressThumbList.add((ImageView) rootView.findViewById(R.id.progress_thumb1_iv));
        progressThumbList.add((ImageView) rootView.findViewById(R.id.progress_thumb2_iv));
        progressThumbList.add((ImageView) rootView.findViewById(R.id.progress_thumb3_iv));

        statusEntity = (MilestoneStatusHistoryEntity) getArguments().getSerializable("status");
        milestoneName = getArguments().getString("milestone_name", "");

        populateData();

        return rootView;
    }

    private void populateData() {
        milestoneName_tv.setText(milestoneName);
        date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(statusEntity.getInspectionTime())));
       /* if (statusEntity.getStatusId() != null && statusEntity.getStatusId().equals("" + DBUtils.WORK_STATUS_STARTED)) {
            workStatus_tv.setText(getString(R.string.started));
        } else {
            workStatus_tv.setText(getString(R.string.not_started));
        }*/
        workStatus_tv.setText(statusEntity.getStatus());
        if (statusEntity.getItemsDescription() != null) {
            comments_tv.setText(statusEntity.getItemsDescription());
        }else {
            comments_tv.setText(" - ");
        }
        enggDesignation_tv.setText(statusEntity.getEngineerDesignation());
        enggName_et.setText(statusEntity.getEngineerName());
        contractorName_et.setText(statusEntity.getContractorName());

        ArrayList<String> progressImageList = (ArrayList<String>) statusEntity.getProgressImages();
        if (progressImageList != null && !progressImageList.isEmpty()) {
            progressThumb_ll.setVisibility(View.VISIBLE);
            showThumbnail(progressImageList, progressThumbList);
        }

        Picasso.get().load(HttpHelper.IMAGE_URL + statusEntity.getEngineerSignature())
                .placeholder(R.drawable.ic_loading)
                .into(enggSignature_iv);
        Picasso.get().load(HttpHelper.IMAGE_URL + statusEntity.getContractorSignature())
                .placeholder(R.drawable.ic_loading)
                .into(contractorSignature_iv);
    }

    private void showThumbnail(List<String> imageFileNameList, List<ImageView> thumbList) {
        Log.w("StatusFrag", "size : " + imageFileNameList);
        for (int i = 0; i < imageFileNameList.size() && i < thumbList.size(); i++) {
            Picasso.get().load(HttpHelper.IMAGE_URL + imageFileNameList.get(i))
                    .placeholder(R.drawable.ic_loading)
                    .into(thumbList.get(i));
            thumbList.get(i).setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {
        ArrayList<String> imageList = null;
        int position = 0;
        switch (v.getId()) {
            case R.id.progress_thumb1_iv:
                position = 0;
                imageList = (ArrayList<String>) statusEntity.getProgressImages();
                break;

            case R.id.progress_thumb2_iv:
                position = 1;
                imageList = (ArrayList<String>) statusEntity.getProgressImages();
                break;

            case R.id.progress_thumb3_iv:
                position = 2;
                imageList = (ArrayList<String>) statusEntity.getProgressImages();
                break;
        }
        Bundle bundle = new Bundle();
        if (imageList != null) {
            bundle.putStringArrayList("image_list", imageList);
            bundle.putInt("position", position);
            Fragment fragment = new FullViewFragment();
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        } else {
            Toast.makeText(getActivity(), getString(R.string.no_image), Toast.LENGTH_SHORT).show();
        }
    }
}
