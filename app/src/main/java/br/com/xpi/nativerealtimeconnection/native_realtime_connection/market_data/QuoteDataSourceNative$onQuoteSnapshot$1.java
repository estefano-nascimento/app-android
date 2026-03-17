package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteResponse;
import java.util.Iterator;
import java.util.List;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$onQuoteSnapshot$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433, 242}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$onQuoteSnapshot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<QuoteResponse> ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final /* synthetic */ QuoteDataSourceNative Messages_gKt;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        QuoteDataSourceNative quoteDataSourceNative;
        List<QuoteResponse> list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.Messages_gKt.ToggleMessageCompanion;
                List<QuoteResponse> list2 = this.ColorUtils;
                quoteDataSourceNative = this.Messages_gKt;
                this.FlutterError = mutex;
                this.ColorUtilsCompanion = list2;
                this.IsEnabledMessage = quoteDataSourceNative;
                this.IsEnabledMessageCompanion = 1;
                if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = list2;
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                quoteDataSourceNative = (QuoteDataSourceNative) this.IsEnabledMessage;
                list = (List) this.ColorUtilsCompanion;
                mutex = (Mutex) this.FlutterError;
                ResultKt.throwOnFailure(obj);
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                QuoteDataSourceNative.IsEnabledMessageCompanion(quoteDataSourceNative, (QuoteResponse) it.next());
            }
            QuoteDataSourceNative.WakelockPlusApi(quoteDataSourceNative);
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            this.FlutterError = null;
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessage = null;
            this.IsEnabledMessageCompanion = 2;
            if (this.Messages_gKt.IsEnabledMessage((Continuation<? super Unit>) this) == coroutine_suspended) {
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
        return ((QuoteDataSourceNative$onQuoteSnapshot$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$onQuoteSnapshot$1(this.Messages_gKt, this.ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$onQuoteSnapshot$1(QuoteDataSourceNative quoteDataSourceNative, List<QuoteResponse> list, Continuation<? super QuoteDataSourceNative$onQuoteSnapshot$1> continuation) {
        super(2, continuation);
        this.Messages_gKt = quoteDataSourceNative;
        this.ColorUtils = list;
    }
}
