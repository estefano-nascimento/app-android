package com.airbnb.lottie.animation.keyframe;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class TransformKeyframeAnimation {
    private final Matrix ArtificialStackFrames;
    public BaseKeyframeAnimation<?, PointF> ColorUtils;
    public BaseKeyframeAnimation<Integer, Integer> ColorUtilsCompanion;
    public BaseKeyframeAnimation<Float, Float> FlutterError;
    public BaseKeyframeAnimation<PointF, PointF> IsEnabledMessage;
    public BaseKeyframeAnimation<?, Float> IsEnabledMessageCompanion;
    public FloatKeyframeAnimation Messages_gKt;
    public BaseKeyframeAnimation<ScaleXY, ScaleXY> ToggleMessage;
    private final Matrix ToggleMessageCompanion = new Matrix();
    public BaseKeyframeAnimation<?, Float> WakelockPlusApi;
    private final float[] WakelockPlusApiCodec;
    public FloatKeyframeAnimation WakelockPlusApiCompanion;
    private final Matrix WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Matrix WakelockPlusApiCompanioncodec2;

    public TransformKeyframeAnimation(AnimatableTransform animatableTransform) {
        this.IsEnabledMessage = animatableTransform.getAnchorPoint() == null ? null : animatableTransform.getAnchorPoint().createAnimation();
        this.ColorUtils = animatableTransform.getPosition() == null ? null : animatableTransform.getPosition().createAnimation();
        this.ToggleMessage = animatableTransform.getScale() == null ? null : animatableTransform.getScale().createAnimation();
        this.FlutterError = animatableTransform.getRotation() == null ? null : animatableTransform.getRotation().createAnimation();
        FloatKeyframeAnimation floatKeyframeAnimation = animatableTransform.getSkew() == null ? null : (FloatKeyframeAnimation) animatableTransform.getSkew().createAnimation();
        this.Messages_gKt = floatKeyframeAnimation;
        if (floatKeyframeAnimation != null) {
            this.ArtificialStackFrames = new Matrix();
            this.WakelockPlusApiCompanioncodec2 = new Matrix();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Matrix();
            this.WakelockPlusApiCodec = new float[9];
        } else {
            this.ArtificialStackFrames = null;
            this.WakelockPlusApiCompanioncodec2 = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
            this.WakelockPlusApiCodec = null;
        }
        this.WakelockPlusApiCompanion = animatableTransform.getSkewAngle() == null ? null : (FloatKeyframeAnimation) animatableTransform.getSkewAngle().createAnimation();
        if (animatableTransform.getOpacity() != null) {
            this.ColorUtilsCompanion = animatableTransform.getOpacity().createAnimation();
        }
        if (animatableTransform.getStartOpacity() != null) {
            this.WakelockPlusApi = animatableTransform.getStartOpacity().createAnimation();
        } else {
            this.WakelockPlusApi = null;
        }
        if (animatableTransform.getEndOpacity() != null) {
            this.IsEnabledMessageCompanion = animatableTransform.getEndOpacity().createAnimation();
        } else {
            this.IsEnabledMessageCompanion = null;
        }
    }

    public final void ColorUtils(BaseLayer baseLayer) {
        baseLayer.addAnimation(this.ColorUtilsCompanion);
        baseLayer.addAnimation(this.WakelockPlusApi);
        baseLayer.addAnimation(this.IsEnabledMessageCompanion);
        baseLayer.addAnimation(this.IsEnabledMessage);
        baseLayer.addAnimation(this.ColorUtils);
        baseLayer.addAnimation(this.ToggleMessage);
        baseLayer.addAnimation(this.FlutterError);
        baseLayer.addAnimation(this.Messages_gKt);
        baseLayer.addAnimation(this.WakelockPlusApiCompanion);
    }

    public final void IsEnabledMessage(BaseKeyframeAnimation.AnimationListener animationListener) {
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.ColorUtilsCompanion;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.IsEnabledMessageCompanion.add(animationListener);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.WakelockPlusApi;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.IsEnabledMessageCompanion.add(animationListener);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.IsEnabledMessageCompanion;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.IsEnabledMessageCompanion.add(animationListener);
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.IsEnabledMessage;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.IsEnabledMessageCompanion.add(animationListener);
        }
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation5 = this.ColorUtils;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.IsEnabledMessageCompanion.add(animationListener);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation6 = this.ToggleMessage;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.IsEnabledMessageCompanion.add(animationListener);
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation7 = this.FlutterError;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.IsEnabledMessageCompanion.add(animationListener);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.Messages_gKt;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.IsEnabledMessageCompanion.add(animationListener);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.WakelockPlusApiCompanion;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.IsEnabledMessageCompanion.add(animationListener);
        }
    }

    public final Matrix ColorUtilsCompanion() {
        float fToggleMessage;
        this.ToggleMessageCompanion.reset();
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation = this.ColorUtils;
        if (baseKeyframeAnimation != null) {
            PointF pointFIsEnabledMessage = baseKeyframeAnimation.IsEnabledMessage();
            if (pointFIsEnabledMessage.x != 0.0f || pointFIsEnabledMessage.y != 0.0f) {
                this.ToggleMessageCompanion.preTranslate(pointFIsEnabledMessage.x, pointFIsEnabledMessage.y);
            }
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.FlutterError;
        if (baseKeyframeAnimation2 != null) {
            if (baseKeyframeAnimation2 instanceof ValueCallbackKeyframeAnimation) {
                fToggleMessage = baseKeyframeAnimation2.IsEnabledMessage().floatValue();
            } else {
                fToggleMessage = ((FloatKeyframeAnimation) baseKeyframeAnimation2).ToggleMessage();
            }
            if (fToggleMessage != 0.0f) {
                this.ToggleMessageCompanion.preRotate(fToggleMessage);
            }
        }
        if (this.Messages_gKt != null) {
            float fCos = this.WakelockPlusApiCompanion == null ? 0.0f : (float) Math.cos(Math.toRadians((-r0.ToggleMessage()) + 90.0f));
            float fSin = this.WakelockPlusApiCompanion == null ? 1.0f : (float) Math.sin(Math.toRadians((-r4.ToggleMessage()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(this.Messages_gKt.ToggleMessage()));
            for (int i = 0; i < 9; i++) {
                this.WakelockPlusApiCodec[i] = 0.0f;
            }
            float[] fArr = this.WakelockPlusApiCodec;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f = -fSin;
            fArr[3] = f;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.ArtificialStackFrames.setValues(fArr);
            for (int i2 = 0; i2 < 9; i2++) {
                this.WakelockPlusApiCodec[i2] = 0.0f;
            }
            float[] fArr2 = this.WakelockPlusApiCodec;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.WakelockPlusApiCompanioncodec2.setValues(fArr2);
            for (int i3 = 0; i3 < 9; i3++) {
                this.WakelockPlusApiCodec[i3] = 0.0f;
            }
            float[] fArr3 = this.WakelockPlusApiCodec;
            fArr3[0] = fCos;
            fArr3[1] = f;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setValues(fArr3);
            this.WakelockPlusApiCompanioncodec2.preConcat(this.ArtificialStackFrames);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.preConcat(this.WakelockPlusApiCompanioncodec2);
            this.ToggleMessageCompanion.preConcat(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation3 = this.ToggleMessage;
        if (baseKeyframeAnimation3 != null) {
            ScaleXY scaleXYIsEnabledMessage = baseKeyframeAnimation3.IsEnabledMessage();
            if (scaleXYIsEnabledMessage.FlutterError != 1.0f || scaleXYIsEnabledMessage.IsEnabledMessage != 1.0f) {
                this.ToggleMessageCompanion.preScale(scaleXYIsEnabledMessage.FlutterError, scaleXYIsEnabledMessage.IsEnabledMessage);
            }
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.IsEnabledMessage;
        if (baseKeyframeAnimation4 != null) {
            PointF pointFIsEnabledMessage2 = baseKeyframeAnimation4.IsEnabledMessage();
            if (pointFIsEnabledMessage2.x != 0.0f || pointFIsEnabledMessage2.y != 0.0f) {
                this.ToggleMessageCompanion.preTranslate(-pointFIsEnabledMessage2.x, -pointFIsEnabledMessage2.y);
            }
        }
        return this.ToggleMessageCompanion;
    }

    public final Matrix ColorUtilsCompanion(float f) {
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation = this.ColorUtils;
        PointF pointFIsEnabledMessage = baseKeyframeAnimation == null ? null : baseKeyframeAnimation.IsEnabledMessage();
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation2 = this.ToggleMessage;
        ScaleXY scaleXYIsEnabledMessage = baseKeyframeAnimation2 == null ? null : baseKeyframeAnimation2.IsEnabledMessage();
        this.ToggleMessageCompanion.reset();
        if (pointFIsEnabledMessage != null) {
            this.ToggleMessageCompanion.preTranslate(pointFIsEnabledMessage.x * f, pointFIsEnabledMessage.y * f);
        }
        if (scaleXYIsEnabledMessage != null) {
            double d = f;
            this.ToggleMessageCompanion.preScale((float) Math.pow(scaleXYIsEnabledMessage.FlutterError, d), (float) Math.pow(scaleXYIsEnabledMessage.IsEnabledMessage, d));
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.FlutterError;
        if (baseKeyframeAnimation3 != null) {
            float fFloatValue = baseKeyframeAnimation3.IsEnabledMessage().floatValue();
            BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.IsEnabledMessage;
            PointF pointFIsEnabledMessage2 = baseKeyframeAnimation4 != null ? baseKeyframeAnimation4.IsEnabledMessage() : null;
            this.ToggleMessageCompanion.preRotate(fFloatValue * f, pointFIsEnabledMessage2 == null ? 0.0f : pointFIsEnabledMessage2.x, pointFIsEnabledMessage2 != null ? pointFIsEnabledMessage2.y : 0.0f);
        }
        return this.ToggleMessageCompanion;
    }

    public final <T> boolean IsEnabledMessageCompanion(T t, LottieValueCallback<T> lottieValueCallback) {
        FloatKeyframeAnimation floatKeyframeAnimation;
        FloatKeyframeAnimation floatKeyframeAnimation2;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2;
        if (t == LottieProperty.ICustomTabsCallbackStub) {
            BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation3 = this.IsEnabledMessage;
            if (baseKeyframeAnimation3 == null) {
                this.IsEnabledMessage = new ValueCallbackKeyframeAnimation(lottieValueCallback, new PointF());
                return true;
            }
            baseKeyframeAnimation3.IsEnabledMessageCompanion(lottieValueCallback);
            return true;
        }
        if (t == LottieProperty.ICustomTabsCallback_Parcel) {
            BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation4 = this.ColorUtils;
            if (baseKeyframeAnimation4 == null) {
                this.ColorUtils = new ValueCallbackKeyframeAnimation(lottieValueCallback, new PointF());
                return true;
            }
            baseKeyframeAnimation4.IsEnabledMessageCompanion(lottieValueCallback);
            return true;
        }
        if (t == LottieProperty.ICustomTabsService_Parcel) {
            BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation5 = this.ToggleMessage;
            if (baseKeyframeAnimation5 == null) {
                this.ToggleMessage = new ValueCallbackKeyframeAnimation(lottieValueCallback, new ScaleXY());
                return true;
            }
            baseKeyframeAnimation5.IsEnabledMessageCompanion(lottieValueCallback);
            return true;
        }
        if (t == LottieProperty.ICustomTabsService) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation6 = this.FlutterError;
            if (baseKeyframeAnimation6 == null) {
                this.FlutterError = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(0.0f));
                return true;
            }
            baseKeyframeAnimation6.IsEnabledMessageCompanion(lottieValueCallback);
            return true;
        }
        if (t == LottieProperty.ICustomTabsCallbackStubProxy) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation7 = this.ColorUtilsCompanion;
            if (baseKeyframeAnimation7 == null) {
                this.ColorUtilsCompanion = new ValueCallbackKeyframeAnimation(lottieValueCallback, 100);
                return true;
            }
            baseKeyframeAnimation7.IsEnabledMessageCompanion(lottieValueCallback);
            return true;
        }
        if (t == LottieProperty.ICustomTabsServiceStub && (baseKeyframeAnimation2 = this.WakelockPlusApi) != null) {
            if (baseKeyframeAnimation2 == null) {
                this.WakelockPlusApi = new ValueCallbackKeyframeAnimation(lottieValueCallback, 100);
                return true;
            }
            baseKeyframeAnimation2.IsEnabledMessageCompanion(lottieValueCallback);
            return true;
        }
        if (t == LottieProperty.ICustomTabsServiceDefault && (baseKeyframeAnimation = this.IsEnabledMessageCompanion) != null) {
            if (baseKeyframeAnimation == null) {
                this.IsEnabledMessageCompanion = new ValueCallbackKeyframeAnimation(lottieValueCallback, 100);
                return true;
            }
            baseKeyframeAnimation.IsEnabledMessageCompanion(lottieValueCallback);
            return true;
        }
        if (t == LottieProperty.IEngagementSignalsCallbackDefault && (floatKeyframeAnimation2 = this.Messages_gKt) != null) {
            if (floatKeyframeAnimation2 == null) {
                this.Messages_gKt = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(Float.valueOf(0.0f))));
            }
            this.Messages_gKt.IsEnabledMessageCompanion(lottieValueCallback);
            return true;
        }
        if (t != LottieProperty.IEngagementSignalsCallback || (floatKeyframeAnimation = this.WakelockPlusApiCompanion) == null) {
            return false;
        }
        if (floatKeyframeAnimation == null) {
            this.WakelockPlusApiCompanion = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(Float.valueOf(0.0f))));
        }
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(lottieValueCallback);
        return true;
    }
}
