package br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionSettings;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderConnectionSettings;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.models.OrderResponse;
import com.google.gson.Gson;
import com.microsoft.signalr.Action1;
import com.microsoft.signalr.HubConnection;
import com.microsoft.signalr.HubConnectionState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0007\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\n\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0003R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0012\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0016\u0010\u0019\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\f\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010!"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderSignalRConnection;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/SignalRConnection;", "<init>", "()V", "Lcom/microsoft/signalr/HubConnection;", "p0", "", "ColorUtils", "(Lcom/microsoft/signalr/HubConnection;)V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionSettings;", "IsEnabledMessageCompanion", "()Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionSettings;", "FlutterError", "", "", "p1", "(Ljava/lang/Throwable;I)V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;", "ColorUtilsCompanion", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;)V", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderConnectionSettings;", "IsEnabledMessage", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/models/OrderConnectionSettings;", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "", "WakelockPlusApi", "Z", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderConnectionListener;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/nexus/order/OrderConnectionListener;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderSignalRConnection extends SignalRConnection {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Gson ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    OrderConnectionSettings IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    OrderConnectionListener FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    public OrderSignalRConnection() {
        super("OrderSignalR");
        this.ColorUtilsCompanion = new Gson();
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final ConnectionSettings IsEnabledMessageCompanion() {
        OrderConnectionSettings orderConnectionSettings = this.IsEnabledMessageCompanion;
        if (orderConnectionSettings != null) {
            return new ConnectionSettings(orderConnectionSettings.getUrl(), orderConnectionSettings.getToken(), orderConnectionSettings.getHeaders());
        }
        return null;
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ColorUtils(HubConnection p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        p0.on("ExecutionReportSnapshot", new Action1() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderSignalRConnection$$ExternalSyntheticLambda0
            @Override // com.microsoft.signalr.Action1
            public final void invoke(Object obj) {
                OrderSignalRConnection.IsEnabledMessageCompanion(this.IsEnabledMessage, (Map) obj);
            }
        }, Map.class);
        p0.on("ExecutionReportUpdate", new Action1() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.nexus.order.OrderSignalRConnection$$ExternalSyntheticLambda1
            @Override // com.microsoft.signalr.Action1
            public final void invoke(Object obj) {
                OrderSignalRConnection.ColorUtils(this.ColorUtils, (OrderResponse) obj);
            }
        }, OrderResponse.class);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void FlutterError() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Connected to Order SignalR Hub", "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
        if (this.IsEnabledMessage) {
            return;
        }
        HubConnection hubConnection = this.ColorUtils;
        if ((hubConnection != null ? hubConnection.getConnectionState() : null) == HubConnectionState.CONNECTED) {
            NativeRealtimeLogger.ColorUtilsCompanion.FlutterError("Subscribing to SubscribeExecutionReport method", "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
            HubConnection hubConnection2 = this.ColorUtils;
            if (hubConnection2 != null) {
                hubConnection2.send("SubscribeExecutionReport", new Object[0]);
            }
            this.IsEnabledMessage = true;
        }
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ToggleMessage() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Disconnected from Order SignalR Hub", "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
        this.IsEnabledMessage = false;
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void Messages_gKt() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Reconnecting to Order SignalR Hub with Fibonacci backoff", "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ColorUtils() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Connecting to Order SignalR Hub", "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void IsEnabledMessageCompanion(Throwable p0, int p1) {
        String string = "";
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 > 0) {
            StringBuilder sb = new StringBuilder(" during retry attempt #");
            sb.append(p1);
            sb.append(" (Fibonacci backoff)");
            string = sb.toString();
        }
        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
        StringBuilder sb2 = new StringBuilder("Error while reconnecting to Order SignalR Hub");
        sb2.append(string);
        NativeRealtimeLogger.ColorUtilsCompanion(sb2.toString(), ExceptionsKt.stackTraceToString(p0), "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ToggleMessageCompanion() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Reconnecting to Order SignalR Hub with background disconnect", "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ColorUtils(Throwable p0, int p1) {
        String string = "";
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 > 0) {
            StringBuilder sb = new StringBuilder(" during retry attempt #");
            sb.append(p1);
            sb.append(" (Fibonacci backoff)");
            string = sb.toString();
        }
        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
        StringBuilder sb2 = new StringBuilder("Error while connecting to Order SignalR Hub");
        sb2.append(string);
        NativeRealtimeLogger.ColorUtilsCompanion(sb2.toString(), ExceptionsKt.stackTraceToString(p0), "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ColorUtilsCompanion(ConnectionStatus p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        OrderConnectionListener orderConnectionListener = this.FlutterError;
        if (orderConnectionListener != null) {
            orderConnectionListener.ColorUtils(p0);
        }
    }

    public static /* synthetic */ void ColorUtils(OrderSignalRConnection orderSignalRConnection, OrderResponse orderResponse) {
        Intrinsics.checkNotNullParameter(orderSignalRConnection, "");
        Intrinsics.checkNotNullParameter(orderResponse, "");
        try {
            NativeRealtimeLogger.ColorUtilsCompanion.FlutterError("Received ExecutionReportUpdate", "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
            OrderConnectionListener orderConnectionListener = orderSignalRConnection.FlutterError;
            if (orderConnectionListener != null) {
                orderConnectionListener.ColorUtilsCompanion(orderResponse);
            }
        } catch (Exception e) {
            NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
            NativeRealtimeLogger.ColorUtilsCompanion("Failed to parse ExecutionReportUpdate from ExecutionReportUpdate", ExceptionsKt.stackTraceToString(e), "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(OrderSignalRConnection orderSignalRConnection, Map map) {
        Intrinsics.checkNotNullParameter(orderSignalRConnection, "");
        Intrinsics.checkNotNullParameter(map, "");
        try {
            Object obj = map.get("executions");
            List<Map> list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Map map2 : list) {
                    Gson gson = orderSignalRConnection.ColorUtilsCompanion;
                    OrderResponse orderResponse = (OrderResponse) gson.fromJson(gson.toJson(map2), OrderResponse.class);
                    if (orderResponse != null) {
                        arrayList.add(orderResponse);
                    }
                }
                ArrayList arrayList2 = arrayList;
                OrderConnectionListener orderConnectionListener = orderSignalRConnection.FlutterError;
                if (orderConnectionListener != null) {
                    orderConnectionListener.ColorUtils(arrayList2);
                }
                NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder();
                sb.append("Received ExecutionReportSnapshot with ");
                sb.append(arrayList2.size());
                sb.append(" orders");
                nativeRealtimeLogger.FlutterError(sb.toString(), "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
            }
        } catch (Exception e) {
            NativeRealtimeLogger nativeRealtimeLogger2 = NativeRealtimeLogger.ColorUtilsCompanion;
            NativeRealtimeLogger.ColorUtilsCompanion("Failed to parse ExecutionReportSnapshot from ExecutionReportSnapshot", ExceptionsKt.stackTraceToString(e), "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
        }
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void WakelockPlusApiCompanion() {
        if (this.ColorUtils != null) {
            HubConnection hubConnection = this.ColorUtils;
            if ((hubConnection != null ? hubConnection.getConnectionState() : null) == HubConnectionState.CONNECTED) {
                NativeRealtimeLogger.ColorUtilsCompanion.ColorUtils("Unsubscribing from SubscribeExecutionReport method", "OrderSignalRConnection", NativeRealtimeLogger.LogContext.ORDER, 0);
                HubConnection hubConnection2 = this.ColorUtils;
                if (hubConnection2 != null) {
                    hubConnection2.send("UnsubscribeExecutionReport", new Object[0]);
                }
                this.IsEnabledMessage = false;
            }
        }
    }
}
