package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderSession;
import java.util.Map;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "OrderDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative$disposeStatusSession$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class OrderDataSourceNative$disposeStatusSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ int FlutterError;
    final /* synthetic */ OrderDataSourceNative IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<Integer, Boolean> sessions;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.IsEnabledMessageCompanion != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OrderSession orderSession = (OrderSession) this.IsEnabledMessage.WakelockPlusApiCompanion.get(Boxing.boxInt(this.ColorUtils));
        if (orderSession != null && (sessions = orderSession.getSessions()) != null) {
            sessions.remove(Boxing.boxInt(this.FlutterError));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OrderDataSourceNative$disposeStatusSession$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrderDataSourceNative$disposeStatusSession$1(this.IsEnabledMessage, this.ColorUtils, this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrderDataSourceNative$disposeStatusSession$1(OrderDataSourceNative orderDataSourceNative, int i, int i2, Continuation<? super OrderDataSourceNative$disposeStatusSession$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = orderDataSourceNative;
        this.ColorUtils = i;
        this.FlutterError = i2;
    }
}
