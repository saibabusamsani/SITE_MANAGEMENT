package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.FinancialBidContratorAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationParentEntity;
import com.leadwinner.gpms_upsida.dao.entity.FinancialBidContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.TESApprovalEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FinancialBiddingViewFragment extends Fragment implements View.OnClickListener,
		FragmentAlertDialogForAsnAndTsn.ConfirmSubmissionListener,
		OTPFragment.OTPDialogListener, Toolbar.OnMenuItemClickListener {


	View view;
	APIService apiService;
	JsonArray contractorData;
	String winCode = "WIN/270/2018-19", workName = "aaa";
	LoginResponseEntity loginDetails;
	View view_forward, view_approve, view_revert, view_recall;
	ArrayList<FinancialBidContractorEntity> contractorList;
	String btnStatus = "Submit";
	private Context context;
	private ProgressDialog progressDialog;
	private TextView work_name_tv, wincode_tv,  tender_date_tv, estimated_cost_tv, ecv_value_tv, half_ecv_tv;
	private TextView contractor_tv, approval_logs_tv,  other_tv;
	private Spinner designation_spn, employee_spn, revert_employee_spn;
	private EditText comments_et;
	private Button submit_btn;
	private TESApprovalEntity approvalEntity;
	private DesignationParentEntity designationParentEntity = null;
	private boolean signatureCaptured = false;
	private int typeOfQuotation = 0;
	private boolean isRecalledForTender = false;
	private boolean isFinancialBidStageCompleted = false;
	private boolean isProcurementCreated = false;
	private LinearLayout card_view_ll;
	private RecyclerView rv_contractor_list;
	private FinancialBidContratorAdapter contratorAdapter;
	private TextView tv_forward_lable;
	private LinearLayout recall_tv;
	private double estimate_amount;
	private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity;
	private LinearLayout Maincontainer;


	@Nullable
	@Override
	public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		view = inflater.inflate(R.layout.financial_bidding_view_fragment, container, false);
		context = getActivity();
		init();
		((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.finance_bidding));
		apiService = ApiUtils.getAPIService();
		if (getArguments() != null) {
			winCode = getArguments().getString("winCode");
		} else {
			winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
		}
		((MainActivity)(context)).setAllStagesWorkWincode(winCode);
		approvalEntity = new TESApprovalEntity();

		loginDetails = Utils.getLoginDetails(context);

		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			getFinancialBiddingData();
		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}
		// showTableData();
		Utils.changeLableName(context, (ViewGroup) view);
//		addMenuItem();
		return view;
	}
//	public void addMenuItem(){
//		AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
//				(context,winCode, Utils.MODULES.FB.name(),R.menu.alerts_messages);
//
//	}
	@Override
	public boolean onMenuItemClick(MenuItem item) {
		Bundle bundle = new Bundle();
		FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
		switch (item.getItemId()) {

			case R.id.alert_messages:
				AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel(getContext(), winCode, Utils.MODULES.FB.name());
				alertsAndMessagesModel.getAlertsAndMessages(context, winCode, Utils.MODULES.FB.name());
				break;
			default:
				break;
		}
		return false;
	}

	@Override
	public void onStart() {
		super.onStart();
        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.alerts_messages);
		((MainActivity) getActivity()).toolbar.setOnMenuItemClickListener(this);

	}
	@Override
	public void onStop() {
		((MainActivity) getActivity()).toolbar.getMenu().clear();
		setHasOptionsMenu(false);
		super.onStop();
	}
	@Override
	public void onDestroyView() {
		super.onDestroyView();
		try {
			((MainActivity) getActivity()).toolbar.getMenu().clear();
			setHasOptionsMenu(false);
		}catch (Exception e){
		}
	}


	private void getFinancialBiddingData() {
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
		mobileRequestEntity.setWinCode(winCode);
		progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		apiService.getFinancialBidListData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
				Log.w("Http", "" + response.toString());
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {
					if (response != null) {
						JsonObject object = response.body().getAsJsonObject();

						populateData(object);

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
					} else {
						Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
					}
			}

			@Override
			public void onFailure(Call<JsonElement> call, Throwable t) {
				//Log.w("Http", "" + t.toString());
				progressDialog.dismiss();
			}
		});
	}

	private void init() {
		Maincontainer =  view.findViewById(R.id.container);
		recall_tv =  view.findViewById(R.id.recall_tv);
		tv_forward_lable =  view.findViewById(R.id.tv_forward_lable);
		rv_contractor_list =  view.findViewById(R.id.recycler_view);
		work_name_tv =  view.findViewById(R.id.work_name_tv);
		wincode_tv =  view.findViewById(R.id.wincode_tv);
		tender_date_tv =  view.findViewById(R.id.tender_date_tv);
		estimated_cost_tv =  view.findViewById(R.id.estimated_cost_tv);
		ecv_value_tv =  view.findViewById(R.id.ecv_value_tv);
		approval_logs_tv =  view.findViewById(R.id.approval_logs_tv);
		other_tv =  view.findViewById(R.id.other_tv);
		approval_logs_tv.setOnClickListener(this);
		other_tv.setOnClickListener(this);


		card_view_ll =  view.findViewById(R.id.card_view_ll);

		designation_spn =  view.findViewById(R.id.designation_spinner);
		employee_spn =  view.findViewById(R.id.employee_spinner);
		revert_employee_spn =  view.findViewById(R.id.revert_employee_spinner);
		comments_et =  view.findViewById(R.id.comments_et);
		submit_btn =  view.findViewById(R.id.submit_btn);


		submit_btn.setOnClickListener(this);
		recall_tv.setOnClickListener(this);


	}

	private void populateData(JsonObject object) {

		try {

			JsonObject infoObj = new Gson().fromJson(object.get("info"), new TypeToken<JsonObject>() {
			}.getType());

			contractorList = new Gson().fromJson(object.get("contractorSelectionProcessEntities"), new TypeToken<List<FinancialBidContractorEntity>>() {
			}.getType());

			try {
				isRecalledForTender = infoObj.get("isRecalledForTender").getAsBoolean();
				isFinancialBidStageCompleted = infoObj.get("isFinancialBidStageCompleted").getAsBoolean();
				isProcurementCreated = infoObj.get("isProcurementCreated").getAsBoolean();
				typeOfQuotation = infoObj.get("typeOfQuotation").getAsInt();

				SPHelper.setSP(context, "winCodeFB", winCode);
				SPHelper.setSP(context, "worknameFB", infoObj.get("workName").getAsString());
			} catch (Exception e) {
				Log.e(Utils.EXCEPTION, e.toString());
			}


			boolean hasRecallHistory = infoObj.get("hasRecallHistory").getAsBoolean();
			if (hasRecallHistory) {
				recall_tv.setVisibility(View.VISIBLE);
			}

			contratorAdapter = new FinancialBidContratorAdapter(false, typeOfQuotation, isRecalledForTender, isFinancialBidStageCompleted, winCode, contractorList, getContext()
					, new FinancialBidContratorAdapter.OnItemClickListener() {

				@Override
				public void onItemClick(View view, int position, FinancialBidContractorEntity entity) {

					//  Toast.makeText(context, "clicked : "+position, Toast.LENGTH_SHORT).show();
					CheckBox cbx = (CheckBox) view.findViewById(R.id.check_box_suggestion);

					if (!isFinancialBidStageCompleted) {
						if (entity.isSelected()) {
							if (authorityStatusWithWorkFlowEntity.isApprovalStatus()) {
								for (int i = 0; i < contractorList.size(); i++) {
									contractorList.get(i).setSelected(false);
									RecyclerView.ViewHolder holder = rv_contractor_list.findViewHolderForAdapterPosition(i);
									View view1 = holder.itemView;
									CheckBox cb = (CheckBox) view1.findViewById(R.id.check_box_suggestion);
									cb.setChecked(false);
								}
								CheckBox cb = (CheckBox) view.findViewById(R.id.check_box_suggestion);
								cb.setChecked(false);
								entity.setSelected(false);
							}
							((MainActivity) context).setContractorSelectionProcessEntities(contractorList);

						} else {
							if (authorityStatusWithWorkFlowEntity.isApprovalStatus()) {
								for (int i = 0; i < contractorList.size(); i++) {
									contractorList.get(i).setSelected(false);
									RecyclerView.ViewHolder holder = rv_contractor_list.findViewHolderForAdapterPosition(i);
									View view1 = holder.itemView;
									CheckBox cb = (CheckBox) view1.findViewById(R.id.check_box_suggestion);
									cb.setChecked(false);
								}
								CheckBox cb = (CheckBox) view.findViewById(R.id.check_box_suggestion);
								cb.setChecked(true);
								entity.setSelected(true);
								entity.setRecommendedBy(loginDetails.getEmployeeDesignationId());

							} else {
								entity.setSelected(false);
								entity.setRecommendedBy(loginDetails.getEmployeeDesignationId());
							}
							((MainActivity) context).setContractorSelectionProcessEntities(contractorList);

						}
					}

					contratorAdapter.notifyDataSetChanged();
				}
			});
			((MainActivity) context).setContractorSelectionProcessEntities(contractorList);
			rv_contractor_list.setAdapter(contratorAdapter);
			rv_contractor_list.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));


			work_name_tv.setText( infoObj.get("workName").getAsString());
			wincode_tv.setText( infoObj.get("winCode").getAsString());
			estimate_amount = infoObj.get("estimatedAmount").getAsDouble();

			//  tender_number_tv.setText( infoObj.get("nitNumber").getAsString());
			//  tender_date_tv.setText( Utils.getStatusHistoryFormattedDate(new Date(infoObj.get("nitDate").getAsLong())));
			//   estimated_cost_tv.setText( Utils.getAmount(infoObj.get("estimatedAmount").getAsDouble()));
			//   double ecv_amount = infoObj.get("estimatedContractValue").getAsDouble();
			//  ecv_value_tv.setText( Utils.getAmount(ecv_amount));
			//  half_ecv_tv.setText( Utils.getAmount(ecv_amount / 2));

			try {
				contractorData = new Gson().fromJson(object.get("contractorSelectionProcessEntities"), new TypeToken<JsonArray>() {
				}.getType());

				//  showTableData(array1);

			} catch (Exception e) {
				e.getMessage();
			}
			((MainActivity) context).setRecalledForTender(isRecalledForTender);
			Log.i("FinBid", isFinancialBidStageCompleted + "  " + infoObj.get("nextApproverEmployeeId").getAsString() + "  ");
			if (!isFinancialBidStageCompleted && infoObj.get("nextApproverEmployeeId")
					.getAsString().equals(loginDetails.getEmployeeDesignationId()))// loginDetails.getDesignationId() == 2
			{
				submit_btn.setVisibility(View.GONE);
				ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.FB.name(), winCode, estimate_amount, (ViewGroup) Maincontainer, 1, "SUBMIT");

			}else if (isFinancialBidStageCompleted && infoObj.get("nextApproverEmployeeId")
					.getAsString().equals(loginDetails.getEmployeeDesignationId())){
				try {
					ArrayList<FinancialBidContractorEntity> contractorReqList = new Gson().fromJson(contractorData, new TypeToken<List<FinancialBidContractorEntity>>() {
					}.getType());
					((MainActivity) context).setContractorSelectionProcessEntities(contractorReqList);
				} catch (Exception e) {
					Log.e(Utils.EXCEPTION, e.toString());
				}
				((MainActivity)context).setFromFarwordApproved(true);
				ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.FB.name(), winCode, estimate_amount, (ViewGroup) Maincontainer, 1, "SUBMIT");

			}

			if (!infoObj.get("fileNumber").isJsonNull()) {
				Utils.addFileNumberUI(context, infoObj.get("winCode").getAsString(), infoObj.get("fileNumber").getAsString(), (ViewGroup) view, 4, true, true, 2, new float[]{0.47f, 0.05f, 0.48f}, R.color.background);
			} else {
				Utils.addFileNumberUI(context, infoObj.get("winCode").getAsString(), " - ", (ViewGroup) view, 4, true, true, 2, new float[]{0.47f, 0.05f, 0.48f}, R.color.background);
			}
			sendRequestForAuthorityStatus();

		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
	}

	public void sendRequestForAuthorityStatus() {
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
		mobileRequestEntity.setEsimatedAmount(estimate_amount);
		mobileRequestEntity.setWinCode(winCode);
		mobileRequestEntity.setType(4);
		progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));

		APIService apiService = ApiUtils.getAPIService();
		apiService.getAuthorityStatus(mobileRequestEntity).enqueue(new Callback<AuthorityStatusWithWorkFlowEntity>() {
			@Override
			public void onResponse(Call<AuthorityStatusWithWorkFlowEntity> call, Response<AuthorityStatusWithWorkFlowEntity> response) {
				Log.w("Http",  response.toString());
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {
					authorityStatusWithWorkFlowEntity = response.body();
					if (authorityStatusWithWorkFlowEntity != null) {
//                        showButtons();
					}
				} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string().toString();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context,  msg);
					} else {
						Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
					}
			}

			@Override
			public void onFailure(Call<AuthorityStatusWithWorkFlowEntity> call, Throwable t) {
				Utils.failureCase(context, progressDialog, t.toString());
			}
		});
	}

	@Override
	public void onClick(View view) {
		Fragment fragment = null;
		Bundle bundle = new Bundle();
		switch (view.getId()) {

		case R.id.recall_tv:
			((MainActivity) context).setAllStagesWorkWincode(winCode);
			((MainActivity) context).setProcurementCreated(false);
			fragment = new RecalledHistoryFragment();
			break;

		case R.id.contractor_tv:
			if (contractorList != null && contractorList.size() > 0) {
				SPHelper.setSP(context, "contractorList", new Gson().toJson(contractorList));
				fragment = new FinancialBiddingContractorListFragment();
			}
			break;
		case R.id.approval_logs_tv:
			FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

			FragmentTransaction fragmentTransaction = manager.beginTransaction();
			bundle.putString("detailEstimatedId", "");
			bundle.putString("winCode", winCode);
			bundle.putString("workFlowType", "FB");

			bundle.putString("referenceNumber", ((MainActivity) context).getReferenceNumber());
			DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
			historyListFragment.setArguments(bundle);
			historyListFragment.setCancelable(false);
			historyListFragment.show(fragmentTransaction, "Dialog");

			break;
		case R.id.documents_tv:
			bundle.putInt("page_no", 1);
			bundle.putString("win_code", winCode);
			bundle.putString("work_name", workName);
			fragment = new DocumentsListFragment();

			break;
		case R.id.other_tv:
			bundle.putString("winCode", winCode);
			((MainActivity) context).setAllStagesWorkWincode(winCode);
			((MainActivity) context).setProcurementCreated(false);
			((MainActivity) context).setType(7);
			fragment = new AllTabsViewFragment();

			break;

		case R.id.engg_signature_iv:
			Intent intent = new Intent(context, SignatureActivity.class);
			startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
			break;

		case R.id.submit_btn:
		}
		if (fragment != null) {
			FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
			FragmentTransaction transaction = manager.beginTransaction();
			String backStackName = fragment.getClass().getName();
			fragment.setArguments(bundle);
			transaction.addToBackStack(backStackName);
			transaction.replace(R.id.container, fragment);
			transaction.commit();
		}
	}


	@Override
	public void onFinishedOTPDialog(String otp, boolean status) {
		if (status) {
		}
	}


	/**
	 * In Confirmation Dialog we are passing info to  FragmentAlertDialogForAsnAndTsn.class fragment
	 * to show information before submitting
	 */


	@Override
	public void onConfirmation(boolean status) {

	}


	@Override
	public void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
		if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE
				&& resultCode == Activity.RESULT_OK) {
			String path = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);

			String encodedImage = Utils.convertToBase64Sign(path);
			Drawable sign = Drawable.createFromPath(path);
			approvalEntity.setSignature(encodedImage);
			signatureCaptured = true;
		}
		super.onActivityResult(requestCode, resultCode, data);
	}


}
