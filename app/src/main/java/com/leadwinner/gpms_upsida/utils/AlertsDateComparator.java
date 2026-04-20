package com.leadwinner.gpms_upsida.utils;

import com.leadwinner.gpms_upsida.dao.entity.AlertsEntity;

import java.util.Comparator;

/**
 * Created by office999 on 14/10/2016.
 */
public class AlertsDateComparator implements Comparator<AlertsEntity> {

    @Override
    public int compare(AlertsEntity lhs, AlertsEntity rhs) {
        return (rhs.getCreatedAt().compareTo(lhs.getCreatedAt()));
    }
}
