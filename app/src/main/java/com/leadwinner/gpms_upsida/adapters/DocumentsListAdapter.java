package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.WorkWiseDocumentEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.Date;
import java.util.List;

/**
 * Created by office999 on 6/04/2016.
 */
public class DocumentsListAdapter extends BaseAdapter {

    private final LayoutInflater inflater;
    private final List<WorkWiseDocumentEntity> documentsList;

    public DocumentsListAdapter(Context context, List<WorkWiseDocumentEntity> documentsList) {
        inflater = LayoutInflater.from(context);
        this.documentsList = documentsList;
    }

    @Override
    public int getCount() {
        return documentsList.size();
    }

    @Override
    public Object getItem(int position) {
        return documentsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        WorkWiseDocumentEntity documentEntity = (WorkWiseDocumentEntity) getItem(position);
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.documents_list_item, null);
            holder = new ViewHolder();
            holder.thumb_iv = (ImageView) convertView.findViewById(R.id.thumb_iv);
            holder.name_tv = (TextView) convertView.findViewById(R.id.name_tv);
            holder.date_tv = (TextView) convertView.findViewById(R.id.date_tv);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.name_tv.setText(documentEntity.getName());
        if(documentEntity.getModifiedAt()!=0) {
            holder.date_tv.setText(DateAndTimeUtils.getFormattedDateTime(new Date(documentEntity.getModifiedAt())));
        }else{
            holder.date_tv.setText("");
        }
        if (documentEntity.isFolder()) {
            holder.thumb_iv.setImageResource(R.drawable.ic_folder);
        } else {
            holder.thumb_iv.setImageResource(R.drawable.ic_file);
        }

        return convertView;
    }

    static class ViewHolder {
        private ImageView thumb_iv;
        private TextView name_tv, date_tv;
    }
}
