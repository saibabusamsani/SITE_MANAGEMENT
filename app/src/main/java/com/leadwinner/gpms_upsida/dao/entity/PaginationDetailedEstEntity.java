package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 21/12/2017.
 */
public class PaginationDetailedEstEntity implements Serializable {

    private int totalRecords;

    private DetailedEstimationsEntity mapResults;

    private List<DetailedEstimationDetailsEntity> results;

    private int offset;

    private boolean isLastPage;

    private int pageSize;

    public int getTotalRecords() {
        return totalRecords;
    }


    public DetailedEstimationsEntity getMapResults() {
        return mapResults;
    }

    public List<DetailedEstimationDetailsEntity> getResults() {
        return results;
    }

    @Override
    public String toString() {
        return "PaginationDetailedEstEntity{" +
                "totalRecords=" + totalRecords +
                ", mapResults=" + mapResults +
                ", results=" + results +
                ", offset=" + offset +
                ", isLastPage=" + isLastPage +
                ", pageSize=" + pageSize +
                '}';
    }
}
