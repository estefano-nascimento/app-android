package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.interop.CaptureRequestOptions;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.UseCaseConfig;

/* JADX INFO: loaded from: classes6.dex */
class Camera2CaptureOptionUnpacker implements CaptureConfig.OptionUnpacker {
    static final Camera2CaptureOptionUnpacker IsEnabledMessage = new Camera2CaptureOptionUnpacker();

    Camera2CaptureOptionUnpacker() {
    }

    @Override // androidx.camera.core.impl.CaptureConfig.OptionUnpacker
    public void ColorUtilsCompanion(UseCaseConfig<?> useCaseConfig, CaptureConfig.Builder builder) {
        CaptureConfig captureConfigFlutterError = useCaseConfig.FlutterError();
        Config configFlutterError = OptionsBundle.FlutterError();
        int i = CaptureConfig.ColorUtils().WakelockPlusApiCompanion;
        if (captureConfigFlutterError != null) {
            i = captureConfigFlutterError.WakelockPlusApiCompanion;
            builder.FlutterError(captureConfigFlutterError.ColorUtils);
            configFlutterError = captureConfigFlutterError.FlutterError;
        }
        builder.IsEnabledMessage = MutableOptionsBundle.ColorUtilsCompanion(configFlutterError);
        Camera2ImplConfig camera2ImplConfig = new Camera2ImplConfig(useCaseConfig);
        builder.FlutterError = ((Integer) camera2ImplConfig.ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.WakelockPlusApiCompanion, Integer.valueOf(i))).intValue();
        builder.IsEnabledMessageCompanion(CaptureCallbackContainer.FlutterError((CameraCaptureSession.CaptureCallback) camera2ImplConfig.ToggleMessage.IsEnabledMessageCompanion(Camera2ImplConfig.ColorUtils, Camera2CaptureCallbacks.IsEnabledMessage())));
        builder.IsEnabledMessageCompanion(new CaptureRequestOptions(OptionsBundle.ColorUtils(CaptureRequestOptions.Builder.FlutterError(camera2ImplConfig.ToggleMessage).IsEnabledMessageCompanion)));
    }
}
