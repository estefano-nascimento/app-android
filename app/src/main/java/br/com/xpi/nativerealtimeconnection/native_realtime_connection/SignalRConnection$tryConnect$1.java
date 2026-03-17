package br.com.xpi.nativerealtimeconnection.native_realtime_connection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(ColorUtils = "tryConnect", ColorUtilsCompanion = "SignalRConnection.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection", IsEnabledMessage = {}, IsEnabledMessageCompanion = {315}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SignalRConnection$tryConnect$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ SignalRConnection IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.ColorUtils((Continuation<? super Boolean>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SignalRConnection$tryConnect$1(SignalRConnection signalRConnection, Continuation<? super SignalRConnection$tryConnect$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = signalRConnection;
    }
}
