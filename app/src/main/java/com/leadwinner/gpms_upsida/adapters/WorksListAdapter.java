package com.leadwinner.gpms_upsida.adapters;

//import static android.os.Build.VERSION_CODES.R;

//import static android.os.Build.VERSION_CODES.R;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.AddedToWatchlistDAO;
import com.leadwinner.gpms_upsida.dao.AreaDAO;
import com.leadwinner.gpms_upsida.dao.entity.MbookHierarchyEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.fragments.FragmentAnalyticsTabParent;
import com.leadwinner.gpms_upsida.fragments.SnapshotFragment;
import com.leadwinner.gpms_upsida.fragments.WorkDetailsGridFragment;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.OnModifyWatchlistListener;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.TaskComplete;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * Created by office999 on 6/04/2016.
 */
public class WorksListAdapter extends BaseAdapter implements OnClickListener {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<WorksListEntity> worksList;
    private final List<WorksListEntity> allWorksList;
    private final OnModifyWatchlistListener onModifyWatchlistListener;
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private final TextView msg_tv;
    private String prevOperation = "";
    private final String empId;
    private final Animation scaleUp;

    public WorksListAdapter(Context context, List<WorksListEntity> worksList,
                            OnModifyWatchlistListener onModifyWatchlistListener, TextView msg_tv, String empId) {
        inflater = LayoutInflater.from(context);
        this.worksList = worksList;
        allWorksList = new ArrayList<>(worksList.size());
        allWorksList.addAll(worksList);
        this.context = context;
        this.onModifyWatchlistListener = onModifyWatchlistListener;
        this.msg_tv = msg_tv;
        this.empId = empId;
        scaleUp = AnimationUtils.loadAnimation(context, R.anim.fall_down);

    }

    @Override
    public int getCount() {
        return worksList.size();
    }

    @Override
    public Object getItem(int position) {
        return worksList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final WorksListEntity workEntity = (WorksListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.works_list_item, null);
            holder = new ViewHolder();
            holder.animation = convertView.findViewById(R.id.animation);
            holder.workName_tv = convertView.findViewById(R.id.work_name_tv);
            holder.win_tv = convertView.findViewById(R.id.win_tv);
            holder.mainCategory_tv = convertView.findViewById(R.id.main_category_tv);
            holder.watchlist_iv = convertView.findViewById(R.id.watchlist_iv);
            //    holder.mbookHistory_iv = (ImageView) convertView.findViewById(R.id.mbook_history_iv);
            holder.snapshot_tv = convertView.findViewById(R.id.snapshot_tv);
            holder.works_tv = convertView.findViewById(R.id.works_tv);
            holder.status_tv = convertView.findViewById(R.id.status_tv);
            holder.progress_tv = convertView.findViewById(R.id.progress_tv);
            holder.analytics_tv = convertView.findViewById(R.id.analytics_tv);
            holder.ward_tv = convertView.findViewById(R.id.ward_tv);
            holder.retender_significance_icon_tv = convertView.findViewById(R.id.retender_significance_icon_tv);
            holder.agreement_no_tv =  convertView.findViewById(R.id.agreement_no_tv);
            holder.contractor_name_tv =  convertView.findViewById(R.id.contractor_name_tv);
            holder.paymentType =  convertView.findViewById(R.id.paymentType);
            holder.bill_type_tr =  convertView.findViewById(R.id.bill_type_tr);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
       // holder.animation.startAnimation(scaleUp);
        holder.workName_tv.setText(workEntity.getSubject());
        holder.win_tv.setText(workEntity.getWinCode());
        holder.mainCategory_tv.setText(workEntity.getMainCategory());
        //setting wards and localities in textview


      try {
          if (!workEntity.getStatusName().equals("COMPLETED")&&Utils.isWorkCompletionAlertTobeShown(DateAndTimeUtils.getFormattedDateFromLongToDate(workEntity.getEndDate()),
                  Integer.parseInt(SPHelper.getSP(context,"workCompletionDaysAlert")),workEntity.getWinCode())) {

              Animation animBlink = AnimationUtils.loadAnimation(context,
                      R.anim.blinking);
              holder.win_tv.setTextColor(Color.RED);
              holder.workName_tv.setTextColor(Color.RED);
              holder.win_tv.setOnClickListener(new OnClickListener() {
                  @Override
                  public void onClick(View view) {
                      long daysDiff= TimeUnit.DAYS.convert((DateAndTimeUtils.getFormattedDateFromLongToDate(workEntity.getEndDate()).getTime()-new Date().getTime()), TimeUnit.MILLISECONDS);
                      if (daysDiff>0){
                          Toast toast= Toast.makeText(context, daysDiff +" day(s) left to complete the work", Toast.LENGTH_LONG);
                          toast.setGravity(Gravity.CENTER,0,0);
                          toast.show();
                      }else {
                          Toast toast= Toast.makeText(context, "Work delayed by "+"" + Math.abs(daysDiff)+" day(s)", Toast.LENGTH_LONG);
                          toast.setGravity(Gravity.CENTER,0,0);
                          toast.show();
                      }
                  }
              });

          }else {
              holder.win_tv.setTextColor(Color.WHITE);
              holder.workName_tv.setTextColor(Color.WHITE);

          }
      }catch (Exception e){
          Log.e(Utils.EXCEPTION,e.toString());
      }


        try {
            LinkedHashMap<String,String> map = new Gson().fromJson(workEntity.getAreas(), new TypeToken<LinkedHashMap<String, String>>(){}.getType());
            StringBuilder stringBuilder=new StringBuilder();
            ArrayList<String> keyList = new ArrayList(map.keySet());
            Collections.reverse(keyList);
            for (int i = keyList.size() - 1; i >= 0; i--) {
                //get key
                String key = keyList.get(i);
                String value = map.get(key);
               if (i!=0)
               {
                   stringBuilder.append(value).append(" -> ");
               }else
                   {
                       stringBuilder.append(value);

                   }

            }

            holder.ward_tv.setText(stringBuilder.toString());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION,e.toString());
        }

       // Utils.displayWardsLocality(context,workEntity.getWard(),workEntity.getLocality(),holder.ward_tv);

        holder.status_tv.setText(workEntity.getStatusName());
        holder.progress_tv.setText(String.format("%.2f", workEntity.getWorkProgressPercentage()) + "%");
        if (workEntity.isAddedToWatchlist()) {
            holder.watchlist_iv.setImageResource(R.drawable.ic_watchlist_remove);
        } else {
            holder.watchlist_iv.setImageResource(R.drawable.ic_watchlist_add);
        }

        if (workEntity.isRetenderedWork() && !workEntity.isLatestRetenderedWork()) {
            holder.retender_significance_icon_tv.setVisibility(View.VISIBLE);
            //holder.retender_significance_icon_tv.setBackgroundColor(context.getResources().getColor(R.color.red));
            holder.retender_significance_icon_tv.setBackgroundResource(R.drawable.ic_stopped_work);
        } else if (workEntity.isRetenderedWork() && workEntity.isLatestRetenderedWork()) {
            holder.retender_significance_icon_tv.setVisibility(View.VISIBLE);
            //    holder.retender_significance_icon_tv.setBackgroundColor(context.getResources().getColor(R.color.green_button));
            holder.retender_significance_icon_tv.setBackgroundResource(R.drawable.ic_retenderd_work);

        } else {
            holder.retender_significance_icon_tv.setVisibility(View.INVISIBLE);
        }
        if (workEntity.getAgreementNumber()!=null&&!workEntity.getAgreementNumber().isEmpty()){
            holder.agreement_no_tv.setText(workEntity.getAgreementNumber());
        }else {
            holder.agreement_no_tv.setText("-");
        }
        if (workEntity.getContractorName()!=null&&!workEntity.getContractorName().isEmpty()){
            holder.contractor_name_tv.setText(workEntity.getContractorName());
        }else {
            holder.contractor_name_tv.setText("-");
        }
        if (workEntity.getBillType()!=null&&!workEntity.getBillType().isEmpty()){
            holder.paymentType.setText(workEntity.getBillType());
        }else {
            holder.paymentType.setText("-");
        }

        holder.workName_tv.setTag(position);
        holder.watchlist_iv.setTag(position);
        //    holder.mbookHistory_iv.setTag(position);
        holder.snapshot_tv.setTag(position);
        holder.works_tv.setTag(position);
        holder.analytics_tv.setTag(position);
        holder.paymentType.setTag(position);
        holder.agreement_no_tv.setTag(position);

        holder.agreement_no_tv.setOnClickListener(this);
        holder.paymentType.setOnClickListener(this);
        holder.workName_tv.setOnClickListener(this);
        holder.watchlist_iv.setOnClickListener(this);
        //    holder.mbookHistory_iv.setOnClickListener(this);
        holder.snapshot_tv.setOnClickListener(this);
        holder.works_tv.setOnClickListener(this);
        holder.analytics_tv.setOnClickListener(this);

        if (Utils.isEnabled(context, Utils.MODULES.BILL_TYPE)){
            holder.bill_type_tr.setVisibility(View.VISIBLE);
        }else {
            holder.bill_type_tr.setVisibility(View.GONE);
        }

		Utils.addFileNumberUI(context, workEntity.getWinCode(), workEntity.getFileNumber(), (ViewGroup) convertView, 0, false, false, 1, null, R.color.background);

        Utils.changeLableName(context,(ViewGroup)convertView);
        return convertView;
    }

    static class ViewHolder {
        private TextView workName_tv;
        private TextView snapshot_tv;
        private TextView works_tv;
        private TextView win_tv;
        private TextView mainCategory_tv;
        private TextView status_tv;
        private TextView progress_tv;
        private TextView analytics_tv;
        private ImageView watchlist_iv;
        private TextView ward_tv;
        private TextView retender_significance_icon_tv;
        private TextView agreement_no_tv;
        private TextView contractor_name_tv;
        private TextView paymentType;
        private LinearLayout bill_type_tr;
        private RelativeLayout animation;
    }

    @Override
    public void onClick(final View v) {
        final WorksListEntity entity = worksList.get((Integer) v.getTag());
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("win_code", entity.getWinCode());
        bundle.putString("work_name", entity.getSubject());
        bundle.putString("areaDetails", entity.getAreas());
        if (entity.isRetenderedWork()) {
            bundle.putBoolean("is_active_work", entity.isLatestRetenderedWork());
        } else {
            bundle.putBoolean("is_active_work", true);
        }

        Log.w("is_active_work", "" + entity.isLatestRetenderedWork());
        switch (v.getId()) {
            case R.id.watchlist_iv:
                if (entity.isAddedToWatchlist()) {
                    AlertDialog.Builder dialog = new AlertDialog.Builder(context);
                    dialog.setMessage(context.getString(R.string.watchlist_alert_remove));
                    dialog.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            onModifyWatchlistListener.onModifyWatchlist(entity.getWinCode(), DBUtils.REMOVE_FROM_WATCHLIST, new TaskComplete() {
                                @Override
                                public void onComplete() {
                                    Log.w("ppppp", "Adapter click remove " + entity.getId() + "," + empId);
                                    AddedToWatchlistDAO.removeFromWatchlist(entity.getWinCode(), empId, context);
                                }
                            });
                            dialog.dismiss();
                        }
                    });

                    dialog.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });

                    dialog.show();

                } else {
                    AlertDialog.Builder dialog = new AlertDialog.Builder(context);
                    dialog.setMessage(context.getString(R.string.watchlist_alert));
                    dialog.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            onModifyWatchlistListener.onModifyWatchlist(entity.getWinCode(), DBUtils.ADD_TO_WATCHLIST, new TaskComplete() {
                                @Override
                                public void onComplete() {

                                    Log.w("ppppp", "Adapter click add " + entity.getId() + "," + empId);

                                    MbookHierarchyEntity entity1 = new MbookHierarchyEntity();
                                    entity1.setEmployeeDesignationId(empId);
                                    entity1.setWorkOrderId(entity.getWinCode());
                                    AddedToWatchlistDAO.addedToWatchlist(entity1, context);
                                }
                            });
                            dialog.dismiss();
                        }
                    });

                    dialog.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });

                    dialog.show();

                }
                break;

            /*case R.id.mbook_history_iv:
                fragment = new MBookRecordsListFragment();
                break;*/

            case R.id.snapshot_tv:
                fragment = new SnapshotFragment();
                break;

            case R.id.works_tv:
                //        fragment = new WorkDetailsFragment();
                fragment = new WorkDetailsGridFragment();
                break;

            case R.id.analytics_tv:
                bundle.putBoolean("migratedFromTransitional", entity.isMigratedFromTransitional());
                bundle.putString("fileNumber", entity.getFileNumber());
                fragment = new FragmentAnalyticsTabParent();
                break;

            case R.id.work_name_tv:
                Utils.showContentDialog(context, entity.getSubject());
                break;
            case R.id.agreement_no_tv:
                Utils.showContentDialog(context, entity.getAgreementNumber());
                break;
            case R.id.paymentType:
                Utils.showContentDialog(context, entity.getBillType());
                break;
        }

        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    public void search(String search) {

        // We have to do this because we will do search on filter data not searching again on search data
        String SEARCH = "search";
        if (prevOperation.equals(SEARCH)) {
            worksList.clear();
            worksList.addAll(allWorksList);
            if (filter != null && filter.size() != 0) {
                applyFilter(filter);
            }
        }

        prevOperation = SEARCH;

        searchText = search.toLowerCase();

        // If there is no filter we need to apply search on all works
        if ((filter == null || filter.size() == 0)) {
            worksList.clear();
            worksList.addAll(allWorksList);
        }

        // This will apply search on the works list data.
        if (searchText.length() != 0) {
            List<WorksListEntity> tempWorkList = new ArrayList<>();
            for (WorksListEntity entity : worksList) {
                if (entity.getSubject().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getMainCategory() != null && entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getAgreementNumber() != null && entity.getAgreementNumber().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getContractorName() != null && entity.getContractorName().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getBillType() != null && entity.getBillType().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getWard() != null && entity.getWard().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getModeOfAllotment() != null && entity.getModeOfAllotment().toLowerCase(Locale.getDefault()).contains(searchText))
                {
                    tempWorkList.add(entity);
                }
            }

            worksList.clear();
            worksList.addAll(tempWorkList);
        }
        // This will apply filter if there is no search
        else if (filter != null && filter.size() != 0) {
            applyFilter(filter);
        }

        notifyDataSetChanged();
        modifyVisibility();
    }

    public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {

        // We have to do this because we will do filter on search data not doing filter on filter data again
        String FILTER = "filter";
        if (prevOperation.equals(FILTER)) {
            worksList.clear();
            worksList.addAll(allWorksList);
            if (searchText.length() != 0) {
                search(searchText);
            }
        }

        prevOperation = FILTER;

        this.filter = filter;

        // If there is no searchText we need to apply filter on all works
        if (searchText == null || searchText.length() == 0) {
            worksList.clear();
            worksList.addAll(allWorksList);
        }

        // This will apply when there is filter
        if (filter != null && filter.size() != 0) {
            ArrayList<String> statusId = null;
            ArrayList<String> workType = null;
            ArrayList<String> modeOfAllotment = null;

            String areaKey = null;
            String areaValue = null;

            if (filter.get(FilterFragment.STATUS) != null) {
                statusId = filter.get(FilterFragment.STATUS);
            }
            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }
            if (filter.get(FilterFragment.MODEOFALLOTMENT) != null) {
                modeOfAllotment = filter.get(FilterFragment.MODEOFALLOTMENT);
            }



            List<WorksListEntity> tempWorkList = new ArrayList<>();

            if (filter.get(FilterFragment.AREA_KEY)!=null&&filter.get(FilterFragment.AREA_VALUE)!=null
                    &&!filter.get(FilterFragment.AREA_KEY).isEmpty()&&!filter.get(FilterFragment.AREA_VALUE).isEmpty())
            {
               try {
                   areaKey=filter.get(FilterFragment.AREA_KEY).get(0);
                   areaValue=filter.get(FilterFragment.AREA_VALUE).get(0);
                   List<String> workIds= AreaDAO.getWorkId(context,areaKey,areaValue);


                   for (WorksListEntity entity : worksList)
                {
                    for (String  id : workIds)
                    {
                        if (id.equals(entity.getWinCode()))
                        {
                            Log.e("FiltrData23",entity.getWinCode()+" == " +workIds.size());
                            tempWorkList.add(entity);
                        }
                    }



                }
               }catch (Exception e)
               {
                   Log.e(Utils.EXCEPTION,e.toString());
               }
            }
            else
                {

                for (WorksListEntity entity : worksList) {
                    if ((workType.size() == 0 || workType.contains(entity.getMainCategory())) &&
                            (statusId.size() == 0 || statusId.contains(entity.getStatusName() + ""))&&
                    ((modeOfAllotment.size() == 0 || modeOfAllotment.contains(entity.getModeOfAllotment())))) {
                        tempWorkList.add(entity);
                        Log.e("filterdata",""+tempWorkList.toString());
                    }
                }
            }
            worksList.clear();
            worksList.addAll(tempWorkList);
            Log.e("filterAlldata",""+worksList.toString());
        }
        // This will apply when there is no filter
        else if (searchText.length() != 0) {
            search(searchText);
        }


        notifyDataSetChanged();
        modifyVisibility();
    }

    private void modifyVisibility() {
        if (worksList == null || worksList.size() == 0) {
            msg_tv.setVisibility(View.VISIBLE);
        } else {
            msg_tv.setVisibility(View.GONE);
        }
    }

    public void clearFilter() {
        worksList.clear();
        worksList.addAll(allWorksList);
        notifyDataSetChanged();
        modifyVisibility();
    }
   
}
