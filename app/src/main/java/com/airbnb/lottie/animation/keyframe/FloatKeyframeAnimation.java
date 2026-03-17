package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FloatKeyframeAnimation extends KeyframeAnimation<Float> {
    public FloatKeyframeAnimation(List<Keyframe<Float>> list) {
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
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v8 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    private float FlutterError(com.airbnb.lottie.value.Keyframe<java.lang.Float> r10, float r11) {
        /*
            r9 = this;
            T r0 = r10.ToggleMessage
            if (r0 == 0) goto L60
            T r0 = r10.ColorUtils
            if (r0 == 0) goto L60
            com.airbnb.lottie.value.LottieValueCallback<A> r0 = r9.ColorUtils
            if (r0 == 0) goto L34
            com.airbnb.lottie.value.LottieValueCallback<A> r0 = r9.ColorUtils
            float r2 = r10.WakelockPlusApi
            java.lang.Float r1 = r10.IsEnabledMessageCompanion
            float r3 = r1.floatValue()
            T r4 = r10.ToggleMessage
            T r5 = r10.ColorUtils
            float r7 = r9.FlutterError()
            float r8 = r9.IsEnabledMessage
            com.airbnb.lottie.value.LottieFrameInfo<T> r1 = r0.ColorUtilsCompanion
            r6 = r11
            com.airbnb.lottie.value.LottieFrameInfo r1 = r1.ColorUtilsCompanion(r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r0 = r0.IsEnabledMessage(r1)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L34
            float r10 = r0.floatValue()
            return r10
        L34:
            float r0 = r10.WakelockPlusApiCompanioncodec2
            r1 = -898407689(0xffffffffca7362f7, float:-3987645.8)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L47
            T r0 = r10.ToggleMessage
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            r10.WakelockPlusApiCompanioncodec2 = r0
        L47:
            float r0 = r10.WakelockPlusApiCompanioncodec2
            float r2 = r10.ColorUtilsCompanion
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L59
            T r1 = r10.ColorUtils
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            r10.ColorUtilsCompanion = r1
        L59:
            float r10 = r10.ColorUtilsCompanion
            float r10 = com.airbnb.lottie.utils.MiscUtils.IsEnabledMessageCompanion(r0, r10, r11)
            return r10
        L60:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Missing values for keyframe."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation.FlutterError(com.airbnb.lottie.value.Keyframe, float):float");
    }

    public final float ToggleMessage() {
        return FlutterError(ColorUtils(), ColorUtilsCompanion());
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    final /* synthetic */ Object ColorUtilsCompanion(Keyframe keyframe, float f) {
        return Float.valueOf(FlutterError(keyframe, f));
    }
}
