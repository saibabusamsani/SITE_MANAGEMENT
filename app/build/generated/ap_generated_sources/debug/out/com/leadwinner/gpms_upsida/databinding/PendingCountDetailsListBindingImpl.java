package com.leadwinner.gpms_upsida.databinding;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class PendingCountDetailsListBindingImpl extends PendingCountDetailsListBinding  {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.card_view, 10);
        sViewsWithIds.put(R.id.tb_wincode, 11);
        sViewsWithIds.put(R.id.win_lbl_tv, 12);
        sViewsWithIds.put(R.id.inspection_number_tr, 13);
        sViewsWithIds.put(R.id.statusTr, 14);
    }
    // views
    @NonNull
    private final android.widget.LinearLayout mboundView0;
    @NonNull
    private final android.widget.TextView mboundView1;
    @NonNull
    private final android.widget.TextView mboundView2;
    @NonNull
    private final android.widget.TextView mboundView3;
    @NonNull
    private final android.widget.TextView mboundView5;
    @NonNull
    private final android.widget.TextView mboundView6;
    @NonNull
    private final android.widget.TextView mboundView7;
    @NonNull
    private final android.widget.TextView mboundView8;
    // variables
    // values
    // listeners
    // Inverse Binding Event Handlers

    public PendingCountDetailsListBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 15, sIncludes, sViewsWithIds));
    }
    private PendingCountDetailsListBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0
            , (androidx.cardview.widget.CardView) bindings[10]
            , (android.widget.TextView) bindings[4]
            , (android.widget.TableRow) bindings[13]
            , (android.widget.TableRow) bindings[14]
            , (android.widget.TextView) bindings[9]
            , (android.widget.TableRow) bindings[11]
            , (android.widget.TextView) bindings[12]
            );
        this.categoryTv.setTag(null);
        this.mboundView0 = (android.widget.LinearLayout) bindings[0];
        this.mboundView0.setTag(null);
        this.mboundView1 = (android.widget.TextView) bindings[1];
        this.mboundView1.setTag(null);
        this.mboundView2 = (android.widget.TextView) bindings[2];
        this.mboundView2.setTag(null);
        this.mboundView3 = (android.widget.TextView) bindings[3];
        this.mboundView3.setTag(null);
        this.mboundView5 = (android.widget.TextView) bindings[5];
        this.mboundView5.setTag(null);
        this.mboundView6 = (android.widget.TextView) bindings[6];
        this.mboundView6.setTag(null);
        this.mboundView7 = (android.widget.TextView) bindings[7];
        this.mboundView7.setTag(null);
        this.mboundView8 = (android.widget.TextView) bindings[8];
        this.mboundView8.setTag(null);
        this.statusTv.setTag(null);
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
        if (BR.pendingCountDetails == variableId) {
            setPendingCountDetails((com.leadwinner.gpms_upsida.dao.entity.PendingCountFullDetailsEntity) variable);
        }
        else {
            variableSet = false;
        }
            return variableSet;
    }

    public void setPendingCountDetails(@Nullable com.leadwinner.gpms_upsida.dao.entity.PendingCountFullDetailsEntity PendingCountDetails) {
        this.mPendingCountDetails = PendingCountDetails;
        synchronized(this) {
            mDirtyFlags |= 0x1L;
        }
        notifyPropertyChanged(BR.pendingCountDetails);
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
        java.lang.String pendingCountDetailsFileNumber = null;
        boolean pendingCountDetailsWinCodeJavaLangObjectNull = false;
        java.lang.String pendingCountDetailsCurrentApproverNameJavaLangObjectNullJavaLangStringPendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignationJavaLangString = null;
        java.lang.String pendingCountDetailsClientName = null;
        java.lang.String pendingCountDetailsCurrentApproverName = null;
        java.lang.String pendingCountDetailsNextApproverName = null;
        java.lang.String pendingCountDetailsClientNameJavaLangObjectNullJavaLangStringPendingCountDetailsClientName = null;
        boolean pendingCountDetailsUlbNameJavaLangObjectNull = false;
        java.lang.String pendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignationJavaLangString = null;
        java.lang.String pendingCountDetailsWorkNameJavaLangObjectNullJavaLangStringPendingCountDetailsWorkName = null;
        java.lang.String pendingCountDetailsWorkName = null;
        java.lang.String pendingCountDetailsFileNumberJavaLangObjectNullJavaLangStringPendingCountDetailsFileNumber = null;
        java.lang.String pendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignationJavaLangString = null;
        com.leadwinner.gpms_upsida.dao.entity.PendingCountFullDetailsEntity pendingCountDetails = mPendingCountDetails;
        boolean pendingCountDetailsStatusJavaLangObjectNull = false;
        boolean pendingCountDetailsMainCategoryJavaLangObjectNull = false;
        java.lang.String pendingCountDetailsCurrentApproverDesignation = null;
        java.lang.String pendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignation = null;
        java.lang.String pendingCountDetailsCurrentApproverNameJavaLangObjectNullJavaLangStringPendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignationJavaLangString = null;
        java.lang.String pendingCountDetailsStatusJavaLangObjectNullJavaLangStringPendingCountDetailsStatus = null;
        java.lang.String pendingCountDetailsNextApproverDesignation = null;
        java.lang.String pendingCountDetailsUlbNameJavaLangObjectNullJavaLangStringPendingCountDetailsUlbName = null;
        boolean pendingCountDetailsFileNumberJavaLangObjectNull = false;
        java.lang.String pendingCountDetailsCurrentApproverNameJavaLangString = null;
        java.lang.String pendingCountDetailsWinCodeJavaLangObjectNullJavaLangStringPendingCountDetailsWinCode = null;
        java.lang.String pendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignation = null;
        java.lang.String pendingCountDetailsMainCategoryJavaLangObjectNullJavaLangStringPendingCountDetailsMainCategory = null;
        java.lang.String pendingCountDetailsWinCode = null;
        java.lang.String pendingCountDetailsStatus = null;
        java.lang.String pendingCountDetailsUlbName = null;
        boolean pendingCountDetailsWorkNameJavaLangObjectNull = false;
        java.lang.String pendingCountDetailsMainCategory = null;
        boolean pendingCountDetailsCurrentApproverNameJavaLangObjectNull = false;
        boolean pendingCountDetailsClientNameJavaLangObjectNull = false;
        java.lang.String pendingCountDetailsNextApproverNameJavaLangString = null;

        if ((dirtyFlags & 0x3L) != 0) {



                if (pendingCountDetails != null) {
                    // read pendingCountDetails.fileNumber
                    pendingCountDetailsFileNumber = pendingCountDetails.getFileNumber();
                    // read pendingCountDetails.clientName
                    pendingCountDetailsClientName = pendingCountDetails.getClientName();
                    // read pendingCountDetails.currentApproverName
                    pendingCountDetailsCurrentApproverName = pendingCountDetails.getCurrentApproverName();
                    // read pendingCountDetails.workName
                    pendingCountDetailsWorkName = pendingCountDetails.getWorkName();
                    // read pendingCountDetails.winCode
                    pendingCountDetailsWinCode = pendingCountDetails.getWinCode();
                    // read pendingCountDetails.status
                    pendingCountDetailsStatus = pendingCountDetails.getStatus();
                    // read pendingCountDetails.ulbName
                    pendingCountDetailsUlbName = pendingCountDetails.getUlbName();
                    // read pendingCountDetails.mainCategory
                    pendingCountDetailsMainCategory = pendingCountDetails.getMainCategory();
                }


                // read pendingCountDetails.fileNumber == null
                pendingCountDetailsFileNumberJavaLangObjectNull = (pendingCountDetailsFileNumber) == (null);
                // read pendingCountDetails.clientName == null
                pendingCountDetailsClientNameJavaLangObjectNull = (pendingCountDetailsClientName) == (null);
                // read pendingCountDetails.currentApproverName == null
                pendingCountDetailsCurrentApproverNameJavaLangObjectNull = (pendingCountDetailsCurrentApproverName) == (null);
                // read pendingCountDetails.workName == null
                pendingCountDetailsWorkNameJavaLangObjectNull = (pendingCountDetailsWorkName) == (null);
                // read pendingCountDetails.winCode == null
                pendingCountDetailsWinCodeJavaLangObjectNull = (pendingCountDetailsWinCode) == (null);
                // read pendingCountDetails.status == null
                pendingCountDetailsStatusJavaLangObjectNull = (pendingCountDetailsStatus) == (null);
                // read pendingCountDetails.ulbName == null
                pendingCountDetailsUlbNameJavaLangObjectNull = (pendingCountDetailsUlbName) == (null);
                // read pendingCountDetails.mainCategory == null
                pendingCountDetailsMainCategoryJavaLangObjectNull = (pendingCountDetailsMainCategory) == (null);
            if((dirtyFlags & 0x3L) != 0) {
                if(pendingCountDetailsFileNumberJavaLangObjectNull) {
                        dirtyFlags |= 0x200L;
                }
                else {
                        dirtyFlags |= 0x100L;
                }
            }
            if((dirtyFlags & 0x3L) != 0) {
                if(pendingCountDetailsClientNameJavaLangObjectNull) {
                        dirtyFlags |= 0x20L;
                }
                else {
                        dirtyFlags |= 0x10L;
                }
            }
            if((dirtyFlags & 0x3L) != 0) {
                if(pendingCountDetailsCurrentApproverNameJavaLangObjectNull) {
                        dirtyFlags |= 0x8L;
                        dirtyFlags |= 0x800L;
                }
                else {
                        dirtyFlags |= 0x4L;
                        dirtyFlags |= 0x400L;
                }
            }
            if((dirtyFlags & 0x3L) != 0) {
                if(pendingCountDetailsWorkNameJavaLangObjectNull) {
                        dirtyFlags |= 0x80L;
                }
                else {
                        dirtyFlags |= 0x40L;
                }
            }
            if((dirtyFlags & 0x3L) != 0) {
                if(pendingCountDetailsWinCodeJavaLangObjectNull) {
                        dirtyFlags |= 0x20000L;
                }
                else {
                        dirtyFlags |= 0x10000L;
                }
            }
            if((dirtyFlags & 0x3L) != 0) {
                if(pendingCountDetailsStatusJavaLangObjectNull) {
                        dirtyFlags |= 0x2000L;
                }
                else {
                        dirtyFlags |= 0x1000L;
                }
            }
            if((dirtyFlags & 0x3L) != 0) {
                if(pendingCountDetailsUlbNameJavaLangObjectNull) {
                        dirtyFlags |= 0x8000L;
                }
                else {
                        dirtyFlags |= 0x4000L;
                }
            }
            if((dirtyFlags & 0x3L) != 0) {
                if(pendingCountDetailsMainCategoryJavaLangObjectNull) {
                        dirtyFlags |= 0x80000L;
                }
                else {
                        dirtyFlags |= 0x40000L;
                }
            }
        }
        // batch finished

        if ((dirtyFlags & 0x400L) != 0) {

                if (pendingCountDetails != null) {
                    // read pendingCountDetails.nextApproverName
                    pendingCountDetailsNextApproverName = pendingCountDetails.getNextApproverName();
                    // read pendingCountDetails.nextApproverDesignation
                    pendingCountDetailsNextApproverDesignation = pendingCountDetails.getNextApproverDesignation();
                }


                // read (pendingCountDetails.nextApproverName) + ("(")
                pendingCountDetailsNextApproverNameJavaLangString = (pendingCountDetailsNextApproverName) + ("(");


                // read ((pendingCountDetails.nextApproverName) + ("(")) + (pendingCountDetails.nextApproverDesignation)
                pendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignation = (pendingCountDetailsNextApproverNameJavaLangString) + (pendingCountDetailsNextApproverDesignation);


                // read (((pendingCountDetails.nextApproverName) + ("(")) + (pendingCountDetails.nextApproverDesignation)) + (")")
                pendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignationJavaLangString = (pendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignation) + (")");
        }
        if ((dirtyFlags & 0x3L) != 0) {

                // read pendingCountDetails.clientName == null ? "-" : pendingCountDetails.clientName
                pendingCountDetailsClientNameJavaLangObjectNullJavaLangStringPendingCountDetailsClientName = ((pendingCountDetailsClientNameJavaLangObjectNull) ? ("-") : (pendingCountDetailsClientName));
                // read pendingCountDetails.workName == null ? "-" : pendingCountDetails.workName
                pendingCountDetailsWorkNameJavaLangObjectNullJavaLangStringPendingCountDetailsWorkName = ((pendingCountDetailsWorkNameJavaLangObjectNull) ? ("-") : (pendingCountDetailsWorkName));
                // read pendingCountDetails.fileNumber == null ? "-" : pendingCountDetails.fileNumber
                pendingCountDetailsFileNumberJavaLangObjectNullJavaLangStringPendingCountDetailsFileNumber = ((pendingCountDetailsFileNumberJavaLangObjectNull) ? ("-") : (pendingCountDetailsFileNumber));
                // read pendingCountDetails.status == null ? "-" : pendingCountDetails.status
                pendingCountDetailsStatusJavaLangObjectNullJavaLangStringPendingCountDetailsStatus = ((pendingCountDetailsStatusJavaLangObjectNull) ? ("-") : (pendingCountDetailsStatus));
                // read pendingCountDetails.ulbName == null ? "-" : pendingCountDetails.ulbName
                pendingCountDetailsUlbNameJavaLangObjectNullJavaLangStringPendingCountDetailsUlbName = ((pendingCountDetailsUlbNameJavaLangObjectNull) ? ("-") : (pendingCountDetailsUlbName));
                // read pendingCountDetails.winCode == null ? "-" : pendingCountDetails.winCode
                pendingCountDetailsWinCodeJavaLangObjectNullJavaLangStringPendingCountDetailsWinCode = ((pendingCountDetailsWinCodeJavaLangObjectNull) ? ("-") : (pendingCountDetailsWinCode));
                // read pendingCountDetails.mainCategory == null ? "-" : pendingCountDetails.mainCategory
                pendingCountDetailsMainCategoryJavaLangObjectNullJavaLangStringPendingCountDetailsMainCategory = ((pendingCountDetailsMainCategoryJavaLangObjectNull) ? ("-") : (pendingCountDetailsMainCategory));
        }
        if ((dirtyFlags & 0x4L) != 0) {

                if (pendingCountDetails != null) {
                    // read pendingCountDetails.currentApproverDesignation
                    pendingCountDetailsCurrentApproverDesignation = pendingCountDetails.getCurrentApproverDesignation();
                }
                // read (pendingCountDetails.currentApproverName) + ("(")
                pendingCountDetailsCurrentApproverNameJavaLangString = (pendingCountDetailsCurrentApproverName) + ("(");


                // read ((pendingCountDetails.currentApproverName) + ("(")) + (pendingCountDetails.currentApproverDesignation)
                pendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignation = (pendingCountDetailsCurrentApproverNameJavaLangString) + (pendingCountDetailsCurrentApproverDesignation);


                // read (((pendingCountDetails.currentApproverName) + ("(")) + (pendingCountDetails.currentApproverDesignation)) + (")")
                pendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignationJavaLangString = (pendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignation) + (")");
        }

        if ((dirtyFlags & 0x3L) != 0) {

                // read pendingCountDetails.currentApproverName == null ? "-" : (((pendingCountDetails.currentApproverName) + ("(")) + (pendingCountDetails.currentApproverDesignation)) + (")")
                pendingCountDetailsCurrentApproverNameJavaLangObjectNullJavaLangStringPendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignationJavaLangString = ((pendingCountDetailsCurrentApproverNameJavaLangObjectNull) ? ("-") : (pendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignationJavaLangString));
                // read pendingCountDetails.currentApproverName == null ? "-" : (((pendingCountDetails.nextApproverName) + ("(")) + (pendingCountDetails.nextApproverDesignation)) + (")")
                pendingCountDetailsCurrentApproverNameJavaLangObjectNullJavaLangStringPendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignationJavaLangString = ((pendingCountDetailsCurrentApproverNameJavaLangObjectNull) ? ("-") : (pendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignationJavaLangString));
        }
        // batch finished
        if ((dirtyFlags & 0x3L) != 0) {
            // api target 1

            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.categoryTv, pendingCountDetailsClientNameJavaLangObjectNullJavaLangStringPendingCountDetailsClientName);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.mboundView1, pendingCountDetailsWinCodeJavaLangObjectNullJavaLangStringPendingCountDetailsWinCode);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.mboundView2, pendingCountDetailsWorkNameJavaLangObjectNullJavaLangStringPendingCountDetailsWorkName);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.mboundView3, pendingCountDetailsFileNumberJavaLangObjectNullJavaLangStringPendingCountDetailsFileNumber);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.mboundView5, pendingCountDetailsMainCategoryJavaLangObjectNullJavaLangStringPendingCountDetailsMainCategory);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.mboundView6, pendingCountDetailsUlbNameJavaLangObjectNullJavaLangStringPendingCountDetailsUlbName);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.mboundView7, pendingCountDetailsCurrentApproverNameJavaLangObjectNullJavaLangStringPendingCountDetailsCurrentApproverNameJavaLangStringPendingCountDetailsCurrentApproverDesignationJavaLangString);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.mboundView8, pendingCountDetailsCurrentApproverNameJavaLangObjectNullJavaLangStringPendingCountDetailsNextApproverNameJavaLangStringPendingCountDetailsNextApproverDesignationJavaLangString);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.statusTv, pendingCountDetailsStatusJavaLangObjectNullJavaLangStringPendingCountDetailsStatus);
        }
    }
    // Listener Stub Implementations
    // callback impls
    // dirty flag
    private  long mDirtyFlags = 0xffffffffffffffffL;
    /* flag mapping
        flag 0 (0x1L): pendingCountDetails
        flag 1 (0x2L): null
        flag 2 (0x3L): pendingCountDetails.currentApproverName == null ? "-" : (((pendingCountDetails.currentApproverName) + ("(")) + (pendingCountDetails.currentApproverDesignation)) + (")")
        flag 3 (0x4L): pendingCountDetails.currentApproverName == null ? "-" : (((pendingCountDetails.currentApproverName) + ("(")) + (pendingCountDetails.currentApproverDesignation)) + (")")
        flag 4 (0x5L): pendingCountDetails.clientName == null ? "-" : pendingCountDetails.clientName
        flag 5 (0x6L): pendingCountDetails.clientName == null ? "-" : pendingCountDetails.clientName
        flag 6 (0x7L): pendingCountDetails.workName == null ? "-" : pendingCountDetails.workName
        flag 7 (0x8L): pendingCountDetails.workName == null ? "-" : pendingCountDetails.workName
        flag 8 (0x9L): pendingCountDetails.fileNumber == null ? "-" : pendingCountDetails.fileNumber
        flag 9 (0xaL): pendingCountDetails.fileNumber == null ? "-" : pendingCountDetails.fileNumber
        flag 10 (0xbL): pendingCountDetails.currentApproverName == null ? "-" : (((pendingCountDetails.nextApproverName) + ("(")) + (pendingCountDetails.nextApproverDesignation)) + (")")
        flag 11 (0xcL): pendingCountDetails.currentApproverName == null ? "-" : (((pendingCountDetails.nextApproverName) + ("(")) + (pendingCountDetails.nextApproverDesignation)) + (")")
        flag 12 (0xdL): pendingCountDetails.status == null ? "-" : pendingCountDetails.status
        flag 13 (0xeL): pendingCountDetails.status == null ? "-" : pendingCountDetails.status
        flag 14 (0xfL): pendingCountDetails.ulbName == null ? "-" : pendingCountDetails.ulbName
        flag 15 (0x10L): pendingCountDetails.ulbName == null ? "-" : pendingCountDetails.ulbName
        flag 16 (0x11L): pendingCountDetails.winCode == null ? "-" : pendingCountDetails.winCode
        flag 17 (0x12L): pendingCountDetails.winCode == null ? "-" : pendingCountDetails.winCode
        flag 18 (0x13L): pendingCountDetails.mainCategory == null ? "-" : pendingCountDetails.mainCategory
        flag 19 (0x14L): pendingCountDetails.mainCategory == null ? "-" : pendingCountDetails.mainCategory
    flag mapping end*/
    //end
}