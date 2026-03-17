package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.RectangleShape;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RectangleContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, PathContent {
    private final LottieDrawable ColorUtils;
    private final boolean ColorUtilsCompanion;
    private final String FlutterError;
    private final BaseKeyframeAnimation<?, Float> IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private final BaseKeyframeAnimation<?, PointF> Messages_gKt;
    private final BaseKeyframeAnimation<?, PointF> WakelockPlusApiCompanion;
    private final Path ToggleMessageCompanion = new Path();
    private final RectF WakelockPlusApi = new RectF();
    private CompoundTrimPathContent ToggleMessage = new CompoundTrimPathContent();

    public RectangleContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RectangleShape rectangleShape) {
        this.FlutterError = rectangleShape.getName();
        this.ColorUtilsCompanion = rectangleShape.isHidden();
        this.ColorUtils = lottieDrawable;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation = rectangleShape.getPosition().createAnimation();
        this.Messages_gKt = baseKeyframeAnimationCreateAnimation;
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation2 = rectangleShape.getSize().createAnimation();
        this.WakelockPlusApiCompanion = baseKeyframeAnimationCreateAnimation2;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation3 = rectangleShape.getCornerRadius().createAnimation();
        this.IsEnabledMessage = baseKeyframeAnimationCreateAnimation3;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
        baseKeyframeAnimationCreateAnimation3.IsEnabledMessageCompanion.add(this);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.IsEnabledMessageCompanion = false;
        this.ColorUtils.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < list.size(); i++) {
            Content content = list.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.WakelockPlusApi == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.ToggleMessage.ColorUtilsCompanion.add(trimPathContent);
                    trimPathContent.IsEnabledMessage.add(this);
                }
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public final Path ColorUtils() {
        if (this.IsEnabledMessageCompanion) {
            return this.ToggleMessageCompanion;
        }
        this.ToggleMessageCompanion.reset();
        if (this.ColorUtilsCompanion) {
            this.IsEnabledMessageCompanion = true;
            return this.ToggleMessageCompanion;
        }
        PointF pointFIsEnabledMessage = this.WakelockPlusApiCompanion.IsEnabledMessage();
        float f = pointFIsEnabledMessage.x / 2.0f;
        float f2 = pointFIsEnabledMessage.y / 2.0f;
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.IsEnabledMessage;
        float fToggleMessage = baseKeyframeAnimation == null ? 0.0f : ((FloatKeyframeAnimation) baseKeyframeAnimation).ToggleMessage();
        float fMin = Math.min(f, f2);
        if (fToggleMessage > fMin) {
            fToggleMessage = fMin;
        }
        PointF pointFIsEnabledMessage2 = this.Messages_gKt.IsEnabledMessage();
        this.ToggleMessageCompanion.moveTo(pointFIsEnabledMessage2.x + f, (pointFIsEnabledMessage2.y - f2) + fToggleMessage);
        this.ToggleMessageCompanion.lineTo(pointFIsEnabledMessage2.x + f, (pointFIsEnabledMessage2.y + f2) - fToggleMessage);
        if (fToggleMessage > 0.0f) {
            float f3 = fToggleMessage * 2.0f;
            this.WakelockPlusApi.set((pointFIsEnabledMessage2.x + f) - f3, (pointFIsEnabledMessage2.y + f2) - f3, pointFIsEnabledMessage2.x + f, pointFIsEnabledMessage2.y + f2);
            this.ToggleMessageCompanion.arcTo(this.WakelockPlusApi, 0.0f, 90.0f, false);
        }
        this.ToggleMessageCompanion.lineTo((pointFIsEnabledMessage2.x - f) + fToggleMessage, pointFIsEnabledMessage2.y + f2);
        if (fToggleMessage > 0.0f) {
            float f4 = fToggleMessage * 2.0f;
            this.WakelockPlusApi.set(pointFIsEnabledMessage2.x - f, (pointFIsEnabledMessage2.y + f2) - f4, (pointFIsEnabledMessage2.x - f) + f4, pointFIsEnabledMessage2.y + f2);
            this.ToggleMessageCompanion.arcTo(this.WakelockPlusApi, 90.0f, 90.0f, false);
        }
        this.ToggleMessageCompanion.lineTo(pointFIsEnabledMessage2.x - f, (pointFIsEnabledMessage2.y - f2) + fToggleMessage);
        if (fToggleMessage > 0.0f) {
            float f5 = fToggleMessage * 2.0f;
            this.WakelockPlusApi.set(pointFIsEnabledMessage2.x - f, pointFIsEnabledMessage2.y - f2, (pointFIsEnabledMessage2.x - f) + f5, (pointFIsEnabledMessage2.y - f2) + f5);
            this.ToggleMessageCompanion.arcTo(this.WakelockPlusApi, 180.0f, 90.0f, false);
        }
        this.ToggleMessageCompanion.lineTo((pointFIsEnabledMessage2.x + f) - fToggleMessage, pointFIsEnabledMessage2.y - f2);
        if (fToggleMessage > 0.0f) {
            float f6 = fToggleMessage * 2.0f;
            this.WakelockPlusApi.set((pointFIsEnabledMessage2.x + f) - f6, pointFIsEnabledMessage2.y - f2, pointFIsEnabledMessage2.x + f, (pointFIsEnabledMessage2.y - f2) + f6);
            this.ToggleMessageCompanion.arcTo(this.WakelockPlusApi, 270.0f, 90.0f, false);
        }
        this.ToggleMessageCompanion.close();
        this.ToggleMessage.IsEnabledMessage(this.ToggleMessageCompanion);
        this.IsEnabledMessageCompanion = true;
        return this.ToggleMessageCompanion;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.ColorUtils(keyPath, i, list, keyPath2, this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        if (t == LottieProperty.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(lottieValueCallback);
        } else if (t == LottieProperty.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            this.Messages_gKt.IsEnabledMessageCompanion(lottieValueCallback);
        } else if (t == LottieProperty.IsEnabledMessageCompanion) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.FlutterError;
    }
}
