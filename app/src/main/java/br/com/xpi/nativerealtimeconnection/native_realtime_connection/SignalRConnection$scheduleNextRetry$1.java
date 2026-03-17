package br.com.xpi.nativerealtimeconnection.native_realtime_connection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(ColorUtils = "scheduleNextRetry", ColorUtilsCompanion = "SignalRConnection.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {333}, ToggleMessage = {"L$0", "I$0"}, ToggleMessageCompanion = {"this", "delayIndex"})
final class SignalRConnection$scheduleNextRetry$1 extends ContinuationImpl {
    final /* synthetic */ SignalRConnection ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtils.FlutterError((Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SignalRConnection$scheduleNextRetry$1(SignalRConnection signalRConnection, Continuation<? super SignalRConnection$scheduleNextRetry$1> continuation) {
        super(continuation);
        this.ColorUtils = signalRConnection;
    }
}
