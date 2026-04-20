package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.data.Outbox;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * Created by Lopamudra on 5/05/2018.
 */

public class SharedDraftListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<MBookRecordingEntity> outboxList;

    public SharedDraftListAdapter(Context context, List<MBookRecordingEntity> outboxList) {
        inflater = LayoutInflater.from(context);
        this.outboxList = outboxList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return outboxList.size();
    }

    @Override
    public Object getItem(int position) {
        return outboxList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final MBookRecordingEntity outbox = (MBookRecordingEntity) getItem(position);

        convertView = inflater.inflate(R.layout.outbox_list_item, null);
        ImageView icon_iv;
        TextView title_tv, timestamp_tv, wincode_tv, workName_tv, ulb_name_tv,drafts_ref_num_tv;
        FlowLayout details_fl;

        icon_iv = (ImageView) convertView.findViewById(R.id.icon_iv);
        title_tv = (TextView) convertView.findViewById(R.id.title_tv);
        wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
        workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
        timestamp_tv = (TextView) convertView.findViewById(R.id.timestamp_tv);
        details_fl = (FlowLayout) convertView.findViewById(R.id.details_fl);
        ulb_name_tv = (TextView) convertView.findViewById(R.id.ulb_name_tv);
        drafts_ref_num_tv=(TextView)convertView.findViewById(R.id.drafts_ref_num_tv);

        ulb_name_tv.setVisibility(View.GONE);
        populateData(154,outbox, title_tv, icon_iv, wincode_tv, workName_tv, details_fl, timestamp_tv, ulb_name_tv,drafts_ref_num_tv);


        workName_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.showContentDialog(context, ((TextView) v).getText().toString());
            }
        });

        return convertView;
    }

    private void populateData(int type,MBookRecordingEntity outbox, TextView title_tv, ImageView icon_iv, TextView wincode_tv, TextView workName_tv, FlowLayout details_fl, TextView timestamp_tv, TextView ulb_name_tv,TextView drafts_ref_num_tv) {

        switch (type) {

            case DBUtils.ADHOC_MBOOK:
              /*  title_tv.setText(context.getString(R.string.emergency_works));
                icon_iv.setImageResource(R.drawable.ic_adhoc_work);
                workName_tv.setText(outbox.getWorkName());
                wincode_tv.setVisibility(View.GONE);

                if (outbox.getDetails() != null && outbox.getDetails().size() > 0) {
                    Map<String, String> detailsMap = outbox.getDetails();
                    while (details_fl.getChildCount() != 0) {
                        details_fl.removeViewAt(details_fl.getChildCount() - 1);
                    }
                    for (final Map.Entry<String, String> entry : detailsMap.entrySet()) {
                        final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                        if (entry.getValue().length() > 5) {
                            boq.setText(entry.getValue().substring(0, 5) + "...   ");
                        } else {
                            boq.setText(entry.getValue() + "   ");
                        }
                        boq.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Utils.showContentDialog(context, entry.getValue());
                            }
                        });

                        details_fl.addView(boq);
                    }
                }
                ulb_name_tv.setVisibility(View.GONE);*/
                break;

            case DBUtils.PARTIAL_MBOOK:
                title_tv.setText(context.getString(R.string.measurement_book));
                icon_iv.setImageResource(R.drawable.ic_measurement_book);
                if(outbox.getMbReferenceNumber()!=null){
                    drafts_ref_num_tv.setVisibility(View.VISIBLE);
                    drafts_ref_num_tv.setText(""+outbox.getMbReferenceNumber());
                }
                if (outbox.getWinCode() != null) {
                    wincode_tv.setText(outbox.getWinCode());
                    workName_tv.setText(outbox.getWorkName());
                } else {
                    workName_tv.setText(context.getString(R.string.work_transfer));
                    wincode_tv.setVisibility(View.GONE);
                }

                if (outbox.getBoqMeasurementsList() != null && outbox.getBoqMeasurementsList().size() > 0) {
                    //Map<String, String> detailsMap = outbox.getDetails();
                    while (details_fl.getChildCount() != 0) {
                        details_fl.removeViewAt(details_fl.getChildCount() - 1);
                    }
                    for (final BOQMeasurementEntity entry : outbox.getBoqMeasurementsList()) {
                        final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                        boq.setText(entry.getBoqItemNumber() + "   ");
                       /* boq.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Utils.showContentDialog(context, entry.getValue());
                            }
                        });*/

                        details_fl.addView(boq);
                    }
                }
                break;

            case DBUtils.PARTIAL_ADHOC_MBOOK:
                /*title_tv.setText(context.getString(R.string.emergency_works));
                icon_iv.setImageResource(R.drawable.ic_adhoc_work);
                workName_tv.setText(outbox.getWorkName());
                wincode_tv.setVisibility(View.GONE);
                if (outbox.getDetails() != null && outbox.getDetails().size() > 0) {
                    Map<String, String> detailsMap = outbox.getDetails();
                    while (details_fl.getChildCount() != 0) {
                        details_fl.removeViewAt(details_fl.getChildCount() - 1);
                    }
                    for (final Map.Entry<String, String> entry : detailsMap.entrySet()) {
                        final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                        if (entry.getValue().length() > 5) {
                            boq.setText(entry.getValue().substring(0, 5) + "...   ");
                        } else {
                            boq.setText(entry.getValue() + "   ");
                        }
                        boq.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Utils.showContentDialog(context, entry.getValue());
                            }
                        });

                        details_fl.addView(boq);
                    }
                }
                ulb_name_tv.setVisibility(View.GONE);
                break;*/

        }

        timestamp_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(outbox.getCreatedAt())));

    }
}
