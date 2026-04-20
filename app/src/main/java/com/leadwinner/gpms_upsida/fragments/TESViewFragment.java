package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.CustomSpinnerForEoatDesiAdapter;
import com.leadwinner.gpms_upsida.dao.UnreadCountDAO;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityStatusWithWorkFlowEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.DesignationParentEntity;
import com.leadwinner.gpms_upsida.dao.entity.EmployeNamesListEntity;
import com.leadwinner.gpms_upsida.dao.entity.FinancialBidContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.RevertDesignationEntity;
import com.leadwinner.gpms_upsida.dao.entity.TESApprovalEntity;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountForAllEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TESViewFragment extends Fragment implements View.OnClickListener,
		FragmentAlertDialogForAsnAndTsn.ConfirmSubmissionListener,
		OTPFragment.OTPDialogListener {

	View view;
	APIService apiService;
	JsonArray contractorData;
	JsonArray nitParameterData;
	String winCode = "WIN/270/2018-19", workName = "aaa";
	LoginResponseEntity loginDetails;
	View view_forward, view_approve, view_revert, view_recall, view_recall_history;
	List<FinancialBidContractorEntity> contractorReqList = new ArrayList();
	String btnStatus = "Submit";
	private Context context;
	private ProgressDialog progressDialog;
	private TextView work_name_tv, wincode_tv, tender_number_tv, tender_date_tv, estimated_cost_tv,
			type_of_cover_tv, type_of_quotation_tv, ecv_value_tv, half_ecv_tv, nit_date_tv, nit_number_tv;
	private TextView contractor_tv, approval_logs_tv, documents_tv, other_tv;
	private LinearLayout recall_tv;
	private Spinner designation_spn, employee_spn, revert_employee_spn;
	private EditText comments_et;
	private Button submit_btn;
	private LinearLayout comment_ll, selection_LL, flow_ll, revert_ll;
	private String selectedDesignationId = null;
	private List<EmployeNamesListEntity> employeeNamesList = null;
	private String employeeId = "-1";
	private String toEmpdesignationName = " - ";
	private String toEmpName = " - ";
	private List<RevertDesignationEntity> revertDesignationEntity;
	private Spinner mode_of_selection_spinner;
	private TESApprovalEntity approvalEntity;
	private DesignationParentEntity designationParentEntity = null;
	private boolean signatureCaptured = false;
	private int typeOfCover = 0;
	private boolean isTechnicalEvalutionStageCompleted = false;
	private boolean isSentForFinancialBidApproval = false;
	private boolean hasContractors = false;
	private boolean isRecalledForTender = false;
	private boolean isSentForTechnicalEvalutionApproval = false;
	private LinearLayout card_view_ll;
	private CardView card_view;
	private TextView comments_tv;
	private double estimate_amount;
	private AuthorityStatusWithWorkFlowEntity authorityStatusWithWorkFlowEntity;
	private LinearLayout Maincontainer;


	@Nullable
	@Override
	public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		if (view == null) {
			view = inflater.inflate(R.layout.tes_view_fragment, container, false);
			context = getActivity();
			init();
			((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.technical_evaluation_statement));
			apiService = ApiUtils.getAPIService();
			if (getArguments() != null) {
				winCode = getArguments().getString("winCode");
			} else {
				winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
			}
			Log.w("******", "" + winCode);

			approvalEntity = new TESApprovalEntity();

			loginDetails = Utils.getLoginDetails(context);

			if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
				getTESListData();
			} else {
				Toast.makeText(getActivity(),
						getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
						.show();
			}
			// showTableData();
		}

		Utils.changeLableName(context, (ViewGroup) view);
		comments_tv = view.findViewById(R.id.comments_tv);

		return view;
	}

	private void init() {

		Maincontainer = view.findViewById(R.id.container);

		type_of_cover_tv = view.findViewById(R.id.type_of_cover_tv);
		type_of_quotation_tv = view.findViewById(R.id.type_of_quotation_tv);
		view_recall_history = view.findViewById(R.id.view_recall_history);
		recall_tv = view.findViewById(R.id.recall_tv);
		work_name_tv = view.findViewById(R.id.work_name_tv);
		wincode_tv = view.findViewById(R.id.wincode_tv);
		tender_number_tv = view.findViewById(R.id.tender_number_tv);
		tender_date_tv = view.findViewById(R.id.tender_date_tv);
		estimated_cost_tv = view.findViewById(R.id.estimated_cost_tv);
		ecv_value_tv = view.findViewById(R.id.ecv_value_tv);
		half_ecv_tv = view.findViewById(R.id.half_ecv_tv);
		contractor_tv = view.findViewById(R.id.contractor_tv);
		approval_logs_tv = view.findViewById(R.id.approval_logs_tv);
		documents_tv = view.findViewById(R.id.documents_tv);
		other_tv = view.findViewById(R.id.other_tv);
		nit_date_tv = view.findViewById(R.id.nit_date_tv);
		nit_number_tv = view.findViewById(R.id.nit_number_tv);

		contractor_tv.setOnClickListener(this);
		approval_logs_tv.setOnClickListener(this);
		documents_tv.setOnClickListener(this);
		other_tv.setOnClickListener(this);
		recall_tv.setOnClickListener(this);


		card_view_ll = view.findViewById(R.id.card_view_ll);
		card_view = view.findViewById(R.id.card_view);

		designation_spn = view.findViewById(R.id.designation_spinner);
		employee_spn = view.findViewById(R.id.employee_spinner);
		revert_employee_spn = view.findViewById(R.id.revert_employee_spinner);
		mode_of_selection_spinner = view.findViewById(R.id.mode_of_selection_spinner);
		comments_et = view.findViewById(R.id.comments_et);
		submit_btn = view.findViewById(R.id.submit_btn);


		submit_btn.setOnClickListener(this);


		Utils.changeLableName(context, (ViewGroup) view);

	}

	private void getTESListData() {
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
		progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		apiService.getTESViewData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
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

	private void populateData(JsonObject object) {

		try {

			JsonObject infoObj = new Gson().fromJson(object.get("info"), new TypeToken<JsonObject>() {
			}.getType());
			Log.w("infoObj", "" + infoObj.toString());


			try {
				typeOfCover = infoObj.get("typeOfCover").getAsInt();
				isTechnicalEvalutionStageCompleted = infoObj.get("isTechnicalEvalutionStageCompleted").getAsBoolean();
				isSentForFinancialBidApproval = infoObj.get("isSentForFinancialBidApproval").getAsBoolean();
				hasContractors = infoObj.get("hasContractors").getAsBoolean();
				isRecalledForTender = infoObj.get("isRecalledForTender").getAsBoolean();
				((MainActivity) context).setRecalledForTender(isRecalledForTender);
				isSentForTechnicalEvalutionApproval = infoObj.get("isSentForTechnicalEvalutionApproval").getAsBoolean();

				boolean hasRecallHistory = infoObj.get("hasRecallHistory").getAsBoolean();
				if (hasRecallHistory) {
					view_recall_history.setVisibility(View.VISIBLE);
					recall_tv.setVisibility(View.VISIBLE);
				}


			} catch (Exception e) {
				Log.e(Utils.EXCEPTION, e.toString());
			}

			work_name_tv.setText(infoObj.get("workName").getAsString());
			wincode_tv.setText(infoObj.get("winCode").getAsString());
			if (typeOfCover == 1) {
				type_of_cover_tv.setText("Single Cover");

			} else {
				type_of_cover_tv.setText("Double Cover");

			}
			if (infoObj.get("typeOfQuotation").getAsInt() == 1) {
				type_of_quotation_tv.setText("Work Level");
			} else {
				type_of_quotation_tv.setText("Item Level");
			}

			if (!infoObj.get("tenderNumber").isJsonNull()) {
				tender_number_tv.setText(infoObj.get("tenderNumber").getAsString());

			} else {
				tender_number_tv.setText(" - ");

			}
			if (!infoObj.get("tenderDate").isJsonNull()) {
				tender_date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(infoObj.get("tenderDate").getAsLong())));

			} else {
				tender_date_tv.setText(" - ");

			}
			if (!infoObj.get("nitNumber").isJsonNull()) {
				nit_number_tv.setText(infoObj.get("nitNumber").getAsString());

			} else {
				nit_number_tv.setText(" - ");

			}
			if (!infoObj.get("nitDate").isJsonNull()) {
				nit_date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(infoObj.get("nitDate").getAsLong())));

			} else {
				nit_date_tv.setText(" - ");

			}


			estimated_cost_tv.setText(Utils.getAmount(infoObj.get("estimatedAmount").getAsDouble()));
			double ecv_amount = infoObj.get("estimatedContractValue").getAsDouble();
			ecv_value_tv.setText(Utils.getAmount(ecv_amount));
			half_ecv_tv.setText(Utils.getAmount(ecv_amount / 2));
			estimate_amount = infoObj.get("estimatedAmount").getAsDouble();

			try {
				contractorData = new Gson().fromJson(object.get("contractorSelectionProcessEntities"), new TypeToken<JsonArray>() {
				}.getType());

				//  showTableData(array1);

			} catch (Exception e) {
				e.getMessage();
			}

			try {

				JsonObject infoObj1 = new Gson().fromJson(object.get("info"), new TypeToken<JsonObject>() {
				}.getType());

				nitParameterData = new Gson().fromJson(infoObj1.get("parameters"), new TypeToken<JsonArray>() {
				}.getType());

			} catch (Exception e) {
				e.getMessage();
			}

			((MainActivity) context).setTypeOfCover(typeOfCover);
			if (infoObj.has("nextApproverEmployeeId")
                    && infoObj.get("nextApproverEmployeeId").getAsString().equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
				if (!isTechnicalEvalutionStageCompleted
						&& isSentForTechnicalEvalutionApproval
						&& !isSentForFinancialBidApproval)//loginDetails.getDesignationId() == 2
				{
					submit_btn.setVisibility(View.GONE);
					ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.TES.name(), winCode, estimate_amount, (ViewGroup) Maincontainer, 1, "SUBMIT");

				}else if(isTechnicalEvalutionStageCompleted
                        && isSentForTechnicalEvalutionApproval
                        && !isSentForFinancialBidApproval) {
					try {
						ArrayList<FinancialBidContractorEntity> contractorReqList = new Gson().fromJson(contractorData, new TypeToken<List<FinancialBidContractorEntity>>() {
						}.getType());
						((MainActivity) context).setContractorSelectionProcessEntities(contractorReqList);

					} catch (Exception e) {
						Log.e(Utils.EXCEPTION, e.toString());
					}
                    ((MainActivity)context).setFromFarwordApproved(true);
                    ApprovalFlowHelper.loadApprovalView(context, Utils.ApprovalStages.TES.name(), winCode, estimate_amount, (ViewGroup) Maincontainer, 1, "SUBMIT");

                }
			} else {
				submit_btn.setVisibility(View.GONE);

			}

			if (infoObj.has("fileNumber") && !infoObj.get("fileNumber").isJsonNull()) {
				Utils.addFileNumberUI(context, winCode, infoObj.get("fileNumber").getAsString(), (ViewGroup) view, 4, true, true, 2, new float[]{0.47f, 0.05f, 0.48f}, R.color.background);
			} else {
				Utils.addFileNumberUI(context, winCode, " - ", (ViewGroup) view, 4, true, true, 2, new float[]{0.47f, 0.05f, 0.48f}, R.color.background);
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
		mobileRequestEntity.setType(3);
		progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));

		APIService apiService = ApiUtils.getAPIService();
		apiService.getAuthorityStatus(mobileRequestEntity).enqueue(new Callback<AuthorityStatusWithWorkFlowEntity>() {
			@Override
			public void onResponse(Call<AuthorityStatusWithWorkFlowEntity> call, Response<AuthorityStatusWithWorkFlowEntity> response) {
				Log.w("Http", response.toString());
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {
					authorityStatusWithWorkFlowEntity = response.body();
					if (authorityStatusWithWorkFlowEntity != null) {

					}
				} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							if (response.errorBody() != null) {
								msg = response.errorBody().string();
							}
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context, msg);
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
	public void onResume() {
		super.onResume();
		((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.technical_evaluation_statement));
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
			if (contractorData != null) {
				SPHelper.setSP(context, "contractorData", new Gson().toJson(contractorData));
				SPHelper.setSP(context, "nitParameterData", new Gson().toJson(nitParameterData));
				SPHelper.setSP(context, "typeOfCover", typeOfCover + "");
				SPHelper.setBooleanSP(context, "isTechnicalEvalutionStageCompleted", isTechnicalEvalutionStageCompleted);
				SPHelper.setBooleanSP(context, "hasContractors", hasContractors);
				SPHelper.setBooleanSP(context, "hasApprove", authorityStatusWithWorkFlowEntity.isHasApprove());

				fragment = new TESViewContractorFragment2();
			}
			break;
		case R.id.approval_logs_tv:


			FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();

			FragmentTransaction fragmentTransaction = manager.beginTransaction();
			bundle.putString("detailEstimatedId", "");
			bundle.putString("winCode", winCode);
			bundle.putString("workFlowType", "TES");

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
			((MainActivity) context).setAllStagesWorkWincode(winCode);
			((MainActivity) context).setProcurementCreated(false);
			((MainActivity) context).setType(3);
			fragment = new AllTabsViewFragment();

			break;

		case R.id.checked_iv:
			getOtp();
			approvalEntity.setCurrentStatus("FORWARD");
			btnStatus = "Forward";

			submit_btn.setText(btnStatus);
			break;
		case R.id.resubmit_iv:
			getOtp();
			approvalEntity.setCurrentStatus("APPROVED");

			btnStatus = "Approve";
			submit_btn.setText(btnStatus);
			break;
		case R.id.reject_iv:
			getOtp();
			approvalEntity.setCurrentStatus("REVERTED");
			btnStatus = "Revert";
			submit_btn.setText(btnStatus);

			break;
		case R.id.non_relevent_iv:
			getOtp();
			approvalEntity.setCurrentStatus("RECALL_FOR_TENDER");
			btnStatus = "Recall";

			submit_btn.setText(btnStatus);
			break;

		case R.id.engg_signature_iv:
			Intent intent = new Intent(context, SignatureActivity.class);
			startActivityForResult(intent, Utils.CAPTURE_ENGG_SIGNATURE);
			break;

		case R.id.submit_btn:
			submit_btn.setEnabled(false);
			if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
				if (approvalEntity != null) {
					getValidateData();
				} else {
					Toast.makeText(getActivity(),
							getString(R.string.please_select_status), Toast.LENGTH_SHORT)
							.show();
				}
			} else {
				Toast.makeText(getActivity(),
						getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
						.show();
				submit_btn.setEnabled(true);

			}
			break;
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

	private void getOtp() {

		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			getOTPData();
		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
			//checked_iv.setEnabled(true);

		}
	}

	private void getOTPData() {
		progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
		mobileRequestEntity.setType(2);
		// mobileRequestEntity.setForAdminSanction(true);
		mobileRequestEntity.setStatus("PROCUREMENT");
		apiService.getOTPASN(mobileRequestEntity).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {

					FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
					FragmentTransaction fragmentTransaction = manager.beginTransaction();
					Bundle bundle = new Bundle();
					bundle.putString("detailEstimatedId", "");
					bundle.putString("phoneNumber", loginDetails.getMobileNumber());
					bundle.putString("winCode", winCode);
					bundle.putString("sanctionType", "PROCUREMENT");
					bundle.putInt("type", 2);
					DialogFragment otpFragment = OTPFragment.newInstance(TESViewFragment.this);
					otpFragment.setArguments(bundle);
					otpFragment.show(fragmentTransaction, "Dialog");
					// approve_circle_iv.setEnabled(true);

				} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string().toString();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context, msg);
					} else {
						Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
					}
			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				Utils.failureCase(context, progressDialog, t.toString());

			}
		});
	}

	@Override
	public void onFinishedOTPDialog(String otp, boolean status) {
		if (status) {

			if (approvalEntity.getCurrentStatus().equals("FORWARD")) {

				employeeId = "-1";
				comments_et.setText("");
				getEmployeeDesignationList();

				selection_LL.setVisibility(View.VISIBLE);
				comment_ll.setVisibility(View.VISIBLE);
				revert_ll.setVisibility(View.GONE);


			} else
				if (approvalEntity.getCurrentStatus().equals("APPROVED")) {

					employeeId = "-1";
					approvalEntity.setCurrentStatus("APPROVED");
					comments_et.setText("");
					getEmployeeDesignationList();

					selection_LL.setVisibility(View.VISIBLE);
					comment_ll.setVisibility(View.VISIBLE);
					revert_ll.setVisibility(View.GONE);


				} else
					if (approvalEntity.getCurrentStatus().equals("REVERTED")) {
						employeeId = "-1";
						approvalEntity.setCurrentStatus("REVERTED");
						comments_et.setText("");
						getRevertEmployeeList();
						selection_LL.setVisibility(View.GONE);
						revert_ll.setVisibility(View.VISIBLE);
						comment_ll.setVisibility(View.VISIBLE);


					} else
						if (approvalEntity.getCurrentStatus().equals("RECALL_FOR_TENDER")) {
							employeeId = "-1";
							comments_et.setText("");

                /*if (loginDetails.getDesignationId() == 2 || loginDetails.getDesignationId() == 13) {
                    selection_LL.setVisibility(View.GONE);
                } else {
                    getEmployeeDesignationList();
                    selection_LL.setVisibility(View.VISIBLE);
                }*/
							if (authorityStatusWithWorkFlowEntity.isApprovalStatus()) {
								getEmployeeDesignationList();
								selection_LL.setVisibility(View.VISIBLE);
							} else {
								selection_LL.setVisibility(View.GONE);
							}
							comment_ll.setVisibility(View.VISIBLE);
							revert_ll.setVisibility(View.GONE);


						}


		}
		if ((approvalEntity.getCurrentStatus().equals("APPROVED")
				|| approvalEntity.getCurrentStatus().equals("REVERTED")
				|| approvalEntity.getCurrentStatus().equals("RECALL_FOR_TENDER")
				|| approvalEntity.getCurrentStatus().equals("FORWARD"))) {
			comments_tv.setText(getString(R.string.comments) + " *");

		}
	}

	private void getValidateData() {

		contractorReqList = new ArrayList();
		try {
			String s = SPHelper.getSP(context, "contractorDataUpdate");
			contractorReqList = new Gson().fromJson(s, new TypeToken<List<FinancialBidContractorEntity>>() {
			}.getType());

			Log.w("********", contractorReqList.toString());
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}

		if (approvalEntity.getCurrentStatus() != null && !approvalEntity.getCurrentStatus().equals("")) {
			if (approvalEntity.getCurrentStatus().equals("APPROVED")
					|| approvalEntity.getCurrentStatus().equals("REVERTED")
					|| approvalEntity.getCurrentStatus().equals("FORWARD")) {
				if (!employeeId.equals("-1")) {
					approvalEntity.setNextApproverId(employeeId);
				} else {
					Toast.makeText(getActivity(), getString(R.string.select_next_approver), Toast.LENGTH_SHORT)
							.show();
					submit_btn.setEnabled(true);

					return;
				}


			} else {
				approvalEntity.setNextApproverId(null);
			}

			if (typeOfCover == 1 && approvalEntity.getCurrentStatus().equals("APPROVED") && authorityStatusWithWorkFlowEntity.isApprovalStatus()) {
				String contractr = "";
				for (int i = 0; i < contractorReqList.size(); i++) {
					if (contractorReqList.get(i).isSelected()) {
						contractr = contractorReqList.get(i).getContractorName();
						Log.w("contractr",""+contractr);
					}
				}
				if (contractr.isEmpty()) {
					Toast.makeText(getActivity(), getString(R.string.please_select_contractor), Toast.LENGTH_SHORT)
							.show();
					submit_btn.setEnabled(true);
					return;

				}
			}
			if ((approvalEntity.getCurrentStatus().equals("APPROVED")
					|| approvalEntity.getCurrentStatus().equals("REVERTED")
					|| approvalEntity.getCurrentStatus().equals("RECALL_FOR_TENDER")
					|| approvalEntity.getCurrentStatus().equals("FORWARD"))
					&& comments_et.getText().toString().isEmpty()) {
				Toast.makeText(getActivity(), getString(R.string.please_comments), Toast.LENGTH_SHORT)
						.show();
				submit_btn.setEnabled(true);
				return;
			}
			if (approvalEntity.getCurrentStatus().equals("REVERTED")) {
				for (int i = 0; i < contractorReqList.size(); i++) {
					contractorReqList.get(i).setDeleted(false);
					contractorReqList.get(i).setSelected(false);
				}
			}

			approvalEntity.setWinCode(winCode);

            if (!signatureCaptured) {
                Toast.makeText(getActivity(), getString(R.string.engg_signature_req), Toast.LENGTH_SHORT).show();
                submit_btn.setEnabled(true);
                return;
            }

          /*  if(approvalEntity.getCurrentStatus().equals("CHECKED") && modeOfExecution=="-1"){
                Toast.makeText(getActivity(), getString(R.string.select_recommended_mode), Toast.LENGTH_SHORT).show();
                submit_btn.setEnabled(true);
                return;
            }*/
            /*if(approvalEntity.getCurrentStatus().equals("CHECKED")) {
                approvalEntity.setModeOfAllotment(modeOfExecution);
            }else{
                approvalEntity.setModeOfAllotment("");
            }*/
            /*approvalEntity.setUlbId(ulbId);
            approvalEntity.setUlbGradeId(ulbGradeId);
            approvalEntity.setSpecialType(specialType);*/
			approvalEntity.setComments(comments_et.getText().toString());


			//After validating total information we are showing Conformation dialog
			//showConfirmationDialog();

			new AlertDialog.Builder(getContext())
					.setMessage("Do you want to " + btnStatus + " ?")
					.setCancelable(false)
					.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
						public void onClick(DialogInterface dialog, int id) {
							if (approvalEntity.getCurrentStatus().equals("RECALL_FOR_TENDER")
									&& !authorityStatusWithWorkFlowEntity.isApprovalStatus()) {
								sendDataForRecall();
							} else {
								sendData();
							}
						}
					})
					.setNegativeButton("No", new DialogInterface.OnClickListener() {
						public void onClick(DialogInterface dialog, int id) {
						}
					})
					.show();

		} else {
			submit_btn.setEnabled(true);
			Toast.makeText(getActivity(), getString(R.string.select_status), Toast.LENGTH_SHORT).show();
		}
	}

	/**
	 * In Confirmation Dialog we are passing info to  FragmentAlertDialogForAsnAndTsn.class fragment
	 * to show information before submitting
	 */

	private void showConfirmationDialog() {
		LoginResponseEntity loginDetails = Utils.getLoginDetails(context);

		submit_btn.setEnabled(false);

		FragmentAlertDialogForAsnAndTsn dialog = FragmentAlertDialogForAsnAndTsn.newInstance(
				getString(R.string.confirmation_message),
				TESViewFragment.this);
		Bundle bundle = new Bundle();
		bundle.putBoolean("asn", true);
		bundle.putString("work_name", workName);
		bundle.putString("wincode", winCode);
		bundle.putString("status", approvalEntity.getCurrentStatus());
		bundle.putString("from_designation", loginDetails.getDesignation());
		bundle.putString("from_name", loginDetails.getEmployeeName());
		if (approvalEntity.getCurrentStatus().equals("APPROVED")
				|| approvalEntity.getCurrentStatus().equals("FORWARD")
				|| approvalEntity.getCurrentStatus().equals("REVERTED")) {
			bundle.putString("toEmpDesignationName", toEmpdesignationName);
			bundle.putString("toEmpName", toEmpName);
		}
		dialog.setArguments(bundle);
		dialog.show(getFragmentManager(), "dialog");
	}

	@Override
	public void onConfirmation(boolean status) {
		if (status) {
			sendData();
			submit_btn.setEnabled(true);
		} else {
			submit_btn.setEnabled(true);
		}
	}

	private void sendDataForRecall() {
		final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(contractorData));
		mobileRequestEntity.setWinCode(winCode);
		mobileRequestEntity.setType(1);
		// mobileRequestEntity.setEngineerSignature(approvalEntity.getSignature());
		mobileRequestEntity.setComments(approvalEntity.getComments());
		Log.w("********Send data : ", mobileRequestEntity.toString());
		apiService.sendTESRecallData(mobileRequestEntity).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {
					LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
					UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context, loginDetails.getEmployeeDesignationId());
					int count = unreadCountEntity.getUnreadTESCount();
					UnreadCountDAO.updateUnreadCount(context, Utils.ReadStatusType.TES, loginDetails.getEmployeeDesignationId(), --count);
					Utils.requestForCounts(context, context.getContentResolver());

					Toast.makeText(context, getString(R.string.submitted), Toast.LENGTH_SHORT).show();
					((MainActivity) getActivity()).onBack();
				} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string().toString();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						// Utils.sessionExpired(context,""+msg);
					} else {
						submit_btn.setEnabled(true);
						Toast.makeText(context, getString(R.string.failed), Toast.LENGTH_SHORT).show();
					}
			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				Utils.failureCase(context, progressDialog, t.toString());
			}
		});
	}

	private void sendData() {
		final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(contractorReqList));
		mobileRequestEntity.setWinCode(winCode);
		mobileRequestEntity.setNextApproverId(employeeId);
		mobileRequestEntity.setStatus(approvalEntity.getCurrentStatus());
		// mobileRequestEntity.setEngineerSignature(approvalEntity.getSignature());
		mobileRequestEntity.setComments(approvalEntity.getComments());
		Log.w("********Send data : ", mobileRequestEntity.toString());
		apiService.sendTESApprovalData(mobileRequestEntity).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				progressDialog.dismiss();
				Log.w("********receive data : ", response.toString());
				try {
					if (response.code() == Utils.OK) {
//                    Log.w("********receive data : ",  response.body().toString());

						SPHelper.setSP(context, "contractorDataUpdate", null);

						LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
						UnreadCountForAllEntity unreadCountEntity = UnreadCountDAO.loadUnreadCount(context, loginDetails.getEmployeeDesignationId());
						int count = unreadCountEntity.getUnreadTESCount();
						UnreadCountDAO.updateUnreadCount(context, Utils.ReadStatusType.TES, loginDetails.getEmployeeDesignationId(), --count);
						Utils.requestForCounts(context, context.getContentResolver());

						Toast.makeText(context, getString(R.string.submitted), Toast.LENGTH_SHORT).show();
						getActivity().getSupportFragmentManager().popBackStackImmediate();
					} else
						if (response.code() == Utils.UNAUTHORISED) {
							String msg = "Session expired";
							try {
								msg = response.errorBody().string().toString();
							} catch (Exception e) {
								Log.e(Utils.EXCEPTION, e.toString());
							}
							// Utils.sessionExpired(context,""+msg);
						} else {
							submit_btn.setEnabled(true);
							Toast.makeText(context, getString(R.string.failed), Toast.LENGTH_SHORT).show();
						}
				} catch (Exception e) {
					Log.e(Utils.EXCEPTION, e.toString());
				}

			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				Utils.failureCase(context, progressDialog, t.toString());
			}
		});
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

	/*
	 * Getting info of Employees to dropdown to whom he should forward this record
	 * */
	private void getEmployeeDesignationList() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			getDesignationsToDropDown();
		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}
	}

	public void getDesignationsToDropDown() {
		final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
		apiService.getDesignationsForProcurement(mobileRequestEntity).enqueue(new Callback<DesignationParentEntity>() {
			@Override
			public void onResponse(Call<DesignationParentEntity> call, Response<DesignationParentEntity> response) {
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {
					designationParentEntity = response.body();
					if (designationParentEntity != null) {
						populateDesignationListToSpinner();
					}
				} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string().toString();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context, msg);
					} else {
						Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
					}
			}

			@Override
			public void onFailure(Call<DesignationParentEntity> call, Throwable t) {
				Utils.failureCase(context, progressDialog, t.toString());

			}
		});
	}


	/**
	 * Assigning Employee Designation  info to Spinner when he select Checked Button
	 * *
	 */
	private void populateDesignationListToSpinner() {
		final List<String> designationsList = new ArrayList<>();
		designationsList.add("Select Designation");
		final List<String> idList = new ArrayList<>();
		idList.add("-1");
		for (DesignationEntity entity : designationParentEntity.getDesignations()) {
			designationsList.add(entity.getName());
			idList.add(entity.getId());
		}
		CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, designationsList);

		// ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item_for_asn_tsn, designationsList);
		designation_spn.setAdapter(adapter);
		designation_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
			@Override
			public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
				selectedDesignationId = idList.get(position);
				if (position != 0) {
					getEmployeeNameList();
				}
			}

			@Override
			public void onNothingSelected(AdapterView<?> parentView) {
				// your code here
			}

		});
	}

	/**
	 * Assigning Employee name  info to Spinner when he select designation in above spinner
	 * *
	 */
	private void getEmployeeNameList() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			getEmployessToDropDown();
		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}
	}


	public void getEmployessToDropDown() {
		final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, selectedDesignationId);
		mobileRequestEntity.setWinCode(winCode);
		apiService.getEmployeesForAsn(mobileRequestEntity).enqueue(new Callback<List<EmployeNamesListEntity>>() {
			@Override
			public void onResponse(Call<List<EmployeNamesListEntity>> call, Response<List<EmployeNamesListEntity>> response) {
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {
					employeeNamesList = response.body();
					if (employeeNamesList != null) {
						populateEmployeeNamesList();
					}
				} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string().toString();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context, msg);
					} else {
						Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
					}
			}

			@Override
			public void onFailure(Call<List<EmployeNamesListEntity>> call, Throwable t) {
				Utils.failureCase(context, progressDialog, t.toString());
			}
		});

	}


	/*
	 *   passing Emp names,id,designation to ArrayList. From arrayList we fetching info on Selected position assiging to variables
	 *  toEmpName,toEmpdesignationName,employeeId
	 * **/
	private void populateEmployeeNamesList() {
		final List<String> namesList = new ArrayList<>();
		namesList.add("Select Employee");
		final List<String> employeeIdList = new ArrayList<>();
		employeeIdList.add("-1");
		final List<String> empDesignationList = new ArrayList<>();
		empDesignationList.add("Select designation");
		for (EmployeNamesListEntity entity : employeeNamesList) {
			namesList.add(entity.getEmployeeName());
			employeeIdList.add(entity.getEmployeeDesignationId());
			empDesignationList.add(entity.getDesignation());
		}
		CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, namesList);

		// ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item_for_asn_tsn, namesList);
		employee_spn.setAdapter(adapter);


		employee_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
			@Override
			public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
				toEmpName = namesList.get(position);
				toEmpdesignationName = empDesignationList.get(position);
				employeeId = employeeIdList.get(position);
			}

			@Override
			public void onNothingSelected(AdapterView<?> parentView) {
				// your code here
			}

		});
	}

	//Getting Revert Employee list
	private void getRevertEmployeeList() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			getRevertEmployeesDropDown();
		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}
	}

	private void getRevertEmployeesDropDown() {
		final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
		mobileRequestEntity.setWinCode(winCode);
		apiService.getRevertEmployeesForTES(mobileRequestEntity).enqueue(new Callback<List<RevertDesignationEntity>>() {
			@Override
			public void onResponse(Call<List<RevertDesignationEntity>> call, Response<List<RevertDesignationEntity>> response) {
				progressDialog.dismiss();
				if (response.code() == Utils.OK) {
					revertDesignationEntity = response.body();
					if (revertDesignationEntity != null) {
						populateRevertEmplistToSpinner();
					}
				} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string().toString();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context, msg);
					} else {
						Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
					}
			}

			@Override
			public void onFailure(Call<List<RevertDesignationEntity>> call, Throwable t) {
				Utils.failureCase(context, progressDialog, t.toString());
			}
		});
	}

	/*
	 *   passing reverted Emp names,ids,designations to ArrayList. From arrayList we fetching info on Selected position assiging to variables
	 *  toEmpName,toEmpdesignationName,employeeId
	 * **/
	private void populateRevertEmplistToSpinner() {
		final List<String> namesList = new ArrayList<>();
		namesList.add("Select Employee");
		final List<String> employeeIdList = new ArrayList<>();
		employeeIdList.add("-1");
		final List<String> empDesignationList = new ArrayList<>();
		empDesignationList.add("Select designation");
		for (RevertDesignationEntity entity : revertDesignationEntity) {
			namesList.add(entity.getEmployeeName() + "(" + entity.getDesignationAbbreviation() + ")");
			employeeIdList.add(entity.getEmployeeDesignationId());
			empDesignationList.add(entity.getDesignationName());
		}
		CustomSpinnerForEoatDesiAdapter adapter = new CustomSpinnerForEoatDesiAdapter(context, namesList);

		// ArrayAdapter<String> adapter = new ArrayAdapter<>(context, R.layout.spinner_item_for_asn_tsn, namesList);
		revert_employee_spn.setAdapter(adapter);

		revert_employee_spn.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
			@Override
			public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
				toEmpName = namesList.get(position);
				toEmpdesignationName = empDesignationList.get(position);
				employeeId = employeeIdList.get(position);
			}

			@Override
			public void onNothingSelected(AdapterView<?> parentView) {
				// your code here
			}

		});
	}
}
    /*List<String> headingList = new ArrayList<>();
    List<String> parameterList = new ArrayList<>();
    List<String> dataList = new ArrayList<>();

            headingList.add("Notice Inviting Tender (NIT)");
                    for (int i = 0; i < array1.length(); i++) {
        headingList.add(array1.getJSONObject(i).getString("contractorName"));
        }

        JSONArray array2 = array1.getJSONObject(0).getJSONArray("technicalEvalutionStatementEntities");

        for (int j = 0; j < array2.length(); j++) {
        parameterList.add(array2.getJSONObject(j).getString("parameter"));
        }

        for (int i = 0; i < parameterList.size(); i++) {
        dataList.add(parameterList.get(i));
        for (int j = 0; j < array1.length(); j++) {
        for (int k = 0; k < parameterList.size(); k++) {
        Log.w("******** Condition 1 : ", parameterList.get(i));
        Log.w("******** Condition 2 : ", array1.getJSONObject(j).getJSONArray("technicalEvalutionStatementEntities")
        .getJSONObject(k).getString("parameter"));
        if (parameterList.get(i).equals(array1.getJSONObject(j).getJSONArray("technicalEvalutionStatementEntities")
        .getJSONObject(k).getString("parameter"))) {
        dataList.add(array1.getJSONObject(j).getJSONArray("technicalEvalutionStatementEntities")
        .getJSONObject(k).getString("comments"));
        }
        }
        }
        }

        dataList.add("Remarks");

        for (int j = 0; j < array1.length(); j++) {
        boolean isEligible = (boolean) array1.getJSONObject(j).get("isEligible");
        if (isEligible) {
        dataList.add("Eligible");
        } else {
        dataList.add("Not Eligible");
        }
        }

        dataList.add("Comments");

        for (int j = 0; j < array1.length(); j++) {
        dataList.add((String) array1.getJSONObject(j).get("remarks"));
        }

        dataList.add("Contractor Selected Status");

        for (int j = 0; j < array1.length(); j++) {
        boolean isSelected = (boolean) array1.getJSONObject(j).get("isSelected");
        if (isSelected) {
        dataList.add("Selected");
        } else {
        dataList.add("Not Selected");
        }
        }

        for (String name : dataList) {
        Log.w("********** Name : ", name);
        }*/