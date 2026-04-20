package com.leadwinner.gpms_upsida.fragments;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DocumentsListAdapter;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkWiseDocumentEntity;
import com.leadwinner.gpms_upsida.models.AlertsAndMessagesModel;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.CustomTypefaceSpan;
import com.leadwinner.gpms_upsida.utils.Utils;

import org.apache.http.util.ByteArrayBuffer;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * A placeholder fragment containing a simple view.
 */
public class DocumentsForALLViewFragment extends ListFragment implements View.OnClickListener, CreateFolderDialogFragment.onConfirmationListener {
    WorkWiseDocumentEntity documentEntity;
    private View rootView;
    private TextView msg_tv;
    private ProgressBar progressBar;
    private Context context;
    private String winCode;
    private int pageNo;
    private ImageView createFloder;
    private List<WorkWiseDocumentEntity> documentList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.general_list_no_divider, container, false);
        progressBar = rootView.findViewById(R.id.progress_bar);
        TextView workName_tv = rootView.findViewById(R.id.work_name_tv);
        msg_tv = rootView.findViewById(R.id.msg_tv);
        createFloder = rootView.findViewById(R.id.createFolder);
        context = getActivity();
        winCode =((MainActivity)(context)).getAllStagesWorkWincode();
        Log.w("tsnWINCODE", "onCreateView: "+winCode );
        documentList = new ArrayList<>();
        createFloder.setVisibility(View.VISIBLE);
        workName_tv.setVisibility(View.GONE);
        workName_tv.setOnClickListener(this);
        createFloder.setOnClickListener(this);
        SpannableString nav_syncTitle = new SpannableString(("Document View"));
        Typeface font = Typeface.createFromAsset(context.getAssets(), "fonts/Quicksand-Regular.ttf");
        nav_syncTitle.setSpan(new RelativeSizeSpan(0.8f), 0, nav_syncTitle.length(), 0); // set size
        nav_syncTitle.setSpan(new CustomTypefaceSpan("", font), 0, nav_syncTitle.length(), Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        ((MainActivity) context).setToolbarTitle(nav_syncTitle.toString());
        getDocuments();
        addMenuItem();
        return rootView;
    }

    public void addMenuItem() {
        AlertsAndMessagesModel alertsAndMessagesModel = new AlertsAndMessagesModel
                (context, winCode, Utils.MODULES.INCP.name(), R.menu.alerts_messages);

    }

    @Override
    public void onClick(View v) {
        // Map to associate view IDs with their actions
        Map<Integer, Runnable> actionsMap = new HashMap<>();

        // Populate the map with actions
        actionsMap.put(R.id.work_name_tv, () ->
                Utils.showContentDialog(context, getArguments().getString("work_name", ""))
        );

        actionsMap.put(R.id.createFolder, () ->
                showPOPforFolder(context)
        );

        // Execute the action for the clicked view
        Runnable action = actionsMap.get(v.getId());
        if (action != null) {
            action.run();
        } else {
            // Optional: Handle unexpected view IDs
            Toast.makeText(v.getContext(), "Action not defined for this view", Toast.LENGTH_SHORT).show();
        }
    }


    private void showPOPforFolder(Context context) {
        FragmentTransaction fragmentTransaction = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
        CreateFolderDialogFragment createFloderFragment = CreateFolderDialogFragment.newInstance("Do you Want Create Folder..!", true, context, this);
        Bundle bundle = new Bundle();
        bundle.putString("wincode", winCode);
        createFloderFragment.setArguments(bundle);
        createFloderFragment.show(fragmentTransaction, "tag");
    }

    private void getDocuments() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(getActivity())) {
          /*  getDocumentsTask = new GetDocumentsTask();
            getDocumentsTask.execute();*/

            getDocumentData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getDocumentData() {
        final ProgressDialog dialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        Log.d("API_BODY", mobileRequestEntity.toString());
//        mobileRequestEntity.setFolderId(((MainActivity) context).getFolderId());

        apiService.getDocumentsList(mobileRequestEntity).enqueue(new Callback<List<WorkWiseDocumentEntity>>() {

//            Log.d("typing","working");
            @Override
            public void onResponse(Call<List<WorkWiseDocumentEntity>> call, Response<List<WorkWiseDocumentEntity>> response) {
                dialog.dismiss();
                Log.w("tsnWINCODE", "onResponse: " + response.body());
                if (response.code() == Utils.OK) {
                    documentList = response.body();
                    Log.w("tsnWINCODE", "onResponse: " + documentList.size());
                    if (documentList != null && !documentList.isEmpty()) {
                        DocumentsListAdapter adapter = new DocumentsListAdapter(getActivity(), documentList);
                        setListAdapter(adapter);
                        Utils.showListItemsDetails(context, rootView.findViewById(android.R.id.list));
                    } else {
                        msg_tv.setVisibility(View.VISIBLE);
                        msg_tv.setText(getString(R.string.no_data_found));
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        msg = response.errorBody().string();
                    } catch (Exception e) {
                        Log.e(Utils.EXCEPTION, e.toString());
                    }
                    Utils.sessionExpired(context, "" + msg);
                } else {
                    Toast.makeText(context, getString(R.string.toast_inception_failure), Toast.LENGTH_SHORT).show();

                }
            }
            @Override
            public void onFailure(Call<List<WorkWiseDocumentEntity>> call, Throwable t) {
                dialog.dismiss();

                Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();

            }
        });
    }


    @Override
    public void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        WorkWiseDocumentEntity documentEntity = (WorkWiseDocumentEntity) l.getItemAtPosition(position);
        Fragment fragment = null;
        if (documentEntity.isFolder()) {
            //v changed
            ((MainActivity) context).setFolderId(documentEntity.getId());
            pageNo = ((MainActivity) context).getPageNo();
            ((MainActivity) context).setPageNo(++pageNo);
            fragment = new DocumentsViewFragments();
        } else {
            try {
                String filename = documentEntity.getDocumentName();
                String encodedFilename = URLEncoder.encode(filename, "UTF-8").replace("+", "%20");
                openFile(HttpHelper.DOCUMENT_URL + encodedFilename);
            } catch (ActivityNotFoundException e) {
                Log.e(Utils.EXCEPTION, e.toString());
                //for checking app is installed or not
                boolean isAppInstalled = appInstalledOrNot();
                if (isAppInstalled) {
                    Intent LaunchIntent = context.getPackageManager().getLaunchIntentForPackage("com.meltingsource.DocsViewer");
                    context.startActivity(LaunchIntent);
                } else {
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                    alertDialog.setTitle("Docs Viewer Required...");
                    alertDialog.setMessage("Do you want install Docs Viewer ?");
                    alertDialog.setPositiveButton(getString(R.string.yes), new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            Intent intent = new Intent(Intent.ACTION_VIEW);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            intent.setData(Uri.parse("market://details?id=" + "com.meltingsource.DocsViewer"));
                            startActivity(intent);

                        }
                    });
                    alertDialog.setNegativeButton(getString(R.string.no), new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.cancel();
                        }
                    });
                    alertDialog.show();
                }
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION, e.toString());
                Toast.makeText(context, getString(R.string.open_file_fail_toast), Toast.LENGTH_SHORT).show();
            }
        }

        if (fragment != null) {
            FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
            Bundle bundle = new Bundle();
            bundle.putBoolean("folderStatus", documentEntity.isFolder());
            FragmentTransaction transaction = manager.beginTransaction();
            fragment.setArguments(bundle);
            transaction.addToBackStack(null);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        }
    }

    private boolean appInstalledOrNot() {
        PackageManager pm = getContext().getPackageManager();
        try {
            pm.getPackageInfo("com.meltingsource.DocsViewer", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
        }

        return false;
    }

    private boolean appCadInstalledOrNot() {
        PackageManager pm = getContext().getPackageManager();
        try {
            pm.getPackageInfo("com.gstarmc.android", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
        }

        return false;
    }

    private void openFile(String url) {
        // Create URI
        Uri uri = Uri.parse(url);

        if (url.contains(".dwg") || url.contains(".dxf") || url.contains(".dwt") || url.contains(".dws")
                || url.contains(".ocf") || url.contains(".shx") || url.contains(".sht") ||
                url.contains(".shp") || url.contains(".ttf")) {
            boolean appCadInstalled = appCadInstalledOrNot();
            if (appCadInstalled) {
                new DownloadDWGFile(url, uri).execute();

            } else {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle("Docs Viewer Required...");
                alertDialog.setMessage("Do you want install CAD Viewer ?");
                alertDialog.setPositiveButton(getString(R.string.yes), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        intent.setData(Uri.parse("market://details?id=" + "com.gstarmc.android"));
                        startActivity(intent);

                    }
                });
                alertDialog.setNegativeButton(getString(R.string.no), new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
                alertDialog.show();
            }

        } else {
//            new DownloadLocalFiles(url, uri).execute();
            new DownloadLocalFiles(url).execute();
        }

    }

    public void onBack() {

        Fragment fragment;
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        pageNo = ((MainActivity) context).getPageNo();
        if (pageNo > 1) {
            fragment = new DocumentsForALLViewFragment();
            ((MainActivity) context).setFolderId(null);
            ((MainActivity) context).setPageNo(--pageNo);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        } else {
            // fragment = new CommissionerToBeCheckedApprovalViewFragment();
            ((MainActivity) getActivity()).onBack();
            // manager.popBackStack(new CommissionerToBeCheckedApprovalViewFragment().getClass().getName(), FragmentManager.POP_BACK_STACK_INCLUSIVE);
        }


    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();

    }

    @Override
    public void onCreateFolder(boolean status) {

    }

    private class DownloadDWGFile extends AsyncTask<Void, Void, Void> {
        String url = "";
        Uri uri;
        ProgressDialog progressDialog;

        public DownloadDWGFile(String url, Uri uri) {
            this.url = url;
            this.uri = uri;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", context.getString(R.string.progress_loading));
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                File root = android.os.Environment.getExternalStorageDirectory();

                File dir = new File(root.getAbsolutePath() + "/GPMS_Docs");
                if (dir.exists() == false) {
                    dir.mkdirs();
                }
                String fileExtension = ".dwg";
                URL url1 = new URL(url);

                String fileName = new File(new URL(url).getPath()).getName();

                int dotIndex = fileName.lastIndexOf('.');
                fileExtension = (dotIndex == -1) ? "" : fileName.substring(dotIndex + 1);
               /* if (url.contains(".dwg")) {
                    fileExtension = ".dwg";
                } else if (url.contains(".dxf")) {
                    fileExtension = ".dxf";
                } else if (url.contains(".dwt")) {
                    fileExtension = ".dwt";
                } else if (url.contains(".dws")) {
                    fileExtension = ".dws";
                } else if (url.contains(".ocf")) {
                    fileExtension = ".ocf";
                } else if (url.contains(".shx")) {
                    fileExtension = ".shx";
                } else if (url.contains(".sht")) {
                    fileExtension = ".sht";
                } else if (url.contains(".shp")) {
                    fileExtension = ".shp";
                } else if (url.contains(".ttf")) {
                    fileExtension = ".ttf";
                }
*/
                File file = new File(dir, "My_" + new Date().getTime() + "." + fileExtension);

                /* Open a connection to that URL. */
                URLConnection ucon = url1.openConnection();

                /*
                 * Define InputStreams to read from the URLConnection.
                 */
                InputStream is = ucon.getInputStream();
                BufferedInputStream bis = new BufferedInputStream(is);

                /*
                 * Read bytes to the Buffer until there is nothing more to read(-1).
                 */
                ByteArrayBuffer baf = new ByteArrayBuffer(5000);
                int current = 0;
                while ((current = bis.read()) != -1) {
                    baf.append((byte) current);
                }

                /* Convert the Bytes read to a String. */
                FileOutputStream fos = new FileOutputStream(file);
                fos.write(baf.toByteArray());
                fos.flush();
                fos.close();
                uri = Uri.fromFile(file);
            } catch (IOException e) {

            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressDialog.dismiss();
            Intent LaunchIntent = new Intent(Intent.ACTION_VIEW);
            //context.getPackageManager().getLaunchIntentForPackage("com.gstarmc.android");
            LaunchIntent.setDataAndType(uri, "application/dwg");
            // LaunchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            LaunchIntent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
            //   LaunchIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            //context.startActivity(LaunchIntent);
            Intent intent = Intent.createChooser(LaunchIntent, "Open File");
            try {
//                startActivity(intent);
                try {
                    startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("DocumentsForALLView", "No app found to open this file", e);
                    Toast.makeText(context, "No app found to open this file", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    Log.e("DocumentsForALLView", "Error opening file", e);
                    Toast.makeText(context, "Error opening file", Toast.LENGTH_SHORT).show();
                }
            } catch (ActivityNotFoundException e) {
                // Instruct the user to install a PDF reader here, or something
            }
        }
    }

    private class DownloadLocalFiles extends AsyncTask<Void, Void, Void> {
        String url = "";
        Uri uri;
        ProgressDialog progressDialog;

        public DownloadLocalFiles(String url) {
            this.url = url;
//            this.uri = uri;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = ProgressDialog.show(context, "", context.getString(R.string.progress_loading));
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                File root = android.os.Environment.getExternalStorageDirectory();

                File dir = new File(root.getAbsolutePath() + "/GPMS_Docs");
                if (dir.exists() == false) {
                    dir.mkdirs();
                }
                String fileExtension = ".doc";
                URL url1 = new URL(url);

                String fileName = new File(String.valueOf(uri)).getName();
                int dotIndex = fileName.lastIndexOf('.');
                fileExtension = (dotIndex == -1) ? "" : fileName.substring(dotIndex + 1);

                /*if (url.contains(".doc")) {
                    fileExtension = ".doc";
                } else if (url.contains(".docx")) {
                    fileExtension = ".docx";
                } else if (url.contains(".pdf")) {
                    fileExtension = ".pdf";
                } else if (url.contains(".ppt")) {
                    fileExtension = ".ppt";
                } else if (url.contains(".pptx")) {
                    fileExtension = ".pptx";
                } else if (url.contains(".xls")) {
                    fileExtension = ".xls";
                } else if (url.contains(".xlsx")) {
                    fileExtension = ".xlsx";
                } else if (url.contains(".rtf")) {
                    fileExtension = ".rtf";
                } else if (url.contains(".wav")) {
                    fileExtension = ".wav";
                }else if (url.contains(".mp3")) {
                    fileExtension = ".mp3";
                }else if (url.contains(".gif")) {
                    fileExtension = ".gif";
                }else if (url.contains(".jpg")) {
                    fileExtension = ".jpg";
                }else if (url.contains(".jpeg")) {
                    fileExtension = ".jpeg";
                }else if (url.contains(".png")) {
                    fileExtension = ".png";
                }else if (url.contains(".txt")) {
                    fileExtension = ".txt";
                }else if (url.contains(".3gp")) {
                    fileExtension = ".3gp";
                }else if (url.contains(".mpg")) {
                    fileExtension = ".mpg";
                }else if (url.contains(".mpeg")) {
                    fileExtension = ".mpeg";
                }else if (url.contains(".mpe")) {
                    fileExtension = ".mpe";
                }*/
                File file = new File(dir, "My_" + new Date().getTime() + "." + fileExtension);

                /* Open a connection to that URL. */
                URLConnection ucon = url1.openConnection();

                /*
                 * Define InputStreams to read from the URLConnection.
                 */
                InputStream is = ucon.getInputStream();
                BufferedInputStream bis = new BufferedInputStream(is);

                /*
                 * Read bytes to the Buffer until there is nothing more to read(-1).
                 */
                ByteArrayBuffer baf = new ByteArrayBuffer(5000);
                int current = 0;
                while ((current = bis.read()) != -1) {
                    baf.append((byte) current);
                }

                /* Convert the Bytes read to a String. */
                FileOutputStream fos = new FileOutputStream(file);
                fos.write(baf.toByteArray());
                fos.flush();
                fos.close();
                //    uri = Uri.fromFile(file);
                uri = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider.GenericFileProvider", file);
            } catch (IOException e) {

            }
            return null;

        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            progressDialog.dismiss();
            Intent intent = new Intent(Intent.ACTION_VIEW);

            // Check what kind of file you are trying to open, by comparing the url with extensions.
            // When the if condition is matched, plugin sets the correct intent (mime) type,
            // so Android knew what application to use to open the file
            if (url.contains(".doc") || url.contains(".docx")) {
                // Word document
                intent.setDataAndType(uri, "application/msword");
            } else if (url.contains(".pdf")) {
                // PDF file

                intent.setDataAndType(uri, "application/pdf");
            } else if (url.contains(".ppt") || url.contains(".pptx")) {
                // Powerpoint file
                intent.setDataAndType(uri, "application/vnd.ms-powerpoint");
            } else if (url.contains(".xls") || url.contains(".xlsx"))  {
                intent.setPackage("com.microsoft.office.excel");
                intent.setDataAndType(uri, "application/vnd.ms-excel");
            } else if (url.contains(".xlsx")) {
                // Excel file
                intent.setDataAndType(uri, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            } else if (url.contains(".rtf")) {
                // RTF file
                intent.setDataAndType(uri, "application/rtf");
            } else if (url.contains(".wav") || url.contains(".mp3")) {
                // WAV audio file
                intent.setDataAndType(uri, "audio/x-wav");
            } else if (url.contains(".gif")) {
                // GIF file
                intent.setDataAndType(uri, "image/gif");
            } else if (url.contains(".jpg") || url.contains(".jpeg") || url.contains(".png") || url.contains(".JPG")) {
                // JPG file
                intent.setDataAndType(uri, "image/jpeg");
            } else if (url.contains(".txt")) {
                // Text file
                intent.setDataAndType(uri, "text/plain");
            } else if (url.contains(".3gp") || url.contains(".mpg") || url.contains(".mpeg") || url.contains(".mpe") || url.contains(".mp4") || url.contains(".avi")) {
                // Video files
                intent.setDataAndType(uri, "video/*");
            } else {
                //if you want you can also define the intent type for any other file

                //additionally use else clause below, to manage other unknown extensions
                //in this case, Android will show all applications installed on the device
                //so you can choose which application to usez

                intent.setDataAndType(uri, "*/*");
            }
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            try{
            startActivity(intent);
            } catch (Exception e) {
                Log.e("OpenFile", "Error opening file", e);
                Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
            if (url.contains(".zip") || url.contains(".rar")) {
                Intent intent2 = new Intent(Intent.ACTION_VIEW, uri);
                intent2.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent2.setPackage("com.android.chrome");
                try {
                    startActivity(intent2);
                } catch (ActivityNotFoundException ex) {

                    // Chrome browser presumably not installed so allow user to choose instead
                    intent2.setPackage(null);
                    context.startActivity(intent2);
                }
            }
        }
    }
}
