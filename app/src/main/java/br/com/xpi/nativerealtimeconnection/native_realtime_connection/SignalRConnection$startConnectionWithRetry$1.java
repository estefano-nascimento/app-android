package br.com.xpi.nativerealtimeconnection.native_realtime_connection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(ColorUtils = "startConnectionWithRetry", ColorUtilsCompanion = "SignalRConnection.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {267, 274}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"this", "this"})
final class SignalRConnection$startConnectionWithRetry$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ SignalRConnection ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return SignalRConnection.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SignalRConnection$startConnectionWithRetry$1(SignalRConnection signalRConnection, Continuation<? super SignalRConnection$startConnectionWithRetry$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = signalRConnection;
    }
}
