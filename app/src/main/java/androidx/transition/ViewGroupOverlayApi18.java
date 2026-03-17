package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: loaded from: classes2.dex */
class ViewGroupOverlayApi18 implements ViewGroupOverlayImpl {
    private final ViewGroupOverlay FlutterError;

    ViewGroupOverlayApi18(ViewGroup viewGroup) {
        this.FlutterError = viewGroup.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void ColorUtils(Drawable drawable) {
        this.FlutterError.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void IsEnabledMessage(Drawable drawable) {
        this.FlutterError.remove(drawable);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    public void ColorUtils(View view) {
        this.FlutterError.add(view);
    }

    @Override // androidx.transition.ViewGroupOverlayImpl
    public void FlutterError(View view) {
        this.FlutterError.remove(view);
    }
}
