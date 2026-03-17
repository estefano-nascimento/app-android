package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\tJ'\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0016\u0010\u0014\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0016\u0010\u000f\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0016\u0010\u0017\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016"}, d2 = {"Landroidx/compose/animation/core/VectorizedFloatAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "Landroidx/compose/animation/core/FloatAnimationSpec;", "p0", "<init>", "(Landroidx/compose/animation/core/FloatAnimationSpec;)V", "Landroidx/compose/animation/core/Animations;", "(Landroidx/compose/animation/core/Animations;)V", "p1", "p2", "", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "ColorUtils", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "p3", "IsEnabledMessageCompanion", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "IsEnabledMessage", "Landroidx/compose/animation/core/Animations;", "Landroidx/compose/animation/core/AnimationVector;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorizedFloatAnimationSpec<V extends AnimationVector> implements VectorizedFiniteAnimationSpec<V> {
    private V ColorUtils;
    private V FlutterError;
    private V IsEnabledMessage;
    private final Animations IsEnabledMessageCompanion;

    public VectorizedFloatAnimationSpec(Animations animations) {
        this.IsEnabledMessageCompanion = animations;
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.VectorizedFloatAnimationSpec$1 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/animation/core/VectorizedFloatAnimationSpec$1;", "Landroidx/compose/animation/core/Animations;", "", "p0", "Landroidx/compose/animation/core/FloatAnimationSpec;", "ColorUtils", "(I)Landroidx/compose/animation/core/FloatAnimationSpec;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 implements Animations {
        AnonymousClass1() {
        }

        @Override // androidx.compose.animation.core.Animations
        public final FloatAnimationSpec ColorUtils(int p0) {
            return floatAnimationSpec;
        }
    }

    public VectorizedFloatAnimationSpec(FloatAnimationSpec floatAnimationSpec) {
        this(new Animations() { // from class: androidx.compose.animation.core.VectorizedFloatAnimationSpec.1
            AnonymousClass1() {
            }

            @Override // androidx.compose.animation.core.Animations
            public final FloatAnimationSpec ColorUtils(int p0) {
                return floatAnimationSpec;
            }
        });
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessageCompanion(long p0, V p1, V p2, V p3) {
        if (this.ColorUtils == null) {
            this.ColorUtils = (V) AnimationVectorsKt.FlutterError(p1);
        }
        V v = this.ColorUtils;
        if (v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            v = null;
        }
        int isEnabledMessage = v.getFlutterError();
        for (int i = 0; i < isEnabledMessage; i++) {
            V v2 = this.ColorUtils;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                v2 = null;
            }
            v2.FlutterError(i, this.IsEnabledMessageCompanion.ColorUtils(i).ColorUtils(p0, p1.FlutterError(i), p2.FlutterError(i), p3.FlutterError(i)));
        }
        V v3 = this.ColorUtils;
        if (v3 != null) {
            return v3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessage(long p0, V p1, V p2, V p3) {
        if (this.FlutterError == null) {
            this.FlutterError = (V) AnimationVectorsKt.FlutterError(p3);
        }
        V v = this.FlutterError;
        if (v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            v = null;
        }
        int isEnabledMessage = v.getFlutterError();
        for (int i = 0; i < isEnabledMessage; i++) {
            V v2 = this.FlutterError;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                v2 = null;
            }
            v2.FlutterError(i, this.IsEnabledMessageCompanion.ColorUtils(i).IsEnabledMessageCompanion(p0, p1.FlutterError(i), p2.FlutterError(i), p3.FlutterError(i)));
        }
        V v3 = this.FlutterError;
        if (v3 != null) {
            return v3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V ColorUtils(V p0, V p1, V p2) {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = (V) AnimationVectorsKt.FlutterError(p2);
        }
        V v = this.IsEnabledMessage;
        if (v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            v = null;
        }
        int isEnabledMessage = v.getFlutterError();
        for (int i = 0; i < isEnabledMessage; i++) {
            V v2 = this.IsEnabledMessage;
            if (v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                v2 = null;
            }
            v2.FlutterError(i, this.IsEnabledMessageCompanion.ColorUtils(i).FlutterError(p0.FlutterError(i), p1.FlutterError(i), p2.FlutterError(i)));
        }
        V v3 = this.IsEnabledMessage;
        if (v3 != null) {
            return v3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final long ColorUtilsCompanion(V p0, V p1, V p2) {
        Iterator<Integer> it = RangesKt.until(0, p0.getFlutterError()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            jMax = Math.max(jMax, this.IsEnabledMessageCompanion.ColorUtils(iNextInt).ColorUtilsCompanion(p0.FlutterError(iNextInt), p1.FlutterError(iNextInt), p2.FlutterError(iNextInt)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ boolean ColorUtils() {
        return VectorizedFiniteAnimationSpec.CC.FlutterError();
    }
}
