package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: classes4.dex */
public class Keyframe<T> {
    public T ColorUtils;
    public float ColorUtilsCompanion;
    private final LottieComposition FlutterError;
    public int IsEnabledMessage;
    public Float IsEnabledMessageCompanion;
    public final Interpolator Messages_gKt;
    public final T ToggleMessage;
    public PointF ToggleMessageCompanion;
    public final float WakelockPlusApi;
    public int WakelockPlusApiCodec;
    public PointF WakelockPlusApiCompanion;
    private float WakelockPlusApiCompanionExternalSyntheticLambda0;
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;
    public float WakelockPlusApiCompanioncodec2;

    public Keyframe(LottieComposition lottieComposition, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.WakelockPlusApiCompanioncodec2 = -3987645.8f;
        this.ColorUtilsCompanion = -3987645.8f;
        this.WakelockPlusApiCodec = 784923401;
        this.IsEnabledMessage = 784923401;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Float.MIN_VALUE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.MIN_VALUE;
        this.WakelockPlusApiCompanion = null;
        this.ToggleMessageCompanion = null;
        this.FlutterError = lottieComposition;
        this.ToggleMessage = t;
        this.ColorUtils = t2;
        this.Messages_gKt = interpolator;
        this.WakelockPlusApi = f;
        this.IsEnabledMessageCompanion = f2;
    }

    public Keyframe(T t) {
        this.WakelockPlusApiCompanioncodec2 = -3987645.8f;
        this.ColorUtilsCompanion = -3987645.8f;
        this.WakelockPlusApiCodec = 784923401;
        this.IsEnabledMessage = 784923401;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Float.MIN_VALUE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.MIN_VALUE;
        this.WakelockPlusApiCompanion = null;
        this.ToggleMessageCompanion = null;
        this.FlutterError = null;
        this.ToggleMessage = t;
        this.ColorUtils = t;
        this.Messages_gKt = null;
        this.WakelockPlusApi = Float.MIN_VALUE;
        this.IsEnabledMessageCompanion = Float.valueOf(Float.MAX_VALUE);
    }

    public final float ColorUtilsCompanion() {
        if (this.FlutterError == null) {
            return 1.0f;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == Float.MIN_VALUE) {
            if (this.IsEnabledMessageCompanion == null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1.0f;
            } else {
                float fColorUtils = ColorUtils();
                float fFloatValue = this.IsEnabledMessageCompanion.floatValue();
                float f = this.WakelockPlusApi;
                LottieComposition lottieComposition = this.FlutterError;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = fColorUtils + ((fFloatValue - f) / (lottieComposition.ColorUtilsCompanion - lottieComposition.WakelockPlusApiCompanioncodec2));
            }
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Keyframe{startValue=");
        sb.append(this.ToggleMessage);
        sb.append(", endValue=");
        sb.append(this.ColorUtils);
        sb.append(", startFrame=");
        sb.append(this.WakelockPlusApi);
        sb.append(", endFrame=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", interpolator=");
        sb.append(this.Messages_gKt);
        sb.append('}');
        return sb.toString();
    }

    public final float ColorUtils() {
        LottieComposition lottieComposition = this.FlutterError;
        if (lottieComposition == null) {
            return 0.0f;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == Float.MIN_VALUE) {
            float f = this.WakelockPlusApi - lottieComposition.WakelockPlusApiCompanioncodec2;
            LottieComposition lottieComposition2 = this.FlutterError;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f / (lottieComposition2.ColorUtilsCompanion - lottieComposition2.WakelockPlusApiCompanioncodec2);
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }
}
