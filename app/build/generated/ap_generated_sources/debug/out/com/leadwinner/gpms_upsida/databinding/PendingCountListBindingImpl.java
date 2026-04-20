package com.leadwinner.gpms_upsida.databinding;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class PendingCountListBindingImpl extends PendingCountListBinding  {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.ll, 3);
    }
    // views
    @NonNull
    private final android.widget.LinearLayout mboundView0;
    // variables
    // values
    // listeners
    // Inverse Binding Event Handlers

    public PendingCountListBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 4, sIncludes, sViewsWithIds));
    }
    private PendingCountListBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0
            , (android.widget.TextView) bindings[1]
            , (android.widget.LinearLayout) bindings[3]
            , (android.widget.TextView) bindings[2]
            );
        this.countTv.setTag(null);
        this.mboundView0 = (android.widget.LinearLayout) bindings[0];
        this.mboundView0.setTag(null);
        this.typeNameTv.setTag(null);
        setRootTag(root);
        // listeners
        invalidateAll();
    }

    @Override
    public void invalidateAll() {
        synchronized(this) {
                mDirtyFlags = 0x2L;
        }
        requestRebind();
    }

    @Override
    public boolean hasPendingBindings() {
        synchronized(this) {
            if (mDirtyFlags != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean setVariable(int variableId, @Nullable Object variable)  {
        boolean variableSet = true;
        if (BR.count == variableId) {
            setCount((com.leadwinner.gpms_upsida.dao.entity.PendingCountDetailsEntity) variable);
        }
        else {
            variableSet = false;
        }
            return variableSet;
    }

    public void setCount(@Nullable com.leadwinner.gpms_upsida.dao.entity.PendingCountDetailsEntity Count) {
        this.mCount = Count;
        synchronized(this) {
            mDirtyFlags |= 0x1L;
        }
        notifyPropertyChanged(BR.count);
        super.requestRebind();
    }

    @Override
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        switch (localFieldId) {
        }
        return false;
    }

    @Override
    protected void executeBindings() {
        long dirtyFlags = 0;
        synchronized(this) {
            dirtyFlags = mDirtyFlags;
            mDirtyFlags = 0;
        }
        com.leadwinner.gpms_upsida.dao.entity.PendingCountDetailsEntity count = mCount;
        java.lang.String stringValueOfCountCount = null;
        int countCount = 0;
        java.lang.String countModuleName = null;

        if ((dirtyFlags & 0x3L) != 0) {



                if (count != null) {
                    // read count.count
                    countCount = count.getCount();
                    // read count.moduleName
                    countModuleName = count.getModuleName();
                }


                // read String.valueOf(count.count)
                stringValueOfCountCount = java.lang.String.valueOf(countCount);
        }
        // batch finished
        if ((dirtyFlags & 0x3L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.countTv, stringValueOfCountCount);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.typeNameTv, countModuleName);
        }
    }
    // Listener Stub Implementations
    // callback impls
    // dirty flag
    private  long mDirtyFlags = 0xffffffffffffffffL;
    /* flag mapping
        flag 0 (0x1L): count
        flag 1 (0x2L): null
    flag mapping end*/
    //end
}