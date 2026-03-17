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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$unregisterChannel$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433, 156}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$unregisterChannel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    final /* synthetic */ int IsEnabledMessageCompanion;
    final /* synthetic */ QuoteDataSourceNative ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        int i;
        QuoteDataSourceNative quoteDataSourceNative;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtils;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.ToggleMessageCompanion.ToggleMessage;
                QuoteDataSourceNative quoteDataSourceNative2 = this.ToggleMessageCompanion;
                i = this.IsEnabledMessageCompanion;
                this.ColorUtilsCompanion = mutex;
                this.IsEnabledMessage = quoteDataSourceNative2;
                this.FlutterError = i;
                this.ColorUtils = 1;
                if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                quoteDataSourceNative = quoteDataSourceNative2;
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.FlutterError;
                quoteDataSourceNative = (QuoteDataSourceNative) this.IsEnabledMessage;
                mutex = (Mutex) this.ColorUtilsCompanion;
                ResultKt.throwOnFailure(obj);
            }
            quoteDataSourceNative.WakelockPlusApi.remove(Boxing.boxInt(i));
            QuoteDataSourceNative.ToggleMessageCompanion(quoteDataSourceNative);
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessage = null;
            this.ColorUtils = 2;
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
        return ((QuoteDataSourceNative$unregisterChannel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QuoteDataSourceNative$unregisterChannel$1(this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$unregisterChannel$1(QuoteDataSourceNative quoteDataSourceNative, int i, Continuation<? super QuoteDataSourceNative$unregisterChannel$1> continuation) {
        super(2, continuation);
        this.ToggleMessageCompanion = quoteDataSourceNative;
        this.IsEnabledMessageCompanion = i;
    }
}
