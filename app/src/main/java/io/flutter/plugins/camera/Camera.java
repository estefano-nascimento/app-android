package io.flutter.plugins.camera;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import br.com.xpinc.financecomponenents.success.model.ListViewHelper;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.camera.CameraCaptureCallback;
import io.flutter.plugins.camera.ImageSaver;
import io.flutter.plugins.camera.Messages;
import io.flutter.plugins.camera.features.CameraFeature;
import io.flutter.plugins.camera.features.CameraFeatureFactory;
import io.flutter.plugins.camera.features.CameraFeatures;
import io.flutter.plugins.camera.features.Point;
import io.flutter.plugins.camera.features.autofocus.AutoFocusFeature;
import io.flutter.plugins.camera.features.autofocus.FocusMode;
import io.flutter.plugins.camera.features.exposurelock.ExposureLockFeature;
import io.flutter.plugins.camera.features.exposurelock.ExposureMode;
import io.flutter.plugins.camera.features.exposureoffset.ExposureOffsetFeature;
import io.flutter.plugins.camera.features.exposurepoint.ExposurePointFeature;
import io.flutter.plugins.camera.features.flash.FlashFeature;
import io.flutter.plugins.camera.features.flash.FlashMode;
import io.flutter.plugins.camera.features.focuspoint.FocusPointFeature;
import io.flutter.plugins.camera.features.resolution.ResolutionFeature;
import io.flutter.plugins.camera.features.resolution.ResolutionPreset;
import io.flutter.plugins.camera.features.sensororientation.DeviceOrientationManager;
import io.flutter.plugins.camera.features.zoomlevel.ZoomLevelFeature;
import io.flutter.plugins.camera.media.ImageStreamReader;
import io.flutter.plugins.camera.media.MediaRecorderBuilder;
import io.flutter.plugins.camera.types.CameraCaptureProperties;
import io.flutter.plugins.camera.types.CaptureTimeoutsWrapper;
import io.flutter.view.TextureRegistry;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes10.dex */
class Camera implements CameraCaptureCallback.CameraCaptureStateListener, ImageReader.OnImageAvailableListener {
    private static final String TAG = "Camera";
    private final Activity activity;
    private final Context applicationContext;
    Handler backgroundHandler;
    private HandlerThread backgroundHandlerThread;
    private final CameraCaptureCallback cameraCaptureCallback;
    CameraDeviceWrapper cameraDevice;
    private final CameraFeatureFactory cameraFeatureFactory;
    CameraFeatures cameraFeatures;
    private CameraProperties cameraProperties;
    private File captureFile;
    private CameraCaptureProperties captureProps;
    CameraCaptureSession captureSession;
    private CaptureTimeoutsWrapper captureTimeouts;
    final DartMessenger dartMessenger;
    Messages.Result<String> flutterResult;
    final TextureRegistry.SurfaceTextureEntry flutterTexture;
    private int imageFormatGroup;
    ImageStreamReader imageStreamReader;
    int initialCameraFacing;
    MediaRecorder mediaRecorder;
    boolean pausedPreview;
    ImageReader pictureImageReader;
    CaptureRequest.Builder previewRequestBuilder;
    boolean recordingVideo;
    private final VideoCaptureSettings videoCaptureSettings;
    VideoRenderer videoRenderer;

    class DefaultCameraDeviceWrapper implements CameraDeviceWrapper {
        private final CameraDevice cameraDevice;

        DefaultCameraDeviceWrapper(CameraDevice cameraDevice) {
            this.cameraDevice = cameraDevice;
        }

        @Override // io.flutter.plugins.camera.CameraDeviceWrapper
        public CaptureRequest.Builder createCaptureRequest(int i) throws CameraAccessException {
            return this.cameraDevice.createCaptureRequest(i);
        }

        @Override // io.flutter.plugins.camera.CameraDeviceWrapper
        public void createCaptureSession(SessionConfiguration sessionConfiguration) throws CameraAccessException {
            this.cameraDevice.createCaptureSession(sessionConfiguration);
        }

        @Override // io.flutter.plugins.camera.CameraDeviceWrapper
        public void createCaptureSession(List<Surface> list, CameraCaptureSession.StateCallback stateCallback, Handler handler) throws CameraAccessException {
            this.cameraDevice.createCaptureSession(list, stateCallback, Camera.this.backgroundHandler);
        }

        @Override // io.flutter.plugins.camera.CameraDeviceWrapper
        public void close() {
            this.cameraDevice.close();
        }
    }

    public static class VideoCaptureSettings {
        public final Integer audioBitrate;
        public final boolean enableAudio;
        public final Integer fps;
        public final ResolutionPreset resolutionPreset;
        public final Integer videoBitrate;

        public VideoCaptureSettings(ResolutionPreset resolutionPreset, boolean z, Integer num, Integer num2, Integer num3) {
            this.resolutionPreset = resolutionPreset;
            this.enableAudio = z;
            this.fps = num;
            this.videoBitrate = num2;
            this.audioBitrate = num3;
        }

        public VideoCaptureSettings(ResolutionPreset resolutionPreset, boolean z) {
            this(resolutionPreset, z, null, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Camera(android.app.Activity r1, io.flutter.view.TextureRegistry.SurfaceTextureEntry r2, io.flutter.plugins.camera.features.CameraFeatureFactory r3, io.flutter.plugins.camera.DartMessenger r4, io.flutter.plugins.camera.CameraProperties r5, io.flutter.plugins.camera.Camera.VideoCaptureSettings r6) {
        /*
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L9e
            r0.activity = r1
            r0.flutterTexture = r2
            r0.dartMessenger = r4
            android.content.Context r2 = r1.getApplicationContext()
            r0.applicationContext = r2
            r0.cameraProperties = r5
            r0.cameraFeatureFactory = r3
            r0.videoCaptureSettings = r6
            io.flutter.plugins.camera.features.resolution.ResolutionPreset r2 = r6.resolutionPreset
            io.flutter.plugins.camera.features.CameraFeatures r1 = io.flutter.plugins.camera.features.CameraFeatures.init(r3, r5, r1, r4, r2)
            r0.cameraFeatures = r1
            java.lang.Integer r1 = r6.fps
            if (r1 == 0) goto L2e
            java.lang.Integer r1 = r6.fps
            int r1 = r1.intValue()
            if (r1 <= 0) goto L2e
            java.lang.Integer r1 = r6.fps
            goto L68
        L2e:
            boolean r1 = io.flutter.plugins.camera.SdkCapabilityChecker.supportsEncoderProfiles()
            if (r1 == 0) goto L5a
            android.media.EncoderProfiles r1 = r0.getRecordingProfile()
            if (r1 == 0) goto L67
            java.util.List r2 = com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0.m(r1)
            int r2 = r2.size()
            if (r2 <= 0) goto L67
            java.util.List r1 = com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0.m(r1)
            r2 = 0
            java.lang.Object r1 = r1.get(r2)
            android.media.EncoderProfiles$VideoProfile r1 = com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0.m1307m(r1)
            int r1 = com.tencent.turingcam.YmjBd$$ExternalSyntheticApiModelOutline0.m(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L68
        L5a:
            android.media.CamcorderProfile r1 = r0.getRecordingProfileLegacy()
            if (r1 == 0) goto L67
            int r1 = r1.videoFrameRate
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L68
        L67:
            r1 = 0
        L68:
            if (r1 == 0) goto L82
            int r2 = r1.intValue()
            if (r2 <= 0) goto L82
            io.flutter.plugins.camera.features.fpsrange.FpsRangeFeature r2 = new io.flutter.plugins.camera.features.fpsrange.FpsRangeFeature
            r2.<init>(r5)
            android.util.Range r3 = new android.util.Range
            r3.<init>(r1, r1)
            r2.setValue(r3)
            io.flutter.plugins.camera.features.CameraFeatures r1 = r0.cameraFeatures
            r1.setFpsRange(r2)
        L82:
            io.flutter.plugins.camera.types.CaptureTimeoutsWrapper r1 = new io.flutter.plugins.camera.types.CaptureTimeoutsWrapper
            r2 = 3000(0xbb8, double:1.482E-320)
            r1.<init>(r2, r2)
            r0.captureTimeouts = r1
            io.flutter.plugins.camera.types.CameraCaptureProperties r1 = new io.flutter.plugins.camera.types.CameraCaptureProperties
            r1.<init>()
            r0.captureProps = r1
            io.flutter.plugins.camera.types.CaptureTimeoutsWrapper r2 = r0.captureTimeouts
            io.flutter.plugins.camera.CameraCaptureCallback r1 = io.flutter.plugins.camera.CameraCaptureCallback.create(r0, r2, r1)
            r0.cameraCaptureCallback = r1
            r0.startBackgroundThread()
            return
        L9e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "No activity available!"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.camera.Camera.<init>(android.app.Activity, io.flutter.view.TextureRegistry$SurfaceTextureEntry, io.flutter.plugins.camera.features.CameraFeatureFactory, io.flutter.plugins.camera.DartMessenger, io.flutter.plugins.camera.CameraProperties, io.flutter.plugins.camera.Camera$VideoCaptureSettings):void");
    }

    @Override // io.flutter.plugins.camera.CameraCaptureCallback.CameraCaptureStateListener
    public void onConverged() {
        takePictureAfterPrecapture();
    }

    @Override // io.flutter.plugins.camera.CameraCaptureCallback.CameraCaptureStateListener
    public void onPrecapture() {
        runPrecaptureSequence();
    }

    void updateBuilderSettings(CaptureRequest.Builder builder) {
        Iterator<CameraFeature<?>> it = this.cameraFeatures.getAllFeatures().iterator();
        while (it.hasNext()) {
            it.next().updateBuilder(builder);
        }
    }

    private void prepareMediaRecorder(String str) throws IOException {
        MediaRecorderBuilder mediaRecorderBuilder;
        int videoOrientation;
        MediaRecorder mediaRecorder = this.mediaRecorder;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
        closeRenderer();
        PlatformChannel.DeviceOrientation lockedCaptureOrientation = this.cameraFeatures.getSensorOrientation().getLockedCaptureOrientation();
        if (SdkCapabilityChecker.supportsEncoderProfiles() && getRecordingProfile() != null) {
            mediaRecorderBuilder = new MediaRecorderBuilder(getRecordingProfile(), new MediaRecorderBuilder.RecordingParameters(str, this.videoCaptureSettings.fps, this.videoCaptureSettings.videoBitrate, this.videoCaptureSettings.audioBitrate));
        } else {
            mediaRecorderBuilder = new MediaRecorderBuilder(getRecordingProfileLegacy(), new MediaRecorderBuilder.RecordingParameters(str, this.videoCaptureSettings.fps, this.videoCaptureSettings.videoBitrate, this.videoCaptureSettings.audioBitrate));
        }
        MediaRecorderBuilder enableAudio = mediaRecorderBuilder.setEnableAudio(this.videoCaptureSettings.enableAudio);
        if (lockedCaptureOrientation == null) {
            videoOrientation = getDeviceOrientationManager().getVideoOrientation();
        } else {
            videoOrientation = getDeviceOrientationManager().getVideoOrientation(lockedCaptureOrientation);
        }
        this.mediaRecorder = enableAudio.setMediaOrientation(videoOrientation).build();
    }

    public void open(Integer num) throws CameraAccessException {
        this.imageFormatGroup = num.intValue();
        final ResolutionFeature resolution = this.cameraFeatures.getResolution();
        if (!resolution.checkIsSupported()) {
            DartMessenger dartMessenger = this.dartMessenger;
            StringBuilder sb = new StringBuilder("Camera with name \"");
            sb.append(this.cameraProperties.getCameraName());
            sb.append("\" is not supported by this plugin.");
            dartMessenger.sendCameraErrorEvent(sb.toString());
            return;
        }
        this.pictureImageReader = ImageReader.newInstance(resolution.getCaptureSize().getWidth(), resolution.getCaptureSize().getHeight(), 256, 1);
        this.imageStreamReader = new ImageStreamReader(resolution.getPreviewSize().getWidth(), resolution.getPreviewSize().getHeight(), this.imageFormatGroup, 1);
        CameraUtils.getCameraManager(this.activity).openCamera(this.cameraProperties.getCameraName(), new CameraDevice.StateCallback() { // from class: io.flutter.plugins.camera.Camera.1
            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onOpened(CameraDevice cameraDevice) {
                String message;
                Camera camera = Camera.this;
                camera.cameraDevice = camera.new DefaultCameraDeviceWrapper(cameraDevice);
                try {
                    Camera.this.startPreview();
                    if (Camera.this.recordingVideo) {
                        return;
                    }
                    DartMessenger dartMessenger2 = Camera.this.dartMessenger;
                    int width = resolution.getPreviewSize().getWidth();
                    int height = resolution.getPreviewSize().getHeight();
                    dartMessenger2.sendCameraInitializedEvent(Integer.valueOf(width), Integer.valueOf(height), Camera.this.cameraFeatures.getExposureLock().getValue(), Camera.this.cameraFeatures.getAutoFocus().getValue(), Boolean.valueOf(Camera.this.cameraFeatures.getExposurePoint().checkIsSupported()), Boolean.valueOf(Camera.this.cameraFeatures.getFocusPoint().checkIsSupported()));
                } catch (Exception e) {
                    if (e.getMessage() == null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(e.getClass().getName());
                        sb2.append(" occurred while opening camera.");
                        message = sb2.toString();
                    } else {
                        message = e.getMessage();
                    }
                    Camera.this.dartMessenger.sendCameraErrorEvent(message);
                    Camera.this.close();
                }
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onClosed(CameraDevice cameraDevice) {
                Camera.this.cameraDevice = null;
                Camera.this.closeCaptureSession();
                Camera.this.dartMessenger.sendCameraClosingEvent();
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onDisconnected(CameraDevice cameraDevice) {
                Camera.this.close();
                Camera.this.dartMessenger.sendCameraErrorEvent("The camera was disconnected.");
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public void onError(CameraDevice cameraDevice, int i) {
                Camera.this.close();
                Camera.this.dartMessenger.sendCameraErrorEvent(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "Unknown camera error" : "The camera service has encountered a fatal error." : "The camera device has encountered a fatal error" : "The camera device could not be opened due to a device policy." : "Max cameras in use" : "The camera device is in use already.");
            }
        }, this.backgroundHandler);
    }

    void createCaptureSession(int i, Surface... surfaceArr) throws CameraAccessException {
        createCaptureSession(i, null, surfaceArr);
    }

    private void createCaptureSession(int i, Runnable runnable, Surface... surfaceArr) throws CameraAccessException {
        this.captureSession = null;
        this.previewRequestBuilder = this.cameraDevice.createCaptureRequest(i);
        ResolutionFeature resolution = this.cameraFeatures.getResolution();
        SurfaceTexture surfaceTexture = this.flutterTexture.surfaceTexture();
        surfaceTexture.setDefaultBufferSize(resolution.getPreviewSize().getWidth(), resolution.getPreviewSize().getHeight());
        Surface surface = new Surface(surfaceTexture);
        this.previewRequestBuilder.addTarget(surface);
        List<Surface> listAsList = Arrays.asList(surfaceArr);
        if (i != 1) {
            Surface surface2 = this.pictureImageReader.getSurface();
            for (Surface surface3 : listAsList) {
                if (surface3 != surface2) {
                    this.previewRequestBuilder.addTarget(surface3);
                }
            }
        }
        Size cameraBoundaries = CameraRegionUtils.getCameraBoundaries(this.cameraProperties, this.previewRequestBuilder);
        this.cameraFeatures.getExposurePoint().setCameraBoundaries(cameraBoundaries);
        this.cameraFeatures.getFocusPoint().setCameraBoundaries(cameraBoundaries);
        CameraCaptureSession.StateCallback anonymousClass2 = new AnonymousClass2(runnable);
        if (SdkCapabilityChecker.supportsSessionConfiguration()) {
            List<OutputConfiguration> arrayList = new ArrayList<>();
            arrayList.add(YmjBd$$ExternalSyntheticApiModelOutline0.m(surface));
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                arrayList.add(YmjBd$$ExternalSyntheticApiModelOutline0.m((Surface) it.next()));
            }
            createCaptureSessionWithSessionConfig(arrayList, anonymousClass2);
            return;
        }
        List<Surface> arrayList2 = new ArrayList<>();
        arrayList2.add(surface);
        arrayList2.addAll(listAsList);
        createCaptureSession(arrayList2, anonymousClass2);
    }

    /* JADX INFO: renamed from: io.flutter.plugins.camera.Camera$2, reason: invalid class name */
    class AnonymousClass2 extends CameraCaptureSession.StateCallback {
        boolean captureSessionClosed = false;
        final /* synthetic */ Runnable val$onSuccessCallback;

        AnonymousClass2(Runnable runnable) {
            this.val$onSuccessCallback = runnable;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            if (Camera.this.cameraDevice == null || this.captureSessionClosed) {
                Camera.this.dartMessenger.sendCameraErrorEvent("The camera was closed during configuration.");
                return;
            }
            Camera.this.captureSession = cameraCaptureSession;
            Camera camera = Camera.this;
            camera.updateBuilderSettings(camera.previewRequestBuilder);
            Camera.this.refreshPreviewCaptureSession(this.val$onSuccessCallback, new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$2$$ExternalSyntheticLambda0
                @Override // io.flutter.plugins.camera.ErrorCallback
                public final void onError(String str, String str2) {
                    this.f$0.m1350lambda$onConfigured$0$ioflutterpluginscameraCamera$2(str, str2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onConfigured$0$io-flutter-plugins-camera-Camera$2, reason: not valid java name */
        /* synthetic */ void m1350lambda$onConfigured$0$ioflutterpluginscameraCamera$2(String str, String str2) {
            Camera.this.dartMessenger.sendCameraErrorEvent(str2);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Camera.this.dartMessenger.sendCameraErrorEvent("Failed to configure camera session.");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            this.captureSessionClosed = true;
        }
    }

    private void createCaptureSessionWithSessionConfig(List<OutputConfiguration> list, CameraCaptureSession.StateCallback stateCallback) throws CameraAccessException {
        CameraDeviceWrapper cameraDeviceWrapper = this.cameraDevice;
        YmjBd$$ExternalSyntheticApiModelOutline0.m$4();
        cameraDeviceWrapper.createCaptureSession(YmjBd$$ExternalSyntheticApiModelOutline0.m(0, list, Executors.newSingleThreadExecutor(), stateCallback));
    }

    private void createCaptureSession(List<Surface> list, CameraCaptureSession.StateCallback stateCallback) throws CameraAccessException {
        this.cameraDevice.createCaptureSession(list, stateCallback, this.backgroundHandler);
    }

    void refreshPreviewCaptureSession(Runnable runnable, ErrorCallback errorCallback) {
        CameraCaptureSession cameraCaptureSession = this.captureSession;
        if (cameraCaptureSession == null) {
            return;
        }
        try {
            if (!this.pausedPreview) {
                cameraCaptureSession.setRepeatingRequest(this.previewRequestBuilder.build(), this.cameraCaptureCallback, this.backgroundHandler);
            }
            if (runnable != null) {
                runnable.run();
            }
        } catch (CameraAccessException e) {
            errorCallback.onError("cameraAccess", e.getMessage());
        } catch (IllegalStateException e2) {
            StringBuilder sb = new StringBuilder("Camera is closed: ");
            sb.append(e2.getMessage());
            errorCallback.onError("cameraAccess", sb.toString());
        }
    }

    private void startCapture(boolean z, boolean z2) throws CameraAccessException {
        Runnable runnable;
        ImageStreamReader imageStreamReader;
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(this.mediaRecorder.getSurface());
            runnable = new Runnable() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1348lambda$startCapture$0$ioflutterpluginscameraCamera();
                }
            };
        } else {
            runnable = null;
        }
        if (z2 && (imageStreamReader = this.imageStreamReader) != null) {
            arrayList.add(imageStreamReader.getSurface());
        }
        arrayList.add(this.pictureImageReader.getSurface());
        createCaptureSession(3, runnable, (Surface[]) arrayList.toArray(new Surface[0]));
    }

    /* JADX INFO: renamed from: lambda$startCapture$0$io-flutter-plugins-camera-Camera, reason: not valid java name */
    /* synthetic */ void m1348lambda$startCapture$0$ioflutterpluginscameraCamera() {
        this.mediaRecorder.start();
    }

    public void takePicture(Messages.Result<String> result) {
        if (this.cameraCaptureCallback.getCameraState() != CameraState.STATE_PREVIEW) {
            result.error(new Messages.FlutterError("captureAlreadyActive", "Picture is currently already being captured", null));
            return;
        }
        this.flutterResult = result;
        try {
            this.captureFile = File.createTempFile("CAP", ListViewHelper.IMAGE_TYPE, this.applicationContext.getCacheDir());
            this.captureTimeouts.reset();
            this.pictureImageReader.setOnImageAvailableListener(this, this.backgroundHandler);
            AutoFocusFeature autoFocus = this.cameraFeatures.getAutoFocus();
            if (autoFocus.checkIsSupported() && autoFocus.getValue() == FocusMode.auto) {
                runPictureAutoFocus();
            } else {
                runPrecaptureSequence();
            }
        } catch (IOException | SecurityException e) {
            this.dartMessenger.error(this.flutterResult, "cannotCreateFile", e.getMessage(), null);
        }
    }

    private void runPrecaptureSequence() {
        try {
            this.previewRequestBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
            this.captureSession.capture(this.previewRequestBuilder.build(), this.cameraCaptureCallback, this.backgroundHandler);
            refreshPreviewCaptureSession(null, new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda7
                @Override // io.flutter.plugins.camera.ErrorCallback
                public final void onError(String str, String str2) {
                    this.f$0.m1347lambda$runPrecaptureSequence$1$ioflutterpluginscameraCamera(str, str2);
                }
            });
            this.cameraCaptureCallback.setCameraState(CameraState.STATE_WAITING_PRECAPTURE_START);
            this.previewRequestBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
            this.captureSession.capture(this.previewRequestBuilder.build(), this.cameraCaptureCallback, this.backgroundHandler);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: lambda$runPrecaptureSequence$1$io-flutter-plugins-camera-Camera, reason: not valid java name */
    /* synthetic */ void m1347lambda$runPrecaptureSequence$1$ioflutterpluginscameraCamera(String str, String str2) {
        this.dartMessenger.error(this.flutterResult, "cameraAccess", str2, null);
    }

    private void takePictureAfterPrecapture() {
        int photoOrientation;
        this.cameraCaptureCallback.setCameraState(CameraState.STATE_CAPTURING);
        CameraDeviceWrapper cameraDeviceWrapper = this.cameraDevice;
        if (cameraDeviceWrapper == null) {
            return;
        }
        try {
            CaptureRequest.Builder builderCreateCaptureRequest = cameraDeviceWrapper.createCaptureRequest(2);
            builderCreateCaptureRequest.addTarget(this.pictureImageReader.getSurface());
            builderCreateCaptureRequest.set(CaptureRequest.SCALER_CROP_REGION, (Rect) this.previewRequestBuilder.get(CaptureRequest.SCALER_CROP_REGION));
            updateBuilderSettings(builderCreateCaptureRequest);
            PlatformChannel.DeviceOrientation lockedCaptureOrientation = this.cameraFeatures.getSensorOrientation().getLockedCaptureOrientation();
            CaptureRequest.Key key = CaptureRequest.JPEG_ORIENTATION;
            if (lockedCaptureOrientation == null) {
                photoOrientation = getDeviceOrientationManager().getPhotoOrientation();
            } else {
                photoOrientation = getDeviceOrientationManager().getPhotoOrientation(lockedCaptureOrientation);
            }
            builderCreateCaptureRequest.set(key, Integer.valueOf(photoOrientation));
            try {
                this.captureSession.capture(builderCreateCaptureRequest.build(), new CameraCaptureSession.CaptureCallback() { // from class: io.flutter.plugins.camera.Camera.3
                    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                        Camera.this.unlockAutoFocus();
                    }
                }, this.backgroundHandler);
            } catch (CameraAccessException e) {
                this.dartMessenger.error(this.flutterResult, "cameraAccess", e.getMessage(), null);
            }
        } catch (CameraAccessException e2) {
            this.dartMessenger.error(this.flutterResult, "cameraAccess", e2.getMessage(), null);
        }
    }

    private Display getDefaultDisplay() {
        return this.activity.getWindowManager().getDefaultDisplay();
    }

    public void startBackgroundThread() {
        if (this.backgroundHandlerThread != null) {
            return;
        }
        HandlerThread handlerThreadCreate = HandlerThreadFactory.create("CameraBackground");
        this.backgroundHandlerThread = handlerThreadCreate;
        try {
            handlerThreadCreate.start();
        } catch (IllegalThreadStateException unused) {
        }
        this.backgroundHandler = HandlerFactory.create(this.backgroundHandlerThread.getLooper());
    }

    public void stopBackgroundThread() {
        HandlerThread handlerThread = this.backgroundHandlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.backgroundHandlerThread = null;
        this.backgroundHandler = null;
    }

    private void runPictureAutoFocus() {
        this.cameraCaptureCallback.setCameraState(CameraState.STATE_WAITING_FOCUS);
        lockAutoFocus();
    }

    private void lockAutoFocus() {
        if (this.captureSession == null) {
            return;
        }
        this.previewRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        try {
            this.captureSession.capture(this.previewRequestBuilder.build(), null, this.backgroundHandler);
        } catch (CameraAccessException e) {
            this.dartMessenger.sendCameraErrorEvent(e.getMessage() == null ? "CameraAccessException occurred while locking autofocus." : e.getMessage());
        }
    }

    void unlockAutoFocus() {
        if (this.captureSession == null) {
            return;
        }
        try {
            this.previewRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            this.captureSession.capture(this.previewRequestBuilder.build(), null, this.backgroundHandler);
            this.previewRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            this.captureSession.capture(this.previewRequestBuilder.build(), null, this.backgroundHandler);
            refreshPreviewCaptureSession(null, new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda13
                @Override // io.flutter.plugins.camera.ErrorCallback
                public final void onError(String str, String str2) {
                    this.f$0.m1349lambda$unlockAutoFocus$2$ioflutterpluginscameraCamera(str, str2);
                }
            });
        } catch (CameraAccessException e) {
            this.dartMessenger.sendCameraErrorEvent(e.getMessage() == null ? "CameraAccessException occurred while unlocking autofocus." : e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$unlockAutoFocus$2$io-flutter-plugins-camera-Camera, reason: not valid java name */
    /* synthetic */ void m1349lambda$unlockAutoFocus$2$ioflutterpluginscameraCamera(String str, String str2) {
        this.dartMessenger.error(this.flutterResult, str, str2, null);
    }

    public void startVideoRecording(EventChannel eventChannel) {
        prepareRecording();
        if (eventChannel != null) {
            setStreamHandler(eventChannel);
        }
        this.initialCameraFacing = this.cameraProperties.getLensFacing();
        this.recordingVideo = true;
        try {
            startCapture(true, eventChannel != null);
        } catch (CameraAccessException e) {
            this.recordingVideo = false;
            this.captureFile = null;
            throw new Messages.FlutterError("videoRecordingFailed", e.getMessage(), null);
        }
    }

    private void closeRenderer() {
        VideoRenderer videoRenderer = this.videoRenderer;
        if (videoRenderer != null) {
            videoRenderer.close();
            this.videoRenderer = null;
        }
    }

    public String stopVideoRecording() {
        if (!this.recordingVideo) {
            return "";
        }
        this.cameraFeatures.setAutoFocus(this.cameraFeatureFactory.createAutoFocusFeature(this.cameraProperties, false));
        this.recordingVideo = false;
        try {
            closeRenderer();
            this.captureSession.abortCaptures();
            this.mediaRecorder.stop();
        } catch (CameraAccessException | IllegalStateException unused) {
        }
        this.mediaRecorder.reset();
        try {
            startPreview();
            String absolutePath = this.captureFile.getAbsolutePath();
            this.captureFile = null;
            return absolutePath;
        } catch (CameraAccessException | IllegalStateException | InterruptedException e) {
            throw new Messages.FlutterError("videoRecordingFailed", e.getMessage(), null);
        }
    }

    public void pauseVideoRecording() {
        if (this.recordingVideo) {
            try {
                if (!SdkCapabilityChecker.supportsVideoPause()) {
                    throw new Messages.FlutterError("videoRecordingFailed", "pauseVideoRecording requires Android API +24.", null);
                }
                this.mediaRecorder.pause();
            } catch (IllegalStateException e) {
                throw new Messages.FlutterError("videoRecordingFailed", e.getMessage(), null);
            }
        }
    }

    public void resumeVideoRecording() {
        if (this.recordingVideo) {
            try {
                if (!SdkCapabilityChecker.supportsVideoPause()) {
                    throw new Messages.FlutterError("videoRecordingFailed", "resumeVideoRecording requires Android API +24.", null);
                }
                this.mediaRecorder.resume();
            } catch (IllegalStateException e) {
                throw new Messages.FlutterError("videoRecordingFailed", e.getMessage(), null);
            }
        }
    }

    public void setFlashMode(final Messages.VoidResult voidResult, FlashMode flashMode) {
        FlashFeature flash = this.cameraFeatures.getFlash();
        flash.setValue(flashMode);
        flash.updateBuilder(this.previewRequestBuilder);
        Objects.requireNonNull(voidResult);
        refreshPreviewCaptureSession(new Camera$$ExternalSyntheticLambda8(voidResult), new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda9
            @Override // io.flutter.plugins.camera.ErrorCallback
            public final void onError(String str, String str2) {
                voidResult.error(new Messages.FlutterError("setFlashModeFailed", "Could not set flash mode.", null));
            }
        });
    }

    public void setExposureMode(final Messages.VoidResult voidResult, ExposureMode exposureMode) {
        ExposureLockFeature exposureLock = this.cameraFeatures.getExposureLock();
        exposureLock.setValue(exposureMode);
        exposureLock.updateBuilder(this.previewRequestBuilder);
        Objects.requireNonNull(voidResult);
        refreshPreviewCaptureSession(new Camera$$ExternalSyntheticLambda8(voidResult), new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda11
            @Override // io.flutter.plugins.camera.ErrorCallback
            public final void onError(String str, String str2) {
                voidResult.error(new Messages.FlutterError("setExposureModeFailed", "Could not set exposure mode.", null));
            }
        });
    }

    public void setExposurePoint(final Messages.VoidResult voidResult, Point point) {
        ExposurePointFeature exposurePoint = this.cameraFeatures.getExposurePoint();
        exposurePoint.setValue(point);
        exposurePoint.updateBuilder(this.previewRequestBuilder);
        Objects.requireNonNull(voidResult);
        refreshPreviewCaptureSession(new Camera$$ExternalSyntheticLambda8(voidResult), new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda15
            @Override // io.flutter.plugins.camera.ErrorCallback
            public final void onError(String str, String str2) {
                voidResult.error(new Messages.FlutterError("setExposurePointFailed", "Could not set exposure point.", null));
            }
        });
    }

    public double getMaxExposureOffset() {
        return this.cameraFeatures.getExposureOffset().getMaxExposureOffset();
    }

    public double getMinExposureOffset() {
        return this.cameraFeatures.getExposureOffset().getMinExposureOffset();
    }

    public double getExposureOffsetStepSize() {
        return this.cameraFeatures.getExposureOffset().getExposureOffsetStepSize();
    }

    public void setFocusMode(FocusMode focusMode) {
        AutoFocusFeature autoFocus = this.cameraFeatures.getAutoFocus();
        autoFocus.setValue(focusMode);
        autoFocus.updateBuilder(this.previewRequestBuilder);
        if (this.pausedPreview) {
            return;
        }
        int i = AnonymousClass7.$SwitchMap$io$flutter$plugins$camera$features$autofocus$FocusMode[focusMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                unlockAutoFocus();
            }
        } else {
            if (this.captureSession == null) {
                return;
            }
            lockAutoFocus();
            this.previewRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            try {
                this.captureSession.setRepeatingRequest(this.previewRequestBuilder.build(), null, this.backgroundHandler);
            } catch (CameraAccessException e) {
                StringBuilder sb = new StringBuilder("Error setting focus mode: ");
                sb.append(e.getMessage());
                throw new Messages.FlutterError("setFocusModeFailed", sb.toString(), null);
            }
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.camera.Camera$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$io$flutter$plugins$camera$features$autofocus$FocusMode;

        static {
            int[] iArr = new int[FocusMode.values().length];
            $SwitchMap$io$flutter$plugins$camera$features$autofocus$FocusMode = iArr;
            try {
                iArr[FocusMode.locked.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$flutter$plugins$camera$features$autofocus$FocusMode[FocusMode.auto.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void setFocusPoint(final Messages.VoidResult voidResult, Point point) {
        FocusPointFeature focusPoint = this.cameraFeatures.getFocusPoint();
        focusPoint.setValue(point);
        focusPoint.updateBuilder(this.previewRequestBuilder);
        Objects.requireNonNull(voidResult);
        refreshPreviewCaptureSession(new Camera$$ExternalSyntheticLambda8(voidResult), new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda14
            @Override // io.flutter.plugins.camera.ErrorCallback
            public final void onError(String str, String str2) {
                voidResult.error(new Messages.FlutterError("setFocusPointFailed", "Could not set focus point.", null));
            }
        });
        setFocusMode(this.cameraFeatures.getAutoFocus().getValue());
    }

    public void setExposureOffset(final Messages.Result<Double> result, double d) {
        final ExposureOffsetFeature exposureOffset = this.cameraFeatures.getExposureOffset();
        exposureOffset.setValue(Double.valueOf(d));
        exposureOffset.updateBuilder(this.previewRequestBuilder);
        refreshPreviewCaptureSession(new Runnable() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                result.success(exposureOffset.getValue());
            }
        }, new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda6
            @Override // io.flutter.plugins.camera.ErrorCallback
            public final void onError(String str, String str2) {
                result.error(new Messages.FlutterError("setExposureOffsetFailed", "Could not set exposure offset.", null));
            }
        });
    }

    public float getMaxZoomLevel() {
        return this.cameraFeatures.getZoomLevel().getMaximumZoomLevel();
    }

    public float getMinZoomLevel() {
        return this.cameraFeatures.getZoomLevel().getMinimumZoomLevel();
    }

    CamcorderProfile getRecordingProfileLegacy() {
        return this.cameraFeatures.getResolution().getRecordingProfileLegacy();
    }

    EncoderProfiles getRecordingProfile() {
        return this.cameraFeatures.getResolution().getRecordingProfile();
    }

    DeviceOrientationManager getDeviceOrientationManager() {
        return this.cameraFeatures.getSensorOrientation().getDeviceOrientationManager();
    }

    public void setZoomLevel(final Messages.VoidResult voidResult, float f) {
        ZoomLevelFeature zoomLevel = this.cameraFeatures.getZoomLevel();
        float maximumZoomLevel = zoomLevel.getMaximumZoomLevel();
        float minimumZoomLevel = zoomLevel.getMinimumZoomLevel();
        if (f > maximumZoomLevel || f < minimumZoomLevel) {
            voidResult.error(new Messages.FlutterError("ZOOM_ERROR", String.format(Locale.ENGLISH, "Zoom level out of bounds (zoom level should be between %f and %f).", Float.valueOf(minimumZoomLevel), Float.valueOf(maximumZoomLevel)), null));
            return;
        }
        zoomLevel.setValue(Float.valueOf(f));
        zoomLevel.updateBuilder(this.previewRequestBuilder);
        Objects.requireNonNull(voidResult);
        refreshPreviewCaptureSession(new Camera$$ExternalSyntheticLambda8(voidResult), new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda12
            @Override // io.flutter.plugins.camera.ErrorCallback
            public final void onError(String str, String str2) {
                voidResult.error(new Messages.FlutterError("setZoomLevelFailed", "Could not set zoom level.", null));
            }
        });
    }

    public void lockCaptureOrientation(PlatformChannel.DeviceOrientation deviceOrientation) {
        this.cameraFeatures.getSensorOrientation().lockCaptureOrientation(deviceOrientation);
    }

    public void unlockCaptureOrientation() {
        this.cameraFeatures.getSensorOrientation().unlockCaptureOrientation();
    }

    public void pausePreview() throws CameraAccessException {
        if (this.pausedPreview) {
            return;
        }
        this.pausedPreview = true;
        CameraCaptureSession cameraCaptureSession = this.captureSession;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.stopRepeating();
        }
    }

    public void resumePreview() {
        this.pausedPreview = false;
        refreshPreviewCaptureSession(null, new ErrorCallback() { // from class: io.flutter.plugins.camera.Camera$$ExternalSyntheticLambda10
            @Override // io.flutter.plugins.camera.ErrorCallback
            public final void onError(String str, String str2) {
                this.f$0.m1346lambda$resumePreview$10$ioflutterpluginscameraCamera(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$resumePreview$10$io-flutter-plugins-camera-Camera, reason: not valid java name */
    /* synthetic */ void m1346lambda$resumePreview$10$ioflutterpluginscameraCamera(String str, String str2) {
        this.dartMessenger.sendCameraErrorEvent(str2);
    }

    public void startPreview() throws InterruptedException, CameraAccessException {
        if (this.recordingVideo) {
            startPreviewWithVideoRendererStream();
        } else {
            startRegularPreview();
        }
    }

    private void startRegularPreview() throws CameraAccessException {
        ImageReader imageReader = this.pictureImageReader;
        if (imageReader == null || imageReader.getSurface() == null) {
            return;
        }
        createCaptureSession(1, this.pictureImageReader.getSurface());
    }

    private void startPreviewWithVideoRendererStream() throws InterruptedException, CameraAccessException {
        int videoOrientation;
        if (this.videoRenderer == null) {
            return;
        }
        PlatformChannel.DeviceOrientation lockedCaptureOrientation = this.cameraFeatures.getSensorOrientation().getLockedCaptureOrientation();
        DeviceOrientationManager deviceOrientationManager = this.cameraFeatures.getSensorOrientation().getDeviceOrientationManager();
        if (deviceOrientationManager == null) {
            videoOrientation = 0;
        } else if (lockedCaptureOrientation == null) {
            videoOrientation = deviceOrientationManager.getVideoOrientation();
        } else {
            videoOrientation = deviceOrientationManager.getVideoOrientation(lockedCaptureOrientation);
        }
        if (this.cameraProperties.getLensFacing() != this.initialCameraFacing) {
            videoOrientation = (videoOrientation + 180) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
        }
        this.videoRenderer.setRotation(videoOrientation);
        createCaptureSession(3, this.videoRenderer.getInputSurface());
    }

    public void startPreviewWithImageStream(EventChannel eventChannel) throws CameraAccessException {
        setStreamHandler(eventChannel);
        startCapture(false, true);
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        if (imageAcquireNextImage == null) {
            return;
        }
        this.backgroundHandler.post(new ImageSaver(imageAcquireNextImage, this.captureFile, new ImageSaver.Callback() { // from class: io.flutter.plugins.camera.Camera.4
            @Override // io.flutter.plugins.camera.ImageSaver.Callback
            public void onComplete(String str) {
                Camera.this.dartMessenger.finish(Camera.this.flutterResult, str);
            }

            @Override // io.flutter.plugins.camera.ImageSaver.Callback
            public void onError(String str, String str2) {
                Camera.this.dartMessenger.error(Camera.this.flutterResult, str, str2, null);
            }
        }));
        this.cameraCaptureCallback.setCameraState(CameraState.STATE_PREVIEW);
    }

    void prepareRecording() {
        try {
            File fileCreateTempFile = File.createTempFile("REC", ".mp4", this.applicationContext.getCacheDir());
            this.captureFile = fileCreateTempFile;
            try {
                prepareMediaRecorder(fileCreateTempFile.getAbsolutePath());
                this.cameraFeatures.setAutoFocus(this.cameraFeatureFactory.createAutoFocusFeature(this.cameraProperties, true));
            } catch (IOException e) {
                this.recordingVideo = false;
                this.captureFile = null;
                throw new Messages.FlutterError("videoRecordingFailed", e.getMessage(), null);
            }
        } catch (IOException | SecurityException e2) {
            throw new Messages.FlutterError("cannotCreateFile", e2.getMessage(), null);
        }
    }

    private void setStreamHandler(EventChannel eventChannel) {
        eventChannel.setStreamHandler(new EventChannel.StreamHandler() { // from class: io.flutter.plugins.camera.Camera.5
            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onListen(Object obj, EventChannel.EventSink eventSink) {
                Camera.this.setImageStreamImageAvailableListener(eventSink);
            }

            @Override // io.flutter.plugin.common.EventChannel.StreamHandler
            public void onCancel(Object obj) {
                if (Camera.this.imageStreamReader == null) {
                    return;
                }
                Camera.this.imageStreamReader.removeListener(Camera.this.backgroundHandler);
            }
        });
    }

    void setImageStreamImageAvailableListener(EventChannel.EventSink eventSink) {
        ImageStreamReader imageStreamReader = this.imageStreamReader;
        if (imageStreamReader == null) {
            return;
        }
        imageStreamReader.subscribeListener(this.captureProps, eventSink, this.backgroundHandler);
    }

    void closeCaptureSession() {
        CameraCaptureSession cameraCaptureSession = this.captureSession;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.captureSession = null;
        }
    }

    public void close() {
        stopAndReleaseCamera();
        ImageReader imageReader = this.pictureImageReader;
        if (imageReader != null) {
            imageReader.close();
            this.pictureImageReader = null;
        }
        ImageStreamReader imageStreamReader = this.imageStreamReader;
        if (imageStreamReader != null) {
            imageStreamReader.close();
            this.imageStreamReader = null;
        }
        MediaRecorder mediaRecorder = this.mediaRecorder;
        if (mediaRecorder != null) {
            mediaRecorder.reset();
            this.mediaRecorder.release();
            this.mediaRecorder = null;
        }
        stopBackgroundThread();
    }

    private void stopAndReleaseCamera() {
        CameraDeviceWrapper cameraDeviceWrapper = this.cameraDevice;
        if (cameraDeviceWrapper != null) {
            cameraDeviceWrapper.close();
            this.cameraDevice = null;
            this.captureSession = null;
            return;
        }
        closeCaptureSession();
    }

    private void prepareVideoRenderer() {
        if (this.videoRenderer != null) {
            return;
        }
        ResolutionFeature resolution = this.cameraFeatures.getResolution();
        this.videoRenderer = new VideoRenderer(this.mediaRecorder.getSurface(), resolution.getCaptureSize().getWidth(), resolution.getCaptureSize().getHeight(), new Thread.UncaughtExceptionHandler() { // from class: io.flutter.plugins.camera.Camera.6
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                Camera.this.dartMessenger.sendCameraErrorEvent("Failed to process frames after camera was flipped.");
            }
        });
    }

    public void setDescriptionWhileRecording(CameraProperties cameraProperties) {
        if (!this.recordingVideo) {
            throw new Messages.FlutterError("setDescriptionWhileRecordingFailed", "Device was not recording", null);
        }
        if (!SdkCapabilityChecker.supportsEglRecordableAndroid()) {
            throw new Messages.FlutterError("setDescriptionWhileRecordingFailed", "Device does not support switching the camera while recording", null);
        }
        stopAndReleaseCamera();
        prepareVideoRenderer();
        this.cameraProperties = cameraProperties;
        CameraFeatures cameraFeaturesInit = CameraFeatures.init(this.cameraFeatureFactory, cameraProperties, this.activity, this.dartMessenger, this.videoCaptureSettings.resolutionPreset);
        this.cameraFeatures = cameraFeaturesInit;
        cameraFeaturesInit.setAutoFocus(this.cameraFeatureFactory.createAutoFocusFeature(this.cameraProperties, true));
        try {
            open(Integer.valueOf(this.imageFormatGroup));
        } catch (CameraAccessException e) {
            throw new Messages.FlutterError("setDescriptionWhileRecordingFailed", e.getMessage(), null);
        }
    }

    public void dispose() {
        close();
        this.flutterTexture.release();
        getDeviceOrientationManager().stop();
    }

    static class HandlerThreadFactory {
        HandlerThreadFactory() {
        }

        public static HandlerThread create(String str) {
            return new HandlerThread(str);
        }
    }

    static class HandlerFactory {
        HandlerFactory() {
        }

        public static Handler create(Looper looper) {
            return new Handler(looper);
        }
    }
}
