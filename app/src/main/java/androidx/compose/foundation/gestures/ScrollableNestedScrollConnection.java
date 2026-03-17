package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\t\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00048\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "p0", "", "p1", "<init>", "(Landroidx/compose/foundation/gestures/ScrollingLogic;Z)V", "Landroidx/compose/ui/unit/Velocity;", "ColorUtils", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "p2", "ColorUtilsCompanion", "(JJI)J", "(JI)J", "IsEnabledMessage", "Z", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollableNestedScrollConnection implements NestedScrollConnection {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ScrollingLogic IsEnabledMessageCompanion;
    boolean IsEnabledMessage;

    public ScrollableNestedScrollConnection(ScrollingLogic scrollingLogic, boolean z) {
        this.IsEnabledMessageCompanion = scrollingLogic;
        this.IsEnabledMessage = z;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtils(long p0, int p1) {
        NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
        if (NestedScrollSource.FlutterError(p1, NestedScrollSource.Companion.FlutterError())) {
            this.IsEnabledMessageCompanion.FlutterError.IsEnabledMessage(Boolean.TRUE);
        }
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtilsCompanion(long p0, long p1, int p2) {
        if (this.IsEnabledMessage) {
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p1);
        }
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(long r3, long r5, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r7) {
        /*
            r2 = this;
            boolean r3 = r7 instanceof androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1
            if (r3 == 0) goto L14
            r3 = r7
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1 r3 = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1) r3
            int r4 = r3.IsEnabledMessageCompanion
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 & r0
            if (r4 == 0) goto L14
            int r4 = r3.IsEnabledMessageCompanion
            int r4 = r4 + r0
            r3.IsEnabledMessageCompanion = r4
            goto L19
        L14:
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1 r3 = new androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1
            r3.<init>(r2, r7)
        L19:
            java.lang.Object r4 = r3.ColorUtils
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.IsEnabledMessageCompanion
            r1 = 1
            if (r0 == 0) goto L38
            if (r0 != r1) goto L30
            long r5 = r3.FlutterError
            java.lang.Object r3 = r3.IsEnabledMessage
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection r3 = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection) r3
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4f
        L30:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L38:
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r4 = r2.IsEnabledMessage
            if (r4 == 0) goto L58
            androidx.compose.foundation.gestures.ScrollingLogic r4 = r2.IsEnabledMessageCompanion
            r3.IsEnabledMessage = r2
            r3.FlutterError = r5
            r3.IsEnabledMessageCompanion = r1
            java.lang.Object r4 = r4.ColorUtilsCompanion(r5, r3)
            if (r4 != r7) goto L4e
            return r7
        L4e:
            r3 = r2
        L4f:
            androidx.compose.ui.unit.Velocity r4 = (androidx.compose.ui.unit.Velocity) r4
            long r0 = r4.IsEnabledMessage
            long r4 = androidx.compose.ui.unit.Velocity.FlutterError(r5, r0)
            goto L5f
        L58:
            androidx.compose.ui.unit.Velocity$Companion r3 = androidx.compose.ui.unit.Velocity.INSTANCE
            long r4 = androidx.compose.ui.unit.Velocity.Companion.FlutterError()
            r3 = r2
        L5f:
            androidx.compose.ui.unit.Velocity r4 = androidx.compose.ui.unit.Velocity.FlutterError(r4)
            long r5 = r4.IsEnabledMessage
            androidx.compose.foundation.gestures.ScrollingLogic r3 = r3.IsEnabledMessageCompanion
            androidx.compose.runtime.MutableState<java.lang.Boolean> r3 = r3.FlutterError
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r3.IsEnabledMessage(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableNestedScrollConnection.ColorUtils(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final /* synthetic */ Object ColorUtils(long j, Continuation continuation) {
        return NestedScrollConnection.CC.ColorUtilsCompanion();
    }
}
