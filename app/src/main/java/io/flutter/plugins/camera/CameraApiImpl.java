package io.flutter.plugins.camera;

import android.app.Activity;
import android.hardware.camera2.CameraAccessException;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.messaging.Constants;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.camera.Camera;
import io.flutter.plugins.camera.CameraPermissions;
import io.flutter.plugins.camera.Messages;
import io.flutter.plugins.camera.features.CameraFeatureFactoryImpl;
import io.flutter.plugins.camera.features.Point;
import io.flutter.view.TextureRegistry;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
final class CameraApiImpl implements Messages.CameraApi {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Activity activity;
    Camera camera;
    private final CameraPermissions cameraPermissions;
    private final EventChannel imageStreamChannel;
    private final BinaryMessenger messenger;
    private final CameraPermissions.PermissionsRegistry permissionsRegistry;
    private final TextureRegistry textureRegistry;

    CameraApiImpl(Activity activity, BinaryMessenger binaryMessenger, CameraPermissions cameraPermissions, CameraPermissions.PermissionsRegistry permissionsRegistry, TextureRegistry textureRegistry) {
        this.activity = activity;
        this.messenger = binaryMessenger;
        this.cameraPermissions = cameraPermissions;
        this.permissionsRegistry = permissionsRegistry;
        this.textureRegistry = textureRegistry;
        this.imageStreamChannel = new EventChannel(binaryMessenger, "plugins.flutter.io/camera_android/imageStream");
        Messages.CameraApi.CC.setUp(binaryMessenger, this);
    }

    final void tearDownMessageHandler() {
        Messages.CameraApi.CC.setUp(this.messenger, null);
    }

    private Long instantiateCamera(String str, Messages.PlatformMediaSettings platformMediaSettings) throws CameraAccessException {
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = this.textureRegistry.createSurfaceTexture();
        DartMessenger dartMessenger = new DartMessenger(new Handler(Looper.getMainLooper()), new Messages.CameraGlobalEventApi(this.messenger), new Messages.CameraEventApi(this.messenger, String.valueOf(surfaceTextureEntryCreateSurfaceTexture.id())));
        CameraPropertiesImpl cameraPropertiesImpl = new CameraPropertiesImpl(str, CameraUtils.getCameraManager(this.activity));
        Integer numValueOf = platformMediaSettings.getFps() == null ? null : Integer.valueOf(platformMediaSettings.getFps().intValue());
        Integer numValueOf2 = platformMediaSettings.getVideoBitrate() == null ? null : Integer.valueOf(platformMediaSettings.getVideoBitrate().intValue());
        this.camera = new Camera(this.activity, surfaceTextureEntryCreateSurfaceTexture, new CameraFeatureFactoryImpl(), dartMessenger, cameraPropertiesImpl, new Camera.VideoCaptureSettings(CameraUtils.resolutionPresetFromPigeon(platformMediaSettings.getResolutionPreset()), platformMediaSettings.getEnableAudio().booleanValue(), numValueOf, numValueOf2, platformMediaSettings.getAudioBitrate() != null ? Integer.valueOf(platformMediaSettings.getAudioBitrate().intValue()) : null));
        return Long.valueOf(surfaceTextureEntryCreateSurfaceTexture.id());
    }

    private <T> void handleException(Exception exc, Messages.Result<T> result) {
        if (exc instanceof CameraAccessException) {
            result.error(new Messages.FlutterError("CameraAccess", exc.getMessage(), null));
        } else {
            result.error(new Messages.FlutterError(Constants.IPC_BUNDLE_KEY_SEND_ERROR, exc.getMessage(), null));
        }
    }

    private void handleException(Exception exc, Messages.VoidResult voidResult) {
        if (exc instanceof CameraAccessException) {
            voidResult.error(new Messages.FlutterError("CameraAccess", exc.getMessage(), null));
        } else {
            voidResult.error(new Messages.FlutterError(Constants.IPC_BUNDLE_KEY_SEND_ERROR, exc.getMessage(), null));
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final List<Messages.PlatformCameraDescription> getAvailableCameras() {
        Activity activity = this.activity;
        if (activity == null) {
            return Collections.emptyList();
        }
        try {
            return CameraUtils.getAvailableCameras(activity);
        } catch (CameraAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void create(final String str, final Messages.PlatformMediaSettings platformMediaSettings, final Messages.Result<Long> result) {
        Camera camera = this.camera;
        if (camera != null) {
            camera.close();
        }
        this.cameraPermissions.requestPermissions(this.activity, this.permissionsRegistry, platformMediaSettings.getEnableAudio().booleanValue(), new CameraPermissions.ResultCallback() { // from class: io.flutter.plugins.camera.CameraApiImpl$$ExternalSyntheticLambda0
            @Override // io.flutter.plugins.camera.CameraPermissions.ResultCallback
            public final void onResult(String str2, String str3) {
                this.f$0.m1351lambda$create$0$ioflutterpluginscameraCameraApiImpl(result, str, platformMediaSettings, str2, str3);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$create$0$io-flutter-plugins-camera-CameraApiImpl, reason: not valid java name */
    final /* synthetic */ void m1351lambda$create$0$ioflutterpluginscameraCameraApiImpl(Messages.Result result, String str, Messages.PlatformMediaSettings platformMediaSettings, String str2, String str3) {
        if (str2 == null) {
            try {
                result.success(instantiateCamera(str, platformMediaSettings));
                return;
            } catch (Exception e) {
                handleException(e, result);
                return;
            }
        }
        result.error(new Messages.FlutterError(str2, str3, null));
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void initialize(Messages.PlatformImageFormatGroup platformImageFormatGroup) {
        Camera camera = this.camera;
        if (camera == null) {
            throw new Messages.FlutterError("cameraNotFound", "Camera not found. Please call the 'create' method before calling 'initialize'.", null);
        }
        try {
            camera.open(CameraUtils.imageFormatGroupFromPigeon(platformImageFormatGroup));
        } catch (CameraAccessException e) {
            throw new Messages.FlutterError("CameraAccessException", e.getMessage(), null);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void takePicture(Messages.Result<String> result) {
        this.camera.takePicture(result);
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void startVideoRecording(Boolean bool) {
        this.camera.startVideoRecording(bool.booleanValue() ? this.imageStreamChannel : null);
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final String stopVideoRecording() {
        return this.camera.stopVideoRecording();
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void pauseVideoRecording() {
        this.camera.pauseVideoRecording();
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void resumeVideoRecording() {
        this.camera.resumeVideoRecording();
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void setFlashMode(Messages.PlatformFlashMode platformFlashMode, Messages.VoidResult voidResult) {
        try {
            this.camera.setFlashMode(voidResult, CameraUtils.flashModeFromPigeon(platformFlashMode));
        } catch (Exception e) {
            handleException(e, voidResult);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void setExposureMode(Messages.PlatformExposureMode platformExposureMode, Messages.VoidResult voidResult) {
        try {
            this.camera.setExposureMode(voidResult, CameraUtils.exposureModeFromPigeon(platformExposureMode));
        } catch (Exception e) {
            handleException(e, voidResult);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void setExposurePoint(Messages.PlatformPoint platformPoint, Messages.VoidResult voidResult) {
        try {
            this.camera.setExposurePoint(voidResult, platformPoint == null ? null : new Point(platformPoint.getX(), platformPoint.getY()));
        } catch (Exception e) {
            handleException(e, voidResult);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final Double getMinExposureOffset() {
        return Double.valueOf(this.camera.getMinExposureOffset());
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final Double getMaxExposureOffset() {
        return Double.valueOf(this.camera.getMaxExposureOffset());
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final Double getExposureOffsetStepSize() {
        return Double.valueOf(this.camera.getExposureOffsetStepSize());
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void setExposureOffset(Double d, Messages.Result<Double> result) {
        try {
            this.camera.setExposureOffset(result, d.doubleValue());
        } catch (Exception e) {
            handleException(e, result);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void setFocusMode(Messages.PlatformFocusMode platformFocusMode) {
        this.camera.setFocusMode(CameraUtils.focusModeFromPigeon(platformFocusMode));
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void setFocusPoint(Messages.PlatformPoint platformPoint, Messages.VoidResult voidResult) {
        try {
            this.camera.setFocusPoint(voidResult, platformPoint == null ? null : new Point(platformPoint.getX(), platformPoint.getY()));
        } catch (Exception e) {
            handleException(e, voidResult);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void startImageStream() {
        try {
            this.camera.startPreviewWithImageStream(this.imageStreamChannel);
        } catch (CameraAccessException e) {
            throw new Messages.FlutterError("CameraAccessException", e.getMessage(), null);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void stopImageStream() {
        try {
            this.camera.startPreview();
        } catch (Exception e) {
            throw new Messages.FlutterError(e.getClass().getName(), e.getMessage(), null);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final Double getMaxZoomLevel() {
        return Double.valueOf(this.camera.getMaxZoomLevel());
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final Double getMinZoomLevel() {
        return Double.valueOf(this.camera.getMinZoomLevel());
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void setZoomLevel(Double d, Messages.VoidResult voidResult) {
        this.camera.setZoomLevel(voidResult, d.floatValue());
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void lockCaptureOrientation(Messages.PlatformDeviceOrientation platformDeviceOrientation) {
        this.camera.lockCaptureOrientation(CameraUtils.orientationFromPigeon(platformDeviceOrientation));
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void unlockCaptureOrientation() {
        this.camera.unlockCaptureOrientation();
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void pausePreview() {
        try {
            this.camera.pausePreview();
        } catch (CameraAccessException e) {
            throw new Messages.FlutterError("CameraAccessException", e.getMessage(), null);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void resumePreview() {
        this.camera.resumePreview();
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void setDescriptionWhileRecording(String str) {
        try {
            this.camera.setDescriptionWhileRecording(new CameraPropertiesImpl(str, CameraUtils.getCameraManager(this.activity)));
        } catch (CameraAccessException e) {
            throw new Messages.FlutterError("CameraAccessException", e.getMessage(), null);
        }
    }

    @Override // io.flutter.plugins.camera.Messages.CameraApi
    public final void dispose() {
        Camera camera = this.camera;
        if (camera != null) {
            camera.dispose();
        }
    }
}
