package com.leadwinner.gpms_upsida.fragments;

import static com.leadwinner.gpms_upsida.customDialogs.ResponseLayouts.contactSupport;
import static com.leadwinner.gpms_upsida.customDialogs.ResponseLayouts.noDataFoundLayout;
import static com.leadwinner.gpms_upsida.customDialogs.ResponseLayouts.noInternetConnectionLayout;
import static com.leadwinner.gpms_upsida.customDialogs.ResponseLayouts.someProblemOccuredLayout;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.NeedsActionAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PendingCountDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.PendingCountEntity;
import com.leadwinner.gpms_upsida.dao.entity.ResponseFormatEntity;
import com.leadwinner.gpms_upsida.databinding.BindinglistBinding;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.viewModel.NeedsActionViewModel;

import java.util.ArrayList;
import java.util.List;

public class NeedsActionFragment extends Fragment implements NeedsActionAdapter.ItemClickListener{
    LinearLayoutManager linearLayoutManager;
    private NeedsActionViewModel needsActionViewModel;
    private Context context;
    private BindinglistBinding binding;
    private NeedsActionAdapter adapter;
    private ProgressDialog dialog;
    private List<PendingCountDetailsEntity> pendingCountDetailsEntityList;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.bindinglist, container, false);
        context = getContext();
        pendingCountDetailsEntityList=new ArrayList<>();
        needsActionViewModel = new ViewModelProvider(this).get(NeedsActionViewModel.class);
        linearLayoutManager = new LinearLayoutManager(context);

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            getData();
          //  setData();
        } else {
            binding.recyclerView.setVisibility(View.GONE);
            binding.inflate.setVisibility(View.VISIBLE);
            noInternetConnectionLayout(context, binding.inflate);
        }
      binding.refreshLayout.setOnRefreshListener(() -> binding.refreshLayout.setRefreshing(false));


        return binding.getRoot();
    }

    public void getData() {
        dialog = ProgressDialog.show(getContext(), "", "Please Wait");
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
       if( mobileRequestEntity.isSuperAdmin() || mobileRequestEntity.isAdmin()){
           mobileRequestEntity.setReceiver(null);

       }else {
           mobileRequestEntity.setReceiver(mobileRequestEntity.getEmployeeDesignationId());

       }
       if(!mobileRequestEntity.isAdmin()) {
           mobileRequestEntity.setUlbCode(null);
       }
        needsActionViewModel.fetchPendingCountApi(mobileRequestEntity);
        needsActionViewModel.getPendingCountResponseFormatLiveData().observe(getViewLifecycleOwner(), responseFormatEntity -> {

            handleResponse(responseFormatEntity);
        });
    }









    @Override
    public void onResume() {
        super.onResume();
    }






    @Override
    public void onDestroy() {
        super.onDestroy();

    }




    @Override
    public void onDestroyView() {
        super.onDestroyView();

        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }

        // Reset the dialog reference to null
        dialog = null;
    }


    public void handleResponse(ResponseFormatEntity responseFormatEntity) {
        dialog.dismiss();
        switch (responseFormatEntity.getCode()) {
            case Utils.OK:
                dialog.dismiss();
                updateUi(responseFormatEntity.getPendingCountEntity());
                // Handle a successful response
                break;
            case Utils.UNAUTHORISED:
                dialog.dismiss();
                String msg = "Session expired";
                Utils.sessionExpired(context, "" + msg);
            case Utils.ENDPOINT:
            case Utils.INTERNAL_SERVER_ERROR:
                dialog.dismiss();
                    binding.inflate.setVisibility(View.VISIBLE);
                    contactSupport(context, binding.inflate);
                    binding.recyclerView.setVisibility(View.GONE);
                break;
            case Utils.UNKNOWN:
            case Utils.FAILURE:
                dialog.dismiss();
                    binding.inflate.setVisibility(View.VISIBLE);
                    someProblemOccuredLayout(context, binding.inflate);
                    binding.recyclerView.setVisibility(View.GONE);
                break;
            // Add more cases if needed for other response codes

            default:
                // Handle any other cases here
                break;
        }

    }

    private void updateUi(PendingCountEntity pendingCountEntity) {
        dialog.dismiss();
        if (pendingCountEntity != null) {
            filterData(pendingCountEntity);
            if(pendingCountDetailsEntityList!=null && pendingCountDetailsEntityList.size()!=0) {
                adapter = new NeedsActionAdapter(pendingCountDetailsEntityList, pendingCountDetailsEntity -> {
                    Fragment fragment = new NeedsActionViewFragment(pendingCountDetailsEntity.getType(), pendingCountDetailsEntity.getModuleName());
                    FragmentManager manager = requireActivity().getSupportFragmentManager();
                    FragmentTransaction transaction = manager.beginTransaction();
                    String fragmentName = fragment.getClass().getName();
                    transaction.addToBackStack(fragmentName);
                    transaction.replace(R.id.container, fragment);
                    transaction.commit();

                });
                binding.recyclerView.setLayoutManager(new GridLayoutManager(context, 3));
                binding.recyclerView.setAdapter(adapter);
                binding.recyclerView.setHasFixedSize(false);

                binding.recyclerView.setVisibility(View.VISIBLE);
                binding.inflate.setVisibility(View.GONE);
            }else{
                binding.recyclerView.setVisibility(View.GONE);
                binding.inflate.setVisibility(View.VISIBLE);
                noDataFoundLayout(context, binding.inflate);
            }
        } else {
            binding.recyclerView.setVisibility(View.GONE);
            binding.inflate.setVisibility(View.VISIBLE);
            noDataFoundLayout(context, binding.inflate);
        }
        dialog.dismiss();
    }

    public void filterData(PendingCountEntity pendingCountEntity){
        if(pendingCountEntity.getPendingAtReq()>0 && SPHelper.getBooleanSP(context, getString(R.string.requisition))){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtReq());
            pendingCountDetailsEntity.setModuleName(getString(R.string.requistion));
            pendingCountDetailsEntity.setType(getString(R.string.requistion));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtIncep()>0 && Utils.isEnabled(context, Utils.MODULES.INCP)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtIncep());
            pendingCountDetailsEntity.setModuleName(getString(R.string.inception_module));
            pendingCountDetailsEntity.setType(getString(R.string.inception_module));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtPD()>0){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtPD());
            pendingCountDetailsEntity.setModuleName(SPHelper.getSP(context, "estimationLabel"));
            pendingCountDetailsEntity.setType("ESTIMATIONS");
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtASN()>0){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtASN());
            pendingCountDetailsEntity.setModuleName(SPHelper.getSP(context, "udAsnLabel"));
            pendingCountDetailsEntity.setType(getString(R.string.gos_type));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtIWA()>0 && Utils.isEnabled(context, Utils.MODULES.UDASN)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtIWA());
            pendingCountDetailsEntity.setModuleName(SPHelper.getSP(context, "adminSanctionLabel"));
            pendingCountDetailsEntity.setType(getString(R.string.admin_sanction_type));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtTSN()>0 && Utils.isEnabled(context, Utils.MODULES.TSN)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtTSN());
            pendingCountDetailsEntity.setModuleName(SPHelper.getSP(context, "technicalSanctionLabel"));
            pendingCountDetailsEntity.setType(getString(R.string.technical_sanction_type));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtNIT()>0 && Utils.isEnabled(context, Utils.MODULES.NIT)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtNIT());
            pendingCountDetailsEntity.setModuleName(getString(R.string.nit));
            pendingCountDetailsEntity.setType(getString(R.string.nit));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }

        if(pendingCountEntity.getPendingAtTES()>0 && Utils.isEnabled(context, Utils.MODULES.TES)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtTES());
            pendingCountDetailsEntity.setModuleName(getString(R.string.technical_evaluation_statement));
            pendingCountDetailsEntity.setType(Utils.MODULES.TES.toString());
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtFB()>0){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtFB());
            pendingCountDetailsEntity.setModuleName("Financial Bidding");
            pendingCountDetailsEntity.setType("FINANCIAL_BIDDING");
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtNomination()>0){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtNomination());
            pendingCountDetailsEntity.setModuleName(getString(R.string.nomination));
            pendingCountDetailsEntity.setType(getString(R.string.nomination_type));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getReadyForLoa()>0){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getReadyForLoa());
            pendingCountDetailsEntity.setModuleName(getString(R.string.ready_for_loa));
            pendingCountDetailsEntity.setType(getString(R.string.ready_for_loa_type));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtLOA()>0&& Utils.isEnabled(context, Utils.MODULES.LOA)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtLOA());
            pendingCountDetailsEntity.setModuleName(Utils.MODULES.LOA.toString());
            pendingCountDetailsEntity.setType(Utils.MODULES.LOA.toString());
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtWO()>0&& Utils.isEnabled(context, Utils.MODULES.WO)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtWO());
            pendingCountDetailsEntity.setModuleName(getString(R.string.work_order));
            pendingCountDetailsEntity.setType(getString(R.string.wo_type));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getMbRecordings()>0){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getMbRecordings());
            pendingCountDetailsEntity.setModuleName(getString(R.string.mb_records));
            pendingCountDetailsEntity.setType(getString(R.string.mbrecord_type));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getBills()>0&& Utils.isEnabled(context, Utils.MODULES.BILLS)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getBills());
            pendingCountDetailsEntity.setModuleName(getString(R.string.bills));
            pendingCountDetailsEntity.setType(Utils.MODULES.BILLS.toString());
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getDprs()>0&& Utils.isEnabled(context, Utils.MODULES.DPR)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getDprs());
            pendingCountDetailsEntity.setModuleName(SPHelper.getSP(context, "dprLabel"));
            pendingCountDetailsEntity.setType("DPRS");
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getEoats()>0 && Utils.isEnabled(context, Utils.MODULES.EOAT)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getEoats());
            pendingCountDetailsEntity.setModuleName(SPHelper.getSP(context, "eoatLabel"));
            pendingCountDetailsEntity.setType("EOATS");
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getQcInspections()>0 && Utils.isEnabled(context, Utils.MODULES.QC_INSPECTION)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getQcInspections());
            pendingCountDetailsEntity.setModuleName(getString(R.string.qc_inspection));
            pendingCountDetailsEntity.setType("QC_INSPECTIONS");
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }

        if(pendingCountEntity.getSupplimentary()>0){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getSupplimentary());
            pendingCountDetailsEntity.setModuleName(SPHelper.getSP(context, "supplementaryLabel"));
            pendingCountDetailsEntity.setType(getString(R.string.supplementary_type));
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtSd()>0 && Utils.isEnabled(context, Utils.MODULES.SD)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtSd());
            pendingCountDetailsEntity.setModuleName(Utils.MODULES.SD.name());
            pendingCountDetailsEntity.setType(Utils.MODULES.SD.name());
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
        if(pendingCountEntity.getPendingAtGeneralApproval()>0 && Utils.isEnabled(context, Utils.MODULES.GEN)){
            PendingCountDetailsEntity pendingCountDetailsEntity=new PendingCountDetailsEntity();
            pendingCountDetailsEntity.setCount(pendingCountEntity.getPendingAtGeneralApproval());
            pendingCountDetailsEntity.setModuleName(getString(R.string.general_approval_flow));
            pendingCountDetailsEntity.setType(Utils.MODULES.GEN.name());
            pendingCountDetailsEntityList.add(pendingCountDetailsEntity);
        }
    }

    @Override
    public void onItemClick(PendingCountDetailsEntity pendingCountDetailsEntity) {

    }
}
