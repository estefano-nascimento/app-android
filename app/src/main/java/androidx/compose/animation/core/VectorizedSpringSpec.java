package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tB!\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bJ(\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00178WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0018R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015"}, d2 = {"Landroidx/compose/animation/core/VectorizedSpringSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "", "p0", "p1", "p2", "<init>", "(FFLandroidx/compose/animation/core/AnimationVector;)V", "Landroidx/compose/animation/core/Animations;", "(FFLandroidx/compose/animation/core/Animations;)V", "", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "ColorUtils", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "p3", "IsEnabledMessageCompanion", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorizedSpringSpec<V extends AnimationVector> implements VectorizedFiniteAnimationSpec<V> {

    /* JADX INFO: renamed from: ColorUtils */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage */
    private final float FlutterError;
    private final /* synthetic */ VectorizedFloatAnimationSpec<V> IsEnabledMessageCompanion;

    private VectorizedSpringSpec(float f, float f2, Animations animations) {
        this.FlutterError = f;
        this.ColorUtilsCompanion = f2;
        this.IsEnabledMessageCompanion = new VectorizedFloatAnimationSpec<>(animations);
    }

    public VectorizedSpringSpec(float f, float f2, V v) {
        this(f, f2, VectorizedAnimationSpecKt.IsEnabledMessage(v, f, f2));
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final boolean ColorUtils() {
        return VectorizedFiniteAnimationSpec.CC.FlutterError();
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessage(long p0, V p1, V p2, V p3) {
        return (V) this.IsEnabledMessageCompanion.IsEnabledMessage(p0, p1, p2, p3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessageCompanion(long p0, V p1, V p2, V p3) {
        return (V) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0, p1, p2, p3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V ColorUtils(V p0, V p1, V p2) {
        return (V) this.IsEnabledMessageCompanion.ColorUtils(p0, p1, p2);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final long ColorUtilsCompanion(V p0, V p1, V p2) {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0, p1, p2);
    }
}
