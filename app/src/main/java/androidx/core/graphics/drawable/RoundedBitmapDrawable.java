package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RoundedBitmapDrawable extends Drawable {
    final Bitmap ColorUtils;
    private int FlutterError;
    private final BitmapShader IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private float WakelockPlusApi;
    private int WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanioncodec2;
    private int ToggleMessage = 119;
    private final Paint WakelockPlusApiCodec = new Paint(3);
    private final Matrix WakelockPlusApiCompanionExternalSyntheticLambda1 = new Matrix();
    final Rect IsEnabledMessage = new Rect();
    private final RectF ToggleMessageCompanion = new RectF();
    private boolean ColorUtilsCompanion = true;

    private static boolean ColorUtilsCompanion(float f) {
        return f > 0.05f;
    }

    private void IsEnabledMessageCompanion() {
        this.WakelockPlusApiCompanion = this.ColorUtils.getScaledWidth(this.WakelockPlusApiCompanioncodec2);
        this.FlutterError = this.ColorUtils.getScaledHeight(this.WakelockPlusApiCompanioncodec2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.WakelockPlusApiCodec.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.WakelockPlusApiCodec.setDither(z);
        invalidateSelf();
    }

    void ColorUtilsCompanion(int i, int i2, int i3, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    void IsEnabledMessage() {
        if (this.ColorUtilsCompanion) {
            if (this.Messages_gKt) {
                int iMin = Math.min(this.WakelockPlusApiCompanion, this.FlutterError);
                ColorUtilsCompanion(this.ToggleMessage, iMin, iMin, getBounds(), this.IsEnabledMessage);
                int iMin2 = Math.min(this.IsEnabledMessage.width(), this.IsEnabledMessage.height());
                this.IsEnabledMessage.inset(Math.max(0, (this.IsEnabledMessage.width() - iMin2) / 2), Math.max(0, (this.IsEnabledMessage.height() - iMin2) / 2));
                this.WakelockPlusApi = iMin2 * 0.5f;
            } else {
                ColorUtilsCompanion(this.ToggleMessage, this.WakelockPlusApiCompanion, this.FlutterError, getBounds(), this.IsEnabledMessage);
            }
            this.ToggleMessageCompanion.set(this.IsEnabledMessage);
            if (this.IsEnabledMessageCompanion != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTranslate(this.ToggleMessageCompanion.left, this.ToggleMessageCompanion.top);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.preScale(this.ToggleMessageCompanion.width() / this.ColorUtils.getWidth(), this.ToggleMessageCompanion.height() / this.ColorUtils.getHeight());
                this.IsEnabledMessageCompanion.setLocalMatrix(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                this.WakelockPlusApiCodec.setShader(this.IsEnabledMessageCompanion);
            }
            this.ColorUtilsCompanion = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.ColorUtils;
        if (bitmap == null) {
            return;
        }
        IsEnabledMessage();
        if (this.WakelockPlusApiCodec.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.IsEnabledMessage, this.WakelockPlusApiCodec);
            return;
        }
        RectF rectF = this.ToggleMessageCompanion;
        float f = this.WakelockPlusApi;
        canvas.drawRoundRect(rectF, f, f, this.WakelockPlusApiCodec);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.WakelockPlusApiCodec.getAlpha()) {
            this.WakelockPlusApiCodec.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.WakelockPlusApiCodec.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.WakelockPlusApiCodec.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.WakelockPlusApiCodec.getColorFilter();
    }

    public void IsEnabledMessageCompanion(boolean z) {
        this.Messages_gKt = z;
        this.ColorUtilsCompanion = true;
        if (z) {
            FlutterError();
            this.WakelockPlusApiCodec.setShader(this.IsEnabledMessageCompanion);
            invalidateSelf();
            return;
        }
        IsEnabledMessageCompanion(0.0f);
    }

    private void FlutterError() {
        this.WakelockPlusApi = Math.min(this.FlutterError, this.WakelockPlusApiCompanion) / 2;
    }

    public void IsEnabledMessageCompanion(float f) {
        if (this.WakelockPlusApi == f) {
            return;
        }
        this.Messages_gKt = false;
        if (ColorUtilsCompanion(f)) {
            this.WakelockPlusApiCodec.setShader(this.IsEnabledMessageCompanion);
        } else {
            this.WakelockPlusApiCodec.setShader(null);
        }
        this.WakelockPlusApi = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.Messages_gKt) {
            FlutterError();
        }
        this.ColorUtilsCompanion = true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.ToggleMessage != 119 || this.Messages_gKt || (bitmap = this.ColorUtils) == null || bitmap.hasAlpha() || this.WakelockPlusApiCodec.getAlpha() < 255 || ColorUtilsCompanion(this.WakelockPlusApi)) ? -3 : -1;
    }

    RoundedBitmapDrawable(Resources resources, Bitmap bitmap) {
        BitmapShader bitmapShader;
        this.WakelockPlusApiCompanioncodec2 = 160;
        if (resources != null) {
            this.WakelockPlusApiCompanioncodec2 = resources.getDisplayMetrics().densityDpi;
        }
        this.ColorUtils = bitmap;
        if (bitmap != null) {
            IsEnabledMessageCompanion();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.FlutterError = -1;
            this.WakelockPlusApiCompanion = -1;
            bitmapShader = null;
        }
        this.IsEnabledMessageCompanion = bitmapShader;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.FlutterError;
    }

    public float ColorUtilsCompanion() {
        return this.WakelockPlusApi;
    }
}
