package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Lopamudra on 19/01/2017.
 */
public class ULBAnalyticsSecondEntity implements Serializable {

    private List<WorksAndMBookInfoAnalyticsEntity> worksAndMbInfo;


    public List<WorksAndMBookInfoAnalyticsEntity> getWorksAndMbInfo() {
        return worksAndMbInfo;
    }

    @Override
    public String toString() {
        return "ULBAnalyticsSecondEntity{" +
                "worksAndMbInfo=" + worksAndMbInfo +
                '}';
    }
}
