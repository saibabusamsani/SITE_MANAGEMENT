package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 20/04/2018.
 */

public class SAChartDataEntity {
    private long dates;

    private int recordings;

    public long getDates() {
        return dates;
    }

    public void setDates(long dates) {
        this.dates = dates;
    }

    public int getRecordings() {
        return recordings;
    }

    public void setRecordings(int recordings) {
        this.recordings = recordings;
    }

    @Override
    public String toString() {
        return "SAChartDataEntity{" +
                "dates=" + dates +
                ", recordings=" + recordings +
                '}';
    }
}
