package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ColorKeyframeAnimation extends KeyframeAnimation<Integer> {
    public ColorKeyframeAnimation(List<Keyframe<Integer>> list) {
        super(list);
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
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v10 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    private int FlutterError(com.airbnb.lottie.value.Keyframe<java.lang.Integer> r12, float r13) {
        /*
            r11 = this;
            T r0 = r12.ToggleMessage
            if (r0 == 0) goto L54
            T r0 = r12.ColorUtils
            if (r0 == 0) goto L54
            T r0 = r12.ToggleMessage
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            T r1 = r12.ColorUtils
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.airbnb.lottie.value.LottieValueCallback<A> r2 = r11.ColorUtils
            if (r2 == 0) goto L48
            com.airbnb.lottie.value.LottieValueCallback<A> r2 = r11.ColorUtils
            float r4 = r12.WakelockPlusApi
            java.lang.Float r12 = r12.IsEnabledMessageCompanion
            float r5 = r12.floatValue()
            float r9 = r11.FlutterError()
            float r10 = r11.IsEnabledMessage
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            com.airbnb.lottie.value.LottieFrameInfo<T> r3 = r2.ColorUtilsCompanion
            r8 = r13
            com.airbnb.lottie.value.LottieFrameInfo r12 = r3.ColorUtilsCompanion(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r12 = r2.IsEnabledMessage(r12)
            java.lang.Integer r12 = (java.lang.Integer) r12
            if (r12 == 0) goto L48
            int r12 = r12.intValue()
            return r12
        L48:
            r12 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r12 = com.airbnb.lottie.utils.MiscUtils.IsEnabledMessage(r13, r12, r2)
            int r12 = com.airbnb.lottie.utils.GammaEvaluator.FlutterError(r12, r0, r1)
            return r12
        L54:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Missing values for keyframe."
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation.FlutterError(com.airbnb.lottie.value.Keyframe, float):int");
    }

    public final int Messages_gKt() {
        return FlutterError(ColorUtils(), ColorUtilsCompanion());
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    final /* synthetic */ Object ColorUtilsCompanion(Keyframe keyframe, float f) {
        return Integer.valueOf(FlutterError(keyframe, f));
    }
}
