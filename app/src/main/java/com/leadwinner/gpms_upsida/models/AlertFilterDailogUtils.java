package com.leadwinner.gpms_upsida.models;

import android.app.AlertDialog;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.github.mikephil.charting.charts.PieChart;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerAdapter;
import com.leadwinner.gpms_upsida.adapters.ImagePagerAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;

import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.CustomComponent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class AlertFilterDailogUtils extends BottomSheetDialogFragment {

    public static Utils.FilterDialogListener filterDialogListener;
    /**
     * Set on filter dialog listener.
     *
     * @param onFilterDialogListener the on filter dialog listener
     */
    public static void setOnFilterDialogListener(Utils.FilterDialogListener onFilterDialogListener) {
        filterDialogListener = onFilterDialogListener;
    }
    /**
     * Gets alert dialog for filter.
     *
     * @param context          the context
     * @param senders          the senders
     * @param recievers        the recievers
     * @param workStatuses     the work statuses
     * @param clientFilterList the client filter list
     * @param ulbListData      the ulb list data
     * @param moduleName       the module name
     */
    public static void getAlertDialogForFilter(final Context context, List<DropdownDataEntity>
            senders, List<DropdownDataEntity> recievers, List<DropdownDataEntity> workStatuses, List<DropdownDataEntity> clientFilterList, List<DropdownDataEntity> ulbListData, String moduleName, boolean isFromRequisition) {
        try {

            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.common_filter_layout, null);
            LinearLayout rootLayout = alertLayout.findViewById(R.id.rootLayout);
//            AlertDialog.Builder alert = new AlertDialog.Builder(context);
//            alert.setView(alertLayout);
//            alert.setCancelable(true);
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
            bottomSheetDialog.setContentView(alertLayout);
            if(isFromRequisition){
                CustomComponent.createView(context, (ViewGroup) rootLayout, true, 1, clientFilterList, 1020213, "Please Select " + SPHelper.getSP(context, "clientLabel"), new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, false);
                CustomComponent.createView(context, (ViewGroup) rootLayout, true, 2, new ArrayList<>(), 1020214, "Search", new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, false);
                if (Utils.getLoginDetails(context).isSuperAdmin()) {
                    CustomComponent.createView(context, (ViewGroup) rootLayout, true, 3, ulbListData, 1020215, "Please Select " + SPHelper.getSP(context, "ulbLableName"), new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, false);
                }
            } else{
                CustomComponent.createView(context, (ViewGroup) rootLayout, true, 1, senders, 10202, "Please Select Sender name", new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, true);
                CustomComponent.createView(context, (ViewGroup) rootLayout, true, 2, recievers, 102021, "Please Select Receiver name", new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, false);
                CustomComponent.createView(context, (ViewGroup) rootLayout, true, 3, workStatuses, 1020212, "Please Select Status", new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, false);

                if (!moduleName.equals(Utils.MODULES.IPWA.name())) {
                    CustomComponent.createView(context, (ViewGroup) rootLayout, true, 4, clientFilterList, 1020213, "Please Select " + SPHelper.getSP(context, "clientLabel"), new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, false);
                }

                if (Utils.getLoginDetails(context).isSuperAdmin()) {
                    CustomComponent.createView(context, (ViewGroup) rootLayout, true, 4, ulbListData, 1020215, "Please Select " + SPHelper.getSP(context, "ulbLableName"), new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, false);
                }
                CustomComponent.createView(context, (ViewGroup) rootLayout, true, 3, new ArrayList<>(), 1020214, "Search", new int[]{10, 10, 10, 10}, new int[]{10, 10, 10, 10}, false);
            }


            TextView apply_filter = alertLayout.findViewById(R.id.apply_filter);
            TextView clear_filter = alertLayout.findViewById(R.id.clear_filter);
//            final AlertDialog dialog = alert.create();
            bottomSheetDialog.show();
            apply_filter.setOnClickListener(view -> {
                ((MainActivity) context).setApiFilterApplied(true);

                filterDialogListener.onFinishedFilterDialog(CustomComponent.getViewData((ViewGroup) alertLayout, 102021), CustomComponent.getViewData((ViewGroup) alertLayout, 10202));

                bottomSheetDialog.dismiss();
            });
            clear_filter.setOnClickListener(view -> {

                try {

                    ((MainActivity) context).setSender(null);
                    ((MainActivity) context).setReceiver(null);
                    ((MainActivity) context).setStatus(null);
                    ((MainActivity) context).setClientCode(null);
                    ((MainActivity) context).setUlbCode(null);
                    ((MainActivity) context).setSearchValue(null);

                } catch (Exception e) {
                    e.printStackTrace();
                }
                filterDialogListener.onFinishedFilterDialog(null, null);
                bottomSheetDialog.dismiss();
            });
//            Objects.requireNonNull(bottomSheetDialog.getWindow()).setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
             BottomSheetBehavior.from(alertLayout).setState(BottomSheetBehavior.STATE_EXPANDED);
            bottomSheetDialog.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Gets alert dialog for boq execution.
     *
     * @param context    the context
     * @param module     the module
     * @param jsonObject the json object
     */
    /*
     * to show popup if BOQ execution exceed more than 100%
     * */
    public static void getAlertDialogForBOQExecution(final Context context, String module, JsonObject jsonObject) {
        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.module_analytics, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setView(alertLayout);
            alert.setCancelable(true);
            final Button ok_btn = (Button) alertLayout.findViewById(R.id.ok_btn);
          //  final TextView title =  alertLayout.findViewById(R.id.title);
            final PieChart moduleWise_hbc =  alertLayout.findViewById(R.id.workwise_hbc);
            final WebView ModuleWise_wv =  alertLayout.findViewById(R.id.workwise_wv);
            WorkStagesUtils.workStagesPieChart(context,module,moduleWise_hbc,ModuleWise_wv,jsonObject);

            final AlertDialog dialog = alert.create();
            ok_btn.setOnClickListener(v -> dialog.dismiss());

            dialog.show();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
            e.printStackTrace();
        }
    }
    /**
     * Gets alert dialog for image view.
     *
     * @param context      the context
     * @param isLocalImage the is local image
     * @param position     the position
     * @param imageList    the image list
     */
    public static void getAlertDialogForImageView(final Context context,boolean  isLocalImage, int position,List<String> imageList) {
        try {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.gallery_image_view_pager, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setView(alertLayout);
            alert.setCancelable(true);
            TextView close_tv=alertLayout.findViewById(R.id.close_tv);
            close_tv.setVisibility(View.VISIBLE);
            ImagePagerAdapter imagePagerAdapter = new ImagePagerAdapter(context,(ArrayList<String>) imageList, isLocalImage);
            ViewPager viewPager = alertLayout.findViewById(R.id.view_pager);
            viewPager.setAdapter(imagePagerAdapter);
            viewPager.setCurrentItem(position);
            final AlertDialog dialog = alert.create();
            close_tv.setOnClickListener(view -> {
                if (dialog!=null)dialog.dismiss();
            });
            dialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets alert dialog for auto save timer selectiom.
     *
     * @param context the context
     */
    public static void getAlertDialogForAutoSaveTimerSelectiom(final Context context) {
        String[] timeArray={"5 sec","10 sec","15 sec","20 sec","25 sec","30 sec"};
        try {

            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.auto_save_timer_selection, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);

            alert.setIcon(R.drawable.ic_alert);
            alert.setView(alertLayout);
            alert.setCancelable(true);

            final Button okBtn = alertLayout.findViewById(R.id.ok_btn);
            final Spinner counterSp = alertLayout.findViewById(R.id.counter_sp);
            CustomSpinnerAdapter customSpinnerAdapter=new CustomSpinnerAdapter(context, Arrays.asList(timeArray));
            counterSp.setAdapter(customSpinnerAdapter);
            int countTimer=Integer.parseInt(SPHelper.getSP(context,"timerValueForAutoSave").toString());
            counterSp.setSelection(Arrays.asList(timeArray).indexOf(countTimer+" sec"));
            final AlertDialog dialog = alert.create();

            okBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    SPHelper.setSP(context,"timerValueForAutoSave",counterSp.getSelectedItem().toString().split(" ")[0]);

                }
            });


            dialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
