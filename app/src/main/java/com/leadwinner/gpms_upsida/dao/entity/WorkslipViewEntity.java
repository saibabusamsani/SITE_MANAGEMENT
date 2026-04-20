package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

public class WorkslipViewEntity {
    private List<WorkSlipBoqsItem> workSlipBoqs;
    private WorkSlipView workSlipView;

    public List<WorkSlipBoqsItem> getWorkSlipBoqs() {
        return workSlipBoqs;
    }

    public void setWorkSlipBoqs(List<WorkSlipBoqsItem> workSlipBoqs) {
        this.workSlipBoqs = workSlipBoqs;
    }

    public WorkSlipView getWorkSlipView() {
        return workSlipView;
    }

    public void setWorkSlipView(WorkSlipView workSlipView) {
        this.workSlipView = workSlipView;
    }

    @Override
    public String toString() {
        return
                "WorkslipViewEntity{" +
                        "workSlipBoqs = '" + workSlipBoqs + '\'' +
                        ",workSlipView = '" + workSlipView + '\'' +
                        "}";
    }
}