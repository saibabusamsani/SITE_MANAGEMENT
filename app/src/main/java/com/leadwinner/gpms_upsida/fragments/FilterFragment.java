package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.MainCategoryDaoRoom;
import com.leadwinner.gpms_upsida.dao.ModeOfAllotmentDAO;
import com.leadwinner.gpms_upsida.dao.SchemesDAO;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ModeOfAllotmentEntity;
import com.leadwinner.gpms_upsida.dao.entity.SchemesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.SetupAreasEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.dao.entity.WardDaoSync;
import com.leadwinner.gpms_upsida.dao.entity.WardEntity;
import com.leadwinner.gpms_upsida.models.AreaHierarchyUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.CustomComponent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by user1 on 9/28/2016.
 */
public class FilterFragment extends Fragment implements View.OnClickListener {

    private Context context;
    private LayoutInflater inflater;
    private LinearLayout filterLayout_ll, filterLayoutHeader_ll;
    private LinkedHashMap<String, ArrayList<String>> filteredData;
    private Fragment currentFragment;
    private LinearLayout.LayoutParams headerParams;
    private LoginResponseEntity loginDetails;
    public static final String MODEOFALLOTMENT="mode_of_alloment";
    public static final String WORK_TYPE = "workType";
    public static String WARD = "ward";
    public static String AREA_KEY = "area_key";
    public static String AREA_VALUE = "area_value";
    public static final String STATUS = "status";
    public static final String ULB = "ulb";
    public static final String DISTRICT = "district";
    public static final String SCHEME = "scheme";
    public static final String RECEIVER = "receiver";
    ArrayList<SetupAreasEntity> areaslist;
     List<SetupAreasEntity> areasEntities;
     int selectedAreaId=0;
    public  String  selectedAreaKey="";
    public  String  selectedAreaValue="";
    ArrayList<ArrayList<String>> areaDropdownList =new ArrayList<>();
    ArrayList<ArrayList<Integer>> areaDropdownListids =new ArrayList<>();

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
        WARD = SPHelper.getSP(context,"wardLableName");
        filterLayout_ll = (LinearLayout) rootView.findViewById(R.id.filters_ll);
        filterLayoutHeader_ll = (LinearLayout) rootView.findViewById(R.id.filter_headers_ll);
        Button applyFilter_btn = (Button) rootView.findViewById(R.id.apply_filter);
        Button cancel_btn = (Button) rootView.findViewById(R.id.cancel);

        applyFilter_btn.setOnClickListener(this);
        cancel_btn.setOnClickListener(this);
        headerParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        headerParams.setMargins(30, 10, 0, 10);
        loginDetails = Utils.getLoginDetails(context);

        createFilter();

        return rootView;
    }

    private void createFilter() {
        if (currentFragment instanceof WorksListFragment) {
            filteredData = ((WorksListFragment) currentFragment).getFilteredData();
            createWorksListFilter();
        } else if (currentFragment instanceof WatchlistFragment) {
            filteredData = ((WatchlistFragment) currentFragment).getFilteredData();
            createWorksListFilter();
        } else if (currentFragment instanceof LineEstimationsListFragment) {
            filteredData = ((LineEstimationsListFragment) currentFragment).getFilteredData();
            String user = SPHelper.getSP(context, "User");
            if (user.equals("MA")) {
                createLineEstimationsFilterWithWards();
            } else {
                createLineEstimationsFilter();
            }

        } else if (currentFragment instanceof DetailedEstimatesListFragment) {
            filteredData = ((DetailedEstimatesListFragment) currentFragment).getFilteredData();
            String user = SPHelper.getSP(context, "User");
            if (user.equals("MA")) {
                createDetailEstimationsFilterWithWards();
            } else {
                createDetailEstimationsFilter();
            }

        } else if (currentFragment instanceof ProcurementsListFragment) {
            filteredData = ((ProcurementsListFragment) currentFragment).getFilteredData();
            createProcurementsFilter();
        } else if (currentFragment instanceof ULBAnalyticsWorkInfoFragment) {
            filteredData = ((ULBAnalyticsWorkInfoFragment) currentFragment).getFilteredData();
            createAnalyticsWorkInfoFilter();
        } else if (currentFragment instanceof ULBAnalyticsMBInfoFragment) {
            filteredData = ((ULBAnalyticsMBInfoFragment) currentFragment).getFilteredData();
            createAnalyticsMbookInfoFilter();
        }else if (currentFragment instanceof LOAGenerateListFragment) {
            filteredData = ((LOAGenerateListFragment) currentFragment).getFilteredData();
            createProcurementsFilter();
        }else if (currentFragment instanceof LOAIssuedListFragment) {
            filteredData = ((LOAIssuedListFragment) currentFragment).getFilteredData();
            createProcurementsFilter();
        }else if (currentFragment instanceof LOAVerifyIssuedListFragment) {
            filteredData = ((LOAVerifyIssuedListFragment) currentFragment).getFilteredData();
            createProcurementsFilter();
        }else if (currentFragment instanceof AllWorkStagesFragment) {
            filteredData = ((AllWorkStagesFragment) currentFragment).getFilteredData();
            createAllWorkStageListFilter();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
    }

    @Override
    public void onStop() {
        super.onStop();
        String from = SPHelper.getSP(getActivity(), "menu_worklist");
        if (from.equals("0")) {
            ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.works_menu);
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
        try {
            if (context!=null && context instanceof MainActivity) {
                if (((MainActivity) context).getReceiver()!=null)filteredData.get(RECEIVER).add(((MainActivity) context).getReceiver());
                Log.w(RECEIVER,filteredData.toString());
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }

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
        if (currentFragment instanceof WorksListFragment && ((WorksListFragment) currentFragment).adapter != null) {
            ((WorksListFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        } else if (currentFragment instanceof WatchlistFragment && ((WatchlistFragment) currentFragment).adapter != null) {
            ((WatchlistFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        } else if (currentFragment instanceof LineEstimationsListFragment && ((LineEstimationsListFragment) currentFragment).adapter != null) {
            ((LineEstimationsListFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        } else if (currentFragment instanceof DetailedEstimatesListFragment && ((DetailedEstimatesListFragment) currentFragment).adapter != null) {
            ((DetailedEstimatesListFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        } else if (currentFragment instanceof ProcurementsListFragment && ((ProcurementsListFragment) currentFragment).adapter != null) {
            ((ProcurementsListFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        } else if (currentFragment instanceof ULBAnalyticsWorkInfoFragment && ((ULBAnalyticsWorkInfoFragment) currentFragment).adapter != null) {
            ((ULBAnalyticsWorkInfoFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        } else if (currentFragment instanceof ULBAnalyticsMBInfoFragment && ((ULBAnalyticsMBInfoFragment) currentFragment).adapter != null) {
            ((ULBAnalyticsMBInfoFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        }else if (currentFragment instanceof LOAGenerateListFragment && ((LOAGenerateListFragment) currentFragment).adapter != null) {
            ((LOAGenerateListFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        }else if (currentFragment instanceof LOAIssuedListFragment && ((LOAIssuedListFragment) currentFragment).adapter != null) {
            ((LOAIssuedListFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        }else if (currentFragment instanceof LOAVerifyIssuedListFragment && ((LOAVerifyIssuedListFragment) currentFragment).adapter != null) {
            ((LOAVerifyIssuedListFragment) currentFragment).adapter.applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        }else if (currentFragment instanceof AllWorkStagesFragment ) {

            ((AllWorkStagesFragment) currentFragment).applyFilter(filteredData);
            getActivity().getSupportFragmentManager().popBackStack();
        }
    }


    private void createWorksListFilter() {
        LinearLayout statusFilterHeaderItem = createWorksFilter();
        statusFilterHeaderItem.setTag("0");
        statusFilterHeaderItem.performClick();

        LinearLayout workTypeFilterHeaderItem = createWorkTypeFilter();
        workTypeFilterHeaderItem.setTag("1");

        LinearLayout wardFilterHeaderItem =createWardStageFilter(2);
        wardFilterHeaderItem.setTag("2");
        LinearLayout modeOfAllotmentItem = createModeOfAllotmentFilter();
        modeOfAllotmentItem.setTag("3");

    }

    private void createAllWorkStageListFilter() {
        LinearLayout statusFilterHeaderItem = createWorkStageFilter();
        statusFilterHeaderItem.setTag("0");
        statusFilterHeaderItem.performClick();

        LinearLayout workTypeFilterHeaderItem = createWorkTypeStageFilter();
        workTypeFilterHeaderItem.setTag("1");

        LinearLayout wardFilterHeaderItem = createWardStageFilter(1);
        wardFilterHeaderItem.setTag("2");

        LinearLayout schemeFilterHeaderItem = createSchemeStageFilter();
        schemeFilterHeaderItem.setTag("3");
        LinearLayout receiverFilterHeaderItem = createRecieverFilter();
        receiverFilterHeaderItem.setTag("4");


    }

    private void createLineEstimationsFilter() {
        LinearLayout workTypeFilterHeaderItem = createWorkTypeFilter();
        workTypeFilterHeaderItem.setTag("0");
        workTypeFilterHeaderItem.performClick();

        //we should have ULB ID to view wards list in filter.
        //For super admin we are not showing wards filter
       /* if(!loginDetails.isSuperAdmin()) {
            LinearLayout wardFilterHeaderItem = createWardsFilter();
            wardFilterHeaderItem.setTag("1");
        }*/


       /* LinearLayout ulbFilterHeaderItem = createUlbFilter();
        ulbFilterHeaderItem.setTag("1");*/
    }

    private void createLineEstimationsFilterWithWards() {
        LinearLayout workTypeFilterHeaderItem = createWorkTypeFilter();
        workTypeFilterHeaderItem.setTag("0");
        workTypeFilterHeaderItem.performClick();

      /*  if(!loginDetails.isSuperAdmin()) {
            LinearLayout wardFilterHeaderItem = createWardsFilter();
            wardFilterHeaderItem.setTag("1");
        }*/

    }

    private void createDetailEstimationsFilter() {
        LinearLayout workTypeFilterHeaderItem = createWorkTypeFilter();
        workTypeFilterHeaderItem.setTag("0");
        workTypeFilterHeaderItem.performClick();

        //we should have ULB ID to view wards list in filter.
        //For super admin we are not showing wards filter
      /*  if(!loginDetails.isSuperAdmin()) {
            LinearLayout wardFilterHeaderItem = createWardsFilter();
            wardFilterHeaderItem.setTag("1");
        }*/

        /*LinearLayout ulbFilterHeaderItem = createUlbFilter();
        ulbFilterHeaderItem.setTag("1");*/
    }

    private void createDetailEstimationsFilterWithWards() {
        LinearLayout workTypeFilterHeaderItem = createWorkTypeFilter();
        workTypeFilterHeaderItem.setTag("0");
        workTypeFilterHeaderItem.performClick();

        //we should have ULB ID to view wards list in filter.
        //For super admin we are not showing wards filter
      /*  if(!loginDetails.isSuperAdmin()) {
            LinearLayout wardFilterHeaderItem = createWardsFilter();
            wardFilterHeaderItem.setTag("1");
        }
*/
    }

    private void createProcurementsFilter() {
        LinearLayout workTypeFilterHeaderItem = createWorkTypeFilter();
        workTypeFilterHeaderItem.setTag("0");
        workTypeFilterHeaderItem.performClick();

      /*  LinearLayout wardFilterHeaderItem = createWardsFilter();
        wardFilterHeaderItem.setTag("1");*/
    }

    private void createAnalyticsWorkInfoFilter() {
        LinearLayout workTypeFilterHeaderItem = createWorkTypeFilter();
        workTypeFilterHeaderItem.setTag("0");
        workTypeFilterHeaderItem.performClick();

        LinearLayout wardFilterHeaderItem = createWardsFilter();
        wardFilterHeaderItem.setTag("1");
    }


    private void createAnalyticsMbookInfoFilter() {
     /*   LinearLayout wardFilterHeaderItem = createWardsFilter();
        wardFilterHeaderItem.setTag("0");
        wardFilterHeaderItem.performClick();*/

        LinearLayout statusFilterHeaderItem = createWorksFilter();
        statusFilterHeaderItem.setTag("1");
        statusFilterHeaderItem.performClick();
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
    // Mode of Allotment method Creation
    private LinearLayout createModeOfAllotmentFilter() {
        final LinearLayout modeOfAllotmentFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        modeOfAllotmentFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        modeOfAllotmentFilterHeaderItem.setLayoutParams(headerParams);

        LinearLayout statusFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView statusFilterImage = (ImageView) modeOfAllotmentFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView statusFilterTitle = (TextView) modeOfAllotmentFilterHeaderItem.findViewById(R.id.filter_title_tv);

        statusFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_type));
        statusFilterTitle.setText(getString(R.string.modeofAllotment));
        final LinearLayout statusRadioGroup = (LinearLayout) statusFilterItem.findViewById(R.id.filter_items_rg);
        //  final String[] statusArray = context.getResources().getStringArray(R.array.Mode_of_Allotment);
        final List<ModeOfAllotmentEntity> modeOfAllotmentList = ModeOfAllotmentDAO.loadAllModeOfAllotmentEntity(context);
        CheckBox statusOption;

        modeOfAllotmentFilterHeaderItem.setOnClickListener(v -> filterItemClick(Integer.parseInt(v.getTag().toString())));

        ArrayList<String> modeOfAllotment = null;
        if (filteredData.get(MODEOFALLOTMENT) != null) {
            modeOfAllotment = filteredData.get(MODEOFALLOTMENT);
        } else {
            filteredData.put(MODEOFALLOTMENT, new ArrayList<String>());
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(15, 5, 0, 5);
        for (int i = 0; i < modeOfAllotmentList.size(); i++) {
            statusOption = new CheckBox(context);
            statusOption.setGravity(Gravity.CENTER_VERTICAL);
            statusOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
            statusOption.setText(modeOfAllotmentList.get(i).getName());
            if (Build.VERSION.SDK_INT < 23) {
                statusOption.setTextAppearance(context, android.R.style.TextAppearance_Medium);
            } else {
                statusOption.setTextAppearance(android.R.style.TextAppearance_Medium);
            }
            statusOption.setPadding(20, 0, 0, 0);
            statusOption.setTextColor(getResources().getColor(R.color.white));
            statusOption.setId(i);
            statusOption.setLayoutParams(params);

            statusRadioGroup.addView(statusOption);

            if (modeOfAllotment != null && modeOfAllotment.contains(statusOption.getText().toString())) {
                statusOption.setChecked(true);
                statusOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
            }

            statusOption.setOnCheckedChangeListener((buttonView, isChecked) -> {
                ArrayList<String> statusList = filteredData.get(MODEOFALLOTMENT);
                if (isChecked) {
                    buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
                    assert statusList != null;
                    statusList.add(buttonView.getText().toString());
                } else {
                    buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                    assert statusList != null;
                    statusList.remove(buttonView.getText().toString());
                }
            });

        }


        filterLayoutHeader_ll.addView(modeOfAllotmentFilterHeaderItem);
        filterLayout_ll.addView(statusFilterItem);

        return modeOfAllotmentFilterHeaderItem;
    }



    private LinearLayout createUlbFilter() {
        final LinearLayout ulbFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        ulbFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        ulbFilterHeaderItem.setLayoutParams(headerParams);
        LinearLayout ulbFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView ulbFilterImage = (ImageView) ulbFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView ulbFilterTitle = (TextView) ulbFilterHeaderItem.findViewById(R.id.filter_title_tv);

        ulbFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_type));
        ulbFilterTitle.setText(getString(R.string.ulb));

        final LinearLayout ulbRadioGroup = (LinearLayout) ulbFilterItem.findViewById(R.id.filter_items_rg);
        ContentResolver resolver = context.getContentResolver();
//        Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_ULB, null, null, null, null);

        final List<ULBEntity> ulbArray = ULBDAO.loadAllULBs(context);
        CheckBox ulbOption;

        ulbFilterHeaderItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterItemClick(Integer.parseInt(v.getTag().toString()));
            }
        });

        ArrayList<String> ulb = null;
        if (filteredData.get(ULB) != null) {
            ulb = filteredData.get(ULB);
        } else {
            filteredData.put(ULB, new ArrayList<String>());
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(15, 5, 0, 5);
        for (int i = 0; i < ulbArray.size(); i++) {
            ulbOption = new CheckBox(context);
            ulbOption.setGravity(Gravity.CENTER_VERTICAL);
            ulbOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
            ulbOption.setText(ulbArray.get(i).getUlbName());
            if (Build.VERSION.SDK_INT < 23) {
                ulbOption.setTextAppearance(context, android.R.style.TextAppearance_Medium);
            } else {
                ulbOption.setTextAppearance(android.R.style.TextAppearance_Medium);
            }
            ulbOption.setPadding(20, 0, 0, 0);
            ulbOption.setTextColor(getResources().getColor(R.color.white));
            ulbOption.setId(i);
            ulbOption.setLayoutParams(params);

            ulbRadioGroup.addView(ulbOption);

            if (ulb != null && ulb.contains(ulbOption.getText().toString())) {
                ulbOption.setChecked(true);
                ulbOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
            }

            ulbOption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    ArrayList<String> statusList = filteredData.get(ULB);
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

        filterLayoutHeader_ll.addView(ulbFilterHeaderItem);
        filterLayout_ll.addView(ulbFilterItem);
        return ulbFilterHeaderItem;
    }

    private LinearLayout createWardsFilter() {
        final LinearLayout wardFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        wardFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        wardFilterHeaderItem.setLayoutParams(headerParams);
        LinearLayout wardFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView wardFilterImage = (ImageView) wardFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView wardFilterTitle = (TextView) wardFilterHeaderItem.findViewById(R.id.filter_title_tv);

        wardFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_type));
        wardFilterTitle.setText(""+SPHelper.getSP(context, "wardLableName"));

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


    private LinearLayout createWardStageFilter(final int type) {
        final LinearLayout wardFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        wardFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        wardFilterHeaderItem.setLayoutParams(headerParams);
        LinearLayout wardFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView wardFilterImage = (ImageView) wardFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView wardFilterTitle = (TextView) wardFilterHeaderItem.findViewById(R.id.filter_title_tv);

        wardFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_type));
        wardFilterTitle.setText("Area");//+SPHelper.getSP(context, "wardLableName")

        final LinearLayout wardRadioGroup = (LinearLayout) wardFilterItem.findViewById(R.id.filter_items_rg);
        final List<WardEntity> wardArray;





        final Spinner spinner =new Spinner(context);
        LinearLayout.LayoutParams layoutParams=new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,LinearLayout.LayoutParams.WRAP_CONTENT);
        layoutParams.setMargins(25, 25, 25, 5);
        spinner.setLayoutParams(layoutParams);
        spinner.setBackgroundColor(Color.WHITE);

        wardRadioGroup.addView(spinner);


//        wardArray = WardDAO.loadAllWards(context.getContentResolver());
        wardArray=WardDaoSync.loadAllWardList(context);
        CheckBox wardOption;

        wardFilterHeaderItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              //  wardRadioGroup.removeAllViewsInLayout();
                getAreaData(spinner,wardRadioGroup,type);
                filterItemClick(Integer.parseInt(v.getTag().toString()));


            }
        });

        ArrayList<String> ward = null;
        if (filteredData.get(WARD) != null) {
            ward = filteredData.get(WARD);
        } else {
            filteredData.put(WARD, new ArrayList<String>());
        }

        if (filteredData.get(AREA_KEY) != null) {
            ward = filteredData.get(AREA_KEY);
        } else {
            filteredData.put(AREA_KEY, new ArrayList<String>());
        }

        if (filteredData.get(AREA_VALUE) != null) {
            ward = filteredData.get(AREA_VALUE);
        } else {
            filteredData.put(AREA_VALUE, new ArrayList<String>());
        }
/*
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
                    for (int i = 0; i < wardRadioGroup.getChildCount(); i++) {
                        View view=wardRadioGroup.getChildAt(i);
                        CheckBox checkBox=(CheckBox)view.findViewById(i);
                        checkBox.setChecked(false);
                        checkBox.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                    }
                    if (isChecked) {
                        statusList.clear();
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
                        statusList.add(((CheckBox) buttonView).getText().toString());
                    } else {
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                        statusList.remove(((CheckBox) buttonView).getText().toString());
                    }
                }
            });

        }*/
        filterLayoutHeader_ll.addView(wardFilterHeaderItem);
        filterLayout_ll.addView(wardFilterItem);
        return wardFilterHeaderItem;
    }

    private LinearLayout createWorkTypeStageFilter() {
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
                    for (int i = 0; i < workTypeRadioGroup.getChildCount(); i++) {
                        View view=workTypeRadioGroup.getChildAt(i);
                        CheckBox checkBox=(CheckBox)view.findViewById(i);
                        checkBox.setChecked(false);
                        checkBox.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                    }
                    if (isChecked) {
                        statusList.clear();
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

    private LinearLayout createWorkStageFilter() {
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
            statusOption.setId(i);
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
                    for (int i = 0; i < statusRadioGroup.getChildCount(); i++) {
                        View view=statusRadioGroup.getChildAt(i);
                        CheckBox cb=(CheckBox)view.findViewById(i);
                        cb.setChecked(false);
                        cb.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                    }
                    if (isChecked) {
                        status.clear();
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

    private LinearLayout createSchemeStageFilter() {
        final LinearLayout schemeFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        schemeFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        schemeFilterHeaderItem.setLayoutParams(headerParams);
        LinearLayout schemeFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView schemeFilterImage = (ImageView) schemeFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView schemeFilterTitle = (TextView) schemeFilterHeaderItem.findViewById(R.id.filter_title_tv);

        schemeFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_type));
        schemeFilterTitle.setText("Schemes");

        final LinearLayout schemeRadioGroup = (LinearLayout) schemeFilterItem.findViewById(R.id.filter_items_rg);
        final List<SchemesListEntity> schemeList;
        schemeList = SchemesDAO.loadAllSchemes(context);
        CheckBox schemeOption;

        schemeFilterHeaderItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterItemClick(Integer.parseInt(v.getTag().toString()));
            }
        });

        ArrayList<String> scheme = null;
        if (filteredData.get(SCHEME) != null) {
            scheme = filteredData.get(SCHEME);
        } else {
            filteredData.put(SCHEME, new ArrayList<String>());
        }

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(15, 5, 0, 5);
        for (int i = 0; i < schemeList.size(); i++) {
            schemeOption = new CheckBox(context);
            schemeOption.setGravity(Gravity.CENTER_VERTICAL);
            schemeOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
            schemeOption.setText(schemeList.get(i).getName());
            if (Build.VERSION.SDK_INT < 23) {
                schemeOption.setTextAppearance(context, android.R.style.TextAppearance_Medium);
            } else {
                schemeOption.setTextAppearance(android.R.style.TextAppearance_Medium);
            }
            schemeOption.setPadding(20, 0, 0, 0);
            schemeOption.setTextColor(getResources().getColor(R.color.white));
            schemeOption.setId(i);
            schemeOption.setLayoutParams(params);

            schemeRadioGroup.addView(schemeOption);

            if (scheme != null && scheme.contains(schemeList.get(i).getCode())) {
                schemeOption.setChecked(true);
                schemeOption.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
            }

            schemeOption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    ArrayList<String> statusList = filteredData.get(SCHEME);
                    for (int i = 0; i < schemeRadioGroup.getChildCount(); i++) {
                        View view=schemeRadioGroup.getChildAt(i);
                        CheckBox checkBox=(CheckBox)view.findViewById(i);
                        checkBox.setChecked(false);
                        checkBox.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                    }
                    if (isChecked) {
                        statusList.clear();
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_check));
                        statusList.add(schemeList.get(((CheckBox) buttonView).getId()).getCode());
                    } else {
                        buttonView.setButtonDrawable(getResources().getDrawable(R.drawable.ic_checkbox_uncheck));
                        statusList.remove(schemeList.get(((CheckBox) buttonView).getId()).getCode());
                    }
                }
            });

        }

        filterLayoutHeader_ll.addView(schemeFilterHeaderItem);
        filterLayout_ll.addView(schemeFilterItem);
        return schemeFilterHeaderItem;
    }
    private LinearLayout createRecieverFilter() {
        final LinearLayout schemeFilterHeaderItem = (LinearLayout) inflater.inflate(R.layout.filter_header_item, null);
        schemeFilterHeaderItem.setBackgroundDrawable(getResources().getDrawable(R.drawable.circular_not_selected_bg));
        schemeFilterHeaderItem.setLayoutParams(headerParams);
        LinearLayout receiverFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);

        ImageView schemeFilterImage = (ImageView) schemeFilterHeaderItem.findViewById(R.id.filter_iv);
        TextView schemeFilterTitle = (TextView) schemeFilterHeaderItem.findViewById(R.id.filter_title_tv);

        schemeFilterImage.setImageDrawable(getResources().getDrawable(R.drawable.ic_work_type));
        schemeFilterTitle.setText("Receiver");

        final LinearLayout schemeRadioGroup = (LinearLayout) receiverFilterItem.findViewById(R.id.filter_items_rg);
        schemeRadioGroup.setBackgroundColor(Color.WHITE);
        final List<SchemesListEntity> schemeList;

        schemeList = SchemesDAO.loadAllSchemes(context);
        ArrayList<String> receivers = null;
        if (filteredData.get(RECEIVER) != null) {
            receivers = filteredData.get(RECEIVER);
        } else {
            filteredData.put(RECEIVER, new ArrayList<String>());
        }
        schemeFilterHeaderItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterItemClick(Integer.parseInt(v.getTag().toString()));
                schemeRadioGroup.removeAllViews();
                getEmployeesForFilter(context,schemeRadioGroup,null);
            }
        });

        filterLayoutHeader_ll.addView(schemeFilterHeaderItem);
        filterLayout_ll.addView(receiverFilterItem);
        return schemeFilterHeaderItem;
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


    public void clearFilter() {
        ((MainActivity) getActivity()).isFilterApplied = false;
        for (int i = 0; i < filterLayout_ll.getChildCount(); i++) {
            LinearLayout itemLayout = (LinearLayout) filterLayout_ll.getChildAt(i);
            LinearLayout optionsLayout = (LinearLayout) itemLayout.findViewById(R.id.filter_items_rg);
            for (int j = 0; j < optionsLayout.getChildCount(); j++) {
               try {
                   ((CheckBox) optionsLayout.getChildAt(j)).setChecked(false);
               }catch (Exception e)
               {
                   Log.e(Utils.EXCEPTION,e.toString());
               }
            }
            optionsLayout.invalidate();
            itemLayout.invalidate();
        }
        Iterator it = filteredData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, ArrayList<String>> pair = (Map.Entry) it.next();
            pair.getValue().clear();
        }

        if (currentFragment instanceof WorksListFragment && ((WorksListFragment) currentFragment).adapter != null) {
            ((WorksListFragment) currentFragment).adapter.clearFilter();
        } else if (currentFragment instanceof WatchlistFragment && ((WatchlistFragment) currentFragment).adapter != null) {
            ((WatchlistFragment) currentFragment).adapter.clearFilter();
        } else if (currentFragment instanceof LineEstimationsListFragment && ((LineEstimationsListFragment) currentFragment).adapter != null) {
            ((LineEstimationsListFragment) currentFragment).adapter.clearFilter();
        } else if (currentFragment instanceof DetailedEstimatesListFragment && ((DetailedEstimatesListFragment) currentFragment).adapter != null) {
            ((DetailedEstimatesListFragment) currentFragment).adapter.clearFilter();
        } else if (currentFragment instanceof ProcurementsListFragment && ((ProcurementsListFragment) currentFragment).adapter != null) {
            ((ProcurementsListFragment) currentFragment).adapter.clearFilter();
        } else if (currentFragment instanceof ULBAnalyticsWorkInfoFragment && ((ULBAnalyticsWorkInfoFragment) currentFragment).adapter != null) {
            ((ULBAnalyticsWorkInfoFragment) currentFragment).adapter.clearFilter();
        } else if (currentFragment instanceof ULBAnalyticsMBInfoFragment && ((ULBAnalyticsMBInfoFragment) currentFragment).adapter != null) {
            ((ULBAnalyticsMBInfoFragment) currentFragment).adapter.clearFilter();
        } else if (currentFragment instanceof LOAGenerateListFragment && ((LOAGenerateListFragment) currentFragment).adapter != null) {
            ((LOAGenerateListFragment) currentFragment).adapter.clearFilter();
        } else if (currentFragment instanceof LOAIssuedListFragment && ((LOAIssuedListFragment) currentFragment).adapter != null) {
            ((LOAIssuedListFragment) currentFragment).adapter.clearFilter();
        }else if (currentFragment instanceof LOAVerifyIssuedListFragment && ((LOAVerifyIssuedListFragment) currentFragment).adapter != null) {
            ((LOAVerifyIssuedListFragment) currentFragment).adapter.clearFilter();
        }else if (currentFragment instanceof AllWorkStagesFragment ) {
            filterLayoutHeader_ll.removeAllViews();
            filterLayout_ll.removeAllViews();
            try {
                ((MainActivity)context).setReceiver(null);
            }catch (Exception e){
                e.printStackTrace();
            }
            createFilter();

            ((AllWorkStagesFragment) currentFragment).applyFilter(filteredData);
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

    private void getAreaData(final Spinner spinner, final LinearLayout filterLayout, final int type) {
        APIService apiService = ApiUtils.getAPIService();
//        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.getSchemesList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                //    dialog.dismiss();
                try {
                    if (response.isSuccessful()) {
                        JsonObject jsonObject1 = response.body().getAsJsonObject();
                        JsonArray jsonArray = jsonObject1.getAsJsonArray("areaList");
                         areaslist = new Gson().fromJson(jsonArray, new TypeToken<List<SetupAreasEntity>>() {
                        }.getType());
                        if (areaslist != null)
                        {
                            final ArrayList<String> areaListNames=new ArrayList<>();
                            final ArrayList<Integer> areaListIds=new ArrayList<>();
                           // areaListNames.add("Select")
                            try {

                                areasEntities= AreaHierarchyUtils.getAreaHierarchy(context);
                                areaListNames.add("Select "+ loginDetails.getAreaHierarchy().get(0).getName());


                            for (SetupAreasEntity setupAreasEntity:areaslist)
                            {
                                areaListNames.add(setupAreasEntity.getName());
                                areaListIds.add(setupAreasEntity.getId());
                            }

                                ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                                        context,
                                        android.R.layout.simple_spinner_dropdown_item,
                                        areaListNames
                                );                            spinner.setAdapter(arrayAdapter);
                                spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                    @Override
                                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                                        removeDropdown(0,filterLayout);
                                        if (spinner.getSelectedItemPosition()!=0) {

                                            selectedAreaId = areaListIds.get(spinner.getSelectedItemPosition() - 1);


                                            if (type == 1) {
                                                filteredData.get(WARD).clear();
                                                filteredData.get(WARD).add("" + selectedAreaId);
                                                getfilterData(filterLayout);


                                            }else
                                            {
                                                selectedAreaKey=loginDetails.getAreaHierarchy().get(0).getName();
                                                selectedAreaValue=areaListNames.get(spinner.getSelectedItemPosition());
                                                getfilterDataOffline(filterLayout);
                                            }
                                            getAreaList(areaListIds.get(spinner.getSelectedItemPosition() - 1), filterLayout, type);


                                      }else
                                          {

                                          }
                                    }

                                    @Override
                                    public void onNothingSelected(AdapterView<?> adapterView) {

                                    }
                                });

                            }catch (Exception e)
                            {
                                Log.e(Utils.EXCEPTION,e.toString());
                            }
                        }

                    } else if (response.code() == Utils.UNAUTHORISED) {
                        String msg = "Session expired";
                        try {
                            msg = response.errorBody().string().toString();
                        } catch (Exception e) {
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        Utils.sessionExpired(context, "" + msg);
                    } else {
                        Toast.makeText(context,
                                context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                                .show();
                    }
                }catch (Exception e){
                    Log.e(Utils.EXCEPTION,e.toString());
                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void getAreaList(int areaId, final LinearLayout filterLayout, final int type) {
       // progressDialog = ProgressDialog.show(TermsAndConditions.this, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,"");
        mobileRequestEntity.setAreaId(areaId);
        apiService.getAreaList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {
                Log.w("response", "" + response.toString());
                if (response.isSuccessful()) {
                    if (response.code() == Utils.OK)
                    {
                        JsonObject jsonObject1 = response.body().getAsJsonObject();
                        JsonArray jsonArray = jsonObject1.getAsJsonArray("response");
                        areaslist = new Gson().fromJson(jsonArray, new TypeToken<List<SetupAreasEntity>>() {
                        }.getType());
                        if (areaslist != null&&!areaslist.isEmpty())
                        {

                        final ArrayList<String> areaListNames=new ArrayList<>();
                        final ArrayList<Integer> areaListIds=new ArrayList<>();
                        // areaListNames.add("Select")
                        try {

                            // areasEntities=Utils.getAreaHierarchy(context);
                            //  areaListNames.add("Select "+ areasEntities.get(0).getName());

                            final Spinner spinner =new Spinner(context);
                            LinearLayout.LayoutParams layoutParams=new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,LinearLayout.LayoutParams.WRAP_CONTENT);
                            layoutParams.setMargins(25, 25, 25, 5);
                            spinner.setLayoutParams(layoutParams);
                            spinner.setTag(filterLayout.getChildCount());
                            spinner.setBackgroundColor(Color.WHITE);

                            filterLayout.addView(spinner);
                            areaListNames.add("Select "+ loginDetails.getAreaHierarchy().get(filterLayout.getChildCount()-1).getName());
                            for (SetupAreasEntity setupAreasEntity:areaslist)
                            {
                                areaListNames.add(setupAreasEntity.getName());
                                areaListIds.add(setupAreasEntity.getId());
                            }
                            areaDropdownList.add(areaListNames);
                            areaDropdownListids.add(areaListIds);
                            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                                    context,
                                    android.R.layout.simple_spinner_dropdown_item,
                                    areaListNames
                            );                            spinner.setAdapter(arrayAdapter);
                            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                                @Override
                                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                                 if (spinner.getSelectedItemPosition()!=0)
                                 {
                                     removeDropdown(Integer.parseInt(spinner.getTag().toString()),filterLayout);
                                 //    Log.e("onItemSelected",spinner.getTag().toString()+"   index= " +spinner.getSelectedItemPosition()+" childCount = "+areaDropdownListids.toString()+"  count = "+filterLayout.getChildCount());
                                     try
                                    {
                                        selectedAreaId=areaDropdownListids.get(Integer.parseInt(spinner.getTag().toString())-1).get(spinner.getSelectedItemPosition()-1);


                                        if (type==1)
                                       {
                                           filteredData.get(WARD).clear();
                                           filteredData.get(WARD).add(""+selectedAreaId);
                                           getfilterData(filterLayout);
                                       }else
                                       {

                                              selectedAreaKey=loginDetails.getAreaHierarchy().get(filterLayout.getChildCount()-1).getName();
                                              selectedAreaValue=areaDropdownList.get(Integer.parseInt(spinner.getTag().toString())-1).get(spinner.getSelectedItemPosition());
                                              getfilterDataOffline(filterLayout);


                                       }

                                        getAreaList(areaDropdownListids.get(Integer.parseInt(spinner.getTag().toString())-1).get(spinner.getSelectedItemPosition()-1),filterLayout,type);

                                    }catch (Exception e)
                                    {
                                        Log.e(Utils.EXCEPTION,e.toString());
                                    }
                                 }
                                }

                                @Override
                                public void onNothingSelected(AdapterView<?> adapterView) {

                                }
                            });

                        }catch (Exception e)
                        {
                            Log.e(Utils.EXCEPTION,e.toString());
                        }

                      } else {
                       // Toast.makeText(context, "failed", Toast.LENGTH_SHORT).show();

                    }
                    }
                } else if(response.code()==Utils.UNAUTHORISED){
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    }catch (Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context,""+msg);
                }
            }

            @Override
            public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
                Toast.makeText(context,
                        getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
                Log.w("Http", "" + t.toString());


            }
        });
    }


    public void removeDropdown(int position,LinearLayout filterLayout) {
      //  Log.e("position",filterLayout.getChildCount()+" "+position);
        int size=filterLayout.getChildCount();

        if (position==0)
        {
            for (int i=0;i<size;i++)
            {
                if (i>position)
                {
                  //  Log.e("position",i+" "+position);
                    filterLayout.removeViewAt(size-i);
                    //areaDropdownListids.remove(size-i);
                }

                //Log.e("positionSize",areaDropdownListids.toString()+" "+filterLayout.getChildCount());

            }
            areaDropdownListids.clear();
            filterLayout.invalidate();



        }else
        {

        for (int i=0;i<size;i++)
            {
                if (i>position)
                {
                  //  Log.e("position12",i+" "+position);
                    filterLayout.removeViewAt(filterLayout.getChildCount()-1);
                   areaDropdownListids.remove(areaDropdownListids.size()-1);
                }
               // Log.e("positionSize123",areaDropdownListids.size()+" "+filterLayout.getChildCount());

            }
            filterLayout.invalidate();

        }
        }

        public void getfilterData(LinearLayout filterLayout)
        {
           /* LinearLayout wardFilterItem = (LinearLayout) inflater.inflate(R.layout.filter_item_view, null);
            final LinearLayout wardRadioGroup = (LinearLayout) wardFilterItem.findViewById(R.id.filter_items_rg);
          */
            StringBuilder stringBuilder=new StringBuilder();
            for (int i=0;i< filterLayout.getChildCount();i++)
            {
                Spinner  spinner=(Spinner)filterLayout.getChildAt(i);
                if (spinner.getSelectedItemPosition()!=0)
                {
                 if (i<filterLayout.getChildCount())
                 {
                     stringBuilder.append(spinner.getSelectedItem()).append(" -> ");
                 }
                 else
                 {
                     stringBuilder.append(spinner.getSelectedItem());

                 }
                }
            }
            filteredData.get(WARD).add(1,stringBuilder.toString());

        }
  public void getfilterDataOffline(LinearLayout filterLayout)
        {
            filteredData.get(AREA_KEY).clear();
            filteredData.get(AREA_VALUE).clear();

            filteredData.get(AREA_KEY).add(0,selectedAreaKey);
            filteredData.get(AREA_VALUE).add(0,selectedAreaValue);
            Log.e("FiltrData",selectedAreaKey+" "+selectedAreaValue+"\n"+filteredData.get(AREA_KEY).toString()
                    +"\n"+filteredData.get(AREA_VALUE).toString());

        }

    public static void getEmployeesForFilter(final Context context,LinearLayout receiverLayout,String moduleName) {
        ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));

        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        apiService.getFilterData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", response.body().toString());
                if (dialog!=null&&dialog.isShowing())dialog.dismiss();
                if (response.isSuccessful()) {

                    try {

                        JsonObject jsonObject = response.body().getAsJsonObject().get("response").getAsJsonObject();
                        JsonArray jsonArray = jsonObject.get("employeeFilter").getAsJsonObject().get("designations").getAsJsonArray();
                        JsonArray workApprovalStatuses = jsonObject.get("statusFilter").getAsJsonArray();
                        JsonArray clientFilter = jsonObject.get("clientFilter").getAsJsonArray();
                        if (!jsonArray.isJsonNull()) {
                            List<DropdownDataEntity> dataEntities =new ArrayList<>();
                            for (int i=0;i<jsonArray.size();i++){
                                DropdownDataEntity dropdownDataEntity=new DropdownDataEntity();
                                dropdownDataEntity.setName(jsonArray.get(i).getAsJsonObject().get("employeeName").getAsString());
                                dropdownDataEntity.setDesignationName(jsonArray.get(i).getAsJsonObject().get("name").getAsString());
                                dropdownDataEntity.setCode(jsonArray.get(i).getAsJsonObject().get("employeeDesignationId").getAsString());
                                dataEntities.add(dropdownDataEntity);
                            }
                            CustomComponent.createView(context,(ViewGroup) receiverLayout,false,0,dataEntities,102021,"Please Select Receiver name",new int[]{10,10,10,10},new int[]{10,10,10,10},false);
                            receiverLayout.requestFocus();
                        }



                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {

                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                t.printStackTrace();
                if (dialog!=null&&dialog.isShowing())dialog.dismiss();

            }
        });
    }


}
