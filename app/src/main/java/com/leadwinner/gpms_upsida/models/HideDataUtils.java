package com.leadwinner.gpms_upsida.models;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.entity.InputFieldsEnableStatusEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

public class HideDataUtils {
    private static final boolean isCountEtEnabled = true;
    private static boolean isHeightEtEnabled = false;
    private static boolean isLengthEtEnabled = false;
    private static boolean isBreadthEtEnabled = false;
    private static final boolean isNumberEtEnabled = true;
    private static final boolean isQuantityEtEnabled = true;
    private static final boolean isDescriptionEtEnabled = true;
    private static boolean hasDiameter = false;

    public static void hideData(Context context, View view, ViewGroup viewGroup, String module, String empName, String empDesignation, String status, boolean isForNullCheck) {
        try {

            if (view != null) {
                if (isForNullCheck) {
                    if (view != null && view instanceof TextView) {
                        if (status != null) {
                            ((TextView) view).setText(status);

                        } else {
                            ((TextView) view).setText("-");

                        }
                    }
                } else {
                    if (Utils.isApprovalFlowEnabled(context, module)) {
                        view.setVisibility(View.VISIBLE);
                    } else {
                        view.setVisibility(View.GONE);

                    }
                }
            } else if (viewGroup != null) {
                Log.w("viewGroupApprvl", Utils.isApprovalFlowEnabled(context, module) + "  " + module);

                if (Utils.isApprovalFlowEnabled(context, module)) {
                    viewGroup.setVisibility(View.VISIBLE);
                    if (viewGroup.getId() == R.id.senderTr) {
                        TextView sender = viewGroup.findViewById(R.id.senderTv);

                        if (empName != null || empDesignation != null) {
                            Log.w("viewGroupSender12", empName + "  " + empDesignation);
                            sender.setText(EmployeeDetailsUtils.getEmployeeNameDesignation(empName, empDesignation));

                        } else {
                            sender.setText("-");

                        }
                    } else if (viewGroup.getId() == R.id.receiverTr) {
                        TextView receiver = viewGroup.findViewById(R.id.receiverTv);

                        if (empName != null || empDesignation != null) {
                            Log.w("viewGroupReceiver12", status + " --- " + empName + "  " + empDesignation);
                            receiver.setText(EmployeeDetailsUtils.getEmployeeNameDesignation(empName, empDesignation));
                        } else {
                            receiver.setText("-");

                        }
                    }
                } else {

                    viewGroup.setVisibility(View.GONE);

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    /**
     * Hide input fields.
     *
     * @param context        the context
     * @param uom            the uom
     * @param count_et       the count et
     * @param number_et      the number et
     * @param lenghtEt       the lenght et
     * @param breadthEt      the breadth et
     * @param diameter_et    the diameter et
     * @param quantity_et    the quantity et
     * @param description_et the description et
     * @param heightEt       the height et
     * @param coefficient    the coefficient
     */
    public static void hideInputFields(Context context, String uom, EditText countET, EditText numberET, EditText lenghtEt, EditText breadthEt,
                                       EditText diameterET, EditText quantity_et, EditText description_et, EditText heightEt, EditText coefficient) {

        getHeaderCount(context, uom);
        if (isCountEtEnabled) {
            countET.setVisibility(View.VISIBLE);
        } else {
            countET.setVisibility(View.GONE);
        }
        if (isNumberEtEnabled) {
            numberET.setVisibility(View.VISIBLE);
        } else {
            numberET.setVisibility(View.GONE);
        }
        if (isLengthEtEnabled) {
            lenghtEt.setVisibility(View.VISIBLE);
        } else {
            lenghtEt.setVisibility(View.GONE);
        }
        if (hasDiameter) {
            diameterET.setVisibility(View.VISIBLE);
            coefficient.setVisibility(View.VISIBLE);
        } else {
            diameterET.setVisibility(View.GONE);
            coefficient.setVisibility(View.GONE);
        }
        if (isQuantityEtEnabled) {
            quantity_et.setVisibility(View.VISIBLE);
        } else {
            quantity_et.setVisibility(View.GONE);
        }
        if (isDescriptionEtEnabled) {
            description_et.setVisibility(View.VISIBLE);
        } else {
            description_et.setVisibility(View.GONE);
        }
        if (isHeightEtEnabled) {
            heightEt.setVisibility(View.VISIBLE);
        } else {
            heightEt.setVisibility(View.GONE);
        }
        if (isBreadthEtEnabled) {
            breadthEt.setVisibility(View.VISIBLE);
        } else {
            breadthEt.setVisibility(View.GONE);
        }
    }
    /**
     * Hide header fields.
     *
     * @param context               the context
     * @param UOM                   the uom
     * @param count_header_tv       the count header tv
     * @param number_header_tv      the number header tv
     * @param diameter_header_tv    the diameter header tv
     * @param coefficient_header_tv the coefficient header tv
     * @param length_header_tv      the length header tv
     * @param quantity_header_tv    the quantity header tv
     * @param descriptionHeaderTv   the description header tv
     * @param height_header_tv      the height header tv
     * @param breadth_header_tv     the breadth header tv
     */
    public static  void hideHeaderFields(Context context,String UOM,TextView count_header_tv,TextView number_header_tv,
                                         TextView diameter_header_tv,TextView coefficient_header_tv,
                                         TextView length_header_tv,TextView quantity_header_tv,
                                         TextView descriptionHeaderTv,TextView height_header_tv,
                                         TextView breadth_header_tv) {
        getHeaderCount(context, UOM);

        if (isCountEtEnabled) {
            count_header_tv.setVisibility(View.VISIBLE);
        } else {
            count_header_tv.setVisibility(View.GONE);
        }
        if (isNumberEtEnabled) {
            number_header_tv.setVisibility(View.VISIBLE);
        } else {
            number_header_tv.setVisibility(View.GONE);
        }
        if (hasDiameter) {
            diameter_header_tv.setVisibility(View.VISIBLE);
            coefficient_header_tv.setVisibility(View.VISIBLE);
        } else {
            diameter_header_tv.setVisibility(View.GONE);
            coefficient_header_tv.setVisibility(View.GONE);
        }
        if (isLengthEtEnabled) {
            length_header_tv.setVisibility(View.VISIBLE);
        } else {
            length_header_tv.setVisibility(View.GONE);
        }
        if (isQuantityEtEnabled) {
            quantity_header_tv.setVisibility(View.VISIBLE);
        } else {
            quantity_header_tv.setVisibility(View.GONE);
        }
        if (isDescriptionEtEnabled) {
            descriptionHeaderTv.setVisibility(View.VISIBLE);
        } else {
            descriptionHeaderTv.setVisibility(View.GONE);
        }
        if (isHeightEtEnabled) {
            height_header_tv.setVisibility(View.VISIBLE);
        } else {
            height_header_tv.setVisibility(View.GONE);
        }
        if (isBreadthEtEnabled) {
            breadth_header_tv.setVisibility(View.VISIBLE);
        } else {
            breadth_header_tv.setVisibility(View.GONE);
        }
    }
    /**
     * Hide labels.
     *
     * @param viewGroup    the view group
     * @param fileNumber   the file number
     * @param fileNumberTv the file number tv
     * @param colon_tv     the colon tv
     * @param title_tv     the title tv
     */
    public static void hideLabels(ViewGroup viewGroup,String fileNumber,TextView fileNumberTv,TextView colon_tv,TextView title_tv){
        try {
            if (viewGroup instanceof LinearLayout && ((LinearLayout) viewGroup).getOrientation()==LinearLayout.HORIZONTAL){
                if (fileNumber!=null){
                    if(fileNumber.equals("File Number")){

                        fileNumberTv.setVisibility(View.GONE);
                        colon_tv.setVisibility(View.GONE);

                    }else {
                        title_tv.setVisibility(View.GONE);
                        colon_tv.setVisibility(View.GONE);
                    }
                }else {
                    fileNumberTv.setText("-");

                }
            }
        }catch (Exception e){
            fileNumberTv.setText("-");

        }
    }

    public static InputFieldsEnableStatusEntity getHeaderCount(Context context, String uom){
        int noOfFields = UomDAO.getNoOfFields(context, uom);
        InputFieldsEnableStatusEntity inputFieldsEnableStatusEntity=new InputFieldsEnableStatusEntity();

        switch (noOfFields) {
            case 0:
                isLengthEtEnabled = false;
                isBreadthEtEnabled = false;
                isHeightEtEnabled = false;
                break;
            case 1:
                isLengthEtEnabled = true;
                isBreadthEtEnabled = false;
                isHeightEtEnabled = false;
                break;
            case 2:
                isLengthEtEnabled = true;
                isBreadthEtEnabled = true;
                isHeightEtEnabled = false;
                break;
            case 3:
                isLengthEtEnabled = true;
                isBreadthEtEnabled = true;
                isHeightEtEnabled = true;
                break;
            default:
        }

        hasDiameter = UomDAO.hasDiameter(context, uom);
        inputFieldsEnableStatusEntity.setLengthEtEnabled(isLengthEtEnabled);
        inputFieldsEnableStatusEntity.setBreadthEtEnabled(isBreadthEtEnabled);
        inputFieldsEnableStatusEntity.setHeightEtEnabled(isHeightEtEnabled);
        inputFieldsEnableStatusEntity.setHasDiameter(hasDiameter);
        return  inputFieldsEnableStatusEntity;

    }




}
