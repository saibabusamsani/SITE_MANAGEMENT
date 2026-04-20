package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BOQListAdapter;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerAdapter;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.MBookHierarchyDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneBOQDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneDAO;
import com.leadwinner.gpms_upsida.dao.PartialBOQMeasurementDAONew;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.WorkStageDAO;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MbookHierarchyEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


/**
 * A placeholder fragment containing a simple view.
 */
public class BOQListFragment extends ListFragment implements View.OnClickListener, TextWatcher,
        TextView.OnEditorActionListener {
    TextView selectAll_tv;
    FloatingActionButton filter_fab;
    private View rootView;
    private ProgressBar progressBar;
    private EditText search_et;
    private TextView header_tv;
    private TextView msg_tv;
    private Button proceed_btn;
    private String winCode, workName;
    private Map<Integer, String> selectedBOQMap;
    private Map<Integer, String> aliasNamesOfBoq, boqItemDescriptions, uoms;
    private Map<Integer, String> boqsItemIds;
    private ArrayList<String> initiallySelectedBOQIds;
    private ArrayList<String> initiallySelectedAliasNamesOfBOQ, initiallySelectedItemDescriptions, initiallySelectedUOMs;
    private ArrayList<String> initiallySelectedBOQItemIds;
    private List<BOQEntity> boqList;
    private List<String> boqIdsList;
    private BOQListAdapter adapter;
    private LoginResponseEntity loginResponseEntity;
    private Context context;
    private int index;
    private boolean[] enableEditability;
    private boolean isFromDrafts;
    private boolean isActiveWork;
    private Spinner mbook_hierarchy_list_ap;
    private CheckBox selectAllCheckbox;
    private ListView boqListView;
    private ProgressDialog progressDialog;
    private NestedScrollView nestedScrollView;
    private AppBarLayout app_bar;
    private int offset = 0;
    private int flag_for_fragment = 0;
    private String milestoneNumber = "";


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        context = getActivity();
        rootView = inflater.inflate(R.layout.boq_list, container, false);
        progressBar =  rootView.findViewById(R.id.progress_bar);
        search_et =  rootView.findViewById(R.id.search_et);
        header_tv =  rootView.findViewById(R.id.header_tv);
        TextView wincode_tv =  rootView.findViewById(R.id.wincode_tv);
        TextView workName_tv =  rootView.findViewById(R.id.work_name_tv);
        msg_tv =  rootView.findViewById(R.id.msg_tv);
        proceed_btn =  rootView.findViewById(R.id.proceed_btn);
        boqListView =  rootView.findViewById(android.R.id.list);
        filter_fab =  rootView.findViewById(R.id.filter_fab);
        header_tv.setVisibility(View.VISIBLE);
        mbook_hierarchy_list_ap =  rootView.findViewById(R.id.mbook_hierarchy_list_ap);
        selectAll_tv =  rootView.findViewById(R.id.selectAll_tv);
        selectAllCheckbox =  rootView.findViewById(R.id.selectAllCheckbox);
        nestedScrollView = rootView.findViewById(R.id.nestedScrollView);
        app_bar = rootView.findViewById(R.id.app_bar);
        selectAll_tv.setOnClickListener(view -> {
            selectAllCheckbox.setChecked(!selectAllCheckbox.isChecked());
            new SaveInceptionTask().execute();
            selectAll_tv.setEnabled(false);

        });
        selectAllCheckbox.setOnCheckedChangeListener((compoundButton, b) -> new SaveInceptionTask().execute());
        filter_fab.setOnClickListener(this);
        AppBarLayout mAppBarLayout =  rootView.findViewById(R.id.app_bar);
        mAppBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            boolean isShow = false;
            int scrollRange = -1;

            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                if (scrollRange == -1) {
                    scrollRange = appBarLayout.getTotalScrollRange();
                }
                if (scrollRange + verticalOffset == 0) {
                    isShow = true;

                } else if (isShow) {
                    isShow = false;
                }
            }
        });


        loginResponseEntity = Utils.getLoginDetails(context);
        selectedBOQMap = new LinkedHashMap<>();
        aliasNamesOfBoq = new LinkedHashMap<>();
        boqItemDescriptions = new LinkedHashMap<>();
        uoms = new LinkedHashMap<>();
        boqsItemIds = new LinkedHashMap<>();
        winCode = requireArguments().getString("win_code", null);
        wincode_tv.setText(MessageFormat.format("{0} : {1}", SPHelper.getSP(context, "winCodeLabel"), winCode));
        workName = requireArguments().getString("work_name", null);
        isActiveWork = requireArguments().getBoolean("is_active_work");

        index = requireArguments().getInt("index", 0);
        isFromDrafts = requireArguments().getBoolean("is_drafts");
        ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.mbook_info));
        if (requireArguments().get("boq_list") != null) {
            boqIdsList = requireArguments().getStringArrayList("boq_list");
            initiallySelectedBOQIds = new ArrayList<>();
            initiallySelectedAliasNamesOfBOQ = new ArrayList<>();
            initiallySelectedItemDescriptions = new ArrayList<>();
            initiallySelectedUOMs = new ArrayList<>();
            initiallySelectedBOQItemIds = new ArrayList<>();

        }

        if (!requireArguments().containsKey("isFromAddBOQ") && !requireArguments().getBoolean("isFromAddBOQ"))
            ((MainActivity) context).setmBookRecordingEntity(null);
        workName_tv.setText(requireArguments().getString("work_name", ""));
        progressBar.setVisibility(View.GONE);
        new PopulateData().execute();
        workName_tv.setOnClickListener(this);
        proceed_btn.setOnClickListener(this);
        setHasOptionsMenu(true);
        String fileNumber;
        requireArguments();
        if (requireArguments().containsKey(Utils.FILE_NUMBER)) {
            fileNumber = requireArguments().getString(Utils.FILE_NUMBER, null);
        } else {
            fileNumber = "";
        }
        Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 1, true, true, 2, null, R.color.background);

        return rootView;
    }

    public void performOnclickSubmit() {
        try {
            Log.e("BoqCount", boqList.size() + " -- " + adapter.getCount());
            selectedBOQMap.clear();
            aliasNamesOfBoq.clear();
            boqItemDescriptions.clear();
            uoms.clear();
            boqsItemIds.clear();
            for (int position = 0; position < adapter.getCount(); position++) {
                TableLayout parent_tl =  adapter.getView(position, null, getListView()).findViewById(R.id.parent_tl);
                if (selectAllCheckbox.isChecked()) {
                    adapter.checkBoxStates[position] = true;
                    selectedBOQMap.put(position, boqList.get(position).getBoqItemNumber());
                    aliasNamesOfBoq.put(position, boqList.get(position).getAliasName());
                    boqItemDescriptions.put(position, boqList.get(position).getItemDescription());
                    uoms.put(position, boqList.get(position).getUomName());
                    boqsItemIds.put(position, boqList.get(position).getBoqItemNumber());
                    parent_tl.setBackgroundColor(context.getResources().getColor(R.color.transparent_black_boq));
                } else {
                    adapter.checkBoxStates[position] = false;
                    selectedBOQMap.remove(position);
                    aliasNamesOfBoq.remove(position);
                    boqItemDescriptions.remove(position);
                    uoms.remove(position);
                    parent_tl.setBackgroundColor(context.getResources().getColor(R.color.black));

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


//    public void performOnclickSubmit() {
//        try {
//            Log.e("BoqCount", boqList.size() + " -- " + adapter.getCount());
//
//            // Clear all the lists and maps to reset the state before processing
//            selectedBOQMap.clear();
//            aliasNamesOfBoq.clear();
//            boqItemDescriptions.clear();
//            uoms.clear();
//            boqsItemIds.clear();
//
//            // Check if the "Select All" checkbox is checked
//            boolean isSelectAllChecked = selectAllCheckbox.isChecked();
//
//            // Flag to track if "Select All" was initially checked
//            boolean selectAllInitiallyChecked = isSelectAllChecked;
//
//            // Loop through all items in the adapter
//            for (int position = 0; position < adapter.getCount(); position++) {
//                TableLayout parent_tl = adapter.getView(position, null, getListView()).findViewById(R.id.parent_tl);
//
//                if (isSelectAllChecked) {
//                    // If "Select All" is checked, select all items
//                    adapter.checkBoxStates[position] = true;
//                    selectedBOQMap.put(position, boqList.get(position).getBoqItemNumber());
//                    aliasNamesOfBoq.put(position, boqList.get(position).getAliasName());
//                    boqItemDescriptions.put(position, boqList.get(position).getItemDescription());
//                    uoms.put(position, boqList.get(position).getUomName());
//                    boqsItemIds.put(position, boqList.get(position).getBoqItemNumber());
//                    parent_tl.setBackgroundColor(context.getResources().getColor(R.color.transparent_black_boq));
//                } else {
//
//                        if (adapter.checkBoxStates[position]) {
//                            // If the item is selected, add it to the lists/maps
//                            selectedBOQMap.put(position, boqList.get(position).getBoqItemNumber());
//                            aliasNamesOfBoq.put(position, boqList.get(position).getAliasName());
//                            boqItemDescriptions.put(position, boqList.get(position).getItemDescription());
//                            uoms.put(position, boqList.get(position).getUomName());
//                            boqsItemIds.put(position, boqList.get(position).getBoqItemNumber());
//                            parent_tl.setBackgroundColor(context.getResources().getColor(R.color.transparent_black_boq));
//                        } else {
//                            // If the item is not selected, ensure it's not in the lists/maps
//                            selectedBOQMap.remove(position);
//                            aliasNamesOfBoq.remove(position);
//                            boqItemDescriptions.remove(position);
//                            uoms.remove(position);
//                            boqsItemIds.remove(position);
//                            parent_tl.setBackgroundColor(context.getResources().getColor(R.color.black));
//                        }
//                    }
//
//                    // If "Select All" is not checked, process individual items based on their checkbox states
//            }
//
//
//
//        } catch (Exception e) {
//            Log.e("Error", "performOnClickSubmit: " + e.getMessage());
//        }
//    }




    private void getBOQList() {

        ContentResolver resolver = requireActivity().getContentResolver();
        if (loginResponseEntity != null) {
            Bundle queryArgs = new Bundle();
            queryArgs.putInt(ContentResolver.QUERY_ARG_OFFSET, 30);
            queryArgs.putInt(ContentResolver.QUERY_ARG_LIMIT, 20);

//            Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_BOQ, null, BOQ.WORK_ORDER_ID + "=?",
//                    new String[]{winCode}, BOQ.SERIAL_NO + " ASC " + " LIMIT 60 OFFSET 3");


            boqList = getBoqsWithPagination();
            new ShowBoqs().execute();
            try {
                if (boqList.isEmpty()) {
                    filter_fab.hide();
                } else {
                    filter_fab.show();
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
    }


    private void alertDialog(String msg) {
        AlertDialog.Builder dialog = new AlertDialog.Builder(context);
        dialog.setMessage("" + msg);
        dialog.setPositiveButton(context.getString(R.string.ok), (dialog1, which) -> dialog1.dismiss());
        dialog.show();
    }

    private void getBOQListData() {
        progressBar.setVisibility(View.VISIBLE);
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);

        apiService.getAdminBOQList(mobileRequestEntity).enqueue(new Callback<List<BOQEntity>>() {
            @Override
            public void onResponse(@NonNull Call<List<BOQEntity>> call, @NonNull Response<List<BOQEntity>> response) {
                progressBar.setVisibility(View.GONE);
                if (response.code() == Utils.OK) {
                    boqList = response.body();
                    showBOQs(boqList);
                } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
                    Utils.saveTransferredData(context, Objects.requireNonNull(response.body()).toString());
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(@NonNull Call<List<BOQEntity>> call, @NonNull Throwable t) {
                progressBar.setVisibility(View.GONE);
                Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void showBOQs(List<BOQEntity> boqList) {
        if (boqList != null && !boqList.isEmpty()) {
            try {
                adapter = new BOQListAdapter(getActivity(), boqList, msg_tv, true);
                enableEditability = new boolean[boqList.size()];
                if (boqIdsList != null) {
                    for (int i = 0; i < boqIdsList.size(); i++) {
                        String boqId = boqIdsList.get(i);
                        for (int j = 0; j < boqList.size(); j++) {
                            if (boqList.get(j).getId().equals(boqId)) {
                                initiallySelectedBOQIds.add(boqList.get(j).getId());
                                initiallySelectedAliasNamesOfBOQ.add(boqList.get(j).getAliasName());
                                initiallySelectedItemDescriptions.add(boqList.get(j).getItemDescription());
                                initiallySelectedUOMs.add(boqList.get(j).getUomName());
                                initiallySelectedBOQItemIds.add(boqList.get(j).getBoqItemNumber());
                            }
                        }
                    }
                }
                for (int i = 0; i < boqList.size(); i++) {
                    if (boqIdsList != null && boqIdsList.contains(boqList.get(i).getId())) {
                        enableEditability[i] = false;
                        adapter.checkBoxStates[i] = true;
                        continue;
                    }
                    enableEditability[i] = true;
                }
                ((MainActivity) context).runOnUiThread(() -> {
                    boqListView.setAdapter(adapter);
                    Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                    boqListView.setFocusableInTouchMode(false);
                    search_et.setVisibility(View.VISIBLE);
                    search_et.addTextChangedListener(BOQListFragment.this);
                    search_et.setOnEditorActionListener(BOQListFragment.this);
                });
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }

        } else {
            ((MainActivity) context).runOnUiThread(() -> {
                header_tv.setVisibility(View.INVISIBLE);
                msg_tv.setVisibility(View.VISIBLE);
            }
            );
        }
        ((MainActivity) context).runOnUiThread(() -> {
            progressBar.setVisibility(View.GONE);
            if (search_et.getText().toString().length() != 0) {
                adapter.search(search_et.getText().toString());
            }
        }
        );
    }


    private void focusOnView() {
        nestedScrollView.post(() -> nestedScrollView.scrollTo(0, 0));
    }


    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Map<Integer, Runnable> actionsMap = new HashMap<>();
        actionsMap.put(R.id.filter_fab, () -> showMilestonesDropdown(winCode, context));
        actionsMap.put(R.id.work_name_tv, () ->
                Utils.showContentDialog(context, requireArguments().getString("work_name", "")));
        actionsMap.put(R.id.proceed_btn, () -> {
            if (!hasPermission()) {
                Toast.makeText(context, getString(R.string.permission_denied), Toast.LENGTH_LONG).show();
                return;
            }

            if (mbook_hierarchy_list_ap.getSelectedItemPosition() == 0) {
                focusOnView();
                app_bar.setExpanded(true);
                Toast.makeText(context, getString(R.string.select_hierarchy), Toast.LENGTH_SHORT).show();
                return;
            }

            if ((selectedBOQMap != null && selectedBOQMap.size() > 0) || boqIdsList != null) {
                ArrayList<String> selectedBOQList;
                ArrayList<String> aliaseNamesOfBoq, boqItemDescriptions, uoms;
                ArrayList<String> boqItemIds;

                if (boqIdsList == null) {
                    selectedBOQList = new ArrayList<>(selectedBOQMap.values());
                    aliaseNamesOfBoq = new ArrayList<>(aliasNamesOfBoq.values());
                    boqItemDescriptions = new ArrayList<>(this.boqItemDescriptions.values());
                    uoms = new ArrayList<>(this.uoms.values());
                    boqItemIds = new ArrayList<>(boqsItemIds.values());
                } else if (selectedBOQMap == null || selectedBOQMap.size() == 0) {
                    selectedBOQList = initiallySelectedBOQIds;
                    aliaseNamesOfBoq = initiallySelectedAliasNamesOfBOQ;
                    boqItemDescriptions = initiallySelectedItemDescriptions;
                    uoms = initiallySelectedUOMs;
                    boqItemIds = initiallySelectedBOQItemIds;
                } else {
                    ArrayList<String> tempSelectedBOQList = new ArrayList<>(selectedBOQMap.values());
                    ArrayList<String> tempAliaseNamesOfBoq = new ArrayList<>(aliasNamesOfBoq.values());
                    ArrayList<String> tempItemDescriptions = new ArrayList<>(this.boqItemDescriptions.values());
                    ArrayList<String> tempUOMs = new ArrayList<>(this.uoms.values());
                    ArrayList<String> tempBoqItemIds = new ArrayList<>(boqsItemIds.values());

                    selectedBOQList = initiallySelectedBOQIds;
                    aliaseNamesOfBoq = initiallySelectedAliasNamesOfBOQ;
                    boqItemDescriptions = initiallySelectedItemDescriptions;
                    uoms = initiallySelectedUOMs;
                    boqItemIds = initiallySelectedBOQItemIds;

                    List<BOQMeasurementEntity> list = new ArrayList<>();
                    for (int i = 0; i < tempSelectedBOQList.size(); i++) {
                        int pos = index + i + 1;
                        BOQMeasurementEntity boqMeasurementEntity = new BOQMeasurementEntity();
                        boqMeasurementEntity.setBoqMeasurementId(UUID.randomUUID().toString());
                        boqMeasurementEntity.setBoqId(tempSelectedBOQList.get(i));
                        boqMeasurementEntity.setAliasName(tempAliaseNamesOfBoq.get(i));
                        boqMeasurementEntity.setBoqItemDescription(tempItemDescriptions.get(i));
                        boqMeasurementEntity.setUomName(tempUOMs.get(i));
                        boqMeasurementEntity.setBoqItemNumber(tempBoqItemIds.get(i));
                        boqMeasurementEntity.setSerialNo(pos);

                        try {
                            if (((MainActivity) requireActivity()).boqMeasurementsList != null) {
                                ((MainActivity) requireActivity()).boqMeasurementsList.add(pos, boqMeasurementEntity);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        list.add(boqMeasurementEntity);
                    }

                    selectedBOQList.addAll(index + 1, tempSelectedBOQList);
                    aliaseNamesOfBoq.addAll(index + 1, tempAliaseNamesOfBoq);
                    boqItemDescriptions.addAll(index + 1, tempItemDescriptions);
                    uoms.addAll(index + 1, tempUOMs);
                    boqItemIds.addAll(index + 1, tempBoqItemIds);

                    if (isFromDrafts) {
                        MBookRecordingEntity mBookRecordingEntity = ((MainActivity) context).getmBookRecordingEntity();
                        PartialBOQMeasurementDAONew.saveBOQMeasurement(context, mBookRecordingEntity.getReferenceNumber(), list);
                    }
                }

                Bundle bundle = new Bundle();
                bundle.putStringArrayList("boq_list", selectedBOQList);
                bundle.putStringArrayList("alias_names_of_boq", aliaseNamesOfBoq);
                bundle.putStringArrayList("boq_item_descriptions", boqItemDescriptions);
                bundle.putStringArrayList("uoms", uoms);
                bundle.putStringArrayList("boq_item_ids", boqItemIds);
                bundle.putString("win_code", winCode);
                bundle.putString("work_name", workName);
                bundle.putInt("index", index);
                bundle.putBoolean("is_drafts", isFromDrafts);
                bundle.putBoolean("is_active_work", isActiveWork);
                bundle.putInt("flag_for_fragment", flag_for_fragment);
                bundle.putString("milestoneNumber", milestoneNumber);
                bundle.putAll(bundle);

                Fragment fragment = Utils.getNextMBookFormFragment(BOQDAO.getUOMType(selectedBOQList.get(index), context));
                FragmentManager manager = requireActivity().getSupportFragmentManager();
                FragmentTransaction transaction = manager.beginTransaction();

                if (!isFromDrafts && boqIdsList == null) {
                    transaction.addToBackStack("GPMS Dashboard");
                }

                fragment.setArguments(bundle);
                transaction.replace(R.id.container, fragment);
                transaction.commit();
            } else {
                Toast.makeText(getActivity(), getString(R.string.boq_req), Toast.LENGTH_SHORT).show();
            }
        });

        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            Toast.makeText(context, "No action assigned for this button", Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        if (enableEditability != null && !enableEditability[position]) {
            return;
        }

        CheckedTextView boqNumber_ctv = (CheckedTextView) v.findViewById(R.id.boq_alias_ctv);
        TableLayout parent_tl = (TableLayout) v.findViewById(R.id.parent_tl);
        getListView().setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        if (boqNumber_ctv != null) {
            if (!adapter.checkBoxStates[position]) {
                adapter.checkBoxStates[position] = true;
                selectedBOQMap.put(position, ((BOQEntity) l.getItemAtPosition(position)).getBoqItemNumber());
                aliasNamesOfBoq.put(position, ((BOQEntity) l.getItemAtPosition(position)).getAliasName());
                boqItemDescriptions.put(position, ((BOQEntity) l.getItemAtPosition(position)).getItemDescription());
                uoms.put(position, ((BOQEntity) l.getItemAtPosition(position)).getUomName());
                boqsItemIds.put(position, ((BOQEntity) l.getItemAtPosition(position)).getBoqItemNumber());
                parent_tl.setBackgroundColor(context.getResources().getColor(R.color.transparent_black_boq));
                Log.w("FragBOQList", "added");
            } else {
                selectAllCheckbox.setChecked(false);
                adapter.checkBoxStates[position] = false;
                selectedBOQMap.remove(position);
                aliasNamesOfBoq.remove(position);
                boqItemDescriptions.remove(position);
                uoms.remove(position);
                Log.w("FragBOQList", "removed");
                parent_tl.setBackgroundColor(context.getResources().getColor(R.color.black));
            }
            boqNumber_ctv.setChecked(adapter.checkBoxStates[position]);
        }
    }

    private boolean hasPermission() {
        //TODO check condition
        List<PermissionEntityNew> permissionEntities = loginResponseEntity.getPermissions();
        if (permissionEntities == null) {
            return false;
        }

        for (int i = 0; i < permissionEntities.size(); i++) {
            if (Utils.PERMISSION_MB_RECORDS_CREATE_NEW.equals(permissionEntities.get(i).getPermission())) {
                return true;
            }
        }
        return false;
    }

    public void onBack() {
        if (requireArguments().get("boq_list") != null) {
            ((MainActivity) requireActivity()).showAlert(true);
        } else {
            ((MainActivity) requireActivity()).onBack();
        }
    }

    /**
     * This method will tell whether this page is normal boq list or it came from form for editing boq
     *
     */
    public boolean isFromForm() {
        return requireArguments().get("boq_list") != null;
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    //entering text for search
    @Override
    public void afterTextChanged(Editable s) {
        if (adapter != null) {
            adapter.search(s.toString());
        }
    }

    // after entering text for search, hide soft keyboard
    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    @Override
    public void onStop() {
        setHasOptionsMenu(false);
        super.onStop();
    }

    public void setHierarchyLevelDropdown() {
        final String employeeId = Utils.getLoginDetails(context).getEmployeeDesignationId();
        final ContentResolver resolver = requireActivity().getContentResolver();
        final List<MbookHierarchyEntity> mbookHierarchyEntities = MBookHierarchyDAO.getHierarchies(context,winCode, employeeId);
        final List<String> strings = new ArrayList<>();
        strings.add("Select Hierarchy Level");
        for (MbookHierarchyEntity mbookHierarchyEntity : mbookHierarchyEntities) {
            strings.add("Hierarchy Level " + mbookHierarchyEntity.getHierarchyLevel() + " - " + " MB.Ref No:" + mbookHierarchyEntity.getMbookReferenceNumber());

        }
        final CustomSpinnerForEoatDesiAdapter hierarchyListAdapter = new CustomSpinnerForEoatDesiAdapter(context, strings);

        ((MainActivity) context).runOnUiThread(() -> {

            mbook_hierarchy_list_ap.setAdapter(hierarchyListAdapter);
            mbook_hierarchy_list_ap.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                    // your code here
                    if (mbook_hierarchy_list_ap.getSelectedItemPosition() != 0) {
                        if (!MBookHierarchyDAO.getFlagForLastEmployeeMBRecording(context,winCode, mbookHierarchyEntities.get(mbook_hierarchy_list_ap.getSelectedItemPosition() - 1).
                                getHierarchyLevel(), employeeId)) {
                            ((MainActivity) context).setMbookReferenceNumber(mbookHierarchyEntities.get(mbook_hierarchy_list_ap.getSelectedItemPosition() - 1).getMbookReferenceNumber());
                            ((MainActivity) context).setHierarchyLevel(mbookHierarchyEntities.get(mbook_hierarchy_list_ap.getSelectedItemPosition() - 1).getHierarchyLevel());

                            proceed_btn.setVisibility(View.VISIBLE);
                        } else {
                            proceed_btn.setVisibility(View.GONE);
                            Toast.makeText(context, "This Employee in current Hierarchy Level not allowed to sumbit the Record. please select another Hierarchy Level !", Toast.LENGTH_LONG).show();
                        }
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parentView) {
                    // your code here
                }

            });

        });
    }

    public void showMilestonesDropdown(final String winCode, final Context context) {

        try {
            final List<MilestoneEntity> milestonesEntityList = MilestoneDAO.loadMilestonesForBOQMapping(context,winCode);
            List<String> milestonesList = new ArrayList<>(milestonesEntityList.size());
            milestonesList.add(context.getString(R.string.select));
            for (MilestoneEntity entity : milestonesEntityList) {
                milestonesList.add(entity.getMilestoneName() + " - " + WorkStageDAO.stageName(context, entity.getStageId()));
            }
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View alertLayout = inflater.inflate(R.layout.auto_save_timer_selection, null);
            AlertDialog.Builder alert = new AlertDialog.Builder(context);

            alert.setIcon(R.drawable.ic_alert);
            alert.setView(alertLayout);
            alert.setCancelable(true);

            final TextView title = alertLayout.findViewById(R.id.title);
            title.setText(R.string.select_milestone);
            final Button ok_btn = (Button) alertLayout.findViewById(R.id.ok_btn);
            ok_btn.setText(R.string.apply_fliter);
            final Spinner counter_sp = alertLayout.findViewById(R.id.counter_sp);
            CustomSpinnerAdapter customSpinnerAdapter = new CustomSpinnerAdapter(context, milestonesList);
            counter_sp.setAdapter(customSpinnerAdapter);
            counter_sp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);
            final AlertDialog dialog = alert.create();
            ok_btn.setOnClickListener(v -> {
                if (counter_sp.getSelectedItemPosition() != 0) {
                    selectAllCheckbox.setChecked(false);
                    boqList = BOQDAO.loadBOQsUsingMilestoneId(MilestoneBOQDAO.loadMilestoneBoqs(context, milestonesEntityList.get(counter_sp.getSelectedItemPosition() - 1).getMilestoneNumber(), winCode),
                            context.getContentResolver(), context);
                    boqListView.setAdapter(null);
                    showBOQs(boqList);
                    try {
                        flag_for_fragment = 2;
                        milestoneNumber = milestonesEntityList.get(counter_sp.getSelectedItemPosition() - 1).getMilestoneNumber();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    dialog.dismiss();

                } else {
                    Toast.makeText(context, R.string.select_milestone, Toast.LENGTH_SHORT).show();
                }
            });
            dialog.show();
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }

    private List<BOQEntity> getBoqsWithPagination() {
        List<BOQEntity> boqList = new ArrayList<>();
        boqList.addAll(BOQDAO.loadBOQs(context, winCode));
        offset = offset + boqList.size();
        return boqList;
    }

    @SuppressLint("StaticFieldLeak")
    private class SaveInceptionTask extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {

            performOnclickSubmit();

            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            selectAll_tv.setEnabled(true);
            adapter.notifyDataSetChanged();
        }
    }
    @SuppressLint("StaticFieldLeak")
    private class ShowBoqs extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Void doInBackground(Void... params) {

            try {
                adapter = new BOQListAdapter(getActivity(), boqList, msg_tv, true);
                enableEditability = new boolean[boqList.size()];

                if (boqIdsList != null) {
                    for (int i = 0; i < boqIdsList.size(); i++) {
                        String boqId = boqIdsList.get(i);
                        for (int j = 0; j < boqList.size(); j++) {
                            if (boqList.get(j).getId().equals(boqId)) {
                                initiallySelectedBOQIds.add(boqList.get(j).getId());
                                initiallySelectedAliasNamesOfBOQ.add(boqList.get(j).getAliasName());
                                initiallySelectedItemDescriptions.add(boqList.get(j).getItemDescription());
                                initiallySelectedUOMs.add(boqList.get(j).getUomName());
                                initiallySelectedBOQItemIds.add(boqList.get(j).getBoqItemNumber());
                            }
                        }
                    }
                }

                for (int i = 0; i < boqList.size(); i++) {
                    if (boqIdsList != null && boqIdsList.contains(boqList.get(i).getId())) {
                        enableEditability[i] = false;
                        adapter.checkBoxStates[i] = true;
                        continue;
                    }
                    enableEditability[i] = true;
                }


            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }


            return null;
        }


        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);

            if (boqList != null && !boqList.isEmpty()) {
                boqListView.setAdapter(adapter);
                Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
                boqListView.setFocusableInTouchMode(false);


                search_et.setVisibility(View.VISIBLE);
                search_et.addTextChangedListener(BOQListFragment.this);
                search_et.setOnEditorActionListener(BOQListFragment.this);

            } else {
                header_tv.setVisibility(View.INVISIBLE);
                msg_tv.setVisibility(View.VISIBLE);

            }
            progressBar.setVisibility(View.GONE);
            if (search_et.getText().toString().length() != 0) {
                adapter.search(search_et.getText().toString());
            }

            if (progressDialog != null && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }


        }
    }

    @SuppressLint("StaticFieldLeak")
    private class PopulateData extends AsyncTask<Void, Void, Void> {

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {

            setHierarchyLevelDropdown();
            getBOQList();
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            ContentResolver resolver = requireActivity().getContentResolver();
            if (Utils.isTransferred(context, winCode)) {
                proceed_btn.setVisibility(View.GONE);
                alertDialog(getString(R.string.work_transfer));
            } else if (!WorkDAO.isMBookCreated(winCode, context)) {
                proceed_btn.setVisibility(View.GONE);
                alertDialog(getString(R.string.create_mbook_hierarchy));
            } else if (!MBookHierarchyDAO.IsInHierarchy(context, winCode)) {
                proceed_btn.setVisibility(View.GONE);
                alertDialog(getString(R.string.toast_not_involved_in_mbook));
            } else if (!hasPermission()) {
                proceed_btn.setVisibility(View.GONE);
                proceed_btn.setVisibility(View.GONE);
                Toast.makeText(getActivity(), getString(R.string.no_permission_for_mbook), Toast.LENGTH_SHORT).show();
            } else if (!WorkDAO.allowForRecording(context, winCode)) {
                proceed_btn.setVisibility(View.GONE);
                Utils.showMessage(context, winCode, context.getContentResolver());
            }
        }
    }
}
