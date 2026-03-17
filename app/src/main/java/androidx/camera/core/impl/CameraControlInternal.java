package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface CameraControlInternal extends CameraControl {
    public static final CameraControlInternal WakelockPlusApiCodec = new CameraControlInternal() { // from class: androidx.camera.core.impl.CameraControlInternal.1
        @Override // androidx.camera.core.impl.CameraControlInternal
        public final void FlutterError() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public final void FlutterError(boolean z, boolean z2) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public final void IsEnabledMessage(int i) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public final void IsEnabledMessage(List<CaptureConfig> list) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public final Config IsEnabledMessageCompanion() {
            return null;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public final void IsEnabledMessageCompanion(Config config) {
        }

        @Override // androidx.camera.core.CameraControl
        public final ListenableFuture<Void> ColorUtils(boolean z) {
            return Futures.ColorUtilsCompanion((Object) null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public final ListenableFuture<CameraCaptureResult> ToggleMessage() {
            return Futures.ColorUtilsCompanion(CameraCaptureResult.EmptyCameraCaptureResult.WakelockPlusApiCompanion());
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public final ListenableFuture<CameraCaptureResult> WakelockPlusApi() {
            return Futures.ColorUtilsCompanion(CameraCaptureResult.EmptyCameraCaptureResult.WakelockPlusApiCompanion());
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public final Rect WakelockPlusApiCompanion() {
            return new Rect();
        }

        @Override // androidx.camera.core.CameraControl
        public final ListenableFuture<FocusMeteringResult> ColorUtils(FocusMeteringAction focusMeteringAction) {
            return Futures.ColorUtilsCompanion(FocusMeteringResult.IsEnabledMessage());
        }

        @Override // androidx.camera.core.CameraControl
        public final ListenableFuture<Void> IsEnabledMessage(float f) {
            return Futures.ColorUtilsCompanion((Object) null);
        }
    };

    /* JADX INFO: loaded from: classes6.dex */
    public interface ControlUpdateCallback {
        void ColorUtils(SessionConfig sessionConfig);

        void FlutterError(List<CaptureConfig> list);
    }

    void FlutterError();

    void FlutterError(boolean z, boolean z2);

    void IsEnabledMessage(int i);

    void IsEnabledMessage(List<CaptureConfig> list);

    Config IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(Config config);

    ListenableFuture<CameraCaptureResult> ToggleMessage();

    ListenableFuture<CameraCaptureResult> WakelockPlusApi();

    Rect WakelockPlusApiCompanion();

    /* JADX INFO: loaded from: classes6.dex */
    public static final class CameraControlException extends Exception {
        private CameraCaptureFailure ColorUtils;

        public CameraControlException(CameraCaptureFailure cameraCaptureFailure) {
            this.ColorUtils = cameraCaptureFailure;
        }
    }
}
