package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.impl.CameraEventCallbacks;
import androidx.camera.camera2.interop.CaptureRequestOptions;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
final class Camera2SessionOptionUnpacker implements SessionConfig.OptionUnpacker {
    static final Camera2SessionOptionUnpacker FlutterError = new Camera2SessionOptionUnpacker();

    Camera2SessionOptionUnpacker() {
    }

    @Override // androidx.camera.core.impl.SessionConfig.OptionUnpacker
    public final void ColorUtils(UseCaseConfig<?> useCaseConfig, SessionConfig.Builder builder) {
        SessionConfig sessionConfigIsEnabledMessage = useCaseConfig.IsEnabledMessage();
        Config configFlutterError = OptionsBundle.FlutterError();
        int i = SessionConfig.FlutterError().IsEnabledMessage.WakelockPlusApiCompanion;
        if (sessionConfigIsEnabledMessage != null) {
            i = sessionConfigIsEnabledMessage.IsEnabledMessage.WakelockPlusApiCompanion;
            Iterator<CameraDevice.StateCallback> it = sessionConfigIsEnabledMessage.ColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                builder.IsEnabledMessageCompanion(it.next());
            }
            Iterator<CameraCaptureSession.StateCallback> it2 = sessionConfigIsEnabledMessage.IsEnabledMessageCompanion.iterator();
            while (it2.hasNext()) {
                builder.ColorUtils(it2.next());
            }
            builder.ColorUtilsCompanion.FlutterError(sessionConfigIsEnabledMessage.IsEnabledMessage.ColorUtils);
            configFlutterError = sessionConfigIsEnabledMessage.IsEnabledMessage.FlutterError;
        }
        builder.ColorUtilsCompanion.IsEnabledMessage = MutableOptionsBundle.ColorUtilsCompanion(configFlutterError);
        Camera2ImplConfig camera2ImplConfig = new Camera2ImplConfig(useCaseConfig);
        builder.ColorUtilsCompanion.FlutterError = ((Integer) camera2ImplConfig.ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.WakelockPlusApiCompanion, Integer.valueOf(i))).intValue();
        builder.IsEnabledMessageCompanion((CameraDevice.StateCallback) camera2ImplConfig.ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.IsEnabledMessage, CameraDeviceStateCallbacks.FlutterError()));
        builder.ColorUtils((CameraCaptureSession.StateCallback) camera2ImplConfig.ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.FlutterError, CameraCaptureSessionStateCallbacks.FlutterError()));
        CaptureCallbackContainer captureCallbackContainerFlutterError = CaptureCallbackContainer.FlutterError((CameraCaptureSession.CaptureCallback) camera2ImplConfig.ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.ColorUtils, Camera2CaptureCallbacks.IsEnabledMessage()));
        builder.ColorUtilsCompanion.IsEnabledMessageCompanion(captureCallbackContainerFlutterError);
        builder.FlutterError.add(captureCallbackContainerFlutterError);
        MutableOptionsBundle mutableOptionsBundleColorUtils = MutableOptionsBundle.ColorUtils();
        mutableOptionsBundleColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion, (CameraEventCallbacks) camera2ImplConfig.ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.ColorUtilsCompanion, CameraEventCallbacks.ColorUtils()));
        builder.ColorUtilsCompanion.IsEnabledMessageCompanion(mutableOptionsBundleColorUtils);
        builder.ColorUtilsCompanion.IsEnabledMessageCompanion(new CaptureRequestOptions(OptionsBundle.ColorUtils(CaptureRequestOptions.Builder.FlutterError(camera2ImplConfig.ToggleMessage).IsEnabledMessageCompanion)));
    }
}
