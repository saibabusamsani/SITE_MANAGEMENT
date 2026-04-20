package com.leadwinner.gpms_upsida.dao.entity;

import com.google.gson.annotations.SerializedName;

public class UlbItem {

    @SerializedName("ulbCode")
    private String ulbCode;

    @SerializedName("name")
    private String name;

    public String getUlbCode() {
        return ulbCode;
    }

    public void setUlbCode(String ulbCode) {
        this.ulbCode = ulbCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return
                "UlbItem{" +
                        "ulbCode = '" + ulbCode + '\'' +
                        ",name = '" + name + '\'' +
                        "}";
    }
}