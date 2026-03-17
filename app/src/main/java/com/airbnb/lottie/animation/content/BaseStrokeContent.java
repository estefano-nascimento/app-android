package com.airbnb.lottie.animation.content;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseStrokeContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, DrawingContent {
    private BaseKeyframeAnimation<ColorFilter, ColorFilter> ColorUtils;
    protected final BaseLayer ColorUtilsCompanion;
    private final BaseKeyframeAnimation<?, Float> FlutterError;
    private final List<BaseKeyframeAnimation<?, Float>> IsEnabledMessage;
    final Paint IsEnabledMessageCompanion;
    private final LottieDrawable Messages_gKt;
    private final float[] ToggleMessageCompanion;
    private final BaseKeyframeAnimation<?, Integer> WakelockPlusApiCompanion;
    private final BaseKeyframeAnimation<?, Float> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final PathMeasure WakelockPlusApiCodec = new PathMeasure();
    private final Path WakelockPlusApi = new Path();
    private final Path ArtificialStackFrames = new Path();
    private final RectF WakelockPlusApiCompanioncodec2 = new RectF();
    private final List<PathGroup> ToggleMessage = new ArrayList();

    BaseStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Paint.Cap cap, Paint.Join join, float f, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List<AnimatableFloatValue> list, AnimatableFloatValue animatableFloatValue2) {
        LPaint lPaint = new LPaint(1);
        this.IsEnabledMessageCompanion = lPaint;
        this.Messages_gKt = lottieDrawable;
        this.ColorUtilsCompanion = baseLayer;
        lPaint.setStyle(Paint.Style.STROKE);
        lPaint.setStrokeCap(cap);
        lPaint.setStrokeJoin(join);
        lPaint.setStrokeMiter(f);
        this.WakelockPlusApiCompanion = animatableIntegerValue.createAnimation();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = animatableFloatValue.createAnimation();
        if (animatableFloatValue2 == null) {
            this.FlutterError = null;
        } else {
            this.FlutterError = animatableFloatValue2.createAnimation();
        }
        this.IsEnabledMessage = new ArrayList(list.size());
        this.ToggleMessageCompanion = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.IsEnabledMessage.add(list.get(i).createAnimation());
        }
        baseLayer.addAnimation(this.WakelockPlusApiCompanion);
        baseLayer.addAnimation(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        for (int i2 = 0; i2 < this.IsEnabledMessage.size(); i2++) {
            baseLayer.addAnimation(this.IsEnabledMessage.get(i2));
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.FlutterError;
        if (baseKeyframeAnimation != null) {
            baseLayer.addAnimation(baseKeyframeAnimation);
        }
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion.add(this);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion.add(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.IsEnabledMessage.get(i3).IsEnabledMessageCompanion.add(this);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.FlutterError;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.IsEnabledMessageCompanion.add(this);
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.Messages_gKt.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    @Override // com.airbnb.lottie.animation.content.Content
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setContents(java.util.List<com.airbnb.lottie.animation.content.Content> r8, java.util.List<com.airbnb.lottie.animation.content.Content> r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L20
            java.lang.Object r3 = r8.get(r0)
            com.airbnb.lottie.animation.content.Content r3 = (com.airbnb.lottie.animation.content.Content) r3
            boolean r4 = r3 instanceof com.airbnb.lottie.animation.content.TrimPathContent
            if (r4 == 0) goto L1d
            com.airbnb.lottie.animation.content.TrimPathContent r3 = (com.airbnb.lottie.animation.content.TrimPathContent) r3
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r4 = r3.WakelockPlusApi
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r5 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r4 != r5) goto L1d
            r2 = r3
        L1d:
            int r0 = r0 + (-1)
            goto L8
        L20:
            if (r2 == 0) goto L27
            java.util.List<com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener> r8 = r2.IsEnabledMessage
            r8.add(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
        L2d:
            if (r8 < 0) goto L6d
            java.lang.Object r0 = r9.get(r8)
            com.airbnb.lottie.animation.content.Content r0 = (com.airbnb.lottie.animation.content.Content) r0
            boolean r3 = r0 instanceof com.airbnb.lottie.animation.content.TrimPathContent
            r4 = 0
            if (r3 == 0) goto L56
            r3 = r0
            com.airbnb.lottie.animation.content.TrimPathContent r3 = (com.airbnb.lottie.animation.content.TrimPathContent) r3
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r5 = r3.WakelockPlusApi
            com.airbnb.lottie.model.content.ShapeTrimPath$Type r6 = com.airbnb.lottie.model.content.ShapeTrimPath.Type.INDIVIDUALLY
            if (r5 != r6) goto L56
            if (r1 == 0) goto L4a
            java.util.List<com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup> r0 = r7.ToggleMessage
            r0.add(r1)
        L4a:
            com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup r0 = new com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup
            r0.<init>(r3, r4)
            java.util.List<com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation$AnimationListener> r1 = r3.IsEnabledMessage
            r1.add(r7)
            r1 = r0
            goto L6a
        L56:
            boolean r3 = r0 instanceof com.airbnb.lottie.animation.content.PathContent
            if (r3 == 0) goto L6a
            if (r1 != 0) goto L61
            com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup r1 = new com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup
            r1.<init>(r2, r4)
        L61:
            java.util.List r3 = com.airbnb.lottie.animation.content.BaseStrokeContent.PathGroup.FlutterError(r1)
            com.airbnb.lottie.animation.content.PathContent r0 = (com.airbnb.lottie.animation.content.PathContent) r0
            r3.add(r0)
        L6a:
            int r8 = r8 + (-1)
            goto L2d
        L6d:
            if (r1 == 0) goto L74
            java.util.List<com.airbnb.lottie.animation.content.BaseStrokeContent$PathGroup> r8 = r7.ToggleMessage
            r8.add(r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.content.BaseStrokeContent.setContents(java.util.List, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01da  */
    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r19, android.graphics.Matrix r20, int r21) {
        /*
            Method dump skipped, instruction units count: 633
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.content.BaseStrokeContent.draw(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        L.ColorUtilsCompanion("StrokeContent#getBounds");
        this.WakelockPlusApi.reset();
        for (int i = 0; i < this.ToggleMessage.size(); i++) {
            PathGroup pathGroup = this.ToggleMessage.get(i);
            for (int i2 = 0; i2 < pathGroup.IsEnabledMessageCompanion.size(); i2++) {
                this.WakelockPlusApi.addPath(((PathContent) pathGroup.IsEnabledMessageCompanion.get(i2)).ColorUtils(), matrix);
            }
        }
        this.WakelockPlusApi.computeBounds(this.WakelockPlusApiCompanioncodec2, false);
        float fToggleMessage = ((FloatKeyframeAnimation) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ToggleMessage();
        RectF rectF2 = this.WakelockPlusApiCompanioncodec2;
        float f = fToggleMessage / 2.0f;
        rectF2.set(rectF2.left - f, this.WakelockPlusApiCompanioncodec2.top - f, this.WakelockPlusApiCompanioncodec2.right + f, this.WakelockPlusApiCompanioncodec2.bottom + f);
        rectF.set(this.WakelockPlusApiCompanioncodec2);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        L.IsEnabledMessageCompanion("StrokeContent#getBounds");
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.ColorUtils(keyPath, i, list, keyPath2, this);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        if (t == LottieProperty.ToggleMessage) {
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(lottieValueCallback);
            return;
        }
        if (t == LottieProperty.ICustomTabsCallbackDefault) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(lottieValueCallback);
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
            this.ColorUtilsCompanion.addAnimation(this.ColorUtils);
        }
    }

    static final class PathGroup {
        private final TrimPathContent IsEnabledMessage;
        private final List<PathContent> IsEnabledMessageCompanion;

        /* synthetic */ PathGroup(TrimPathContent trimPathContent, byte b) {
            this(trimPathContent);
        }

        private PathGroup(TrimPathContent trimPathContent) {
            this.IsEnabledMessageCompanion = new ArrayList();
            this.IsEnabledMessage = trimPathContent;
        }
    }
}
