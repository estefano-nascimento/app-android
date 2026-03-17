package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.ScaleXY;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ScaleKeyframeAnimation extends KeyframeAnimation<ScaleXY> {
    private final ScaleXY ColorUtilsCompanion;

    public ScaleKeyframeAnimation(List<Keyframe<ScaleXY>> list) {
        super(list);
        this.ColorUtilsCompanion = new ScaleXY();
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
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v8 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public final /* synthetic */ java.lang.Object ColorUtilsCompanion(com.airbnb.lottie.value.Keyframe r12, float r13) {
        /*
            r11 = this;
            T r0 = r12.ToggleMessage
            if (r0 == 0) goto L50
            T r0 = r12.ColorUtils
            if (r0 == 0) goto L50
            T r0 = r12.ToggleMessage
            com.airbnb.lottie.value.ScaleXY r0 = (com.airbnb.lottie.value.ScaleXY) r0
            T r1 = r12.ColorUtils
            r9 = r1
            com.airbnb.lottie.value.ScaleXY r9 = (com.airbnb.lottie.value.ScaleXY) r9
            com.airbnb.lottie.value.LottieValueCallback<A> r1 = r11.ColorUtils
            if (r1 == 0) goto L37
            com.airbnb.lottie.value.LottieValueCallback<A> r10 = r11.ColorUtils
            float r2 = r12.WakelockPlusApi
            java.lang.Float r12 = r12.IsEnabledMessageCompanion
            float r3 = r12.floatValue()
            float r7 = r11.FlutterError()
            float r8 = r11.IsEnabledMessage
            com.airbnb.lottie.value.LottieFrameInfo<T> r1 = r10.ColorUtilsCompanion
            r4 = r0
            r5 = r9
            r6 = r13
            com.airbnb.lottie.value.LottieFrameInfo r12 = r1.ColorUtilsCompanion(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r12 = r10.IsEnabledMessage(r12)
            com.airbnb.lottie.value.ScaleXY r12 = (com.airbnb.lottie.value.ScaleXY) r12
            if (r12 == 0) goto L37
            return r12
        L37:
            com.airbnb.lottie.value.ScaleXY r12 = r11.ColorUtilsCompanion
            float r1 = r0.FlutterError
            float r2 = r9.FlutterError
            float r1 = com.airbnb.lottie.utils.MiscUtils.IsEnabledMessageCompanion(r1, r2, r13)
            float r0 = r0.IsEnabledMessage
            float r2 = r9.IsEnabledMessage
            float r13 = com.airbnb.lottie.utils.MiscUtils.IsEnabledMessageCompanion(r0, r2, r13)
            r12.FlutterError = r1
            r12.IsEnabledMessage = r13
            com.airbnb.lottie.value.ScaleXY r12 = r11.ColorUtilsCompanion
            return r12
        L50:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Missing values for keyframe."
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.keyframe.ScaleKeyframeAnimation.ColorUtilsCompanion(com.airbnb.lottie.value.Keyframe, float):java.lang.Object");
    }
}
