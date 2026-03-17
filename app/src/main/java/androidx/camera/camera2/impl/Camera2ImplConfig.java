package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.interop.CaptureRequestOptions;
import androidx.camera.core.ExtendableBuilder;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;

/* JADX INFO: loaded from: classes6.dex */
public final class Camera2ImplConfig extends CaptureRequestOptions {
    public static final Config.Option<Integer> WakelockPlusApiCompanion = Config.Option.IsEnabledMessageCompanion("camera2.captureRequest.templateType", Integer.TYPE);
    public static final Config.Option<CameraDevice.StateCallback> IsEnabledMessage = Config.Option.IsEnabledMessageCompanion("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final Config.Option<CameraCaptureSession.StateCallback> FlutterError = Config.Option.IsEnabledMessageCompanion("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final Config.Option<CameraCaptureSession.CaptureCallback> ColorUtils = Config.Option.IsEnabledMessageCompanion("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final Config.Option<CameraEventCallbacks> ColorUtilsCompanion = Config.Option.IsEnabledMessageCompanion("camera2.cameraEvent.callback", CameraEventCallbacks.class);
    public static final Config.Option<Object> IsEnabledMessageCompanion = Config.Option.IsEnabledMessageCompanion("camera2.captureRequest.tag", Object.class);

    public static final class Extender<T> {
    }

    public Camera2ImplConfig(Config config) {
        super(config);
    }

    public static Config.Option<Object> ColorUtilsCompanion(CaptureRequest.Key<?> key) {
        StringBuilder sb = new StringBuilder("camera2.captureRequest.option.");
        sb.append(key.getName());
        return Config.Option.ColorUtilsCompanion(sb.toString(), Object.class, key);
    }

    public static final class Builder implements ExtendableBuilder<Camera2ImplConfig> {
        public final MutableOptionsBundle ColorUtils = MutableOptionsBundle.ColorUtils();

        @Override // androidx.camera.core.ExtendableBuilder
        public final MutableConfig IsEnabledMessage() {
            return this.ColorUtils;
        }
    }
}
