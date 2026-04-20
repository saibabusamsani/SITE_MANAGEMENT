package com.leadwinner.gpms_upsida.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.RevisedASNListEntity;
import com.leadwinner.gpms_upsida.fragments.SanctionApprovalHistoryListFragment;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;


/**
 * Created by parvez on 10/01/2020.
 */
public class RevisedASNListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<RevisedASNListEntity> revisedASNListEntities;

    public RevisedASNListAdapter(Context context, List<RevisedASNListEntity> revisedASNListEntities) {
        inflater = LayoutInflater.from(context);
        this.revisedASNListEntities = revisedASNListEntities;
        this.context = context;
    }

    @Override
    public int getCount() {
        return revisedASNListEntities.size();
    }

    @Override
    public Object getItem(int position) {
        return revisedASNListEntities.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final RevisedASNListEntity revisedASNListEntity = (RevisedASNListEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.revised_list_item, parent, false);
            holder = new ViewHolder();
            holder.serial_no_tv = convertView.findViewById(R.id.serial_no_tv);
            holder.asn_number = convertView.findViewById(R.id.asn_number );
            holder.asn_amount = convertView.findViewById(R.id.asn_amount );
            holder.asn_date = convertView.findViewById(R.id.asn_date );
            holder.Year_Of_Sanction = convertView.findViewById(R.id.Year_Of_Sanction );
            holder.preliminary_estimate_amount = convertView.findViewById(R.id.preliminary_estimate_amount );
            holder.description_tv = convertView.findViewById(R.id.description_tv );
            holder.asn_document = convertView.findViewById(R.id.asn_document);
            holder.preliminary_estimate_document = convertView.findViewById(R.id.preliminary_estimate_document);
            holder.logs = convertView.findViewById(R.id.logs);
            holder.ic_log_img = convertView.findViewById(R.id.ic_log_img);
            holder.main_ll = convertView.findViewById(R.id.main_ll );


            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.main_ll.setBackgroundColor(Color.BLACK);
        holder.serial_no_tv.setText((position+1)+"");


        holder.asn_number.setText(revisedASNListEntity.getUdAsnNumber()+"");
        holder.asn_amount.setText(Utils.getAmount(revisedASNListEntity.getUdAsnAmount()));
        holder.asn_date.setText(DateAndTimeUtils.getTotalDateFormatted(revisedASNListEntity.getUdAsnDate()));
        holder.Year_Of_Sanction.setText(revisedASNListEntity.getYearOfSanction());
        holder.preliminary_estimate_amount.setText(Utils.getAmount(revisedASNListEntity.getPreliminaryEstAmount()));
        holder.description_tv.setText(revisedASNListEntity.getDescription());

         holder.asn_document.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 if (revisedASNListEntity.getUdAsnFile()!=null) {
                     try {
                         Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + revisedASNListEntity.getUdAsnFile()));
                         ((Activity)context).startActivity(browserIntent);
                     } catch (Exception e) {
                         Log.e(Utils.EXCEPTION,e.toString());
                     }
                 }
             }
         });
         holder.preliminary_estimate_document.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 if (revisedASNListEntity.getPreliminaryDocument()!=null) {
                     try {
                         Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(HttpHelper.IMAGE_URL + revisedASNListEntity.getPreliminaryDocument()));
                         ((Activity)context).startActivity(browserIntent);
                     } catch (Exception e) {
                         Log.e(Utils.EXCEPTION,e.toString());
                     }
                 }
             }
         });

         holder.logs.setVisibility(View.GONE);
         holder.ic_log_img.setVisibility(View.VISIBLE);
         holder.ic_log_img.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {

                 FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
                 Bundle bundle = new Bundle();
                 if (revisedASNListEntity != null) {
                     bundle.putString("detailedEstimateId", revisedASNListEntity.getId());
                     bundle.putString("winCode", revisedASNListEntity.getWinCode());
                     bundle.putString("referenceNumber", revisedASNListEntity.getId());
                 }
                 bundle.putString("workFlowType", "UDASN");
                 DialogFragment historyListFragment = SanctionApprovalHistoryListFragment.newInstance();
                 historyListFragment.setArguments(bundle);
                 FragmentTransaction fragmentTransaction1 = manager.beginTransaction();
                 historyListFragment.setCancelable(false);
                 historyListFragment.show(fragmentTransaction1, "Dialog");
             }
         });
        Utils.changeLableName(context, (ViewGroup) convertView);

        return convertView;
    }

    static class ViewHolder {
        private TextView serial_no_tv;
        private TextView asn_number;
        private TextView asn_amount;
        private TextView asn_date;
        private TextView Year_Of_Sanction;
        private TextView asn_document;
        private TextView preliminary_estimate_amount;
        private TextView preliminary_estimate_document;
        private TextView description_tv;
        private TextView logs;
        private ImageView ic_log_img;
        private LinearLayout main_ll;

    }


}
