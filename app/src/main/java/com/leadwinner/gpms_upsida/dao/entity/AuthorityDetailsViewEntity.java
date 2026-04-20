package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Administrator on 9/25/2017.
 */

public class AuthorityDetailsViewEntity {

    private int status;

    private AuthorityDetailsEntity response;

    public AuthorityDetailsEntity getResponse() {
        return response;
    }

    @Override
    public String toString() {
        return "AuthorityDetailsViewEntity{" +
                "status=" + status +
                ", response=" + response +
                '}';
    }
}
