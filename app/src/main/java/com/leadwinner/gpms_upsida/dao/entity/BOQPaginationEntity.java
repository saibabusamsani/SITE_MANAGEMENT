package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Administrator on 12/15/2017.
 */

public class BOQPaginationEntity implements Serializable {

    private int totalRecords;

    private List<BOQListEntity> results;

    private String mapResults;

    private int offset;

    private int pageSize;

    public int getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(int totalRecords) {
        this.totalRecords = totalRecords;
    }

    public List<BOQListEntity> getResults() {
        return results;
    }

    public void setResults(List<BOQListEntity> results) {
        this.results = results;
    }

    public String getMapResults() {
        return mapResults;
    }

    public void setMapResults(String mapResults) {
        this.mapResults = mapResults;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    @Override
    public String toString() {
        return "BOQEntity{" +
                "totalRecords=" + totalRecords +
                ", results=" + results +
                ", mapResults='" + mapResults + '\'' +
                ", offset=" + offset +
                ", pageSize=" + pageSize +
                '}';
    }
}
