package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0010\u0011B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec;", "T", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "p0", "<init>", "(Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;)V", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/TwoWayConverter;", "Landroidx/compose/animation/core/VectorizedKeyframesSpec;", "IsEnabledMessageCompanion", "(Landroidx/compose/animation/core/TwoWayConverter;)Landroidx/compose/animation/core/VectorizedKeyframesSpec;", "ColorUtils", "Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "FlutterError", "KeyframeEntity", "KeyframesSpecConfig"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KeyframesSpec<T> implements DurationBasedAnimationSpec<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final KeyframesSpecConfig<T> FlutterError;

    public KeyframesSpec(KeyframesSpecConfig<T> keyframesSpecConfig) {
        this.FlutterError = keyframesSpecConfig;
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "T", "Landroidx/compose/animation/core/KeyframesSpecBaseConfig;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class KeyframesSpecConfig<T> extends KeyframesSpecBaseConfig<T, KeyframeEntity<T>> {
        public KeyframesSpecConfig() {
            super(null);
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public final /* synthetic */ KeyframeBaseEntity FlutterError(Object obj) {
            return new KeyframeEntity(obj, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    @Override // androidx.compose.animation.core.AnimationSpec
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedKeyframesSpec<V> IsEnabledMessage(androidx.compose.animation.core.TwoWayConverter<T, V> r18) {
        /*
            r17 = this;
            r0 = r17
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r2 = r0.FlutterError
            androidx.collection.MutableIntObjectMap r2 = r2.IsEnabledMessageCompanion()
            androidx.collection.IntObjectMap r2 = (androidx.collection.IntObjectMap) r2
            int[] r3 = r2.IsEnabledMessageCompanion
            java.lang.Object[] r4 = r2.ColorUtils
            long[] r2 = r2.ColorUtilsCompanion
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L6d
            r7 = 0
        L1d:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L68
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L37:
            if (r12 >= r10) goto L66
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L62
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r13 = (androidx.compose.animation.core.KeyframesSpec.KeyframeEntity) r13
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            kotlin.jvm.functions.Function1 r15 = r18.ColorUtilsCompanion()
            T r6 = r13.ColorUtilsCompanion
            java.lang.Object r6 = r15.invoke(r6)
            androidx.compose.animation.core.Easing r13 = r13.IsEnabledMessage
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r13)
            r1.put(r14, r6)
        L62:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L37
        L66:
            if (r10 != r11) goto L6d
        L68:
            if (r7 == r5) goto L6d
            int r7 = r7 + 1
            goto L1d
        L6d:
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r2 = r0.FlutterError
            int r2 = r2.ColorUtils
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r3 = r0.FlutterError
            int r3 = r3.IsEnabledMessageCompanion
            androidx.compose.animation.core.VectorizedKeyframesSpec r4 = new androidx.compose.animation.core.VectorizedKeyframesSpec
            r4.<init>(r1, r2, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.KeyframesSpec.ColorUtilsCompanion(androidx.compose.animation.core.TwoWayConverter):androidx.compose.animation.core.VectorizedKeyframesSpec");
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "T", "Landroidx/compose/animation/core/KeyframeBaseEntity;", "p0", "Landroidx/compose/animation/core/Easing;", "p1", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/Easing;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class KeyframeEntity<T> extends KeyframeBaseEntity<T> {
        public /* synthetic */ KeyframeEntity(Object obj, Easing easing, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i & 2) != 0 ? EasingKt.FlutterError() : easing);
        }

        private KeyframeEntity(T t, Easing easing) {
            super(t, easing, null);
        }

        public final boolean equals(Object p0) {
            if (p0 instanceof KeyframeEntity) {
                KeyframeEntity keyframeEntity = (KeyframeEntity) p0;
                if (Intrinsics.areEqual(keyframeEntity.FlutterError(), FlutterError()) && Intrinsics.areEqual(keyframeEntity.IsEnabledMessage, this.IsEnabledMessage)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            T tFlutterError = FlutterError();
            return ((tFlutterError != null ? tFlutterError.hashCode() : 0) * 31) + this.IsEnabledMessage.hashCode();
        }
    }
}
