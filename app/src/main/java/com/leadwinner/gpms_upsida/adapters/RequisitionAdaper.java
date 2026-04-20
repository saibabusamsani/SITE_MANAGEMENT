package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.RequisitionEntity;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

public class RequisitionAdaper extends BaseAdapter implements View.OnClickListener {

	private final LayoutInflater inflater;
	private final Context context;
	private final List<RequisitionEntity> requisitionList;
	private final List<RequisitionEntity> alLRrequisitionList;
	private String searchText = "";
	private LinkedHashMap<String, ArrayList<String>> filter;
	private final TextView msg_tv;
	private String prevOperation = "";
	private final String empId;

	public RequisitionAdaper(Context context, List<RequisitionEntity> requisitionList,
							 TextView msg_tv, String empId) {
		inflater = LayoutInflater.from(context);
		this.requisitionList = requisitionList;
		alLRrequisitionList = new ArrayList<>(requisitionList.size());
		alLRrequisitionList.addAll(requisitionList);
		this.context = context;
		this.msg_tv = msg_tv;
		this.empId = empId;
//        this.winCode = winCode;
	}

	@Override
	public int getCount() {
		return requisitionList.size();
	}

	@Override
	public Object getItem(int position) {
		return requisitionList.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@SuppressLint({"SetTextI18n", "InflateParams"})
	@Override
	public View getView(int position, View convertView, ViewGroup viewGroup) {
		RequisitionEntity requisitionEntity = (RequisitionEntity) getItem(position);
		ViewHolder holder;
		if (convertView == null) {
			convertView = inflater.inflate(R.layout.requisition_list_item, null);
			holder = new RequisitionAdaper.ViewHolder();
			holder.progressBar = (ProgressBar) convertView.findViewById(R.id.progress_bar);
			holder.wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
			holder.work_name_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
			holder.memo_no_tv = (TextView) convertView.findViewById(R.id.memo_no_tv);
			holder.client_name_tv = (TextView) convertView.findViewById(R.id.client_name);
			holder.requisition_date_tv = (TextView) convertView.findViewById(R.id.requisition_date_tv);
			holder.main_category_tv = (TextView) convertView.findViewById(R.id.main_category_tv);
			holder.scheme_tv = (TextView) convertView.findViewById(R.id.scheme_tv);
			holder.file_no_tv = (TextView) convertView.findViewById(R.id.file_no_tv);
//            holder.update_tv = (TextView) convertView.findViewById(R.id.update_tv);

			convertView.setTag(holder);
		} else {
			holder = (RequisitionAdaper.ViewHolder) convertView.getTag();
		}

		//holder.progressBar.setProgress(Math.round(milestoneEntity.getProgressPercentage()));
		holder.wincode_tv.setText(requisitionEntity.getWinCode());
		holder.work_name_tv.setText(requisitionEntity.getWorkName());
		holder.memo_no_tv.setText(requisitionEntity.getMemoNumber());
		holder.main_category_tv.setText(requisitionEntity.getMainCategory());
		holder.client_name_tv.setText(requisitionEntity.getClientName());
		if (requisitionEntity.getScheme() != null) {
			holder.scheme_tv.setText(requisitionEntity.getScheme());
		} else {
			holder.scheme_tv.setText(" - ");
		}
		if (requisitionEntity.getFileNumber() != null) {
			holder.file_no_tv.setText(requisitionEntity.getFileNumber());
		} else {
			holder.file_no_tv.setText(" - ");
		}
		holder.requisition_date_tv.setText(DateAndTimeUtils.getStatusHistoryFormattedDate(new Date(requisitionEntity.getRequisitionDate())));

		// holder.client_name_tv.setText(requisitionEntity.getClientName());
       /* if (milestoneEntity.getMilestoneStatus() != null) {
            if (milestoneEntity.getMilestoneStatus().equals(Utils.MILESTONE_STATUS_COMPLETED)) {
                holder.status_tv.setText(context.getString(R.string.status_lbl)
                        + context.getString(R.string.completed));
            } else {
                holder.status_tv.setText(context.getString(R.string.status_lbl)
                        + context.getString(R.string.in_progress));
            }
        }*/

        /*holder.status_tv.setTag(position);
        holder.update_tv.setTag(position);

        holder.status_tv.setOnClickListener(this);
        holder.update_tv.setOnClickListener(this);*/
		return convertView;
	}

	@Override
	public void onClick(View view) {
        /*final RequisitionEntity entity = requisitionList.get((Integer) view.getTag());
        Fragment fragment = null;
        Bundle bundle = new Bundle();
        bundle.putString("win_code", entity.getWinCode());
        bundle.putString("work_name", entity.getWorkName());*/
	}

	public void search(String search) {

		// We have to do this because we will do search on filter data not searching again on search data
		String SEARCH = "search";
		if (prevOperation.equals(SEARCH)) {
			requisitionList.clear();
			requisitionList.addAll(alLRrequisitionList);
			if (filter != null && filter.size() != 0) {
				applyFilter(filter);
			}
		}
		prevOperation = SEARCH;

		searchText = search.toLowerCase();

		// If there is no filter we need to apply search on all works
		if ((filter == null || filter.size() == 0)) {
			requisitionList.clear();
			requisitionList.addAll(alLRrequisitionList);
		}

		// This will apply search on the works list data.
		if (searchText.length() != 0) {
			List<RequisitionEntity> tempWorkList = new ArrayList<>();

			for (RequisitionEntity entity : alLRrequisitionList) {
				if (entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText)
						|| entity.getWinCode() != null && entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText)
						|| entity.getWorkName() != null && entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText)
						|| entity.getFileNumber() != null && entity.getFileNumber().toLowerCase(Locale.getDefault()).contains(searchText)
						|| entity.getMemoNumber() != null && entity.getMemoNumber().toLowerCase(Locale.getDefault()).contains(searchText)
						|| entity.getMainCategory() != null && entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText)
						|| entity.getScheme() != null && entity.getScheme().toLowerCase(Locale.getDefault()).contains(searchText)
						|| entity.getClientName() != null && entity.getClientName().toLowerCase(Locale.getDefault()).contains(searchText)) {
					tempWorkList.add(entity);
				}
			}

			requisitionList.clear();
			requisitionList.addAll(tempWorkList);
		}
		// This will apply filter if there is no search
		else if (filter != null && filter.size() != 0) {
			applyFilter(filter);
		}

		notifyDataSetChanged();
		//modifyVisibility();
	}

	public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {

		// We have to do this because we will do filter on search data not doing filter on filter data again
		String FILTER = "filter";
		if (prevOperation.equals(FILTER)) {
			requisitionList.clear();
			requisitionList.addAll(alLRrequisitionList);
			if (searchText.length() != 0) {
				search(searchText);
			}
		}

		prevOperation = FILTER;

		this.filter = filter;

		// If there is no searchText we need to apply filter on all works
		if (searchText == null || searchText.length() == 0) {
			requisitionList.clear();
			requisitionList.addAll(alLRrequisitionList);
		}

		// This will apply when there is filter
		if (filter != null && filter.size() != 0) {
			ArrayList<String> statusId = null;
			ArrayList<String> workType = null;

			if (filter.get(FilterFragment.WORK_TYPE) != null) {
				workType = filter.get(FilterFragment.WORK_TYPE);
			}


			List<RequisitionEntity> tempWorkList = new ArrayList<>();
			for (RequisitionEntity entity : requisitionList) {
				if ((statusId.size() == 0 || statusId.contains(entity.getClientName() + ""))) {
					tempWorkList.add(entity);
				}
			}
			requisitionList.clear();
			requisitionList.addAll(tempWorkList);
		}
		// This will apply when there is no filter
		else if (searchText.length() != 0) {
			search(searchText);
		}


		notifyDataSetChanged();
		// modifyVisibility();
	}

	private void modifyVisibility() {
		if (requisitionList == null || requisitionList.size() == 0) {
			msg_tv.setVisibility(View.VISIBLE);
		} else {
			msg_tv.setVisibility(View.GONE);
		}
	}

	public void clearFilter() {
		requisitionList.clear();
		requisitionList.addAll(alLRrequisitionList);
		notifyDataSetChanged();
		// modifyVisibility();
	}

	static class ViewHolder {
		private TextView wincode_tv;
		private TextView work_name_tv;
		private TextView memo_no_tv;
		private TextView client_name_tv;
		private TextView requisition_date_tv;
		private TextView main_category_tv;
		private TextView scheme_tv;
		private TextView file_no_tv;

		private ProgressBar progressBar;
	}
}
