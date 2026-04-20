package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.material.tabs.TabLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.widget.Toolbar;
import android.util.Base64;
import android.util.Base64OutputStream;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.CommissionerSanctionEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;

public class IWAFragment extends Fragment implements View.OnClickListener,
		Toolbar.OnMenuItemClickListener {

	private static CommissionerSanctionEntity commissionerSanctionEntity = null;
	APIService apiService;
	ProgressDialog progressDialog = null;
	String tempStatus = "";
	LinearLayout asnDetailsCv;
	View rootView;
	TextView comments_tv;
	LinearLayout mainContainer;
	View approvalComponentView;
	private Context context;
	private ImageView engineering_signature_iv;
	private Button submit_btn;
	private double estimationAmt;
	private Date date;
	private String phoneNumber, work_name;
	private String ulbId, ulbGradeId, specialType;
	private String estimationId, winCode;
	private String fileNumber;
	private InceptionViewFragment inceptionViewFragment;
	private RequisitionDetailsViewFragment requisitionDetailsViewFragment;
	private InternalWorkViewFragment internalWorkAprrovalViewFragment;
	private EstimationViewForSanctionFragment estimationViewForSanctionFragment;
	private DetailEstimationViewForSanctionFragment detailEstimationViewForSanctionFragment;
	private InPrincipleWAViewFragment inPrincipleWAViewFragment;
	private PreliminaryEstimateViewFragment preliminaryEstimateViewFragment;
	private TabLayout allTabs;
	private boolean isAdminSanctionedWork;
	private String status;
	private String udAsnLabel;
	private String detailedEstimationLabel;
	private String preliminaryEstimateLabel;
	private String inPrincipalWorkApprovalLabel;
	private String estimationLabel;
	private String inceptionLabel;
	private String requisition;

	/**
	 * Sending OTP request  when we click on Approve image, after submitting OTP successfully we get status.
	 * Based on status we are showing the Admin Sanction Layout.
	 */

	public static CommissionerSanctionEntity getASNData() {
		return commissionerSanctionEntity;
	}

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setRetainInstance(true);
	}

	@SuppressLint("SetTextI18n")
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

		rootView = inflater.inflate(R.layout.iwa_fragment, container, false);
//		rootView.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
		context = getActivity();

		mainContainer = rootView.findViewById(R.id.container);

		submit_btn = rootView.findViewById(R.id.submit_btn);
		engineering_signature_iv = rootView.findViewById(R.id.engg_signature_iv);
		TextView wincode_tv = rootView.findViewById(R.id.wincode_tv);
		TextView estimate_amt_tv = rootView.findViewById(R.id.est_amt_tv);
		allTabs = rootView.findViewById(R.id.result_tabs);
		TextView work_status_tv = rootView.findViewById(R.id.work_status_tv);
		TextView work_name_tv = rootView.findViewById(R.id.work_name_tv);
		work_name_tv.setText(getArguments().getString("workName"));
		apiService = ApiUtils.getAPIService();
		allTabs.setTabMode(TabLayout.MODE_SCROLLABLE);

		engineering_signature_iv.setOnClickListener(this);
		submit_btn.setOnClickListener(this);
		asnDetailsCv = (LinearLayout) rootView.findViewById(R.id.asnDetailsCv);

		submit_btn = (Button) rootView.findViewById(R.id.submit_btn);


		//date_tv.setOnClickListener(this);

		winCode = getArguments().getString("winCode");
		fileNumber = getArguments().getString("fileNumber");
		estimationId = getArguments().getString("id");
		phoneNumber = getArguments().getString("phoneNumber");
		estimationAmt = getArguments().getDouble("estimationAmount");
		((MainActivity) context).setEstimatedAmount(estimationAmt);

		status = getArguments().getString("status");
		work_name = getArguments().getString("workName");
		ulbId = getArguments().getString("ulbId");
		ulbGradeId = getArguments().getString("ulbGradeId");
		specialType = getArguments().getString("specialType");
		isAdminSanctionedWork = getArguments().getBoolean("isAdminSanctionedWork");
		estimate_amt_tv.setText(getString(R.string.estimate_amount) + " " + Utils.getAmount(estimationAmt));
		date = new Date();
		work_status_tv.setText(getString(R.string.status_lbl) + status);
		wincode_tv.setText("(" + winCode + ")");

		comments_tv = (TextView) rootView.findViewById(R.id.comments_tv);
		setHasOptionsMenu(true);

//        forward_to_tech_tv.setText("Forward to " + "" + SPHelper.getSP(context, "technicalSanctionLabel") + " :");

		getDynamicLabelNames();
		bindWidgetsWithAnEvent();
		setupTabLayout();


		if (getArguments()!=null&&getArguments().containsKey("nextApproverEmployeId")&&getArguments().getString("nextApproverEmployeId")!=null&&
				getArguments().getString("nextApproverEmployeId").equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
			approvalComponentView = ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.ASN.name(), winCode, estimationAmt, (ViewGroup) mainContainer, 1, "SUBMIT");

		}


		((MainActivity) context).setToolbarTitle("" + SPHelper.getSP(context, "adminSanctionLabel"));


		asnDetailsCv.setVisibility(View.GONE);
		if (isAdminSanctionedWork) {

			Utils.changeLableText(context, (ViewGroup) rootView, null);
		} else {
			Utils.changeLableName(context, (ViewGroup) rootView);
		}

		Utils.addFileNumberUI(context, winCode, fileNumber, (ViewGroup) rootView, 2, true, true, 2, null, R.color.background);


		return rootView;
	}

	private void bindWidgetsWithAnEvent() {
		allTabs.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
			@Override
			public void onTabSelected(TabLayout.Tab tab) {
				setCurrentTabFragment(tab.getPosition(), tab.getText().toString());
			}

			@Override
			public void onTabUnselected(TabLayout.Tab tab) {
			}

			@Override
			public void onTabReselected(TabLayout.Tab tab) {
			}
		});
	}

	private void getDynamicLabelNames() {
		udAsnLabel = SPHelper.getSP(getContext(), "udAsnLabel");
		preliminaryEstimateLabel = SPHelper.getSP(getContext(), "preliminaryEstimateLabel");
		estimationLabel = SPHelper.getSP(getContext(), "estimationLabel");
		detailedEstimationLabel = SPHelper.getSP(getContext(), "detailedEstimateLabelName");
		inPrincipalWorkApprovalLabel = SPHelper.getSP(getContext(), "inPrincipalWorkApprovalLabel");
		inceptionLabel = getString(R.string.inception);
		requisition = getString(R.string.requisition);
	}

	private void setCurrentTabFragment(int tabPosition, String tabTitle) {

		if (estimationLabel.equalsIgnoreCase(tabTitle)) {
			replaceFragment(estimationViewForSanctionFragment);
		} else
			if (udAsnLabel.equalsIgnoreCase(tabTitle)) {
				replaceFragment(internalWorkAprrovalViewFragment);

			} else
				if (detailedEstimationLabel.equalsIgnoreCase(tabTitle)) {
					replaceFragment(detailEstimationViewForSanctionFragment);

				} else
					if (preliminaryEstimateLabel.equalsIgnoreCase(tabTitle)) {
						replaceFragment(preliminaryEstimateViewFragment);

					} else
						if (inceptionLabel.equalsIgnoreCase(tabTitle)) {
							replaceFragment(inceptionViewFragment);

						} else
							if (inPrincipalWorkApprovalLabel.equalsIgnoreCase(tabTitle)) {
								replaceFragment(inPrincipleWAViewFragment);

							}else
							if (requisition.equalsIgnoreCase(tabTitle)) {
								replaceFragment(requisitionDetailsViewFragment);

							}
	}

	private void replaceFragment(Fragment fragment) {
		FragmentManager fm = getActivity().getSupportFragmentManager();
		FragmentTransaction ft = fm.beginTransaction();
		ft.replace(R.id.frame_container, fragment);
		ft.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
		ft.commit();
	}

	private void setupTabLayout() {
		boolean ispreliminaryTabadded=false;
		requisitionDetailsViewFragment = new RequisitionDetailsViewFragment();
		inceptionViewFragment = new InceptionViewFragment();
		estimationViewForSanctionFragment = new EstimationViewForSanctionFragment();
		detailEstimationViewForSanctionFragment = new DetailEstimationViewForSanctionFragment();
		inPrincipleWAViewFragment = new InPrincipleWAViewFragment();
		preliminaryEstimateViewFragment = new PreliminaryEstimateViewFragment();
		internalWorkAprrovalViewFragment = new InternalWorkViewFragment();


		Bundle bundle = new Bundle();
		bundle.putString("detailEstimatedId", estimationId);
		bundle.putString("winCode", winCode);
		bundle.putString("workFlowType", "DETAILED_ESTIMATION");
		bundle.putString("currentStatus", status);
		bundle.putBoolean("isFromASN", true);
		bundle.putBoolean("isFromDE", true);
		bundle.putString("nextApproverEmployeeId", "");
		bundle.putString("nextApproverDesignation", "");
		bundle.putString("nextApproverName", "");
		bundle.putBoolean("isFromASN", true);
		bundle.putBoolean("isFromAllViews", true);
		inceptionViewFragment.setArguments(bundle);
		estimationViewForSanctionFragment.setArguments(bundle);
		detailEstimationViewForSanctionFragment.setArguments(bundle);
		preliminaryEstimateViewFragment.setArguments(bundle);
		internalWorkAprrovalViewFragment.setArguments(bundle);
		requisitionDetailsViewFragment.setArguments(bundle);
		inPrincipleWAViewFragment.setArguments(bundle);

		allTabs.addTab(allTabs.newTab().setText(estimationLabel), true);
		if (Utils.isEnabled(context, Utils.MODULES.UDASN)){
			ispreliminaryTabadded=true;
			allTabs.addTab(allTabs.newTab().setText(preliminaryEstimateLabel));
			allTabs.addTab(allTabs.newTab().setText(udAsnLabel));

		}
//		allTabs.addTab(allTabs.newTab().setText(detailedEstimationLabel));
		allTabs.addTab(allTabs.newTab().setText(inceptionLabel));
		if (isAdminSanctionedWork){
			if (!ispreliminaryTabadded)allTabs.addTab(allTabs.newTab().setText(preliminaryEstimateLabel));
		}else {
			allTabs.addTab(allTabs.newTab().setText(detailedEstimationLabel));
		}


		if (SPHelper.getBooleanSP(context, context.getString(R.string.requisition))) {
			allTabs.addTab(allTabs.newTab().setText(requisition));
		} else {
			if (Utils.isEnabled(context, Utils.MODULES.IPWA)) {
				allTabs.addTab(allTabs.newTab().setText(inPrincipalWorkApprovalLabel));
			}
		}
	}

	@Override
	public void onClick(View v) {

	}

	@Override
	public void onStop() {
		((MainActivity) getActivity()).toolbar.getMenu().clear();

		super.onStop();
	}

	@Override
	public void onStart() {
		((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.asn_doc_and_log_menu);
		((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
		super.onStart();
	}

	@Override
	public void onResume() {
       /* ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.approval_log);
        ((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);
*/

		super.onResume();
	}


	@Override
	public boolean onMenuItemClick(MenuItem item) {

		// MenuItem menuItem = ((MainActivity) getActivity()).toolbar.getMenu().findItem(R.id.info);
		Bundle bundle = new Bundle();
		FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

		switch (item.getItemId()) {
		case R.id.info:
			Fragment fragment = new DocumentsForCommissioner();
			bundle.putInt("page_no", 1);
			bundle.putString("win_code", winCode);
			bundle.putString("id", estimationId);
			bundle.putString("phoneNumber", phoneNumber);
			bundle.putDouble("estimationAmount", estimationAmt);
			bundle.putString("status", status);
			bundle.putString("workName", work_name);
			bundle.putString("ulbId", ulbId);
			bundle.putString("ulbGradeId", ulbGradeId);
			bundle.putString("specialType", specialType);
			bundle.putBoolean("authorityStatus", false);
			Log.w("bundle", bundle.toString());
			FragmentTransaction transaction = manager.beginTransaction();
			String backStackName = fragment.getClass().getName();
			transaction.addToBackStack(backStackName);
			fragment.setArguments(bundle);
			transaction.replace(R.id.container, fragment);
			transaction.commit();
			break;
		case R.id.alert_messages:
			AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel(getContext(),winCode,Utils.MODULES.IPWA.name());
			alertsAndMessagesModel.getAlertsAndMessages(context,winCode,Utils.MODULES.ASN.name());
			break;

		case R.id.log:
			FragmentTransaction fragmentTransaction = manager.beginTransaction();
			bundle.putString("detailEstimatedId", estimationId);
			bundle.putString("winCode", winCode);
			bundle.putString("workFlowType", "DETAILED_ESTIMATION");
			DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
			historyListFragment.setArguments(bundle);
			historyListFragment.setCancelable(false);
			historyListFragment.show(fragmentTransaction, "Dialog");
			break;
		}
		return false;
	}


	private void showFileChooser() {
		Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
		intent.setType("*/*");
		//    intent.addCategory(Intent.CATEGORY_OPENABLE);

		try {
			startActivityForResult(intent, Utils.UPLOAD_FILE);
		} catch (android.content.ActivityNotFoundException ex) {
			// Potentially direct the user to the Market with a Dialog
			Toast.makeText(context, "Please install a File Manager.",
					Toast.LENGTH_SHORT).show();
		}
	}


	public String getStringFile(File f) {
		InputStream inputStream = null;
		String encodedFile = "", lastVal;
		try {
			inputStream = new FileInputStream(f.getAbsolutePath());

			byte[] buffer = new byte[10240];//specify the size to allow
			int bytesRead;
			ByteArrayOutputStream output = new ByteArrayOutputStream();
			Base64OutputStream output64 = new Base64OutputStream(output, Base64.DEFAULT);

			while ((bytesRead = inputStream.read(buffer)) != -1) {
				output64.write(buffer, 0, bytesRead);
			}
			output64.close();
			encodedFile = output.toString();
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
		lastVal = encodedFile;
		return lastVal;
	}


}