package com.leadwinner.gpms_upsida;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;

import com.leadwinner.gpms_upsida.adapters.ULBAndDesignationAdapter;
import com.leadwinner.gpms_upsida.dao.ULBDAO;
import com.leadwinner.gpms_upsida.dao.entity.ULBEntity;
import com.leadwinner.gpms_upsida.fragments.FragmentLogoutDialog;
import com.leadwinner.gpms_upsida.provider.OperationsProvider;
import java.util.List;

import static com.leadwinner.gpms_upsida.GPMSApplication.secureScreen;

public class ULBAndDesignationListActivity extends FragmentActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        secureScreen(ULBAndDesignationListActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ulb_designation_list);
        RecyclerView ulb_designation_rv = (RecyclerView) findViewById(R.id.ulb_designation_rv);
        FloatingActionButton logout_fab = (FloatingActionButton) findViewById(R.id.login_fab);
        logout_fab.setOnClickListener(this);


        LinearLayoutManager llm = new LinearLayoutManager(this);
        ulb_designation_rv.setLayoutManager(llm);
        ulb_designation_rv.setHasFixedSize(true);


        Context context = this; // Replace with appropriate context
        List<ULBEntity> ulbsList = ULBDAO.loadAllULBs(context);




        ULBAndDesignationAdapter ulbAndDesignationAdapter = new ULBAndDesignationAdapter(ulbsList, getApplicationContext());
        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(getApplicationContext());
        ulb_designation_rv.setLayoutManager(mLayoutManager);
        ulb_designation_rv.setItemAnimator(new DefaultItemAnimator());
        ulb_designation_rv.setAdapter(ulbAndDesignationAdapter);
        DividerItemDecoration itemDecorator = new DividerItemDecoration(this, DividerItemDecoration.VERTICAL);
        itemDecorator.setDrawable(ContextCompat.getDrawable(this, R.drawable.divider));
        ulb_designation_rv.addItemDecoration(itemDecorator);
    }

    @Override
    public void onClick(View v) {
        FragmentManager manager = getSupportFragmentManager();
        //    manager.popBackStack(logoutBackStateName,
        //            FragmentManager.POP_BACK_STACK_INCLUSIVE);
        DialogFragment logoutFragment = FragmentLogoutDialog.newInstance(getString(R.string.logout));
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        logoutFragment.show(fragmentTransaction, "Dialog");
    }
}
