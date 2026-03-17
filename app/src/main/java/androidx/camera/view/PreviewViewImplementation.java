package androidx.camera.view;

import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.SurfaceRequest;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes2.dex */
abstract class PreviewViewImplementation {
    private final PreviewTransformation ColorUtils;
    Size ColorUtilsCompanion;
    FrameLayout IsEnabledMessage;
    boolean IsEnabledMessageCompanion = false;

    /* JADX INFO: loaded from: classes6.dex */
    interface OnSurfaceNotInUseListener {
        void ColorUtils();
    }

    abstract void ColorUtils();

    abstract View ColorUtilsCompanion();

    abstract void FlutterError();

    abstract void IsEnabledMessage(SurfaceRequest surfaceRequest, OnSurfaceNotInUseListener onSurfaceNotInUseListener);

    abstract void IsEnabledMessageCompanion();

    abstract ListenableFuture<Void> WakelockPlusApiCompanion();

    PreviewViewImplementation(FrameLayout frameLayout, PreviewTransformation previewTransformation) {
        this.IsEnabledMessage = frameLayout;
        this.ColorUtils = previewTransformation;
    }

    final void ToggleMessageCompanion() {
        View viewColorUtilsCompanion = ColorUtilsCompanion();
        if (viewColorUtilsCompanion == null || !this.IsEnabledMessageCompanion) {
            return;
        }
        this.ColorUtils.IsEnabledMessageCompanion(new Size(this.IsEnabledMessage.getWidth(), this.IsEnabledMessage.getHeight()), this.IsEnabledMessage.getLayoutDirection(), viewColorUtilsCompanion);
    }

    final void IsEnabledMessage() {
        this.IsEnabledMessageCompanion = true;
        ToggleMessageCompanion();
    }
}
