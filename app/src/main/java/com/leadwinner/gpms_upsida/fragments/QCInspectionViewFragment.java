package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.QCInspectionViewEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ApprovalFlowHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Srinivasv on 8/16/2017.
 */
public class QCInspectionViewFragment extends Fragment implements View.OnClickListener {
    LinearLayout Maincontainer;
    private LinearLayout ll_upload_thumb, images_ll;
    private View rootView;
    private TextView workTypeName_tv;
    private TextView inspectionDate_tv;
    private TextView enggDesignation_tv;
    private TextView msg_tv;
    private TextView name_et;
    private TextView winCode_tv;
    private TextView workName_tv;
    private TextView chainageNumber;
    private TextView frequencyTest;
    private TextView upload_image_header_tv, inspection_number_tv;
    private TextView imageHeader_tv;
    private ImageView enggSignature_iv, contractorSignature_iv;
    private EditText comments_et, contractorName_et, enggName_et;
    private RadioButton statusPass_rb, statusFail_rb;
    private QCInspectionViewEntity qcInspectionEntity;
    private Context context;
    private ProgressDialog dialog;
    private View upload_image_divider, imageDivider;
    private LinearLayout qc_ll;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.qc_inspection_view, container, false);

            winCode_tv = rootView.findViewById(R.id.win_code_tv);
            workName_tv = rootView.findViewById(R.id.work_name_tv);
            workTypeName_tv = rootView.findViewById(R.id.type_of_test);
            frequencyTest = rootView.findViewById(R.id.frequencyTest);
            inspectionDate_tv = rootView.findViewById(R.id.inspection_date_tv);
            name_et = rootView.findViewById(R.id.name_et);
            chainageNumber = rootView.findViewById(R.id.chainageNumber);
            qc_ll = rootView.findViewById(R.id.qc_ll);
            inspection_number_tv = rootView.findViewById(R.id.inspection_number_tv);
            Maincontainer = rootView.findViewById(R.id.layout_root);
            ll_upload_thumb = rootView.findViewById(R.id.ll_upload_thumb);
            upload_image_header_tv = rootView.findViewById(R.id.upload_image_header_tv);
            upload_image_divider = rootView.findViewById(R.id.upload_image_divider);
            images_ll = rootView.findViewById(R.id.images_ll);
            imageHeader_tv = rootView.findViewById(R.id.image_header_tv);
            imageDivider = rootView.findViewById(R.id.image_divider);
            msg_tv = rootView.findViewById(R.id.msg_tv);
            statusPass_rb = rootView.findViewById(R.id.status_pass_rb);
            statusFail_rb = rootView.findViewById(R.id.status_fail_rb);
            comments_et = rootView.findViewById(R.id.comments_et);
            enggSignature_iv = rootView.findViewById(R.id.engg_signature_iv);
            contractorSignature_iv = rootView.findViewById(R.id.contractor_signature_iv);
            ImageView approvalLogs_iv = rootView.findViewById(R.id.approvalLogs_iv);
            contractorName_et = rootView.findViewById(R.id.contractor_name_et);
            enggName_et = rootView.findViewById(R.id.engg_name_et);
            enggDesignation_tv = rootView.findViewById(R.id.engg_designation_tv);
            context = getActivity();
            if (Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {
                approvalLogs_iv.setOnClickListener(this);
            } else {
                approvalLogs_iv.setVisibility(View.GONE);
            }

            qcInspectionEntity = new QCInspectionViewEntity();
            getQcInspectionVIew();
        }
        return rootView;
    }

    private void getQcInspectionVIew() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            viewQCData();
        } else {
            Toast.makeText(context, getString(R.string.toast_no_internet), Toast.LENGTH_LONG).show();
        }
    }

    private void viewQCData() {
        APIService apiService = ApiUtils.getAPIService();

        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, requireArguments().getString("qcReferenceNumber"));
        dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        apiService.getQCInspectionDataView(mobileRequestEntity).enqueue(new Callback<QCInspectionViewEntity>() {
            @Override
            public void onResponse(@NonNull Call<QCInspectionViewEntity> call, @NonNull Response<QCInspectionViewEntity> response) {
                Log.w("viewQCData", "" + response.body());
                dialog.dismiss();
                if (response.code() == Utils.OK) {
                    qcInspectionEntity = response.body();
                    try {
                        if (qcInspectionEntity != null) {
                            populateData();
                        } else {
                            msg_tv.setVisibility(View.VISIBLE);
                        }
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<QCInspectionViewEntity> call, @NonNull Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }

        });
    }

    @SuppressLint("InflateParams")
    private void populateData() {
        name_et.setText(qcInspectionEntity.getName());
        inspectionDate_tv.setText(DateAndTimeUtils.getFormattedDateTimeForQcInspection(qcInspectionEntity.getCreatedAt()));
        workTypeName_tv.setText(qcInspectionEntity.getTestType());
        comments_et.setText(qcInspectionEntity.getRemarks());
        contractorName_et.setText(qcInspectionEntity.getContractorName());
        enggName_et.setText(qcInspectionEntity.getInspectorName());
        enggDesignation_tv.setText(qcInspectionEntity.getInspectorDesignation());
        inspection_number_tv.setText(qcInspectionEntity.getQcReferenceNumber());
        workName_tv.setText(qcInspectionEntity.getWorkName());
        winCode_tv.setText(qcInspectionEntity.getWinCode());
        chainageNumber.setText(qcInspectionEntity.getChainageNumber());
        frequencyTest.setText(qcInspectionEntity.getFrequencyTest());

        Utils.addFileNumberUI(context, qcInspectionEntity.getWinCode(), qcInspectionEntity.getFileNumber(), (ViewGroup) rootView, 2, true, true, 2, null, R.color.background);

        if (qcInspectionEntity.getInspectionChecklistStatusEntities() != null && !qcInspectionEntity.getInspectionChecklistStatusEntities().isEmpty()) {
            for (int i = 0; i < qcInspectionEntity.getInspectionChecklistStatusEntities().size(); i++) {
                LayoutInflater inflater = LayoutInflater.from(context);
                View convertView = inflater.inflate(R.layout.qc_inspection_checklist_item, null);
                TextView checklist = convertView.findViewById(R.id.checklist);
                TextView yes_tv = convertView.findViewById(R.id.yes_tv);
                TextView no_tv = convertView.findViewById(R.id.no_tv);
                TextView unsure_tv = convertView.findViewById(R.id.unsure_tv);
                EditText rangeEt=convertView.findViewById(R.id.rangeEt);
                EditText descriptionEt=convertView.findViewById(R.id.description_et);
                ConstraintLayout expanableView=convertView.findViewById(R.id.expandableView);
                CardView cardView=convertView.findViewById(R.id.card_view);
                LinearLayout range_ll=convertView.findViewById(R.id.range_ll);
                TextView rangeTv=convertView.findViewById(R.id.rangeTv);
                TextView descriptionTv=convertView.findViewById(R.id.description_tv);
                LinearLayout description_ll=convertView.findViewById(R.id.description_ll);
                descriptionEt.setEms(50);
                checklist.setOnClickListener(v -> {
                    if(expanableView.getVisibility()==View.GONE)
                    {
                        TransitionManager.beginDelayedTransition(cardView,new AutoTransition());
//                            tv_checklist.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_keyboard_arrow_down_24, 0);
                        expanableView.setVisibility(View.VISIBLE);
                    }
                    else {
                        TransitionManager.beginDelayedTransition(cardView,new AutoTransition());
//                            tv_checklist.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_baseline_keyboard_arrow_up_24, 0);
                        expanableView.setVisibility(View.GONE);
                    }
                });
                rangeTv.setText(MessageFormat.format("{0} \n( Note*: Max characters limit is 50 ) : ", context.getString(R.string.range)));
                descriptionTv.setText(MessageFormat.format("{0} \n( Note*: Max characters limit is 500 ) : ", context.getString(R.string.actual_value_received)));
                rangeEt.setText(qcInspectionEntity.getInspectionChecklistStatusEntities().get(i).getRange());
//                final LinearLayout.LayoutParams lparams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT); // First param is Width and second is height
//                descriptionEt.setLayoutParams(lparams);
////                descriptionEt.setLines(10);
//                int count =0;
//                for (int j=0;j<qcInspectionEntity.getInspectionChecklistStatusEntities().get(i).getRemarks().length();j++) {
//                    if(qcInspectionEntity.getInspectionChecklistStatusEntities().get(i).getRemarks().charAt(j)!=' ') {
//                        count++;
//                    }
//                }
//                if(count <250)
//                {
//                    descriptionEt.setLines(4);
//                }else if(count>250)
//                {
//
//                }
                descriptionEt.setText(qcInspectionEntity.getInspectionChecklistStatusEntities().get(i).getRemarks());
                descriptionEt.setLines(15);
                rangeEt.setEnabled(false);
                descriptionEt.setEnabled(false);
                if (qcInspectionEntity.getInspectionChecklistStatusEntities().get(i).getStatus() == 1) {
                    yes_tv.setBackgroundColor(context.getResources().getColor(R.color.green_dark));
                    yes_tv.setTextColor(context.getResources().getColor(R.color.white));
                    no_tv.setBackgroundColor(context.getResources().getColor(R.color.white));
                    unsure_tv.setBackgroundColor(context.getResources().getColor(R.color.white));
                    no_tv.setTextColor(context.getResources().getColor(R.color.black));
                } else if(qcInspectionEntity.getInspectionChecklistStatusEntities().get(i).getStatus()==0) {
                    yes_tv.setBackgroundColor(context.getResources().getColor(R.color.white));
                    unsure_tv.setBackgroundColor(context.getResources().getColor(R.color.white));
                    yes_tv.setTextColor(context.getResources().getColor(R.color.black));
                    no_tv.setBackgroundColor(context.getResources().getColor(R.color.red));
                    no_tv.setTextColor(context.getResources().getColor(R.color.white));
                }else
                {
                    yes_tv.setBackgroundColor(context.getResources().getColor(R.color.white));
                    unsure_tv.setBackgroundColor(context.getResources().getColor(R.color.yellow));
                    unsure_tv.setTextColor(context.getResources().getColor(R.color.black));
                    yes_tv.setTextColor(context.getResources().getColor(R.color.black));
                    no_tv.setBackgroundColor(context.getResources().getColor(R.color.white));
                    no_tv.setTextColor(context.getResources().getColor(R.color.white));
                    range_ll.setVisibility(View.GONE);
                    description_ll.setVisibility(View.GONE);
                }

                qc_ll.addView(convertView);
                checklist.setText(qcInspectionEntity.getInspectionChecklistStatusEntities().get(i).getQuestion());


            }
        } else {
            msg_tv.setText(getString(R.string.no_checklist));
            msg_tv.setVisibility(View.VISIBLE);
        }


        Picasso.get().load(HttpHelper.IMAGE_URL + qcInspectionEntity.getInspectorSignature())
                .placeholder(R.drawable.ic_loading)
                .into(enggSignature_iv);
        Picasso.get().load(HttpHelper.IMAGE_URL + qcInspectionEntity.getContractorSignature())
                .placeholder(R.drawable.ic_loading)
                .into(contractorSignature_iv);
        if (qcInspectionEntity.getStatus() == 1) {
            //   Log.w("QCInspFrag", "status : " + 1);
            statusPass_rb.setButtonDrawable(R.drawable.checkbox_checked);
            statusFail_rb.setButtonDrawable(R.drawable.checkbox);
        } else {
            statusFail_rb.setButtonDrawable(R.drawable.checkbox_checked);
            statusPass_rb.setButtonDrawable(R.drawable.checkbox);

        }
        if (qcInspectionEntity.getInspectionDocuments() != null && !qcInspectionEntity.getInspectionDocuments().isEmpty()) {
            upload_image_header_tv.setVisibility(View.VISIBLE);
            upload_image_divider.setVisibility(View.VISIBLE);
            ll_upload_thumb.setVisibility(View.VISIBLE);
            for (int i = 0; i < qcInspectionEntity.getInspectionDocuments().size(); i++) {
                LinearLayout uploadLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.upload_images, null);
                LinearLayout upload_thumb_ll = uploadLayout.findViewById(R.id.upload_thumb_ll);
                ImageView img_thumb = uploadLayout.findViewById(R.id.img_thumb);
                TextView tv_thumb = uploadLayout.findViewById(R.id.tv_thumb);
                final String path = qcInspectionEntity.getInspectionDocuments().get(i);
                final String fileName = path.substring(path.lastIndexOf("/") + 1);
                if (path.contains(".pdf")) {
                    img_thumb.setImageResource(R.drawable.pdf);
                } else if (path.contains(".doc") || path.contains(".docx")) {
                    img_thumb.setImageResource(R.drawable.doc);
                } else if (path.contains(".xls") || path.contains(".xlsx")) {
                    img_thumb.setImageResource(R.drawable.xls);
                } else if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
                    Picasso.get().load(HttpHelper.IMAGE_URL + qcInspectionEntity.getInspectionDocuments().get(i))
                            .placeholder(R.drawable.ic_loading)
                            .into(img_thumb);
                }
                tv_thumb.setText(fileName);
                ll_upload_thumb.addView(upload_thumb_ll);
                final List<String> progressImageList = new ArrayList<>();
                progressImageList.add(path);
                int position = ll_upload_thumb.indexOfChild(upload_thumb_ll);
                upload_thumb_ll.setTag(position);
                upload_thumb_ll.setOnClickListener(v -> {
                    if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
                        showFullImage((Integer) v.getTag(), progressImageList);
                    } else {
                        File targetFile = new File(path);
                        Uri targetUri = Uri.fromFile(targetFile);
                        Intent intent;
                        intent = new Intent(Intent.ACTION_VIEW);
                        if (path.contains(".doc") || path.contains(".docx")) {
                            // Word document
                            intent.setDataAndType(targetUri, "application/msword");
                        } else if (path.contains(".pdf")) {
                            // PDF file
                            intent.setDataAndType(targetUri, "application/pdf");
                        } else if (path.contains(".xls") || path.contains(".xlsx")) {
                            // Excel file
                            intent.setDataAndType(targetUri, "application/vnd.ms-excel");
                        } else {
                            //if you want you can also define the intent type for any other file
                            //additionally use else clause below, to manage other unknown extensions
                            //in this case, Android will show all applications installed on the device
                            //so you can choose which application to usez
                            Log.w("DocListFrag", "any type..");
                            intent.setDataAndType(targetUri, "*/*");
                        }

                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        try {
                            startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        } else {
            upload_image_header_tv.setVisibility(View.GONE);
            upload_image_divider.setVisibility(View.GONE);
            ll_upload_thumb.setVisibility(View.GONE);
        }
        if (qcInspectionEntity.getInspectionImages() != null && !qcInspectionEntity.getInspectionImages().isEmpty()) {
            imageHeader_tv.setVisibility(View.VISIBLE);
            imageDivider.setVisibility(View.VISIBLE);
            images_ll.setVisibility(View.VISIBLE);
            final ArrayList<String> imageNamesList = new ArrayList<>(qcInspectionEntity.getInspectionImages().size());
            for (int i = 0; i < qcInspectionEntity.getInspectionImages().size(); i++) {
                imageNamesList.add(qcInspectionEntity.getInspectionImages().get(i));
                ImageView imageView = new ImageView(context);
                imageView.setTag(i);
                LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(100, 200);
                param.setMargins(20, 0, 40, 0);
                imageView.setLayoutParams(param);
                Picasso.get().load(HttpHelper.IMAGE_URL + qcInspectionEntity.getInspectionImages().get(i))
                        .placeholder(R.drawable.ic_loading)
                        .into(imageView);
                images_ll.addView(imageView, i);
                imageView.setOnClickListener(v -> showFullImage((Integer) v.getTag(), imageNamesList));
            }
        } else {
            imageHeader_tv.setVisibility(View.GONE);
            imageDivider.setVisibility(View.GONE);
            images_ll.setVisibility(View.GONE);
        }


        ((MainActivity) context).setReferenceNumber(qcInspectionEntity.getQcReferenceNumber());

        if (!qcInspectionEntity.isQCApproved() && qcInspectionEntity.getNextApproverEmployeeId().
                equals(Utils.getLoginDetails(context).getEmployeeDesignationId())
                && Utils.isApprovalFlowEnabled(context, Utils.ApprovalStages.QC_INSPECTION.name())) {

            ApprovalFlowHelper.loadApprovalView(context, Utils.MODULES.QC_INSPECTION.name(), qcInspectionEntity.getWinCode(), qcInspectionEntity.getEstimatedAmount(), Maincontainer, 1, "SUBMIT");
        }

    }

    /**
     * Shows the image in full screen
     *
     * @param position       Position of the current image in the list
     * @param imageNamesList list of images
     */
    private void showFullImage(int position, List<String> imageNamesList) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) imageNamesList);
        DialogFragment fragment = FragmentImageFullViewForInceptionView.newInstance();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.approvalLogs_iv) {
            Bundle bundle = new Bundle();
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = manager.beginTransaction();
            bundle.putString("detailEstimatedId", "");
            bundle.putString("winCode", qcInspectionEntity.getWinCode());
            bundle.putString("workFlowType", Utils.ApprovalStages.QC_INSPECTION.name());
            bundle.putString("referenceNumber", requireArguments().getString("qcReferenceNumber"));
            DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
            historyListFragment.setArguments(bundle);
            historyListFragment.setCancelable(false);
            historyListFragment.show(fragmentTransaction, "Dialog");
        }
    }
}
