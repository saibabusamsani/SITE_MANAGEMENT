package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.Toolbar;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.MilestoneBOQDAO;
import com.leadwinner.gpms_upsida.dao.PartialBOQMeasurementDAONew;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.entity.BOQEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.InputFieldsEnableStatusEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MilestoneEntity;
import com.leadwinner.gpms_upsida.models.AlertFilterDailogUtils;
import com.leadwinner.gpms_upsida.models.GCMPreferencesUtils;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.models.LocationAlertUtils;
import com.leadwinner.gpms_upsida.models.MeasurmentUtils;
import com.leadwinner.gpms_upsida.utils.MBookUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.utils.Validation;
import com.leadwinner.gpms_upsida.utils.calculatorinputview.activities.ScientificCalNew;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;


public class MBookFormFragmentKGNew extends Fragment implements View.OnClickListener,
		Toolbar.OnMenuItemClickListener,
		View.OnLongClickListener,
		AlertDailogForDraftMBookFragment.DraftConfirmSubmissionListener {

	public TextView previous_tv;
	Timer timer;
	private View rootView;
	private TableLayout measurement_tl;
	private TextView boq_tv;
	private TextView boqDescription_tv;
	private TextView uom_tv;
	private TextView descriptionHeaderTv;
	private TextView coefficient_header_tv;
	private TextView diameter_header_tv;
	private TextView count_header_tv;
	private TextView number_header_tv;
	private TextView length_header_tv;
	private TextView breadth_header_tv;
	private TextView height_header_tv;
	private TextView quantity_header_tv;
	private TextView boqNumber_tv;
	private TextView approved_quantity_tv;
	private TextView confirm_tv;
	private TextView measuredQuantity_tv;
	private TextView deviationsDeduction_tv;
	private TextView executed_quantity_tv;
	private TextView finalQuantity_tv;
	private ImageView newBOQ_iv;
	private List<String> boqList, aliasNamesOfBOQ, boqItemDescriptions, uoms, boqItemsIds;
	private int index;
	private BOQMeasurementEntity boqMeasurementEntity;
	private Context context;
	private EditText activeEdittext;
	private AlertDialog activeDialog;
	private boolean isFromCalc, isFromDrafts, isActiveWork;
	private String winCode, workName;
	private AlertDialog dialog = null;
	private String mileStoneNumber;
	private int flagFromWhichFragment;
	private LinearLayout milestone_ll, milestone_checked_ll;
	private boolean isMeasurementRowCopied = false;
	private boolean isHeightEtEnabled = false;
	private boolean isLengthEtEnabled = false;
	private boolean isBreadthEtEnabled = false;
	private boolean hasDiameter = false;
	private String mbRefNumber = "";

	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
		if (rootView == null) {
			rootView = inflater.inflate(R.layout.fragment_boq_measurements_new, container, false);
			context = getActivity();
			init();
			getDataFromArguments();
			setDataToEntity();
			populateData();
		}
		return rootView;
	}

	public void getHeaderCount(Context context, String UOM) {
		InputFieldsEnableStatusEntity inputFieldsEnableStatusEntity = HideDataUtils.getHeaderCount(context, UOM);
		isLengthEtEnabled = inputFieldsEnableStatusEntity.isLengthEtEnabled();
		isBreadthEtEnabled = inputFieldsEnableStatusEntity.isBreadthEtEnabled();
		isHeightEtEnabled = inputFieldsEnableStatusEntity.isHeightEtEnabled();
		hasDiameter = inputFieldsEnableStatusEntity.isHasDiameter();
	}

	public void init() {
		measurement_tl = rootView.findViewById(R.id.measurement_tl);
		boq_tv = rootView.findViewById(R.id.boq_tv);
		newBOQ_iv = rootView.findViewById(R.id.new_boq_iv);
		boqDescription_tv = rootView.findViewById(R.id.boq_description_tv);
		uom_tv = rootView.findViewById(R.id.uom_tv);
		descriptionHeaderTv = rootView.findViewById(R.id.descriptionHeaderTv);
		coefficient_header_tv = rootView.findViewById(R.id.coefficient_header_tv);
		diameter_header_tv = rootView.findViewById(R.id.diameter_header_tv);
		count_header_tv = rootView.findViewById(R.id.count_header_tv);
		number_header_tv = rootView.findViewById(R.id.number_header_tv);
		length_header_tv = rootView.findViewById(R.id.length_header_tv);
		breadth_header_tv = rootView.findViewById(R.id.breadth_header_tv);
		height_header_tv = rootView.findViewById(R.id.height_header_tv);
		quantity_header_tv = rootView.findViewById(R.id.quantity_header_tv);
		boqNumber_tv = rootView.findViewById(R.id.boqNumber_tv);
		approved_quantity_tv = rootView.findViewById(R.id.approved_quantity_tv);
		measuredQuantity_tv = rootView.findViewById(R.id.measured_quantity_tv);
		deviationsDeduction_tv = rootView.findViewById(R.id.deviations_deduction_tv);
		executed_quantity_tv = rootView.findViewById(R.id.executed_quantity_tv);
		finalQuantity_tv = rootView.findViewById(R.id.final_quantity_tv);
		confirm_tv = rootView.findViewById(R.id.confirm_tv);
		previous_tv = rootView.findViewById(R.id.previous_tv);
		TextView next_tv = rootView.findViewById(R.id.next_tv);
		ImageView addMeasurement_iv = rootView.findViewById(R.id.add_measurement_bottom_iv);
		milestone_ll = rootView.findViewById(R.id.milestone_ll);
		milestone_checked_ll = rootView.findViewById(R.id.milestone_checked_ll);
		addMeasurement_iv.setOnClickListener(this);
		confirm_tv.setOnClickListener(this);
		previous_tv.setOnClickListener(this);
		next_tv.setOnClickListener(this);

		if (index == 0) {
			previous_tv.setVisibility(View.INVISIBLE);
		} else {
			previous_tv.setVisibility(View.VISIBLE);
		}
	}

	public void getDataFromArguments() {
		boqList = requireArguments().getStringArrayList("boq_list");
		aliasNamesOfBOQ = requireArguments().getStringArrayList("alias_names_of_boq");
		boqItemDescriptions = requireArguments().getStringArrayList("boq_item_descriptions");
		uoms = requireArguments().getStringArrayList("uoms");

		boqItemsIds = requireArguments().getStringArrayList("boq_item_ids");
		index = requireArguments().getInt("index", 0);
		winCode = requireArguments().getString("win_code", null);
		workName = requireArguments().getString("work_name", null);
		isFromDrafts = requireArguments().getBoolean("is_drafts");
		isActiveWork = requireArguments().getBoolean("is_active_work");
		flagFromWhichFragment = requireArguments().getInt("flag_for_fragment", 0);
		if (flagFromWhichFragment == 2) {
			mileStoneNumber = requireArguments().getString("milestoneNumber", "");
		}
		if (requireArguments().containsKey(getString(R.string.mbRefNumber))) {
			mbRefNumber = requireArguments().getString(getString(R.string.mbRefNumber));
		}
	}

	public void setDataToEntity() {
		boqMeasurementEntity = ((MainActivity) requireActivity()).getBOQMeasurementAtIndex(index);
		if (boqMeasurementEntity == null) {
			boqMeasurementEntity = new BOQMeasurementEntity();
			boqMeasurementEntity.setBoqMeasurementId(UUID.randomUUID().toString());
			((MainActivity) requireActivity()).setAllMeasurement(boqMeasurementEntity, index);
			BOQEntity boqEntity = BOQDAO.loadBOQ(boqList.get(index), context);
			boqMeasurementEntity.setBoqId(boqEntity.getId());
			boqMeasurementEntity.setExecutedQuantity(boqEntity.getExecutedQuantity());
			boqMeasurementEntity.setAliasName(boqEntity.getAliasName());
			boqMeasurementEntity.setBoqItemNumber(boqEntity.getBoqItemNumber());
			boqMeasurementEntity.setBoqItemDescription(boqEntity.getItemDescription());
			boqMeasurementEntity.setUomName(boqEntity.getUomName());
			boqMeasurementEntity.setApprovedQuantity(boqEntity.getApprovedQuantity());
			boqMeasurementEntity.setUnits(boqEntity.getUnits());
			if (flagFromWhichFragment == 2) {
				boqMeasurementEntity.setMilestoneNumber(mileStoneNumber);
			}
			getHeaderCount(context, boqMeasurementEntity.getUomName());
			addMeasurementRow(measurement_tl.getChildCount());
		} else {
			getHeaderCount(context, boqMeasurementEntity.getUomName());
			setAllMeasurements();
			BOQEntity boqEntity = BOQDAO.loadBOQ(boqList.get(index), context);
			if (boqEntity != null)
				boqMeasurementEntity.setApprovedQuantity(boqEntity.getApprovedQuantity());
			assert boqEntity != null;
			boqMeasurementEntity.setUnits(boqEntity.getUnits());
			boqMeasurementEntity.setExecutedQuantity(boqEntity.getExecutedQuantity());
			List<MeasurementEntity> measurementsList = boqMeasurementEntity.getMeasurementsList();
			if (measurementsList != null && !measurementsList.isEmpty()) {
				confirm_tv.performClick();
			}
		}
		getMileStoneListCheckBox();
		//To show "better experience message" in alert dialog
		SharedPreferences preferences = GCMPreferencesUtils.getGCMPreferences(context);
		boolean status = preferences.getBoolean("dont_show_checkbox_status", false);
		if (!status) {
			Utils.getPopUpForLandScape(context);
		}

	}
	@SuppressLint("InflateParams")
	private void getMileStoneListCheckBox() {
		List<MilestoneEntity> milestonesList;
		milestonesList = MilestoneBOQDAO.loadMilestoneListUsingBoqID(context, boqMeasurementEntity.getBoqItemNumber());
		if (milestonesList.size() == 0) {
			milestone_ll.setVisibility(View.GONE);
			return;
		}
		final List<String> mileStoneNameAndNumberList = new ArrayList<>();
		final List<String> milestoneNumberList = new ArrayList<>();
		for (MilestoneEntity entity : milestonesList) {
			mileStoneNameAndNumberList.add(entity.getMilestoneName() + "\n ( " + entity.getMilestoneNumber() + " )");
			milestoneNumberList.add(entity.getMilestoneNumber());
		}
		for (int i = 0; i < milestonesList.size(); i++) {
			LayoutInflater inflater = LayoutInflater.from(context);
			View convertView = inflater.inflate(R.layout.milestone_checked_list_item, null);
			final AppCompatCheckBox mileStone_rb = (AppCompatCheckBox) convertView.findViewById(R.id.milestone_rb);
			mileStone_rb.setChecked(false);
			ImageView milestoneInfo_iv = (ImageView) convertView.findViewById(R.id.milestone_info_iv);
			mileStone_rb.setText(MessageFormat.format("  {0}", mileStoneNameAndNumberList.get(i)));

			if (boqMeasurementEntity.getMilestoneNumber() != null && !boqMeasurementEntity.getMilestoneNumber().isEmpty()) {
				if (milestoneNumberList.get(i).equals(boqMeasurementEntity.getMilestoneNumber())) {
					mileStone_rb.setChecked(true);
					mileStone_rb.setButtonDrawable(R.drawable.ic_checkbox_check);

				}

			}
			milestone_checked_ll.addView(convertView);
			milestone_checked_ll.requestFocus();
			mileStone_rb.setTag(milestoneNumberList.get(i));

			final int finalI1 = i;
			final List<MilestoneEntity> finalMilestonesList = milestonesList;
			milestoneInfo_iv.setOnClickListener(v -> {
				FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
				Bundle bundle = new Bundle();
				bundle.putString("milestone_number", milestoneNumberList.get(finalI1));
				bundle.putString("milestone_name", finalMilestonesList.get(finalI1).getMilestoneName());
				DialogFragment historyListFragment = MilestoneViewPopup.newInstance();
				historyListFragment.setArguments(bundle);
				FragmentTransaction fragmentTransaction1 = manager.beginTransaction();
				historyListFragment.setCancelable(true);
				historyListFragment.show(fragmentTransaction1, "Dialog");
			});

			final int finalI = i;
			mileStone_rb.setOnClickListener(v -> {
				if (mileStone_rb.isChecked()) {
					for (int i1 = 0; i1 < milestone_checked_ll.getChildCount(); i1++) {
						View view = milestone_checked_ll.getChildAt(i1);
						if (view != null) {
							AppCompatCheckBox radioButton = (AppCompatCheckBox) view.findViewById(R.id.milestone_rb);
							radioButton.setChecked(false);
							radioButton.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
						}
					}
					mileStone_rb.setChecked(true);
					mileStone_rb.setButtonDrawable(R.drawable.ic_checkbox_check);
					mileStoneNumber = milestoneNumberList.get(finalI);
					boqMeasurementEntity.setMilestoneNumber(mileStoneNumber);

					//  milestone_rb.setChecked(false);
				} else {
					AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
					alertDialog.setTitle("Confirmation..");
					alertDialog.setMessage("Are sure you want to Uncheck this Milestone ?");
					alertDialog.setPositiveButton(context.getString(R.string.yes), (dialog, which) -> {
						for (int i1 = 0; i1 < milestone_checked_ll.getChildCount(); i1++) {
							View view = milestone_checked_ll.getChildAt(i1);
							if (view != null) {
								AppCompatCheckBox radioButton = (AppCompatCheckBox) view.findViewById(R.id.milestone_rb);
								radioButton.setChecked(false);
								radioButton.setButtonDrawable(R.drawable.ic_checkbox_uncheck);
							}
						}
						mileStoneNumber = "";
						boqMeasurementEntity.setMilestoneNumber("");
					});
					alertDialog.setNegativeButton(context.getString(R.string.no), (dialog, which) -> dialog.cancel());
					alertDialog.show();
				}
			});
			if (boqMeasurementEntity.getMilestoneNumber() != null &&boqMeasurementEntity.getMilestoneNumber().isEmpty()&&i == 0) {
				mileStone_rb.setChecked(true);
				mileStone_rb.setButtonDrawable(R.drawable.ic_checkbox_check);
				boqMeasurementEntity.setMilestoneNumber(mileStoneNumber);

			}
		}
	}
	@SuppressLint("UseCompatLoadingForDrawables")
	private void setAllMeasurements() {
		if (flagFromWhichFragment == 2) {
			boqMeasurementEntity.setMilestoneNumber(mileStoneNumber);
			milestone_ll.setVisibility(View.GONE);
		}
		List<MeasurementEntity> measurementsList = boqMeasurementEntity.getMeasurementsList();
		if (measurementsList != null && !measurementsList.isEmpty()) {
			int noOfMeasurements = measurementsList.size();

			for (int i = 1; i <= noOfMeasurements; i++) {
				addMeasurementRow(measurement_tl.getChildCount());
				View view = measurement_tl.getChildAt(i);
				MeasurementEntity measurementEntity = measurementsList.get(i - 1);
				if (view != null) {
					EditText length_et = (EditText) view.findViewById(R.id.length_et);
					EditText breadth_et = (EditText) view.findViewById(R.id.breadth_et);
					EditText count_et = (EditText) view.findViewById(R.id.count_et);
					EditText numbers_et = (EditText) view.findViewById(R.id.numbers_et);
					EditText diameter_et = (EditText) view.findViewById(R.id.diameter_et);
					EditText coefficient_et = view.findViewById(R.id.coefficient_et);
					EditText height_et = view.findViewById(R.id.height_et);
					EditText description_et = (EditText) view.findViewById(R.id.description_et);
					EditText quantity_et = (EditText) view.findViewById(R.id.row_wise_quantity_et);
					ImageView comment_iv = (ImageView) view.findViewById(R.id.comment_iv);
					if (isFromDrafts) {
						comment_iv.setVisibility(View.VISIBLE);
						if (measurementEntity.isHasComments()) {
							comment_iv.setBackgroundResource(R.drawable.ic_comment_enable);
						} else
							if (!measurementEntity.isHasComments()) {
								comment_iv.setBackgroundResource(R.drawable.ic_comment_disable);
							}
					} else {
						comment_iv.setVisibility(View.GONE);
					}


					try {

						if (measurementEntity.isDeviation()){
							length_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
							breadth_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
							coefficient_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
							count_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
							numbers_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
							diameter_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
							height_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
							quantity_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));
							description_et.setBackground(getResources().getDrawable(R.drawable.edittext_orange));

						}
					}catch (Exception e){
						e.printStackTrace();
					}

					coefficient_et.setText(MessageFormat.format("{0}", measurementEntity.getCoefficient()));
					height_et.setText(MessageFormat.format("{0}", measurementEntity.getHeight()));
					length_et.setText(MessageFormat.format("{0}", measurementEntity.getLength()));
					breadth_et.setText(MessageFormat.format("{0}", measurementEntity.getWidth()));
					numbers_et.setText(MessageFormat.format("{0}", measurementEntity.getNumbers()));
					diameter_et.setText(MessageFormat.format("{0}", measurementEntity.getDiameter()));
					count_et.setText(MessageFormat.format("{0}", measurementEntity.getCount()));
					view.setTag(R.string.id, measurementEntity.getMeasurementId());
					view.setTag(R.string.comment_status, measurementEntity.isHasComments());

					if (measurementEntity.getDescription() != null) {
						try {
							JsonParser parser = new JsonParser();
							JsonObject descriptionJson = parser.parse(measurementEntity.getDescription()).getAsJsonObject();

							JsonObject lengthJson = descriptionJson.getAsJsonObject(getString(R.string.json_length));
							length_et.setTag(R.string.non_editable, lengthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
							length_et.setTag(R.string.editable, lengthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

							JsonObject breadthJson = descriptionJson.getAsJsonObject(getString(R.string.json_breadth));
							breadth_et.setTag(R.string.non_editable, breadthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
							breadth_et.setTag(R.string.editable, breadthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

							JsonObject heightJson = descriptionJson.getAsJsonObject(getString(R.string.json_height));
							if (heightJson != null && heightJson.has(Utils.DESCRIPTION_CALCULATION) && heightJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
								height_et.setTag(R.string.non_editable, heightJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
							} else {
								height_et.setTag(R.string.non_editable, "");

							}
							if (heightJson != null && heightJson.has(Utils.DESCRIPTION_CALCULATION) && heightJson.get(Utils.DESCRIPTION_REMARKS) != null) {
								height_et.setTag(R.string.editable, heightJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
							} else {
								height_et.setTag(R.string.editable, "");

							}

							JsonObject coefficientJson = descriptionJson.getAsJsonObject(getString(R.string.json_coefficient));
							if (coefficientJson != null && coefficientJson.has(Utils.DESCRIPTION_CALCULATION) && coefficientJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
								coefficient_et.setTag(R.string.non_editable, coefficientJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
							} else {
								coefficient_et.setTag(R.string.non_editable, "");

							}
							if (coefficientJson != null && coefficientJson.has(Utils.DESCRIPTION_CALCULATION) && coefficientJson.get(Utils.DESCRIPTION_REMARKS) != null) {
								coefficient_et.setTag(R.string.editable, coefficientJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
							} else {
								coefficient_et.setTag(R.string.editable, "");

							}

							JsonObject numberJson = descriptionJson.getAsJsonObject(getString(R.string.json_count));
							if (numberJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
								numbers_et.setTag(R.string.non_editable, numberJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
							} else {
								numbers_et.setTag(R.string.non_editable, "");

							}
							if (numberJson.get(Utils.DESCRIPTION_REMARKS) != null) {
								numbers_et.setTag(R.string.editable, numberJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
							} else {
								numbers_et.setTag(R.string.editable, "");

							}

							JsonObject countJson = descriptionJson.getAsJsonObject(getString(R.string.json_count));
							if (countJson.get(Utils.DESCRIPTION_CALCULATION) != null) {
								count_et.setTag(R.string.non_editable, countJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
							} else {
								count_et.setTag(R.string.non_editable, "");

							}
							if (countJson.get(Utils.DESCRIPTION_REMARKS) != null) {
								count_et.setTag(R.string.editable, countJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));
							} else {
								count_et.setTag(R.string.editable, "");

							}
							JsonObject descJson = descriptionJson.getAsJsonObject(getString(R.string.json_description));
							description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
							description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

						} catch (Exception e) {
							Log.e(Utils.EXCEPTION, e.toString());
						}
					}
				}
			}
		} else {
			addMeasurementRow(measurement_tl.getChildCount());
		}
	}


	private void populateData() {
		boq_tv.setText(boqMeasurementEntity.getAliasName());
		if (BOQDAO.isNewBOQ(boqMeasurementEntity.getBoqItemNumber(), context)) {
			newBOQ_iv.setVisibility(View.VISIBLE);
		}
		boqNumber_tv.setText(boqMeasurementEntity.getBoqItemNumber());
		approved_quantity_tv.setText(Utils.getQuantity(boqMeasurementEntity.getApprovedQuantity()));
		executed_quantity_tv.setText(Utils.getQuantity(boqMeasurementEntity.getExecutedQuantity()));
		boqDescription_tv.setText(boqMeasurementEntity.getBoqItemDescription());
		uom_tv.setText(MessageFormat.format("{0} {1}", boqMeasurementEntity.getUnits(), boqMeasurementEntity.getUomName()));
		if (boqMeasurementEntity.getUomName() == null || boqMeasurementEntity.getUomName().isEmpty()) {
			boqMeasurementEntity.setUomName(BOQDAO.getUOMType(boqMeasurementEntity.getBoqItemNumber(), context));
		}
		HideDataUtils.hideHeaderFields(context, boqMeasurementEntity.getUomName(), count_header_tv, number_header_tv, diameter_header_tv, coefficient_header_tv, length_header_tv,
				quantity_header_tv, descriptionHeaderTv, height_header_tv, breadth_header_tv);
	}

	@SuppressLint("NonConstantResourceId")
	@Override
	public void onClick(View v) {
		switch (v.getId()) {
		case R.id.add_measurement_bottom_iv:
			addMeasurementRow(measurement_tl.getChildCount());
			break;

		case R.id.confirm_tv:
			if (getAllMeasurements(false) && calculateQuantities(false)) {
				((MainActivity) requireActivity()).setAllMeasurement(boqMeasurementEntity, index);
			}
			break;

		case R.id.next_tv:
			Fragment fragment;
			Bundle bundle = new Bundle();
			bundle.putString("win_code", winCode);
			bundle.putString("work_name", workName);
			bundle.putBoolean("is_active_work", isActiveWork);

			bundle.putStringArrayList("boq_list", (ArrayList<String>) boqList);
			bundle.putStringArrayList("boq_item_ids", (ArrayList<String>) boqItemsIds);
			bundle.putStringArrayList("alias_names_of_boq", (ArrayList<String>) aliasNamesOfBOQ);
			bundle.putStringArrayList("boq_item_descriptions", (ArrayList<String>) boqItemDescriptions);
			bundle.putStringArrayList("uoms", (ArrayList<String>) uoms);
			bundle.putInt("index", ++index);
			bundle.putBoolean("is_drafts", isFromDrafts);
			bundle.putString("milestoneNumber", mileStoneNumber);
			bundle.putInt("flag_for_fragment", flagFromWhichFragment);
			if (index < boqList.size()) {
				fragment = Utils.getNextMBookFormFragment(BOQDAO.getUOMType(boqList.get(index), context));
			} else {
				fragment = new MBookFormFragmentLastPageNew();
			}
			fragment.setArguments(bundle);
			FragmentTransaction fragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
			fragmentTransaction.replace(R.id.container, fragment);
			fragmentTransaction.commit();
			break;

		case R.id.previous_tv:
			Fragment prevFragment;
			Bundle prevBundle = new Bundle();
			prevBundle.putString("win_code", winCode);
			prevBundle.putString("work_name", workName);
			prevBundle.putBoolean("is_active_work", isActiveWork);
			prevBundle.putBoolean("is_drafts", isFromDrafts);
			prevBundle.putString("milestoneNumber", mileStoneNumber);
			prevBundle.putInt("flag_for_fragment", flagFromWhichFragment);

			if (index > 0) {
				prevBundle.putStringArrayList("boq_list", (ArrayList<String>) boqList);
				prevBundle.putStringArrayList("boq_item_ids", (ArrayList<String>) boqItemsIds);
				prevBundle.putStringArrayList("alias_names_of_boq", (ArrayList<String>) aliasNamesOfBOQ);
				prevBundle.putStringArrayList("boq_item_descriptions", (ArrayList<String>) boqItemDescriptions);
				prevBundle.putStringArrayList("uoms", (ArrayList<String>) uoms);
				prevBundle.putInt("index", --index);

				prevFragment = Utils.getNextMBookFormFragment(BOQDAO.getUOMType(boqList.get(index), context));
				prevFragment.setArguments(prevBundle);
				FragmentTransaction prevFragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
				prevFragmentTransaction.replace(R.id.container, prevFragment, prevFragment.getClass().getName());
				prevFragmentTransaction.commit();
			} else {
				if (((MainActivity) requireActivity()).isAutoSaved()) {
					((MainActivity) requireActivity()).onBack();
				} else {
					((MainActivity) requireActivity()).showAlert(true);
				}
			}
			break;
		case R.id.remark_ll:
			addRemark();
			activeDialog.dismiss();
			break;
		case R.id.calc_ll:
			showCalculator();
			activeDialog.dismiss();
			break;
		case R.id.copy_ll:
			Utils.copyToClipBoard(context, activeEdittext.getText().toString());
			activeDialog.dismiss();
			break;
		case R.id.paste_ll:
			String data = Utils.getTextFromClipBoard(context);
			activeEdittext.setText(data);
			activeDialog.dismiss();
			break;
		}
	}

	@SuppressLint({"DefaultLocale", "SetTextI18n"})
	private boolean getAllMeasurements(boolean isFromAutoSave) {
		List<MeasurementEntity> measurementsList = new ArrayList<>();
		try {

			int noOfMeasurements = measurement_tl.getChildCount();
			for (int i = 1; i < noOfMeasurements; i++) {
				View view = measurement_tl.getChildAt(i);
				if (view != null) {
					EditText length_et = (EditText) view.findViewById(R.id.length_et);
					EditText heightEt = (EditText) view.findViewById(R.id.height_et);
					EditText breadth_et = (EditText) view.findViewById(R.id.breadth_et);
					EditText count_et = (EditText) view.findViewById(R.id.count_et);
					EditText numbers_et = (EditText) view.findViewById(R.id.numbers_et);
					EditText quantity_et = (EditText) view.findViewById(R.id.row_wise_quantity_et);
					EditText description_et = (EditText) view.findViewById(R.id.description_et);
					EditText diameter_et = (EditText) view.findViewById(R.id.diameter_et);
					EditText coefficient_et = (EditText) view.findViewById(R.id.coefficient_et);

					MeasurementEntity measurementEntity = new MeasurementEntity();
					String aaa = String.valueOf(view.getTag(R.string.id));

					if (aaa.equals("null")) {
						measurementEntity.setMeasurementId(UUID.randomUUID().toString());
					} else {
						measurementEntity.setMeasurementId(aaa);
						measurementEntity.setId(aaa);
						if (isFromDrafts) {
							boolean isHascomment = (boolean) view.getTag(R.string.comment_status);
							measurementEntity.setHasComments(isHascomment);
						}
					}
					String coefficient = coefficient_et.getText().toString();
					String height = heightEt.getText().toString();
					String length = length_et.getText().toString();
					String breadth = breadth_et.getText().toString();
					String numbers = numbers_et.getText().toString();
					String quantity = quantity_et.getText().toString();
					String diameter = diameter_et.getText().toString();
					String count = count_et.getText().toString();

					JsonObject description = new JsonObject();

					JsonObject lengthJson = new JsonObject();
					lengthJson.addProperty(Utils.DESCRIPTION_CALCULATION, length_et.getTag(R.string.non_editable).toString());
					lengthJson.addProperty(Utils.DESCRIPTION_REMARKS, length_et.getTag(R.string.editable).toString());
					description.add(getString(R.string.json_length), lengthJson);

					JsonObject heightJson = new JsonObject();
					heightJson.addProperty(Utils.DESCRIPTION_CALCULATION, heightEt.getTag(R.string.non_editable).toString());
					heightJson.addProperty(Utils.DESCRIPTION_REMARKS, heightEt.getTag(R.string.editable).toString());
					description.add(getString(R.string.json_height), heightJson);

					JsonObject breadthJson = new JsonObject();
					breadthJson.addProperty(Utils.DESCRIPTION_CALCULATION, breadth_et.getTag(R.string.non_editable).toString());
					breadthJson.addProperty(Utils.DESCRIPTION_REMARKS, breadth_et.getTag(R.string.editable).toString());
					description.add(getString(R.string.json_breadth), breadthJson);

					JsonObject numbersJson = new JsonObject();
					numbersJson.addProperty(Utils.DESCRIPTION_CALCULATION, numbers_et.getTag(R.string.non_editable).toString());
					numbersJson.addProperty(Utils.DESCRIPTION_REMARKS, numbers_et.getTag(R.string.editable).toString());
					description.add(getString(R.string.json_number), numbersJson);

					JsonObject countJson = new JsonObject();
					if (count_et.getTag() != null) {
						countJson.addProperty(Utils.DESCRIPTION_CALCULATION, count_et.getTag(R.string.non_editable).toString());
						countJson.addProperty(Utils.DESCRIPTION_REMARKS, count_et.getTag(R.string.editable).toString());
					} else {
						countJson.addProperty(Utils.DESCRIPTION_CALCULATION, "");
						countJson.addProperty(Utils.DESCRIPTION_REMARKS, "");
					}
					description.add(getString(R.string.json_count), countJson);

					JsonObject descriptionJson = new JsonObject();
					descriptionJson.addProperty(Utils.DESCRIPTION_CALCULATION, description_et.getTag(R.string.non_editable).toString());
					descriptionJson.addProperty(Utils.DESCRIPTION_REMARKS, description_et.getText().toString());
					description.add(getString(R.string.json_description), descriptionJson);
					if (!isFromAutoSave) {

						if (hasDiameter) {
							if (diameter.isEmpty() || diameter.equals("-") ||!Validation.isValidQuantity(diameter) || Float.parseFloat(diameter) == 0.0) {
								diameter_et.setError(getString(R.string.diameter_req));
								return false;
							}
							if (coefficient.isEmpty() ||coefficient.equals("-") || !Validation.isValidQuantity(coefficient) || Float.parseFloat(coefficient) == 0.0) {
								coefficient_et.setError(getString(R.string.diameter_req));
								return false;
							}
						}
						if (isLengthEtEnabled) {
							if (length.isEmpty() ||length.equals("-") || !Validation.isValidQuantity(length) || Float.parseFloat(length) == 0.0) {
								length_et.setError(getString(R.string.length_req));
								return false;
							}
						}
						if (numbers.isEmpty() ||numbers.equals("-") || !Validation.isValidQuantity(numbers) || Float.parseFloat(numbers) == 0.0) {
							numbers_et.setError(getString(R.string.number_req));
							return false;
						}

						if (isHeightEtEnabled) {
							if (height.isEmpty() || height.equals("-") || !Validation.isValidQuantity(height) || Float.parseFloat(height) == 0.0) {
								heightEt.setError(getString(R.string.height_req));
								return false;
							}
						}
						if (isBreadthEtEnabled) {
							if (breadth.isEmpty() ||breadth.equals("-") || !Validation.isValidQuantity(breadth) || Float.parseFloat(breadth) == 0.0) {
								breadth_et.setError(getString(R.string.breadth_req));

								return false;
							}
						}
						if (count.isEmpty() ||count.equals("-") || !Validation.isValidQuantity(count) || Float.parseFloat(count) == 0.0) {
							count_et.setError(getString(R.string.count_req));
							return false;
						}

						if (hasDiameter) {
							if (Validation.isValidQuantity(diameter)) {
								measurementEntity.setDiameter(Float.parseFloat(diameter));
							} else {
								diameter_et.setError(getString(R.string.diameter_req));
								return false;
							}
							if (Validation.isValidQuantity(coefficient)) {
								measurementEntity.setCoefficient(Float.parseFloat(coefficient));
							} else {
								coefficient_et.setError(getString(R.string.coefficient_req));
								return false;
							}
						}

						if (isLengthEtEnabled) {
							if (Validation.isValidQuantity(length)) {
								measurementEntity.setLength(Float.parseFloat(length));
							} else {
								length_et.setError(getString(R.string.length_req));
								return false;
							}
						}

						if (Validation.isValidQuantity(breadth)) {
							measurementEntity.setWidth(Float.parseFloat(breadth));
						} else {
							breadth_et.setText("");
							measurementEntity.setWidth(0);
						}

						if (Validation.isValidQuantity(numbers)) {
							measurementEntity.setNumbers(Float.parseFloat(numbers));
						} else {
							numbers_et.setText(String.format(" %d", 1));
							measurementEntity.setNumbers(1);
						}


						if (Validation.isValidQuantity(height)) {
							measurementEntity.setHeight(Float.parseFloat(height));
						} else {
							heightEt.setText("");
							measurementEntity.setHeight(0);
						}

						if (Validation.isValidQuantity(count)) {
							measurementEntity.setCount(Float.parseFloat(count));
						} else {
							count_et.setText("" + 1);
							measurementEntity.setCount(1);
						}
					} else {
						if (hasDiameter) {
							if (diameter.isEmpty()) {
								measurementEntity.setDiameter(0);
							} else {
								measurementEntity.setDiameter(Float.parseFloat(diameter));
							}
							if (coefficient.isEmpty()) {
								measurementEntity.setCoefficient(0);
							} else {
								measurementEntity.setCoefficient(Float.parseFloat(coefficient));
							}
						}

						if (length.isEmpty()) {
							measurementEntity.setLength(0);
						} else {
							measurementEntity.setLength(Float.parseFloat(length));

						}
						if (breadth.isEmpty()) {
							measurementEntity.setWidth(0);
						} else {
							measurementEntity.setWidth(Float.parseFloat(breadth));

						}
						if (numbers.isEmpty()) {
							measurementEntity.setNumbers(0);
						} else {
							measurementEntity.setNumbers(Float.parseFloat(numbers));

						}
						if (height.isEmpty()) {
							measurementEntity.setHeight(0);
						} else {
							measurementEntity.setHeight(Float.parseFloat(height));
						}

						if (count.isEmpty()) {
							measurementEntity.setCount(0);
						} else {
							measurementEntity.setCount(Float.parseFloat(count));

						}
					}

					try {

						if (!lengthJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
								!lengthJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
							measurementEntity.setLexpression(lengthJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
						} else {
							measurementEntity.setLexpression(String.valueOf(measurementEntity.getLength()));
						}
						if (!breadthJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
								!breadthJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
							measurementEntity.setWexpression(breadthJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
						} else {
							measurementEntity.setWexpression(String.valueOf(measurementEntity.getWidth()));
						}

						if (!numbersJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
								!numbersJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
							measurementEntity.setNexpression(numbersJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
						} else {
							measurementEntity.setNexpression(String.valueOf(measurementEntity.getNumbers()));
						}
						if (countJson.get(Utils.DESCRIPTION_CALCULATION) != null && !countJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
								!countJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
							measurementEntity.setCexpression(countJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
						} else {
							measurementEntity.setCexpression(String.valueOf(measurementEntity.getCount()));
						}
						if (heightJson.get(Utils.DESCRIPTION_CALCULATION) != null && !heightJson.get(Utils.DESCRIPTION_CALCULATION).isJsonNull() &&
								!heightJson.get(Utils.DESCRIPTION_CALCULATION).getAsString().isEmpty()) {
							measurementEntity.setHexpression(heightJson.get(Utils.DESCRIPTION_CALCULATION).getAsString());
						} else {
							measurementEntity.setHexpression(String.valueOf(measurementEntity.getHeight()));
						}

					} catch (Exception e) {
						Log.e(Utils.EXCEPTION, e.toString());
					}

					if (!LocationAlertUtils.isLocationEnabled(context)) {
						((MainActivity) requireActivity()).showGPSAlert();
						return false;
					}
					JsonObject desc = description;
					JsonParser parser = new JsonParser();
					if (description.toString().contains("π")) {
						String des = description.toString().replace("π", "&pi;");
						desc = parser.parse(des).getAsJsonObject();
					}
					measurementEntity.setDescription(desc.toString());
					measurementEntity.setMeasurementsQuantity(Float.parseFloat(quantity));
					measurementEntity.setMeasurementsOrder(i);
					measurementEntity.setCreatedAt(new Date().getTime());
					Location location = ((MainActivity) requireActivity()).getLastLocation();
					if (location != null) {
						measurementEntity.setGpsLocation(location.getLatitude() + "," + location.getLongitude());
					}

					if (measurementEntity.getMeasurementsQuantity() < 0) {
						measurementEntity.setDeviation(true);
					}
					measurementsList.add(measurementEntity);
				}
			}
			boqMeasurementEntity.setMeasurementsList(measurementsList);
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}
		return true;
	}


//	public void checkForDeviationExcessQuanity() {
//		try {
//			double positiveMeasurementsquantity = 0;
//			double negativeMeasurementsquantity = 0;
//			for (MeasurementEntity measurementEntity : boqMeasurementEntity.getMeasurementsList()) {
//				if (!measurementEntity.isDeviation()) {
//					positiveMeasurementsquantity = positiveMeasurementsquantity + measurementEntity.getMeasurementsQuantity();
//				} else {
//					negativeMeasurementsquantity = negativeMeasurementsquantity + measurementEntity.getMeasurementsQuantity();
//				}
//			}
//			if (Math.abs(negativeMeasurementsquantity) > (positiveMeasurementsquantity + boqMeasurementEntity.getExecutedQuantity())) {
//				Toast.makeText(context, getString(R.string.excessDeviation), Toast.LENGTH_SHORT).show();
//			}
//		} catch (Exception e) {
//           e.printStackTrace();
//		}
//	}

	private boolean calculateQuantities(boolean isFromAutoSave) {

		try{
			double quantity = 0;
		double positiveMeasurementsquantity = 0;
		double negativeMeasurementsquantity = 0;
		double deviationsDeduction = 0;
		double finalQuantity;
		float tempFinalQuantity;
		float totQ = 0;

		for (MeasurementEntity measurementEntity : boqMeasurementEntity.getMeasurementsList()) {


			if (hasDiameter) {

				quantity = quantity + ((measurementEntity.getLength() != 0 ? measurementEntity.getLength() : 1) * (measurementEntity.getCoefficient() != 0 ? measurementEntity.getCoefficient() : 1) * (measurementEntity.getWidth() != 0 ? measurementEntity.getWidth() : 1) *
						(measurementEntity.getHeight() != 0 ? measurementEntity.getHeight() : 1) * (measurementEntity.getNumbers() != 0 ? measurementEntity.getNumbers() : 1) * (measurementEntity.getCount() != 0 ? measurementEntity.getCount() : 1));

				tempFinalQuantity =  ((measurementEntity.getLength() != 0 ? measurementEntity.getLength() : 1) * (measurementEntity.getCoefficient() != 0 ? measurementEntity.getCoefficient() : 1) * (measurementEntity.getWidth() != 0 ? measurementEntity.getWidth() : 1) *
						(measurementEntity.getHeight() != 0 ? measurementEntity.getHeight() : 1) * (measurementEntity.getNumbers() != 0 ? measurementEntity.getNumbers() : 1) * (measurementEntity.getCount() != 0 ? measurementEntity.getCount() : 1));
			} else {
				quantity = quantity + ((measurementEntity.getLength() != 0 ? measurementEntity.getLength() : 1) * (measurementEntity.getWidth() != 0 ? measurementEntity.getWidth() : 1) *
						(measurementEntity.getHeight() != 0 ? measurementEntity.getHeight() : 1) * (measurementEntity.getNumbers() != 0 ? measurementEntity.getNumbers() : 1) * (measurementEntity.getCount() != 0 ? measurementEntity.getCount() : 1));

				tempFinalQuantity = ((measurementEntity.getLength() != 0 ? measurementEntity.getLength() : 1) * (measurementEntity.getWidth() != 0 ? measurementEntity.getWidth() : 1) *
						(measurementEntity.getHeight() != 0 ? measurementEntity.getHeight() : 1) * (measurementEntity.getNumbers() != 0 ? measurementEntity.getNumbers() : 1) * (measurementEntity.getCount() != 0 ? measurementEntity.getCount() : 1));
			}

			if (tempFinalQuantity>0){
				positiveMeasurementsquantity +=  tempFinalQuantity;
				measurementEntity.setDeviation(false);
				totQ +=tempFinalQuantity;
			}else {
				measurementEntity.setDeviation(true);
				totQ +=-tempFinalQuantity;
				negativeMeasurementsquantity += -tempFinalQuantity;

			}


		}
			if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 1000) {
				negativeMeasurementsquantity=negativeMeasurementsquantity/1000;
				positiveMeasurementsquantity=positiveMeasurementsquantity/1000;
			} else if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 100) {
				negativeMeasurementsquantity=negativeMeasurementsquantity/100;
				positiveMeasurementsquantity=positiveMeasurementsquantity/100;
			}
		if (Math.abs(negativeMeasurementsquantity) > (positiveMeasurementsquantity + boqMeasurementEntity.getExecutedQuantity())) {
			Utils.showDialog(context, getString(R.string.deviation_Excess_alert), getString(R.string.excessDeviation));

			if (!isFromAutoSave)return false;
		}

			boqMeasurementEntity.setMeasuredQuantity((float) positiveMeasurementsquantity);
			boqMeasurementEntity.setDeviationsDeduction((float) negativeMeasurementsquantity);
		finalQuantity = boqMeasurementEntity.getMeasuredQuantity() - boqMeasurementEntity.getDeviationsDeduction();
		boolean b = Utils.getDataToShowAlertDialogForBoqExceeds(context, boqMeasurementEntity, (float) finalQuantity);
		if (!b) {
			return false;
		}     //to show Boq quantity executed more than 100% or not
		if (!isFromAutoSave&&!isMeasurementRowCopied)
			Utils.changeEditabilityOfFormForSubmissionNew(context, false, (ScrollView) rootView);
		measuredQuantity_tv.setText(MessageFormat.format("  {0}", Utils.getQuantity(positiveMeasurementsquantity)));
		deviationsDeduction_tv.setText(MessageFormat.format("- {0}", Utils.getQuantity(negativeMeasurementsquantity)));
		finalQuantity_tv.setText(Utils.getQuantity(finalQuantity));

		if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 1000) {
			finalQuantity_tv.setText(MessageFormat.format("{0} MT", Utils.getQuantity(finalQuantity)));
		} else
			if (UomDAO.getDivisionFactor(context, boqMeasurementEntity.getUomName()) == 100) {
				finalQuantity_tv.setText(MessageFormat.format("{0} QTL", Utils.getQuantity(finalQuantity)));
			}
		}catch (Exception e){
			e.printStackTrace();
			return false;
		}

		return true;
	}

	@Override
	public void onStart() {
		requireActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
		((MainActivity) requireActivity()).toolbar.inflateMenu(R.menu.mbook_recording_menu);
		((MainActivity) requireActivity()).toolbar.setOnMenuItemClickListener(this);
		if (!confirm_tv.isEnabled()) {
			MenuItem moreMenu = ((MainActivity) context).toolbar.getMenu().findItem(R.id.more);
			MenuItem draftItem = moreMenu.getSubMenu().findItem(R.id.save);
			draftItem.setVisible(true);
		}
		if (boqList == null || boqList.size() <= 1) {
			MenuItem moreMenu = ((MainActivity) context).toolbar.getMenu().findItem(R.id.more);
			MenuItem deleteBOQ = moreMenu.getSubMenu().findItem(R.id.delete_boq);
			deleteBOQ.setVisible(false);
		}
		super.onStart();
	}

	@Override
	public void onStop() {
		requireActivity().setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED);
		((MainActivity) requireActivity()).toolbar.getMenu().clear();
		super.onStop();
	}

	@SuppressLint("NonConstantResourceId")
	@Override
	public boolean onMenuItemClick(MenuItem item) {
		switch (item.getItemId()) {
		case R.id.save:
			if (getAllMeasurements(false) && calculateQuantities(false)) {
				showDraftConfirmationDialog();
			} else {
				Toast.makeText(context, getString(R.string.autosave_popup), Toast.LENGTH_SHORT).show();
			}
			break;
		case R.id.edit:
			Utils.changeEditabilityOfFormForSubmissionNew(context, true, (ScrollView) rootView);
			break;
		case R.id.calculate:
			Utils.launchCalculator(context);
			break;
		case R.id.add_boq:
			addBOQClick();
			break;
		case R.id.delete_boq:
			showDeleteConfirmationDialog();
			break;
		case R.id.change_autosave_timer:
			AlertFilterDailogUtils.getAlertDialogForAutoSaveTimerSelectiom(context);
			break;
		}
		return false;
	}

	private void showDraftConfirmationDialog() {
		FragmentTransaction transaction = requireActivity()
				.getSupportFragmentManager().beginTransaction();
		AlertDailogForDraftMBookFragment dialog = AlertDailogForDraftMBookFragment.newInstance(
				getString(R.string.confirmation_message_for_drafts),
				MBookFormFragmentKGNew.this);
		Bundle bundle = new Bundle();
		bundle.putString("work_name", workName);
		bundle.putString("wincode", winCode);
		bundle.putBoolean("isFromDrafts", isFromDrafts);
		dialog.setArguments(bundle);
		dialog.show(transaction, "dialog");
	}

	@Override
	public void onDraftConfirmation(boolean status) {
		if (status) {
			Utils.savePartialMBook(context, boqList, aliasNamesOfBOQ, boqItemDescriptions, uoms, boqItemsIds, winCode, winCode, ((MainActivity) context).getHierarchyLevel(), isFromDrafts);
		}
	}

	/**
	 * This method will add measurement row and set listeners for calculator
	 */
	private void addMeasurementRow(final int position) {
		final View measurement = MeasurmentUtils.addCopyMeasurementRow(measurement_tl, context,
				R.layout.measurements_table_item_kg_dclc_new, position, boqMeasurementEntity.getUomName());
		final EditText length_et = (EditText) measurement.findViewById(R.id.length_et);
		final EditText breadth_et = (EditText) measurement.findViewById(R.id.breadth_et);
		final EditText coefficient_et = (EditText) measurement.findViewById(R.id.coefficient_et);
		final CheckBox checkBoxMeasurement = (CheckBox) measurement.findViewById(R.id.checkBoxMeasurement);
		checkBoxMeasurement.setVisibility(View.GONE);
		final EditText count_et = (EditText) measurement.findViewById(R.id.count_et);
		final EditText number_et = (EditText) measurement.findViewById(R.id.numbers_et);
		final EditText diameter_et = (EditText) measurement.findViewById(R.id.diameter_et);
		final EditText height_et = (EditText) measurement.findViewById(R.id.height_et);
		final EditText quantity_et = (EditText) measurement.findViewById(R.id.row_wise_quantity_et);
		final EditText description_et = (EditText) measurement.findViewById(R.id.description_et);
		ImageView addMeasurement_iv = (ImageView) measurement.findViewById(R.id.add_measurement_iv);
		ImageView copy_row_iv = (ImageView) measurement.findViewById(R.id.copy_row_iv);
		copy_row_iv.setVisibility(View.VISIBLE);
		ImageView comment_iv = (ImageView) measurement.findViewById(R.id.comment_iv);
		comment_iv.setOnClickListener(v -> {
			FragmentTransaction transaction = requireActivity()
					.getSupportFragmentManager().beginTransaction();
			CommentDialogFragment dialog = CommentDialogFragment.newInstance(
					boqMeasurementEntity.getMeasurementsList().get(position - 1).getMeasurementId(), mbRefNumber, false);
			dialog.show(transaction, "dialog");
		});
		int noOfMeasurements = measurement_tl.getChildCount();
		for (int i = 1; i < noOfMeasurements; i++) {
			View view = measurement_tl.getChildAt(i);
			if (view != null) {
				final EditText serial_no_et = (EditText) view.findViewById(R.id.serial_no_et);
				serial_no_et.setVisibility(View.VISIBLE);
				serial_no_et.setText(MessageFormat.format("{0}", i));
			}
		}

		coefficient_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		diameter_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		height_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		length_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		breadth_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		number_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		count_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));

		breadth_et.setText("");

		diameter_et.setTag(R.string.editable, "");
		diameter_et.setTag(R.string.non_editable, "");

		coefficient_et.setTag(R.string.editable, "");
		coefficient_et.setTag(R.string.non_editable, "");

		height_et.setTag(R.string.editable, "");
		height_et.setTag(R.string.non_editable, "");

		length_et.setTag(R.string.editable, "");
		length_et.setTag(R.string.non_editable, "");

		breadth_et.setTag(R.string.editable, "");
		breadth_et.setTag(R.string.non_editable, "");

		number_et.setTag(R.string.editable, "");
		number_et.setTag(R.string.non_editable, "");

		count_et.setTag(R.string.editable, "");
		count_et.setTag(R.string.non_editable, "");

		description_et.setTag(R.string.editable, "");
		description_et.setTag(R.string.non_editable, "");


		count_et.setOnLongClickListener(this);
		length_et.setOnLongClickListener(this);
		breadth_et.setOnLongClickListener(this);
		number_et.setOnLongClickListener(this);
		height_et.setOnLongClickListener(this);
		length_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					length_et.setTag(R.string.non_editable, "");
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);
				autoSavePopup();

			}
		});
		height_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					height_et.setTag(R.string.non_editable, "");
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);
				autoSavePopup();
			}
		});

		breadth_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					breadth_et.setTag(R.string.non_editable, "");
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);

				autoSavePopup();

			}
		});

		number_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					number_et.setTag(R.string.non_editable, "");
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);

				autoSavePopup();

			}
		});

		count_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					count_et.setTag(R.string.non_editable, "");
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);

				autoSavePopup();

			}
		});

		diameter_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				if (hasDiameter) {
					breadth_et.setError(null);
					if (Validation.isValidQuantity(diameter_et.getText().toString())) {
						float coeficient1 = Utils.calculatingCoeficient(diameter_et);
						coefficient_et.setText(MessageFormat.format("{0}", coeficient1));
					}
				}
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					diameter_et.setTag(R.string.non_editable, "");
				}

				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);

				autoSavePopup();

			}
		});
		coefficient_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {

				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					coefficient_et.setTag(R.string.non_editable, "");
				}

				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);

				autoSavePopup();

			}
		});

		description_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

			}

			@Override
			public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

			}

			@Override
			public void afterTextChanged(Editable editable) {
				autoSavePopup();
			}
		});


		addMeasurement_iv.setOnClickListener(v -> {
			String tag = v.getTag().toString();
			int measurementChildCount = measurement_tl.getChildCount();

			for (int i = 1; i < measurementChildCount; i++) {
				if (tag.equals(measurement_tl.getChildAt(i).getTag().toString())) {
					addMeasurementRow(i + 1);
				}
			}
		});



		copy_row_iv.setOnClickListener(v -> {

/*Showing Dialog to enter position to which position he want to add thiws row
passing total no of child rows and current position of child
*/
			String tag = v.getTag().toString();
			int measurementChildCount = measurement_tl.getChildCount();
			for (int i = 1; i < measurementChildCount; i++) {
				if (tag.equals(measurement_tl.getChildAt(i).getTag().toString())) {
					copyMeasurmentRowDialog(measurementChildCount, i + 1);
				}
			}
		});
		HideDataUtils.hideInputFields(context, boqMeasurementEntity.getUomName(), count_et, number_et, length_et, breadth_et, diameter_et, quantity_et, description_et, height_et, coefficient_et);

	}


	private void copyMeasurmentRowDialog(final int childCount, final int copyDataRow) {

		LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		View alertLayout = inflater.inflate(R.layout.dialog_for_copy_measurement_for_row_number, null);
		AlertDialog.Builder alert = new AlertDialog.Builder(context);
		alert.setTitle(Html.fromHtml("<font color='#333333'>" + "GPMS" + "</font>"));
		alert.setIcon(R.drawable.ic_launcher);
		alert.setView(alertLayout);
		alert.setCancelable(true);
		// set the custom dialog components - text, image and button
		final TextView position_tv = alertLayout.findViewById(R.id.position_tv);

		Button dialogButton = (Button) alertLayout.findViewById(R.id.ok_btn);
		// if button is clicked, close the custom dialog
		dialogButton.setOnClickListener(v -> {
			//Checking the given position valid or not
			int position;
			if (!position_tv.getText().toString().isEmpty()) {
				position = Integer.parseInt(position_tv.getText().toString());
				if (position > 0 && position <= childCount) {
					addCopyMeasurementRow(position, copyDataRow);
					dialog.dismiss();
				} else {
					Toast.makeText(context, getString(R.string.enter_correct_position), Toast.LENGTH_SHORT).show();
				}
			} else {
				Toast.makeText(context, getString(R.string.enter_position), Toast.LENGTH_SHORT).show();

			}
		});
		dialog = alert.create();
		dialog.show();
	}


	/*
	 * position-Is to which position we have to add  copyed data
	 * copyDataRow-from which position row we have to get data.
	 * */
	private void addCopyMeasurementRow(final int position, int copyDataRow) {
		////

		/*
		 * Getting Data from row
		 * */
		isMeasurementRowCopied=true;
		String numbers = null, coefficient = null, height = null, quantity = null, length = null, breadth = null, diameter = null, count = null;
		JsonObject copy_desc = null;
		EditText copy_coefficient_et, copy_height_et, copy_numbers_et, copy_quantity_et, copy_description_et, copy_length_et, copy_breadth_et, copy_diameter_et, copy_count_et;

		View view = measurement_tl.getChildAt(copyDataRow - 1);
		if (view != null) {
			CheckBox checkBoxMeasurement = (CheckBox) view.findViewById(R.id.checkBoxMeasurement);
			checkBoxMeasurement.setVisibility(View.GONE);

			copy_length_et = (EditText) view.findViewById(R.id.length_et);
			copy_breadth_et = (EditText) view.findViewById(R.id.breadth_et);
			copy_height_et = (EditText) view.findViewById(R.id.height_et);
			copy_count_et = (EditText) view.findViewById(R.id.count_et);
			copy_numbers_et = (EditText) view.findViewById(R.id.numbers_et);
			copy_quantity_et = (EditText) view.findViewById(R.id.row_wise_quantity_et);
			copy_description_et = (EditText) view.findViewById(R.id.description_et);
			copy_diameter_et = (EditText) view.findViewById(R.id.diameter_et);
			copy_coefficient_et = (EditText) view.findViewById(R.id.coefficient_et);

			coefficient = copy_coefficient_et.getText().toString();
			numbers = copy_numbers_et.getText().toString();
			height = copy_height_et.getText().toString();
			quantity = copy_quantity_et.getText().toString();
			length = copy_length_et.getText().toString();
			breadth = copy_breadth_et.getText().toString();
			diameter = copy_diameter_et.getText().toString();
			count = copy_count_et.getText().toString();

			JsonObject description = new JsonObject();

			JsonObject lengthJson = new JsonObject();
			lengthJson.addProperty(Utils.DESCRIPTION_CALCULATION, copy_length_et.getTag(R.string.non_editable).toString());
			lengthJson.addProperty(Utils.DESCRIPTION_REMARKS, copy_length_et.getTag(R.string.editable).toString());
			description.add(getString(R.string.json_length), lengthJson);

			JsonObject heightJson = new JsonObject();
			heightJson.addProperty(Utils.DESCRIPTION_CALCULATION, copy_height_et.getTag(R.string.non_editable).toString());
			heightJson.addProperty(Utils.DESCRIPTION_REMARKS, copy_height_et.getTag(R.string.editable).toString());
			description.add(getString(R.string.json_height), heightJson);

			JsonObject breadthJson = new JsonObject();
			breadthJson.addProperty(Utils.DESCRIPTION_CALCULATION, copy_breadth_et.getTag(R.string.non_editable).toString());
			breadthJson.addProperty(Utils.DESCRIPTION_REMARKS, copy_breadth_et.getTag(R.string.editable).toString());
			description.add(getString(R.string.json_breadth), breadthJson);


			JsonObject numbersJson = new JsonObject();
			numbersJson.addProperty(Utils.DESCRIPTION_CALCULATION, copy_numbers_et.getTag(R.string.non_editable).toString());
			numbersJson.addProperty(Utils.DESCRIPTION_REMARKS, copy_numbers_et.getTag(R.string.editable).toString());
			description.add(getString(R.string.json_count), numbersJson);

			JsonObject descriptionJson = new JsonObject();
			descriptionJson.addProperty(Utils.DESCRIPTION_CALCULATION, copy_description_et.getTag(R.string.non_editable).toString());
			descriptionJson.addProperty(Utils.DESCRIPTION_REMARKS, copy_description_et.getTag(R.string.editable).toString());
			description.add(getString(R.string.json_description), descriptionJson);


			copy_desc = description;
			JsonParser parser = new JsonParser();
			if (description.toString().contains("π")) {
				String des = description.toString().replace("π", "&pi;");
				copy_desc = parser.parse(des).getAsJsonObject();

			}
		}


		//////
		final View measurement = MeasurmentUtils.addCopyMeasurementRow(measurement_tl, context,
				R.layout.measurements_table_item_kg_dclc_new, position, boqMeasurementEntity.getUomName());
		final EditText length_et = (EditText) measurement.findViewById(R.id.length_et);
		final EditText breadth_et = (EditText) measurement.findViewById(R.id.breadth_et);
		final EditText coefficient_et = (EditText) measurement.findViewById(R.id.coefficient_et);
		final EditText number_et = (EditText) measurement.findViewById(R.id.numbers_et);
		final EditText height_et = (EditText) measurement.findViewById(R.id.height_et);
		final EditText count_et = (EditText) measurement.findViewById(R.id.count_et);
		final EditText quantity_et = (EditText) measurement.findViewById(R.id.row_wise_quantity_et);
		final EditText description_et = (EditText) measurement.findViewById(R.id.description_et);
		final EditText diameter_et = (EditText) measurement.findViewById(R.id.diameter_et);

		int noOfMeasurements = measurement_tl.getChildCount();
		for (int i = 1; i < noOfMeasurements; i++) {
			View view1 = measurement_tl.getChildAt(i);
			if (view1 != null) {
				final EditText serial_no_et = (EditText) view1.findViewById(R.id.serial_no_et);
				serial_no_et.setVisibility(View.VISIBLE);
				serial_no_et.setText(MessageFormat.format("{0}", i));
			}
		}
		coefficient_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		length_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		height_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		breadth_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		number_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		diameter_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));
		count_et.setFilters(MBookUtils.getDecimalDigitsInputFilterObj(context));

		/*
		 * setting Data to Edit text
		 * */
		coefficient_et.setText(MessageFormat.format("{0}", coefficient));
		number_et.setText(MessageFormat.format("{0}", numbers));
		height_et.setText(MessageFormat.format("{0}", height));
		length_et.setText(MessageFormat.format("{0}", length));
		breadth_et.setText(MessageFormat.format("{0}", breadth));
		quantity_et.setText(MessageFormat.format("{0}", quantity));
		diameter_et.setText(MessageFormat.format("{0}", diameter));
		count_et.setText(MessageFormat.format("{0}", count));

		if (copy_desc != null) {
			JsonParser parser = new JsonParser();
			JsonObject descriptionCopyJson = parser.parse(String.valueOf(copy_desc)).getAsJsonObject();


			JsonObject lengthJson = descriptionCopyJson.getAsJsonObject(getString(R.string.json_length));
			length_et.setTag(R.string.non_editable, lengthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
			length_et.setTag(R.string.editable, lengthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

			JsonObject heightJson = descriptionCopyJson.getAsJsonObject(getString(R.string.json_length));
			height_et.setTag(R.string.non_editable, heightJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
			height_et.setTag(R.string.editable, heightJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

			JsonObject breadthJson = descriptionCopyJson.getAsJsonObject(getString(R.string.json_breadth));
			breadth_et.setTag(R.string.non_editable, breadthJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
			breadth_et.setTag(R.string.editable, breadthJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

			JsonObject countJson = descriptionCopyJson.getAsJsonObject(getString(R.string.json_count));
			number_et.setTag(R.string.non_editable, countJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
			number_et.setTag(R.string.editable, countJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

			JsonObject descJson = descriptionCopyJson.getAsJsonObject(getString(R.string.json_description));
			description_et.setTag(R.string.non_editable, descJson.get(Utils.DESCRIPTION_CALCULATION).toString().replace("\"", ""));
			description_et.setTag(R.string.editable, descJson.get(Utils.DESCRIPTION_REMARKS).toString().replace("\"", ""));

		}

		ImageView addMeasurement_iv = (ImageView) measurement.findViewById(R.id.add_measurement_iv);
		ImageView copy_row_iv = (ImageView) measurement.findViewById(R.id.copy_row_iv);
		copy_row_iv.setVisibility(View.VISIBLE);
		ImageView comment_iv = (ImageView) measurement.findViewById(R.id.comment_iv);
		comment_iv.setOnClickListener(v -> {
			FragmentTransaction transaction = requireActivity()
					.getSupportFragmentManager().beginTransaction();
			CommentDialogFragment dialog = CommentDialogFragment.newInstance(
					boqMeasurementEntity.getMeasurementsList().get(position - 1).getMeasurementId(), "", false);
			dialog.show(transaction, "dialog");
		});
		if (copy_desc == null) {
			breadth_et.setText("");

			length_et.setTag(R.string.editable, "");
			length_et.setTag(R.string.non_editable, "");

			height_et.setTag(R.string.editable, "");
			height_et.setTag(R.string.non_editable, "");

			breadth_et.setTag(R.string.editable, "");
			breadth_et.setTag(R.string.non_editable, "");


			number_et.setTag(R.string.editable, "");
			number_et.setTag(R.string.non_editable, "");

			diameter_et.setTag(R.string.editable, "");
			diameter_et.setTag(R.string.non_editable, "");

			description_et.setTag(R.string.editable, "");
			description_et.setTag(R.string.non_editable, "");

			count_et.setTag(R.string.editable, "");
			count_et.setTag(R.string.non_editable, "");

		}

		count_et.setOnLongClickListener(this);
		height_et.setOnLongClickListener(this);
		length_et.setOnLongClickListener(this);
		number_et.setOnLongClickListener(this);
		breadth_et.setOnLongClickListener(this);

		length_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					length_et.setTag(R.string.non_editable, "");
					//Utils.updateDescription(context, (View) length_et.getParent(), boqMeasurementEntity.getUomName());
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);
                autoSavePopup();

			}
		});

		height_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {
			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {
			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					height_et.setTag(R.string.non_editable, "");
					//Utils.updateDescription(context, (View) height_et.getParent(), boqMeasurementEntity.getUomName());
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);
				autoSavePopup();
			}
		});


		breadth_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					breadth_et.setTag(R.string.non_editable, "");
					//Utils.updateDescription(context, (View) breadth_et.getParent(), boqMeasurementEntity.getUomName());
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);
				autoSavePopup();
			}
		});


		number_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					number_et.setTag(R.string.non_editable, "");
					//Utils.updateDescription(context, (View) number_et.getParent(), boqMeasurementEntity.getUomName());
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);
				autoSavePopup();
			}
		});

		diameter_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				if (hasDiameter) {
					coefficient_et.setError(null);
					if (Validation.isValidQuantity(diameter_et.getText().toString())) {
						float coeficient1 = Utils.calculatingCoeficient(diameter_et);
						coefficient_et.setText(MessageFormat.format("{0}", coeficient1));
					}
				}
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					diameter_et.setTag(R.string.non_editable, "");
				}
				if (s!=null&&!s.toString().isEmpty())Utils.checkForDeviationExcessQuanity(context,boqMeasurementEntity,measurement_tl);
				autoSavePopup();
			}
		});
		count_et.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {

			}

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {

			}

			@Override
			public void afterTextChanged(Editable s) {
				quantity_et.setText(MBookUtils.getQuantityForKGsUOMS(measurement, boqMeasurementEntity.getUomName()));
				if (!isFromCalc) {
					count_et.setTag(R.string.non_editable, "");
				}
			}
		});
		addMeasurement_iv.setOnClickListener(v -> {
			String tag = v.getTag().toString();
			int measurementChildCount = measurement_tl.getChildCount();

			for (int i = 1; i < measurementChildCount; i++) {
				if (tag.equals(measurement_tl.getChildAt(i).getTag().toString())) {
					addMeasurementRow(i + 1);
				}
			}
		});

		copy_row_iv.setOnClickListener(v -> {
			String tag = v.getTag().toString();
			int measurementChildCount = measurement_tl.getChildCount();
			for (int i = 1; i < measurementChildCount; i++) {
				if (tag.equals(measurement_tl.getChildAt(i).getTag().toString())) {
					copyMeasurmentRowDialog(measurementChildCount, i + 1);
				}
			}
		});

		HideDataUtils.hideInputFields(context, boqMeasurementEntity.getUomName(), count_et, number_et, length_et, breadth_et, diameter_et, quantity_et,
				description_et, height_et, coefficient_et);

		getAllMeasurements(false);
		calculateQuantities(false);
		isMeasurementRowCopied=false;

		autoSavePopup();
	}



	@Override
	public boolean onLongClick(View v) {
		v.requestFocus();
		int[] location = new int[2];
		v.getLocationOnScreen(location);
		activeDialog = Utils.showContextMenu(requireActivity(), location[0], location[1] - v.getHeight() * 3, this);
		activeEdittext = (EditText) v;
		return false;
	}

	@Override
	public void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
		// This will sets the calculator result to focused edit text
		if (resultCode == ScientificCalNew.REQUEST_RESULT_SUCCESSFUL) {
			String result = data.getStringExtra(ScientificCalNew.RESULT);
			String expression = data.getStringExtra(ScientificCalNew.EXPRESSION);
			isFromCalc = true;
			activeEdittext.setText(result);
			isFromCalc = false;
			activeEdittext.setTag(R.string.non_editable, expression);
		}
	}

	/**
	 * This method is used for adding boqs
	 */
	private void addBOQClick() {
		((MainActivity) context).setAllMeasurement(boqMeasurementEntity, index);

		Bundle bundle = new Bundle();
		bundle.putString("win_code", winCode);
		bundle.putString("work_name", workName);
		bundle.putStringArrayList("boq_list", (ArrayList<String>) boqList);
		bundle.putInt("index", index);
		bundle.putBoolean("is_drafts", isFromDrafts);
		bundle.putBoolean("is_active_work", isActiveWork);
		bundle.putString("milestoneNumber", mileStoneNumber);
		bundle.putInt("flag_for_fragment", flagFromWhichFragment);
		bundle.putBoolean("isFromAddBOQ", true);
		Fragment fragment = new BOQListFragment();
		fragment.setArguments(bundle);
		FragmentTransaction fragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
		fragmentTransaction.replace(R.id.container, fragment);
		fragmentTransaction.commit();
	}

	private void showDeleteConfirmationDialog() {
		AlertDialog.Builder builder = new AlertDialog.Builder(context);
		builder.setMessage(getString(R.string.delete_alert));
		builder.setPositiveButton(getString(android.R.string.yes),
				(dialog, which) -> {
					deleteBOQ();
					dialog.dismiss();

				});
		builder.setNegativeButton(getString(android.R.string.no),
				(dialog, which) -> dialog.dismiss());
		builder.show();
	}

	private void deleteBOQ() {
		((MainActivity) context).deleteBOQMeasurementAtIndex(index);
		boqList.remove(index);
		aliasNamesOfBOQ.remove(index);
		boqItemDescriptions.remove(index);
		uoms.remove(index);
		boqItemsIds.remove(index);

		Fragment fragment;
		Bundle bundle = new Bundle();
		bundle.putStringArrayList("boq_list", (ArrayList<String>) boqList);
		bundle.putStringArrayList("alias_names_of_boq", (ArrayList<String>) aliasNamesOfBOQ);
		bundle.putStringArrayList("boq_item_descriptions", (ArrayList<String>) boqItemDescriptions);
		bundle.putStringArrayList("uoms", (ArrayList<String>) uoms);
		bundle.putStringArrayList("boq_item_ids", (ArrayList<String>) boqItemsIds);
		bundle.putInt("index", index);
		bundle.putString("win_code", winCode);
		bundle.putString("work_name", workName);
		bundle.putBoolean("is_drafts", isFromDrafts);
		bundle.putString("milestoneNumber", mileStoneNumber);
		bundle.putInt("flag_for_fragment", flagFromWhichFragment);
		if (index < boqList.size()) {
			fragment = Utils.getNextMBookFormFragment(BOQDAO.getUOMType(boqList.get(index), context));
		} else {
			fragment = new MBookFormFragmentLastPageNew();
		}

		fragment.setArguments(bundle);
		FragmentTransaction fragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
		fragmentTransaction.replace(R.id.container, fragment);
		fragmentTransaction.commit();

		if (isFromDrafts) {
			PartialBOQMeasurementDAONew.deleteBOQMeasurementByID(context, ((MainActivity) requireActivity()).getmBookRecordingEntity().getReferenceNumber(), boqMeasurementEntity.getBoqId());
		}
	}

	/**
	 * This method will show the calculator
	 */
	private void showCalculator() {
		Intent calculatorIntent = new Intent(getActivity(), ScientificCalNew.class);
		calculatorIntent.putExtra(ScientificCalNew.TITLE_ACTIVITY, getString(R.string.app_name));
		calculatorIntent.putExtra(ScientificCalNew.PARENT_ACTIVITY, MainActivity.class.getName());
		calculatorIntent.putExtra(ScientificCalNew.VALUE, activeEdittext.getText().toString());
		calculatorIntent.putExtra(ScientificCalNew.EXPRESSION, activeEdittext.getTag(R.string.non_editable).toString());
		startActivityForResult(calculatorIntent, ScientificCalNew.REQUEST_RESULT_SUCCESSFUL);
	}


	/**
	 * This method is used for adding remark.
	 */
	private void addRemark() {
		final String remark = activeEdittext.getTag(R.string.editable).toString();
		final AlertDialog.Builder alert = new AlertDialog.Builder(context);

		alert.setMessage(getString(R.string.remarks));

		// Set an EditText view to get user input
		final EditText input = new EditText(context);
		input.setTextColor(Color.BLACK);
		input.setImeOptions(EditorInfo.IME_FLAG_NO_EXTRACT_UI);
		alert.setView(input);
		input.setText(remark);
		alert.setPositiveButton(context.getString(R.string.ok),
				(dialog, whichButton) -> {
					activeEdittext.setTag(R.string.editable, input.getText().toString());
					HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
				});
		alert.setNegativeButton(context.getString(R.string.cancel), null);
		alert.show();
	}

	public void autoSavePopup() {
		int countTimer = Integer.parseInt(SPHelper.getSP(context, "timerValueForAutoSave"));

		if (timer != null) {
			timer.cancel();
		}
		((MainActivity) requireActivity()).setAutoSaved(false);

		timer = new Timer();
		timer.schedule(new TimerTask() {
			@Override
			public void run() {
				((MainActivity) context).runOnUiThread(() -> {
				try {
					if (getAllMeasurements(true) && calculateQuantities(true)) {
						((MainActivity) context).setAllMeasurement(boqMeasurementEntity, index);
						MBookRecordingEntity mBookRecordingEntity = Utils.autoSavePartialMBook(context, boqList, aliasNamesOfBOQ, boqItemDescriptions, uoms,
								boqItemsIds, winCode, winCode, ((MainActivity) context).getHierarchyLevel(), isFromDrafts);
						((MainActivity) context).setmBookRecordingEntity(mBookRecordingEntity);
						Toast.makeText(context, "Your Data is Auto Saved !", Toast.LENGTH_SHORT).show();
						((MainActivity) requireActivity()).setAutoSaved(true);
					}
				}catch (Exception e){
					e.printStackTrace();
				}
				});
			}
		}, (countTimer * 1000L));


	}

	@Override
	public void onDestroyView() {
		super.onDestroyView();
		if (timer != null) {
			timer.cancel();
		}
	}


}
