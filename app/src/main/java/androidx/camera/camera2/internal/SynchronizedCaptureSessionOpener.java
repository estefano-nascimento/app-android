package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.SynchronizedCaptureSession;
import androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.impl.DeferrableSurface;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
final class SynchronizedCaptureSessionOpener {
    final OpenerImpl IsEnabledMessage;

    interface OpenerImpl {
        SessionConfigurationCompat FlutterError(int i, List<OutputConfigurationCompat> list, SynchronizedCaptureSession.StateCallback stateCallback);

        ListenableFuture<List<Surface>> FlutterError(List<DeferrableSurface> list, long j);

        ListenableFuture<Void> IsEnabledMessageCompanion(CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List<DeferrableSurface> list);

        Executor ToggleMessageCompanion();

        boolean WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface SynchronizedSessionFeature {
    }

    SynchronizedCaptureSessionOpener(OpenerImpl openerImpl) {
        this.IsEnabledMessage = openerImpl;
    }

    static class Builder {
        private final Executor ColorUtils;
        private final Set<String> ColorUtilsCompanion;
        private final Handler FlutterError;
        private final ScheduledExecutorService IsEnabledMessage;
        private final CaptureSessionRepository IsEnabledMessageCompanion;
        private final int ToggleMessageCompanion;

        Builder(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, CaptureSessionRepository captureSessionRepository, int i) {
            HashSet hashSet = new HashSet();
            this.ColorUtilsCompanion = hashSet;
            this.ColorUtils = executor;
            this.IsEnabledMessage = scheduledExecutorService;
            this.FlutterError = handler;
            this.IsEnabledMessageCompanion = captureSessionRepository;
            this.ToggleMessageCompanion = i;
            if (i == 2 || Build.VERSION.SDK_INT <= 23) {
                hashSet.add("deferrableSurface_close");
            }
            if (i == 2) {
                hashSet.add("wait_for_request");
            }
        }

        final SynchronizedCaptureSessionOpener IsEnabledMessage() {
            if (this.ColorUtilsCompanion.isEmpty()) {
                return new SynchronizedCaptureSessionOpener(new SynchronizedCaptureSessionBaseImpl(this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError));
            }
            return new SynchronizedCaptureSessionOpener(new SynchronizedCaptureSessionImpl(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError));
        }
    }
}
