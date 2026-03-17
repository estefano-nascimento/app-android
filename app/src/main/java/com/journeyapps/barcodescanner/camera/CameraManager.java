package com.journeyapps.barcodescanner.camera;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import com.google.zxing.client.android.AmbientLightManager;
import com.journeyapps.barcodescanner.Size;
import com.journeyapps.barcodescanner.SourceData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class CameraManager {
    private static final String WakelockPlusApiCompanionExternalSyntheticLambda1 = "CameraManager";
    AmbientLightManager ColorUtils;
    Camera.CameraInfo ColorUtilsCompanion;
    AutoFocusManager IsEnabledMessage;
    Camera IsEnabledMessageCompanion;
    Size Messages_gKt;
    Context ToggleMessage;
    public DisplayConfiguration ToggleMessageCompanion;
    Size WakelockPlusApi;
    boolean WakelockPlusApiCompanion;
    private String WakelockPlusApiCompanioncodec2;
    public CameraSettings WakelockPlusApiCompanionExternalSyntheticLambda0 = new CameraSettings();
    int ArtificialStackFrames = -1;
    final CameraPreviewCallback FlutterError = new CameraPreviewCallback();

    final class CameraPreviewCallback implements Camera.PreviewCallback {
        Size IsEnabledMessage;
        PreviewCallback IsEnabledMessageCompanion;

        public CameraPreviewCallback() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public final void onPreviewFrame(byte[] bArr, Camera camera) {
            Size size = this.IsEnabledMessage;
            PreviewCallback previewCallback = this.IsEnabledMessageCompanion;
            if (size == null || previewCallback == null) {
                String unused = CameraManager.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (previewCallback != null) {
                    previewCallback.IsEnabledMessage();
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                SourceData sourceData = new SourceData(bArr, size.ColorUtilsCompanion, size.IsEnabledMessage, camera.getParameters().getPreviewFormat(), CameraManager.this.ArtificialStackFrames);
                if (CameraManager.this.ColorUtilsCompanion.facing == 1) {
                    sourceData.IsEnabledMessageCompanion = true;
                }
                previewCallback.FlutterError(sourceData);
            } catch (RuntimeException unused2) {
                String unused3 = CameraManager.WakelockPlusApiCompanionExternalSyntheticLambda1;
                previewCallback.IsEnabledMessage();
            }
        }
    }

    public CameraManager(Context context) {
        this.ToggleMessage = context;
    }

    public final boolean IsEnabledMessageCompanion() {
        int i = this.ArtificialStackFrames;
        if (i != -1) {
            return i % 180 != 0;
        }
        throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
    }

    void ColorUtils(boolean z) {
        Camera.Parameters parameters = this.IsEnabledMessageCompanion.getParameters();
        String str = this.WakelockPlusApiCompanioncodec2;
        if (str == null) {
            this.WakelockPlusApiCompanioncodec2 = parameters.flatten();
        } else {
            parameters.unflatten(str);
        }
        if (parameters == null) {
            return;
        }
        parameters.flatten();
        CameraConfigurationUtils.ColorUtils(parameters, this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError, z);
        if (!z) {
            CameraConfigurationUtils.IsEnabledMessageCompanion(parameters, false);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                CameraConfigurationUtils.ColorUtilsCompanion(parameters);
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion) {
                CameraConfigurationUtils.ColorUtils(parameters);
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessage) {
                CameraConfigurationUtils.ToggleMessage(parameters);
                CameraConfigurationUtils.FlutterError(parameters);
                CameraConfigurationUtils.IsEnabledMessage(parameters);
            }
        }
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new Size(previewSize.width, previewSize.height);
                arrayList.add(new Size(previewSize.width, previewSize.height));
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new Size(size.width, size.height));
            }
        }
        Size size2 = null;
        if (arrayList.size() == 0) {
            this.Messages_gKt = null;
        } else {
            DisplayConfiguration displayConfiguration = this.ToggleMessageCompanion;
            boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            Size size3 = displayConfiguration.ColorUtilsCompanion;
            if (size3 != null) {
                size2 = zIsEnabledMessageCompanion ? new Size(size3.IsEnabledMessage, size3.ColorUtilsCompanion) : size3;
            }
            Size sizeColorUtils = displayConfiguration.IsEnabledMessage.ColorUtils(arrayList, size2);
            this.Messages_gKt = sizeColorUtils;
            parameters.setPreviewSize(sizeColorUtils.ColorUtilsCompanion, this.Messages_gKt.IsEnabledMessage);
        }
        if (Build.DEVICE.equals("glass-1")) {
            CameraConfigurationUtils.IsEnabledMessageCompanion(parameters);
        }
        parameters.flatten();
        this.IsEnabledMessageCompanion.setParameters(parameters);
    }

    public final void FlutterError(boolean z) {
        if (this.IsEnabledMessageCompanion != null) {
            try {
                if (z != FlutterError()) {
                    AutoFocusManager autoFocusManager = this.IsEnabledMessage;
                    if (autoFocusManager != null) {
                        autoFocusManager.IsEnabledMessageCompanion();
                    }
                    Camera.Parameters parameters = this.IsEnabledMessageCompanion.getParameters();
                    CameraConfigurationUtils.IsEnabledMessageCompanion(parameters, z);
                    if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                        CameraConfigurationUtils.IsEnabledMessage(parameters, z);
                    }
                    this.IsEnabledMessageCompanion.setParameters(parameters);
                    AutoFocusManager autoFocusManager2 = this.IsEnabledMessage;
                    if (autoFocusManager2 != null) {
                        autoFocusManager2.IsEnabledMessage();
                    }
                }
            } catch (RuntimeException unused) {
            }
        }
    }

    private boolean FlutterError() {
        String flashMode;
        Camera.Parameters parameters = this.IsEnabledMessageCompanion.getParameters();
        if (parameters == null || (flashMode = parameters.getFlashMode()) == null) {
            return false;
        }
        return "on".equals(flashMode) || "torch".equals(flashMode);
    }
}
