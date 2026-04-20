package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.OutboxListAdapter;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingNew;
import com.leadwinner.gpms_upsida.dao.data.Outbox;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 24/05/2016.
 */
public class FragmentDraftsList extends ListFragment {
    private Context context;
    private LinearLayout layout;


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.general_list, container, false);
        ProgressBar progressBar = (ProgressBar) rootView.findViewById(R.id.progress_bar);
        TextView msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        layout = rootView.findViewById(R.id.linear);
        layout.setVisibility(View.GONE);
        context = getActivity();
        ((MainActivity)context).setToolbarTitle(getActivity().getResources().getString(R.string.draft));

        String employeeId = Utils.getLoginDetails(context).getEmployeeDesignationId();
        List<Outbox> draftsList = new DBUtils(context).loadDrafts(employeeId);
        View listView = rootView.findViewById(android.R.id.list);

        if (draftsList != null && !draftsList.isEmpty()) {
            setListAdapter(new OutboxListAdapter(context, draftsList));
            Utils.showListItemsDetails(context, (ListView) rootView.findViewById(android.R.id.list));
            listView.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
            msg_tv.setVisibility(View.VISIBLE);
        }

        progressBar.setVisibility(View.GONE);
        return rootView;
    }

    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        Outbox outbox = (Outbox) l.getItemAtPosition(position);
        Fragment fragment = null;
        Bundle bundle = new Bundle();


        if (outbox.getType() == DBUtils.PARTIAL_ADHOC_MBOOK) {

        } else {
            MBookRecordingEntity mBookRecordingEntity = PartialMBookRecordingDAONew.loadSingleMBRecording(
                    outbox.getId(), context);
            if (mBookRecordingEntity != null) {
                ((MainActivity) getActivity()).setmBookRecordingEntity(mBookRecordingEntity);
                //    bundle.putString("reference_number", mBookRecordingEntity.getReferenceNumber());
                if (mBookRecordingEntity.getIsCheckMeasurement() == DBUtils.MBOOK_RECORDING) {
                    List<BOQMeasurementEntity> boqList = mBookRecordingEntity.getBoqMeasurementsList();
                    ArrayList<String> boqIdList = new ArrayList<>(boqList.size());
                    ArrayList<String> aliasNamesOfBOQ = new ArrayList<>(boqList.size());
                    ArrayList<String> boqItemDescriptions = new ArrayList<>(boqList.size());
                    ArrayList<String> uoms = new ArrayList<>(boqList.size());
                    ArrayList<String> boqItemsIds = new ArrayList<>(boqList.size());

                    for (BOQMeasurementEntity entity : boqList) {
                        boqIdList.add(entity.getBoqId());
                        aliasNamesOfBOQ.add(entity.getAliasName());
                        boqItemDescriptions.add(entity.getBoqItemDescription());
                        uoms.add(entity.getUomName());
                        boqItemsIds.add(entity.getBoqItemNumber());
                    }

                    bundle.putStringArrayList("boq_list", boqIdList);
                    bundle.putStringArrayList("alias_names_of_boq", aliasNamesOfBOQ);
                    bundle.putStringArrayList("boq_item_descriptions", boqItemDescriptions);
                    bundle.putStringArrayList("uoms", uoms);
                    bundle.putStringArrayList("boq_item_ids", boqItemsIds);
                    bundle.putString("win_code", mBookRecordingEntity.getWinCode());
                    bundle.putBoolean("is_drafts", true);
                    bundle.putString("work_name", mBookRecordingEntity.getWorkName());
                    bundle.putBoolean("is_active_work", true);

                    fragment = Utils.getNextMBookFormFragment(BOQDAO.getUOMType(
                            mBookRecordingEntity.getBoqMeasurementsList().get(0).getBoqItemNumber(), context));
                } else {
                    bundle.putString("mbook_recording_id", mBookRecordingEntity.getReferenceNumber());
                    bundle.putBoolean("is_drafts", true);
                    bundle.putString("win_code", mBookRecordingEntity.getWinCode());
                    bundle.putString("work_name", mBookRecordingEntity.getWorkName());
                    fragment = Utils.getNextMBookApprovalFragment(mBookRecordingEntity.getBoqMeasurementsList().get(0).getUomName());
//                    fragment = Utils.getNextMBookApprovalFragment(BOQDAO.getUOMType(
//                            mBookRecordingEntity.getBoqMeasurementsList().get(0).getBoqId(), context.getContentResolver()));
                }
            }
        }
        if (fragment != null) {
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack("GPMS Dashboard");
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }


        /*if(fragment != null){
            Bundle bundle = new Bundle();
            bundle.putString("generic_id", outbox.getId());
            fragment.setArguments(bundle);

            String backStateName = FragmentSentItems.class.getName();
            FragmentManager manager = getActivity().getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            manager.popBackStack(backStateName,
                    FragmentManager.POP_BACK_STACK_INCLUSIVE);
            fragmentTransaction.replace(R.id.container, fragment, backStateName);
            fragmentTransaction.addToBackStack(backStateName);
            fragmentTransaction.commit();
        }*/
}
