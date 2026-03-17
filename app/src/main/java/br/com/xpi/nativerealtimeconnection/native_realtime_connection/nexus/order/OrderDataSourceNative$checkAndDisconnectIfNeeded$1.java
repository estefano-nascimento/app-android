package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(ColorUtils = "checkAndDisconnectIfNeeded", ColorUtilsCompanion = "OrderDataSourceNative.kt", FlutterError = "br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {433}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "$this$withLock_u24default$iv"})
final class OrderDataSourceNative$checkAndDisconnectIfNeeded$1 extends ContinuationImpl {
    final /* synthetic */ OrderDataSourceNative ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.ColorUtils.FlutterError((Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrderDataSourceNative$checkAndDisconnectIfNeeded$1(OrderDataSourceNative orderDataSourceNative, Continuation<? super OrderDataSourceNative$checkAndDisconnectIfNeeded$1> continuation) {
        super(continuation);
        this.ColorUtils = orderDataSourceNative;
    }
}
