package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.Repeater;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public class RepeaterContent implements DrawingContent, PathContent, GreedyContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    private final boolean ColorUtils;
    private ContentGroup ColorUtilsCompanion;
    private final BaseKeyframeAnimation<Float, Float> FlutterError;
    private final LottieDrawable IsEnabledMessage;
    private final BaseLayer IsEnabledMessageCompanion;
    private final TransformKeyframeAnimation ToggleMessage;
    private final String ToggleMessageCompanion;
    private final BaseKeyframeAnimation<Float, Float> WakelockPlusApi;
    private final Matrix WakelockPlusApiCompanion = new Matrix();
    private final Path Messages_gKt = new Path();

    public RepeaterContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Repeater repeater) {
        this.IsEnabledMessage = lottieDrawable;
        this.IsEnabledMessageCompanion = baseLayer;
        this.ToggleMessageCompanion = repeater.getName();
        this.ColorUtils = repeater.isHidden();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation = repeater.getCopies().createAnimation();
        this.FlutterError = baseKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation2 = repeater.getOffset().createAnimation();
        this.WakelockPlusApi = baseKeyframeAnimationCreateAnimation2;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
        TransformKeyframeAnimation transformKeyframeAnimationCreateAnimation = repeater.getTransform().createAnimation();
        this.ToggleMessage = transformKeyframeAnimationCreateAnimation;
        transformKeyframeAnimationCreateAnimation.ColorUtils(baseLayer);
        transformKeyframeAnimationCreateAnimation.IsEnabledMessage(this);
    }

    @Override // com.airbnb.lottie.animation.content.GreedyContent
    public final void ColorUtilsCompanion(ListIterator<Content> listIterator) {
        if (this.ColorUtilsCompanion != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.ColorUtilsCompanion = new ContentGroup(this.IsEnabledMessage, this.IsEnabledMessageCompanion, "Repeater", this.ColorUtils, arrayList, null);
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        this.ColorUtilsCompanion.setContents(list, list2);
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public final Path ColorUtils() {
        Path pathColorUtils = this.ColorUtilsCompanion.ColorUtils();
        this.Messages_gKt.reset();
        float fFloatValue = this.FlutterError.IsEnabledMessage().floatValue();
        float fFloatValue2 = this.WakelockPlusApi.IsEnabledMessage().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.WakelockPlusApiCompanion.set(this.ToggleMessage.ColorUtilsCompanion(i + fFloatValue2));
            this.Messages_gKt.addPath(pathColorUtils, this.WakelockPlusApiCompanion);
        }
        return this.Messages_gKt;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.FlutterError.IsEnabledMessage().floatValue();
        float fFloatValue2 = this.WakelockPlusApi.IsEnabledMessage().floatValue();
        float fFloatValue3 = this.ToggleMessage.WakelockPlusApi.IsEnabledMessage().floatValue() / 100.0f;
        float fFloatValue4 = this.ToggleMessage.IsEnabledMessageCompanion.IsEnabledMessage().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.WakelockPlusApiCompanion.set(matrix);
            float f = i2;
            this.WakelockPlusApiCompanion.preConcat(this.ToggleMessage.ColorUtilsCompanion(f + fFloatValue2));
            this.ColorUtilsCompanion.draw(canvas, this.WakelockPlusApiCompanion, (int) (i * MiscUtils.IsEnabledMessageCompanion(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.ColorUtilsCompanion.getBounds(rectF, matrix, z);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.IsEnabledMessage.invalidateSelf();
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.ColorUtils(keyPath, i, list, keyPath2, this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        if (this.ToggleMessage.IsEnabledMessageCompanion(t, lottieValueCallback)) {
            return;
        }
        if (t == LottieProperty.ArtificialStackFrames) {
            this.FlutterError.IsEnabledMessageCompanion(lottieValueCallback);
        } else if (t == LottieProperty._CREATION) {
            this.WakelockPlusApi.IsEnabledMessageCompanion(lottieValueCallback);
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.ToggleMessageCompanion;
    }
}
