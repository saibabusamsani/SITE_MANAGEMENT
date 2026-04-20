package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementListEntity;
import com.leadwinner.gpms_upsida.fragments.AllTabsViewFragment;
import com.leadwinner.gpms_upsida.fragments.FilterFragment;
import com.leadwinner.gpms_upsida.fragments.LOAApproveView;
import com.leadwinner.gpms_upsida.fragments.LOAApproveView_Updated;
import com.leadwinner.gpms_upsida.fragments.ProcurementDetailedFragment;
import com.leadwinner.gpms_upsida.fragments.WorkOrderDetailsViewFragment;
import com.leadwinner.gpms_upsida.fragments.WorkOrderView;
import com.leadwinner.gpms_upsida.models.HideDataUtils;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

import okhttp3.internal.Util;

/**
 * The type Loa list adapter.
 */
public class LOAListAdapter extends BaseAdapter {
	private final LayoutInflater inflater;
	private final Context context;
	private final List<ProcurementListEntity> procurementsList;
	private final List<ProcurementListEntity> allProcutrmentList;
	private final TextView msg_tv;
	private String prevOperation = "";
	private String searchText = "";
	private LinkedHashMap<String, ArrayList<String>> filter;
	private final boolean isfromLOA;

	/**
	 * Instantiates a new Loa list adapter.
	 *
	 * @param context         the context
	 * @param procurementList the procurement list
	 * @param msg_tv          the msg tv
	 * @param isfromLOA       the isfrom loa
	 */
	public LOAListAdapter(Context context, List<ProcurementListEntity> procurementList, TextView msg_tv, boolean isfromLOA) {
		inflater = LayoutInflater.from(context);
		this.procurementsList = procurementList;
		allProcutrmentList = new ArrayList<>(procurementList.size());
		allProcutrmentList.addAll(procurementList);
		this.isfromLOA = isfromLOA;
		this.context = context;
		this.msg_tv = msg_tv;
	}

	@Override
	public int getCount() {
		return procurementsList.size();
	}

	@Override
	public Object getItem(int position) {
		return procurementsList.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		ProcurementListEntity procurementListEntity = procurementsList.get(position);
		ViewHolder holder;
		if (convertView == null) {
			convertView = inflater.inflate(R.layout.procurements_list_item, null);
			holder = new ViewHolder();
			holder.workName_tv = convertView.findViewById(R.id.work_name_tv);
			holder.mainCategory_tv = convertView.findViewById(R.id.main_category_tv);
			holder.winCode_tv = convertView.findViewById(R.id.wincode_tv);
			holder.ward_tv = convertView.findViewById(R.id.ward_tv);
			holder.methodOfExecution_tv = convertView.findViewById(R.id.method_of_execution_tv);
			holder.contractor_name_tv = convertView.findViewById(R.id.contractor_name_tv);
			holder.generate_loa_btn = convertView.findViewById(R.id.generate_loa_btn);
			holder.procurement_tl = convertView.findViewById(R.id.procurement_tl);
			holder.snapshot_btn = convertView.findViewById(R.id.snapshot_btn);
			holder.all_views_btn = convertView.findViewById(R.id.all_views_btn);
			holder.senderTabler = convertView.findViewById(R.id.senderTr);
			holder.receiverTabler = convertView.findViewById(R.id.receiverTr);
			holder.tr_status = convertView.findViewById(R.id.tr_status);
			holder.current_status_tv = convertView.findViewById(R.id.current_status_tv);
			holder.modified_at = convertView.findViewById(R.id.modified_at);

			convertView.setTag(holder);
		} else {
			holder = (ViewHolder) convertView.getTag();
		}

		holder.workName_tv.setTag(position);
		holder.generate_loa_btn.setTag(position);
		holder.procurement_tl.setTag(position);
		holder.snapshot_btn.setTag(position);
		holder.all_views_btn.setTag(position);

		holder.workName_tv.setText(procurementListEntity.getWorkName());
		holder.mainCategory_tv.setText(procurementListEntity.getMainCategory());
		holder.winCode_tv.setText(procurementListEntity.getWinCode());
		holder.contractor_name_tv.setText(procurementListEntity.getContractorName());
		//setting wards and localities in textview
		Utils.displayWardsLocality(context, procurementListEntity.getWard(), procurementListEntity.getLocality(), holder.ward_tv);
		if (procurementListEntity.getWorkModifiedAt()!=0){
			holder.modified_at.setText(DateAndTimeUtils.getFormattedDateTime(new Date(procurementListEntity.getWorkModifiedAt())));
		}else {
			holder.modified_at.setText("-");
		}

		holder.methodOfExecution_tv.setText(procurementListEntity.getModeOfAllotment());
		holder.generate_loa_btn.setVisibility(View.VISIBLE);
		holder.snapshot_btn.setVisibility(View.GONE);

		if (procurementListEntity.isRetenderedWork() && !procurementListEntity.isLatestRetenderedWork()) {
			holder.generate_loa_btn.setText("Retendered");
			holder.generate_loa_btn.setEnabled(false);
		} else {
			holder.generate_loa_btn.setText("Generate LOA");
			holder.generate_loa_btn.setEnabled(true);
		}
		if (Utils.isAdmin(context) || Utils.isSuperAdmin(context)) {
			holder.generate_loa_btn.setVisibility(View.GONE);
		} else {
			if (procurementListEntity.getNextApproverEmployeeId() == null
					|| !procurementListEntity.getNextApproverEmployeeId().
					equals(Utils.getLoginDetails(context).getEmployeeDesignationId())) {
				holder.generate_loa_btn.setVisibility(View.GONE);
			} else {


				if (!isfromLOA) {
					if (!procurementListEntity.getCurrentStatus().equals("APPROVED")) {
						holder.generate_loa_btn.setVisibility(View.VISIBLE);
						holder.generate_loa_btn.setText(context.getResources().getString(R.string.verify_workorder));
					} else {
						holder.generate_loa_btn.setVisibility(View.GONE);

					}
				} else {
					holder.generate_loa_btn.setVisibility(View.VISIBLE);

				}

//                holder.generate_loa_btn.setVisibility(View.VISIBLE);
			}
//            holder.generate_loa_btn.setVisibility(View.VISIBLE);

			if (isfromLOA) {
				if (!Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.LOA.name())) {
					holder.generate_loa_btn.setText("Generate LOA");
				holder.generate_loa_btn.setVisibility(View.VISIBLE);
				}else {

				}
			}else {

			}
		}


		try {
			holder.workName_tv.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					int position = Integer.parseInt(v.getTag().toString());
					Utils.showContentDialog(context, procurementsList.get(position).getWorkName());
				}
			});
		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}


		try {

			holder.generate_loa_btn.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					Bundle bundle = new Bundle();
					Fragment fragment = null;
					if (!isfromLOA) {
						if (Utils.getPermission2(context, Utils.PERMISSION_MOB_WO_CREATE)) {
							bundle.putBoolean("isFromList", true);

							bundle.putInt("woTemplateId", procurementListEntity.getWoTemplateId());
							fragment = new WorkOrderView();
						} else {
							Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
						}
					} else {
						if (holder.generate_loa_btn.getText().toString().equals("Generate LOA")){
							if (Utils.getPermission2(context, Utils.PERMISSION_MOB_LOA_CREATE)) {
								fragment = new LOAApproveView();
							} else {
								Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
							}
						}else {
						if (Utils.getPermission2(context, Utils.PERMISSION_MOB_LOA_VIEW)) {
							fragment = new LOAApproveView();
						} else {
							Toast.makeText(context, R.string.permission_denied, Toast.LENGTH_SHORT).show();
						}
						}

					}

					if (fragment != null) {
						int position = Integer.parseInt(v.getTag().toString());
						FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
						FragmentTransaction transaction = manager.beginTransaction();
						String backStackName = fragment.getClass().getName();
						transaction.addToBackStack(backStackName);
						bundle.putDouble("estimatedAmount", procurementsList.get(position).getEstimatedAmount());
						bundle.putString("win_code", procurementsList.get(position).getWinCode());
						fragment.setArguments(bundle);
						transaction.replace(R.id.container, fragment);
						transaction.commit();
					}
				}
			});

			holder.all_views_btn.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					Fragment fragment = new AllTabsViewFragment();
					int position = Integer.parseInt(v.getTag().toString());
					((MainActivity) context).setAllStagesWorkWincode(procurementsList.get(position).getWinCode());
					((MainActivity) context).setProcurementCreated(true);
					if (isfromLOA) {
						((MainActivity) context).setType(5);
					} else {
						((MainActivity) context).setType(6);

					}
					FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
					FragmentTransaction transaction = manager.beginTransaction();
					String backStackName = fragment.getClass().getName();
					transaction.addToBackStack(backStackName);
					transaction.replace(R.id.container, fragment);
					transaction.commit();
				}
			});

			convertView.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					if (isfromLOA){
					Fragment fragment = new ProcurementDetailedFragment();
					FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
					FragmentTransaction transaction = manager.beginTransaction();
					String backStackName = fragment.getClass().getName();
					transaction.addToBackStack(backStackName);
					Bundle bundle = new Bundle();
					bundle.putDouble("estimatedAmount", procurementsList.get(position).getEstimatedAmount());
					bundle.putString("win_code", procurementsList.get(position).getWinCode());
					bundle.putString("modeOfAllotmentType", procurementsList.get(position).getModeOfAllotmentType());
					bundle.putString("employeeId", procurementsList.get(position).getNextApproverEmployeeId());
					if (procurementsList.get(position).getLoaTemplateId() != 0)
						bundle.putString("loaTemplateId", Integer.toString(procurementsList.get(position).getLoaTemplateId()));
					fragment.setArguments(bundle);
					transaction.replace(R.id.container, fragment);
					transaction.commit();
				}else {
						if (procurementsList.get(position).getCurrentStatus().equals("APPROVED")){
						((MainActivity) context).setAllStagesWorkWincode(procurementsList.get(position).getWinCode());
						Fragment fragment = new WorkOrderDetailsViewFragment();
						FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
						FragmentTransaction transaction = manager.beginTransaction();
						String backStackName = fragment.getClass().getName();
						transaction.addToBackStack(backStackName);
						Bundle bundle = new Bundle();
						bundle.putDouble("estimatedAmount", procurementsList.get(position).getEstimatedAmount());
						bundle.putString("win_code", procurementsList.get(position).getWinCode());
						bundle.putString("isFromWo", procurementsList.get(position).getModeOfAllotmentType());
						bundle.putString("employeeId", procurementsList.get(position).getNextApproverEmployeeId());
						if (procurementsList.get(position).getLoaTemplateId() != 0)
							bundle.putString("loaTemplateId", Integer.toString(procurementsList.get(position).getLoaTemplateId()));
						fragment.setArguments(bundle);
						transaction.replace(R.id.container, fragment);
						transaction.commit();
					}
					}
				}

			});

		} catch (Exception e) {
			Log.e(Utils.EXCEPTION, e.toString());
		}

       /* if (procurementListEntity.getReadStatus() == DBUtils.INBOX_UNREAD) {
            convertView.setBackgroundResource(R.color.grey_background);
        } else {
            convertView.setBackgroundResource(R.color.background);
        }*/

//        Utils.hideData(context,holder.current_status_tv,null, Utils.ApprovalStages.TES.name(),procurementListEntity.getCurrentApproverEmployeeName(), procurementListEntity.getCurrentApproverDesignation(), procurementListEntity.getCurrentStatus(),true);
		if (!isfromLOA) {
			try{
				TableRow tr=(TableRow) holder.modified_at.getParent();
				if (Utils.isApprovalFlowEnabled(context,Utils.ApprovalStages.WO.name())){
					tr.setVisibility(View.VISIBLE);
				}else { tr.setVisibility(View.GONE);
				}
			}catch (Exception e){
				e.printStackTrace();

			}
			HideDataUtils.hideData(context, holder.current_status_tv, null, Utils.ApprovalStages.WO.name(), procurementsList.get(position).getCurrentApproverEmployeeName(), procurementListEntity.getCurrentApproverDesignation(), procurementListEntity.getCurrentStatus(), true);
			HideDataUtils.hideData(context, null, holder.senderTabler, Utils.ApprovalStages.WO.name(), procurementsList.get(position).getCurrentApproverEmployeeName(), procurementsList.get(position).getCurrentApproverDesignation(), procurementsList.get(position).getCurrentStatus(), false);
			HideDataUtils.hideData(context, null, holder.receiverTabler, Utils.ApprovalStages.WO.name(), procurementsList.get(position).getNextApproverEmployee(), procurementsList.get(position).getNextApproverDesignation(), procurementsList.get(position).getCurrentStatus(), false);
		} else {
			Log.w("viewGroupSender", procurementsList.get(position).getWinCode() + " \n " + procurementsList.get(position).getNextApproverEmployee()
					+ " --- " + procurementsList.get(position).getCurrentApproverEmployeeName());
			try{
				TableRow tr=(TableRow) holder.modified_at.getParent();
				if (Utils.isApprovalFlowEnabled(context,Utils.ApprovalStages.LOA.name())){
					tr.setVisibility(View.VISIBLE);
				}else { tr.setVisibility(View.GONE);
				}
			}catch (Exception e){
				e.printStackTrace();
			}
			HideDataUtils.hideData(context, holder.current_status_tv, null, Utils.ApprovalStages.LOA.name(), procurementsList.get(position).getCurrentApproverEmployeeName(), procurementsList.get(position).getCurrentApproverDesignation(), procurementsList.get(position).getCurrentStatus(), true);
			HideDataUtils.hideData(context, null, holder.senderTabler, Utils.ApprovalStages.LOA.name(), procurementsList.get(position).getCurrentApproverEmployeeName(), procurementsList.get(position).getCurrentApproverDesignation(), procurementsList.get(position).getCurrentStatus(), false);
			HideDataUtils.hideData(context, null, holder.receiverTabler, Utils.ApprovalStages.LOA.name(), procurementsList.get(position).getNextApproverEmployee(), procurementsList.get(position).getNextApproverDesignation(), procurementsList.get(position).getCurrentStatus(), false);

		}
		Utils.changeLableName(context, (ViewGroup) convertView);
		Utils.addFileNumberUI(context, procurementListEntity.getWinCode(), procurementListEntity.getFileNumber(), (ViewGroup) convertView, 1, true, true, 2, new float[]{0.4f, 0.05f, 0.55f}, R.color.background);

		return convertView;
	}

	/**
	 * Search.
	 *
	 * @param search the search
	 */
	public void search(String search) {
		// We have to do this because we will do search on filter data not searching again on search data
		String SEARCH = "search";
		if (prevOperation.equals(SEARCH)) {
			procurementsList.clear();
			procurementsList.addAll(allProcutrmentList);
			if (filter != null && filter.size() != 0) {
				applyFilter(filter);
			}
		}

		prevOperation = SEARCH;

		searchText = search.toLowerCase();

		// If there is no filter we need to apply search on all works
		if ((filter == null || filter.size() == 0)) {
			procurementsList.clear();
			procurementsList.addAll(allProcutrmentList);
		}

		if (searchText.length() != 0) {
			List<ProcurementListEntity> tempProcurementList = new ArrayList<>();
			for (ProcurementListEntity entity : procurementsList) {
				if (entity.getWinCode().toLowerCase(Locale.getDefault()).contains(searchText) ||
						entity.getWorkName().toLowerCase(Locale.getDefault()).contains(searchText) ||
						entity.getMainCategory().toLowerCase(Locale.getDefault()).contains(searchText) ||
						entity.getModeOfAllotment().toLowerCase(Locale.getDefault()).contains(searchText) ||
						entity.getWard() != null && entity.getWard().toLowerCase(Locale.getDefault()).contains(searchText)) {
					tempProcurementList.add(entity);
				}
			}

			procurementsList.clear();
			procurementsList.addAll(tempProcurementList);
		}

		// This will apply filter if there is no search
		else
			if (filter != null && filter.size() != 0) {
				applyFilter(filter);
			}
		notifyDataSetChanged();
		modifyVisibility();
	}

	/**
	 * Apply filter.
	 *
	 * @param filter the filter
	 */
	public void applyFilter(LinkedHashMap<String, ArrayList<String>> filter) {
		// We have to do this because we will do filter on search data not doing filter on filter data again
		String FILTER = "filter";
		if (prevOperation.equals(FILTER)) {
			procurementsList.clear();
			procurementsList.addAll(allProcutrmentList);
			if (searchText.length() != 0) {
				search(searchText);
			}
		}

		prevOperation = FILTER;

		this.filter = filter;
		// If there is no searchText we need to apply filter on all works
		if (searchText == null || searchText.length() == 0) {
			procurementsList.clear();
			procurementsList.addAll(allProcutrmentList);
		}

		// This will apply when there is filter
		if (filter != null && filter.size() != 0) {
			ArrayList<String> workType = null;


			if (filter.get(FilterFragment.WORK_TYPE) != null) {
				workType = filter.get(FilterFragment.WORK_TYPE);
			}

			List<ProcurementListEntity> tempProcurementListEntities = new ArrayList<>();
			for (ProcurementListEntity entity : procurementsList) {

				if ((workType.size() == 0 || workType.contains(entity.getMainCategory()))) {
					tempProcurementListEntities.add(entity);
				}
			}

			procurementsList.clear();
			procurementsList.addAll(tempProcurementListEntities);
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
		if (procurementsList == null || procurementsList.size() == 0) {
			msg_tv.setVisibility(View.VISIBLE);
		} else {
			msg_tv.setVisibility(View.GONE);
		}
	}

	/**
	 * Clear filter.
	 */
	public void clearFilter() {
		procurementsList.clear();
		procurementsList.addAll(allProcutrmentList);
		notifyDataSetChanged();
		modifyVisibility();
	}

	/**
	 * The type View holder.
	 */
	static class ViewHolder {
		private TextView mainCategory_tv;
		private TextView winCode_tv;
		private TextView workName_tv;
		private TextView methodOfExecution_tv;
		private TextView contractor_name_tv, ward_tv;
		private TextView generate_loa_btn, snapshot_btn, all_views_btn;
		private LinearLayout procurement_tl;
		private TableRow tr_status;
		private LinearLayout senderTabler;
		private LinearLayout receiverTabler;
		private TextView current_status_tv;
		private TextView modified_at;
	}
}

