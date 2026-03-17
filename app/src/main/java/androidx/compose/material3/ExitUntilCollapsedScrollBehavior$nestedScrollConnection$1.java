package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J#\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u0005\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/unit/Velocity;", "p0", "p1", "ColorUtils", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "p2", "ColorUtilsCompanion", "(JJI)J", "(JI)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {
    final /* synthetic */ ExitUntilCollapsedScrollBehavior IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtils(long p0, int p1) {
        if (!this.IsEnabledMessageCompanion.IsEnabledMessage().invoke().booleanValue() || Offset.Messages_gKt(p0) > 0.0f) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        float fIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        TopAppBarState flutterError = this.IsEnabledMessageCompanion.getFlutterError();
        flutterError.IsEnabledMessageCompanion.IsEnabledMessage(RangesKt.coerceIn(this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion() + Offset.Messages_gKt(p0), flutterError.ColorUtils(), 0.0f));
        if (fIsEnabledMessageCompanion != this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
            return Offset.IsEnabledMessageCompanion(p0, 0.0f, 0.0f, 2);
        }
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtilsCompanion(long p0, long p1, int p2) {
        if (!this.IsEnabledMessageCompanion.IsEnabledMessage().invoke().booleanValue()) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        TopAppBarState flutterError = this.IsEnabledMessageCompanion.getFlutterError();
        flutterError.ColorUtils(flutterError.IsEnabledMessage() + Offset.Messages_gKt(p0));
        if (Offset.Messages_gKt(p1) < 0.0f || Offset.Messages_gKt(p0) < 0.0f) {
            float fIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            TopAppBarState flutterError2 = this.IsEnabledMessageCompanion.getFlutterError();
            flutterError2.IsEnabledMessageCompanion.IsEnabledMessage(RangesKt.coerceIn(this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion() + Offset.Messages_gKt(p0), flutterError2.ColorUtils(), 0.0f));
            return OffsetKt.ColorUtils(0.0f, this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion() - fIsEnabledMessageCompanion);
        }
        if (Offset.Messages_gKt(p0) == 0.0f && Offset.Messages_gKt(p1) > 0.0f) {
            this.IsEnabledMessageCompanion.getFlutterError().ColorUtils(0.0f);
        }
        if (Offset.Messages_gKt(p1) <= 0.0f) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessageCompanion();
        }
        float fIsEnabledMessageCompanion2 = this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        TopAppBarState flutterError3 = this.IsEnabledMessageCompanion.getFlutterError();
        flutterError3.IsEnabledMessageCompanion.IsEnabledMessage(RangesKt.coerceIn(this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion() + Offset.Messages_gKt(p1), flutterError3.ColorUtils(), 0.0f));
        return OffsetKt.ColorUtils(0.0f, this.IsEnabledMessageCompanion.getFlutterError().IsEnabledMessageCompanion.IsEnabledMessageCompanion() - fIsEnabledMessageCompanion2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(long r6, long r8, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r10) {
        /*
            r5 = this;
            boolean r6 = r10 instanceof androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1
            if (r6 == 0) goto L14
            r6 = r10
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 r6 = (androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1) r6
            int r7 = r6.IsEnabledMessageCompanion
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 & r0
            if (r7 == 0) goto L14
            int r7 = r6.IsEnabledMessageCompanion
            int r7 = r7 + r0
            r6.IsEnabledMessageCompanion = r7
            goto L19
        L14:
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 r6 = new androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1
            r6.<init>(r5, r10)
        L19:
            java.lang.Object r7 = r6.ColorUtilsCompanion
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.IsEnabledMessageCompanion
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L41
            if (r0 == r2) goto L37
            if (r0 != r1) goto L2f
            long r8 = r6.IsEnabledMessage
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7b
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            long r8 = r6.IsEnabledMessage
            java.lang.Object r0 = r6.ColorUtils
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 r0 = (androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            r6.ColorUtils = r5
            r6.IsEnabledMessage = r8
            r6.IsEnabledMessageCompanion = r2
            java.lang.Object r7 = androidx.compose.ui.input.nestedscroll.NestedScrollConnection.CC.IsEnabledMessage()
            if (r7 != r10) goto L51
            return r10
        L51:
            r0 = r5
        L52:
            androidx.compose.ui.unit.Velocity r7 = (androidx.compose.ui.unit.Velocity) r7
            long r2 = r7.IsEnabledMessage
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r7 = r0.IsEnabledMessageCompanion
            androidx.compose.material3.TopAppBarState r7 = r7.getFlutterError()
            float r8 = androidx.compose.ui.unit.Velocity.IsEnabledMessage(r8)
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r9 = r0.IsEnabledMessageCompanion
            androidx.compose.animation.core.DecayAnimationSpec r9 = r9.ColorUtils()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r0 = r0.IsEnabledMessageCompanion
            androidx.compose.animation.core.AnimationSpec r0 = r0.FlutterError()
            r4 = 0
            r6.ColorUtils = r4
            r6.IsEnabledMessage = r2
            r6.IsEnabledMessageCompanion = r1
            java.lang.Object r7 = androidx.compose.material3.AppBarKt.ColorUtilsCompanion(r7, r8, r9, r0, r6)
            if (r7 != r10) goto L7a
            return r10
        L7a:
            r8 = r2
        L7b:
            androidx.compose.ui.unit.Velocity r7 = (androidx.compose.ui.unit.Velocity) r7
            long r6 = r7.IsEnabledMessage
            long r6 = androidx.compose.ui.unit.Velocity.ColorUtils(r8, r6)
            androidx.compose.ui.unit.Velocity r6 = androidx.compose.ui.unit.Velocity.FlutterError(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1.ColorUtils(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final /* synthetic */ Object ColorUtils(long j, Continuation continuation) {
        return NestedScrollConnection.CC.ColorUtilsCompanion();
    }
}
