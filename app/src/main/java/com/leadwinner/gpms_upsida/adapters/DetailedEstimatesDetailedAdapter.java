package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.UomDAO;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.DetailedEstimationItemsEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class DetailedEstimatesDetailedAdapter extends BaseAdapter {

    private final List<DetailedEstimationDetailsEntity> detailsList;
    private final LayoutInflater inflater;
    private final Context context;
    //    private List<DetailsEstimationsCommentsEntity> commentsList;
    private final int flag;
    private final boolean isTechnicalSanctioned;

    public DetailedEstimatesDetailedAdapter(Context context, List<DetailedEstimationDetailsEntity> detailsList, int flag, boolean isTechnicalSanctioned) {
        this.detailsList = detailsList;
        this.context = context;
        inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//        commentsList = new ArrayList<>();
        this.flag = flag;
        this.isTechnicalSanctioned = isTechnicalSanctioned;
    }

    @Override
    public int getCount() {
        return detailsList.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        convertView = inflater.inflate(R.layout.detailed_estimates_detailed_list_item, null);
        LinearLayout detailedList_tl = convertView.findViewById(R.id.details_estimates_detailed_tl);

        if (detailedList_tl != null && detailedList_tl.getChildCount() == 0) {
            DetailedEstimationDetailsEntity detailsEntity = detailsList.get(position);
            LinearLayout desc_ll = (LinearLayout) inflater.inflate(R.layout.detailed_estimate_special_item_row, null);
            TextView sno_tv = desc_ll.findViewById(R.id.first_tv);
            TextView details_desc_tv = desc_ll.findViewById(R.id.second_coloum_tv);
            TextView typeOfItems_tv = desc_ll.findViewById(R.id.typeOfItems_tv);

            sno_tv.setText((position + 1) + "");
            details_desc_tv.setText(detailsEntity.getDescription());
            details_desc_tv.setTag(detailsEntity.getDescription());
            detailedList_tl.addView(desc_ll);

            if (detailsEntity.getTypeOfItem() != null) {
                typeOfItems_tv.setText(detailsEntity.getTypeOfItem());
            }else typeOfItems_tv.setText(" - ");


            details_desc_tv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Utils.showContentDialog(context, v.getTag().toString());
                    }catch(Exception e){
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                }
            });

            List<DetailedEstimationItemsEntity> itemsList = detailsEntity.getDetailedEstimateItemsEntities();

//            float totalQuantity = 0;
//            double totalAmount = 0;
            for (int i = 0; i < itemsList.size(); i++) {
                final DetailedEstimationItemsEntity itemEntity = itemsList.get(i);

                LinearLayout itemRow = (LinearLayout) inflater.inflate(R.layout.detailed_estimate_item_row, null);
                detailedList_tl.addView(itemRow);
                TextView desc_tv, quantity_tv, rate_tv, per_tv, amt_tv, itemSno_tv, dimension_tv, dimensionLabel_tv;

                dimensionLabel_tv = itemRow.findViewById(R.id.dimension_label_tv);
                dimension_tv = itemRow.findViewById(R.id.dimensions_tv);
                itemSno_tv = itemRow.findViewById(R.id.sno_tv);
                desc_tv = itemRow.findViewById(R.id.desc_of_item_tv);
                quantity_tv = itemRow.findViewById(R.id.quantity_tv);
                rate_tv = itemRow.findViewById(R.id.rate_tv);
                per_tv = itemRow.findViewById(R.id.per_tv);
                amt_tv = itemRow.findViewById(R.id.amount_tv);
                ImageView addComments_iv = itemRow.findViewById(R.id.add_comment_iv);


                addComments_iv.setTag(itemEntity);
                addComments_iv.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        DetailedEstimationItemsEntity clickedItemEntity = (DetailedEstimationItemsEntity) v.getTag();
                        Utils.showCommentDialog(context, clickedItemEntity.getId(), clickedItemEntity.getItemRefNumber());
                        //showCommentDialog(context, clickedItemEntity.getId(), clickedItemEntity.getItemRefNumber());
                    }
                });

                String dimension = "";
                String dimensionLabel = "";
                itemSno_tv.setText((i + 1) + "");
                per_tv.setText(detailsEntity.getUnits() + " " + detailsEntity.getUomName());

                if (itemEntity.getItemName() != null) {
                    desc_tv.setText(itemEntity.getItemName());
                    desc_tv.setTag(itemEntity.getItemName());
                    desc_tv.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Utils.showContentDialog(context, v.getTag().toString());
                        }
                    });
                }

                //    float quantity = 1;
                if (itemEntity.getCount() != 0) {
                    //    quantity *= itemEntity.getCount();
                    dimension += itemEntity.getCount();
                    dimensionLabel += "C";
                }
                if (itemEntity.getNumbers() != 0) {
                    //    quantity *= itemEntity.getNumbers();
                    dimension += " x " + itemEntity.getNumbers();
                    dimensionLabel += " x " + "N";
                }

                int noOfField= UomDAO.getNoOfFields(context,detailsEntity.getUomName());
                if ((noOfField==1||noOfField==2||noOfField==3)&&itemEntity.getLength() != 0) {
                    //    quantity *= itemEntity.getLength();
                    dimension += " x " + itemEntity.getLength();
                    dimensionLabel += " x " + "L";
                }
                if ((noOfField==2||noOfField==3)&&itemEntity.getWidth() != 0) {
                    //    quantity *= itemEntity.getWidth();
                    dimension += " x " + itemEntity.getWidth();
                    dimensionLabel += " x B";
                }
                if (noOfField==3&&itemEntity.getHeight() != 0) {
                    //    quantity *= itemEntity.getHeight();
                    dimension += " x " + itemEntity.getHeight();
                    dimensionLabel += " x H";
                }


                dimension_tv.setText(dimension);
                dimensionLabel_tv.setText(dimensionLabel);
                rate_tv.setText(Utils.getAmount(detailsEntity.getApprovedRate()));

                double amount = (detailsEntity.getApprovedRate() / detailsEntity.getUnits()) * itemEntity.getQuantity();
                if (itemEntity.isDeduction()) {
                    quantity_tv.setText("(-) " + Utils.getQuantity(itemEntity.getQuantity()));
                    amt_tv.setText("(-) " + Utils.getAmount( Math.round(amount)));
                } else {
                    quantity_tv.setText("(+) " + Utils.getQuantity(itemEntity.getQuantity()));
                    amt_tv.setText("(+) " + Utils.getAmount(Math.round(amount)));
                }

                //if flag=2  it is comming from DetailEstimationForSanctionFragment then we hiding are addComments_iv
                if(isTechnicalSanctioned){
                    addComments_iv.setVisibility(View.GONE);
                } else if (flag == 2) {
                    addComments_iv.setVisibility(View.VISIBLE);
                    if (i > 0) {
                        break;
                    }
                } else {
                    addComments_iv.setVisibility(View.VISIBLE);
                }
            }

            LinearLayout valuesRow = (LinearLayout) inflater.inflate(R.layout.detailed_estimate_values_row, null);
            detailedList_tl.addView(valuesRow);
            TextView quantity_tv, amt_tv;

            quantity_tv = valuesRow.findViewById(R.id.quantity_tv);
            amt_tv = valuesRow.findViewById(R.id.amount_tv);

            quantity_tv.setText(Utils.getQuantity(detailsEntity.getApprovedQuantity()));
            amt_tv.setText(Utils.getAmount(detailsEntity.getApprovedAmount()));
        }

        return convertView;
    }

    /*private void showCommentDialog(final Context context,
                                   final String itemId, final String referenceNumber) {
        DetailsEstimationsCommentsEntity entity = new DetailsEstimationsCommentsEntity();
        for (DetailsEstimationsCommentsEntity commentsEntity : commentsList) {
            if (commentsEntity.getDetailEstimatesId().equals(itemId)) {
                entity = commentsEntity;
                commentsList.remove(entity);
                break;
            }
        }
        final AlertDialog.Builder alert = new AlertDialog.Builder(context);

        alert.setMessage(context.getString(R.string.comments));

        final EditText input = new EditText(context);
        input.setTextColor(Color.BLACK);
        input.setImeOptions(EditorInfo.IME_FLAG_NO_EXTRACT_UI);
        if (entity.getComment() != null) {
            input.setText(entity.getComment());
        }
        alert.setView(input);

        final DetailsEstimationsCommentsEntity finalEntity = entity;
        alert.setPositiveButton(context.getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int whichButton) {
                        finalEntity.setComment(input.getText().toString());
                        finalEntity.setDetailEstimatesId(itemId);
                        finalEntity.setItemRefNumber(referenceNumber);
                        commentsList.add(finalEntity);
//                        new AddCommentsTask(context, entity).execute();
                    }
                });


        alert.setNegativeButton(context.getString(R.string.cancel), null);
        *//*alert.setNegativeButton(context.getString(R.string.cancel),
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (input.getText().toString() != null && !input.getText().toString().isEmpty()) {

                        }
                    }
                });*//*
        alert.show();
    }*/

    /*public List<DetailsEstimationsCommentsEntity> getCommentsList() {
        return commentsList;
    }*/
}