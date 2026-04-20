package com.leadwinner.gpms_upsida.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ResponseFormatEntity;
import com.leadwinner.gpms_upsida.repository.RepositoryService;

public class NeedsActionViewModel extends ViewModel {
    private RepositoryService repositoryService;
    public NeedsActionViewModel() {
        if (repositoryService == null) {
            repositoryService = new RepositoryService();
        }
    }
    public void fetchPendingCountApi(MobileRequestEntity mobileRequestEntity) {
        repositoryService.getPendingCountApi(mobileRequestEntity);
    }


    public LiveData<ResponseFormatEntity> getPendingCountResponseFormatLiveData() {
        LiveData<ResponseFormatEntity> listMutableLiveData = repositoryService.getPendingCountDataViewMutableLiveData();
        return listMutableLiveData;
    }

}
