package com.leadwinner.gpms_upsida.adapters;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.FinancialBidContractorEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.fragments.ContractorAnalyticsFragment;
import com.leadwinner.gpms_upsida.fragments.FinancialBiddingBoqItemFragment;
import com.leadwinner.gpms_upsida.models.ContractorDetailsUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FinancialBidContratorAdapter extends RecyclerView.Adapter<FinancialBidContratorAdapter.MyViewHolder> {

    private ArrayList<FinancialBidContractorEntity> contractorList;
    private Context context;
    private LayoutInflater inflater;
    private String winCode;

    private OnItemClickListener mOnItemClickListener;
    private boolean isFinancialBidStageCompleted;
    private boolean isRecalledForTender;
    private int typeOfQuotation;
    private boolean isFromRecallPage;

    public interface OnItemClickListener {
        public void onItemClick(View view, int position, FinancialBidContractorEntity entity);
    }

    public FinancialBidContratorAdapter(boolean isFromRecallPage,int typeOfQuotation, boolean isRecalledForTender, boolean isFinancialBidStageCompleted, String winCode, ArrayList<FinancialBidContractorEntity> contractorList, Context context,
                                        OnItemClickListener onItemClickListener) {
        this.contractorList = contractorList;
        mOnItemClickListener = onItemClickListener;
        this.context = context;
        this.isFinancialBidStageCompleted = isFinancialBidStageCompleted;
        this.winCode = winCode;
        this.isRecalledForTender = isRecalledForTender;
        this.typeOfQuotation = typeOfQuotation;
        this.isFromRecallPage = isFromRecallPage;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        //    View view = inflater.inflate(R.layout.rv_fincial_bid_contractor_item, parent, false);
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_fincial_bid_contractor_item, parent, false);

        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final MyViewHolder holder, final int position) {

        final FinancialBidContractorEntity entity = contractorList.get(position);

        holder.check_box_suggestion.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                mOnItemClickListener.onItemClick(v, position, entity);
                notifyDataSetChanged();
            }
        });

        holder.tv_sr_number.setText("" + (position + 1));

        holder.tv_contractor_name.setText("" + entity.getContractorName());
        if (entity.getMobileNumber() != null) {
            holder.tv_contractor_number.setText("" + entity.getMobileNumber());
        } else {
            holder.tv_contractor_number.setText("" + entity.getContractorMobileNumber());
        }
        holder.tv_ecv.setText("ECV : " + Utils.getAmount(entity.getEstimatedContractValue()));
        holder.tv_tcv.setText("TCV : " + Utils.getAmount(entity.getTenderContractValue()));

        if (typeOfQuotation == 2) {
            holder.tv_boq.setVisibility(View.VISIBLE);
        }
        holder.tv_boq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fragment fragment = new FinancialBiddingBoqItemFragment();
                Bundle bundle = new Bundle();
                bundle.putString("contractorSelectionId", entity.getId());
                bundle.putString("estimatedContractValue", ""+entity.getEstimatedContractValue());
                fragment.setArguments(bundle);
                FragmentTransaction fragmentTransaction = ((MainActivity)context).getSupportFragmentManager().beginTransaction();
                fragmentTransaction.replace(R.id.container, fragment);
                fragmentTransaction.addToBackStack(fragment.getClass().getName());
                fragmentTransaction.commit();

            }
        });

        float tenderPercentage1 = entity.getTenderPercentage();
        if (tenderPercentage1 < 0) {
            tenderPercentage1 = Math.abs(tenderPercentage1);
            holder.et_tender_percentage.setText("Tender Percentage : " + tenderPercentage1 + "% Less");
            holder.et_tender_percentage.setTextColor(context.getResources().getColor(R.color.green_button));
        } else if (tenderPercentage1 > 0) {
            holder.et_tender_percentage.setText("Tender Percentage : " + tenderPercentage1 + "% Excess");
            holder.et_tender_percentage.setTextColor(context.getResources().getColor(R.color.red_light));
        } else {
            holder.et_tender_percentage.setText("Tender Percentage : " + tenderPercentage1 + "%");
        }
        if (entity.getRecommendedBy() != null && !entity.getRecommendedBy().isEmpty()) {
            holder.tv_suggestion.setText(Html.fromHtml("<u>Suggested</u>"));
            holder.tv_suggestion.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                 //   if (!isRecalledForTender || !isFinancialBidStageCompleted) {
                        suggestionData(entity);
                  //  }

                }
            });
        } else {
            holder.tv_suggestion.setText(Html.fromHtml("<u>Not Suggested</u>"));
        }
//        if (isFinancialBidStageCompleted) {
            if (entity.isSelected()) {
                holder.check_box_suggestion.setChecked(true);
                //holder.check_box_suggestion.setClickable(true);

            }else {
                holder.check_box_suggestion.setChecked(false);
              //  holder.check_box_suggestion.setChecked(false);


            }
//        }
        if (isRecalledForTender) {
            holder.check_box_suggestion.setVisibility(View.GONE);
        }else {
            holder.check_box_suggestion.setVisibility(View.VISIBLE);

        }

        holder.tv_history.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ContractorDetailsUtils.contractorDetailsSelection(context,entity.getContractorCode());

//                Bundle bundle = new Bundle();
//                bundle.putString("contractorCode", entity.getContractorCode());
//                Fragment fragment = new ContractorAnalyticsFragment();
//                FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
//                FragmentTransaction transaction = manager.beginTransaction();
//                String backStackName = fragment.getClass().getName();
//                fragment.setArguments(bundle);
//                transaction.addToBackStack(backStackName);
//                transaction.replace(R.id.container, fragment);
//                transaction.commit();
            }
        });


    }

    private double roundTwoDecimals(double d) {
        double finalValue = Math.round(d * 100.000) / 100.000;

        return finalValue;
    }

    //Suggested by showing employee list
    private void suggestionData(FinancialBidContractorEntity entity) {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        if(isFromRecallPage){
            mobileRequestEntity.setType(2);
        }else {
            mobileRequestEntity.setType(1);
        }
        mobileRequestEntity.setContractorCode(entity.getContractorCode());
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", context.getString(R.string.please_wait_dialog));
        apiService.getFBSuggestionData(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                Log.w("Http", "" + response.toString());
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    if (response != null) {
                        JsonArray array = response.body().getAsJsonArray();
                        ArrayList<String> list = new ArrayList<>();
                        for (int i = 0; i < array.size(); i++) {
                            int srNum = i + 1;
                            JsonObject obj1 = array.get(i).getAsJsonObject();
                            String designationName = obj1.get("designationName").getAsString();
                            String employeeName = obj1.get("employeeName").getAsString();
                            list.add("" + srNum + ". " + employeeName + " (" + designationName + ") ");
                        }

                        AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                        LayoutInflater inflater = ((MainActivity) context).getLayoutInflater();
                        View convertView = (View) inflater.inflate(R.layout.list_view, null);
                        alertDialog.setView(convertView);
                        alertDialog.setTitle("Suggested By");
                        ListView lv = (ListView) convertView.findViewById(R.id.listView1);
                        ArrayAdapter<String> adapter = new ArrayAdapter<String>(context, android.R.layout.simple_list_item_1, list);
                        lv.setAdapter(adapter);
                        alertDialog.show();
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                //Log.w("Http", "" + t.toString());
                progressDialog.dismiss();
            }
        });
    }

    @Override
    public int getItemCount() {
        return contractorList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView tv_contractor_name, tv_contractor_number, tv_ecv, tv_tcv;
        private TextView et_tender_percentage, tv_sr_number, tv_history, tv_suggestion, tv_boq;
        private CheckBox check_box_suggestion;

        public MyViewHolder(View itemView) {
            super(itemView);
            tv_sr_number = (TextView) itemView.findViewById(R.id.tv_sr_number);
            tv_contractor_name = (TextView) itemView.findViewById(R.id.tv_contractor_name);
            tv_contractor_number = (TextView) itemView.findViewById(R.id.tv_contractor_number);
            tv_ecv = (TextView) itemView.findViewById(R.id.tv_ecv);
            tv_tcv = (TextView) itemView.findViewById(R.id.tv_tcv);
            tv_suggestion = (TextView) itemView.findViewById(R.id.tv_suggestion);
            tv_history = (TextView) itemView.findViewById(R.id.tv_history);
            tv_boq = (TextView) itemView.findViewById(R.id.tv_boq);
            et_tender_percentage = (TextView) itemView.findViewById(R.id.et_tender_percentage);
            check_box_suggestion = (CheckBox) itemView.findViewById(R.id.check_box_suggestion);
        }
    }
}
