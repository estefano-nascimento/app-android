package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteSession;
import io.flutter.plugin.common.MethodChannel;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$registerStatusChannel$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$registerStatusChannel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    final /* synthetic */ MethodChannel ColorUtilsCompanion;
    Object FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    Object Messages_gKt;
    int ToggleMessageCompanion;
    final /* synthetic */ QuoteDataSourceNative WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        QuoteDataSourceNative quoteDataSourceNative;
        MethodChannel methodChannel;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ToggleMessageCompanion;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.WakelockPlusApiCompanion.ToggleMessage;
            MethodChannel methodChannel2 = this.ColorUtilsCompanion;
            quoteDataSourceNative = this.WakelockPlusApiCompanion;
            int i3 = this.IsEnabledMessage;
            this.ColorUtils = mutex;
            this.FlutterError = methodChannel2;
            this.Messages_gKt = quoteDataSourceNative;
            this.IsEnabledMessageCompanion = i3;
            this.ToggleMessageCompanion = 1;
            if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            methodChannel = methodChannel2;
            i = i3;
        } else if (i2 == 1) {
            i = this.IsEnabledMessageCompanion;
            quoteDataSourceNative = (QuoteDataSourceNative) this.Messages_gKt;
            methodChannel = (MethodChannel) this.FlutterError;
            mutex = (Mutex) this.ColorUtils;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            QuoteSession quoteSession = new QuoteSession(methodChannel, null, 2, null);
            quoteDataSourceNative.WakelockPlusApiCompanionExternalSyntheticLambda0.put(Boxing.boxInt(i), quoteSession);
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
        return ((QuoteDataSourceNative$registerStatusChannel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$registerStatusChannel$1(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$registerStatusChannel$1(QuoteDataSourceNative quoteDataSourceNative, MethodChannel methodChannel, int i, Continuation<? super QuoteDataSourceNative$registerStatusChannel$1> continuation) {
        super(2, continuation);
        this.WakelockPlusApiCompanion = quoteDataSourceNative;
        this.ColorUtilsCompanion = methodChannel;
        this.IsEnabledMessage = i;
    }
}
