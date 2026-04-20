package com.leadwinner.gpms_upsida.fragments;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.ListFragment;

import com.leadwinner.gpms_upsida.CameraX.CameraFrament;
import com.leadwinner.gpms_upsida.CameraX.CommonCamera;
import com.leadwinner.gpms_upsida.GPMSApplication;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.adapters.DocumentsItemAdapter;
import com.leadwinner.gpms_upsida.dao.entity.ImageEntity;
import com.leadwinner.gpms_upsida.dao.entity.MobileRequestEntity;
import com.leadwinner.gpms_upsida.dao.entity.WorkWiseDocumentEntity;
import com.leadwinner.gpms_upsida.models.NetworkConnectivityUtils;
import com.leadwinner.gpms_upsida.network.APIService;
import com.leadwinner.gpms_upsida.network.ApiUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.ImageUtil;
import com.leadwinner.gpms_upsida.utils.PathUtil;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.leadwinner.gpms_upsida.view.FlowLayout;

import org.apache.http.util.ByteArrayBuffer;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DocumentsViewFragments extends ListFragment implements View.OnClickListener, CreateFileNameDailogFragment.onConfirmationListener, CommonCamera {
    private static final int MAX_PHOTOS = 10;
    TextView take_picture_tv;
    List<String> encodedImage;
    View rootView;
    private Context context;
    private List<WorkWiseDocumentEntity> documentList;
    private String winCode;
    private int pictureCount;
    private TextView picture_count_tv;
    private LinearLayout images_linearLayout;
    private Button pdfConverter;
    private RelativeLayout takeimageTv;
    private RelativeLayout upload_doc_tv;
    private FlowLayout uploadedFiles_fl;
    private FlowLayout pdfPath;
    private LinearLayout documentlinear;
    private LinearLayout pdfviewlinear;
    private String folderId;
    private Button submit_btn;
    private Button openPdf;
    private Button submit_pdf;
    public ArrayList<Bitmap> images;
    private File pdfFile;
    private String pdfFileName;
    String encodeFileToBase64Binary;
    private String path = null;
    private String extension;
    private Uri getUri;
    private String imagePath;
    private Bitmap bitmap;
    private long time;

    public Uri getGetUri() {
        return getUri;
    }

    public void setGetUri(Uri getUri) {
        this.getUri = getUri;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        rootView = inflater.inflate(R.layout.doument_file_layout, container, false);
        take_picture_tv = rootView.findViewById(R.id.take_picture_tv);
        ImageView take_picture_iv = rootView.findViewById(R.id.take_picture_iv);
        images_linearLayout = rootView.findViewById(R.id.images_ll);
        picture_count_tv = rootView.findViewById(R.id.picture_count_tv);
        pdfConverter = rootView.findViewById(R.id.pdfConverter);
        uploadedFiles_fl = rootView.findViewById(R.id.uploaded_files_fl);
        ImageView uploadDocument = rootView.findViewById(R.id.uploadDocument);
        documentlinear = rootView.findViewById(R.id.documentlinear);
        submit_btn = rootView.findViewById(R.id.submit_btn);
        pdfPath = rootView.findViewById(R.id.pdfPath);
        openPdf = rootView.findViewById(R.id.openPdf);
        submit_pdf = rootView.findViewById(R.id.submit_pdf);
        pdfviewlinear = rootView.findViewById(R.id.pdfviewlinear);
        context = getActivity();
        takeimageTv = rootView.findViewById(R.id.takeimageTv);
        upload_doc_tv = rootView.findViewById(R.id.upload_doc_tv);
        encodedImage = new ArrayList<>();
        take_picture_iv.setOnClickListener(this);
        uploadDocument.setOnClickListener(this);
        pdfConverter.setOnClickListener(this);
        openPdf.setOnClickListener(this);
        submit_btn.setOnClickListener(this);
        submit_pdf.setOnClickListener(this);
        winCode = ((MainActivity) (context)).getAllStagesWorkWincode();
        getDocuments();

        images = new ArrayList<>();
        return rootView;
    }

    private void getDocuments() {
        if (NetworkConnectivityUtils.checkForNetworkConnectivity(requireActivity())) {
            getDocumentData();
        } else {
            Toast.makeText(getActivity(),
                    getString(R.string.toast_no_internet), Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private void getDocumentData() {
        APIService apiService = ApiUtils.getAPIService();
        MobileRequestEntity mobileRequestEntity = Utils.setMobReqEntity(context, winCode);
        mobileRequestEntity.setFolderId(((MainActivity) context).getFolderId());
        apiService.getDocumentsList(mobileRequestEntity).enqueue(new Callback<List<WorkWiseDocumentEntity>>() {
            @Override
            public void onResponse(@NonNull Call<List<WorkWiseDocumentEntity>> call, @NonNull Response<List<WorkWiseDocumentEntity>> response) {
                if (response.code() == Utils.OK) {
                    documentList = response.body();
                    if (documentList != null && !documentList.isEmpty()) {
                        DocumentsItemAdapter documentsItemAdapter=new DocumentsItemAdapter(context,documentList);
                        setListAdapter(documentsItemAdapter);
                    }
                } else if (response.code() == Utils.UNAUTHORISED) {
                    String msg = "Session expired";
                    try {
                        assert response.errorBody() != null;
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
            public void onFailure(@NonNull Call<List<WorkWiseDocumentEntity>> call, @NonNull Throwable t) {
                Toast.makeText(context, getString(R.string.toast_login_failure), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        WorkWiseDocumentEntity documentEntity = (WorkWiseDocumentEntity) l.getItemAtPosition(position);
        try {
            String filename = documentEntity.getDocumentName();
            String encodedFilename = URLEncoder.encode(filename, "UTF-8").replace("+", "%20");
            openFile(HttpHelper.DOCUMENT_URL + encodedFilename);
        } catch (ActivityNotFoundException e) {
            Log.e(Utils.EXCEPTION, e.toString());
            boolean isAppInstalled = appInstalledOrNot();
            if (isAppInstalled) {
                Intent LaunchIntent = context.getPackageManager().getLaunchIntentForPackage("com.meltingsource.DocsViewer");
                context.startActivity(LaunchIntent);
            } else {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle("Docs Viewer Required...");
                alertDialog.setMessage("Do you want install Docs Viewer ?");
                alertDialog.setPositiveButton(getString(R.string.yes), (dialog, which) -> {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.setData(Uri.parse("market://details?id=" + "com.meltingsource.DocsViewer"));
                    startActivity(intent);
                });
                alertDialog.setNegativeButton(getString(R.string.no), (dialog, which) -> dialog.cancel());
                alertDialog.show();
            }
        } catch (Exception e) {
            Log.e(Utils.EXCEPTION, e.toString());
            Toast.makeText(context, getString(R.string.open_file_fail_toast), Toast.LENGTH_SHORT).show();
        }
    }


    /*
        @anji
        @encoded File to Base 64
     */
    private String encodeFileToBase64Binary(File yourFile) {
        int size = (int) yourFile.length();
        byte[] bytes = new byte[size];
        try {
            BufferedInputStream buf = new BufferedInputStream(new FileInputStream(yourFile));
            buf.read(bytes, 0, bytes.length);
            buf.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

//        String encoded = Base64.encodeBase64(bytes,Base64.);
        String encoded= Base64.encodeToString(bytes,Base64.NO_WRAP);
        return encoded;
    }

    public void localDocumentView() {
        takeimageTv.setVisibility(View.GONE);
        try {
            File file = new File(String.valueOf(pdfFile));
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setDataAndType(FileProvider.getUriForFile(GPMSApplication.getAct(), GPMSApplication.getAct().getApplicationContext().getPackageName() + ".provider.GenericFileProvider", file), "application/pdf");
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(getContext(), "No Application Available to View PDF", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean appInstalledOrNot() {
        PackageManager pm = requireContext().getPackageManager();
        try {
            pm.getPackageInfo("com.meltingsource.DocsViewer", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }

        return false;
    }

    private boolean appCadInstalledOrNot() {
        PackageManager pm = requireContext().getPackageManager();
        try {
            pm.getPackageInfo("com.gstarmc.android", PackageManager.GET_ACTIVITIES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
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
                new DocumentsViewFragments.DownloadDWGFile(url, uri).execute();

            } else {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(context);
                alertDialog.setTitle("Docs Viewer Required...");
                alertDialog.setMessage("Do you want install CAD Viewer ?");
                alertDialog.setPositiveButton(getString(R.string.yes), (dialog, which) -> {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.setData(Uri.parse("market://details?id=" + "com.gstarmc.android"));
                    startActivity(intent);

                });
                alertDialog.setNegativeButton(getString(R.string.no), (dialog, which) -> dialog.cancel());
                alertDialog.show();
            }

        } else {
            new DocumentsViewFragments.DownloadLocalFiles(url, uri).execute();
        }

    }

    public void onBack() {

        Fragment fragment;
        FragmentManager manager = ((FragmentActivity) context).getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        int pageNo = ((MainActivity) context).getPageNo();
        if (pageNo > 1) {
            fragment = new DocumentsForALLViewFragment();
            ((MainActivity) context).setFolderId(null);
            ((MainActivity) context).setPageNo(--pageNo);
            transaction.replace(R.id.container, fragment);
            transaction.commit();
        } else {
            ((MainActivity) requireActivity()).onBack();
        }
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.take_picture_iv) {
            if (encodedImage.size() < MAX_PHOTOS) {
                if (Build.VERSION.SDK_INT <= 30) {
                    openCamera(UUID.randomUUID().toString());
                } else {
                    openCamera("Document_IMAGE");
                }
            } else {
                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
            }
        } else if (id == R.id.uploadDocument) {
            showFileChooser();
        } else if (id == R.id.pdfConverter) {
            createPDFWithMultipleImage();
        } else if (id == R.id.openPdf) {
            localDocumentView();
        } else if (id == R.id.submit_pdf) {
            encodeFileToBase64Binary = encodeFileToBase64Binary(pdfFile);
            showPOPforFolder(context, winCode);
            pdfviewlinear.setVisibility(View.GONE);
            submit_pdf.setVisibility(View.GONE);
            openPdf.setVisibility(View.GONE);
        }else if(id==R.id.submit_btn){
            File file= new File(path);
            encodeFileToBase64Binary = encodeFileToBase64Binary(file);
            showPOPforFolder(context, winCode);
            submit_btn.setVisibility(View.GONE);
            upload_doc_tv.setVisibility(View.GONE);
            documentlinear.setVisibility(View.GONE);
        }

    }

    private void showPOPforFolder(Context context, String wincode) {
        FragmentTransaction fragmentTransaction = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
        CreateFileNameDailogFragment createFileNameDailogFragment = CreateFileNameDailogFragment.newInstance("Do you Want Create Folder..!", true, context, this);
        Bundle bundle = new Bundle();
        bundle.putString("folderId",folderId);
        bundle.putString("wincode", winCode);
        bundle.putString("extension",extension);
        bundle.putString("pdfFile",encodeFileToBase64Binary);
        createFileNameDailogFragment.setArguments(bundle);
        createFileNameDailogFragment.show(fragmentTransaction, "tag");
    }

    private void createPDFWithMultipleImage() {
        File file = getOutputFile();

        if (file != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                PdfDocument pdfDocument = new PdfDocument();
                for (int i = 0; i < encodedImage.size(); i++) {
                    Bitmap bitmap = Utils.convertBase64ToBitmap(encodedImage.get(i));
                    PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(bitmap.getWidth(), bitmap.getHeight(), (i + 1)).create();
                    PdfDocument.Page page = pdfDocument.startPage(pageInfo);
                    Canvas canvas = page.getCanvas();
                    Paint paint = new Paint();
                    paint.setColor(Color.BLUE);
                    canvas.drawPaint(paint);
                    canvas.drawBitmap(bitmap, 0f, 0f, null);
                    pdfDocument.finishPage(page);
                    bitmap.recycle();
                }
                pdfDocument.writeTo(fileOutputStream);
                pdfDocument.close();
//                extension=pdfFileName.substring(pdfFileName.lastIndexOf(".")+1);
                @SuppressLint("InflateParams") TextView uploadedFileName = (TextView) LayoutInflater.from(context).inflate(R.layout.outbox_text_item, null);
                uploadedFileName.setText(MessageFormat.format("{0} ;  ", pdfFileName));
                images_linearLayout.setVisibility(View.GONE);
                pdfviewlinear.setVisibility(View.VISIBLE);
                openPdf.setVisibility(View.VISIBLE);
                pdfPath.addView(uploadedFileName);
                pdfConverter.setVisibility(View.GONE);
                takeimageTv.setVisibility(View.GONE);
                submit_pdf.setVisibility(View.VISIBLE);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    private File getOutputFile() {
        File root = new File(GPMSApplication.getAct().getExternalFilesDir(Environment.DIRECTORY_PICTURES), "docsign");
        boolean isFolderCreated = true;

        if (!root.exists()) {
            isFolderCreated = root.mkdir();
        }

        if (isFolderCreated) {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
            pdfFileName = "PDF_" + timeStamp;

            pdfFile = new File(root, pdfFileName + ".pdf");
            extension= MimeTypeMap.getFileExtensionFromUrl("."+pdfFile.toString());
            return pdfFile;
        } else {
            Toast.makeText(getActivity(), "Folder is not created", Toast.LENGTH_SHORT).show();
            return null;
        }
    }

    public void showFullImage(int position, List<String> encodedImage) {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("image_list", (ArrayList<String>) encodedImage);
        DialogFragment fragment = DialogFragmentImageFullView.newInstance();
        bundle.putInt("position", position);
        bundle.putBoolean("is_local_image", false);
        fragment.setArguments(bundle);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = manager.beginTransaction();
        fragment.show(fragmentTransaction, "Dialog");
    }
    @Override
    public void openCamera(String name) {
        CameraFrament cameraFrament = new CameraFrament(Utils.MODULES.DOC.name());
        cameraFrament.setCurrentFragment(this);
        FragmentManager manager = requireActivity().getSupportFragmentManager();
        FragmentTransaction transaction = manager.beginTransaction();
        transaction.add(R.id.container, cameraFrament);
        String backStackName = cameraFrament.getClass().getName();
        transaction.addToBackStack(backStackName);
        transaction.commit();
    }
//    private void dispatchTakePicture(String imageName) {
//        upload_doc_tv.setVisibility(View.GONE);
//        PackageManager packageManager = context.getPackageManager();
//        if (!packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
//            Toast.makeText(context, getString(R.string.no_camera),
//                    Toast.LENGTH_SHORT).show();
//            return;
//        }
//        if (Build.VERSION.SDK_INT >= 24) {
//            try {
//                Method method = StrictMode.class.getMethod("disableDeathOnFileUriExposure");
//                method.invoke(null);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//        CameraActivity activity = (CameraActivity) getActivity();
//        if (takePictureIntent.resolveActivity(Objects.requireNonNull(activity).getPackageManager()) != null) {
//            long dateTime = new Date().getTime();
//            Uri photoFile = OutPutMediaFilesUtils.getOutputMediaFile(imageName, dateTime, Utils.FILE_TYPE_IMAGE);
//            if (photoFile != null) {
//                activity.setCapturedImageURI(photoFile);
//                activity.setDateTime(dateTime);
//                activity.setLocation(((MainActivity) getActivity()).getLastLocation());
//                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT,
//                        activity.getCapturedImageURI());
//                takePictureIntent.putExtra("return-data", true);
//                startActivityForResult(takePictureIntent,
//                        Utils.CAPTURE_IMAGE);
//            }
//
//        }
//    }

    private void showPictureAlert() {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(getActivity());
        alertDialog.setMessage(getString(R.string.picture_alert));
        alertDialog.setPositiveButton(getString(android.R.string.yes), (dialog, which) -> {
            if (Build.VERSION.SDK_INT <= 30) {
                openCamera(UUID.randomUUID().toString());
            } else {
                openCamera("Document_IMAGE");

            }
            dialog.dismiss();
        });
        alertDialog.setNegativeButton(getString(android.R.string.no), (dialog, which) -> dialog.dismiss());
        alertDialog.show();

    }
    @Override
    public void cameraActivity() {
        if(getBitmap()!=null && getGetUri()!=null) {
            ImageUtil.compressImage(context, getGetUri());
            pictureCount++;
            ImageEntity imageEntity = new ImageEntity();
            imageEntity.setImage(getImagePath());
            imageEntity.setCreatedAt(getTime());
            images.add(getBitmap());
            String imageEncoded = Utils.convertToBase64(getBitmap());
            encodedImage.add(imageEncoded);
            showCount();
            if (encodedImage.size() < MAX_PHOTOS) {
                showPictureAlert();
            } else {
                Toast.makeText(context, getString(R.string.max_photo_limit), Toast.LENGTH_SHORT).show();
            }
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            @SuppressLint("InflateParams") final View rowView = inflater.inflate(R.layout.image_thumbnail, null);
            ImageView img_thumb = rowView.findViewById(R.id.img_thumb);
            TextView remove = rowView.findViewById(R.id.remove);
            remove.setVisibility(View.VISIBLE);

            if (getBitmap() != null) {
                img_thumb.setImageBitmap(getBitmap());
                images_linearLayout.setVisibility(View.VISIBLE);
                images_linearLayout.addView(rowView);
            }
            try {
                img_thumb.setTag(encodedImage.size() - 1);
                remove.setTag(encodedImage.size() - 1);
                img_thumb.setOnClickListener(v -> {
                    String[] tags = v.getTag().toString().split(",");

                    int position1 = Integer.parseInt(tags[0]);
                    showFullImage(position1, encodedImage);
                });
                remove.setOnClickListener(v -> {
                            String[] tags = v.getTag().toString().split(",");
                            try {
                                try {
                                    int position = Integer.parseInt(tags[0]);
                                    encodedImage.remove(position);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                images_linearLayout.removeView((View) v.getParent());
                                images_linearLayout.requestFocus();
                                pictureCount--;
                                showCount();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        }
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else
        {
            Toast.makeText(context,getString(R.string.cancel_Image),Toast.LENGTH_SHORT).show();
        }
    }

    @SuppressLint("InflateParams")
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
         if (requestCode == Utils.UPLOAD_FILE) {
            Uri uri = data.getData();
            try {
                path = PathUtil.getPath(context, uri);
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
            if (path != null) {
                String fileName = path.substring(path.lastIndexOf("/") + 1);
                extension=fileName.substring(fileName.lastIndexOf(".")+1);
                Log.w("DCFrag", "File Path: " + path);
                Log.w("DCFrag", "File Name: " + fileName);
                Log.w("DCFrag", "File Extension: " + extension);
                TextView uploadedFileName = (TextView) LayoutInflater.from(context).inflate(R.layout.outbox_text_item, null);
                uploadedFileName.setText(MessageFormat.format("{0} ;  ", fileName));
                documentlinear.setVisibility(View.VISIBLE);
                uploadedFiles_fl.addView(uploadedFileName);
                submit_btn.setVisibility(View.VISIBLE);
            } else {
                Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
            }
        }else
        {
            Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
        }

    }

    public void showCount() {
        if (pictureCount > 0) {
            picture_count_tv.setText(MessageFormat.format("{0}", pictureCount));
            picture_count_tv.setVisibility(View.VISIBLE);
            images_linearLayout.setVisibility(View.VISIBLE);
            pdfConverter.setVisibility(View.VISIBLE);
        } else {
            images_linearLayout.setVisibility(View.GONE);
            picture_count_tv.setVisibility(View.GONE);
            pdfConverter.setVisibility(View.GONE);
        }
    }

    private void showFileChooser() {
        takeimageTv.setVisibility(View.GONE);
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        try {
            startActivityForResult(intent, Utils.UPLOAD_FILE);
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(context, "Please install a File Manager.",
                    Toast.LENGTH_SHORT).show();
        }


    }

    @Override
    public void onCreateFolder(boolean status) {

    }
    @SuppressLint("StaticFieldLeak")
    private class DownloadDWGFile extends AsyncTask<Void, Void, Void> {
        String url = "";
        Uri uri;
        public DownloadDWGFile(String url, Uri uri) {
            this.url = url;
            this.uri = uri;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                File root = android.os.Environment.getExternalStorageDirectory();

                File dir = new File(root.getAbsolutePath() + "/GPMS_Docs");
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                String fileExtension = ".dwg";
                URL url1 = new URL(url);

                String fileName = new File(String.valueOf(uri)).getName();
                int dotIndex = fileName.lastIndexOf('.');
                fileExtension = (dotIndex == -1) ? "" : fileName.substring(dotIndex + 1);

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
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
//			progressDialog.dismiss();
            Intent LaunchIntent = new Intent(Intent.ACTION_VIEW);
            //context.getPackageManager().getLaunchIntentForPackage("com.gstarmc.android");
            LaunchIntent.setDataAndType(uri, "application/dwg");
            // LaunchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            LaunchIntent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
            //   LaunchIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            //context.startActivity(LaunchIntent);
            Intent intent = Intent.createChooser(LaunchIntent, "Open File");
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                // Instruct the user to install a PDF reader here, or something
            }
        }
    }

    private class DownloadLocalFiles extends AsyncTask<Void, Void, Void> {
        String url = "";
        Uri uri;

        public DownloadLocalFiles(String url, Uri uri) {
            this.url = url;
            this.uri = uri;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                File root = android.os.Environment.getExternalStorageDirectory();

                File dir = new File(root.getAbsolutePath() + "/GPMS_Docs");
                if (!dir.exists()) {
                    dir.mkdirs();
                }
                String fileExtension = ".doc";
                URL url1 = new URL(url);

                String fileName = new File(String.valueOf(uri)).getName();
                int dotIndex = fileName.lastIndexOf('.');
                fileExtension = (dotIndex == -1) ? "" : fileName.substring(dotIndex + 1);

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
                FileOutputStream fos = new FileOutputStream(file);
                fos.write(baf.toByteArray());
                fos.flush();
                fos.close();
                uri = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider.GenericFileProvider", file);
            } catch (IOException e) {
                e.printStackTrace();
            }
            return null;

        }

        @Override
        protected void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
//			progressDialog.dismiss();
            Intent intent = new Intent(Intent.ACTION_VIEW);
            // Check what kind of file you are trying to open, by comparing the url with extensions.
            // When the if condition is matched, plugin sets the correct intent (mime) type,
            // so Android knew what application to use to open the file
            if (url.contains(".doc") || url.contains(".docx")) {
                // Word document
//                intent.setType("*/*");
                intent.setDataAndType(uri, "*/*");
            } else if (url.contains(".pdf")) {
                // PDF file
                intent.setDataAndType(uri, "application/pdf");
            } else if (url.contains(".ppt") || url.contains(".pptx")) {
                // Powerpoint file
                intent.setDataAndType(uri, "application/vnd.ms-powerpoint");
            } else if (url.contains(".xls") || url.contains(".xlsx")) {
                // Excel file
                intent.setDataAndType(uri, "*/*");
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
            startActivity(intent);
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
