package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkWiseDocumentEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CreateFolderDialogFragment extends DialogFragment implements View.OnClickListener {
    public Context context;
    TextInputLayout folderCheck;
    WorkWiseDocumentEntity workWiseDocumentEntity;
    private String winCode;
    private EditText folderNameEt;
    private TextView cancelBtn;
    private TextView submitBtn;
    private boolean status;

    public static CreateFolderDialogFragment newInstance(String name, boolean status, Context context, onConfirmationListener listener) {
        CreateFolderDialogFragment createFolderDialogFragment = new CreateFolderDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("folderName", name);
        createFolderDialogFragment.setArguments(bundle);
        return createFolderDialogFragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.createfolder_layout, container, false);
        cancelBtn = rootView.findViewById(R.id.cancel_btn);
        submitBtn = rootView.findViewById(R.id.submit_btn);
        TextView mainTitle = rootView.findViewById(R.id.mainTitle);
        folderCheck = rootView.findViewById(R.id.folderCheck);
        folderNameEt = rootView.findViewById(R.id.delayReasonName_et);
        context = getActivity();
        winCode = Objects.requireNonNull(getArguments()).getString("wincode");
        Log.d("wincodeCreateFolder", "onCreateView: " + winCode);
        cancelBtn.setOnClickListener(this);
        submitBtn.setOnClickListener(this);
        folderNameEt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                checkFolder(editable.toString());
                folderNameEt.setFilters(Utils.addInputFilters(folderNameEt));
            }
        });
        return rootView;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.cancel_btn, () -> Objects.requireNonNull(getDialog()).dismiss());
        actionsMap.put(R.id.submit_btn, () -> {
            ValidateData();
            addFolder();
            Objects.requireNonNull(getDialog()).dismiss();
        });

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "No action defined for this view", Toast.LENGTH_SHORT).show();
        }
    }


    @SuppressLint("ResourceAsColor")
    public void ValidateData() {
        workWiseDocumentEntity = new WorkWiseDocumentEntity();
        if (folderNameEt.getText().toString().equals("")) {
            submitBtn.setBackgroundColor(R.color.grey_background);
            cancelBtn.setBackgroundColor(R.color.blue_button);
            Toast.makeText(context, "Please enter FolderName", Toast.LENGTH_SHORT).show();

        } else {
            String name = folderNameEt.getText().toString();
            workWiseDocumentEntity.setName(name);
            workWiseDocumentEntity.setFolder(true);
            workWiseDocumentEntity.setWinCode(winCode);
        }
    }

    private void checkFolder(String name) {
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), null);
        mobileRequestEntity.setFileName(name);
        mobileRequestEntity.setWinCode(winCode);
        APIService apiService = ApiUtils.getAPIService();
        apiService.checkFolder(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.code() == Utils.OK) {

                    JsonObject object = Objects.requireNonNull(response.body()).getAsJsonObject();
                    status = object.get("status").getAsBoolean();
                    if (status) {
                        submitBtn.setEnabled(status);
                        folderCheck.setError("This Folder Name Already Exits");
                        folderCheck.setErrorTextAppearance(R.style.error_appearance);
                        folderCheck.setHintTextAppearance(R.style.error_appearance);
                        submitBtn.setVisibility(View.GONE);
                    } else {
                        folderCheck.setError("This Folder Name Is Available");
                        folderCheck.setErrorTextAppearance(R.style.passed_appearance);
                        folderCheck.setHintTextAppearance(R.style.passed_appearance);
                        submitBtn.setVisibility(View.VISIBLE);
                    }
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                submitBtn.setEnabled(true);
            }
        });
    }

    private void addFolder() {
        assert getArguments() != null;
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(getActivity(), new Gson().toJson(workWiseDocumentEntity));
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        apiService.saveDocuments(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                if (response.code() == Utils.OK) {
                    dialog.dismiss();
                    Toast.makeText(context, "Folder Name Created Successfully", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                Utils.failureCase(context, dialog, t.toString());

            }
        });

    }

    public interface onConfirmationListener {
        void onCreateFolder(boolean status);
    }
}

