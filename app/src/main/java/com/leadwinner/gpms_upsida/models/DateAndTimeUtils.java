package com.leadwinner.gpms_upsida.models;

import android.util.Log;

import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateAndTimeUtils
{
    /**
     * Gets status history formatted date.
     *
     * @param date the date
     * @return the status history formatted date
     */
    public static String getStatusHistoryFormattedDate(Date date) {
        SimpleDateFormat formater = new SimpleDateFormat("dd MMM yyyy",
                Locale.getDefault());
        String dateStr = null;
        if (date != null) {
            dateStr = formater.format(date);
        }
        return dateStr;
    }
    /**
     * Gets formatted date for.
     *
     * @param date the date
     * @return the formatted date for
     */
    public static Date getFormattedDateFor(String date) {
        SimpleDateFormat formater = new SimpleDateFormat("dd MMM yyyy",
                Locale.getDefault());
        Date dateStr = null;
        if (date != null) {
            try {
                dateStr = formater.parse(date);
            } catch (ParseException e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        return dateStr;
    }
    /**
     * Gets formatted date from long to date.
     *
     * @param date the date
     * @return the formatted date from long to date
     */
    public static Date getFormattedDateFromLongToDate(long date) {
        SimpleDateFormat formater = new SimpleDateFormat("dd MMM yyyy",
                Locale.getDefault());
        Date dateStr = null;
        if (date !=0) {
            try {
                dateStr = formater.parse(formater.format(date));
            } catch (ParseException e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        return dateStr;
    }
    public static Date getFormattedDateFromLongToDate(long date,String format) {
        SimpleDateFormat formater = new SimpleDateFormat(format,
                Locale.getDefault());
        Date dateStr = null;
        if (date !=0) {
            try {
                dateStr = formater.parse(formater.format(date));
            } catch (ParseException e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        return dateStr;
    }
    /**
     * Gets total date formatted.
     *
     * @param date the date
     * @return the total date formatted
     */
    public static String getTotalDateFormatted(Long date) {
        String dateStr = null;
        SimpleDateFormat formater = new SimpleDateFormat("dd MMM yyyy-hh:mm a", Locale.getDefault());


        if (date != 0) {
            dateStr = formater.format(date);
        } else {
            dateStr = "-";
        }
        return dateStr;
    }
    /**
     * Gets formatted time.
     *
     * @param date the date
     * @return the formatted time
     */
    public static String getFormattedTime(Long date) {
        SimpleDateFormat formater = new SimpleDateFormat("hh:mm a",
                Locale.getDefault());
        String dateStr = null;
        if (date != null) {
            dateStr = formater.format(date);
        }
        return dateStr;
    }
    /**
     * Gets db string to date.
     *
     * @param dateStr the date str
     * @return the db string to date
     */
    public static Date getDBStringToDate(String dateStr) {
        String formatType = "yyyy-MM-dd hh:mm:ss a";
        Date date = null;
        if (dateStr != null) {
            try {
                date = new SimpleDateFormat(formatType).parse(dateStr);
            } catch (ParseException e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        return date;
    }
    /**
     * Gets formatted date time.
     *
     * @param date the date
     * @return the formatted date time
     */
    public static String getFormattedDateTime(Date date) {
        SimpleDateFormat formater = new SimpleDateFormat("d MMM yyyy, hh:mm:ss a",
                Locale.getDefault());
        String dateStr = null;
        if (date != null) {
            dateStr = formater.format(date);
        }
        return dateStr;
    }
    /**
     * Gets formatted date time without seconds.
     *
     * @param date the date
     * @return the formatted date time without seconds
     */
    public static String getFormattedDateTimeWithoutSeconds(Date date) {
        SimpleDateFormat formater = new SimpleDateFormat("d MMM yyyy, hh:mm a",
                Locale.getDefault());
        String dateStr = null;
        if (date != null) {
            dateStr = formater.format(date);
        }
        return dateStr;
    }
    /**
     * Gets formatted date time for qc inspection.
     *
     * @param date the date
     * @return the formatted date time for qc inspection
     */
    public static String getFormattedDateTimeForQcInspection(double date) {
        SimpleDateFormat formater = new SimpleDateFormat("d MMM yyyy, hh:mm:ss a",
                Locale.getDefault());
        String dateStr = null;
        if (date != 0) {
            dateStr = formater.format(date);
        }
        return dateStr;
    }
    /**
     * Gets formatted date time for.
     *
     * @param date the date
     * @return the formatted date time for
     */
    public static Date getFormattedDateTimeFor(String date) {
        SimpleDateFormat formater = new SimpleDateFormat("d MMM yyyy, hh:mm:ss a",
                Locale.getDefault());
        Date dateStr = null;
        if (date != null) {
            try {
                dateStr = formater.parse(date);
            } catch (ParseException e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        return dateStr;
    }
}
