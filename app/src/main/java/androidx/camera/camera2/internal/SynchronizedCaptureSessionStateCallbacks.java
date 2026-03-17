package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.camera.camera2.internal.SynchronizedCaptureSession;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class SynchronizedCaptureSessionStateCallbacks extends SynchronizedCaptureSession.StateCallback {
    private final List<SynchronizedCaptureSession.StateCallback> IsEnabledMessage;

    static SynchronizedCaptureSession.StateCallback IsEnabledMessageCompanion(SynchronizedCaptureSession.StateCallback... stateCallbackArr) {
        return new SynchronizedCaptureSessionStateCallbacks(Arrays.asList(stateCallbackArr));
    }

    private SynchronizedCaptureSessionStateCallbacks(List<SynchronizedCaptureSession.StateCallback> list) {
        ArrayList arrayList = new ArrayList();
        this.IsEnabledMessage = arrayList;
        arrayList.addAll(list);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession, Surface surface) {
        Iterator<SynchronizedCaptureSession.StateCallback> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().ColorUtilsCompanion(synchronizedCaptureSession, surface);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void ColorUtils(SynchronizedCaptureSession synchronizedCaptureSession) {
        Iterator<SynchronizedCaptureSession.StateCallback> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().ColorUtils(synchronizedCaptureSession);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void FlutterError(SynchronizedCaptureSession synchronizedCaptureSession) {
        Iterator<SynchronizedCaptureSession.StateCallback> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().FlutterError(synchronizedCaptureSession);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void Messages_gKt(SynchronizedCaptureSession synchronizedCaptureSession) {
        Iterator<SynchronizedCaptureSession.StateCallback> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().Messages_gKt(synchronizedCaptureSession);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        Iterator<SynchronizedCaptureSession.StateCallback> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().ColorUtilsCompanion(synchronizedCaptureSession);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void IsEnabledMessage(SynchronizedCaptureSession synchronizedCaptureSession) {
        Iterator<SynchronizedCaptureSession.StateCallback> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessage(synchronizedCaptureSession);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void WakelockPlusApiCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        Iterator<SynchronizedCaptureSession.StateCallback> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().WakelockPlusApiCompanion(synchronizedCaptureSession);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    final void IsEnabledMessageCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        Iterator<SynchronizedCaptureSession.StateCallback> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(synchronizedCaptureSession);
        }
    }

    static class Adapter extends SynchronizedCaptureSession.StateCallback {
        private final CameraCaptureSession.StateCallback FlutterError;

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        final void IsEnabledMessageCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        private Adapter(CameraCaptureSession.StateCallback stateCallback) {
            this.FlutterError = stateCallback;
        }

        Adapter(List<CameraCaptureSession.StateCallback> list) {
            this(CameraCaptureSessionStateCallbacks.IsEnabledMessageCompanion(list));
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession, Surface surface) {
            this.FlutterError.onSurfacePrepared(synchronizedCaptureSession.WakelockPlusApi().IsEnabledMessage(), surface);
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void ColorUtils(SynchronizedCaptureSession synchronizedCaptureSession) {
            this.FlutterError.onReady(synchronizedCaptureSession.WakelockPlusApi().IsEnabledMessage());
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void FlutterError(SynchronizedCaptureSession synchronizedCaptureSession) {
            this.FlutterError.onActive(synchronizedCaptureSession.WakelockPlusApi().IsEnabledMessage());
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void Messages_gKt(SynchronizedCaptureSession synchronizedCaptureSession) {
            this.FlutterError.onCaptureQueueEmpty(synchronizedCaptureSession.WakelockPlusApi().IsEnabledMessage());
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
            this.FlutterError.onConfigured(synchronizedCaptureSession.WakelockPlusApi().IsEnabledMessage());
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void IsEnabledMessage(SynchronizedCaptureSession synchronizedCaptureSession) {
            this.FlutterError.onConfigureFailed(synchronizedCaptureSession.WakelockPlusApi().IsEnabledMessage());
        }

        @Override // androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
        public final void WakelockPlusApiCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
            this.FlutterError.onClosed(synchronizedCaptureSession.WakelockPlusApi().IsEnabledMessage());
        }
    }
}
