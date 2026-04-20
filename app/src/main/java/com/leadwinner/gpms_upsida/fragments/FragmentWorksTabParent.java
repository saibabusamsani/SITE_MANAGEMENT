package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTabHost;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FragmentWorksTabParent extends Fragment {
    private static final int REQ_CODE_SPEECH_INPUT = 100;
    private FragmentTabHost mTabHost;
    private List<WorksListEntity> watchlist;
    private Context context;
    private LoginResponseEntity loginDetails;

    //Mandatory Constructor
    public FragmentWorksTabParent() {
    }

    /*public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.w("FragWorksTab", "MB : " + MBookRecordingDAO.getUnreadCount(getActivity()) + "\n"
                + "DE : " + Utils.getGCMPreferences(getActivity()).getInt(getString(R.string.unread_detail_estimation_count), 0) + "\n"
                + "Est : " + Utils.getGCMPreferences(getActivity()).getInt(getString(R.string.unread_estimated_count), 0));
    }*/

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        mTabHost = new FragmentTabHost(getActivity());
        mTabHost.setup(getActivity(), getChildFragmentManager(), R.id.realtabcontent);
        context = getActivity();
        loginDetails = Utils.getLoginDetails(context);

            mTabHost.addTab(mTabHost.newTabSpec("All Works").setIndicator("All Works"),
                    WorksListFragment.class, getArguments());
            mTabHost.addTab(mTabHost.newTabSpec("Watch list").setIndicator("Watch list"),
                    WatchlistFragment.class, null);
    



        return mTabHost;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        mTabHost = null;
        Log.w("aaa", "Tab Destroyed ");
    }

    public List<WorksListEntity> getWatchlist() {
        return watchlist;
    }

    public void setWatchlist(List<WorksListEntity> watchlist) {
        Log.w("FragParent", "watchlist : " + watchlist);
       try {
           this.watchlist = watchlist;
       }catch (Exception e)
       {
           Log.e(Utils.EXCEPTION,e.toString());
       }
    }

    public List<WorksListEntity> updateWatchlist(String workId) {
        for (int i = 0; i < watchlist.size(); i++) {
            if (watchlist.get(i).getWinCode().equals(workId)) {
                watchlist.remove(i);
            }
        }
        return watchlist;
    }

    /*@Override
    public boolean onMenuItemClick(MenuItem item) {
        Fragment fragment = null;
        switch (item.getItemId()) {
            *//*case R.id.mbook_count:
                fragment = new InboxFragmentOffline();
                break;

            case R.id.estimations_count:
                fragment = new LineEstimationsListFragment();
                break;

            case R.id.detailed_estimations_count:
                fragment = new DetailedEstimatesListFragment();
                break;*//*

            case R.id.archive_works:
                fragment = new ArchiveWorksListFragment();
                fragment.setArguments(getArguments());
                break;

            *//*case R.id.speech_recognation:
                promptSpeechInput();
                break;*//*

            *//*case R.id.filter:
                showFilter();
                break;*//*
        }

        if (fragment != null) {
            FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment);
            fragmentTransaction.addToBackStack(fragment.getClass().getName());
            fragmentTransaction.commit();
        }
        return false;
    }

    @Override
    public void onStart() {
        super.onStart();
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.works_menu);
        ((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
        *//*MenuItem mbook = ((MainActivity) context).toolbar.getMenu().findItem(R.id.mbook_count);
        MenuItem estimations = ((MainActivity) context).toolbar.getMenu().findItem(R.id.estimations_count);
        MenuItem detailedEstimations = ((MainActivity) context).toolbar.getMenu().findItem(R.id.detailed_estimations_count);

        LayerDrawable mbookIcon = (LayerDrawable) mbook.getIcon();
        LayerDrawable estimationsIcon = (LayerDrawable) estimations.getIcon();
        LayerDrawable detailedEsimationsIcon = (LayerDrawable) detailedEstimations.getIcon();

        Utils.setBadgeCount(context, mbookIcon, MBookRecordingDAO.getUnreadCount(getActivity()));
        Utils.setBadgeCount(context, estimationsIcon, Utils.getGCMPreferences(getActivity())
                .getInt(getString(R.string.unread_estimated_count), 0));
        Utils.setBadgeCount(context, detailedEsimationsIcon, Utils.getGCMPreferences(getActivity())
                .getInt(getString(R.string.unread_detail_estimation_count), 0));*//*
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }*/

    public void showFilter() {

        Fragment currentFragment = getChildFragmentManager().findFragmentById(R.id.realtabcontent);

      
            FilterFragment filterFragment = new FilterFragment();
            filterFragment.setCurrentFragment(currentFragment);

            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            transaction.addToBackStack("GPMS Dashboard");
            transaction.add(R.id.container, filterFragment);
            transaction.commit();
     
    }

    /**
     * Showing google speech input dialog
     */
    private void promptSpeechInput() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT,
                "Say Something");
        try {
            startActivityForResult(intent, REQ_CODE_SPEECH_INPUT);
        } catch (ActivityNotFoundException a) {
            Toast.makeText(context,
                    "speech_not_supported",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case REQ_CODE_SPEECH_INPUT: {
                if (resultCode == Activity.RESULT_OK && data != null) {
                    ArrayList<String> result = data
                            .getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
                    showFragment(result.get(0));
                }
                break;
            }

        }
    }

    private void showFragment(String speech) {
        Toast.makeText(context, speech, Toast.LENGTH_SHORT).show();
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        switch (speech.toLowerCase()) {

            case "inception":
                fragment = new WorkInceptionFragment();
                break;

            case "estimations":
            case "estimation":
                fragment = new LineEstimationsListFragment();
                bundle.putBoolean("is_internal_page", false);
                break;

            case "detailed estimations":
            case "detailed estimation":
                fragment = new DetailedEstimatesListFragment();
                bundle.putBoolean("is_internal_page", false);
                break;

            case "procurements":
            case "procurement":
                fragment = new ProcurementsListFragment();
                bundle.putBoolean("is_internal_page", false);
                break;


            case "pending records":
            case "pending record":
                fragment = new PendingRecordListFragment();
                break;

            case "measurement book history":
            case "m book history":
                fragment = new MBookRecordsListFragment();
                break;

            case "records":
            case "m book records":
            case "measurement book records":
                fragment = new InboxFragmentOffline();
                break;

            default:
                Toast.makeText(context, "Sorry, could not match any option..", Toast.LENGTH_SHORT).show();
                break;
        }

        if (fragment != null) {
            fragment.setArguments(bundle);
            String backStateName = "GPMS Dashboard";
            FragmentManager manager = getActivity().getSupportFragmentManager();
            manager.popBackStack(backStateName,
                    FragmentManager.POP_BACK_STACK_INCLUSIVE);
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            fragmentTransaction.replace(R.id.container, fragment, backStateName);
            fragmentTransaction.addToBackStack(backStateName);
            fragmentTransaction.commit();
        }
    }
}
