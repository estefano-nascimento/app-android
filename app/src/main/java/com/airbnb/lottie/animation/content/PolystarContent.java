package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PolystarContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    private final PolystarShape.Type ArtificialStackFrames;
    private final BaseKeyframeAnimation<?, Float> ColorUtils;
    private boolean ColorUtilsCompanion;
    private final LottieDrawable FlutterError;
    private final BaseKeyframeAnimation<?, Float> IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;
    private final String Messages_gKt;
    private final BaseKeyframeAnimation<?, Float> ToggleMessageCompanion;
    private final BaseKeyframeAnimation<?, Float> WakelockPlusApi;
    private final BaseKeyframeAnimation<?, Float> WakelockPlusApiCompanion;
    private final BaseKeyframeAnimation<?, Float> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final BaseKeyframeAnimation<?, PointF> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Path ToggleMessage = new Path();
    private CompoundTrimPathContent WakelockPlusApiCompanioncodec2 = new CompoundTrimPathContent();

    public PolystarContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, PolystarShape polystarShape) {
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation;
        this.FlutterError = lottieDrawable;
        this.Messages_gKt = polystarShape.getName();
        PolystarShape.Type type = polystarShape.getType();
        this.ArtificialStackFrames = type;
        this.IsEnabledMessageCompanion = polystarShape.isHidden();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation2 = polystarShape.getPoints().createAnimation();
        this.WakelockPlusApiCompanion = baseKeyframeAnimationCreateAnimation2;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation3 = polystarShape.getPosition().createAnimation();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = baseKeyframeAnimationCreateAnimation3;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation4 = polystarShape.getRotation().createAnimation();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = baseKeyframeAnimationCreateAnimation4;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation5 = polystarShape.getOuterRadius().createAnimation();
        this.WakelockPlusApi = baseKeyframeAnimationCreateAnimation5;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation6 = polystarShape.getOuterRoundedness().createAnimation();
        this.ToggleMessageCompanion = baseKeyframeAnimationCreateAnimation6;
        if (type == PolystarShape.Type.STAR) {
            this.ColorUtils = polystarShape.getInnerRadius().createAnimation();
            baseKeyframeAnimationCreateAnimation = polystarShape.getInnerRoundedness().createAnimation();
        } else {
            baseKeyframeAnimationCreateAnimation = null;
            this.ColorUtils = null;
        }
        this.IsEnabledMessage = baseKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation5);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation6);
        if (type == PolystarShape.Type.STAR) {
            baseLayer.addAnimation(this.ColorUtils);
            baseLayer.addAnimation(this.IsEnabledMessage);
        }
        baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation3.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation4.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation5.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation6.IsEnabledMessageCompanion.add(this);
        if (type == PolystarShape.Type.STAR) {
            this.ColorUtils.IsEnabledMessageCompanion.add(this);
            this.IsEnabledMessage.IsEnabledMessageCompanion.add(this);
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.ColorUtilsCompanion = false;
        this.FlutterError.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < list.size(); i++) {
            Content content = list.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.WakelockPlusApi == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion.add(trimPathContent);
                    trimPathContent.IsEnabledMessage.add(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public final Path ColorUtils() {
        float fSin;
        float f;
        double d;
        float fCos;
        float f2;
        float f3;
        float f4;
        float f5;
        double d2;
        float f6;
        float f7;
        float f8;
        float f9;
        int i;
        double d3;
        if (this.ColorUtilsCompanion) {
            return this.ToggleMessage;
        }
        this.ToggleMessage.reset();
        if (this.IsEnabledMessageCompanion) {
            this.ColorUtilsCompanion = true;
            return this.ToggleMessage;
        }
        int i2 = AnonymousClass1.ColorUtils[this.ArtificialStackFrames.ordinal()];
        double dFloatValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        float f10 = 0.0f;
        if (i2 == 1) {
            float fFloatValue = this.WakelockPlusApiCompanion.IsEnabledMessage().floatValue();
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (baseKeyframeAnimation != null) {
                dFloatValue = baseKeyframeAnimation.IsEnabledMessage().floatValue();
            }
            double radians = Math.toRadians(dFloatValue - 90.0d);
            double d4 = fFloatValue;
            float f11 = (float) (6.283185307179586d / d4);
            float f12 = f11 / 2.0f;
            float f13 = fFloatValue - ((int) fFloatValue);
            if (f13 != 0.0f) {
                radians += (double) ((1.0f - f13) * f12);
            }
            float fFloatValue2 = this.WakelockPlusApi.IsEnabledMessage().floatValue();
            float fFloatValue3 = this.ColorUtils.IsEnabledMessage().floatValue();
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.IsEnabledMessage;
            float fFloatValue4 = baseKeyframeAnimation2 != null ? baseKeyframeAnimation2.IsEnabledMessage().floatValue() / 100.0f : 0.0f;
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.ToggleMessageCompanion;
            float fFloatValue5 = baseKeyframeAnimation3 != null ? baseKeyframeAnimation3.IsEnabledMessage().floatValue() / 100.0f : 0.0f;
            if (f13 != 0.0f) {
                float f14 = ((fFloatValue2 - fFloatValue3) * f13) + fFloatValue3;
                double d5 = f14;
                f2 = f14;
                fCos = (float) (d5 * Math.cos(radians));
                float fSin2 = (float) (d5 * Math.sin(radians));
                this.ToggleMessage.moveTo(fCos, fSin2);
                d = radians + ((double) ((f11 * f13) / 2.0f));
                f = f12;
                fSin = fSin2;
            } else {
                double d6 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d6);
                fSin = (float) (d6 * Math.sin(radians));
                this.ToggleMessage.moveTo(fCos2, fSin);
                f = f12;
                d = radians + ((double) f);
                fCos = fCos2;
                f2 = 0.0f;
            }
            double dCeil = Math.ceil(d4) * 2.0d;
            float f15 = fCos;
            int i3 = 0;
            boolean z = false;
            while (true) {
                double d7 = i3;
                if (d7 >= dCeil) {
                    break;
                }
                float f16 = z ? fFloatValue2 : fFloatValue3;
                if (f2 == 0.0f || d7 != dCeil - 2.0d) {
                    f3 = f11;
                    f4 = f;
                } else {
                    f3 = f11;
                    f4 = (f11 * f13) / 2.0f;
                }
                if (f2 == 0.0f || d7 != dCeil - 1.0d) {
                    f5 = f;
                    d2 = d7;
                    f6 = f16;
                } else {
                    f5 = f;
                    d2 = d7;
                    f6 = f2;
                }
                double d8 = f6;
                double d9 = dCeil;
                float fCos3 = (float) (d8 * Math.cos(d));
                float fSin3 = (float) (d8 * Math.sin(d));
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    this.ToggleMessage.lineTo(fCos3, fSin3);
                    f7 = fFloatValue2;
                    f8 = fFloatValue5;
                    f9 = fFloatValue4;
                } else {
                    f7 = fFloatValue2;
                    double dAtan2 = (float) (Math.atan2(fSin, f15) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    f8 = fFloatValue5;
                    f9 = fFloatValue4;
                    double dAtan22 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan22);
                    float fSin5 = (float) Math.sin(dAtan22);
                    float f17 = z ? f9 : f8;
                    float f18 = z ? f8 : f9;
                    float f19 = (z ? fFloatValue3 : f7) * f17 * 0.47829f;
                    float f20 = fCos4 * f19;
                    float f21 = f19 * fSin4;
                    float f22 = (z ? f7 : fFloatValue3) * f18 * 0.47829f;
                    float f23 = fCos5 * f22;
                    float f24 = f22 * fSin5;
                    if (f13 != 0.0f) {
                        if (i3 == 0) {
                            f20 *= f13;
                            f21 *= f13;
                        } else if (d2 == d9 - 1.0d) {
                            f23 *= f13;
                            f24 *= f13;
                        }
                    }
                    this.ToggleMessage.cubicTo(f15 - f20, fSin - f21, fCos3 + f23, fSin3 + f24, fCos3, fSin3);
                }
                d += (double) f4;
                z = !z;
                i3++;
                f15 = fCos3;
                fSin = fSin3;
                fFloatValue2 = f7;
                f11 = f3;
                f = f5;
                fFloatValue4 = f9;
                fFloatValue5 = f8;
                dCeil = d9;
            }
            PointF pointFIsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
            this.ToggleMessage.offset(pointFIsEnabledMessage.x, pointFIsEnabledMessage.y);
            this.ToggleMessage.close();
        } else if (i2 == 2) {
            int iFloor = (int) Math.floor(this.WakelockPlusApiCompanion.IsEnabledMessage().floatValue());
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation4 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (baseKeyframeAnimation4 != null) {
                dFloatValue = baseKeyframeAnimation4.IsEnabledMessage().floatValue();
            }
            double radians2 = Math.toRadians(dFloatValue - 90.0d);
            double d10 = iFloor;
            float fFloatValue6 = this.ToggleMessageCompanion.IsEnabledMessage().floatValue() / 100.0f;
            float fFloatValue7 = this.WakelockPlusApi.IsEnabledMessage().floatValue();
            double d11 = fFloatValue7;
            float fCos6 = (float) (Math.cos(radians2) * d11);
            float fSin6 = (float) (Math.sin(radians2) * d11);
            this.ToggleMessage.moveTo(fCos6, fSin6);
            double d12 = (float) (6.283185307179586d / d10);
            double d13 = radians2 + d12;
            double dCeil2 = Math.ceil(d10);
            float f25 = fCos6;
            int i4 = 0;
            while (i4 < dCeil2) {
                float fCos7 = (float) (Math.cos(d13) * d11);
                double d14 = dCeil2;
                float fSin7 = (float) (d11 * Math.sin(d13));
                if (fFloatValue6 != f10) {
                    d3 = d11;
                    double dAtan23 = (float) (Math.atan2(fSin6, f25) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan23);
                    float fSin8 = (float) Math.sin(dAtan23);
                    i = i4;
                    double dAtan24 = (float) (Math.atan2(fSin7, fCos7) - 1.5707963267948966d);
                    float f26 = fFloatValue7 * fFloatValue6 * 0.25f;
                    this.ToggleMessage.cubicTo(f25 - (fCos8 * f26), fSin6 - (fSin8 * f26), fCos7 + (((float) Math.cos(dAtan24)) * f26), fSin7 + (f26 * ((float) Math.sin(dAtan24))), fCos7, fSin7);
                } else {
                    i = i4;
                    d3 = d11;
                    this.ToggleMessage.lineTo(fCos7, fSin7);
                }
                d13 += d12;
                i4 = i + 1;
                f25 = fCos7;
                fSin6 = fSin7;
                dCeil2 = d14;
                d11 = d3;
                f10 = 0.0f;
            }
            PointF pointFIsEnabledMessage2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
            this.ToggleMessage.offset(pointFIsEnabledMessage2.x, pointFIsEnabledMessage2.y);
            this.ToggleMessage.close();
        }
        this.ToggleMessage.close();
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(this.ToggleMessage);
        this.ColorUtilsCompanion = true;
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.animation.content.PolystarContent$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[PolystarShape.Type.values().length];
            ColorUtils = iArr;
            try {
                iArr[PolystarShape.Type.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[PolystarShape.Type.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.ColorUtils(keyPath, i, list, keyPath2, this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2;
        if (t == LottieProperty.WakelockPlusApiCompanioncodec2) {
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.WakelockPlusApiCodec) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.ToggleMessageCompanion && (baseKeyframeAnimation2 = this.ColorUtils) != null) {
            baseKeyframeAnimation2.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.WakelockPlusApi) {
            this.WakelockPlusApi.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.WakelockPlusApiCompanion && (baseKeyframeAnimation = this.IsEnabledMessage) != null) {
            baseKeyframeAnimation.IsEnabledMessageCompanion(lottieValueCallback);
        } else if (t == LottieProperty.Messages_gKt) {
            this.ToggleMessageCompanion.IsEnabledMessageCompanion(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.Messages_gKt;
    }
}
