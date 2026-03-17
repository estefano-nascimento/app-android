package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderSession;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "OrderDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative$streamStatusToAllSessions$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {389}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class OrderDataSourceNative$streamStatusToAllSessions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object ColorUtils;
    final /* synthetic */ OrderDataSourceNative ColorUtilsCompanion;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.ColorUtils;
            ArrayList arrayList = new ArrayList();
            Map map = this.ColorUtilsCompanion.WakelockPlusApiCompanion;
            OrderDataSourceNative orderDataSourceNative = this.ColorUtilsCompanion;
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                for (Map.Entry<Integer, Boolean> entry2 : ((OrderSession) entry.getValue()).getSessions().entrySet()) {
                    int iIntValue2 = entry2.getKey().intValue();
                    if (entry2.getValue().booleanValue()) {
                        arrayList.add(BuildersKt__Builders_commonKt.IsEnabledMessageCompanion$default(coroutineScope, null, null, new OrderDataSourceNative$streamStatusToAllSessions$1$1$1$task$1(orderDataSourceNative, iIntValue, iIntValue2, null), 3, null));
                    }
                }
            }
            this.IsEnabledMessageCompanion = 1;
            if (AwaitKt.FlutterError(arrayList, this) == coroutine_suspended) {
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
        return ((OrderDataSourceNative$streamStatusToAllSessions$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OrderDataSourceNative$streamStatusToAllSessions$1 orderDataSourceNative$streamStatusToAllSessions$1 = new OrderDataSourceNative$streamStatusToAllSessions$1(this.ColorUtilsCompanion, continuation);
        orderDataSourceNative$streamStatusToAllSessions$1.ColorUtils = obj;
        return orderDataSourceNative$streamStatusToAllSessions$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrderDataSourceNative$streamStatusToAllSessions$1(OrderDataSourceNative orderDataSourceNative, Continuation<? super OrderDataSourceNative$streamStatusToAllSessions$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = orderDataSourceNative;
    }
}
