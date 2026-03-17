package com.bumptech.glide.request.target;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public class FixedSizeDrawable extends Drawable {
    private Drawable ColorUtils;
    private final RectF ColorUtilsCompanion;
    private boolean FlutterError;
    private final Matrix IsEnabledMessage;
    private State IsEnabledMessageCompanion;
    private final RectF WakelockPlusApiCompanion;

    public FixedSizeDrawable(Drawable drawable, int i, int i2) {
        this(new State(drawable.getConstantState(), i, i2), drawable);
    }

    FixedSizeDrawable(State state, Drawable drawable) {
        this.IsEnabledMessageCompanion = (State) Preconditions.IsEnabledMessage(state);
        this.ColorUtils = (Drawable) Preconditions.IsEnabledMessage(drawable);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.IsEnabledMessage = new Matrix();
        this.WakelockPlusApiCompanion = new RectF(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        this.ColorUtilsCompanion = new RectF();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.ColorUtilsCompanion.set(i, i2, i3, i4);
        this.IsEnabledMessage.setRectToRect(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, Matrix.ScaleToFit.CENTER);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        super.setBounds(rect);
        this.ColorUtilsCompanion.set(rect);
        this.IsEnabledMessage.setRectToRect(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, Matrix.ScaleToFit.CENTER);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.ColorUtils.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return this.ColorUtils.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public void setDither(boolean z) {
        this.ColorUtils.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.ColorUtils.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.Callback getCallback() {
        return this.ColorUtils.getCallback();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.ColorUtils.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i, PorterDuff.Mode mode) {
        this.ColorUtils.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.ColorUtils.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.ColorUtils.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return this.ColorUtils.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.IsEnabledMessageCompanion.ColorUtils;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.IsEnabledMessageCompanion.IsEnabledMessage;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.ColorUtils.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.ColorUtils.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.ColorUtils.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        this.ColorUtils.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        super.unscheduleSelf(runnable);
        this.ColorUtils.unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        super.scheduleSelf(runnable, j);
        this.ColorUtils.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.concat(this.IsEnabledMessage);
        this.ColorUtils.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ColorUtils.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ColorUtils.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.ColorUtils.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.FlutterError && super.mutate() == this) {
            this.ColorUtils = this.ColorUtils.mutate();
            this.IsEnabledMessageCompanion = new State(this.IsEnabledMessageCompanion);
            this.FlutterError = true;
        }
        return this;
    }

    static final class State extends Drawable.ConstantState {
        final int ColorUtils;
        private final Drawable.ConstantState ColorUtilsCompanion;
        final int IsEnabledMessage;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        State(State state) {
            this(state.ColorUtilsCompanion, state.ColorUtils, state.IsEnabledMessage);
        }

        State(Drawable.ConstantState constantState, int i, int i2) {
            this.ColorUtilsCompanion = constantState;
            this.ColorUtils = i;
            this.IsEnabledMessage = i2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new FixedSizeDrawable(this, this.ColorUtilsCompanion.newDrawable());
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new FixedSizeDrawable(this, this.ColorUtilsCompanion.newDrawable(resources));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.IsEnabledMessageCompanion;
    }
}
