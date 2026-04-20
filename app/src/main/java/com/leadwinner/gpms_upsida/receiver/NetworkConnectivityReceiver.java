package com.leadwinner.gpms_upsida.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.util.Log;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.dao.MBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.data.GPMSRoomDataBase;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by office999 on 7/07/2016.
 */
public class NetworkConnectivityReceiver extends BroadcastReceiver {
    private String type;
    private Context context;

    public NetworkConnectivityReceiver() {
    }


    public NetworkConnectivityReceiver(String type) {
        this.type = type;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        GPMSRoomDataBase gpmsRoomDataBase = GPMSRoomDataBase.getDatabase(context);
        this.context = context;
        LoginResponseEntity loginDetails = null;
        try {
            loginDetails = Utils.getLoginDetails(context);
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
        }

        if (loginDetails == null) {
            return;
        }

        ConnectivityManager cm =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null &&
                activeNetwork.isConnectedOrConnecting();
        if (isConnected) {
            try {

                if (type != null && type.equals("sync")) {
                    //   new SyncMasterDataTask(context).execute();
                    new DBUtils(context).syncMasterData(0);
                    context.unregisterReceiver(this);
                } else if (type != null && type.equals("sms")) {
                    ((GPMSApplication) context.getApplicationContext()).requestForcedSync();
                    context.unregisterReceiver(this);
                } else {
                    List<String> mbReferenceList = new ArrayList<>();
//                    Cursor cursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_MBOOK_RECORDING_NEW,
//                            new String[]{MBookRecordingNew.MB_REFERENCE_NUMBER}, MBookRecordingNew.READ_STATUS + "=? and " +
//                                    MBookRecordingNew.READ_STATUS_SENT + "=? and " + MBookRecordingNew.EMPLOYEE_ID + "=?",
//                            new String[]{"" + DBUtils.INBOX_READ, "" + DBUtils.SYNC_PENDING, loginDetails.getEmployeeDesignationId()}, null);
                    List<String> list = gpmsRoomDataBase.mBookRecordingRoomDAONew()
                            .getMBReferenceNumber(DBUtils.INBOX_READ, DBUtils.SYNC_PENDING, loginDetails.getEmployeeDesignationId());
                    if (list != null && !list.isEmpty()) {
                        for (String mbReferenceNumber : list) {
                            mbReferenceList.add(mbReferenceNumber);
                        }
                        //  new ChangeReadStatusTask(mbReferenceList, context).execute();
                        // Below code is for sending broadcast to the outbox before the sync for disabling the sync menu option.
                        Intent outBoxIntent = new Intent();
                        outBoxIntent.setAction("OUTBOX_REFRESH");
                        outBoxIntent.putExtra("type", "start");
                        if (context != null) {
                            context.sendBroadcast(outBoxIntent);
                        }
                        Utils.changeReadStatusData(context, new Gson().toJson(mbReferenceList), Utils.ReadStatusType.CHECK_MEASURE);
                    }
                    //  Log.w("ConnectivityReceiver", "Connected");

                    List<String> milestoneList = new ArrayList<>();
//                    Cursor milestoneCursor = context.getContentResolver().query(OperationsProvider.CONTENT_URI_MILESTONES_READ_STATUS,
//                            new String[]{MileStonesReadStatus.MAIN_ID}, MileStonesReadStatus.READ_STATUS + "=? and " +
//                                    MileStonesReadStatus.READ_STATUS_SENT + "=?",
//                            new String[]{"" + DBUtils.INBOX_READ, "" + DBUtils.SYNC_PENDING}, null);
                    List<String> mainIdList = gpmsRoomDataBase.milestoneReadStatusDAORoom()
                            .getMainMileStoneIdList(DBUtils.INBOX_READ, DBUtils.SYNC_PENDING);
                    if (mainIdList != null && !mainIdList.isEmpty()) {
                        for (String mainMileStoneId : mainIdList) {
                            milestoneList.add(mainMileStoneId);
                        }
                        //new ChangeMilestoneReadStatusTask(milestoneList, context).execute();
                        // Below code is for sending broadcast to the outbox before the sync for disabling the sync menu option.
                        Intent outBoxIntent = new Intent();
                        outBoxIntent.setAction("OUTBOX_REFRESH");
                        outBoxIntent.putExtra("type", "start");
                        if (context != null) {
                            context.sendBroadcast(outBoxIntent);
                        }
                        Utils.changeReadStatusData(context, new Gson().toJson(milestoneList), Utils.ReadStatusType.MILESTONE);
                    }
                    // Log.w("milestoneListnet",milestoneList.toString());
                    // Log.w("ConnectivityReceiver", "Connected");


                }
            } catch (Exception e) {

            }
        }
    }

    private class ChangeReadStatusTask extends AsyncTask<Void, Void, Void> {

        private final List<String> mbReferenceList;
        private final HttpHelper netHelper;

        public ChangeReadStatusTask(List<String> mbReferenceList, Context context) {
            this.mbReferenceList = mbReferenceList;
            netHelper = new HttpHelper(context);
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();

            // Below code is for sending broadcast to the outbox before the sync for disabling the sync menu option.
            Intent outBoxIntent = new Intent();
            outBoxIntent.setAction("OUTBOX_REFRESH");
            outBoxIntent.putExtra("type", "start");
            if (context != null) {
                context.sendBroadcast(outBoxIntent);
            }
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                // Log.w("ConnectivityReceiver", mbReferenceList.toString());
                netHelper.changeInboxReadStatus(mbReferenceList);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);

            // Below code is for sending broadcast to the outbox after the sync for refreshing the page.
            Intent outBoxIntent = new Intent();
            outBoxIntent.setAction("OUTBOX_REFRESH");
            outBoxIntent.putExtra("type", "end");
            if (context != null) {
                context.sendBroadcast(outBoxIntent);
            }
            for (String mblist : mbReferenceList) {
                MBookRecordingDAONew.changeReadStatusSent(context, mblist);
            }
        }
    }
}
