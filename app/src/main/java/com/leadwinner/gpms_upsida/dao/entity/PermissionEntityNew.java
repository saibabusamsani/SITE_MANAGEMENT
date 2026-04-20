package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Lopamudra on 5/02/2018.
 */

public class PermissionEntityNew implements Comparable< PermissionEntityNew > {
    private String
            permission,
            title;

    public int getPermissionOrder() {
        return permissionOrder;
    }

    public void setPermissionOrder(int permissionOrder) {
        this.permissionOrder = permissionOrder;
    }

    private int permissionOrder;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String description;

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    private String moduleName;

    public String getPermission() {
        return permission;
    }

    public void setPermission(String permission) {
        this.permission = permission;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "PermissionEntityNew{" +
                "permission='" + permission + '\'' +
                ", title='" + title + '\'' +
                '}';
    }


    @Override
    public int compareTo(PermissionEntityNew permissionEntityNew) {
        if (this.getPermissionOrder()>permissionEntityNew.getPermissionOrder()) {
            return 1;
        }
        else if (this.getPermissionOrder() <  permissionEntityNew.getPermissionOrder()) {
            return -1;
        }
        else {
            return 0;
        }
    }
}
