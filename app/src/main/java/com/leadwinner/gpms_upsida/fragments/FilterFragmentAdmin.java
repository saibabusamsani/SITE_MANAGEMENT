package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.MainCategoryDaoRoom;
import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.WardDaoSync;
import com.leadwinner.gpms_upsida.dao.entity.WardEntity;
import com.leadwinner.gpms_upsida.utils.SPHelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Created by Lopamudra on 22/12/2017.
 */
public class FilterFragmentAdmin extends Fragment implements View.OnClickListener {

    private Context context;
    private LayoutInflater inflater;
    private LinearLayout filterLayout_ll, filterLayoutHeader_ll;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private Fragment currentFragment;
    private LinearLayout.LayoutParams headerParams;

    public static final String WORK_TYPE = "workType";
    public static final String STATUS = "status";
    public static final String DISTRICT = "district";
    public static final String WARD = "ward";



    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((MainActivity) getActivity()).isFilterView = true;
        if (currentFragment != null) {
            getActivity().getFragmentManager().popBackStack();
        }
    }

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.filter_layout, null);
        context = getActivity();
        this.inflater = inflater;

        filterLayout_ll = (LinearLayout) rootView.findViewById(R.id.filters_ll);
        filterLayoutHeader_ll = (LinearLayout) rootView.findViewById(R.id.filter_headers_ll);
        Button applyFilter_btn = (Button) rootView.findViewById(R.id.apply_filter);
        Button cancel_btn = (Button) rootView.findViewById(R.id.cancel);

        applyFilter_btn.setOnClickListener(this);
        cancel_btn.setOnClickListener(this);

        headerParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        headerParams.setMargins(30, 10, 0, 10);

        createFilter();

        return rootView;
    }

    private void createFilter() {
        if (currentFragment instanceof WorksListAdminFragment) {
            filteredData = ((WorksListAdminFragment) currentFragment).getFilteredData();
            createWorksListFilter();
        } else if (currentFragment instanceof WatchlistAdminFragment) {
            filteredData = ((WatchlistAdminFragment) currentFragment).getFilteredData();
            createWorksListFilter();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        ((MainActivity) requireActivity()).toolbar.getMenu().clear();
    }

    @Override
    public void onStop() {
        super.onStop();
        String from = SPHelper.getSP(getActivity(), "menu_worklist");
        if(from.equals("0")){
            ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.works_menu_admin);
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.apply_filter:
                changeFilterIcon(R.drawable.ic_filter_applied);
                applyFilter();
                break;
            case R.id.cancel:
                changeFilterIcon(R.drawable.ic_filter);
                clearFilter();
                break;
        }
    }

    private void applyFilter() {
        boolean optionSelected = false;

        for (String key : filteredData.keySet()) {

            if (filteredData.get(key) != null && filteredData.get(key).size() != 0) {
                optionSelected = true;
                break;
            }
        }

        if (!optionSelected) {
            Toast.makeText(context, getString(R.string.filter_no_selection), Toast.LENGTH_LONG).show();
            return;
        }

        ((MainActivity) getActivity()).isFilterApplied = true;
        if (currentFragment instanceof WorksListAdminFragment ) {
            ((WorksListAdminFragment)currentFragment).applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        } else if (currentFragment instanceof WatchlistAdminFragment ) {
            ((WatchlistAdminFragment) currentFragment).applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        }

    }


    private void createWorksListFilter() {
        LinearLayout statusFilterHeaderItem = createWorksFilter();
        statusFilterHeaderItem.setTag("0");
        statusFilterHeaderItem.performClick();

        LinearLayout workTypeFilterHeaderItem = createWorkTypeFilter();
        workTypeFilterHeaderItem.setTag("1");

     /*   LinearLayout wardFilterHeaderItem = createWardsFilter();
        wardFilterHeaderItem.setTag("2");
*/
    }


    private LinearLayout createWardsFilter() {
        final LinearLayout wardFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        wardFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        wardFilterHeaderItem.setLayoutParams(headerParams);
        LinearLayout wardFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView wardFilterImage = (ImageView) wardFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView wardFilterTitle = (TextView) wardFilterHeaderItem.findViewById(R.id.filter_title_tv);

        wardFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_type));
        wardFilterTitle.setText(getString(R.string.division));

        final LinearLayout wardRadioGroup = (LinearLayout) wardFilterItem.findViewById(R.id.filter_items_rg);
        final List<WardEntity> wardArray;
//        wardArray = WardDAO.loadAllWards(context.getContentResolver());
        wardArray= WardDaoSync.loadAllWardList(context);
        CheckBox wardOption;

        wardFilterHeaderItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterItemClick(Integer.parseInt(v.getTag().toString()));
            }
        });

        ArrayList<String> ward = null;
        if (filteredData.get(WARD) != null) {
            ward = filteredData.get(WARD);
        } else {
            filteredData.put(WARD, new ArrayList<String>());
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(15, 5, 0, 5);
        for (int i = 0; i < wardArray.size(); i++) {
            wardOption = new CheckBox(context);
            wardOption.setGravity(Gravity.CENTER_VERTICAL);
            wardOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
            wardOption.setText(wardArray.get(i).getWardName());
            if (Build.VERSION.SDK_INT < 23) {
                wardOption.setTextAppearance(context, android.R.style.TextAppearance_Medium);
            } else {
                wardOption.setTextAppearance(android.R.style.TextAppearance_Medium);
            }
            wardOption.setPadding(20, 0, 0, 0);
            wardOption.setTextColor(getResources().getColor(R.color.white));
            wardOption.setId(i);
            wardOption.setLayoutParams(params);

            wardRadioGroup.addView(wardOption);

            if (ward != null && ward.contains(wardOption.getText().toString())) {
                wardOption.setChecked(true);
                wardOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
            }

            wardOption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    ArrayList<String> statusList = filteredData.get(WARD);
                    if (isChecked) {
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
                        statusList.add(((CheckBox) buttonView).getText().toString());
                    } else {
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                        statusList.remove(((CheckBox) buttonView).getText().toString());
                    }
                }
            });

        }

        filterLayoutHeader_ll.addView(wardFilterHeaderItem);
        filterLayout_ll.addView(wardFilterItem);
        return wardFilterHeaderItem;
    }


    private LinearLayout createWorksFilter() {
        final LinearLayout statusFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        statusFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        statusFilterHeaderItem.setLayoutParams(headerParams);

        LinearLayout statusFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView statusFilterImage = (ImageView) statusFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView statusFilterTitle = (TextView) statusFilterHeaderItem.findViewById(R.id.filter_title_tv);

        statusFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_status));
        statusFilterTitle.setText(getString(R.string.status_filter));

        final LinearLayout statusRadioGroup = (LinearLayout) statusFilterItem.findViewById(R.id.filter_items_rg);
        final String[] statusArray = context.getResources().getStringArray(R.array.work_status_new);
        final List<String> statusList = Arrays.asList(statusArray);
        CheckBox statusOption;

        statusFilterHeaderItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterItemClick(Integer.parseInt(v.getTag().toString()));
            }
        });

        ArrayList<String> statusId = null;
        if (filteredData.get(STATUS) != null) {
            statusId = filteredData.get(STATUS);
        } else {
            filteredData.put(STATUS, new ArrayList<String>());
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(15, 5, 0, 5);
        for (int i = 0; i < statusList.size(); i++) {
            statusOption = new CheckBox(context);
            statusOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
            statusOption.setText(statusList.get(i));
            if (Build.VERSION.SDK_INT < 23) {
                statusOption.setTextAppearance(context, android.R.style.TextAppearance_Medium);
            } else {
                statusOption.setTextAppearance(android.R.style.TextAppearance_Medium);
            }
            statusOption.setPadding(20, 0, 0, 0);
            statusOption.setTextColor(getResources().getColor(R.color.white));
            statusOption.setId(i + 1);
            statusOption.setLayoutParams(params);

            statusRadioGroup.addView(statusOption);

            if (statusId != null && statusId.contains(statusOption.getText().toString())) {
                statusOption.setChecked(true);
                statusOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
            }

            statusOption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    ArrayList<String> status = filteredData.get(STATUS);
                    if (isChecked) {
                        status.add(buttonView.getText().toString());
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
                    } else {
                        status.remove(buttonView.getText().toString());
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                    }
                }
            });
        }

        filterLayoutHeader_ll.addView(statusFilterHeaderItem);
        filterLayout_ll.addView(statusFilterItem);

        return statusFilterHeaderItem;
    }

    private LinearLayout createWorkTypeFilter() {
        final LinearLayout workFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        workFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        workFilterHeaderItem.setLayoutParams(headerParams);
        LinearLayout workTypeFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView workTypeFilterImage = (ImageView) workFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView workTypeFilterTitle = (TextView) workFilterHeaderItem.findViewById(R.id.filter_title_tv);

        workTypeFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_type));
        workTypeFilterTitle.setText(getString(R.string.main_category));

        final LinearLayout workTypeRadioGroup = (LinearLayout) workTypeFilterItem.findViewById(R.id.filter_items_rg);
//        final List<MainCategoryEntity> workTypeArray = MainCategoryDAO.loadAllMainCategories(context.getContentResolver());
        final List<MainCategoryEntity> workTypeArray = MainCategoryDaoRoom.loadAllMainCategories(context);
        CheckBox workTypeOption;

        workFilterHeaderItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterItemClick(Integer.parseInt(v.getTag().toString()));
            }
        });

        ArrayList<String> workType = null;
        if (filteredData.get(WORK_TYPE) != null) {
            workType = filteredData.get(WORK_TYPE);
        } else {
            filteredData.put(WORK_TYPE, new ArrayList<String>());
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(15, 5, 0, 5);
        for (int i = 0; i < workTypeArray.size(); i++) {
            workTypeOption = new CheckBox(context);
            workTypeOption.setGravity(Gravity.CENTER_VERTICAL);
            workTypeOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
            workTypeOption.setText(workTypeArray.get(i).getName());
            if (Build.VERSION.SDK_INT < 23) {
                workTypeOption.setTextAppearance(context, android.R.style.TextAppearance_Medium);
            } else {
                workTypeOption.setTextAppearance(android.R.style.TextAppearance_Medium);
            }
            workTypeOption.setPadding(20, 0, 0, 0);
            workTypeOption.setTextColor(getResources().getColor(R.color.white));
            workTypeOption.setId(i);
            workTypeOption.setLayoutParams(params);

            workTypeRadioGroup.addView(workTypeOption);

            if (workType != null && workType.contains(workTypeOption.getText().toString())) {
                workTypeOption.setChecked(true);
                workTypeOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
            }

            workTypeOption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    ArrayList<String> statusList = filteredData.get(WORK_TYPE);
                    if (isChecked) {
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
                        statusList.add(buttonView.getText().toString());
                    } else {
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                        statusList.remove(buttonView.getText().toString());
                    }
                }
            });

        }

        filterLayoutHeader_ll.addView(workFilterHeaderItem);
        filterLayout_ll.addView(workTypeFilterItem);
        return workFilterHeaderItem;
    }

    public void setCurrentFragment(Fragment currentFragment) {
        this.currentFragment = currentFragment;
    }

    /**
     * This method is useful for changing the filter icon according to condition
     */
    private void changeFilterIcon(int filterIcon) {
        MenuItem filter = ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.filter);

        if (filter != null) {
            filter.setIcon(filterIcon);
        }
    }


    private void clearFilter() {
        ((MainActivity) getActivity()).isFilterApplied = false;
        for (int i = 0; i < filterLayout_ll.getChildCount(); i++) {
            LinearLayout itemLayout = (LinearLayout) filterLayout_ll.getChildAt(i);
            LinearLayout optionsLayout = (LinearLayout) itemLayout.findViewById(R.id.filter_items_rg);
            for (int j = 0; j < optionsLayout.getChildCount(); j++) {
                ((CheckBox) optionsLayout.getChildAt(j)).setChecked(false);
            }
        }
        Iterator it = filteredData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, ArrayList<String>> pair = (Map.Entry) it.next();
            pair.getValue().clear();
        }

        if (currentFragment instanceof WorksListAdminFragment ) {
            ((WorksListAdminFragment)currentFragment).applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();

        } else if (currentFragment instanceof WatchlistAdminFragment ) {
            ((WatchlistAdminFragment) currentFragment).applyFilter(filteredData);
        }
    }

    /**
     * This method will handle the hide/show and UI change when the filter is selected.
     *
     * @param position
     */
    private void filterItemClick(int position) {
        int noOfFilters = filterLayoutHeader_ll.getChildCount();

        for (int i = 0; i < noOfFilters; i++) {
            LinearLayout headerLayout = (LinearLayout) filterLayoutHeader_ll.getChildAt(i);
            LinearLayout itemsLayout = (LinearLayout) filterLayout_ll.getChildAt(i);

            if (i != position) {
                headerLayout.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
                itemsLayout.setVisibility(View.GONE);
                continue;
            }

            headerLayout.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_selected_bg));
            itemsLayout.setVisibility(View.VISIBLE);
        }
    }

}

