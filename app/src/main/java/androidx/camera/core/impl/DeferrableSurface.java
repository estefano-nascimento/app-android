package androidx.camera.core.impl;

import android.util.Log;
import android.view.Surface;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DeferrableSurface {
    private CallbackToFutureAdapter.Completer<Void> ColorUtilsCompanion;
    public final ListenableFuture<Void> WakelockPlusApiCompanioncodec2;
    static final boolean ToggleMessageCompanion = Logger.FlutterError("DeferrableSurface");
    static final AtomicInteger Messages_gKt = new AtomicInteger(0);
    static final AtomicInteger WakelockPlusApiCompanion = new AtomicInteger(0);
    final Object ArtificialStackFrames = new Object();
    int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    boolean WakelockPlusApiCodec = false;

    protected abstract ListenableFuture<Surface> IsEnabledMessageCompanion();

    /* JADX INFO: loaded from: classes6.dex */
    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(String str) {
            super(str);
        }
    }

    public static final class SurfaceClosedException extends Exception {
        public DeferrableSurface ColorUtils;

        public SurfaceClosedException(String str, DeferrableSurface deferrableSurface) {
            super(str);
            this.ColorUtils = deferrableSurface;
        }
    }

    public DeferrableSurface() {
        ListenableFuture<Void> listenableFutureFlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.DeferrableSurface$$ExternalSyntheticLambda0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return this.ColorUtilsCompanion.ColorUtils(completer);
            }
        });
        this.WakelockPlusApiCompanioncodec2 = listenableFutureFlutterError;
        if (Logger.FlutterError("DeferrableSurface")) {
            WakelockPlusApiCompanion.incrementAndGet();
            Messages_gKt.get();
            if (!ToggleMessageCompanion && Logger.FlutterError("DeferrableSurface")) {
                Logger.ColorUtilsCompanion();
            }
            Logger.ColorUtilsCompanion();
            final String stackTraceString = Log.getStackTraceString(new Exception());
            listenableFutureFlutterError.addListener(new Runnable() { // from class: androidx.camera.core.impl.DeferrableSurface$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    DeferrableSurface deferrableSurface = this.IsEnabledMessageCompanion;
                    try {
                        deferrableSurface.WakelockPlusApiCompanioncodec2.get();
                        DeferrableSurface.WakelockPlusApiCompanion.decrementAndGet();
                        DeferrableSurface.Messages_gKt.get();
                        if (!DeferrableSurface.ToggleMessageCompanion && Logger.FlutterError("DeferrableSurface")) {
                            Logger.ColorUtilsCompanion();
                        }
                        Logger.ColorUtilsCompanion();
                    } catch (Exception e) {
                        Logger.FlutterError();
                        synchronized (deferrableSurface.ArtificialStackFrames) {
                            throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", deferrableSurface, Boolean.valueOf(deferrableSurface.WakelockPlusApiCodec), Integer.valueOf(deferrableSurface.WakelockPlusApiCompanionExternalSyntheticLambda1)), e);
                        }
                    }
                }
            }, CameraXExecutors.FlutterError());
        }
    }

    final /* synthetic */ Object ColorUtils(CallbackToFutureAdapter.Completer completer) throws Exception {
        synchronized (this.ArtificialStackFrames) {
            this.ColorUtilsCompanion = completer;
        }
        StringBuilder sb = new StringBuilder("DeferrableSurface-termination(");
        sb.append(this);
        sb.append(")");
        return sb.toString();
    }

    public final ListenableFuture<Surface> IsEnabledMessage() {
        synchronized (this.ArtificialStackFrames) {
            if (this.WakelockPlusApiCodec) {
                return Futures.ColorUtils(new SurfaceClosedException("DeferrableSurface already closed.", this));
            }
            return IsEnabledMessageCompanion();
        }
    }

    public final void WakelockPlusApiCompanion() throws SurfaceClosedException {
        synchronized (this.ArtificialStackFrames) {
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i == 0 && this.WakelockPlusApiCodec) {
                throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i + 1;
            if (Logger.FlutterError("DeferrableSurface")) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 1) {
                    WakelockPlusApiCompanion.get();
                    Messages_gKt.incrementAndGet();
                    if (!ToggleMessageCompanion && Logger.FlutterError("DeferrableSurface")) {
                        Logger.ColorUtilsCompanion();
                    }
                    Logger.ColorUtilsCompanion();
                }
                Logger.ColorUtilsCompanion();
            }
        }
    }

    public final void ColorUtils() {
        CallbackToFutureAdapter.Completer<Void> completer;
        synchronized (this.ArtificialStackFrames) {
            if (this.WakelockPlusApiCodec) {
                completer = null;
            } else {
                this.WakelockPlusApiCodec = true;
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
                    completer = this.ColorUtilsCompanion;
                    this.ColorUtilsCompanion = null;
                } else {
                    completer = null;
                }
                if (Logger.FlutterError("DeferrableSurface")) {
                    Logger.ColorUtilsCompanion();
                }
            }
        }
        if (completer != null) {
            completer.FlutterError((Void) null);
        }
    }

    public final void FlutterError() {
        CallbackToFutureAdapter.Completer<Void> completer;
        synchronized (this.ArtificialStackFrames) {
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i == 0) {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
            int i2 = i - 1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
            if (i2 == 0 && this.WakelockPlusApiCodec) {
                completer = this.ColorUtilsCompanion;
                this.ColorUtilsCompanion = null;
            } else {
                completer = null;
            }
            if (Logger.FlutterError("DeferrableSurface")) {
                Logger.ColorUtilsCompanion();
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
                    WakelockPlusApiCompanion.get();
                    Messages_gKt.decrementAndGet();
                    if (!ToggleMessageCompanion && Logger.FlutterError("DeferrableSurface")) {
                        Logger.ColorUtilsCompanion();
                    }
                    Logger.ColorUtilsCompanion();
                }
            }
        }
        if (completer != null) {
            completer.FlutterError((Void) null);
        }
    }
}
