package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/unit/Velocity;", "velocity", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", IsEnabledMessage = {0, 1, 1, 2, 2}, IsEnabledMessageCompanion = {804, 807, 810}, ToggleMessage = {"J$0", "J$0", "J$1", "J$0", "J$1"}, ToggleMessageCompanion = {"velocity", "velocity", "available", "velocity", "velocityLeft"})
final class ScrollingLogic$onDragStopped$performFling$1 extends SuspendLambda implements Function2<Velocity, Continuation<? super Velocity>, Object> {
    /* synthetic */ long ColorUtilsCompanion;
    final /* synthetic */ ScrollingLogic FlutterError;
    long IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0093 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 == r4) goto L28
            if (r2 != r3) goto L20
            long r1 = r0.IsEnabledMessage
            long r3 = r0.ColorUtilsCompanion
            kotlin.ResultKt.throwOnFailure(r19)
            r5 = r3
            r3 = r1
            r2 = r19
            goto L94
        L20:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L28:
            long r4 = r0.IsEnabledMessage
            long r6 = r0.ColorUtilsCompanion
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            r16 = r4
            r5 = r6
            r7 = r16
            goto L73
        L37:
            long r5 = r0.ColorUtilsCompanion
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L59
        L3f:
            kotlin.ResultKt.throwOnFailure(r19)
            long r6 = r0.ColorUtilsCompanion
            androidx.compose.foundation.gestures.ScrollingLogic r2 = r0.FlutterError
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2 = androidx.compose.foundation.gestures.ScrollingLogic.FlutterError(r2)
            r8 = r0
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r0.ColorUtilsCompanion = r6
            r0.IsEnabledMessageCompanion = r5
            java.lang.Object r2 = r2.IsEnabledMessageCompanion(r6, r8)
            if (r2 != r1) goto L58
            return r1
        L58:
            r5 = r6
        L59:
            androidx.compose.ui.unit.Velocity r2 = (androidx.compose.ui.unit.Velocity) r2
            long r7 = r2.IsEnabledMessage
            long r7 = androidx.compose.ui.unit.Velocity.FlutterError(r5, r7)
            androidx.compose.foundation.gestures.ScrollingLogic r2 = r0.FlutterError
            r9 = r0
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r0.ColorUtilsCompanion = r5
            r0.IsEnabledMessage = r7
            r0.IsEnabledMessageCompanion = r4
            java.lang.Object r2 = r2.ColorUtilsCompanion(r7, r9)
            if (r2 != r1) goto L73
            return r1
        L73:
            androidx.compose.ui.unit.Velocity r2 = (androidx.compose.ui.unit.Velocity) r2
            long r14 = r2.IsEnabledMessage
            androidx.compose.foundation.gestures.ScrollingLogic r2 = r0.FlutterError
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r9 = androidx.compose.foundation.gestures.ScrollingLogic.FlutterError(r2)
            long r10 = androidx.compose.ui.unit.Velocity.FlutterError(r7, r14)
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r0.ColorUtilsCompanion = r5
            r0.IsEnabledMessage = r14
            r0.IsEnabledMessageCompanion = r3
            r12 = r14
            r3 = r14
            r14 = r2
            java.lang.Object r2 = r9.FlutterError(r10, r12, r14)
            if (r2 != r1) goto L94
            return r1
        L94:
            androidx.compose.ui.unit.Velocity r2 = (androidx.compose.ui.unit.Velocity) r2
            long r1 = r2.IsEnabledMessage
            long r1 = androidx.compose.ui.unit.Velocity.FlutterError(r3, r1)
            long r1 = androidx.compose.ui.unit.Velocity.FlutterError(r5, r1)
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.FlutterError(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.FlutterError, continuation);
        scrollingLogic$onDragStopped$performFling$1.ColorUtilsCompanion = ((Velocity) obj).IsEnabledMessage;
        return scrollingLogic$onDragStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Velocity velocity, Continuation<? super Velocity> continuation) {
        return ((ScrollingLogic$onDragStopped$performFling$1) create(Velocity.FlutterError(velocity.IsEnabledMessage), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$onDragStopped$performFling$1(ScrollingLogic scrollingLogic, Continuation<? super ScrollingLogic$onDragStopped$performFling$1> continuation) {
        super(2, continuation);
        this.FlutterError = scrollingLogic;
    }
}
