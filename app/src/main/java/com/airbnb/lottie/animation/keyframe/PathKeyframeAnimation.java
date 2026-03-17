package com.airbnb.lottie.animation.keyframe;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {
    private PathMeasure ColorUtilsCompanion;
    private final float[] Messages_gKt;
    private PathKeyframe ToggleMessage;
    private final PointF WakelockPlusApiCompanion;

    public PathKeyframeAnimation(List<? extends Keyframe<PointF>> list) {
        super(list);
        this.WakelockPlusApiCompanion = new PointF();
        this.Messages_gKt = new float[2];
        this.ColorUtilsCompanion = new PathMeasure();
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
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v4 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final /* synthetic */ java.lang.Object ColorUtilsCompanion(com.airbnb.lottie.value.Keyframe r11, float r12) {
        /*
            r10 = this;
            r0 = r11
            com.airbnb.lottie.animation.keyframe.PathKeyframe r0 = (com.airbnb.lottie.animation.keyframe.PathKeyframe) r0
            android.graphics.Path r1 = r0.FlutterError
            if (r1 != 0) goto Lc
            T r11 = r11.ToggleMessage
            android.graphics.PointF r11 = (android.graphics.PointF) r11
            return r11
        Lc:
            com.airbnb.lottie.value.LottieValueCallback<A> r11 = r10.ColorUtils
            if (r11 == 0) goto L34
            com.airbnb.lottie.value.LottieValueCallback<A> r11 = r10.ColorUtils
            float r3 = r0.WakelockPlusApi
            java.lang.Float r2 = r0.IsEnabledMessageCompanion
            float r4 = r2.floatValue()
            T r5 = r0.ToggleMessage
            T r6 = r0.ColorUtils
            float r7 = r10.FlutterError()
            float r9 = r10.IsEnabledMessage
            com.airbnb.lottie.value.LottieFrameInfo<T> r2 = r11.ColorUtilsCompanion
            r8 = r12
            com.airbnb.lottie.value.LottieFrameInfo r2 = r2.ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r11 = r11.IsEnabledMessage(r2)
            android.graphics.PointF r11 = (android.graphics.PointF) r11
            if (r11 == 0) goto L34
            return r11
        L34:
            com.airbnb.lottie.animation.keyframe.PathKeyframe r11 = r10.ToggleMessage
            r2 = 0
            if (r11 == r0) goto L40
            android.graphics.PathMeasure r11 = r10.ColorUtilsCompanion
            r11.setPath(r1, r2)
            r10.ToggleMessage = r0
        L40:
            android.graphics.PathMeasure r11 = r10.ColorUtilsCompanion
            float r0 = r11.getLength()
            float r12 = r12 * r0
            float[] r0 = r10.Messages_gKt
            r1 = 0
            r11.getPosTan(r12, r0, r1)
            android.graphics.PointF r11 = r10.WakelockPlusApiCompanion
            float[] r12 = r10.Messages_gKt
            r0 = r12[r2]
            r1 = 1
            r12 = r12[r1]
            r11.set(r0, r12)
            android.graphics.PointF r11 = r10.WakelockPlusApiCompanion
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.keyframe.PathKeyframeAnimation.ColorUtilsCompanion(com.airbnb.lottie.value.Keyframe, float):java.lang.Object");
    }
}
