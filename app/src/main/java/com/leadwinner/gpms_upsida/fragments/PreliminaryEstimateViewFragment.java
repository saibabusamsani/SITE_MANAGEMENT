package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PrefaceDetails;
import com.leadwinner.gpms_upsida.dao.entity.PreliminaryDeatilsEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionDocumentEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class PreliminaryEstimateViewFragment extends Fragment implements
		Callback<PreliminaryDeatilsEntity>, View.OnClickListener {
	private TextView name_tv;
	private TextView winCode_tv;
	private TextView description_tv;
	private TextView preliminary_est_amt_et;
	private ImageView preliminary_est_doc_Download;
	private TextView preliminary_est_doc_upload;
	private Context context;
	private ProgressBar progressBar;
	private String winCode;
	private PreliminaryDeatilsEntity preliminaryDeatilsEntity;
	private PrefaceDetails prefaceDetails;

	private boolean isPreliminaryEstimate = false;
	private double preliminaryEstAmount;
	private TableLayout preliminary_rl;
	private TableLayout pre_preface_tl;

	private List<QCInspectionDocumentEntity> documentList;

	private TextView rates_tv, referrence_tv, scope_of_work_tv, recommended_mode_of_exe_tv;
	private TextView preliminary_edit_btn;
	private TextView preface_edit_btn;
	private TextView prefaceTimePeriod;

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {
		View rootView = inflater.inflate(R.layout.preliminary_esti_view, container, false);
		context = getActivity();
		progressBar = rootView.findViewById(R.id.progress_bar);
		preliminary_est_amt_et = rootView.findViewById(R.id.preliminary_est_amt_et);
		preliminary_est_doc_Download = rootView.findViewById(R.id.preliminary_est_doc_Download);
		preliminary_est_doc_upload = rootView.findViewById(R.id.preliminary_est_doc_upload);
		name_tv = rootView.findViewById(R.id.name_tv);
		winCode_tv = rootView.findViewById(R.id.wincode_tv);
		preliminary_rl = rootView.findViewById(R.id.preliminary_rl);
		rates_tv = rootView.findViewById(R.id.rates_tv);
		referrence_tv = rootView.findViewById(R.id.referrence_tv);
		scope_of_work_tv = rootView.findViewById(R.id.scope_of_work_tv);
		recommended_mode_of_exe_tv = rootView.findViewById(R.id.recommended_mode_of_exe_tv);
		description_tv = rootView.findViewById(R.id.description_tv);
		pre_preface_tl = rootView.findViewById(R.id.pre_preface_tl);
		preliminary_edit_btn = rootView.findViewById(R.id.preliminary_edit_btn);
		preface_edit_btn = rootView.findViewById(R.id.preface_edit_btn);
		prefaceTimePeriod = rootView.findViewById(R.id.prefaceTimePeriod);
		pre_preface_tl.setVisibility(View.GONE);
		Bundle bundle = getArguments();
		preliminary_est_doc_Download.setOnClickListener(this);
		preliminary_edit_btn.setOnClickListener(this);
		preface_edit_btn.setOnClickListener(this);

		if (getArguments() != null && getArguments().containsKey("isFromDE") &&
				getArguments().getBoolean("isFromDE")) {
			if (getArguments() != null && getArguments().containsKey("currentStatus") &&
					!getArguments().getString("currentStatus").equals("APPROVED")) {
				preliminary_edit_btn.setVisibility(View.VISIBLE);
				preface_edit_btn.setVisibility(View.VISIBLE);
			}

		} else if (getArguments() != null && getArguments().containsKey("isFromGO") &&
				getArguments().getBoolean("isFromGO") &&
				!getArguments().getString("currentStatus").equals("APPROVED")) {

			preliminary_edit_btn.setVisibility(View.VISIBLE);
			preface_edit_btn.setVisibility(View.VISIBLE);
		} else {
			preliminary_edit_btn.setVisibility(View.GONE);
			preface_edit_btn.setVisibility(View.GONE);
		}


		winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
		if (winCode.isEmpty() && getArguments() != null && getArguments().containsKey("winCode")) {
			winCode = getArguments().getString("winCode", null);
		}
		Log.w("winCode", "id" + winCode);
		documentList = new ArrayList<>();

		if (getArguments() != null && (getArguments().containsKey("isFromGO")
				|| getArguments().containsKey("isFromWorkSearch")
				|| getArguments().containsKey("isFromAllViews"))) {
			getPreliminaryEstiData();
		} else {
			getPrefaceDetails();
		}
		Utils.changeLableName(context, (ViewGroup) rootView);
		AlertsAndMessagesModel alertsAndMessagesModel=new AlertsAndMessagesModel
				(context,winCode, Utils.MODULES.INCP.name(),R.menu.alerts_messages);
		return rootView;
	}
	private void getPreliminaryEstiData() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
			mobileRequestEntity.setWinCode(winCode);
			progressBar.setVisibility(View.VISIBLE);
			APIService apiService = ApiUtils.getAPIService();
			apiService.getPreliminaryView(mobileRequestEntity).enqueue(this);
		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}
	}

	@Override
	public void onResponse(Call<PreliminaryDeatilsEntity> call, Response<PreliminaryDeatilsEntity> response) {
		if (response.isSuccessful()) {
			preliminaryDeatilsEntity = response.body();
			if (preliminaryDeatilsEntity != null) {
				populateData();
			}else {
				preliminary_rl.setVisibility(View.GONE);
				pre_preface_tl.setVisibility(View.GONE);
			}
		} else if (response.code() == Utils.UNAUTHORISED) {
			String msg = "Session expired";
			try {
				msg = response.errorBody().string().toString();
			} catch (Exception e) {
				Log.e(Utils.EXCEPTION,e.toString());
			}
			Utils.sessionExpired(context, "" + msg);
		} else {
			Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
		}

	}

	@Override
	public void onFailure(Call<PreliminaryDeatilsEntity> call, Throwable t) {

		Toast.makeText(context,
				getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
				.show();
		Log.w("Http", "" + t.toString());
		progressBar.setVisibility(View.GONE);

	}

	@Override
	public void onDestroyView() {
		super.onDestroyView();

	}

	private void populateData() {
		progressBar.setVisibility(View.GONE);

		if (preliminaryDeatilsEntity.getPreliminaryEstDetails()!=null&&
				preliminaryDeatilsEntity.getPreliminaryEstDetails().isIsPreliminaryEstimate()) {

			name_tv.setText(preliminaryDeatilsEntity.getPreliminaryEstDetails().getWorkName());
			winCode_tv.setText(preliminaryDeatilsEntity.getPreliminaryEstDetails().getWinCode());

			if (preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryEstAmount() != 0) {
				preliminary_est_amt_et.setText("" + String.format("%.0f", preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryEstAmount()));
			} else {
				preliminary_est_amt_et.setText(" 0 ");
			}

			preliminary_est_amt_et.addTextChangedListener(new TextWatcher() {
				@Override
				public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

				}

				@Override
				public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

				}

				@Override
				public void afterTextChanged(Editable editable) {

					String s = preliminary_est_amt_et.getText().toString();
					//  double d = Math.round(Double.parseDouble(s) * 100.0) / 100.0;
					try {
						preliminaryEstAmount = Double.parseDouble(s);
					} catch (Exception e) {
						Log.e(Utils.EXCEPTION,e.toString());
					}
				}
			});
			if (preliminaryDeatilsEntity.getPreliminaryEstDetails().getCurrentStatus().equals("APPROVED")){
				preliminary_edit_btn.setVisibility(View.GONE);

			}
//            ((MainActivity) context).setPreliminaryEstimate(preliminaryDeatilsEntity.getPreliminaryEstDetails().isIsPreliminaryEstimate());

		} else {
			Toast.makeText(context, getString(R.string.no_data_found), Toast.LENGTH_SHORT).show();
			preliminary_rl.setVisibility(View.GONE);
		}


		if (preliminaryDeatilsEntity.getPrefaceDetails()!=null&&
				preliminaryDeatilsEntity.getPrefaceDetails().isPrefaceCompleted()) {
			pre_preface_tl.setVisibility(View.VISIBLE);
			rates_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceRates());
			referrence_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceReference());
			scope_of_work_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceScopeOfWork());
			recommended_mode_of_exe_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceModeOfAllotment());
			prefaceTimePeriod.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceTimePeriod());
			description_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceDescription());
		}else {
			pre_preface_tl.setVisibility(View.GONE);

		}


		if (getArguments() != null && getArguments().containsKey("preliminaryEstupdate")) {
			preliminary_est_amt_et.setEnabled(false);
		}

	}

	private void getPrefaceDetails() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
			mobileRequestEntity.setWinCode(winCode);

			progressBar.setVisibility(View.VISIBLE);

			APIService apiService = ApiUtils.getAPIService();
			apiService.getPrefaceview(mobileRequestEntity).enqueue(new Callback<PrefaceDetails>() {
				@Override
				public void onResponse(Call<PrefaceDetails> call, Response<PrefaceDetails> response) {


					progressBar.setVisibility(View.GONE);
					if (response.isSuccessful()) {
						preliminaryDeatilsEntity = new PreliminaryDeatilsEntity();
						preliminaryDeatilsEntity.setPrefaceDetails(response.body());
						preliminary_rl.setVisibility(View.GONE);
						pre_preface_tl.setVisibility(View.VISIBLE);
						rates_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceRates());
						referrence_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceReference());
						scope_of_work_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceScopeOfWork());
						prefaceTimePeriod.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceTimePeriod());
						recommended_mode_of_exe_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceModeOfAllotment());
						description_tv.setText(preliminaryDeatilsEntity.getPrefaceDetails().getPrefaceDescription());


					}

				}

				@Override
				public void onFailure(Call<PrefaceDetails> call, Throwable t) {
					Log.w("Http", "" + t.toString());

					progressBar.setVisibility(View.GONE);

				}
			});

		} else {

			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();

		}
	}


	@Override
	public void onClick(View view) {
		Bundle bundle = new Bundle();
		Fragment fragment = new UpdatePreliminaryOrPrefacedeatilsFragment();

		FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
		bundle.putString("winCode", winCode);

		switch (view.getId()) {
			case R.id.preliminary_est_doc_Download:
				if (preliminaryDeatilsEntity.getPreliminaryEstDetails().isIsPreliminaryEstimate()) {
					if (preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryDocument() != null) {/*
                       Utils.downloadFile(getActivity(), preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryDocument(),
                               String.valueOf(preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryDocument()));
                    */
						try {
							Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + preliminaryDeatilsEntity.getPreliminaryEstDetails().getPreliminaryDocument()));
							startActivity(browserIntent);
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION,e.toString());
						}

					} else {
						Toast.makeText(context, getString(R.string.no_document_found), Toast.LENGTH_SHORT).show();
					}
				}
				break;
			case R.id.preliminary_edit_btn:
				bundle.putBoolean("isPreliminaryEdit", true);
				fragment.setArguments(bundle);
				fragmentTransaction.replace(R.id.container, fragment);
				fragmentTransaction.addToBackStack(fragment.getClass().getName());
				fragmentTransaction.commit();

				break;
			case R.id.preface_edit_btn:
				bundle.putBoolean("isPreliminaryEdit", false);
				fragment.setArguments(bundle);
				fragmentTransaction.replace(R.id.container, fragment);
				fragmentTransaction.addToBackStack(fragment.getClass().getName());
				fragmentTransaction.commit();
				break;
		}

	}


}

