package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.gson.Gson;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.ULBAndDesignationListActivity;
import com.leadwinner.gpms_upsida.dao.entity.LoginResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.SPHelper;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

public class ULBAndDesignationAdapter extends RecyclerView.Adapter<ULBAndDesignationAdapter.MyViewHolder> {

    private final List<ULBEntity> ulbDesignationEntityList;
    private Context context;

    public ULBAndDesignationAdapter(List<ULBEntity> ulbDesignationEntityList, Context context) {
        this.context = context;
        this.ulbDesignationEntityList = ulbDesignationEntityList;
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        public final TextView designation_tv;
        public final TextView ulbname_tv;
        public final TextView status_tv, noOfWorks_tv;
        public final TextView start_date_tv;
        public final TextView end_date_tv;
        public final LinearLayout ulb_designation_item_ll;

        public MyViewHolder(View view) {
            super(view);

            context = view.getContext();
            designation_tv = (TextView) view.findViewById(R.id.designation_tv);
            ulbname_tv = (TextView) view.findViewById(R.id.ulbname_tv);
            status_tv = (TextView) view.findViewById(R.id.status_tv);
            start_date_tv = (TextView) view.findViewById(R.id.start_date_tv);
            end_date_tv = (TextView) view.findViewById(R.id.end_date_tv);
            ulb_designation_item_ll = (LinearLayout) view.findViewById(R.id.ulb_designation_item_ll);
            noOfWorks_tv = (TextView) view.findViewById(R.id.noOfWorks_tv);
        }
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.ulb_designation_item, parent, false);

        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        final ULBEntity ulbDesignationEntity = ulbDesignationEntityList.get(position);
        holder.designation_tv.setText(ulbDesignationEntity.getDesignationName());
        holder.ulbname_tv.setText(ulbDesignationEntity.getUlbName());

        holder.noOfWorks_tv.setText("Total works: " + ulbDesignationEntity.getTotalWorks());
        if (ulbDesignationEntity.isActiveStatus()) {
            holder.status_tv.setText("Status  : " + context.getResources().getString(R.string.active));
            holder.designation_tv.setTextColor(context.getResources().getColor(R.color.green_button));
        } else if (!ulbDesignationEntity.isActiveStatus()) {
            holder.status_tv.setText("Status  : " + context.getResources().getString(R.string.in_active));
            holder.designation_tv.setTextColor(context.getResources().getColor(R.color.red));

        }

        if (ulbDesignationEntity.getFromDate() != 0) {
            holder.start_date_tv.setText("Start date  : " + DateAndTimeUtils.getTotalDateFormatted(ulbDesignationEntity.getFromDate()));
        }
        if (ulbDesignationEntity.getToDate() != 0) {
            holder.end_date_tv.setText("End date  : " + DateAndTimeUtils.getTotalDateFormatted(ulbDesignationEntity.getToDate()));
        }
        holder.ulb_designation_item_ll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                /*
                * When we click on list item we are passing selected designation id, designationName,
                * and designation Id to shared Pref becuase we using designation id ASN,TSN..etc.
                * */

                LoginResponseEntity loginDetails = Utils.getLoginDetails(context);
                loginDetails.setEmployeeDesignationId(ulbDesignationEntity.getEmployeeDesignationId());
                loginDetails.setDesignation(ulbDesignationEntity.getDesignationName());
                loginDetails.setDesignationId(ulbDesignationEntity.getDesignationId());
                loginDetails.setUlbCode(ulbDesignationEntity.getUlbCode());
                loginDetails.setUlbGradeId(ulbDesignationEntity.getUlbGradeId());
                loginDetails.setBoundaryLatLng(ulbDesignationEntity.getBoundaryLatLng());

              /*  SharedPreferences preferences = Utils.getGCMPreferences(context);
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString(context.getString(R.string.pref_login_details), new Gson().toJson(loginDetails));
                editor.commit();*/
                SPHelper.setSP(context, context.getString(R.string.pref_login_details), new Gson().toJson(loginDetails));


                Intent intent = new Intent();
                intent.setClass(context, MainActivity.class);
                //intent.putExtra("login_details", empid);
                context.startActivity(intent);
                ((ULBAndDesignationListActivity) context).finish();
                SPHelper.setSP(context, "empDesgId", ulbDesignationEntity.getEmployeeDesignationId());
                SPHelper.setSP(context, "ulbCodeLogo", ulbDesignationEntity.getUlbCode());
                SPHelper.setActiveUserSP(context, "isActiveUser",ulbDesignationEntity.isActiveStatus());

            }
        });
    }

    @Override
    public int getItemCount() {
        return ulbDesignationEntityList.size();
    }
}
