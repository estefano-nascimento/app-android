package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(ColorUtils = "checkAndDisconnectIfNeeded", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$checkAndDisconnectIfNeeded$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ QuoteDataSourceNative FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.ColorUtils((Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$checkAndDisconnectIfNeeded$1(QuoteDataSourceNative quoteDataSourceNative, Continuation<? super QuoteDataSourceNative$checkAndDisconnectIfNeeded$1> continuation) {
        super(continuation);
        this.FlutterError = quoteDataSourceNative;
    }
}
