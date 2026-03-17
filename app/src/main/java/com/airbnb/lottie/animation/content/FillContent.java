package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeFill;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FillContent implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    private final BaseKeyframeAnimation<Integer, Integer> ColorUtils;
    private BaseKeyframeAnimation<ColorFilter, ColorFilter> ColorUtilsCompanion;
    private final BaseLayer FlutterError;
    private final boolean IsEnabledMessage;
    private final LottieDrawable IsEnabledMessageCompanion;
    private final BaseKeyframeAnimation<Integer, Integer> Messages_gKt;
    private final List<PathContent> ToggleMessage;
    private final Path ToggleMessageCompanion;
    private final Paint WakelockPlusApi;
    private final String WakelockPlusApiCompanion;

    public FillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, ShapeFill shapeFill) {
        Path path = new Path();
        this.ToggleMessageCompanion = path;
        this.WakelockPlusApi = new LPaint(1);
        this.ToggleMessage = new ArrayList();
        this.FlutterError = baseLayer;
        this.WakelockPlusApiCompanion = shapeFill.getName();
        this.IsEnabledMessage = shapeFill.isHidden();
        this.IsEnabledMessageCompanion = lottieDrawable;
        if (shapeFill.getColor() == null || shapeFill.getOpacity() == null) {
            this.ColorUtils = null;
            this.Messages_gKt = null;
            return;
        }
        path.setFillType(shapeFill.getFillType());
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationCreateAnimation = shapeFill.getColor().createAnimation();
        this.ColorUtils = baseKeyframeAnimationCreateAnimation;
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationCreateAnimation2 = shapeFill.getOpacity().createAnimation();
        this.Messages_gKt = baseKeyframeAnimationCreateAnimation2;
        baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.IsEnabledMessageCompanion.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < list2.size(); i++) {
            Content content = list2.get(i);
            if (content instanceof PathContent) {
                this.ToggleMessage.add((PathContent) content);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.IsEnabledMessage) {
            return;
        }
        L.ColorUtilsCompanion("FillContent#draw");
        this.WakelockPlusApi.setColor(((ColorKeyframeAnimation) this.ColorUtils).Messages_gKt());
        this.WakelockPlusApi.setAlpha(MiscUtils.IsEnabledMessage((int) ((((i / 255.0f) * this.Messages_gKt.IsEnabledMessage().intValue()) / 100.0f) * 255.0f)));
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.ColorUtilsCompanion;
        if (baseKeyframeAnimation != null) {
            this.WakelockPlusApi.setColorFilter(baseKeyframeAnimation.IsEnabledMessage());
        }
        this.ToggleMessageCompanion.reset();
        for (int i2 = 0; i2 < this.ToggleMessage.size(); i2++) {
            this.ToggleMessageCompanion.addPath(this.ToggleMessage.get(i2).ColorUtils(), matrix);
        }
        canvas.drawPath(this.ToggleMessageCompanion, this.WakelockPlusApi);
        L.IsEnabledMessageCompanion("FillContent#draw");
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.ToggleMessageCompanion.reset();
        for (int i = 0; i < this.ToggleMessage.size(); i++) {
            this.ToggleMessageCompanion.addPath(this.ToggleMessage.get(i).ColorUtils(), matrix);
        }
        this.ToggleMessageCompanion.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.ColorUtils(keyPath, i, list, keyPath2, this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        if (t == LottieProperty.ColorUtils) {
            this.ColorUtils.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.ToggleMessage) {
            this.Messages_gKt.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.IsEnabledMessage) {
            if (lottieValueCallback == null) {
                this.ColorUtilsCompanion = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.ColorUtilsCompanion = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.IsEnabledMessageCompanion.add(this);
            this.FlutterError.addAnimation(this.ColorUtilsCompanion);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.WakelockPlusApiCompanion;
    }
}
