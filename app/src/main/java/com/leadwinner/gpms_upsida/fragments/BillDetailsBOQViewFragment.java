package com.leadwinner.gpms_upsida.fragments;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.BillsViewBOQListAdapter;
import com.leadwinner.gpms_upsida.adapters.WorkSlipAdapter;
import com.leadwinner.gpms_upsida.dao.entity.BillDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.BillTaxDeductionEntity;
import com.leadwinner.gpms_upsida.dao.entity.BillsDetailsResponseEntity;
import com.leadwinner.gpms_upsida.dao.entity.WithHeldTaxEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkSlipBoqsItem;
import com.leadwinner.gpms_upsida.utils.NonScrollListView;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BillDetailsBOQViewFragment extends Fragment {
    private ProgressBar progressBar;
    private TextView work_slip_header_tv;
    private NonScrollListView boq_lv;
    private List<BillTaxDeductionEntity> billTaxList;
    private List<WithHeldTaxEntity> withHeldtaxesList;
    private BillsDetailsResponseEntity billEntity;
    private List<BillDetailsEntity> billGeneratedList;
    private Context context;
    private LinearLayout ll_view;
    private LayoutInflater inflater;
    private NonScrollListView worklist_lv;
    private NonScrollListView SOR_boq_lv;
    private TextView values_of_work_one_tv;
    private TextView final_amount_tv;
    private TextView tender_percentage_tv;
    private TextView gross_amount_tv;
    private TextView tender_percentage_lable_tv;
    private TextView amt_of_non_sor;
    private TextView upto_date_gross_bill_amount;
    private TextView previous_bill_amount;
    private TextView current_bill_gross_amount;
    private TextView value_of_work_done_excluding_non_sor;
    private TextView upto_date_gross_bill_amount_excluding;
    private TextView current_bill_amount_exclusive_tax;
    private TextView part_a_title;
    private LinearLayout Non_sor;
    private TextView part_b_title;
    private float tenderPercentage;
    private TextView value_of_work_done_upto_now;
    private LinearLayout upto_date_gross_bill_amount_excluding_ll;
    private LinearLayout amt_of_non_sor_ll;
    private TextView current_bill_gross_amount_title;
    private TextView current_bill_amount_excl_tax;
    private TextView mobilizationAmount;
    private TextView mobilizationAdvance;
    private LinearLayout current_bill_amount_excl_tax_ll;
    private LinearLayout certificatesLl;
    private TextView bill_adjAmountTot;
    private TextView bill_adjAmount;
    private LinearLayout bill_adjAmountTr;
   private ArrayList<String> list;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        this.inflater = inflater;
        View rootView = inflater.inflate(R.layout.bills_boq_list, container, false);
        context = getActivity();
        progressBar = rootView.findViewById(R.id.progress_bar);
        work_slip_header_tv = rootView.findViewById(R.id.work_slip_header_tv);
        TextView workName_tv = rootView.findViewById(R.id.work_name_tv);
        boq_lv = rootView.findViewById(R.id.boq_lv);
        mobilizationAmount = rootView.findViewById(R.id.mobilizationAmount);
        mobilizationAdvance = rootView.findViewById(R.id.mobilizationAdvance);
        worklist_lv = rootView.findViewById(R.id.worklist_lv);
        SOR_boq_lv = rootView.findViewById(R.id.SOR_boq_lv);
        values_of_work_one_tv = rootView.findViewById(R.id.values_of_work_one_tv);
        final_amount_tv = rootView.findViewById(R.id.final_amount_tv);
        tender_percentage_tv = rootView.findViewById(R.id.tender_percentage_tv);
        gross_amount_tv = rootView.findViewById(R.id.gross_amount_tv);
        tender_percentage_lable_tv = rootView.findViewById(R.id.tender_percentage_lable_tv);
        current_bill_amount_excl_tax = rootView.findViewById(R.id.current_bill_amount_excl_tax);
        current_bill_amount_excl_tax_ll = rootView.findViewById(R.id.current_bill_amount_excl_tax_ll);
        certificatesLl = rootView.findViewById(R.id.certificatesLl);
        bill_adjAmountTot = rootView.findViewById(R.id.bill_adjAmountTot);
        bill_adjAmount = rootView.findViewById(R.id.bill_adjAmount);
        bill_adjAmountTr = rootView.findViewById(R.id.bill_adjAmountTr);
        if (Utils.isEnabled(context, Utils.MODULES.PRICE_ADJ)) {
            bill_adjAmountTr.setVisibility(View.VISIBLE);
        } else bill_adjAmountTr.setVisibility(View.GONE);

        amt_of_non_sor = rootView.findViewById(R.id.amt_of_non_sor);
        upto_date_gross_bill_amount = rootView.findViewById(R.id.upto_date_gross_bill_amount);
        previous_bill_amount = rootView.findViewById(R.id.previous_bill_amount);
        current_bill_gross_amount = rootView.findViewById(R.id.current_bill_gross_amount);
        value_of_work_done_excluding_non_sor = rootView.findViewById(R.id.value_of_work_done_excluding_non_sor);
        upto_date_gross_bill_amount_excluding = rootView.findViewById(R.id.upto_date_gross_bill_amount_excluding);
        current_bill_amount_exclusive_tax = rootView.findViewById(R.id.current_bill_amount_exclusive_tax);
        part_a_title = rootView.findViewById(R.id.part_a_title);

        Non_sor = rootView.findViewById(R.id.Non_sor);
        part_b_title = rootView.findViewById(R.id.part_b_title);
        value_of_work_done_upto_now = rootView.findViewById(R.id.value_of_work_done_upto_now);
        upto_date_gross_bill_amount_excluding_ll = rootView.findViewById(R.id.upto_date_gross_bill_amount_excluding_ll);
        amt_of_non_sor_ll = rootView.findViewById(R.id.amt_of_non_sor_ll);
        current_bill_gross_amount_title = rootView.findViewById(R.id.current_bill_gross_amount_title);

        LinearLayout tender_percentage_ll = rootView.findViewById(R.id.tender_percentage_ll);

        ll_view = rootView.findViewById(R.id.ll_view);

        List<BillDetailsEntity> boqList = new ArrayList<>();
        billTaxList = new ArrayList<>();
        billEntity = new BillsDetailsResponseEntity();
        list=new ArrayList<>();
        List<WorkSlipBoqsItem> workSlipList = new ArrayList<>();
        billGeneratedList = new ArrayList<>();
        if (getArguments() != null && getArguments().containsKey("typeOfQuotation")) {
            if (getArguments().getInt("typeOfQuotation") == 1) {
                tender_percentage_ll.setVisibility(View.VISIBLE);
            } else {
                tender_percentage_ll.setVisibility(View.GONE);


            }
        }

        if (getArguments() != null) {
            tenderPercentage = getArguments().getFloat("tenderPercentage");
        }

        try {

            ((MainActivity) context).setToolbarTitle(getResources().getString(R.string.bills));
            workSlipList = (List<WorkSlipBoqsItem>) getArguments().getSerializable("workSlipList");

            if (getArguments() != null && getArguments().containsKey("isFromWorkslip")) {
                showWorkSlipsAndBoqsList(workSlipList, boqList);

            } else {
                if (getArguments() != null) {
                    billEntity = (BillsDetailsResponseEntity) getArguments().getSerializable("billView");
                    withHeldtaxesList = billEntity.getWithHeldTaxes();
                    for (WithHeldTaxEntity withHeldTaxEntity:withHeldtaxesList) {
                        list.add(withHeldTaxEntity.getTaxOrDeduction());
                    }
                    if (billEntity != null) {
                        List<BillDetailsEntity> SORboqList = new ArrayList<>();
                        List<BillDetailsEntity> NonSORboqList = new ArrayList<>();
                        boqList = billEntity.getBillAndAbstractMBEntities();
                        billTaxList = billEntity.getBillTaxOrDeductionEntities();
                        billGeneratedList = billEntity.getBillGeneratedQuantities();
                        for (BillDetailsEntity billDetailsEntity : boqList) {
                            if (billDetailsEntity.isSOR()) {
                                SORboqList.add(billDetailsEntity);
                            } else {
                                NonSORboqList.add(billDetailsEntity);
                            }
                        }

                        if (!billEntity.isHaveNONSORBOQS()) {
                            part_a_title.setVisibility(View.GONE);
                            part_b_title.setVisibility(View.GONE);
                            Non_sor.setVisibility(View.GONE);
                            upto_date_gross_bill_amount_excluding_ll.setVisibility(View.GONE);
                            amt_of_non_sor_ll.setVisibility(View.GONE);
                            value_of_work_done_upto_now.setText("Value of Work Done Till Now");
                            showSORBoqsList(workSlipList, boqList);

                        } else {
                            showWorkSlipsAndBoqsList(workSlipList, NonSORboqList);
                            showSORBoqsList(workSlipList, SORboqList);
                        }

                        populateValues();


                    }
                }
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
            progressBar.setVisibility(View.GONE);
        }
        if (getArguments() != null) {
            workName_tv.setText(getArguments().getString("work_name", ""));
        }
        return rootView;
    }

    private void showWorkSlipsAndBoqsList(List<WorkSlipBoqsItem> workSlipList, List<BillDetailsEntity> boqList) {
        if (boqList != null && !boqList.isEmpty()) {
            try {
                BillsViewBOQListAdapter adapter = new BillsViewBOQListAdapter(getActivity(), boqList, false, billGeneratedList);
                boq_lv.setAdapter(adapter);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
        if (workSlipList != null && !workSlipList.isEmpty()) {
            work_slip_header_tv.setVisibility(View.VISIBLE);
            WorkSlipAdapter adapter = new WorkSlipAdapter(context, workSlipList);
            worklist_lv.setAdapter(adapter);
        }
        progressBar.setVisibility(View.GONE);
    }

    private void showSORBoqsList(List<WorkSlipBoqsItem> workSlipList, List<BillDetailsEntity> boqList) {
        if (boqList != null && !boqList.isEmpty()) {
            try {
                BillsViewBOQListAdapter adapter = new BillsViewBOQListAdapter(getActivity(), boqList, true, billGeneratedList);
                SOR_boq_lv.setAdapter(adapter);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
            }
        }
        if (workSlipList != null && !workSlipList.isEmpty()) {
            work_slip_header_tv.setVisibility(View.VISIBLE);
            WorkSlipAdapter adapter = new WorkSlipAdapter(context, workSlipList);
            worklist_lv.setAdapter(adapter);
        }
        progressBar.setVisibility(View.GONE);
    }

    private void populateValues() {
        values_of_work_one_tv.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getValueOfWorkDone())));
        final_amount_tv.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getFinalAmountWithHeld())));
        tender_percentage_tv.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getTenderPercentageAmount())));
//        gross_amount_tv.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getGrossAmount())));
        tender_percentage_lable_tv.setText(context.getResources().getString(R.string.contractual_Percentage) + "(" + tenderPercentage + "%)");
        amt_of_non_sor.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getTotalNONSORAmount())));
        upto_date_gross_bill_amount.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getUptoDateGrossAmount())));
        mobilizationAmount.setText(Utils.getAmount(billEntity.getUptoPreviousMobilisationAmount()));
        mobilizationAdvance.setText(Utils.getAmount(billEntity.getMobilisationAdvance()));
        previous_bill_amount.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getUptoPreviousGrossAmount())));
        current_bill_gross_amount.setText(Utils.getAmount(billEntity.getUptoDateGrossAmount() - billEntity.getUptoPreviousGrossAmount()));
        value_of_work_done_excluding_non_sor.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getValueOfWorkDone())));
        upto_date_gross_bill_amount_excluding.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getUptoDateGrossAmountExcludingNONSOR())));
        if (Utils.isEnabled(context, Utils.MODULES.BILL_ADJ)) {
            current_bill_amount_excl_tax_ll.setVisibility(View.VISIBLE);
            certificatesLl.setVisibility(View.VISIBLE);
            current_bill_amount_exclusive_tax.setText(MessageFormat.format("{0}", Utils.getAmount(billEntity.getGrossAmount())));
            current_bill_amount_excl_tax.setText(getString(R.string.current_bill_amount_exclusive_of_tax) + "\n( " + Utils.roundTwoDecimals(billEntity.getUptoDateGrossAmount() - billEntity.getUptoPreviousGrossAmount()) + " X " + billEntity.getIncludeTax() + " )");
        } else {
            current_bill_amount_excl_tax_ll.setVisibility(View.GONE);
            certificatesLl.setVisibility(View.GONE);
        }

//        if (billEntity.getPriceAdjAmnt() != 0) {
        bill_adjAmount.setText(Utils.getAmount(billEntity.getPriceAdjAmnt()));
        bill_adjAmountTot.setText(Utils.getAmount(billEntity.getPriceAdjAmnt() + (billEntity.getUptoDateGrossAmount() - billEntity.getUptoPreviousGrossAmount())));

//        } else bill_adjAmount.setText("-");
        View footerView = inflater.inflate(R.layout.bills_boqs_list_footer, null);
        ll_view.addView(footerView);
        LinearLayout provisional_ll = footerView.findViewById(R.id.provision_ll);


        for (int i = 0; i < billTaxList.size(); i++) {
            BillTaxDeductionEntity provisionsEntity = billTaxList.get(i);
            if (provisionsEntity.isAddition()) {
                View provisionView = inflater.inflate(R.layout.provision_item, null);
                provisional_ll.addView(provisionView);
                TextView name_tv = provisionView.findViewById(R.id.name_tv);
                TextView value_tv = provisionView.findViewById(R.id.value_tv);
                name_tv.setTextColor(context.getResources().getColor(R.color.green_button));
                value_tv.setTextColor(context.getResources().getColor(R.color.green_button));
                if (provisionsEntity.getPercentage() == 0) {
                    name_tv.setText(provisionsEntity.getTaxOrDeduction());
                } else {
                    name_tv.setText(MessageFormat.format("{0} ( {1}% )", provisionsEntity.getTaxOrDeduction(), provisionsEntity.getPercentage()));
                }
                value_tv.setText(Utils.getAmount(provisionsEntity.getAmount()));
            }
        }

        for (int i = 0; i < 2; i++) {

            View provisionView = inflater.inflate(R.layout.provision_item, null);
            provisional_ll.addView(provisionView);
            TextView name_tv = provisionView.findViewById(R.id.name_tv);
            TextView value_tv = provisionView.findViewById(R.id.value_tv);
            name_tv.setTextColor(context.getResources().getColor(R.color.white));
            name_tv.setTypeface(Typeface.DEFAULT_BOLD);
            value_tv.setTextColor(context.getResources().getColor(R.color.white));
            value_tv.setTypeface(Typeface.DEFAULT_BOLD);
            if (i == 0) {
                name_tv.setText(getString(R.string.sum_of_additions));
                value_tv.setText(Utils.getAmount(billEntity.getSumOfAdditions()));
            } else {
                name_tv.setText(getString(R.string.current_bill_amount_inclusive_of_tax));
                value_tv.setText(Utils.getAmount(billEntity.getGrossAmount() + billEntity.getSumOfAdditions()));

            }
        }

        for (int i = 0; i < billTaxList.size(); i++) {
            BillTaxDeductionEntity provisionsEntity = billTaxList.get(i);
            boolean status =!list.contains(provisionsEntity.getTaxOrDeduction());
            boolean additionStatus =provisionsEntity.isAddition();
            Log.d("statuswithhelds", "populateValues: "+status);
            Log.d("statuswithhelds", "populateValues: "+additionStatus);
            if (!provisionsEntity.isAddition() && !provisionsEntity.isWithHeldTax()) {
                if (!list.contains(provisionsEntity.getTaxOrDeduction())) {
                    View provisionView = inflater.inflate(R.layout.provision_item, null);
                    provisional_ll.addView(provisionView);
//                ArrayList<String> taxWithList = new ArrayList<>();
//                taxWithList.add(billEntity.getWithHeldTaxes().get(i).getTaxOrDeduction());
                    TextView name_tv = provisionView.findViewById(R.id.name_tv);
                    TextView value_tv = provisionView.findViewById(R.id.value_tv);
                    name_tv.setTextColor(context.getResources().getColor(R.color.red_light));
                    value_tv.setTextColor(context.getResources().getColor(R.color.red_light));
                    if (provisionsEntity.getPercentage() == 0) {
                        name_tv.setText(provisionsEntity.getTaxOrDeduction());
                    } else {
                        name_tv.setText(MessageFormat.format("{0} ( {1}% )", provisionsEntity.getTaxOrDeduction(), provisionsEntity.getPercentage()));
                    }
                    value_tv.setText(Utils.getAmount(provisionsEntity.getAmount()));
                }
            }
        }
         for (int i = 0; i < 2; i++) {

            View provisionView = inflater.inflate(R.layout.provision_item, null);
            provisional_ll.addView(provisionView);
            TextView name_tv = provisionView.findViewById(R.id.name_tv);
            TextView value_tv = provisionView.findViewById(R.id.value_tv);
            name_tv.setTextColor(context.getResources().getColor(R.color.white));
            name_tv.setTypeface(Typeface.DEFAULT_BOLD);
            value_tv.setTextColor(context.getResources().getColor(R.color.white));
            value_tv.setTypeface(Typeface.DEFAULT_BOLD);
            if (i == 0) {
                name_tv.setText(getString(R.string.sum_of_deductions));
                value_tv.setText(Utils.getAmount(billEntity.getSumOfDeductions()));
            } else {
                name_tv.setText(getString(R.string.net_Payable_Amount_In_Current_Bill));
//                value_tv.setText(Utils.getAmount(billEntity.getGrossAmount() + billEntity.getSumOfAdditions() - billEntity.getSumOfDeductions()));
                value_tv.setText(Utils.getAmount(billEntity.getFinalAmountWithHeld()));

            }
        }
         for (int i = 0; i < billTaxList.size(); i++) {
             BillTaxDeductionEntity provisionsEntity = billTaxList.get(i);
            if (!provisionsEntity.isAddition() && provisionsEntity.isWithHeldTax()) {
                View provisionView = inflater.inflate(R.layout.provision_item, null);
                provisional_ll.addView(provisionView);
                TextView name_tv = provisionView.findViewById(R.id.name_tv);
                TextView value_tv = provisionView.findViewById(R.id.value_tv);
                name_tv.setTextColor(context.getResources().getColor(R.color.yellow));
                value_tv.setTextColor(context.getResources().getColor(R.color.yellow));

                if (provisionsEntity.getPercentage() == 0) {
                    name_tv.setText(provisionsEntity.getTaxOrDeduction());
                } else {
                    name_tv.setText(MessageFormat.format("{0} ( {1}% )", provisionsEntity.getTaxOrDeduction(), provisionsEntity.getPercentage()));
                }
                value_tv.setText(Utils.getAmount(provisionsEntity.getAmount()));
            }
        }
    }
}
