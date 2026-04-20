package com.leadwinner.gpms_upsida.fragments;


import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AdminSanctionToBeCheckedEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class IWAViewFragmentForAllViews extends Fragment implements View.OnClickListener,
		Toolbar.OnMenuItemClickListener {

	public static String ulbId, winCode, ulbGradeId, specialType, nextApproverEmployeeId,
			nextApproverDesignation, nextApproverName;
	private static Context context;
	APIService apiService;
	ProgressDialog progressDialog;
	LoginResponseEntity loginDetails;
	LinearLayout Maincontainer;
	View rootView;
	LinearLayout revisedASNLL;
	ListView revisedASNList;
	TextView showASNHistory_btn;
	double estimateAmt = 0;
	TextView wincode_tv, work_name_tv, estimate_amt_tv, work_status_tv;
	boolean isPreliminaryEstimate;
	private Button submit_btn;
	private String estimationId, work_name, status;
	private AdminSanctionToBeCheckedEntity adminSanctionToBeCheckedEntity;
	private InceptionViewFragment inceptionViewFragment;
	private EstimationViewForSanctionFragment estimationViewForSanctionFragment;
	private DetailEstimationViewForSanctionFragment detailEstimationViewForSanctionFragment;
	private PreliminaryEstimateViewFragment preliminaryEstimateViewFragment;
	private InPrincipleWAViewFragment inPrincipleWAViewFragment;
	private NestedScrollView  nestedScrollView;


	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setRetainInstance(true);
	}

	@SuppressLint("SetTextI18n")
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
		rootView = inflater.inflate(R.layout.iwa_view_for_all_fragments, container, false);

		context = getActivity();

		apiService = ApiUtils.getAPIService();
		loginDetails = Utils.getLoginDetails(context);

		submit_btn = (Button) rootView.findViewById(R.id.submit_btn);


		revisedASNLL = (LinearLayout) rootView.findViewById(R.id.revisedASNLL);
		revisedASNList = (ListView) rootView.findViewById(R.id.revisedASNList);
		showASNHistory_btn = (TextView) rootView.findViewById(R.id.showASNHistory_btn);
		showASNHistory_btn.setOnClickListener(this);
		Maincontainer = (LinearLayout) rootView.findViewById(R.id.layout_root);
		wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
		work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
		estimate_amt_tv = (TextView) rootView.findViewById(R.id.est_amt_tv);
		work_status_tv = (TextView) rootView.findViewById(R.id.work_status_tv);
		nestedScrollView = rootView.findViewById(R.id.nestedScrollView);
		//engineering_signature_iv.setOnClickListener(this);
		submit_btn.setOnClickListener(this);

		winCode = getArguments().getString("winCode");
		nextApproverEmployeeId = getArguments().getString("nextApproverEmployeeId");
		nextApproverDesignation = getArguments().getString("nextApproverDesignation");
		nextApproverName = getArguments().getString("nextApproverName");

			if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
				getProcurmentDetailsForView();
			} else {
				Toast.makeText(context, context.getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
			}


		((MainActivity) context).setToolbarTitle("" + SPHelper.getSP(context, "udAsnLabel"));


		Utils.changeLableText(context, (ViewGroup) rootView, null);

		return rootView;
	}

	private void getProcurmentDetailsForView() {
		final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
		APIService apiService = ApiUtils.getAPIService();

		apiService.getProcurementViewDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
				Log.e("responseeee", response.toString() + "     " + response.body());
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {
					JsonObject object = response.body().getAsJsonObject();
					ProcurementEntity procurementEntity = new Gson().fromJson(object, new TypeToken<ProcurementEntity>() {
					}.getType());
					if (procurementEntity != null) {
						try {


							try {
								status = procurementEntity.getStatus();
								estimateAmt = procurementEntity.getEstimatedAmount();
								work_name = procurementEntity.getWorkName();
								ulbId = "";
							} catch (Exception e) {
								Log.e(Utils.EXCEPTION, e.toString());
							}

							work_name_tv.setText(work_name);
							work_status_tv.setText(getString(R.string.status_lbl) + " " + status);
							wincode_tv.setText("(" + winCode + ")");


							estimate_amt_tv.setVisibility(View.VISIBLE);
							work_status_tv.setVisibility(View.VISIBLE);
							work_name_tv.setVisibility(View.VISIBLE);
							estimate_amt_tv.setText(getString(R.string.estimate_amount) + " " + Utils.getAmount(estimateAmt));
							isPreliminaryEstimate = procurementEntity.isPreliminaryEstimate();

							if (!getArguments().containsKey("isFromASN"))
								Utils.addFileNumberUI(context, winCode, procurementEntity.getFileNumber(), (ViewGroup) rootView, 2, true, true, 2, null, R.color.background);



						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}

					}
				} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string().toString();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context, "" + msg);
					}
			}

			@Override
			public void onFailure(Call<JsonElement> call, Throwable t) {
				Utils.failureCase(context, progressDialog, t.toString());
			}
		});
	}










	@Override
	public void onClick(View v) {
		Bundle bundle = new Bundle();
		bundle.putString("detailEstimatedId", estimationId);
		bundle.putString("winCode", winCode);
		bundle.putString("workFlowType", "DETAILED_ESTIMATION");

		switch (v.getId()) {
		case R.id.showASNHistory_btn: {
			if (revisedASNLL.getVisibility() == View.GONE) {
				revisedASNLL.setVisibility(View.VISIBLE);
				Utils.showRevisedASN(context, winCode, revisedASNList);
				showASNHistory_btn.setText("Hide History");

			} else {
				showASNHistory_btn.setText("Show History");
				revisedASNLL.setVisibility(View.GONE);


			}
			break;
		}
		}
	}

	@Override
	public void onStop() {
		((MainActivity) getActivity()).toolbar.getMenu().clear();

		super.onStop();
	}

	@Override
	public void onResume() {
		try {
			((MainActivity) getActivity()).toolbar.getMenu().clear();

		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
		((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.asn_doc_and_log_menu);
		((MainActivity) context).toolbar.setOnMenuItemClickListener(this);
		super.onResume();

	}

	@Override
	public boolean onMenuItemClick(MenuItem item) {
		Bundle bundle = new Bundle();
		FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

		switch (item.getItemId()) {
		case R.id.info:
			Fragment fragment = new DocumentsForCommissioner();
			bundle.putInt("page_no", 1);
			bundle.putString("win_code", winCode);
			bundle.putString("id", estimationId);
			bundle.putString("workName", work_name);
			bundle.putString("ulbId", ulbId);
			bundle.putString("ulbGradeId", ulbGradeId);
			bundle.putString("specialType", specialType);
			Log.w("bundle", bundle.toString());
			FragmentTransaction transaction = manager.beginTransaction();
			String backStackName = fragment.getClass().getName();
			transaction.addToBackStack(backStackName);
			fragment.setArguments(bundle);
			transaction.replace(R.id.container, fragment);
			transaction.commit();
			break;
		case R.id.log:
			FragmentTransaction fragmentTransaction = manager.beginTransaction();
			bundle.putString("detailEstimatedId", estimationId);
			bundle.putString("winCode", winCode);
			bundle.putString("workFlowType", "UDASN");
			DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
			historyListFragment.setArguments(bundle);
			historyListFragment.setCancelable(false);
			historyListFragment.show(fragmentTransaction, "Dialog");
			break;
		}
		return false;
	}

	public void show(final Context context, final JsonObject AsnOrGoDetails) {
		LayoutInflater inflater = LayoutInflater.from(context);
		View view2 = inflater.inflate(R.layout.udasn_details_view, null);
		Utils.changeLableText(context, (ViewGroup) view2, null);

		TextView admin_sanction_no_tv = (TextView) view2.findViewById(R.id.admin_sanction_no_tv);
		TextView admin_sanction_date_tv = (TextView) view2.findViewById(R.id.admin_sanction_date_tv);
		Spinner yearOfSanction_lable_spinner = (Spinner) view2.findViewById(R.id.yearOfSanction_lable_spinner);
		TextView admin_sanction_amount_ett = (TextView) view2.findViewById(R.id.admin_sanction_amount_ett);
		TextView asn_description_tv = (TextView) view2.findViewById(R.id.asn_description_tv);
		LinearLayout document_ll = (LinearLayout) view2.findViewById(R.id.document_ll);
		Button upload_btn = (Button) view2.findViewById(R.id.upload_tv);
		TextView document_tv = (TextView) view2.findViewById(R.id.document_tv);
		LinearLayout functions_tr = view2.findViewById(R.id.functions_tr);
		LinearLayout sub_scheme_tr = view2.findViewById(R.id.sub_scheme_tr);
		Utils.isModuleEnabled(context, Utils.MODULES.FUNC, functions_tr);
		Utils.isModuleEnabled(context, Utils.MODULES.SSCHM, sub_scheme_tr);


		TextView fundTypeTv = view2.findViewById(R.id.fundTypeTv);
		TextView budgetHeadTv = view2.findViewById(R.id.budgetHeadTv);
		TextView functionsTv = view2.findViewById(R.id.functionsTv);
		TextView schemeTv = view2.findViewById(R.id.schemeTv);
		TextView subSchemeTv = view2.findViewById(R.id.subSchemeTv);

		LinearLayout work_group_name_ll = (LinearLayout) view2.findViewById(R.id.work_group_name_ll);
		TextView work_group_name_tv = (TextView) view2.findViewById(R.id.work_group_name_tv);
		document_ll.setVisibility(View.GONE);
		work_group_name_ll.setVisibility(View.GONE);

		CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, Utils.getYearsDropdown());
		yearOfSanction_lable_spinner.setAdapter(adapter);
		try {


			admin_sanction_no_tv.setText(AsnOrGoDetails.get("udAsnNumber").getAsString());
			admin_sanction_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(AsnOrGoDetails.get("udAsnDate").getAsLong()));
			admin_sanction_amount_ett.setText(Utils.getAmount(AsnOrGoDetails.get("udAsnAmount").getAsDouble()));
			if (!AsnOrGoDetails.get("description").isJsonNull()) {
				asn_description_tv.setText(AsnOrGoDetails.get("description").getAsString());

			} else {
				asn_description_tv.setText("");

			}
			if (AsnOrGoDetails.has("workGroupName") && !AsnOrGoDetails.get("workGroupName").isJsonNull()) {
				work_group_name_tv.setText(AsnOrGoDetails.get("workGroupName").getAsString());
			} else {
				work_group_name_tv.setText("");

			}
			yearOfSanction_lable_spinner.setSelection(Utils.getYearsDropdown().indexOf(AsnOrGoDetails.get("yearOfSanction").getAsString()));
			yearOfSanction_lable_spinner.setEnabled(false);
			document_tv.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					if (!AsnOrGoDetails.get("udAsnFile").isJsonNull()) {
						try {
							Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + AsnOrGoDetails.get("udAsnFile").getAsString()));
							startActivity(browserIntent);
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
					}
				}
			});
			if (AsnOrGoDetails.get("udAsnFile").isJsonNull()) {
				document_tv.setVisibility(View.GONE);
			}
			if (AsnOrGoDetails.has("fund")
					&& !AsnOrGoDetails.get("fund").isJsonNull()) {
				fundTypeTv.setText(AsnOrGoDetails.get("fundCode").getAsString() + "-" + AsnOrGoDetails.get("fund").getAsString());
			} else {
				fundTypeTv.setText("-");
			}
			if (AsnOrGoDetails.has("budget")
					&& !AsnOrGoDetails.get("budget").isJsonNull()) {
				if (AsnOrGoDetails.has("budgetCode") && !AsnOrGoDetails.get("budgetCode").isJsonNull()) {
					budgetHeadTv.setText(AsnOrGoDetails.get("budgetCode").getAsString() + "-" + AsnOrGoDetails.get("budget").getAsString());
				} else {
					budgetHeadTv.setText(AsnOrGoDetails.get("budget").getAsString());


				}
			} else {
				budgetHeadTv.setText("-");

			}
			if (AsnOrGoDetails.has("function")
					&& !AsnOrGoDetails.get("function").isJsonNull()) {
				functionsTv.setText(AsnOrGoDetails.get("functionCode").getAsString() + "-" + AsnOrGoDetails.get("function").getAsString());
			} else {
				functionsTv.setText("-");

			}
			if (AsnOrGoDetails.has("scheme")
					&& !AsnOrGoDetails.get("scheme").isJsonNull()) {
				schemeTv.setText(AsnOrGoDetails.get("schemeCode").getAsString() + "-" + AsnOrGoDetails.get("scheme").getAsString());
			} else {
				schemeTv.setText("-");

			}
			if (AsnOrGoDetails.has("subScheme")
					&& !AsnOrGoDetails.get("subScheme").isJsonNull()) {
				subSchemeTv.setText(AsnOrGoDetails.get("subSchemeCode").getAsString() + "-" + AsnOrGoDetails.get("subScheme").getAsString());
			} else {
				subSchemeTv.setText("-");

			}


		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
		yearOfSanction_lable_spinner.setEnabled(false);

		Maincontainer.addView(view2);


	}


}