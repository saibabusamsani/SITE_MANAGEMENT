package com.leadwinner.gpms_upsida.dao.entity;

import java.io.Serializable;

/**
 * Created by office999 on 4/08/2016.
 */
public class MBookAnalyticsEntity implements Serializable {
    private int submitted;
    private int verified;
    private int approved;

    public int getSubmitted() {
        return submitted;
    }

    public int getVerified() {
        return verified;
    }

    public int getApproved() {
        return approved;
    }

    @Override
    public String toString() {
        return "MBookAnalyticsEntity{" +
                "submitted=" + submitted +
                ", verified=" + verified +
                ", approved=" + approved +
                '}';
    }
}
