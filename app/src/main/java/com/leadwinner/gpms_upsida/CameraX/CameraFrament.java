package com.leadwinner.gpms_upsida.CameraX;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.AspectRatio;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.MeteringPoint;
import androidx.camera.core.MeteringPointFactory;
import androidx.camera.core.Preview;
import androidx.camera.core.SurfaceOrientedMeteringPointFactory;
import androidx.camera.core.ZoomState;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.BitmapImageViewTarget;
import com.google.common.util.concurrent.ListenableFuture;
import com.leadwinner.gpms_upsida.MainActivity;
import com.leadwinner.gpms_upsida.R;
import com.leadwinner.gpms_upsida.fragments.DPRFormFragment;
import com.leadwinner.gpms_upsida.fragments.DocumentsViewFragments;
import com.leadwinner.gpms_upsida.fragments.EOATFragment;
import com.leadwinner.gpms_upsida.fragments.HindranceCreateFragment;
import com.leadwinner.gpms_upsida.fragments.InceptionViewFragment;
import com.leadwinner.gpms_upsida.fragments.InitiationMilestoneInspectionFragment;
import com.leadwinner.gpms_upsida.fragments.MBookApprovalFragmentLastPage;
import com.leadwinner.gpms_upsida.fragments.MBookFormFragmentLastPageNew;
import com.leadwinner.gpms_upsida.fragments.MBookTestCheckViewFragmentNew;
import com.leadwinner.gpms_upsida.fragments.QCInspectionFragment;
import com.leadwinner.gpms_upsida.fragments.SocialAuditFragment;
import com.leadwinner.gpms_upsida.fragments.WorkInceptionDraftFragment;
import com.leadwinner.gpms_upsida.fragments.WorkInceptionFragment;
import com.leadwinner.gpms_upsida.utils.Utils;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/*
    Created by AnjiKumar 28-12-2021
 */
public class CameraFrament extends Fragment implements View.OnClickListener {
    private static final String imageFormat = ".jpg";
    private final Handler handler = new Handler();
    public Fragment currentFragment;
    public ScaleGestureDetector scaleGestureDetector;
    public CameraInfo cInfo;
    public CameraControl cControl;
    Context context;
    Activity activity;
    ExecutorService cameraExecutor;
    ImageCapture imageCapture;
    ProcessCameraProvider cameraProvider;
    ListenableFuture<ProcessCameraProvider> cameraProviderFuture;
    int lensfacing;
    Camera camera;
    String imagePath = "";
    RelativeLayout cameraLayout;
    RelativeLayout previewLayout;
    PreviewView viewFinder;
    ImageView close;
    View changeCamera;
    ImageView previewImage;
    CardView deleteImage;
    Button camera_capture;
    CardView submitImg;
    Bitmap bitmap;
    Bitmap bitmap2;
    String moduleName;
    String imageFileName;
    long dateTime = new Date().getTime();
    private int flashMode = ImageCapture.FLASH_MODE_OFF;
    private View cameraFlash;
    private Uri uri;
    private View focusView;
    private final Runnable focusingTOInvisible = new Runnable() {
        @Override
        public void run() {
            focusView.setVisibility(View.INVISIBLE);
        }
    };
    private ImageProxy imageProxysave;
    private SeekBar zoomBar;

    public CameraFrament(String moduleName) {
        this.moduleName = moduleName;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (currentFragment != null) {
            requireActivity().getFragmentManager().popBackStack();
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        context = getActivity();
        activity = getActivity();
        View view = inflater.inflate(R.layout.camera_fragment, container, false);
        cameraLayout = view.findViewById(R.id.cameraLayout);
        viewFinder = view.findViewById(R.id.viewFinder);
        focusView = view.findViewById(R.id.focus);
        close = view.findViewById(R.id.close);
        changeCamera = view.findViewById(R.id.changeCamera);
        cameraFlash = view.findViewById(R.id.camera_flash);
        zoomBar = view.findViewById(R.id.zoomBar);
        zoomBar.setMax(100);
        zoomBar.setProgress(0);
        camera_capture = view.findViewById(R.id.camera_capture);
        previewLayout = view.findViewById(R.id.previewLayout);
        previewImage = view.findViewById(R.id.previewImage);
        deleteImage = view.findViewById(R.id.deleteImage);
        submitImg = view.findViewById(R.id.submitImg);
        ((MainActivity) context).toolbar.setVisibility(View.GONE);
        cameraExecutor = Executors.newSingleThreadExecutor();
        cameraProviderFuture = ProcessCameraProvider.getInstance(context);
        startCamera();
        changeCamera.setOnClickListener(v -> {
            cameraProvider.unbindAll();
            cameraProvider.unbindAll();
            if (lensfacing == CameraSelector.LENS_FACING_BACK) {
                initPreview(cameraProvider, CameraSelector.LENS_FACING_FRONT);
                lensfacing = CameraSelector.LENS_FACING_FRONT;
            } else {
                initPreview(cameraProvider, CameraSelector.LENS_FACING_BACK);
                lensfacing = CameraSelector.LENS_FACING_BACK;
            }
        });
        cameraFlash.setOnClickListener(v -> {
            switch (flashMode) {
                case ImageCapture.FLASH_MODE_OFF:
                    flashMode = ImageCapture.FLASH_MODE_ON;
                    cameraFlash.setBackground(ContextCompat.getDrawable(requireActivity(), R.drawable.flash_on));
                    break;
                case ImageCapture.FLASH_MODE_ON:
                    flashMode = ImageCapture.FLASH_MODE_AUTO;
                    cameraFlash.setBackground(ContextCompat.getDrawable(requireActivity(), R.drawable.flash_auto));
                    break;
                default:
                    flashMode = ImageCapture.FLASH_MODE_OFF;
                    cameraFlash.setBackground(ContextCompat.getDrawable(requireActivity(), R.drawable.flash_off));
                    break;
            }
            try {
                imageCapture.setFlashMode(flashMode);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        close.setOnClickListener(this);
        camera_capture.setOnClickListener(this);
        deleteImage.setOnClickListener(this);
        submitImg.setOnClickListener(this);
        return view;
    }

    private void pinchToZoom() {
        //Pinch Zoom Camera
        ScaleGestureDetector.SimpleOnScaleGestureListener listener = new ScaleGestureDetector.SimpleOnScaleGestureListener() {
            @Override
            public boolean onScale(ScaleGestureDetector detector) {
                LiveData<ZoomState> ZoomRatio = cInfo.getZoomState();
                float currentZoomRatio = 0;
                try {
                    currentZoomRatio = Objects.requireNonNull(ZoomRatio.getValue()).getZoomRatio();
                } catch (NullPointerException e) {
                    e.printStackTrace();
                }
                float linearValue = Objects.requireNonNull(ZoomRatio.getValue()).getLinearZoom();
                float delta = detector.getScaleFactor();
                cControl.setZoomRatio(currentZoomRatio * delta);
                float mat = (linearValue) * (100);
                zoomBar.setProgress((int) mat);
                return true;
            }
        };
        scaleGestureDetector = new ScaleGestureDetector(context, listener);
    }

    private void setUpZoomSlider() {
        zoomBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float mat = (float) (progress) / (100);
                cControl.setLinearZoom(mat);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    //StartCamera Using Thread
    @SuppressLint("ClickableViewAccessibility")
    private void startCamera() {
        cameraProviderFuture.addListener(() -> {
            try {
                cameraProvider = cameraProviderFuture.get();
                lensfacing = CameraSelector.LENS_FACING_BACK;
                initPreview(cameraProvider, lensfacing);
                viewFinder.setOnTouchListener((view, motionEvent) -> {
                    if (motionEvent.getAction() == MotionEvent.ACTION_DOWN) {
                        handler.removeCallbacks(focusingTOInvisible);
                        focusView.setBackground(ContextCompat.getDrawable(context, R.drawable.ic_focus));
                        focusView.setVisibility(View.VISIBLE);
                        return true;
                    } else if (motionEvent.getAction() == MotionEvent.ACTION_UP) {
                        MeteringPointFactory factory = new SurfaceOrientedMeteringPointFactory((float) viewFinder.getWidth(), (float) viewFinder.getHeight());
                        MeteringPoint autoFocusPoint = factory.createPoint(motionEvent.getX(), motionEvent.getY());
                        FocusMeteringAction action = new FocusMeteringAction.Builder(autoFocusPoint, FocusMeteringAction.FLAG_AF).setAutoCancelDuration(2, TimeUnit.SECONDS).build();
                        ListenableFuture future = cControl.startFocusAndMetering(action);
                        future.addListener(() -> {
                            handler.postDelayed(focusingTOInvisible, 1000);
                            try {
                                FocusMeteringResult result = (FocusMeteringResult) future.get();
                                if (result.isFocusSuccessful()) {
                                    focusView.setBackground(ContextCompat.getDrawable(context, R.drawable.ic_focus_green));
                                }

                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }, cameraExecutor);
                        return true;
                    } else {
                        return false;
                    }
                });
                CameraFrament.this.pinchToZoom();
                CameraFrament.this.setUpZoomSlider();
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }, ContextCompat.getMainExecutor(activity));
    }

    @SuppressLint("RestrictedApi")
    private void initPreview(ProcessCameraProvider processCameraProvider, int lensFacing) {
        processCameraProvider.unbindAll();
        try {
            Preview preview = new Preview.Builder().build();
            preview.setSurfaceProvider(viewFinder.getSurfaceProvider());
            CameraSelector cameraSelector = new CameraSelector.Builder()
                    .requireLensFacing(lensFacing)
                    .build();
            ImageCapture.Builder builder = new ImageCapture.Builder();
            imageCapture = builder.setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                    .setTargetRotation(activity.getWindowManager().getDefaultDisplay().getRotation())
                    .setTargetAspectRatio(AspectRatio.RATIO_4_3)
                    .build();
            Preview.SurfaceProvider surfaceProvider = viewFinder.getSurfaceProvider();
            preview.setSurfaceProvider(surfaceProvider);
            camera = processCameraProvider.bindToLifecycle(this, cameraSelector, preview, imageCapture);
            cInfo = camera.getCameraInfo();
            cControl = camera.getCameraControl();
            camera_capture.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    imagePath = "";
                    try {
                        imageCapture.setTargetRotation(Surface.ROTATION_90);
                        imageCapture.takePicture(cameraExecutor, new ImageCapture.OnImageCapturedCallback() {
                            @Override
                            public void onCaptureSuccess(@NonNull ImageProxy image) {
                                imageProxysave = image;
                                showImage(activity, imageProxyToBitmap(image), previewImage);
                                activity.runOnUiThread(() -> {
                                    cameraLayout.setVisibility(View.GONE);
                                    previewLayout.setVisibility(View.VISIBLE);
                                    previewImage.setVisibility(View.VISIBLE);
                                });
//                                image.close();
                            }

                            @Override
                            public void onError(@NonNull ImageCaptureException exception) {
                                super.onError(exception);
                                ((FragmentActivity) context).getSupportFragmentManager().popBackStackImmediate();

                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showImage(Activity activity, Bitmap bitmap, ImageView previewImage) {
        focusView.setVisibility(View.INVISIBLE);
        activity.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Glide.with(activity)
                        .asBitmap()
                        .load(bitmap)
                        .into(new BitmapImageViewTarget(previewImage) {
                            @Override
                            protected void setResource(Bitmap resource) {
                                super.setResource(resource);
                            }
                        });
            }
        });
    }

//    @Override
//    public void onAttach(@NonNull Context context) {
//        super.onAttach(context);
//        cameraFragmentToActivity = (CameraFragmentToActivity) context;

//    }

    public Bitmap imageProxyToBitmap(ImageProxy imageProxy) {
        ByteBuffer byteBuffer = imageProxy.getPlanes()[0].getBuffer();
        byteBuffer.rewind();
        byte[] bytes = new byte[byteBuffer.capacity()];
        byteBuffer.get(bytes);
        byte[] clonedBytes = bytes.clone();
        bitmap = BitmapFactory.decodeByteArray(clonedBytes, 0, clonedBytes.length);
        Matrix matrix = new Matrix();
        matrix.postScale((float) 1, (float) 1);
        matrix.postRotate(90);
        bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        return bitmap2;
    }

    public String saveToInternalMemory(Bitmap bitmap) {
        File mypath = getInternalStorage(imageFormat);
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream(mypath);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, fos);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                Objects.requireNonNull(fos).close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return mypath.getAbsolutePath();
    }

    public File getInternalStorage(String type) {
        Date date = new Date();
        String milisec = String.valueOf(date.getTime());
        File photoDire = new File(Environment.getExternalStorageDirectory()
                + "/Android/data/"
                + context.getApplicationContext().getPackageName()
                + "/files");
        if (!photoDire.exists()) {
            photoDire.mkdir();
        }
        imageFileName=milisec+type;
        return new File(photoDire, milisec + type);
    }

    public void submitClick() {
//        if (TextUtils.isEmpty(imagePath)) {
//            cameraFragmentToActivity.sendUrl(imagePath);
//        }else {
        imagePath = saveToInternalMemory(imageProxyToBitmap(imageProxysave));
        uri = Uri.fromFile(new File(imagePath));
        activity.runOnUiThread(() -> submitImg.setVisibility(View.VISIBLE));
        ((MainActivity) context).toolbar.setVisibility(View.VISIBLE);
        setUri();
//        }
        ((FragmentActivity) context).getSupportFragmentManager().popBackStackImmediate();
    }

    public void setUri() {
        if (Utils.MODULES.INCP.name().equals(moduleName)) {
            if (Utils.MODULES.INCP.name().equals(moduleName)) {
                ((WorkInceptionFragment) currentFragment).setGetUri(uri);
                ((WorkInceptionFragment) currentFragment).setImagePath(imagePath);
                ((WorkInceptionFragment) currentFragment).setBitmap(bitmap2);
                ((WorkInceptionFragment) currentFragment).setTime(dateTime);
                ((WorkInceptionFragment) currentFragment).setImageFileName(imageFileName);
                if (currentFragment instanceof WorkInceptionFragment) {
                    ((WorkInceptionFragment) currentFragment).cameraActivity();
                }
            } else if (Utils.MODULES.INCP_DRAFT.name().equals(moduleName)) {
                ((WorkInceptionDraftFragment) currentFragment).setGetUri(uri);
                ((WorkInceptionDraftFragment) currentFragment).setImagePath(imagePath);
                ((WorkInceptionDraftFragment) currentFragment).setBitmap(bitmap2);
                ((WorkInceptionDraftFragment) currentFragment).setTime(dateTime);
                ((WorkInceptionDraftFragment) currentFragment).setImageFileName(imageFileName);
                if (currentFragment instanceof WorkInceptionDraftFragment) {
                    ((WorkInceptionDraftFragment) currentFragment).cameraActivity();
                }
            }
        }else if (Utils.MODULES.INCP_DRAFT.name().equals(moduleName)) {
            ((WorkInceptionDraftFragment) currentFragment).setGetUri(uri);
            ((WorkInceptionDraftFragment) currentFragment).setImagePath(imagePath);
            ((WorkInceptionDraftFragment) currentFragment).setBitmap(bitmap2);
            ((WorkInceptionDraftFragment) currentFragment).setTime(dateTime);
            ((WorkInceptionDraftFragment) currentFragment).setImageFileName(imageFileName);
            if (currentFragment instanceof WorkInceptionDraftFragment) {
                ((WorkInceptionDraftFragment) currentFragment).cameraActivity();
            }
        }
        else if (Utils.MODULES.EOAT.name().equals(moduleName)) {
            ((EOATFragment) currentFragment).setGetUri(uri);
            ((EOATFragment) currentFragment).setImagePath(imagePath);
            ((EOATFragment) currentFragment).setBitmap(bitmap2);
            ((EOATFragment) currentFragment).setTime(dateTime);
            if (currentFragment instanceof EOATFragment) {
                ((EOATFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.HINDRANCE.name().equals(moduleName)) {
            ((HindranceCreateFragment) currentFragment).setGetUri(uri);
            ((HindranceCreateFragment) currentFragment).setImagePath(imagePath);
            ((HindranceCreateFragment) currentFragment).setBitmap(bitmap2);
            ((HindranceCreateFragment) currentFragment).setTime(dateTime);
            if (currentFragment instanceof HindranceCreateFragment) {
                ((HindranceCreateFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.INCP_DRAFT.name().equals(moduleName)) {
            ((WorkInceptionDraftFragment) currentFragment).setGetUri(uri);
            ((WorkInceptionDraftFragment) currentFragment).setImagePath(imagePath);
            ((WorkInceptionDraftFragment) currentFragment).setBitmap(bitmap2);
            ((WorkInceptionDraftFragment) currentFragment).setTime(dateTime);
            if (currentFragment instanceof WorkInceptionDraftFragment) {
                ((WorkInceptionDraftFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.DPR.name().equals(moduleName)) {
            ((DPRFormFragment) currentFragment).setGetUri(uri);
            ((DPRFormFragment) currentFragment).setImagePath(imagePath);
            ((DPRFormFragment) currentFragment).setBitmap(bitmap2);
            if (currentFragment instanceof DPRFormFragment) {
                ((DPRFormFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.QC_INSPECTION.name().equals(moduleName)) {
            ((QCInspectionFragment) currentFragment).setGetUri(uri);
            ((QCInspectionFragment) currentFragment).setImagePath(imagePath);
            ((QCInspectionFragment) currentFragment).setBitmap(bitmap2);
            ((QCInspectionFragment) currentFragment).setTime(dateTime);
            if (currentFragment instanceof QCInspectionFragment) {
                ((QCInspectionFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.DOC.name().equals(moduleName)) {
            ((DocumentsViewFragments) currentFragment).setGetUri(uri);
            ((DocumentsViewFragments) currentFragment).setImagePath(imagePath);
            ((DocumentsViewFragments) currentFragment).setBitmap(bitmap2);
            ((DocumentsViewFragments) currentFragment).setTime(dateTime);
            if (currentFragment instanceof DocumentsViewFragments) {
                ((DocumentsViewFragments) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.MBOOK.name().equals(moduleName)) {
            ((MBookFormFragmentLastPageNew) currentFragment).setGetUri(uri);
            ((MBookFormFragmentLastPageNew) currentFragment).setImagePath(imagePath);
            ((MBookFormFragmentLastPageNew) currentFragment).setBitmap(bitmap2);
            ((MBookFormFragmentLastPageNew) currentFragment).setTime(dateTime);
            if (currentFragment instanceof MBookFormFragmentLastPageNew) {
                ((MBookFormFragmentLastPageNew) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.CHECKMEASURE.name().equals(moduleName)) {
            ((MBookApprovalFragmentLastPage) currentFragment).setGetUri(uri);
            ((MBookApprovalFragmentLastPage) currentFragment).setImagePath(imagePath);
            ((MBookApprovalFragmentLastPage) currentFragment).setBitmap(bitmap2);
            ((MBookApprovalFragmentLastPage) currentFragment).setTime(dateTime);
            if (currentFragment instanceof MBookApprovalFragmentLastPage) {
                ((MBookApprovalFragmentLastPage) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.TESTCHECK.name().equals(moduleName)) {
            ((MBookTestCheckViewFragmentNew) currentFragment).setGetUri(uri);
            ((MBookTestCheckViewFragmentNew) currentFragment).setImagePath(imagePath);
            ((MBookTestCheckViewFragmentNew) currentFragment).setBitmap(bitmap2);
            ((MBookTestCheckViewFragmentNew) currentFragment).setTime(dateTime);
            if (currentFragment instanceof MBookTestCheckViewFragmentNew) {
                ((MBookTestCheckViewFragmentNew) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.MILESTONE.name().equals(moduleName)) {
            ((InitiationMilestoneInspectionFragment) currentFragment).setGetUri(uri);
            ((InitiationMilestoneInspectionFragment) currentFragment).setImagePath(imagePath);
            ((InitiationMilestoneInspectionFragment) currentFragment).setBitmap(bitmap2);
            ((InitiationMilestoneInspectionFragment) currentFragment).setTime(dateTime);
            if (currentFragment instanceof InitiationMilestoneInspectionFragment) {
                ((InitiationMilestoneInspectionFragment) currentFragment).cameraActivity();
            }
        }else if (Utils.MODULES.INCEPTIONVIEW.name().equals(moduleName)) {
            ((InceptionViewFragment) currentFragment).setGetUri(uri);
            ((InceptionViewFragment) currentFragment).setImagePath(imagePath);
            ((InceptionViewFragment) currentFragment).setBitmap(bitmap2);
            ((InceptionViewFragment) currentFragment).setTime(dateTime);
            if (currentFragment instanceof InceptionViewFragment) {
                ((InceptionViewFragment) currentFragment).cameraActivity();
            }

        }
        else if (Utils.MODULES.VISUALAUDIT.name().equals(moduleName)) {
            ((SocialAuditFragment) currentFragment).setGetUri(uri);
            ((SocialAuditFragment) currentFragment).setImagePath(imagePath);
            ((SocialAuditFragment) currentFragment).setBitmap(bitmap2);
            ((SocialAuditFragment) currentFragment).setTime(dateTime);
            if (currentFragment instanceof SocialAuditFragment) {
                ((SocialAuditFragment) currentFragment).cameraActivity();
            }
        }
    }

    public void setNull() {
        if (Utils.MODULES.INCP.name().equals(moduleName)) {
            if (Utils.MODULES.INCP.name().equals(moduleName)) {
                ((WorkInceptionFragment) currentFragment).setGetUri(null);
                ((WorkInceptionFragment) currentFragment).setImagePath(null);
                ((WorkInceptionFragment) currentFragment).setBitmap(null);
                ((WorkInceptionFragment) currentFragment).setTime(0);
                if (currentFragment instanceof WorkInceptionFragment) {
                    ((WorkInceptionFragment) currentFragment).cameraActivity();
                }
            } else if (Utils.MODULES.INCP_DRAFT.name().equals(moduleName)) {
                ((WorkInceptionDraftFragment) currentFragment).setGetUri(null);
                ((WorkInceptionDraftFragment) currentFragment).setImagePath(null);
                ((WorkInceptionDraftFragment) currentFragment).setBitmap(null);
                ((WorkInceptionDraftFragment) currentFragment).setTime(0);
                if (currentFragment instanceof WorkInceptionDraftFragment) {
                    ((WorkInceptionDraftFragment) currentFragment).cameraActivity();
//                requireActivity().getSupportFragmentManager().popBackStack();
                }
            }
        } else if (Utils.MODULES.EOAT.name().equals(moduleName)) {
            ((EOATFragment) currentFragment).setGetUri(null);
            ((EOATFragment) currentFragment).setImagePath(null);
            ((EOATFragment) currentFragment).setBitmap(null);
            ((EOATFragment) currentFragment).setTime(0);
            if (currentFragment instanceof EOATFragment) {
                ((EOATFragment) currentFragment).cameraActivity();
//                requireActivity().getSupportFragmentManager().popBackStack();
            }
        } else if (Utils.MODULES.HINDRANCE.name().equals(moduleName)) {
            ((HindranceCreateFragment) currentFragment).setGetUri(null);
            ((HindranceCreateFragment) currentFragment).setImagePath(null);
            ((HindranceCreateFragment) currentFragment).setBitmap(null);
            ((HindranceCreateFragment) currentFragment).setTime(0);
            if (currentFragment instanceof HindranceCreateFragment) {
                ((HindranceCreateFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.INCP_DRAFT.name().equals(moduleName)) {
            ((WorkInceptionDraftFragment) currentFragment).setGetUri(null);
            ((WorkInceptionDraftFragment) currentFragment).setImagePath(null);
            ((WorkInceptionDraftFragment) currentFragment).setBitmap(null);
            ((WorkInceptionDraftFragment) currentFragment).setTime(0);
            if (currentFragment instanceof WorkInceptionDraftFragment) {
                ((WorkInceptionDraftFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.DPR.name().equals(moduleName)) {
            ((DPRFormFragment) currentFragment).setGetUri(null);
            ((DPRFormFragment) currentFragment).setImagePath(null);
            ((DPRFormFragment) currentFragment).setBitmap(null);
            ((DPRFormFragment) currentFragment).setTime(0);
            if (currentFragment instanceof DPRFormFragment) {
                ((DPRFormFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.QC_INSPECTION.name().equals(moduleName)) {
            ((QCInspectionFragment) currentFragment).setGetUri(null);
            ((QCInspectionFragment) currentFragment).setImagePath(null);
            ((QCInspectionFragment) currentFragment).setBitmap(null);
            ((QCInspectionFragment) currentFragment).setTime(0);
            if (currentFragment instanceof QCInspectionFragment) {
                ((QCInspectionFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.MBOOK.name().equals(moduleName)) {
            ((MBookFormFragmentLastPageNew) currentFragment).setGetUri(null);
            ((MBookFormFragmentLastPageNew) currentFragment).setImagePath(null);
            ((MBookFormFragmentLastPageNew) currentFragment).setBitmap(null);
            ((MBookFormFragmentLastPageNew) currentFragment).setTime(0);
            if (currentFragment instanceof MBookFormFragmentLastPageNew) {
                ((MBookFormFragmentLastPageNew) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.CHECKMEASURE.name().equals(moduleName)) {
            ((MBookApprovalFragmentLastPage) currentFragment).setGetUri(null);
            ((MBookApprovalFragmentLastPage) currentFragment).setImagePath(null);
            ((MBookApprovalFragmentLastPage) currentFragment).setBitmap(null);
            ((MBookApprovalFragmentLastPage) currentFragment).setTime(0);
            if (currentFragment instanceof MBookApprovalFragmentLastPage) {
                ((MBookApprovalFragmentLastPage) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.TESTCHECK.name().equals(moduleName)) {
            ((MBookTestCheckViewFragmentNew) currentFragment).setGetUri(null);
            ((MBookTestCheckViewFragmentNew) currentFragment).setImagePath(null);
            ((MBookTestCheckViewFragmentNew) currentFragment).setBitmap(null);
            ((MBookTestCheckViewFragmentNew) currentFragment).setTime(0);
            if (currentFragment instanceof MBookTestCheckViewFragmentNew) {
                ((MBookTestCheckViewFragmentNew) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.MILESTONE.name().equals(moduleName)) {
            ((InitiationMilestoneInspectionFragment) currentFragment).setGetUri(null);
            ((InitiationMilestoneInspectionFragment) currentFragment).setImagePath(null);
            ((InitiationMilestoneInspectionFragment) currentFragment).setBitmap(null);
            ((InitiationMilestoneInspectionFragment) currentFragment).setTime(0);
            if (currentFragment instanceof InitiationMilestoneInspectionFragment) {
                ((InitiationMilestoneInspectionFragment) currentFragment).cameraActivity();
            }
        } else if (Utils.MODULES.VISUALAUDIT.name().equals(moduleName)) {
            ((SocialAuditFragment) currentFragment).setGetUri(null);
            ((SocialAuditFragment) currentFragment).setImagePath(null);
            ((SocialAuditFragment) currentFragment).setBitmap(null);
            ((SocialAuditFragment) currentFragment).setTime(0);
            if (currentFragment instanceof SocialAuditFragment) {
                ((SocialAuditFragment) currentFragment).cameraActivity();
            }
        }
    }

    public void closeBackTo() {
        activity.runOnUiThread(() -> {
            imagePath = "";
            ((FragmentActivity) context).getSupportFragmentManager().popBackStackImmediate();
//            cameraLayout.setVisibility(View.VISIBLE);
//            previewLayout.setVisibility(View.GONE);
        });
        startCamera();
        ((MainActivity) context).toolbar.setVisibility(View.VISIBLE);
        setNull();
        cameraProvider.unbindAll();
        initPreview(cameraProvider, CameraSelector.LENS_FACING_BACK);
        lensfacing = CameraSelector.LENS_FACING_BACK;
    }

    public void close() {
        close.setOnClickListener(v -> ((FragmentActivity) context).getSupportFragmentManager().popBackStackImmediate());
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.close:
                close();
                break;
            case R.id.deleteImage:
                closeBackTo();
                break;
            case R.id.submitImg:
                submitClick();
                break;
        }
    }

    public void setCurrentFragment(Fragment currentFragment) {
        this.currentFragment = currentFragment;
    }


    public void onBack() {
        ((MainActivity) requireActivity()).onBack();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ((MainActivity) context).toolbar.setVisibility(View.VISIBLE);

    }
}
