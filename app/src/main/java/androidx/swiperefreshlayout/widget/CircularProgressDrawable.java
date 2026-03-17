package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.util.Preconditions;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {
    float ColorUtils;
    final Ring FlutterError;
    boolean IsEnabledMessageCompanion;
    private float Messages_gKt;
    private Animator ToggleMessage;
    private Resources WakelockPlusApi;
    private static final Interpolator ColorUtilsCompanion = new LinearInterpolator();
    private static final Interpolator WakelockPlusApiCompanion = new FastOutSlowInInterpolator();
    private static final int[] IsEnabledMessage = {-16777216};

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProgressDrawableSize {
    }

    private static int IsEnabledMessage(float f, int i, int i2) {
        return ((((i >> 24) & 255) + ((int) ((((i2 >> 24) & 255) - r0) * f))) << 24) | ((((i >> 16) & 255) + ((int) ((((i2 >> 16) & 255) - r1) * f))) << 16) | ((((i >> 8) & 255) + ((int) ((((i2 >> 8) & 255) - r2) * f))) << 8) | ((i & 255) + ((int) (f * ((i2 & 255) - r5))));
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public CircularProgressDrawable(Context context) {
        this.WakelockPlusApi = ((Context) Preconditions.IsEnabledMessage(context)).getResources();
        final Ring ring = new Ring();
        this.FlutterError = ring;
        ring.ToggleMessageCompanion = IsEnabledMessage;
        ring.WakelockPlusApiCompanion = 0;
        ring.ToggleMessage = ring.ToggleMessageCompanion[0];
        ring.ICustomTabsCallbackDefault = 2.5f;
        ring.WakelockPlusApiCodec.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CircularProgressDrawable.IsEnabledMessageCompanion(fFloatValue, ring);
                CircularProgressDrawable.this.FlutterError(fFloatValue, ring, false);
                CircularProgressDrawable.this.invalidateSelf();
            }
        });
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(ColorUtilsCompanion);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: androidx.swiperefreshlayout.widget.CircularProgressDrawable.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                CircularProgressDrawable.this.ColorUtils = 0.0f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                CircularProgressDrawable.this.FlutterError(1.0f, ring, true);
                Ring ring2 = ring;
                ring2.ICustomTabsCallback = ring2.CoroutineDebuggingKt;
                ring2._BOUNDARY = ring2.WakelockPlusApiCompanioncodec2;
                ring2._CREATION = ring2.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Ring ring3 = ring;
                int length = (ring3.WakelockPlusApiCompanion + 1) % ring3.ToggleMessageCompanion.length;
                ring3.WakelockPlusApiCompanion = length;
                ring3.ToggleMessage = ring3.ToggleMessageCompanion[length];
                if (CircularProgressDrawable.this.IsEnabledMessageCompanion) {
                    CircularProgressDrawable.this.IsEnabledMessageCompanion = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    Ring ring4 = ring;
                    if (ring4.ArtificialStackFrames) {
                        ring4.ArtificialStackFrames = false;
                        return;
                    }
                    return;
                }
                CircularProgressDrawable.this.ColorUtils += 1.0f;
            }
        });
        this.ToggleMessage = valueAnimatorOfFloat;
    }

    private void ColorUtils(float f, float f2, float f3, float f4) {
        Ring ring = this.FlutterError;
        float f5 = this.WakelockPlusApi.getDisplayMetrics().density;
        float f6 = f2 * f5;
        ring.ICustomTabsCallbackDefault = f6;
        ring.WakelockPlusApiCodec.setStrokeWidth(f6);
        ring.WakelockPlusApiCompanionExternalSyntheticLambda0 = f * f5;
        ring.WakelockPlusApiCompanion = 0;
        ring.ToggleMessage = ring.ToggleMessageCompanion[0];
        ring.WakelockPlusApi = (int) (f3 * f5);
        ring.ColorUtilsCompanion = (int) (f4 * f5);
    }

    public final void ColorUtils(int i) {
        if (i == 0) {
            ColorUtils(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            ColorUtils(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.Messages_gKt, bounds.exactCenterX(), bounds.exactCenterY());
        Ring ring = this.FlutterError;
        RectF rectF = ring.ICustomTabsService;
        float f = ring.WakelockPlusApiCompanionExternalSyntheticLambda0;
        float fMin = (ring.ICustomTabsCallbackDefault / 2.0f) + f;
        if (f <= 0.0f) {
            fMin = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((ring.WakelockPlusApi * ring.FlutterError) / 2.0f, ring.ICustomTabsCallbackDefault / 2.0f);
        }
        rectF.set(bounds.centerX() - fMin, bounds.centerY() - fMin, bounds.centerX() + fMin, bounds.centerY() + fMin);
        float f2 = ring.CoroutineDebuggingKt;
        float f3 = ring.WakelockPlusApiCompanionExternalSyntheticLambda1;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((ring.WakelockPlusApiCompanioncodec2 + f3) * 360.0f) - f4;
        ring.WakelockPlusApiCodec.setColor(ring.ToggleMessage);
        ring.WakelockPlusApiCodec.setAlpha(ring.IsEnabledMessageCompanion);
        float f6 = ring.ICustomTabsCallbackDefault / 2.0f;
        rectF.inset(f6, f6);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, ring.Messages_gKt);
        float f7 = -f6;
        rectF.inset(f7, f7);
        canvas.drawArc(rectF, f4, f5, false, ring.WakelockPlusApiCodec);
        if (ring.ArtificialStackFrames) {
            Path path = ring.ColorUtils;
            if (path == null) {
                Path path2 = new Path();
                ring.ColorUtils = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float fMin2 = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f8 = (ring.WakelockPlusApi * ring.FlutterError) / 2.0f;
            ring.ColorUtils.moveTo(0.0f, 0.0f);
            ring.ColorUtils.lineTo(ring.WakelockPlusApi * ring.FlutterError, 0.0f);
            Path path3 = ring.ColorUtils;
            float f9 = ring.WakelockPlusApi;
            float f10 = ring.FlutterError;
            path3.lineTo((f9 * f10) / 2.0f, ring.ColorUtilsCompanion * f10);
            ring.ColorUtils.offset((fMin2 + rectF.centerX()) - f8, rectF.centerY() + (ring.ICustomTabsCallbackDefault / 2.0f));
            ring.ColorUtils.close();
            ring.IsEnabledMessage.setColor(ring.ToggleMessage);
            ring.IsEnabledMessage.setAlpha(ring.IsEnabledMessageCompanion);
            canvas.save();
            canvas.rotate(f4 + f5, rectF.centerX(), rectF.centerY());
            canvas.drawPath(ring.ColorUtils, ring.IsEnabledMessage);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.FlutterError.WakelockPlusApiCodec.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.ToggleMessage.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.ToggleMessage.cancel();
        Ring ring = this.FlutterError;
        ring.ICustomTabsCallback = ring.CoroutineDebuggingKt;
        ring._BOUNDARY = ring.WakelockPlusApiCompanioncodec2;
        ring._CREATION = ring.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (this.FlutterError.WakelockPlusApiCompanioncodec2 != this.FlutterError.CoroutineDebuggingKt) {
            this.IsEnabledMessageCompanion = true;
            this.ToggleMessage.setDuration(666L);
            this.ToggleMessage.start();
            return;
        }
        Ring ring2 = this.FlutterError;
        ring2.WakelockPlusApiCompanion = 0;
        ring2.ToggleMessage = ring2.ToggleMessageCompanion[0];
        Ring ring3 = this.FlutterError;
        ring3.ICustomTabsCallback = 0.0f;
        ring3._BOUNDARY = 0.0f;
        ring3._CREATION = 0.0f;
        ring3.CoroutineDebuggingKt = 0.0f;
        ring3.WakelockPlusApiCompanioncodec2 = 0.0f;
        ring3.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
        this.ToggleMessage.setDuration(1332L);
        this.ToggleMessage.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.ToggleMessage.cancel();
        this.Messages_gKt = 0.0f;
        Ring ring = this.FlutterError;
        if (ring.ArtificialStackFrames) {
            ring.ArtificialStackFrames = false;
        }
        Ring ring2 = this.FlutterError;
        ring2.WakelockPlusApiCompanion = 0;
        ring2.ToggleMessage = ring2.ToggleMessageCompanion[0];
        Ring ring3 = this.FlutterError;
        ring3.ICustomTabsCallback = 0.0f;
        ring3._BOUNDARY = 0.0f;
        ring3._CREATION = 0.0f;
        ring3.CoroutineDebuggingKt = 0.0f;
        ring3.WakelockPlusApiCompanioncodec2 = 0.0f;
        ring3.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
        invalidateSelf();
    }

    static void IsEnabledMessageCompanion(float f, Ring ring) {
        if (f > 0.75f) {
            ring.ToggleMessage = IsEnabledMessage((f - 0.75f) / 0.25f, ring.ToggleMessageCompanion[ring.WakelockPlusApiCompanion], ring.ToggleMessageCompanion[(ring.WakelockPlusApiCompanion + 1) % ring.ToggleMessageCompanion.length]);
            return;
        }
        ring.ToggleMessage = ring.ToggleMessageCompanion[ring.WakelockPlusApiCompanion];
    }

    static class Ring {
        boolean ArtificialStackFrames;
        Path ColorUtils;
        int ColorUtilsCompanion;
        float CoroutineDebuggingKt;
        float FlutterError;
        float ICustomTabsCallback;
        float ICustomTabsCallbackDefault;
        final RectF ICustomTabsService = new RectF();
        final Paint IsEnabledMessage;
        int IsEnabledMessageCompanion;
        final Paint Messages_gKt;
        int ToggleMessage;
        int[] ToggleMessageCompanion;
        int WakelockPlusApi;
        final Paint WakelockPlusApiCodec;
        int WakelockPlusApiCompanion;
        float WakelockPlusApiCompanionExternalSyntheticLambda0;
        float WakelockPlusApiCompanionExternalSyntheticLambda1;
        float WakelockPlusApiCompanioncodec2;
        float _BOUNDARY;
        float _CREATION;

        Ring() {
            Paint paint = new Paint();
            this.WakelockPlusApiCodec = paint;
            Paint paint2 = new Paint();
            this.IsEnabledMessage = paint2;
            Paint paint3 = new Paint();
            this.Messages_gKt = paint3;
            this.CoroutineDebuggingKt = 0.0f;
            this.WakelockPlusApiCompanioncodec2 = 0.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0.0f;
            this.ICustomTabsCallbackDefault = 5.0f;
            this.FlutterError = 1.0f;
            this.IsEnabledMessageCompanion = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }
    }

    final void FlutterError(float f, Ring ring, boolean z) {
        float interpolation;
        float interpolation2;
        if (this.IsEnabledMessageCompanion) {
            IsEnabledMessageCompanion(f, ring);
            float fFloor = (float) (Math.floor(ring._CREATION / 0.8f) + 1.0d);
            ring.CoroutineDebuggingKt = ring.ICustomTabsCallback + (((ring._BOUNDARY - 0.01f) - ring.ICustomTabsCallback) * f);
            ring.WakelockPlusApiCompanioncodec2 = ring._BOUNDARY;
            ring.WakelockPlusApiCompanionExternalSyntheticLambda1 = ring._CREATION + ((fFloor - ring._CREATION) * f);
            return;
        }
        if (f != 1.0f || z) {
            float f2 = ring._CREATION;
            if (f < 0.5f) {
                interpolation = ring.ICustomTabsCallback;
                interpolation2 = (WakelockPlusApiCompanion.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f3 = ring.ICustomTabsCallback + 0.79f;
                interpolation = f3 - (((1.0f - WakelockPlusApiCompanion.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = f3;
            }
            float f4 = this.ColorUtils;
            ring.CoroutineDebuggingKt = interpolation;
            ring.WakelockPlusApiCompanioncodec2 = interpolation2;
            ring.WakelockPlusApiCompanionExternalSyntheticLambda1 = f2 + (0.20999998f * f);
            this.Messages_gKt = (f + f4) * 216.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.FlutterError.IsEnabledMessageCompanion;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.FlutterError.IsEnabledMessageCompanion = i;
        invalidateSelf();
    }
}
