package com.leadwinner.gpms_upsida.adapters;

import android.content.Context;
import android.view.LayoutInflater; 
import android.view.View; 
import android.view.ViewGroup; 
import android.widget.ArrayAdapter; 
import android.widget.ImageView; 
import android.widget.TextView; 
import androidx.annotation.NonNull; 
import androidx.annotation.Nullable;

import com.leadwinner.gpms_upsida.R;

import java.util.ArrayList;
import java.util.List;

public class AlertsListviewAdapter extends ArrayAdapter<String> {
	public  List <String> strings;
	public  OnItemRemovedListener onItemRemovedListener;

	// invoke the suitable constructor of the ArrayAdapter class 
	public AlertsListviewAdapter(@NonNull Context context, List<String> arrayList) {
		super(context, 0, arrayList);
		strings=arrayList;

	}
	public  interface  OnItemRemovedListener{
		 void onItemChanged(int position);
	}
	public void   setOnItemRemoveListener(OnItemRemovedListener onItemRemovedListener){
		this.onItemRemovedListener=onItemRemovedListener;

	}

	@NonNull
	@Override
	public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) { 

		// convertView which is recyclable view 
		View currentItemView = convertView;

		// of the recyclable view is null then inflate the custom layout for the same 
		if (currentItemView == null) { 
			currentItemView = LayoutInflater.from(getContext()).inflate(R.layout.functionary_item, parent, false);
		} 
		ImageView numbersImage = currentItemView.findViewById(R.id.delete);

		numbersImage.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				strings.remove(position);
				onItemRemovedListener.onItemChanged(position);
				notifyDataSetChanged();

			}
		});

		TextView textView1 = currentItemView.findViewById(R.id.textView);
		textView1.setText(strings.get(position));




		return currentItemView; 
	}
	public void update(){

	}
}
