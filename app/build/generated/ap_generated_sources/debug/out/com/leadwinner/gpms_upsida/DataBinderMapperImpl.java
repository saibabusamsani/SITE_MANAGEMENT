package com.leadwinner.gpms_upsida;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.leadwinner.gpms_upsida.databinding.BindinglistBindingImpl;
import com.leadwinner.gpms_upsida.databinding.CreateContactsupportDailogBindingImpl;
import com.leadwinner.gpms_upsida.databinding.CreateFailureDialogBindingImpl;
import com.leadwinner.gpms_upsida.databinding.NoInternetConnectionBindingImpl;
import com.leadwinner.gpms_upsida.databinding.NodataFoundLayoutBindingImpl;
import com.leadwinner.gpms_upsida.databinding.PendingCountDetailsListBindingImpl;
import com.leadwinner.gpms_upsida.databinding.PendingCountListBindingImpl;
import java.lang.IllegalArgumentException;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.RuntimeException;
import java.lang.String;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
  private static final int LAYOUT_BINDINGLIST = 1;

  private static final int LAYOUT_CREATECONTACTSUPPORTDAILOG = 2;

  private static final int LAYOUT_CREATEFAILUREDIALOG = 3;

  private static final int LAYOUT_NOINTERNETCONNECTION = 4;

  private static final int LAYOUT_NODATAFOUNDLAYOUT = 5;

  private static final int LAYOUT_PENDINGCOUNTDETAILSLIST = 6;

  private static final int LAYOUT_PENDINGCOUNTLIST = 7;

  private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(7);

  static {
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.leadwinner.gpms_upsida.R.layout.bindinglist, LAYOUT_BINDINGLIST);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.leadwinner.gpms_upsida.R.layout.create_contactsupport_dailog, LAYOUT_CREATECONTACTSUPPORTDAILOG);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.leadwinner.gpms_upsida.R.layout.create_failure_dialog, LAYOUT_CREATEFAILUREDIALOG);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.leadwinner.gpms_upsida.R.layout.no_internet_connection, LAYOUT_NOINTERNETCONNECTION);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.leadwinner.gpms_upsida.R.layout.nodata_found_layout, LAYOUT_NODATAFOUNDLAYOUT);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.leadwinner.gpms_upsida.R.layout.pending_count_details_list, LAYOUT_PENDINGCOUNTDETAILSLIST);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.leadwinner.gpms_upsida.R.layout.pending_count_list, LAYOUT_PENDINGCOUNTLIST);
  }

  @Override
  public ViewDataBinding getDataBinder(DataBindingComponent component, View view, int layoutId) {
    int localizedLayoutId = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
    if(localizedLayoutId > 0) {
      final Object tag = view.getTag();
      if(tag == null) {
        throw new RuntimeException("view must have a tag");
      }
      switch(localizedLayoutId) {
        case  LAYOUT_BINDINGLIST: {
          if ("layout/bindinglist_0".equals(tag)) {
            return new BindinglistBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for bindinglist is invalid. Received: " + tag);
        }
        case  LAYOUT_CREATECONTACTSUPPORTDAILOG: {
          if ("layout/create_contactsupport_dailog_0".equals(tag)) {
            return new CreateContactsupportDailogBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for create_contactsupport_dailog is invalid. Received: " + tag);
        }
        case  LAYOUT_CREATEFAILUREDIALOG: {
          if ("layout/create_failure_dialog_0".equals(tag)) {
            return new CreateFailureDialogBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for create_failure_dialog is invalid. Received: " + tag);
        }
        case  LAYOUT_NOINTERNETCONNECTION: {
          if ("layout-mdpi/no_internet_connection_0".equals(tag)) {
            return new NoInternetConnectionBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for no_internet_connection is invalid. Received: " + tag);
        }
        case  LAYOUT_NODATAFOUNDLAYOUT: {
          if ("layout/nodata_found_layout_0".equals(tag)) {
            return new NodataFoundLayoutBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for nodata_found_layout is invalid. Received: " + tag);
        }
        case  LAYOUT_PENDINGCOUNTDETAILSLIST: {
          if ("layout/pending_count_details_list_0".equals(tag)) {
            return new PendingCountDetailsListBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for pending_count_details_list is invalid. Received: " + tag);
        }
        case  LAYOUT_PENDINGCOUNTLIST: {
          if ("layout/pending_count_list_0".equals(tag)) {
            return new PendingCountListBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for pending_count_list is invalid. Received: " + tag);
        }
      }
    }
    return null;
  }

  @Override
  public ViewDataBinding getDataBinder(DataBindingComponent component, View[] views, int layoutId) {
    if(views == null || views.length == 0) {
      return null;
    }
    int localizedLayoutId = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
    if(localizedLayoutId > 0) {
      final Object tag = views[0].getTag();
      if(tag == null) {
        throw new RuntimeException("view must have a tag");
      }
      switch(localizedLayoutId) {
      }
    }
    return null;
  }

  @Override
  public int getLayoutId(String tag) {
    if (tag == null) {
      return 0;
    }
    Integer tmpVal = InnerLayoutIdLookup.sKeys.get(tag);
    return tmpVal == null ? 0 : tmpVal;
  }

  @Override
  public String convertBrIdToString(int localId) {
    String tmpVal = InnerBrLookup.sKeys.get(localId);
    return tmpVal;
  }

  @Override
  public List<DataBinderMapper> collectDependencies() {
    ArrayList<DataBinderMapper> result = new ArrayList<DataBinderMapper>(1);
    result.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
    return result;
  }

  private static class InnerBrLookup {
    static final SparseArray<String> sKeys = new SparseArray<String>(3);

    static {
      sKeys.put(0, "_all");
      sKeys.put(1, "count");
      sKeys.put(2, "pendingCountDetails");
    }
  }

  private static class InnerLayoutIdLookup {
    static final HashMap<String, Integer> sKeys = new HashMap<String, Integer>(7);

    static {
      sKeys.put("layout/bindinglist_0", com.leadwinner.gpms_upsida.R.layout.bindinglist);
      sKeys.put("layout/create_contactsupport_dailog_0", com.leadwinner.gpms_upsida.R.layout.create_contactsupport_dailog);
      sKeys.put("layout/create_failure_dialog_0", com.leadwinner.gpms_upsida.R.layout.create_failure_dialog);
      sKeys.put("layout-mdpi/no_internet_connection_0", com.leadwinner.gpms_upsida.R.layout.no_internet_connection);
      sKeys.put("layout/nodata_found_layout_0", com.leadwinner.gpms_upsida.R.layout.nodata_found_layout);
      sKeys.put("layout/pending_count_details_list_0", com.leadwinner.gpms_upsida.R.layout.pending_count_details_list);
      sKeys.put("layout/pending_count_list_0", com.leadwinner.gpms_upsida.R.layout.pending_count_list);
    }
  }
}
