package com.leadwinner.gpms_upsida.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorksListEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.fragments.FragmentAnalyticsTabParent;
import com.leadwinner.gpms_upsida.fragments.SnapshotFragment;
import com.leadwinner.gpms_upsida.fragments.WorkDetailsGridFragment;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.OnModifyWatchlistListener;
import com.leadwinner.gpms_upsida.utils.TaskComplete;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/**
 * Created by Lopamudra on 21/12/2017.
 */
public class WorksListAdminAdapter extends BaseAdapter implements View.OnClickListener {

    private final LayoutInflater inflater;
    private final Context context;
    private final List<WorksListEntity> worksList;
    private final List<WorksListEntity> allWorksList;
    private final OnModifyWatchlistListener onModifyWatchlistListener;
    private String searchText = "";
    private LinkedHashMap<String, ArrayList<String>> filter;
    private final TextView msg_tv;
    private String prevOperation = "";

    public WorksListAdminAdapter(Context context, List<WorksListEntity> worksList,
                            OnModifyWatchlistListener onModifyWatchlistListener, TextView msg_tv) {
        inflater = LayoutInflater.from(context);
        this.worksList = worksList;
        allWorksList = new ArrayList<>(worksList.size());
        allWorksList.addAll(worksList);
        this.context = context;
        this.onModifyWatchlistListener = onModifyWatchlistListener;
        this.msg_tv = msg_tv;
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
        WorksListEntity workEntity = (WorksListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.works_list_item, null);
            holder = new ViewHolder();
            holder.workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
            holder.win_tv = (TextView) convertView.findViewById(R.id.win_tv);
            holder.mainCategory_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
            holder.watchlist_iv = (ImageView) convertView.findViewById(R.id.watchlist_iv);
            //    holder.mbookHistory_iv = (ImageView) convertView.findViewById(R.id.mbook_history_iv);
            holder.snapshot_tv = (TextView) convertView.findViewById(R.id.snapshot_tv);
            holder.works_tv = (TextView) convertView.findViewById(R.id.works_tv);
            holder.status_tv = (TextView) convertView.findViewById(R.id.status_tv);
            holder.progress_tv = (TextView) convertView.findViewById(R.id.progress_tv);
            holder.analytics_tv = (TextView) convertView.findViewById(R.id.analytics_tv);
            holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
            holder.retender_significance_icon_tv = (TextView) convertView.findViewById(R.id.retender_significance_icon_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.workName_tv.setText(workEntity.getSubject());
        holder.win_tv.setText(workEntity.getWinCode());
        holder.mainCategory_tv.setText(workEntity.getMainCategory());
        holder.status_tv.setText(workEntity.getStatusName());

        //setting wards and localities in textview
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


        holder.workName_tv.setTag(position);
        holder.watchlist_iv.setTag(position);
        //    holder.mbookHistory_iv.setTag(position);
        holder.snapshot_tv.setTag(position);
        holder.works_tv.setTag(position);
        holder.analytics_tv.setTag(position);

        holder.workName_tv.setOnClickListener(this);
        holder.watchlist_iv.setOnClickListener(this);
        //    holder.mbookHistory_iv.setOnClickListener(this);
        holder.snapshot_tv.setOnClickListener(this);
        holder.works_tv.setOnClickListener(this);
        holder.analytics_tv.setOnClickListener(this);

        return convertView;
    }

    static class ViewHolder {
        private TextView workName_tv, snapshot_tv, works_tv, win_tv, mainCategory_tv,
                status_tv, progress_tv, analytics_tv, ward_tv;
        private ImageView watchlist_iv;
        private TextView retender_significance_icon_tv;

    }

    @Override
    public void onClick(final View v) {
        final WorksListEntity entity = worksList.get((Integer) v.getTag());
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("win_code", entity.getWinCode());
        bundle.putString("work_name", entity.getSubject());

        if (entity.isRetenderedWork()) {
            bundle.putBoolean("is_active_work", entity.isLatestRetenderedWork());
        } else {
            bundle.putBoolean("is_active_work", true);
        }
        switch (v.getId()) {
            case R.id.watchlist_iv:
              /*  v.setEnabled(false);
                if (entity.isAddedToWatchlist()) {
                    onModifyWatchlistListener.onModifyWatchlist(entity.getWinCode(), DBUtils.REMOVE_FROM_WATCHLIST, new TaskComplete() {
                        @Override
                        public void onComplete() {
                            v.setEnabled(true);
                        }
                    });
                } else {
                    onModifyWatchlistListener.onModifyWatchlist(entity.getWinCode(), DBUtils.ADD_TO_WATCHLIST, new TaskComplete() {
                        @Override
                        public void onComplete() {
                            v.setEnabled(true);
                        }
                    });
                }*/

                if (entity.isAddedToWatchlist()) {
                    AlertDialog.Builder dialog = new AlertDialog.Builder(context);
                    dialog.setMessage(context.getString(R.string.watchlist_alert_remove));
                    dialog.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            onModifyWatchlistListener.onModifyWatchlist(entity.getWinCode(), DBUtils.REMOVE_FROM_WATCHLIST, new TaskComplete() {
                                @Override
                                public void onComplete() {
                                    v.setEnabled(true);
                                }
                            });
                            dialog.dismiss();
                        }
                    });
                    dialog.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                            v.setEnabled(true);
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
                                    v.setEnabled(true);
                                }
                            });
                            dialog.dismiss();
                        }
                    });
                    dialog.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                            v.setEnabled(true);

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
                fragment = new FragmentAnalyticsTabParent();
                break;

            case R.id.work_name_tv:
                Utils.showContentDialog(context, entity.getSubject());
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
                        || entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText)
                       /* || entity.getDistrict().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getVillage().toLowerCase(Locale.getDefault()).contains(searchText)
                        || entity.getMandal().toLowerCase(Locale.getDefault()).contains(searchText)*/) {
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

    private void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {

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


            if (filter.get(FilterFragment.STATUS) != null) {
                statusId = filter.get(FilterFragment.STATUS);
            }
            if (filter.get(FilterFragment.WORK_TYPE) != null) {
                workType = filter.get(FilterFragment.WORK_TYPE);
            }



            List<WorksListEntity> tempWorkList = new ArrayList<>();
            for (WorksListEntity entity : worksList) {
               /* if ((workType.size() == 0 && statusId.contains(entity.getStatusId() + ""))
                        || (statusId.size() == 0 && workType.contains(entity.getMainCategory()))
                        || (statusId.contains(entity.getStatusId() + "")) && workType.contains(entity.getMainCategory())) {
                    tempWorkList.add(entity);
                }*/

                if ((workType.size() == 0 || workType.contains(entity.getMainCategory())) &&
                        (statusId.size() == 0 || statusId.contains(entity.getStatusId() + "")) /* &&
                        (district.size() == 0 || district.contains(entity.getDistrict()))*/) {
                    tempWorkList.add(entity);
                }
            }
            worksList.clear();
            worksList.addAll(tempWorkList);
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

}
