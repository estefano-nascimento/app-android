package androidx.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes2.dex */
class ViewOverlayApi18 implements ViewOverlayImpl {
    private final ViewOverlay ColorUtilsCompanion;

    ViewOverlayApi18(View view) {
        this.ColorUtilsCompanion = view.getOverlay();
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void ColorUtils(Drawable drawable) {
        this.ColorUtilsCompanion.add(drawable);
    }

    @Override // androidx.transition.ViewOverlayImpl
    public void IsEnabledMessage(Drawable drawable) {
        this.ColorUtilsCompanion.remove(drawable);
    }
}
