package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "OrderDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative$onOrderUpdate$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class OrderDataSourceNative$onOrderUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ OrderResponse FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ OrderDataSourceNative ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OrderDataSourceNative orderDataSourceNative;
        Mutex mutex;
        OrderResponse orderResponse;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.ToggleMessageCompanion.IsEnabledMessage;
            orderDataSourceNative = this.ToggleMessageCompanion;
            OrderResponse orderResponse2 = this.FlutterError;
            this.IsEnabledMessageCompanion = mutex2;
            this.ColorUtilsCompanion = orderDataSourceNative;
            this.ColorUtils = orderResponse2;
            this.IsEnabledMessage = 1;
            if (mutex2.ColorUtils(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            orderResponse = orderResponse2;
        } else if (i == 1) {
            orderResponse = (OrderResponse) this.ColorUtils;
            orderDataSourceNative = (OrderDataSourceNative) this.ColorUtilsCompanion;
            mutex = (Mutex) this.IsEnabledMessageCompanion;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            orderDataSourceNative.ColorUtilsCompanion.put(orderResponse.getUniqueOrderId(), orderResponse);
            OrderDataSourceNative.Messages_gKt(orderDataSourceNative);
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            OrderDataSourceNative orderDataSourceNative2 = this.ToggleMessageCompanion;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(orderDataSourceNative2.ColorUtils, null, null, new OrderDataSourceNative$streamAllSessions$1(orderDataSourceNative2, null), 3, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.ColorUtils(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OrderDataSourceNative$onOrderUpdate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderDataSourceNative$onOrderUpdate$1(this.ToggleMessageCompanion, this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrderDataSourceNative$onOrderUpdate$1(OrderDataSourceNative orderDataSourceNative, OrderResponse orderResponse, Continuation<? super OrderDataSourceNative$onOrderUpdate$1> continuation) {
        super(2, continuation);
        this.ToggleMessageCompanion = orderDataSourceNative;
        this.FlutterError = orderResponse;
    }
}
