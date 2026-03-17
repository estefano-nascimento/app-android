package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0012J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0011\u001a\u00020\u0015*\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u001aJ\u0014\u0010\u0016\u001a\u00020\u0015*\u00020\u001bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010\u001d\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0016\u0010'\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010(\u001a\u00020\b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollingLogic;", "", "Landroidx/compose/foundation/gestures/ScrollableState;", "p0", "Landroidx/compose/foundation/gestures/Orientation;", "p1", "Landroidx/compose/foundation/OverscrollEffect;", "p2", "", "p3", "Landroidx/compose/foundation/gestures/FlingBehavior;", "p4", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "p5", "<init>", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/OverscrollEffect;ZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "Landroidx/compose/ui/unit/Velocity;", "ColorUtilsCompanion", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "FlutterError", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessageCompanion", "(J)J", "Landroidx/compose/foundation/gestures/ScrollScope;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "(Landroidx/compose/foundation/gestures/ScrollScope;JI)J", "", "(F)J", "ColorUtils", "Landroidx/compose/foundation/gestures/FlingBehavior;", "IsEnabledMessage", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "Landroidx/compose/foundation/gestures/Orientation;", "Landroidx/compose/foundation/OverscrollEffect;", "ToggleMessage", "Z", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/gestures/ScrollableState;", "WakelockPlusApi", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollingLogic {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    FlingBehavior IsEnabledMessage;
    OverscrollEffect ColorUtilsCompanion;
    final MutableState<Boolean> FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    NestedScrollDispatcher ColorUtils;
    Orientation IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    ScrollableState WakelockPlusApi;

    public ScrollingLogic(ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, FlingBehavior flingBehavior, NestedScrollDispatcher nestedScrollDispatcher) {
        this.WakelockPlusApi = scrollableState;
        this.IsEnabledMessageCompanion = orientation;
        this.ColorUtilsCompanion = overscrollEffect;
        this.ToggleMessageCompanion = z;
        this.IsEnabledMessage = flingBehavior;
        this.ColorUtils = nestedScrollDispatcher;
    }

    public final long IsEnabledMessageCompanion(float f) {
        if (f != 0.0f) {
            return this.IsEnabledMessageCompanion == Orientation.Horizontal ? OffsetKt.ColorUtils(f, 0.0f) : OffsetKt.ColorUtils(0.0f, f);
        }
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    public final long ColorUtilsCompanion(final ScrollScope scrollScope, long j, final int i) {
        Function1<Offset, Offset> function1 = new Function1<Offset, Offset>() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$dispatchScroll$performScroll$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Offset invoke(Offset offset) {
                return Offset.ColorUtilsCompanion(ColorUtils(offset.ColorUtils));
            }

            public final long ColorUtils(long j2) {
                long jColorUtilsCompanion = this.FlutterError.ColorUtils.ColorUtilsCompanion(j2, i);
                long jColorUtilsCompanion2 = Offset.ColorUtilsCompanion(j2, jColorUtilsCompanion);
                ScrollingLogic scrollingLogic = this.FlutterError;
                long jIsEnabledMessageCompanion = Offset.IsEnabledMessageCompanion(jColorUtilsCompanion2, 0.0f, 0.0f, scrollingLogic.IsEnabledMessageCompanion == Orientation.Horizontal ? 1 : 2);
                if (scrollingLogic.ToggleMessageCompanion) {
                    jIsEnabledMessageCompanion = Offset.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -1.0f);
                }
                float fToggleMessage = scrollingLogic.IsEnabledMessageCompanion == Orientation.Horizontal ? Offset.ToggleMessage(jIsEnabledMessageCompanion) : Offset.Messages_gKt(jIsEnabledMessageCompanion);
                ScrollingLogic scrollingLogic2 = this.FlutterError;
                long jIsEnabledMessageCompanion2 = scrollingLogic2.IsEnabledMessageCompanion(scrollScope.IsEnabledMessageCompanion(fToggleMessage));
                if (scrollingLogic2.ToggleMessageCompanion) {
                    jIsEnabledMessageCompanion2 = Offset.IsEnabledMessageCompanion(jIsEnabledMessageCompanion2, -1.0f);
                }
                return Offset.ColorUtils(Offset.ColorUtils(jColorUtilsCompanion, jIsEnabledMessageCompanion2), this.FlutterError.ColorUtils.FlutterError(jIsEnabledMessageCompanion2, Offset.ColorUtilsCompanion(jColorUtilsCompanion2, jIsEnabledMessageCompanion2), i));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
        OverscrollEffect overscrollEffect = this.ColorUtilsCompanion;
        NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
        if (!NestedScrollSource.FlutterError(i, NestedScrollSource.Companion.IsEnabledMessageCompanion()) && overscrollEffect != null && IsEnabledMessageCompanion()) {
            return overscrollEffect.FlutterError(j, i, function1);
        }
        return function1.invoke(Offset.ColorUtilsCompanion(j)).ColorUtils;
    }

    private final boolean IsEnabledMessageCompanion() {
        return this.WakelockPlusApi.ColorUtils() || this.WakelockPlusApi.FlutterError();
    }

    public final long IsEnabledMessageCompanion(long p0) {
        if (this.WakelockPlusApi.ToggleMessage()) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        ScrollableState scrollableState = this.WakelockPlusApi;
        float fToggleMessage = this.IsEnabledMessageCompanion == Orientation.Horizontal ? Offset.ToggleMessage(p0) : Offset.Messages_gKt(p0);
        if (this.ToggleMessageCompanion) {
            fToggleMessage *= -1.0f;
        }
        float fIsEnabledMessage = scrollableState.IsEnabledMessage(fToggleMessage);
        if (this.ToggleMessageCompanion) {
            fIsEnabledMessage *= -1.0f;
        }
        return IsEnabledMessageCompanion(fIsEnabledMessage);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(long r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.FlutterError
            int r9 = r9 + r2
            r0.FlutterError = r9
            goto L19
        L14:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            r0.<init>(r6, r9)
        L19:
            java.lang.Object r9 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            goto L32
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            java.lang.Object r7 = r0.ColorUtilsCompanion
            androidx.compose.foundation.gestures.ScrollingLogic r7 = (androidx.compose.foundation.gestures.ScrollingLogic) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L81
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.compose.runtime.MutableState<java.lang.Boolean> r9 = r6.FlutterError
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r9.IsEnabledMessage(r2)
            androidx.compose.foundation.gestures.Orientation r9 = r6.IsEnabledMessageCompanion
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r5 = 0
            if (r9 != r2) goto L50
            long r7 = androidx.compose.ui.unit.Velocity.ColorUtils(r7, r5, r5, r4)
            goto L54
        L50:
            long r7 = androidx.compose.ui.unit.Velocity.ColorUtils(r7, r5, r5, r3)
        L54:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r9 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1
            r2 = 0
            r9.<init>(r6, r2)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            androidx.compose.foundation.OverscrollEffect r2 = r6.ColorUtilsCompanion
            if (r2 == 0) goto L71
            boolean r5 = r6.IsEnabledMessageCompanion()
            if (r5 == 0) goto L71
            r0.ColorUtilsCompanion = r6
            r0.FlutterError = r4
            java.lang.Object r7 = r2.IsEnabledMessage(r7, r9, r0)
            if (r7 != r1) goto L80
            return r1
        L71:
            androidx.compose.ui.unit.Velocity r7 = androidx.compose.ui.unit.Velocity.FlutterError(r7)
            r0.ColorUtilsCompanion = r6
            r0.FlutterError = r3
            java.lang.Object r7 = r9.invoke(r7, r0)
            if (r7 != r1) goto L80
            return r1
        L80:
            r7 = r6
        L81:
            androidx.compose.runtime.MutableState<java.lang.Boolean> r7 = r7.FlutterError
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.IsEnabledMessage(r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.FlutterError(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(long r12, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            if (r0 == 0) goto L14
            r0 = r14
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.ColorUtilsCompanion
            int r14 = r14 + r2
            r0.ColorUtilsCompanion = r14
            goto L19
        L14:
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            r0.<init>(r11, r14)
        L19:
            java.lang.Object r14 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r12 = r0.FlutterError
            kotlin.jvm.internal.Ref$LongRef r12 = (kotlin.jvm.internal.Ref.LongRef) r12
            kotlin.ResultKt.throwOnFailure(r14)
            goto L5a
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.jvm.internal.Ref$LongRef r14 = new kotlin.jvm.internal.Ref$LongRef
            r14.<init>()
            r14.element = r12
            androidx.compose.foundation.gestures.ScrollableState r2 = r11.WakelockPlusApi
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 r10 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r14
            r7 = r12
            r4.<init>(r5, r6, r7, r9)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r0.FlutterError = r14
            r0.ColorUtilsCompanion = r3
            java.lang.Object r12 = androidx.compose.foundation.gestures.ScrollableState.CC.IsEnabledMessageCompanion(r2, r10, r0)
            if (r12 != r1) goto L59
            return r1
        L59:
            r12 = r14
        L5a:
            long r12 = r12.element
            androidx.compose.ui.unit.Velocity r12 = androidx.compose.ui.unit.Velocity.FlutterError(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.ColorUtilsCompanion(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
