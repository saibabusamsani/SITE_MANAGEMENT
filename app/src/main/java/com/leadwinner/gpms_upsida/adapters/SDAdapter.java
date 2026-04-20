package com.leadwinner.gpms_upsida.adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.SDEntity;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.List;

public class SDAdapter extends RecyclerView.Adapter<SDAdapter.ViewHolder> {
    private final List<SDEntity> sdEntities;
    private final Context context;

    public SDAdapter(Context context,List<SDEntity> sdEntities) {
        this.sdEntities = sdEntities;
        this.context= context;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sd_list_item, parent, false);
        //   context = view.getContext();

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SDEntity entity = sdEntities.get(position);
        holder.sno.setText(MessageFormat.format("{0}", position + 1));
        if (entity.getWinCode() != null) {
            holder.winCode.setText(entity.getWinCode());
        } else {
            holder.winCode.setText("---");
        }
        if (entity.getUlbName() != null) {
            holder.zone.setText(entity.getUlbName());
        } else {
            holder.zone.setText("---");
        }
        if (entity.getFileNumber() != null) {
            holder.fileNumber.setText(entity.getFileNumber());
        } else {
            holder.fileNumber.setText("---");
        }
        if (entity.getContractorName() != null) {
            holder.contractor.setText(entity.getContractorName());
        } else {
            holder.contractor.setText("---");
        }
        if (entity.getEstimatedContractValue() != 0) {
            holder.ecv.setText(Utils.getAmount(entity.getEstimatedContractValue()));
        } else {
            holder.ecv.setText("---");
        }
        if (entity.getAgreementAmount() != 0) {
            holder.agrrementAmount.setText(Utils.getAmount(entity.getAgreementAmount()));
        } else {
            holder.agrrementAmount.setText("---");
        }

        holder.releaseAmount.setText(Utils.getAmount(entity.getUpToDatePaidAmount()));
        holder.uptodateAmount.setText(Utils.getAmount(entity.getTotalSDAmount() - entity.getUpToDatePaidAmount()));
        if (entity.getTotalSDAmount() != 0) {
            holder.totalSDAmount.setText(Utils.getAmount(entity.getTotalSDAmount()));
        } else {
            holder.totalSDAmount.setText("---");
        }
        holder.winCode.setOnClickListener(view -> Utils.showContentDialog(view.getContext(), entity.getWorkName()));


    }

    @Override
    public int getItemCount() {
        return sdEntities.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView sno;
        private final TextView winCode;
        private final TextView zone;
        private final TextView fileNumber;
        private final TextView contractor;
        private final TextView ecv;
        private final TextView agrrementAmount;
        private final TextView releaseAmount;
        private final TextView uptodateAmount;
        private final TextView totalSDAmount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.sno = itemView.findViewById(R.id.sno);
            this.winCode = itemView.findViewById(R.id.winCode_workname_label);
            this.ecv = itemView.findViewById(R.id.evc);
            this.zone = itemView.findViewById(R.id.zone);
            this.fileNumber = itemView.findViewById(R.id.sdNo);
            this.contractor = itemView.findViewById(R.id.contractorName);
            this.agrrementAmount = itemView.findViewById(R.id.agreement_amount);
            this.releaseAmount = itemView.findViewById(R.id.releasedAmount);
            this.uptodateAmount = itemView.findViewById(R.id.uptodateAmount);
            this.totalSDAmount = itemView.findViewById(R.id.totalAmount);
        }
    }
}

