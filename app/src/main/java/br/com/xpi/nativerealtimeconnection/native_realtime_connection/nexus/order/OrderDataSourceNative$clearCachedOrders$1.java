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
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "OrderDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative$clearCachedOrders$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class OrderDataSourceNative$clearCachedOrders$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtilsCompanion;
    final /* synthetic */ OrderDataSourceNative FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        OrderDataSourceNative orderDataSourceNative;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.FlutterError.IsEnabledMessage;
            OrderDataSourceNative orderDataSourceNative2 = this.FlutterError;
            this.IsEnabledMessageCompanion = mutex;
            this.ColorUtilsCompanion = orderDataSourceNative2;
            this.IsEnabledMessage = 1;
            if (mutex.ColorUtils(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            orderDataSourceNative = orderDataSourceNative2;
        } else if (i == 1) {
            orderDataSourceNative = (OrderDataSourceNative) this.ColorUtilsCompanion;
            mutex = (Mutex) this.IsEnabledMessageCompanion;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            orderDataSourceNative.ColorUtilsCompanion.clear();
            orderDataSourceNative.IsEnabledMessageCompanion = null;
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
        return ((OrderDataSourceNative$clearCachedOrders$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderDataSourceNative$clearCachedOrders$1(this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrderDataSourceNative$clearCachedOrders$1(OrderDataSourceNative orderDataSourceNative, Continuation<? super OrderDataSourceNative$clearCachedOrders$1> continuation) {
        super(2, continuation);
        this.FlutterError = orderDataSourceNative;
    }
}
