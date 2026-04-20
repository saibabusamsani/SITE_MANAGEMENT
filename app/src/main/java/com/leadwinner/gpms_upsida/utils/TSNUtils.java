package com.leadwinner.gpms_upsida.utils;

import android.app.ProgressDialog;
import android.content.Context;
import android.util.Log;
import android.widget.Spinner;

import androidx.lifecycle.MutableLiveData;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TSNUtils {
	MutableLiveData<List<String>> csorListData =new MutableLiveData<>();

	public void getCsors(final Context context,final Spinner csor_sp) {
		ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
		APIService apiService = ApiUtils.getAPIService();

		final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
		apiService.getCsors(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
				try {
					Log.w("Http", " -- "+response.body().toString());

					if (dialog!=null&&dialog.isShowing())dialog.dismiss();
					if (response.isSuccessful()) {
						JsonArray jsonElements=response.body().getAsJsonObject().get("response").getAsJsonArray();
						List<String> strings=new ArrayList<>();
						strings.add(context.getString(R.string.select_csor));
						for (int i=0;i<jsonElements.size();i++){
							 strings.add(jsonElements.get(i).getAsJsonObject().get("csorYear").getAsString());
						}
						csorListData.setValue(strings);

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
				Log.w("Error", " -- "+t.toString());
				if (dialog!=null&&dialog.isShowing())dialog.dismiss();

			}
		});
	}

}
