package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
class SynchronizedCaptureSessionImpl extends SynchronizedCaptureSessionBaseImpl {
    private List<DeferrableSurface> ArtificialStackFrames;
    private final Object ICustomTabsCallback;
    ListenableFuture<Void> Messages_gKt;
    private boolean WakelockPlusApiCodec;
    CallbackToFutureAdapter.Completer<Void> WakelockPlusApiCompanion;
    private final CameraCaptureSession.CaptureCallback WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Set<String> WakelockPlusApiCompanionExternalSyntheticLambda1;
    ListenableFuture<List<Surface>> WakelockPlusApiCompanioncodec2;
    private final ListenableFuture<Void> _BOUNDARY;

    SynchronizedCaptureSessionImpl(Set<String> set, CaptureSessionRepository captureSessionRepository, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(captureSessionRepository, executor, scheduledExecutorService, handler);
        this.ICustomTabsCallback = new Object();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new CameraCaptureSession.CaptureCallback() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionImpl.1
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
                if (SynchronizedCaptureSessionImpl.this.WakelockPlusApiCompanion != null) {
                    SynchronizedCaptureSessionImpl.this.WakelockPlusApiCompanion.FlutterError((Void) null);
                    SynchronizedCaptureSessionImpl.this.WakelockPlusApiCompanion = null;
                }
            }

            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
                if (SynchronizedCaptureSessionImpl.this.WakelockPlusApiCompanion != null) {
                    CallbackToFutureAdapter.Completer<Void> completer = SynchronizedCaptureSessionImpl.this.WakelockPlusApiCompanion;
                    completer.IsEnabledMessageCompanion = true;
                    CallbackToFutureAdapter.SafeFuture<Void> safeFuture = completer.FlutterError;
                    if (safeFuture != null && safeFuture.IsEnabledMessageCompanion.cancel(true)) {
                        completer.ColorUtilsCompanion = null;
                        completer.FlutterError = null;
                        completer.IsEnabledMessage = null;
                    }
                    SynchronizedCaptureSessionImpl.this.WakelockPlusApiCompanion = null;
                }
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = set;
        if (set.contains("wait_for_request")) {
            this._BOUNDARY = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionImpl$$ExternalSyntheticLambda2
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                    SynchronizedCaptureSessionImpl synchronizedCaptureSessionImpl = this.IsEnabledMessageCompanion;
                    synchronizedCaptureSessionImpl.WakelockPlusApiCompanion = completer;
                    StringBuilder sb = new StringBuilder("StartStreamingFuture[session=");
                    sb.append(synchronizedCaptureSessionImpl);
                    sb.append("]");
                    return sb.toString();
                }
            });
        } else {
            this._BOUNDARY = Futures.ColorUtilsCompanion((Object) null);
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public final ListenableFuture<Void> IsEnabledMessageCompanion(final CameraDevice cameraDevice, final SessionConfigurationCompat sessionConfigurationCompat, final List<DeferrableSurface> list) {
        ListenableFuture<Void> listenableFutureColorUtils;
        synchronized (this.ICustomTabsCallback) {
            List<SynchronizedCaptureSession> listFlutterError = this.IsEnabledMessageCompanion.FlutterError();
            ArrayList arrayList = new ArrayList();
            Iterator<SynchronizedCaptureSession> it = listFlutterError.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().IsEnabledMessageCompanion("wait_for_request"));
            }
            FutureChain futureChain = (FutureChain) Futures.ColorUtils(FutureChain.IsEnabledMessageCompanion(Futures.FlutterError(arrayList)), new AsyncFunction() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionImpl$$ExternalSyntheticLambda1
                @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
                public final ListenableFuture IsEnabledMessage(Object obj) {
                    return this.ColorUtils.FlutterError(cameraDevice, sessionConfigurationCompat, list);
                }
            }, CameraXExecutors.FlutterError());
            this.Messages_gKt = futureChain;
            listenableFutureColorUtils = Futures.ColorUtils(futureChain);
        }
        return listenableFutureColorUtils;
    }

    final /* synthetic */ ListenableFuture FlutterError(CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat, List list) throws Exception {
        return super.IsEnabledMessageCompanion(cameraDevice, sessionConfigurationCompat, list);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final ListenableFuture<Void> IsEnabledMessageCompanion(String str) {
        str.hashCode();
        if (str.equals("wait_for_request")) {
            return Futures.ColorUtils(this._BOUNDARY);
        }
        return super.IsEnabledMessageCompanion(str);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public final ListenableFuture<List<Surface>> FlutterError(List<DeferrableSurface> list, long j) {
        ListenableFuture<List<Surface>> listenableFutureColorUtils;
        synchronized (this.ICustomTabsCallback) {
            this.ArtificialStackFrames = list;
            listenableFutureColorUtils = Futures.ColorUtils(super.FlutterError(list, j));
        }
        return listenableFutureColorUtils;
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSessionOpener.OpenerImpl
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        boolean zWakelockPlusApiCompanionExternalSyntheticLambda1;
        synchronized (this.ICustomTabsCallback) {
            if (WakelockPlusApiCompanion()) {
                ArtificialStackFrames();
            } else {
                ListenableFuture<Void> listenableFuture = this.Messages_gKt;
                if (listenableFuture != null) {
                    listenableFuture.cancel(true);
                }
                ListenableFuture<List<Surface>> listenableFuture2 = this.WakelockPlusApiCompanioncodec2;
                if (listenableFuture2 != null) {
                    listenableFuture2.cancel(true);
                }
            }
            zWakelockPlusApiCompanionExternalSyntheticLambda1 = super.WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
        return zWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final int ColorUtils(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        int iColorUtils;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains("wait_for_request")) {
            synchronized (this.ICustomTabsCallback) {
                this.WakelockPlusApiCodec = true;
                iColorUtils = super.ColorUtils(captureRequest, Camera2CaptureCallbacks.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0, captureCallback));
            }
            return iColorUtils;
        }
        return super.ColorUtils(captureRequest, captureCallback);
    }

    private void ArtificialStackFrames() {
        synchronized (this.ICustomTabsCallback) {
            if (this.ArtificialStackFrames != null) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains("deferrableSurface_close")) {
                    Iterator<DeferrableSurface> it = this.ArtificialStackFrames.iterator();
                    while (it.hasNext()) {
                        it.next().ColorUtils();
                    }
                    Logger.ColorUtilsCompanion();
                }
                return;
            }
            Logger.ColorUtilsCompanion();
        }
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void WakelockPlusApiCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        ArtificialStackFrames();
        Logger.ColorUtilsCompanion();
        super.WakelockPlusApiCompanion(synchronizedCaptureSession);
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession
    public final void ColorUtilsCompanion() {
        Logger.ColorUtilsCompanion();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains("wait_for_request")) {
            synchronized (this.ICustomTabsCallback) {
                if (!this.WakelockPlusApiCodec) {
                    this._BOUNDARY.cancel(true);
                }
            }
        }
        this._BOUNDARY.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.SynchronizedCaptureSessionImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.IsEnabledMessage.WakelockPlusApiCompanioncodec2();
            }
        }, this.IsEnabledMessage);
    }

    final /* synthetic */ void WakelockPlusApiCompanioncodec2() {
        Logger.ColorUtilsCompanion();
        super.ColorUtilsCompanion();
    }

    @Override // androidx.camera.camera2.internal.SynchronizedCaptureSessionBaseImpl, androidx.camera.camera2.internal.SynchronizedCaptureSession.StateCallback
    public final void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        SynchronizedCaptureSession next;
        SynchronizedCaptureSession next2;
        Logger.ColorUtilsCompanion();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains("force_close")) {
            LinkedHashSet<SynchronizedCaptureSession> linkedHashSet = new LinkedHashSet();
            Iterator<SynchronizedCaptureSession> it = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().iterator();
            while (it.hasNext() && (next2 = it.next()) != synchronizedCaptureSession) {
                linkedHashSet.add(next2);
            }
            for (SynchronizedCaptureSession synchronizedCaptureSession2 : linkedHashSet) {
                synchronizedCaptureSession2.FlutterError().IsEnabledMessage(synchronizedCaptureSession2);
            }
        }
        super.ColorUtilsCompanion(synchronizedCaptureSession);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.contains("force_close")) {
            LinkedHashSet<SynchronizedCaptureSession> linkedHashSet2 = new LinkedHashSet();
            Iterator<SynchronizedCaptureSession> it2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion().iterator();
            while (it2.hasNext() && (next = it2.next()) != synchronizedCaptureSession) {
                linkedHashSet2.add(next);
            }
            for (SynchronizedCaptureSession synchronizedCaptureSession3 : linkedHashSet2) {
                synchronizedCaptureSession3.FlutterError().WakelockPlusApiCompanion(synchronizedCaptureSession3);
            }
        }
    }
}
