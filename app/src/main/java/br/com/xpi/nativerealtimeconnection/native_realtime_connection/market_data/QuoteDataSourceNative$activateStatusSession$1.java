package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "QuoteDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$activateStatusSession$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {433, 187}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"$this$launch", "$this$withLock_u24default$iv"})
final class QuoteDataSourceNative$activateStatusSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ int FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ int IsEnabledMessageCompanion;
    Object Messages_gKt;
    private /* synthetic */ Object ToggleMessageCompanion;
    int WakelockPlusApi;
    final /* synthetic */ QuoteDataSourceNative WakelockPlusApiCompanion;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteDataSourceNative$activateStatusSession$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((QuoteDataSourceNative$activateStatusSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        QuoteDataSourceNative$activateStatusSession$1 quoteDataSourceNative$activateStatusSession$1 = new QuoteDataSourceNative$activateStatusSession$1(this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, this.FlutterError, continuation);
        quoteDataSourceNative$activateStatusSession$1.ToggleMessageCompanion = obj;
        return quoteDataSourceNative$activateStatusSession$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    QuoteDataSourceNative$activateStatusSession$1(QuoteDataSourceNative quoteDataSourceNative, int i, int i2, Continuation<? super QuoteDataSourceNative$activateStatusSession$1> continuation) {
        super(2, continuation);
        this.WakelockPlusApiCompanion = quoteDataSourceNative;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = i2;
    }
}
