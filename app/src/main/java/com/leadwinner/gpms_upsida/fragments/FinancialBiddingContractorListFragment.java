package com.leadwinner.gpms_upsida.fragments;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.FinancialBidContratorAdapter;
import com.leadwinner.gpms_upsida.dao.entity.FinancialBidContractorEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;

import java.util.ArrayList;
import java.util.List;

public class FinancialBiddingContractorListFragment extends Fragment implements View.OnClickListener {

    private Context context;
    View view;
    private ProgressDialog progressDialog;
    APIService apiService;
    private TextView work_name_tv, wincode_tv;
    private RecyclerView rv_contractor_list;
    private FinancialBidContratorAdapter contratorAdapter;
    private ArrayList<FinancialBidContractorEntity> contractorList;

    String winCode = "WIN/270/2018-19", workName = "aaa";
    Button submit_btn;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_recycler_view, container, false);
        context = getActivity();
        init();
        ((MainActivity) context).setToolbarTitle(getActivity().getResources().getString(R.string.finance_bidding));
        apiService = ApiUtils.getAPIService();
        winCode = getArguments().getString("winCode");

        String s = SPHelper.getSP(context, "contractorList");
        contractorList = new Gson().fromJson(s, new TypeToken<List<FinancialBidContractorEntity>>() {
        }.getType());

       // contratorAdapter = new FinancialBidContratorAdapter(contractorList, getContext());
        rv_contractor_list.setAdapter(contratorAdapter);
        rv_contractor_list.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));

        DividerItemDecoration itemDecorator = new DividerItemDecoration(getContext(), DividerItemDecoration.VERTICAL);
        itemDecorator.setDrawable(ContextCompat.getDrawable(getContext(), R.drawable.divider));
        rv_contractor_list.addItemDecoration(itemDecorator);

        return view;
    }


    private void init() {

        submit_btn = (Button) view.findViewById(R.id.submit_btn);
        rv_contractor_list = (RecyclerView) view.findViewById(R.id.recycler_view);

        submit_btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()){
            case R.id.submit_btn:
                SPHelper.setSP(context, "contractorListSuggested", new Gson().toJson(contractorList));
                for (int i=0 ; i<contractorList.size(); i++) {
                    Log.w("http", "contractor list : " + contractorList.get(i).isSelected());
                }
                break;

        }
    }
}
