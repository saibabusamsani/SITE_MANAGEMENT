package com.leadwinner.gpms_upsida.fragments;

import static com.leadwinner.gpms_upsida.utils.Utils.dialog;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.AdminMobileReqEntity;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Created by Lopamudra on 5/06/2018.
 */

public class ObservationFilterFragment extends Fragment {
    List<String> passdata;
    List<String> employeeIdList;
    List<ULBEntity> responseEntity;
    String senderEmployeeId;
    String receiverEmployeeId;
    ULBObersrvationFragment frag;
    private View rootView;
    private Context context;
    private TextView end_date_tv, start_date_tv;
    private Spinner main_category_sp;
    private Spinner budget_head_sp;
    private Spinner scheme_sp; /*ward_sp,*/
    private Spinner work_status_sp;
    private Spinner senderSp;
    private Spinner receiverSp;
    private Spinner zoneWiseSp;
    private Button submit_btn, clear_btn;
    private ArrayList<String> mainCategoryList;
    private ArrayList<String> schemeList;
    private ArrayList<String> budgetHeadList;
    private ArrayList<String> zoneWise;
    private ArrayList<String> zoneUlbCode;
    //  private ArrayList<String> wardList;
    private ArrayList<String> workStatusList;
    private ArrayList<String> senderList;
    private ArrayList<String> receiverList;
    private ArrayList<String> finalbudgetHeadList;
    private ArrayList<String> finalwardList;
    private ArrayList<String> finalworkStatusList;
    private String mainCategory;
    private String scheme;
    private String budgetHead;
    private String wards;
    private String workStatus;
    private String senderEmployeeName;
    private String zoneName;
    private String zoneCode;
    private String receiverEmployeeName;
    private long strStartDate, strEndDate;
    private Fragment currentFragment;
    private Date startDate;
    private Date endDate;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((MainActivity) getActivity()).isFilterView = true;
        if (currentFragment != null) {
            getActivity().getFragmentManager().popBackStack();
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.observation_filter_fragment, container, false);
        context = getActivity();
        init();
        if (currentFragment != null) {
            getActivity().getFragmentManager().popBackStack();
        }
        getSpinnerData();
        getZoneWiseFilter();
        getEmployeesForFilter();
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(context)) {
            selectedDataFromSpinner();
        } else {
            Toast.makeText(getActivity(), getString(R.string.toast_no_internet), Toast.LENGTH_SHORT).show();
        }


        startDate = new Date();
        endDate = new Date();
        submit_btn.setOnClickListener(view -> {
            Date systemTimeInMillis = Calendar.getInstance().getTime();

            if (startDate.after(endDate)) {
                Toast.makeText(getActivity(), "" + getString(R.string.date_validation), Toast.LENGTH_SHORT).show();
            } else if (startDate.after(systemTimeInMillis) ||
                    endDate.after(systemTimeInMillis)) {
                Toast.makeText(getActivity(), "" + getString(R.string.date_validation), Toast.LENGTH_SHORT).show();
            }/*else if(strStartDate<1 && strEndDate<1){
                Toast.makeText(getActivity(), ""+getString(R.string.date_validation), Toast.LENGTH_SHORT).show();
            }*/ else {
                filterData();
            }

        });

        clear_btn.setOnClickListener(view -> clearFilterData(1));

        end_date_tv.setOnClickListener(view -> {
            FragmentTransaction transaction = Objects.requireNonNull(getActivity()).getSupportFragmentManager().beginTransaction();
            getEndDatePicker(endDate, transaction);
        });
        start_date_tv.setOnClickListener(view -> {
            FragmentTransaction transaction = Objects.requireNonNull(getActivity()).getSupportFragmentManager().beginTransaction();
            getStartDatePicker(startDate, transaction);
        });
        //  zoneWiseSp.setOnClickListener(view -> getZoneWiseFilter());

        return rootView;
    }

    public void clearFilterData(int from) {
        ((MainActivity) getActivity()).isFilterApplied = false;
        ((ULBObersrvationFragment) currentFragment).setMainCategory(null);
        ((ULBObersrvationFragment) currentFragment).setBudgetHead(null);
        ((ULBObersrvationFragment) currentFragment).setScheme(null);
        ((ULBObersrvationFragment) currentFragment).setWards(null);
        ((ULBObersrvationFragment) currentFragment).setWorkStatus(null);
        ((ULBObersrvationFragment) currentFragment).setStrStartDate(0);
        ((ULBObersrvationFragment) currentFragment).setStrEndDate(0);
        ((ULBObersrvationFragment) currentFragment).setSender(null);
        ((ULBObersrvationFragment) currentFragment).setReceiver(null);
//        ((MainActivity) context).setSender(null);
//        ((MainActivity) context).setReceiver(null);
        if (currentFragment instanceof ULBObersrvationFragment) {
            if (from == 1) {
                ((ULBObersrvationFragment) currentFragment).applyFilter();
            }
            getActivity().getSupportFragmentManager().popBackStack();
        }
    }

    private void filterData() {
        ((ULBObersrvationFragment) currentFragment).setMainCategory(mainCategory);
        ((ULBObersrvationFragment) currentFragment).setBudgetHead(budgetHead);
        ((ULBObersrvationFragment) currentFragment).setScheme(scheme);
        ((ULBObersrvationFragment) currentFragment).setWards(wards);
        ((ULBObersrvationFragment) currentFragment).setWorkStatus(workStatus);
        ((ULBObersrvationFragment) currentFragment).setStrStartDate(strStartDate);
        ((ULBObersrvationFragment) currentFragment).setStrEndDate(strEndDate);
        ((ULBObersrvationFragment) currentFragment).setSender(senderEmployeeId);
        ((ULBObersrvationFragment) currentFragment).setReceiver(receiverEmployeeId);
        ((ULBObersrvationFragment) currentFragment).setSenderEmployeeName(senderEmployeeName);
        ((ULBObersrvationFragment) currentFragment).setReceiverEmployeeName(receiverEmployeeName);
        ((ULBObersrvationFragment) currentFragment).setUlbName(zoneName);
        ((ULBObersrvationFragment) currentFragment).setReceiverEmployeeName(zoneCode);

//        ((MainActivity) context).setSender(sender);
//        ((MainActivity) context).setReceiver(receiver);
        if (currentFragment instanceof ULBObersrvationFragment) {
            ((ULBObersrvationFragment) currentFragment).applyFilter();
            Objects.requireNonNull(getActivity()).getSupportFragmentManager().popBackStack();
        }

    }

    private void getSpinnerData() {
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(getActivity(), "");
        APIService apiService = ApiUtils.getAPIService();
        final ProgressDialog dialog = ProgressDialog.show(context, "", context.getString(R.string.progress_loading));
        apiService.getUlbObservationFilterData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {

                dialog.dismiss();
                if (response.code() == Utils.OK) {

                    JsonObject object = response.body().getAsJsonObject();
                    Log.w("spinnerdtata", "" + object.toString());
                    mainCategoryList = new Gson().fromJson(object.get("workTypes"), new TypeToken<List<String>>() {
                    }.getType());
                    Log.d("mainCategoryList", "" + mainCategoryList);
                    schemeList = new Gson().fromJson(object.get("schemes"), new TypeToken<List<String>>() {
                    }.getType());
                    Log.d("schemeList", "" + schemeList);
                    budgetHeadList = new Gson().fromJson(object.get("budgets"), new TypeToken<List<String>>() {
                    }.getType());
                    Log.d("budgetHeadList", "" + budgetHeadList);
                    //        wardList = new Gson().fromJson(object.get("wards"), new TypeToken<List<String>>() {}.getType());
                    workStatusList = new Gson().fromJson(object.get("status"), new TypeToken<List<String>>() {
                    }.getType());
                    mainCategoryList.add(0, "Select");
                    schemeList.add(0, "Select");
                    budgetHeadList.add(0, "Select");
                    //  wardList.add(0, "Select");
                    workStatusList.add(0, "Select");
//                    senderList.add(0, "Select");
//                    receiverList.add(0, "Select");
                    populateSpinners();


                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());
            }
        });
    }

    public void getEmployeesForFilter() {
//        dialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));

        APIService apiService = ApiUtils.getAPIService();

        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), "");
        apiService.getFilterData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.code() == Utils.OK) {
                    JsonObject jsonObject = response.body().getAsJsonObject().get("response").getAsJsonObject();
                    JsonArray jsonArray = jsonObject.get("employeeFilter").getAsJsonObject().get("designations").getAsJsonArray();
                    JsonArray workApprovalStatuses = jsonObject.get("statusFilter").getAsJsonArray();
                    JsonArray clientFilter = jsonObject.get("clientFilter").getAsJsonArray();
                    List<DropdownDataEntity> objects = new ArrayList<>();

                    if (!jsonObject.isJsonNull()) {
                        passdata = new ArrayList<>();
                        employeeIdList = new ArrayList<>();
                        for (int i = 0; i < jsonArray.size(); i++) {
                            DropdownDataEntity dropdownDataEntity = new DropdownDataEntity();
                            dropdownDataEntity.setName(jsonArray.get(i).getAsJsonObject().get("employeeName").getAsString());
                            dropdownDataEntity.setDesignationName(jsonArray.get(i).getAsJsonObject().get("name").getAsString());
                            dropdownDataEntity.setCode(jsonArray.get(i).getAsJsonObject().get("employeeDesignationId").getAsString());
                            objects.add(dropdownDataEntity);
                            AdminMobileReqEntity adminMobileReqEntity = Utils.setAdminMobReqEntity(getActivity(), "");
                            if (dropdownDataEntity.getDesignationName() != null && !dropdownDataEntity.getDesignationName().isEmpty()) {
                                passdata.add(dropdownDataEntity.getName() + "(" + dropdownDataEntity.getDesignationName() + ")");
                                employeeIdList.add(dropdownDataEntity.getCode());
                            }
                            adminMobileReqEntity.setSender(dropdownDataEntity.getName());
                        }
                        senderList = new ArrayList<>();
                        receiverList = new ArrayList<>();
                        senderList.addAll(passdata);
                        receiverList.addAll(passdata);
                        Log.d("sendListData", "onResponse123: " + passdata);
                        Log.d("employeesId", "onResponse: " + employeeIdList);
//                        String [] array=new String[objects.size()];
//                        int index=0;
//                        for(Object value:objects)
//                        {
//                            array[index]= String.valueOf(value);
//                            index++;
//                        }
//                        Collections.addAll(senderList,array);
                    }

                    senderList.add(0, "Select");
                    receiverList.add(0, "Select");
                    populateSpinners();

                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, (ProgressDialog) dialog, t.toString());
            }

        });
    }


    private void populateSpinners() {
        if (mainCategoryList != null && !mainCategoryList.isEmpty()) {
            ArrayAdapter<String> milestoneSpinnerAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, mainCategoryList);

            // CustomSpinnerForEoatDesiAdapter milestoneSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, mainCategoryList);
            main_category_sp.setAdapter(milestoneSpinnerAdapter);
            //   main_category_sp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

        }
        if (schemeList != null && !schemeList.isEmpty()) {
            ArrayAdapter<String> milestoneSpinnerAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, schemeList);
            //  CustomSpinnerForEoatDesiAdapter milestoneSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, schemeList);
            scheme_sp.setAdapter(milestoneSpinnerAdapter);
            //  scheme_sp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

        }
        if (budgetHeadList != null && !budgetHeadList.isEmpty()) {
            ArrayAdapter<String> milestoneSpinnerAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, budgetHeadList);
            //  CustomSpinnerForEoatDesiAdapter milestoneSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, budgetHeadList);
            budget_head_sp.setAdapter(milestoneSpinnerAdapter);
            //   budget_head_sp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

        }
       /* if (wardList != null && !wardList.isEmpty()) {
            CustomSpinnerForEoatDesiAdapter milestoneSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, wardList);
            ward_sp.setAdapter(milestoneSpinnerAdapter);
        //    ward_sp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

        }*/
        if (workStatusList != null && !workStatusList.isEmpty()) {
            ArrayAdapter<String> milestoneSpinnerAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, workStatusList);
            //  CustomSpinnerForEoatDesiAdapter milestoneSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, workStatusList);
            work_status_sp.setAdapter(milestoneSpinnerAdapter);
            //       work_status_sp.getBackground().setColorFilter(context.getResources().getColor(R.color.blue_button), PorterDuff.Mode.SRC_ATOP);

        }
        if (senderList != null && !senderList.isEmpty()) {
            ArrayAdapter<String> milestoneSpinnerAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, senderList);
            //  CustomSpinnerForEoatDesiAdapter milestoneSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, senderList);
            senderSp.setAdapter(milestoneSpinnerAdapter);
        }
        if (receiverList != null && !receiverList.isEmpty()) {
            ArrayAdapter<String> milestoneSpinnerAdapter = new ArrayAdapter<>(context, R.layout.spinner_item, receiverList);
            //   CustomSpinnerForEoatDesiAdapter milestoneSpinnerAdapter = new CustomSpinnerForEoatDesiAdapter(context, receiverList);
            receiverSp.setAdapter(milestoneSpinnerAdapter);
        }

    }

    private void selectedDataFromSpinner() {
        main_category_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i > 0) {
                    mainCategory = (String) adapterView.getItemAtPosition(i);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        budget_head_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i > 0) {
                    budgetHead = (String) adapterView.getItemAtPosition(i);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        scheme_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i > 0) {
                    scheme = (String) adapterView.getItemAtPosition(i);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        /*ward_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i > 0) {
                    wards = (String) adapterView.getItemAtPosition(i);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });*/
        work_status_sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i > 0) {
                    workStatus = (String) adapterView.getItemAtPosition(i);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        senderSp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i > 0) {
                    senderEmployeeName = (String) adapterView.getItemAtPosition(i);
                    senderEmployeeId = employeeIdList.get(senderSp.getSelectedItemPosition() - 1);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        receiverSp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i > 0) {
                    receiverEmployeeName = (String) adapterView.getItemAtPosition(i);
                    receiverEmployeeId = employeeIdList.get(receiverSp.getSelectedItemPosition() - 1);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        zoneWiseSp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (i > 0) {
                    zoneName = (String) adapterView.getItemAtPosition(i);
                    zoneCode = zoneUlbCode.get(zoneWiseSp.getSelectedItemPosition() - 1);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private void init() {
        end_date_tv = (TextView) rootView.findViewById(R.id.end_date_tv);
        start_date_tv = (TextView) rootView.findViewById(R.id.start_date_tv);
        main_category_sp = (Spinner) rootView.findViewById(R.id.main_category_sp);
        budget_head_sp = (Spinner) rootView.findViewById(R.id.budget_head_sp);
        scheme_sp = (Spinner) rootView.findViewById(R.id.scheme_sp);
//        ward_sp = (Spinner) rootView.findViewById(R.id.ward_sp);
        work_status_sp = (Spinner) rootView.findViewById(R.id.work_status_sp);
        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
        clear_btn = (Button) rootView.findViewById(R.id.clear_btn);
        senderSp = rootView.findViewById(R.id.senderSp);
        receiverSp = rootView.findViewById(R.id.receiverSp);
        zoneWiseSp = rootView.findViewById(R.id.zoneWise);
    }


    private void getStartDatePicker(final Date date1, FragmentTransaction transaction) {
        DatePickerFragment picker;
        if (date1 != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date1);
            int day = c.get(Calendar.DATE);
            int month = c.get(Calendar.MONTH);
            int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack(new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month,
                                      int dayOfMonth) {
                    Calendar c = Calendar.getInstance();
                    c.set(year, month, dayOfMonth, 0, 0, 0);
                    startDate = c.getTime();
                    String new_date = String.valueOf(startDate.getTime());
                    new_date = new_date.substring(0, new_date.length() - 5) + "00000";
                    strStartDate = Long.parseLong(new_date);
                    String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(startDate);
//Toast.makeText(context, ""+date_str, Toast.LENGTH_SHORT).show();
                    start_date_tv.setText(date_str);
                }
            });
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        } else {
            picker = new DatePickerFragment();
            picker.setCallBack(new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month,
                                      int dayOfMonth) {
                    Calendar c = Calendar.getInstance();
                    c.set(year, month, dayOfMonth, 0, 0, 0);
                    startDate = c.getTime();
                    String new_date = String.valueOf(startDate.getTime());
                    new_date = new_date.substring(0, new_date.length() - 5) + "00000";
                    strStartDate = Long.parseLong(new_date);
                    String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(startDate);
//Toast.makeText(context, ""+date_str, Toast.LENGTH_SHORT).show();
                    start_date_tv.setText(date_str);
                }
            });
        }
        picker.show(transaction, "dialog");
    }

    private void getEndDatePicker(final Date date1, FragmentTransaction transaction) {
        DatePickerFragment picker;
        if (date1 != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date1);
            int day = c.get(Calendar.DATE);
            int month = c.get(Calendar.MONTH);
            int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack(new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month,
                                      int dayOfMonth) {
                    Calendar c = Calendar.getInstance();
                    c.set(year, month, dayOfMonth);
                    endDate = c.getTime();
                    Date tempDate = new Date();
                    if (endDate.before(tempDate)) {
                        c.set(year, month, dayOfMonth, 23, 59, 59);
                        endDate = c.getTime();
                    }
                    strEndDate = endDate.getTime();
                    String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(endDate);
                    //Toast.makeText(context, ""+date_str, Toast.LENGTH_SHORT).show();
                    end_date_tv.setText(date_str);
                }
            });
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        } else {
            picker = new DatePickerFragment();
            picker.setCallBack(new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month,
                                      int dayOfMonth) {
                    Calendar c = Calendar.getInstance();
                    c.set(year, month, dayOfMonth);
                    endDate = c.getTime();
                    Date tempDate = new Date();
                    if (endDate.before(tempDate)) {
                        c.set(year, month, dayOfMonth, 23, 59, 59);
                        endDate = c.getTime();
                    }
                    strEndDate = endDate.getTime();
                    String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(endDate);
                    // Toast.makeText(context, ""+date_str, Toast.LENGTH_SHORT).show();
                    end_date_tv.setText(date_str);
                }
            });
        }
        picker.show(transaction, "dialog");
    }

    public void getZoneWiseFilter() {
        APIService apiService = ApiUtils.getAPIService();
        AdminMobileReqEntity mobileRequestEntity = Utils.setAdminMobReqEntity(context, "");
        apiService.getAdminPhyorFinanceFilter(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.isSuccessful()) {
                    JsonObject jsonObject = response.body().getAsJsonObject();
                    responseEntity = new Gson().fromJson(jsonObject.get("ulbList").getAsJsonArray(), new TypeToken<List<ULBEntity>>() {
                    }.getType());
                    zoneWise = new ArrayList<>();
                    zoneUlbCode = new ArrayList<>();

                    zoneWise.add("Select");
                    if (responseEntity != null) {
                        responseEntity.forEach(ulbEntity -> {
                            zoneWise.add(ulbEntity.getUlbName());
                            zoneUlbCode.add(ulbEntity.getUlbCode());
                        });
                        ArrayAdapter<String> zoneFilter = new ArrayAdapter<>(context, R.layout.spinner_item, zoneWise);
                        zoneWiseSp.setAdapter(zoneFilter);
                    }
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();

                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {

            }
        });

    }


    public void setCurrentFragment(Fragment currentFragment) {
        this.currentFragment = currentFragment;
    }
}
