package androidx.compose.animation.core;

import androidx.compose.animation.core.KeyframesSpec;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u000eJ3\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/animation/core/KeyframesWithSplineSpec;", "T", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/TwoWayConverter;", "p0", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/TwoWayConverter;)Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;", "FlutterError", "Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;", "IsEnabledMessage", "KeyframesWithSplineSpecConfig"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KeyframesWithSplineSpec<T> implements DurationBasedAnimationSpec<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final KeyframesWithSplineSpecConfig<T> IsEnabledMessage;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;", "T", "Landroidx/compose/animation/core/KeyframesSpecBaseConfig;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class KeyframesWithSplineSpecConfig<T> extends KeyframesSpecBaseConfig<T, KeyframesSpec.KeyframeEntity<T>> {
        public KeyframesWithSplineSpecConfig() {
            super(null);
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public final /* synthetic */ KeyframeBaseEntity FlutterError(Object obj) {
            return new KeyframesSpec.KeyframeEntity(obj, null, 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    @Override // androidx.compose.animation.core.AnimationSpec
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> IsEnabledMessage(androidx.compose.animation.core.TwoWayConverter<T, V> r19) {
        /*
            r18 = this;
            r0 = r18
            androidx.collection.MutableIntList r1 = new androidx.collection.MutableIntList
            r2 = 0
            r3 = 1
            r4 = 0
            r1.<init>(r2, r3, r4)
            androidx.collection.MutableIntObjectMap r5 = new androidx.collection.MutableIntObjectMap
            r5.<init>(r2, r3, r4)
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r3 = r0.IsEnabledMessage
            androidx.collection.MutableIntObjectMap r3 = r3.IsEnabledMessageCompanion()
            androidx.collection.IntObjectMap r3 = (androidx.collection.IntObjectMap) r3
            int[] r4 = r3.IsEnabledMessageCompanion
            java.lang.Object[] r6 = r3.ColorUtils
            long[] r3 = r3.ColorUtilsCompanion
            int r7 = r3.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L70
            r8 = r2
        L23:
            r9 = r3[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L6a
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r2
        L3d:
            if (r13 >= r11) goto L68
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L63
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r4[r14]
            r14 = r6[r14]
            androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r14 = (androidx.compose.animation.core.KeyframesSpec.KeyframeEntity) r14
            r1.IsEnabledMessage(r15)
            kotlin.jvm.functions.Function1 r2 = r19.ColorUtilsCompanion()
            java.lang.Object r14 = r14.FlutterError()
            java.lang.Object r2 = r2.invoke(r14)
            r5.ColorUtils(r15, r2)
        L63:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            r2 = 0
            goto L3d
        L68:
            if (r11 != r12) goto L70
        L6a:
            if (r8 == r7) goto L70
            int r8 = r8 + 1
            r2 = 0
            goto L23
        L70:
            int[] r2 = r1.IsEnabledMessage
            int r3 = r1.IsEnabledMessageCompanion
            r4 = 0
            kotlin.collections.ArraysKt.sort(r2, r4, r3)
            androidx.collection.IntList r1 = (androidx.collection.IntList) r1
            androidx.collection.IntObjectMap r5 = (androidx.collection.IntObjectMap) r5
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r2 = r0.IsEnabledMessage
            int r2 = r2.ColorUtils
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r3 = r0.IsEnabledMessage
            int r3 = r3.IsEnabledMessageCompanion
            androidx.compose.animation.core.VectorizedMonoSplineKeyframesSpec r4 = new androidx.compose.animation.core.VectorizedMonoSplineKeyframesSpec
            r4.<init>(r1, r5, r2, r3)
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r4 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.KeyframesWithSplineSpec.IsEnabledMessage(androidx.compose.animation.core.TwoWayConverter):androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec");
    }
}
