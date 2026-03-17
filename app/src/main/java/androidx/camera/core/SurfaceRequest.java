package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class SurfaceRequest {
    public final Size ColorUtils;
    public final CallbackToFutureAdapter.Completer<Void> ColorUtilsCompanion;
    public final boolean FlutterError;
    public final CameraInternal IsEnabledMessage;
    public final DeferrableSurface IsEnabledMessageCompanion;
    public final CallbackToFutureAdapter.Completer<Surface> Messages_gKt;
    final ListenableFuture<Surface> ToggleMessage;
    public Executor ToggleMessageCompanion;
    public TransformationInfoListener WakelockPlusApi;
    public TransformationInfo WakelockPlusApiCompanion;
    private final ListenableFuture<Void> WakelockPlusApiCompanionExternalSyntheticLambda1;

    public interface TransformationInfoListener {
        void IsEnabledMessageCompanion(TransformationInfo transformationInfo);
    }

    public SurfaceRequest(Size size, CameraInternal cameraInternal, boolean z) {
        this.ColorUtils = size;
        this.IsEnabledMessage = cameraInternal;
        this.FlutterError = z;
        StringBuilder sb = new StringBuilder("SurfaceRequest[size: ");
        sb.append(size);
        sb.append(", id: ");
        sb.append(hashCode());
        sb.append("]");
        final String string = sb.toString();
        final AtomicReference atomicReference = new AtomicReference(null);
        final ListenableFuture listenableFutureFlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda2
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return SurfaceRequest.ColorUtils(atomicReference, string, completer);
            }
        });
        final CallbackToFutureAdapter.Completer<Void> completer = (CallbackToFutureAdapter.Completer) Preconditions.IsEnabledMessage((CallbackToFutureAdapter.Completer) atomicReference.get());
        this.ColorUtilsCompanion = completer;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        ListenableFuture<Void> listenableFutureFlutterError2 = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda3
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer2) {
                return SurfaceRequest.IsEnabledMessage(atomicReference2, string, completer2);
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = listenableFutureFlutterError2;
        Futures.ColorUtils(listenableFutureFlutterError2, new FutureCallback<Void>() { // from class: androidx.camera.core.SurfaceRequest.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
                Preconditions.ColorUtilsCompanion(completer.FlutterError((Object) null));
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                if (th instanceof RequestCancelledException) {
                    Preconditions.ColorUtilsCompanion(listenableFutureFlutterError.cancel(false));
                } else {
                    Preconditions.ColorUtilsCompanion(completer.FlutterError((Object) null));
                }
            }
        }, CameraXExecutors.FlutterError());
        final CallbackToFutureAdapter.Completer completer2 = (CallbackToFutureAdapter.Completer) Preconditions.IsEnabledMessage((CallbackToFutureAdapter.Completer) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        ListenableFuture<Surface> listenableFutureFlutterError3 = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda4
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer3) {
                return SurfaceRequest.ColorUtilsCompanion(atomicReference3, string, completer3);
            }
        });
        this.ToggleMessage = listenableFutureFlutterError3;
        this.Messages_gKt = (CallbackToFutureAdapter.Completer) Preconditions.IsEnabledMessage((CallbackToFutureAdapter.Completer) atomicReference3.get());
        DeferrableSurface deferrableSurface = new DeferrableSurface() { // from class: androidx.camera.core.SurfaceRequest.2
            @Override // androidx.camera.core.impl.DeferrableSurface
            public final ListenableFuture<Surface> IsEnabledMessageCompanion() {
                return SurfaceRequest.this.ToggleMessage;
            }
        };
        this.IsEnabledMessageCompanion = deferrableSurface;
        final ListenableFuture listenableFutureColorUtils = Futures.ColorUtils(deferrableSurface.WakelockPlusApiCompanioncodec2);
        Futures.ColorUtils(listenableFutureFlutterError3, new FutureCallback<Surface>() { // from class: androidx.camera.core.SurfaceRequest.3
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(Surface surface) {
                Futures.FlutterError(listenableFutureColorUtils, completer2);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                if (th instanceof CancellationException) {
                    CallbackToFutureAdapter.Completer completer3 = completer2;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    sb2.append(" cancelled.");
                    Preconditions.ColorUtilsCompanion(completer3.FlutterError((Throwable) new RequestCancelledException(sb2.toString(), th)));
                    return;
                }
                completer2.FlutterError((Object) null);
            }
        }, CameraXExecutors.FlutterError());
        listenableFutureColorUtils.addListener(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.ColorUtils.ToggleMessage.cancel(true);
            }
        }, CameraXExecutors.FlutterError());
    }

    static /* synthetic */ Object ColorUtils(AtomicReference atomicReference, String str, CallbackToFutureAdapter.Completer completer) throws Exception {
        atomicReference.set(completer);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-cancellation");
        return sb.toString();
    }

    static /* synthetic */ Object IsEnabledMessage(AtomicReference atomicReference, String str, CallbackToFutureAdapter.Completer completer) throws Exception {
        atomicReference.set(completer);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-status");
        return sb.toString();
    }

    static /* synthetic */ Object ColorUtilsCompanion(AtomicReference atomicReference, String str, CallbackToFutureAdapter.Completer completer) throws Exception {
        atomicReference.set(completer);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-Surface");
        return sb.toString();
    }

    public final void IsEnabledMessageCompanion(final Surface surface, Executor executor, final Consumer<Result> consumer) {
        if (this.Messages_gKt.FlutterError(surface) || this.ToggleMessage.isCancelled()) {
            Futures.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, new FutureCallback<Void>() { // from class: androidx.camera.core.SurfaceRequest.4
                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final /* synthetic */ void IsEnabledMessageCompanion(Void r3) {
                    consumer.accept(Result.IsEnabledMessage(0, surface));
                }

                @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                public final void FlutterError(Throwable th) {
                    StringBuilder sb = new StringBuilder("Camera surface session should only fail with request cancellation. Instead failed due to:\n");
                    sb.append(th);
                    Preconditions.IsEnabledMessage(th instanceof RequestCancelledException, sb.toString());
                    consumer.accept(Result.IsEnabledMessage(1, surface));
                }
            }, executor);
            return;
        }
        Preconditions.ColorUtilsCompanion(this.ToggleMessage.isDone());
        try {
            this.ToggleMessage.get();
            executor.execute(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    consumer.accept(SurfaceRequest.Result.IsEnabledMessage(3, surface));
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    consumer.accept(SurfaceRequest.Result.IsEnabledMessage(4, surface));
                }
            });
        }
    }

    static final class RequestCancelledException extends RuntimeException {
        RequestCancelledException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class Result {

        /* JADX INFO: loaded from: classes2.dex */
        @Retention(RetentionPolicy.SOURCE)
        public @interface ResultCode {
        }

        public abstract Surface ColorUtils();

        public abstract int ColorUtilsCompanion();

        static Result IsEnabledMessage(int i, Surface surface) {
            return new AutoValue_SurfaceRequest_Result(i, surface);
        }

        Result() {
        }
    }

    public static abstract class TransformationInfo {
        public abstract int ColorUtils();

        public abstract int IsEnabledMessage();

        public abstract Rect IsEnabledMessageCompanion();

        public static TransformationInfo IsEnabledMessageCompanion(Rect rect, int i, int i2) {
            return new AutoValue_SurfaceRequest_TransformationInfo(rect, i, i2);
        }

        TransformationInfo() {
        }
    }
}
