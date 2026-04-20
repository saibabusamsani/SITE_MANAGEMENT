package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 6/20/2017.
 */
public class PaginationEntity {

    private int totalRecords;

    private List<WorksListEntity> results;

    private int offset;

    private int pageSize;

    public int getTotalRecords() {
        return totalRecords;
    }

    public List<WorksListEntity> getResults() {
        return results;
    }

    public int getOffset() {
        return offset;
    }

    public int getPageSize() {
        return pageSize;
    }

    @Override
    public String toString() {
        return "PaginationEntity{" +
                "totalRecords=" + totalRecords +
                ", results=" + results +
                ", offset=" + offset +
                ", pageSize=" + pageSize +
                '}';
    }
}
