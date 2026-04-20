package com.leadwinner.gpms_upsida.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.leadwinner.gpms_upsida.dao.AdhocMBookRecordingNew;
import com.leadwinner.gpms_upsida.dao.Checklist;
import com.leadwinner.gpms_upsida.dao.FieldReport;
import com.leadwinner.gpms_upsida.dao.FieldReportImages;
import com.leadwinner.gpms_upsida.dao.InceptionImages;
import com.leadwinner.gpms_upsida.dao.MBookRecordingNew;
import com.leadwinner.gpms_upsida.dao.MilestoneInspection;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingNew;
import com.leadwinner.gpms_upsida.dao.QCInspection;
import com.leadwinner.gpms_upsida.dao.SMS;
import com.leadwinner.gpms_upsida.dao.UnapprovedBOQ;
import com.leadwinner.gpms_upsida.dao.Ward;

/**
 * Created by office999 on 13/05/2016.
 */
public class OperationsProvider extends ContentProvider {
    public static final String AUTHORITY = "com.leadwinner.gpms_upsida.provider.OperationsProvider";

    public static final Uri CONTENT_URI_CHECKLIST = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    Checklist.TABLE_NAME);

    public static final Uri CONTENT_URI_MILESTONE_INSPECTION = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    MilestoneInspection.TABLE_NAME);

    public static final Uri CONTENT_URI_SMS = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    SMS.TABLE_NAME);


    public static final Uri CONTENT_URI_WARD = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    Ward.TABLE_NAME);

    public static final Uri CONTENT_URI_QC_INSPECTION = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    QCInspection.TABLE_NAME);

    public static final Uri CONTENT_URI_UNAPPROVED_BOQ = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    UnapprovedBOQ.TABLE_NAME);


    //for mbook recording new deviations structure
    public static final Uri CONTENT_URI_MBOOK_RECORDING_NEW = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    MBookRecordingNew.TABLE_NAME);
    public static final Uri CONTENT_URI_PARTIAL_MBOOK_RECORDING_NEW = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    PartialMBookRecordingNew.TABLE_NAME);

    //for adhoc mbook recording new deviations structure
    public static final Uri CONTENT_URI_ADHOC_MBOOK_RECORDING_NEW = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    AdhocMBookRecordingNew.TABLE_NAME);

    public static final Uri CONTENT_URI_INCEPTION_IMAGES = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    InceptionImages.TABLE_NAME);
    public static final Uri CONTENT_URI_FR = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    FieldReport.TABLE_NAME);


    public static final Uri CONTENT_URI_FIELD_REPORT_IMAGES = Uri
            .withAppendedPath(Uri.parse("content://" + AUTHORITY),
                    FieldReportImages.TABLE_NAME);

    @Override
    public boolean onCreate() {
        return false;
    }

    @Nullable
    @Override
    public Cursor query(@NonNull Uri uri, @Nullable String[] strings, @Nullable String s, @Nullable String[] strings1, @Nullable String s1) {
        return null;
    }

    @Nullable
    @Override
    public String getType(@NonNull Uri uri) {
        return "";
    }

    @Nullable
    @Override
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override
    public int delete(@NonNull Uri uri, @Nullable String s, @Nullable String[] strings) {
        return 0;
    }

    @Override
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String s, @Nullable String[] strings) {
        return 0;
    }
}
