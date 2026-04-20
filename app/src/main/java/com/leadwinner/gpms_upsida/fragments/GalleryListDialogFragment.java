package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.GalleryGridAdapter;

import java.util.ArrayList;
import java.util.List;

public class GalleryListDialogFragment extends DialogFragment {

    private Context context;
    private GridView gridView;
    private List<String> imageList = null;
    private ProgressBar progressBar;
    private TextView close_tv;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, android.R.style.Theme_Dialog);
    }

    public static GalleryListDialogFragment newInstance() {
        GalleryListDialogFragment frag = new GalleryListDialogFragment();
        Bundle args = new Bundle();
        args.putString("title", "Approval History");
        frag.setArguments(args);
        return frag;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {


        View rootView = inflater.inflate(R.layout.image_gallery_list_view, container, false);
        context = getActivity();
        gridView =  rootView.findViewById(android.R.id.list);
        progressBar =  rootView.findViewById(R.id.progress_bar);
        close_tv=rootView.findViewById(R.id.close_tv);
        close_tv.setOnClickListener(v -> dismiss());
        getHistoryList();

        return rootView;
    }

    private void getHistoryList() {


        gridView.setAdapter(new GalleryGridAdapter(getActivity(),
                R.layout.fragment_gallery, R.layout.grid_item_layout,
                getArguments().getStringArrayList("images"),false,false));

    }


}
