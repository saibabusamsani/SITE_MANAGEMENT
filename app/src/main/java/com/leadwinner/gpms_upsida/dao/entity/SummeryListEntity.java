package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Administrator on 11/9/2017.
 */

public class SummeryListEntity {

    private String name;

    private String count;

    public String getName() {
        return name;
    }

    public String getCount() {
        return count;
    }

    @Override
    public String toString() {
        return "SummeryListEntity{" +
                "name='" + name + '\'' +
                ", count='" + count + '\'' +
                '}';
    }
}
