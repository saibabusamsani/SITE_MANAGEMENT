package com.leadwinner.gpms_upsida.utils;

import android.content.Context;
import android.text.InputFilter;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.entity.DeviationEntityNew;
import com.leadwinner.gpms_upsida.dao.entity.MeasurementEntity;

/**
 * Created by Lopamudra on 3/06/2017.
 */
public class MBookUtils {


    /**
     * Calculates row wise quantity
     *
     * @param singleRow row for which quantity has to be calculated
     * @return quantity calculated
     */
    public static String getQuantity(View singleRow) {
        float quantity = 1;
        final EditText length_et = (EditText) singleRow.findViewById(R.id.length_et);
        final EditText breadth_et = (EditText) singleRow.findViewById(R.id.breadth_et);
        final EditText height_et = (EditText) singleRow.findViewById(R.id.height_et);
        final EditText number_et = (EditText) singleRow.findViewById(R.id.numbers_et);
        final EditText count_et = (EditText) singleRow.findViewById(R.id.count_et);

        try {
            if (length_et != null && Validation.isValidQuantity(length_et.getText().toString())) {
                quantity *= Float.parseFloat(length_et.getText().toString());
            }
            if (breadth_et != null && Validation.isValidQuantity(breadth_et.getText().toString())) {
                quantity *= Float.parseFloat(breadth_et.getText().toString());
            }
            if (height_et != null && Validation.isValidQuantity(height_et.getText().toString())) {
                quantity *= Float.parseFloat(height_et.getText().toString());
            }
            if (Validation.isValidQuantity(number_et.getText().toString())) {
                quantity *= Float.parseFloat(number_et.getText().toString());
            }
            if (Validation.isValidQuantity(count_et.getText().toString())) {
                quantity *= Float.parseFloat(count_et.getText().toString());
            }
        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }

        return String.format("%.3f", quantity);
    }

    public static String getQuantityForKGsUOMS(View singleRow,String uom) {
        double quantity = 1;
        final EditText length_et = (EditText) singleRow.findViewById(R.id.length_et);
        final EditText breadth_et = (EditText) singleRow.findViewById(R.id.breadth_et);
        final EditText height_et = (EditText) singleRow.findViewById(R.id.height_et);
        final EditText number_et = (EditText) singleRow.findViewById(R.id.numbers_et);
        final EditText count_et = (EditText) singleRow.findViewById(R.id.count_et);
        final EditText diameter_et = (EditText) singleRow.findViewById(R.id.diameter_et);
        final EditText coefficiant = (EditText) singleRow.findViewById(R.id.coefficient_et);

        int noOfFields = UomDAO.getNoOfFields(GPMSApplication.getAct(), uom);
        boolean isHeightEtEnabled = false;
        boolean isLengthEtEnabled = false;
        boolean isBreadthEtEnabled = false;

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

        try {

          if (isLengthEtEnabled){
              if (length_et != null && Validation.isValidQuantity(length_et.getText().toString())) {
                  quantity *= Float.parseFloat(length_et.getText().toString())!= 0 ?Float.parseFloat(length_et.getText().toString()):1;
              }
          }
           if (isBreadthEtEnabled){
            if (breadth_et != null && Validation.isValidQuantity(breadth_et.getText().toString())) {
                quantity *= Float.parseFloat(breadth_et.getText().toString())!= 0 ?Float.parseFloat(breadth_et.getText().toString()):1;
            }
            }
           if (isHeightEtEnabled){
            if (height_et != null && Validation.isValidQuantity(height_et.getText().toString())) {
                quantity *= Float.parseFloat(height_et.getText().toString())!= 0 ?Float.parseFloat(height_et.getText().toString()):1;
            }
            }

            if (Validation.isValidQuantity(number_et.getText().toString())) {
                quantity *= Float.parseFloat(number_et.getText().toString())!= 0 ?Float.parseFloat(number_et.getText().toString()):1;
            }
            if (Validation.isValidQuantity(count_et.getText().toString())) {
                quantity *= Float.parseFloat(count_et.getText().toString())!= 0 ?Float.parseFloat(count_et.getText().toString()):1;
            }
/*
            if (diameter_et != null && Validation.isValidQuantity(diameter_et.getText().toString())) {
                quantity *= Float.parseFloat(diameter_et.getText().toString());
            }*/
            if( UomDAO.hasDiameter(GPMSApplication.getAct(), uom)){
                quantity *= Float.parseFloat(coefficiant.getText().toString())!= 0 ?Float.parseFloat(coefficiant.getText().toString()):1;
                Log.e(Utils.EXCEPTION,Float.parseFloat(coefficiant.getText().toString())+"---"+quantity+" --- "+UomDAO.getDivisionFactor(GPMSApplication.getAct(), uom));
                quantity=quantity/UomDAO.getDivisionFactor(GPMSApplication.getAct(), uom);
               Log.e(Utils.EXCEPTION,quantity+" --- ");

            }




        }catch (Exception e){
            Log.e(Utils.EXCEPTION,e.toString());
        }
        Log.e(Utils.DATA,quantity+"");

        return String.format("%."+SPHelper.getMbookPrecision()+"f", quantity);
    }
    public static InputFilter[] getDecimalDigitsInputFilterObj(Context context){
        return new InputFilter[]{new DecimalDigitsInputFilter(7,SPHelper.getMbookPrecision(),99999.999)};

    }
}
