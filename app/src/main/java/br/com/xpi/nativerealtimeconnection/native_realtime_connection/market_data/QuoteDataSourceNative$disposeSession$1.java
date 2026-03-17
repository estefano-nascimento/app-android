package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession;
import java.util.List;
import java.util.Map;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$disposeSession$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433, 126}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$disposeSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    final /* synthetic */ int ColorUtilsCompanion;
    final /* synthetic */ int FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    Object Messages_gKt;
    final /* synthetic */ QuoteDataSourceNative ToggleMessageCompanion;
    int WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        QuoteDataSourceNative quoteDataSourceNative;
        int i;
        int i2;
        Map<Integer, List<String>> sessions;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.WakelockPlusApi;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.ToggleMessageCompanion.ToggleMessage;
                quoteDataSourceNative = this.ToggleMessageCompanion;
                int i4 = this.ColorUtilsCompanion;
                i = this.FlutterError;
                this.IsEnabledMessage = mutex;
                this.Messages_gKt = quoteDataSourceNative;
                this.ColorUtils = i4;
                this.IsEnabledMessageCompanion = i;
                this.WakelockPlusApi = 1;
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
                i = this.IsEnabledMessageCompanion;
                i2 = this.ColorUtils;
                quoteDataSourceNative = (QuoteDataSourceNative) this.Messages_gKt;
                mutex = (Mutex) this.IsEnabledMessage;
                ResultKt.throwOnFailure(obj);
            }
            QuoteSession quoteSession = (QuoteSession) quoteDataSourceNative.WakelockPlusApi.get(Boxing.boxInt(i2));
            if (quoteSession != null && (sessions = quoteSession.getSessions()) != null) {
                sessions.remove(Boxing.boxInt(i));
            }
            QuoteDataSourceNative.ToggleMessageCompanion(quoteDataSourceNative);
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            this.IsEnabledMessage = null;
            this.Messages_gKt = null;
            this.WakelockPlusApi = 2;
            if (this.ToggleMessageCompanion.ColorUtils((Continuation<? super Unit>) this) == coroutine_suspended) {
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
        return ((QuoteDataSourceNative$disposeSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$disposeSession$1(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$disposeSession$1(QuoteDataSourceNative quoteDataSourceNative, int i, int i2, Continuation<? super QuoteDataSourceNative$disposeSession$1> continuation) {
        super(2, continuation);
        this.ToggleMessageCompanion = quoteDataSourceNative;
        this.ColorUtilsCompanion = i;
        this.FlutterError = i2;
    }
}
