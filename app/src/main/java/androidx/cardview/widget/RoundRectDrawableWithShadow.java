package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.cardview.R;

/* JADX INFO: loaded from: classes2.dex */
class RoundRectDrawableWithShadow extends Drawable {
    static RoundRectHelper IsEnabledMessage;
    private static final double WakelockPlusApi = Math.cos(Math.toRadians(45.0d));
    private Paint ArtificialStackFrames;
    ColorStateList ColorUtils;
    private float CoroutineDebuggingKt;
    float FlutterError;
    private final int ICustomTabsCallback;
    private final RectF Messages_gKt;
    float ToggleMessage;
    float ToggleMessageCompanion;
    final int WakelockPlusApiCompanion;
    private Paint WakelockPlusApiCompanionExternalSyntheticLambda0;
    private Path WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final int _BOUNDARY;
    boolean ColorUtilsCompanion = true;
    boolean IsEnabledMessageCompanion = true;
    private boolean WakelockPlusApiCompanioncodec2 = false;
    private Paint WakelockPlusApiCodec = new Paint(5);

    interface RoundRectHelper {
        void ColorUtilsCompanion(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    RoundRectDrawableWithShadow(Resources resources, ColorStateList colorStateList, float f, float f2, float f3) {
        this._BOUNDARY = resources.getColor(R.color.FlutterError);
        this.ICustomTabsCallback = resources.getColor(R.color.ColorUtilsCompanion);
        this.WakelockPlusApiCompanion = resources.getDimensionPixelSize(R.dimen.IsEnabledMessage);
        FlutterError(colorStateList);
        Paint paint = new Paint(5);
        this.ArtificialStackFrames = paint;
        paint.setStyle(Paint.Style.FILL);
        this.FlutterError = (int) (f + 0.5f);
        this.Messages_gKt = new RectF();
        Paint paint2 = new Paint(this.ArtificialStackFrames);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = paint2;
        paint2.setAntiAlias(false);
        FlutterError(f2, f3);
    }

    final void FlutterError(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.ColorUtils = colorStateList;
        this.WakelockPlusApiCodec.setColor(colorStateList.getColorForState(getState(), this.ColorUtils.getDefaultColor()));
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.WakelockPlusApiCodec.setAlpha(i);
        this.ArtificialStackFrames.setAlpha(i);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.ColorUtilsCompanion = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.ColorUtils;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.WakelockPlusApiCodec.getColor() == colorForState) {
            return false;
        }
        this.WakelockPlusApiCodec.setColor(colorForState);
        this.ColorUtilsCompanion = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.ColorUtils;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.WakelockPlusApiCodec.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        if (this.ColorUtilsCompanion) {
            Rect bounds = getBounds();
            float f = this.ToggleMessage * 1.5f;
            this.Messages_gKt.set(bounds.left + this.ToggleMessage, bounds.top + f, bounds.right - this.ToggleMessage, bounds.bottom - f);
            float f2 = this.FlutterError;
            float f3 = -f2;
            RectF rectF = new RectF(f3, f3, f2, f2);
            RectF rectF2 = new RectF(rectF);
            float f4 = -this.CoroutineDebuggingKt;
            rectF2.inset(f4, f4);
            Path path = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (path == null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Path();
            } else {
                path.reset();
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setFillType(Path.FillType.EVEN_ODD);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.moveTo(-this.FlutterError, 0.0f);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.rLineTo(-this.CoroutineDebuggingKt, 0.0f);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.arcTo(rectF2, 180.0f, 90.0f, false);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.arcTo(rectF, 270.0f, -90.0f, false);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.close();
            float f5 = this.FlutterError;
            float f6 = this.CoroutineDebuggingKt;
            Paint paint = this.ArtificialStackFrames;
            int i2 = this._BOUNDARY;
            paint.setShader(new RadialGradient(0.0f, 0.0f, f5 + f6, new int[]{i2, i2, this.ICustomTabsCallback}, new float[]{0.0f, f5 / (f6 + f5), 1.0f}, Shader.TileMode.CLAMP));
            Paint paint2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            float f7 = -this.FlutterError;
            float f8 = this.CoroutineDebuggingKt;
            int i3 = this._BOUNDARY;
            paint2.setShader(new LinearGradient(0.0f, f7 + f8, 0.0f, f7 - f8, new int[]{i3, i3, this.ICustomTabsCallback}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setAntiAlias(false);
            this.ColorUtilsCompanion = false;
        }
        canvas.translate(0.0f, this.ToggleMessageCompanion / 2.0f);
        float f9 = this.FlutterError;
        float f10 = (-f9) - this.CoroutineDebuggingKt;
        float f11 = f9 + this.WakelockPlusApiCompanion + (this.ToggleMessageCompanion / 2.0f);
        float f12 = f11 * 2.0f;
        boolean z = this.Messages_gKt.width() - f12 > 0.0f;
        boolean z2 = this.Messages_gKt.height() - f12 > 0.0f;
        int iSave = canvas.save();
        canvas.translate(this.Messages_gKt.left + f11, this.Messages_gKt.top + f11);
        canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ArtificialStackFrames);
        if (z) {
            i = iSave;
            canvas.drawRect(0.0f, f10, this.Messages_gKt.width() - f12, -this.FlutterError, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        } else {
            i = iSave;
        }
        canvas.restoreToCount(i);
        int iSave2 = canvas.save();
        canvas.translate(this.Messages_gKt.right - f11, this.Messages_gKt.bottom - f11);
        canvas.rotate(180.0f);
        canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ArtificialStackFrames);
        if (z) {
            canvas.drawRect(0.0f, f10, this.Messages_gKt.width() - f12, (-this.FlutterError) + this.CoroutineDebuggingKt, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        canvas.translate(this.Messages_gKt.left + f11, this.Messages_gKt.bottom - f11);
        canvas.rotate(270.0f);
        canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ArtificialStackFrames);
        if (z2) {
            canvas.drawRect(0.0f, f10, this.Messages_gKt.height() - f12, -this.FlutterError, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        canvas.translate(this.Messages_gKt.right - f11, this.Messages_gKt.top + f11);
        canvas.rotate(90.0f);
        canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ArtificialStackFrames);
        if (z2) {
            canvas.drawRect(0.0f, f10, this.Messages_gKt.height() - f12, -this.FlutterError, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        canvas.restoreToCount(iSave4);
        canvas.translate(0.0f, (-this.ToggleMessageCompanion) / 2.0f);
        IsEnabledMessage.ColorUtilsCompanion(canvas, this.Messages_gKt, this.FlutterError, this.WakelockPlusApiCodec);
    }

    final void FlutterError(float f, float f2) {
        if (f < 0.0f) {
            StringBuilder sb = new StringBuilder("Invalid shadow size ");
            sb.append(f);
            sb.append(". Must be >= 0");
            throw new IllegalArgumentException(sb.toString());
        }
        if (f2 < 0.0f) {
            StringBuilder sb2 = new StringBuilder("Invalid max shadow size ");
            sb2.append(f2);
            sb2.append(". Must be >= 0");
            throw new IllegalArgumentException(sb2.toString());
        }
        int i = (int) (f + 0.5f);
        if (i % 2 == 1) {
            i--;
        }
        float f3 = i;
        int i2 = (int) (f2 + 0.5f);
        if (i2 % 2 == 1) {
            i2--;
        }
        float f4 = i2;
        if (f3 > f4) {
            if (!this.WakelockPlusApiCompanioncodec2) {
                this.WakelockPlusApiCompanioncodec2 = true;
            }
            f3 = f4;
        }
        if (this.ToggleMessageCompanion == f3 && this.ToggleMessage == f4) {
            return;
        }
        this.ToggleMessageCompanion = f3;
        this.ToggleMessage = f4;
        this.CoroutineDebuggingKt = (int) ((f3 * 1.5f) + this.WakelockPlusApiCompanion + 0.5f);
        this.ColorUtilsCompanion = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        float f = this.ToggleMessage;
        float f2 = this.FlutterError;
        float f3 = f * 1.5f;
        if (this.IsEnabledMessageCompanion) {
            f3 = (float) (((double) f3) + ((1.0d - WakelockPlusApi) * ((double) f2)));
        }
        int iCeil = (int) Math.ceil(f3);
        float f4 = this.ToggleMessage;
        float f5 = this.FlutterError;
        if (this.IsEnabledMessageCompanion) {
            f4 = (float) (((double) f4) + ((1.0d - WakelockPlusApi) * ((double) f5)));
        }
        int iCeil2 = (int) Math.ceil(f4);
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    static float FlutterError(float f, float f2, boolean z) {
        float f3 = f * 1.5f;
        return z ? (float) (((double) f3) + ((1.0d - WakelockPlusApi) * ((double) f2))) : f3;
    }

    static float IsEnabledMessageCompanion(float f, float f2, boolean z) {
        return z ? (float) (((double) f) + ((1.0d - WakelockPlusApi) * ((double) f2))) : f;
    }
}
