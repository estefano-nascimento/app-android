package androidx.camera.core.impl;

import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.UseCase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface CameraInternal extends Camera, UseCase.StateChangeCallback {
    void ColorUtilsCompanion(Collection<UseCase> collection);

    void IsEnabledMessageCompanion(Collection<UseCase> collection);

    @Override // androidx.camera.core.Camera
    CameraInfo ToggleMessage();

    CameraControlInternal ToggleMessageCompanion();

    CameraInfoInternal WakelockPlusApi();

    Observable<State> WakelockPlusApiCompanion();

    ListenableFuture<Void> WakelockPlusApiCompanionExternalSyntheticLambda1();

    /* JADX INFO: loaded from: classes6.dex */
    public enum State {
        PENDING_OPEN(false),
        OPENING(true),
        OPEN(true),
        CLOSING(true),
        CLOSED(false),
        RELEASING(true),
        RELEASED(false);

        final boolean ToggleMessage;

        State(boolean z) {
            this.ToggleMessage = z;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.impl.CameraInternal$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        public static CameraControl ColorUtils(CameraInternal cameraInternal) {
            return cameraInternal.ToggleMessageCompanion();
        }

        public static CameraInfo FlutterError(CameraInternal cameraInternal) {
            return cameraInternal.WakelockPlusApi();
        }
    }
}
