package com.leadwinner.gpms_upsida.adapters;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.BOQDAO;
import com.leadwinner.gpms_upsida.dao.MBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.PartialMBookRecordingDAONew;
import com.leadwinner.gpms_upsida.dao.WorkDAO;
import com.leadwinner.gpms_upsida.dao.data.Outbox;
import com.leadwinner.gpms_upsida.dao.entity.BOQMBookRecordsListEntity;
import com.leadwinner.gpms_upsida.dao.entity.BOQMeasurementEntity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.MBookRecordingEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.DBUtils;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by office999 on 6/04/2016.
 */
public class OutboxListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<Outbox> outboxList;

    public OutboxListAdapter(Context context, List<Outbox> outboxList) {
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
        final Outbox outbox = (Outbox) getItem(position);

        convertView = inflater.inflate(R.layout.outbox_list_item_new, null);
        ImageView icon_iv, alreadyShared_iv, delete_iv,sync_icon_iv;
        TextView title_tv, timestamp_tv, wincode_tv, workName_tv, ulb_name_tv,drafts_ref_num_tv,boqs_fl;
        FlowLayout details_fl;
        Button shared_btn;
        LinearLayout boq_list;
        LinearLayout fileNumberLl;
        shared_btn = (Button) convertView.findViewById(R.id.shared_icon_btn);
        alreadyShared_iv = (ImageView) convertView.findViewById(R.id.already_shared_icon_iv);

        icon_iv = (ImageView) convertView.findViewById(R.id.icon_iv);
        title_tv = (TextView) convertView.findViewById(R.id.title_tv);
        wincode_tv = (TextView) convertView.findViewById(R.id.wincode_tv);
        workName_tv = (TextView) convertView.findViewById(R.id.work_name_tv);
        timestamp_tv = (TextView) convertView.findViewById(R.id.timestamp_tv);
        details_fl = (FlowLayout) convertView.findViewById(R.id.details_fl);
        ulb_name_tv = (TextView) convertView.findViewById(R.id.ulb_name_tv);
        delete_iv = (ImageView) convertView.findViewById(R.id.delete_iv);
        sync_icon_iv = (ImageView) convertView.findViewById(R.id.sync_icon_iv);
        drafts_ref_num_tv=(TextView)convertView.findViewById(R.id.drafts_ref_num_tv);
        boqs_fl=(TextView)convertView.findViewById(R.id.boqs_fl);
        boq_list=(LinearLayout) convertView.findViewById(R.id.boq_list);
        fileNumberLl=(LinearLayout) convertView.findViewById(R.id.fileNumberLl);
        ulb_name_tv.setVisibility(View.GONE);
        populateData(outbox, title_tv, icon_iv, wincode_tv, workName_tv, details_fl,
                timestamp_tv, ulb_name_tv, shared_btn, alreadyShared_iv, delete_iv,sync_icon_iv,
                drafts_ref_num_tv,boqs_fl,boq_list,fileNumberLl);



        workName_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Utils.showContentDialog(context, ((TextView) v).getText().toString());
                nextFragment(outbox);
            }
        });

        timestamp_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextFragment(outbox);
            }
        });

        if (outbox.isSynced()) {
            shared_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    shareMBRecord(outbox.getMbRefNumber());
                }
            });
        }
       /* title_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextFragment(outbox);
            }
        });*/

        wincode_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextFragment(outbox);
            }
        });

        drafts_ref_num_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextFragment(outbox);
            }
        });


        sync_icon_iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
                Fragment fragment = manager.findFragmentById(R.id.container);
                if (fragment != null) {
                    FragmentTransaction transaction = manager.beginTransaction();
                    transaction.detach(fragment);
                    transaction.attach(fragment);
                    transaction.commit();
                }
            }
        });

        if (outbox.isSynced()) {
            delete_iv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AlertDialog.Builder dialog = new AlertDialog.Builder(context);
                    dialog.setMessage(context.getString(R.string.discard_draft));
                    dialog.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                         if (outbox.getMbRefNumber()!=null) {
                             deleteRecord(outbox.getMbRefNumber());
                         }else {
                             Toast.makeText(context, context.getString(R.string.sync_now), Toast.LENGTH_SHORT).show();
                         }
                            dialog.dismiss();
                        }
                    });

                    dialog.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });

                    dialog.show();

                }
            });
        }

        return convertView;
    }

    private void deleteRecord(final String mbRefNumber) {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, mbRefNumber);
        final ProgressDialog dialog = ProgressDialog.show(context, "", context.getResources().getString(R.string.please_wait_dialog));
        apiService.deleteDraft(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    PartialMBookRecordingDAONew.deleteMBookRecordingFromDrafts(context, mbRefNumber, loginDetails.getEmployeeDesignationId());
                    MBookRecordingDAONew.deletedFromDraft(context, mbRefNumber);
                    FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
                    Fragment fragment = manager.findFragmentById(R.id.container);
                    if (fragment != null) {
                        FragmentTransaction transaction = manager.beginTransaction();
                        transaction.detach(fragment);
                        transaction.attach(fragment);
                        transaction.commit();
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                dialog.dismiss();
                Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void nextFragment(Outbox outbox) {
        Fragment fragment = null;
        Bundle bundle = new Bundle();


        if (outbox.getType() == DBUtils.PARTIAL_ADHOC_MBOOK) {

        } else {

            final WorkEntity entity1 = WorkDAO.loadWorkDetails(outbox.getWorkIdentificationNumber(), context);
            if (entity1.isRetenderedWork()) {
                bundle.putBoolean("is_active_work", entity1.isLatestRetenderedWork());
            } else {
                bundle.putBoolean("is_active_work", true);
            }
            MBookRecordingEntity mBookRecordingEntity = PartialMBookRecordingDAONew.loadSingleMBRecording(outbox.getId(), context);
            if (mBookRecordingEntity != null) {

                ((MainActivity) context).setHierarchyLevel(mBookRecordingEntity.getHierarchyLevel());
                ((MainActivity) context).setmBookRecordingEntity(mBookRecordingEntity);
                //    bundle.putString("reference_number", mBookRecordingEntity.getReferenceNumber());
                if (mBookRecordingEntity.getIsCheckMeasurement() == DBUtils.MBOOK_RECORDING) {
                    List<BOQMeasurementEntity> boqList = mBookRecordingEntity.getBoqMeasurementsList();
                    ArrayList<String> boqIdList = new ArrayList<>(boqList.size());
                    ArrayList<String> aliasNamesOfBOQ = new ArrayList<>(boqList.size());
                    ArrayList<String> boqItemDescriptions = new ArrayList<>(boqList.size());
                    ArrayList<String> uoms = new ArrayList<>(boqList.size());
                    ArrayList<String> boqItemsIds = new ArrayList<>(boqList.size());

                    for (BOQMeasurementEntity entity : boqList) {
                        boqIdList.add(entity.getBoqId());
                        aliasNamesOfBOQ.add(entity.getAliasName());
                        boqItemDescriptions.add(entity.getBoqItemDescription());
                        uoms.add(entity.getUomName());
                        boqItemsIds.add(entity.getBoqItemNumber());
                    }

                    bundle.putStringArrayList("boq_list", boqIdList);
                    bundle.putStringArrayList("alias_names_of_boq", aliasNamesOfBOQ);
                    bundle.putStringArrayList("boq_item_descriptions", boqItemDescriptions);
                    bundle.putStringArrayList("uoms", uoms);
                    bundle.putStringArrayList("boq_item_ids", boqItemsIds);
                    bundle.putString("win_code", mBookRecordingEntity.getWinCode());
                    bundle.putBoolean("is_drafts", true);
                    bundle.putString("work_name", mBookRecordingEntity.getWorkName());
                   try{
                       fragment = Utils.getNextMBookFormFragment(BOQDAO.getUOMType(
                               mBookRecordingEntity.getBoqMeasurementsList().get(0).getBoqItemNumber(), context));
                   }catch (Exception e){
                       Log.e(Utils.EXCEPTION,e.toString());
                   }
                } else {
                    bundle.putString("mbook_recording_id", mBookRecordingEntity.getReferenceNumber());
                    bundle.putBoolean("is_drafts", true);
                    bundle.putString("win_code", mBookRecordingEntity.getWinCode());
                    bundle.putString("work_name", mBookRecordingEntity.getWorkName());
                    fragment = Utils.getNextMBookApprovalFragment(mBookRecordingEntity.getBoqMeasurementsList().get(0).getUomName());
//                    fragment = Utils.getNextMBookApprovalFragment(BOQDAO.getUOMType(
//                            mBookRecordingEntity.getBoqMeasurementsList().get(0).getBoqId(), context.getContentResolver()));
                }
            }
        }
        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction transaction = manager.beginTransaction();
            transaction.addToBackStack("GPMS Dashboard");
            fragment.setArguments(bundle);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }


    private void shareMBRecord(final String id) {
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        ArrayList list = new ArrayList();
        list.add(id);
        mobileRequestEntity.setAllMBReferenceNumbers(list);
        final ProgressDialog dialog = ProgressDialog.show(context, "", context.getResources().getString(R.string.please_wait_dialog));
        apiService.shareRecord(mobileRequestEntity).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                Log.w("Http", "" + response.toString());
                dialog.dismiss();
                if (response.isSuccessful()) {
                    LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                    PartialMBookRecordingDAONew.updateSharedStatus(context, id, loginDetails.getEmployeeDesignationId());
                    FragmentManager manager = ((MainActivity) context).getSupportFragmentManager();
                    Fragment fragment = manager.findFragmentById(R.id.container);
                    if (fragment != null) {
                        FragmentTransaction transaction = manager.beginTransaction();
                        transaction.detach(fragment);
                        transaction.attach(fragment);
                        transaction.commit();
                    }
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                dialog.dismiss();
            }
        });
    }

    private void populateData(Outbox outbox, TextView title_tv, ImageView icon_iv, TextView wincode_tv,
                              TextView workName_tv, FlowLayout details_fl, TextView timestamp_tv, TextView ulb_name_tv,
                              Button shared_btn, ImageView alreadyShared_iv, ImageView delete_iv,ImageView sync_icon_iv,
                                TextView drafts_ref_num_tv,TextView boqs_fl,LinearLayout boq_list,LinearLayout fileNumberLl) {
        Log.e("type",""+outbox.getType());
        switch (outbox.getType()) {
            case DBUtils.MBOOK:
                title_tv.setText(context.getString(R.string.measurement_book));
                icon_iv.setImageResource(R.drawable.ic_measurement_book);
                if (outbox.getWorkIdentificationNumber() != null) {
                    wincode_tv.setText(outbox.getWorkIdentificationNumber());
                    workName_tv.setText(outbox.getWorkName());
                } else {
                    workName_tv.setText(context.getString(R.string.work_transfer));
                    wincode_tv.setVisibility(View.GONE);
                }

                boq_list.setVisibility(View.VISIBLE);

                final List<BOQMBookRecordsListEntity> bookRecordsListEntities =new ArrayList<>();
                if (outbox.getDetails() != null && outbox.getDetails().size() > 0) {
                    Map<String, String> detailsMap = outbox.getDetails();
                    for (final Map.Entry<String, String> entry : detailsMap.entrySet()) {
                        BOQMBookRecordsListEntity boq=new BOQMBookRecordsListEntity();
                        boq.setBoqItemNumber(entry.getKey());
                        boq.setItemDescription(entry.getValue());
                        bookRecordsListEntities.add(boq);
                    }
                }
                boqs_fl.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Utils.getAlertDialogForBoqList(context,bookRecordsListEntities);
                    }
                });

				Utils.addFileNumberUI(context, outbox.getWorkIdentificationNumber(), outbox.getFileNumber(), (ViewGroup) fileNumberLl, 4, true, false, 2, null, R.color.background);

                break;

            case DBUtils.ADHOC_MBOOK:
                title_tv.setText(context.getString(R.string.emergency_works));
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
                break;

            case DBUtils.MILESTONE_INSPECTION:
                title_tv.setText(context.getString(R.string.milestone_inspection));
                icon_iv.setImageResource(R.drawable.ic_mbook_record);
                if (outbox.getWorkIdentificationNumber() != null) {
                    wincode_tv.setText(outbox.getWorkIdentificationNumber());
                    workName_tv.setText(outbox.getWorkName());
                } else {
                    wincode_tv.setVisibility(View.GONE);
                    workName_tv.setText(context.getString(R.string.work_transfer));
                }

                if (outbox.getDetails() != null && outbox.getDetails().size() > 0) {
                    Map<String, String> detailsMap = outbox.getDetails();
                    while (details_fl.getChildCount() != 0) {
                        details_fl.removeViewAt(details_fl.getChildCount() - 1);
                    }
                    for (final Map.Entry<String, String> entry : detailsMap.entrySet()) {
                        final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                        boq.setSingleLine(true);
                        boq.setText(entry.getValue());
                        boq.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Utils.showContentDialog(context, entry.getValue());
                            }
                        });

                        details_fl.addView(boq);
                    }
                }

                break;

            case DBUtils.PARTIAL_MBOOK:
                title_tv.setText(context.getString(R.string.measurement_book));
                icon_iv.setImageResource(R.drawable.ic_measurement_book);
                delete_iv.setVisibility(View.VISIBLE);
                if(outbox.getDraftMbRefNum()!=null){
                    drafts_ref_num_tv.setVisibility(View.VISIBLE);
                    drafts_ref_num_tv.setText(""+outbox.getDraftMbRefNum());
                }
                if (outbox.isShared()) {
                    alreadyShared_iv.setVisibility(View.VISIBLE);
                } else {
                    shared_btn.setVisibility(View.VISIBLE);
                }
                if(outbox.isSynced()){
                    sync_icon_iv.setVisibility(View.GONE);
                }else {
                    sync_icon_iv.setVisibility(View.VISIBLE);
                }
                if (outbox.getWorkIdentificationNumber() != null) {
                    wincode_tv.setText(outbox.getWorkIdentificationNumber());
                    workName_tv.setText(outbox.getWorkName());
                } else {
                    workName_tv.setText(context.getString(R.string.work_transfer));
                    wincode_tv.setVisibility(View.GONE);
                }

                boq_list.setVisibility(View.VISIBLE);

                final List<BOQMBookRecordsListEntity> boqListEntities =new ArrayList<>();
                if (outbox.getDetails() != null && outbox.getDetails().size() > 0) {
                    Map<String, String> detailsMap = outbox.getDetails();
                    for (final Map.Entry<String, String> entry : detailsMap.entrySet()) {
                        BOQMBookRecordsListEntity boq=new BOQMBookRecordsListEntity();
                        boq.setBoqItemNumber(entry.getKey());
                        boq.setItemDescription(entry.getValue());
                        boqListEntities.add(boq);
                    }
                }
                boqs_fl.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Utils.getAlertDialogForBoqList(context,boqListEntities);
                    }
                });
				Utils.addFileNumberUI(context, outbox.getWorkIdentificationNumber(), outbox.getFileNumber(), (ViewGroup) fileNumberLl, 4, true, false, 2, null, R.color.background);

                break;

            case DBUtils.PARTIAL_ADHOC_MBOOK:
                title_tv.setText(context.getString(R.string.emergency_works));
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
                break;

            case DBUtils.QC_INSPECTION:
                title_tv.setText(context.getString(R.string.qc_inspection));
                icon_iv.setImageResource(R.drawable.ic_mbook_record);
                if (outbox.getWorkIdentificationNumber() != null) {
                    wincode_tv.setText(outbox.getWorkIdentificationNumber());
                    workName_tv.setText(outbox.getWorkName());
                } else {
                    wincode_tv.setVisibility(View.GONE);
                    workName_tv.setText(context.getString(R.string.work_transfer));
                }

                if (outbox.getDetails() != null && outbox.getDetails().size() > 0) {
                    Map<String, String> detailsMap = outbox.getDetails();
                    while (details_fl.getChildCount() != 0) {
                        details_fl.removeViewAt(details_fl.getChildCount() - 1);
                    }
                    for (final Map.Entry<String, String> entry : detailsMap.entrySet()) {
                        final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                        boq.setSingleLine(true);
                        boq.setText(entry.getValue());
                        boq.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Utils.showContentDialog(context, entry.getValue());
                            }
                        });

                        details_fl.addView(boq);
                    }
                }

                break;

            case DBUtils.BOQ_CREATION:
                title_tv.setText(context.getString(R.string.new_boq));
                icon_iv.setImageResource(R.drawable.ic_mbook_record);
                if (outbox.getWorkIdentificationNumber() != null) {
                    wincode_tv.setText(outbox.getWorkIdentificationNumber());
                    workName_tv.setText(outbox.getWorkName());
                } else {
                    wincode_tv.setVisibility(View.GONE);
                    workName_tv.setText(context.getString(R.string.work_transfer));
                }

                if (outbox.getDetails() != null && outbox.getDetails().size() > 0) {
                    Map<String, String> detailsMap = outbox.getDetails();
                    while (details_fl.getChildCount() != 0) {
                        details_fl.removeViewAt(details_fl.getChildCount() - 1);
                    }
                    for (final Map.Entry<String, String> entry : detailsMap.entrySet()) {
                        final TextView boq = (TextView) inflater.inflate(R.layout.outbox_text_item, null);
                        boq.setSingleLine(true);
                        boq.setText(entry.getValue());
                        boq.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Utils.showContentDialog(context, entry.getValue());
                            }
                        });

                        details_fl.addView(boq);
                    }
                }

                break;

            case DBUtils.INCEPTION:
                title_tv.setText(context.getString(R.string.inception));
                icon_iv.setImageResource(R.drawable.ic_mbook_record);
                if (outbox.getWorkIdentificationNumber() != null) {
                    workName_tv.setText("Maincategory: "+outbox.getWorkIdentificationNumber());
                    wincode_tv.setText(outbox.getWorkName());
                } else {
                    wincode_tv.setVisibility(View.GONE);
                    workName_tv.setText(outbox.getWorkName());
                }
                details_fl.setVisibility(View.GONE);
                break;
        }

        timestamp_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(outbox.getCreatedAt())));
    }
}
