package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(ColorUtils = "streamQuotesToSession", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative", IsEnabledMessage = {0, 0, 0, 0, 1, 1, 1, 1, 1}, IsEnabledMessageCompanion = {433, 443, 373}, ToggleMessage = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"}, ToggleMessageCompanion = {"this", "$this$withLock_u24default$iv", "engineId", "sessionId", "this", "symbols", "$this$withLock_u24default$iv", "engineId", "sessionId"})
final class QuoteDataSourceNative$streamQuotesToSession$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    /* synthetic */ Object Messages_gKt;
    final /* synthetic */ QuoteDataSourceNative ToggleMessage;
    int ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.Messages_gKt = obj;
        this.ToggleMessageCompanion |= Integer.MIN_VALUE;
        return this.ToggleMessage.ColorUtilsCompanion(0, 0, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$streamQuotesToSession$1(QuoteDataSourceNative quoteDataSourceNative, Continuation<? super QuoteDataSourceNative$streamQuotesToSession$1> continuation) {
        super(continuation);
        this.ToggleMessage = quoteDataSourceNative;
    }
}
