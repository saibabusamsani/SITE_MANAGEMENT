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
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.NeedsActionViewAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PendingCountFullDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.ResponseFormatEntity;
import com.leadwinner.gpms_upsida.databinding.BindinglistBinding;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.viewModel.NeedsActionView_ViewModel;

import java.util.ArrayList;
import java.util.List;

public class NeedsActionViewFragment extends Fragment {

    private final int pageSize = 25;
    int firstVisibleItemPosition;
    private NeedsActionView_ViewModel needsActionView_viewModel;
    private Context context;
    private BindinglistBinding binding;
    private NeedsActionViewAdapter adapter;
    private ProgressDialog dialog;
    private String type;
    private String moduleName;
    private int offset = 1;
    private boolean loading = true;
    private LinearLayoutManager linearLayoutManager;
    private boolean endOfPage = true;
    private boolean isRefresh = false;
    private MobileRequestEntity mobileRequestEntity;
    private List<PendingCountFullDetailsEntity> pendingCountFullDetailsPaginationEntityList = new ArrayList<>();

    public NeedsActionViewFragment(String type, String moduleName) {
        this.type = type;
        this.moduleName = moduleName;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.bindinglist, container, false);
        context = getContext();
        needsActionView_viewModel = new ViewModelProvider(this).get(NeedsActionView_ViewModel.class);
        linearLayoutManager = new LinearLayoutManager(context);

        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            setAdapterData();
            getData();
        } else {
            binding.recyclerView.setVisibility(View.GONE);
            binding.inflate.setVisibility(View.VISIBLE);
            noInternetConnectionLayout(context, binding.inflate);
        }

        ((MainActivity) context).setToolbarTitle(moduleName);

        binding.refreshLayout.setOnRefreshListener(() -> {
                    if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
                        pendingCountFullDetailsPaginationEntityList.clear();
                        getData();
                        endOfPage = true;
                        isRefresh = true;
                        offset = 1;
                        mobileRequestEntity.setOffset(offset);
                        if (adapter == null) {
                            setAdapterData();
                        }
                    } else {
                        binding.recyclerView.setVisibility(View.GONE);
                        binding.inflate.setVisibility(View.VISIBLE);
                        noInternetConnectionLayout(context, binding.inflate);
                    }


                    binding.refreshLayout.setRefreshing(false);
                    Toast.makeText(context.getApplicationContext(), "Successfully Refreshed ", Toast.LENGTH_SHORT).show();
                }
        );
        binding.recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                int totalItemCount = linearLayoutManager.getItemCount();
                firstVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();

//                if(firstVisibleItemPosition>30){
//                    toTop.setVisibility(View.VISIBLE);
//                }else {
//                    toTop.setVisibility(View.GONE);
//                }
                if (!loading) {
                    if ((totalItemCount - 2) == (firstVisibleItemPosition)) {
                        if (endOfPage) {
                            offset++;
                            mobileRequestEntity.setOffset(offset);
                            needsActionView_viewModel.fetchPendingCountDetailsListApi(mobileRequestEntity);
                            dialog = ProgressDialog.show(getContext(), "", "Please Wait");
                            loading = true;
                        }
                    }
                }
            }
        });

        return binding.getRoot();
    }

    public void getData() {
        dialog = ProgressDialog.show(getContext(), "", "Please Wait");
        mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWorkStage(type);
        mobileRequestEntity.setPageSize(pageSize);
        mobileRequestEntity.setOffset(offset);
        if (mobileRequestEntity.isSuperAdmin() || mobileRequestEntity.isAdmin()) {
            mobileRequestEntity.setReceiver(null);

        } else {
            mobileRequestEntity.setReceiver(mobileRequestEntity.getEmployeeDesignationId());

        }
        needsActionView_viewModel.fetchPendingCountDetailsListApi(mobileRequestEntity);
        needsActionView_viewModel.getPendingCountDetailsListResponseFormatLiveData().observe(getViewLifecycleOwner(), responseFormatEntity -> {
            dialog.dismiss();
            if (isRefresh) {
                binding.refreshLayout.setRefreshing(false);
                Toast.makeText(getContext().getApplicationContext(), "Successfully Refreshed ", Toast.LENGTH_SHORT).show();
            }
            isRefresh = false;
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
                updateUi(responseFormatEntity.getPendingCountFullDetailsEntityList());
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

    private void updateUi(List<PendingCountFullDetailsEntity> pendingCountFullDetailsEntityList) {
        dialog.dismiss();
        int entitySize;
        if (pendingCountFullDetailsEntityList != null) {
            dialog.dismiss();
            pendingCountFullDetailsPaginationEntityList.addAll(pendingCountFullDetailsEntityList);
            entitySize = pendingCountFullDetailsEntityList.size();

        } else {
            entitySize = 0;
        }
        if (pendingCountFullDetailsPaginationEntityList != null &&
                pendingCountFullDetailsPaginationEntityList.size() != 0) {

            if (adapter != null) {
                adapter.addData(pendingCountFullDetailsPaginationEntityList);
            }
            binding.recyclerView.setVisibility(View.VISIBLE);
            binding.inflate.setVisibility(View.GONE);
            if (entitySize < pageSize) {
                endOfPage = false;
            } else {
                endOfPage = true;
            }
            loading = false;

        } else {
            binding.recyclerView.setVisibility(View.GONE);
            binding.inflate.setVisibility(View.VISIBLE);
            noDataFoundLayout(context, binding.inflate);
        }
        dialog.dismiss();
    }

    private void setAdapterData() {
        adapter = new NeedsActionViewAdapter();
        binding.recyclerView.setLayoutManager(linearLayoutManager);
        binding.recyclerView.setAdapter(adapter);
        binding.recyclerView.setHasFixedSize(false);
        Utils.showRecyclerViewListItemsDetails(context, binding.recyclerView);
    }

}
