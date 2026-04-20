package com.leadwinner.gpms_upsida.utils;

/**
 * Created by office999 on 21/04/2016.
 */
public class Validation {
    private static final int quantityMinimum = 1;
    private static boolean flag;

    public static boolean isValidQuantity(String str) {
        flag = false;
        if (str.startsWith(".")) {
            int quantityMinimumDecimal = 2;
            flag = !(str.length() == 0 || str.trim().length() < quantityMinimumDecimal);
        } else {
            flag = !(str.length() == 0 || str.trim().length() < quantityMinimum);
        }
        return flag;
    }

    public static boolean isValidText(String str) {
        flag = false;
        flag = !(str.length() == 0 || str.trim().length() < quantityMinimum);
        return flag;
    }
}
