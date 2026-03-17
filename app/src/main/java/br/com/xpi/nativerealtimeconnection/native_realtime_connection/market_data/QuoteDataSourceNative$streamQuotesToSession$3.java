package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$streamQuotesToSession$3", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$streamQuotesToSession$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HashMap<String, Object> ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ QuoteDataSourceNative WakelockPlusApi;
    int WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QuoteDataSourceNative quoteDataSourceNative;
        Mutex mutex;
        int i;
        MethodChannel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.WakelockPlusApiCompanion;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.WakelockPlusApi.ToggleMessage;
            quoteDataSourceNative = this.WakelockPlusApi;
            int i3 = this.IsEnabledMessage;
            this.IsEnabledMessageCompanion = mutex2;
            this.ColorUtilsCompanion = quoteDataSourceNative;
            this.FlutterError = i3;
            this.WakelockPlusApiCompanion = 1;
            if (mutex2.ColorUtils(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            i = i3;
        } else if (i2 == 1) {
            i = this.FlutterError;
            quoteDataSourceNative = (QuoteDataSourceNative) this.ColorUtilsCompanion;
            mutex = (Mutex) this.IsEnabledMessageCompanion;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            QuoteSession quoteSession = (QuoteSession) quoteDataSourceNative.WakelockPlusApi.get(Boxing.boxInt(i));
            if (quoteSession == null || (channel = quoteSession.getChannel()) == null) {
                return null;
            }
            channel.invokeMethod("streamQuotes", this.ColorUtils);
            return Unit.INSTANCE;
        } finally {
            mutex.ColorUtils(null);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuoteDataSourceNative$streamQuotesToSession$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$streamQuotesToSession$3(this.WakelockPlusApi, this.ColorUtils, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$streamQuotesToSession$3(QuoteDataSourceNative quoteDataSourceNative, HashMap<String, Object> map, int i, Continuation<? super QuoteDataSourceNative$streamQuotesToSession$3> continuation) {
        super(2, continuation);
        this.WakelockPlusApi = quoteDataSourceNative;
        this.ColorUtils = map;
        this.IsEnabledMessage = i;
    }
}
