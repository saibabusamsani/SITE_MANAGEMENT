package com.leadwinner.gpms_upsida.recylerViewDiffUtils;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;

import com.leadwinner.gpms_upsida.dao.entity.PendingCountFullDetailsEntity;

import java.util.List;


public class NeedsActionModuleDiffUtils extends DiffUtil.Callback {

    private List<PendingCountFullDetailsEntity> oldList;
    private List<PendingCountFullDetailsEntity> newList;

    public NeedsActionModuleDiffUtils(List<PendingCountFullDetailsEntity> oldList, List<PendingCountFullDetailsEntity> newList) {

        this.oldList = oldList;
        this.newList = newList;
    }

    @Override
    public int getOldListSize() {
        return oldList.size();
    }

    @Override
    public int getNewListSize() {
        return newList.size();
    }

    @Override
    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        PendingCountFullDetailsEntity oldItem = oldList.get(oldItemPosition);
        PendingCountFullDetailsEntity newItem = newList.get(newItemPosition);
        // Compare the unique identifiers of the items
        return oldItem.getWinCode().equals(newItem.getWinCode());
    }

    @Override
    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        return true;
    }

    @Nullable
    @Override
    public Object getChangePayload(int oldItemPosition, int newItemPosition) {
        return super.getChangePayload(oldItemPosition, newItemPosition);
    }
}
