package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection$forceDisconnectHub$1;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderResponse;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderSession;
import com.google.gson.Gson;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00010B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nJ\u0013\u0010\f\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u000f\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017H\u0016¢\u0006\u0004\b\u000f\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u001a¢\u0006\u0004\b\u0015\u0010\u001bR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00140\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000f\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\f\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010'\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u0016\u0010$\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010-R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderDataSourceNative;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderConnectionListener;", "<init>", "()V", "", "p0", "p1", "", "IsEnabledMessageCompanion", "(II)V", "IsEnabledMessage", "FlutterError", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;", "ColorUtils", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;)V", "Landroidx/lifecycle/LifecycleOwner;", "onDestroy", "(Landroidx/lifecycle/LifecycleOwner;)V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderResponse;", "ColorUtilsCompanion", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderResponse;)V", "", "(Ljava/util/List;)V", "onResume", "", "(Ljava/lang/String;)V", "", "ToggleMessageCompanion", "Ljava/util/Map;", "WakelockPlusApiCompanion", "Ljava/util/List;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/google/gson/Gson;", "WakelockPlusApi", "Lcom/google/gson/Gson;", "Lkotlinx/coroutines/sync/Mutex;", "ToggleMessage", "Lkotlinx/coroutines/sync/Mutex;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderSession;", "Messages_gKt", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderSignalRConnection;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderSignalRConnection;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderDataSourceNative implements DefaultLifecycleObserver, OrderConnectionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final OrderDataSourceNative FlutterError = new OrderDataSourceNative();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Map<Integer, OrderSession> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final Map<Integer, OrderSession> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final CoroutineScope ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final OrderSignalRConnection ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private ConnectionStatus WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Mutex IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Map<String, OrderResponse> ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Gson FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private List<String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private String ToggleMessageCompanion;

    private OrderDataSourceNative() {
        OrderSignalRConnection orderSignalRConnection = new OrderSignalRConnection();
        OrderDataSourceNative orderDataSourceNative = this;
        Intrinsics.checkNotNullParameter(orderDataSourceNative, "");
        orderSignalRConnection.FlutterError = orderDataSourceNative;
        this.ToggleMessage = orderSignalRConnection;
        this.IsEnabledMessage = MutexKt.IsEnabledMessageCompanion();
        this.ColorUtilsCompanion = new LinkedHashMap();
        this.Messages_gKt = new LinkedHashMap();
        this.WakelockPlusApiCompanion = new LinkedHashMap();
        this.ToggleMessageCompanion = "";
        this.WakelockPlusApi = ConnectionStatus.DISCONNECTED;
        this.ColorUtils = CoroutineScopeKt.IsEnabledMessage(SupervisorKt.IsEnabledMessage().plus(Dispatchers.IsEnabledMessageCompanion()));
        this.FlutterError = new Gson();
        Intrinsics.checkNotNullParameter(orderDataSourceNative, "");
        orderSignalRConnection.FlutterError = orderDataSourceNative;
    }

    public static final /* synthetic */ Object ColorUtilsCompanion(OrderDataSourceNative orderDataSourceNative, int i, int i2, Continuation continuation) {
        List<String> list;
        OrderSession orderSession = orderDataSourceNative.Messages_gKt.get(Boxing.boxInt(i));
        if (orderSession != null && (list = orderDataSourceNative.IsEnabledMessageCompanion) != null) {
            HashMap map = new HashMap();
            HashMap map2 = map;
            map2.put("sessionId", Boxing.boxInt(i2));
            map2.put("orders", list);
            NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Streaming orders to session: ");
            sb.append(i2);
            sb.append(" for engine: ");
            sb.append(i);
            nativeRealtimeLogger.FlutterError(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, i);
            Object objIsEnabledMessageCompanion = BuildersKt.IsEnabledMessageCompanion(Dispatchers.FlutterError(), new OrderDataSourceNative$streamOrdersToSession$2(orderSession, map, null), continuation);
            if (objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objIsEnabledMessageCompanion;
            }
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object IsEnabledMessage(OrderDataSourceNative orderDataSourceNative, int i, int i2, Continuation continuation) {
        OrderSession orderSession = orderDataSourceNative.WakelockPlusApiCompanion.get(Boxing.boxInt(i));
        if (orderSession != null || (orderSession = orderDataSourceNative.Messages_gKt.get(Boxing.boxInt(i))) != null) {
            HashMap map = new HashMap();
            HashMap map2 = map;
            map2.put("sessionId", Boxing.boxInt(i2));
            map2.put("status", orderDataSourceNative.WakelockPlusApi.getValue());
            NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Streaming status to session: ");
            sb.append(i2);
            sb.append(" for engine: ");
            sb.append(i);
            nativeRealtimeLogger.FlutterError(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, i);
            Object objIsEnabledMessageCompanion = BuildersKt.IsEnabledMessageCompanion(Dispatchers.FlutterError(), new OrderDataSourceNative$streamStatusToSession$2(orderSession, map, null), continuation);
            if (objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objIsEnabledMessageCompanion;
            }
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void Messages_gKt(OrderDataSourceNative orderDataSourceNative) {
        Map<String, OrderResponse> map = orderDataSourceNative.ColorUtilsCompanion;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, OrderResponse>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(orderDataSourceNative.FlutterError.toJson(it.next().getValue()));
        }
        orderDataSourceNative.IsEnabledMessageCompanion = arrayList;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderDataSourceNative$Companion;", "", "<init>", "()V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderDataSourceNative;", "FlutterError", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderDataSourceNative;", "()Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderDataSourceNative;", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static OrderDataSourceNative FlutterError() {
            return OrderDataSourceNative.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessage.onResume(p0);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p0, "");
        CoroutineScopeKt.IsEnabledMessage(this.ColorUtils, (CancellationException) null);
    }

    public final void ColorUtilsCompanion(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!Intrinsics.areEqual(p0, this.ToggleMessageCompanion)) {
            NativeRealtimeLogger.ColorUtilsCompanion.FlutterError("User account session changed execute disconnect", "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, 0);
            this.ToggleMessage.IsEnabledMessageCompanion = null;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new OrderDataSourceNative$clearCachedOrders$1(this, null), 3, null);
            OrderSignalRConnection orderSignalRConnection = this.ToggleMessage;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(orderSignalRConnection.IsEnabledMessageCompanion, null, null, new SignalRConnection$forceDisconnectHub$1(orderSignalRConnection, null), 3, null);
        }
        this.ToggleMessageCompanion = p0;
    }

    public final void IsEnabledMessageCompanion(int p0, int p1) {
        OrderSession orderSession = this.Messages_gKt.get(Integer.valueOf(p0));
        if (orderSession != null) {
            boolean zAreEqual = Intrinsics.areEqual(orderSession.getSessions().get(Integer.valueOf(p1)), Boolean.TRUE);
            orderSession.getSessions().put(Integer.valueOf(p1), Boolean.TRUE);
            if (zAreEqual) {
                return;
            }
            NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Activated order session: ");
            sb.append(p1);
            sb.append(" for engine: ");
            sb.append(p0);
            nativeRealtimeLogger.ColorUtils(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, p0);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new OrderDataSourceNative$activateSession$1$1(this, p0, p1, null), 3, null);
        }
    }

    public final void IsEnabledMessage(int p0, int p1) {
        MethodChannel channel;
        OrderSession orderSession = this.WakelockPlusApiCompanion.get(Integer.valueOf(p0));
        Boolean bool = Boolean.TRUE;
        if (orderSession != null) {
            boolean zAreEqual = Intrinsics.areEqual(orderSession.getSessions().get(Integer.valueOf(p1)), bool);
            orderSession.getSessions().put(Integer.valueOf(p1), bool);
            if (zAreEqual) {
                return;
            }
            NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Activated status session: ");
            sb.append(p1);
            sb.append(" for engine: ");
            sb.append(p0);
            nativeRealtimeLogger.FlutterError(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, p0);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new OrderDataSourceNative$activateStatusSession$1$1(this, p0, p1, null), 3, null);
            return;
        }
        OrderSession orderSession2 = this.Messages_gKt.get(Integer.valueOf(p0));
        if (orderSession2 == null || (channel = orderSession2.getChannel()) == null) {
            return;
        }
        OrderSession orderSession3 = new OrderSession(channel);
        orderSession3.getSessions().put(Integer.valueOf(p1), bool);
        this.WakelockPlusApiCompanion.put(Integer.valueOf(p0), orderSession3);
        NativeRealtimeLogger nativeRealtimeLogger2 = NativeRealtimeLogger.ColorUtilsCompanion;
        StringBuilder sb2 = new StringBuilder("Created and activated status session: ");
        sb2.append(p1);
        sb2.append(" for engine: ");
        sb2.append(p0);
        nativeRealtimeLogger2.FlutterError(sb2.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, p0);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new OrderDataSourceNative$activateStatusSession$2$1(this, p0, p1, null), 3, null);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderConnectionListener
    public final void ColorUtils(List<OrderResponse> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("Received orders snapshot: ");
        sb.append(p0.size());
        sb.append(" orders");
        nativeRealtimeLogger.FlutterError(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, 0);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new OrderDataSourceNative$onOrdersSnapshot$1(this, p0, null), 3, null);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderConnectionListener
    public final void ColorUtilsCompanion(OrderResponse p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        NativeRealtimeLogger.ColorUtilsCompanion.FlutterError("Received order update for order", "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, 0);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new OrderDataSourceNative$onOrderUpdate$1(this, p0, null), 3, null);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderConnectionListener
    public final void ColorUtils(ConnectionStatus p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.WakelockPlusApi != p0) {
            NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Connection status changed: ");
            sb.append(this.WakelockPlusApi);
            sb.append(" -> ");
            sb.append(p0);
            nativeRealtimeLogger.FlutterError(sb.toString(), "OrderDataSourceNative", NativeRealtimeLogger.LogContext.ORDER, 0);
            this.WakelockPlusApi = p0;
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new OrderDataSourceNative$updateConnectionStatus$1(this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderDataSourceNative.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }
}
