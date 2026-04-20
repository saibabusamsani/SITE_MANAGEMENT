package com.leadwinner.gpms_upsida.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ImagePagerAdapter;

import java.util.ArrayList;

public class FullViewFragment extends Fragment {



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.gallery_image_view_pager, null);
        Bundle bundle = getArguments();
        ArrayList<String> imageList = bundle.getStringArrayList("image_list");
        int position = bundle.getInt("position", 0);
        boolean isLocalImage = bundle.getBoolean("is_local_image");
        ImagePagerAdapter imagePagerAdapter = new ImagePagerAdapter(getActivity(), imageList, isLocalImage);
        ViewPager viewPager = (ViewPager) rootView.findViewById(R.id.view_pager);
        viewPager.setAdapter(imagePagerAdapter);
        viewPager.setCurrentItem(position);
        setHasOptionsMenu(false);
        return rootView;
    }
}
