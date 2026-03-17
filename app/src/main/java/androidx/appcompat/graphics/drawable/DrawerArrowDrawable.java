package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.appcompat.R;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class DrawerArrowDrawable extends Drawable {
    private static final float ColorUtils = (float) Math.toRadians(45.0d);
    public float ColorUtilsCompanion;
    public boolean FlutterError;
    private float IsEnabledMessage;
    private float IsEnabledMessageCompanion;
    private final Paint Messages_gKt;
    private float ToggleMessage;
    private int ToggleMessageCompanion;
    private float WakelockPlusApi;
    private float WakelockPlusApiCompanion;
    private final Path WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ArrowDirection {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public DrawerArrowDrawable(Context context) {
        Paint paint = new Paint();
        this.Messages_gKt = paint;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Path();
        this.FlutterError = false;
        this.ToggleMessageCompanion = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, R.styleable.MediaDescriptionCompatBuilder, R.attr.RemoteActionCompatParcelizer, R.style.ColorUtilsCompanion);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaMetadataCompat, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.RatingCompat1, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.WakelockPlusApi = (float) (((double) (dimension / 2.0f)) * Math.cos(ColorUtils));
            invalidateSelf();
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RatingCompatApi19Impl, true);
        if (this.WakelockPlusApiCompanioncodec2 != z) {
            this.WakelockPlusApiCompanioncodec2 = z;
            invalidateSelf();
        }
        float fRound = Math.round(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaMetadataCompatBuilder, 0.0f));
        if (fRound != this.ToggleMessage) {
            this.ToggleMessage = fRound;
            invalidateSelf();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RatingCompatStarStyle, 0);
        this.WakelockPlusApiCompanion = Math.round(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaDescriptionCompatApi21Impl, 0.0f));
        this.IsEnabledMessage = Math.round(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaDescriptionCompatApi23Impl, 0.0f));
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaMetadataCompat1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = this.ToggleMessageCompanion;
        boolean z = false;
        if (i != 0 && (i == 1 || (i == 3 ? DrawableCompat.IsEnabledMessage(this) == 0 : DrawableCompat.IsEnabledMessage(this) == 1))) {
            z = true;
        }
        float f = this.IsEnabledMessage;
        float fSqrt = (float) Math.sqrt(f * f * 2.0f);
        float f2 = this.WakelockPlusApiCompanion;
        float f3 = this.ColorUtilsCompanion;
        float f4 = ((fSqrt - f2) * f3) + f2;
        float f5 = f2 + ((this.IsEnabledMessageCompanion - f2) * f3);
        float fRound = Math.round(((this.WakelockPlusApi - 0.0f) * f3) + 0.0f);
        float f6 = ColorUtils;
        float f7 = this.ColorUtilsCompanion;
        float f8 = ((f6 - 0.0f) * f7) + 0.0f;
        float f9 = z ? 0.0f : -180.0f;
        float f10 = f9 + (((z ? 180.0f : 0.0f) - f9) * f7);
        double d = f4;
        boolean z2 = z;
        double d2 = f8;
        float fRound2 = Math.round(Math.cos(d2) * d);
        float fRound3 = Math.round(d * Math.sin(d2));
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.rewind();
        float strokeWidth = this.ToggleMessage + this.Messages_gKt.getStrokeWidth();
        float f11 = strokeWidth + (((-this.WakelockPlusApi) - strokeWidth) * this.ColorUtilsCompanion);
        float f12 = (-f5) / 2.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.moveTo(f12 + fRound, 0.0f);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.rLineTo(f5 - (fRound * 2.0f), 0.0f);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.moveTo(f12, f11);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.rLineTo(fRound2, fRound3);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.moveTo(f12, -f11);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.rLineTo(fRound2, -fRound3);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.close();
        canvas.save();
        float strokeWidth2 = this.Messages_gKt.getStrokeWidth();
        float fHeight = bounds.height();
        canvas.translate(bounds.centerX(), ((((int) ((fHeight - (3.0f * strokeWidth2)) - (2.0f * r7))) / 4) * 2) + (strokeWidth2 * 1.5f) + this.ToggleMessage);
        if (this.WakelockPlusApiCompanioncodec2) {
            canvas.rotate(f10 * (this.FlutterError ^ z2 ? -1 : 1));
        } else if (z2) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.Messages_gKt);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.Messages_gKt.getAlpha()) {
            this.Messages_gKt.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.Messages_gKt.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f) {
        if (this.ColorUtilsCompanion != f) {
            this.ColorUtilsCompanion = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }
}
