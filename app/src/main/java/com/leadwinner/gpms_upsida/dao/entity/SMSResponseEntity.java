package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 8/26/2016.
 */
public class SMSResponseEntity {
    private List<SMSInboxEntity> inbox;
    private List<SMSEntity> sent;


    public List<SMSInboxEntity> getInbox() {
        return inbox;
    }

    public List<SMSEntity> getSent() {
        return sent;
    }

    @Override
    public String toString() {
        return "SMSResponseEntity{" +
                "inbox=" + inbox +
                ", sent=" + sent +
                '}';
    }
}
