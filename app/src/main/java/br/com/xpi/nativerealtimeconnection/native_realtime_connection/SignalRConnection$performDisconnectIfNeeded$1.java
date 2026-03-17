package br.com.xpi.nativerealtimeconnection.native_realtime_connection;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus;
import com.microsoft.signalr.HubConnection;
import com.microsoft.signalr.HubConnectionState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SignalRConnection.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$performDisconnectIfNeeded$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {366}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
public final class SignalRConnection$performDisconnectIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    int IsEnabledMessage;
    final /* synthetic */ SignalRConnection IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        SignalRConnection signalRConnection;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.IsEnabledMessageCompanion.FlutterError;
            SignalRConnection signalRConnection2 = this.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion = mutex;
            this.ColorUtils = signalRConnection2;
            this.IsEnabledMessage = 1;
            if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            signalRConnection = signalRConnection2;
        } else if (i == 1) {
            signalRConnection = (SignalRConnection) this.ColorUtils;
            mutex = (Mutex) this.ColorUtilsCompanion;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            signalRConnection.ColorUtilsCompanion = false;
            SignalRConnection.ColorUtils(signalRConnection);
            HubConnection hubConnection = signalRConnection.ColorUtils;
            if ((hubConnection != null ? hubConnection.getConnectionState() : null) == HubConnectionState.CONNECTED) {
                signalRConnection.WakelockPlusApiCompanion();
            }
            HubConnection hubConnection2 = signalRConnection.ColorUtils;
            if ((hubConnection2 != null ? hubConnection2.getConnectionState() : null) == HubConnectionState.CONNECTING) {
                signalRConnection.WakelockPlusApiCompanion();
                SignalRConnection.FlutterError(signalRConnection, ConnectionStatus.DISCONNECTED);
            }
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.ColorUtils(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SignalRConnection$performDisconnectIfNeeded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignalRConnection$performDisconnectIfNeeded$1(this.IsEnabledMessageCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignalRConnection$performDisconnectIfNeeded$1(SignalRConnection signalRConnection, Continuation<? super SignalRConnection$performDisconnectIfNeeded$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = signalRConnection;
    }
}
