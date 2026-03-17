package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientFill;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GradientFillContent implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    private final BaseKeyframeAnimation<Integer, Integer> ArtificialStackFrames;
    private final RectF ColorUtils;
    private BaseKeyframeAnimation<ColorFilter, ColorFilter> ColorUtilsCompanion;
    private final BaseKeyframeAnimation<GradientColor, GradientColor> FlutterError;
    private final BaseKeyframeAnimation<PointF, PointF> ICustomTabsCallback;
    private final GradientType ICustomTabsCallbackDefault;
    private final int IsEnabledMessage;
    private ValueCallbackKeyframeAnimation IsEnabledMessageCompanion;
    private final BaseKeyframeAnimation<PointF, PointF> ToggleMessage;
    private final BaseLayer ToggleMessageCompanion;
    private final boolean WakelockPlusApi;
    private final List<PathContent> WakelockPlusApiCodec;
    private final LottieDrawable WakelockPlusApiCompanion;
    private final Path WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final String WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Paint WakelockPlusApiCompanioncodec2;
    private final LongSparseArray<LinearGradient> Messages_gKt = new LongSparseArray<>();
    private final LongSparseArray<RadialGradient> _BOUNDARY = new LongSparseArray<>();
    private final Matrix _CREATION = new Matrix();

    public GradientFillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientFill gradientFill) {
        Path path = new Path();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = path;
        this.WakelockPlusApiCompanioncodec2 = new LPaint(1);
        this.ColorUtils = new RectF();
        this.WakelockPlusApiCodec = new ArrayList();
        this.ToggleMessageCompanion = baseLayer;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = gradientFill.getName();
        this.WakelockPlusApi = gradientFill.isHidden();
        this.WakelockPlusApiCompanion = lottieDrawable;
        this.ICustomTabsCallbackDefault = gradientFill.getGradientType();
        path.setFillType(gradientFill.getFillType());
        LottieComposition lottieComposition = lottieDrawable.ColorUtils;
        this.IsEnabledMessage = (int) (((long) (((lottieComposition.ColorUtilsCompanion - lottieComposition.WakelockPlusApiCompanioncodec2) / lottieComposition.IsEnabledMessageCompanion) * 1000.0f)) / 32.0f);
        BaseKeyframeAnimation<GradientColor, GradientColor> baseKeyframeAnimationCreateAnimation = gradientFill.getGradientColor().createAnimation();
        this.FlutterError = baseKeyframeAnimationCreateAnimation;
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationCreateAnimation2 = gradientFill.getOpacity().createAnimation();
        this.ArtificialStackFrames = baseKeyframeAnimationCreateAnimation2;
        baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation3 = gradientFill.getStartPoint().createAnimation();
        this.ICustomTabsCallback = baseKeyframeAnimationCreateAnimation3;
        baseKeyframeAnimationCreateAnimation3.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation4 = gradientFill.getEndPoint().createAnimation();
        this.ToggleMessage = baseKeyframeAnimationCreateAnimation4;
        baseKeyframeAnimationCreateAnimation4.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.WakelockPlusApiCompanion.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < list2.size(); i++) {
            Content content = list2.get(i);
            if (content instanceof PathContent) {
                this.WakelockPlusApiCodec.add((PathContent) content);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        RadialGradient radialGradientFlutterError;
        if (this.WakelockPlusApi) {
            return;
        }
        L.ColorUtilsCompanion("GradientFillContent#draw");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.reset();
        for (int i2 = 0; i2 < this.WakelockPlusApiCodec.size(); i2++) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.addPath(this.WakelockPlusApiCodec.get(i2).ColorUtils(), matrix);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.computeBounds(this.ColorUtils, false);
        if (this.ICustomTabsCallbackDefault == GradientType.LINEAR) {
            long jIsEnabledMessage = IsEnabledMessage();
            radialGradientFlutterError = this.Messages_gKt.FlutterError(jIsEnabledMessage);
            if (radialGradientFlutterError == null) {
                PointF pointFIsEnabledMessage = this.ICustomTabsCallback.IsEnabledMessage();
                PointF pointFIsEnabledMessage2 = this.ToggleMessage.IsEnabledMessage();
                GradientColor gradientColorIsEnabledMessage = this.FlutterError.IsEnabledMessage();
                LinearGradient linearGradient = new LinearGradient(pointFIsEnabledMessage.x, pointFIsEnabledMessage.y, pointFIsEnabledMessage2.x, pointFIsEnabledMessage2.y, FlutterError(gradientColorIsEnabledMessage.getColors()), gradientColorIsEnabledMessage.getPositions(), Shader.TileMode.CLAMP);
                this.Messages_gKt.FlutterError(jIsEnabledMessage, linearGradient);
                radialGradientFlutterError = linearGradient;
            }
        } else {
            long jIsEnabledMessage2 = IsEnabledMessage();
            radialGradientFlutterError = this._BOUNDARY.FlutterError(jIsEnabledMessage2);
            if (radialGradientFlutterError == null) {
                PointF pointFIsEnabledMessage3 = this.ICustomTabsCallback.IsEnabledMessage();
                PointF pointFIsEnabledMessage4 = this.ToggleMessage.IsEnabledMessage();
                GradientColor gradientColorIsEnabledMessage2 = this.FlutterError.IsEnabledMessage();
                int[] iArrFlutterError = FlutterError(gradientColorIsEnabledMessage2.getColors());
                float[] positions = gradientColorIsEnabledMessage2.getPositions();
                float f = pointFIsEnabledMessage3.x;
                float f2 = pointFIsEnabledMessage3.y;
                float fHypot = (float) Math.hypot(pointFIsEnabledMessage4.x - f, pointFIsEnabledMessage4.y - f2);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                radialGradientFlutterError = new RadialGradient(f, f2, fHypot, iArrFlutterError, positions, Shader.TileMode.CLAMP);
                this._BOUNDARY.FlutterError(jIsEnabledMessage2, radialGradientFlutterError);
            }
        }
        this._CREATION.set(matrix);
        radialGradientFlutterError.setLocalMatrix(this._CREATION);
        this.WakelockPlusApiCompanioncodec2.setShader(radialGradientFlutterError);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.ColorUtilsCompanion;
        if (baseKeyframeAnimation != null) {
            this.WakelockPlusApiCompanioncodec2.setColorFilter(baseKeyframeAnimation.IsEnabledMessage());
        }
        this.WakelockPlusApiCompanioncodec2.setAlpha(MiscUtils.IsEnabledMessage((int) ((((i / 255.0f) * this.ArtificialStackFrames.IsEnabledMessage().intValue()) / 100.0f) * 255.0f)));
        canvas.drawPath(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanioncodec2);
        L.IsEnabledMessageCompanion("GradientFillContent#draw");
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.reset();
        for (int i = 0; i < this.WakelockPlusApiCodec.size(); i++) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.addPath(this.WakelockPlusApiCodec.get(i).ColorUtils(), matrix);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int[] FlutterError(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.IsEnabledMessageCompanion;
        if (valueCallbackKeyframeAnimation != null) {
            Integer[] numArr = (Integer[]) valueCallbackKeyframeAnimation.IsEnabledMessage();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.ColorUtils(keyPath, i, list, keyPath2, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        if (t == LottieProperty.ToggleMessage) {
            this.ArtificialStackFrames.IsEnabledMessageCompanion(lottieValueCallback);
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
            this.ToggleMessageCompanion.addAnimation(this.ColorUtilsCompanion);
            return;
        }
        if (t == LottieProperty.FlutterError) {
            if (lottieValueCallback == null) {
                ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = this.IsEnabledMessageCompanion;
                if (valueCallbackKeyframeAnimation2 != null) {
                    this.ToggleMessageCompanion.removeAnimation(valueCallbackKeyframeAnimation2);
                }
                this.IsEnabledMessageCompanion = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.IsEnabledMessageCompanion = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.IsEnabledMessageCompanion.add(this);
            this.ToggleMessageCompanion.addAnimation(this.IsEnabledMessageCompanion);
        }
    }

    private int IsEnabledMessage() {
        int iRound = Math.round(this.ICustomTabsCallback.IsEnabledMessage * this.IsEnabledMessage);
        int iRound2 = Math.round(this.ToggleMessage.IsEnabledMessage * this.IsEnabledMessage);
        int iRound3 = Math.round(this.FlutterError.IsEnabledMessage * this.IsEnabledMessage);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }
}
