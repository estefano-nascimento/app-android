package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes4.dex */
public class StrokeContent extends BaseStrokeContent {
    private BaseKeyframeAnimation<ColorFilter, ColorFilter> ColorUtils;
    private final boolean FlutterError;
    private final BaseKeyframeAnimation<Integer, Integer> IsEnabledMessage;
    private final BaseLayer ToggleMessage;
    private final String WakelockPlusApi;

    public StrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeStroke shapeStroke) {
        super(lottieDrawable, baseLayer, shapeStroke.getCapType().toPaintCap(), shapeStroke.getJoinType().toPaintJoin(), shapeStroke.getMiterLimit(), shapeStroke.getOpacity(), shapeStroke.getWidth(), shapeStroke.getLineDashPattern(), shapeStroke.getDashOffset());
        this.ToggleMessage = baseLayer;
        this.WakelockPlusApi = shapeStroke.getName();
        this.FlutterError = shapeStroke.isHidden();
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationCreateAnimation = shapeStroke.getColor().createAnimation();
        this.IsEnabledMessage = baseKeyframeAnimationCreateAnimation;
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.FlutterError) {
            return;
        }
        this.IsEnabledMessageCompanion.setColor(((ColorKeyframeAnimation) this.IsEnabledMessage).Messages_gKt());
        if (this.ColorUtils != null) {
            this.IsEnabledMessageCompanion.setColorFilter(this.ColorUtils.IsEnabledMessage());
        }
        super.draw(canvas, matrix, i);
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        super.addValueCallback(t, lottieValueCallback);
        if (t == LottieProperty._BOUNDARY) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.IsEnabledMessage) {
            if (lottieValueCallback == null) {
                this.ColorUtils = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.ColorUtils = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.IsEnabledMessageCompanion.add(this);
            this.ToggleMessage.addAnimation(this.IsEnabledMessage);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.WakelockPlusApi;
    }
}
