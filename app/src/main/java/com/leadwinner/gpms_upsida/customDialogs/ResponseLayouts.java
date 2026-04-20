package com.leadwinner.gpms_upsida.customDialogs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;

import com.leadwinner.gpms_upsida.databinding.CreateContactsupportDailogBinding;
import com.leadwinner.gpms_upsida.databinding.CreateFailureDialogBinding;
import com.leadwinner.gpms_upsida.databinding.NoInternetConnectionBinding;
import com.leadwinner.gpms_upsida.databinding.NodataFoundLayoutBinding;


public class ResponseLayouts {
    public static void noDataFoundLayout(Context context,LinearLayout layout){
        layout.removeAllViews();
        NodataFoundLayoutBinding binding = NodataFoundLayoutBinding.inflate(LayoutInflater.from(context));
        // Add the inflated layout to your LinearLayout
        layout.addView(binding.getRoot());
    }
    public static void noInternetConnectionLayout(Context context,LinearLayout layout){
        layout.removeAllViews();
        NoInternetConnectionBinding binding = NoInternetConnectionBinding.inflate(LayoutInflater.from(context));
        // Add the inflated layout to your LinearLayout
        layout.addView(binding.getRoot());
    }
    public static void contactSupport(Context context,LinearLayout layout){
        layout.removeAllViews();
        // Inflate the layout you want
        CreateContactsupportDailogBinding binding = CreateContactsupportDailogBinding.inflate(LayoutInflater.from(context));
        binding.okayButton.setVisibility(View.GONE);
        // Add the inflated layout to your LinearLayout
        layout.addView(binding.getRoot());
    }

    public static void someProblemOccuredLayout(Context context,LinearLayout layout){
        layout.removeAllViews();
        // Inflate the layout you want
        CreateFailureDialogBinding binding = CreateFailureDialogBinding.inflate(LayoutInflater.from(context));
        // Add the inflated layout to your LinearLayout
        layout.addView(binding.getRoot());
    }

}
