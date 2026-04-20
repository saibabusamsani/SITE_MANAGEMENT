package com.leadwinner.gpms_upsida.dao.entity;

public class PendingCountDetailsEntity {
    private int count;
    private String moduleName;
    private String Type;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }
}
