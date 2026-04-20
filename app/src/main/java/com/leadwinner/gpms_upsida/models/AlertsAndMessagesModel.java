package com.leadwinner.gpms_upsida.models;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.AlertsAndMessagesListAdapter;
import com.leadwinner.gpms_upsida.adapters.AlertsListviewAdapter;
import com.leadwinner.gpms_upsida.dao.entity.AlertsEntity;
import com.leadwinner.gpms_upsida.dao.entity.MessageReuestEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AlertsAndMessagesModel implements AlertsListviewAdapter.OnItemRemovedListener {
	private  Context context;
	private  String moduleName;
	private  String winCode;
	private  int menuRes;
	private  AlertDialog alertDialog;
	private  List<String> selectedFunctionariesIdsList;
	public AlertsAndMessagesModel(Context context,String winCode,String moduleName,int menuRes){
		this.context=context;
		this.moduleName=moduleName;
		this.winCode=winCode;
		this.menuRes=menuRes;
		addMenuItem(context,winCode,moduleName,menuRes);
	};
	public AlertsAndMessagesModel(Context context,String winCode,String moduleName){
		this.context=context;
		this.moduleName=moduleName;
		this.winCode=winCode;
	}
	public  void addMenuItem(Context context,String winCode,String moduleName,int menuRes){
		try {
			Log.e("getPermission1223","--"+moduleName+"--");
			try {
				((MainActivity) context).toolbar.getMenu().clear();
			} catch (Exception e) {
				Log.e(Utils.EXCEPTION, e.toString());
			}
			((MainActivity) context).toolbar.inflateMenu(menuRes);
			((MainActivity) context).toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
				@Override
				public boolean onMenuItemClick(MenuItem item) {
					if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
						getAlertsAndMessages(context, winCode, moduleName);
//					getAlertsMessages(context,winCode,null);
					}else {
						Toast.makeText(context, context.getResources().getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
					}
					return false;

				}
			});
			Menu menu = ((MainActivity) context).toolbar.getMenu();
			MenuItem Ivanalytics = menu.findItem(R.id.Ivanalytics);
		}catch ( Exception e) {
			e.printStackTrace();
			Log.e(Utils.EXCEPTION,e.toString());
		}
	}
	public  void getAlertsAndMessages(final Context context,String winCode,String moduleName) {
		ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));

		APIService apiService = ApiUtils.getAPIService();
		Log.e("getPermission1223",winCode+"--"+moduleName+"--");

		final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
		mobileRequestEntity.setWinCode(winCode);
		mobileRequestEntity.setOffset(1);
		mobileRequestEntity.setPageSize(25);
		apiService.getAlertsAndMessages(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
				try {
					Log.w("getAlertsAndMessages", winCode+" -- "+response.body().toString());

					if (dialog!=null&&dialog.isShowing())dialog.dismiss();
					if (response.isSuccessful()) {
						JsonArray jsonObject=response.body().getAsJsonObject()
																.get("results").getAsJsonArray();

							getAlertsMessages(context,winCode,moduleName,jsonObject);

					} else if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string();
						} catch (Exception e) {
							e.printStackTrace();
						}
					} else {

					}

				}catch (Exception e){
					e.printStackTrace();
					if (dialog!=null&&dialog.isShowing())dialog.dismiss();

				}

			}

			@Override
			public void onFailure(Call<JsonElement> call, Throwable t) {
				t.printStackTrace();
				if (dialog!=null&&dialog.isShowing())dialog.dismiss();

			}
		});
	}
	public  void getFunctionaries(final Context context,String winCode,String moduleName) {
		ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(""));
		mobileRequestEntity.setWinCode(winCode);
		apiService.getFunctionariesForAlerts(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
				try {
					if (dialog!=null&&dialog.isShowing())dialog.dismiss();
					if (response.isSuccessful()) {
						Log.w("getFunctionariesAlerts", winCode+" -- "+response.toString());


					List<String> mployeeNames= new ArrayList<>();
					List<String> emploeeIds= new ArrayList<>();
					JsonArray employeesJsonElements=response.body().getAsJsonArray();
					for(int i=0;i<employeesJsonElements.size();i++) {
						mployeeNames.add(employeesJsonElements.get(i).getAsJsonObject().get("name").getAsString() + "(" + employeesJsonElements.get(i).getAsJsonObject().get("designation").getAsString() + ")");
						emploeeIds.add(employeesJsonElements.get(i).getAsJsonObject().get("employeeDesignationId").getAsString());
					}
					sendMessage(context,winCode,moduleName,mployeeNames,emploeeIds);


					} else if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string();
						} catch (Exception e) {
							e.printStackTrace();
						}
					} else {

					}

				}catch (Exception e){
					e.printStackTrace();
					if (dialog!=null&&dialog.isShowing())dialog.dismiss();

				}

			}

			@Override
			public void onFailure(Call<JsonElement> call, Throwable t) {
				t.printStackTrace();
				if (dialog!=null&&dialog.isShowing())dialog.dismiss();

			}
		});
	}

	public  void getAlertsMessages(final Context context,String winCode,String module, JsonArray jsonElements) {
		try {
			LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			View alertLayout = inflater.inflate(R.layout.alerts_messages_list_page, null);
			AlertDialog.Builder alert = new AlertDialog.Builder(context,R.style.myFullscreenAlertDialogStyle);
			alert.setView(alertLayout);
			alert.setCancelable(true);
			final ListView messagesListview =  alertLayout.findViewById(R.id.messagesListview);
			final TextView noDataFountTv =  alertLayout.findViewById(R.id.noDataFountTv);

			AlertsAndMessagesListAdapter alertsAndMessagesListAdapter=new AlertsAndMessagesListAdapter(context,prepareData(jsonElements),winCode,module);
             messagesListview.setAdapter(alertsAndMessagesListAdapter);
             if (alertsAndMessagesListAdapter.getCount()==0){
				 noDataFountTv.setVisibility(View.VISIBLE);
			 }else {
				 noDataFountTv.setVisibility(View.GONE);
			 }
			final TextView createBtn =  alertLayout.findViewById(R.id.createBtn);
			alertDialog = alert.create();
			createBtn.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
						getFunctionaries(context,winCode,module);
					}else {

						Toast.makeText(context, context.getResources().getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();

					}
				}
			});

			alertDialog.show();
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION,e.toString());
			e.printStackTrace();
		}
	}
	public  void sendMessage(final Context context,String winCode,String module,List<String> functionaryNames,List<String> functionaryIds) {
		try {
			LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			View alertLayout = inflater.inflate(R.layout.alerts_create_page, null);
			AlertDialog.Builder alert = new AlertDialog.Builder(context,R.style.myFullscreenAlertDialogStyle);
			alert.setView(alertLayout);
			alert.setCancelable(true);

			EditText message_et=alertLayout.findViewById(R.id.message_tv);
			Spinner functionariesSpinner=alertLayout.findViewById(R.id.functionariesSpinner);
			TextView addFunctionaries=alertLayout.findViewById(R.id.addFunctionaries);
			ListView functionariesList=alertLayout.findViewById(R.id.functionaries);
			Button send_btn=alertLayout.findViewById(R.id.send_btn);
			Button cancel_btn=alertLayout.findViewById(R.id.cancel_btn);



			ArrayAdapter alertsAndMessagesListAdapter = new ArrayAdapter<String>(context, android.R.layout.simple_dropdown_item_1line,functionaryNames);
			functionariesSpinner.setAdapter(alertsAndMessagesListAdapter);

			List<String>selectedFunctionariesList=new ArrayList<>();
			selectedFunctionariesIdsList=new ArrayList<>();
			final AlertDialog dialog = alert.create();

			AlertsListviewAdapter selectedFunctionariesAdapter = new AlertsListviewAdapter(context,selectedFunctionariesList);
			selectedFunctionariesAdapter.setOnItemRemoveListener(this);
			functionariesList.setAdapter(selectedFunctionariesAdapter);

			addFunctionaries.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					HideKeyBordUtils.hideKeyboardFrom((Activity) context,message_et);
					if (!selectedFunctionariesList.contains(functionariesSpinner.getSelectedItem())){
					selectedFunctionariesList.add(functionariesSpinner.getSelectedItem().toString());
					selectedFunctionariesIdsList.add(functionaryIds.get(functionariesSpinner.getSelectedItemPosition()));
					selectedFunctionariesAdapter.notifyDataSetChanged();
				}else {
					   Toast.makeText(context, "Employee already added", Toast.LENGTH_SHORT).show();
				   }
				}
			});
			cancel_btn.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v)
				{
					dialog.dismiss();
				}
			});

			send_btn.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					if (!message_et.getText().toString().equals("")){
						if (!selectedFunctionariesIdsList.isEmpty()){
							saveAlertsAndMessages(context,winCode,message_et.getText().toString(),selectedFunctionariesIdsList,dialog);
						}else {
							Toast.makeText(context, "Please Select Functionaries", Toast.LENGTH_SHORT).show();

						}
					}else {
						Toast.makeText(context, "Please Enter Message", Toast.LENGTH_SHORT).show();
					}

				}
			});





			dialog.show();
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION,e.toString());
			e.printStackTrace();
		}
	}
	public List<AlertsEntity> prepareData(JsonArray jsonElements){
		List<AlertsEntity> alertsEntities=new ArrayList<>();
		for (int i=0;i<jsonElements.size();i++){
			JsonArray jsonArray;
			JsonObject jsonObject=jsonElements.get(i).getAsJsonObject();
			AlertsEntity alertsEntity=new AlertsEntity();
			alertsEntity.setId(jsonObject.get("id").getAsString());
			alertsEntity.setRecordId(jsonObject.get("recordId").getAsString());
			alertsEntity.setMessage(jsonObject.get("message").getAsString());
			alertsEntity.setCreatedAt(DateAndTimeUtils.getFormattedDateFromLongToDate(jsonObject.get("createdDate").getAsLong(),"d MMM yyyy, hh:mm:ss a"));
			alertsEntity.setSenderFirstName(jsonObject.get("employeeName").getAsString()+"("+jsonObject.get("designationName").getAsString()+")");
		alertsEntities.add(alertsEntity);
		}
		Collections.reverse(alertsEntities);
		return alertsEntities;
	}

	public  void saveAlertsAndMessages(final Context context,String winCode,String message, List<String> functionaries, Dialog mainDialog) {
		ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();

		Log.e("getPermission1223",winCode+"--"+moduleName+"--");
		MessageReuestEntity messageReuestEntity=new MessageReuestEntity();
		messageReuestEntity.setMessage(message);
		messageReuestEntity.setWinCode(winCode);
		messageReuestEntity.setFunctionaries(functionaries);

		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(messageReuestEntity));
		apiService.saveAlertsAndMessages(mobileRequestEntity).enqueue(new Callback<Void>() {
			@Override
			public void onResponse(Call<Void> call, Response<Void> response) {
				try {
					Log.w("getAlertsAndMessages", winCode+" -- "+response.toString());

					if (dialog!=null&&dialog.isShowing())dialog.dismiss();
					if (response.isSuccessful()) {
						if (response.code() == Utils.OK) {
							mainDialog.dismiss();
							if (alertDialog!=null)alertDialog.dismiss();
							getAlertsAndMessages(context,winCode,moduleName);

						}

					} else if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string();
						} catch (Exception e) {
							e.printStackTrace();
						}
					} else {

					}

				}catch (Exception e){
					e.printStackTrace();
					if (dialog!=null&&dialog.isShowing())dialog.dismiss();

				}

			}

			@Override
			public void onFailure(Call<Void> call, Throwable t) {
				t.printStackTrace();
				if (dialog!=null&&dialog.isShowing())dialog.dismiss();

			}
		});
	}
	public  void getFunctionariesForAlerts(final Context context,String winCode,String recordId) {
		ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, new Gson().toJson(""));
		mobileRequestEntity.setRecordId(recordId);
		mobileRequestEntity.setWinCode(winCode);
		apiService.getSelectedFunctionariesForAlerts(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
				try {
					Log.w("SelectedFunctionaries", winCode+" -- "+response.body().toString());

					if (dialog!=null&&dialog.isShowing())dialog.dismiss();
					if (response.isSuccessful()) {
						JsonArray jsonElements=response.body().getAsJsonArray();
						List<String> employees=new ArrayList<>();
						for (int i=0;i<jsonElements.size();i++){
							JsonArray jsonArray;
							JsonObject jsonObject=jsonElements.get(i).getAsJsonObject();
							employees.add(jsonObject.get("name").getAsString()+"("+jsonObject.get("designation").getAsString()+")"+" - "+jsonObject.get("mobileNumber").getAsString());
						}

						getSelectedFunctionariesForAlerts(context,winCode,null,employees);



					} else if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string();
						} catch (Exception e) {
							e.printStackTrace();
						}
					} else {

					}

				}catch (Exception e){
					e.printStackTrace();
					if (dialog!=null&&dialog.isShowing())dialog.dismiss();

				}

			}

			@Override
			public void onFailure(Call<JsonElement> call, Throwable t) {
				t.printStackTrace();
				if (dialog!=null&&dialog.isShowing())dialog.dismiss();

			}
		});
	}


	public  void getSelectedFunctionariesForAlerts(final Context context,String winCode,String module, List<String> functionariesList) {
		try {
			LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			View alertLayout = inflater.inflate(R.layout.functionaries_layout, null);
			AlertDialog.Builder alert = new AlertDialog.Builder(context);
			alert.setView(alertLayout);
			alert.setCancelable(true);
			final ListView funtionariesListView =  alertLayout.findViewById(R.id.functionariesList);
			ArrayAdapter alertsAndMessagesListAdapter=new ArrayAdapter<String>(context,android.R.layout.simple_dropdown_item_1line,functionariesList);
			funtionariesListView.setAdapter(alertsAndMessagesListAdapter);

			final TextView close =  alertLayout.findViewById(R.id.close);
			final AlertDialog dialog = alert.create();
			close.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					dialog.dismiss();
				}
			});

			dialog.show();
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION,e.toString());
			e.printStackTrace();
		}
	}

	@Override
	public void onItemChanged(int position) {
      if (selectedFunctionariesIdsList!=null)selectedFunctionariesIdsList.remove(position);
	}
}
