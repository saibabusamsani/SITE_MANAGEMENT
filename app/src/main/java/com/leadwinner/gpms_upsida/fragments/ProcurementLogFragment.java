package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.ProcureApprovalAdapter;
import com.leadwinner.gpms_upsida.dao.entity.ProcurementEntity;

import java.util.ArrayList;

public class ProcurementLogFragment extends DialogFragment {

    ProcureApprovalAdapter adapter;
    View rootView;
    Context context;
    private TextView workName_tv, msg_tv, winCode_tv;
    private ProgressDialog dialog;
    EditText search_et;
    private ListView listView;
    String refNumber;
    private ArrayList<ProcurementEntity> historyList;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, android.R.style.Theme_Dialog);
    }

    public static ProcurementLogFragment newInstance() {
        ProcurementLogFragment frag = new ProcurementLogFragment();
        Bundle args = new Bundle();
        args.putString("title", "Approval History");
        frag.setArguments(args);
        return frag;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.approval_history__for_eoat_list_view, container, false);
        init();
        context = getActivity();
        Bundle bundle = getArguments();
        historyList = (ArrayList<ProcurementEntity>) bundle.getSerializable("history_list");
        getApprovalList();
        return rootView;
    }

    private void getApprovalList() {
        if (historyList != null && !historyList.isEmpty()) {
            adapter = new ProcureApprovalAdapter(getActivity(), historyList);
            listView.setAdapter(adapter);
            //  search_et.setVisibility(View.GONE);

        } else {
            //  msg_tv.setVisibility(View.VISIBLE);
        }
    }

    private void init() {
        //    search_et = (EditText) rootView.findViewById(R.id.search_et);
        ////   workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        //  winCode_tv = (TextView) rootView.findViewById(R.id.win_code_tv);
        //  msg_tv = (TextView) rootView.findViewById(R.id.msg_tv);
        listView = (ListView) rootView.findViewById(android.R.id.list);
    }
}
