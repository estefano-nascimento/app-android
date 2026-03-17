package br.com.xpi.nativerealtimeconnection.native_realtime_connection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SignalRConnection.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$forceDisconnectHub$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {366}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
public final class SignalRConnection$forceDisconnectHub$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ SignalRConnection IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e A[Catch: all -> 0x007a, TryCatch #0 {all -> 0x007a, blocks: (B:12:0x003c, B:14:0x004e, B:16:0x0054, B:18:0x005a, B:21:0x0061, B:23:0x0067, B:24:0x006a, B:20:0x005e), top: B:30:0x003c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.FlutterError
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r5.IsEnabledMessageCompanion
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection r0 = (br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection) r0
            java.lang.Object r1 = r5.ColorUtilsCompanion
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection r6 = r5.IsEnabledMessage
            kotlinx.coroutines.sync.Mutex r1 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.ColorUtilsCompanion(r6)
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection r6 = r5.IsEnabledMessage
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.ColorUtilsCompanion = r1
            r5.IsEnabledMessageCompanion = r6
            r5.FlutterError = r2
            java.lang.Object r2 = r1.ColorUtils(r3, r4)
            if (r2 != r0) goto L3b
            return r0
        L3b:
            r0 = r6
        L3c:
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.ToggleMessageCompanion(r0)     // Catch: java.lang.Throwable -> L7a
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.ColorUtils(r0)     // Catch: java.lang.Throwable -> L7a
            kotlinx.coroutines.flow.MutableStateFlow r6 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.IsEnabledMessageCompanion(r0)     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r6 = r6.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> L7a
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus r2 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus.CONNECTED     // Catch: java.lang.Throwable -> L7a
            if (r6 == r2) goto L5e
            com.microsoft.signalr.HubConnection r6 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.IsEnabledMessage(r0)     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L59
            com.microsoft.signalr.HubConnectionState r6 = r6.getConnectionState()     // Catch: java.lang.Throwable -> L7a
            goto L5a
        L59:
            r6 = r3
        L5a:
            com.microsoft.signalr.HubConnectionState r2 = com.microsoft.signalr.HubConnectionState.CONNECTED     // Catch: java.lang.Throwable -> L7a
            if (r6 != r2) goto L61
        L5e:
            r0.ToggleMessage()     // Catch: java.lang.Throwable -> L7a
        L61:
            com.microsoft.signalr.HubConnection r6 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.IsEnabledMessage(r0)     // Catch: java.lang.Throwable -> L7a
            if (r6 == 0) goto L6a
            r6.stop()     // Catch: java.lang.Throwable -> L7a
        L6a:
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.ToggleMessage(r0)     // Catch: java.lang.Throwable -> L7a
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus r6 = br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus.DISCONNECTED     // Catch: java.lang.Throwable -> L7a
            br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection.FlutterError(r0, r6)     // Catch: java.lang.Throwable -> L7a
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7a
            r1.ColorUtils(r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L7a:
            r6 = move-exception
            r1.ColorUtils(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$forceDisconnectHub$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SignalRConnection$forceDisconnectHub$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignalRConnection$forceDisconnectHub$1(this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignalRConnection$forceDisconnectHub$1(SignalRConnection signalRConnection, Continuation<? super SignalRConnection$forceDisconnectHub$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = signalRConnection;
    }
}
