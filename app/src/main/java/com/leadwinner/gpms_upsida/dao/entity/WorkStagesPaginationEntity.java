package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 6/20/2017.
 */
public class WorkStagesPaginationEntity {

    private int totalRecords;

    private List<WorkStagesListEntity> results;

    private int offset;

    private int pageSize;

    public int getTotalRecords() {
        return totalRecords;
    }

    public List<WorkStagesListEntity> getResults() {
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
        return "WorkStagesPaginationEntity{" +
                "totalRecords=" + totalRecords +
                ", results=" + results +
                ", offset=" + offset +
                ", pageSize=" + pageSize +
                '}';
    }
}
