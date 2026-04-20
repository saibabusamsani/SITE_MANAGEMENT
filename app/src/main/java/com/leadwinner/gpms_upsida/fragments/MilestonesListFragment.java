package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.MilestonesListAdapter;
import com.leadwinner.gpms_upsida.dao.MilestoneDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneReadStatusDAO;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.dao.entity.PermissionEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.lang.reflect.Type;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;


/**
 * A placeholder fragment containing a simple view.
 */
public class MilestonesListFragment extends ListFragment implements View.OnClickListener {
    private View rootView;
    private TextView header_tv;
    private TextView msg_tv;
    private ProgressBar progressBar;
    private String winCode;
    private Context context;
    private List<String> milestoneUnReadIds;
    private boolean isActiveWork;
    private String workName;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        header_tv =  rootView.findViewById(R.id.header_tv);
        TextView workName_tv =  rootView.findViewById(R.id.work_name_tv);
        msg_tv =  rootView.findViewById(R.id.msg_tv);
        TextView contractor_name_tv =  rootView.findViewById(R.id.contractor_name_tv);
        TextView work_order_number_tv =  rootView.findViewById(R.id.work_order_number_tv);
        progressBar =  rootView.findViewById(R.id.progress_bar);

        context = requireActivity();
        winCode = requireArguments().getString("win_code", null);
        WorkEntity workEntity=WorkDAO.loadWorkDetails(winCode,context);
        contractor_name_tv.setVisibility(View.VISIBLE);
        work_order_number_tv.setVisibility(View.VISIBLE);
        if (workEntity.getContractorName()!=null&&!workEntity.getContractorName().isEmpty()){
            contractor_name_tv.setText(MessageFormat.format("{0} : {1}", getString(R.string.contractor_name), workEntity.getContractorName()));
        }else {
            contractor_name_tv.setText(MessageFormat.format("{0} : - ", getString(R.string.contractor_name)));
        }
        if (workEntity.getWorkOrderNumber()!=null&&!workEntity.getWorkOrderNumber().isEmpty()){
            work_order_number_tv.setText(MessageFormat.format("{0} - {1}", getString(R.string.work_order_number), workEntity.getWorkOrderNumber()));
        }else {
            work_order_number_tv.setText(MessageFormat.format("{0} : - ", getString(R.string.work_order_number)));
        }
        isActiveWork = requireArguments().getBoolean("is_active_work");
        workName = requireArguments().getString("work_name", null);
        ((MainActivity) context).setToolbarTitle(""+ SPHelper.getSP(context,"milestonesLabel"));
        workName_tv.setText(requireArguments().getString("work_name", ""));
        workName_tv.setVisibility(View.VISIBLE);
        workName_tv.setOnClickListener(this);
        String fileNumber;
        if (getArguments()!=null&&getArguments().containsKey(Utils.FILE_NUMBER))
        {
            fileNumber = getArguments().getString(Utils.FILE_NUMBER, null);
        }else {
            fileNumber ="";
        }
        Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 1, true, true, 2, new float[]{0.45f, 0.05f, 0.5f}, R.color.background);
        getMilestonesList();
        return rootView;
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.work_name_tv) {
            Utils.showContentDialog(context, requireArguments().getString("work_name", ""));
        }
    }

    private void getMilestonesList() {
        List<MilestoneEntity> milestonesList;
//        ContentResolver resolver = requireActivity().getContentResolver();
//            Cursor cursor = resolver.query(OperationsProvider.CONTENT_URI_MILESTONES, null,
//                    Milestone.WORK_ORDER_ID + "=?", new String[]{winCode}, Milestone.START_DATE+" DESC");
        milestonesList = MilestoneDAO.loadAllMilestones(context, winCode);
        milestoneUnReadIds = MilestoneReadStatusDAO.getMilestoneUnReadIds(context, winCode);
        showMilestonesList(milestonesList, milestoneUnReadIds);
    }

//    private void getOnlineMilestonesListData() {
//        progressBar.setVisibility(View.VISIBLE);
//        APIService apiService = ApiUtils.getAPIService();
//        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
//
//        apiService.getAdminMilestoneList(mobileRequestEntity).enqueue(new Callback<List<MilestoneEntity>>() {
//            @Override
//            public void onResponse(@NonNull Call<List<MilestoneEntity>> call, @NonNull Response<List<MilestoneEntity>> response) {
//                Log.w("Http", "" + response.toString());
//                progressBar.setVisibility(View.GONE);
//                if (response.code() == Utils.OK) {
//                    List<MilestoneEntity> milestonesList = response.body();
//                    milestoneUnReadIds = new ArrayList<>();
//                    if (milestonesList != null && !milestonesList.isEmpty()) {
//
//                        for (int i = 0; i < milestonesList.size(); i++)
//                            if (milestonesList.get(i).getReadStatus() == 0)
//                                milestoneUnReadIds.add(milestonesList.get(i).getId());
//                    }
//
//                    showMilestonesList(milestonesList, milestoneUnReadIds);
//                } else if (response.code() == Utils.NON_AUTHORITATIVE_INFORMATION) {
//                    assert response.body() != null;
//                    Utils.saveTransferredData(context, response.body().toString());
//                } else if (response.code() == Utils.UNAUTHORISED) {
//                    String msg = "Session expired";
//                    try {
//                        assert response.errorBody() != null;
//                        msg = response.errorBody().string();
//                    } catch (Exception e) {
//                        Log.e(Utils.EXCEPTION,e.toString());
//                    }
//                    Utils.sessionExpired(context, "" + msg);
//                } else {
//                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
//
//                }
//            }
//            @Override
//            public void onFailure(@NonNull Call<List<MilestoneEntity>> call, @NonNull Throwable t) {
//                progressBar.setVisibility(View.GONE);
//                Toast.makeText(context,
//                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
//                        .show();
//            }
//        });
//    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }

    private void showMilestonesList(List<MilestoneEntity> milestonesList, List<String> milestoneUnReadIds) {
        MilestonesListAdapter adapter = null;
        if (milestonesList != null && !milestonesList.isEmpty()) {
            adapter = new MilestonesListAdapter(getActivity(), milestonesList, milestoneUnReadIds);
        } else {
            header_tv.setVisibility(View.INVISIBLE);
            msg_tv.setVisibility(View.VISIBLE);
        }
        setListAdapter(adapter);
        Utils.showListItemsDetails(context,rootView.findViewById(android.R.id.list));
        progressBar.setVisibility(View.GONE);
    }

    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        MilestoneEntity entity = (MilestoneEntity) l.getItemAtPosition(position);
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        List<PermissionEntityNew> permissionEntities = loginDetails.getPermissions();
        boolean permissionExist=false;
        if(permissionEntities!=null && !permissionEntities.isEmpty()) {
            for (int i = 0; i < permissionEntities.size(); i++) {
                if (Utils.PERMISSION_MILESTONE_INSPECTION_NEW.equals(permissionEntities.get(i).getPermission())) {
                    permissionExist = true;
                    break;
                }
            }
        }
        String isInitialisedOffline;
        isInitialisedOffline = SPHelper.getSP(context, "isInitialisedOffline");
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<String>>() {
        }.getType();
        ArrayList<String> arrayList = new ArrayList<>();
        if (!isInitialisedOffline.equals("-1")) {
            arrayList = gson.fromJson(isInitialisedOffline, type);
        }
        Fragment fragment = null;
        if (!loginDetails.isAdmin() && !loginDetails.isSuperAdmin() && milestoneUnReadIds.contains(entity.getMilestoneNumber())) {
            MilestoneReadStatusDAO.changeReadStatus(context, entity.getMilestoneNumber());
        }
        if (entity.getMilestoneType() == Utils.MILESTONE_INITIATION) {
            if (entity.isInspectionCompleted()) {
                fragment = new MilestoneStatusListFragment();
            } else {
                if (!permissionExist) {
                    Toast.makeText(context, "" + getResources().getString(R.string.permission_denied_asn), Toast.LENGTH_SHORT).show();
                } else if (arrayList != null && arrayList.contains(winCode)) {
                    Toast.makeText(context, "" + getResources().getString(R.string.milestone_msg), Toast.LENGTH_SHORT).show();
                } else if (!WorkDAO.allowForRecording(context, winCode)) {
                    Utils.showMessage(context, winCode, context.getContentResolver());
                } else {
                    fragment = new InitiationMilestoneInspectionFragment();
                }
            }
        } else {

            if (Utils.getPermission2(context,Utils.PERMISSION_MB_RECORDS_CREATE_NEW) ) {
                fragment = new MileStoneBOQListFragment();
            }else{

                fragment = new MilestoneViewFragment();
            }
        }
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            String recordId = entity.getMilestoneNumber();
            List<String> mbReferenceList = new ArrayList<>();
            mbReferenceList.add(recordId);
            Utils.changeReadStatusData(context, new Gson().toJson(mbReferenceList), Utils.ReadStatusType.MILESTONE);
        }
        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putString("milestone_id", entity.getMilestoneId());
            bundle.putString("milestone_number", entity.getMilestoneNumber());
            bundle.putString("milestone_name", entity.getMilestoneName());
            bundle.putString("win_code", winCode);
            bundle.putString("work_name", workName);
            bundle.putBoolean("is_active_work", isActiveWork);
            bundle.putLong("startDate",entity.getStartDate());
            bundle.putLong("endDate",entity.getEndDate());
            bundle.putFloat("percentage",entity.getProgressPercentage());
            bundle.putString("description",entity.getDescription());
            bundle.putString("milestoneStatus",entity.getMilestoneStatus());
            String backStackName = fragment.getClass().getName();
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack(backStackName);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }
}
