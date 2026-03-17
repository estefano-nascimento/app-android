package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import androidx.camera.camera2.interop.CaptureRequestOptions;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.OptionsBundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class Camera2CaptureRequestBuilder {
    private Camera2CaptureRequestBuilder() {
    }

    private static void IsEnabledMessageCompanion(CaptureRequest.Builder builder, Config config) {
        CaptureRequestOptions captureRequestOptions = new CaptureRequestOptions(OptionsBundle.ColorUtils(CaptureRequestOptions.Builder.FlutterError(config).IsEnabledMessageCompanion));
        for (Config.Option option : captureRequestOptions.Messages_gKt()) {
            try {
                builder.set((CaptureRequest.Key) option.FlutterError(), captureRequestOptions.FlutterError(option));
            } catch (IllegalArgumentException unused) {
                Logger.FlutterError();
            }
        }
    }

    public static CaptureRequest IsEnabledMessageCompanion(CaptureConfig captureConfig, CameraDevice cameraDevice, Map<DeferrableSurface, Surface> map) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(captureConfig.ColorUtilsCompanion);
        ArrayList arrayList = new ArrayList();
        Iterator it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            Surface surface = map.get((DeferrableSurface) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(captureConfig.WakelockPlusApiCompanion);
        IsEnabledMessageCompanion(builderCreateCaptureRequest, captureConfig.FlutterError);
        if (captureConfig.FlutterError.ColorUtils(CaptureConfig.IsEnabledMessage)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) captureConfig.FlutterError.FlutterError(CaptureConfig.IsEnabledMessage));
        }
        if (captureConfig.FlutterError.ColorUtils(CaptureConfig.IsEnabledMessageCompanion)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) captureConfig.FlutterError.FlutterError(CaptureConfig.IsEnabledMessageCompanion)).byteValue()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builderCreateCaptureRequest.addTarget((Surface) it2.next());
        }
        builderCreateCaptureRequest.setTag(captureConfig.Messages_gKt);
        return builderCreateCaptureRequest.build();
    }

    public static CaptureRequest IsEnabledMessage(CaptureConfig captureConfig, CameraDevice cameraDevice) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(captureConfig.WakelockPlusApiCompanion);
        IsEnabledMessageCompanion(builderCreateCaptureRequest, captureConfig.FlutterError);
        return builderCreateCaptureRequest.build();
    }
}
