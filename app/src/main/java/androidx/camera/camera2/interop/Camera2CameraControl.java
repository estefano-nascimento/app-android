package androidx.camera.camera2.interop;

import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.Camera2CameraControlImpl$$ExternalSyntheticLambda5;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.OptionsBundle;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class Camera2CameraControl {
    final Camera2CameraControlImpl ColorUtils;
    CallbackToFutureAdapter.Completer<Void> FlutterError;
    public final Executor IsEnabledMessage;
    boolean ToggleMessageCompanion = false;
    boolean Messages_gKt = false;
    public final Object ToggleMessage = new Object();
    public Camera2ImplConfig.Builder ColorUtilsCompanion = new Camera2ImplConfig.Builder();
    public final Camera2CameraControlImpl.CaptureResultListener IsEnabledMessageCompanion = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.interop.Camera2CameraControl$$ExternalSyntheticLambda4
        /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
        @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean FlutterError(android.hardware.camera2.TotalCaptureResult r4) {
            /*
                r3 = this;
                androidx.camera.camera2.interop.Camera2CameraControl r0 = r3.ColorUtilsCompanion
                androidx.concurrent.futures.CallbackToFutureAdapter$Completer<java.lang.Void> r1 = r0.FlutterError
                r2 = 0
                if (r1 == 0) goto L32
                android.hardware.camera2.CaptureRequest r4 = r4.getRequest()
                java.lang.Object r4 = r4.getTag()
                boolean r1 = r4 instanceof androidx.camera.core.impl.TagBundle
                if (r1 == 0) goto L32
                androidx.camera.core.impl.TagBundle r4 = (androidx.camera.core.impl.TagBundle) r4
                java.lang.String r1 = "Camera2CameraControl"
                java.lang.Integer r4 = r4.IsEnabledMessage(r1)
                if (r4 == 0) goto L32
                androidx.concurrent.futures.CallbackToFutureAdapter$Completer<java.lang.Void> r1 = r0.FlutterError
                int r1 = r1.hashCode()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                boolean r4 = r4.equals(r1)
                if (r4 == 0) goto L32
                androidx.concurrent.futures.CallbackToFutureAdapter$Completer<java.lang.Void> r4 = r0.FlutterError
                r0.FlutterError = r2
                goto L33
            L32:
                r4 = r2
            L33:
                if (r4 == 0) goto L38
                r4.FlutterError(r2)
            L38:
                r4 = 0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.interop.Camera2CameraControl$$ExternalSyntheticLambda4.FlutterError(android.hardware.camera2.TotalCaptureResult):boolean");
        }
    };

    public Camera2CameraControl(Camera2CameraControlImpl camera2CameraControlImpl, Executor executor) {
        this.ColorUtils = camera2CameraControlImpl;
        this.IsEnabledMessage = executor;
    }

    public final Camera2ImplConfig IsEnabledMessage() {
        Camera2ImplConfig camera2ImplConfig;
        synchronized (this.ToggleMessage) {
            if (this.FlutterError != null) {
                this.ColorUtilsCompanion.ColorUtils.FlutterError(Camera2ImplConfig.IsEnabledMessageCompanion, Integer.valueOf(this.FlutterError.hashCode()));
            }
            camera2ImplConfig = new Camera2ImplConfig(OptionsBundle.ColorUtils(this.ColorUtilsCompanion.ColorUtils));
        }
        return camera2ImplConfig;
    }

    final void ColorUtilsCompanion(CallbackToFutureAdapter.Completer<Void> completer) {
        this.Messages_gKt = true;
        CallbackToFutureAdapter.Completer<Void> completer2 = this.FlutterError;
        if (completer2 == null) {
            completer2 = null;
        }
        this.FlutterError = completer;
        if (this.ToggleMessageCompanion) {
            Camera2CameraControlImpl camera2CameraControlImpl = this.ColorUtils;
            camera2CameraControlImpl.ColorUtils.execute(new Camera2CameraControlImpl$$ExternalSyntheticLambda5(camera2CameraControlImpl));
            this.Messages_gKt = false;
        }
        if (completer2 != null) {
            completer2.FlutterError(new CameraControl.OperationCanceledException("Camera2CameraControl was updated with new options."));
        }
    }
}
