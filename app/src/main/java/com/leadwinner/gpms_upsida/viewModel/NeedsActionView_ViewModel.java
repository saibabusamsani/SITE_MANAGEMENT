package com.leadwinner.gpms_upsida.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ResponseFormatEntity;
import com.leadwinner.gpms_upsida.repository.RepositoryService;

public class NeedsActionView_ViewModel extends ViewModel {
    private RepositoryService repositoryService;
    public NeedsActionView_ViewModel() {
        if (repositoryService == null) {
            repositoryService = new RepositoryService();
        }
    }
    public void fetchPendingCountDetailsListApi(MobileRequestEntity mobileRequestEntity) {
        repositoryService.getPendingCountDetailsListApi(mobileRequestEntity);
    }


    public LiveData<ResponseFormatEntity> getPendingCountDetailsListResponseFormatLiveData() {
        LiveData<ResponseFormatEntity> listMutableLiveData = repositoryService.getPendingCountDetailsListViewMutableLiveData();
        return listMutableLiveData;
    }
}
