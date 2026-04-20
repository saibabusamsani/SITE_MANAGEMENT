package com.leadwinner.gpms_upsida.dao.entity;

import android.graphics.drawable.Drawable;

/**
 * Created by srinivasv on 12/4/2015.
 */
public class NavigationItem {
    private String title;
    private Drawable resId;
    private int id;
    private String subTitle;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Drawable getResId() {
        return resId;
    }

    public void setResId(Drawable resId) {
        this.resId = resId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSubTitle() {
        return subTitle;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }
}
