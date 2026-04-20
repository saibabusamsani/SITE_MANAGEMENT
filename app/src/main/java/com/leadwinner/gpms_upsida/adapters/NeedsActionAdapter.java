package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.PendingCountDetailsEntity;
import com.leadwinner.gpms_upsida.databinding.PendingCountListBinding;

import java.util.List;

public class NeedsActionAdapter extends RecyclerView.Adapter<NeedsActionAdapter.ViewHolder> {

    private final List<PendingCountDetailsEntity> pendingCountDetailsEntityList;
    private ItemClickListener itemClickListener;

    public NeedsActionAdapter(List<PendingCountDetailsEntity> pendingCountDetailsEntityList,ItemClickListener itemClickListener) {
        this.pendingCountDetailsEntityList = pendingCountDetailsEntityList;
        this.itemClickListener = itemClickListener;


    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        PendingCountListBinding binding = DataBindingUtil.inflate
                (LayoutInflater.from(parent.getContext()), R.layout.pending_count_list, parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        final PendingCountDetailsEntity pendingCountDetailsEntity = pendingCountDetailsEntityList.get(position);
       holder.binding.setCount(pendingCountDetailsEntity);
        holder.itemView.setOnClickListener(v -> itemClickListener.onItemClick(pendingCountDetailsEntity));


    }


    @Override
    public int getItemCount() {
        return pendingCountDetailsEntityList.size();
    }


    public interface ItemClickListener {
        void onItemClick(PendingCountDetailsEntity pendingCountDetailsEntity);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        private  PendingCountListBinding binding;

        public ViewHolder(PendingCountListBinding binding) {
            super(binding.getRoot());
            this.binding=binding;
        }

    }
}
