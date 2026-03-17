package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "OrderDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative$streamAllSessions$1$1$1$task$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {348}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class OrderDataSourceNative$streamAllSessions$1$1$1$task$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ int ColorUtilsCompanion;
    final /* synthetic */ OrderDataSourceNative FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.IsEnabledMessageCompanion = 1;
            if (OrderDataSourceNative.ColorUtilsCompanion(this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OrderDataSourceNative$streamAllSessions$1$1$1$task$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderDataSourceNative$streamAllSessions$1$1$1$task$1(this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrderDataSourceNative$streamAllSessions$1$1$1$task$1(OrderDataSourceNative orderDataSourceNative, int i, int i2, Continuation<? super OrderDataSourceNative$streamAllSessions$1$1$1$task$1> continuation) {
        super(2, continuation);
        this.FlutterError = orderDataSourceNative;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i2;
    }
}
