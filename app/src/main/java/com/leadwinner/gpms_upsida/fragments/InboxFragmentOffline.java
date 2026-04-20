package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.InboxListAdapter;
import com.leadwinner.gpms_upsida.dao.MBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.MBookRecordingNew;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.models.HideKeyBordUtils;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;
import java.util.Objects;

/**
 * Created by office999 on 30/04/2016.
 */
public class InboxFragmentOffline extends ListFragment implements TextWatcher, TextView.OnEditorActionListener {
    private View rootView;
    private Context context;
    private TextView msg_tv;
    private EditText search_et;
    private InboxListAdapter adapter;
    private ImageView searchClear;
    private LinearLayout layout;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list, container, false);
        msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        search_et = (EditText) rootView.findViewById(R.id.search_et);
        searchClear=rootView.findViewById(R.id.imageClear);
        layout=rootView.findViewById(R.id.linear);
        context = getActivity();
        assert context != null;
        ((MainActivity) context).setToolbarTitle(requireActivity().getResources().getString(R.string.check_measure));
        showInbox();
        searchClear.setOnClickListener(view -> {

            search_et.getText().clear();
            searchClear.setVisibility(View.GONE);
        });
        return rootView;
    }

    private void showInbox() {
        if (Utils.getLoginDetails(context) != null) {
            String employeeId = Utils.getLoginDetails(context).getEmployeeDesignationId();
            Bundle b = getArguments();
            String path = Objects.requireNonNull(b).getString("comingFrom");
            String winCode = b.getString("win_code");
            Cursor cursor;
            List<MBookRecordingEntity> mbookRecordingList;
            if (path.equals("main")) {
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
                        null, MBookRecordingNew.SYNC_STATUS + "=? and " + MBookRecordingNew.NEXT_APPROVER + "=? and "
                                + MBookRecordingNew.IS_CHECKMEASURE_DRAFT + "=?",
                        new String[]{"" + DBUtils.SYNC_PENDING, employeeId,DBUtils.BOOLEAN_FALSE+""}, MBookRecordingNew.CREATED_AT + " DESC");
            } else {
                cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
                        null, MBookRecordingNew.SYNC_STATUS + "=? and " + MBookRecordingNew.WIN_CODE + "=? and "
                                + MBookRecordingNew.NEXT_APPROVER + "=? and " + MBookRecordingNew.IS_CHECKMEASURE_DRAFT + "=?",
                        new String[]{"" + DBUtils.SYNC_PENDING, winCode, employeeId,DBUtils.BOOLEAN_FALSE+""}, MBookRecordingNew.CREATED_AT + " DESC");
            }
            mbookRecordingList = MBookRecordingDAONew.loadAllMBRecording(context);
            ListView listView = (ListView) rootView.findViewById(android.R.id.list);
            if (!mbookRecordingList.isEmpty()) {
                adapter = new InboxListAdapter(getActivity(), mbookRecordingList, msg_tv);
                setListAdapter(adapter);
                Utils.showListItemsDetails(context, listView);
                listView.setVisibility(View.VISIBLE);
                layout.setVisibility(View.VISIBLE);
                search_et.addTextChangedListener(InboxFragmentOffline.this);
                search_et.setOnEditorActionListener(InboxFragmentOffline.this);
            } else {
                listView.setVisibility(View.GONE);
                msg_tv.setVisibility(View.VISIBLE);
                layout.setVisibility(View.GONE);
            }
            if (search_et.getText().toString().length() != 0) {
                adapter.search(search_et.getText().toString());
            }
        }
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {

    }

    @Override
    public void afterTextChanged(Editable s) {
        if (adapter != null) {
            adapter.search(s.toString());
            search_et.getText().toString();
            searchClear.setVisibility(View.VISIBLE);
        }
    }

    //after entering text for search, hide soft keyboard
    @Override
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            HideKeyBordUtils.hideSoftKeyBoard((Activity) context);
            return true;
        }
        return false;
    }

    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        MBookRecordingEntity entity = (MBookRecordingEntity) l.getItemAtPosition(position);
        entity.setmBookRecordingPreviousImages(entity.getmBookRecordingImages());
        entity.setmBookRecordingImages(null);
        ((MainActivity) requireActivity()).setmBookRecordingEntity(entity);
        Fragment fragment =  new MBookApprovalFragmentKGNew();
        if (entity.getBoqMeasurementsList() != null && !entity.getBoqMeasurementsList().isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putString("mbook_recording_id", entity.getReferenceNumber());     //use id coming from server instead of reference number
                bundle.putString("win_code", entity.getWinCode());
                bundle.putString("work_name", entity.getWorkName());
                fragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
                fragmentTransaction.replace(R.id.container, fragment);
                fragmentTransaction.addToBackStack(fragment.getClass().getName());
                fragmentTransaction.commit();

        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }
}
