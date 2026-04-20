package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.SignatureActivity;
import com.leadwinner.gpms_upsida.adapters.DetailedEstimatesDetailedAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DEDetails;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationApprovalEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationProvisionsEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationsEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PaginationDetailedEstEntity;
import com.leadwinner.gpms_upsida.dao.entity.PrefaceDetails;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 9/22/2017.
 */
public class DetailEstimationViewForSanctionFragment extends Fragment
		implements AdapterView.OnItemSelectedListener,
		View.OnClickListener {

	int pageSize = 10;
	int offset = 1;
	private View divider_v;
	private ListView detailedEstimates_lv;
	private TextView noMsg_tv;
	private Button view_more_btn;
	private DetailedEstimationsEntity entity;
	private DetailedEstimationApprovalEntity detailedEstimationApprovalEntity;
	private HttpHelper netHelper;
	private Context context;
	private GetDetailedEstimateTask getDetailedEstimatesTask;
	private ProgressBar progressBar;
	private LayoutInflater inflater;
	private LinearLayout provision_view_ll;
	private String detailEstimateId;
	private PaginationDetailedEstEntity paginationDetailedEstEntity;
	private String winCode;
	private TextView preface_view_tv;
	private RelativeLayout layout_root;
	private RelativeLayout detailed_view_Rl;
	private static void setListViewHeightBasedOnChildren(ListView listView) {
		ListAdapter listAdapter = listView.getAdapter();
		if (listAdapter == null) {
			// pre-condition
			return;
		}

		int totalHeight = 0;
		int desiredWidth = View.MeasureSpec.makeMeasureSpec(listView.getWidth(), View.MeasureSpec.AT_MOST);
		for (int i = 0; i < listAdapter.getCount(); i++) {
			View listItem = listAdapter.getView(i, null, listView);
			listItem.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);
			totalHeight += listItem.getMeasuredHeight();
		}

		ViewGroup.LayoutParams params = listView.getLayoutParams();
		params.height = totalHeight + (listView.getDividerHeight() * (listAdapter.getCount() - 1));
		listView.setLayoutParams(params);
		listView.requestLayout();

	}

	@Nullable
	@Override
	public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container,
							 @Nullable Bundle savedInstanceState) {

		this.inflater = inflater;
		View rootView = inflater.inflate(R.layout.detail_estimation_for_asn, null);
		//rootView.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
		context = getActivity();
		netHelper = new HttpHelper(context);
		preface_view_tv = rootView.findViewById(R.id.preface_view_tv);
		preface_view_tv.setOnClickListener(this);
		TabLayout typeOfItems = rootView.findViewById(R.id.typeOfItems);
		typeOfItems.setVisibility(View.GONE);

		layout_root = rootView.findViewById(R.id.layout_root);
		detailed_view_Rl = rootView.findViewById(R.id.detailed_view_Rl);

		detailedEstimates_lv = rootView.findViewById(android.R.id.list);
		progressBar = rootView.findViewById(R.id.progress_bar);
		noMsg_tv = rootView.findViewById(R.id.msg_tv);
		view_more_btn = rootView.findViewById(R.id.detailed_estimation_view_btn);
		//view_more_btn.setText(MessageFormat.format("Click Here To View Full{0}", SPHelper.getSP(context, "detailedEstimateLabelName")));
      /*  Animation startAnimation = AnimationUtils.loadAnimation(context ,R.anim.blinking_animation);
        view_more_btn.startAnimation(startAnimation);*/
		view_more_btn.setOnClickListener(this);

		provision_view_ll = rootView.findViewById(R.id.provision_view_ll);
		divider_v = rootView.findViewById(R.id.divider_v);
		detailEstimateId = Objects.requireNonNull(getArguments()).getString("detailEstimatedId");
		winCode = getArguments().getString("winCode", null);


//        getDeatilEstimationsEntity();
		getUploadedDEDetails();

		return rootView;
	}

	private void getDeatilEstimationsEntity() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
			MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
			progressBar.setVisibility(View.VISIBLE);
			mobileRequestEntity.setPageSize(pageSize);
			mobileRequestEntity.setOffset(offset);
			mobileRequestEntity.setLastPage(false);
			mobileRequestEntity.setTypeOfItem(null);
			mobileRequestEntity.setType(5);
			APIService apiService = ApiUtils.getAPIService();
			apiService.getDetailEstDetailInAsn(mobileRequestEntity).enqueue(new Callback<PaginationDetailedEstEntity>() {
				@Override
				public void onResponse(Call<PaginationDetailedEstEntity> call, Response<PaginationDetailedEstEntity> response) {
					if (response.isSuccessful()) {
						paginationDetailedEstEntity = response.body();
						if (paginationDetailedEstEntity != null) {
//                verify_btn.setEnabled(true);
//                approve_btn.setEnabled(true);
							entity = new DetailedEstimationsEntity();
							entity = paginationDetailedEstEntity.getMapResults();
							detailedEstimationApprovalEntity = new DetailedEstimationApprovalEntity();
							populateData();
							getPrefaceDetails();

						} else {
							noMsg_tv.setVisibility(View.VISIBLE);
						}
					} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context, "" + msg);
					} else {
						Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
					}
					progressBar.setVisibility(View.GONE);
				}

				@Override
				public void onFailure(Call<PaginationDetailedEstEntity> call, Throwable t) {
					Toast.makeText(context,
							getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
							.show();
					Log.w("Http", "" + t.toString());
					progressBar.setVisibility(View.GONE);
				}
			});
		} else {
			Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
		}
	}

	private void getUploadedDEDetails() {
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
			MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
			mobileRequestEntity.setWinCode(winCode);
			progressBar.setVisibility(View.VISIBLE);
			APIService apiService = ApiUtils.getAPIService();
			apiService.getUploadedDEDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
				@Override
				public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
					if (response.isSuccessful()) {
						Log.w("Http", "" + response.body().toString());
						try {
							DEDetails deDetails = new Gson().fromJson(response.body().getAsJsonObject(), new TypeToken<DEDetails>() {}.getType());

							if (deDetails.isAreDEFileUpoladed()) {
								showUploadedDEView(deDetails);
							} else {
								getDeatilEstimationsEntity();
							}
						}catch (Exception e){
							Log.e(Utils.EXCEPTION, e.toString());
						}

					} else
					if (response.code() == Utils.UNAUTHORISED) {
						String msg = "Session expired";
						try {
							msg = response.errorBody().string();
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
						Utils.sessionExpired(context, "" + msg);
					} else {
						Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
					}
					progressBar.setVisibility(View.GONE);
				}

				@Override
				public void onFailure(Call<JsonElement> call, Throwable t) {
					Toast.makeText(context,
							getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
							.show();
					Log.w("Http", "" + t.toString());
					progressBar.setVisibility(View.GONE);
				}
			});
		} else {
			Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
		}
	}

	private void showUploadedDEView(DEDetails deDetails) {

		try {


			detailed_view_Rl.setVisibility(View.GONE);

			LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
			View uploadedDEView = inflater.inflate(R.layout.de_details_view, null);
			TextView nameTv = uploadedDEView.findViewById(R.id.name_tv);
			TextView winLabelTv = uploadedDEView.findViewById(R.id.win_lbl_tv);
			TextView winCodeTv = uploadedDEView.findViewById(R.id.wincode_tv);
			TextView estAmtTv = uploadedDEView.findViewById(R.id.preliminary_est_amt_tv);
			EditText estAmtEt = uploadedDEView.findViewById(R.id.preliminary_est_amt_et);
			TextView estDocTv = uploadedDEView.findViewById(R.id.preliminary_est_doc_tv);
			TextView preliminary_est_title_tv = uploadedDEView.findViewById(R.id.preliminary_est_title_tv);
			ImageView estDocDownload = uploadedDEView.findViewById(R.id.preliminary_est_doc_Download);
			preliminary_est_title_tv.setText("Upload DE "+SPHelper.getSP(context, "detailedEstimateLabelName")+" File View");

			winLabelTv.setText(SPHelper.getSP(context, "winCodeLabel"));
			nameTv.setText(deDetails.getWorkName());
			estAmtTv.setText(getString(R.string.estimate_amount));
			estDocTv.setText("Upload DE "+SPHelper.getSP(context, "detailedEstimateLabelName")+"File Document");
			winCodeTv.setText(deDetails.getWinCode());
			estAmtEt.setText(Utils.getAmount(deDetails.getEstimatedAmount()));
			estAmtEt.setEnabled(false);




			estDocDownload.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
					if (deDetails.getDetailedEstimateDocument() != null) {
						try {
							Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + deDetails.getDetailedEstimateDocument()));
							startActivity(browserIntent);
						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}

					} else {
						Toast.makeText(context, getString(R.string.no_document_found), Toast.LENGTH_SHORT).show();
					}
				}
			});

			layout_root.addView(uploadedDEView);
		}catch (Exception e){
			e.printStackTrace();
		}

	}

	@Override
	public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
	}

	@Override
	public void onNothingSelected(AdapterView<?> parent) {
	}

	private void populateData() {
		try {
			View headerView = inflater.inflate(R.layout.detailed_estimate_detail_view, null);
			//headerView.setBackgroundResource(R.color.transparent_black);
			TextView workName_tv = headerView.findViewById(R.id.work_name_tv);
			TextView estimate_tv = headerView.findViewById(R.id.estimate_tv);
			TableLayout asn_tsn_tl = headerView.findViewById(R.id.asn_tsn_tl);
			TextView deTitleTv = headerView.findViewById(R.id.deTitleTv);
			deTitleTv.setText(SPHelper.getSP(getContext(), "detailedEstimateLabelName")+" Info");	asn_tsn_tl.setVisibility(View.GONE);

			detailedEstimates_lv.addHeaderView(headerView);

			View footerView = inflater.inflate(R.layout.detailed_estimate_detailed_list_footer, null);
			// footerView.setBackgroundResource(R.color.transparent_black);
			TextView totalECVValue_tv = footerView.findViewById(R.id.total_ecv_tv);
			TextView modifiedBy_tv = footerView.findViewById(R.id.modified_by_tv);
			TextView modifiedAt_tv = footerView.findViewById(R.id.modified_at);


			//    TextView lumpSumValue_tv = (TextView) footerView.findViewById(R.id.lumpsum_tv);
			TextView additionalRate_tv = footerView.findViewById(R.id.additional_rate_tv);
			TextView tv_admin_sanc_detail_est = headerView.findViewById(R.id.tv_admin_sanc_detail_est);
			TextView tv_adminsanc_no = headerView.findViewById(R.id.tv_admin_sanc_number);
			TextView tv_admin_sanc_date = headerView.findViewById(R.id.tv_admin_sanc_date);
			TextView tv_admin_sanc_by = headerView.findViewById(R.id.tv_admin_sanc_by);

			TextView tsn_tv = headerView.findViewById(R.id.tsn_tv);
			TextView tsn_no_tv = headerView.findViewById(R.id.tsn_no_tv);
			TextView tsn_date_tv = headerView.findViewById(R.id.tsn_date_tv);
			TextView tsn_by_tv = headerView.findViewById(R.id.tsn_by_tv);

			if (entity.getNoteDescription() != null && !entity.getNoteDescription().isEmpty()) {
				additionalRate_tv.setText(entity.getNoteDescription());
				additionalRate_tv.setVisibility(View.VISIBLE);
			}

			modifiedBy_tv.setText(entity.getModifiedByDesignation() + " ( " + entity.getModifiedByEmployeeName() + " )");
			modifiedAt_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(entity.getModifiedAt())));
			//detailedEstimates_lv.addFooterView(footerView);
			provision_view_ll.addView(footerView);

			workName_tv.setText(entity.getWorkName());
			totalECVValue_tv.setText(Utils.getAmount(entity.getEstimatedContractValue()));

			tv_admin_sanc_detail_est.setText("" + SPHelper.getSP(context, "adminSanctionLabel"));
			tv_adminsanc_no.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Number ");
			tv_admin_sanc_date.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " Date ");
			tv_admin_sanc_by.setText("" + SPHelper.getSP(context, "adminSanctionLabel") + " By ");

			tsn_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel"));
			tsn_no_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Number");
			tsn_date_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + " Date");
			tsn_by_tv.setText("" + SPHelper.getSP(context, "technicalSanctionLabel") + "By");

			//Sending Value "1" as a status to know its passing from this fragment
			List<DetailedEstimationDetailsEntity> detailsList = new ArrayList<>();
			for (int i = 0; i < paginationDetailedEstEntity.getResults().size(); i++) {
				if (i > 1) {
					view_more_btn.setVisibility(View.VISIBLE);
					break;
				}
				detailsList.add(paginationDetailedEstEntity.getResults().get(i));

			}

			DetailedEstimatesDetailedAdapter adapter = new DetailedEstimatesDetailedAdapter(getActivity(), detailsList, 2, entity.isTechnicalSanctioned());
			detailedEstimates_lv.setAdapter(adapter);
			setListViewHeightBasedOnChildren(detailedEstimates_lv);

			divider_v.setVisibility(View.VISIBLE);

			LinearLayout provisional_ll = footerView.findViewById(R.id.provision_ll);
			List<DetailedEstimationProvisionsEntity> provisions = entity.getDetailedEstimateProvisionsEntities();

			for (int i = 0; i < provisions.size(); i++) {
				DetailedEstimationProvisionsEntity provisionsEntity = provisions.get(i);
				View provisionView = inflater.inflate(R.layout.provision_item, null);
				// provisionView.setBackgroundResource(R.color.transparent_black);
				provisional_ll.addView(provisionView);
				TextView name_tv = provisionView.findViewById(R.id.name_tv);
				TextView value_tv = provisionView.findViewById(R.id.value_tv);

				if (provisionsEntity.getPercentage() == 0) {
					name_tv.setText(provisionsEntity.getProvisionName());
				} else {
					name_tv.setText(provisionsEntity.getProvisionName() + " ( " + provisionsEntity.getPercentage() + "% )");
				}
				value_tv.setText(Utils.getAmount(provisionsEntity.getProvisionAmount()));
			}

			TextView total_tv = footerView.findViewById(R.id.total_tv);

			total_tv.setText(Utils.getAmount(entity.getEstimatedAmount()));
			estimate_tv.setVisibility(View.VISIBLE);
		} catch (Exception e) {
			e.printStackTrace();
			Log.e(Utils.EXCEPTION, e.toString());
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

						PrefaceDetails prefaceDetails = response.body();
						if (prefaceDetails.isPrefaceCompleted()) {
							preface_view_tv.setVisibility(View.VISIBLE);
						} else {
							preface_view_tv.setVisibility(View.GONE);
						}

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
	public void onClick(View v) {
		// Map to associate view IDs with their actions
		Map<Integer, Runnable> actionsMap = new HashMap<>();

		// Populate the map with actions
		actionsMap.put(R.id.engg_signature_iv, () ->
				startActivityForResult(new Intent(getActivity(), SignatureActivity.class), Utils.CAPTURE_ENGG_SIGNATURE)
		);

		actionsMap.put(R.id.preface_view_tv, this::showPrefaceDetails);

		actionsMap.put(R.id.detailed_estimation_view_btn, () -> {
			DetailEstimationFullViewForSanctionFragment fragment = new DetailEstimationFullViewForSanctionFragment();
			Bundle bundle = new Bundle();
			bundle.putString("winCode", winCode);
			bundle.putString("detailEstimatedId", detailEstimateId);
			FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
			fragment.setArguments(bundle);
			fragmentTransaction.replace(R.id.container, fragment);
			fragmentTransaction.addToBackStack(fragment.getClass().getName());
			fragmentTransaction.commit();
		});

		// Execute the action for the clicked view
		Runnable action = actionsMap.get(v.getId());
		if (action != null) {
			action.run();
		} else {
			// Optional: Handle unexpected view IDs
			Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
		}
	}


	@Override
	public void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
		if (requestCode == Utils.CAPTURE_ENGG_SIGNATURE && resultCode == Activity.RESULT_OK) {
			String enggPath = data.getStringExtra(Utils.KEY_BUNDLE_SIGNATURE_TYPE);
			String encodedImageSign = Utils.convertToBase64Sign(enggPath);
			detailedEstimationApprovalEntity.setSignature(encodedImageSign);
			//enggSignature_iv.setImageDrawable(enggSign);

		}
	}

	private void showPrefaceDetails() {

		PreliminaryEstimateViewFragment fragment = new PreliminaryEstimateViewFragment();

		Bundle bundle = new Bundle();
		bundle.putString("detailEstimatedId", "");
		bundle.putString("winCode", winCode);
		bundle.putString("workFlowType", "DETAILED_ESTIMATION");
		bundle.putString("currentStatus", getArguments().getString("currentStatus"));
		bundle.putBoolean("isFromDE", getArguments().containsKey("isFromDE"));
		fragment.setArguments(bundle);

		FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
		transaction.add(R.id.container, fragment);
		transaction.commit();
	}

	@Override
	public void onDestroy() {
		super.onDestroy();
		if (getDetailedEstimatesTask != null) {
			getDetailedEstimatesTask.cancel(true);
			getDetailedEstimatesTask = null;
		}
	}

	private class GetDetailedEstimateTask extends AsyncTask<Void, Void, Void> {

		@Override
		protected void onPreExecute() {
			super.onPreExecute();
			progressBar.setVisibility(View.VISIBLE);
		}

		@Override
		protected Void doInBackground(Void... params) {
			try {
				//     entity = netHelper.getDetailEstimationForASNDetails(detailEstimateId, 5);

				paginationDetailedEstEntity = netHelper.getDetailEstimationDetails(detailEstimateId, offset, pageSize, false);

				Log.w("dEntity", "e" + entity);

			} catch (Exception e) {
				Log.e(Utils.EXCEPTION, e.toString());
			}
			return null;
		}

		@Override
		protected void onPostExecute(Void aVoid) {
			super.onPostExecute(aVoid);
			progressBar.setVisibility(View.GONE);
			if (paginationDetailedEstEntity != null) {
//                verify_btn.setEnabled(true);
//                approve_btn.setEnabled(true);
				entity = new DetailedEstimationsEntity();
				entity = paginationDetailedEstEntity.getMapResults();
				detailedEstimationApprovalEntity = new DetailedEstimationApprovalEntity();
				populateData();
			} else {
				noMsg_tv.setVisibility(View.VISIBLE);
			}
		}
	}

}


