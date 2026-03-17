package androidx.camera.view;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.Logger;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.view.PreviewViewImplementation;
import androidx.camera.view.SurfaceViewImplementation;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
final class SurfaceViewImplementation extends PreviewViewImplementation {
    PreviewViewImplementation.OnSurfaceNotInUseListener ColorUtils;
    final SurfaceRequestCallback FlutterError;
    SurfaceView Messages_gKt;

    @Override // androidx.camera.view.PreviewViewImplementation
    final void ColorUtils() {
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final void IsEnabledMessageCompanion() {
    }

    SurfaceViewImplementation(FrameLayout frameLayout, PreviewTransformation previewTransformation) {
        super(frameLayout, previewTransformation);
        this.FlutterError = new SurfaceRequestCallback();
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final void FlutterError() {
        Preconditions.IsEnabledMessage(this.IsEnabledMessage);
        Preconditions.IsEnabledMessage(this.ColorUtilsCompanion);
        SurfaceView surfaceView = new SurfaceView(this.IsEnabledMessage.getContext());
        this.Messages_gKt = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.ColorUtilsCompanion.getWidth(), this.ColorUtilsCompanion.getHeight()));
        this.IsEnabledMessage.removeAllViews();
        this.IsEnabledMessage.addView(this.Messages_gKt);
        this.Messages_gKt.getHolder().addCallback(this.FlutterError);
    }

    static /* synthetic */ void IsEnabledMessage(int i) {
        if (i == 0) {
            Logger.ColorUtilsCompanion();
        } else {
            Logger.FlutterError();
        }
    }

    class SurfaceRequestCallback implements SurfaceHolder.Callback {
        SurfaceRequest ColorUtils;
        boolean ColorUtilsCompanion = false;
        Size IsEnabledMessage;
        private Size IsEnabledMessageCompanion;

        SurfaceRequestCallback() {
        }

        final boolean ColorUtils() {
            Surface surface = SurfaceViewImplementation.this.Messages_gKt.getHolder().getSurface();
            if (!ColorUtilsCompanion()) {
                return false;
            }
            Logger.ColorUtilsCompanion();
            this.ColorUtils.IsEnabledMessageCompanion(surface, ContextCompat.getMainExecutor(SurfaceViewImplementation.this.Messages_gKt.getContext()), new Consumer() { // from class: androidx.camera.view.SurfaceViewImplementation$SurfaceRequestCallback$$ExternalSyntheticLambda0
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    SurfaceViewImplementation.SurfaceRequestCallback surfaceRequestCallback = this.IsEnabledMessageCompanion;
                    Logger.ColorUtilsCompanion();
                    SurfaceViewImplementation surfaceViewImplementation = SurfaceViewImplementation.this;
                    PreviewViewImplementation.OnSurfaceNotInUseListener onSurfaceNotInUseListener = surfaceViewImplementation.ColorUtils;
                    if (onSurfaceNotInUseListener != null) {
                        onSurfaceNotInUseListener.ColorUtils();
                        surfaceViewImplementation.ColorUtils = null;
                    }
                }
            });
            this.ColorUtilsCompanion = true;
            SurfaceViewImplementation surfaceViewImplementation = SurfaceViewImplementation.this;
            surfaceViewImplementation.IsEnabledMessageCompanion = true;
            surfaceViewImplementation.ToggleMessageCompanion();
            return true;
        }

        private boolean ColorUtilsCompanion() {
            Size size;
            return (this.ColorUtilsCompanion || this.ColorUtils == null || (size = this.IsEnabledMessage) == null || !size.equals(this.IsEnabledMessageCompanion)) ? false : true;
        }

        final void IsEnabledMessageCompanion() {
            if (this.ColorUtils != null) {
                Logger.ColorUtilsCompanion();
                this.ColorUtils.Messages_gKt.FlutterError(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Logger.ColorUtilsCompanion();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            Logger.ColorUtilsCompanion();
            this.IsEnabledMessageCompanion = new Size(i2, i3);
            ColorUtils();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Logger.ColorUtilsCompanion();
            if (this.ColorUtilsCompanion) {
                if (this.ColorUtils != null) {
                    Logger.ColorUtilsCompanion();
                    this.ColorUtils.IsEnabledMessageCompanion.ColorUtils();
                }
            } else {
                IsEnabledMessageCompanion();
            }
            this.ColorUtilsCompanion = false;
            this.ColorUtils = null;
            this.IsEnabledMessageCompanion = null;
            this.IsEnabledMessage = null;
        }
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final ListenableFuture<Void> WakelockPlusApiCompanion() {
        return Futures.ColorUtilsCompanion((Object) null);
    }

    static class Api24Impl {
        private Api24Impl() {
        }
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final void IsEnabledMessage(final SurfaceRequest surfaceRequest, PreviewViewImplementation.OnSurfaceNotInUseListener onSurfaceNotInUseListener) {
        this.ColorUtilsCompanion = surfaceRequest.ColorUtils;
        this.ColorUtils = onSurfaceNotInUseListener;
        FlutterError();
        Executor mainExecutor = ContextCompat.getMainExecutor(this.Messages_gKt.getContext());
        Runnable runnable = new Runnable() { // from class: androidx.camera.view.SurfaceViewImplementation$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SurfaceViewImplementation surfaceViewImplementation = this.ColorUtils;
                PreviewViewImplementation.OnSurfaceNotInUseListener onSurfaceNotInUseListener2 = surfaceViewImplementation.ColorUtils;
                if (onSurfaceNotInUseListener2 != null) {
                    onSurfaceNotInUseListener2.ColorUtils();
                    surfaceViewImplementation.ColorUtils = null;
                }
            }
        };
        ResolvableFuture<Void> resolvableFuture = surfaceRequest.ColorUtilsCompanion.IsEnabledMessage;
        if (resolvableFuture != null) {
            resolvableFuture.addListener(runnable, mainExecutor);
        }
        this.Messages_gKt.post(new Runnable() { // from class: androidx.camera.view.SurfaceViewImplementation$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SurfaceViewImplementation surfaceViewImplementation = this.IsEnabledMessageCompanion;
                SurfaceRequest surfaceRequest2 = surfaceRequest;
                SurfaceViewImplementation.SurfaceRequestCallback surfaceRequestCallback = surfaceViewImplementation.FlutterError;
                surfaceRequestCallback.IsEnabledMessageCompanion();
                surfaceRequestCallback.ColorUtils = surfaceRequest2;
                Size size = surfaceRequest2.ColorUtils;
                surfaceRequestCallback.IsEnabledMessage = size;
                surfaceRequestCallback.ColorUtilsCompanion = false;
                if (surfaceRequestCallback.ColorUtils()) {
                    return;
                }
                Logger.ColorUtilsCompanion();
                SurfaceViewImplementation.this.Messages_gKt.getHolder().setFixedSize(size.getWidth(), size.getHeight());
            }
        });
    }

    @Override // androidx.camera.view.PreviewViewImplementation
    final View ColorUtilsCompanion() {
        return this.Messages_gKt;
    }
}
