package com.leadwinner.gpms_upsida.models;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableLayout;

import com.leadwinner.gpms_upsida.R;

import java.util.UUID;

import static com.leadwinner.gpms_upsida.models.HideKeyBordUtils.hideSoftKeyBoard;
import static com.leadwinner.gpms_upsida.utils.Utils.addMbookDescriptionChild;
import static com.leadwinner.gpms_upsida.utils.Utils.updateDescription;

public class MeasurmentUtils {
    /**
     * Add measurement row view.
     *
     * @param measurement_tl the measurement tl
     * @param context        the context
     * @param layout         the layout
     * @param position       the position
     * @param uomName        the uom name
     * @return the view
     */

    public static View addMeasurementRow(final TableLayout measurement_tl, final Context context,
                                         final int layout, final int position, final String uomName) {
        LayoutInflater inflater = LayoutInflater.from(context);
        final View measurement = inflater.inflate(layout, null);
        String tag = UUID.randomUUID().toString();
        measurement.setTag(tag);

        measurement_tl.addView(measurement, position);

        TableLayout singleMeasurement_tl = (TableLayout) measurement.findViewById(R.id.single_measurement_tl);
        ImageView deleteMeasurement_iv = (ImageView) measurement.findViewById(R.id.delete_measurement_iv);
        ImageView addMeasurement_iv = (ImageView) measurement.findViewById(R.id.add_measurement_iv);
        ImageView addDeviation_iv = (ImageView) measurement.findViewById(R.id.add_deviation_iv);
        ImageView copy_row_iv = (ImageView) measurement.findViewById(R.id.copy_row_iv);
        CheckBox checkBoxMeasurement = (CheckBox) measurement.findViewById(R.id.checkBoxMeasurement);
        checkBoxMeasurement.setTag(tag);
        addMeasurement_iv.setTag(tag);
        addDeviation_iv.setTag(tag);
        singleMeasurement_tl.setTag(tag);
        copy_row_iv.setTag(tag);

        final EditText description_et = (EditText) measurement.findViewById(R.id.description_et);


        deleteMeasurement_iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (measurement_tl.getChildCount() > 2) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getString(R.string.delete_alert));
                    builder.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            ((TableLayout) measurement.getParent()).removeView(measurement);
                        }
                    });
                    builder.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {

                        }
                    });
                    builder.show();
                }
            }
        });

        /*addMeasurement_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tag = v.getTag().toString();
                int measurementChildCount = measurement_tl.getChildCount();

                for (int i = 1; i < measurementChildCount; i++) {
                    if (tag.equals(measurement_tl.getChildAt(i).getTag().toString())) {
                        addMeasurementRow(measurement_tl, context, layout, i + 1);
                    }
                }
            }
        });*/

//        description_et.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                // showCommentDialog(description_et, context);
//                showMbookMeasurementCommentDialog(context, (View) v.getParent(), uomName, true);
//            }
//        });

        return measurement;
    }
    /**
     * Add copy measurement row view.
     *
     * @param measurement_tl the measurement tl
     * @param context        the context
     * @param layout         the layout
     * @param position       the position
     * @param uomName        the uom name
     * @return the view
     */

    public static View addCopyMeasurementRow(final TableLayout measurement_tl, final Context context,
                                             final int layout, final int position, final String uomName) {
        LayoutInflater inflater = LayoutInflater.from(context);
        final View measurement = inflater.inflate(layout, null);
        String tag = UUID.randomUUID().toString();
        measurement.setTag(tag);

        measurement_tl.addView(measurement, position);

        TableLayout singleMeasurement_tl = (TableLayout) measurement.findViewById(R.id.single_measurement_tl);
        ImageView deleteMeasurement_iv = (ImageView) measurement.findViewById(R.id.delete_measurement_iv);
        ImageView addMeasurement_iv = (ImageView) measurement.findViewById(R.id.add_measurement_iv);
        ImageView addDeviation_iv = (ImageView) measurement.findViewById(R.id.add_deviation_iv);
        ImageView copy_row_iv = (ImageView) measurement.findViewById(R.id.copy_row_iv);
        copy_row_iv.setVisibility(View.VISIBLE);
        addMeasurement_iv.setTag(tag);
        addDeviation_iv.setTag(tag);
        singleMeasurement_tl.setTag(tag);
        copy_row_iv.setTag(tag);

        final EditText description_et = (EditText) measurement.findViewById(R.id.description_et);

        deleteMeasurement_iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (measurement_tl.getChildCount() > 2) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getString(R.string.delete_alert));
                    builder.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            ((TableLayout) measurement.getParent()).removeView(measurement);


                            int noOfMeasurements = measurement_tl.getChildCount();
                            for (int i = 1; i < noOfMeasurements; i++) {
                                View view1 = measurement_tl.getChildAt(i);
                                if (view1 != null) {
                                    final EditText serial_no_et = (EditText) view1.findViewById(R.id.serial_no_et);
                                    serial_no_et.setVisibility(View.VISIBLE);
                                    serial_no_et.setText("" + i);
                                }
                            }
                        }
                    });
                    builder.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {

                        }
                    });
                    builder.show();
                }
            }
        });

        /*addMeasurement_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tag = v.getTag().toString();
                int measurementChildCount = measurement_tl.getChildCount();

                for (int i = 1; i < measurementChildCount; i++) {
                    if (tag.equals(measurement_tl.getChildAt(i).getTag().toString())) {
                        addMeasurementRow(measurement_tl, context, layout, i + 1);
                    }
                }
            }
        });*/

      /*  description_et.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // showCommentDialog(description_et, context);
                showMbookMeasurementCommentDialog(context, (View) v.getParent(), uomName, true);
            }
        });*/

        return measurement;
    }
    /**
     * Add deviation row new view.
     *
     * @param measurement_tl the measurement tl
     * @param context        the context
     * @param layout         the layout
     * @param position       the position
     * @param uomName        the uom name
     * @return the view
     */
    public static View addDeviationRowNew(final TableLayout measurement_tl, final Context context,
                                          final int layout, final int position, final String uomName) {
        LayoutInflater inflater = LayoutInflater.from(context);
        final View measurement = inflater.inflate(layout, null);
        String tag = UUID.randomUUID().toString();
        measurement.setTag(tag);

        measurement_tl.addView(measurement, position);

        ImageView deleteMeasurement_iv = (ImageView) measurement.findViewById(R.id.delete_measurement_iv);
        final EditText description_et = (EditText) measurement.findViewById(R.id.description_et);

        deleteMeasurement_iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (measurement_tl.getChildCount() > 1) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(context.getString(R.string.delete_alert));
                    builder.setPositiveButton(context.getString(R.string.ok), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            ((TableLayout) measurement.getParent()).removeView(measurement);
                        }
                    });
                    builder.setNegativeButton(context.getString(R.string.cancel), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {

                        }
                    });
                    builder.show();
                }
            }
        });

        description_et.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // showCommentDialog(description_et, context);
                showMbookMeasurementCommentDialog(context, (View) v.getParent(), uomName, true);
            }
        });

        return measurement;
    }
    public static void showMbookMeasurementCommentDialog(final Context context, final View row, final String uomName, boolean enable) {
        final EditText length_et = (EditText) row.findViewById(R.id.length_et);
        final EditText breadth_et = (EditText) row.findViewById(R.id.breadth_et);
        final EditText height_et = (EditText) row.findViewById(R.id.height_et);
        final EditText number_et = (EditText) row.findViewById(R.id.numbers_et);
        final EditText diameter_et = (EditText) row.findViewById(R.id.diameter_et);
        final EditText description_et = (EditText) row.findViewById(R.id.description_et);

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View dialogView = inflater.inflate(R.layout.mbook_description_dialog, null);
        LinearLayout dialogLayout = (LinearLayout) dialogView.findViewById(R.id.dialog_ll);
        addMbookDescriptionChild(length_et, dialogLayout, uomName, inflater, enable);
        addMbookDescriptionChild(breadth_et, dialogLayout, "Breadth", inflater, enable);
        addMbookDescriptionChild(height_et, dialogLayout, "Height", inflater, enable);
        addMbookDescriptionChild(number_et, dialogLayout, "Count", inflater, enable);
        addMbookDescriptionChild(description_et, dialogLayout, "Description", inflater, enable);

        final AlertDialog.Builder alert = new AlertDialog.Builder(context);
        alert.setView(dialogView);
        alert.setPositiveButton(context.getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int whichButton) {
                        updateDescription(context, row, uomName);
                        hideSoftKeyBoard((Activity) context);
                    }
                });
        alert.setCancelable(false);
        //  alert.setNegativeButton(context.getString(R.string.close), null);
        alert.show();

    }



}
