package com.leadwinner.gpms_upsida.fragments;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.MainCategoryDaoRoom;
import com.leadwinner.gpms_upsida.dao.entity.MainCategoryEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Lopamudra on 20/04/2018.
 */

public class MainCategoryFilterDailog extends DialogFragment {

    ListView list_view;
    View rootView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.Dialog_No_Border);
    }

    public static MainCategoryFilterDailog newInstance(String message,
                                                       MainCategorySelected listener) {
        MainCategoryFilterDailog frag = new MainCategoryFilterDailog();
        frag.setTargetFragment((Fragment) listener, 1);
        Bundle args = new Bundle();
        args.putString("message", message);
        frag.setArguments(args);
        return frag;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        if (rootView == null) {
            rootView = inflater.inflate(R.layout.dialog_main_category_filter, container, false);

            list_view = (ListView) rootView.findViewById(R.id.list_view);

//            final List<MainCategoryEntity> workTypeArray = MainCategoryDAO.loadAllMainCategories(getContext().getContentResolver());
            final List<MainCategoryEntity> workTypeArray = MainCategoryDaoRoom.loadAllMainCategories(getContext());

            final List<String> categories = new ArrayList<String>();
            for (MainCategoryEntity names : workTypeArray) {
                categories.add("" + names.getName());
            }
            categories.add("All");
            ArrayAdapter adapter = new ArrayAdapter<String>(getContext(),
                    R.layout.terms_and_conditions_view, R.id.tv_msg, categories);

            list_view.setAdapter(adapter);

            list_view.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                   // Toast.makeText(getContext(), "" + categories.get(i), Toast.LENGTH_SHORT).show();
                    ((MainCategoryFilterDailog.MainCategorySelected) getTargetFragment())
                            .selectedName(""+categories.get(i));
                    getDialog().dismiss();
                }
            });
        }
        return rootView;
    }

    public interface MainCategorySelected {

        void selectedName(String name);
    }
    @Override
    public void onCancel(DialogInterface dialog) {
        super.onCancel(dialog);
        ((MainCategoryFilterDailog.MainCategorySelected) getTargetFragment())
                .selectedName("");
    }
}
