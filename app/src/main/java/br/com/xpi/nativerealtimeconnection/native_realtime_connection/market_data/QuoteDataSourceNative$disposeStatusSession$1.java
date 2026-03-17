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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$disposeStatusSession$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$disposeStatusSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ int FlutterError;
    Object IsEnabledMessage;
    final /* synthetic */ int IsEnabledMessageCompanion;
    int Messages_gKt;
    Object WakelockPlusApi;
    final /* synthetic */ QuoteDataSourceNative WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        int i;
        QuoteDataSourceNative quoteDataSourceNative;
        int i2;
        Map<Integer, List<String>> sessions;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.Messages_gKt;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.WakelockPlusApiCompanion.ToggleMessage;
            QuoteDataSourceNative quoteDataSourceNative2 = this.WakelockPlusApiCompanion;
            i = this.FlutterError;
            int i4 = this.IsEnabledMessageCompanion;
            this.IsEnabledMessage = mutex;
            this.WakelockPlusApi = quoteDataSourceNative2;
            this.ColorUtilsCompanion = i;
            this.ColorUtils = i4;
            this.Messages_gKt = 1;
            if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            quoteDataSourceNative = quoteDataSourceNative2;
            i2 = i4;
        } else if (i3 == 1) {
            i2 = this.ColorUtils;
            i = this.ColorUtilsCompanion;
            quoteDataSourceNative = (QuoteDataSourceNative) this.WakelockPlusApi;
            mutex = (Mutex) this.IsEnabledMessage;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            QuoteSession quoteSession = (QuoteSession) quoteDataSourceNative.WakelockPlusApiCompanionExternalSyntheticLambda0.get(Boxing.boxInt(i));
            if (quoteSession != null && (sessions = quoteSession.getSessions()) != null) {
                sessions.remove(Boxing.boxInt(i2));
            }
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.ColorUtils(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuoteDataSourceNative$disposeStatusSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$disposeStatusSession$1(this.WakelockPlusApiCompanion, this.FlutterError, this.IsEnabledMessageCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$disposeStatusSession$1(QuoteDataSourceNative quoteDataSourceNative, int i, int i2, Continuation<? super QuoteDataSourceNative$disposeStatusSession$1> continuation) {
        super(2, continuation);
        this.WakelockPlusApiCompanion = quoteDataSourceNative;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = i2;
    }
}
