package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
class CaptureSessionRepository {
    final Executor FlutterError;
    final Object ToggleMessage = new Object();
    final Set<SynchronizedCaptureSession> IsEnabledMessage = new LinkedHashSet();
    final Set<SynchronizedCaptureSession> ColorUtilsCompanion = new LinkedHashSet();
    final Set<SynchronizedCaptureSession> ColorUtils = new LinkedHashSet();
    final CameraDevice.StateCallback IsEnabledMessageCompanion = new AnonymousClass1();

    CaptureSessionRepository(Executor executor) {
        this.FlutterError = executor;
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.internal.CaptureSessionRepository$1, reason: invalid class name */
    class AnonymousClass1 extends CameraDevice.StateCallback {
        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }

        AnonymousClass1() {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            ColorUtils();
            FlutterError();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            FlutterError();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            ColorUtils();
            FlutterError();
        }

        private void ColorUtils() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (CaptureSessionRepository.this.ToggleMessage) {
                linkedHashSet.addAll(CaptureSessionRepository.this.ColorUtils);
                linkedHashSet.addAll(CaptureSessionRepository.this.IsEnabledMessage);
            }
            CaptureSessionRepository.this.FlutterError.execute(new Runnable() { // from class: androidx.camera.camera2.internal.CaptureSessionRepository$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CaptureSessionRepository.ColorUtilsCompanion(linkedHashSet);
                }
            });
        }

        private void FlutterError() {
            List<SynchronizedCaptureSession> listIsEnabledMessage;
            synchronized (CaptureSessionRepository.this.ToggleMessage) {
                listIsEnabledMessage = CaptureSessionRepository.this.IsEnabledMessage();
                CaptureSessionRepository.this.ColorUtils.clear();
                CaptureSessionRepository.this.IsEnabledMessage.clear();
                CaptureSessionRepository.this.ColorUtilsCompanion.clear();
            }
            Iterator<SynchronizedCaptureSession> it = listIsEnabledMessage.iterator();
            while (it.hasNext()) {
                it.next().IsEnabledMessageCompanion();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void ColorUtilsCompanion(Set<SynchronizedCaptureSession> set) {
        for (SynchronizedCaptureSession synchronizedCaptureSession : set) {
            synchronizedCaptureSession.FlutterError().WakelockPlusApiCompanion(synchronizedCaptureSession);
        }
    }

    final void IsEnabledMessageCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        SynchronizedCaptureSession next;
        Iterator<SynchronizedCaptureSession> it = IsEnabledMessage().iterator();
        while (it.hasNext() && (next = it.next()) != synchronizedCaptureSession) {
            next.IsEnabledMessageCompanion();
        }
    }

    final List<SynchronizedCaptureSession> ColorUtilsCompanion() {
        ArrayList arrayList;
        synchronized (this.ToggleMessage) {
            arrayList = new ArrayList(this.IsEnabledMessage);
        }
        return arrayList;
    }

    final List<SynchronizedCaptureSession> FlutterError() {
        ArrayList arrayList;
        synchronized (this.ToggleMessage) {
            arrayList = new ArrayList(this.ColorUtilsCompanion);
        }
        return arrayList;
    }

    final List<SynchronizedCaptureSession> IsEnabledMessageCompanion() {
        ArrayList arrayList;
        synchronized (this.ToggleMessage) {
            arrayList = new ArrayList(this.ColorUtils);
        }
        return arrayList;
    }

    final List<SynchronizedCaptureSession> IsEnabledMessage() {
        ArrayList arrayList;
        synchronized (this.ToggleMessage) {
            arrayList = new ArrayList();
            arrayList.addAll(ColorUtilsCompanion());
            arrayList.addAll(IsEnabledMessageCompanion());
        }
        return arrayList;
    }

    final void FlutterError(SynchronizedCaptureSession synchronizedCaptureSession) {
        IsEnabledMessageCompanion(synchronizedCaptureSession);
        synchronized (this.ToggleMessage) {
            this.ColorUtils.remove(synchronizedCaptureSession);
        }
    }
}
