package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.DraftCommentsEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

/**
 * Created by Lopamudra on 8/05/2018.
 */

public class CommentsListAdapter extends BaseAdapter {
    private final LayoutInflater inflater;
    private final Context context;
    private final List<DraftCommentsEntity> commentsList;

    public CommentsListAdapter(Context context, List<DraftCommentsEntity> commentsList) {
        inflater = LayoutInflater.from(context);
        this.commentsList = commentsList;
        this.context = context;
    }

    @Override
    public int getCount() {
        return commentsList.size();
    }

    @Override
    public Object getItem(int position) {
        return commentsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final DraftCommentsEntity entity = (DraftCommentsEntity) getItem(position);
        final ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.draft_comments_list_items, null);
            holder = new ViewHolder();
            holder.tv_engg_name = (TextView) convertView.findViewById(R.id.tv_engg_name);
            holder.tv_comments = (TextView) convertView.findViewById(R.id.tv_comments);
            holder.tv_date_time = (TextView) convertView.findViewById(R.id.tv_date_time);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.tv_engg_name.setText(""+entity.getEmployeeName()+" ( "+entity.getDesignationName()+" )");
        holder.tv_comments.setText("" + entity.getComment());
        holder.tv_date_time.setText(""+ DateAndTimeUtils.getFormattedDateTimeWithoutSeconds(new Date(entity.getCreatedAt())));

        return convertView;
    }

    static class ViewHolder {
        private TextView tv_engg_name, tv_comments, tv_date_time;

    }
}