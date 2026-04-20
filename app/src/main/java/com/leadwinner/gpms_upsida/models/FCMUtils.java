package com.leadwinner.gpms_upsida.models;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.fragments.ArchiveWorksListFragment;
import com.leadwinner.gpms_upsida.fragments.BOQCreateFragment;
import com.leadwinner.gpms_upsida.fragments.BillDetailsFragment;
import com.leadwinner.gpms_upsida.fragments.DPRAllBoqViewFragment;
import com.leadwinner.gpms_upsida.fragments.EOATListFragment;
import com.leadwinner.gpms_upsida.fragments.FinancialBiddingViewFragment;
import com.leadwinner.gpms_upsida.fragments.FragmentAlertDialogForSync;
import com.leadwinner.gpms_upsida.fragments.FragmentWorksTabParent;
import com.leadwinner.gpms_upsida.fragments.HinderanceViewFragment;
import com.leadwinner.gpms_upsida.fragments.IWAFragment;
import com.leadwinner.gpms_upsida.fragments.InceptionViewFragment;
import com.leadwinner.gpms_upsida.fragments.InternalWorkAprrovalViewFragment;
import com.leadwinner.gpms_upsida.fragments.LOAApproveView;
import com.leadwinner.gpms_upsida.fragments.LineEstimationDetailsFragment;
import com.leadwinner.gpms_upsida.fragments.MBookRecordsViewFragmentNew;
import com.leadwinner.gpms_upsida.fragments.MileStoneBOQListFragment;
import com.leadwinner.gpms_upsida.fragments.NominationViewFragment;
import com.leadwinner.gpms_upsida.fragments.QCInspectionViewFragment;
import com.leadwinner.gpms_upsida.fragments.SuperAdminDashboardFragment;
import com.leadwinner.gpms_upsida.fragments.TESViewFragment;
import com.leadwinner.gpms_upsida.fragments.TSNViewFragment;
import com.leadwinner.gpms_upsida.fragments.VisualAuditViewFragment;
import com.leadwinner.gpms_upsida.fragments.WorkDetailsGridFragment;
import com.leadwinner.gpms_upsida.fragments.WorkslipDetailedFragment;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

public class FCMUtils {

    /**
     * F cm notification navigation.
     *
     * @param context                           the context
     * @param moduleName                        the module name
     * @param actions                           the actions
     * @param winCode                           the win code
     * @param referenceNumber                   the reference number
     * @param nextApproverEmployeeDesignationId the next approver employee designation id
     */
    public static void fCMNotificationNavigation(Context context, String moduleName, String actions, String winCode, String referenceNumber, String nextApproverEmployeeDesignationId) {
        Bundle bundle = new Bundle();
        Log.w("FCM", moduleName + " " + actions + " " + winCode + " " + referenceNumber + " " + nextApproverEmployeeDesignationId);
        if (winCode != null) {
            bundle.putString("winCode", winCode);
        }
        bundle.putBoolean("isFromFCM", true);
        Fragment fragment = null;
        if (moduleName.equals(Utils.NotificationModuleName.INCPTN_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            fragment = new InceptionViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.INCPTN_FLOW.getValue()) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            fragment = new InceptionViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(SPHelper.getSP(context, LabelUtils.ESTIMATION_LABEL)) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            fragment = new LineEstimationDetailsFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(SPHelper.getSP(context, LabelUtils.ESTIMATION_LABEL)) && actions.equals(Utils.NotificationActions.EDIT.toString())) {
            fragment = new LineEstimationDetailsFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, LabelUtils.ESTIMATION_LABEL)) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            fragment = new LineEstimationDetailsFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(SPHelper.getSP(context, LabelUtils.UD_ASN_LABEL)) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            fragment = new InternalWorkAprrovalViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(SPHelper.getSP(context, LabelUtils.ADMIN_SANCTION_LABEL)) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            fragment = new IWAFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(SPHelper.getSP(context, LabelUtils.TECHNICAL_SANCTION_LABEL)) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            fragment = new TSNViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.TES_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            fragment = new TESViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.TES_FLOW.getValue()) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            fragment = new TESViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.FB_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            fragment = new FinancialBiddingViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.FB_FLOW.getValue()) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            fragment = new FinancialBiddingViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.NOM_FLOW.getValue()) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            fragment = new NominationViewFragment();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.LOA_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
            }
            fragment = new LOAApproveView();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.LOA_EDIT.getValue()) && actions.equals(Utils.NotificationActions.EDIT.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
            }
            fragment = new LOAApproveView();
        } else if (moduleName.equals(Utils.NotificationModuleName.LOA_FLOW.getValue()) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
            }
            fragment = new LOAApproveView();
            fragment.setArguments(bundle);
            openNotificationFlowViewPage(fragment, context, nextApproverEmployeeDesignationId);
        } else if (moduleName.equals(Utils.NotificationModuleName.WO_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            bundle.putBoolean("is_active_work", false);
            bundle.putString("win_code", winCode);

            forceSync(context, new WorkDetailsGridFragment(), bundle);

        } else if (moduleName.equals(SPHelper.getSP(context, "newBoqLabel")) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("boqItemNumber", referenceNumber);
                bundle.putBoolean("isFromEdit", true);
            }
            fragment = new BOQCreateFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, "newBoqLabel")) && actions.equals(Utils.NotificationActions.EDIT.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("boqItemNumber", referenceNumber);
                bundle.putBoolean("isFromEdit", true);
            }
            fragment = new BOQCreateFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, "newBoqLabel")) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
            }
            fragment = new BOQCreateFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, "newBoqLabel")) && actions.equals(Utils.NotificationActions.DELETE.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("boqItemNumber", referenceNumber);
                bundle.putBoolean("isFromEdit", true);
            }
            fragment = new BOQCreateFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, "milestonesLabel")) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (referenceNumber != null) {
                bundle.putString("milestone_number", referenceNumber);
            }
            if (winCode != null) {
                bundle.putString("win_code", winCode);
            }
            forceSync(context, new MileStoneBOQListFragment(), bundle);

        } else if (moduleName.equals(SPHelper.getSP(context, "milestonesLabel")) && actions.equals(Utils.NotificationActions.EDIT.toString())) {
            if (referenceNumber != null) {
                bundle.putString("milestone_number", referenceNumber);
            }
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("win_code", winCode);
            }
            forceSync(context, new MileStoneBOQListFragment(), bundle);

        } else if (moduleName.equals(Utils.NotificationModuleName.MBR_SUBMIT.getValue()) && actions.equals(Utils.NotificationActions.SUBMIT.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("mb_record_id", referenceNumber);
            }
            fragment = new MBookRecordsViewFragmentNew();
        } else if (moduleName.equals(Utils.NotificationModuleName.MBR_CHECK_MEASURE.getValue()) && actions.equals(Utils.NotificationActions.CHECK_MEASURE.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("mb_record_id", referenceNumber);
            }
            fragment = new MBookRecordsViewFragmentNew();
        } else if (moduleName.equals(Utils.NotificationModuleName.MBR_TEST_CHECK.getValue()) && actions.equals(Utils.NotificationActions.TEST_CHECK.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("mb_record_id", referenceNumber);
            }
            fragment = new MBookRecordsViewFragmentNew();
        } else if (moduleName.equals(Utils.NotificationModuleName.BILL_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("bill_num", referenceNumber);
            }
            fragment = new BillDetailsFragment();
        } else if (moduleName.equals(Utils.NotificationModuleName.BILL_FLOW.getValue()) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("bill_num", referenceNumber);
            }
            fragment = new BillDetailsFragment();
        } else if (moduleName.equals(Utils.NotificationModuleName.WS_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("workslipRefNumber", referenceNumber);
            }
            fragment = new WorkslipDetailedFragment();
        } else if (moduleName.equals(Utils.NotificationModuleName.WS_FLOW.getValue()) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("workslipRefNumber", referenceNumber);
            }
            fragment = new WorkslipDetailedFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, "eoatLabel")) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("refNum", referenceNumber);
            }
            fragment = new EOATListFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, "eoatLabel")) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            if (winCode != null) {
                bundle.putString("win_code", winCode);
                bundle.putString("refNum", referenceNumber);
            }
            fragment = new EOATListFragment();
        } else if (moduleName.equals(Utils.NotificationModuleName.HINDRNC_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            fragment = new HinderanceViewFragment();
        } else if (moduleName.equals(Utils.NotificationModuleName.QC_INC_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (referenceNumber != null) {
                bundle.putString("qcReferenceNumber", referenceNumber);
            }
            fragment = new QCInspectionViewFragment();
        } else if (moduleName.equals(Utils.NotificationModuleName.QC_INC_FLOW.getValue()) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            if (referenceNumber != null) {
                bundle.putString("qcReferenceNumber", referenceNumber);
            }
            fragment = new QCInspectionViewFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, "dprLabel")) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (referenceNumber != null) {
                bundle.putString("dprReferenceNumber", referenceNumber);
            }
            fragment = new DPRAllBoqViewFragment();
        } else if (moduleName.equals(SPHelper.getSP(context, "dprLabel")) && actions.equals(Utils.NotificationActions.FLOW.toString())) {
            if (referenceNumber != null) {
                bundle.putString("dprReferenceNumber", referenceNumber);
            }
            fragment = new DPRAllBoqViewFragment();
        } else if (moduleName.equals(Utils.NotificationModuleName.VA_CREATE.getValue()) && actions.equals(Utils.NotificationActions.CREATE.toString())) {
            if (referenceNumber != null) {
                bundle.putString("visual_audit", referenceNumber);
            }
            fragment = new VisualAuditViewFragment();
        } else if (moduleName.equals(Utils.NotificationModuleName.WORK_ARCHIVE.getValue()) && actions.equals(Utils.NotificationActions.ARCHIVE.toString())) {

            fragment = new ArchiveWorksListFragment();
        } else {
            if (Utils.getPermission2(context, Utils.PERMISSION_MOB_ANALYTICS)) {
                fragment = new SuperAdminDashboardFragment();
            } else {
                fragment = new FragmentWorksTabParent();
            }
        }
        if (fragment != null) {
            fragment.setArguments(bundle);
            SPHelper.setSP(context, "fcmData", "-1");
            FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack(fragment.getClass().getName());
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }

    }

    /**
     * Open notification flow view page.
     *
     * @param fragment                          the fragment
     * @param context                           the context
     * @param nextApproverEmployeeDesignationId the next approver employee designation id
     */
    public static void openNotificationFlowViewPage(Fragment fragment, Context context, String nextApproverEmployeeDesignationId) {
        Fragment fragment1 = null;
        if (nextApproverEmployeeDesignationId != null && nextApproverEmployeeDesignationId.equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
            fragment1 = fragment;
        } else {
            if (Utils.getPermission2(context, Utils.PERMISSION_MOB_ANALYTICS)) {
                fragment1 = new SuperAdminDashboardFragment();
            } else {
                fragment1 = new FragmentWorksTabParent();
            }
        }
        SPHelper.setSP(context, "fcmData", "-1");
        FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.addToBackStack(fragment1.getClass().getName());
        transaction.replace(R.id.container, fragment1);
        transaction.commit();
    }

    private static void forceSync(Context context, Fragment fragment, Bundle bundle) {
        try {
            if (NetworkConnectivityUtils.checkForNetworkConnectivity(GPMSApplication.getAct())) {
                fragment.setArguments(bundle);
                showConfirmationDialog(context, fragment);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Show confirmation dialog.
     *
     * @param context  the context
     * @param fragment the fragment
     */
    public static void showConfirmationDialog(Context context, Fragment fragment) {

        SPHelper.setSP(context, "fcmData", "-1");
        FragmentAlertDialogForSync dialog = FragmentAlertDialogForSync.newInstance(
                context.getString(R.string.please_Wait), fragment);
        dialog.show(((FragmentActivity) context).getSupportFragmentManager(), "dialog");

    }
}
