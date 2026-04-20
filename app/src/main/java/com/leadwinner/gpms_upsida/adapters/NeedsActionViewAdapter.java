package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.PendingCountFullDetailsEntity;
import com.leadwinner.gpms_upsida.databinding.PendingCountDetailsListBinding;
import com.leadwinner.gpms_upsida.recylerViewDiffUtils.NeedsActionModuleDiffUtils;

import java.util.ArrayList;
import java.util.List;

public class NeedsActionViewAdapter extends RecyclerView.Adapter<NeedsActionViewAdapter.ViewHolder>  {
    private final List<PendingCountFullDetailsEntity> pendingCountFullDetailsEntityList=new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        PendingCountDetailsListBinding binding = DataBindingUtil.inflate
                (LayoutInflater.from(parent.getContext()), R.layout.pending_count_details_list, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        final PendingCountFullDetailsEntity pendingCountFullDetailsEntity = pendingCountFullDetailsEntityList.get(position);
        holder.binding.setPendingCountDetails(pendingCountFullDetailsEntity);


    }


    @Override
    public int getItemCount() {
        return pendingCountFullDetailsEntityList.size();
    }

    public void addData(List<PendingCountFullDetailsEntity> newPendingCountFullDetailsEntityList) {
        DiffUtil.Callback callback = new NeedsActionModuleDiffUtils(pendingCountFullDetailsEntityList, newPendingCountFullDetailsEntityList);
        DiffUtil.DiffResult result = DiffUtil.calculateDiff(callback);
        this.pendingCountFullDetailsEntityList.clear();
        pendingCountFullDetailsEntityList.addAll(newPendingCountFullDetailsEntityList);
        result.dispatchUpdatesTo(this);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        private  PendingCountDetailsListBinding binding;

        public ViewHolder(PendingCountDetailsListBinding binding) {
            super(binding.getRoot());
            this.binding=binding;
        }

    }
}
