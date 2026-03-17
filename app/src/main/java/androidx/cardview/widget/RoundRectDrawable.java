package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
class RoundRectDrawable extends Drawable {
    float ColorUtils;
    float IsEnabledMessage;
    ColorStateList IsEnabledMessageCompanion;
    private PorterDuffColorFilter Messages_gKt;
    private final RectF ToggleMessage;
    private ColorStateList WakelockPlusApi;
    private final Rect WakelockPlusApiCompanion;
    boolean ColorUtilsCompanion = false;
    boolean FlutterError = true;
    private PorterDuff.Mode WakelockPlusApiCompanionExternalSyntheticLambda1 = PorterDuff.Mode.SRC_IN;
    private final Paint ToggleMessageCompanion = new Paint(5);

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    RoundRectDrawable(ColorStateList colorStateList, float f) {
        this.IsEnabledMessage = f;
        IsEnabledMessageCompanion(colorStateList);
        this.ToggleMessage = new RectF();
        this.WakelockPlusApiCompanion = new Rect();
    }

    final void IsEnabledMessageCompanion(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.IsEnabledMessageCompanion = colorStateList;
        this.ToggleMessageCompanion.setColor(colorStateList.getColorForState(getState(), this.IsEnabledMessageCompanion.getDefaultColor()));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z;
        Paint paint = this.ToggleMessageCompanion;
        if (this.Messages_gKt == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.Messages_gKt);
            z = true;
        }
        RectF rectF = this.ToggleMessage;
        float f = this.IsEnabledMessage;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    final void FlutterError(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.ToggleMessage.set(rect.left, rect.top, rect.right, rect.bottom);
        this.WakelockPlusApiCompanion.set(rect);
        if (this.ColorUtilsCompanion) {
            this.WakelockPlusApiCompanion.inset((int) Math.ceil(RoundRectDrawableWithShadow.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage, this.FlutterError)), (int) Math.ceil(RoundRectDrawableWithShadow.FlutterError(this.ColorUtils, this.IsEnabledMessage, this.FlutterError)));
            this.ToggleMessage.set(this.WakelockPlusApiCompanion);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        FlutterError(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.WakelockPlusApiCompanion, this.IsEnabledMessage);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ToggleMessageCompanion.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ToggleMessageCompanion.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.IsEnabledMessageCompanion;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z = colorForState != this.ToggleMessageCompanion.getColor();
        if (z) {
            this.ToggleMessageCompanion.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.WakelockPlusApi;
        if (colorStateList2 == null || (mode = this.WakelockPlusApiCompanionExternalSyntheticLambda1) == null) {
            return z;
        }
        this.Messages_gKt = (colorStateList2 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList2.getColorForState(getState(), 0), mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.WakelockPlusApi;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.IsEnabledMessageCompanion) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.WakelockPlusApi = colorStateList;
        PorterDuff.Mode mode = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.Messages_gKt = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mode;
        ColorStateList colorStateList = this.WakelockPlusApi;
        this.Messages_gKt = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        invalidateSelf();
    }
}
