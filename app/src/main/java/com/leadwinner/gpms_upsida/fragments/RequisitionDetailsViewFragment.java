package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionDetails;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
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

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * @author Parvez
 * The type Requisition details view fragment.
 */
public class RequisitionDetailsViewFragment extends Fragment {

	/**
	 * The Progress dialog.
	 */
	ProgressDialog progressDialog;
	/**
	 * The Win code.
	 */
	String winCode;
	private TextView wincode_tv;
	private TextView file_no_tv;
	private TextView work_name_tv;
	private TextView ulb_code_tv;
	private TextView memo_no_tv;
	private TextView client_name_tv;
	private TextView ulb_name_tv, msg_tv;
	private TextView requisition_date_tv;
	private TextView scheme_tv;
	private TextView typeOfWork_tv;
	private TextView zone_lbl_tv;
	private RequisitionDetails requisitionEntity;
	private LoginResponseEntity loginDetails;
	private Context context;
	private TextView main_category_tv;
	private TableLayout area_details_list;
	private TextView departement_label;
	private TextView department_tv;
	private TextView nature_of_work_tv;
	private TextView recommand_tv;
	private TableLayout requisition_tl;
	private static final  String departmentLabel ="departmentLabel";


	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {

		context = getActivity();
		loginDetails = Utils.getLoginDetails(context);
		View rootView = inflater.inflate(R.layout.requisation_details_view, container, false);

		wincode_tv =  rootView.findViewById(R.id.wincode_tv);
		work_name_tv =  rootView.findViewById(R.id.work_name_tv);
		zone_lbl_tv =  rootView.findViewById(R.id.zone_lbl_tv);
		ulb_code_tv =  rootView.findViewById(R.id.ulb_code_tv);
		memo_no_tv =  rootView.findViewById(R.id.memo_no_tv);
		client_name_tv =  rootView.findViewById(R.id.client_name_tv);
		ulb_name_tv =  rootView.findViewById(R.id.ulb_name_tv);
		requisition_date_tv =  rootView.findViewById(R.id.requisition_date_tv);
		msg_tv =  rootView.findViewById(R.id.msg_tv);
		scheme_tv =  rootView.findViewById(R.id.scheme_tv);
		file_no_tv =  rootView.findViewById(R.id.file_no_tv);
		typeOfWork_tv =  rootView.findViewById(R.id.type_of_work_tv);
		main_category_tv =  rootView.findViewById(R.id.main_category_tv);
		area_details_list =  rootView.findViewById(R.id.area_details_list);
		requisition_tl =  rootView.findViewById(R.id.requisition_tl);
		zone_lbl_tv.setText(SPHelper.getSP(context, "ulbLableName"));

		winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
		addMenuItem();
		if (getArguments() != null && getArguments().containsKey("winCode")) {
			winCode = getArguments().getString("winCode", null);
		}
		departement_label = rootView.findViewById(R.id.departement_label);
		department_tv = rootView.findViewById(R.id.department_tv);
		nature_of_work_tv = rootView.findViewById(R.id.nature_of_work_tv);
		recommand_tv = rootView.findViewById(R.id.recommand_tv);
		departement_label.setText(MessageFormat.format("{0}", SPHelper.getSP(context, "departmentLabel")));
		try {
			getRequisitionInfo();

		} catch (Exception e) {
			e.printStackTrace();
		}
		Utils.changeLableText(context, (ViewGroup) rootView, null);
		Utils.changeLableName(context, (ViewGroup) rootView);
		addMenuItem();
		return rootView;
	}
	public void addMenuItem(){
		AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
				(context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);
	}

	private void getRequisitionInfo() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
			progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
			APIService apiService = ApiUtils.getAPIService();
			apiService.getRequisitionDetailsForAsn2(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
				@Override
				public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
					progressDialog.dismiss();
					JsonObject mbObject = null;
					if (response.body() != null) {
						mbObject = response.body().getAsJsonObject();
					}
					assert mbObject != null;
					requisitionEntity = new Gson().fromJson(mbObject.getAsJsonObject("requisitionDetails"), new TypeToken<RequisitionDetails>() {
					}.getType());

					if (requisitionEntity != null&& requisitionEntity.isIsRequisitionCompleted()) {
						msg_tv.setVisibility(View.GONE);
						requisition_tl.setVisibility(View.VISIBLE);

						populateData();
					}else {
						requisition_tl.setVisibility(View.GONE);
						msg_tv.setVisibility(View.VISIBLE);
					}
				}

				@Override
				public void onFailure(Call<JsonElement> call, Throwable t) {
					progressDialog.dismiss();
				}
			});
		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}
	}
	private void populateData() {
		wincode_tv.setText(requisitionEntity.getWinCode());
		work_name_tv.setText(requisitionEntity.getWorkName());
		if (requisitionEntity.getFileNumber() != null) {
			file_no_tv.setText(requisitionEntity.getFileNumber());
		} else {
			file_no_tv.setText(" - ");
		}
		if (requisitionEntity.getMainCategory() != null) {
			main_category_tv.setText(requisitionEntity.getMainCategory());
		} else {
			main_category_tv.setText(" - ");
		}

		//ulb_code_tv.setText(requisitionEntity.getUlbCode());
		if (requisitionEntity.getMemoNumber() != null) {
			memo_no_tv.setText(requisitionEntity.getMemoNumber());
		} else {
			memo_no_tv.setText(" - ");
		}
		client_name_tv.setText(requisitionEntity.getClientName());
		ulb_name_tv.setText(requisitionEntity.getUlbCode());
		if (requisitionEntity.getTypeOfWorks() != null && !requisitionEntity.getTypeOfWorks().isEmpty()) {
			String str = "";
			for (String a : requisitionEntity.getTypeOfWorks()) {
				str = str + a + ", ";
			}

			typeOfWork_tv.setText(str);
		} else {
			typeOfWork_tv.setText(" - ");
		}
		if (requisitionEntity.getScheme() != null) {
			scheme_tv.setText(requisitionEntity.getScheme());
		} else {
			scheme_tv.setText(" - ");

		}
		requisition_date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(requisitionEntity.getRequisitionDate())));
		if (requisitionEntity.getAreas() != null) {
			LinkedHashMap<String, String> areaMap = requisitionEntity.getAreas();
			ArrayList<String> keyList = new ArrayList(areaMap.keySet());
			Collections.reverse(keyList);
			for (int i = keyList.size() - 1; i >= 0; i--) {
				//get key
				String key = keyList.get(i);
				String value = String.valueOf(areaMap.get(key));

				View view = AreaHierarchyUtils.addAreaDetails(area_details_list, context, R.layout.area_details_item);
				TextView title =  view.findViewById(R.id.title);
				TextView valuetv =  view.findViewById(R.id.value);

				title.setText(key);
				if (value != null) {
					valuetv.setText(value);
				} else {
					valuetv.setText(" - ");
				}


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


}