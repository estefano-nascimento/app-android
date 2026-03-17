package androidx.compose.animation.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aC\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "", "p0", "ColorUtils", "(Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;J)J", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "p1", "p2", "p3", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/VectorizedAnimationSpec;JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VectorizedAnimationSpecKt {
    public static final <V extends AnimationVector> V ColorUtilsCompanion(VectorizedAnimationSpec<V> vectorizedAnimationSpec, long j, V v, V v2, V v3) {
        return (V) vectorizedAnimationSpec.IsEnabledMessageCompanion(j * 1000000, v, v2, v3);
    }

    public static final long ColorUtils(VectorizedDurationBasedAnimationSpec<?> vectorizedDurationBasedAnimationSpec, long j) {
        return RangesKt.coerceIn(j - ((long) vectorizedDurationBasedAnimationSpec.getColorUtils()), 0L, vectorizedDurationBasedAnimationSpec.ColorUtilsCompanion());
    }

    public static final /* synthetic */ Animations IsEnabledMessage(final AnimationVector animationVector, final float f, final float f2) {
        if (animationVector != null) {
            return new Animations(animationVector, f, f2) { // from class: androidx.compose.animation.core.VectorizedAnimationSpecKt$createSpringAnimations$1

                /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
                private final List<FloatSpringSpec> ColorUtils;

                /* JADX WARN: Incorrect types in method signature: (TV;FF)V */
                {
                    IntRange intRangeUntil = RangesKt.until(0, animationVector.getFlutterError());
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                    Iterator<Integer> it = intRangeUntil.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new FloatSpringSpec(f, f2, animationVector.FlutterError(((IntIterator) it).nextInt())));
                    }
                    this.ColorUtils = arrayList;
                }

                @Override // androidx.compose.animation.core.Animations
                public final /* synthetic */ FloatAnimationSpec ColorUtils(int i) {
                    return this.ColorUtils.get(i);
                }
            };
        }
        return new Animations(f, f2) { // from class: androidx.compose.animation.core.VectorizedAnimationSpecKt$createSpringAnimations$2

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final FloatSpringSpec IsEnabledMessage;

            {
                this.IsEnabledMessage = new FloatSpringSpec(f, f2, 0.0f, 4, null);
            }

            @Override // androidx.compose.animation.core.Animations
            public final /* bridge */ /* synthetic */ FloatAnimationSpec ColorUtils(int i) {
                return this.IsEnabledMessage;
            }
        };
    }
}
