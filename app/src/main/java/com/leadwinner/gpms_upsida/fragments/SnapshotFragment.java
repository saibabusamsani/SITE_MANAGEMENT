package com.leadwinner.gpms_upsida.fragments;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.FunctionariesDAO;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.entity.ContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.AreaHierarchyUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A placeholder fragment containing a simple view.
 */
public class SnapshotFragment extends Fragment {

	TableLayout area_details_list;
	private TextView lineEstimateNo_tv;
	private TextView name_tv;
	private TextView ecv_tv;
	private TextView estimateAmount_tv;
	private TextView department_tv;
	private TextView locality_tv;
	private TextView natureOfWork_tv;
	private TextView mainCategory_tv;
	private TextView typeOfWork_tv;
	private TextView modeOdAllotment_tv;
	private TextView workOrderNo_tv;
	private TextView workIdentificationNo_tv;
	private TextView agreementDate_tv;
	private TextView agreementCost_tv;
	private TextView securityDeposit_tv;
	private TextView tenderPercentage_tv;
	private TextView contractPeriod_tv;
	private TextView defectLiabilityPeriod_tv;
	private TextView engineerIncharge_tv;
	private TextView contractorName_tv;
	private TextView address_tv;
	private TextView contactNo_tv;
	private TextView email_tv;
	private TextView code_tv;
	private TextView regdNo_tv;
	private TextView panNo_tv;
	private TextView tinNo_tv;
	private TextView aadharNo_tv;
	private TextView technicalSanctionNumber_tv;
	private TextView technicalSanctionDate_tv;
	private TextView technicalSanctionBy_tv;
	private TextView adminSanctionNumber_tv;
	private TextView adminSanctionDate_tv;
	private TextView adminSanctionBy_tv;
	private TextView agreementNumber_tv;
	private TextView emd2_tv;
	private TextView emd1_tv;
	private TextView asd_tv;
	private TextView tv_recommended_by;
	private TextView parentWork_tv;
	private TextView tv_department;
	private TextView workLocation_tv, locality_lable, ward_lable;
	private TextView tv_admin_snapshot, tv_adminsanc_no, tv_admin_sanc_date, tv_admin_sanc_by, tv_admin_sanc_amount, admin_sanction_amount_tv, tsn_amount_tv, technical_sanction_amount_tv, tv_scheme, tv_sub_scheme;
	private TextView tsn_tv, tsn_no_tv, tsn_date_tv, tsn_by_tv;
	private LinearLayout functionaries_ll;
	private ProgressBar progressBar;
	private WorkEntity workEntity;
	private String winCode;
	private Context context;
	private TableRow tr_parentWork;
	private LinearLayout iwa_view;
	private RelativeLayout userDeptASNDetails;
	private View rootView;

	private TextView go_order_details;
	private TextView go_number_tv;
	private TextView work_group_name_tv;
	private TextView go_date_tv;
	private TextView go_amount_tv;
	private TextView yearOfSanction_tv;
	private TextView description_tv;
	private TextView note_file_tv;
	private TextView go_order_number_tv;
	private TextView go_order_date_tv;
	private TextView go_order_amount_tv;
	private TextView bank_guarantee_amount_tv;
	private TextView performance_guarantee_amount_tv;
	private TextView contract_period_days;
	private TextView emdTv;
	private TextView mode_of_execution_tv;


	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		rootView = inflater.inflate(R.layout.fragment_snapshot, container, false);
		context = getActivity();
		progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
		lineEstimateNo_tv = (TextView) rootView.findViewById(R.id.line_estimate_no_tv);
		name_tv = (TextView) rootView.findViewById(R.id.name_tv);
		ecv_tv = (TextView) rootView.findViewById(R.id.ecv_tv);
		estimateAmount_tv = (TextView) rootView.findViewById(R.id.estimated_amount_tv);
		department_tv = (TextView) rootView.findViewById(R.id.department_tv);
		locality_tv = (TextView) rootView.findViewById(R.id.locality_tv);
		locality_lable = (TextView) rootView.findViewById(R.id.locality_lable);
		ward_lable = (TextView) rootView.findViewById(R.id.ward_lable);
		parentWork_tv = (TextView) rootView.findViewById(R.id.parent_work_tv);
		tr_parentWork = (TableRow) rootView.findViewById(R.id.tr_parent);

		go_number_tv = rootView.findViewById(R.id.go_number_tv);
		go_date_tv = rootView.findViewById(R.id.go_date_tv);
		go_amount_tv = rootView.findViewById(R.id.go_amount_tv);
		yearOfSanction_tv = rootView.findViewById(R.id.yearOfSanction_tv);
		description_tv = rootView.findViewById(R.id.description_tv);
		note_file_tv = rootView.findViewById(R.id.note_file_tv);
		go_order_details = rootView.findViewById(R.id.go_order_details);
		go_order_number_tv = rootView.findViewById(R.id.go_order_number_tv);
		go_order_date_tv = rootView.findViewById(R.id.go_order_date_tv);
		go_order_amount_tv = rootView.findViewById(R.id.go_order_amount_tv);

		contract_period_days = rootView.findViewById(R.id.contract_period_days);
		emdTv = rootView.findViewById(R.id.emdTv);
		mode_of_execution_tv = rootView.findViewById(R.id.mode_of_execution_tv);

		go_order_details.setText(MessageFormat.format("{0} Details", SPHelper.getSP(context, "udAsnLabel")));
		go_order_number_tv.setText(MessageFormat.format("{0} Number", SPHelper.getSP(context, "udAsnLabel")));
		go_order_date_tv.setText(MessageFormat.format("{0} Date", SPHelper.getSP(context, "udAsnLabel")));
		go_order_amount_tv.setText(MessageFormat.format("{0} Amount", SPHelper.getSP(context, "udAsnLabel")));


		natureOfWork_tv = (TextView) rootView.findViewById(R.id.nature_of_work_tv);
		mainCategory_tv = (TextView) rootView.findViewById(R.id.main_category_tv);
		typeOfWork_tv = (TextView) rootView.findViewById(R.id.type_of_work_tv);
		modeOdAllotment_tv = (TextView) rootView.findViewById(R.id.mode_of_allotment_tv);
		workOrderNo_tv = (TextView) rootView.findViewById(R.id.work_order_number_tv);
		workIdentificationNo_tv = (TextView) rootView.findViewById(R.id.work_identification_no_tv);
		agreementDate_tv = (TextView) rootView.findViewById(R.id.agreement_date_tv);
		agreementCost_tv = (TextView) rootView.findViewById(R.id.agreement_cost_tv);
		securityDeposit_tv = (TextView) rootView.findViewById(R.id.security_deposit_tv);
		tenderPercentage_tv = (TextView) rootView.findViewById(R.id.tender_percentage_tv);
		contractPeriod_tv = (TextView) rootView.findViewById(R.id.contract_period_tv);
		defectLiabilityPeriod_tv = (TextView) rootView.findViewById(R.id.defect_liability_period_tv);
		engineerIncharge_tv = (TextView) rootView.findViewById(R.id.engineer_incharge_tv);
		contractorName_tv = (TextView) rootView.findViewById(R.id.contractor_name_tv);
		address_tv = (TextView) rootView.findViewById(R.id.address_tv);
		contactNo_tv = (TextView) rootView.findViewById(R.id.contact_no_tv);
		email_tv = (TextView) rootView.findViewById(R.id.email_tv);
		code_tv = (TextView) rootView.findViewById(R.id.code_tv);
		regdNo_tv = (TextView) rootView.findViewById(R.id.regd_no_tv);
		panNo_tv = (TextView) rootView.findViewById(R.id.pan_no_tv);
		tinNo_tv = (TextView) rootView.findViewById(R.id.tin_no_tv);
		aadharNo_tv = (TextView) rootView.findViewById(R.id.aadhar_no_tv);
		technicalSanctionNumber_tv = (TextView) rootView.findViewById(R.id.technical_sanction_number_tv);
		technicalSanctionDate_tv = (TextView) rootView.findViewById(R.id.technical_sanction_date_tv);
		technicalSanctionBy_tv = (TextView) rootView.findViewById(R.id.technical_sanction_by_tv);
		adminSanctionNumber_tv = (TextView) rootView.findViewById(R.id.admin_sanction_number_tv);
		adminSanctionDate_tv = (TextView) rootView.findViewById(R.id.admin_sanction_date_tv);
		adminSanctionBy_tv = (TextView) rootView.findViewById(R.id.admin_sanction_by_tv);
		functionaries_ll = (LinearLayout) rootView.findViewById(R.id.functionaries_ll);
		workLocation_tv = (TextView) rootView.findViewById(R.id.ward_tv);
		agreementNumber_tv = (TextView) rootView.findViewById(R.id.agreement_number_tv);
		emd1_tv = (TextView) rootView.findViewById(R.id.security_deposit_tv);
		emd2_tv = (TextView) rootView.findViewById(R.id.emd2_tv);
		asd_tv = (TextView) rootView.findViewById(R.id.asd_tv);
		tv_recommended_by = (TextView) rootView.findViewById(R.id.tv_recommended_by);
		tv_admin_snapshot = (TextView) rootView.findViewById(R.id.admin_snapshot);
		tv_adminsanc_no = (TextView) rootView.findViewById(R.id.tv_admin_sanc_number);
		tv_admin_sanc_date = (TextView) rootView.findViewById(R.id.tv_admin_sanc_date);
		tv_admin_sanc_by = (TextView) rootView.findViewById(R.id.tv_admin_sanc_by);
		tv_department = (TextView) rootView.findViewById(R.id.tv_department);
		tv_admin_sanc_amount = (TextView) rootView.findViewById(R.id.tv_admin_sanc_amount);
		admin_sanction_amount_tv = (TextView) rootView.findViewById(R.id.admin_sanction_amount_tv);
		tsn_amount_tv = (TextView) rootView.findViewById(R.id.tsn_amount_tv);
		technical_sanction_amount_tv = (TextView) rootView.findViewById(R.id.technical_sanction_amount_tv);
		tsn_tv = (TextView) rootView.findViewById(R.id.tsn_tv);
		tsn_no_tv = (TextView) rootView.findViewById(R.id.tsn_no_tv);
		tsn_date_tv = (TextView) rootView.findViewById(R.id.tsn_date_tv);
		tsn_by_tv = (TextView) rootView.findViewById(R.id.tsn_by_tv);
		tv_scheme = (TextView) rootView.findViewById(R.id.tv_scheme);
		tv_sub_scheme = (TextView) rootView.findViewById(R.id.tv_sub_scheme);
		iwa_view = (LinearLayout) rootView.findViewById(R.id.iwa_view);
		userDeptASNDetails = rootView.findViewById(R.id.userDeptASNDetails);
		bank_guarantee_amount_tv = rootView.findViewById(R.id.bank_guarantee_amount_tv);
		performance_guarantee_amount_tv = rootView.findViewById(R.id.performance_guarantee_amount_tv);

		area_details_list = (TableLayout) rootView.findViewById(R.id.area_details_list);


		ward_lable.setText("" + SPHelper.getSP(context, "wardLableName"));
		locality_lable.setText("" + SPHelper.getSP(context, "localityLableName"));

		tv_admin_snapshot.setText("" + SPHelper.getSP(context, "adminSanctionLabel"));
		tv_admin_sanc_amount.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Amount ");
		tv_adminsanc_no.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Number ");
		tv_admin_sanc_date.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Date ");
		tv_admin_sanc_by.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " By ");

		tsn_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel"));
		tsn_amount_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Amount ");
		tsn_no_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Number");
		tsn_date_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Date");
		tsn_by_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " By");

		tv_department.setText("" + SPHelper.getSP(context, "departmentLabel"));

		winCode = getArguments().getString("win_code", null);
		getWorkInfo();


		Utils.checkModuleVisibility(context, (ViewGroup) rootView);
		Utils.changeLableName(context, (ViewGroup) rootView);
		if (Utils.isEnabled(context, Utils.MODULES.ASN)) {
			iwa_view.setVisibility(View.VISIBLE);
		} else {
			iwa_view.setVisibility(View.GONE);

		}
		if (Utils.isEnabled(context, Utils.MODULES.UDASN)) {
			userDeptASNDetails.setVisibility(View.VISIBLE);
		} else {
			userDeptASNDetails.setVisibility(View.GONE);

		}

		return rootView;
	}

	private void getWorkInfo() {

		LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
		boolean isArchive = getArguments().getBoolean("is_archive", false);
		if (isArchive) {

			if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
				getWorksInfo();
			} else {
				Toast.makeText(getActivity(),
						getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
						.show();
			}

		} else {
			ContentResolver resolver = context.getContentResolver();
			workEntity = WorkDAO.loadWorkDetails(winCode, context);
			if (workEntity != null) {
				populateData();
			}
		}
	}


	@Override
	public void onDestroyView() {
		super.onDestroyView();
        /*if (getWorksTask != null) {
            getWorksTask.cancel(true);
            getWorksTask = null;
        }*/
	}

	private void getWorksInfo() {
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), winCode);
		APIService apiService = ApiUtils.getAPIService();
		apiService.getSnashotDetails(mobileRequestEntity).enqueue(new Callback<WorkEntity>() {
			@Override
			public void onResponse(Call<WorkEntity> call, Response<WorkEntity> response) {
				progressBar.setVisibility(View.GONE);
				if (response.code() == Utils.OK) {
					workEntity = response.body();
					try {
						if (workEntity != null) {
							populateData();
						}
					} catch (Exception e) {
						Log.e(Utils.EXCEPTION, e.toString());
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
			public void onFailure(Call<WorkEntity> call, Throwable t) {
				Utils.failureCase(context, progressBar, t.toString());
			}
		});

	}


	private void populateData() {
		progressBar.setVisibility(View.GONE);
		((MainActivity) context).setToolbarTitle("" + workEntity.getSubject());
		lineEstimateNo_tv.setText(workEntity.getLineEstimateNumber());
		name_tv.setText(workEntity.getSubject());
		ecv_tv.setText(Utils.getAmount(workEntity.getEstimatedContractValue()));
		estimateAmount_tv.setText(Utils.getAmount(workEntity.getEstimateAmount()));
		department_tv.setText(workEntity.getDepartment());

		if (workEntity.getLocality() != null) {
			locality_tv.setText(workEntity.getLocality());
		} else {
			locality_tv.setText(" - ");
		}
		natureOfWork_tv.setText(workEntity.getNatureOfWork());
		mainCategory_tv.setText(workEntity.getMainCategory());
		typeOfWork_tv.setText(workEntity.getWorkType().toString().replace(" ", "")
				.replace("[", "").replace("]", ""));
		modeOdAllotment_tv.setText(workEntity.getModeOfAllotment());
		workOrderNo_tv.setText(workEntity.getWorkOrderNumber());
		workIdentificationNo_tv.setText(workEntity.getWinCode());
		workLocation_tv.setText(workEntity.getWard());
		if (workEntity.getAgreementDate() != 0) {
			agreementDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(workEntity.getAgreementDate())));
		} else {
			agreementDate_tv.setText(" - ");
		}
		agreementCost_tv.setText(Utils.getAmount(workEntity.getAgreementAmount()));
		securityDeposit_tv.setText(Utils.getAmount(workEntity.getSecurityDeposit()));
		emd1_tv.setText(Utils.getAmount(workEntity.getEmd1Amount()));
		emd2_tv.setText(Utils.getAmount(workEntity.getEmdAmount()));
		asd_tv.setText(Utils.getAmount(workEntity.getAsdAmount()));
		tenderPercentage_tv.setText("" + workEntity.getTenderPercentage());
		// if (workEntity.getContractPeriodInString() != null) {
		contractPeriod_tv.setText("" + workEntity.getContractPeriod());
		//  }
		defectLiabilityPeriod_tv.setText("" + workEntity.getDefectLiabilityPeriod());
		engineerIncharge_tv.setText(workEntity.getEngineerInChargeFirstName() + " " + workEntity.
				getEngineerInChargeLastName() + "\n" + workEntity.getEngineerInChargeDesignation());

		if (workEntity.getRecommendedBy() != null) {
			tv_recommended_by.setText(workEntity.getRecommendedBy());
		} else {
			tv_recommended_by.setText("-");
		}

		if (workEntity.isSkipAgreement()) {
			parentWork_tv.setText(workEntity.getParentWinCode() + " - " + workEntity.getParentWorkName());
		} else {
			tr_parentWork.setVisibility(View.GONE);
		}
		ContractorEntity contractorEntity = workEntity.getContractor();
		if (contractorEntity != null) {
			contractorName_tv.setText(contractorEntity.getName());
			address_tv.setText(contractorEntity.getAddress());
			contactNo_tv.setText(contractorEntity.getMobileNumber());
//			if (contractorEntity.getEmail() != null) {
//				email_tv.setText(contractorEntity.getEmail());
//			} else {
//				email_tv.setText(" - ");
//			}
//			code_tv.setText(contractorEntity.getCode());
//			regdNo_tv.setText(contractorEntity.getRegistrationNumber());
//			panNo_tv.setText(contractorEntity.getPan());
//			if (contractorEntity.getTinNumber() != null) {
//				tinNo_tv.setText(contractorEntity.getTinNumber());
//			} else {
//				tinNo_tv.setText(" - ");
//			}
//			aadharNo_tv.setText(contractorEntity.getAadharNumber());
		}

		ContractorEntity contractorArchiveEntity = workEntity.getContractorEntity();
		if (contractorArchiveEntity != null) {
			contractorName_tv.setText(contractorArchiveEntity.getName());
			address_tv.setText(contractorArchiveEntity.getAddress());
			contactNo_tv.setText(contractorArchiveEntity.getMobileNumber());
			if (contractorArchiveEntity.getEmail() != null) {
				email_tv.setText(contractorArchiveEntity.getEmail());
			} else {
				email_tv.setText(" - ");
			}
			code_tv.setText(contractorArchiveEntity.getCode());
			regdNo_tv.setText(contractorArchiveEntity.getRegistrationNumber());
			panNo_tv.setText(contractorArchiveEntity.getPan());
			if (contractorArchiveEntity.getTinNumber() != null) {
				tinNo_tv.setText(contractorArchiveEntity.getTinNumber());
			} else {
				tinNo_tv.setText(" - ");
			}
			aadharNo_tv.setText(contractorArchiveEntity.getAadharNumber());
		}

		technicalSanctionNumber_tv.setText(workEntity.getTechnicalSanctionNumber());
		technical_sanction_amount_tv.setText(Utils.getAmount(workEntity.getTechnicalSanctionAmount()));
		if (workEntity.getTechnicalSanctionDate() != 0) {
			technicalSanctionDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(workEntity.getTechnicalSanctionDate())));
		}
		if (workEntity.getTechnicalSanctionBy() != null && !workEntity.getTechnicalSanctionBy().isEmpty()) {
			technicalSanctionBy_tv.setText(workEntity.getTechnicalSanctionBy());
		} else {
			technicalSanctionBy_tv.setText(" - ");
		}
		admin_sanction_amount_tv.setText(Utils.getAmount(workEntity.getAdminSanctionAmount()));
		adminSanctionNumber_tv.setText(workEntity.getAdminSanctionNumber());
		if (workEntity.getAdminSanctionDate() != 0) {
			adminSanctionDate_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(workEntity.getAdminSanctionDate())));
		}
		if (workEntity.getAdminSanctionBy() != null && !workEntity.getAdminSanctionBy().isEmpty()) {
			adminSanctionBy_tv.setText(workEntity.getAdminSanctionBy());
		} else {
			adminSanctionBy_tv.setText(" - ");
		}
		if (workEntity.getAgreementNumber() != null && !workEntity.getAgreementNumber().isEmpty()) {
			agreementNumber_tv.setText(workEntity.getAgreementNumber());
		} else {
			agreementNumber_tv.setText(" - ");
		}
		if (workEntity.getScheme() != null && !workEntity.getScheme().isEmpty()) {
			tv_scheme.setText(workEntity.getScheme());
		} else {
			tv_scheme.setText(" - ");
		}
		if (workEntity.getSubScheme() != null && !workEntity.getSubScheme().isEmpty()) {
			tv_sub_scheme.setText(workEntity.getSubScheme());
		} else {
			tv_sub_scheme.setText(" - ");
		}


		if (workEntity.getContractPeriod() !=0) {
			contract_period_days.setText(""+workEntity.getContractPeriod());
		} else {
			contract_period_days.setText(" - ");
		}

		if (workEntity.getEmdAmount() != 0) {
			emdTv.setText(Utils.getAmount(workEntity.getEmdAmount()));
		} else {
			emdTv.setText(" - ");
		}
		if (workEntity.getModeOfAllotment() != null && !workEntity.getModeOfAllotment().isEmpty()) {
			mode_of_execution_tv.setText(workEntity.getModeOfAllotment());
		} else {
			mode_of_execution_tv.setText(" - ");
		}

		bank_guarantee_amount_tv.setText("" + Utils.getAmount(workEntity.getBankGuranteeAmount()));
		performance_guarantee_amount_tv.setText("" + Utils.getAmount(workEntity.getPerformanceGuranteeAmount()));

		bank_guarantee_amount_tv.setText("" + Utils.getAmount(workEntity.getBankGuranteeAmount()));
		performance_guarantee_amount_tv.setText("" + Utils.getAmount(workEntity.getPerformanceGuranteeAmount()));
//		asdAmount.setText("" + Utils.getAmount(workEntity.getAsdAmount()));

		Utils.addFileNumberUI(context, winCode, workEntity.getFileNumber(), (ViewGroup) rootView, 1, true, true, 2, null, R.color.background);

		LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
		boolean isArchive = getArguments().getBoolean("is_archive", false);
		if (isArchive) {
			addFunctionariesForArchive();
//            addFunctionaries();

		} else {
			addFunctionaries();
		}
		try {
			JsonObject jsonObject = null;
			if (Utils.isAdmin(context) || Utils.isSuperAdmin(context) || isArchive) {
				jsonObject = workEntity.getAreas();

			} else {
				jsonObject = workEntity.getAreas();
				// jsonObject = new JsonParser().parse(getArguments().getString("areaDetails")).getAsJsonObject();

			}

			setAreaDetails(jsonObject);
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
		if (isArchive) {
			populateUdasnData2();
		} else {
			populateUdasnData();
		}
	}

	private void populateUdasnData2() {

		try {
			//  wincode_tv.setText(workEntity.getWinCode());

			if (workEntity.getUdAsnEntity().getUdAsnNumber() != null) {
				go_number_tv.setText(workEntity.getUdAsnEntity().getUdAsnNumber());
			} else {
				go_number_tv.setText(" - ");
			}

			if (workEntity.getUdAsnEntity().getUdAsnDate() != 0) {
				go_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(workEntity.getUdAsnEntity().getUdAsnDate()));
			} else {
				go_date_tv.setText(" - ");
			}

			if (workEntity.getUdAsnEntity().getYearOfSanction() != null) {
				yearOfSanction_tv.setText(workEntity.getUdAsnEntity().getYearOfSanction());
			} else {
				yearOfSanction_tv.setText(" - ");
			}
			if (workEntity.getUdAsnEntity().getUdAsnAmount() != 0) {
				go_amount_tv.setText(Utils.getAmount(workEntity.getUdAsnEntity().getUdAsnAmount()));
			} else {
				go_amount_tv.setText(" - ");
			}
			if (workEntity.getUdAsnEntity().getDescription() != null) {
				description_tv.setText(workEntity.getUdAsnEntity().getDescription());
			} else {
				description_tv.setText(" - ");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void populateUdasnData() {

		try {
			//  wincode_tv.setText(workEntity.getWinCode());

			if (workEntity.getUdAsnNumber() != null) {
				go_number_tv.setText(workEntity.getUdAsnNumber());
			} else {
				go_number_tv.setText(" - ");
			}

			if (workEntity.getUdAsnDate() != 0) {
				go_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(workEntity.getUdAsnDate()));
			} else {
				go_date_tv.setText(" - ");
			}

			if (workEntity.getYearOfSanction() != null) {
				yearOfSanction_tv.setText(workEntity.getYearOfSanction());
			} else {
				yearOfSanction_tv.setText(" - ");
			}
			if (workEntity.getUdAsnAmount() != 0) {
				go_amount_tv.setText(Utils.getAmount(workEntity.getUdAsnAmount()));
			} else {
				go_amount_tv.setText(" - ");
			}
			if (workEntity.getUdAsnDescription() != null) {
				description_tv.setText(workEntity.getUdAsnDescription());
			} else {
				description_tv.setText(" - ");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void addFunctionariesForArchive() {
		if (workEntity.getFunctionariesData() != null && !workEntity.getFunctionariesData().isEmpty()) {
			for (FunctionariesEntity entity : workEntity.getFunctionariesData()) {
				LayoutInflater inflater = LayoutInflater.from(context);
				View functionariesItem = inflater.inflate(R.layout.functionaries_item_new, null);
				functionaries_ll.addView(functionariesItem);

				TextView name_tv = (TextView) functionariesItem.findViewById(R.id.name_tv);
				TextView designation_tv = (TextView) functionariesItem.findViewById(R.id.designation_tv);

				name_tv.setText(entity.getEmployeeName());
				designation_tv.setText(entity.getDesignationName());

			}
		}

	}


	private void addFunctionaries() {
		List<String> functonariesIdList = workEntity.getFunctionaries();

		for (String ids : functonariesIdList) {
			FunctionariesEntity functionariesEntity = FunctionariesDAO.getFunctionaries(context, ids);

			LayoutInflater inflater = LayoutInflater.from(context);
			View functionariesItem = inflater.inflate(R.layout.functionaries_item_new, null);
			functionaries_ll.addView(functionariesItem);

			TextView name_tv = (TextView) functionariesItem.findViewById(R.id.name_tv);
			TextView designation_tv = (TextView) functionariesItem.findViewById(R.id.designation_tv);

			name_tv.setText(functionariesEntity.getEmployeeName());
			designation_tv.setText(functionariesEntity.getDesignation());

		}

	}

	public void setAreaDetails(JsonObject areaDetails) {

		LinkedHashMap<String, String> map = new Gson().fromJson(areaDetails, new TypeToken<LinkedHashMap<String, String>>() {
		}.getType());
		ArrayList<String> keyList = new ArrayList(map.keySet());
		Collections.reverse(keyList);
		for (int i = keyList.size() - 1; i >= 0; i--) {
			//get key
			String key = keyList.get(i);
			String value = map.get(key);

			View view = AreaHierarchyUtils.addAreaDetails(area_details_list, context, R.layout.area_details_item);
			TextView title = (TextView) view.findViewById(R.id.title);
			TextView valuetv = (TextView) view.findViewById(R.id.value);

			title.setText(key);
			valuetv.setText(value);

		}

	}
}
