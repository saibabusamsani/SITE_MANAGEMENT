package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.viewpager.widget.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ImagePagerAdapter;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Created by Srinivasv on 10/6/2017.
 */
public class FragmentImageFullViewForInceptionView extends DialogFragment {




    public static FragmentImageFullViewForInceptionView newInstance() {
        FragmentImageFullViewForInceptionView frag = new FragmentImageFullViewForInceptionView();
        Bundle args = new Bundle();
        args.putString("title", "View");
        frag.setArguments(args);
        return frag;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_FRAME, android.R.style.Theme_Holo_Light_Dialog);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        @SuppressLint("InflateParams") View rootView = inflater.inflate(R.layout.gallery_image_view_pager, null);
        Bundle bundle = getArguments();
        ArrayList<String> imageList = Objects.requireNonNull(bundle).getStringArrayList("image_list");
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
