package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$unregisterStatusChannel$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$unregisterStatusChannel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ int FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ QuoteDataSourceNative Messages_gKt;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QuoteDataSourceNative quoteDataSourceNative;
        Mutex mutex;
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtilsCompanion;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.Messages_gKt.ToggleMessage;
            quoteDataSourceNative = this.Messages_gKt;
            int i3 = this.FlutterError;
            this.IsEnabledMessageCompanion = mutex2;
            this.ColorUtils = quoteDataSourceNative;
            this.IsEnabledMessage = i3;
            this.ColorUtilsCompanion = 1;
            if (mutex2.ColorUtils(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            i = i3;
        } else if (i2 == 1) {
            i = this.IsEnabledMessage;
            quoteDataSourceNative = (QuoteDataSourceNative) this.ColorUtils;
            mutex = (Mutex) this.IsEnabledMessageCompanion;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            quoteDataSourceNative.WakelockPlusApiCompanionExternalSyntheticLambda0.remove(Boxing.boxInt(i));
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
        return ((QuoteDataSourceNative$unregisterStatusChannel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$unregisterStatusChannel$1(this.Messages_gKt, this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$unregisterStatusChannel$1(QuoteDataSourceNative quoteDataSourceNative, int i, Continuation<? super QuoteDataSourceNative$unregisterStatusChannel$1> continuation) {
        super(2, continuation);
        this.Messages_gKt = quoteDataSourceNative;
        this.FlutterError = i;
    }
}
