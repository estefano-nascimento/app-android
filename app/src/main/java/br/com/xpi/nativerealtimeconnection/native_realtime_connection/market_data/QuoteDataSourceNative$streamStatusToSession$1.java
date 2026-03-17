package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import com.google.android.gms.wallet.WalletConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(ColorUtils = "streamStatusToSession", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {433, WalletConstants.ERROR_CODE_SPENDING_LIMIT_EXCEEDED}, ToggleMessage = {"L$0", "L$1", "I$0", "I$1"}, ToggleMessageCompanion = {"this", "$this$withLock_u24default$iv", "engineId", "sessionId"})
final class QuoteDataSourceNative$streamStatusToSession$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final /* synthetic */ QuoteDataSourceNative Messages_gKt;
    /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanion = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.Messages_gKt.IsEnabledMessageCompanion(0, 0, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$streamStatusToSession$1(QuoteDataSourceNative quoteDataSourceNative, Continuation<? super QuoteDataSourceNative$streamStatusToSession$1> continuation) {
        super(continuation);
        this.Messages_gKt = quoteDataSourceNative;
    }
}
