package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.LineEstimationListEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

import okhttp3.internal.Util;

/**
 * Created by office999 on 6/04/2016.
 */
public class LineEstimationsListAdapter extends BaseAdapter {
	private final LayoutInflater inflater;
	private final Context context;
	private final List<LineEstimationListEntity> lineEstimatesList;
	private final List<LineEstimationListEntity> allLineEstimatesList;
	private final TextView msg_tv;
	private String searchText = "";
	private LinkedHashMap<String, ArrayList<String>> filter;
	private String prevOperation = "";

	public LineEstimationsListAdapter(Context context, List<LineEstimationListEntity> lineEstimatesList, TextView msg_tv) {
		inflater = LayoutInflater.from(context);
		this.lineEstimatesList = lineEstimatesList;
		allLineEstimatesList = new ArrayList<>(lineEstimatesList.size());
		allLineEstimatesList.addAll(lineEstimatesList);
		this.context = context;
		this.msg_tv = msg_tv;
	}

	@Override
	public int getCount() {
		return lineEstimatesList.size();
	}

	@Override
	public Object getItem(int position) {
		return lineEstimatesList.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		LineEstimationListEntity lineEstimateEntity = (LineEstimationListEntity) getItem(position);
		ViewHolder holder;
		if (convertView == null) {
			convertView = inflater.inflate(R.layout.line_estimates_list_item, null);
			holder = new ViewHolder();
			holder.title_tv = (TextView) convertView.findViewById(R.id.title_tv);
			holder.lineEstimateNumber_tv = (TextView) convertView.findViewById(R.id.line_estimation_number_tv);
			holder.mainCategory_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
			holder.ulb_tv = (TextView) convertView.findViewById(R.id.ulbName_tv);
			holder.detailedEstimateStatus_tv = (TextView) convertView.findViewById(R.id.detailed_estimate_status_tv);
			holder.winCode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
			holder.ward_tv = (TextView) convertView.findViewById(R.id.ward_tv);
			holder.dateTime = (TextView) convertView.findViewById(R.id.dateTime);
			holder.employee_tv = (TextView) convertView.findViewById(R.id.employee_tv);
			holder.ulb_ll = (TableRow) convertView.findViewById(R.id.ulb_ll);

			holder.senderTabler = convertView.findViewById(R.id.senderTr);
			holder.senderTv = convertView.findViewById(R.id.senderTv);
			holder.receiverTabler = convertView.findViewById(R.id.receiverTr);
			holder.receiverTv = convertView.findViewById(R.id.receiverTv);
			holder.statusTr = convertView.findViewById(R.id.statusTr);
			holder.statusTv = convertView.findViewById(R.id.statusTv);
			holder.uld_title = convertView.findViewById(R.id.ulb_name_tv);
			holder.modified_at = convertView.findViewById(R.id.modified_at);

			convertView.setTag(holder);


		} else {
			holder = (ViewHolder) convertView.getTag();
		}
		holder.title_tv.setTag(position);
		holder.title_tv.setText(lineEstimateEntity.getWorkName());
		//  holder.lineEstimateNumber_tv.setText(lineEstimateEntity.getLineEstimateNumber());
		holder.mainCategory_tv.setText(lineEstimateEntity.getMainCategory());
		// holder.ulb_tv.setText(lineEstimateEntity.getUlbName());
		holder.winCode_tv.setText(lineEstimateEntity.getWinCode());
		holder.dateTime.setText(DateAndTimeUtils.getFormattedDateTimeForQcInspection(lineEstimateEntity.getEstimationCreatedAt()));
		Utils.displayWardsLocality(context, lineEstimateEntity.getWard(), lineEstimateEntity.getLocality(), holder.ward_tv);
		holder.title_tv.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				int position = Integer.parseInt(v.getTag().toString());
				Utils.showContentDialog(context, lineEstimatesList.get(position).getWorkName());
			}
		});

		if (lineEstimatesList.get(position).getWorkModifiedAt()!=0){
			holder.modified_at.setText(DateAndTimeUtils.getFormattedDateTime(new Date(lineEstimatesList.get(position).getWorkModifiedAt())));
		}else {
			holder.modified_at.setText("-");
		}

		holder.uld_title.setText("" + SPHelper.getSP(context, "ulbLableName"));
		if (Utils.isSuperAdmin(context)) {
			holder.ulb_ll.setVisibility(View.VISIBLE);
			if (lineEstimateEntity.getUlbName()!=null){
				holder.ulb_tv.setText(lineEstimateEntity.getUlbName());
			}else {
				holder.ulb_tv.setText("-");

			}

		} else {
			holder.ulb_ll.setVisibility(View.GONE);

		}

		try {
			holder.employee_tv.setText(lineEstimateEntity.getEmployeeName() + "\n(" + lineEstimateEntity.getDesignationName() + ")");
		}catch (Exception e){

		}

		try{
			TableRow tr=(TableRow) holder.modified_at.getParent();
			if (Utils.isApprovalFlowEnabled(context,Utils.ApprovalStages.EST.name())){
				tr.setVisibility(View.VISIBLE);
			}else { tr.setVisibility(View.GONE);
			}
		}catch (Exception e){
			e.printStackTrace();
		}
		HideDataUtils.hideData(context,holder.statusTv,null,Utils.ApprovalStages.EST.name(),lineEstimateEntity.getCurrentApproverEmployeeName(), lineEstimateEntity.getCurrentApproverDesignation(), lineEstimateEntity.getCurrentStatus(),true);
		HideDataUtils.hideData(context,null,holder.senderTabler,Utils.ApprovalStages.EST.name(),lineEstimateEntity.getCurrentApproverEmployeeName(), lineEstimateEntity.getCurrentApproverDesignation(), lineEstimateEntity.getCurrentStatus(),false);
		HideDataUtils.hideData(context,null,holder.receiverTabler,Utils.ApprovalStages.EST.name(),lineEstimateEntity.getNextApproverEmployee(), lineEstimateEntity.getNextApproverDesignation(), lineEstimateEntity.getCurrentStatus(),false);




       /* if (lineEstimateEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }*/

		Utils.addFileNumberUI(context, lineEstimateEntity.getWinCode(), lineEstimateEntity.getFileNumber(), (ViewGroup) convertView, 1, true, false, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.colorAccent1);

		Utils.changeLableName(context, (ViewGroup) convertView);

		return convertView;
	}

	public void search(String search) {
		// We have to do this because we will do search on filter data not searching again on search data
		String SEARCH = "search";
		if (prevOperation.equals(SEARCH)) {
			lineEstimatesList.clear();
			lineEstimatesList.addAll(allLineEstimatesList);
			if (filter != null && filter.size() != 0) {
				applyFilter(filter);
			}
		}

		prevOperation = SEARCH;

		searchText = search.toLowerCase();

		// If there is no filter we need to apply search on all works
		if ((filter == null || filter.size() == 0)) {
			lineEstimatesList.clear();
			lineEstimatesList.addAll(allLineEstimatesList);
		}

		if (searchText.length() != 0) {
			List<LineEstimationListEntity> tempLineEstimations = new ArrayList<>();
			for (LineEstimationListEntity entity : lineEstimatesList) {
				if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
						entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
						entity.getMainCategory() != null && entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText) ||
						entity.getWard() != null && entity.getWard().toLowerCase(Locale.getDefault()).contains(searchText)) {
					tempLineEstimations.add(entity);
				}
			}

			lineEstimatesList.clear();
			lineEstimatesList.addAll(tempLineEstimations);
		}

		// This will apply filter if there is no search
		else
			if (filter != null && filter.size() != 0) {
				applyFilter(filter);
			}
		notifyDataSetChanged();
		modifyVisibility();
	}

	public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {
		// We have to do this because we will do filter on search data not doing filter on filter data again
		String FILTER = "filter";
		if (prevOperation.equals(FILTER)) {
			lineEstimatesList.clear();
			lineEstimatesList.addAll(allLineEstimatesList);
			if (searchText.length() != 0) {
				search(searchText);
			}
		}

		prevOperation = FILTER;

		this.filter = filter;
		// If there is no searchText we need to apply filter on all works
		if (searchText == null || searchText.length() == 0) {
			lineEstimatesList.clear();
			lineEstimatesList.addAll(allLineEstimatesList);
		}

		// This will apply when there is filter
		if (filter != null && filter.size() != 0) {
			ArrayList<String> workType = null;
			// ArrayList<String> wards = null;

			if (filter.get(FilterFragment.WORK_TYPE) != null) {
				workType = filter.get(FilterFragment.WORK_TYPE);
			}


			LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
			List<LineEstimationListEntity> tempLineEstimationsList = new ArrayList<>();
			for (LineEstimationListEntity entity : lineEstimatesList) {
				if (!loginDetails.isSuperAdmin()) {
					if ((workType.size() == 0 || workType.contains(entity.getMainCategory()))) {
						tempLineEstimationsList.add(entity);
					}
				} else {
					if ((workType.size() == 0 || workType.contains(entity.getMainCategory()))) {
						tempLineEstimationsList.add(entity);
					}
				}
			}

			lineEstimatesList.clear();
			lineEstimatesList.addAll(tempLineEstimationsList);
		}
		// This will apply when there is no filter
		else
			if (searchText.length() != 0) {
				search(searchText);
			}

		notifyDataSetChanged();
		modifyVisibility();
	}

	private void modifyVisibility() {
		if (lineEstimatesList == null || lineEstimatesList.size() == 0) {
			msg_tv.setVisibility(View.VISIBLE);
		} else {
			msg_tv.setVisibility(View.GONE);
		}
	}

	public void clearFilter() {
		lineEstimatesList.clear();
		lineEstimatesList.addAll(allLineEstimatesList);
		notifyDataSetChanged();
		modifyVisibility();
	}

	public void update() {
		if (lineEstimatesList == null || lineEstimatesList.size() == 0) {
			lineEstimatesList.clear();
			notifyDataSetChanged();
		}
	}

	static class ViewHolder {
		private TextView title_tv;
		private TextView lineEstimateNumber_tv;
		private TextView mainCategory_tv;
		private TextView ulb_tv, ward_tv;
		private TextView detailedEstimateStatus_tv;
		private TextView winCode_tv;
		private TextView dateTime;
		private TextView employee_tv;
		private TableRow ulb_ll;
		private TextView  uld_title;
		private LinearLayout recieiver_Ll;
		private TableRow senderTabler;
		private TextView senderTv;
		private TableRow receiverTabler;
		private TextView receiverTv;
		private TableRow statusTr;
		private TextView statusTv;
		private TextView modified_at;
	}
}
