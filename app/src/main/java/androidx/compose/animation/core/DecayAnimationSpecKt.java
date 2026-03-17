package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a'\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u0007¢\u0006\u0004\b\u0004\u0010\b"}, d2 = {"Landroidx/compose/animation/core/DecayAnimationSpec;", "", "p0", "p1", "IsEnabledMessage", "(Landroidx/compose/animation/core/DecayAnimationSpec;F)F", "T", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "(Landroidx/compose/animation/core/FloatDecayAnimationSpec;)Landroidx/compose/animation/core/DecayAnimationSpec;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DecayAnimationSpecKt {
    public static final float IsEnabledMessage(DecayAnimationSpec<Float> decayAnimationSpec, float f) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        VectorConvertersKt.ToggleMessageCompanion();
        return ((AnimationVector1D) decayAnimationSpec.ColorUtils().FlutterError(AnimationVectorsKt.FlutterError(0.0f), AnimationVectorsKt.FlutterError(f))).ColorUtils;
    }

    public static final <T> DecayAnimationSpec<T> IsEnabledMessage(FloatDecayAnimationSpec floatDecayAnimationSpec) {
        return new DecayAnimationSpecImpl(floatDecayAnimationSpec);
    }

    public static /* synthetic */ DecayAnimationSpec IsEnabledMessageCompanion() {
        return new DecayAnimationSpecImpl(new FloatExponentialDecaySpec(1.0f, 0.1f));
    }
}
