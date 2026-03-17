package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
class WrappedDrawableApi21 extends WrappedDrawableApi14 {
    private static Method ColorUtils;

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14
    protected boolean FlutterError() {
        return false;
    }

    WrappedDrawableApi21(WrappedDrawableState wrappedDrawableState, Resources resources) {
        super(wrappedDrawableState, resources);
        ColorUtilsCompanion();
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        this.IsEnabledMessageCompanion.setHotspot(f, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.IsEnabledMessageCompanion.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.IsEnabledMessageCompanion.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.IsEnabledMessageCompanion.getDirtyBounds();
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (FlutterError()) {
            super.setTintList(colorStateList);
        } else {
            this.IsEnabledMessageCompanion.setTintList(colorStateList);
        }
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable
    public void setTint(int i) {
        if (FlutterError()) {
            super.setTint(i);
        } else {
            this.IsEnabledMessageCompanion.setTint(i);
        }
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (FlutterError()) {
            super.setTintMode(mode);
        } else {
            this.IsEnabledMessageCompanion.setTintMode(mode);
        }
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawableApi14, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        if (this.IsEnabledMessageCompanion != null && (method = ColorUtils) != null) {
            try {
                return ((Boolean) method.invoke(this.IsEnabledMessageCompanion, new Object[0])).booleanValue();
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private void ColorUtilsCompanion() {
        if (ColorUtils == null) {
            try {
                ColorUtils = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception unused) {
            }
        }
    }
}
