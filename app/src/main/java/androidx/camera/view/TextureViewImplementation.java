package androidx.camera.view;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.Logger;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.view.PreviewViewImplementation;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
final class TextureViewImplementation extends PreviewViewImplementation {
    TextureView ArtificialStackFrames;
    SurfaceTexture ColorUtils;
    boolean FlutterError;
    ListenableFuture<SurfaceRequest.Result> Messages_gKt;
    SurfaceTexture ToggleMessage;
    SurfaceRequest ToggleMessageCompanion;
    AtomicReference<CallbackToFutureAdapter.Completer<Void>> WakelockPlusApi;
    PreviewViewImplementation.OnSurfaceNotInUseListener WakelockPlusApiCompanion;

    TextureViewImplementation(FrameLayout frameLayout, PreviewTransformation previewTransformation) {
        super(frameLayout, previewTransformation);
        this.FlutterError = false;
        this.WakelockPlusApi = new AtomicReference<>();
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final void IsEnabledMessageCompanion() {
        if (!this.FlutterError || this.ColorUtils == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.ArtificialStackFrames.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.ColorUtils;
        if (surfaceTexture != surfaceTexture2) {
            this.ArtificialStackFrames.setSurfaceTexture(surfaceTexture2);
            this.ColorUtils = null;
            this.FlutterError = false;
        }
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    public final void FlutterError() {
        Preconditions.IsEnabledMessage(this.IsEnabledMessage);
        Preconditions.IsEnabledMessage(this.ColorUtilsCompanion);
        TextureView textureView = new TextureView(this.IsEnabledMessage.getContext());
        this.ArtificialStackFrames = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.ColorUtilsCompanion.getWidth(), this.ColorUtilsCompanion.getHeight()));
        this.ArtificialStackFrames.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: androidx.camera.view.TextureViewImplementation.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                Logger.ColorUtilsCompanion();
                TextureViewImplementation.this.ToggleMessage = surfaceTexture;
                if (TextureViewImplementation.this.Messages_gKt != null) {
                    Preconditions.IsEnabledMessage(TextureViewImplementation.this.ToggleMessageCompanion);
                    SurfaceRequest surfaceRequest = TextureViewImplementation.this.ToggleMessageCompanion;
                    Logger.ColorUtilsCompanion();
                    TextureViewImplementation.this.ToggleMessageCompanion.IsEnabledMessageCompanion.ColorUtils();
                    return;
                }
                TextureViewImplementation.this.Messages_gKt();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                Logger.ColorUtilsCompanion();
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(final SurfaceTexture surfaceTexture) {
                TextureViewImplementation.this.ToggleMessage = null;
                if (TextureViewImplementation.this.Messages_gKt != null) {
                    Futures.ColorUtils(TextureViewImplementation.this.Messages_gKt, new FutureCallback<SurfaceRequest.Result>() { // from class: androidx.camera.view.TextureViewImplementation.1.1
                        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                        public final /* synthetic */ void IsEnabledMessageCompanion(SurfaceRequest.Result result) {
                            Preconditions.IsEnabledMessage(result.ColorUtilsCompanion() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                            Logger.ColorUtilsCompanion();
                            surfaceTexture.release();
                            if (TextureViewImplementation.this.ColorUtils != null) {
                                TextureViewImplementation.this.ColorUtils = null;
                            }
                        }

                        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                        public final void FlutterError(Throwable th) {
                            throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
                        }
                    }, ContextCompat.getMainExecutor(TextureViewImplementation.this.ArtificialStackFrames.getContext()));
                    TextureViewImplementation.this.ColorUtils = surfaceTexture;
                    return false;
                }
                Logger.ColorUtilsCompanion();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                CallbackToFutureAdapter.Completer<Void> andSet = TextureViewImplementation.this.WakelockPlusApi.getAndSet(null);
                if (andSet != null) {
                    andSet.FlutterError((Void) null);
                }
            }
        });
        this.IsEnabledMessage.removeAllViews();
        this.IsEnabledMessage.addView(this.ArtificialStackFrames);
    }

    final void Messages_gKt() {
        SurfaceTexture surfaceTexture;
        if (this.ColorUtilsCompanion == null || (surfaceTexture = this.ToggleMessage) == null || this.ToggleMessageCompanion == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(this.ColorUtilsCompanion.getWidth(), this.ColorUtilsCompanion.getHeight());
        final Surface surface = new Surface(this.ToggleMessage);
        final SurfaceRequest surfaceRequest = this.ToggleMessageCompanion;
        final ListenableFuture<SurfaceRequest.Result> listenableFutureFlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.view.TextureViewImplementation$$ExternalSyntheticLambda0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return this.IsEnabledMessage.IsEnabledMessage(surface, completer);
            }
        });
        this.Messages_gKt = listenableFutureFlutterError;
        listenableFutureFlutterError.addListener(new Runnable() { // from class: androidx.camera.view.TextureViewImplementation$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TextureViewImplementation textureViewImplementation = this.ColorUtils;
                Surface surface2 = surface;
                ListenableFuture<SurfaceRequest.Result> listenableFuture = listenableFutureFlutterError;
                SurfaceRequest surfaceRequest2 = surfaceRequest;
                Logger.ColorUtilsCompanion();
                PreviewViewImplementation.OnSurfaceNotInUseListener onSurfaceNotInUseListener = textureViewImplementation.WakelockPlusApiCompanion;
                if (onSurfaceNotInUseListener != null) {
                    onSurfaceNotInUseListener.ColorUtils();
                    textureViewImplementation.WakelockPlusApiCompanion = null;
                }
                surface2.release();
                if (textureViewImplementation.Messages_gKt == listenableFuture) {
                    textureViewImplementation.Messages_gKt = null;
                }
                if (textureViewImplementation.ToggleMessageCompanion == surfaceRequest2) {
                    textureViewImplementation.ToggleMessageCompanion = null;
                }
            }
        }, ContextCompat.getMainExecutor(this.ArtificialStackFrames.getContext()));
        IsEnabledMessage();
    }

    final /* synthetic */ Object IsEnabledMessage(Surface surface, final CallbackToFutureAdapter.Completer completer) throws Exception {
        Logger.ColorUtilsCompanion();
        SurfaceRequest surfaceRequest = this.ToggleMessageCompanion;
        Executor executorFlutterError = CameraXExecutors.FlutterError();
        Objects.requireNonNull(completer);
        surfaceRequest.IsEnabledMessageCompanion(surface, executorFlutterError, new Consumer() { // from class: androidx.camera.view.TextureViewImplementation$$ExternalSyntheticLambda3
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                completer.FlutterError((SurfaceRequest.Result) obj);
            }
        });
        StringBuilder sb = new StringBuilder("provideSurface[request=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(" surface=");
        sb.append(surface);
        sb.append("]");
        return sb.toString();
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final ListenableFuture<Void> WakelockPlusApiCompanion() {
        return CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.view.TextureViewImplementation$$ExternalSyntheticLambda2
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                this.ColorUtilsCompanion.WakelockPlusApi.set(completer);
                return "textureViewImpl_waitForNextFrame";
            }
        });
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final void IsEnabledMessage(final SurfaceRequest surfaceRequest, PreviewViewImplementation.OnSurfaceNotInUseListener onSurfaceNotInUseListener) {
        this.ColorUtilsCompanion = surfaceRequest.ColorUtils;
        this.WakelockPlusApiCompanion = onSurfaceNotInUseListener;
        FlutterError();
        SurfaceRequest surfaceRequest2 = this.ToggleMessageCompanion;
        if (surfaceRequest2 != null) {
            surfaceRequest2.Messages_gKt.FlutterError(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
        }
        this.ToggleMessageCompanion = surfaceRequest;
        Executor mainExecutor = ContextCompat.getMainExecutor(this.ArtificialStackFrames.getContext());
        Runnable runnable = new Runnable() { // from class: androidx.camera.view.TextureViewImplementation$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                TextureViewImplementation textureViewImplementation = this.ColorUtils;
                SurfaceRequest surfaceRequest3 = surfaceRequest;
                SurfaceRequest surfaceRequest4 = textureViewImplementation.ToggleMessageCompanion;
                if (surfaceRequest4 != null && surfaceRequest4 == surfaceRequest3) {
                    textureViewImplementation.ToggleMessageCompanion = null;
                    textureViewImplementation.Messages_gKt = null;
                }
                PreviewViewImplementation.OnSurfaceNotInUseListener onSurfaceNotInUseListener2 = textureViewImplementation.WakelockPlusApiCompanion;
                if (onSurfaceNotInUseListener2 != null) {
                    onSurfaceNotInUseListener2.ColorUtils();
                    textureViewImplementation.WakelockPlusApiCompanion = null;
                }
            }
        };
        ResolvableFuture<Void> resolvableFuture = surfaceRequest.ColorUtilsCompanion.IsEnabledMessage;
        if (resolvableFuture != null) {
            resolvableFuture.addListener(runnable, mainExecutor);
        }
        Messages_gKt();
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final void ColorUtils() {
        this.FlutterError = true;
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final View ColorUtilsCompanion() {
        return this.ArtificialStackFrames;
    }
}
