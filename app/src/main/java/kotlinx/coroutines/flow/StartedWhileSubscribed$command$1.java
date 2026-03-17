package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlinx/coroutines/flow/SharingCommand;", "", "count", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SharingStarted.kt", FlutterError = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", IsEnabledMessage = {1, 2, 3}, IsEnabledMessageCompanion = {178, 180, 182, 183, 185}, ToggleMessage = {"L$0", "L$0", "L$0"}, ToggleMessageCompanion = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"})
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements Function3<FlowCollector<? super SharingCommand>, Integer, Continuation<? super Unit>, Object> {
    /* synthetic */ int ColorUtilsCompanion;
    int FlutterError;
    private /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ StartedWhileSubscribed IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.FlutterError
            r2 = 4
            r3 = 5
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L3d
            if (r1 == r6) goto L39
            if (r1 == r5) goto L31
            if (r1 == r4) goto L29
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            goto L39
        L18:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L20:
            java.lang.Object r1 = r9.IsEnabledMessage
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9b
        L29:
            java.lang.Object r1 = r9.IsEnabledMessage
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L87
        L31:
            java.lang.Object r1 = r9.IsEnabledMessage
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6b
        L39:
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lac
        L3d:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.IsEnabledMessage
            kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
            int r1 = r9.ColorUtilsCompanion
            if (r1 <= 0) goto L56
            kotlinx.coroutines.flow.SharingCommand r1 = kotlinx.coroutines.flow.SharingCommand.START
            r2 = r9
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r9.FlutterError = r6
            java.lang.Object r10 = r10.emit(r1, r2)
            if (r10 != r0) goto Lac
            return r0
        L56:
            kotlinx.coroutines.flow.StartedWhileSubscribed r1 = r9.IsEnabledMessageCompanion
            long r6 = kotlinx.coroutines.flow.StartedWhileSubscribed.IsEnabledMessageCompanion(r1)
            r1 = r9
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r9.IsEnabledMessage = r10
            r9.FlutterError = r5
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.ColorUtilsCompanion(r6, r1)
            if (r1 != r0) goto L6a
            return r0
        L6a:
            r1 = r10
        L6b:
            kotlinx.coroutines.flow.StartedWhileSubscribed r10 = r9.IsEnabledMessageCompanion
            long r5 = kotlinx.coroutines.flow.StartedWhileSubscribed.ColorUtilsCompanion(r10)
            r7 = 0
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 <= 0) goto L9b
            kotlinx.coroutines.flow.SharingCommand r10 = kotlinx.coroutines.flow.SharingCommand.STOP
            r5 = r9
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r9.IsEnabledMessage = r1
            r9.FlutterError = r4
            java.lang.Object r10 = r1.emit(r10, r5)
            if (r10 != r0) goto L87
            return r0
        L87:
            kotlinx.coroutines.flow.StartedWhileSubscribed r10 = r9.IsEnabledMessageCompanion
            long r4 = kotlinx.coroutines.flow.StartedWhileSubscribed.ColorUtilsCompanion(r10)
            r10 = r9
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r9.IsEnabledMessage = r1
            r9.FlutterError = r2
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.ColorUtilsCompanion(r4, r10)
            if (r10 != r0) goto L9b
            return r0
        L9b:
            kotlinx.coroutines.flow.SharingCommand r10 = kotlinx.coroutines.flow.SharingCommand.STOP_AND_RESET_REPLAY_CACHE
            r2 = r9
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r4 = 0
            r9.IsEnabledMessage = r4
            r9.FlutterError = r3
            java.lang.Object r10 = r1.emit(r10, r2)
            if (r10 != r0) goto Lac
            return r0
        Lac:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(FlowCollector<? super SharingCommand> flowCollector, Integer num, Continuation<? super Unit> continuation) {
        int iIntValue = num.intValue();
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this.IsEnabledMessageCompanion, continuation);
        startedWhileSubscribed$command$1.IsEnabledMessage = flowCollector;
        startedWhileSubscribed$command$1.ColorUtilsCompanion = iIntValue;
        return startedWhileSubscribed$command$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StartedWhileSubscribed$command$1(StartedWhileSubscribed startedWhileSubscribed, Continuation<? super StartedWhileSubscribed$command$1> continuation) {
        super(3, continuation);
        this.IsEnabledMessageCompanion = startedWhileSubscribed;
    }
}
