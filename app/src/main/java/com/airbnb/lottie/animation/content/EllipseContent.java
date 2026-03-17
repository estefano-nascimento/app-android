package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.CircleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EllipseContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    private final CircleShape ColorUtilsCompanion;
    private final LottieDrawable FlutterError;
    private final String IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private final BaseKeyframeAnimation<?, PointF> ToggleMessageCompanion;
    private final BaseKeyframeAnimation<?, PointF> WakelockPlusApiCompanion;
    private final Path ColorUtils = new Path();
    private CompoundTrimPathContent WakelockPlusApi = new CompoundTrimPathContent();

    public EllipseContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, CircleShape circleShape) {
        this.IsEnabledMessage = circleShape.getName();
        this.FlutterError = lottieDrawable;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation = circleShape.getSize().createAnimation();
        this.WakelockPlusApiCompanion = baseKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation2 = circleShape.getPosition().createAnimation();
        this.ToggleMessageCompanion = baseKeyframeAnimationCreateAnimation2;
        this.ColorUtilsCompanion = circleShape;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.IsEnabledMessageCompanion = false;
        this.FlutterError.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < list.size(); i++) {
            Content content = list.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.WakelockPlusApi == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.WakelockPlusApi.ColorUtilsCompanion.add(trimPathContent);
                    trimPathContent.IsEnabledMessage.add(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public final Path ColorUtils() {
        if (this.IsEnabledMessageCompanion) {
            return this.ColorUtils;
        }
        this.ColorUtils.reset();
        if (this.ColorUtilsCompanion.isHidden()) {
            this.IsEnabledMessageCompanion = true;
            return this.ColorUtils;
        }
        PointF pointFIsEnabledMessage = this.WakelockPlusApiCompanion.IsEnabledMessage();
        float f = pointFIsEnabledMessage.x / 2.0f;
        float f2 = pointFIsEnabledMessage.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.ColorUtils.reset();
        if (this.ColorUtilsCompanion.isReversed()) {
            float f5 = -f2;
            this.ColorUtils.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.ColorUtils.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.ColorUtils.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.ColorUtils.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.ColorUtils.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.ColorUtils.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.ColorUtils.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.ColorUtils.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.ColorUtils.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.ColorUtils.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFIsEnabledMessage2 = this.ToggleMessageCompanion.IsEnabledMessage();
        this.ColorUtils.offset(pointFIsEnabledMessage2.x, pointFIsEnabledMessage2.y);
        this.ColorUtils.close();
        this.WakelockPlusApi.IsEnabledMessage(this.ColorUtils);
        this.IsEnabledMessageCompanion = true;
        return this.ColorUtils;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.ColorUtils(keyPath, i, list, keyPath2, this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        if (t == LottieProperty.ColorUtilsCompanion) {
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(lottieValueCallback);
        } else if (t == LottieProperty.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            this.ToggleMessageCompanion.IsEnabledMessageCompanion(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.IsEnabledMessage;
    }
}
