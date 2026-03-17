package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J#\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\fJ\"\u0010\u0005\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\rJ\u0016\u0010\u000f\u001a\u00020\u0007*\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u00118\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/unit/Velocity;", "p0", "p1", "ColorUtils", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "p2", "ColorUtilsCompanion", "(JJI)J", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(JI)J", "", "IsEnabledMessageCompanion", "(F)J", "Landroidx/compose/foundation/gestures/Orientation;", "FlutterError", "Landroidx/compose/foundation/gestures/Orientation;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1 implements NestedScrollConnection {
    final /* synthetic */ AnchoredDraggableState<?> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Orientation ColorUtils = Orientation.Vertical;

    DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1(AnchoredDraggableState<?> anchoredDraggableState) {
        this.ColorUtilsCompanion = anchoredDraggableState;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtils(long p0, int p1) {
        float fToggleMessage = this.ColorUtils == Orientation.Horizontal ? Offset.ToggleMessage(p0) : Offset.Messages_gKt(p0);
        if (fToggleMessage < 0.0f) {
            NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
            if (NestedScrollSource.FlutterError(p1, NestedScrollSource.Companion.ColorUtilsCompanion())) {
                return IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessageCompanion(fToggleMessage));
            }
        }
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtilsCompanion(long p0, long p1, int p2) {
        NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
        if (NestedScrollSource.FlutterError(p2, NestedScrollSource.Companion.ColorUtilsCompanion())) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessageCompanion(this.ColorUtils == Orientation.Horizontal ? Offset.ToggleMessage(p1) : Offset.Messages_gKt(p1)));
        }
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(long r6, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 r0 = (androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.ColorUtils
            int r8 = r8 + r2
            r0.ColorUtils = r8
            goto L19
        L14:
            androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1 r0 = new androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPreFling$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            long r6 = r0.FlutterError
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.gestures.Orientation r8 = r5.ColorUtils
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r8 != r2) goto L42
            float r8 = androidx.compose.ui.unit.Velocity.IsEnabledMessageCompanion(r6)
            goto L46
        L42:
            float r8 = androidx.compose.ui.unit.Velocity.IsEnabledMessage(r6)
        L46:
            androidx.compose.material.AnchoredDraggableState<?> r2 = r5.ColorUtilsCompanion
            float r4 = r2.Messages_gKt()
            boolean r4 = java.lang.Float.isNaN(r4)
            r4 = r4 ^ r3
            if (r4 == 0) goto L82
            float r2 = r2.Messages_gKt()
            r4 = 0
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 >= 0) goto L77
            androidx.compose.material.AnchoredDraggableState<?> r4 = r5.ColorUtilsCompanion
            androidx.compose.material.DraggableAnchors r4 = r4.FlutterError()
            float r4 = r4.IsEnabledMessageCompanion()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L77
            androidx.compose.material.AnchoredDraggableState<?> r2 = r5.ColorUtilsCompanion
            r0.FlutterError = r6
            r0.ColorUtils = r3
            java.lang.Object r8 = r2.FlutterError(r8, r0)
            if (r8 != r1) goto L7d
            return r1
        L77:
            androidx.compose.ui.unit.Velocity$Companion r6 = androidx.compose.ui.unit.Velocity.INSTANCE
            long r6 = androidx.compose.ui.unit.Velocity.Companion.FlutterError()
        L7d:
            androidx.compose.ui.unit.Velocity r6 = androidx.compose.ui.unit.Velocity.FlutterError(r6)
            return r6
        L82:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1.ColorUtils(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(long r4, long r6, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r8) {
        /*
            r3 = this;
            boolean r4 = r8 instanceof androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1
            if (r4 == 0) goto L14
            r4 = r8
            androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 r4 = (androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1) r4
            int r5 = r4.IsEnabledMessage
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 & r0
            if (r5 == 0) goto L14
            int r5 = r4.IsEnabledMessage
            int r5 = r5 + r0
            r4.IsEnabledMessage = r5
            goto L19
        L14:
            androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 r4 = new androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1
            r4.<init>(r3, r8)
        L19:
            java.lang.Object r5 = r4.ColorUtilsCompanion
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.IsEnabledMessage
            r1 = 1
            if (r0 == 0) goto L34
            if (r0 != r1) goto L2c
            long r6 = r4.IsEnabledMessageCompanion
            kotlin.ResultKt.throwOnFailure(r5)
            goto L53
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.material.AnchoredDraggableState<?> r5 = r3.ColorUtilsCompanion
            androidx.compose.foundation.gestures.Orientation r0 = r3.ColorUtils
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r2) goto L44
            float r0 = androidx.compose.ui.unit.Velocity.IsEnabledMessageCompanion(r6)
            goto L48
        L44:
            float r0 = androidx.compose.ui.unit.Velocity.IsEnabledMessage(r6)
        L48:
            r4.IsEnabledMessageCompanion = r6
            r4.IsEnabledMessage = r1
            java.lang.Object r4 = r5.FlutterError(r0, r4)
            if (r4 != r8) goto L53
            return r8
        L53:
            androidx.compose.ui.unit.Velocity r4 = androidx.compose.ui.unit.Velocity.FlutterError(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1.ColorUtils(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final long IsEnabledMessageCompanion(float f) {
        float f2 = this.ColorUtils == Orientation.Horizontal ? f : 0.0f;
        if (this.ColorUtils != Orientation.Vertical) {
            f = 0.0f;
        }
        return OffsetKt.ColorUtils(f2, f);
    }
}
