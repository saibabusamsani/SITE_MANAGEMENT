package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.WorkDetailsGridAdapter;
import com.leadwinner.gpms_upsida.dao.MilestoneReadStatusDAO;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.ScrollableGridView;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class WorkDetailsGridFragment extends Fragment implements
        OnItemClickListener {
    private final int[] icons = {R.drawable.ic_grid_mbook, R.drawable.ic_grid_mb_history,
            R.drawable.ic_grid_test_check, R.drawable.ic_grid_test_check, R.drawable.ic_grid_milestone, R.drawable.ic_workstages,
            R.drawable.ic_grid_qc, R.drawable.ic_grid_new_boqs,
            R.drawable.ic_grid_documents,
            R.drawable.ic_dpr_grid, R.drawable.ic_grid_vaudit,
            R.drawable.ic_grid_mbook, R.drawable.ic_eoat, R.drawable.ic_grid_bill, R.drawable.ic_dpr_grid, R.drawable.ic_eoat,
            R.drawable.ic_hind,
            R.drawable.ic_retender_grid

    };
    int tempActive = 0;
    List<String> lablesP;
    List<Integer> iconsP;
    View rootView;
    private TextView workName_tv, winCode_tv, natureOfWork_tv, typeOfWork_tv,
            ward_tv, estimateAmount_tv, ecv_tv, main_category_tv;
    private ScrollableGridView gridView;
    private String[] lables;
    private Context context;
    private WorkEntity workEntity;
    private UnreadCountEntity unreadCountEntity;
    private int unreadCountMilestone;
    private int unreadCountCheckMeasure;
    private String win_code;
    private boolean isActiveWork;
    private ArrayList<String> typeOfWorks;

    private static int getUnreadCount(Context context, String win_code) {
        if (Utils.getLoginDetails(context) != null) {
            String employeeId = SPHelper.getSP(context, "empDesgId");

            Long count = GPMSRoomDataBase.getDatabase(context).mBookRecordingRoomDAONew().getUnreadCount(DBUtils.SYNC_PENDING,
                    employeeId, DBUtils.INBOX_UNREAD, win_code);
            if (count != null) {
                return count.intValue();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.work_details_grid, container, false);
        workName_tv = rootView.findViewById(R.id.work_name_tv);
        winCode_tv = rootView.findViewById(R.id.wincode_tv);
        natureOfWork_tv = rootView.findViewById(R.id.nature_of_work_tv);
        main_category_tv = rootView.findViewById(R.id.main_category_tv);
        typeOfWork_tv = rootView.findViewById(R.id.type_of_work_tv);
        ward_tv = rootView.findViewById(R.id.ward_tv);
        estimateAmount_tv = rootView.findViewById(R.id.estimate_amount_tv);
        ecv_tv = rootView.findViewById(R.id.ecv_tv);
        gridView = rootView.findViewById(R.id.grid_view);
        context = getActivity();
        LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
        win_code = requireArguments().getString("win_code");
        ((MainActivity) (context)).setAllStagesWorkWincode(win_code);
        isActiveWork = requireArguments().getBoolean("is_active_work");
        if (SPHelper.getActiveUserSP(context, "isActiveUser") || loginDetails.getEmployeeDesignationIds().size() == 1) {
            tempActive = 1;
        } else {
            tempActive = 2;
        }
        typeOfWorks = new ArrayList<>();
        getWorkInfo();
        unreadCountMilestone = MilestoneReadStatusDAO.getUnreadCount(context, requireArguments().getString("win_code"));
        lables = context.getResources().getStringArray(R.array.work_wise_menu);
        unreadCountCheckMeasure = getUnreadCount(context, win_code);
        getLables();
        gridView.setAdapter(new WorkDetailsGridAdapter(getActivity(), iconsP, lablesP, unreadCountMilestone, unreadCountCheckMeasure));
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            getUnreadCountData();
        } else {
            gridView.setAdapter(new WorkDetailsGridAdapter(getActivity(), iconsP, lablesP, unreadCountMilestone, unreadCountCheckMeasure));
        }
        gridView.setOnItemClickListener(this);
        HideKeyBordUtils.hideSoftKeyBoard(requireActivity());
        Utils.checkModuleVisibility(context, (ViewGroup) rootView);
        addMenuItem();
        return rootView;
    }

    public void addMenuItem() {
        AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel
                (context, win_code, Utils.MODULES.WO.name(), R.menu.alerts_messages);
    }

    private void getUnreadCountData() {
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = null;
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, win_code);
        apiService.getUnreadCount(mobileRequestEntity).enqueue(new Callback<UnreadCountEntity>() {
            @Override
            public void onResponse(@NonNull Call<UnreadCountEntity> call, @NonNull Response<UnreadCountEntity> response) {
                if (response.isSuccessful()) {
                    unreadCountEntity = response.body();
                    if (unreadCountEntity != null) {
                        gridView.setAdapter(new WorkDetailsGridAdapter(getActivity(), iconsP, lablesP, unreadCountEntity, unreadCountMilestone, unreadCountCheckMeasure));
                    } else {
                        gridView.setAdapter(new WorkDetailsGridAdapter(getActivity(), iconsP, lablesP, unreadCountMilestone, unreadCountCheckMeasure));
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = Objects.requireNonNull(response.errorBody()).string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, msg);
                } else {
                    Toast.makeText(context,
                                    context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                            .show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<UnreadCountEntity> call, @NonNull Throwable t) {
                t.printStackTrace();
                try {
                    Utils.failureCase(context, dialog, t.toString());
                } catch (Exception e) {
                    Log.e(Utils.EXCEPTION, e.toString());

                }

            }
        });
    }

    public String[] getLables() {

        lablesP = new ArrayList<>();
        iconsP = new ArrayList<>();

        for (int i = 0; i < lables.length; i++) {
            Log.w("Lables", "getLables: " + lablesP.toString());

            switch (lables[i]) {
                case "MBook":
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_MBOOK_RECORDINGS_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Milestones":
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_MS_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Work Stages":
                    lablesP.add(lables[i]);
                    iconsP.add(icons[i]);
                    break;
                case "MBook History":

                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_MBOOK_HISTORY_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Documents":

                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_DOCUMENTS)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Check Measure":
                    lablesP.add(lables[i]);
                    iconsP.add(icons[i]);
                    break;
                case "Test Check":
                    lablesP.add(lables[i]);
                    iconsP.add(icons[i]);
                    break;

                case "QC Inspection":

                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_QC_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Pending Records":

                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_PENDING_RECORDS_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Field Report":
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_DPR_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Visual Audit":
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_VISUAL_AUDIT_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Bills":
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_BILL_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "BillTaxes":
                    lablesP.add(lables[i]);
                    iconsP.add(icons[i]);
                    break;

                case "EOAT":
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_EOAT_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Hindrance":
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_HINDRANCE_LIST)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "Retendering":
                    if (Utils.getPermission2(context, Utils.PERMISSION_MOB_RETENDERING)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
                case "New BOQs":
                    if (Utils.getPermission2(context, Utils.PERMISSION_BOQ_CREATE_NEW)) {
                        lablesP.add(lables[i]);
                        iconsP.add(icons[i]);
                    }
                    break;
            }
        }
        return lablesP.toArray(new String[lablesP.size()]);
    }

    @Override
    public void onItemClick(AdapterView<?> a, View v, int position, long id) {
        Fragment fragment = null;
        Bundle bundle = getArguments();

        switch (lablesP.get(position)) {
            case "MBook":
                fragment = new BOQListTabParent();
                break;

            case "MBook History":
                if (Utils.getPermission2(context, Utils.PERMISSION_MOB_MBOOK_HISTORY_LIST)) {
                    fragment = new MBookRecordsListFragment();

                } else {
                    Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
                }
                break;

            case "Check Measure":
                Objects.requireNonNull(bundle).putString("comingFrom", "work");
                if (/*loginDetails.isAdmin() || loginDetails.isSuperAdmin()||*/tempActive == 2) {
                    Toast.makeText(context, getResources().getString(R.string.permission_denied_asn), Toast.LENGTH_SHORT).show();
                } else if (!WorkDAO.allowForRecording(context, win_code)) {
                    Utils.showMessage(context, win_code, context.getContentResolver());
                } else {
                    fragment = new InboxFragmentOffline();
                }
                break;

            case "Test Check":

                if (!WorkDAO.allowForRecording(context, win_code)) {
                    Utils.showMessage(context, win_code, context.getContentResolver());
                } else {
                    fragment = new MBookTestCheckListFragment();
                }
                break;

            case "Milestones":
                fragment = new MilestonesListFragment();
                break;

            case "Work Stages":
                if (workEntity.getWinCode() != null)
                    Objects.requireNonNull(bundle).putString("winCode", workEntity.getWinCode());
                if (workEntity.getMainCategory() != null)
                    Objects.requireNonNull(bundle).putString("mainCategory", workEntity.getMainCategory());
                fragment = new WorkStagesProgressListFragment();
                break;

            case "QC Inspection":
                bundle.putStringArrayList("typeOfworks", typeOfWorks);
                fragment = new QCInspectionListFragment();
                break;
            case "New BOQs":
                fragment = new NewBOQListFragment();
                if (workEntity.getWinCode() != null)
                    Objects.requireNonNull(bundle).putString("winCode", workEntity.getWinCode());
                if (unreadCountEntity != null) {
                    Objects.requireNonNull(bundle).putInt("new_boq_count", unreadCountEntity.getNewBoqUnreadCount());
                }
                break;
            case "Documents":
                fragment = new DocumentsForALLViewFragment();
                Objects.requireNonNull(bundle).putInt("page_no", 1);
                break;

            case "Pending Records":
                fragment = new PendingRecordListFragment();
                break;

            case "Field Report":
                Objects.requireNonNull(bundle).putDouble("estimatedAmount", workEntity.getEstimateAmount());
                Objects.requireNonNull(bundle).putInt("unreadCount", unreadCountEntity.getDprsUnreadCount());
                fragment = new DPRListFragment();
                break;

            case "Visual Audit":
                fragment = new VisualAuditListFragment();
                break;

            case "Bills":

                Objects.requireNonNull(bundle).putString("stage", "BILLS");
                fragment = new BillsListFragment();

                break;
            case "BillTaxes":

                Objects.requireNonNull(bundle).putString("winCode", win_code);
                fragment = new BillTaxesFragment();

                break;
            case "EOAT":
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {

                    fragment = new EOATListFragment();
                    Objects.requireNonNull(bundle).putDouble("estimateAmount", workEntity.getEstimatedContractValue());
                } else {
                    Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
                }
                break;

            case "Hindrance":
                if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                    fragment = new HindranceListFragment();
                } else {
                    Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
                }
                break;
            case "Retendering":
                if (workEntity.isRetenderedWork() && workEntity.isLatestRetenderedWork()) {
                    fragment = new ConsolidationsTabs();
                } else {
                    Toast.makeText(context, getString(R.string.no_retender_info), Toast.LENGTH_LONG).show();
                }

                break;

            default:
                break;
        }
        Objects.requireNonNull(bundle).putString(Utils.FILE_NUMBER, workEntity.getFileNumber());

        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            String backStackName = fragment.getClass().getName();
            transaction.addToBackStack(backStackName);
            bundle.putBoolean("is_active_work", isActiveWork);
            bundle.putString("win_code", win_code);
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    private void getWorkInfo() {

        ContentResolver resolver = context.getContentResolver();
        workEntity = WorkDAO.loadWorkDetails(win_code, context);
        if (workEntity != null) {
            populateData();
        }
    }

    private void getWorksInfo() {

        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, win_code);
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));

        apiService.getWorkDetails(mobileRequestEntity).enqueue(new Callback<WorkEntity>() {
            @Override
            public void onResponse(@NonNull Call<WorkEntity> call, @NonNull Response<WorkEntity> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    workEntity = response.body();
                    try {
                        if (workEntity != null) {
                            populateData();
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<WorkEntity> call, @NonNull Throwable t) {
                Utils.failureCase(context, progressDialog, t.toString());
            }
        });

    }

    private void populateData() {
        ((MainActivity) context).setToolbarTitle(workEntity.getSubject());
        ((MainActivity) context).setAgreementAmount(workEntity.getAgreementAmount());
        workName_tv.setText(workEntity.getSubject());
        winCode_tv.setText(workEntity.getWinCode());
        natureOfWork_tv.setText(workEntity.getNatureOfWork());
        main_category_tv.setText(workEntity.getMainCategory());
        try {
            typeOfWork_tv.setText(workEntity.getWorkType().toString().replace(" ", "")
                    .replace("[", "").replace("]", ""));
            typeOfWorks.addAll(workEntity.getWorkType());

        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
        if (requireArguments().getString("areaDetails") != null) {
            setAreaDetails(requireArguments().getString("areaDetails"));
        } else {

            try {
                LinkedHashMap<String, String> map = new Gson().fromJson(workEntity.getAreas(), new TypeToken<LinkedHashMap<String, String>>() {
                }.getType());
                StringBuilder stringBuilder = new StringBuilder();
                ArrayList<String> keyList = new ArrayList(map.keySet());
                Collections.reverse(keyList);
                for (int i = keyList.size() - 1; i >= 0; i--) {
                    //get key
                    String key = keyList.get(i);
                    String value = map.get(key);
                    if (i != 0) {
                        stringBuilder.append(value).append(" -> ");
                    } else {
                        stringBuilder.append(value);

                    }
                }
                ward_tv.setText(stringBuilder.toString());
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
        estimateAmount_tv.setText(Utils.getAmount(workEntity.getEstimateAmount()));
        ecv_tv.setText(Utils.getAmount(workEntity.getEstimatedContractValue()));
        Utils.addFileNumberUI(context, workEntity.getWinCode(), workEntity.getFileNumber(), (ViewGroup) rootView, 2, true, true, 2, new float[]{0.48f, 0.05f, 0.47f}, R.color.background);
    }

    public void setAreaDetails(String areaDetails) {
        try {
            HashMap<String, String> map = new Gson().fromJson(areaDetails, new TypeToken<HashMap<String, String>>() {
            }.getType());
            StringBuilder stringBuilder = new StringBuilder();
            ArrayList<String> keyList = new ArrayList(map.keySet());
            for (int i = keyList.size() - 1; i >= 0; i--) {
                //get key
                String key = keyList.get(i);
                String value = map.get(key);
                if (i != 0) {
                    stringBuilder.append(value).append(" -> ");
                } else {
                    stringBuilder.append(value);

                }
            }
            ward_tv.setText(stringBuilder.toString());
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }
    }
}