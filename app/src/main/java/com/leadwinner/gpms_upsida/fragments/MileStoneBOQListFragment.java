package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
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
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BOQListAdapter;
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
import com.leadwinner.gpms_upsida.dao.entity.MilestoneViewEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.NonScrollListView;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class MileStoneBOQListFragment extends ListFragment implements View.OnClickListener, TextWatcher,
        TextView.OnEditorActionListener {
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
    private MilestoneViewEntity milestoneViewEntity;
    private String milestoneNumber, milestoneName;
    private TextView days_tv,start_date_tv, end_date_tv, percentage_completed_tv, status_tv, description_tv,  milestone_name_tv;
    private String milestoneStatus;
    private String description;
    private long startDate;
    private long endDate;
    private float percentage;
    private TextView stageName_tv;
    private TextView hierarchytitle;
    private Spinner mbook_hierarchy_list_ap;
    private CheckBox selectAllCheckbox;
    NonScrollListView boqListView;
    TextView selectAll_tv;
    private MilestoneEntity milestoneEntity;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        context = getActivity();
        rootView = inflater.inflate(R.layout.milestone_view, container, false);
        mbook_hierarchy_list_ap = (Spinner) rootView.findViewById(R.id.mbook_hierarchy_list_ap);
        progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        milestone_name_tv = (TextView) rootView.findViewById(R.id.milestone_name_tv);
        start_date_tv = (TextView) rootView.findViewById(R.id.start_date_tv);
        end_date_tv = (TextView) rootView.findViewById(R.id.end_date_tv);
        percentage_completed_tv = (TextView) rootView.findViewById(R.id.percentage_completed_tv);
        status_tv = (TextView) rootView.findViewById(R.id.status_tv);
        description_tv = (TextView) rootView.findViewById(R.id.description_tv);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        days_tv = (TextView) rootView.findViewById(R.id.days_tv);
        header_tv = (TextView) rootView.findViewById(R.id.header_tv);
        proceed_btn = (Button) rootView.findViewById(R.id.proceed_btn);
        boqListView = (NonScrollListView) rootView.findViewById(android.R.id.list);
        stageName_tv = (TextView) rootView.findViewById(R.id.stageName_tv);
        hierarchytitle=(TextView) rootView.findViewById(R.id.hierarchytitle);

        proceed_btn.setVisibility(View.VISIBLE);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        workName_tv.setVisibility(View.GONE);
        milestoneNumber = getArguments().getString("milestone_number", null);
        winCode = getArguments().getString("win_code", null);
        hierarchytitle.setVisibility(View.VISIBLE);

        milestoneEntity = MilestoneDAO.loadSignleMilestone(context,winCode,milestoneNumber);
        try {
            String  stageName= WorkStageDAO.stageName(context,milestoneEntity.getStageId());

            if (stageName!=null&&!stageName.isEmpty()){
                stageName_tv.setText(WorkStageDAO.stageName(context,milestoneEntity.getStageId()));
            }else{
                stageName_tv.setText(" - ");
            }
        }catch (Exception e){
            stageName_tv.setText(" - ");

        }
        ((MainActivity)context).setToolbarTitle(getResources().getString(R.string.milestone));
        loginResponseEntity = Utils.getLoginDetails(context);
        selectedBOQMap = new LinkedHashMap<>();
        aliasNamesOfBoq = new LinkedHashMap<>();
        boqItemDescriptions = new LinkedHashMap<>();
        uoms = new LinkedHashMap<>();
        boqsItemIds = new LinkedHashMap<>();

       if (milestoneEntity!=null){
        milestoneName = milestoneEntity.getMilestoneName();
        milestoneStatus =milestoneEntity.getMilestoneStatus();
        description = milestoneEntity.getDescription();
        startDate=milestoneEntity.getStartDate();
        endDate=milestoneEntity.getEndDate();
        percentage=milestoneEntity.getProgressPercentage();

       }
      try {
          isActiveWork = getArguments().getBoolean("is_active_work");
          index = getArguments().getInt("index", 0);
          isFromDrafts = getArguments().getBoolean("is_drafts");

      }catch (Exception e){

      }
      if(milestoneName !=null){
            ((MainActivity) context).setToolbarTitle(milestoneName);
        } else {
            ((MainActivity) context).setToolbarTitle(SPHelper.getSP(context,"milestonesLabel"));

        }
        if (getArguments().containsKey("boq_list")&&getArguments().get("boq_list") != null) {
            boqIdsList = getArguments().getStringArrayList("boq_list");
            initiallySelectedBOQIds = new ArrayList<>();
            initiallySelectedAliasNamesOfBOQ = new ArrayList<>();
            initiallySelectedItemDescriptions = new ArrayList<>();
            initiallySelectedUOMs = new ArrayList<>();
            initiallySelectedBOQItemIds = new ArrayList<>();

        }
        if (getArguments().containsKey("isFromFCM")&&getArguments().getBoolean("isFromFCM")){
            proceed_btn.setVisibility(View.GONE);
        }

        workName_tv.setText(getArguments().getString("work_name", ""));

        //getting data from previous fragment
        populateDateToView();

        setHierarchyLevelDropdown();
        getBOQList();

        workName_tv.setOnClickListener(this);
        proceed_btn.setOnClickListener(this);
        setHasOptionsMenu(true);

         selectAll_tv = (TextView) rootView.findViewById(R.id.selectAll_tv);
        selectAll_tv.setVisibility(View.VISIBLE);
        selectAllCheckbox = (CheckBox) rootView.findViewById(R.id.selectAllCheckbox);
        selectAllCheckbox.setVisibility(View.VISIBLE);
        selectAll_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (selectAllCheckbox.isChecked()){
                    selectAllCheckbox.setChecked(false);
                }else{
                    selectAllCheckbox.setChecked(true);

                }
                new SaveInceptionTask().execute();
                selectAll_tv.setEnabled(false);

            }
        });
        selectAllCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {

                new SaveInceptionTask().execute();


            }
        });
        return rootView;
    }
    public void setHierarchyLevelDropdown()
    {
        final String employeeId = Utils.getLoginDetails(context).getEmployeeDesignationId();
        final  ContentResolver resolver = getActivity().getContentResolver();
        final List<MbookHierarchyEntity> mbookHierarchyEntities =   MBookHierarchyDAO.getHierarchies(context,winCode,employeeId);
        final List<String>  strings=new ArrayList<>();
        strings.add("Select Hierarchy Level");
        for (MbookHierarchyEntity mbookHierarchyEntity:mbookHierarchyEntities)
        {
            strings.add("Hierarchy Level "+mbookHierarchyEntity.getHierarchyLevel()+" - "+ " MB.Ref No:"+mbookHierarchyEntity.getMbookReferenceNumber());

        }
        CustomSpinnerForEoatDesiAdapter hierarchyListAdapter = new CustomSpinnerForEoatDesiAdapter(context, strings);
        mbook_hierarchy_list_ap.setVisibility(View.VISIBLE);
        mbook_hierarchy_list_ap.setAdapter(hierarchyListAdapter);
        mbook_hierarchy_list_ap.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // your code here
                //  selectedItem = parentView.getItemAtPosition(position).toString();

                if (mbook_hierarchy_list_ap.getSelectedItemPosition()!=0)
                {
                    if (!MBookHierarchyDAO.getFlagForLastEmployeeMBRecording(context,winCode,mbookHierarchyEntities.get(mbook_hierarchy_list_ap.getSelectedItemPosition()-1).
                            getHierarchyLevel(),employeeId))
                    {
                        ((MainActivity)context).setMbookReferenceNumber(mbookHierarchyEntities.get(mbook_hierarchy_list_ap.getSelectedItemPosition()-1).getMbookReferenceNumber());
                        ((MainActivity)context).setHierarchyLevel(mbookHierarchyEntities.get(mbook_hierarchy_list_ap.getSelectedItemPosition()-1).getHierarchyLevel());

                        proceed_btn.setVisibility(View.VISIBLE);
                    }else
                    {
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
    }

    //getting Boq list from DB if user is AE or AEE else getting from online
    private void getBOQList() {

        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        ContentResolver resolver = getActivity().getContentResolver();
      /*  if (loginResponseEntity != null) {
            if (loginDetails.getDesignationId() != 2
                    && loginDetails.getDesignationId() != 19) {
                proceed_btn.setVisibility(View.GONE);
                if (Utils.checkForNetworkConnectivity(getActivity())) {
                    getListonline();
                } else {
                    Toast.makeText(getActivity(),
                            getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                            .show();
                }
            } else {*/

                boqList=BOQDAO.loadBOQsUsingMilestoneId(MilestoneBOQDAO.loadMilestoneBoqs(context,milestoneNumber,winCode),
                        context.getContentResolver(),context);
                showBOQs(boqList);
                //Proceed to next page
                if (Utils.isTransferred(context, winCode)) {
                    proceed_btn.setVisibility(View.GONE);
                    alertDialog(getString(R.string.work_transfer));
                } else if (!WorkDAO.isMBookCreated(winCode, context)) {
                    proceed_btn.setVisibility(View.GONE);
                    alertDialog(getString(R.string.create_mbook_hierarchy));
                } else if (!MBookHierarchyDAO.IsInHierarchy(context, winCode)) {
                    proceed_btn.setVisibility(View.GONE);
                    alertDialog(getString(R.string.toast_not_involved_in_mbook));
                } else if (!Utils.getPermission2(context,Utils.PERMISSION_MB_RECORDS_CREATE_NEW)) {
                    proceed_btn.setVisibility(View.GONE);
                    Toast.makeText(getActivity(), getString(R.string.no_permission_for_mbook), Toast.LENGTH_SHORT).show();
                }else if(!WorkDAO.allowForRecording(context,winCode)){
                    proceed_btn.setVisibility(View.GONE);
                    Utils.showMessage(context,winCode,context.getContentResolver());
                }
          //  }
        //}
    }

    //getting list from online setting to adapter
   /* private void getListonline(){
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context,milestoneNumber);
        progressBar.setVisibility(View.VISIBLE);

        APIService apiService = ApiUtils.getAPIService();
        apiService.getMilestoneBOQ(mobileRequestEntity).enqueue(new Callback<MilestoneViewEntity>() {
            @Override
            public void onResponse(Call<MilestoneViewEntity> call, PreliminaryDeatilsEntity<MilestoneViewEntity> response) {
                Log.w("Http", "" + response.toString());
                progressBar.setVisibility(View.GONE);
                try {
                    if (response.code() == Utils.OK) {
                        milestoneViewEntity = response.body();
                        if (milestoneViewEntity != null) {
                            showBOQsOnline(milestoneViewEntity.getBoqEntities());
                        }
                    }  else if(response.code()==Utils.UNAUTHORISED){
                        String msg = "Session expired";
                        try {
                            msg = response.errorBody().string().toString();
                        }catch (Exception e){
                            Log.e(Utils.EXCEPTION,e.toString());
                        }
                        Utils.sessionExpired(context,""+msg);
                    } else {
                        Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION,e.toString());
                }
            }

            @Override
            public void onFailure(Call<MilestoneViewEntity> call, Throwable t) {
                Utils.failureCase(context,progressBar,t.toString());


            }
        });
    }*/

    private void populateDateToView(){
        milestone_name_tv.setText(milestoneName);
        start_date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(startDate)));
        end_date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(endDate)));
        try {
            Date dateBefore = new Date(startDate);
            Date dateAfter =new Date(endDate);
            long difference = dateAfter.getTime() - dateBefore.getTime();
            float daysBetween = ((difference / (1000*60*60*24))+1);
            int days= (int) daysBetween;
            days_tv.setText(""+days);
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        percentage_completed_tv.setText(String.format("%.2f", percentage));
        if (milestoneStatus != null) {
            if (milestoneStatus.equals(Utils.MILESTONE_STATUS_COMPLETED)) {
                status_tv.setText(getString(R.string.completed));
            } else {
                status_tv.setText(getString(R.string.in_progress));
            }
        }
        description_tv.setText(description);
    }

   /* private void showBOQsOnline(List<BOQEntity> boqList) {
        if (boqList != null && !boqList.isEmpty()) {
            adapter = new BOQListAdapter(getActivity(), boqList, msg_tv);
            setListAdapter(adapter);
            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
            search_et.setVisibility(View.VISIBLE);
            search_et.addTextChangedListener(this);
            search_et.setOnEditorActionListener(this);
        } else {
            msg_tv.setVisibility(View.VISIBLE);
        }
        if (search_et.getText().toString().length() != 0) {
            adapter.search(search_et.getText().toString());
        }
    }
*/



    private void alertDialog(String msg) {
        AlertDialog.Builder dialog = new AlertDialog.Builder(context);
        dialog.setMessage(""+msg);
        dialog.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    private void showBOQs(List<BOQEntity> boqList) {
        if (boqList != null && !boqList.isEmpty()) {
            try {
                adapter = new BOQListAdapter(getActivity(), boqList, true, msg_tv);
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

              //  setListAdapter(adapter);
                boqListView.setAdapter(adapter);
               // Utils.expandListView(boqListView);
                boqListView.setFocusableInTouchMode(false);
                Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));

                search_et.setVisibility(View.VISIBLE);
                search_et.addTextChangedListener(this);
                search_et.setOnEditorActionListener(this);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }

        } else {
            header_tv.setVisibility(View.INVISIBLE);
            msg_tv.setVisibility(View.VISIBLE);
        }
        progressBar.setVisibility(View.GONE);
        if (search_et.getText().toString().length() != 0) {
            adapter.search(search_et.getText().toString());
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {

            case R.id.work_name_tv:
                Utils.showContentDialog(context, getArguments().getString("work_name", ""));
                break;

            case R.id.proceed_btn:
                if (!hasPermission()) {
                    Toast.makeText(context, getString(R.string.permission_denied), Toast.LENGTH_LONG).show();
                    return;
                }
                if (mbook_hierarchy_list_ap.getSelectedItemPosition()==0)
                {
                    Toast.makeText(context, getString(R.string.select_hierarchy), Toast.LENGTH_SHORT).show();
                    return;
                }
              /*  if (!WorkDAO.isInitialInspectionCompleted(winCode, context.getContentResolver())) {
                    Toast.makeText(context, getString(R.string.toast_work_initiation_req), Toast.LENGTH_LONG).show();
                    return;
                }*/

                Log.w("FragBOQList", "selected boqs : " + selectedBOQMap);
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
                            ((MainActivity) getActivity()).boqMeasurementsList.add(pos, boqMeasurementEntity);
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
                    bundle.putBoolean("is_active_work",isActiveWork);
                    bundle.putString("milestoneNumber",milestoneNumber);
                    //we are passing below flag to differenciat the fragment. From which fragment we are going
                    //to mbook recording page
                    bundle.putInt("flag_for_fragment", 2);
                    bundle.putAll(bundle);

                    Fragment fragment = Utils.getNextMBookFormFragment(BOQDAO.getUOMType(selectedBOQList.get(index), context));

                    if (fragment != null) {
                        FragmentManager manager = getActivity().getSupportFragmentManager();
                        FragmentTransaction transaction = manager.beginTransaction();
                        //   String backStackName = fragment.getClass().getName();
                        //  transaction.addToBackStack(backStackName);
                        if (!isFromDrafts && boqIdsList == null) {
                            transaction.addToBackStack("GPMS Dashboard");
                        }

                        fragment.setArguments(bundle);
                        transaction.replace(R.id.container, fragment);
                        transaction.commit();
                    }

                } else {
                    Toast.makeText(getActivity(), getString(R.string.boq_req), Toast.LENGTH_SHORT).show();
                }

                break;
        }
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        if (enableEditability != null && !enableEditability[position]) {
            return;
        }

        CheckedTextView boqNumber_ctv = (CheckedTextView) v.findViewById(R.id.boq_alias_ctv);
        if (boqNumber_ctv != null) {
            if (!adapter.checkBoxStates[position]) {
                adapter.checkBoxStates[position] = true;
                selectedBOQMap.put(position, ((BOQEntity) l.getItemAtPosition(position)).getBoqItemNumber());
                aliasNamesOfBoq.put(position, ((BOQEntity) l.getItemAtPosition(position)).getAliasName());
                boqItemDescriptions.put(position, ((BOQEntity) l.getItemAtPosition(position)).getItemDescription());
                uoms.put(position, ((BOQEntity) l.getItemAtPosition(position)).getUomName());
                boqsItemIds.put(position, ((BOQEntity) l.getItemAtPosition(position)).getBoqItemNumber());
                Log.w("FragBOQList", "added");
            } else {
                selectAllCheckbox.setChecked(false);
                adapter.checkBoxStates[position] = false;
                selectedBOQMap.remove(position);
                aliasNamesOfBoq.remove(position);
                boqItemDescriptions.remove(position);
                uoms.remove(position);
                Log.w("FragBOQList", "removed");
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
            switch (permissionEntities.get(i).getPermission()) {
                case Utils.PERMISSION_MB_RECORDS_CREATE_NEW:
                    return true;
            }
        }
        return false;
    }

    /*@Override
    public void onStart() {
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.new_boq_menu);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
        if (getArguments().get("boq_list") != null) {
            MenuItem newBoq = ((MainActivity) context).toolbar.getMenu().findItem(R.id.menu_boq);
            newBoq.setVisible(false);
        }
        super.onStart();
    }

    @Override
    public void onStop() {
        ((MainActivity) getActivity()).toolbar.getMenu().clear();
        super.onStop();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        if (Utils.checkForNetworkConnectivity(getActivity())) {
            Fragment fragment = new NewBOQListFragment();
            Bundle bundle = new Bundle();
            fragment.setArguments(bundle);
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack("GPMS Dashboard");
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
        return false;
    }*/

    public void onBack() {
        if (getArguments().get("boq_list") != null) {
            ((MainActivity) getActivity()).showAlert(true);
        } else {
            ((MainActivity) getActivity()).onBack();
        }
    }

    /**
     * This method will tell whether this page is normal boq list or it came from form for editing boq
     *
     * @return
     */
    public boolean isFromForm() {
        return getArguments().get("boq_list") != null;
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
    public void performOnclickSubmit(){
        for (int position=0;position<adapter.getCount();position++){
            TableLayout parent_tl=(TableLayout)adapter.getView(position,null,getListView()).findViewById(R.id.parent_tl);
            if (selectAllCheckbox.isChecked()) {
                adapter.checkBoxStates[position] = true;
                selectedBOQMap.put(position, boqList.get(position).getBoqItemNumber());
                aliasNamesOfBoq.put(position, boqList.get(position).getAliasName());
                boqItemDescriptions.put(position,  boqList.get(position).getItemDescription());
                uoms.put(position,  boqList.get(position).getUomName());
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
    }

}

