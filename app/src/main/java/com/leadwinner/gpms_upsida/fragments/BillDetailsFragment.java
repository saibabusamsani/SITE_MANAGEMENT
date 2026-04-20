package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.SchemesDAO;
import com.leadwinner.gpms_upsida.dao.entity.BillsDetailsResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.BillsEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WithHeldTaxEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkslipEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BillDetailsFragment extends Fragment implements View.OnClickListener {

	private TextView name_tv, ecv_tv, bill_date_tv,
			bill_type_tv, bill_no_tv, agreement_amount_tv, technical_sanction_Amt_tv, tv_winCode,
			technical_sanction_number_tv, admin_sanction_amt_tv, admin_sanction_number_tv, end_date_tv,
			start_date_tv, contractor_name_tv, budget_head_tv, estimated_amount_tv, gst_number_of_contractor_tv, gst_number_of_company_tv, agreement_no_tv, scheme_tv, work_order_no_tv, work_order_date_tv,
			previous_bill_amount_tv;
	private ProgressBar progressBar;
	private List<WithHeldTaxEntity> withHeldtaxesList;
	private BillsEntity billWorkEntity;
	private BillsEntity billEntity;
	private BillsDetailsResponseEntity billsDetailsResponseEntity;
	private String winCode;
	private String bill_num;
	private Context context;
	private LinearLayout ll_upload_thumb, ll_upload_contractor, ll_upload_royaltyCharges;
	private List<WorkslipEntity> workSlipList;
	private TextView actualWorkCompletionDate_tv;
	private TextView handingOverDate_tv;
	private TableRow actualWorkCompletionDate_tr;
	private TableRow handingOverDate_tr;
	private TableRow cfms_token_tr;
	private TextView cfms_token_tv;
	private TableRow cfms_date_tr;
	private TextView cfms_date_tv;
	private TextView agreement_amount_tvv;
	private TextView bill_adjAmount;
	private TextView periodOfMeasurement;
	private TextView physicalBillNumber;
	private TableRow bill_adjAmountTr;

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
		View rootView = inflater.inflate(R.layout.fragment_bill_details, container, false);
		context = getActivity();
		progressBar = rootView.findViewById(R.id.progress_bar);
		name_tv = rootView.findViewById(R.id.name_tv);
		ecv_tv = rootView.findViewById(R.id.ecv_tv);
		bill_date_tv = rootView.findViewById(R.id.bill_date_tv);
		bill_type_tv = rootView.findViewById(R.id.bill_type_tv);
		bill_no_tv = rootView.findViewById(R.id.bill_no_tv);
		agreement_amount_tv = rootView.findViewById(R.id.agreement_amount_tv);
		agreement_no_tv = rootView.findViewById(R.id.agreement_no_tv);
		scheme_tv = rootView.findViewById(R.id.scheme_tv);
		work_order_no_tv = rootView.findViewById(R.id.work_order_no_tv);
		work_order_date_tv = rootView.findViewById(R.id.work_order_date_tv);
		previous_bill_amount_tv = rootView.findViewById(R.id.previous_bill_amount_tv);
		agreement_amount_tvv = rootView.findViewById(R.id.agreement_amount_tvv);
		technical_sanction_Amt_tv = rootView.findViewById(R.id.technical_sanction_Amt_tv);
		tv_winCode = rootView.findViewById(R.id.tv_winCode);
		technical_sanction_number_tv = rootView.findViewById(R.id.technical_sanction_number_tv);
		admin_sanction_amt_tv = rootView.findViewById(R.id.admin_sanction_amt_tv);
		admin_sanction_number_tv = rootView.findViewById(R.id.admin_sanction_number_tv);
		end_date_tv = rootView.findViewById(R.id.end_date_tv);
		start_date_tv = rootView.findViewById(R.id.start_date_tv);
		contractor_name_tv = rootView.findViewById(R.id.contractor_name_tv);
		budget_head_tv = rootView.findViewById(R.id.budget_head_tv);
		estimated_amount_tv = rootView.findViewById(R.id.estimated_amount_tv);
		gst_number_of_contractor_tv = rootView.findViewById(R.id.gst_number_of_contractor_tv);
		gst_number_of_company_tv = rootView.findViewById(R.id.gst_number_of_company_tv);
		Button detailed_view_btn = rootView.findViewById(R.id.detailed_view_btn);
		ll_upload_thumb = rootView.findViewById(R.id.ll_upload_thumb);
		ll_upload_royaltyCharges = rootView.findViewById(R.id.ll_upload_royaltyCharges);
		ll_upload_contractor = rootView.findViewById(R.id.ll_upload_contractor);
		Button qc_view_btn = rootView.findViewById(R.id.qc_view_btn);
		actualWorkCompletionDate_tv = rootView.findViewById(R.id.actualWorkCompletionDate_tv);
		handingOverDate_tv = rootView.findViewById(R.id.handingOverDate_tv);
		actualWorkCompletionDate_tr = rootView.findViewById(R.id.actualWorkCompletionDate_tr);
		handingOverDate_tr = rootView.findViewById(R.id.handingOverDate_tr);
		cfms_token_tr = rootView.findViewById(R.id.cfms_token_tr);
		cfms_token_tv = rootView.findViewById(R.id.cfms_token_tv);
		cfms_date_tr = rootView.findViewById(R.id.cfms_date_tr);
		cfms_date_tv = rootView.findViewById(R.id.cfms_date_tv);
		bill_adjAmount = rootView.findViewById(R.id.bill_adjAmount);
		bill_adjAmountTr = rootView.findViewById(R.id.bill_adjAmountTr);
		periodOfMeasurement = rootView.findViewById(R.id.periodOfMeasurement);
		physicalBillNumber = rootView.findViewById(R.id.physicalBillNumber);
//		if (Utils.isEnabled(context, Utils.MODULES.PRICE_ADJ)){
//			bill_adjAmountTr.setVisibility(View.VISIBLE);
//		}else bill_adjAmountTr.setVisibility(View.GONE);

		winCode = getArguments().getString("win_code", null);
		bill_num = getArguments().getString("bill_num", null);
		withHeldtaxesList=new ArrayList<>();
		billWorkEntity = new BillsEntity();
		billEntity = new BillsEntity();
		workSlipList = new ArrayList<>();
		if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
			getWorksInfo();
		} else {
			Toast.makeText(getActivity(),
					getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
					.show();
		}

		detailed_view_btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				Fragment fragment = new BillDetailsBOQViewFragment();

				Bundle bundle = new Bundle();
				bundle.putString("winCode", winCode);
				bundle.putString("bill_num", bill_num);
				bundle.putInt("typeOfQuotation", billWorkEntity.getTypeOfQuotation());
				bundle.putFloat("tenderPercentage", billWorkEntity.getTenderPercentage());
				bundle.putSerializable("billView", billsDetailsResponseEntity);
				bundle.putSerializable("workSlipList", (Serializable) workSlipList);
				fragment.setArguments(bundle);
				FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
				fragmentTransaction.replace(R.id.container, fragment);
				fragmentTransaction.addToBackStack(fragment.getClass().getName());
				fragmentTransaction.commit();
			}
		});
		qc_view_btn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				Fragment fragment = new BillDetailsQCFragment();

				Bundle bundle = new Bundle();
				bundle.putString("winCode", winCode);
				bundle.putString("bill_num", bill_num);

				fragment.setArguments(bundle);
				FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
				fragmentTransaction.replace(R.id.container, fragment);
				fragmentTransaction.addToBackStack(fragment.getClass().getName());
				fragmentTransaction.commit();
			}
		});
		Utils.checkModuleVisibility(context, (ViewGroup) rootView);

		return rootView;
	}


	private void getWorksInfo() {
		MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), bill_num);
		APIService apiService = ApiUtils.getAPIService();
		progressBar.setVisibility(View.VISIBLE);
		apiService.getBillsDetails(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
			@Override
			public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
				Log.w("Http", "" + response.toString());
				progressBar.setVisibility(View.GONE);
				if (response.code() == Utils.OK) {
					JsonObject object = response.body().getAsJsonObject();
					JsonElement workDetails = object.get("workDetails");
					JsonElement billDetails = object.get("billView");
					JsonElement workSlip = object.get("previousWorkSlips");

					Type listType1 = new TypeToken<BillsEntity>() {
					}.getType();
					Type Type2 = new TypeToken<BillsDetailsResponseEntity>() {
					}.getType();
					Type workSlipType = new TypeToken<List<WorkslipEntity>>() {
					}.getType();

					billWorkEntity = new Gson().fromJson(workDetails, listType1);
					billEntity = new Gson().fromJson(billDetails, listType1);
					billsDetailsResponseEntity = new Gson().fromJson(billDetails, Type2);
					workSlipList = new Gson().fromJson(workSlip, workSlipType);
					withHeldtaxesList.addAll(billWorkEntity.getWithHeldtaxesList());
					billsDetailsResponseEntity.setWithHeldTaxes(withHeldtaxesList);
					populateData();

				} else
					if (response.code() == Utils.UNAUTHORISED) {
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
			public void onFailure(Call<JsonElement> call, Throwable t) {
				Utils.failureCase(context, progressBar, t.toString());
			}
		});

	}

	private void populateData() {
		progressBar.setVisibility(View.GONE);
		((MainActivity) context).setToolbarTitle("" + billWorkEntity.getWorkName());
		name_tv.setText(billWorkEntity.getWorkName());
		tv_winCode.setText("" + winCode);


		ecv_tv.setText(Utils.getAmount(billWorkEntity.getEstimatedContractValue()));
		agreement_amount_tv.setText("" + Utils.getAmount(billWorkEntity.getAgreementAmount()));
		agreement_no_tv.setText(billWorkEntity.getAgreementNumber());
		try {
			scheme_tv.setText(billWorkEntity.getSchemeCode() + " - " + SchemesDAO.getSchemeName(context, billWorkEntity.getSchemeCode()));
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION,e.toString());
		}
		work_order_no_tv.setText(billWorkEntity.getWorkOrderNumber());
		work_order_date_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(billWorkEntity.getWorkOrderDate())));
		agreement_amount_tvv.setText("" + Utils.getAmount(billWorkEntity.getAgreementAmount()));
		previous_bill_amount_tv.setText("" + Utils.getAmount(billWorkEntity.getFinalAmount()));
		technical_sanction_Amt_tv.setText("" + Utils.getAmount(billWorkEntity.getTechnicalSanctionAmount()));
		technical_sanction_number_tv.setText("" + billWorkEntity.getTechnicalSanctionNumber());
		admin_sanction_amt_tv.setText("" + Utils.getAmount(billWorkEntity.getAdminSanctionAmount()));
		if (billWorkEntity.getAdminSanctionNumber() != null) {
			admin_sanction_number_tv.setText("" + billWorkEntity.getAdminSanctionNumber());

		} else {
			admin_sanction_number_tv.setText(" - ");

		}
		end_date_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(billWorkEntity.getEndDate())));
		start_date_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(billWorkEntity.getStartDate())));
		contractor_name_tv.setText("" + billWorkEntity.getContractorName());
		if (billWorkEntity.getBudget() != null) {
			budget_head_tv.setText("" + billWorkEntity.getBudget());
		} else {
			budget_head_tv.setText(" - ");
		}
		estimated_amount_tv.setText("" + Utils.getAmount(billWorkEntity.getEstimatedAmount()));
		if (billWorkEntity.getContractorGstNumber() != null) {
			gst_number_of_contractor_tv.setText(billWorkEntity.getContractorGstNumber());
		} else {
			gst_number_of_contractor_tv.setText(" - ");
		}
		if (billWorkEntity.getDepartmentGSTNumber() != null) {
			gst_number_of_company_tv.setText(billWorkEntity.getDepartmentGSTNumber());
		} else {
			gst_number_of_company_tv.setText(" - ");
		}


		if (billEntity.getBillDate() != 0) {
			bill_date_tv.setText("" + DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(billEntity.getBillDate())));
		}
		if (billEntity.getBillType() == 1) {
			bill_type_tv.setText("" + SPHelper.getSP(context, "partBillLabel"));
		} else
			if (billEntity.getBillType() == 2) {
				bill_type_tv.setText("Final Bill");

			}

//			if (billEntity.getPriceAdjAmnt() != 0) {
//			bill_adjAmount.setText(Utils.getAmount(billWorkEntity.getPriceAdjAmnt()));
//		} else bill_adjAmount.setText("-");

		bill_no_tv.setText("" + billEntity.getBillNumber());




		if (Utils.isEnabled(context, Utils.MODULES.CFMS)){
			cfms_token_tr.setVisibility(View.VISIBLE);
			cfms_date_tr.setVisibility(View.VISIBLE);
			cfms_token_tv.setText(billEntity.getCfmsToken());
			cfms_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(billEntity.getCfmsDate()));
		}else {
			cfms_token_tr.setVisibility(View.GONE);
			cfms_date_tr.setVisibility(View.GONE);

		}
		if (billEntity.getBillType() == 2) {
			if (billEntity.getActualWorkCompletionDate() != 0) {
				actualWorkCompletionDate_tv.setText(DateAndTimeUtils.getTotalDateFormatted(billEntity.getActualWorkCompletionDate()));
			} else {
				actualWorkCompletionDate_tv.setText("-");
			}
			if (billEntity.getHandingOverDate() != 0) {
				handingOverDate_tv.setText(DateAndTimeUtils.getTotalDateFormatted(billEntity.getHandingOverDate()));
			} else {
				handingOverDate_tv.setText("-");
			}
		} else {
			actualWorkCompletionDate_tr.setVisibility(View.GONE);
			handingOverDate_tr.setVisibility(View.GONE);
		}

		if (billEntity.getPeriodOfMeasurement() != null) {
			periodOfMeasurement.setText(billWorkEntity.getPeriodOfMeasurement());
		} else {
			periodOfMeasurement.setText(" - ");
		}

		if (billEntity.getPhysicalBillNumber() != null) {
			physicalBillNumber.setText(billWorkEntity.getPhysicalBillNumber());
		} else {
			physicalBillNumber.setText(" - ");
		}


		showQcFiles();
		showContractorFiles();
		showRoyaltyChargesFiles();
	}

	private void showQcFiles() {
		if (billEntity.getQcInspectionUploadedFiles() != null && !billEntity.getQcInspectionUploadedFiles().isEmpty()) {

			//  ll_upload_thumb.setVisibility(View.VISIBLE);
			try {
				for (int i = 0; i < billEntity.getQcInspectionUploadedFiles().size(); i++) {
					LinearLayout uploadLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.upload_images, null);
					LinearLayout upload_thumb_ll = (LinearLayout) uploadLayout.findViewById(R.id.upload_thumb_ll);
					ImageView img_thumb = (ImageView) uploadLayout.findViewById(R.id.img_thumb);
					TextView tv_thumb = (TextView) uploadLayout.findViewById(R.id.tv_thumb);
					final String path = URLEncoder.encode(billEntity.getQcInspectionUploadedFiles().get(i), "UTF-8").replace("+", "%20");
					final String fileName = path.substring(path.lastIndexOf("/") + 1);
					final int THUMBSIZE = 90;

					if (path.contains(".pdf")) {
						img_thumb.setImageResource(R.drawable.pdf);
					} else
						if (path.contains(".doc") || path.contains(".docx")) {
							img_thumb.setImageResource(R.drawable.doc);
						} else
							if (path.contains(".xls") || path.contains(".xlsx")) {
								img_thumb.setImageResource(R.drawable.xls);
							} else
								if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")
										|| path.contains(".PNG")) {
									// img_thumb.setImageBitmap(ThumbImage);
									String encodedURL = URLEncoder.encode(billEntity.getQcInspectionUploadedFiles().get(i), "UTF-8").replace("+", "%20");
									Log.e("ContractorFiles2", HttpHelper.IMAGE_URL + encodedURL);
									Picasso.get().load(HttpHelper.IMAGE_URL + encodedURL)
											.placeholder(R.drawable.ic_loading)
											.into(img_thumb);
								}

					tv_thumb.setText(fileName);
					ll_upload_thumb.addView(upload_thumb_ll);
					final List<String> progressImageList = new ArrayList<>();
					progressImageList.add(path);
					int position = ll_upload_thumb.indexOfChild(upload_thumb_ll);
					upload_thumb_ll.setTag(position);
					upload_thumb_ll.setOnClickListener(new View.OnClickListener() {
						@Override
						public void onClick(View v) {

							if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
								showFullImage((Integer) v.getTag(), progressImageList);

							} else {
								Utils.downloadFiles(getActivity(), path, path);

							}
						}
					});
				}
			} catch (Exception e) {
				Log.e(Utils.EXCEPTION,e.toString());
			}
		} else {
			//   ll_upload_thumb.setVisibility(View.GONE);


			hidelayout(ll_upload_thumb);

		}
	}

	private void showContractorFiles() {
		if (billEntity.getContractorApplicationForm() != null) {
			Log.e("ContractorFiles", billEntity.getContractorApplicationForm());

			ll_upload_contractor.setVisibility(View.VISIBLE);
			try {
				LinearLayout uploadLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.upload_images, null);
				LinearLayout upload_thumb_ll = (LinearLayout) uploadLayout.findViewById(R.id.upload_thumb_ll);
				ImageView img_thumb = (ImageView) uploadLayout.findViewById(R.id.img_thumb);
				TextView tv_thumb = (TextView) uploadLayout.findViewById(R.id.tv_thumb);
				final String path = URLEncoder.encode(billEntity.getContractorApplicationForm(), "UTF-8").replace("+", "%20");
				final String fileName = path.substring(path.lastIndexOf("/") + 1);
				final int THUMBSIZE = 90;
				if (path.contains(".pdf")) {
					img_thumb.setImageResource(R.drawable.pdf);
				} else
					if (path.contains(".doc") || path.contains(".docx")) {
						img_thumb.setImageResource(R.drawable.doc);
					} else
						if (path.contains(".xls") || path.contains(".xlsx")) {
							img_thumb.setImageResource(R.drawable.xls);
						} else
							if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")
									|| path.contains(".PNG")) {
								// img_thumb.setImageBitmap(ThumbImage);


								String encodedURL = URLEncoder.encode(billEntity.getContractorApplicationForm(), "UTF-8").replace("+", "%20");
								Picasso.get().load(HttpHelper.IMAGE_URL + encodedURL)
										.placeholder(R.drawable.ic_loading)
										.into(img_thumb);


							}
				tv_thumb.setText(fileName);
				ll_upload_contractor.addView(upload_thumb_ll);
				final List<String> progressImageList = new ArrayList<>();
				progressImageList.add(path);
				int position = ll_upload_contractor.indexOfChild(upload_thumb_ll);
				upload_thumb_ll.setTag(position);
				upload_thumb_ll.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {

						if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")
								|| path.contains(".PNG")) {
							showFullImage((Integer) v.getTag(), progressImageList);

						} else {
							Utils.downloadFiles(getActivity(), path, path);

						}
					}
				});
			} catch (Exception e) {
				Log.e(Utils.EXCEPTION,e.toString());
			}

		} else {
			hidelayout(ll_upload_contractor);
		}
	}

	private void showRoyaltyChargesFiles() {
		if (billEntity.getRoyaltyFile() != null) {

			ll_upload_royaltyCharges.setVisibility(View.VISIBLE);
			try {
				LinearLayout uploadLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.upload_images, null);
				LinearLayout upload_thumb_ll = (LinearLayout) uploadLayout.findViewById(R.id.upload_thumb_ll);
				ImageView img_thumb = (ImageView) uploadLayout.findViewById(R.id.img_thumb);
				TextView tv_thumb = (TextView) uploadLayout.findViewById(R.id.tv_thumb);
				final String path = URLEncoder.encode(billEntity.getRoyaltyFile(), "UTF-8").replace("+", "%20");
				final String fileName = path.substring(path.lastIndexOf("/") + 1);


				final int THUMBSIZE = 90;
				if (path.contains(".pdf")) {
					img_thumb.setImageResource(R.drawable.pdf);
				} else
					if (path.contains(".doc") || path.contains(".docx")) {
						img_thumb.setImageResource(R.drawable.doc);
					} else
						if (path.contains(".xls") || path.contains(".xlsx")) {
							img_thumb.setImageResource(R.drawable.xls);
						} else
							if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")
									|| path.contains(".PNG")) {
								// img_thumb.setImageBitmap(ThumbImage);


								String encodedURL = URLEncoder.encode(billEntity.getRoyaltyFile(), "UTF-8").replace("+", "%20");

								Picasso.get().load(HttpHelper.IMAGE_URL + encodedURL)
										.placeholder(R.drawable.ic_loading)
										.into(img_thumb);


							}
				tv_thumb.setText(fileName);
				ll_upload_royaltyCharges.addView(upload_thumb_ll);
				final List<String> progressImageList = new ArrayList<>();
				progressImageList.add(path);
				int position = ll_upload_contractor.indexOfChild(upload_thumb_ll);
				upload_thumb_ll.setTag(position);
				Log.e("ContractorFiles", HttpHelper.IMAGE_URL + path);

				upload_thumb_ll.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {

						if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")
								|| path.contains(".PNG")) {
							showFullImage((Integer) v.getTag(), progressImageList);

						} else {
//

							Utils.downloadFiles(getActivity(), path, path);

						}
					}
				});
			} catch (Exception e) {
				Log.e(Utils.EXCEPTION,e.toString());
			}

		} else {
			hidelayout(ll_upload_royaltyCharges);
		}
	}


	private void showFullImage(int position, List<String> imageNamesList) {
		Bundle bundle = new Bundle();
		bundle.putStringArrayList("image_list", (ArrayList<String>) imageNamesList);
		// Fragment fragment = new FullViewFragment();
		DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
		bundle.putInt("position", position);
		bundle.putBoolean("is_local_image", false);
		fragment.setArguments(bundle);
		FragmentManager manager = getActivity().getSupportFragmentManager();
		FragmentTransaction fragmentTransaction = manager.beginTransaction();
		fragment.show(fragmentTransaction, "Dialog");
	}

	public void hidelayout(LinearLayout linearLayout) {
		LinearLayout uploadLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.upload_images, null);
		LinearLayout upload_thumb_ll = (LinearLayout) uploadLayout.findViewById(R.id.upload_thumb_ll);
		ImageView img_thumb = (ImageView) uploadLayout.findViewById(R.id.img_thumb);
		TextView tv_thumb = (TextView) uploadLayout.findViewById(R.id.tv_thumb);
		img_thumb.setVisibility(View.GONE);
		tv_thumb.setText("No Files");
		tv_thumb.setTextColor(Color.WHITE);
		linearLayout.addView(upload_thumb_ll);

	}

	@Override
	public void onClick(View view) {
		switch (view.getId()) {

		}

	}
}
