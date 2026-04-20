package com.leadwinner.gpms_upsida.fragments;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityDetailsEntity;
import com.leadwinner.gpms_upsida.dao.entity.AuthorityDetailsViewEntity;
import com.leadwinner.gpms_upsida.models.DateAndTimeUtils;
import com.leadwinner.gpms_upsida.network.HttpHelper;
import com.leadwinner.gpms_upsida.utils.Utils;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.net.URLEncoder;
import java.util.Calendar;
import java.util.Date;

/**
 * Created by Administrator on 9/21/2017.
 */

public class MinutesOfMeetingFragment extends Fragment implements View.OnClickListener, FragmentAlertDialog.ConfirmSubmissionListener, DatePickerDialog.OnDateSetListener {
    private Button submit_btn;
    private Context context;
    private TextView filename_tv;
    private TextView meeting_date_tv;
    private EditText meeting_type_et, meeting_number_et, meeting_place_et;
    private ViewPager pager;
    private AuthorityDetailsEntity authorityDetailsEntity;
    private String detailedEstimateId,winCode;
    private AuthorityDetailsViewEntity adminSanctionListEntities;
    private Date date;
    private ImageView image_iv;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.minutes_of_meeting_fragment, container, false);
        pager = (ViewPager) getActivity().findViewById(R.id.viewpager);
        submit_btn = (Button) rootView.findViewById(R.id.submit_btn);
        filename_tv = (TextView) rootView.findViewById(R.id.filename_tv);
        TextView upload_tv = (TextView) rootView.findViewById(R.id.upload_tv);
        TextView workName_tv = (TextView) rootView.findViewById(R.id.work_name_tv);
        image_iv = (ImageView) rootView.findViewById(R.id.image_iv);

        meeting_type_et = (EditText) rootView.findViewById(R.id.meeting_type_et);
        meeting_date_tv = (TextView) rootView.findViewById(R.id.meeting_date_tv);
        meeting_number_et = (EditText) rootView.findViewById(R.id.meeting_number_et);
        meeting_place_et = (EditText) rootView.findViewById(R.id.meeting_place_et);
        authorityDetailsEntity = new AuthorityDetailsEntity();
       // detailedEstimateId = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getDetailedEstimateId();
        winCode = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getWinCode();
        String work_name = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getWork_name();
        workName_tv.setText(work_name);
      //  Log.w("detailedEstimateId", detailedEstimateId);
        context = getContext();
        date = new Date();
        upload_tv.setOnClickListener(this);
        submit_btn.setOnClickListener(this);
        filename_tv.setOnClickListener(this);
        meeting_date_tv.setOnClickListener(this);
        image_iv.setOnClickListener(this);
        adminSanctionListEntities = ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).getAuthorityDetailsEntity();
        if (adminSanctionListEntities != null && adminSanctionListEntities.getResponse().getMeetingNumber() != null) {
            populateData();
            //  pager.setCurrentItem(1);
            // meeting_date_et.setText(Utils.getStatusHistoryFormattedDate(date));
        } else {
            //meeting_date_et.setText(Utils.getStatusHistoryFormattedDate(date));
        }
        return rootView;
    }

    private void populateData() {
        meeting_type_et.setText(adminSanctionListEntities.getResponse().getMeetingType());
        meeting_date_tv.setText(DateAndTimeUtils.getTotalDateFormatted(adminSanctionListEntities.getResponse().getMeetingDate()));
        meeting_number_et.setText(adminSanctionListEntities.getResponse().getMeetingNumber());
        meeting_place_et.setText(adminSanctionListEntities.getResponse().getMeetingPlace());
        if (adminSanctionListEntities.getResponse().getMeetingMinutesDocument() != null) {
        String path = adminSanctionListEntities.getResponse().getMeetingMinutesDocument();
        if (path.contains(".pdf")) {
            image_iv.setImageResource(R.drawable.pdf);
        } else if (path.contains(".doc") || path.contains(".docx")) {
            image_iv.setImageResource(R.drawable.doc);
        } else if (path.contains(".xls") || path.contains(".xlsx")) {
            image_iv.setImageResource(R.drawable.xls);
        } else if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
            Picasso.get().load(HttpHelper.DOCUMENT_URL + adminSanctionListEntities.getResponse().getMeetingMinutesDocument())
                    .placeholder(R.drawable.ic_loading).into(image_iv);
        }
        filename_tv.setText(adminSanctionListEntities.getResponse().getMeetingMinutesDocument());
        //meeting_date_et.setText(Utils.getStatusHistoryFormattedDate(date));
        }else {
            image_iv.setVisibility(View.GONE);
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.meeting_date_tv:
                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                getDatePicker(date, transaction);
                break;
            case R.id.upload_tv:
                showFileChooser();
                break;
            case R.id.submit_btn:
                validateEntries();
                break;
            case R.id.image_iv:
                viewFile();
                break;
        }
    }


    private void viewFile() {
        try {
            String filename = adminSanctionListEntities.getResponse().getMeetingMinutesDocument();
            String encodedFilename = URLEncoder.encode(filename, "UTF-8").replace("+", "%20");
            openFile(HttpHelper.DOCUMENT_URL + encodedFilename);
        } catch (ActivityNotFoundException e) {
            Log.e(Utils.EXCEPTION,e.toString());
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
            Log.e(Utils.EXCEPTION,e.toString());
            Toast.makeText(context, getString(R.string.open_file_fail_toast), Toast.LENGTH_SHORT).show();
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

    private void openFile(String url) {
        // Create URI
        Uri uri = Uri.parse(url);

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
        } else if (url.contains(".xls") || url.contains(".xlsx")) {
            // Excel file
            intent.setDataAndType(uri, "application/vnd.ms-excel");
        } else if (url.contains(".rtf")) {
            // RTF file
            intent.setDataAndType(uri, "application/rtf");
        } else if (url.contains(".wav") || url.contains(".mp3")) {
            // WAV audio file
            intent.setDataAndType(uri, "audio/x-wav");
        } else if (url.contains(".gif")) {
            // GIF file
            intent.setDataAndType(uri, "image/gif");
        } else if (url.contains(".jpg") || url.contains(".jpeg") || url.contains(".png")) {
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
            Log.w("DocListFrag", "any type..");
            intent.setDataAndType(uri, "*/*");
        }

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


    private void getDatePicker(Date date, FragmentTransaction transaction) {
        DatePickerFragment picker;
        if (date != null) {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            int day = c.get(Calendar.DATE);
            int month = c.get(Calendar.MONTH);
            int year = c.get(Calendar.YEAR);
            picker = new DatePickerFragment();
            picker.setCallBack(this);
            Bundle bundle = new Bundle();
            bundle.putInt("year", year);
            bundle.putInt("monthOfYear", month);
            bundle.putInt("dayOfMonth", day);
            picker.setArguments(bundle);
        } else {
            picker = new DatePickerFragment();
            picker.setCallBack(this);
        }
        picker.show(transaction, "dialog");
    }

    private void validateEntries() {
        // Location location = ((MainActivity) getActivity()).getLastLocation();
//        Log.w("location", location.toString());
        String meeting_type = meeting_type_et.getText().toString();
        String meeting_date = meeting_date_tv.getText().toString();
        String meeting_number = meeting_number_et.getText().toString();
        String meeting_place = meeting_place_et.getText().toString();


        if (meeting_type.isEmpty()) {
            Toast.makeText(context, "please Enter Meeting Type", Toast.LENGTH_SHORT).show();
        } else if (meeting_date.isEmpty()) {
            Toast.makeText(context, "please Enter Meeting Date", Toast.LENGTH_SHORT).show();
        } else if (meeting_number.isEmpty()) {
            Toast.makeText(context, "please Enter Meeting Number", Toast.LENGTH_SHORT).show();
        } else if (meeting_place.isEmpty()) {
            Toast.makeText(context, "please Enter Meeting Place", Toast.LENGTH_SHORT).show();
        } else {
            authorityDetailsEntity.setMeetingType(meeting_type);
            authorityDetailsEntity.setMeetingDate(date.getTime());
            authorityDetailsEntity.setMeetingNumber(meeting_number);
            authorityDetailsEntity.setMeetingPlace(meeting_place);

            authorityDetailsEntity.setDetailedEstimateId(winCode);
            authorityDetailsEntity.setAuthorityStatus(2);
            Log.w("FragMBookFinal", authorityDetailsEntity.toString());

            showConfirmationDialog();
        }
    }

    private void showConfirmationDialog() {
        submit_btn.setEnabled(false);
        Log.w("FragMBookFinal", authorityDetailsEntity.toString());
       /* FragmentTransaction transaction = getActivity()
                .getSupportFragmentManager().beginTransaction();*/
        FragmentAlertDialog dialog = FragmentAlertDialog.newInstance(
                getString(R.string.confirmation_message),
                MinutesOfMeetingFragment.this);
        dialog.show(getFragmentManager(), "dialog");
    }

    private void showFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        //    intent.addCategory(Intent.CATEGORY_OPENABLE);

        try {
            startActivityForResult(intent, Utils.UPLOAD_FILE);
        } catch (ActivityNotFoundException ex) {
            // Potentially direct the user to the Market with a Dialog
            Toast.makeText(context, "Please install a File Manager.",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            switch (requestCode) {
                case Utils.UPLOAD_FILE:
                    Uri uri = data.getData();
                    Log.w("QCFrag", "File Uri: " + uri.getPath());
                    // Get the path
                    final String path = Utils.getPath(context, uri);
                    if (path != null) {
                        authorityDetailsEntity.setMeetingMinutesDocument(path);
                        String fileName = path.substring(path.lastIndexOf("/") + 1);
                        Log.w("QCFrag", "File Path: " + path);
                        Log.w("QCFrag", "File Name: " + fileName);
                        final int THUMBSIZE = 90;
                        Bitmap ThumbImage = ThumbnailUtils.extractThumbnail(BitmapFactory.decodeFile(path),
                                THUMBSIZE, THUMBSIZE);
                        if (path.contains(".pdf")){
                            image_iv.setImageResource(R.drawable.pdf);
                        }else if (path.contains(".doc") || path.contains(".docx")) {
                            image_iv.setImageResource(R.drawable.doc);
                        }else if (path.contains(".xls") || path.contains(".xlsx")) {
                            image_iv.setImageResource(R.drawable.xls);
                        }else if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
                            image_iv.setImageBitmap(ThumbImage);
                        }
                        image_iv.setVisibility(View.VISIBLE);
                        // filename_tv.setText(fileName + " ;  ");
                        image_iv.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                // Toast.makeText(context,"No_preview availabale",Toast.LENGTH_LONG).show();
                                File targetFile = new File(path);
                                Uri targetUri = Uri.fromFile(targetFile);

                                Intent intent;
                                intent = new Intent(Intent.ACTION_VIEW);
                                if (path.contains(".doc") || path.contains(".docx")) {
                                    // Word document
                                    intent.setDataAndType(targetUri, "application/msword");
                                } else if (path.contains(".pdf")) {
                                    // PDF file
                                    intent.setDataAndType(targetUri, "application/pdf");
                                } else if (path.contains(".jpg") || path.contains(".jpeg") || path.contains(".png")) {
                                    // JPG file
                                    intent.setDataAndType(targetUri, "image/jpeg");
                                } else if (path.contains(".xls") || path.contains(".xlsx")) {
                                    // Excel file
                                    intent.setDataAndType(targetUri, "application/vnd.ms-excel");
                                } else {
                                    //if you want you can also define the intent type for any other file
                                    //additionally use else clause below, to manage other unknown extensions
                                    //in this case, Android will show all applications installed on the device
                                    //so you can choose which application to usez
                                    Log.w("DocListFrag", "any type..");
                                    intent.setDataAndType(targetUri, "*/*");
                                }

                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                                startActivity(intent);

                            }
                        });
                    } else {
                        Toast.makeText(context, getString(R.string.toast_upload_failure), Toast.LENGTH_SHORT).show();
                    }
                    break;
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    public void onConfirmation(boolean status) {
        if (status) {
            new SubmitMinutesOfMeetingDetails().execute();
            submit_btn.setEnabled(true);
        } else {
            submit_btn.setEnabled(true);
        }
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month,
                          int dayOfMonth) {
        Calendar c = Calendar.getInstance();
        c.set(year, month, dayOfMonth);
        date = c.getTime();
        Date date2 = Calendar.getInstance().getTime();
        if(date.after(date2)) {
            Toast.makeText(context, R.string.select_proper_date, Toast.LENGTH_SHORT).show();
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            getDatePicker(date, transaction);
        }else{
            String date_str = DateAndTimeUtils.getStatusHistoryFormattedDate(date);
            meeting_date_tv.setText(date_str);
        }
    }

    private class SubmitMinutesOfMeetingDetails extends AsyncTask<Void, Void, Void> {
        ProgressDialog progressDialog;
        HttpHelper netHelper;
        boolean response;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            netHelper = new HttpHelper(context);
            progressDialog = ProgressDialog.show(context, "", getString(R.string.please_wait_dialog));
        }

        @Override
        protected Void doInBackground(Void... params) {
            try {
                response = netHelper.saveAuthoritesDeatails(authorityDetailsEntity);
            } catch (Exception e) {
                Log.e(Utils.EXCEPTION,e.toString());
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressDialog.dismiss();
            if (response) {
                Toast.makeText(context, getString(R.string.minutes_of_mettings_saved_successfully), Toast.LENGTH_SHORT).show();
                //getActivity().getSupportFragmentManager().popBackStackImmediate();
                pager.setCurrentItem(2);
                ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).enableTab(1);
                ((AdminSanctionAuthoritiesListViewFragment) getParentFragment()).enableTab(2);

            } else {
                Toast.makeText(context, getString(R.string.toast_minutes_of_mettings_failure), Toast.LENGTH_SHORT).show();
                submit_btn.setEnabled(true);
            }
        }
    }
}