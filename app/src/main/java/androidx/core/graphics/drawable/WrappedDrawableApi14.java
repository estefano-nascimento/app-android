package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
class WrappedDrawableApi14 extends Drawable implements Drawable.Callback, WrappedDrawable, TintAwareDrawable {
    static final PorterDuff.Mode IsEnabledMessage = PorterDuff.Mode.SRC_IN;
    private int ColorUtils;
    WrappedDrawableState ColorUtilsCompanion;
    private boolean FlutterError;
    Drawable IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private PorterDuff.Mode ToggleMessage;

    protected boolean FlutterError() {
        return true;
    }

    WrappedDrawableApi14(WrappedDrawableState wrappedDrawableState, Resources resources) {
        this.ColorUtilsCompanion = wrappedDrawableState;
        IsEnabledMessageCompanion(resources);
    }

    private void IsEnabledMessageCompanion(Resources resources) {
        WrappedDrawableState wrappedDrawableState = this.ColorUtilsCompanion;
        if (wrappedDrawableState == null || wrappedDrawableState.IsEnabledMessage == null) {
            return;
        }
        FlutterError(this.ColorUtilsCompanion.IsEnabledMessage.newDrawable(resources));
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.IsEnabledMessageCompanion.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.IsEnabledMessageCompanion.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.IsEnabledMessageCompanion;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.IsEnabledMessageCompanion.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        WrappedDrawableState wrappedDrawableState = this.ColorUtilsCompanion;
        return changingConfigurations | (wrappedDrawableState != null ? wrappedDrawableState.getChangingConfigurations() : 0) | this.IsEnabledMessageCompanion.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.IsEnabledMessageCompanion.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.IsEnabledMessageCompanion.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.IsEnabledMessageCompanion.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.IsEnabledMessageCompanion.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        WrappedDrawableState wrappedDrawableState;
        ColorStateList colorStateList = (!FlutterError() || (wrappedDrawableState = this.ColorUtilsCompanion) == null) ? null : wrappedDrawableState.FlutterError;
        return (colorStateList != null && colorStateList.isStateful()) || this.IsEnabledMessageCompanion.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return IsEnabledMessage(iArr) || this.IsEnabledMessageCompanion.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.IsEnabledMessageCompanion.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.IsEnabledMessageCompanion.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.IsEnabledMessageCompanion.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.IsEnabledMessageCompanion.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.IsEnabledMessageCompanion.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.IsEnabledMessageCompanion.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.IsEnabledMessageCompanion.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.IsEnabledMessageCompanion.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.IsEnabledMessageCompanion.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.IsEnabledMessageCompanion.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        DrawableCompat.FlutterError(this.IsEnabledMessageCompanion, z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return DrawableCompat.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return DrawableCompat.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return DrawableCompat.IsEnabledMessage(this.IsEnabledMessageCompanion);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.Messages_gKt && super.mutate() == this) {
            this.ColorUtilsCompanion = IsEnabledMessageCompanion();
            Drawable drawable = this.IsEnabledMessageCompanion;
            if (drawable != null) {
                drawable.mutate();
            }
            WrappedDrawableState wrappedDrawableState = this.ColorUtilsCompanion;
            if (wrappedDrawableState != null) {
                Drawable drawable2 = this.IsEnabledMessageCompanion;
                wrappedDrawableState.IsEnabledMessage = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.Messages_gKt = true;
        }
        return this;
    }

    private WrappedDrawableState IsEnabledMessageCompanion() {
        return new WrappedDrawableState(this.ColorUtilsCompanion);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        return this.IsEnabledMessageCompanion.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.ColorUtilsCompanion.FlutterError = colorStateList;
        IsEnabledMessage(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.ColorUtilsCompanion.ColorUtilsCompanion = mode;
        IsEnabledMessage(getState());
    }

    private boolean IsEnabledMessage(int[] iArr) {
        if (!FlutterError()) {
            return false;
        }
        ColorStateList colorStateList = this.ColorUtilsCompanion.FlutterError;
        PorterDuff.Mode mode = this.ColorUtilsCompanion.ColorUtilsCompanion;
        if (colorStateList != null && mode != null) {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.FlutterError || colorForState != this.ColorUtils || mode != this.ToggleMessage) {
                setColorFilter(colorForState, mode);
                this.ColorUtils = colorForState;
                this.ToggleMessage = mode;
                this.FlutterError = true;
                return true;
            }
        } else {
            this.FlutterError = false;
            clearColorFilter();
        }
        return false;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    public final void FlutterError(Drawable drawable) {
        Drawable drawable2 = this.IsEnabledMessageCompanion;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.IsEnabledMessageCompanion = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            WrappedDrawableState wrappedDrawableState = this.ColorUtilsCompanion;
            if (wrappedDrawableState != null) {
                wrappedDrawableState.IsEnabledMessage = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        WrappedDrawableState wrappedDrawableState = this.ColorUtilsCompanion;
        if (wrappedDrawableState == null || wrappedDrawableState.IsEnabledMessage == null) {
            return null;
        }
        this.ColorUtilsCompanion.ColorUtils = getChangingConfigurations();
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    public final Drawable IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
