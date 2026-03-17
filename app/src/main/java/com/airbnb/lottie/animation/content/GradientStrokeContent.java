package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.model.content.GradientStroke;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.BaseLayer;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes4.dex */
public class GradientStrokeContent extends BaseStrokeContent {
    private final int ColorUtils;
    private final RectF FlutterError;
    private final BaseKeyframeAnimation<GradientColor, GradientColor> IsEnabledMessage;
    private ValueCallbackKeyframeAnimation Messages_gKt;
    private final LongSparseArray<LinearGradient> ToggleMessage;
    private final String ToggleMessageCompanion;
    private final BaseKeyframeAnimation<PointF, PointF> WakelockPlusApi;
    private final LongSparseArray<RadialGradient> WakelockPlusApiCodec;
    private final boolean WakelockPlusApiCompanion;
    private final GradientType WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final BaseKeyframeAnimation<PointF, PointF> WakelockPlusApiCompanionExternalSyntheticLambda1;

    public GradientStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientStroke gradientStroke) {
        super(lottieDrawable, baseLayer, gradientStroke.getCapType().toPaintCap(), gradientStroke.getJoinType().toPaintJoin(), gradientStroke.getMiterLimit(), gradientStroke.getOpacity(), gradientStroke.getWidth(), gradientStroke.getLineDashPattern(), gradientStroke.getDashOffset());
        this.ToggleMessage = new LongSparseArray<>();
        this.WakelockPlusApiCodec = new LongSparseArray<>();
        this.FlutterError = new RectF();
        this.ToggleMessageCompanion = gradientStroke.getName();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = gradientStroke.getGradientType();
        this.WakelockPlusApiCompanion = gradientStroke.isHidden();
        LottieComposition lottieComposition = lottieDrawable.ColorUtils;
        this.ColorUtils = (int) (((long) (((lottieComposition.ColorUtilsCompanion - lottieComposition.WakelockPlusApiCompanioncodec2) / lottieComposition.IsEnabledMessageCompanion) * 1000.0f)) / 32.0f);
        BaseKeyframeAnimation<GradientColor, GradientColor> baseKeyframeAnimationCreateAnimation = gradientStroke.getGradientColor().createAnimation();
        this.IsEnabledMessage = baseKeyframeAnimationCreateAnimation;
        baseKeyframeAnimationCreateAnimation.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation2 = gradientStroke.getStartPoint().createAnimation();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = baseKeyframeAnimationCreateAnimation2;
        baseKeyframeAnimationCreateAnimation2.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationCreateAnimation3 = gradientStroke.getEndPoint().createAnimation();
        this.WakelockPlusApi = baseKeyframeAnimationCreateAnimation3;
        baseKeyframeAnimationCreateAnimation3.IsEnabledMessageCompanion.add(this);
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
    }

    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.animation.content.DrawingContent
    public void draw(Canvas canvas, Matrix matrix, int i) {
        RadialGradient radialGradientFlutterError;
        if (this.WakelockPlusApiCompanion) {
            return;
        }
        getBounds(this.FlutterError, matrix, false);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == GradientType.LINEAR) {
            long jFlutterError = FlutterError();
            radialGradientFlutterError = this.ToggleMessage.FlutterError(jFlutterError);
            if (radialGradientFlutterError == null) {
                PointF pointFIsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
                PointF pointFIsEnabledMessage2 = this.WakelockPlusApi.IsEnabledMessage();
                GradientColor gradientColorIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
                LinearGradient linearGradient = new LinearGradient((int) (this.FlutterError.left + (this.FlutterError.width() / 2.0f) + pointFIsEnabledMessage.x), (int) (this.FlutterError.top + (this.FlutterError.height() / 2.0f) + pointFIsEnabledMessage.y), (int) (this.FlutterError.left + (this.FlutterError.width() / 2.0f) + pointFIsEnabledMessage2.x), (int) (this.FlutterError.top + (this.FlutterError.height() / 2.0f) + pointFIsEnabledMessage2.y), FlutterError(gradientColorIsEnabledMessage.getColors()), gradientColorIsEnabledMessage.getPositions(), Shader.TileMode.CLAMP);
                this.ToggleMessage.FlutterError(jFlutterError, linearGradient);
                radialGradientFlutterError = linearGradient;
            }
        } else {
            long jFlutterError2 = FlutterError();
            radialGradientFlutterError = this.WakelockPlusApiCodec.FlutterError(jFlutterError2);
            if (radialGradientFlutterError == null) {
                PointF pointFIsEnabledMessage3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
                PointF pointFIsEnabledMessage4 = this.WakelockPlusApi.IsEnabledMessage();
                GradientColor gradientColorIsEnabledMessage2 = this.IsEnabledMessage.IsEnabledMessage();
                int[] iArrFlutterError = FlutterError(gradientColorIsEnabledMessage2.getColors());
                float[] positions = gradientColorIsEnabledMessage2.getPositions();
                RadialGradient radialGradient = new RadialGradient((int) (this.FlutterError.left + (this.FlutterError.width() / 2.0f) + pointFIsEnabledMessage3.x), (int) (this.FlutterError.top + (this.FlutterError.height() / 2.0f) + pointFIsEnabledMessage3.y), (float) Math.hypot(((int) ((this.FlutterError.left + (this.FlutterError.width() / 2.0f)) + pointFIsEnabledMessage4.x)) - r7, ((int) ((this.FlutterError.top + (this.FlutterError.height() / 2.0f)) + pointFIsEnabledMessage4.y)) - r1), iArrFlutterError, positions, Shader.TileMode.CLAMP);
                this.WakelockPlusApiCodec.FlutterError(jFlutterError2, radialGradient);
                radialGradientFlutterError = radialGradient;
            }
        }
        this.IsEnabledMessageCompanion.setShader(radialGradientFlutterError);
        super.draw(canvas, matrix, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int[] FlutterError(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.Messages_gKt;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.content.BaseStrokeContent, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        super.addValueCallback(t, lottieValueCallback);
        if (t == LottieProperty.FlutterError) {
            if (lottieValueCallback == null) {
                if (this.Messages_gKt != null) {
                    this.ColorUtilsCompanion.removeAnimation(this.Messages_gKt);
                }
                this.Messages_gKt = null;
            } else {
                ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
                this.Messages_gKt = valueCallbackKeyframeAnimation;
                valueCallbackKeyframeAnimation.IsEnabledMessageCompanion.add(this);
                this.ColorUtilsCompanion.addAnimation(this.Messages_gKt);
            }
        }
    }

    private int FlutterError() {
        int iRound = Math.round(this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage * this.ColorUtils);
        int iRound2 = Math.round(this.WakelockPlusApi.IsEnabledMessage * this.ColorUtils);
        int iRound3 = Math.round(this.IsEnabledMessage.IsEnabledMessage * this.ColorUtils);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.ToggleMessageCompanion;
    }
}
