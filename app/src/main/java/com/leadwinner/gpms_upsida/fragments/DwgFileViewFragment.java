package com.leadwinner.gpms_upsida.fragments;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.VersionEntity;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DwgFileViewFragment extends Fragment {

    private View rootView;
    private Context context;
    private String url;
    WebView mywebview;
    private List<VersionEntity> versionEntityList;
    private ImageView compare_iv;
    private int version1 = -1;
    private int version2 = -1;
    private String fileName1;
    private String fileName2;
    private String winCode;
    private TextView compare_versions_tv;
    private TextView current_version_tv;
    private int temp = 0;
    private String versionCompareUrl;
    private String accessToken;
    private String urn;
    private String dwgFileName;
    private String fileNumber;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.fragment_web_view, container, false);
        context = getActivity();
        compare_iv = (ImageView) rootView.findViewById(R.id.compare_iv);
        compare_versions_tv = (TextView) rootView.findViewById(R.id.compare_versions_tv);
        current_version_tv = (TextView) rootView.findViewById(R.id.current_version_tv);
        mywebview = (WebView) rootView.findViewById(R.id.webView);
        mywebview.setWebViewClient(new MyBrowser());
        mywebview.getSettings().setLoadsImagesAutomatically(true);
        mywebview.getSettings().setJavaScriptEnabled(true);
        mywebview.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        mywebview.getSettings().setLoadsImagesAutomatically(true);
        mywebview.getSettings().setCacheMode(WebSettings.LOAD_CACHE_ELSE_NETWORK);
  //      mywebview.getSettings().setAppCacheEnabled(true);
        mywebview.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);
        mywebview.getSettings().setDomStorageEnabled(true);
        mywebview.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        mywebview.getSettings().setUseWideViewPort(true);
        mywebview.getSettings().setSavePassword(true);
        mywebview.getSettings().setSaveFormData(true);
        mywebview.getSettings().setEnableSmoothTransition(true);
        mPopulateData();
        compare_iv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                compareVersionPopup();
            }
        });

        return rootView;
    }

    private void mPopulateData() {
        urn = getArguments().getString("urn");
        accessToken = getArguments().getString("accessToken");
        winCode = getArguments().getString("winCode", null);
        dwgFileName = getArguments().getString("dwgFileName", null);
        fileNumber = getArguments().getString("fileNumber", null);
        //Creating URL with URN and accessToken to view Drawing in webview with that API
        url = "https://models.autodesk.io/view.html?urn=" + urn + "&token=" + accessToken;
        Log.w("URL", url);
        mywebview.loadUrl(url);
        temp = 1;

        mGetVersionsList();
    }


    private void mGetVersionsList() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, fileNumber);
        apiService.getVersionList(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    JsonArray versionResponseJsonObject = response.body().getAsJsonArray();
                    Log.w("details", "D: " + versionResponseJsonObject.toString());
                    versionEntityList = new Gson().fromJson(versionResponseJsonObject, new TypeToken<List<VersionEntity>>() {
                    }.getType());
                    if (versionEntityList.size()>1 ) {
                        VersionEntity versionEntity = new VersionEntity("0", "non", "nun", "url", "svn", -1, 0, false);
                        versionEntityList.add(0, versionEntity);
                    } else {
                        compare_iv.setVisibility(View.GONE);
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
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                progressDialog.dismiss();
                Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });

    }


    private void compareVersionPopup() {

        final Dialog dialog = new Dialog(getActivity());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.version_compare_popup);
        dialog.setCancelable(true);

        // set the custom dialog components - text, image and button
        final Spinner spinner1 = (Spinner) dialog.findViewById(R.id.spinner1);
        final Spinner spinner2 = (Spinner) dialog.findViewById(R.id.spinner2);

        Button cancel_btn = (Button) dialog.findViewById(R.id.cancel_btn);
        Button ok_btn = (Button) dialog.findViewById(R.id.ok_btn);
        SpinnerAdapter adapter1 = new SpinnerAdapter(context);
        SpinnerAdapter adapter2 = new SpinnerAdapter(context);
        spinner1.setAdapter(adapter1);
        spinner2.setAdapter(adapter2);
        spinner1.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                version1 = versionEntityList.get(position).getVersion();
                fileName1 = versionEntityList.get(position).getDwgFileName();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // TODO Auto-generated method stub

            }
        });

        spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                version2 = versionEntityList.get(position).getVersion();
                fileName2 = versionEntityList.get(position).getDwgFileName();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // TODO Auto-generated method stub

            }
        });

        ok_btn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                // TODO Auto-generated method stub
                if (version1 == -1 || version2 == -1) {
                    Toast.makeText(context, "select version", Toast.LENGTH_SHORT).show();
                } else if (version1 == version2) {
                    Toast.makeText(context, "Version should be different", Toast.LENGTH_SHORT).show();
                } else {
                    dialog.cancel();
                    requestForCompare();
                }

            }
        });

        cancel_btn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                dialog.cancel();
            }
        });
        dialog.show();

    }

    private void requestForCompare() {
        final ProgressDialog progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        final MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, "");
        mobileRequestEntity.setWinCode(winCode);
        mobileRequestEntity.setVersion1(version1);
        mobileRequestEntity.setVersion2(version2);
        mobileRequestEntity.setDwgFileName1(fileName1);
        mobileRequestEntity.setDwgFileName2(fileName2);
        apiService.getCompairingUrl(mobileRequestEntity).enqueue(new Callback<JsonElement>() {
            @Override
            public void onResponse(Call<JsonElement> call, Response<JsonElement> response) {
                progressDialog.dismiss();
                if (response.code() == Utils.OK) {
                    versionCompareUrl = response.body().getAsString();
                    temp = 2;
                    mCompareVersion(versionCompareUrl);
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string().toString();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION,e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonElement> call, Throwable t) {
                progressDialog.dismiss();
                Log.w("Http", "" + t.toString());
                Toast.makeText(context,
                        context.getString(R.string.toast_login_failure), Toast.LENGTH_SHORT)
                        .show();
            }
        });
    }

    private void mCompareVersion(String versionCompareUrl) {
        mywebview.clearView();
        mywebview.loadUrl(versionCompareUrl);
        compare_versions_tv.setText("Version-" + version1 + " VS " + "Version-" + version2);
        compare_versions_tv.setVisibility(View.VISIBLE);
        current_version_tv.setVisibility(View.VISIBLE);
        current_version_tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                temp = 1;
                mywebview.clearView();
                mywebview.loadUrl(url);
                compare_versions_tv.setVisibility(View.GONE);
                current_version_tv.setVisibility(View.GONE);
            }
        });
    }


    private class MyBrowser extends WebViewClient {
        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            view.loadUrl(url);
            return true;
        }

        @Override
        public void onReceivedError(WebView view, int errorCode,
                                    String description, String failingUrl) {
            Log.w("http", "" + description + "....." + failingUrl);
        }

        @Override
        public void onPageFinished(WebView view, String url1) {
            if (temp == 1) {
                url = url1;
            } else if (temp == 2) {
                versionCompareUrl = url1;
            }
            super.onPageFinished(view, url1);
        }

    }

    public class SpinnerAdapter extends BaseAdapter {
        Context context;
        private LayoutInflater mInflater;

        public SpinnerAdapter(Context context) {
            this.context = context;
        }

        @Override
        public int getCount() {
            return versionEntityList.size();
        }

        @Override
        public Object getItem(int position) {
            return position;
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getDropDownView(int position, View convertView, ViewGroup parent) {
            TextView txt = new TextView(getActivity());
            txt.setPadding(16, 5, 5, 5);
            txt.setTextSize(18);
            txt.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
            if (position == 0) {
                txt.setText("Select version");
            } else {
                txt.setText("Version-" + versionEntityList.get(position).getVersion());
            }
            txt.setBackgroundColor(Color.parseColor("#ffffff"));
            txt.setTextColor(Color.parseColor("#000000"));
            return txt;
        }

        public View getView(int i, View view, ViewGroup viewgroup) {
            TextView txt = new TextView(getActivity());
            txt.setGravity(Gravity.CENTER | Gravity.START);
            txt.setPadding(16, 5, 5, 5);
            txt.setTextSize(16);
            txt.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_action_expand, 0);
            if (i == 0) {
                txt.setText("Select version");
            } else {
                txt.setText("Version-" + versionEntityList.get(i).getVersion());
            }
            txt.setTextColor(Color.parseColor("#000000"));
            return txt;
        }
    }


    static class ListContent {
        TextView text;
    }
}



