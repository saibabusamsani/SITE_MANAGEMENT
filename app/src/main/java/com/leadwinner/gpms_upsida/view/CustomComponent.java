package com.leadwinner.gpms_upsida.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.AutoCompleteTextViewArrayAdapter;
import com.leadwinner.gpms_upsida.dao.entity.DropdownDataEntity;

import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class CustomComponent {
	public static void createView(Context context,ViewGroup rootView, boolean isAddAtPosition,int position, List<DropdownDataEntity> dropdownDataEntities, int id, String hint, int[] margin, int[] padding,boolean isSender ) {
		final AutoCompleteTextView autoCompleteTextView = new AutoCompleteTextView(context);
		autoCompleteTextView.setId(id);
		autoCompleteTextView.setTag(id);
		autoCompleteTextView.setThreshold(1);
		autoCompleteTextView.setDropDownBackgroundDrawable(context.getResources().getDrawable(R.drawable.comments_edittext));
		LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
		autoCompleteTextView.setPadding(padding[0], padding[1], padding[2], padding[3]);
		if (margin != null) layoutParams.setMargins(margin[0], margin[1], margin[2], margin[3]);
		if (hint != null) autoCompleteTextView.setHint(hint);
		autoCompleteTextView.setLayoutParams(layoutParams);
		ArrayList<String> arr=new ArrayList<>();
		for (int i = 0;i<dropdownDataEntities.size();i++){
			if (dropdownDataEntities.get(i).getDesignationName()!=null&&!dropdownDataEntities.get(i).getDesignationName().isEmpty()){
				arr.add(dropdownDataEntities.get(i).getName()+"("+dropdownDataEntities.get(i).getDesignationName()+")");
			}else {
				arr.add(dropdownDataEntities.get(i).getName());

			}
		}
		AutoCompleteTextViewArrayAdapter autoCompleteTextViewArrayAdapter;
		autoCompleteTextViewArrayAdapter = new AutoCompleteTextViewArrayAdapter(context, android.R.layout.simple_dropdown_item_1line, dropdownDataEntities, "",true);
		autoCompleteTextView.setAdapter(autoCompleteTextViewArrayAdapter);
		autoCompleteTextView.setOnItemClickListener((AdapterView.OnItemClickListener) (adapterView, view, i, l) -> {
			try {

				if ((int)10202 == autoCompleteTextView.getId()){
				 ((MainActivity)context).setSender(dropdownDataEntities.get(arr.indexOf(autoCompleteTextView.getText().toString())).getCode());
				}else if ((int)102021 == autoCompleteTextView.getId()){
					((MainActivity)context).setReceiver(dropdownDataEntities.get(arr.indexOf(autoCompleteTextView.getText().toString())).getCode());
				}else if ((int)1020212 == autoCompleteTextView.getId()){
					((MainActivity)context).setStatus(dropdownDataEntities.get(arr.indexOf(autoCompleteTextView.getText().toString())).getCode());
				}else if ((int)1020213 == autoCompleteTextView.getId()){
					((MainActivity)context).setClientCode(Integer.parseInt(dropdownDataEntities.get(arr.indexOf(autoCompleteTextView.getText().toString())).getCode()));
				}else if ((int)1020215 == autoCompleteTextView.getId()){
					((MainActivity)context).setUlbCode(dropdownDataEntities.get(arr.indexOf(autoCompleteTextView.getText().toString())).getCode());
				}else if ((int)1020214 == autoCompleteTextView.getId()){
					((MainActivity)context).setSearchValue(autoCompleteTextView.getText().toString());
				}
				Log.e("onFinishedFilter12",dropdownDataEntities.get(arr.indexOf(autoCompleteTextView.getText().toString())).getCode()+" -- "+autoCompleteTextView.getText().toString());
			}catch (Exception e){
			 e.printStackTrace();

		 }

		});
		autoCompleteTextView.addTextChangedListener(new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

			}

			@Override
			public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

			}

			@Override
			public void afterTextChanged(Editable editable) {
			if ((int)1020214 == autoCompleteTextView.getId()){
				if(editable.toString().isEmpty()){
					((MainActivity)context).setSearchValue(null);
				}else ((MainActivity)context).setSearchValue(editable.toString());

			}
			}
		});

//		autoCompleteTextView.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//			@Override
//			public void onFocusChange(View view, boolean b) {
////				autoCompleteTextView.showDropDown();
//				((AutoCompleteTextView)view).showDropDown();
//
//			}
//		});
		autoCompleteTextView.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				((AutoCompleteTextView)view).showDropDown();
			}
		});

		if (isAddAtPosition){
		rootView.addView(autoCompleteTextView,position);
	}else rootView.addView(autoCompleteTextView);

	}

	public static String getViewData(ViewGroup rootView, int viewId) {
		String data = "";
		AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) rootView.findViewById(viewId);
		if (autoCompleteTextView != null) {
			data = StringUtils.substringBetween(autoCompleteTextView.getText().toString(), "(", ")"); ;
		}
		return data;
	}
	private static boolean isValidDate(ViewGroup rootView, int viewId){
		AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) rootView.findViewById(viewId);
		if (autoCompleteTextView != null) {
			return ((AutoCompleteTextViewArrayAdapter)autoCompleteTextView.getAdapter()).isValidItemSelected(autoCompleteTextView.getText().toString());
		}
		return false;
	}
}
