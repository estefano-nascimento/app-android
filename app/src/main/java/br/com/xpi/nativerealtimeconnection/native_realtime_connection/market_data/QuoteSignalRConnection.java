package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.logs.NativeRealtimeLogger;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteConnectionSettings;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteResponse;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionSettings;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus;
import com.google.gson.Gson;
import com.microsoft.signalr.Action1;
import com.microsoft.signalr.Action2;
import com.microsoft.signalr.HubConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0007\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\n\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0003R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001aR\u0014\u0010\n\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteSignalRConnection;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/SignalRConnection;", "<init>", "()V", "Lcom/microsoft/signalr/HubConnection;", "p0", "", "ColorUtils", "(Lcom/microsoft/signalr/HubConnection;)V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionSettings;", "IsEnabledMessageCompanion", "()Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionSettings;", "FlutterError", "", "", "p1", "(Ljava/lang/Throwable;I)V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;", "ColorUtilsCompanion", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;)V", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteConnectionSettings;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteConnectionSettings;", "I", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteConnectionListener;", "IsEnabledMessage", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteConnectionListener;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class QuoteSignalRConnection extends SignalRConnection {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    QuoteConnectionSettings ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    QuoteConnectionListener ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Gson IsEnabledMessageCompanion;

    public QuoteSignalRConnection() {
        super("QuoteSignalRConnection");
        this.IsEnabledMessageCompanion = new Gson();
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final ConnectionSettings IsEnabledMessageCompanion() {
        QuoteConnectionSettings quoteConnectionSettings = this.ColorUtilsCompanion;
        if (quoteConnectionSettings != null) {
            return new ConnectionSettings(quoteConnectionSettings.getUrl(), quoteConnectionSettings.getToken(), null, 4, null);
        }
        return null;
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ColorUtils(HubConnection p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        p0.on("QuotesSnapshot", new Action2() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteSignalRConnection$$ExternalSyntheticLambda0
            @Override // com.microsoft.signalr.Action2
            public final void invoke(Object obj, Object obj2) {
                QuoteSignalRConnection.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (List) obj, (List) obj2);
            }
        }, List.class, List.class);
        p0.on("QuoteUpdate", new Action1() { // from class: br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.QuoteSignalRConnection$$ExternalSyntheticLambda1
            @Override // com.microsoft.signalr.Action1
            public final void invoke(Object obj) {
                QuoteSignalRConnection.ColorUtils(this.FlutterError, obj);
            }
        }, Object.class);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void FlutterError() {
        QuoteConnectionListener quoteConnectionListener = this.ColorUtils;
        if (quoteConnectionListener != null) {
            quoteConnectionListener.FlutterError();
        }
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ToggleMessage() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Disconnected from Quote SignalR Hub", "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, this.FlutterError);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void WakelockPlusApiCompanion() {
        NativeRealtimeLogger.ColorUtilsCompanion.FlutterError("Unsubscribing from QuoteSignalRConnection", "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, this.FlutterError);
        HubConnection hubConnection = this.ColorUtils;
        if (hubConnection != null) {
            hubConnection.send("UnsubscribeConflationQuotes", new Object[0]);
        }
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void Messages_gKt() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Reconnecting to Quote SignalR Hub with Fibonacci backoff", "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, this.FlutterError);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ColorUtils() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Connecting to Quote SignalR Hub", "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, this.FlutterError);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void IsEnabledMessageCompanion(Throwable p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
        NativeRealtimeLogger.ColorUtilsCompanion("Error while reconnecting to Quote SignalR Hub", ExceptionsKt.stackTraceToString(p0), "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, this.FlutterError);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ToggleMessageCompanion() {
        NativeRealtimeLogger.ColorUtilsCompanion.IsEnabledMessageCompanion("Reconnecting to Quote SignalR Hub with background disconnect", "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, this.FlutterError);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ColorUtils(Throwable p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
        NativeRealtimeLogger.ColorUtilsCompanion("Error while connecting to Quote SignalR Hub", ExceptionsKt.stackTraceToString(p0), "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, this.FlutterError);
    }

    @Override // br.com.xpi.nativerealtimeconnection.native_realtime_connection.SignalRConnection
    public final void ColorUtilsCompanion(ConnectionStatus p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        QuoteConnectionListener quoteConnectionListener = this.ColorUtils;
        if (quoteConnectionListener != null) {
            quoteConnectionListener.IsEnabledMessage(p0);
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(QuoteSignalRConnection quoteSignalRConnection, List list, List list2) {
        QuoteResponse quoteResponse;
        Intrinsics.checkNotNullParameter(quoteSignalRConnection, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (obj instanceof Map) {
                    Gson gson = quoteSignalRConnection.IsEnabledMessageCompanion;
                    quoteResponse = (QuoteResponse) gson.fromJson(gson.toJson(obj), QuoteResponse.class);
                } else if (obj instanceof QuoteResponse) {
                    quoteResponse = (QuoteResponse) obj;
                } else {
                    NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unexpected quote type: ");
                    sb.append(obj.getClass());
                    nativeRealtimeLogger.FlutterError(sb.toString(), "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, quoteSignalRConnection.FlutterError);
                    quoteResponse = null;
                }
                if (quoteResponse != null) {
                    arrayList.add(quoteResponse);
                }
            }
            ArrayList arrayList2 = arrayList;
            QuoteConnectionListener quoteConnectionListener = quoteSignalRConnection.ColorUtils;
            if (quoteConnectionListener != null) {
                quoteConnectionListener.IsEnabledMessage(arrayList2);
            }
        } catch (Exception e) {
            NativeRealtimeLogger nativeRealtimeLogger2 = NativeRealtimeLogger.ColorUtilsCompanion;
            NativeRealtimeLogger.ColorUtilsCompanion("Failed to parse QuotesSnapshot", ExceptionsKt.stackTraceToString(e), "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, quoteSignalRConnection.FlutterError);
        }
    }

    public static /* synthetic */ void ColorUtils(QuoteSignalRConnection quoteSignalRConnection, Object obj) {
        QuoteResponse quoteResponse;
        Intrinsics.checkNotNullParameter(quoteSignalRConnection, "");
        Intrinsics.checkNotNullParameter(obj, "");
        try {
            if (obj instanceof Map) {
                Gson gson = quoteSignalRConnection.IsEnabledMessageCompanion;
                quoteResponse = (QuoteResponse) gson.fromJson(gson.toJson(obj), QuoteResponse.class);
            } else {
                if (!(obj instanceof QuoteResponse)) {
                    NativeRealtimeLogger nativeRealtimeLogger = NativeRealtimeLogger.ColorUtilsCompanion;
                    StringBuilder sb = new StringBuilder("Unexpected quote type: ");
                    sb.append(obj.getClass());
                    nativeRealtimeLogger.FlutterError(sb.toString(), "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, quoteSignalRConnection.FlutterError);
                    return;
                }
                quoteResponse = (QuoteResponse) obj;
            }
            QuoteConnectionListener quoteConnectionListener = quoteSignalRConnection.ColorUtils;
            if (quoteConnectionListener != null) {
                Intrinsics.checkNotNullExpressionValue(quoteResponse, "");
                quoteConnectionListener.IsEnabledMessageCompanion(quoteResponse);
            }
        } catch (Exception e) {
            NativeRealtimeLogger nativeRealtimeLogger2 = NativeRealtimeLogger.ColorUtilsCompanion;
            NativeRealtimeLogger.ColorUtilsCompanion("Failed to parse QuoteUpdate", ExceptionsKt.stackTraceToString(e), "QuoteSignalRConnection", NativeRealtimeLogger.LogContext.QUOTE, quoteSignalRConnection.FlutterError);
        }
    }
}
