package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B9\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0014\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R,\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0016\u0010\u000f\u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0016\u0010\u0018\u001a\u00028\u00008\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017"}, d2 = {"Landroidx/compose/animation/core/VectorizedKeyframesSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "", "", "Lkotlin/Pair;", "Landroidx/compose/animation/core/Easing;", "p0", "p1", "p2", "<init>", "(Ljava/util/Map;II)V", "", "p3", "IsEnabledMessageCompanion", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "IsEnabledMessage", "ColorUtilsCompanion", "I", "FlutterError", "()I", "Ljava/util/Map;", "Landroidx/compose/animation/core/AnimationVector;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorizedKeyframesSpec<V extends AnimationVector> implements VectorizedDurationBasedAnimationSpec<V> {
    private V ColorUtils;
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private final Map<Integer, Pair<V, Easing>> IsEnabledMessage;
    private V IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public VectorizedKeyframesSpec(Map<Integer, ? extends Pair<? extends V, ? extends Easing>> map, int i, int i2) {
        this.IsEnabledMessage = map;
        this.FlutterError = i;
        this.ColorUtilsCompanion = i2;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessageCompanion(long p0, V p1, V p2, V p3) {
        int iColorUtils = (int) VectorizedAnimationSpecKt.ColorUtils(this, p0 / 1000000);
        if (this.IsEnabledMessage.containsKey(Integer.valueOf(iColorUtils))) {
            return (V) ((Pair) MapsKt.getValue(this.IsEnabledMessage, Integer.valueOf(iColorUtils))).getFirst();
        }
        if (iColorUtils >= getFlutterError()) {
            return p2;
        }
        if (iColorUtils <= 0) {
            return p1;
        }
        int flutterError = getFlutterError();
        Easing easingFlutterError = EasingKt.FlutterError();
        int i = 0;
        V first = p1;
        int i2 = 0;
        for (Map.Entry<Integer, Pair<V, Easing>> entry : this.IsEnabledMessage.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Pair<V, Easing> value = entry.getValue();
            if (iColorUtils > iIntValue && iIntValue >= i2) {
                first = value.getFirst();
                easingFlutterError = value.getSecond();
                i2 = iIntValue;
            } else if (iColorUtils < iIntValue && iIntValue <= flutterError) {
                p2 = value.getFirst();
                flutterError = iIntValue;
            }
        }
        float fColorUtils = easingFlutterError.ColorUtils((iColorUtils - i2) / (flutterError - i2));
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = (V) AnimationVectorsKt.FlutterError(p1);
            this.ColorUtils = (V) AnimationVectorsKt.FlutterError(p1);
        }
        int flutterError2 = first.getFlutterError();
        while (true) {
            V v = null;
            if (i >= flutterError2) {
                break;
            }
            V v2 = this.IsEnabledMessageCompanion;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                v = v2;
            }
            v.FlutterError(i, VectorConvertersKt.IsEnabledMessage(first.FlutterError(i), p2.FlutterError(i), fColorUtils));
            i++;
        }
        V v3 = this.IsEnabledMessageCompanion;
        if (v3 != null) {
            return v3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessage(long p0, V p1, V p2, V p3) {
        long jColorUtils = VectorizedAnimationSpecKt.ColorUtils(this, p0 / 1000000);
        if (jColorUtils <= 0) {
            return p3;
        }
        VectorizedKeyframesSpec<V> vectorizedKeyframesSpec = this;
        AnimationVector animationVectorColorUtilsCompanion = VectorizedAnimationSpecKt.ColorUtilsCompanion(vectorizedKeyframesSpec, jColorUtils - 1, p1, p2, p3);
        AnimationVector animationVectorColorUtilsCompanion2 = VectorizedAnimationSpecKt.ColorUtilsCompanion(vectorizedKeyframesSpec, jColorUtils, p1, p2, p3);
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = (V) AnimationVectorsKt.FlutterError(p1);
            this.ColorUtils = (V) AnimationVectorsKt.FlutterError(p1);
        }
        int flutterError = animationVectorColorUtilsCompanion.getFlutterError();
        int i = 0;
        while (true) {
            V v = null;
            if (i >= flutterError) {
                break;
            }
            V v2 = this.ColorUtils;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                v = v2;
            }
            v.FlutterError(i, (animationVectorColorUtilsCompanion.FlutterError(i) - animationVectorColorUtilsCompanion2.FlutterError(i)) * 1000.0f);
            i++;
        }
        V v3 = this.ColorUtils;
        if (v3 != null) {
            return v3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ boolean ColorUtils() {
        return VectorizedFiniteAnimationSpec.CC.FlutterError();
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ AnimationVector ColorUtils(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return VectorizedAnimationSpec.CC.IsEnabledMessage(this, animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ long ColorUtilsCompanion(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return VectorizedDurationBasedAnimationSpec.CC.FlutterError(this);
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
