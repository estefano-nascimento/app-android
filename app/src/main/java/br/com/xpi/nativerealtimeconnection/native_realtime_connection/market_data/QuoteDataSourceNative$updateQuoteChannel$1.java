package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$updateQuoteChannel$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433, 110}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$updateQuoteChannel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int ColorUtils;
    int ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    final /* synthetic */ List<String> IsEnabledMessageCompanion;
    int Messages_gKt;
    Object ToggleMessage;
    Object ToggleMessageCompanion;
    Object WakelockPlusApi;
    final /* synthetic */ QuoteDataSourceNative WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        QuoteDataSourceNative quoteDataSourceNative;
        int i;
        List<String> list;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.Messages_gKt;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.WakelockPlusApiCompanion.ToggleMessage;
                quoteDataSourceNative = this.WakelockPlusApiCompanion;
                int i4 = this.ColorUtils;
                i = this.IsEnabledMessage;
                list = this.IsEnabledMessageCompanion;
                this.ToggleMessage = mutex;
                this.WakelockPlusApi = quoteDataSourceNative;
                this.ToggleMessageCompanion = list;
                this.ColorUtilsCompanion = i4;
                this.FlutterError = i;
                this.Messages_gKt = 1;
                if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = i4;
            } else {
                if (i3 != 1) {
                    if (i3 == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.FlutterError;
                i2 = this.ColorUtilsCompanion;
                list = (List) this.ToggleMessageCompanion;
                quoteDataSourceNative = (QuoteDataSourceNative) this.WakelockPlusApi;
                mutex = (Mutex) this.ToggleMessage;
                ResultKt.throwOnFailure(obj);
            }
            QuoteSession quoteSession = (QuoteSession) quoteDataSourceNative.WakelockPlusApi.get(Boxing.boxInt(i2));
            if (quoteSession != null) {
                quoteSession.getSessions().put(Boxing.boxInt(i), list);
            }
            QuoteDataSourceNative.ToggleMessageCompanion(quoteDataSourceNative);
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            if (this.WakelockPlusApiCompanion.WakelockPlusApiCodec == ConnectionStatus.DISCONNECTED) {
                this.WakelockPlusApiCompanion.WakelockPlusApiCompanion.IsEnabledMessage();
            }
            this.ToggleMessage = null;
            this.WakelockPlusApi = null;
            this.ToggleMessageCompanion = null;
            this.Messages_gKt = 2;
            if (this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage, this) == coroutine_suspended) {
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
        return ((QuoteDataSourceNative$updateQuoteChannel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$updateQuoteChannel$1(this.WakelockPlusApiCompanion, this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$updateQuoteChannel$1(QuoteDataSourceNative quoteDataSourceNative, int i, int i2, List<String> list, Continuation<? super QuoteDataSourceNative$updateQuoteChannel$1> continuation) {
        super(2, continuation);
        this.WakelockPlusApiCompanion = quoteDataSourceNative;
        this.ColorUtils = i;
        this.IsEnabledMessage = i2;
        this.IsEnabledMessageCompanion = list;
    }
}
