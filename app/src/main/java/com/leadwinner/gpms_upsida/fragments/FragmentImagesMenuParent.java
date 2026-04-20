package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTabHost;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.utils.SPHelper;

/**
 * Created by Srinivasv on 8/5/2016.
 */
public class FragmentImagesMenuParent extends Fragment {
    private FragmentTabHost mTabHost;
    private Bundle recordingBundle, inspectionBundle,dprBundle,etlBundle;
    private boolean migratedFromTransitional=false;

    //Mandatory Constructor
    public FragmentImagesMenuParent() {
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        mTabHost = new FragmentTabHost(getActivity());

        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);

        recordingBundle = new Bundle();
        inspectionBundle = new Bundle();
        dprBundle = new Bundle();
       etlBundle = new Bundle();
        migratedFromTransitional = getArguments().getBoolean("migratedFromTransitional");

        recordingBundle.putString("type","recording");
        recordingBundle.putString("work_name",getArguments().getString("work_name"));
        recordingBundle.putString("win_code",getArguments().getString("win_code"));
        mTabHost.addTab(mTabHost.newTabSpec("MBook Recording").setIndicator("MBook Recording"),
                FragmentWorkImageGallery.class, recordingBundle);

        inspectionBundle.putString("type","inspection");
        inspectionBundle.putString("win_code",getArguments().getString("win_code"));
        inspectionBundle.putString("work_name",getArguments().getString("work_name"));
        mTabHost.addTab(mTabHost.newTabSpec("Milestone Inspection").setIndicator("Milestone Inspection"),
                FragmentWorkImageGallery.class, inspectionBundle);

        dprBundle.putString("type","dpr");
        dprBundle.putString("win_code",getArguments().getString("win_code"));
        dprBundle.putString("work_name",getArguments().getString("work_name"));
        mTabHost.addTab(mTabHost.newTabSpec("" + SPHelper.getSP(getContext(),"dprAbbrevation")+" Images").setIndicator("" + SPHelper.getSP(getContext(),"dprAbbrevation")+" Images"),
                FragmentWorkImageGallery.class, dprBundle);

      if (migratedFromTransitional)
      {
          etlBundle.putString("type", "etl");
          etlBundle.putString("win_code", getArguments().getString("win_code"));
          etlBundle.putString("work_name", getArguments().getString("work_name"));
          etlBundle.putString("migratedFromTransitional", getArguments().getString("migratedFromTransitional"));
          mTabHost.addTab(mTabHost.newTabSpec("ETL Images").setIndicator("ETL Images"),
                  FragmentWorkImageGallery.class, etlBundle);
      }
        return mTabHost;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
    }
}
