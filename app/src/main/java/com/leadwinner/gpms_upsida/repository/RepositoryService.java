package com.leadwinner.gpms_upsida.repository;


import static com.leadwinner.gpms_upsida.utils.Utils.ENDPOINT;
import static com.leadwinner.gpms_upsida.utils.Utils.FAILURE;
import static com.leadwinner.gpms_upsida.utils.Utils.INTERNAL_SERVER_ERROR;
import static com.leadwinner.gpms_upsida.utils.Utils.OK;
import static com.leadwinner.gpms_upsida.utils.Utils.UNAUTHORISED;
import static com.leadwinner.gpms_upsida.utils.Utils.UNKNOWN;

import androidx.lifecycle.MutableLiveData;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.PendingCountEntity;
import com.leadwinner.gpms_upsida.dao.entity.PendingCountFullDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.ResponseFormatEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.singleLiveEvent.SingleLiveEvent;

import java.util.List;
import java.util.Objects;

public class RepositoryService {
    private final APIService apiService;


    private ResponseFormatEntity responseFormatEntity;
    private SingleLiveEvent<ResponseFormatEntity> pendingCountResponseFormatLiveData;
    private SingleLiveEvent<ResponseFormatEntity> pendingCountFullDetailsResponseFormatLiveData;


    private PendingCountEntity pendingCountEntity;
    private List<PendingCountFullDetailsEntity> pendingCountFullDetailsEntityList;

    public RepositoryService() {
        apiService = ApiUtils.getAPIService();
        responseFormatEntity=new ResponseFormatEntity();
        pendingCountResponseFormatLiveData = new SingleLiveEvent<>();
        pendingCountFullDetailsResponseFormatLiveData = new SingleLiveEvent<>();
    }

//
//    public void getECaseListApi(Integer offset, Integer pageSize, String searchValue, String caseStatus, boolean isSearch) {
//        apiService.getECaseList(offset, pageSize, "",caseStatus).enqueue(new Callback<JsonElement>() {
//            @Override
//            public void onResponse(@NonNull Call<JsonElement> call, @NonNull Response<JsonElement> response) {
//                switch (response.code()) {
//                    case OK:
//                        // Handle a successful response
//                        JsonObject object = Objects.requireNonNull(response.body()).getAsJsonObject();
//                        caseListEntities= new Gson().fromJson(object.get("response").getAsJsonObject().get("content").getAsJsonArray(),
//                                new TypeToken<List<CaseListEntity>>() {
//                                }.getType());
//                        responseFormatEntity.setCode(OK);
//                        responseFormatEntity.setCaseListEntities(caseListEntities);
//                        if (isSearch) {
//                            eCaseListSearchResponseFormatLiveData.setValue(responseFormatEntity);
//                        } else {
//                            eCaseListResponseFormatLiveData.setValue(responseFormatEntity);
//                        }
//                        break;
//
//                    case UNAUTHORISED:
//                        responseFormatEntity.setCode(UNAUTHORISED);
//                        if (isSearch) {
//                            eCaseListSearchResponseFormatLiveData.setValue(responseFormatEntity);
//                        } else {
//                            eCaseListResponseFormatLiveData.setValue(responseFormatEntity);
//                        }
//                    case ENDPOINT:
//                    case INTERNAL_SERVER_ERROR:
//                        responseFormatEntity.setCode(INTERNAL_SERVER_ERROR);
//                        if (isSearch) {
//                            eCaseListSearchResponseFormatLiveData.setValue(responseFormatEntity);
//                        } else {
//                            eCaseListResponseFormatLiveData.setValue(responseFormatEntity);
//                        }
//                        break;
//                    // Add more cases if needed for other response codes
//
//                    default:
//                        // Handle any other cases here
//                        responseFormatEntity.setCode(UNKNOWN);
//                        if (isSearch) {
//                            eCaseListSearchResponseFormatLiveData.setValue(responseFormatEntity);
//                        } else {
//                            eCaseListResponseFormatLiveData.setValue(responseFormatEntity);
//                        }
//                        break;
//                }
//
//            }
//
//            @Override
//            public void onFailure(@NonNull Call<JsonElement> call, @NonNull Throwable t) {
//                responseFormatEntity.setCode(FAILURE);
//                if (isSearch) {
//                    eCaseListSearchResponseFormatLiveData.setValue(responseFormatEntity);
//                } else {
//                    eCaseListResponseFormatLiveData.setValue(responseFormatEntity);
//                }
//                t.printStackTrace();
//            }
//        });
//    }
//    public MutableLiveData<ResponseFormatEntity> getECaseListResponseFormatLiveData() {
//        return eCaseListResponseFormatLiveData;
//    }
//
//    public MutableLiveData<ResponseFormatEntity> getSearchECaseListResponseFormatLiveData() {
//        return eCaseListSearchResponseFormatLiveData;
//    }
    public void getPendingCountDetailsListApi(MobileRequestEntity mobileRequestEntity) {
        apiService.getPendingCountDetails(mobileRequestEntity).enqueue(new retrofit2.Callback<JsonElement>() {
            @Override
            public void onResponse(retrofit2.Call<JsonElement> call, retrofit2.Response<JsonElement> response) {
                responseFormatEntity.setResponseCode(response.code());
                switch (response.code()) {
                    case OK:
                        // Handle a successful response
                        //  progressListViewEntities = Objects.requireNonNull(response.body());
                        responseFormatEntity.setCode(OK);
                        JsonObject jsonObject = Objects.requireNonNull(response.body()).getAsJsonObject();
                        pendingCountFullDetailsEntityList = new Gson().fromJson(jsonObject.get("response").getAsJsonObject().get("results").getAsJsonArray(), new TypeToken<List<PendingCountFullDetailsEntity>>() {
                        }.getType());
                        responseFormatEntity.setPendingCountFullDetailsEntityList(pendingCountFullDetailsEntityList);
                        pendingCountFullDetailsResponseFormatLiveData.setValue(responseFormatEntity);
                        break;
                    case UNAUTHORISED:
                        responseFormatEntity.setCode(UNAUTHORISED);
                        pendingCountFullDetailsResponseFormatLiveData.setValue(responseFormatEntity);
                        break;
                    case ENDPOINT:
                    case INTERNAL_SERVER_ERROR:
                        responseFormatEntity.setCode(INTERNAL_SERVER_ERROR);
                        pendingCountFullDetailsResponseFormatLiveData.setValue(responseFormatEntity);
                        break;
                    // Add more cases if needed for other response codes

                    default:
                        // Handle any other cases here
                        responseFormatEntity.setCode(UNKNOWN);
                        pendingCountFullDetailsResponseFormatLiveData.setValue(responseFormatEntity);
                        break;
                }

            }

            @Override
            public void onFailure(retrofit2.Call<JsonElement> call, Throwable t) {
                responseFormatEntity.setCode(FAILURE);
                pendingCountFullDetailsResponseFormatLiveData.setValue(responseFormatEntity);
            }


        });


    }

    public MutableLiveData<ResponseFormatEntity> getPendingCountDetailsListViewMutableLiveData() {
        return pendingCountFullDetailsResponseFormatLiveData;
    }
    public void getPendingCountApi(MobileRequestEntity mobileRequestEntity) {
        apiService.getPendingCount(mobileRequestEntity).enqueue(new retrofit2.Callback<JsonElement>() {
            @Override
            public void onResponse(retrofit2.Call<JsonElement> call, retrofit2.Response<JsonElement> response) {
                responseFormatEntity.setResponseCode(response.code());
                switch (response.code()) {
                    case OK:
                        // Handle a successful response
                        //  progressListViewEntities = Objects.requireNonNull(response.body());
                        responseFormatEntity.setCode(OK);
                        JsonObject jsonObject = Objects.requireNonNull(response.body()).getAsJsonObject();
                        pendingCountEntity = new Gson().fromJson(jsonObject.get("response").getAsJsonObject(), new TypeToken<PendingCountEntity>() {
                        }.getType());
                        responseFormatEntity.setPendingCountEntity(pendingCountEntity);
                        pendingCountResponseFormatLiveData.setValue(responseFormatEntity);
                        break;
                    case UNAUTHORISED:
                        responseFormatEntity.setCode(UNAUTHORISED);
                        pendingCountResponseFormatLiveData.setValue(responseFormatEntity);
                        break;
                    case ENDPOINT:
                    case INTERNAL_SERVER_ERROR:
                        responseFormatEntity.setCode(INTERNAL_SERVER_ERROR);
                        pendingCountResponseFormatLiveData.setValue(responseFormatEntity);
                        break;
                    // Add more cases if needed for other response codes

                    default:
                        // Handle any other cases here
                        responseFormatEntity.setCode(UNKNOWN);
                        pendingCountResponseFormatLiveData.setValue(responseFormatEntity);
                        break;
                }

            }

            @Override
            public void onFailure(retrofit2.Call<JsonElement> call, Throwable t) {
                responseFormatEntity.setCode(FAILURE);
                pendingCountResponseFormatLiveData.setValue(responseFormatEntity);
            }


        });


    }

    public MutableLiveData<ResponseFormatEntity> getPendingCountDataViewMutableLiveData() {
        return pendingCountResponseFormatLiveData;
    }
}
