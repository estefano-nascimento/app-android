package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\b\u001a\u00020\u00078\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/FinalSnappingItem;", "p0", "", "p1", "p2", "IsEnabledMessageCompanion", "(IFF)F", "Landroidx/compose/ui/unit/Dp;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnapFlingBehaviorKt {
    private static final float ColorUtilsCompanion = Dp.FlutterError(400.0f);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object ColorUtils(final androidx.compose.foundation.gestures.ScrollScope r21, float r22, final float r23, androidx.compose.animation.core.AnimationState r24, androidx.compose.animation.core.AnimationSpec r25, final kotlin.jvm.functions.Function1 r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.ColorUtils(androidx.compose.foundation.gestures.ScrollScope, float, float, androidx.compose.animation.core.AnimationState, androidx.compose.animation.core.AnimationSpec, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object FlutterError(final androidx.compose.foundation.gestures.ScrollScope r5, final float r6, androidx.compose.animation.core.AnimationState r7, androidx.compose.animation.core.DecayAnimationSpec r8, final kotlin.jvm.functions.Function1 r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1 r0 = (androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.IsEnabledMessage
            int r10 = r10 + r2
            r0.IsEnabledMessage = r10
            goto L19
        L14:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1 r0 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            float r6 = r0.IsEnabledMessageCompanion
            java.lang.Object r5 = r0.FlutterError
            kotlin.jvm.internal.Ref$FloatRef r5 = (kotlin.jvm.internal.Ref.FloatRef) r5
            java.lang.Object r7 = r0.ColorUtils
            androidx.compose.animation.core.AnimationState r7 = (androidx.compose.animation.core.AnimationState) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L77
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.internal.Ref$FloatRef r10 = new kotlin.jvm.internal.Ref$FloatRef
            r10.<init>()
            androidx.compose.animation.core.TwoWayConverter<T, V extends androidx.compose.animation.core.AnimationVector> r2 = r7.ColorUtilsCompanion
            kotlin.jvm.functions.Function1 r2 = r2.FlutterError()
            V extends androidx.compose.animation.core.AnimationVector r4 = r7.ToggleMessage
            java.lang.Object r2 = r2.invoke(r4)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L5d
            r2 = r3
            goto L5e
        L5d:
            r2 = 0
        L5e:
            androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$2 r4 = new androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt$animateDecay$2
            r4.<init>()
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r0.ColorUtils = r7
            r0.FlutterError = r10
            r0.IsEnabledMessageCompanion = r6
            r0.IsEnabledMessage = r3
            r5 = r2 ^ 1
            java.lang.Object r5 = androidx.compose.animation.core.SuspendAnimationKt.FlutterError(r7, r8, r5, r4, r0)
            if (r5 != r1) goto L76
            return r1
        L76:
            r5 = r10
        L77:
            float r5 = r5.element
            float r6 = r6 - r5
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r6)
            androidx.compose.foundation.gestures.snapping.AnimationResult r6 = new androidx.compose.foundation.gestures.snapping.AnimationResult
            r6.<init>(r5, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.FlutterError(androidx.compose.foundation.gestures.ScrollScope, float, androidx.compose.animation.core.AnimationState, androidx.compose.animation.core.DecayAnimationSpec, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final float IsEnabledMessageCompanion(int r2, float r3, float r4) {
        /*
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.INSTANCE
            int r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion.IsEnabledMessageCompanion()
            boolean r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.ColorUtils(r2, r0)
            r1 = 0
            if (r0 == 0) goto L1a
            float r2 = java.lang.Math.abs(r4)
            float r0 = java.lang.Math.abs(r3)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L36
            goto L26
        L1a:
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.INSTANCE
            int r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion.ColorUtils()
            boolean r0 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.ColorUtils(r2, r0)
            if (r0 == 0) goto L28
        L26:
            r3 = r4
            goto L36
        L28:
            androidx.compose.foundation.gestures.snapping.FinalSnappingItem$Companion r4 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.INSTANCE
            int r4 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.Companion.ColorUtilsCompanion()
            boolean r2 = androidx.compose.foundation.gestures.snapping.FinalSnappingItem.ColorUtils(r2, r4)
            if (r2 == 0) goto L35
            goto L36
        L35:
            r3 = r1
        L36:
            r2 = 2139095040(0x7f800000, float:Infinity)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L44
            r2 = -8388608(0xffffffffff800000, float:-Infinity)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 != 0) goto L43
            goto L44
        L43:
            r1 = r3
        L44:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.IsEnabledMessageCompanion(int, float, float):float");
    }

    public static final /* synthetic */ void IsEnabledMessage(AnimationScope animationScope, ScrollScope scrollScope, Function1 function1, float f) {
        float fIsEnabledMessageCompanion = scrollScope.IsEnabledMessageCompanion(f);
        function1.invoke(Float.valueOf(fIsEnabledMessageCompanion));
        if (Math.abs(f - fIsEnabledMessageCompanion) > 0.5f) {
            animationScope.IsEnabledMessage(false);
            animationScope.ColorUtils.invoke();
        }
    }

    public static final /* synthetic */ float ColorUtilsCompanion(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return f2 > 0.0f ? RangesKt.coerceAtMost(f, f2) : RangesKt.coerceAtLeast(f, f2);
    }

    public static final float IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
