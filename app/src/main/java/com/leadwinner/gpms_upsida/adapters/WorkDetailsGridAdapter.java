package com.leadwinner.gpms_upsida.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.UnreadCountEntity;
import com.leadwinner.gpms_upsida.utils.SPHelper;

import java.text.MessageFormat;
import java.util.List;


public class WorkDetailsGridAdapter extends BaseAdapter {
    private final Context context;
    private final List<Integer> icons;
    private final List<String> lables;

    private UnreadCountEntity unreadCountEntity;
    private final int unreadCount;
    private final int unreadCountCheckMeasure;


    public WorkDetailsGridAdapter(FragmentActivity activity, List<Integer> icons, List<String> lables,
                                  UnreadCountEntity unreadCountEntity, int unreadCount, int unreadCountCheckMeasure) {
        this.context = activity;
        this.icons = icons;
        this.lables = lables;
        this.unreadCountEntity = unreadCountEntity;
        this.unreadCount = unreadCount;
        this.unreadCountCheckMeasure = unreadCountCheckMeasure;
    }

    public WorkDetailsGridAdapter(FragmentActivity activity,  List<Integer> icons, List<String> lables, int unreadCount, int unreadCountCheckMeasure) {
        this.context = activity;
        this.icons = icons;
        this.lables = lables;
        this.unreadCount = unreadCount;
        this.unreadCountCheckMeasure = unreadCountCheckMeasure;
    }

    @Override
    public int getCount() {
        return lables.size();
    }

    @Override
    public Object getItem(int position) {
        return icons.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @SuppressLint("InflateParams")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View gridView = convertView;
        ViewHolderItem viewHolder;
        if (gridView == null) {
            LayoutInflater inflater = (LayoutInflater) context
                    .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            assert inflater != null;
            viewHolder = new ViewHolderItem();
            gridView = inflater.inflate(R.layout.grid_item_with_count, null);
            viewHolder.lable_tv = (TextView) gridView.findViewById(R.id.lable_tv);
            viewHolder.count = (TextView) gridView.findViewById(R.id.count);
            viewHolder.icon_iv = (ImageView) gridView.findViewById(R.id.icon_iv);

            gridView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolderItem) convertView.getTag();
        }

        viewHolder.lable_tv.setText(lables.get(position));


        if (lables.get(position).equals("Milestones")) {
            if (unreadCount != 0) {
                viewHolder.count.setVisibility(View.VISIBLE);
                viewHolder.count.setText(String.valueOf(unreadCount));
            } else {
                viewHolder.count.setVisibility(View.VISIBLE);
                viewHolder.count.setText("0");
            }
            viewHolder.lable_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, "milestonesLabel")));

        }

            if (lables.get(position).equals("Check Measure")) {
                if (unreadCountCheckMeasure != 0) {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountCheckMeasure));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
            }
        if (lables.get(position).equals("MBook") || lables.get(position).equals("MBook History")
                || lables.get(position).equals("Test Check") || lables.get(position).equals("Documents")
                ||lables.get(position).equals("Retendering")) {
            viewHolder.count.setVisibility(View.GONE);
        }

        if (unreadCountEntity != null) {
            if (lables.get(position).equals("New BOQs")) {
                if (unreadCountEntity.getNewBoqUnreadCount() != 0) {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountEntity.getNewBoqUnreadCount()));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
            }
            if (lables.get(position).equals("QC Inspection")) {
                if (unreadCountEntity.getQcInspectionUnreadCount() != 0) {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountEntity.getQcInspectionUnreadCount()));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
            }

            if (lables.get(position).equals("Pending Records")) {
                if (unreadCountEntity.getPendingRecordsUnreadCount() != 0) {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountEntity.getPendingRecordsUnreadCount()));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
            }
            if (lables.get(position).equals("Messages")) {
                if (unreadCountEntity.getMessagesUnreadCount() != 0) {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountEntity.getMessagesUnreadCount()));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
            }
            if (lables.get(position).equals("Field Report")) {
                if (unreadCountEntity.getDprsUnreadCount() != 0) {

                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountEntity.getDprsUnreadCount()));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
                viewHolder.lable_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, "dprAbbrevation")));
            }
            if (lables.get(position).equals("Visual Audit")) {
                if (unreadCountEntity.getVisualAuditUnreadCount() != 0) {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountEntity.getVisualAuditUnreadCount()));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
            }
            if (lables.get(position).equals("Contractor MB Recording")) {
                if (unreadCountEntity.getContractorMBRecordingsUnreadCount() != 0) {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountEntity.getContractorMBRecordingsUnreadCount()));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
            }
            if (lables.get(position).equals("Hindrance")) {
                if (unreadCountEntity.getHindranceRegisterUnreadCount() != 0) {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText(String.valueOf(unreadCountEntity.getHindranceRegisterUnreadCount()));
                } else {
                    viewHolder.count.setVisibility(View.VISIBLE);
                    viewHolder.count.setText("0");
                }
            }
            if (lables.get(position).equals("EOAT")) {
                viewHolder.lable_tv.setText(MessageFormat.format("{0}", SPHelper.getSP(context, "eoatAbbrevationLabel")));
            }
        }
        viewHolder.icon_iv.setImageResource(icons.get(position));
        return gridView;
    }
    static class ViewHolderItem {
        TextView count;
        TextView lable_tv;
        ImageView icon_iv;
    }
}
