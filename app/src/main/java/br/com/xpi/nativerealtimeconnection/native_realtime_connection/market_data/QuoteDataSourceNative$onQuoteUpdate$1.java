package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteResponse;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$onQuoteUpdate$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433, 252}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$onQuoteUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    final /* synthetic */ QuoteResponse ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ QuoteDataSourceNative ToggleMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        QuoteResponse quoteResponse;
        QuoteDataSourceNative quoteDataSourceNative;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.ToggleMessage.ToggleMessageCompanion;
                QuoteDataSourceNative quoteDataSourceNative2 = this.ToggleMessage;
                quoteResponse = this.ColorUtilsCompanion;
                this.ColorUtils = mutex;
                this.IsEnabledMessageCompanion = quoteDataSourceNative2;
                this.IsEnabledMessage = quoteResponse;
                this.FlutterError = 1;
                if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                quoteDataSourceNative = quoteDataSourceNative2;
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                quoteResponse = (QuoteResponse) this.IsEnabledMessage;
                quoteDataSourceNative = (QuoteDataSourceNative) this.IsEnabledMessageCompanion;
                mutex = (Mutex) this.ColorUtils;
                ResultKt.throwOnFailure(obj);
            }
            QuoteDataSourceNative.IsEnabledMessageCompanion(quoteDataSourceNative, quoteResponse);
            QuoteDataSourceNative.WakelockPlusApi(quoteDataSourceNative);
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            this.ColorUtils = null;
            this.IsEnabledMessageCompanion = null;
            this.IsEnabledMessage = null;
            this.FlutterError = 2;
            if (this.ToggleMessage.IsEnabledMessage((Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.ColorUtils(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuoteDataSourceNative$onQuoteUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$onQuoteUpdate$1(this.ToggleMessage, this.ColorUtilsCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$onQuoteUpdate$1(QuoteDataSourceNative quoteDataSourceNative, QuoteResponse quoteResponse, Continuation<? super QuoteDataSourceNative$onQuoteUpdate$1> continuation) {
        super(2, continuation);
        this.ToggleMessage = quoteDataSourceNative;
        this.ColorUtilsCompanion = quoteResponse;
    }
}
