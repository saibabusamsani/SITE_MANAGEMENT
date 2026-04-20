package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.InspectionAdapter;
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
public class StatusInfoFragment extends ListFragment implements View.OnClickListener {

    private LinearLayout progressThumb_ll;
    private LinearLayout itemsThumb_ll;
    private LinearLayout defectsThumb_ll;
    private TextView milestoneName_tv, date_tv, percentage_tv, item_tv, defects_tv, action_tv, enggDesignation_tv;
    private EditText enggName_et, contractorName_et;
    private ImageView enggSignature_iv, contractorSignature_iv;
    private List<ImageView> progressThumbList, itemsThumbList, defectsThumbList;
    private MilestoneStatusHistoryEntity statusEntity;
    private String milestoneName;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.inspection_list, container, false);
        LinearLayout headerView_ll = (LinearLayout) inflater.inflate(R.layout.status_info_header, null);
        LinearLayout footerView_ll = (LinearLayout) inflater.inflate(R.layout.status_info_footer, null);
        milestoneName_tv = (TextView) headerView_ll.findViewById(R.id.milestone_name_tv);
        date_tv = (TextView) headerView_ll.findViewById(R.id.date_tv);
        item_tv = (TextView) headerView_ll.findViewById(R.id.items_tv);
        defects_tv = (TextView) headerView_ll.findViewById(R.id.defects_tv);
        action_tv = (TextView) headerView_ll.findViewById(R.id.action_tv);
        percentage_tv = (TextView) headerView_ll.findViewById(R.id.percentage_tv);
       /* progress_iv = (ImageView) headerView_ll.findViewById(R.id.progress_iv);
        items_iv = (ImageView) headerView_ll.findViewById(R.id.items_iv);
        defects_iv = (ImageView) headerView_ll.findViewById(R.id.defects_iv);*/
        enggSignature_iv = (ImageView) footerView_ll.findViewById(R.id.engg_signature_iv);
        contractorSignature_iv = (ImageView) footerView_ll.findViewById(R.id.contractor_signature_iv);
        enggDesignation_tv = (TextView) footerView_ll.findViewById(R.id.engg_designation_tv);
        enggName_et = (EditText) footerView_ll.findViewById(R.id.engg_name_et);
        contractorName_et = (EditText) footerView_ll.findViewById(R.id.contractor_name_et);

        progressThumb_ll = (LinearLayout) headerView_ll.findViewById(R.id.progress_thumb_ll);
        itemsThumb_ll = (LinearLayout) headerView_ll.findViewById(R.id.items_thumb_ll);
        defectsThumb_ll = (LinearLayout) headerView_ll.findViewById(R.id.defects_thumb_ll);

        progressThumbList = new ArrayList<>();
        progressThumbList.add((ImageView) headerView_ll.findViewById(R.id.progress_thumb1_iv));
        progressThumbList.add((ImageView) headerView_ll.findViewById(R.id.progress_thumb2_iv));
        progressThumbList.add((ImageView) headerView_ll.findViewById(R.id.progress_thumb3_iv));

        itemsThumbList = new ArrayList<>();
        itemsThumbList.add((ImageView) headerView_ll.findViewById(R.id.items_thumb1_iv));
        itemsThumbList.add((ImageView) headerView_ll.findViewById(R.id.items_thumb2_iv));
        itemsThumbList.add((ImageView) headerView_ll.findViewById(R.id.items_thumb3_iv));

        defectsThumbList = new ArrayList<>();
        defectsThumbList.add((ImageView) headerView_ll.findViewById(R.id.defects_thumb1_iv));
        defectsThumbList.add((ImageView) headerView_ll.findViewById(R.id.defects_thumb2_iv));
        defectsThumbList.add((ImageView) headerView_ll.findViewById(R.id.defects_thumb3_iv));

        statusEntity = (MilestoneStatusHistoryEntity) getArguments().getSerializable("status");
        milestoneName = getArguments().getString("milestone_name", "");

        Context context = getActivity();
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.milestone));
        ListView listView = (ListView) rootView.findViewById(android.R.id.list);
        listView.addHeaderView(headerView_ll);
        listView.addFooterView(footerView_ll);

        populateData();

        /*progress_iv.setOnClickListener(this);
        items_iv.setOnClickListener(this);
        defects_iv.setOnClickListener(this);*/

        return rootView;
    }

    private void populateData() {
        milestoneName_tv.setText(milestoneName);
        date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(statusEntity.getInspectionTime())));
        item_tv.setText(statusEntity.getItemsDescription());
        defects_tv.setText(statusEntity.getDefectsDescription());
        action_tv.setText(statusEntity.getActionToBeTaken());
        percentage_tv.setText(statusEntity.getWorkProgressPercentage() + "%");
        enggDesignation_tv.setText(statusEntity.getEngineerDesignation());
        enggName_et.setText(statusEntity.getEngineerName());
        contractorName_et.setText(statusEntity.getContractorName());

        ArrayList<String> progressImageList = (ArrayList<String>) statusEntity.getProgressImages();
        if (progressImageList != null && !progressImageList.isEmpty()) {
            progressThumb_ll.setVisibility(View.VISIBLE);
            showThumbnail(progressImageList, progressThumbList);
        }

        ArrayList<String> itemsImageList = (ArrayList<String>) statusEntity.getItemsImageFileNames();
        if (itemsImageList != null && !itemsImageList.isEmpty()) {
            itemsThumb_ll.setVisibility(View.VISIBLE);
            showThumbnail(itemsImageList, itemsThumbList);
        }

        ArrayList<String> defectsImageList = (ArrayList<String>) statusEntity.getDefectsImageFileNames();
        if (defectsImageList != null && !defectsImageList.isEmpty()) {
            defectsThumb_ll.setVisibility(View.VISIBLE);
            showThumbnail(defectsImageList, defectsThumbList);
        }

        Picasso.get().load(HttpHelper.IMAGE_URL + statusEntity.getEngineerSignature())
                .placeholder(R.drawable.ic_loading)
                .into(enggSignature_iv);
        Picasso.get().load(HttpHelper.IMAGE_URL + statusEntity.getContractorSignature())
                .placeholder(R.drawable.ic_loading)
                .into(contractorSignature_iv);

        Log.w("StatusInfoFrag", statusEntity.getMileStonesInspectionsCheckListEntities().toString());
        InspectionAdapter adapter = new InspectionAdapter(getActivity(),
                statusEntity.getMileStonesInspectionsCheckListEntities(), 1);
        setListAdapter(adapter);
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

            case R.id.items_thumb1_iv:
                position = 0;
                imageList = (ArrayList<String>) statusEntity.getItemsImageFileNames();
                break;

            case R.id.items_thumb2_iv:
                position = 1;
                imageList = (ArrayList<String>) statusEntity.getItemsImageFileNames();
                break;

            case R.id.items_thumb3_iv:
                position = 2;
                imageList = (ArrayList<String>) statusEntity.getItemsImageFileNames();
                break;

            case R.id.defects_thumb1_iv:
                position = 0;
                imageList = (ArrayList<String>) statusEntity.getDefectsImageFileNames();
                break;

            case R.id.defects_thumb2_iv:
                position = 1;
                imageList = (ArrayList<String>) statusEntity.getDefectsImageFileNames();
                break;

            case R.id.defects_thumb3_iv:
                position = 2;
                imageList = (ArrayList<String>) statusEntity.getDefectsImageFileNames();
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
