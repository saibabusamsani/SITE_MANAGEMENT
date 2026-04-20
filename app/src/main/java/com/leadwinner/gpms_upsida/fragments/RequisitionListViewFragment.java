package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.FunctionariesDAO;
import com.leadwinner.gpms_upsida.dao.RequisitionFunctinariesDAO;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionDetails;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.AreaHierarchyUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * The type Requisition list view fragment.
 */
public class RequisitionListViewFragment extends Fragment implements View.OnClickListener, Toolbar.OnMenuItemClickListener {

	private TextView wincode_tv;
	private TextView work_name_tv;
	private TextView ulb_code_tv;
	private TextView memo_no_tv;
	private TextView client_name_tv;
	private TextView main_category_tv;
	private TextView ulb_name_tv, msg_tv;
	private TextView requisition_date_tv;
	private TextView scheme_tv;
	private TextView zone_lbl_tv;
	private TextView file_no_tv;
	private RequisitionEntity requisitionEntity;
	private Button create_inception;
	private LoginResponseEntity loginDetails;
	private Context context;
	/**
	 * The Progress dialog.
	 */
	ProgressDialog progressDialog;
	private String winCode;
	private TextView type_of_work_tv;
	private TableLayout area_details_list;

	private TextView departement_label;
	private TextView department_tv;
	private TextView nature_of_work_tv;
	private TextView recommand_tv;
	private TextView description_tv;
	private LinearLayout functionaries_ll;



	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {

		context = getActivity();
		loginDetails = Utils.getLoginDetails(context);
		View rootView = inflater.inflate(R.layout.requisation_list_details, container, false);
		wincode_tv = (TextView) rootView.findViewById(R.id.wincode_tv);
		work_name_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
		zone_lbl_tv = (TextView) rootView.findViewById(R.id.zone_lbl_tv);
		ulb_code_tv = (TextView) rootView.findViewById(R.id.ulb_code_tv);
		memo_no_tv = (TextView) rootView.findViewById(R.id.memo_no_tv);
		// department_tv = (TextView) rootView.findViewById(R.id.department_tv);
		client_name_tv = (TextView) rootView.findViewById(R.id.client_name_tv);
		scheme_tv = (TextView) rootView.findViewById(R.id.scheme_tv);
		main_category_tv = (TextView) rootView.findViewById(R.id.main_category_tv);
		ulb_name_tv = (TextView) rootView.findViewById(R.id.ulb_name_tv);
		requisition_date_tv = (TextView) rootView.findViewById(R.id.requisition_date_tv);
		create_inception = (Button) rootView.findViewById(R.id.create_inception);
		msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
		file_no_tv = (TextView) rootView.findViewById(R.id.file_no_tv);
		type_of_work_tv = (TextView) rootView.findViewById(R.id.type_of_work_tv);
		area_details_list = (TableLayout) rootView.findViewById(R.id.area_details_list);
		description_tv = rootView.findViewById(R.id.description_tv);
		functionaries_ll =  rootView.findViewById(R.id.functionaries_ll);

		departement_label = rootView.findViewById(R.id.departement_label);
		department_tv = rootView.findViewById(R.id.department_tv);
		nature_of_work_tv = rootView.findViewById(R.id.nature_of_work_tv);
		recommand_tv = rootView.findViewById(R.id.recommand_tv);
		zone_lbl_tv.setText(SPHelper.getSP(context, "ulbLableName"));
		create_inception.setOnClickListener(this);
		if (!Utils.getPermission2(context, Utils.PERMISSION_INCEPTION_CREATE)) {
			create_inception.setVisibility(View.GONE);
		} else {
			create_inception.setVisibility(View.VISIBLE);
		}

		departement_label.setText("" + SPHelper.getSP(context, "departmentLabel"));

		requisitionEntity = new RequisitionEntity();
		try {

			/*If coming from Requisition list Fragment
			Retrieving data from Bundle Else From Server by calling a method : @getRequisitionInfo() */
			if (getArguments() != null) {
				Bundle bundle = getArguments();
				requisitionEntity.setWinCode(bundle.getString("wincode"));
				requisitionEntity.setUlbName(bundle.getString("ulb_name"));
				requisitionEntity.setUlbCode(bundle.getString("ulb_code"));
				requisitionEntity.setWorkName(bundle.getString("work_name"));
				requisitionEntity.setClientName(bundle.getString("client_name"));
				requisitionEntity.setMemoNumber(bundle.getString("memo_no"));
				requisitionEntity.setRequisitionDate(bundle.getLong("requisition_date"));
				requisitionEntity.setMainCategory(bundle.getString("mainCategory"));
				requisitionEntity.setScheme(bundle.getString("scheme"));
				requisitionEntity.setFileNumber(bundle.getString("fileNumber"));
				requisitionEntity.setWard(bundle.getString("ward"));
				requisitionEntity.setAreas(new Gson().fromJson(bundle.getString("areas"), JsonObject.class));
				requisitionEntity.setTypeOfWorks(bundle.getStringArrayList("typeOfWorks"));
				requisitionEntity.setDepartment(bundle.getString("department"));
				requisitionEntity.setNatureOfWork(bundle.getString("natureOfWork"));
				requisitionEntity.setRecommendedBy(bundle.getString("recomondedBy"));
				requisitionEntity.setRequisitionDescription(bundle.getString("description"));
				populateData();
				((MainActivity) (context)).setAllStagesWorkWincode(requisitionEntity.getWinCode());
			} else {
				winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
				if (winCode.isEmpty()) {
					winCode = getArguments().getString("winCode", null);
					((MainActivity) (context)).setAllStagesWorkWincode(winCode);
				}
				getRequisitionInfo();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
       /* if (loginDetails.isAdmin() || loginDetails.isSuperAdmin()){
            create_inception.setVisibility(View.GONE);
        }*/
		Utils.changeLableText(context, (ViewGroup) rootView, null);
		Utils.changeLableName(context, (ViewGroup) rootView);
		return rootView;


	}
	@SuppressLint("NonConstantResourceId")
	@Override
	public boolean onMenuItemClick(MenuItem item) {
		Bundle bundle = new Bundle();
		FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
		switch (item.getItemId()) {
			case R.id.doclist:
				Fragment fragment = new DocumentsForALLViewFragment();
				FragmentTransaction fragmentTransaction = manager.beginTransaction();
				bundle.putString("win_code", winCode);
				String backStackName = fragment.getClass().getName();
				fragmentTransaction.addToBackStack(backStackName);
				fragment.setArguments(bundle);
				fragmentTransaction.replace(R.id.container, fragment);
				fragmentTransaction.commit();
				break;
			case R.id.alert_messages:
				AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel(getContext(), winCode, Utils.MODULES.WO.name());
				alertsAndMessagesModel.getAlertsAndMessages(context, winCode, Utils.MODULES.WO.name());
				break;
			default:
				break;
		}
		return false;
	}

	@Override
	public void onStart() {
		super.onStart();

		((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.doc);
//        ((MainActivity) getActivity()).toolbar.inflateMenu(R.menu.alerts_messages);
		((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);

	}
	@Override
	public void onStop() {
		((MainActivity) requireActivity()).toolbar.getMenu().clear();
		setHasOptionsMenu(false);
		super.onStop();
	}

	/*Getting Requisition View details from server .
	* Passing MobileRequestEntity as a body which contains current logged in employee details.*/
	private void getRequisitionInfo() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
			MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
			progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
			APIService apiService = ApiUtils.getAPIService();
			apiService.getRequisitionDetailsForAsn(mobileRequestEntity).enqueue(new Callback<RequisitionEntity>() {
				@Override
				public void onResponse(@NonNull Call<RequisitionEntity> call, @NonNull Response<RequisitionEntity> response) {

					progressDialog.dismiss();
					 requisitionEntity = response.body();
					if (requisitionEntity != null) {

						populateData();
					}
				}

				@Override
				public void onFailure(@NonNull Call<RequisitionEntity> call, @NonNull Throwable t) {
					msg_tv.setVisibility(View.VISIBLE);
					Log.w("Http", "" + t.toString());
					progressDialog.dismiss();
				}
			});

		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}
	}

	/*
	* Populating the data */
	private void populateData() {
		try{
		wincode_tv.setText(requisitionEntity.getWinCode());
		work_name_tv.setText(requisitionEntity.getWorkName());
		if (requisitionEntity.getFileNumber() != null) {
			file_no_tv.setText(requisitionEntity.getFileNumber());
		} else {
			file_no_tv.setText(" - ");
		}

		if (requisitionEntity.getTypeOfWorks() != null && !requisitionEntity.getTypeOfWorks().isEmpty()) {
			String str = "";
			for (String a : requisitionEntity.getTypeOfWorks()) {
				str = str + a + ", ";
			}

			type_of_work_tv.setText(str);
		} else {
			type_of_work_tv.setText(" - ");
		}

		memo_no_tv.setText(requisitionEntity.getMemoNumber());
		client_name_tv.setText(requisitionEntity.getClientName());
		ulb_name_tv.setText(requisitionEntity.getUlbName());
		main_category_tv.setText(requisitionEntity.getMainCategory());
		if (requisitionEntity.getScheme() != null) {
			scheme_tv.setText(requisitionEntity.getScheme());
		} else {
			scheme_tv.setText(" - ");
		}
		requisition_date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(requisitionEntity.getRequisitionDate())));
		if (requisitionEntity.getAreas() != null) {
			LinkedHashMap<String, String> areaMap = new Gson().fromJson(requisitionEntity.getAreas().toString(), LinkedHashMap.class);
			ArrayList<String> keyList = new ArrayList(areaMap.keySet());
			Collections.reverse(keyList);
			for (int i = keyList.size() - 1; i >= 0; i--) {
				//get key
				String key = keyList.get(i);
				String value = String.valueOf(areaMap.get(key));

				View view = AreaHierarchyUtils.addAreaDetails(area_details_list, context, R.layout.area_details_item);
				TextView title = (TextView) view.findViewById(R.id.title);
				TextView valuetv = (TextView) view.findViewById(R.id.value);

				title.setText(key);
				if (value != null) {
					valuetv.setText(value);
				} else {
					valuetv.setText(" - ");
				}


			}
			if (requisitionEntity.getDepartment() != null) {
				department_tv.setText(requisitionEntity.getDepartment());
			} else {
				department_tv.setText("-");

			}

			if (requisitionEntity.getNatureOfWork() != null) {
				nature_of_work_tv.setText(requisitionEntity.getNatureOfWork());
			} else {
				nature_of_work_tv.setText("-");

			}
			if (requisitionEntity.getRecommendedBy() != null) {
				recommand_tv.setText(requisitionEntity.getRecommendedBy());
			} else {
				recommand_tv.setText("-");

			}

		}
		if (requisitionEntity.getRequisitionDescription() != null) {
			description_tv.setText(requisitionEntity.getRequisitionDescription());
		} else {
			description_tv.setText(" - ");
		}
		addFunctionaries(requisitionEntity.getWinCode());
	}catch (Exception e){

		}
	}

	@Override
	public void onClick(View view) {

		Fragment fragment = new WorkInceptionFragment();

		//  create_inception.setVisibility(View.VISIBLE);
		if (fragment != null) {
			Bundle bundle = new Bundle();
			bundle.putString("fileNumber", requisitionEntity.getFileNumber());
			bundle.putString("wincode", requisitionEntity.getWinCode());
			bundle.putString("workname", requisitionEntity.getWorkName());
			bundle.putString("client_name", requisitionEntity.getClientName());
			bundle.putString("mainCategory", requisitionEntity.getMainCategory());
			bundle.putString("scheme", requisitionEntity.getScheme());
			bundle.putBoolean("isFromRequisition", true);

			fragment.setArguments(bundle);
			FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
			fragmentTransaction.replace(R.id.container, fragment);
			fragmentTransaction.commit();
		}
	}
	/*
	* Adding functionaries dynamically to the view by retrieving them from local DB.*/
	private void addFunctionaries(String winCode) {
		List<String> functonariesIdList = RequisitionFunctinariesDAO.getRequisitionFunctionaries(winCode, context);
		functionaries_ll.removeAllViews();
		functionaries_ll.removeAllViewsInLayout();
		for (String ids : functonariesIdList) {
			FunctionariesEntity functionariesEntity = FunctionariesDAO.getFunctionaries(context, ids);

			LayoutInflater inflater = LayoutInflater.from(context);
			View functionariesItem = inflater.inflate(R.layout.functionaries_item_new, null);
			functionaries_ll.addView(functionariesItem);

			TextView name_tv = (TextView) functionariesItem.findViewById(R.id.name_tv);
			TextView designation_tv = (TextView) functionariesItem.findViewById(R.id.designation_tv);

			if (functionariesEntity.getEmployeeName()!=null){
				name_tv.setText(functionariesEntity.getEmployeeName());
			}else {
				name_tv.setText(getString(R.string.null_data));
			}
			if (functionariesEntity.getDesignation()!=null){
				designation_tv.setText(functionariesEntity.getDesignation());
			}else {
				designation_tv.setText(getString(R.string.null_data));
			}

		}

	}
}