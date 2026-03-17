package androidx.compose.material3.pulltorefresh;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshStateImpl$nestedScrollConnection$1;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/geometry/Offset;", "p0", "p1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "p2", "ColorUtilsCompanion", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "ColorUtils", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(JI)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PullToRefreshStateImpl$nestedScrollConnection$1 implements NestedScrollConnection {
    final /* synthetic */ Function0<Boolean> ColorUtils;
    final /* synthetic */ PullToRefreshStateImpl FlutterError;

    PullToRefreshStateImpl$nestedScrollConnection$1(Function0<Boolean> function0, PullToRefreshStateImpl pullToRefreshStateImpl) {
        this.ColorUtils = function0;
        this.FlutterError = pullToRefreshStateImpl;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtils(long p0, int p1) {
        if (!this.ColorUtils.invoke().booleanValue()) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        NestedScrollSource.Companion companion2 = NestedScrollSource.INSTANCE;
        if (NestedScrollSource.FlutterError(p1, NestedScrollSource.Companion.ColorUtilsCompanion()) && Offset.Messages_gKt(p0) < 0.0f) {
            return this.FlutterError.IsEnabledMessageCompanion(p0);
        }
        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtilsCompanion(long p0, long p1, int p2) {
        if (!this.ColorUtils.invoke().booleanValue()) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        NestedScrollSource.Companion companion2 = NestedScrollSource.INSTANCE;
        if (NestedScrollSource.FlutterError(p2, NestedScrollSource.Companion.ColorUtilsCompanion()) && Offset.Messages_gKt(p1) > 0.0f) {
            return this.FlutterError.IsEnabledMessageCompanion(p1);
        }
        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(long r5, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.IsEnabledMessageCompanion
            int r7 = r7 + r2
            r0.IsEnabledMessageCompanion = r7
            goto L19
        L14:
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            float r5 = r0.IsEnabledMessage
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl r7 = r4.FlutterError
            float r5 = androidx.compose.ui.unit.Velocity.IsEnabledMessage(r5)
            r6 = 0
            r0.IsEnabledMessage = r6
            r0.IsEnabledMessageCompanion = r3
            java.lang.Object r7 = r7.ColorUtilsCompanion(r5, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            r5 = r6
        L4a:
            java.lang.Number r7 = (java.lang.Number) r7
            float r6 = r7.floatValue()
            long r5 = androidx.compose.ui.unit.VelocityKt.IsEnabledMessage(r5, r6)
            androidx.compose.ui.unit.Velocity r5 = androidx.compose.ui.unit.Velocity.FlutterError(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1.ColorUtils(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final /* synthetic */ Object ColorUtils(long j, long j2, Continuation continuation) {
        return NestedScrollConnection.CC.IsEnabledMessage();
    }
}
