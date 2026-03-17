package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderResponse;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "OrderDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative$onOrdersSnapshot$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
final class OrderDataSourceNative$onOrdersSnapshot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ List<OrderResponse> IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ OrderDataSourceNative Messages_gKt;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OrderDataSourceNative orderDataSourceNative;
        Mutex mutex;
        List<OrderResponse> list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.Messages_gKt.IsEnabledMessage;
            orderDataSourceNative = this.Messages_gKt;
            List<OrderResponse> list2 = this.IsEnabledMessage;
            this.IsEnabledMessageCompanion = mutex2;
            this.ColorUtilsCompanion = orderDataSourceNative;
            this.ColorUtils = list2;
            this.FlutterError = 1;
            if (mutex2.ColorUtils(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            list = list2;
        } else if (i == 1) {
            list = (List) this.ColorUtils;
            orderDataSourceNative = (OrderDataSourceNative) this.ColorUtilsCompanion;
            mutex = (Mutex) this.IsEnabledMessageCompanion;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            orderDataSourceNative.ColorUtilsCompanion.clear();
            Map map = orderDataSourceNative.ColorUtilsCompanion;
            List<OrderResponse> list3 = list;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
            for (Object obj2 : list3) {
                linkedHashMap.put(((OrderResponse) obj2).getUniqueOrderId(), obj2);
            }
            map.putAll(linkedHashMap);
            OrderDataSourceNative.Messages_gKt(orderDataSourceNative);
            Unit unit = Unit.INSTANCE;
            mutex.ColorUtils(null);
            OrderDataSourceNative orderDataSourceNative2 = this.Messages_gKt;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(orderDataSourceNative2.ColorUtils, null, null, new OrderDataSourceNative$streamAllSessions$1(orderDataSourceNative2, null), 3, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.ColorUtils(null);
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OrderDataSourceNative$onOrdersSnapshot$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderDataSourceNative$onOrdersSnapshot$1(this.Messages_gKt, this.IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrderDataSourceNative$onOrdersSnapshot$1(OrderDataSourceNative orderDataSourceNative, List<OrderResponse> list, Continuation<? super OrderDataSourceNative$onOrdersSnapshot$1> continuation) {
        super(2, continuation);
        this.Messages_gKt = orderDataSourceNative;
        this.IsEnabledMessage = list;
    }
}
