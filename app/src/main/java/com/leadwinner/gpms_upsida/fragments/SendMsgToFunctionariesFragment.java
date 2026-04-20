package com.leadwinner.gpms_upsida.fragments;


import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.telephony.SmsManager;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.FunctionariesAdapter;
import com.leadwinner.gpms_upsida.dao.SMSDAO;
import com.leadwinner.gpms_upsida.dao.entity.FunctionariesEntity;
import com.leadwinner.gpms_upsida.dao.entity.SMSEntity;
import com.leadwinner.gpms_upsida.models.ReferenceNumberUtils;
import com.leadwinner.gpms_upsida.receiver.SmsDeliveredReceiver;
import com.leadwinner.gpms_upsida.receiver.SmsSentReceiver;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;


public class SendMsgToFunctionariesFragment extends Fragment implements AdapterView.OnItemClickListener, View.OnClickListener {

    private List<FunctionariesEntity> functionaries;
    private HashMap<Integer, FunctionariesEntity> selectedFunctionaries;
    private EditText message_et;
    private String[] selectedList;
    private Context context;
    private AlertDialog dialog;
    private String  winCode, workName;
    private FunctionariesAdapter adapter;
    private GPMSApplication application;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.send_msg_fragment, null);
        selectedFunctionaries = new HashMap<>();

        context = getActivity();
        functionaries = (ArrayList<FunctionariesEntity>) getArguments().getSerializable("functionaries");
        winCode = getArguments().getString("win_code");
        workName = getArguments().getString("work_name");

        FunctionariesEntity empToRemove = new FunctionariesEntity();
        for (FunctionariesEntity empId : functionaries) {
            if (empId.getId().equalsIgnoreCase(SPHelper.getSP(context, "empDesgId"))) {
                empToRemove = empId;
                break;
            }
        }
        if (empToRemove != null) {
            functionaries.remove(empToRemove);
        }
        ListView functionaries_lv = (ListView) rootView.findViewById(R.id.functionaries_lv);
        Button sendSms_btn = (Button) rootView.findViewById(R.id.send_msg_btn);

        adapter = new FunctionariesAdapter(getActivity(), functionaries);
        functionaries_lv.setAdapter(adapter);
        functionaries_lv.setOnItemClickListener(this);
        sendSms_btn.setOnClickListener(this);
        application = (GPMSApplication) getActivity().getApplication();

        return rootView;
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        CheckedTextView checkedTextView = (CheckedTextView) view.findViewById(R.id.functionary_ctv);


        if (checkedTextView.isChecked()) {
            selectedFunctionaries.remove(position);
            checkedTextView.setChecked(false);
            adapter.checkedStatus[position] = false;
        } else {
            selectedFunctionaries.put(position, functionaries.get(position));
            checkedTextView.setChecked(true);
            adapter.checkedStatus[position] = true;
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.send_msg_btn:
                if (workName.length() > 97) {
                    sendSmsClick(workName.substring(0, 96) + "...");
                } else {
                    sendSmsClick(workName + "...");
                }

                // setTestSMS();
                break;
            case R.id.send_btn:
                dialog.dismiss();
                sendSms();
                break;
        }
    }

    private void sendSmsClick(String url) {

        if (selectedFunctionaries.size() == 0) {
            Toast.makeText(context, getString(R.string.select_functionary), Toast.LENGTH_LONG).show();
            return;
        }

        Iterator<Map.Entry<Integer, FunctionariesEntity>> iterator = selectedFunctionaries.entrySet().iterator();
        selectedList = new String[selectedFunctionaries.size()];
        String[] selectedListName = new String[selectedFunctionaries.size()];

        int i = 0;
        while (iterator.hasNext()) {
            Map.Entry<Integer, FunctionariesEntity> selected = iterator.next();
            selectedList[i] = selected.getValue().getPhoneNumber();
            selectedListName[i] = selected.getValue().getDesignationName()
                    + "(" + selected.getValue().getEmployeeName() + ")";
            i++;
        }

        LayoutInflater inflater = (LayoutInflater) getActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View view = inflater.inflate(R.layout.message_dialog, null);
        TextView sendTo_tv = (TextView) view.findViewById(R.id.to_tv);
        Button send_btn = (Button) view.findViewById(R.id.send_btn);
        message_et = (EditText) view.findViewById(R.id.message_tv);
        TextView work_id_tv = (TextView) view.findViewById(R.id.work_id_tv);
        work_id_tv.setText(url);
        work_id_tv.setClickable(true);
        work_id_tv.setMovementMethod(LinkMovementMethod.getInstance());


        String sendToText = "";
        for (i = 0; i < selectedListName.length; i++) {
            sendToText += selectedListName[i] + ";";
        }

        sendTo_tv.setText(sendToText);
        send_btn.setOnClickListener(this);
        builder.setView(view);
        dialog = builder.show();

    }

    private void sendSms() {
        String message = winCode + "\n" + message_et.getText().toString();
        if (message.trim().length() == 0) {
            return;
        }

        String msgRefNumber = ReferenceNumberUtils.generateReferenceNumber(Utils.SMS);

        //  List<SMSDeliveryEntity> deliveryList = new ArrayList<>();
        Iterator<Map.Entry<Integer, FunctionariesEntity>> iterator = selectedFunctionaries.entrySet().iterator();

        List<String> empIdList = new ArrayList<>();
        while (iterator.hasNext()) {
            Map.Entry<Integer, FunctionariesEntity> selected = iterator.next();
            FunctionariesEntity functionaryEntity = selected.getValue();
            SMSEntity entity = new SMSEntity();
            entity.setWinCode(winCode);
            entity.setMessage(message);
            entity.setMessageReferenceNumber(msgRefNumber);
            entity.setCreatedDate(new Date().getTime());
            entity.setEmpConId(functionaryEntity.getId());
            SMSDAO.saveSMS(context, entity);

            //to pass the empid to receiver
            empIdList.add(functionaryEntity.getId());
        }

        for (String aSelectedList : selectedList) {

            ArrayList<PendingIntent> sentPendingIntents = new ArrayList<PendingIntent>();
            ArrayList<PendingIntent> deliveredPendingIntents = new ArrayList<PendingIntent>();

            Intent sendIntent = new Intent(context, SmsSentReceiver.class);
            sendIntent.putExtra("messageReferenceNumber", msgRefNumber);
            sendIntent.putExtra("empConId", empIdList.toString());

            Intent deliveryIntent = new Intent(context, SmsDeliveredReceiver.class);
            deliveryIntent.putExtra("messageReferenceNumber", msgRefNumber);
            deliveryIntent.putExtra("empConId", empIdList.toString());
            Log.w("SMSDAO", "SMS Sent...Intent calling");

            PendingIntent sentPI = PendingIntent.getBroadcast(context, 0, sendIntent
                    , PendingIntent.FLAG_CANCEL_CURRENT);
            PendingIntent deliveredPI = PendingIntent.getBroadcast(context, 0,
                    deliveryIntent, PendingIntent.FLAG_CANCEL_CURRENT);


            try {
                SmsManager sms = SmsManager.getDefault();
                ArrayList<String> mSMSMessage = sms.divideMessage(message);
                for (int i = 0; i < mSMSMessage.size(); i++) {
                    sentPendingIntents.add(i, sentPI);
                    deliveredPendingIntents.add(i, deliveredPI);
                }

                sms.sendMultipartTextMessage(aSelectedList, null, mSMSMessage,
                        sentPendingIntents, deliveredPendingIntents);

            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
        }
        SMSEntity entity1 = new SMSEntity();
        entity1.setWinCode(winCode);
        entity1.setMessage(message);
        entity1.setMessageReferenceNumber(msgRefNumber);
        entity1.setCreatedDate(new Date().getTime());
        entity1.setEmpConId(SPHelper.getSP(context, "empDesgId"));
        SMSDAO.saveSMS(context, entity1);

        application.requestForcedSync();
        getActivity().onBackPressed();
    }

    /*private class GetUrlTask extends AsyncTask<Void, Void, Void> {
        private HttpHelper netHelper = new HttpHelper(context);

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Void doInBackground(Void... params) {

            try {
                url = netHelper.getShortenUrl(HttpHelper.BASE_URL);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
           sendSmsClick(url);
        }
    }*/
}
